package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: WiredStartWatchdog.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eBe\u0012$\u0010\u0002\u001a \u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\u0006J\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u0006J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0004H\u0002J\u0010\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0006H\u0002R,\u0010\u0002\u001a \u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/WiredStartWatchdog;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "schedule", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onTimeout", "secondRequestCanStillGoOut", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onHold", "timeoutMillis", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;J)V", "armed", "finished", "rearmed", "held", "generation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cancelTimer", "startSessionSent", "startSessionSentAgain", "sessionActive", "terminate", "arm", "delayMillis", "expire", "armedGeneration", "cancel", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WiredStartWatchdog {
    public static final long HELD_TIMEOUT_MILLIS = 45000;
    public static final long TIMEOUT_MILLIS = 30000;
    private boolean armed;
    private kotlin.jvm.functions.Function0<kotlin.Unit> cancelTimer;
    private boolean finished;
    private int generation;
    private boolean held;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onHold;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onTimeout;
    private boolean rearmed;
    private final kotlin.jvm.functions.Function2<java.lang.Long, kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.functions.Function0<kotlin.Unit>> schedule;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> secondRequestCanStillGoOut;
    private final long timeoutMillis;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WiredStartWatchdog(kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? extends kotlin.jvm.functions.Function0<kotlin.Unit>> function2, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<java.lang.Boolean> function1, kotlin.jvm.functions.Function0<kotlin.Unit> function3, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "schedule");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onTimeout");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "secondRequestCanStillGoOut");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "onHold");
        this.schedule = function2;
        this.onTimeout = function0;
        this.secondRequestCanStillGoOut = function1;
        this.onHold = function3;
        this.timeoutMillis = j;
    }

    public /* synthetic */ WiredStartWatchdog(kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, kotlin.jvm.functions.Function0 function3, long j, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, function0, (i & 4) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.WiredStartWatchdog$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.orchestration.WiredStartWatchdog._init_$lambda$0());
            }
        } : function1, (i & 8) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.WiredStartWatchdog$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return kotlin.Unit.INSTANCE;
            }
        } : function3, (i & 16) != 0 ? 30000L : j);
    }

    public final synchronized void fpLaunchSessSent() {
        if (!this.armed && !this.finished) {
            this.armed = true;
            arm(this.timeoutMillis);
        }
    }

    public final synchronized void fpLaunchSessSentAgain() {
        if (this.armed && !this.finished && !this.rearmed) {
            this.rearmed = true;
            cancel();
            arm(this.timeoutMillis);
        }
    }

    public final synchronized void sessionActive() {
        this.finished = true;
        cancel();
    }

    public final synchronized void terminate() {
        this.finished = true;
        cancel();
    }

    private final void arm(long delayMillis) {
        final int i = this.generation + 1;
        this.generation = i;
        this.cancelTimer = (kotlin.jvm.functions.Function0) this.schedule.invoke(java.lang.Long.valueOf(delayMillis), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.WiredStartWatchdog$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.orchestration.WiredStartWatchdog.arm$lambda$2(this.f$0, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit arm$lambda$2(com.shilapi.xcertplay.orchestration.WiredStartWatchdog wiredStartWatchdog, int i) {
        wiredStartWatchdog.expire(i);
        return kotlin.Unit.INSTANCE;
    }

    private final void expire(int armedGeneration) {
        synchronized (this) {
            if (!this.finished && armedGeneration == this.generation) {
                boolean z = true;
                if (!this.held && !this.rearmed && ((java.lang.Boolean) this.secondRequestCanStillGoOut.invoke()).booleanValue()) {
                    this.held = true;
                    arm(HELD_TIMEOUT_MILLIS - this.timeoutMillis);
                } else {
                    this.finished = true;
                    this.cancelTimer = null;
                    z = false;
                }
                (z ? this.onHold : this.onTimeout).invoke();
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
