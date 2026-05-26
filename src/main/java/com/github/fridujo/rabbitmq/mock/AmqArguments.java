package com.github.fridujo.rabbitmq.mock;

import static java.util.Collections.emptyMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

public class AmqArguments {

    public static final String DEAD_LETTER_EXCHANGE_KEY = "x-dead-letter-exchange";

    public static final String DEAD_LETTER_ROUTING_KEY_KEY = "x-dead-letter-routing-key";

    public static final String MESSAGE_TTL_KEY = "x-message-ttl";

    public static final String QUEUE_MAX_LENGTH_KEY = "x-max-length";

    public static final String QUEUE_MAX_LENGTH_BYTES_KEY = "x-max-length-bytes";

    public static final String OVERFLOW_KEY = "x-overflow";

    public static final String MAX_PRIORITY_KEY = "x-max-priority";

    private final String ALTERNATE_EXCHANGE_KEY = "alternate-exchange";

    private final Map<String, Object> arguments;

    public static AmqArguments empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AmqArguments(Map<String, Object> arguments) {
        this.arguments = arguments;
    }

    public Optional<ReceiverPointer> getAlternateExchange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ReceiverPointer> getDeadLetterExchange() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getDeadLetterRoutingKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Integer> queueLengthLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Integer> queueLengthBytesLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Overflow overflow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Long> getMessageTtlOfQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Short> queueMaxPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<Integer> positiveInteger(String key) {
        return Optional.ofNullable(arguments.get(key)).filter(aeObject -> aeObject instanceof Number).map(Number.class::cast).map(num -> num.intValue()).filter(i -> i > 0);
    }

    private Optional<String> string(String key) {
        return Optional.ofNullable(arguments.get(key)).filter(aeObject -> aeObject instanceof String).map(String.class::cast);
    }

    public enum Overflow {

        DROP_HEAD("drop-head"), REJECT_PUBLISH("reject-publish");

        private final String stringValue;

        Overflow(String stringValue) {
            this.stringValue = stringValue;
        }

        private static Optional<Overflow> parse(String value) {
            return Arrays.stream(values()).filter(v -> value.equals(v.stringValue)).findFirst();
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
