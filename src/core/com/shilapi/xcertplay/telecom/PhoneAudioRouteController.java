package com.shilapi.xcertplay.telecom;

/* JADX INFO: compiled from: PhoneAudioRoute.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\tJ\u0006\u0010\u001b\u001a\u00020\u0016J\u0006\u0010\u001c\u001a\u00020\tJ\b\u0010\u001d\u001a\u00020\tH\u0002J\b\u0010\u001e\u001a\u00020\tH\u0002J\b\u0010\u001f\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/telecom/PhoneAudioRouteController;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "backend", "Lcom/shilapi/xcertplay/telecom/PhoneAudioBackend;", "scheduler", "Lcom/shilapi/xcertplay/telecom/RouteScheduler;", "enabled", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/telecom/PhoneAudioReason;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "now", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "releaseDelayMillis", "failureBackoffMillis", "<init>", "(Lcom/shilapi/xcertplay/telecom/PhoneAudioBackend;Lcom/shilapi/xcertplay/telecom/RouteScheduler;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;JJ)V", "lock", "wanted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "held", "cancelRelease", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "failedAt", "setWanted", "reason", "value", "settingsChanged", "carPlayCallsUseCarAudio", "failedRecently", "needed", "evaluate", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhoneAudioRouteController {
    public static final long FAILURE_BACKOFF_MILLIS = 300000;
    private static final long NEVER = Long.MIN_VALUE;
    public static final long RELEASE_DELAY_MILLIS = 2000;
    private static final java.lang.String TAG = "DiPlay-PhoneAudio";
    private final com.shilapi.xcertplay.telecom.PhoneAudioBackend backend;
    private kotlin.jvm.functions.Function0<kotlin.Unit> cancelRelease;
    private final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.telecom.PhoneAudioReason, java.lang.Boolean> enabled;
    private volatile long failedAt;
    private final long failureBackoffMillis;
    private boolean held;
    private final java.lang.Object lock;
    private final kotlin.jvm.functions.Function0<java.lang.Long> now;
    private final long releaseDelayMillis;
    private final com.shilapi.xcertplay.telecom.RouteScheduler scheduler;
    private final java.util.Set<com.shilapi.xcertplay.telecom.PhoneAudioReason> wanted;

    /* JADX WARN: Multi-variable type inference failed */
    public PhoneAudioRouteController(com.shilapi.xcertplay.telecom.PhoneAudioBackend phoneAudioBackend, com.shilapi.xcertplay.telecom.RouteScheduler routeScheduler, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.telecom.PhoneAudioReason, java.lang.Boolean> function1, kotlin.jvm.functions.Function0<java.lang.Long> function0, long j, long j2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phoneAudioBackend, "backend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(routeScheduler, "scheduler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "enabled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "now");
        this.backend = phoneAudioBackend;
        this.scheduler = routeScheduler;
        this.enabled = function1;
        this.now = function0;
        this.releaseDelayMillis = j;
        this.failureBackoffMillis = j2;
        this.lock = new java.lang.Object();
        this.wanted = new java.util.LinkedHashSet();
        this.failedAt = NEVER;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.telecom.PhoneAudioRouteController$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAudioRoute.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.telecom.PhoneAudioRouteController.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.telecom.PhoneAudioRouteController.AnonymousClass1();

        AnonymousClass1() {
            super(0, java.lang.System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m709invoke() {
            return java.lang.Long.valueOf(java.lang.System.currentTimeMillis());
        }
    }

    public /* synthetic */ PhoneAudioRouteController(com.shilapi.xcertplay.telecom.PhoneAudioBackend phoneAudioBackend, com.shilapi.xcertplay.telecom.RouteScheduler routeScheduler, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.telecom.PhoneAudioRouteController.AnonymousClass1 anonymousClass1, long j, long j2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(phoneAudioBackend, routeScheduler, function1, (i & 8) != 0 ? com.shilapi.xcertplay.telecom.PhoneAudioRouteController.AnonymousClass1.INSTANCE : anonymousClass1, (i & 16) != 0 ? 2000L : j, (i & 32) != 0 ? 300000L : j2);
    }

    public final void fpAssignWanted(com.shilapi.xcertplay.telecom.PhoneAudioReason phoneAudioReason, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phoneAudioReason, "reason");
        synchronized (this.lock) {
            try {
                if (z) {
                    this.wanted.add(phoneAudioReason);
                } else {
                    this.wanted.remove(phoneAudioReason);
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        evaluate();
    }

    public final void settingsChanged() {
        evaluate();
    }

    public final boolean carPlayCallsUseCarAudio() {
        return ((java.lang.Boolean) this.enabled.invoke(com.shilapi.xcertplay.telecom.PhoneAudioReason.CARPLAY_CALL)).booleanValue() && !fpOpFailedRecently();
    }

    private final boolean fpOpFailedRecently() {
        return this.failedAt != NEVER && ((java.lang.Number) this.now.invoke()).longValue() - this.failedAt < this.failureBackoffMillis;
    }

    private final boolean fpOpNeeded() {
        java.util.List list;
        synchronized (this.lock) {
            list = kotlin.collections.CollectionsKt.toList(this.wanted);
        }
        java.util.List list2 = list;
        kotlin.jvm.functions.Function1<com.shilapi.xcertplay.telecom.PhoneAudioReason, java.lang.Boolean> function1 = this.enabled;
        if ((list2 instanceof java.util.Collection) && list2.isEmpty()) {
            return false;
        }
        java.util.Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((java.lang.Boolean) function1.invoke(it.next())).booleanValue()) {
                return !fpOpFailedRecently();
            }
        }
        return false;
    }

    private final void evaluate() {
        this.scheduler.execute(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.telecom.PhoneAudioRouteController$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.telecom.PhoneAudioRouteController.evaluate$lambda$3(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit evaluate$lambda$3(final com.shilapi.xcertplay.telecom.PhoneAudioRouteController phoneAudioRouteController) {
        if (phoneAudioRouteController.fpOpNeeded()) {
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = phoneAudioRouteController.cancelRelease;
            if (function0 != null) {
                function0.invoke();
            }
            phoneAudioRouteController.cancelRelease = null;
            if (!phoneAudioRouteController.held || !phoneAudioRouteController.backend.isActive()) {
                phoneAudioRouteController.held = false;
                if (phoneAudioRouteController.backend.start()) {
                    phoneAudioRouteController.held = true;
                    com.shilapi.xcertplay.DiagnosticLog.i(TAG, "car phone audio state on");
                } else {
                    phoneAudioRouteController.failedAt = ((java.lang.Number) phoneAudioRouteController.now.invoke()).longValue();
                    com.shilapi.xcertplay.DiagnosticLog.w(TAG, "Telecom refused the call that selects the car's phone audio state");
                }
            }
        } else if (phoneAudioRouteController.held && phoneAudioRouteController.cancelRelease == null) {
            phoneAudioRouteController.cancelRelease = phoneAudioRouteController.scheduler.schedule(phoneAudioRouteController.releaseDelayMillis, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.telecom.PhoneAudioRouteController$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.telecom.PhoneAudioRouteController.evaluate$lambda$3$lambda$2(this.f$0);
                }
            });
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit evaluate$lambda$3$lambda$2(com.shilapi.xcertplay.telecom.PhoneAudioRouteController phoneAudioRouteController) {
        phoneAudioRouteController.cancelRelease = null;
        if (!phoneAudioRouteController.fpOpNeeded()) {
            phoneAudioRouteController.backend.stop();
            phoneAudioRouteController.held = false;
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "car phone audio state off");
        }
        return kotlin.Unit.INSTANCE;
    }
}
