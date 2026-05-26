package com.github.fridujo.rabbitmq.mock;

import java.io.IOException;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.ShutdownSignalException;
import com.rabbitmq.client.impl.AMQImpl;

public abstract class AmqpExceptions {

    public static IOException inequivalentExchangeRedeclare(Channel ref, String vhost, String exchangeName, String currentType, String receivedType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IOException exchangeNotFound(Channel ref, String vhost, String exchangeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IOException queueNotFound(Channel ref, String vhost, String queueName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
