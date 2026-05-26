package com.github.fridujo.rabbitmq.mock;

import java.util.Comparator;
import static java.lang.Math.min;

public class MessageComparator implements Comparator<Message> {

    private final AmqArguments queueArguments;

    public MessageComparator(AmqArguments queueArguments) {
        this.queueArguments = queueArguments;
    }

    @Override
    public int compare(Message m1, Message m2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
