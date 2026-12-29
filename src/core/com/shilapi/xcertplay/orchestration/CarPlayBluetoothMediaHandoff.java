package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayBluetoothMediaHandoff.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0000\u0018\u0000 -2\u00060\u0001j\u0002`\u0002:\u0003+,-Bu\u0012,\u0010\u0003\u001a(\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0012\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u001b\u001a\u00020\bJ\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\b\u0010 \u001a\u00020\u000bH\u0002J(\u0010!\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001a2\b\b\u0002\u0010\"\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0002J\u0018\u0010$\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\rH\u0002J\u0014\u0010&\u001a\u00020\b2\n\u0010'\u001a\u00060\u0001j\u0002`\u0002H\u0002J\u0010\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\rH\u0002J\b\u0010*\u001a\u00020\bH\u0016R4\u0010\u0003\u001a(\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0012\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "open", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff$Profile;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stillActive", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "executor", "Ljava/util/concurrent/Executor;", "main", "Landroid/os/Handler;", "reason", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/Executor;Landroid/os/Handler;Ljava/lang/String;)V", "started", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "attempts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff$Attempt;", "start", "connected", "attempt", "verify", "check", "active", "submit", "allowEnded", "action", "finish", "outcome", "release", "proxy", "note", "message", "close", "Profile", "Attempt", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayBluetoothMediaHandoff implements java.lang.AutoCloseable {
    public static final int A2DP_SINK = 11;
    public static final int HEADSET_CLIENT = 16;
    private final java.util.List<com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt> attempts;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private final java.util.concurrent.Executor executor;
    private final android.os.Handler main;
    private final kotlin.jvm.functions.Function2<java.lang.Integer, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile, kotlin.Unit>, java.lang.AutoCloseable> open;
    private final java.lang.String reason;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> report;
    private final java.util.concurrent.atomic.AtomicBoolean started;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> stillActive;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Companion INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Companion(null);
    private static final java.util.concurrent.ThreadPoolExecutor worker = new java.util.concurrent.ThreadPoolExecutor(1, 1, 0, java.util.concurrent.TimeUnit.MILLISECONDS, new java.util.concurrent.ArrayBlockingQueue(64), new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$$ExternalSyntheticLambda2
        @Override // java.util.concurrent.ThreadFactory
        public final java.lang.Thread newThread(java.lang.Runnable runnable) {
            return com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.worker$lambda$14(runnable);
        }
    }, new java.util.concurrent.ThreadPoolExecutor.AbortPolicy());

    /* JADX INFO: compiled from: CarPlayBluetoothMediaHandoff.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\b`\u0018\u00002\u00060\u0001j\u0002`\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff$Profile;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "connectionState", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "disconnect", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Profile extends java.lang.AutoCloseable {
        int connectionState();

        boolean disconnect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CarPlayBluetoothMediaHandoff(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile, kotlin.Unit>, ? extends java.lang.AutoCloseable> function2, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, java.util.concurrent.Executor executor, android.os.Handler handler, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "open");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "stillActive");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "main");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "reason");
        this.open = function2;
        this.stillActive = function0;
        this.report = function1;
        this.executor = executor;
        this.main = handler;
        this.reason = str;
        this.started = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        int[] iArr = {11, 16, 2, 1};
        java.util.ArrayList arrayList = new java.util.ArrayList(4);
        for (int i = 0; i < 4; i++) {
            arrayList.add(new com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt(iArr[i]));
        }
        this.attempts = arrayList;
    }

    public /* synthetic */ CarPlayBluetoothMediaHandoff(kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function1, java.util.concurrent.ThreadPoolExecutor threadPoolExecutor, android.os.Handler handler, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, function0, function1, (i & 8) != 0 ? worker : threadPoolExecutor, (i & 16) != 0 ? new android.os.Handler(android.os.Looper.getMainLooper()) : handler, (i & 32) != 0 ? "after Wi-Fi tunnel ready" : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarPlayBluetoothMediaHandoff.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u0012j\u0004\u0018\u0001`\u00130\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff$Attempt;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "getId", "()I", "ended", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getEnded", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "proxy", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff$Profile;", "getProxy", "()Ljava/util/concurrent/atomic/AtomicReference;", "binding", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "getBinding", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Attempt {
        private final int id;
        private final java.util.concurrent.atomic.AtomicBoolean ended = new java.util.concurrent.atomic.AtomicBoolean(false);
        private final java.util.concurrent.atomic.AtomicReference<com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile> proxy = new java.util.concurrent.atomic.AtomicReference<>();
        private final java.util.concurrent.atomic.AtomicReference<java.lang.AutoCloseable> binding = new java.util.concurrent.atomic.AtomicReference<>();

        public Attempt(int i) {
            this.id = i;
        }

        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: fpFetchEnded, reason: from getter */
        public final java.util.concurrent.atomic.AtomicBoolean getEnded() {
            return this.ended;
        }

        public final java.util.concurrent.atomic.AtomicReference<com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile> fpFetchProxy() {
            return this.proxy;
        }

        public final java.util.concurrent.atomic.AtomicReference<java.lang.AutoCloseable> fpFetchBinding() {
            return this.binding;
        }
    }

    public final void start() {
        if (this.started.compareAndSet(false, true) && active()) {
            note("requested " + this.reason);
            for (final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt : this.attempts) {
                this.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.finish(attempt, "timeout");
                    }
                }, 3000L);
                submit$default(this, attempt, false, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$$ExternalSyntheticLambda8
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.start$lambda$3(this.f$0, attempt);
                    }
                }, 2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$3(final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff, final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt) {
        java.lang.AutoCloseable autoCloseable = (java.lang.AutoCloseable) carPlayBluetoothMediaHandoff.open.invoke(java.lang.Integer.valueOf(attempt.getId()), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.start$lambda$3$lambda$2(attempt, carPlayBluetoothMediaHandoff, (com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile) obj);
            }
        });
        attempt.fpFetchBinding().set(autoCloseable);
        if (autoCloseable == null) {
            carPlayBluetoothMediaHandoff.finish(attempt, "unavailable");
        } else if (attempt.getEnded().get()) {
            carPlayBluetoothMediaHandoff.finish(attempt, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$3$lambda$2(final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt, final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff, com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile profile) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(profile, "proxy");
        if (com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(attempt.fpFetchProxy(), null, profile)) {
            carPlayBluetoothMediaHandoff.submit(attempt, true, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$$ExternalSyntheticLambda6
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.start$lambda$3$lambda$2$lambda$1(this.f$0, attempt);
                }
            });
        } else {
            carPlayBluetoothMediaHandoff.release(profile);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$3$lambda$2$lambda$1(com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff, com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt) {
        carPlayBluetoothMediaHandoff.connected(attempt);
        return kotlin.Unit.INSTANCE;
    }

    private final void connected(com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt) {
        if (!active() || attempt.getEnded().get()) {
            finish(attempt, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
            return;
        }
        com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile profile = attempt.fpFetchProxy().get();
        if (profile == null) {
            return;
        }
        int iConnectionState = profile.connectionState();
        if (iConnectionState == 0) {
            finish(attempt, "already-disconnected");
            return;
        }
        if (iConnectionState != 2 && iConnectionState != 1) {
            finish(attempt, "disconnecting");
            return;
        }
        if (!active() || attempt.getEnded().get()) {
            finish(attempt, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
            return;
        }
        if (!profile.disconnect()) {
            finish(attempt, "disconnect-refused");
            return;
        }
        note("profile=" + attempt.getId() + " disconnect-requested");
        verify(attempt, 0);
    }

    private final void verify(final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt, final int check) {
        this.main.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.verify$lambda$5(this.f$0, attempt, check);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verify$lambda$5(final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff, final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt, final int i) {
        submit$default(carPlayBluetoothMediaHandoff, attempt, false, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.verify$lambda$5$lambda$4(attempt, carPlayBluetoothMediaHandoff, i);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit verify$lambda$5$lambda$4(com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt, com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff, int i) {
        com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile profile = attempt.fpFetchProxy().get();
        if (profile != null && profile.connectionState() == 0) {
            carPlayBluetoothMediaHandoff.finish(attempt, "disconnected");
        } else if (i < 2) {
            carPlayBluetoothMediaHandoff.verify(attempt, i + 1);
        } else {
            carPlayBluetoothMediaHandoff.finish(attempt, "still-connected");
        }
        return kotlin.Unit.INSTANCE;
    }

    private final boolean active() {
        java.lang.Object obj;
        if (this.closed.get()) {
            return false;
        }
        kotlin.jvm.functions.Function0<java.lang.Boolean> function0 = this.stillActive;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(function0.invoke());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    static /* synthetic */ void submit$default(com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff, com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt, boolean z, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        carPlayBluetoothMediaHandoff.submit(attempt, z, function0);
    }

    private final void submit(final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt, final boolean allowEnded, final kotlin.jvm.functions.Function0<kotlin.Unit> action) {
        try {
            this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.submit$lambda$6(allowEnded, this, attempt, action);
                }
            });
        } catch (java.lang.Throwable unused) {
            finish(attempt, "queue-unavailable");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submit$lambda$6(boolean z, com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff, com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt, kotlin.jvm.functions.Function0 function0) {
        java.lang.Throwable targetException;
        if (!z) {
            try {
                if (!carPlayBluetoothMediaHandoff.active() || attempt.getEnded().get()) {
                    carPlayBluetoothMediaHandoff.finish(attempt, com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
                    return;
                }
            } catch (java.lang.Throwable th) {
                th = th;
                java.lang.reflect.InvocationTargetException invocationTargetException = th instanceof java.lang.reflect.InvocationTargetException ? (java.lang.reflect.InvocationTargetException) th : null;
                if (invocationTargetException != null && (targetException = invocationTargetException.getTargetException()) != null) {
                    th = targetException;
                }
                carPlayBluetoothMediaHandoff.finish(attempt, "failed=" + th.getClass().getSimpleName());
                return;
            }
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finish(com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt attempt, java.lang.String outcome) {
        if (attempt.getEnded().compareAndSet(false, true)) {
            note("profile=" + attempt.getId() + " " + outcome);
        }
        com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile andSet = attempt.fpFetchProxy().getAndSet(null);
        if (andSet != null) {
            release(andSet);
        }
        java.lang.AutoCloseable andSet2 = attempt.fpFetchBinding().getAndSet(null);
        if (andSet2 != null) {
            release(andSet2);
        }
    }

    private final void release(final java.lang.AutoCloseable proxy) {
        try {
            this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.release$lambda$10(this.f$0, proxy);
                }
            });
        } catch (java.lang.Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void release$lambda$10(com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff, java.lang.AutoCloseable autoCloseable) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            autoCloseable.close();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    private final void note(java.lang.String message) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff carPlayBluetoothMediaHandoff = this;
            this.report.invoke("Bluetooth media handoff: " + message);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            java.util.Iterator<T> it = this.attempts.iterator();
            while (it.hasNext()) {
                finish((com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Attempt) it.next(), com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED);
            }
        }
    }

    /* JADX INFO: compiled from: CarPlayBluetoothMediaHandoff.kt */
    @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "A2DP_SINK", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "HEADSET_CLIENT", "worker", "Ljava/util/concurrent/ThreadPoolExecutor;", "create", "Lcom/shilapi/xcertplay/orchestration/CarPlayBluetoothMediaHandoff;", "context", "Landroid/content/Context;", "target", "Landroid/bluetooth/BluetoothDevice;", "stillActive", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reason", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void create$lambda$1$lambda$0() {
        }

        private Companion() {
        }

        public static /* synthetic */ com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff create$default(com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Companion companion, android.content.Context context, android.bluetooth.BluetoothDevice bluetoothDevice, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function1, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 16) != 0) {
                str = "after Wi-Fi tunnel ready";
            }
            return companion.create(context, bluetoothDevice, function0, function1, str);
        }

        public final com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff create(android.content.Context context, final android.bluetooth.BluetoothDevice target, kotlin.jvm.functions.Function0<java.lang.Boolean> stillActive, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> report, java.lang.String reason) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(target, "target");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stillActive, "stillActive");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(report, "report");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
            final android.content.Context applicationContext = context.getApplicationContext();
            return new com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff(new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$Companion$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Companion.create$lambda$1(applicationContext, target, ((java.lang.Integer) obj).intValue(), (kotlin.jvm.functions.Function1) obj2);
                }
            }, stillActive, report, null, null, reason, 24, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.AutoCloseable create$lambda$1(android.content.Context context, final android.bluetooth.BluetoothDevice bluetoothDevice, int i, final kotlin.jvm.functions.Function1 function1) {
            final android.bluetooth.BluetoothAdapter defaultAdapter;
            int i2;
            int i3;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "callback");
            if (i == 11 && 31 <= (i3 = android.os.Build.VERSION.SDK_INT) && i3 < 33) {
                com.shilapi.xcertplay.orchestration.Android12A2dpSinkProfile.Companion companion = com.shilapi.xcertplay.orchestration.Android12A2dpSinkProfile.INSTANCE;
                kotlin.jvm.internal.Intrinsics.checkNotNull(context);
                return companion.bind(context, bluetoothDevice, function1);
            }
            if (i == 16 && 31 <= (i2 = android.os.Build.VERSION.SDK_INT) && i2 < 33) {
                com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile.Companion companion2 = com.shilapi.xcertplay.orchestration.Android12HeadsetClientProfile.INSTANCE;
                kotlin.jvm.internal.Intrinsics.checkNotNull(context);
                return companion2.bind(context, bluetoothDevice, function1);
            }
            android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) context.getSystemService(android.bluetooth.BluetoothManager.class);
            if (bluetoothManager == null || (defaultAdapter = bluetoothManager.getAdapter()) == null) {
                defaultAdapter = android.bluetooth.BluetoothAdapter.getDefaultAdapter();
            }
            if (defaultAdapter == null || !defaultAdapter.getProfileProxy(context, new android.bluetooth.BluetoothProfile.ServiceListener() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$Companion$create$1$accepted$1
                @Override // android.bluetooth.BluetoothProfile.ServiceListener
                public void onServiceDisconnected(int profile) {
                }

                @Override // android.bluetooth.BluetoothProfile.ServiceListener
                public void onServiceConnected(final int profile, final android.bluetooth.BluetoothProfile proxy) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(proxy, "proxy");
                    kotlin.jvm.functions.Function1<com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile, kotlin.Unit> function2 = function1;
                    final android.bluetooth.BluetoothDevice bluetoothDevice2 = bluetoothDevice;
                    final android.bluetooth.BluetoothAdapter bluetoothAdapter = defaultAdapter;
                    function2.invoke(new com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$Companion$create$1$accepted$1$onServiceConnected$1
                        @Override // com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile
                        public int connectionState() {
                            return proxy.getConnectionState(bluetoothDevice2);
                        }

                        @Override // com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Profile
                        public boolean disconnect() {
                            return kotlin.jvm.internal.Intrinsics.areEqual(proxy.getClass().getMethod("disconnect", android.bluetooth.BluetoothDevice.class).invoke(proxy, bluetoothDevice2), true);
                        }

                        @Override // java.lang.AutoCloseable
                        public void close() {
                            bluetoothAdapter.closeProfileProxy(profile, proxy);
                        }
                    });
                }
            }, i)) {
                return null;
            }
            return new java.lang.AutoCloseable() { // from class: com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff$Companion$$ExternalSyntheticLambda1
                @Override // java.lang.AutoCloseable
                public final void close() {
                    com.shilapi.xcertplay.orchestration.CarPlayBluetoothMediaHandoff.Companion.create$lambda$1$lambda$0();
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread worker$lambda$14(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "diplay-bt-media-handoff");
        thread.setDaemon(true);
        return thread;
    }
}
