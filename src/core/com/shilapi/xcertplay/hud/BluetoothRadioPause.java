package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: BluetoothRadioPause.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0002JF\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00012\b\b\u0002\u0010\u0019\u001a\u00020\t2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00170\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ,\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00012\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00170\u001bJ\u000e\u0010 \u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015J\"\u0010!\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020\tJ\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u0015J.\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\t2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00170\u001bH\u0002J\u0017\u0010)\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¢\u0006\u0002\u0010*J\u0018\u0010+\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010,\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/shilapi/xcertplay/hud/BluetoothRadioPause;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PREFS", "KEY_RESTORE_ENABLED", "STATE_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shell", "Lcom/shilapi/xcertplay/hud/LocalAdbShell;", "worker", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "gate", "lease", "Lcom/shilapi/xcertplay/hud/BluetoothSuspendLease;", "pending", "Ljava/util/concurrent/ScheduledFuture;", "context", "Landroid/content/Context;", "suspend", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "owner", "delayMillis", "log", "Lkotlin/Function1;", "stillActive", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "resume", "onAppOpened", "resumeAndWait", "adapter", "Landroid/bluetooth/BluetoothAdapter;", "timeoutMillis", "isSuspendedByUs", com.shilapi.xcertplay.network.WifiScanPauseMain.RESTORE, "state", "ticket", "radioEnabled", "(Landroid/content/Context;)Ljava/lang/Boolean;", "awaitRadio", "enabled", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothRadioPause {
    private static final java.lang.String KEY_RESTORE_ENABLED = "restore_initially_enabled";
    private static final java.lang.String PREFS = "diplay_bt_suspend";
    private static final long STATE_TIMEOUT_MILLIS = 8000;
    private static com.shilapi.xcertplay.hud.BluetoothSuspendLease lease;
    private static java.util.concurrent.ScheduledFuture<?> pending;
    public static final com.shilapi.xcertplay.hud.BluetoothRadioPause INSTANCE = new com.shilapi.xcertplay.hud.BluetoothRadioPause();
    private static final java.lang.String TAG = "DiPlay-BT-Suspend";
    private static final com.shilapi.xcertplay.hud.LocalAdbShell shell = new com.shilapi.xcertplay.hud.LocalAdbShell(TAG);
    private static final java.util.concurrent.ScheduledExecutorService worker = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda3
        @Override // java.util.concurrent.ThreadFactory
        public final java.lang.Thread newThread(java.lang.Runnable runnable) {
            return com.shilapi.xcertplay.hud.BluetoothRadioPause.worker$lambda$1(runnable);
        }
    });
    private static final java.lang.Object gate = new java.lang.Object();

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean suspend$lambda$9() {
        return true;
    }

    private BluetoothRadioPause() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread worker$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "diplay-bt-suspend");
        thread.setDaemon(true);
        return thread;
    }

    private final com.shilapi.xcertplay.hud.BluetoothSuspendLease lease(android.content.Context context) {
        com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease;
        synchronized (gate) {
            bluetoothSuspendLease = lease;
            if (bluetoothSuspendLease == null) {
                final com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause = INSTANCE;
                final android.content.Context applicationContext = context.getApplicationContext();
                final android.content.SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(PREFS, 0);
                com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease2 = new com.shilapi.xcertplay.hud.BluetoothSuspendLease(new com.shilapi.xcertplay.hud.BluetoothRestoreJournal() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$lease$1$1$1
                    @Override // com.shilapi.xcertplay.hud.BluetoothRestoreJournal
                    public boolean pending() {
                        return sharedPreferences.getBoolean("restore_initially_enabled", false);
                    }

                    @Override // com.shilapi.xcertplay.hud.BluetoothRestoreJournal
                    public boolean write(boolean pending2) {
                        return sharedPreferences.edit().putBoolean("restore_initially_enabled", pending2).commit();
                    }
                }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda4
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.hud.BluetoothRadioPause.lease$lambda$7$lambda$6$lambda$2(this.f$0, applicationContext);
                    }
                }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda5
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return com.shilapi.xcertplay.hud.BluetoothRadioPause.lease$lambda$7$lambda$6$lambda$3(applicationContext, ((java.lang.Boolean) obj).booleanValue());
                    }
                }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda6
                    public final java.lang.Object invoke(java.lang.Object obj) {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.BluetoothRadioPause.lease$lambda$7$lambda$6$lambda$4(this.f$0, applicationContext, ((java.lang.Boolean) obj).booleanValue()));
                    }
                });
                lease = bluetoothSuspendLease2;
                bluetoothSuspendLease = bluetoothSuspendLease2;
            }
        }
        return bluetoothSuspendLease;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean lease$lambda$7$lambda$6$lambda$2(com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause, android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNull(context);
        return bluetoothRadioPause.fpOpRadioEnabled(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit lease$lambda$7$lambda$6$lambda$3(android.content.Context context, boolean z) {
        com.shilapi.xcertplay.hud.LocalAdbShell localAdbShell = shell;
        kotlin.jvm.internal.Intrinsics.checkNotNull(context);
        localAdbShell.run(context, z ? "svc bluetooth enable" : "svc bluetooth disable");
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lease$lambda$7$lambda$6$lambda$4(com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause, android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNull(context);
        return bluetoothRadioPause.fpOpAwaitRadio(context, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void suspend$default(com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause, android.content.Context context, java.lang.Object obj, long j, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj2) {
        if ((i & 4) != 0) {
            j = 10000;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda7
                public final java.lang.Object invoke(java.lang.Object obj3) {
                    return com.shilapi.xcertplay.hud.BluetoothRadioPause.suspend$lambda$8((java.lang.String) obj3);
                }
            };
        }
        kotlin.jvm.functions.Function1 function2 = function1;
        if ((i & 16) != 0) {
            function0 = new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda8
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.BluetoothRadioPause.suspend$lambda$9());
                }
            };
        }
        bluetoothRadioPause.suspend(context, obj, j2, function2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit suspend$lambda$8(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final void suspend(android.content.Context context, java.lang.Object owner, long delayMillis, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log, kotlin.jvm.functions.Function0<java.lang.Boolean> stillActive) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stillActive, "stillActive");
        synchronized (gate) {
            if (((java.lang.Boolean) stillActive.invoke()).booleanValue()) {
                final com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLeaseLease = INSTANCE.lease(context);
                java.lang.Long lBegin = bluetoothSuspendLeaseLease.begin(owner);
                if (lBegin != null) {
                    final long jLongValue = lBegin.longValue();
                    java.util.concurrent.ScheduledFuture<?> scheduledFuture = pending;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    long jCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(delayMillis, 0L);
                    log.invoke("car Bluetooth pause in " + java.util.concurrent.TimeUnit.MILLISECONDS.toSeconds(jCoerceAtLeast) + " s");
                    pending = worker.schedule(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda11
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.shilapi.xcertplay.hud.BluetoothRadioPause.suspend$lambda$11$lambda$10(bluetoothSuspendLeaseLease, jLongValue, log);
                        }
                    }, jCoerceAtLeast, java.util.concurrent.TimeUnit.MILLISECONDS);
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void suspend$lambda$11$lambda$10(com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease, long j, kotlin.jvm.functions.Function1 function1) {
        java.lang.Boolean boolFpOpRadioEnabled = bluetoothSuspendLease.fpOpRadioEnabled();
        boolean zSuspend = bluetoothSuspendLease.suspend(j);
        com.shilapi.xcertplay.hud.BluetoothPauseOutcome bluetoothPauseOutcome = com.shilapi.xcertplay.hud.BluetoothPauseOutcome.INSTANCE;
        boolean z = zSuspend || bluetoothSuspendLease.isCurrent(j);
        com.shilapi.xcertplay.adb.LocalAdb.Access lastAccess = shell.getLastAccess();
        java.lang.String strDescribe = bluetoothPauseOutcome.describe(zSuspend, boolFpOpRadioEnabled, z, lastAccess != null ? lastAccess.name() : null);
        if (zSuspend) {
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, strDescribe);
        } else {
            com.shilapi.xcertplay.DiagnosticLog.w(TAG, strDescribe + "; recovery retained if needed");
        }
        function1.invoke(strDescribe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void resume$default(com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause, android.content.Context context, java.lang.Object obj, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj2) {
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj3) {
                    return com.shilapi.xcertplay.hud.BluetoothRadioPause.resume$lambda$12((java.lang.String) obj3);
                }
            };
        }
        bluetoothRadioPause.resume(context, obj, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit resume$lambda$12(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final void resume(android.content.Context context, java.lang.Object owner, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        synchronized (gate) {
            final com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLeaseLease = INSTANCE.lease(context);
            java.lang.Long lEnd = bluetoothSuspendLeaseLease.end(owner);
            if (lEnd == null && (lEnd = bluetoothSuspendLeaseLease.fpRescueOnClientEnter()) == null) {
                return;
            }
            final long jLongValue = lEnd.longValue();
            java.util.concurrent.ScheduledFuture<?> scheduledFuture = pending;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            pending = null;
            worker.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.hud.BluetoothRadioPause.resume$lambda$14$lambda$13(bluetoothSuspendLeaseLease, jLongValue, log);
                }
            });
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resume$lambda$14$lambda$13(com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease, long j, kotlin.jvm.functions.Function1 function1) {
        INSTANCE.restore(bluetoothSuspendLease, j, function1);
    }

    public final void fpOnClientOpened(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        synchronized (gate) {
            final com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLeaseLease = INSTANCE.lease(context);
            java.lang.Long lFpRescueOnClientEnter = bluetoothSuspendLeaseLease.fpRescueOnClientEnter();
            if (lFpRescueOnClientEnter != null) {
                final long jLongValue = lFpRescueOnClientEnter.longValue();
                java.util.concurrent.ScheduledFuture<?> scheduledFuture = pending;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                pending = null;
                worker.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.hud.BluetoothRadioPause.onAppOpened$lambda$16$lambda$15(bluetoothSuspendLeaseLease, jLongValue);
                    }
                });
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAppOpened$lambda$16$lambda$15(com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease, long j) {
        restore$default(INSTANCE, bluetoothSuspendLease, j, null, 4, null);
    }

    public static /* synthetic */ boolean resumeAndWait$default(com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause, android.content.Context context, android.bluetooth.BluetoothAdapter bluetoothAdapter, long j, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            j = 8000;
        }
        return bluetoothRadioPause.fpContinueAndAwait(context, bluetoothAdapter, j);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    public final boolean fpContinueAndAwait(android.content.Context context, android.bluetooth.BluetoothAdapter bluetoothAdapter, long j) {
        java.util.concurrent.Future futureSubmit;
        java.lang.Object obj;
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        synchronized (gate) {
            final com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLeaseLease = INSTANCE.lease(context);
            final long jFpOpBeforeHandshake = bluetoothSuspendLeaseLease.fpOpBeforeHandshake();
            java.util.concurrent.ScheduledFuture<?> scheduledFuture = pending;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            pending = null;
            futureSubmit = worker.submit(new java.util.concurrent.Callable() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda1
                @Override // java.util.concurrent.Callable
                public final java.lang.Object call() {
                    return com.shilapi.xcertplay.hud.BluetoothRadioPause.resumeAndWait$lambda$18$lambda$17(bluetoothSuspendLeaseLease, jFpOpBeforeHandshake);
                }
            });
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause = this;
            if (!((java.lang.Boolean) futureSubmit.get(kotlin.ranges.RangesKt.coerceAtLeast(j, 1L), java.util.concurrent.TimeUnit.MILLISECONDS)).booleanValue() || bluetoothAdapter == null) {
                z = false;
            } else {
                boolean zIsEnabled = bluetoothAdapter.isEnabled();
                z = true;
                if (!zIsEnabled) {
                    z = false;
                }
            }
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean resumeAndWait$lambda$18$lambda$17(com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease, long j) {
        return java.lang.Boolean.valueOf(bluetoothSuspendLease.restore(j));
    }

    public final boolean fpVerifySuspendedByUs(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext.getSharedPreferences(PREFS, 0).getBoolean(KEY_RESTORE_ENABLED, false)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(applicationContext);
            if (kotlin.jvm.internal.Intrinsics.areEqual(fpOpRadioEnabled(applicationContext), false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void restore$default(com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause, com.shilapi.xcertplay.hud.BluetoothSuspendLease bluetoothSuspendLease, long j, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hud.BluetoothRadioPause$$ExternalSyntheticLambda9
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.hud.BluetoothRadioPause.restore$lambda$20((java.lang.String) obj2);
                }
            };
        }
        bluetoothRadioPause.restore(bluetoothSuspendLease, j, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit restore$lambda$20(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    private final void restore(com.shilapi.xcertplay.hud.BluetoothSuspendLease state, long ticket, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        boolean zIsSuspended = state.isSuspended();
        if (state.restore(ticket)) {
            if (zIsSuspended) {
                log.invoke("car Bluetooth back on");
            }
        } else {
            com.shilapi.xcertplay.DiagnosticLog.w(TAG, "Bluetooth recovery incomplete or superseded");
            if (zIsSuspended) {
                log.invoke("car Bluetooth recovery incomplete; DiPlay retries when it opens again");
            }
        }
    }

    private final java.lang.Boolean fpOpRadioEnabled(android.content.Context context) {
        java.lang.Object obj;
        android.bluetooth.BluetoothAdapter defaultAdapter;
        java.lang.Boolean bool;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.BluetoothRadioPause bluetoothRadioPause = this;
            android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) context.getSystemService(android.bluetooth.BluetoothManager.class);
            if ((bluetoothManager != null && (defaultAdapter = bluetoothManager.getAdapter()) != null) || (defaultAdapter = android.bluetooth.BluetoothAdapter.getDefaultAdapter()) != null) {
                int state = defaultAdapter.getState();
                if (state != 10) {
                    bool = state != 12 ? null : true;
                } else {
                    bool = false;
                }
            }
            obj = kotlin.Result.constructor-impl(bool);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (java.lang.Boolean) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }

    private final boolean fpOpAwaitRadio(android.content.Context context, boolean z) {
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() + 8000;
        while (android.os.SystemClock.elapsedRealtime() < jElapsedRealtime) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(fpOpRadioEnabled(context), java.lang.Boolean.valueOf(z))) {
                return true;
            }
            android.os.SystemClock.sleep(100L);
        }
        return kotlin.jvm.internal.Intrinsics.areEqual(fpOpRadioEnabled(context), java.lang.Boolean.valueOf(z));
    }
}
