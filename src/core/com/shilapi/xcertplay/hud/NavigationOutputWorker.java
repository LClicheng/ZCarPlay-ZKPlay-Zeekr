package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: NavigationOutputWorker.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0014\u0010\u000f\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u0006\u0010\u0011\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/hud/NavigationOutputWorker;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clearOutput", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "accepting", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", "initialize", "submit", "action", "clear", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NavigationOutputWorker {
    private boolean accepting;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> clearOutput;
    private final java.util.concurrent.ThreadPoolExecutor executor;

    public NavigationOutputWorker(final java.lang.String str, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "clearOutput");
        this.clearOutput = function0;
        this.executor = new java.util.concurrent.ThreadPoolExecutor(1, 1, 0L, java.util.concurrent.TimeUnit.MILLISECONDS, new java.util.concurrent.ArrayBlockingQueue(128), new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.hud.NavigationOutputWorker$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.hud.NavigationOutputWorker.executor$lambda$1(str, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread executor$lambda$1(java.lang.String str, java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, str);
        thread.setDaemon(true);
        return thread;
    }

    public final synchronized void start(final kotlin.jvm.functions.Function0<kotlin.Unit> initialize) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initialize, "initialize");
        if (this.accepting) {
            return;
        }
        this.accepting = true;
        this.executor.getQueue().clear();
        this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hud.NavigationOutputWorker$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.hud.NavigationOutputWorker.start$lambda$3(this.f$0, initialize);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$3(com.shilapi.xcertplay.hud.NavigationOutputWorker navigationOutputWorker, kotlin.jvm.functions.Function0 function0) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            navigationOutputWorker.clearOutput.invoke();
            function0.invoke();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final synchronized void submit(final kotlin.jvm.functions.Function0<kotlin.Unit> action) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        if (this.accepting) {
            try {
                this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hud.NavigationOutputWorker$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.hud.NavigationOutputWorker.submit$lambda$4(action);
                    }
                });
            } catch (java.util.concurrent.RejectedExecutionException unused) {
                clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submit$lambda$4(kotlin.jvm.functions.Function0 function0) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(function0.invoke());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final synchronized void clear() {
        this.accepting = false;
        this.executor.getQueue().clear();
        this.executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hud.NavigationOutputWorker$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.hud.NavigationOutputWorker.clear$lambda$5(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clear$lambda$5(com.shilapi.xcertplay.hud.NavigationOutputWorker navigationOutputWorker) {
        kotlin.jvm.functions.Function0<kotlin.Unit> function0 = navigationOutputWorker.clearOutput;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(function0.invoke());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }
}
