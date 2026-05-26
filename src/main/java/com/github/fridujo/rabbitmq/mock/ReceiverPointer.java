package com.github.fridujo.rabbitmq.mock;

import java.util.Objects;

public class ReceiverPointer {

    final Type type;

    final String name;

    public ReceiverPointer(Type type, String name) {
        this.type = type;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Type {

        QUEUE, EXCHANGE
    }
}
