package com.github.fridujo.rabbitmq.mock;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import com.github.fridujo.rabbitmq.mock.metrics.MetricsCollectorWrapper;
import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.AlreadyClosedException;
import com.rabbitmq.client.BlockedCallback;
import com.rabbitmq.client.BlockedListener;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ExceptionHandler;
import com.rabbitmq.client.ShutdownListener;
import com.rabbitmq.client.ShutdownSignalException;
import com.rabbitmq.client.UnblockedCallback;
import com.rabbitmq.client.impl.AMQConnection;
import com.rabbitmq.client.impl.DefaultExceptionHandler;
import com.rabbitmq.client.impl.LongStringHelper;
import com.rabbitmq.client.impl.Version;

public class MockConnection implements Connection {

    private final AtomicBoolean opened = new AtomicBoolean(true);

    private final AtomicInteger channelSequence = new AtomicInteger();

    private final MockNode mockNode;

    private final MetricsCollectorWrapper metricsCollectorWrapper;

    private final InetAddress address;

    private final DefaultExceptionHandler exceptionHandler = new DefaultExceptionHandler();

    private String id;

    public MockConnection(MockNode mockNode, MetricsCollectorWrapper metricsCollectorWrapper) {
        this.mockNode = mockNode.restartDeliveryLoops();
        this.metricsCollectorWrapper = metricsCollectorWrapper;
        this.address = new InetSocketAddress("127.0.0.1", 0).getAddress();
        this.metricsCollectorWrapper.newConnection(this);
    }

    @Override
    public InetAddress getAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getChannelMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getFrameMax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getHeartbeat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getClientProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getClientProvidedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Object> getServerProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MockChannel createChannel() throws AlreadyClosedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MockChannel createChannel(int channelNumber) throws AlreadyClosedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close(int closeCode, String closeMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close(int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close(int closeCode, String closeMessage, int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void abort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void abort(int closeCode, String closeMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void abort(int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void abort(int closeCode, String closeMessage, int timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addBlockedListener(BlockedListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BlockedListener addBlockedListener(BlockedCallback blockedCallback, UnblockedCallback unblockedCallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeBlockedListener(BlockedListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clearBlockedListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExceptionHandler getExceptionHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setId(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addShutdownListener(ShutdownListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeShutdownListener(ShutdownListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ShutdownSignalException getCloseReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
