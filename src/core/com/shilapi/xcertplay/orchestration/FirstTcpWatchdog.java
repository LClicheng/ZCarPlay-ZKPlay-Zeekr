package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: FirstTcpWatchdog.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012$\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0006J\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!J\u0006\u0010\"\u001a\u00020\u0014J\u0006\u0010#\u001a\u00020\u0014J\b\u0010$\u001a\u00020\bH\u0002J\b\u0010%\u001a\u00020\bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R,\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0014@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0019R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/FirstTcpWatchdog;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "listener", "Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;", "schedule", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onTimeout", "nowNanos", "timeoutMillis", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLkotlin/jvm/functions/Function1;)V", "getListener", "()Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "terminated", "getTerminated", "()Z", "firstStartNanos", "Ljava/lang/Long;", "firstAcceptNanos", "success", "cancelTimer", "startSessionSent", "sentAtNanos", "accepted", "event", "Lcom/shilapi/xcertplay/airplay/AirPlayTcpAccepted;", "sessionEstablished", "terminate", "expire", "cancel", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FirstTcpWatchdog {
    private kotlin.jvm.functions.Function0<kotlin.Unit> cancelTimer;
    private java.lang.Long firstAcceptNanos;
    private java.lang.Long firstStartNanos;
    private final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity listener;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nowNanos;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onTimeout;
    private final kotlin.jvm.functions.Function2<java.lang.Long, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>> schedule;
    private boolean success;
    private volatile boolean terminated;
    private final long timeoutMillis;

    /* JADX WARN: Multi-variable type inference failed */
    public FirstTcpWatchdog(com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? extends kotlin.jvm.functions.Function0<kotlin.Unit>> function2, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<java.lang.Long> function1, long j, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayListenerIdentity, "listener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "schedule");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onTimeout");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "nowNanos");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "log");
        this.listener = airPlayListenerIdentity;
        this.schedule = function2;
        this.onTimeout = function0;
        this.nowNanos = function1;
        this.timeoutMillis = j;
        this.log = function3;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.orchestration.FirstTcpWatchdog$1, reason: invalid class name */
    /* JADX INFO: compiled from: FirstTcpWatchdog.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.orchestration.FirstTcpWatchdog.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.orchestration.FirstTcpWatchdog.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m703invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    public /* synthetic */ FirstTcpWatchdog(com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function0 function0, com.shilapi.xcertplay.orchestration.FirstTcpWatchdog.AnonymousClass1 anonymousClass1, long j, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(airPlayListenerIdentity, function2, function0, (i & 8) != 0 ? com.shilapi.xcertplay.orchestration.FirstTcpWatchdog.AnonymousClass1.INSTANCE : anonymousClass1, (i & 16) != 0 ? 30000L : j, (i & 32) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.FirstTcpWatchdog$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.orchestration.FirstTcpWatchdog._init_$lambda$0((java.lang.String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: fpFetchTerminated, reason: from getter */
    public final boolean getTerminated() {
        return this.terminated;
    }

    public final synchronized void fpLaunchSessSent(long j) {
        if (!this.terminated && this.firstStartNanos == null) {
            this.firstStartNanos = java.lang.Long.valueOf(j);
            this.log.invoke("StartSession atNs=" + j);
            if (!this.success && this.firstAcceptNanos == null) {
                this.cancelTimer = (kotlin.jvm.functions.Function0) this.schedule.invoke(java.lang.Long.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(this.timeoutMillis - ((((java.lang.Number) this.nowNanos.invoke()).longValue() - j) / ((long) 1000000)), 0L)), new com.shilapi.xcertplay.orchestration.FirstTcpWatchdog$startSessionSent$1(this));
            }
        }
    }

    public final synchronized boolean accepted(com.shilapi.xcertplay.airplay.AirPlayTcpAccepted event) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
        if (!this.terminated && event.getListener() == this.listener && !event.fpFetchInner()) {
            if (this.firstAcceptNanos == null) {
                this.firstAcceptNanos = java.lang.Long.valueOf(event.fpFetchAcceptedAtNanos());
                this.log.invoke("first TCP atNs=" + event.fpFetchAcceptedAtNanos());
            }
            cancel();
            return true;
        }
        return false;
    }

    public final synchronized boolean fpSessEstablished() {
        if (this.terminated) {
            return false;
        }
        if (!this.success) {
            this.log.invoke("session established atNs=" + this.nowNanos.invoke());
        }
        this.success = true;
        cancel();
        return true;
    }

    public final synchronized boolean terminate() {
        if (this.terminated) {
            return false;
        }
        this.terminated = true;
        cancel();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void expire() {
        synchronized (this) {
            if (!this.terminated && !this.success && this.firstAcceptNanos == null && this.firstStartNanos != null) {
                this.terminated = true;
                this.cancelTimer = null;
                this.log.invoke("first TCP timeout atNs=" + this.nowNanos.invoke() + " startNs=" + this.firstStartNanos);
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                this.onTimeout.invoke();
            }
        }
    }

    private final void cancel() {
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.cancelTimer;
        if (function0 != null) {
            function0.invoke();
        }
        this.cancelTimer = null;
    }
}
