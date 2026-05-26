package com.github.fridujo.rabbitmq.mock.configuration;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.Channel;
import com.github.fridujo.rabbitmq.mock.AmqArguments;
import com.github.fridujo.rabbitmq.mock.MockChannel;

public class QueueDeclarator {

    private final String queueName;

    private final Map<String, Object> queueArgs = new LinkedHashMap<>();

    private QueueDeclarator(String queueName) {
        this.queueName = queueName;
    }

    public static QueueDeclarator queue(String queueName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static QueueDeclarator dynamicQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueDeclarator withMessageTtl(long messageTtlInMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueDeclarator withDeadLetterExchange(String deadLetterExchange) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueDeclarator withDeadLetterRoutingKey(String deadLetterRoutingKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueDeclarator withMaxLength(int maxLength) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueDeclarator withMaxLengthBytes(int maxLengthBytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueDeclarator withOverflow(AmqArguments.Overflow overflow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueueDeclarator withMaxPriority(int maxPriority) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Queue.DeclareOk declare(Channel channel) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AMQP.Queue.DeclareOk declare(MockChannel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
