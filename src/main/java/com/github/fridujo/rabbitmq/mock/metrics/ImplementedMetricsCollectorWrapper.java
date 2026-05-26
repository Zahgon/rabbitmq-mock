package com.github.fridujo.rabbitmq.mock.metrics;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.MetricsCollector;
import com.rabbitmq.client.NoOpMetricsCollector;

public class ImplementedMetricsCollectorWrapper implements MetricsCollectorWrapper {

    private final ConnectionFactory connectionFactory;

    ImplementedMetricsCollectorWrapper(ConnectionFactory connectionFactory) {
        this.connectionFactory = connectionFactory;
        if (connectionFactory.getMetricsCollector() == null) {
            connectionFactory.setMetricsCollector(new NoOpMetricsCollector());
        }
    }

    private MetricsCollector mc() {
        return connectionFactory.getMetricsCollector();
    }

    @Override
    public void newConnection(Connection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void closeConnection(Connection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void newChannel(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void closeChannel(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void basicPublish(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void consumedMessage(Channel channel, long deliveryTag, boolean autoAck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void consumedMessage(Channel channel, long deliveryTag, String consumerTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void basicAck(Channel channel, long deliveryTag, boolean multiple) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void basicNack(Channel channel, long deliveryTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void basicReject(Channel channel, long deliveryTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void basicConsume(Channel channel, String consumerTag, boolean autoAck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void basicCancel(Channel channel, String consumerTag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
