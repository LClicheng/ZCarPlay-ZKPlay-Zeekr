package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AndroidAmbientLight.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/MainThreadNightModeScheduler;", "Lcom/shilapi/xcertplay/CarPlayNightModeController$Scheduler;", "<init>", "()V", "handler", "Landroid/os/Handler;", "postDelayed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "task", "Ljava/lang/Runnable;", "delayMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remove", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MainThreadNightModeScheduler implements com.shilapi.xcertplay.CarPlayNightModeController.Scheduler {
    private final android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());

    @Override // com.shilapi.xcertplay.CarPlayNightModeController.Scheduler
    public void postDelayed(java.lang.Runnable task, long delayMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "task");
        this.handler.postDelayed(task, delayMillis);
    }

    @Override // com.shilapi.xcertplay.CarPlayNightModeController.Scheduler
    public void remove(java.lang.Runnable task) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(task, "task");
        this.handler.removeCallbacks(task);
    }
}
