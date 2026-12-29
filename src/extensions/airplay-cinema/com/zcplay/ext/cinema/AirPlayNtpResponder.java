package com.zcplay.ext.cinema;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AirPlayNtpResponder.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0016\u001a\u00020\u0005J\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J\u0006\u0010\u0019\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayNtpResponder;", "", "remoteAddr", "Ljava/net/InetAddress;", "remoteTimingPort", "", "onLog", "Lkotlin/Function1;", "", "", "<init>", "(Ljava/net/InetAddress;ILkotlin/jvm/functions/Function1;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "socket", "Ljava/net/DatagramSocket;", "thread", "Ljava/lang/Thread;", "value", "localPort", "getLocalPort", "()I", "start", "loop", "ds", "stop", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayNtpResponder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long SECONDS_1900_TO_1970 = 2208988800L;
    private volatile int localPort;
    private final Function1<String, Unit> onLog;
    private final InetAddress remoteAddr;
    private final int remoteTimingPort;
    private final AtomicBoolean running;
    private DatagramSocket socket;
    private Thread thread;

    /* JADX WARN: Multi-variable type inference failed */
    public AirPlayNtpResponder(InetAddress inetAddress, int i, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(inetAddress, "remoteAddr");
        Intrinsics.checkNotNullParameter(function1, "onLog");
        this.remoteAddr = inetAddress;
        this.remoteTimingPort = i;
        this.onLog = function1;
        this.running = new AtomicBoolean(false);
    }

    /* JADX INFO: compiled from: AirPlayNtpResponder.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J \u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayNtpResponder$Companion;", "", "<init>", "()V", "SECONDS_1900_TO_1970", "", "writeNtpTimestamp", "", "dst", "", "offset", "", "nowMs", "putBe32", "value", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void fpEmitNtpTimestamp(byte[] bArr, int i, long j) {
            Intrinsics.checkNotNullParameter(bArr, "dst");
            fpPlaceBe32(bArr, i, (j / 1000) + AirPlayNtpResponder.SECONDS_1900_TO_1970);
            fpPlaceBe32(bArr, i + 4, ((j % 1000) * 4294967296L) / 1000);
        }

        private final void fpPlaceBe32(byte[] bArr, int i, long j) {
            bArr[i] = (byte) ((j >>> 24) & 255);
            bArr[i + 1] = (byte) ((j >>> 16) & 255);
            bArr[i + 2] = (byte) ((j >>> 8) & 255);
            bArr[i + 3] = (byte) (j & 255);
        }
    }

    public final int getLocalPort() {
        return this.localPort;
    }

    public final int start() throws SocketException {
        if (!this.running.compareAndSet(false, true)) {
            return this.localPort;
        }
        final DatagramSocket datagramSocket = new DatagramSocket(0);
        datagramSocket.setSoTimeout(300);
        this.socket = datagramSocket;
        this.localPort = datagramSocket.getLocalPort();
        Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.AirPlayNtpResponder$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.loop(datagramSocket);
            }
        }, "ZkCinema-NTP-" + this.localPort);
        thread.setDaemon(true);
        thread.start();
        this.thread = thread;
        return this.localPort;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loop(DatagramSocket ds) {
        byte b;
        byte[] bArr = new byte[32];
        char c = 0;
        byte b2 = -128;
        bArr[0] = -128;
        char c2 = 1;
        bArr[1] = -46;
        char c3 = 2;
        bArr[2] = 0;
        char c4 = 3;
        bArr[3] = 7;
        byte[] bArr2 = new byte[128];
        long j = 0;
        while (this.running.get() && !ds.isClosed()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c5 = c;
            if (this.remoteTimingPort > 0 && jCurrentTimeMillis - j >= 2500) {
                INSTANCE.fpEmitNtpTimestamp(bArr, 24, jCurrentTimeMillis);
                try {
                    Result.Companion companion = Result.Companion;
                    AirPlayNtpResponder airPlayNtpResponder = this;
                    ds.send(new DatagramPacket(bArr, 32, this.remoteAddr, this.remoteTimingPort));
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                j = jCurrentTimeMillis;
            }
            try {
                try {
                    DatagramPacket datagramPacket = new DatagramPacket(bArr2, 128);
                    ds.receive(datagramPacket);
                    if (datagramPacket.getLength() >= 32) {
                        int i = bArr2[c2] & 127;
                        b = b2;
                        if (i == 82) {
                            byte[] bArr3 = new byte[32];
                            bArr3[c5] = b;
                            bArr3[c2] = -45;
                            bArr3[c3] = bArr2[c3];
                            bArr3[c4] = bArr2[c4];
                            System.arraycopy(bArr2, 24, bArr3, 8, 8);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            Companion companion3 = INSTANCE;
                            companion3.fpEmitNtpTimestamp(bArr3, 16, jCurrentTimeMillis2);
                            companion3.fpEmitNtpTimestamp(bArr3, 24, jCurrentTimeMillis2);
                            try {
                                Result.Companion companion4 = Result.Companion;
                                AirPlayNtpResponder airPlayNtpResponder2 = this;
                                ds.send(new DatagramPacket(bArr3, 32, datagramPacket.getAddress(), datagramPacket.getPort()));
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th2) {
                                Result.Companion companion5 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th2));
                            }
                        } else if (i == 83) {
                            try {
                                System.arraycopy(bArr2, 24, bArr, 8, 8);
                            } catch (SocketTimeoutException unused) {
                            }
                        }
                    } else {
                        b = b2;
                    }
                } catch (SocketTimeoutException unused2) {
                }
                c = c5;
                b2 = b;
                c2 = 1;
                c3 = 2;
                c4 = 3;
            } catch (Throwable th3) {
                if (this.running.get()) {
                    this.onLog.invoke("NTP loop stopped: " + th3.getMessage());
                    return;
                }
                return;
            }
        }
    }

    public final void stop() {
        Unit unit;
        this.running.set(false);
        try {
            Result.Companion companion = Result.Companion;
            AirPlayNtpResponder airPlayNtpResponder = this;
            DatagramSocket datagramSocket = this.socket;
            if (datagramSocket != null) {
                datagramSocket.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.socket = null;
        Thread thread = this.thread;
        if (thread != null) {
            thread.interrupt();
        }
        this.thread = null;
        this.localPort = 0;
    }
}
