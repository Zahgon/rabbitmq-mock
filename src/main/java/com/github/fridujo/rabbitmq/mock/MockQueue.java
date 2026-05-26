package com.github.fridujo.rabbitmq.mock;

import static com.github.fridujo.rabbitmq.mock.tool.Exceptions.runAndEatExceptions;
import static com.github.fridujo.rabbitmq.mock.tool.Exceptions.runAndTransformExceptions;
import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.github.fridujo.rabbitmq.mock.tool.NamedThreadFactory;
import com.github.fridujo.rabbitmq.mock.tool.RestartableExecutorService;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.AMQP.BasicProperties;
import com.rabbitmq.client.Consumer;
import com.rabbitmq.client.Envelope;
import com.rabbitmq.client.GetResponse;

public class MockQueue implements Receiver {

    private static final Logger LOGGER = LoggerFactory.getLogger(MockQueue.class);

    private static final long SLEEPING_TIME_BETWEEN_SUBMISSIONS_TO_CONSUMERS = 30L;

    private final String name;

    private final ReceiverPointer pointer;

    private final AmqArguments arguments;

    private final ReceiverRegistry receiverRegistry;

    private final Queue<Message> messages;

    private final RestartableExecutorService executorService;

    private final Map<String, ConsumerAndTag> consumersByTag = Collections.synchronizedMap(new LinkedHashMap<>());

    private final AtomicInteger consumerRollingSequence = new AtomicInteger();

    private final AtomicInteger messageSequence = new AtomicInteger();

    private final Map<Long, Message> unackedMessagesByDeliveryTag = Collections.synchronizedMap(new LinkedHashMap<>());

    private final AtomicBoolean running = new AtomicBoolean(true);

    private final Map<String, Set<Long>> unackedDeliveryTagsByConsumerTag = Collections.synchronizedMap(new LinkedHashMap<>());

    public MockQueue(String name, AmqArguments arguments, ReceiverRegistry receiverRegistry) {
        this.name = name;
        this.pointer = new ReceiverPointer(ReceiverPointer.Type.QUEUE, name);
        this.arguments = arguments;
        this.receiverRegistry = receiverRegistry;
        messages = new PriorityBlockingQueue<>(11, new MessageComparator(arguments));
        executorService = new RestartableExecutorService(() -> Executors.newFixedThreadPool(1, new NamedThreadFactory(i -> name + "_queue_consuming")));
        start();
    }

    private void start() {
        executorService.submit(() -> {
            while (running.get()) {
                while (deliverToConsumerIfPossible()) ;
                runAndTransformExceptions(() -> TimeUnit.MILLISECONDS.sleep(SLEEPING_TIME_BETWEEN_SUBMISSIONS_TO_CONSUMERS), e -> new RuntimeException("Queue " + name + " consumer Thread have been interrupted", e));
            }
        });
    }

    private boolean deliverToConsumerIfPossible() {
        // break the delivery loop in case of a shutdown
        if (!running.get()) {
            LOGGER.debug(localized("shutting down"));
            return false;
        }
        boolean delivered = false;
        delivered = deadLetterFirstMessageIfExpired();
        if (consumersByTag.size() > 0) {
            Message message = messages.poll();
            if (message != null) {
                if (message.isExpired()) {
                    deadLetterWithReason(message, DeadLettering.ReasonType.EXPIRED);
                } else {
                    List<ConsumerAndTag> consumerAndTags = new ArrayList<>(consumersByTag.size());
                    // iterates while synchronized
                    consumersByTag.values().forEach(consumerAndTags::add);
                    int index = consumerRollingSequence.incrementAndGet() % consumerAndTags.size();
                    ConsumerAndTag nextConsumer = consumerAndTags.get(index);
                    long deliveryTag = nextConsumer.deliveryTagSupplier.get();
                    unackedMessagesByDeliveryTag.put(deliveryTag, message);
                    unackedDeliveryTagsByConsumerTag.compute(nextConsumer.tag, (k, v) -> {
                        // manipulate the map, and its contained set while synchronized
                        Set<Long> set = v == null ? new LinkedHashSet<>() : v;
                        set.add(deliveryTag);
                        return set;
                    });
                    Envelope envelope = new Envelope(deliveryTag, message.redelivered, message.exchangeName, message.routingKey);
                    try {
                        LOGGER.debug(localized("delivering message to consumer"));
                        nextConsumer.mockChannel.getMetricsCollector().consumedMessage(nextConsumer.mockChannel, deliveryTag, nextConsumer.tag);
                        nextConsumer.consumer.handleDelivery(nextConsumer.tag, envelope, message.props, message.body);
                        if (nextConsumer.autoAck) {
                            internal_removeFromUnacked(deliveryTag);
                        }
                        delivered = true;
                    } catch (IOException e) {
                        LOGGER.warn(localized("Unable to deliver message to consumer [" + nextConsumer.tag + "]"));
                        basicReject(deliveryTag, true);
                    }
                }
            } else {
                LOGGER.trace(localized("no consumer to deliver message to"));
            }
        }
        return delivered;
    }

    private boolean deadLetterFirstMessageIfExpired() {
        Message potentiallyExpired = messages.peek();
        if (potentiallyExpired != null && potentiallyExpired.isExpired()) {
            Message expiredMessage = messages.poll();
            if (potentiallyExpired == expiredMessage) {
                deadLetterWithReason(expiredMessage, DeadLettering.ReasonType.EXPIRED);
                return true;
            }
        }
        return false;
    }

    public boolean publish(String exchangeName, String routingKey, AMQP.BasicProperties props, byte[] body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReceiverPointer pointer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void basicConsume(String consumerTag, Consumer consumer, boolean autoAck, Supplier<Long> deliveryTagSupplier, MockConnection mockConnection, MockChannel mockChannel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetResponse basicGet(boolean autoAck, Supplier<Long> deliveryTagSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void basicAck(long deliveryTag, boolean multiple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void basicNack(long deliveryTag, boolean multiple, boolean requeue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void basicReject(long deliveryTag, boolean requeue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Message internal_removeFromUnacked(long deliveryTag) {
        synchronized (unackedDeliveryTagsByConsumerTag) {
            // protects also the nested consumer tag set
            Message message = unackedMessagesByDeliveryTag.remove(deliveryTag);
            unackedDeliveryTagsByConsumerTag.forEach((ctag, deliveryTags) -> deliveryTags.remove(deliveryTag));
            return message;
        }
    }

    private String localized(String message) {
        return "[Q " + name + "] " + message;
    }

    public void basicCancel(String consumerTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    synchronized void restartDeliveryLoop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void notifyDeleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void close(MockConnection mockConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void close() {
        running.set(false);
        cancelConsumers();
        stopDeliveryLoop();
    }

    private void stopDeliveryLoop() {
        executorService.shutdown();
        runAndEatExceptions(() -> executorService.awaitTermination(SLEEPING_TIME_BETWEEN_SUBMISSIONS_TO_CONSUMERS * 3, TimeUnit.MILLISECONDS));
    }

    private void cancelConsumers() {
        // this iterates and clears consumersByTag atomically (synchronizes only once)
        consumersByTag.values().removeIf(cat -> {
            cancel(cat);
            return true;
        });
    }

    private void cancel(ConsumerAndTag consumerAndTag) {
        try {
            consumerAndTag.consumer.handleCancel(consumerAndTag.tag);
        } catch (IOException e) {
            LOGGER.warn("Consumer threw an exception when notified about cancellation", e);
        }
    }

    public void basicRecover(boolean requeue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int messageCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int consumerCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int purge() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void doWithUnackedUntil(long maxDeliveryTag, java.util.function.Consumer<Long> doWithRelevantDeliveryTag) {
        Set<Long> storedDeliveryTagsToRemove = new LinkedHashSet<>();
        synchronized (unackedMessagesByDeliveryTag) {
            if (unackedMessagesByDeliveryTag.containsKey(maxDeliveryTag)) {
                for (Long storedDeliveryTag : unackedMessagesByDeliveryTag.keySet()) {
                    storedDeliveryTagsToRemove.add(storedDeliveryTag);
                    if (Long.valueOf(maxDeliveryTag).equals(storedDeliveryTag)) {
                        break;
                    }
                }
            }
        }
        storedDeliveryTagsToRemove.forEach(doWithRelevantDeliveryTag);
    }

    private boolean queueLengthLimitReached() {
        return arguments.queueLengthLimit().map(limit -> limit <= messages.size()).orElse(false);
    }

    private boolean queueLengthBytesLimitReached() {
        int messageBytesReady = messages.stream().mapToInt(m -> m.body.length).sum();
        return arguments.queueLengthBytesLimit().map(limit -> limit <= messageBytesReady).orElse(false);
    }

    private long computeExpiryTime(AMQP.BasicProperties props) {
        long messageExpiryTimeOfQueue = arguments.getMessageTtlOfQueue().map(this::computeExpiry).orElse(-1L);
        return getMessageExpiryTime(props).orElse(messageExpiryTimeOfQueue);
    }

    private Optional<Long> getMessageExpiryTime(AMQP.BasicProperties props) {
        return Optional.ofNullable(props.getExpiration()).flatMap(this::toLong).map(this::computeExpiry);
    }

    private Long computeExpiry(long ttl) {
        return System.currentTimeMillis() + ttl;
    }

    private Optional<Long> toLong(String s) {
        try {
            return Optional.of(Long.parseLong(s));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void deadLetterWithReason(Message message, DeadLettering.ReasonType reason) {
        arguments.getDeadLetterExchange().flatMap(receiverRegistry::getReceiver).ifPresent(deadLetterExchange -> {
            LOGGER.debug(localized("dead-lettered to " + deadLetterExchange + ": " + message));
            DeadLettering.Event event = new DeadLettering.Event(name, reason, message, 1);
            BasicProperties props = event.prependOn(message.props);
            deadLetterExchange.publish(message.exchangeName, arguments.getDeadLetterRoutingKey().orElse(message.routingKey), props, message.body);
        });
    }

    public List<Message> getAvailableMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Message> getUnackedMessages() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class ConsumerAndTag {

        private final String tag;

        private final Consumer consumer;

        private final boolean autoAck;

        private final Supplier<Long> deliveryTagSupplier;

        private final MockConnection mockConnection;

        private final MockChannel mockChannel;

        ConsumerAndTag(String tag, Consumer consumer, boolean autoAck, Supplier<Long> deliveryTagSupplier, MockConnection mockConnection, MockChannel mockChannel) {
            this.tag = tag;
            this.consumer = consumer;
            this.autoAck = autoAck;
            this.deliveryTagSupplier = deliveryTagSupplier;
            this.mockConnection = mockConnection;
            this.mockChannel = mockChannel;
        }
    }
}
