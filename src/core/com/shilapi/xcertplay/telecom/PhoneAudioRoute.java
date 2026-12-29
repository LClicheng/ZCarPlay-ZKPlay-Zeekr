package com.shilapi.xcertplay.telecom;

/* JADX INFO: compiled from: PhoneAudioRoute.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0011J\u0015\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u001b\u001a\u00020\u0011J\r\u0010\u001c\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u001dJ\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/telecom/PhoneAudioRoute;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "getExecutor", "()Ljava/util/concurrent/ScheduledExecutorService;", "executor$delegate", "Lkotlin/Lazy;", "controller", "Lcom/shilapi/xcertplay/telecom/PhoneAudioRouteController;", "watcher", "Lcom/shilapi/xcertplay/telecom/VoipCallWatcher;", "carPlayCallActive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "attach", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "carPlayCall", "active", "voipApp", "voipApp$shared", "settingsChanged", "carPlayCallsUseCarAudio", "ownCarPlayCallActive", "ownCarPlayCallActive$shared", "enabledFor", "reason", "Lcom/shilapi/xcertplay/telecom/PhoneAudioReason;", "syncWatcher", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhoneAudioRoute {
    private static final java.lang.String TAG = "DiPlay-PhoneAudio";
    private static volatile boolean carPlayCallActive;
    private static volatile com.shilapi.xcertplay.telecom.PhoneAudioRouteController controller;
    private static com.shilapi.xcertplay.telecom.VoipCallWatcher watcher;
    public static final com.shilapi.xcertplay.telecom.PhoneAudioRoute INSTANCE = new com.shilapi.xcertplay.telecom.PhoneAudioRoute();

    /* JADX INFO: renamed from: executor$delegate, reason: from kotlin metadata */
    private static final kotlin.Lazy executor = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.telecom.PhoneAudioRoute$$ExternalSyntheticLambda2
        public final java.lang.Object invoke() {
            return com.shilapi.xcertplay.telecom.PhoneAudioRoute.executor_delegate$lambda$2();
        }
    });

    /* JADX INFO: compiled from: PhoneAudioRoute.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.telecom.PhoneAudioReason.values().length];
            try {
                iArr[com.shilapi.xcertplay.telecom.PhoneAudioReason.CARPLAY_CALL.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.telecom.PhoneAudioReason.VOIP_APP.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PhoneAudioRoute() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.util.concurrent.ScheduledExecutorService getExecutor() {
        java.lang.Object value = executor.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (java.util.concurrent.ScheduledExecutorService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.concurrent.ScheduledExecutorService executor_delegate$lambda$2() {
        return java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.telecom.PhoneAudioRoute$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.telecom.PhoneAudioRoute.executor_delegate$lambda$2$lambda$1(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread executor_delegate$lambda$2$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "diplay-phone-audio");
        thread.setDaemon(true);
        return thread;
    }

    public final synchronized void attach(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        final android.content.Context applicationContext = context.getApplicationContext();
        if (controller == null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(applicationContext);
            controller = new com.shilapi.xcertplay.telecom.PhoneAudioRouteController(new com.shilapi.xcertplay.telecom.TelecomPhoneAudioBackend(applicationContext), new com.shilapi.xcertplay.telecom.PhoneAudioRoute.AnonymousClass1(), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.telecom.PhoneAudioRoute$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.telecom.PhoneAudioRoute.attach$lambda$3(applicationContext, (com.shilapi.xcertplay.telecom.PhoneAudioReason) obj));
                }
            }, null, 0L, 0L, 56, null);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(applicationContext);
        fpReconcileWatcher(applicationContext);
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.telecom.PhoneAudioRoute$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: PhoneAudioRoute.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0016J$\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0016¨\u0006\t"}, d2 = {"com/shilapi/xcertplay/telecom/PhoneAudioRoute$attach$1", "Lcom/shilapi/xcertplay/telecom/RouteScheduler;", "execute", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "block", "Lkotlin/Function0;", "schedule", "delayMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements com.shilapi.xcertplay.telecom.RouteScheduler {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void execute$lambda$1(kotlin.jvm.functions.Function0 function0) {
            java.lang.Object obj;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(function0.invoke());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.shilapi.xcertplay.DiagnosticLog.w(com.shilapi.xcertplay.telecom.PhoneAudioRoute.TAG, "phone audio step failed", th2);
            }
        }

        @Override // com.shilapi.xcertplay.telecom.RouteScheduler
        public void execute(final kotlin.jvm.functions.Function0<kotlin.Unit> block) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
            com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE.getExecutor().execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.telecom.PhoneAudioRoute$attach$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.telecom.PhoneAudioRoute.AnonymousClass1.execute$lambda$1(block);
                }
            });
        }

        @Override // com.shilapi.xcertplay.telecom.RouteScheduler
        public kotlin.jvm.functions.Function0<kotlin.Unit> schedule(long delayMillis, final kotlin.jvm.functions.Function0<kotlin.Unit> block) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(block, "block");
            final java.util.concurrent.ScheduledFuture<?> scheduledFutureSchedule = com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE.getExecutor().schedule(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.telecom.PhoneAudioRoute$attach$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.telecom.PhoneAudioRoute.AnonymousClass1.schedule$lambda$3(block);
                }
            }, delayMillis, java.util.concurrent.TimeUnit.MILLISECONDS);
            return new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.telecom.PhoneAudioRoute$attach$1$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.telecom.PhoneAudioRoute.AnonymousClass1.schedule$lambda$4(scheduledFutureSchedule);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void schedule$lambda$3(kotlin.jvm.functions.Function0 function0) {
            java.lang.Object obj;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(function0.invoke());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.shilapi.xcertplay.DiagnosticLog.w(com.shilapi.xcertplay.telecom.PhoneAudioRoute.TAG, "phone audio step failed", th2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit schedule$lambda$4(java.util.concurrent.ScheduledFuture scheduledFuture) {
            scheduledFuture.cancel(false);
            return kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attach$lambda$3(android.content.Context context, com.shilapi.xcertplay.telecom.PhoneAudioReason phoneAudioReason) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(phoneAudioReason, "reason");
        com.shilapi.xcertplay.telecom.PhoneAudioRoute phoneAudioRoute = INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(context);
        return phoneAudioRoute.fpOpEnabledFor(context, phoneAudioReason);
    }

    public final void carPlayCall(boolean active) {
        carPlayCallActive = active;
        com.shilapi.xcertplay.telecom.PhoneAudioRouteController phoneAudioRouteController = controller;
        if (phoneAudioRouteController != null) {
            phoneAudioRouteController.fpAssignWanted(com.shilapi.xcertplay.telecom.PhoneAudioReason.CARPLAY_CALL, active);
        }
    }

    public final void voipApp$shared(boolean active) {
        com.shilapi.xcertplay.telecom.PhoneAudioRouteController phoneAudioRouteController = controller;
        if (phoneAudioRouteController != null) {
            phoneAudioRouteController.fpAssignWanted(com.shilapi.xcertplay.telecom.PhoneAudioReason.VOIP_APP, active);
        }
    }

    public final void settingsChanged(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        attach(context);
        com.shilapi.xcertplay.telecom.PhoneAudioRouteController phoneAudioRouteController = controller;
        if (phoneAudioRouteController != null) {
            phoneAudioRouteController.settingsChanged();
        }
    }

    public final boolean carPlayCallsUseCarAudio() {
        com.shilapi.xcertplay.telecom.PhoneAudioRouteController phoneAudioRouteController = controller;
        return phoneAudioRouteController != null && phoneAudioRouteController.carPlayCallsUseCarAudio();
    }

    public final boolean ownCarPlayCallActive$shared() {
        return carPlayCallActive;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final boolean fpOpEnabledFor(android.content.Context context, com.shilapi.xcertplay.telecom.PhoneAudioReason phoneAudioReason) throws kotlin.NoWhenBranchMatchedException {
        int i = com.shilapi.xcertplay.telecom.PhoneAudioRoute.WhenMappings.$EnumSwitchMapping$0[phoneAudioReason.ordinal()];
        if (i == 1) {
            return com.shilapi.xcertplay.hud.CarAudioSettings.INSTANCE.fpHandsetSoundCourse(context);
        }
        if (i != 2) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return com.shilapi.xcertplay.hud.CarAudioSettings.INSTANCE.phoneAudioRouteApps(context);
    }

    private final synchronized void fpReconcileWatcher(android.content.Context context) {
        com.shilapi.xcertplay.telecom.VoipCallWatcher voipCallWatcher;
        boolean z = android.os.Build.VERSION.SDK_INT >= 26 && com.shilapi.xcertplay.hud.CarAudioSettings.INSTANCE.phoneAudioRouteApps(context);
        if (z && watcher == null) {
            com.shilapi.xcertplay.telecom.VoipCallWatcher voipCallWatcher2 = new com.shilapi.xcertplay.telecom.VoipCallWatcher(context, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.telecom.PhoneAudioRoute$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.telecom.PhoneAudioRoute.syncWatcher$lambda$4(((java.lang.Boolean) obj).booleanValue());
                }
            });
            voipCallWatcher2.start();
            watcher = voipCallWatcher2;
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "watching for voice-over-IP calls in other apps");
        } else if (!z && (voipCallWatcher = watcher) != null) {
            if (voipCallWatcher != null) {
                voipCallWatcher.stop();
            }
            watcher = null;
            voipApp$shared(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit syncWatcher$lambda$4(boolean z) {
        INSTANCE.voipApp$shared(z);
        return kotlin.Unit.INSTANCE;
    }
}
