package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: ScreenStream.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\u00020\u0001:\u000212B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001cJ\b\u0010\u001d\u001a\u00020\tH\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J\u0010\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0014H\u0002J8\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0002J \u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/shilapi/xcertplay/airplay/ScreenStream;", "Ljava/io/Closeable;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expectedPeer", "Ljava/net/InetAddress;", "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([BLjava/net/InetAddress;Lkotlin/jvm/functions/Function1;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frameCounter", "Ljava/util/concurrent/atomic/AtomicLong;", "firstFrameLogged", "server", "Ljava/net/ServerSocket;", "socket", "Ljava/net/Socket;", "thread", "Ljava/lang/Thread;", "listener", "Lcom/shilapi/xcertplay/airplay/ScreenStream$Listener;", "listen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "close", "accept", "bound", "run", "sock", "onMessage", "header", "body", "bodySize", "nonceScratch", "stats", "Lcom/shilapi/xcertplay/airplay/StreamReceiveStats;", "arrivalNanos", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readFullyInto", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "input", "Ljava/io/InputStream;", "output", "length", "Listener", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenStream implements java.io.Closeable {
    private static final com.shilapi.xcertplay.airplay.ScreenStream.Companion Companion = new com.shilapi.xcertplay.airplay.ScreenStream.Companion(null);

    @java.lang.Deprecated
    public static final int HEADER_LEN = 128;

    @java.lang.Deprecated
    public static final int INITIAL_BODY_SCRATCH_BYTES = 65536;

    @java.lang.Deprecated
    public static final int MAX_BODY = 8388608;

    @java.lang.Deprecated
    public static final int MAX_RETAINED_BODY_SCRATCH_BYTES = 524288;

    @java.lang.Deprecated
    public static final int OPCODE_OFFSET = 4;

    @java.lang.Deprecated
    public static final int OP_VIDEO_CONFIG = 1;

    @java.lang.Deprecated
    public static final int OP_VIDEO_FRAME = 0;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "xcertplay-usb";

    @java.lang.Deprecated
    public static final int VIDEO_SOCKET_RECEIVE_BUFFER_BYTES = 1048576;

    @java.lang.Deprecated
    public static final int VIDEO_STREAM_BUFFER_BYTES = 65536;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final java.net.InetAddress expectedPeer;
    private final java.util.concurrent.atomic.AtomicBoolean firstFrameLogged;
    private final java.util.concurrent.atomic.AtomicLong frameCounter;
    private final byte[] key;
    private volatile com.shilapi.xcertplay.airplay.ScreenStream.Listener listener;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private java.net.ServerSocket server;
    private java.net.Socket socket;
    private java.lang.Thread thread;

    /* JADX WARN: Multi-variable type inference failed */
    public ScreenStream(byte[] bArr, java.net.InetAddress inetAddress, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "expectedPeer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        this.key = bArr;
        this.expectedPeer = inetAddress;
        this.onDiagnostic = function1;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.frameCounter = new java.util.concurrent.atomic.AtomicLong(0L);
        this.firstFrameLogged = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.listener = new com.shilapi.xcertplay.airplay.ScreenStream.Listener() { // from class: com.shilapi.xcertplay.airplay.ScreenStream$listener$1
            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onClosed(java.lang.Throwable th) {
                super.onClosed(th);
            }

            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onCodec(com.shilapi.xcertplay.airplay.VideoCodec videoCodec) {
                super.onCodec(videoCodec);
            }

            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onConfig(byte[] bArr2) {
                super.onConfig(bArr2);
            }

            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onFrame(byte[] bArr2) {
                super.onFrame(bArr2);
            }

            @Override // com.shilapi.xcertplay.airplay.ScreenStream.Listener
            public void onFrame(byte[] bArr2, long j, long j2) {
                super.onFrame(bArr2, j, j2);
            }
        };
    }

    public /* synthetic */ ScreenStream(byte[] bArr, java.net.InetAddress inetAddress, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, inetAddress, (i & 4) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.ScreenStream$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.ScreenStream._init_$lambda$0((java.lang.String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ScreenStream.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/airplay/ScreenStream$Listener;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onCodec", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "codec", "Lcom/shilapi/xcertplay/airplay/VideoCodec;", "onConfig", "codecData", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onFrame", "naluBytes", "senderNanos", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arrivalNanos", "onClosed", "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        default void onClosed(java.lang.Throwable cause) {
        }

        default void onCodec(com.shilapi.xcertplay.airplay.VideoCodec codec) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
        }

        default void onConfig(byte[] codecData) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codecData, "codecData");
        }

        default void onFrame(byte[] naluBytes) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
        }

        /* JADX INFO: compiled from: ScreenStream.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @java.lang.Deprecated
            public static void fpOpOnCodec(com.shilapi.xcertplay.airplay.ScreenStream.Listener listener, com.shilapi.xcertplay.airplay.VideoCodec videoCodec) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(videoCodec, "codec");
                com.shilapi.xcertplay.airplay.ScreenStream.Listener.super.onCodec(videoCodec);
            }

            @java.lang.Deprecated
            public static void onConfig(com.shilapi.xcertplay.airplay.ScreenStream.Listener listener, byte[] bArr) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "codecData");
                com.shilapi.xcertplay.airplay.ScreenStream.Listener.super.onConfig(bArr);
            }

            @java.lang.Deprecated
            public static void onFrame(com.shilapi.xcertplay.airplay.ScreenStream.Listener listener, byte[] bArr) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "naluBytes");
                com.shilapi.xcertplay.airplay.ScreenStream.Listener.super.onFrame(bArr);
            }

            @java.lang.Deprecated
            public static void onFrame(com.shilapi.xcertplay.airplay.ScreenStream.Listener listener, byte[] bArr, long j, long j2) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "naluBytes");
                com.shilapi.xcertplay.airplay.ScreenStream.Listener.super.onFrame(bArr, j, j2);
            }

            @java.lang.Deprecated
            public static void onClosed(com.shilapi.xcertplay.airplay.ScreenStream.Listener listener, java.lang.Throwable th) {
                com.shilapi.xcertplay.airplay.ScreenStream.Listener.super.onClosed(th);
            }
        }

        default void onFrame(byte[] naluBytes, long senderNanos, long arrivalNanos) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(naluBytes, "naluBytes");
            onFrame(naluBytes);
        }
    }

    public static /* synthetic */ int listen$default(com.shilapi.xcertplay.airplay.ScreenStream screenStream, com.shilapi.xcertplay.airplay.ScreenStream.Listener listener, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            airPlayNetworkStack = com.shilapi.xcertplay.airplay.AirPlayNetworkStack.INSTANCE.fpFetchSys();
        }
        return screenStream.listen(listener, airPlayNetworkStack);
    }

    public final int listen(com.shilapi.xcertplay.airplay.ScreenStream.Listener listener, com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkStack, "networkStack");
        this.listener = listener;
        final java.net.ServerSocket serverSocketOpenServerSocket$default = com.shilapi.xcertplay.airplay.AirPlayNetworkStack.openServerSocket$default(networkStack, java.net.InetAddress.getByName("::"), 0, 0, 4, null);
        this.server = serverSocketOpenServerSocket$default;
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.ScreenStream$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws java.lang.Throwable {
                this.f$0.accept(serverSocketOpenServerSocket$default);
            }
        }, "airplay-screen");
        thread.setDaemon(true);
        thread.start();
        this.thread = thread;
        return serverSocketOpenServerSocket$default.getLocalPort();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(this.socket);
            com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(this.server);
            java.lang.Thread thread = this.thread;
            if (thread != null) {
                thread.interrupt();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void accept(java.net.ServerSocket bound) throws java.lang.Throwable {
        try {
            java.net.Socket socketFpOpAcceptFrom = com.shilapi.xcertplay.airplay.AirPlayTcpAcceptedKt.fpOpAcceptFrom(bound, this.expectedPeer, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.ScreenStream$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.airplay.ScreenStream.accept$lambda$3(this.f$0, (java.net.InetAddress) obj);
                }
            });
            this.socket = socketFpOpAcceptFrom;
            run(socketFpOpAcceptFrom);
        } catch (java.lang.Exception e) {
            if (this.closed.get()) {
                return;
            }
            this.listener.onClosed(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit accept$lambda$3(com.shilapi.xcertplay.airplay.ScreenStream screenStream, java.net.InetAddress inetAddress) {
        screenStream.onDiagnostic.invoke("Video: rejected sender outside the control session");
        return kotlin.Unit.INSTANCE;
    }

    private final void run(java.net.Socket sock) throws java.lang.Throwable {
        int iFpScanU32Le;
        byte[] bArr;
        byte[] bArr2;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.airplay.ScreenStream screenStream = this;
            android.os.Process.setThreadPriority(-8);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.airplay.ScreenStream screenStream2 = this;
            sock.setTcpNoDelay(true);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.airplay.ScreenStream screenStream3 = this;
            sock.setReceiveBufferSize(1048576);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats = new com.shilapi.xcertplay.airplay.StreamReceiveStats("video", this.onDiagnostic, null, 4, null);
        try {
            try {
                java.io.BufferedInputStream bufferedInputStream = new java.io.BufferedInputStream(sock.getInputStream(), 65536);
                byte[] bArr3 = new byte[128];
                byte[] bArr4 = new byte[65536];
                byte[] bArr5 = new byte[12];
                while (!this.closed.get()) {
                    streamReceiveStats.reading();
                    if (!fpScanFullyInto(bufferedInputStream, bArr3, 128) || (iFpScanU32Le = com.shilapi.xcertplay.airplay.ScreenStreamKt.fpScanU32Le(bArr3, 0)) < 0 || iFpScanU32Le > 8388608) {
                        break;
                        break;
                        break;
                    }
                    if (iFpScanU32Le <= bArr4.length) {
                        bArr2 = bArr4;
                        bArr = bArr2;
                    } else {
                        int iCoerceAtMost = iFpScanU32Le > 524288 ? iFpScanU32Le : kotlin.ranges.RangesKt.coerceAtMost(java.lang.Math.max(iFpScanU32Le, bArr4.length * 2), 524288);
                        byte[] bArr6 = new byte[iCoerceAtMost];
                        if (iCoerceAtMost <= 524288) {
                            bArr4 = bArr6;
                        }
                        bArr = bArr4;
                        bArr2 = bArr6;
                    }
                    if (!fpScanFullyInto(bufferedInputStream, bArr2, iFpScanU32Le)) {
                        break;
                    }
                    long jNanoTime = java.lang.System.nanoTime();
                    com.shilapi.xcertplay.airplay.StreamReceiveStats.received$default(streamReceiveStats, iFpScanU32Le + 128, null, null, 6, null);
                    com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats2 = streamReceiveStats;
                    byte[] bArr7 = bArr3;
                    byte[] bArr8 = bArr5;
                    try {
                        fpOnPacket(bArr7, bArr2, iFpScanU32Le, bArr8, streamReceiveStats2, jNanoTime);
                        streamReceiveStats = streamReceiveStats2;
                        streamReceiveStats.fpOpProcessed();
                        bArr3 = bArr7;
                        bArr5 = bArr8;
                        bArr4 = bArr;
                    } catch (java.lang.Exception e) {
                        e = e;
                        streamReceiveStats = streamReceiveStats2;
                        java.lang.Exception exc = e;
                        streamReceiveStats.flush(true);
                        if (this.socket == sock) {
                            this.socket = null;
                        }
                        com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(sock);
                        if (this.closed.get()) {
                            return;
                        }
                        this.listener.onClosed(exc);
                        return;
                    } catch (java.lang.Throwable th4) {
                        th = th4;
                        streamReceiveStats = streamReceiveStats2;
                        streamReceiveStats.flush(true);
                        if (this.socket == sock) {
                            this.socket = null;
                        }
                        com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(sock);
                        if (!this.closed.get()) {
                            this.listener.onClosed(null);
                        }
                        throw th;
                    }
                }
                streamReceiveStats.flush(true);
                if (this.socket == sock) {
                    this.socket = null;
                }
                com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(sock);
                if (this.closed.get()) {
                    return;
                }
                this.listener.onClosed(null);
            } catch (java.lang.Throwable th5) {
                th = th5;
            }
        } catch (java.lang.Exception e2) {
            e = e2;
        }
    }

    private final void fpOnPacket(byte[] bArr, byte[] bArr2, int i, byte[] bArr3, com.shilapi.xcertplay.airplay.StreamReceiveStats streamReceiveStats, long j) {
        byte[] bArrCopyOf;
        int i2 = bArr[4] & 255;
        if (i2 != 0) {
            if (i2 != 1) {
                return;
            }
            if (i == bArr2.length) {
                bArrCopyOf = bArr2;
            } else {
                bArrCopyOf = java.util.Arrays.copyOf(bArr2, i);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            }
            kotlin.Pair<com.shilapi.xcertplay.airplay.VideoCodec, byte[]> pairFpDetectSpec = com.shilapi.xcertplay.airplay.ScreenCodec.INSTANCE.fpDetectSpec(bArrCopyOf);
            com.shilapi.xcertplay.airplay.VideoCodec videoCodec = (com.shilapi.xcertplay.airplay.VideoCodec) pairFpDetectSpec.component1();
            byte[] bArr4 = (byte[]) pairFpDetectSpec.component2();
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "video codec config codec=" + videoCodec + " body=" + i + " data=" + bArr4.length);
            this.listener.onCodec(videoCodec);
            this.listener.onConfig(bArr4);
            return;
        }
        if (i < 16) {
            return;
        }
        long jNanoTime = java.lang.System.nanoTime();
        byte[] bArrFpDecipherSliceCore = com.shilapi.xcertplay.airplay.ScreenCodec.INSTANCE.fpDecipherSliceCore(this.key, this.frameCounter.get(), bArr, bArr2, 0, i, bArr3);
        streamReceiveStats.fpOpDecrypted(java.lang.System.nanoTime() - jNanoTime, i);
        this.frameCounter.incrementAndGet();
        if (this.firstFrameLogged.compareAndSet(false, true)) {
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "video first decrypted frame sealed=" + i + " plain=" + bArrFpDecipherSliceCore.length + " head=" + com.shilapi.xcertplay.airplay.ScreenStreamKt.fpOpHexPrefix(bArrFpDecipherSliceCore, 16) + " chacha=" + com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpFetchChachaImplementation());
        }
        this.listener.onFrame(com.shilapi.xcertplay.airplay.ScreenCodec.INSTANCE.fpOpLengthPrefixedToAnnexB(bArrFpDecipherSliceCore), com.shilapi.xcertplay.airplay.ScreenCodec.INSTANCE.fpOpSenderNanos(bArr), j);
    }

    private final boolean fpScanFullyInto(java.io.InputStream inputStream, byte[] bArr, int i) throws java.io.IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                return false;
            }
            i2 += i3;
        }
        return true;
    }

    /* JADX INFO: compiled from: ScreenStream.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/airplay/ScreenStream$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "HEADER_LEN", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "OPCODE_OFFSET", "OP_VIDEO_FRAME", "OP_VIDEO_CONFIG", "MAX_BODY", "INITIAL_BODY_SCRATCH_BYTES", "MAX_RETAINED_BODY_SCRATCH_BYTES", "VIDEO_SOCKET_RECEIVE_BUFFER_BYTES", "VIDEO_STREAM_BUFFER_BYTES", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
