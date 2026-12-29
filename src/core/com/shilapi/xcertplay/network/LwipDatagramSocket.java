package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipAirPlaySockets.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\tH\u0016J\b\u0010\u001b\u001a\u00020\u000bH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u000fH\u0016J\b\u0010\u001e\u001a\u00020\u000fH\u0016J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u000fH\u0016J\b\u0010!\u001a\u00020\u000fH\u0016J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\tH\u0016J\u0010\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\tH\u0016J\b\u0010'\u001a\u00020\tH\u0016J\u0010\u0010(\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\tH\u0016J\b\u0010)\u001a\u00020\tH\u0016J\b\u0010*\u001a\u00020\u0013H\u0016J\b\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/shilapi/xcertplay/network/LwipDatagramSocket;", "Ljava/net/DatagramSocket;", "bridge", "Lcom/shilapi/xcertplay/network/LwipNcmBridge;", "<init>", "(Lcom/shilapi/xcertplay/network/LwipNcmBridge;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "udpId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "boundAddress", "Ljava/net/InetAddress;", "boundPort", "soTimeoutMillis", "reuseAddr", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rxBufferBytes", "txBufferBytes", "bind", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "addr", "Ljava/net/SocketAddress;", "send", "p", "Ljava/net/DatagramPacket;", "receive", "getLocalPort", "getLocalAddress", "getLocalSocketAddress", "isBound", "isClosed", "setReuseAddress", "on", "getReuseAddress", "setSoTimeout", "timeout", "getSoTimeout", "setReceiveBufferSize", "size", "getReceiveBufferSize", "setSendBufferSize", "getSendBufferSize", "close", "requireActiveHandle", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LwipDatagramSocket extends java.net.DatagramSocket {
    private static final com.shilapi.xcertplay.network.LwipDatagramSocket.Companion Companion = new com.shilapi.xcertplay.network.LwipDatagramSocket.Companion(null);

    @java.lang.Deprecated
    public static final int DEFAULT_RX_BUFFER_BYTES = 524288;

    @java.lang.Deprecated
    public static final int DEFAULT_TX_BUFFER_BYTES = 262144;
    private volatile java.net.InetAddress boundAddress;
    private volatile int boundPort;
    private final com.shilapi.xcertplay.network.LwipNcmBridge bridge;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private volatile boolean reuseAddr;
    private volatile int rxBufferBytes;
    private volatile int soTimeoutMillis;
    private volatile int txBufferBytes;
    private volatile int udpId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LwipDatagramSocket(com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge) {
        super(new com.shilapi.xcertplay.network.NoOpDatagramSocketImpl());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lwipNcmBridge, "bridge");
        this.bridge = lwipNcmBridge;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.boundPort = -1;
        this.reuseAddr = true;
        this.rxBufferBytes = 524288;
        this.txBufferBytes = 262144;
    }

    @Override // java.net.DatagramSocket
    public void bind(java.net.SocketAddress addr) throws java.net.SocketException {
        if (this.closed.get()) {
            throw new java.net.SocketException("DatagramSocket is closed");
        }
        if (this.udpId != 0) {
            throw new java.net.SocketException("DatagramSocket is already bound");
        }
        byte[] address = null;
        java.net.InetSocketAddress inetSocketAddress = addr instanceof java.net.InetSocketAddress ? (java.net.InetSocketAddress) addr : null;
        if (inetSocketAddress == null) {
            inetSocketAddress = new java.net.InetSocketAddress(0);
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
        int iUdpOpen = this.bridge.getBackend().udpOpen(jFpRequireLiveProcess, address, inetSocketAddress.getPort());
        if (iUdpOpen == -8) {
            throw new java.net.BindException("lwIP UDP port " + inetSocketAddress.getPort() + " is already in use");
        }
        if (Integer.MIN_VALUE <= iUdpOpen && iUdpOpen < 1) {
            throw new java.net.SocketException("lwIP udpOpen failed (rc=" + iUdpOpen + ")");
        }
        int iUdpLocalPort = this.bridge.getBackend().udpLocalPort(jFpRequireLiveProcess, iUdpOpen);
        if (iUdpLocalPort <= 0) {
            this.bridge.getBackend().udpClose(jFpRequireLiveProcess, iUdpOpen);
            throw new java.net.SocketException("lwIP UDP local port unavailable (rc=" + iUdpLocalPort + ")");
        }
        this.udpId = iUdpOpen;
        java.net.Inet6Address address3 = inetSocketAddress.getAddress();
        if (address3 == null) {
            address3 = this.bridge.getLinkLocalAddress();
        }
        this.boundAddress = address3;
        this.boundPort = iUdpLocalPort;
    }

    @Override // java.net.DatagramSocket
    public void send(java.net.DatagramPacket p) throws java.io.IOException {
        int port;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p, "p");
        if (this.closed.get()) {
            throw new java.net.SocketException("DatagramSocket is closed");
        }
        if (this.udpId == 0) {
            bind(new java.net.InetSocketAddress(0));
        }
        java.net.InetAddress address = p.getAddress();
        if (address == null) {
            java.net.SocketAddress socketAddress = p.getSocketAddress();
            java.net.InetSocketAddress inetSocketAddress = socketAddress instanceof java.net.InetSocketAddress ? (java.net.InetSocketAddress) socketAddress : null;
            address = inetSocketAddress != null ? inetSocketAddress.getAddress() : null;
            if (address == null) {
                throw new java.lang.IllegalArgumentException("DatagramPacket destination address is missing");
            }
        }
        if (p.getPort() > 0) {
            port = p.getPort();
        } else {
            java.net.SocketAddress socketAddress2 = p.getSocketAddress();
            java.net.InetSocketAddress inetSocketAddress2 = socketAddress2 instanceof java.net.InetSocketAddress ? (java.net.InetSocketAddress) socketAddress2 : null;
            port = inetSocketAddress2 != null ? inetSocketAddress2.getPort() : -1;
        }
        int i = port;
        if (1 > i || i >= 65536) {
            throw new java.lang.IllegalArgumentException(("Invalid UDP destination port: " + i).toString());
        }
        long jFpRequireLiveProcess = fpRequireLiveProcess();
        com.shilapi.xcertplay.network.LwipBackend backend = this.bridge.getBackend();
        int i2 = this.udpId;
        byte[] address2 = address.getAddress();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(address2, "getAddress(...)");
        byte[] data = p.getData();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        int iUdpSend = backend.udpSend(jFpRequireLiveProcess, i2, address2, i, data, p.getOffset(), p.getLength());
        if (iUdpSend >= 0) {
            return;
        }
        throw new java.io.IOException("lwIP UDP send failed (rc=" + iUdpSend + ")");
    }

    @Override // java.net.DatagramSocket
    public void receive(java.net.DatagramPacket p) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p, "p");
        if (this.closed.get()) {
            throw new java.net.SocketException("DatagramSocket is closed");
        }
        if (this.udpId == 0) {
            bind(new java.net.InetSocketAddress(0));
        }
        long jFpRequireLiveProcess = fpRequireLiveProcess();
        byte[] bArr = new byte[19];
        int iCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost(p.getLength(), p.getData().length - p.getOffset());
        byte[] data = p.getOffset() == 0 ? p.getData() : new byte[iCoerceAtMost];
        com.shilapi.xcertplay.network.LwipBackend backend = this.bridge.getBackend();
        int i = this.udpId;
        kotlin.jvm.internal.Intrinsics.checkNotNull(data);
        int iUdpRecv = backend.udpRecv(jFpRequireLiveProcess, i, data, iCoerceAtMost, bArr, this.soTimeoutMillis);
        if (iUdpRecv < 0) {
            if (iUdpRecv == -2) {
                throw new java.net.SocketTimeoutException("lwIP UDP receive timed out");
            }
            if (iUdpRecv == -3) {
                throw new java.net.SocketException("DatagramSocket closed");
            }
            throw new java.io.IOException("lwIP UDP receive failed (rc=" + iUdpRecv + ")");
        }
        if (p.getOffset() != 0 && iUdpRecv > 0) {
            byte[] data2 = p.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(data2, "getData(...)");
            kotlin.collections.ArraysKt.copyInto(data, data2, p.getOffset(), 0, iUdpRecv);
        }
        int i2 = bArr[0] & 255;
        int i3 = ((bArr[1] & 255) << 8) | (bArr[2] & 255);
        p.setAddress(java.net.InetAddress.getByAddress(kotlin.collections.ArraysKt.copyOfRange(bArr, 3, (i2 != 4 ? 16 : 4) + 3)));
        p.setPort(i3);
        p.setLength(iUdpRecv);
    }

    @Override // java.net.DatagramSocket
    public int getLocalPort() {
        if (this.udpId != 0) {
            return this.boundPort;
        }
        return -1;
    }

    @Override // java.net.DatagramSocket
    public java.net.InetAddress getLocalAddress() {
        java.net.InetAddress inetAddress = this.boundAddress;
        return inetAddress == null ? this.bridge.getLinkLocalAddress() : inetAddress;
    }

    @Override // java.net.DatagramSocket
    public java.net.SocketAddress getLocalSocketAddress() {
        if (this.udpId == 0) {
            return null;
        }
        java.net.Inet6Address linkLocalAddress = this.boundAddress;
        if (linkLocalAddress == null) {
            linkLocalAddress = this.bridge.getLinkLocalAddress();
        }
        return new java.net.InetSocketAddress(linkLocalAddress, this.boundPort);
    }

    @Override // java.net.DatagramSocket
    public boolean isBound() {
        return this.udpId != 0;
    }

    @Override // java.net.DatagramSocket
    public boolean isClosed() {
        return this.closed.get();
    }

    @Override // java.net.DatagramSocket
    public void setReuseAddress(boolean on) {
        this.reuseAddr = on;
    }

    @Override // java.net.DatagramSocket
    public boolean getReuseAddress() {
        return this.reuseAddr;
    }

    @Override // java.net.DatagramSocket
    public void setSoTimeout(int timeout) {
        if (timeout < 0) {
            throw new java.lang.IllegalArgumentException("timeout < 0".toString());
        }
        this.soTimeoutMillis = timeout;
    }

    @Override // java.net.DatagramSocket
    public int getSoTimeout() {
        return this.soTimeoutMillis;
    }

    @Override // java.net.DatagramSocket
    public void setReceiveBufferSize(int size) {
        if (size <= 0) {
            throw new java.lang.IllegalArgumentException("size <= 0".toString());
        }
        this.rxBufferBytes = size;
    }

    @Override // java.net.DatagramSocket
    public int getReceiveBufferSize() {
        return this.rxBufferBytes;
    }

    @Override // java.net.DatagramSocket
    public void setSendBufferSize(int size) {
        if (size <= 0) {
            throw new java.lang.IllegalArgumentException("size <= 0".toString());
        }
        this.txBufferBytes = size;
    }

    @Override // java.net.DatagramSocket
    public int getSendBufferSize() {
        return this.txBufferBytes;
    }

    @Override // java.net.DatagramSocket, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            int i = this.udpId;
            long handle = this.bridge.getHandle();
            if (i == 0 || handle == 0) {
                return;
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.LwipDatagramSocket lwipDatagramSocket = this;
                this.bridge.getBackend().udpClose(handle, i);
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

    /* JADX INFO: compiled from: LwipAirPlaySockets.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipDatagramSocket$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT_RX_BUFFER_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEFAULT_TX_BUFFER_BYTES", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
