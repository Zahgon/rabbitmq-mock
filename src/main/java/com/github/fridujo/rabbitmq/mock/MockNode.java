package com.github.fridujo.rabbitmq.mock;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Consumer;
import com.rabbitmq.client.GetResponse;
import com.rabbitmq.client.impl.AMQImpl;
import com.github.fridujo.rabbitmq.mock.configuration.Configuration;
import com.github.fridujo.rabbitmq.mock.exchange.MockDefaultExchange;
import com.github.fridujo.rabbitmq.mock.exchange.MockExchange;
import com.github.fridujo.rabbitmq.mock.exchange.MockExchangeFactory;

public class MockNode implements ReceiverRegistry, TransactionalOperations {

    private final Configuration configuration = new Configuration();

    private final MockExchangeFactory mockExchangeFactory = new MockExchangeFactory(configuration);

    private final MockDefaultExchange defaultExchange = new MockDefaultExchange(this);

    private final Map<String, MockExchange> exchanges = new ConcurrentHashMap<>();

    private final Map<String, MockQueue> queues = new ConcurrentHashMap<>();

    private final RandomStringGenerator consumerTagGenerator = new RandomStringGenerator("amq.ctag-", "1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz", 22);

    public MockNode() {
        exchanges.put(MockDefaultExchange.NAME, defaultExchange);
    }

    public boolean basicPublish(String exchangeName, String routingKey, boolean mandatory, boolean immediate, AMQP.BasicProperties props, byte[] body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String basicConsume(String queueName, boolean autoAck, String consumerTag, boolean noLocal, boolean exclusive, Map<String, Object> arguments, Consumer callback, Supplier<Long> deliveryTagSupplier, MockConnection mockConnection, MockChannel mockChannel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<MockQueue> getQueue(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Exchange.DeclareOk exchangeDeclare(String exchangeName, String type, boolean durable, boolean autoDelete, boolean internal, Map<String, Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Exchange.DeleteOk exchangeDelete(String exchange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Exchange.BindOk exchangeBind(String destinationName, String sourceName, String routingKey, Map<String, Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Exchange.UnbindOk exchangeUnbind(String destinationName, String sourceName, String routingKey, Map<String, Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Queue.DeclareOk queueDeclare(String queueName, boolean durable, boolean exclusive, boolean autoDelete, Map<String, Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Queue.DeleteOk queueDelete(String queueName, boolean ifUnused, boolean ifEmpty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Queue.BindOk queueBind(String queueName, String exchangeName, String routingKey, Map<String, Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Queue.UnbindOk queueUnbind(String queueName, String exchangeName, String routingKey, Map<String, Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Queue.PurgeOk queuePurge(String queueName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetResponse basicGet(String queueName, boolean autoAck, Supplier<Long> deliveryTagSupplier) {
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

    public void basicCancel(String consumerTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Basic.RecoverOk basicRecover(boolean requeue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Receiver> getReceiver(ReceiverPointer receiverPointer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MockExchange getExchangeUnchecked(String exchangeName) {
        if (!exchanges.containsKey(exchangeName)) {
            throw new IllegalArgumentException("No exchange named " + exchangeName);
        }
        return exchanges.get(exchangeName);
    }

    private MockQueue getQueueUnchecked(String queueName) {
        if (!queues.containsKey(queueName)) {
            throw new IllegalArgumentException("No queue named " + queueName);
        }
        return queues.get(queueName);
    }

    Optional<MockExchange> getExchange(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int messageCount(String queueName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long consumerCount(String queueName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MockNode restartDeliveryLoops() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close(MockConnection mockConnection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Configuration getConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
