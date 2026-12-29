package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipNcmBridge.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 82\u00020\u0001:\u00018B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010*\u001a\u00020\rJ\u0006\u0010-\u001a\u00020\rJ\b\u0010.\u001a\u00020\rH\u0016J\b\u0010/\u001a\u00020\rH\u0002J\b\u00100\u001a\u00020\rH\u0002J\u0010\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\u001eH\u0002J\f\u00103\u001a\u000204*\u00020\u0005H\u0002J\f\u00105\u001a\u000204*\u00020\u0005H\u0002J\u0014\u00106\u001a\u00020$*\u00020\u00052\u0006\u00107\u001a\u00020$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010&\u001a\u00020'¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010+\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u00069"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipNcmBridge;", "Ljava/io/Closeable;", "pipe", "Lcom/shilapi/xcertplay/network/EthernetFramePipe;", "hostMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "linkLocalAddress", "Ljava/net/Inet6Address;", "backend", "Lcom/shilapi/xcertplay/network/LwipBackend;", "onError", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/network/EthernetFramePipe;[BLjava/net/Inet6Address;Lcom/shilapi/xcertplay/network/LwipBackend;Lkotlin/jvm/functions/Function1;)V", "getLinkLocalAddress", "()Ljava/net/Inet6Address;", "getBackend$shared", "()Lcom/shilapi/xcertplay/network/LwipBackend;", "mac", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "handle", "getHandle$shared", "()J", "rxThread", "Ljava/lang/Thread;", "txThread", "loggedInbound", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "loggedOutbound", "inboundLogBudget", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "outboundLogBudget", "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "getNetworkStack", "()Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "start", "isOpen", "()Z", "sendUnsolicitedNeighborAdvertisement", "close", "runNcmToLwip", "runLwipToNcm", "joinQuietly", "thread", "macString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ethernetSummary", "u16", "offset", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LwipNcmBridge implements java.io.Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.LwipNcmBridge.Companion INSTANCE = new com.shilapi.xcertplay.network.LwipNcmBridge.Companion(null);
    public static final int ETHERNET_HEADER_BYTES = 14;
    private static final long JOIN_TIMEOUT_MILLIS = 2000;
    public static final int MAX_ETHERNET_FRAME_BYTES = 2048;
    private static final int POLL_WAIT_MILLIS = 25;
    private static final long READ_TIMEOUT_MILLIS = 1000;
    private static final java.lang.String TAG = "xcertplay-usb";
    private static final int WRITE_TIMEOUT_MILLIS = 2000;
    private final com.shilapi.xcertplay.network.LwipBackend backend;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private volatile long handle;
    private int inboundLogBudget;
    private final java.net.Inet6Address linkLocalAddress;
    private boolean loggedInbound;
    private boolean loggedOutbound;
    private final byte[] mac;
    private final com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack;
    private final kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> onError;
    private int outboundLogBudget;
    private final com.shilapi.xcertplay.network.EthernetFramePipe pipe;
    private final java.util.concurrent.atomic.AtomicBoolean running;
    private java.lang.Thread rxThread;
    private java.lang.Thread txThread;

    /* JADX WARN: Multi-variable type inference failed */
    public LwipNcmBridge(com.shilapi.xcertplay.network.EthernetFramePipe ethernetFramePipe, byte[] bArr, java.net.Inet6Address inet6Address, com.shilapi.xcertplay.network.LwipBackend lwipBackend, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ethernetFramePipe, "pipe");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "hostMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inet6Address, "linkLocalAddress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lwipBackend, "backend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onError");
        this.pipe = ethernetFramePipe;
        this.linkLocalAddress = inet6Address;
        this.backend = lwipBackend;
        this.onError = function1;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        this.mac = bArrCopyOf;
        this.running = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.inboundLogBudget = 16;
        this.outboundLogBudget = 24;
        this.networkStack = new com.shilapi.xcertplay.network.LwipAirPlayNetworkStack(this);
        if (bArrCopyOf.length != 6) {
            throw new java.lang.IllegalArgumentException("hostMac must be 6 bytes".toString());
        }
        if (!inet6Address.isLinkLocalAddress()) {
            throw new java.lang.IllegalArgumentException("linkLocal must be a link-local IPv6 literal".toString());
        }
    }

    /* JADX INFO: renamed from: fpFetchLinkNativeAddr, reason: from getter */
    public final java.net.Inet6Address getLinkLocalAddress() {
        return this.linkLocalAddress;
    }

    public /* synthetic */ LwipNcmBridge(com.shilapi.xcertplay.network.EthernetFramePipe ethernetFramePipe, byte[] bArr, java.net.Inet6Address inet6Address, com.shilapi.xcertplay.network.LwipNcmNative lwipNcmNative, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(ethernetFramePipe, bArr, inet6Address, (i & 8) != 0 ? com.shilapi.xcertplay.network.LwipNcmNative.INSTANCE : lwipNcmNative, function1);
    }

    /* JADX INFO: renamed from: getBackend$shared, reason: from getter */
    public final com.shilapi.xcertplay.network.LwipBackend getBackend() {
        return this.backend;
    }

    /* JADX INFO: renamed from: getHandle$shared, reason: from getter */
    public final long getHandle() {
        return this.handle;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayNetworkStack getNetworkStack() {
        return this.networkStack;
    }

    public final void start() throws java.io.IOException {
        if (!this.running.compareAndSet(false, true)) {
            throw new java.lang.IllegalStateException("LwipNcmBridge is already started".toString());
        }
        try {
            com.shilapi.xcertplay.network.LwipBackend lwipBackend = this.backend;
            byte[] bArr = this.mac;
            byte[] address = this.linkLocalAddress.getAddress();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
            long jOpen = lwipBackend.open(bArr, address);
            if (jOpen == 0) {
                this.running.set(false);
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge = this;
                    this.pipe.close();
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                throw new java.io.IOException("Could not initialize user-space lwIP NCM session");
            }
            this.handle = jOpen;
            java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.LwipNcmBridge$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpOpRunNcmToLwip();
                }
            }, "ncm-lwip-rx");
            thread.setDaemon(true);
            thread.start();
            this.rxThread = thread;
            java.lang.Thread thread2 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.LwipNcmBridge$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpOpRunLwipToNcm();
                }
            }, "ncm-lwip-tx");
            thread2.setDaemon(true);
            thread2.start();
            this.txThread = thread2;
        } catch (java.lang.Throwable th2) {
            this.running.set(false);
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                this.pipe.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th3) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
            }
            throw th2;
        }
    }

    public final boolean isOpen() {
        return (!this.running.get() || this.closed.get() || this.handle == 0) ? false : true;
    }

    public final void fpTransmitUnsolicitedNeighborAdvertisement() {
        if (isOpen()) {
            com.shilapi.xcertplay.network.LwipNcmBridge.Companion companion = INSTANCE;
            byte[] bArr = this.mac;
            byte[] address = this.linkLocalAddress.getAddress();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
            byte[] bArrBuildUnsolicitedNeighborAdvertisement$shared = companion.buildUnsolicitedNeighborAdvertisement$shared(bArr, address);
            try {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge = this;
                this.pipe.send(bArrBuildUnsolicitedNeighborAdvertisement$shared, 2000);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            this.running.set(false);
            long j = this.handle;
            this.handle = 0L;
            if (j != 0) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge = this;
                    this.backend.close(j);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
            }
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge2 = this;
                this.pipe.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            java.lang.Thread thread = this.rxThread;
            if (thread != null) {
                fpOpJoinQuietly(thread);
            }
            java.lang.Thread thread2 = this.txThread;
            if (thread2 != null) {
                fpOpJoinQuietly(thread2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpRunNcmToLwip() {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge = this;
            android.os.Process.setThreadPriority(-16);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        while (this.running.get()) {
            try {
                if (this.loggedInbound && this.inboundLogBudget <= 0 && (this.pipe instanceof com.shilapi.xcertplay.network.BatchFramePipe) && this.backend == com.shilapi.xcertplay.network.LwipNcmNative.INSTANCE) {
                    if (!((com.shilapi.xcertplay.network.BatchFramePipe) this.pipe).receiveBatch(1000L, new kotlin.jvm.functions.Function3() { // from class: com.shilapi.xcertplay.network.LwipNcmBridge$$ExternalSyntheticLambda3
                        public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
                            return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.LwipNcmBridge.runNcmToLwip$lambda$12(this.f$0, (byte[]) obj, (int[]) obj2, ((java.lang.Integer) obj3).intValue()));
                        }
                    })) {
                        return;
                    }
                } else {
                    byte[] bArrRecv = this.pipe.recv(1000L);
                    if (bArrRecv != null && bArrRecv.length >= 14) {
                        long j = this.handle;
                        if (j != 0 && this.running.get()) {
                            if (!this.loggedInbound) {
                                this.loggedInbound = true;
                                java.lang.String strFpOpMacString = fpOpMacString(kotlin.collections.ArraysKt.copyOfRange(bArrRecv, 6, 12));
                                int iU16 = u16(bArrRecv, 12);
                                int length = bArrRecv.length;
                                java.lang.String string = java.lang.Integer.toString(iU16, kotlin.text.CharsKt.checkRadix(16));
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "lwip-ncm first inbound ethernet frame bytes=" + length + " peer=" + strFpOpMacString + " ethertype=0x" + string);
                            }
                            int i = this.inboundLogBudget;
                            if (i > 0) {
                                this.inboundLogBudget = i - 1;
                                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "lwip-ncm inbound " + fpEthernetBrief(bArrRecv));
                            }
                            if (this.backend.inputEthernet(j, bArrRecv, 0, bArrRecv.length) == -3) {
                                return;
                            }
                        }
                        return;
                    }
                }
            } catch (java.lang.Throwable th2) {
                if (!this.running.get() || this.closed.get()) {
                    return;
                }
                this.onError.invoke(th2);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runNcmToLwip$lambda$12(com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge, byte[] bArr, int[] iArr, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "block");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "offsets");
        long j = lwipNcmBridge.handle;
        return lwipNcmBridge.running.get() && j != 0 && com.shilapi.xcertplay.network.LwipNcmNative.INSTANCE.fpInBatch(j, bArr, iArr, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpRunLwipToNcm() {
        int iPollTxEthernet;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge = this;
            android.os.Process.setThreadPriority(-16);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        byte[] bArr = new byte[2048];
        while (this.running.get()) {
            try {
                long j = this.handle;
                if (j != 0 && (iPollTxEthernet = this.backend.pollTxEthernet(j, bArr, 25)) != -3) {
                    if (iPollTxEthernet > 0 && iPollTxEthernet >= 14) {
                        if (!this.loggedOutbound || this.outboundLogBudget > 0) {
                            byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, iPollTxEthernet);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                            if (!this.loggedOutbound) {
                                this.loggedOutbound = true;
                                java.lang.String strFpOpMacString = fpOpMacString(kotlin.collections.ArraysKt.copyOfRange(bArrCopyOf, 0, 6));
                                java.lang.String string = java.lang.Integer.toString(u16(bArrCopyOf, 12), kotlin.text.CharsKt.checkRadix(16));
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "lwip-ncm first outbound ethernet frame bytes=" + iPollTxEthernet + " dst=" + strFpOpMacString + " ethertype=0x" + string);
                            }
                            int i = this.outboundLogBudget;
                            if (i > 0) {
                                this.outboundLogBudget = i - 1;
                                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "lwip-ncm outbound " + fpEthernetBrief(bArrCopyOf));
                            }
                        }
                        this.pipe.send(bArr, 0, iPollTxEthernet, 2000);
                    }
                }
                return;
            } catch (java.lang.Throwable th2) {
                if (!this.running.get() || this.closed.get()) {
                    return;
                }
                this.onError.invoke(th2);
                return;
            }
        }
    }

    private final void fpOpJoinQuietly(java.lang.Thread thread) {
        if (thread == java.lang.Thread.currentThread()) {
            return;
        }
        try {
            thread.join(2000L);
        } catch (java.lang.InterruptedException unused) {
            java.lang.Thread.currentThread().interrupt();
        }
        if (thread.isAlive()) {
            thread.interrupt();
        }
    }

    private final java.lang.String fpOpMacString(byte[] bArr) {
        return kotlin.collections.ArraysKt.joinToString$default(bArr, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.LwipNcmBridge$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.LwipNcmBridge.macString$lambda$14(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence macString$lambda$14(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final java.lang.String fpEthernetBrief(byte[] bArr) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.String str;
        if (bArr.length < 14) {
            return "short-eth bytes=" + bArr.length;
        }
        int iU16 = u16(bArr, 12);
        if (iU16 != 34525 || bArr.length < 54) {
            int length = bArr.length;
            java.lang.String string = java.lang.Integer.toString(iU16, kotlin.text.CharsKt.checkRadix(16));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return "ethBytes=" + length + " ethertype=0x" + string;
        }
        int length2 = bArr.length - 14;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.net.InetAddress.getByAddress(kotlin.collections.ArraysKt.copyOfRange(bArr, 22, 38)).getHostAddress());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str2 = (java.lang.String) obj;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(java.net.InetAddress.getByAddress(kotlin.collections.ArraysKt.copyOfRange(bArr, 38, 54)).getHostAddress());
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        java.lang.String str3 = (java.lang.String) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
        int i = bArr[20] & 255;
        if (i == 6 && length2 >= 44) {
            str = " tcp=" + u16(bArr, 54) + "->" + u16(bArr, 56);
        } else if (i == 17 && length2 >= 44) {
            str = " udp=" + u16(bArr, 54) + "->" + u16(bArr, 56);
        } else if (i == 58 && length2 >= 41) {
            str = " icmp6=" + (bArr[54] & 255);
        } else {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        return "ethBytes=" + bArr.length + " ipv6Bytes=" + length2 + " src=" + str2 + " dst=" + str3 + " next=" + i + str;
    }

    private final int u16(byte[] bArr, int i) {
        return (bArr[i + 1] & 255) | ((bArr[i] & 255) << 8);
    }

    /* JADX INFO: compiled from: LwipNcmBridge.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u001d\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0015J(\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipNcmBridge$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ETHERNET_HEADER_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_ETHERNET_FRAME_BYTES", "READ_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "WRITE_TIMEOUT_MILLIS", "POLL_WAIT_MILLIS", "JOIN_TIMEOUT_MILLIS", "parseLinkLocalIpv6", "Ljava/net/Inet6Address;", "linkLocal", "buildUnsolicitedNeighborAdvertisement", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostMac", "ipv6LinkLocal", "buildUnsolicitedNeighborAdvertisement$shared", "icmpv6Checksum", "frame", "ipv6Offset", "icmpOffset", "icmpLength", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.net.Inet6Address fpDecodeLinkNativeIpv6(java.lang.String str) throws java.net.UnknownHostException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "linkLocal");
            java.net.InetAddress byName = java.net.InetAddress.getByName(str);
            if (byName instanceof java.net.Inet6Address) {
                java.net.Inet6Address inet6Address = (java.net.Inet6Address) byName;
                if (inet6Address.isLinkLocalAddress()) {
                    return inet6Address;
                }
            }
            throw new java.lang.IllegalArgumentException("linkLocal must be a link-local IPv6 literal");
        }

        public final byte[] buildUnsolicitedNeighborAdvertisement$shared(byte[] hostMac, byte[] ipv6LinkLocal) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostMac, "hostMac");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ipv6LinkLocal, "ipv6LinkLocal");
            if (hostMac.length != 6) {
                throw new java.lang.IllegalArgumentException("hostMac must be 6 bytes".toString());
            }
            if (ipv6LinkLocal.length != 16) {
                throw new java.lang.IllegalArgumentException("ipv6LinkLocal must be 16 bytes".toString());
            }
            byte[] bArr = new byte[86];
            bArr[0] = 51;
            bArr[1] = 51;
            bArr[2] = 0;
            bArr[3] = 0;
            bArr[4] = 0;
            bArr[5] = 1;
            kotlin.collections.ArraysKt.copyInto$default(hostMac, bArr, 6, 0, 0, 12, (java.lang.Object) null);
            bArr[12] = -122;
            bArr[13] = -35;
            bArr[14] = 96;
            bArr[18] = 0;
            bArr[19] = 32;
            bArr[20] = 58;
            bArr[21] = -1;
            kotlin.collections.ArraysKt.copyInto$default(ipv6LinkLocal, bArr, 22, 0, 0, 12, (java.lang.Object) null);
            bArr[38] = -1;
            bArr[39] = 2;
            bArr[53] = 1;
            bArr[54] = -120;
            bArr[55] = 0;
            bArr[58] = 32;
            kotlin.collections.ArraysKt.copyInto$default(ipv6LinkLocal, bArr, 62, 0, 0, 12, (java.lang.Object) null);
            bArr[78] = 2;
            bArr[79] = 1;
            kotlin.collections.ArraysKt.copyInto$default(hostMac, bArr, 80, 0, 0, 12, (java.lang.Object) null);
            int iFpOpIcmpv6Checksum = fpOpIcmpv6Checksum(bArr, 14, 54, 32);
            bArr[56] = (byte) ((iFpOpIcmpv6Checksum >>> 8) & 255);
            bArr[57] = (byte) (iFpOpIcmpv6Checksum & 255);
            return bArr;
        }

        private final int fpOpIcmpv6Checksum(byte[] bArr, int i, int i2, int i3) {
            kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
            kotlin.ranges.IntProgression intProgressionStep = kotlin.ranges.RangesKt.step(kotlin.ranges.RangesKt.until(i + 8, i + 40), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    icmpv6Checksum$addU16(intRef, bArr[first], bArr[first + 1]);
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
            icmpv6Checksum$addU16(intRef, (i3 >>> 8) & 255, i3 & 255);
            icmpv6Checksum$addU16(intRef, 0, 58);
            int i4 = i3 + i2;
            int i5 = i2;
            while (true) {
                int i6 = i5 + 1;
                if (i6 >= i4) {
                    break;
                }
                if (i5 != i2 + 2) {
                    icmpv6Checksum$addU16(intRef, bArr[i5], bArr[i6]);
                }
                i5 += 2;
            }
            if (i5 < i4) {
                icmpv6Checksum$addU16(intRef, bArr[i5], 0);
            }
            intRef.element = (intRef.element & 65535) + (intRef.element >>> 16);
            int i7 = (~intRef.element) & 65535;
            if (i7 == 0) {
                return 65535;
            }
            return i7;
        }

        private static final void icmpv6Checksum$addU16(kotlin.jvm.internal.Ref.IntRef intRef, int i, int i2) {
            intRef.element += ((i & 255) << 8) | (i2 & 255);
            intRef.element = (intRef.element & 65535) + (intRef.element >>> 16);
        }
    }
}
