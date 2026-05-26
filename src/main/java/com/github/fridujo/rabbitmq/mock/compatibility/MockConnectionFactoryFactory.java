package com.github.fridujo.rabbitmq.mock.compatibility;

import static com.github.fridujo.rabbitmq.mock.tool.Classes.missingClass;
import com.github.fridujo.rabbitmq.mock.ConfigurableConnectionFactory;
import com.github.fridujo.rabbitmq.mock.MockConnectionFactory;
import com.rabbitmq.client.ConnectionFactory;

/**
 * Factory building a mock implementation of {@link ConnectionFactory} according to the
 * version of **amqp-client** present in the classpath.
 */
public class MockConnectionFactoryFactory {

    public static ConfigurableConnectionFactory<?> build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConfigurableConnectionFactory<?> build(ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
