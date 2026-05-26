package com.github.fridujo.rabbitmq.mock.exchange;

import java.util.Map;
import com.rabbitmq.client.AMQP;
import com.github.fridujo.rabbitmq.mock.MockNode;
import com.github.fridujo.rabbitmq.mock.ReceiverPointer;

public class MockDefaultExchange implements MockExchange {

    public static final String TYPE = "default";

    public static final String NAME = "";

    private final MockNode node;

    public MockDefaultExchange(MockNode mockNode) {
        this.node = mockNode;
    }

    @Override
    public boolean publish(String previousExchangeName, String routingKey, AMQP.BasicProperties props, byte[] body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void bind(ReceiverPointer receiver, String routingKey, Map<String, Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unbind(ReceiverPointer pointer, String routingKey, Map<String, Object> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReceiverPointer pointer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
