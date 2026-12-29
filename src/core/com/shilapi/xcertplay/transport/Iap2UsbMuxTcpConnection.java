package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2UsbMuxHost.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0013\u0018\u0000 12\u00020\u0001:\u00011B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0011H\u0016J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001aH\u0016J\r\u0010!\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\"J\u0015\u0010#\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u001fH\u0000¢\u0006\u0002\b$J\r\u0010%\u001a\u00020\u001aH\u0000¢\u0006\u0002\b&J\u0019\u0010'\u001a\u00020\u001a2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0002\b)J%\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0011H\u0000¢\u0006\u0002\b.J\u0010\u0010/\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u0005H\u0002J\b\u00100\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2UsbMuxTcpConnection;", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "host", "Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost;", "sourcePort", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "destinationPort", "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost;II)V", "getSourcePort$shared", "()I", "stateLock", "Ljava/lang/Object;", "writeLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "received", "Ljava/util/ArrayDeque;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nextSequence", "nextAcknowledgement", "connected", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closed", "failure", "Lcom/shilapi/xcertplay/transport/IphoneUsbException;", "send", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "data", "recv", "maxBytes", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "close", "beginConnect", "beginConnect$shared", "awaitConnected", "awaitConnected$shared", "abort", "abort$shared", "closeFromHost", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "closeFromHost$shared", "onPacket", "flags", "sequence", "payload", "onPacket$shared", "sendControl", "checkConnectedLocked", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2UsbMuxTcpConnection implements com.shilapi.xcertplay.transport.BlockingDuplexByteStream {
    private static final com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection.Companion Companion = new com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection.Companion(null);

    @java.lang.Deprecated
    public static final int MAX_SEND_PAYLOAD_BYTES = 16384;

    @java.lang.Deprecated
    public static final long NANOS_PER_MILLISECOND = 1000000;

    @java.lang.Deprecated
    public static final int TCP_ACK = 16;

    @java.lang.Deprecated
    public static final int TCP_FIN = 1;

    @java.lang.Deprecated
    public static final int TCP_RST = 4;

    @java.lang.Deprecated
    public static final int TCP_SYN = 2;
    private boolean closed;
    private boolean connected;
    private final int destinationPort;
    private com.shilapi.xcertplay.transport.IphoneUsbException failure;
    private final com.shilapi.xcertplay.transport.Iap2UsbMuxHost host;
    private int nextAcknowledgement;
    private int nextSequence;
    private final java.util.ArrayDeque<byte[]> received;
    private final int sourcePort;
    private final java.lang.Object stateLock;
    private final java.lang.Object writeLock;

    public Iap2UsbMuxTcpConnection(com.shilapi.xcertplay.transport.Iap2UsbMuxHost iap2UsbMuxHost, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2UsbMuxHost, "host");
        this.host = iap2UsbMuxHost;
        this.sourcePort = i;
        this.destinationPort = i2;
        this.stateLock = new java.lang.Object();
        this.writeLock = new java.lang.Object();
        this.received = new java.util.ArrayDeque<>();
    }

    /* JADX INFO: renamed from: getSourcePort$shared, reason: from getter */
    public final int getSourcePort() {
        return this.sourcePort;
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
    public void send(byte[] data) {
        kotlin.Pair pair;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        synchronized (this.stateLock) {
            fpAuditConnectedLocked();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        int i = 0;
        while (i < data.length) {
            int iMin = java.lang.Math.min(16384, data.length - i);
            int i2 = i + iMin;
            byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(data, i, i2);
            synchronized (this.writeLock) {
                synchronized (this.stateLock) {
                    fpAuditConnectedLocked();
                    pair = kotlin.TuplesKt.to(java.lang.Integer.valueOf(this.nextSequence), java.lang.Integer.valueOf(this.nextAcknowledgement));
                }
                this.host.sendTcp$shared(this.sourcePort, this.destinationPort, ((java.lang.Number) pair.getFirst()).intValue(), ((java.lang.Number) pair.getSecond()).intValue(), 16, bArrCopyOfRange);
                synchronized (this.stateLock) {
                    this.nextSequence += iMin;
                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                }
                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
            }
            i = i2;
        }
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
    public byte[] recv(int maxBytes, long timeoutMillis) {
        if (maxBytes <= 0) {
            throw new java.lang.IllegalArgumentException("maxBytes must be positive".toString());
        }
        if (timeoutMillis <= 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
        }
        long jNanoTime = java.lang.System.nanoTime() + (timeoutMillis * 1000000);
        synchronized (this.stateLock) {
            while (this.received.isEmpty() && !this.closed) {
                long jNanoTime2 = jNanoTime - java.lang.System.nanoTime();
                if (jNanoTime2 <= 0) {
                    return null;
                }
                try {
                    this.stateLock.wait(jNanoTime2 / 1000000, (int) (jNanoTime2 % 1000000));
                } catch (java.lang.InterruptedException unused) {
                    java.lang.Thread.currentThread().interrupt();
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Interrupted while waiting for USBMUX TCP data", null, 2, null);
                }
            }
            com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException = this.failure;
            if (iphoneUsbException != null) {
                throw iphoneUsbException;
            }
            if (this.received.isEmpty()) {
                return new byte[0];
            }
            byte[] bArrRemoveFirst = this.received.removeFirst();
            if (bArrRemoveFirst.length > maxBytes) {
                java.util.ArrayDeque<byte[]> arrayDeque = this.received;
                kotlin.jvm.internal.Intrinsics.checkNotNull(bArrRemoveFirst);
                arrayDeque.addFirst(kotlin.collections.ArraysKt.copyOfRange(bArrRemoveFirst, maxBytes, bArrRemoveFirst.length));
                bArrRemoveFirst = java.util.Arrays.copyOf(bArrRemoveFirst, maxBytes);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrRemoveFirst, "copyOf(...)");
            }
            return bArrRemoveFirst;
        }
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        kotlin.Pair pair;
        synchronized (this.stateLock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.stateLock.notifyAll();
            boolean z = this.connected;
            if (z) {
                try {
                    synchronized (this.writeLock) {
                        synchronized (this.stateLock) {
                            pair = kotlin.TuplesKt.to(java.lang.Integer.valueOf(this.nextSequence), java.lang.Integer.valueOf(this.nextAcknowledgement));
                        }
                        this.host.sendTcp$shared(this.sourcePort, this.destinationPort, ((java.lang.Number) pair.getFirst()).intValue(), ((java.lang.Number) pair.getSecond()).intValue(), 17, new byte[0]);
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    }
                } catch (com.shilapi.xcertplay.transport.IphoneUsbException unused) {
                }
            }
            this.host.removeConnection$shared(this);
        }
    }

    public final void beginConnect$shared() {
        sendControl(2);
    }

    public final boolean awaitConnected$shared(long timeoutMillis) {
        boolean z;
        boolean z2;
        long jNanoTime = java.lang.System.nanoTime() + (timeoutMillis * 1000000);
        synchronized (this.stateLock) {
            while (true) {
                z = this.connected;
                z2 = false;
                if (z || this.closed) {
                    break;
                }
                long jNanoTime2 = jNanoTime - java.lang.System.nanoTime();
                if (jNanoTime2 <= 0) {
                    return false;
                }
                try {
                    this.stateLock.wait(jNanoTime2 / 1000000, (int) (jNanoTime2 % 1000000));
                } catch (java.lang.InterruptedException unused) {
                    java.lang.Thread.currentThread().interrupt();
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Interrupted while connecting USBMUX TCP", null, 2, null);
                }
            }
            com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException = this.failure;
            if (iphoneUsbException != null) {
                throw iphoneUsbException;
            }
            if (z && !this.closed) {
                z2 = true;
            }
            return z2;
        }
    }

    public final void abort$shared() {
        synchronized (this.stateLock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.stateLock.notifyAll();
            try {
                sendControl(20);
            } catch (com.shilapi.xcertplay.transport.IphoneUsbException unused) {
            }
            this.host.removeConnection$shared(this);
        }
    }

    public static /* synthetic */ void closeFromHost$shared$default(com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection iap2UsbMuxTcpConnection, com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            iphoneUsbException = null;
        }
        iap2UsbMuxTcpConnection.closeFromHost$shared(iphoneUsbException);
    }

    public final void closeFromHost$shared(com.shilapi.xcertplay.transport.IphoneUsbException error) {
        synchronized (this.stateLock) {
            if (!this.closed) {
                if (error == null) {
                    error = this.failure;
                }
                this.failure = error;
                this.closed = true;
                this.stateLock.notifyAll();
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final void onPacket$shared(int flags, int sequence, byte[] payload) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        if ((flags & 4) != 0) {
            synchronized (this.stateLock) {
                this.failure = new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("USBMUX TCP connection was reset by the peer", null, 2, null);
                this.closed = true;
                this.stateLock.notifyAll();
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
            this.host.removeConnection$shared(this);
            return;
        }
        if ((flags & 2) != 0 && (flags & 16) != 0) {
            synchronized (this.stateLock) {
                if (this.closed) {
                    return;
                }
                this.nextSequence++;
                this.nextAcknowledgement = sequence + 1;
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                sendControl(16);
                synchronized (this.stateLock) {
                    if (!this.closed) {
                        this.connected = true;
                        this.stateLock.notifyAll();
                    }
                    kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
                }
                return;
            }
        }
        if (!(payload.length == 0)) {
            synchronized (this.stateLock) {
                if (this.closed) {
                    return;
                }
                this.nextAcknowledgement += payload.length;
                this.received.addLast(payload);
                this.stateLock.notifyAll();
                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                sendControl(16);
            }
        }
        if ((flags & 1) != 0) {
            synchronized (this.stateLock) {
                if (this.closed) {
                    return;
                }
                this.nextAcknowledgement++;
                kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
                sendControl(16);
                synchronized (this.stateLock) {
                    this.closed = true;
                    this.stateLock.notifyAll();
                    kotlin.Unit unit6 = kotlin.Unit.INSTANCE;
                }
                this.host.removeConnection$shared(this);
            }
        }
    }

    private final void sendControl(int flags) {
        kotlin.Pair pair;
        synchronized (this.writeLock) {
            synchronized (this.stateLock) {
                pair = kotlin.TuplesKt.to(java.lang.Integer.valueOf(this.nextSequence), java.lang.Integer.valueOf(this.nextAcknowledgement));
            }
            this.host.sendTcp$shared(this.sourcePort, this.destinationPort, ((java.lang.Number) pair.getFirst()).intValue(), ((java.lang.Number) pair.getSecond()).intValue(), flags, new byte[0]);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpAuditConnectedLocked() throws com.shilapi.xcertplay.transport.IphoneUsbException {
        com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException = this.failure;
        if (iphoneUsbException != null) {
            throw iphoneUsbException;
        }
        if (!this.connected || this.closed) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("USBMUX TCP connection is not open", null, 2, null);
        }
    }

    /* JADX INFO: compiled from: Iap2UsbMuxHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2UsbMuxTcpConnection$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TCP_FIN", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TCP_SYN", "TCP_RST", "TCP_ACK", "MAX_SEND_PAYLOAD_BYTES", "NANOS_PER_MILLISECOND", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
