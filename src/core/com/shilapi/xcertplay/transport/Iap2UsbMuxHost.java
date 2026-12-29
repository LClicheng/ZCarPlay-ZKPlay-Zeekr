package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2UsbMuxHost.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 =2\u00020\u0001:\u0001=B-\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\u0005J\b\u0010%\u001a\u00020\tH\u0016J=\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b-J\u0015\u0010.\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u0012H\u0000¢\u0006\u0002\b0J\b\u00101\u001a\u00020\tH\u0002J\u0012\u00102\u001a\u0004\u0018\u0001032\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0018\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,H\u0002J\b\u00106\u001a\u00020\tH\u0002J\u0010\u00107\u001a\u00020\t2\u0006\u00108\u001a\u00020,H\u0002J\u0010\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0016H\u0002J\b\u0010;\u001a\u00020\u0011H\u0002J\b\u0010<\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost;", "Ljava/io/Closeable;", "pipe", "Lcom/shilapi/xcertplay/transport/Iap2UsbSession;", "readTimeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2UsbSession;JLkotlin/jvm/functions/Function1;)V", "stateLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeLock", "connections", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/transport/Iap2UsbMuxTcpConnection;", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "failure", "Lcom/shilapi/xcertplay/transport/IphoneUsbException;", "nextMuxSequence", "nextMuxAcknowledgement", "receivedFrames", "loggedControlFrames", "Ljava/util/concurrent/atomic/AtomicInteger;", "loggedLargeWrites", "nextSourcePort", "readerThread", "Ljava/lang/Thread;", "receiveFrames", "Lcom/shilapi/xcertplay/transport/UsbMuxFrameBuffer;", "connect", "destinationPort", "timeoutMillis", "close", "sendTcp", "sourcePort", "sequence", "acknowledgement", "flags", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sendTcp$shared", "removeConnection", "connection", "removeConnection$shared", "begin", "takeFrame", "Lcom/shilapi/xcertplay/transport/UsbMuxFrame;", "sendFrame", "protocol", "readerLoop", "dispatchTcp", "frame", "fail", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "allocateSourcePortLocked", "checkOpenLocked", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2UsbMuxHost implements java.io.Closeable {
    private static final long CLOSE_JOIN_MARGIN_MILLIS = 100;
    private static final long CONNECT_TIMEOUT_MILLIS = 5000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.Iap2UsbMuxHost.Companion INSTANCE = new com.shilapi.xcertplay.transport.Iap2UsbMuxHost.Companion(null);
    private static final int FIRST_SOURCE_PORT = 1;
    private static final long HANDSHAKE_TIMEOUT_MILLIS = 60000;
    public static final int LOCKDOWN_PORT = 62078;
    private static final int LOGGED_RX_FRAMES = 50;
    private static final int MAX_STALE_HANDSHAKE_FRAMES = 32;
    private static final int MUX_HEADER_BYTES = 16;
    private static final int MUX_MAGIC = -17958194;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    private static final int PROTOCOL_SETUP = 2;
    private static final int PROTOCOL_TCP = 6;
    private static final int PROTOCOL_VERSION = 0;
    private static final int SETUP_VALUE = 7;
    private static final int TCP_HEADER_BYTES = 20;
    private static final int TCP_SYN_FIN_RST = 7;
    private static final int TCP_WINDOW_FIELD = 512;
    private static final int USBMUX_VERSION = 2;
    private static final int VERSION_MESSAGE_BYTES = 20;
    private static final int WRITE_TIMEOUT_MILLIS = 2000;
    private boolean closed;
    private final java.util.Map<java.lang.Integer, com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection> connections;
    private com.shilapi.xcertplay.transport.IphoneUsbException failure;
    private final java.util.concurrent.atomic.AtomicInteger loggedControlFrames;
    private final java.util.concurrent.atomic.AtomicInteger loggedLargeWrites;
    private int nextMuxAcknowledgement;
    private int nextMuxSequence;
    private int nextSourcePort;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private final com.shilapi.xcertplay.transport.Iap2UsbSession pipe;
    private final long readTimeoutMillis;
    private java.lang.Thread readerThread;
    private final com.shilapi.xcertplay.transport.UsbMuxFrameBuffer receiveFrames;
    private int receivedFrames;
    private final java.lang.Object stateLock;
    private final java.lang.Object writeLock;

    public /* synthetic */ Iap2UsbMuxHost(com.shilapi.xcertplay.transport.Iap2UsbSession iap2UsbSession, long j, kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(iap2UsbSession, j, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Iap2UsbMuxHost(com.shilapi.xcertplay.transport.Iap2UsbSession iap2UsbSession, long j, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        this.pipe = iap2UsbSession;
        this.readTimeoutMillis = j;
        this.onDiagnostic = function1;
        this.stateLock = new java.lang.Object();
        this.writeLock = new java.lang.Object();
        this.connections = new java.util.LinkedHashMap();
        this.loggedControlFrames = new java.util.concurrent.atomic.AtomicInteger();
        this.loggedLargeWrites = new java.util.concurrent.atomic.AtomicInteger();
        this.nextSourcePort = 1;
        this.receiveFrames = new com.shilapi.xcertplay.transport.UsbMuxFrameBuffer(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2UsbMuxHost$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.Iap2UsbMuxHost.receiveFrames$lambda$1(this.f$0, (java.lang.String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit receiveFrames$lambda$1(com.shilapi.xcertplay.transport.Iap2UsbMuxHost iap2UsbMuxHost, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "line");
        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", str);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            iap2UsbMuxHost.onDiagnostic.invoke(str);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return kotlin.Unit.INSTANCE;
    }

    public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection connect$default(com.shilapi.xcertplay.transport.Iap2UsbMuxHost iap2UsbMuxHost, int i, long j, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = LOCKDOWN_PORT;
        }
        if ((i2 & 2) != 0) {
            j = 5000;
        }
        return iap2UsbMuxHost.connect(i, j);
    }

    public final com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection connect(int destinationPort, long timeoutMillis) throws com.shilapi.xcertplay.transport.IphoneUsbException {
        com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection iap2UsbMuxTcpConnection;
        if (1 > destinationPort || destinationPort >= 65536) {
            throw new java.lang.IllegalArgumentException("destinationPort must be a valid TCP port".toString());
        }
        if (timeoutMillis <= 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must be positive".toString());
        }
        synchronized (this.stateLock) {
            checkOpenLocked();
            int iFpAllocateOriginEpLocked = fpAllocateOriginEpLocked();
            iap2UsbMuxTcpConnection = new com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection(this, iFpAllocateOriginEpLocked, destinationPort);
            this.connections.put(java.lang.Integer.valueOf(iFpAllocateOriginEpLocked), iap2UsbMuxTcpConnection);
        }
        try {
            iap2UsbMuxTcpConnection.beginConnect$shared();
            if (iap2UsbMuxTcpConnection.awaitConnected$shared(timeoutMillis)) {
                return iap2UsbMuxTcpConnection;
            }
            iap2UsbMuxTcpConnection.abort$shared();
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("USBMUX TCP connection to port " + destinationPort + " timed out", null, 2, null);
        } catch (com.shilapi.xcertplay.transport.IphoneUsbException e) {
            removeConnection$shared(iap2UsbMuxTcpConnection);
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        java.lang.Thread thread;
        synchronized (this.stateLock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            java.util.List list = kotlin.collections.CollectionsKt.toList(this.connections.values());
            this.connections.clear();
            java.util.Iterator it = list.iterator();
            while (true) {
                thread = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection.closeFromHost$shared$default((com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection) it.next(), null, 1, null);
                }
            }
            this.pipe.close();
            if (this.readerThread != null) {
                java.lang.Thread threadCurrentThread = java.lang.Thread.currentThread();
                java.lang.Thread thread2 = this.readerThread;
                if (thread2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("readerThread");
                    thread2 = null;
                }
                if (threadCurrentThread != thread2) {
                    try {
                        java.lang.Thread thread3 = this.readerThread;
                        if (thread3 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("readerThread");
                        } else {
                            thread = thread3;
                        }
                        thread.join(this.readTimeoutMillis + 100);
                    } catch (java.lang.InterruptedException unused) {
                        java.lang.Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    public final void sendTcp$shared(int sourcePort, int destinationPort, int sequence, int acknowledgement, int flags, byte[] payload) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        if (payload.length > 512 && this.loggedLargeWrites.incrementAndGet() <= 50) {
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "usbmux TX source=" + sourcePort + " destination=" + destinationPort + " bytes=" + payload.length + " seq=" + sequence + " ack=" + acknowledgement);
        }
        byte[] bArr = new byte[payload.length + 20];
        com.shilapi.xcertplay.transport.Iap2UsbMuxHost.Companion companion = INSTANCE;
        companion.fpPlaceU16(bArr, 0, sourcePort);
        companion.fpPlaceU16(bArr, 2, destinationPort);
        companion.fpPlaceU32(bArr, 4, sequence);
        companion.fpPlaceU32(bArr, 8, acknowledgement);
        bArr[12] = 80;
        bArr[13] = (byte) flags;
        companion.fpPlaceU16(bArr, 14, 512);
        kotlin.collections.ArraysKt.copyInto$default(payload, bArr, 20, 0, 0, 12, (java.lang.Object) null);
        sendFrame(6, bArr);
    }

    public final void removeConnection$shared(com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection connection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(connection, "connection");
        synchronized (this.stateLock) {
            if (this.connections.get(java.lang.Integer.valueOf(connection.getSourcePort())) == connection) {
                this.connections.remove(java.lang.Integer.valueOf(connection.getSourcePort()));
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void begin() throws com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut, com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        byte[] bArr = new byte[20];
        com.shilapi.xcertplay.transport.Iap2UsbMuxHost.Companion companion = INSTANCE;
        companion.fpPlaceU32(bArr, 0, 0);
        companion.fpPlaceU32(bArr, 4, 20);
        companion.fpPlaceU32(bArr, 8, 2);
        this.pipe.write(bArr, com.shilapi.xcertplay.adb.LocalAdb.APPROVAL_TIMEOUT_MS);
        long jNanoTime = java.lang.System.nanoTime() + 60000000000L;
        int i = 0;
        while (true) {
            long jNanoTime2 = jNanoTime - java.lang.System.nanoTime();
            if (jNanoTime2 <= 0) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("Timed out waiting for the USBMUX version reply", null, 2, null);
            }
            com.shilapi.xcertplay.transport.UsbMuxFrame usbMuxFrameFpTakeSlice = fpTakeSlice((jNanoTime2 + 999999) / 1000000);
            if (usbMuxFrameFpTakeSlice == null) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.TimedOut("Timed out waiting for the USBMUX version reply", null, 2, null);
            }
            if (usbMuxFrameFpTakeSlice.getProtocol() != 0 || usbMuxFrameFpTakeSlice.getLength() != 20 || usbMuxFrameFpTakeSlice.fpFetchWord8() != 2) {
                if (usbMuxFrameFpTakeSlice.getProtocol() != 6 || (i = i + 1) > 32) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid USBMUX version reply: proto=" + usbMuxFrameFpTakeSlice.getProtocol() + " length=" + usbMuxFrameFpTakeSlice.getLength() + " version=" + usbMuxFrameFpTakeSlice.fpFetchWord8());
                }
                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "discarding stale usbmux TCP frame before version reply");
            } else {
                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "usbmux version accepted: " + usbMuxFrameFpTakeSlice.fpFetchWord8());
                sendFrame(2, new byte[]{7});
                java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.transport.Iap2UsbMuxHost$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.fpOpReaderLoop();
                    }
                }, "iap2-usbmux-reader");
                thread.setDaemon(true);
                thread.start();
                this.readerThread = thread;
                return;
            }
        }
    }

    private final com.shilapi.xcertplay.transport.UsbMuxFrame fpTakeSlice(long j) {
        long jNanoTime = java.lang.System.nanoTime() + (j * 1000000);
        while (true) {
            synchronized (this.stateLock) {
                if (this.closed) {
                    throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("USBMUX host is closed", null, 2, null);
                }
                com.shilapi.xcertplay.transport.UsbMuxFrame usbMuxFrameFpTakeSlice = this.receiveFrames.fpTakeSlice();
                if (usbMuxFrameFpTakeSlice != null) {
                    int i = this.receivedFrames + 1;
                    this.receivedFrames = i;
                    if (i <= 50) {
                        com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "usbmux rx proto=" + usbMuxFrameFpTakeSlice.getProtocol() + " length=" + usbMuxFrameFpTakeSlice.getLength() + " word8=0x" + kotlin.text.UStringsKt.toString-V7xB4Y4(kotlin.UInt.constructor-impl(usbMuxFrameFpTakeSlice.fpFetchWord8()), 16));
                    }
                    this.nextMuxAcknowledgement = usbMuxFrameFpTakeSlice.getSequence();
                    return usbMuxFrameFpTakeSlice;
                }
                long jNanoTime2 = jNanoTime - java.lang.System.nanoTime();
                if (jNanoTime2 <= 0) {
                    return null;
                }
                byte[] bArr = this.pipe.read((jNanoTime2 + 999999) / 1000000);
                if (bArr != null) {
                    synchronized (this.stateLock) {
                        this.receiveFrames.append(bArr);
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    }
                }
            }
        }
    }

    private final void sendFrame(int protocol, byte[] payload) {
        kotlin.Pair pair;
        synchronized (this.writeLock) {
            synchronized (this.stateLock) {
                checkOpenLocked();
                pair = kotlin.TuplesKt.to(java.lang.Integer.valueOf(this.nextMuxSequence), java.lang.Integer.valueOf(this.nextMuxAcknowledgement));
            }
            int length = payload.length + 16;
            byte[] bArr = new byte[length];
            com.shilapi.xcertplay.transport.Iap2UsbMuxHost.Companion companion = INSTANCE;
            companion.fpPlaceU32(bArr, 0, protocol);
            companion.fpPlaceU32(bArr, 4, length);
            companion.fpPlaceU32(bArr, 8, MUX_MAGIC);
            companion.fpPlaceU16(bArr, 12, ((java.lang.Number) pair.getFirst()).intValue());
            companion.fpPlaceU16(bArr, 14, ((java.lang.Number) pair.getSecond()).intValue());
            kotlin.collections.ArraysKt.copyInto$default(payload, bArr, 16, 0, 0, 12, (java.lang.Object) null);
            try {
                this.pipe.write(bArr, 2000);
                synchronized (this.stateLock) {
                    this.nextMuxSequence = (this.nextMuxSequence + 1) & 65535;
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            } catch (com.shilapi.xcertplay.transport.IphoneUsbException e) {
                fail(e);
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpReaderLoop() {
        while (true) {
            try {
                synchronized (this.stateLock) {
                    if (this.closed) {
                        return;
                    } else {
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    }
                }
                com.shilapi.xcertplay.transport.UsbMuxFrame usbMuxFrameFpTakeSlice = fpTakeSlice(this.readTimeoutMillis);
                if (usbMuxFrameFpTakeSlice != null && usbMuxFrameFpTakeSlice.getProtocol() == 6) {
                    fpRouteTcp(usbMuxFrameFpTakeSlice.getPayload());
                }
            } catch (com.shilapi.xcertplay.transport.IphoneUsbException e) {
                fail(e);
                return;
            } catch (java.lang.RuntimeException e2) {
                fail(new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("USBMUX reader failed", e2));
                return;
            }
        }
    }

    private final void fpRouteTcp(byte[] bArr) throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection iap2UsbMuxTcpConnection;
        int length = bArr.length;
        if (length < 20) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("USBMUX TCP frame is shorter than its header");
        }
        int i = ((bArr[12] >>> 4) & 15) * 4;
        if (i < 20 || i > length) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Invalid USBMUX TCP header length");
        }
        com.shilapi.xcertplay.transport.Iap2UsbMuxHost.Companion companion = INSTANCE;
        int iFpScanU16 = companion.fpScanU16(bArr, 2);
        if (length == i && ((bArr[13] & 7) != 0 || this.loggedControlFrames.incrementAndGet() <= 50)) {
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "usbmux TCP control destination=" + iFpScanU16 + " flags=" + (bArr[13] & 255) + " ack=" + companion.readU32(bArr, 8) + " window=" + companion.fpScanU16(bArr, 14));
        }
        synchronized (this.stateLock) {
            iap2UsbMuxTcpConnection = this.connections.get(java.lang.Integer.valueOf(iFpScanU16));
        }
        if (iap2UsbMuxTcpConnection == null) {
            return;
        }
        iap2UsbMuxTcpConnection.onPacket$shared(bArr[13] & 255, companion.readU32(bArr, 4), kotlin.collections.ArraysKt.copyOfRange(bArr, i, length));
    }

    private final void fail(com.shilapi.xcertplay.transport.IphoneUsbException error) {
        synchronized (this.stateLock) {
            if (this.closed) {
                return;
            }
            com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException = this.failure;
            if (iphoneUsbException == null) {
                iphoneUsbException = error;
            }
            this.failure = iphoneUsbException;
            this.closed = true;
            java.util.List list = kotlin.collections.CollectionsKt.toList(this.connections.values());
            this.connections.clear();
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                ((com.shilapi.xcertplay.transport.Iap2UsbMuxTcpConnection) it.next()).closeFromHost$shared(error);
            }
            this.pipe.close();
        }
    }

    private final int fpAllocateOriginEpLocked() throws com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable {
        for (int i = 0; i < 65535; i++) {
            int i2 = this.nextSourcePort;
            this.nextSourcePort = i2 == 65535 ? 1 : i2 + 1;
            if (!this.connections.containsKey(java.lang.Integer.valueOf(i2))) {
                return i2;
            }
        }
        throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("USBMUX has no free TCP source ports", null, 2, null);
    }

    private final void checkOpenLocked() throws com.shilapi.xcertplay.transport.IphoneUsbException {
        com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException = this.failure;
        if (iphoneUsbException != null) {
            throw iphoneUsbException;
        }
        if (this.closed) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("USBMUX host is closed", null, 2, null);
        }
    }

    /* JADX INFO: compiled from: Iap2UsbMuxHost.kt */
    @kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u000f2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 J \u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0002J \u0010(\u001a\u00020\"2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0002J\u0018\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0018\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LOCKDOWN_PORT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "LOGGED_RX_FRAMES", "PROTOCOL_VERSION", "PROTOCOL_SETUP", "PROTOCOL_TCP", "USBMUX_VERSION", "SETUP_VALUE", "MUX_MAGIC", "VERSION_MESSAGE_BYTES", "NANOS_PER_MILLISECOND", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MUX_HEADER_BYTES", "TCP_HEADER_BYTES", "TCP_SYN_FIN_RST", "TCP_WINDOW_FIELD", "FIRST_SOURCE_PORT", "HANDSHAKE_TIMEOUT_MILLIS", "MAX_STALE_HANDSHAKE_FRAMES", "CONNECT_TIMEOUT_MILLIS", "WRITE_TIMEOUT_MILLIS", "CLOSE_JOIN_MARGIN_MILLIS", "open", "Lcom/shilapi/xcertplay/transport/Iap2UsbMuxHost;", "pipe", "Lcom/shilapi/xcertplay/transport/Iap2UsbSession;", "readTimeoutMillis", "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "putU16", "target", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offset", "value", "putU32", "readU16", "source", "readU32", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2UsbMuxHost open$default(com.shilapi.xcertplay.transport.Iap2UsbMuxHost.Companion companion, com.shilapi.xcertplay.transport.Iap2UsbSession iap2UsbSession, long j, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
            if ((i & 2) != 0) {
                j = 1000;
            }
            if ((i & 4) != 0) {
                function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.Iap2UsbMuxHost$Companion$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.transport.Iap2UsbMuxHost.Companion.open$lambda$0((java.lang.String) obj2);
                    }
                };
            }
            return companion.open(iap2UsbSession, j, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit open$lambda$0(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return kotlin.Unit.INSTANCE;
        }

        public final com.shilapi.xcertplay.transport.Iap2UsbMuxHost open(com.shilapi.xcertplay.transport.Iap2UsbSession pipe, long readTimeoutMillis, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDiagnostic) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pipe, "pipe");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(onDiagnostic, "onDiagnostic");
            if (readTimeoutMillis <= 0) {
                throw new java.lang.IllegalArgumentException("readTimeoutMillis must be positive".toString());
            }
            com.shilapi.xcertplay.transport.Iap2UsbMuxHost iap2UsbMuxHost = new com.shilapi.xcertplay.transport.Iap2UsbMuxHost(pipe, readTimeoutMillis, onDiagnostic, null);
            try {
                iap2UsbMuxHost.begin();
                return iap2UsbMuxHost;
            } catch (java.lang.Throwable th) {
                iap2UsbMuxHost.close();
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void fpPlaceU16(byte[] bArr, int i, int i2) {
            bArr[i] = (byte) (i2 >>> 8);
            bArr[i + 1] = (byte) i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void fpPlaceU32(byte[] bArr, int i, int i2) {
            bArr[i] = (byte) (i2 >>> 24);
            bArr[i + 1] = (byte) (i2 >>> 16);
            bArr[i + 2] = (byte) (i2 >>> 8);
            bArr[i + 3] = (byte) i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int fpScanU16(byte[] bArr, int i) {
            return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int readU32(byte[] source, int offset) {
            return (source[offset + 3] & 255) | ((source[offset] & 255) << 24) | ((source[offset + 1] & 255) << 16) | ((source[offset + 2] & 255) << 8);
        }
    }
}
