package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipAirPlaySockets.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0018\u001a\u00020\tH\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001a\u001a\u00020\u000fH\u0016J\b\u0010\u001b\u001a\u00020\u000fH\u0016J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\tH\u0016J\b\u0010\u001e\u001a\u00020\tH\u0016J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u000fH\u0016J\b\u0010!\u001a\u00020\u000fH\u0016J\b\u0010\"\u001a\u00020\u0011H\u0016J\b\u0010#\u001a\u00020$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipServerSocket;", "Ljava/net/ServerSocket;", "bridge", "Lcom/shilapi/xcertplay/network/LwipNcmBridge;", "<init>", "(Lcom/shilapi/xcertplay/network/LwipNcmBridge;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "listenerId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "boundAddress", "Ljava/net/InetAddress;", "boundPort", "soTimeoutMillis", "reuseAddr", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bind", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "endpoint", "Ljava/net/SocketAddress;", "backlog", "accept", "Ljava/net/Socket;", "getInetAddress", "getLocalPort", "getLocalSocketAddress", "isBound", "isClosed", "setSoTimeout", "timeout", "getSoTimeout", "setReuseAddress", "on", "getReuseAddress", "close", "requireActiveHandle", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LwipServerSocket extends java.net.ServerSocket {
    private volatile java.net.InetAddress boundAddress;
    private volatile int boundPort;
    private final com.shilapi.xcertplay.network.LwipNcmBridge bridge;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private volatile int listenerId;
    private volatile boolean reuseAddr;
    private volatile int soTimeoutMillis;

    public LwipServerSocket(com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lwipNcmBridge, "bridge");
        this.bridge = lwipNcmBridge;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.boundPort = -1;
        this.reuseAddr = true;
    }

    @Override // java.net.ServerSocket
    public void bind(java.net.SocketAddress endpoint) throws java.net.SocketException {
        bind(endpoint, 50);
    }

    @Override // java.net.ServerSocket
    public void bind(java.net.SocketAddress endpoint, int backlog) throws java.net.SocketException {
        if (this.closed.get()) {
            throw new java.net.SocketException("ServerSocket is closed");
        }
        if (this.listenerId != 0) {
            throw new java.net.SocketException("ServerSocket is already bound");
        }
        byte[] address = null;
        java.net.InetSocketAddress inetSocketAddress = endpoint instanceof java.net.InetSocketAddress ? (java.net.InetSocketAddress) endpoint : null;
        if (inetSocketAddress == null) {
            inetSocketAddress = new java.net.InetSocketAddress(this.bridge.getLinkLocalAddress(), 0);
        }
        long jFpRequireLiveProcess = fpRequireLiveProcess();
        java.net.InetAddress address2 = inetSocketAddress.getAddress();
        if (address2 != null) {
            if (address2.isAnyLocalAddress()) {
                address2 = null;
            }
            if (address2 != null) {
                address = address2.getAddress();
            }
        }
        int iTcpListen = this.bridge.getBackend().tcpListen(jFpRequireLiveProcess, address, inetSocketAddress.getPort(), backlog);
        if (iTcpListen == -8) {
            throw new java.net.BindException("lwIP TCP port " + inetSocketAddress.getPort() + " is already in use");
        }
        if (Integer.MIN_VALUE <= iTcpListen && iTcpListen < 1) {
            throw new java.net.SocketException("lwIP tcpListen failed (rc=" + iTcpListen + ")");
        }
        int iTcpListenerPort = this.bridge.getBackend().tcpListenerPort(jFpRequireLiveProcess, iTcpListen);
        if (iTcpListenerPort <= 0) {
            this.bridge.getBackend().tcpCloseListener(jFpRequireLiveProcess, iTcpListen);
            throw new java.net.SocketException("lwIP listener port unavailable (rc=" + iTcpListenerPort + ")");
        }
        this.listenerId = iTcpListen;
        java.net.Inet6Address address3 = inetSocketAddress.getAddress();
        if (address3 == null) {
            address3 = this.bridge.getLinkLocalAddress();
        }
        this.boundAddress = address3;
        this.boundPort = iTcpListenerPort;
    }

    @Override // java.net.ServerSocket
    public java.net.Socket accept() throws java.io.IOException {
        if (this.closed.get()) {
            throw new java.net.SocketException("ServerSocket is closed");
        }
        int i = this.listenerId;
        if (i == 0) {
            throw new java.net.SocketException("ServerSocket is not bound");
        }
        byte[] bArr = new byte[37];
        int iTcpAccept = this.bridge.getBackend().tcpAccept(fpRequireLiveProcess(), i, bArr, this.soTimeoutMillis);
        if (iTcpAccept == -2) {
            throw new java.net.SocketTimeoutException("lwIP accept timed out");
        }
        if (iTcpAccept == -3) {
            throw new java.net.SocketException("ServerSocket closed");
        }
        if (Integer.MIN_VALUE <= iTcpAccept && iTcpAccept < 1) {
            throw new java.io.IOException("lwIP accept failed (rc=" + iTcpAccept + ")");
        }
        int i2 = bArr[0] & 255;
        int i3 = ((bArr[1] & 255) << 8) | (bArr[2] & 255);
        int i4 = ((bArr[3] & 255) << 8) | (bArr[4] & 255);
        int i5 = i2 != 4 ? 16 : 4;
        java.net.Inet6Address byAddress = java.net.InetAddress.getByAddress(kotlin.collections.ArraysKt.copyOfRange(bArr, 5, i5 + 5));
        java.net.InetAddress byAddress2 = java.net.InetAddress.getByAddress(kotlin.collections.ArraysKt.copyOfRange(bArr, 21, i5 + 21));
        com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge = this.bridge;
        if (byAddress.isAnyLocalAddress()) {
            byAddress = this.bridge.getLinkLocalAddress();
        }
        java.net.InetAddress inetAddress = byAddress;
        kotlin.jvm.internal.Intrinsics.checkNotNull(inetAddress);
        kotlin.jvm.internal.Intrinsics.checkNotNull(byAddress2);
        return new com.shilapi.xcertplay.network.LwipSocket(lwipNcmBridge, iTcpAccept, inetAddress, i3, byAddress2, i4);
    }

    @Override // java.net.ServerSocket
    public java.net.InetAddress getInetAddress() {
        return this.boundAddress;
    }

    @Override // java.net.ServerSocket
    public int getLocalPort() {
        if (this.listenerId != 0) {
            return this.boundPort;
        }
        return -1;
    }

    @Override // java.net.ServerSocket
    public java.net.SocketAddress getLocalSocketAddress() {
        if (this.listenerId == 0) {
            return null;
        }
        java.net.Inet6Address linkLocalAddress = this.boundAddress;
        if (linkLocalAddress == null) {
            linkLocalAddress = this.bridge.getLinkLocalAddress();
        }
        return new java.net.InetSocketAddress(linkLocalAddress, this.boundPort);
    }

    @Override // java.net.ServerSocket
    public boolean isBound() {
        return this.listenerId != 0;
    }

    @Override // java.net.ServerSocket
    public boolean isClosed() {
        return this.closed.get();
    }

    @Override // java.net.ServerSocket
    public void setSoTimeout(int timeout) {
        if (timeout < 0) {
            throw new java.lang.IllegalArgumentException("timeout < 0".toString());
        }
        this.soTimeoutMillis = timeout;
    }

    @Override // java.net.ServerSocket
    public int getSoTimeout() {
        return this.soTimeoutMillis;
    }

    @Override // java.net.ServerSocket
    public void setReuseAddress(boolean on) {
        this.reuseAddr = on;
    }

    @Override // java.net.ServerSocket
    public boolean getReuseAddress() {
        return this.reuseAddr;
    }

    @Override // java.net.ServerSocket, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            int i = this.listenerId;
            long handle = this.bridge.getHandle();
            if (i == 0 || handle == 0) {
                return;
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.LwipServerSocket lwipServerSocket = this;
                this.bridge.getBackend().tcpCloseListener(handle, i);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }

    private final long fpRequireLiveProcess() throws java.net.SocketException {
        long handle = this.bridge.getHandle();
        if (!this.bridge.isOpen() || handle == 0) {
            throw new java.net.SocketException("lwIP NCM session is closed");
        }
        return handle;
    }
}
