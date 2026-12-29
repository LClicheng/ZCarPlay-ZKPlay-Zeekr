package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayNightMode.kt */
@kotlin.Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0007*\u0001#\b\u0000\u0018\u00002\u00020\u0001:\u000212B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ4\u0010%\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010&\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010'\u001a\u00020\nJ\u000e\u0010(\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0007J\b\u0010)\u001a\u00020\nH\u0002J\u0010\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020\nH\u0002J\b\u0010.\u001a\u00020\nH\u0002J\b\u0010/\u001a\u00020\nH\u0002J\u0010\u00100\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$¨\u00063"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayNightModeController;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "light", "Lcom/shilapi/xcertplay/CarPlayNightModeController$LightSource;", "scheduler", "Lcom/shilapi/xcertplay/CarPlayNightModeController$Scheduler;", "initialNight", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onNightChanged", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeSource", "Lcom/shilapi/xcertplay/NightTimeSource;", "<init>", "(Lcom/shilapi/xcertplay/CarPlayNightModeController$LightSource;Lcom/shilapi/xcertplay/CarPlayNightModeController$Scheduler;ZLkotlin/jvm/functions/Function1;Lcom/shilapi/xcertplay/NightTimeSource;)V", "value", "night", "getNight", "()Z", "mode", "Lcom/shilapi/xcertplay/CarPlayNightMode;", "systemNight", "threshold", "Lcom/shilapi/xcertplay/AmbientLightThreshold;", "delaySeconds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "schedule", "Lcom/shilapi/xcertplay/CarPlayNightSchedule;", "resumed", "listening", "pending", "Ljava/lang/Boolean;", "transition", "Ljava/lang/Runnable;", "scheduleTick", "com/shilapi/xcertplay/CarPlayNightModeController$scheduleTick$1", "Lcom/shilapi/xcertplay/CarPlayNightModeController$scheduleTick$1;", "configure", "resume", com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE, "systemChanged", "applyMode", "onLux", "lux", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stopListening", "applySchedule", "cancelPending", "applyNight", "LightSource", "Scheduler", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayNightModeController {
    private int delaySeconds;
    private final com.shilapi.xcertplay.CarPlayNightModeController.LightSource light;
    private boolean listening;
    private com.shilapi.xcertplay.CarPlayNightMode mode;
    private boolean night;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> onNightChanged;
    private java.lang.Boolean pending;
    private boolean resumed;
    private com.shilapi.xcertplay.CarPlayNightSchedule schedule;
    private final com.shilapi.xcertplay.CarPlayNightModeController$scheduleTick$1 scheduleTick;
    private final com.shilapi.xcertplay.CarPlayNightModeController.Scheduler scheduler;
    private boolean systemNight;
    private com.shilapi.xcertplay.AmbientLightThreshold threshold;
    private final com.shilapi.xcertplay.NightTimeSource timeSource;
    private final java.lang.Runnable transition;

    /* JADX INFO: compiled from: CarPlayNightMode.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH&J\b\u0010\u000b\u001a\u00020\nH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayNightModeController$LightSource;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "available", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getAvailable", "()Z", "start", "onLux", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stop", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface LightSource {
        boolean getAvailable();

        boolean start(kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> onLux);

        void stop();
    }

    /* JADX INFO: compiled from: CarPlayNightMode.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayNightModeController$Scheduler;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "postDelayed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "task", "Ljava/lang/Runnable;", "delayMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remove", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Scheduler {
        void postDelayed(java.lang.Runnable task, long delayMillis);

        void remove(java.lang.Runnable task);
    }

    /* JADX INFO: compiled from: CarPlayNightMode.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.CarPlayNightMode.values().length];
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.SYSTEM.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.DAY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.NIGHT.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.SCHEDULE.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            try {
                iArr[com.shilapi.xcertplay.CarPlayNightMode.AMBIENT.ordinal()] = 5;
            } catch (java.lang.NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.shilapi.xcertplay.CarPlayNightModeController$scheduleTick$1] */
    public CarPlayNightModeController(com.shilapi.xcertplay.CarPlayNightModeController.LightSource lightSource, com.shilapi.xcertplay.CarPlayNightModeController.Scheduler scheduler, boolean z, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> function1, com.shilapi.xcertplay.NightTimeSource nightTimeSource) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lightSource, "light");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onNightChanged");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nightTimeSource, "timeSource");
        this.light = lightSource;
        this.scheduler = scheduler;
        this.onNightChanged = function1;
        this.timeSource = nightTimeSource;
        this.night = z;
        this.mode = com.shilapi.xcertplay.CarPlayNightMode.SYSTEM;
        this.systemNight = z;
        this.threshold = new com.shilapi.xcertplay.AmbientLightThreshold(0, 1, null);
        this.delaySeconds = 2;
        this.schedule = new com.shilapi.xcertplay.CarPlayNightSchedule(0, 0, 3, null);
        this.transition = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayNightModeController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayNightModeController.transition$lambda$0(this.f$0);
            }
        };
        this.scheduleTick = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayNightModeController$scheduleTick$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.this$0.resumed && this.this$0.mode == com.shilapi.xcertplay.CarPlayNightMode.SCHEDULE) {
                    this.this$0.fpCommitQueue();
                }
            }
        };
    }

    public /* synthetic */ CarPlayNightModeController(com.shilapi.xcertplay.CarPlayNightModeController.LightSource lightSource, com.shilapi.xcertplay.CarPlayNightModeController.Scheduler scheduler, boolean z, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.SystemNightTimeSource systemNightTimeSource, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(lightSource, scheduler, z, function1, (i & 16) != 0 ? com.shilapi.xcertplay.SystemNightTimeSource.INSTANCE : systemNightTimeSource);
    }

    public final boolean getNight() {
        return this.night;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void transition$lambda$0(com.shilapi.xcertplay.CarPlayNightModeController carPlayNightModeController) {
        java.lang.Boolean bool = carPlayNightModeController.pending;
        carPlayNightModeController.pending = null;
        if (carPlayNightModeController.resumed && carPlayNightModeController.listening && carPlayNightModeController.mode == com.shilapi.xcertplay.CarPlayNightMode.AMBIENT && bool != null) {
            carPlayNightModeController.applyNight(bool.booleanValue());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void configure$default(com.shilapi.xcertplay.CarPlayNightModeController carPlayNightModeController, com.shilapi.xcertplay.CarPlayNightMode carPlayNightMode, boolean z, com.shilapi.xcertplay.AmbientLightThreshold ambientLightThreshold, int i, com.shilapi.xcertplay.CarPlayNightSchedule carPlayNightSchedule, int i2, java.lang.Object obj) throws kotlin.NoWhenBranchMatchedException {
        if ((i2 & 4) != 0) {
            ambientLightThreshold = new com.shilapi.xcertplay.AmbientLightThreshold(0, 1, null);
        }
        com.shilapi.xcertplay.AmbientLightThreshold ambientLightThreshold2 = ambientLightThreshold;
        if ((i2 & 8) != 0) {
            i = 2;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            carPlayNightSchedule = new com.shilapi.xcertplay.CarPlayNightSchedule(0, 0, 3, null);
        }
        carPlayNightModeController.configure(carPlayNightMode, z, ambientLightThreshold2, i3, carPlayNightSchedule);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void configure(com.shilapi.xcertplay.CarPlayNightMode mode, boolean systemNight, com.shilapi.xcertplay.AmbientLightThreshold threshold, int delaySeconds, com.shilapi.xcertplay.CarPlayNightSchedule schedule) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mode, "mode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(threshold, "threshold");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(schedule, "schedule");
        fpHaltListening();
        this.mode = mode;
        this.systemNight = systemNight;
        this.threshold = threshold;
        this.delaySeconds = kotlin.ranges.RangesKt.coerceIn(delaySeconds, 0, 60);
        this.schedule = schedule;
        fpCommitProfile();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void resume(boolean systemNight) throws kotlin.NoWhenBranchMatchedException {
        this.systemNight = systemNight;
        this.resumed = true;
        fpCommitProfile();
    }

    public final void pause() {
        this.resumed = false;
        fpHaltListening();
    }

    public final void fpSysChanged(boolean z) {
        this.systemNight = z;
        boolean z2 = this.mode == com.shilapi.xcertplay.CarPlayNightMode.AMBIENT && (!this.light.getAvailable() || (this.resumed && !this.listening));
        if (this.mode == com.shilapi.xcertplay.CarPlayNightMode.SYSTEM || z2) {
            applyNight(z);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpCommitProfile() throws kotlin.NoWhenBranchMatchedException {
        int i = com.shilapi.xcertplay.CarPlayNightModeController.WhenMappings.$EnumSwitchMapping$0[this.mode.ordinal()];
        if (i == 1) {
            applyNight(this.systemNight);
            return;
        }
        if (i == 2) {
            applyNight(false);
            return;
        }
        if (i == 3) {
            applyNight(true);
            return;
        }
        if (i == 4) {
            fpCommitQueue();
            return;
        }
        if (i != 5) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        if (!this.light.getAvailable()) {
            applyNight(this.systemNight);
            return;
        }
        if (!this.resumed || this.listening) {
            return;
        }
        boolean zStart = this.light.start(new com.shilapi.xcertplay.CarPlayNightModeController$applyMode$1(this));
        this.listening = zStart;
        if (zStart) {
            return;
        }
        this.light.stop();
        applyNight(this.systemNight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLux(float lux) {
        if (this.resumed && this.listening && this.mode == com.shilapi.xcertplay.CarPlayNightMode.AMBIENT) {
            java.lang.Boolean bool = null;
            if (java.lang.Math.abs(lux) <= Float.MAX_VALUE && lux >= 0.0f) {
                if (!this.night && lux < this.threshold.fpFetchLux()) {
                    bool = true;
                } else if (this.night && lux >= this.threshold.fpFetchLux()) {
                    bool = false;
                }
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(bool, this.pending)) {
                return;
            }
            fpAbortQueued();
            this.pending = bool;
            if (bool != null) {
                int i = this.delaySeconds;
                if (i == 0) {
                    this.transition.run();
                } else {
                    this.scheduler.postDelayed(this.transition, ((long) i) * 1000);
                }
            }
        }
    }

    private final void fpHaltListening() {
        if (this.listening) {
            this.light.stop();
        }
        this.listening = false;
        fpAbortQueued();
        this.scheduler.remove(this.scheduleTick);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpCommitQueue() {
        com.shilapi.xcertplay.NightTimeSnapshot nightTimeSnapshotSnapshot = this.timeSource.snapshot();
        applyNight(this.schedule.isNight(nightTimeSnapshotSnapshot.fpFetchMinuteOfDay()));
        if (this.resumed && this.mode == com.shilapi.xcertplay.CarPlayNightMode.SCHEDULE) {
            this.scheduler.remove(this.scheduleTick);
            this.scheduler.postDelayed(this.scheduleTick, kotlin.ranges.RangesKt.coerceIn(nightTimeSnapshotSnapshot.fpFetchMsUntilUpcomingMinute(), 1L, 60000L));
        }
    }

    private final void fpAbortQueued() {
        this.scheduler.remove(this.transition);
        this.pending = null;
    }

    private final void applyNight(boolean value) {
        if (value == this.night) {
            return;
        }
        this.night = value;
        this.onNightChanged.invoke(java.lang.Boolean.valueOf(value));
    }
}
