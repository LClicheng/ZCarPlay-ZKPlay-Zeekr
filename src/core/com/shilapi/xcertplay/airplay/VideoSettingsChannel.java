package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: VideoSettingsChannel.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 +2\u00020\u0001:\u0001+B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0010H\u0002J\u0010\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0012H\u0002J\u0018\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0003H\u0002J\b\u0010%\u001a\u00020\nH\u0016J\u0018\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0017H\u0002J \u0010)\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00172\u0006\u0010*\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/shilapi/xcertplay/airplay/VideoSettingsChannel;", "Ljava/io/Closeable;", "readKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeKey", "expectedPeer", "Ljava/net/InetAddress;", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([B[BLjava/net/InetAddress;Lkotlin/jvm/functions/Function1;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "server", "Ljava/net/ServerSocket;", "socket", "Ljava/net/Socket;", "readCounter", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeCounter", "listen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bindAddress", "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "accept", "bound", "run", "sock", "handlePackages", "buffer", "output", "Ljava/io/OutputStream;", "reply", "seq", "close", "u32", "b", "o", "ascii", "n", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoSettingsChannel implements java.io.Closeable {
    private static final com.shilapi.xcertplay.airplay.VideoSettingsChannel.Companion Companion = new com.shilapi.xcertplay.airplay.VideoSettingsChannel.Companion(null);

    @java.lang.Deprecated
    public static final int HEADER = 32;

    @java.lang.Deprecated
    public static final int MAX_PACKAGE = 8388608;

    @java.lang.Deprecated
    public static final int TAG = 16;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final java.net.InetAddress expectedPeer;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private long readCounter;
    private final byte[] readKey;
    private java.net.ServerSocket server;
    private java.net.Socket socket;
    private long writeCounter;
    private final byte[] writeKey;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoSettingsChannel(byte[] bArr, byte[] bArr2, java.net.InetAddress inetAddress, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "readKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "writeKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "expectedPeer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "log");
        this.readKey = bArr;
        this.writeKey = bArr2;
        this.expectedPeer = inetAddress;
        this.log = function1;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
    }

    public static /* synthetic */ int listen$default(com.shilapi.xcertplay.airplay.VideoSettingsChannel videoSettingsChannel, java.net.InetAddress inetAddress, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            airPlayNetworkStack = com.shilapi.xcertplay.airplay.AirPlayNetworkStack.INSTANCE.fpFetchSys();
        }
        return videoSettingsChannel.listen(inetAddress, airPlayNetworkStack);
    }

    public final int listen(java.net.InetAddress bindAddress, com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bindAddress, "bindAddress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkStack, "networkStack");
        final java.net.ServerSocket serverSocketOpenServerSocket$default = com.shilapi.xcertplay.airplay.AirPlayNetworkStack.openServerSocket$default(networkStack, bindAddress, 0, 0, 4, null);
        this.server = serverSocketOpenServerSocket$default;
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.VideoSettingsChannel$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.accept(serverSocketOpenServerSocket$default);
            }
        }, "diplay-video-settings");
        thread.setDaemon(true);
        thread.start();
        return serverSocketOpenServerSocket$default.getLocalPort();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void accept(java.net.ServerSocket bound) {
        try {
            java.net.Socket socketFpOpAcceptFrom = com.shilapi.xcertplay.airplay.AirPlayTcpAcceptedKt.fpOpAcceptFrom(bound, this.expectedPeer, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.VideoSettingsChannel$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.airplay.VideoSettingsChannel.accept$lambda$2(this.f$0, (java.net.InetAddress) obj);
                }
            });
            this.socket = socketFpOpAcceptFrom;
            this.log.invoke("video settings channel connected");
            run(socketFpOpAcceptFrom);
        } catch (java.lang.Exception e) {
            if (!this.closed.get()) {
                this.log.invoke("video settings channel ended: " + e.getMessage());
            }
        } finally {
            close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit accept$lambda$2(com.shilapi.xcertplay.airplay.VideoSettingsChannel videoSettingsChannel, java.net.InetAddress inetAddress) {
        videoSettingsChannel.log.invoke("video settings channel rejected sender outside the control session");
        return kotlin.Unit.INSTANCE;
    }

    private final void run(java.net.Socket sock) throws java.io.IOException {
        int i;
        int i2;
        java.io.InputStream inputStream = sock.getInputStream();
        java.io.OutputStream outputStream = sock.getOutputStream();
        byte[] bArr = new byte[16384];
        int i3 = 0;
        byte[] bArrCopyOfRange = new byte[0];
        byte[] bArrFpProcessPackages = new byte[0];
        while (!this.closed.get() && (i = inputStream.read(bArr)) >= 0) {
            byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, i);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            byte[] bArrPlus = kotlin.collections.ArraysKt.plus(bArrCopyOfRange, bArrCopyOf);
            int i4 = i3;
            while (bArrPlus.length - i4 >= 2 && bArrPlus.length - i4 >= (i2 = ((bArrPlus[i4] & 255) | ((bArrPlus[i4 + 1] & 255) << 8)) + 18)) {
                int i5 = i4 + 2;
                byte[] bArrCopyOfRange2 = kotlin.collections.ArraysKt.copyOfRange(bArrPlus, i4, i5);
                com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE;
                byte[] bArr2 = this.readKey;
                com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto2 = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE;
                long j = this.readCounter;
                this.readCounter = j + 1;
                i4 += i2;
                bArrPlus = bArrPlus;
                bArrFpProcessPackages = kotlin.collections.ArraysKt.plus(bArrFpProcessPackages, airPlayCrypto.fpChachaEnterCore(bArr2, airPlayCrypto2.fpOpNonce64(j), kotlin.collections.ArraysKt.copyOfRange(bArrPlus, i5, i4), bArrCopyOfRange2));
            }
            bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArrPlus, i4, bArrPlus.length);
            kotlin.jvm.internal.Intrinsics.checkNotNull(outputStream);
            bArrFpProcessPackages = fpProcessPackages(bArrFpProcessPackages, outputStream);
            i3 = 0;
        }
    }

    private final byte[] fpProcessPackages(byte[] bArr, java.io.OutputStream outputStream) throws java.io.IOException {
        int i = 0;
        while (bArr.length - i >= 32) {
            int iU32 = u32(bArr, i);
            if (iU32 < 32 || iU32 > 8388608) {
                throw new java.lang.IllegalStateException("bad package size " + iU32);
            }
            if (bArr.length - i < iU32) {
                break;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(ascii(bArr, i + 4, 12), "sync")) {
                reply(outputStream, kotlin.collections.ArraysKt.copyOfRange(bArr, i + 20, i + 28));
            }
            i += iU32;
        }
        return kotlin.collections.ArraysKt.copyOfRange(bArr, i, bArr.length);
    }

    private final void reply(java.io.OutputStream output, byte[] seq) throws java.io.IOException {
        byte[] bArr = new byte[32];
        bArr[3] = 32;
        byte[] bytes = "rply".getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        kotlin.collections.ArraysKt.copyInto$default(bytes, bArr, 4, 0, 0, 12, (java.lang.Object) null);
        kotlin.collections.ArraysKt.copyInto$default(seq, bArr, 20, 0, 0, 12, (java.lang.Object) null);
        byte[] bArr2 = {(byte) 32, (byte) 0};
        com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE;
        byte[] bArr3 = this.writeKey;
        com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto2 = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE;
        long j = this.writeCounter;
        this.writeCounter = 1 + j;
        output.write(kotlin.collections.ArraysKt.plus(bArr2, airPlayCrypto.fpOpChachaSeal(bArr3, airPlayCrypto2.fpOpNonce64(j), bArr, bArr2)));
        output.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        kotlin.Unit unit;
        if (this.closed.compareAndSet(false, true)) {
            kotlin.Unit unit2 = null;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.airplay.VideoSettingsChannel videoSettingsChannel = this;
                java.net.Socket socket = this.socket;
                if (socket != null) {
                    socket.close();
                    unit = kotlin.Unit.INSTANCE;
                } else {
                    unit = null;
                }
                kotlin.Result.constructor-impl(unit);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.airplay.VideoSettingsChannel videoSettingsChannel2 = this;
                java.net.ServerSocket serverSocket = this.server;
                if (serverSocket != null) {
                    serverSocket.close();
                    unit2 = kotlin.Unit.INSTANCE;
                }
                kotlin.Result.constructor-impl(unit2);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
        }
    }

    private final int u32(byte[] b, int o) {
        return (b[o + 3] & 255) | ((b[o] & 255) << 24) | ((b[o + 1] & 255) << 16) | ((b[o + 2] & 255) << 8);
    }

    private final java.lang.String ascii(byte[] b, int o, int n) {
        return kotlin.text.StringsKt.trimEnd(new java.lang.String(kotlin.collections.ArraysKt.copyOfRange(b, o, n + o), kotlin.text.Charsets.US_ASCII), new char[]{0});
    }

    /* JADX INFO: compiled from: VideoSettingsChannel.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/VideoSettingsChannel$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "HEADER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TAG", "MAX_PACKAGE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
