package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: NtpClock.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u0000 62\u00020\u0001:\u00016B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010 \u001a\u00020\u0017J\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u0017J\u0006\u0010&\u001a\u00020\u001dJ\b\u0010'\u001a\u00020\"H\u0016J\b\u0010(\u001a\u00020\"H\u0002J\b\u0010)\u001a\u00020\"H\u0002J\b\u0010*\u001a\u00020\"H\u0002J\u0018\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0011H\u0002J\u0018\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0011H\u0002J\u0010\u00101\u001a\u00020\"2\u0006\u00102\u001a\u00020-H\u0002J\u0010\u00103\u001a\u00020\"2\u0006\u00104\u001a\u00020\u001aH\u0002J\n\u00105\u001a\u0004\u0018\u00010\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/shilapi/xcertplay/airplay/NtpClock;", "Ljava/io/Closeable;", "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "socketLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clockLock", "socket", "Ljava/net/DatagramSocket;", "receiver", "Ljava/lang/Thread;", "sender", "peer", "Ljava/net/InetSocketAddress;", "clockOffsetNs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "delays", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "delayIndex", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pickCount", "pickRtt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pickOffset", "pendingT1", "Ljava/math/BigInteger;", "synced", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "listen", "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "peerAddress", "Ljava/net/InetAddress;", "port", "syncedNtp", "close", "runSender", "sendRequest", "runReceiver", "handleMessage", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "source", "respondToRequest", "request", "handleResponse", "response", "applyOffset", "offsetSec", "currentSocket", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NtpClock implements java.io.Closeable {
    private static final com.shilapi.xcertplay.airplay.NtpClock.Companion Companion = new com.shilapi.xcertplay.airplay.NtpClock.Companion(null);

    @java.lang.Deprecated
    public static final int DELAY_WINDOW = 8;

    @java.lang.Deprecated
    public static final int NTP_ORIGINATE_OFFSET = 8;

    @java.lang.Deprecated
    public static final int NTP_PACKET_BYTES = 32;

    @java.lang.Deprecated
    public static final int NTP_RECEIVE_OFFSET = 16;

    @java.lang.Deprecated
    public static final int NTP_TRANSMIT_OFFSET = 24;

    @java.lang.Deprecated
    public static final int PICK_COUNT = 2;

    @java.lang.Deprecated
    public static final int PT_REQUEST = 210;

    @java.lang.Deprecated
    public static final int PT_RESPONSE = 211;

    @java.lang.Deprecated
    public static final int RECEIVE_BUFFER_BYTES = 2048;

    @java.lang.Deprecated
    public static final long REQUEST_INTERVAL_MS = 1000;

    @java.lang.Deprecated
    public static final double SLEW_GAIN = 0.125d;

    @java.lang.Deprecated
    public static final double STEP_THRESHOLD_SEC = 0.128d;

    @java.lang.Deprecated
    public static final double TWO32_DOUBLE = 4.294967296E9d;
    private final java.lang.Object clockLock;
    private long clockOffsetNs;
    private int delayIndex;
    private final double[] delays;
    private final com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack;
    private volatile java.net.InetSocketAddress peer;
    private java.math.BigInteger pendingT1;
    private int pickCount;
    private double pickOffset;
    private double pickRtt;
    private java.lang.Thread receiver;
    private final java.util.concurrent.atomic.AtomicBoolean running;
    private java.lang.Thread sender;
    private java.net.DatagramSocket socket;
    private final java.lang.Object socketLock;
    private boolean synced;

    /* JADX WARN: Illegal instructions before constructor call */
    public NtpClock() {
        com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack = null;
        this(airPlayNetworkStack, 1, airPlayNetworkStack);
    }

    public NtpClock(com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayNetworkStack, "networkStack");
        this.networkStack = airPlayNetworkStack;
        this.running = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.socketLock = new java.lang.Object();
        this.clockLock = new java.lang.Object();
        this.clockOffsetNs = com.shilapi.xcertplay.airplay.NtpClockKt.fpOpWallClockNtpOffsetNs(java.lang.System.nanoTime());
        double[] dArr = new double[8];
        for (int i = 0; i < 8; i++) {
            dArr[i] = Double.POSITIVE_INFINITY;
        }
        this.delays = dArr;
        this.pickCount = 2;
        this.pickRtt = Double.POSITIVE_INFINITY;
    }

    public /* synthetic */ NtpClock(com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? com.shilapi.xcertplay.airplay.AirPlayNetworkStack.INSTANCE.fpFetchSys() : airPlayNetworkStack);
    }

    public final int listen() {
        if (this.running.getAndSet(true)) {
            throw new java.lang.IllegalStateException("NtpClock is already running".toString());
        }
        java.net.DatagramSocket datagramSocketOpenDatagramSocket = this.networkStack.openDatagramSocket(java.net.InetAddress.getByName("::"), 0);
        synchronized (this.socketLock) {
            this.socket = datagramSocketOpenDatagramSocket;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.NtpClock$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws java.io.IOException {
                this.f$0.fpOpRunReceiver();
            }
        }, "airplay-ntp-rx");
        thread.setDaemon(true);
        thread.start();
        this.receiver = thread;
        return datagramSocketOpenDatagramSocket.getLocalPort();
    }

    public final void start(java.net.InetAddress peerAddress, int port) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(peerAddress, "peerAddress");
        if (port <= 0) {
            throw new java.lang.IllegalArgumentException("timing port must be positive".toString());
        }
        this.peer = new java.net.InetSocketAddress(peerAddress, port);
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.NtpClock$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpOpRunSender();
            }
        }, "airplay-ntp-tx");
        thread.setDaemon(true);
        thread.start();
        this.sender = thread;
    }

    public final java.math.BigInteger fpOpSyncedNtp() {
        java.math.BigInteger bigIntegerFpOpNtpFromNanos;
        synchronized (this.clockLock) {
            bigIntegerFpOpNtpFromNanos = com.shilapi.xcertplay.airplay.NtpClockKt.fpOpNtpFromNanos(java.lang.System.nanoTime() + this.clockOffsetNs);
        }
        return bigIntegerFpOpNtpFromNanos;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.running.set(false);
        synchronized (this.socketLock) {
            java.net.DatagramSocket datagramSocket = this.socket;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
            this.socket = null;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        java.lang.Thread thread = this.sender;
        if (thread != null) {
            thread.interrupt();
        }
        java.lang.Thread thread2 = this.receiver;
        if (thread2 != null) {
            thread2.interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpRunSender() {
        while (this.running.get()) {
            try {
                try {
                    sendRequest();
                    java.lang.Thread.sleep(1000L);
                } catch (java.lang.Exception unused) {
                    java.lang.Thread.sleep(1000L);
                }
            } catch (java.lang.InterruptedException unused2) {
                return;
            }
        }
    }

    private final void sendRequest() throws java.io.IOException {
        java.net.InetSocketAddress inetSocketAddress = this.peer;
        if (inetSocketAddress == null) {
            return;
        }
        byte[] bArr = new byte[32];
        bArr[0] = -128;
        bArr[1] = -46;
        com.shilapi.xcertplay.airplay.NtpClockKt.fpEmitU16Be(bArr, 2, 7);
        java.math.BigInteger bigIntegerFpOpSyncedNtp = fpOpSyncedNtp();
        synchronized (this.clockLock) {
            this.pendingT1 = bigIntegerFpOpSyncedNtp;
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        kotlin.collections.ArraysKt.copyInto$default(com.shilapi.xcertplay.airplay.NtpClockKt.fpOpNtpBytes(bigIntegerFpOpSyncedNtp), bArr, 24, 0, 0, 12, (java.lang.Object) null);
        java.net.DatagramSocket datagramSocketFpActivePipe = fpActivePipe();
        if (datagramSocketFpActivePipe != null) {
            datagramSocketFpActivePipe.send(new java.net.DatagramPacket(bArr, 32, inetSocketAddress));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpRunReceiver() throws java.io.IOException {
        java.net.DatagramSocket datagramSocketFpActivePipe;
        byte[] bArr = new byte[2048];
        while (this.running.get() && (datagramSocketFpActivePipe = fpActivePipe()) != null) {
            java.net.DatagramPacket datagramPacket = new java.net.DatagramPacket(bArr, 2048);
            try {
                datagramSocketFpActivePipe.receive(datagramPacket);
                byte[] data = datagramPacket.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                byte[] bArrCopyOf = java.util.Arrays.copyOf(data, datagramPacket.getLength());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                java.net.InetAddress address = datagramPacket.getAddress();
                if (bArrCopyOf.length >= 32 && address != null) {
                    handleMessage(bArrCopyOf, new java.net.InetSocketAddress(address, datagramPacket.getPort()));
                }
            } catch (java.lang.Exception unused) {
                if (!this.running.get()) {
                    return;
                }
            }
        }
    }

    private final void handleMessage(byte[] message, java.net.InetSocketAddress source) throws java.io.IOException {
        int i = message[1] & 255;
        if (i == 210) {
            fpRespondToReq(message, source);
            return;
        }
        if (i != 211) {
            return;
        }
        java.net.InetAddress address = source.getAddress();
        java.net.InetSocketAddress inetSocketAddress = this.peer;
        if (kotlin.jvm.internal.Intrinsics.areEqual(address, inetSocketAddress != null ? inetSocketAddress.getAddress() : null)) {
            handleResponse(message);
        }
    }

    private final void fpRespondToReq(byte[] bArr, java.net.InetSocketAddress inetSocketAddress) throws java.io.IOException {
        byte[] bArr2 = new byte[32];
        bArr2[0] = -128;
        bArr2[1] = -45;
        com.shilapi.xcertplay.airplay.NtpClockKt.fpEmitU16Be(bArr2, 2, 7);
        kotlin.collections.ArraysKt.copyInto(bArr, bArr2, 8, 24, 32);
        kotlin.collections.ArraysKt.copyInto$default(com.shilapi.xcertplay.airplay.NtpClockKt.fpOpNtpBytes(fpOpSyncedNtp()), bArr2, 16, 0, 0, 12, (java.lang.Object) null);
        kotlin.collections.ArraysKt.copyInto$default(com.shilapi.xcertplay.airplay.NtpClockKt.fpOpNtpBytes(fpOpSyncedNtp()), bArr2, 24, 0, 0, 12, (java.lang.Object) null);
        java.net.DatagramSocket datagramSocketFpActivePipe = fpActivePipe();
        if (datagramSocketFpActivePipe != null) {
            datagramSocketFpActivePipe.send(new java.net.DatagramPacket(bArr2, 32, inetSocketAddress));
        }
    }

    private final void handleResponse(byte[] response) {
        java.math.BigInteger bigIntegerFpOpSyncedNtp = fpOpSyncedNtp();
        java.math.BigInteger bigIntegerFpScanNtp = com.shilapi.xcertplay.airplay.NtpClockKt.fpScanNtp(response, 8);
        java.math.BigInteger bigIntegerFpScanNtp2 = com.shilapi.xcertplay.airplay.NtpClockKt.fpScanNtp(response, 16);
        java.math.BigInteger bigIntegerFpScanNtp3 = com.shilapi.xcertplay.airplay.NtpClockKt.fpScanNtp(response, 24);
        synchronized (this.clockLock) {
            java.math.BigInteger bigInteger = this.pendingT1;
            if (bigInteger != null && kotlin.jvm.internal.Intrinsics.areEqual(bigInteger, bigIntegerFpScanNtp)) {
                this.pendingT1 = null;
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                double dDoubleValue = (bigIntegerFpScanNtp2.subtract(bigIntegerFpScanNtp).add(bigIntegerFpScanNtp3.subtract(bigIntegerFpOpSyncedNtp)).doubleValue() * 0.5d) / 4.294967296E9d;
                double dDoubleValue2 = bigIntegerFpOpSyncedNtp.subtract(bigIntegerFpScanNtp).subtract(bigIntegerFpScanNtp3.subtract(bigIntegerFpScanNtp2)).doubleValue() / 4.294967296E9d;
                if (dDoubleValue2 < 0.0d) {
                    return;
                }
                if (dDoubleValue2 < this.pickRtt) {
                    this.pickRtt = dDoubleValue2;
                    this.pickOffset = dDoubleValue;
                }
                int i = this.pickCount - 1;
                this.pickCount = i;
                if (i > 0) {
                    return;
                }
                double d = this.pickRtt;
                double d2 = this.pickOffset;
                this.pickCount = 2;
                this.pickRtt = Double.POSITIVE_INFINITY;
                synchronized (this.clockLock) {
                    double[] dArr = this.delays;
                    int length = dArr.length;
                    boolean z = false;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z = true;
                            break;
                        } else if (d > dArr[i2]) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    double[] dArr2 = this.delays;
                    int i3 = this.delayIndex;
                    dArr2[i3] = d;
                    this.delayIndex = (i3 + 1) % 8;
                    if (z) {
                        fpCommitOffset(d2);
                    }
                    kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                }
            }
        }
    }

    private final void fpCommitOffset(double d) {
        boolean z = !this.synced || java.lang.Math.abs(d) > 0.128d;
        if (!z) {
            d *= 0.125d;
        }
        this.clockOffsetNs += java.lang.Math.round(d * 1.0E9d);
        if (z) {
            kotlin.collections.ArraysKt.fill$default(this.delays, Double.POSITIVE_INFINITY, 0, 0, 6, (java.lang.Object) null);
            this.delayIndex = 0;
            this.pendingT1 = null;
            this.synced = true;
        }
    }

    private final java.net.DatagramSocket fpActivePipe() {
        java.net.DatagramSocket datagramSocket;
        synchronized (this.socketLock) {
            datagramSocket = this.socket;
        }
        return datagramSocket;
    }

    /* JADX INFO: compiled from: NtpClock.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/NtpClock$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PT_REQUEST", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PT_RESPONSE", "NTP_PACKET_BYTES", "NTP_ORIGINATE_OFFSET", "NTP_RECEIVE_OFFSET", "NTP_TRANSMIT_OFFSET", "REQUEST_INTERVAL_MS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RECEIVE_BUFFER_BYTES", "STEP_THRESHOLD_SEC", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SLEW_GAIN", "DELAY_WINDOW", "PICK_COUNT", "TWO32_DOUBLE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
