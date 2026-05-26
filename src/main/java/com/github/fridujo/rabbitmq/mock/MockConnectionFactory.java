package com.github.fridujo.rabbitmq.mock;

import com.github.fridujo.rabbitmq.mock.metrics.MetricsCollectorWrapper;
import com.rabbitmq.client.AddressResolver;
import com.rabbitmq.client.ConnectionFactory;
import java.util.concurrent.ExecutorService;

public class MockConnectionFactory extends ConfigurableConnectionFactory<MockConnectionFactory> {

    public MockConnectionFactory() {
        setAutomaticRecoveryEnabled(false);
    }

    @Override
    public MockConnection newConnection(ExecutorService executor, AddressResolver addressResolver, String clientProvidedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MockConnection newConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
