package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: BackgroundUpdateWorker.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/update/BackgroundUpdateScheduler;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ENABLED", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PERIODIC_WORK", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "OPEN_WORK", "schedule", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BackgroundUpdateScheduler {
    public static final boolean ENABLED = true;
    public static final com.shilapi.xcertplay.update.BackgroundUpdateScheduler INSTANCE = new com.shilapi.xcertplay.update.BackgroundUpdateScheduler();
    private static final java.lang.String OPEN_WORK = "diplay-open-update-check";
    private static final java.lang.String PERIODIC_WORK = "diplay-periodic-update-check";

    public final void schedule(android.content.Context context) {
    }

    private BackgroundUpdateScheduler() {
    }
}
