package com.shilapi.xcertplay.network;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: WifiScanPause.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u0019H\u0016J,\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u0019H\u0016J\u000e\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J$\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u0019H\u0002J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/network/ProcessWifiScanPause;", "Lcom/shilapi/xcertplay/network/WifiScanPauseControl;", "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "JOURNAL", "worker", "Ljava/util/concurrent/ScheduledExecutorService;", "adb", "Lcom/shilapi/xcertplay/hud/LocalAdbShell;", "session", "Lcom/shilapi/xcertplay/network/WifiScanPauseSession;", "retry", "Ljava/util/concurrent/ScheduledFuture;", "acquire", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "app", "Landroid/content/Context;", "owner", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "current", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "log", "Lkotlin/Function1;", "release", "recover", "enqueue", "action", "state", "switch", "Lcom/shilapi/xcertplay/network/WifiScanSwitchResult;", "enabled", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProcessWifiScanPause implements com.shilapi.xcertplay.network.WifiScanPauseControl {
    public static final com.shilapi.xcertplay.network.ProcessWifiScanPause INSTANCE = new com.shilapi.xcertplay.network.ProcessWifiScanPause();
    private static final java.lang.String JOURNAL = "restore_pending";
    private static final java.lang.String PREFS = "diplay_wifi_scan_pause";
    private static final com.shilapi.xcertplay.hud.LocalAdbShell adb;
    private static java.util.concurrent.ScheduledFuture<?> retry;
    private static com.shilapi.xcertplay.network.WifiScanPauseSession session;
    private static final java.util.concurrent.ScheduledExecutorService worker;

    private ProcessWifiScanPause() {
    }

    static {
        java.util.concurrent.ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.network.ProcessWifiScanPause$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.network.ProcessWifiScanPause.worker$lambda$1(runnable);
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewSingleThreadScheduledExecutor, "newSingleThreadScheduledExecutor(...)");
        worker = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        adb = new com.shilapi.xcertplay.hud.LocalAdbShell(com.shilapi.xcertplay.network.WifiScanPause.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread worker$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, com.shilapi.xcertplay.network.WifiScanPause.TAG);
        thread.setDaemon(true);
        return thread;
    }

    @Override // com.shilapi.xcertplay.network.WifiScanPauseControl
    public void acquire(android.content.Context app, final java.lang.Object owner, final kotlin.jvm.functions.Function0<java.lang.Boolean> current, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(current, "current");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        enqueue(app, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ProcessWifiScanPause$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.ProcessWifiScanPause.acquire$lambda$2(owner, current, log, (com.shilapi.xcertplay.network.WifiScanPauseSession) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit acquire$lambda$2(java.lang.Object obj, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.network.WifiScanPauseSession wifiScanPauseSession) throws java.lang.Throwable {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiScanPauseSession, "state");
        com.shilapi.xcertplay.network.WifiScanPauseSession.Outcome outcomeAcquire = wifiScanPauseSession.acquire(obj, function0);
        function1.invoke("Wi-Fi connectivity scans paused=" + outcomeAcquire.getPaused() + " reason=" + outcomeAcquire.getReason() + " api=" + android.os.Build.VERSION.SDK_INT);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit release$lambda$3(kotlin.jvm.functions.Function1 function1, java.lang.Object obj, com.shilapi.xcertplay.network.WifiScanPauseSession wifiScanPauseSession) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiScanPauseSession, "state");
        function1.invoke("Wi-Fi scan pause lease released; cleanup ok=" + wifiScanPauseSession.release(obj));
        return kotlin.Unit.INSTANCE;
    }

    @Override // com.shilapi.xcertplay.network.WifiScanPauseControl
    public void release(android.content.Context app, final java.lang.Object owner, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owner, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        enqueue(app, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ProcessWifiScanPause$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.ProcessWifiScanPause.release$lambda$3(log, owner, (com.shilapi.xcertplay.network.WifiScanPauseSession) obj);
            }
        });
    }

    public final void recover(android.content.Context app) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        enqueue(app, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ProcessWifiScanPause$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.ProcessWifiScanPause.recover$lambda$4((com.shilapi.xcertplay.network.WifiScanPauseSession) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit recover$lambda$4(com.shilapi.xcertplay.network.WifiScanPauseSession wifiScanPauseSession) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiScanPauseSession, "state");
        if (wifiScanPauseSession.fpRescueQueued()) {
            com.shilapi.xcertplay.DiagnosticLog.i(com.shilapi.xcertplay.network.WifiScanPause.TAG, "Wi-Fi scan recovery restored=" + wifiScanPauseSession.recover());
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void enqueue(final android.content.Context app, final kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.network.WifiScanPauseSession, kotlin.Unit> action) {
        worker.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.ProcessWifiScanPause$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.network.ProcessWifiScanPause.enqueue$lambda$8(app, action);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enqueue$lambda$8(final android.content.Context context, kotlin.jvm.functions.Function1 function1) {
        java.lang.Object obj;
        com.shilapi.xcertplay.network.WifiScanPauseSession wifiScanPauseSessionState = INSTANCE.state(context);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            function1.invoke(wifiScanPauseSessionState);
            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.shilapi.xcertplay.DiagnosticLog.w(com.shilapi.xcertplay.network.WifiScanPause.TAG, "Wi-Fi scan recovery will retry", th2);
        }
        if (wifiScanPauseSessionState.fpRescueQueued()) {
            if (retry == null) {
                retry = worker.schedule(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.ProcessWifiScanPause$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.network.ProcessWifiScanPause.enqueue$lambda$8$lambda$7(context);
                    }
                }, 30L, java.util.concurrent.TimeUnit.SECONDS);
            }
        } else {
            java.util.concurrent.ScheduledFuture<?> scheduledFuture = retry;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            retry = null;
            adb.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enqueue$lambda$8$lambda$7(android.content.Context context) {
        com.shilapi.xcertplay.network.ProcessWifiScanPause processWifiScanPause = INSTANCE;
        retry = null;
        processWifiScanPause.recover(context);
    }

    private final com.shilapi.xcertplay.network.WifiScanPauseSession state(final android.content.Context app) {
        com.shilapi.xcertplay.network.WifiScanPauseSession wifiScanPauseSession = session;
        if (wifiScanPauseSession != null) {
            return wifiScanPauseSession;
        }
        final android.content.SharedPreferences sharedPreferences = app.getSharedPreferences(PREFS, 0);
        final com.shilapi.xcertplay.network.WifiScanPauseJournal wifiScanPauseJournal = new com.shilapi.xcertplay.network.WifiScanPauseJournal(sharedPreferences.contains(JOURNAL), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ProcessWifiScanPause$$ExternalSyntheticLambda5
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.ProcessWifiScanPause.state$lambda$10(sharedPreferences, ((java.lang.Boolean) obj).booleanValue()));
            }
        });
        com.shilapi.xcertplay.network.WifiScanPauseSession wifiScanPauseSession2 = new com.shilapi.xcertplay.network.WifiScanPauseSession(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.ProcessWifiScanPause$$ExternalSyntheticLambda6
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.ProcessWifiScanPause.state$lambda$11(app, ((java.lang.Boolean) obj).booleanValue());
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.ProcessWifiScanPause$$ExternalSyntheticLambda7
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(wifiScanPauseJournal.getPending());
            }
        }, new com.shilapi.xcertplay.network.ProcessWifiScanPause.AnonymousClass4(wifiScanPauseJournal));
        session = wifiScanPauseSession2;
        return wifiScanPauseSession2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean state$lambda$10(android.content.SharedPreferences sharedPreferences, boolean z) {
        android.content.SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (z) {
            editorEdit.putBoolean(JOURNAL, true);
        } else {
            editorEdit.remove(JOURNAL);
        }
        return editorEdit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.network.WifiScanSwitchResult state$lambda$11(android.content.Context context, boolean z) {
        return INSTANCE.m640switch(context, z);
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.network.ProcessWifiScanPause$state$4, reason: invalid class name */
    /* JADX INFO: compiled from: WifiScanPause.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Boolean, java.lang.Boolean> {
        AnonymousClass4(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.network.WifiScanPauseJournal.class, "save", "save(Z)Z", 0);
        }

        public final java.lang.Boolean invoke(boolean z) {
            return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.network.WifiScanPauseJournal) this.receiver).save(z));
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            return invoke(((java.lang.Boolean) obj).booleanValue());
        }
    }

    /* JADX INFO: renamed from: switch, reason: not valid java name */
    private final com.shilapi.xcertplay.network.WifiScanSwitchResult m640switch(android.content.Context app, boolean enabled) {
        com.shilapi.xcertplay.hud.LocalAdbShell localAdbShell = adb;
        java.lang.String strRun = localAdbShell.run(app, com.shilapi.xcertplay.network.WifiScanPause.INSTANCE.command(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.adbHelperClasspath(app), enabled), 15000);
        return strRun == null ? com.shilapi.xcertplay.network.WifiScanPause.INSTANCE.fpOpUnanswered(localAdbShell.getLastAccess()) : com.shilapi.xcertplay.network.WifiScanPause.INSTANCE.parse(strRun);
    }
}
