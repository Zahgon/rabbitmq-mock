package com.github.fridujo.rabbitmq.mock.tool;

import java.util.function.Function;

public class Exceptions {

    public static void runAndEatExceptions(ThrowingRunnable throwingRunnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Exception> void runAndTransformExceptions(ThrowingRunnable throwingRunnable, Function<Exception, T> exceptionMapper) throws T {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface ThrowingRunnable {

        void run() throws Exception;
    }
}
