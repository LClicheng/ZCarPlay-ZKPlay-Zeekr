package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessStartupDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u001d\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0004J\u0006\u0010 \u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0007J\u0006\u0010!\u001a\u00020\u0004J\u0010\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\tH\u0002J\b\u0010$\u001a\u00020\u0007H\u0002J\b\u0010%\u001a\u00020\u0007H\u0016J\u001a\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00042\b\b\u0002\u0010(\u001a\u00020\u0011H\u0002J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0004H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessStartupDiagnostics;", "Ljava/io/Closeable;", "sample", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "intervalMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nowNs", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;JLkotlin/jvm/functions/Function0;)V", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "startedNanos", "authenticated", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifiConfigs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "startRequests", "tcpAccepted", "sessionActive", "firstStartRequestNs", "Ljava/lang/Long;", "firstTcpAfterStartMs", "lastSnapshot", "worker", "Ljava/lang/Thread;", "start", "controlProgress", "message", "connectionAccepted", "summary", "elapsedMillis", "since", "observe", "close", "emitSnapshot", "snapshot", "cached", "emit", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessStartupDiagnostics implements java.io.Closeable {
    private boolean authenticated;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private java.lang.Long firstStartRequestNs;
    private java.lang.Long firstTcpAfterStartMs;
    private final long intervalMillis;
    private volatile java.lang.String lastSnapshot;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nowNs;
    private final kotlin.jvm.functions.Function0<java.lang.String> sample;
    private boolean sessionActive;
    private int startRequests;
    private final long startedNanos;
    private int tcpAccepted;
    private int wifiConfigs;
    private final java.lang.Thread worker;

    /* JADX WARN: Multi-variable type inference failed */
    public WirelessStartupDiagnostics(kotlin.jvm.functions.Function0<java.lang.String> function0, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, long j, kotlin.jvm.functions.Function0<java.lang.Long> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "sample");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "log");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "nowNs");
        this.sample = function0;
        this.log = function1;
        this.intervalMillis = j;
        this.nowNs = function2;
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.startedNanos = ((java.lang.Number) function2.invoke()).longValue();
        this.lastSnapshot = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.WirelessStartupDiagnostics$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.observe();
            }
        }, "diplay-wireless-diagnostics");
        thread.setDaemon(true);
        this.worker = thread;
        if (j <= 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: com.shilapi.xcertplay.network.WirelessStartupDiagnostics$1, reason: invalid class name */
    /* JADX INFO: compiled from: WirelessStartupDiagnostics.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.network.WirelessStartupDiagnostics.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.network.WirelessStartupDiagnostics.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m649invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public /* synthetic */ WirelessStartupDiagnostics(kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function1, long j, com.shilapi.xcertplay.network.WirelessStartupDiagnostics.AnonymousClass1 anonymousClass1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, (i & 4) != 0 ? 10000L : j, (i & 8) != 0 ? com.shilapi.xcertplay.network.WirelessStartupDiagnostics.AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final synchronized void start() {
        if (!this.closed.get() && this.worker.getState() == java.lang.Thread.State.NEW) {
            this.worker.start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004a A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:4:0x000b, B:6:0x000f, B:22:0x004a, B:9:0x0018, B:12:0x0021, B:14:0x002a, B:15:0x0035, B:18:0x003e, B:19:0x0041), top: B:28:0x0001 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final synchronized void fpOpControlProgress(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
        switch (str.hashCode()) {
            case -1259188007:
                if (str.equals("iap2 tx=0x5703 accessory-wifi-configuration")) {
                    this.wifiConfigs++;
                }
                break;
            case -783775991:
                if (str.equals("iap2 authentication accepted")) {
                    this.authenticated = true;
                }
                break;
            case 1114931329:
                if (str.equals("iap2 tx=0x4301 carplay-start-session")) {
                    this.startRequests++;
                    if (this.firstStartRequestNs == null) {
                        this.firstStartRequestNs = (java.lang.Long) this.nowNs.invoke();
                    }
                }
                break;
            case 1638501437:
                if (str.equals("iap2 tx=0x5703 post-transport accessory-wifi-configuration")) {
                    this.wifiConfigs++;
                }
                break;
        }
    }

    public final synchronized void fpConnAccepted() {
        java.lang.Long l;
        this.tcpAccepted++;
        if (this.firstTcpAfterStartMs == null && (l = this.firstStartRequestNs) != null) {
            this.firstTcpAfterStartMs = java.lang.Long.valueOf(fpElapsedMs(l.longValue()));
        }
    }

    public final synchronized void sessionActive() {
        this.sessionActive = true;
    }

    public final synchronized java.lang.String summary() {
        java.lang.String str;
        long jFpElapsedMs;
        boolean z;
        int i;
        int i2;
        int i3;
        boolean z2;
        java.lang.Object objValueOf;
        java.lang.Object obj;
        if (this.sessionActive) {
            str = "none";
        } else if (this.tcpAccepted > 0) {
            str = "AirPlay_protocol";
        } else if (this.startRequests > 0) {
            str = "WiFi_discovery_or_AirPlay_TCP";
        } else {
            str = this.authenticated ? "WiFi_configuration_or_start_request" : "Bluetooth_iAP2_authentication";
        }
        jFpElapsedMs = fpElapsedMs(this.startedNanos);
        z = this.authenticated;
        i = this.wifiConfigs;
        i2 = this.startRequests;
        i3 = this.tcpAccepted;
        z2 = this.sessionActive;
        java.lang.Long l = this.firstStartRequestNs;
        objValueOf = l != null ? java.lang.Long.valueOf(fpElapsedMs(l.longValue())) : "none";
        obj = this.firstTcpAfterStartMs;
        if (obj == null) {
            obj = "none";
        }
        return "wireless startup elapsedMs=" + jFpElapsedMs + " authenticated=" + z + " wifiConfigs=" + i + " startRequests=" + i2 + " tcpAccepted=" + i3 + " sessionActive=" + z2 + " waitingFor=" + str + " startRequestAgeMs=" + objValueOf + " firstTcpAfterStartMs=" + obj;
    }

    private final long fpElapsedMs(long j) {
        return kotlin.ranges.RangesKt.coerceAtLeast(((java.lang.Number) this.nowNs.invoke()).longValue() - j, 0L) / ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void observe() {
        java.lang.String str;
        while (!this.closed.get()) {
            try {
                try {
                    str = (java.lang.String) this.sample.invoke();
                } catch (java.lang.Exception e) {
                    str = "sampling=unavailable failureClass=" + e.getClass().getSimpleName();
                }
                if (this.closed.get()) {
                    return;
                }
                this.lastSnapshot = str;
                emit(summary());
                emitSnapshot$default(this, str, false, 2, null);
                java.lang.Thread.sleep(this.intervalMillis);
            } catch (java.lang.InterruptedException unused) {
                return;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.closed.compareAndSet(false, true)) {
            this.worker.interrupt();
            emit(summary() + " observation=ended");
            fpOpEmitSnapshot(this.lastSnapshot, true);
        }
    }

    static /* synthetic */ void emitSnapshot$default(com.shilapi.xcertplay.network.WirelessStartupDiagnostics wirelessStartupDiagnostics, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        wirelessStartupDiagnostics.fpOpEmitSnapshot(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean emitSnapshot$lambda$2(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return !kotlin.text.StringsKt.isBlank(str);
    }

    private final void fpOpEmitSnapshot(java.lang.String str, boolean z) {
        for (java.lang.String str2 : kotlin.sequences.SequencesKt.take(kotlin.sequences.SequencesKt.filter(kotlin.text.StringsKt.lineSequence(str), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WirelessStartupDiagnostics$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.WirelessStartupDiagnostics.emitSnapshot$lambda$2((java.lang.String) obj));
            }
        }), 4)) {
            emit("wireless snapshot" + (z ? " cached=true" : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO) + " " + str2);
        }
    }

    private final void emit(java.lang.String message) {
        try {
            this.log.invoke(message);
        } catch (java.lang.RuntimeException unused) {
        }
    }
}
