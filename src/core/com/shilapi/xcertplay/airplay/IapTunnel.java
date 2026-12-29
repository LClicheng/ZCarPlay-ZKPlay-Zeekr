package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: IapTunnel.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 12\u00020\u0001:\u000201B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001d\u001a\u00020\u0012H\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u0012H\u0002J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u0014H\u0002J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030)2\u0006\u0010*\u001a\u00020\u0003H\u0002J\u0010\u0010+\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0002J\u0018\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u001cH\u0002J\u0018\u0010/\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u000f*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/shilapi/xcertplay/airplay/IapTunnel;", "Ljava/io/Closeable;", "readKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expectedPeer", "Ljava/net/InetAddress;", "bindAddress", "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "<init>", "([BLjava/net/InetAddress;Ljava/net/InetAddress;Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "readCounter", "Ljava/util/concurrent/atomic/AtomicLong;", "kotlin.jvm.PlatformType", "servers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/net/ServerSocket;", "socket", "Ljava/net/Socket;", "threads", "Ljava/lang/Thread;", "peerConnected", "Ljava/util/concurrent/CountDownLatch;", "listener", "Lcom/shilapi/xcertplay/airplay/IapTunnel$Listener;", "listen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bindAny", "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "awaitPeerConnection", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "accept", "bound", "run", "sock", "decryptFrames", "Lkotlin/Pair;", "buffer", "parsePackages", "readU16Le", "source", "offset", "readU32Be", "Listener", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IapTunnel implements java.io.Closeable {
    private static final com.shilapi.xcertplay.airplay.IapTunnel.Companion Companion = new com.shilapi.xcertplay.airplay.IapTunnel.Companion(null);

    @java.lang.Deprecated
    public static final int FRAME_HEADER_LEN = 2;

    @java.lang.Deprecated
    public static final int MAX_PACKAGE = 4194304;

    @java.lang.Deprecated
    public static final int MESSAGE_TYPE_OFFSET = 16;

    @java.lang.Deprecated
    public static final int MSG_TYPE_COMM = 1668246893;

    @java.lang.Deprecated
    public static final int PACKAGE_HEADER_LEN = 32;

    @java.lang.Deprecated
    public static final int READ_CHUNK_BYTES = 16384;

    @java.lang.Deprecated
    public static final int TAG_SIZE = 16;
    private final java.net.InetAddress bindAddress;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final java.net.InetAddress expectedPeer;
    private volatile com.shilapi.xcertplay.airplay.IapTunnel.Listener listener;
    private final com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack;
    private final java.util.concurrent.CountDownLatch peerConnected;
    private final java.util.concurrent.atomic.AtomicLong readCounter;
    private final byte[] readKey;
    private final java.util.List<java.net.ServerSocket> servers;
    private java.net.Socket socket;
    private final java.util.List<java.lang.Thread> threads;

    public IapTunnel(byte[] bArr, java.net.InetAddress inetAddress, java.net.InetAddress inetAddress2, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "readKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "expectedPeer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress2, "bindAddress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayNetworkStack, "networkStack");
        this.readKey = bArr;
        this.expectedPeer = inetAddress;
        this.networkStack = airPlayNetworkStack;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.readCounter = new java.util.concurrent.atomic.AtomicLong(0L);
        this.bindAddress = inetAddress2 instanceof java.net.Inet4Address ? java.net.InetAddress.getByName("0.0.0.0") : inetAddress2;
        this.servers = new java.util.ArrayList();
        this.threads = new java.util.ArrayList();
        this.peerConnected = new java.util.concurrent.CountDownLatch(1);
        this.listener = new com.shilapi.xcertplay.airplay.IapTunnel.Listener() { // from class: com.shilapi.xcertplay.airplay.IapTunnel$listener$1
            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
            public void onClosed(java.lang.Throwable th) {
                super.onClosed(th);
            }

            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
            public void onDebug(java.lang.String str) {
                super.onDebug(str);
            }

            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
            public void onIap(byte[] bArr2) {
                super.onIap(bArr2);
            }

            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
            public void onOpen(java.lang.String str) {
                super.onOpen(str);
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ IapTunnel(byte[] bArr, java.net.InetAddress inetAddress, java.net.InetAddress inetAddress2, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) throws java.net.UnknownHostException {
        if ((i & 4) != 0) {
            inetAddress2 = java.net.InetAddress.getByName("0.0.0.0");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inetAddress2, "getByName(...)");
        }
        this(bArr, inetAddress, inetAddress2, (i & 8) != 0 ? com.shilapi.xcertplay.airplay.AirPlayNetworkStack.INSTANCE.fpFetchSys() : airPlayNetworkStack);
    }

    /* JADX INFO: compiled from: IapTunnel.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/airplay/IapTunnel$Listener;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onOpen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remoteAddress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onIap", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onDebug", "message", "onClosed", "cause", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        default void onClosed(java.lang.Throwable cause) {
        }

        default void onDebug(java.lang.String message) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        }

        default void onIap(byte[] bytes) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        }

        default void onOpen(java.lang.String remoteAddress) {
        }

        /* JADX INFO: compiled from: IapTunnel.kt */
        @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @java.lang.Deprecated
            public static void onOpen(com.shilapi.xcertplay.airplay.IapTunnel.Listener listener, java.lang.String str) {
                com.shilapi.xcertplay.airplay.IapTunnel.Listener.super.onOpen(str);
            }

            @java.lang.Deprecated
            public static void fpOpOnIap(com.shilapi.xcertplay.airplay.IapTunnel.Listener listener, byte[] bArr) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
                com.shilapi.xcertplay.airplay.IapTunnel.Listener.super.onIap(bArr);
            }

            @java.lang.Deprecated
            public static void fpOpOnDebug(com.shilapi.xcertplay.airplay.IapTunnel.Listener listener, java.lang.String str) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
                com.shilapi.xcertplay.airplay.IapTunnel.Listener.super.onDebug(str);
            }

            @java.lang.Deprecated
            public static void onClosed(com.shilapi.xcertplay.airplay.IapTunnel.Listener listener, java.lang.Throwable th) {
                com.shilapi.xcertplay.airplay.IapTunnel.Listener.super.onClosed(th);
            }
        }
    }

    public final int listen(com.shilapi.xcertplay.airplay.IapTunnel.Listener listener) throws java.net.UnknownHostException {
        java.net.InetAddress byName;
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        java.net.ServerSocket serverSocketFpWireAny = fpWireAny();
        this.servers.add(serverSocketFpWireAny);
        listener.onDebug("AirPlay iAP tunnel listener bound=" + serverSocketFpWireAny.getLocalSocketAddress());
        if (this.bindAddress instanceof java.net.Inet6Address) {
            byName = java.net.InetAddress.getByName("0.0.0.0");
        } else {
            byName = java.net.InetAddress.getByName("::");
        }
        java.net.InetAddress inetAddress = byName;
        if (this.networkStack == com.shilapi.xcertplay.airplay.AirPlayNetworkStack.INSTANCE.fpFetchSys()) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.airplay.IapTunnel iapTunnel = this;
                obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.airplay.AirPlayNetworkStack.openServerSocket$default(this.networkStack, inetAddress, serverSocketFpWireAny.getLocalPort(), 0, 4, null));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isSuccess-impl(obj)) {
                java.net.ServerSocket serverSocket = (java.net.ServerSocket) obj;
                this.servers.add(serverSocket);
                listener.onDebug("AirPlay iAP tunnel secondary listener bound=" + serverSocket.getLocalSocketAddress());
            }
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                listener.onDebug("AirPlay iAP tunnel secondary listener failed address=" + inetAddress + " port=" + serverSocketFpWireAny.getLocalPort() + ": " + th2.getMessage());
            }
        }
        for (final java.net.ServerSocket serverSocket2 : this.servers) {
            java.util.List<java.lang.Thread> list = this.threads;
            java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.IapTunnel$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws java.net.SocketException {
                    this.f$0.accept(serverSocket2);
                }
            }, "airplay-iap-tunnel");
            thread.setDaemon(true);
            thread.start();
            list.add(thread);
        }
        return serverSocketFpWireAny.getLocalPort();
    }

    private final java.net.ServerSocket fpWireAny() {
        return com.shilapi.xcertplay.airplay.AirPlayNetworkStack.openServerSocket$default(this.networkStack, this.bindAddress, 0, 0, 4, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(this.socket);
            java.util.Iterator it = kotlin.collections.CollectionsKt.toList(this.servers).iterator();
            while (it.hasNext()) {
                com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut((java.io.Closeable) it.next());
            }
            this.servers.clear();
            java.util.Iterator it2 = kotlin.collections.CollectionsKt.toList(this.threads).iterator();
            while (it2.hasNext()) {
                ((java.lang.Thread) it2.next()).interrupt();
            }
            this.threads.clear();
            this.peerConnected.countDown();
        }
    }

    public final boolean fpAwaitPeerConn(long j) {
        if (j < 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must not be negative".toString());
        }
        try {
            return this.peerConnected.await(j, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (java.lang.InterruptedException unused) {
            java.lang.Thread.currentThread().interrupt();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void accept(java.net.ServerSocket bound) throws java.net.SocketException {
        this.listener.onDebug("AirPlay iAP tunnel accepting local=" + bound.getLocalSocketAddress());
        while (!this.closed.get()) {
            try {
                java.net.Socket socketAccept = bound.accept();
                if (this.closed.get()) {
                    com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(socketAccept);
                    return;
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(socketAccept.getInetAddress(), this.expectedPeer)) {
                    com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(socketAccept);
                    this.listener.onDebug("AirPlay iAP tunnel rejected sender outside the control session");
                } else {
                    socketAccept.setSoLinger(true, 0);
                    this.socket = socketAccept;
                    this.readCounter.set(0L);
                    this.peerConnected.countDown();
                    com.shilapi.xcertplay.airplay.IapTunnel.Listener listener = this.listener;
                    java.net.SocketAddress remoteSocketAddress = socketAccept.getRemoteSocketAddress();
                    listener.onOpen(remoteSocketAddress != null ? remoteSocketAddress.toString() : null);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(socketAccept);
                    run(socketAccept);
                }
            } catch (java.lang.Exception e) {
                if (this.closed.get()) {
                    return;
                }
                this.listener.onClosed(e);
                return;
            }
        }
    }

    private final void run(java.net.Socket sock) {
        boolean z = false;
        byte[] bArr = new byte[0];
        byte[] bArrFpDecodePackages = new byte[0];
        try {
            try {
                java.io.InputStream inputStream = sock.getInputStream();
                byte[] bArr2 = new byte[16384];
                while (!this.closed.get()) {
                    int i = inputStream.read(bArr2);
                    if (i < 0) {
                        this.listener.onDebug("AirPlay iAP tunnel peer EOF");
                        break;
                    }
                    if (!z) {
                        this.listener.onDebug("AirPlay iAP tunnel received data");
                        z = true;
                    }
                    byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr2, i);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    kotlin.Pair<byte[], byte[]> pairFpDecipherFrames = fpDecipherFrames(kotlin.collections.ArraysKt.plus(bArr, bArrCopyOf));
                    byte[] bArrPlus = kotlin.collections.ArraysKt.plus(bArrFpDecodePackages, (byte[]) pairFpDecipherFrames.getFirst());
                    bArr = (byte[]) pairFpDecipherFrames.getSecond();
                    bArrFpDecodePackages = fpDecodePackages(bArrPlus);
                }
                if (this.socket == sock) {
                    this.socket = null;
                }
                com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(sock);
                this.closed.get();
            } catch (java.lang.Exception e) {
                java.lang.Exception exc = e;
                if (this.socket == sock) {
                    this.socket = null;
                }
                com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(sock);
                if (this.closed.get()) {
                    return;
                }
                this.listener.onClosed(exc);
            }
        } catch (java.lang.Throwable th) {
            if (this.socket == sock) {
                this.socket = null;
            }
            com.shilapi.xcertplay.airplay.AirPlaySessionKt.fpGuardedShut(sock);
            this.closed.get();
            throw th;
        }
    }

    private final kotlin.Pair<byte[], byte[]> fpDecipherFrames(byte[] bArr) {
        int iFpScanU16Le;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i = 0;
        while (bArr.length - i >= 2 && bArr.length - i >= (iFpScanU16Le = fpScanU16Le(bArr, i) + 18)) {
            int i2 = i + 2;
            byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArr, i, i2);
            i += iFpScanU16Le;
            byte[] bArrFpChachaEnterCore = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpChachaEnterCore(this.readKey, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpNonce64(this.readCounter.get()), kotlin.collections.ArraysKt.copyOfRange(bArr, i2, i), bArrCopyOfRange);
            this.readCounter.incrementAndGet();
            arrayList.add(bArrFpChachaEnterCore);
        }
        byte[][] bArr2 = (byte[][]) arrayList.toArray(new byte[0][]);
        return kotlin.TuplesKt.to(com.shilapi.xcertplay.airplay.BytesKt.fpOpConcatBytes((byte[][]) java.util.Arrays.copyOf(bArr2, bArr2.length)), kotlin.collections.ArraysKt.copyOfRange(bArr, i, bArr.length));
    }

    private final byte[] fpDecodePackages(byte[] bArr) {
        int i = 0;
        while (bArr.length - i >= 32) {
            int iFpScanU32Be = fpScanU32Be(bArr, i);
            if (iFpScanU32Be < 32 || iFpScanU32Be > 4194304) {
                throw new java.lang.IllegalStateException("bad package size " + iFpScanU32Be);
            }
            if (bArr.length - i < iFpScanU32Be) {
                break;
            }
            if (fpScanU32Be(bArr, i + 16) == 1668246893) {
                com.shilapi.xcertplay.airplay.IapTunnel.Listener listener = this.listener;
                java.lang.StringBuilder sb = new java.lang.StringBuilder("AirPlay iAP tunnel package type=comm body=");
                sb.append(iFpScanU32Be - 32);
                listener.onDebug(sb.toString());
                this.listener.onIap(kotlin.collections.ArraysKt.copyOfRange(bArr, i + 32, i + iFpScanU32Be));
            }
            i += iFpScanU32Be;
        }
        return kotlin.collections.ArraysKt.copyOfRange(bArr, i, bArr.length);
    }

    private final int fpScanU16Le(byte[] bArr, int i) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    private final int fpScanU32Be(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    /* JADX INFO: compiled from: IapTunnel.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/IapTunnel$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "FRAME_HEADER_LEN", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TAG_SIZE", "PACKAGE_HEADER_LEN", "MESSAGE_TYPE_OFFSET", "MSG_TYPE_COMM", "MAX_PACKAGE", "READ_CHUNK_BYTES", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
