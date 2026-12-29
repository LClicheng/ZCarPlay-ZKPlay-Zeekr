package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: BluetoothRfcommDuplexStream.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 H2\u00020\u0001:\u0001HB'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tB'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\u000bJ\u0010\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0011H\u0016J\b\u0010)\u001a\u00020\u0007H\u0002J\u001a\u0010*\u001a\u0004\u0018\u00010\u00112\u0006\u0010+\u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u001bH\u0016J\b\u0010-\u001a\u00020\u0007H\u0016J\b\u0010.\u001a\u00020\u0007H\u0002J\u0012\u0010/\u001a\u0004\u0018\u00010\u00112\u0006\u0010+\u001a\u00020\u0013H\u0002J\u0010\u00100\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u0019H\u0002J/\u00102\u001a\u0002H3\"\b\b\u0000\u00103*\u0002042\u0006\u00105\u001a\u0002062\u000e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H308H\u0002¢\u0006\u0002\u00109J\u0010\u0010:\u001a\u00020\u00072\u0006\u0010;\u001a\u00020\u0019H\u0002J\u0010\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0006H\u0002J\u0010\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0006H\u0002J\n\u0010@\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010A\u001a\u00020\u0015H\u0002J\b\u0010B\u001a\u00020\u0015H\u0002J\b\u0010C\u001a\u00020\u0015H\u0002J\u0010\u0010D\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u001bH\u0002J\u001a\u0010E\u001a\u00020\u00192\b\u0010F\u001a\u0004\u0018\u00010\u00192\u0006\u0010G\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/shilapi/xcertplay/transport/BluetoothRfcommDuplexStream;", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "socket", "Lcom/shilapi/xcertplay/transport/BluetoothRfcommSocketAccess;", "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/transport/BluetoothRfcommSocketAccess;Lkotlin/jvm/functions/Function1;)V", "Landroid/bluetooth/BluetoothSocket;", "(Landroid/bluetooth/BluetoothSocket;Lkotlin/jvm/functions/Function1;)V", "lock", "Ljava/lang/Object;", "sendLock", "pending", "Ljava/util/ArrayDeque;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pendingBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "peerEnded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closed", "socketCloseStarted", "failure", "Ljava/io/IOException;", "readCalls", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "receivedBytes", "flushAllowed", "bytesReceived", "getBytesReceived", "()J", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "reader", "Ljava/lang/Thread;", "send", "data", "flushOutput", "recv", "maxBytes", "timeoutMillis", "close", "readLoop", "takePendingLocked", "fail", "io", "acquireStream", "T", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "operation", "Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Operation;", "acquire", "Lkotlin/Function0;", "(Lcom/shilapi/xcertplay/transport/BluetoothRfcommStreamException$Operation;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "reportFailure", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "reportReadTerminal", "result", "report", "message", "closeSocketOnce", "isClosed", "isStopping", "endedCleanly", "deadlineAfter", "combine", "first", "second", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothRfcommDuplexStream implements com.shilapi.xcertplay.transport.BlockingDuplexByteStream {
    private static final long CLOSE_JOIN_MILLIS = 1000;
    private static final com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream.Companion Companion = new com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream.Companion(null);
    private static final byte[] EMPTY = new byte[0];
    private static final int MAX_PENDING_BYTES = 65536;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    private static final int READ_CHUNK_BYTES = 8192;
    private boolean closed;
    private java.io.IOException failure;
    private boolean flushAllowed;
    private final java.io.InputStream input;
    private final java.lang.Object lock;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private final java.io.OutputStream output;
    private boolean peerEnded;
    private final java.util.ArrayDeque<byte[]> pending;
    private int pendingBytes;
    private long readCalls;
    private final java.lang.Thread reader;
    private long receivedBytes;
    private final java.lang.Object sendLock;
    private final com.shilapi.xcertplay.transport.BluetoothRfcommSocketAccess socket;
    private boolean socketCloseStarted;

    /* JADX WARN: Multi-variable type inference failed */
    public BluetoothRfcommDuplexStream(com.shilapi.xcertplay.transport.BluetoothRfcommSocketAccess bluetoothRfcommSocketAccess, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bluetoothRfcommSocketAccess, "socket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        this.socket = bluetoothRfcommSocketAccess;
        this.onDiagnostic = function1;
        this.lock = new java.lang.Object();
        this.sendLock = new java.lang.Object();
        this.pending = new java.util.ArrayDeque<>();
        this.flushAllowed = true;
        this.input = (java.io.InputStream) fpOpAcquireStream(com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation.INPUT_STREAM, new com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream$input$1(bluetoothRfcommSocketAccess));
        this.output = (java.io.OutputStream) fpOpAcquireStream(com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation.OUTPUT_STREAM, new com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream$output$1(bluetoothRfcommSocketAccess));
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpScanLoop();
            }
        }, "xcertplay-bluetooth-rfcomm-reader");
        thread.setDaemon(true);
        this.reader = thread;
        report("Bluetooth RFCOMM streams ready input=true output=true");
        thread.start();
    }

    public /* synthetic */ BluetoothRfcommDuplexStream(com.shilapi.xcertplay.transport.BluetoothRfcommSocketAccess bluetoothRfcommSocketAccess, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(bluetoothRfcommSocketAccess, (kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) ((i & 2) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream._init_$lambda$0((java.lang.String) obj);
            }
        } : function1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public /* synthetic */ BluetoothRfcommDuplexStream(android.bluetooth.BluetoothSocket bluetoothSocket, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(bluetoothSocket, (kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>) ((i & 2) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream._init_$lambda$1((java.lang.String) obj);
            }
        } : function1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$1(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BluetoothRfcommDuplexStream(final android.bluetooth.BluetoothSocket bluetoothSocket, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        this(new com.shilapi.xcertplay.transport.BluetoothRfcommSocketAccess() { // from class: com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStream.3
            @Override // com.shilapi.xcertplay.transport.BluetoothRfcommSocketAccess
            public java.io.InputStream inputStream() {
                return bluetoothSocket.getInputStream();
            }

            @Override // com.shilapi.xcertplay.transport.BluetoothRfcommSocketAccess
            public java.io.OutputStream outputStream() {
                return bluetoothSocket.getOutputStream();
            }

            @Override // com.shilapi.xcertplay.transport.BluetoothRfcommSocketAccess
            public void close() throws java.io.IOException {
                bluetoothSocket.close();
            }
        }, function1);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bluetoothSocket, "socket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
    }

    public final long fpFetchBytesReceived() {
        long j;
        synchronized (this.lock) {
            j = this.receivedBytes;
        }
        return j;
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
    public void send(byte[] data) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        synchronized (this.sendLock) {
            synchronized (this.lock) {
                java.io.IOException iOException = this.failure;
                if (iOException != null) {
                    throw iOException;
                }
                if (this.closed) {
                    throw new java.io.IOException("Bluetooth RFCOMM stream is closed");
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
            try {
                this.output.write(data);
                if (this.flushAllowed) {
                    fpDrainOut();
                }
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            } catch (java.lang.Exception e) {
                throw fail(new com.shilapi.xcertplay.transport.BluetoothRfcommStreamException(com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation.WRITE, com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason.WRITE_FAILED, e));
            }
        }
    }

    private final void fpDrainOut() throws java.io.IOException {
        try {
            this.output.flush();
        } catch (java.io.IOException e) {
            if (!com.shilapi.xcertplay.transport.BluetoothRfcommDuplexStreamKt.fpOpRefusedIoctl(e)) {
                throw e;
            }
            this.flushAllowed = false;
            report("Bluetooth RFCOMM flush refused by the head unit; sending without flush");
        }
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
    public byte[] recv(int maxBytes, long timeoutMillis) {
        if (maxBytes <= 0) {
            throw new java.lang.IllegalArgumentException("maxBytes must be positive".toString());
        }
        if (timeoutMillis < 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must not be negative".toString());
        }
        long jFpOpDeadlineAfter = fpOpDeadlineAfter(timeoutMillis);
        synchronized (this.lock) {
            while (true) {
                byte[] bArrFpTakeQueuedLocked = fpTakeQueuedLocked(maxBytes);
                if (bArrFpTakeQueuedLocked != null) {
                    return bArrFpTakeQueuedLocked;
                }
                java.io.IOException iOException = this.failure;
                if (iOException != null) {
                    throw iOException;
                }
                if (!this.peerEnded && !this.closed) {
                    long jNanoTime = jFpOpDeadlineAfter - java.lang.System.nanoTime();
                    if (jNanoTime <= 0) {
                        return null;
                    }
                    try {
                        this.lock.wait(jNanoTime / 1000000, (int) (jNanoTime % 1000000));
                    } catch (java.lang.InterruptedException unused) {
                        java.lang.Thread.currentThread().interrupt();
                        return null;
                    }
                }
                return EMPTY;
            }
        }
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws java.io.IOException {
        boolean z;
        synchronized (this.lock) {
            if (this.closed) {
                z = false;
            } else {
                z = true;
                this.closed = true;
                this.lock.notifyAll();
            }
        }
        if (z) {
            java.io.IOException iOExceptionFpShutPipeOnce = fpShutPipeOnce();
            java.lang.Thread threadCurrentThread = java.lang.Thread.currentThread();
            java.lang.Thread thread = this.reader;
            if (threadCurrentThread != thread) {
                try {
                    thread.join(1000L);
                } catch (java.lang.InterruptedException e) {
                    java.lang.Thread.currentThread().interrupt();
                    iOExceptionFpShutPipeOnce = combine(iOExceptionFpShutPipeOnce, new java.io.IOException("Interrupted while closing the Bluetooth RFCOMM reader", e));
                }
                if (this.reader.isAlive()) {
                    iOExceptionFpShutPipeOnce = combine(iOExceptionFpShutPipeOnce, new java.io.IOException("Bluetooth RFCOMM reader did not stop after close"));
                }
            }
            if (iOExceptionFpShutPipeOnce != null) {
                throw iOExceptionFpShutPipeOnce;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpScanLoop() {
        java.io.IOException bluetoothRfcommStreamException;
        java.io.IOException iOExceptionFpShutPipeOnce;
        boolean z;
        while (true) {
            try {
                try {
                    try {
                        synchronized (this.lock) {
                            while (true) {
                                z = this.closed;
                                if (z || this.failure != null || this.pendingBytes < 65536) {
                                    break;
                                } else {
                                    this.lock.wait();
                                }
                            }
                            if (z || this.failure != null) {
                                break;
                                break;
                            }
                            int iMin = java.lang.Math.min(8192, 65536 - this.pendingBytes);
                            byte[] bArrCopyOf = new byte[iMin];
                            this.readCalls++;
                            int i = this.input.read(bArrCopyOf);
                            if (i == -1) {
                                if (!fpVerifyStopping()) {
                                    fpDigestScanTerminal("ENDED");
                                }
                                synchronized (this.lock) {
                                    this.peerEnded = true;
                                    this.lock.notifyAll();
                                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                }
                                java.io.IOException iOExceptionFpShutPipeOnce2 = fpShutPipeOnce();
                                if (iOExceptionFpShutPipeOnce2 == null || isClosed() || fpOpEndedCleanly()) {
                                    return;
                                }
                                fail(iOExceptionFpShutPipeOnce2);
                                return;
                            }
                            if (i != 0) {
                                synchronized (this.lock) {
                                    if (!this.closed) {
                                        this.receivedBytes += (long) i;
                                        java.util.ArrayDeque<byte[]> arrayDeque = this.pending;
                                        if (i != iMin) {
                                            bArrCopyOf = java.util.Arrays.copyOf(bArrCopyOf, i);
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                                        }
                                        arrayDeque.addLast(bArrCopyOf);
                                        this.pendingBytes += i;
                                        this.lock.notifyAll();
                                        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                                    }
                                }
                                java.io.IOException iOExceptionFpShutPipeOnce3 = fpShutPipeOnce();
                                if (iOExceptionFpShutPipeOnce3 == null || isClosed() || fpOpEndedCleanly()) {
                                    return;
                                }
                                fail(iOExceptionFpShutPipeOnce3);
                                return;
                            }
                        }
                    } catch (java.io.IOException e) {
                        bluetoothRfcommStreamException = fpVerifyStopping() ? null : new com.shilapi.xcertplay.transport.BluetoothRfcommStreamException(com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation.READ, com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason.READ_FAILED, e);
                        if (bluetoothRfcommStreamException != null) {
                            fpDigestScanTerminal("FAILED");
                            fail(bluetoothRfcommStreamException);
                        }
                        iOExceptionFpShutPipeOnce = fpShutPipeOnce();
                        if (bluetoothRfcommStreamException != null || iOExceptionFpShutPipeOnce == null || isClosed() || fpOpEndedCleanly()) {
                            return;
                        }
                        fail(iOExceptionFpShutPipeOnce);
                        return;
                    }
                } catch (java.lang.InterruptedException e2) {
                    java.lang.Thread.currentThread().interrupt();
                    bluetoothRfcommStreamException = fpVerifyStopping() ? null : new java.io.IOException("Bluetooth RFCOMM reader was interrupted", e2);
                    if (bluetoothRfcommStreamException != null) {
                        fpDigestScanTerminal("FAILED");
                        fail(bluetoothRfcommStreamException);
                    }
                    iOExceptionFpShutPipeOnce = fpShutPipeOnce();
                    if (bluetoothRfcommStreamException != null || iOExceptionFpShutPipeOnce == null || isClosed() || fpOpEndedCleanly()) {
                        return;
                    }
                    fail(iOExceptionFpShutPipeOnce);
                    return;
                } catch (java.lang.Throwable th) {
                    bluetoothRfcommStreamException = fpVerifyStopping() ? null : new com.shilapi.xcertplay.transport.BluetoothRfcommStreamException(com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation.READ, com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason.READ_FAILED, th);
                    if (th instanceof java.lang.Error) {
                        throw th;
                    }
                    if (bluetoothRfcommStreamException != null) {
                        fpDigestScanTerminal("FAILED");
                        fail(bluetoothRfcommStreamException);
                    }
                    iOExceptionFpShutPipeOnce = fpShutPipeOnce();
                    if (bluetoothRfcommStreamException != null || iOExceptionFpShutPipeOnce == null || isClosed() || fpOpEndedCleanly()) {
                        return;
                    }
                    fail(iOExceptionFpShutPipeOnce);
                    return;
                }
            } catch (java.lang.Throwable th2) {
                if (0 != 0) {
                    fpDigestScanTerminal("FAILED");
                    fail(null);
                }
                java.io.IOException iOExceptionFpShutPipeOnce4 = fpShutPipeOnce();
                if (0 == 0 && iOExceptionFpShutPipeOnce4 != null && !isClosed() && !fpOpEndedCleanly()) {
                    fail(iOExceptionFpShutPipeOnce4);
                }
                throw th2;
            }
        }
        java.io.IOException iOExceptionFpShutPipeOnce5 = fpShutPipeOnce();
        if (iOExceptionFpShutPipeOnce5 == null || isClosed() || fpOpEndedCleanly()) {
            return;
        }
        fail(iOExceptionFpShutPipeOnce5);
    }

    private final byte[] fpTakeQueuedLocked(int i) {
        byte[] bArrPollFirst = this.pending.pollFirst();
        if (bArrPollFirst == null) {
            return null;
        }
        this.pendingBytes -= bArrPollFirst.length;
        if (bArrPollFirst.length <= i) {
            this.lock.notifyAll();
            return bArrPollFirst;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArrPollFirst, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArrPollFirst, i, bArrPollFirst.length);
        this.pending.addFirst(bArrCopyOfRange);
        this.pendingBytes += bArrCopyOfRange.length;
        this.lock.notifyAll();
        return bArrCopyOf;
    }

    private final java.io.IOException fail(java.io.IOException io) {
        synchronized (this.lock) {
            java.io.IOException iOException = this.failure;
            if (iOException != null) {
                return iOException;
            }
            if (this.closed) {
                return new java.io.IOException("Bluetooth RFCOMM stream is closed");
            }
            this.failure = io;
            this.lock.notifyAll();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            reportFailure(io);
            java.io.IOException iOExceptionFpShutPipeOnce = fpShutPipeOnce();
            if (iOExceptionFpShutPipeOnce != null && iOExceptionFpShutPipeOnce != io) {
                kotlin.ExceptionsKt.addSuppressed(io, iOExceptionFpShutPipeOnce);
            }
            return io;
        }
    }

    private final <T> T fpOpAcquireStream(com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation operation, kotlin.jvm.functions.Function0<? extends T> function0) throws com.shilapi.xcertplay.transport.BluetoothRfcommStreamException {
        com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Operation operation2;
        try {
            T t = (T) function0.invoke();
            if (t != null) {
                return t;
            }
            operation2 = operation;
            try {
                throw new com.shilapi.xcertplay.transport.BluetoothRfcommStreamException(operation2, com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason.STREAM_UNAVAILABLE, null, 4, null);
            } catch (java.lang.Throwable th) {
                th = th;
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
            operation2 = operation;
        }
        com.shilapi.xcertplay.transport.BluetoothRfcommStreamException bluetoothRfcommStreamException = th;
        com.shilapi.xcertplay.transport.BluetoothRfcommStreamException bluetoothRfcommStreamException2 = bluetoothRfcommStreamException instanceof com.shilapi.xcertplay.transport.BluetoothRfcommStreamException ? bluetoothRfcommStreamException : new com.shilapi.xcertplay.transport.BluetoothRfcommStreamException(operation2, com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason.STREAM_ACCESS_FAILED, bluetoothRfcommStreamException);
        reportFailure(bluetoothRfcommStreamException2);
        java.io.IOException iOExceptionFpShutPipeOnce = fpShutPipeOnce();
        if (iOExceptionFpShutPipeOnce != null) {
            bluetoothRfcommStreamException2.addSuppressed(iOExceptionFpShutPipeOnce);
        }
        if (bluetoothRfcommStreamException instanceof java.lang.Error) {
            throw bluetoothRfcommStreamException;
        }
        throw bluetoothRfcommStreamException2;
    }

    private final void reportFailure(java.io.IOException error) {
        java.lang.Object operation;
        java.lang.String simpleName;
        java.lang.Throwable cause;
        java.lang.Class<?> cls;
        java.lang.String simpleName2;
        java.lang.Class<?> cls2;
        com.shilapi.xcertplay.transport.BluetoothRfcommStreamException.Reason reason;
        com.shilapi.xcertplay.transport.BluetoothRfcommStreamException bluetoothRfcommStreamException = error instanceof com.shilapi.xcertplay.transport.BluetoothRfcommStreamException ? (com.shilapi.xcertplay.transport.BluetoothRfcommStreamException) error : null;
        java.lang.Object obj = "UNKNOWN";
        if (bluetoothRfcommStreamException == null || (operation = bluetoothRfcommStreamException.getOperation()) == null) {
            operation = "UNKNOWN";
        }
        if (bluetoothRfcommStreamException != null && (reason = bluetoothRfcommStreamException.getReason()) != null) {
            obj = reason;
        }
        java.lang.String simpleName3 = error.getClass().getSimpleName();
        java.lang.Throwable cause2 = error.getCause();
        java.lang.String str = "none";
        if (cause2 == null || (cls2 = cause2.getClass()) == null || (simpleName = cls2.getSimpleName()) == null) {
            simpleName = "none";
        }
        java.lang.Throwable cause3 = error.getCause();
        if (cause3 != null && (cause = cause3.getCause()) != null && (cls = cause.getClass()) != null && (simpleName2 = cls.getSimpleName()) != null) {
            str = simpleName2;
        }
        report("Bluetooth RFCOMM stream result=FAILED operation=" + operation + " reason=" + obj + " failureClass=" + simpleName3 + " causeClass=" + simpleName + " nestedCauseClass=" + str);
    }

    private final void fpDigestScanTerminal(java.lang.String str) {
        long j = this.receivedBytes;
        boolean z = j == 0;
        report("Bluetooth RFCOMM reader result=" + str + " beforeFirstByte=" + z + " readCalls=" + this.readCalls + " receivedBytes=" + j);
    }

    private final void report(java.lang.String message) {
        try {
            this.onDiagnostic.invoke(message);
        } catch (java.lang.Exception unused) {
        }
    }

    private final java.io.IOException fpShutPipeOnce() {
        synchronized (this.lock) {
            if (this.socketCloseStarted) {
                return null;
            }
            this.socketCloseStarted = true;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            try {
                this.socket.close();
                return null;
            } catch (java.lang.Throwable th) {
                if (th instanceof java.lang.Error) {
                    throw th;
                }
                return new java.io.IOException("Could not close the Bluetooth RFCOMM socket", th);
            }
        }
    }

    private final boolean isClosed() {
        boolean z;
        synchronized (this.lock) {
            z = this.closed;
        }
        return z;
    }

    private final boolean fpVerifyStopping() {
        boolean z;
        synchronized (this.lock) {
            z = this.closed || this.failure != null;
        }
        return z;
    }

    private final boolean fpOpEndedCleanly() {
        boolean z;
        synchronized (this.lock) {
            z = this.closed || this.peerEnded;
        }
        return z;
    }

    private final long fpOpDeadlineAfter(long j) {
        long jNanoTime = java.lang.System.nanoTime();
        long j2 = j * 1000000;
        if (Long.MAX_VALUE - jNanoTime < j2) {
            return Long.MAX_VALUE;
        }
        return jNanoTime + j2;
    }

    private final java.io.IOException combine(java.io.IOException first, java.io.IOException second) {
        if (first == null) {
            return second;
        }
        if (first != second) {
            kotlin.ExceptionsKt.addSuppressed(first, second);
        }
        return first;
    }

    /* JADX INFO: compiled from: BluetoothRfcommDuplexStream.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/BluetoothRfcommDuplexStream$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "READ_CHUNK_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_PENDING_BYTES", "CLOSE_JOIN_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "NANOS_PER_MILLISECOND", "EMPTY", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
