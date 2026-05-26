package com.github.fridujo.rabbitmq.mock.configuration;

import java.util.LinkedHashMap;
import java.util.Map;
import com.github.fridujo.rabbitmq.mock.exchange.MockExchangeCreator;
import com.github.fridujo.rabbitmq.mock.exchange.TypedMockExchangeCreator;

public class Configuration {

    private Map<String, MockExchangeCreator> additionalExchangeCreatorsByType = new LinkedHashMap<>();

    public Configuration registerAdditionalExchangeCreator(TypedMockExchangeCreator mockExchangeCreator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MockExchangeCreator getAdditionalExchangeByType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAdditionalExchangeRegisteredFor(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
