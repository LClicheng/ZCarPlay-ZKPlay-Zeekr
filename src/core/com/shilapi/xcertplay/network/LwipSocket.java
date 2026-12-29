package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipAirPlaySockets.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000f*\u0002\u0017\u001a\b\u0000\u0018\u0000 ;2\u00020\u0001:\u0001;B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J\b\u0010!\u001a\u00020\u0007H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\b\u0010#\u001a\u00020\u0005H\u0016J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020%H\u0016J\b\u0010'\u001a\u00020\u0013H\u0016J\b\u0010(\u001a\u00020\u0013H\u0016J\b\u0010)\u001a\u00020\u0013H\u0016J\b\u0010*\u001a\u00020\u0013H\u0016J\b\u0010+\u001a\u00020\u0013H\u0016J\b\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020-H\u0016J\u0010\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020\u0013H\u0016J\b\u00101\u001a\u00020\u0013H\u0016J\u0010\u00102\u001a\u00020-2\u0006\u00100\u001a\u00020\u0013H\u0016J\b\u00103\u001a\u00020\u0013H\u0016J\u0018\u00104\u001a\u00020-2\u0006\u00100\u001a\u00020\u00132\u0006\u00105\u001a\u00020\u0005H\u0016J\b\u00106\u001a\u00020\u0005H\u0016J\u0010\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020\u0005H\u0016J\b\u00109\u001a\u00020\u0005H\u0016J\b\u0010:\u001a\u00020-H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001b¨\u0006<"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipSocket;", "Ljava/net/Socket;", "bridge", "Lcom/shilapi/xcertplay/network/LwipNcmBridge;", "connId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "localAddr", "Ljava/net/InetAddress;", "localPortNum", "remoteAddr", "remotePortNum", "<init>", "(Lcom/shilapi/xcertplay/network/LwipNcmBridge;ILjava/net/InetAddress;ILjava/net/InetAddress;I)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "inputShutdown", "outputShutdown", "soTimeoutMillis", "noDelay", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "keepAliveEnabled", "lingerSeconds", "input", "com/shilapi/xcertplay/network/LwipSocket$input$1", "Lcom/shilapi/xcertplay/network/LwipSocket$input$1;", "output", "com/shilapi/xcertplay/network/LwipSocket$output$1", "Lcom/shilapi/xcertplay/network/LwipSocket$output$1;", "getInputStream", "Ljava/io/InputStream;", "getOutputStream", "Ljava/io/OutputStream;", "getInetAddress", "getLocalAddress", "getPort", "getLocalPort", "getRemoteSocketAddress", "Ljava/net/SocketAddress;", "getLocalSocketAddress", "isConnected", "isBound", "isClosed", "isInputShutdown", "isOutputShutdown", "shutdownInput", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shutdownOutput", "setTcpNoDelay", "on", "getTcpNoDelay", "setKeepAlive", "getKeepAlive", "setSoLinger", "linger", "getSoLinger", "setSoTimeout", "timeout", "getSoTimeout", "close", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LwipSocket extends java.net.Socket {
    private static final com.shilapi.xcertplay.network.LwipSocket.Companion Companion = new com.shilapi.xcertplay.network.LwipSocket.Companion(null);

    @java.lang.Deprecated
    public static final int WRITE_TIMEOUT_MILLIS = 15000;
    private final com.shilapi.xcertplay.network.LwipNcmBridge bridge;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final int connId;
    private final com.shilapi.xcertplay.network.LwipSocket$input$1 input;
    private final java.util.concurrent.atomic.AtomicBoolean inputShutdown;
    private volatile boolean keepAliveEnabled;
    private volatile int lingerSeconds;
    private final java.net.InetAddress localAddr;
    private final int localPortNum;
    private volatile boolean noDelay;
    private final com.shilapi.xcertplay.network.LwipSocket$output$1 output;
    private final java.util.concurrent.atomic.AtomicBoolean outputShutdown;
    private final java.net.InetAddress remoteAddr;
    private final int remotePortNum;
    private volatile int soTimeoutMillis;

    @Override // java.net.Socket
    public boolean isBound() {
        return true;
    }

    @Override // java.net.Socket
    public boolean isConnected() {
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [com.shilapi.xcertplay.network.LwipSocket$input$1] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.shilapi.xcertplay.network.LwipSocket$output$1] */
    public LwipSocket(com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge, int i, java.net.InetAddress inetAddress, int i2, java.net.InetAddress inetAddress2, int i3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lwipNcmBridge, "bridge");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "localAddr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress2, "remoteAddr");
        this.bridge = lwipNcmBridge;
        this.connId = i;
        this.localAddr = inetAddress;
        this.localPortNum = i2;
        this.remoteAddr = inetAddress2;
        this.remotePortNum = i3;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.inputShutdown = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.outputShutdown = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.noDelay = true;
        this.keepAliveEnabled = true;
        this.lingerSeconds = -1;
        this.input = new java.io.InputStream() { // from class: com.shilapi.xcertplay.network.LwipSocket$input$1
            @Override // java.io.InputStream
            public int read() {
                byte[] bArr = new byte[1];
                if (read(bArr, 0, 1) <= 0) {
                    return -1;
                }
                return bArr[0] & 255;
            }

            @Override // java.io.InputStream
            public int read(byte[] b, int off, int len) throws java.io.IOException {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(b, "b");
                if (off < 0 || len < 0 || off + len > b.length) {
                    throw new java.lang.IndexOutOfBoundsException();
                }
                if (len == 0) {
                    return 0;
                }
                if (!this.this$0.closed.get()) {
                    if (this.this$0.inputShutdown.get()) {
                        return -1;
                    }
                    long handle = this.this$0.bridge.getHandle();
                    if (this.this$0.bridge.isOpen() && handle != 0) {
                        int iTcpRead = this.this$0.bridge.getBackend().tcpRead(handle, this.this$0.connId, b, off, len, this.this$0.soTimeoutMillis);
                        if (iTcpRead >= 0) {
                            return iTcpRead;
                        }
                        if (iTcpRead == -1) {
                            return -1;
                        }
                        if (iTcpRead == -2) {
                            throw new java.net.SocketTimeoutException("lwIP TCP read timed out");
                        }
                        if (iTcpRead == -3) {
                            if (this.this$0.closed.get()) {
                                throw new java.net.SocketException("Socket closed");
                            }
                            throw new java.io.IOException("lwIP TCP connection closed");
                        }
                        throw new java.io.IOException("lwIP TCP read failed (rc=" + iTcpRead + ")");
                    }
                    throw new java.net.SocketException("lwIP NCM session closed");
                }
                throw new java.net.SocketException("Socket is closed");
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.this$0.close();
            }
        };
        this.output = new java.io.OutputStream() { // from class: com.shilapi.xcertplay.network.LwipSocket$output$1
            private final java.lang.Object writeLock = new java.lang.Object();

            @Override // java.io.OutputStream, java.io.Flushable
            public void flush() {
            }

            @Override // java.io.OutputStream
            public void write(int b) {
                write(new byte[]{(byte) b}, 0, 1);
            }

            @Override // java.io.OutputStream
            public void write(byte[] b, int off, int len) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(b, "b");
                if (off < 0 || len < 0 || off + len > b.length) {
                    throw new java.lang.IndexOutOfBoundsException();
                }
                if (len == 0) {
                    return;
                }
                java.lang.Object obj = this.writeLock;
                com.shilapi.xcertplay.network.LwipSocket lwipSocket = this.this$0;
                synchronized (obj) {
                    if (!lwipSocket.closed.get() && !lwipSocket.outputShutdown.get()) {
                        long handle = lwipSocket.bridge.getHandle();
                        if (lwipSocket.bridge.isOpen() && handle != 0) {
                            int iTcpWrite = lwipSocket.bridge.getBackend().tcpWrite(handle, lwipSocket.connId, b, off, len, 15000);
                            if (iTcpWrite != len) {
                                if (iTcpWrite == -2) {
                                    throw new java.net.SocketTimeoutException("lwIP TCP write timed out");
                                }
                                throw new java.io.IOException("lwIP TCP write failed (rc=" + iTcpWrite + ")");
                            }
                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        } else {
                            throw new java.net.SocketException("lwIP NCM session closed");
                        }
                    } else {
                        throw new java.net.SocketException("Socket is closed");
                    }
                }
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                this.this$0.close();
            }
        };
    }

    @Override // java.net.Socket
    public java.io.InputStream getInputStream() {
        return this.input;
    }

    @Override // java.net.Socket
    public java.io.OutputStream getOutputStream() {
        return this.output;
    }

    @Override // java.net.Socket
    public java.net.InetAddress getInetAddress() {
        return this.remoteAddr;
    }

    @Override // java.net.Socket
    public java.net.InetAddress getLocalAddress() {
        return this.localAddr;
    }

    @Override // java.net.Socket
    public int getPort() {
        return this.remotePortNum;
    }

    @Override // java.net.Socket
    public int getLocalPort() {
        return this.localPortNum;
    }

    @Override // java.net.Socket
    public java.net.SocketAddress getRemoteSocketAddress() {
        return new java.net.InetSocketAddress(this.remoteAddr, this.remotePortNum);
    }

    @Override // java.net.Socket
    public java.net.SocketAddress getLocalSocketAddress() {
        return new java.net.InetSocketAddress(this.localAddr, this.localPortNum);
    }

    @Override // java.net.Socket
    public boolean isClosed() {
        return this.closed.get();
    }

    @Override // java.net.Socket
    public boolean isInputShutdown() {
        return this.inputShutdown.get();
    }

    @Override // java.net.Socket
    public boolean isOutputShutdown() {
        return this.outputShutdown.get();
    }

    @Override // java.net.Socket
    public void shutdownInput() {
        this.inputShutdown.set(true);
    }

    @Override // java.net.Socket
    public void shutdownOutput() {
        this.outputShutdown.set(true);
    }

    @Override // java.net.Socket
    public void setTcpNoDelay(boolean on) {
        this.noDelay = on;
        long handle = this.bridge.getHandle();
        if (this.closed.get() || handle == 0) {
            return;
        }
        this.bridge.getBackend().tcpConfigure(handle, this.connId, on ? 1 : 0, -1, -1);
    }

    @Override // java.net.Socket
    public boolean getTcpNoDelay() {
        return this.noDelay;
    }

    @Override // java.net.Socket
    public void setKeepAlive(boolean on) {
        this.keepAliveEnabled = on;
        long handle = this.bridge.getHandle();
        if (this.closed.get() || handle == 0) {
            return;
        }
        this.bridge.getBackend().tcpConfigure(handle, this.connId, -1, on ? 1 : 0, -1);
    }

    @Override // java.net.Socket
    public boolean getKeepAlive() {
        return this.keepAliveEnabled;
    }

    @Override // java.net.Socket
    public void setSoLinger(boolean on, int linger) {
        int i = 0;
        this.lingerSeconds = on ? kotlin.ranges.RangesKt.coerceAtLeast(linger, 0) : -1;
        long handle = this.bridge.getHandle();
        if (this.closed.get() || handle == 0) {
            return;
        }
        com.shilapi.xcertplay.network.LwipBackend backend = this.bridge.getBackend();
        int i2 = this.connId;
        if (on && linger == 0) {
            i = 1;
        }
        backend.tcpConfigure(handle, i2, -1, -1, i);
    }

    @Override // java.net.Socket
    public int getSoLinger() {
        return this.lingerSeconds;
    }

    @Override // java.net.Socket
    public void setSoTimeout(int timeout) {
        if (timeout < 0) {
            throw new java.lang.IllegalArgumentException("timeout < 0".toString());
        }
        this.soTimeoutMillis = timeout;
    }

    @Override // java.net.Socket
    public int getSoTimeout() {
        return this.soTimeoutMillis;
    }

    @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            long handle = this.bridge.getHandle();
            if (handle != 0) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.LwipSocket lwipSocket = this;
                    this.bridge.getBackend().tcpClose(handle, this.connId, this.lingerSeconds == 0);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
            }
        }
    }

    /* JADX INFO: compiled from: LwipAirPlaySockets.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipSocket$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "WRITE_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
