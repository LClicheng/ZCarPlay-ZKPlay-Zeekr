package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: BackgroundUpdateWorker.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/update/BackgroundUpdateWorker;", "Landroidx/work/Worker;", "context", "Landroid/content/Context;", "parameters", "Landroidx/work/WorkerParameters;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "retryOrGiveUp", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BackgroundUpdateWorker extends androidx.work.Worker {
    private static final com.shilapi.xcertplay.update.BackgroundUpdateWorker.Companion Companion = new com.shilapi.xcertplay.update.BackgroundUpdateWorker.Companion(null);

    @java.lang.Deprecated
    public static final int MAX_ATTEMPTS = 5;

    @java.lang.Deprecated
    public static final java.lang.String TAG = "DiPlay-Update";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundUpdateWorker(android.content.Context context, androidx.work.WorkerParameters workerParameters) {
        super(context, workerParameters);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(workerParameters, "parameters");
    }

    public androidx.work.ListenableWorker.Result doWork() {
        java.lang.Object obj;
        com.shilapi.xcertplay.update.UpdateAvailability updateAvailability = com.shilapi.xcertplay.update.UpdateAvailability.INSTANCE;
        android.content.Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!updateAvailability.fpBgChecksEnabled(applicationContext)) {
            androidx.work.ListenableWorker.Result resultSuccess = androidx.work.ListenableWorker.Result.success();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
            return resultSuccess;
        }
        if (com.shilapi.xcertplay.update.BackgroundUpdatePolicy.INSTANCE.fpConnBusy(com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE.fpHoldsSess(), com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE.getActive())) {
            return fpReattemptOrGiveUp("session busy");
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        com.shilapi.xcertplay.update.UpdateAvailability updateAvailability2 = com.shilapi.xcertplay.update.UpdateAvailability.INSTANCE;
        android.content.Context applicationContext2 = getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        if (!updateAvailability2.fpShouldAudit(applicationContext2, jCurrentTimeMillis)) {
            androidx.work.ListenableWorker.Result resultSuccess2 = androidx.work.ListenableWorker.Result.success();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(resultSuccess2, "success(...)");
            return resultSuccess2;
        }
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) getApplicationContext().getSystemService(android.net.ConnectivityManager.class);
        if (connectivityManager == null) {
            androidx.work.ListenableWorker.Result resultSuccess3 = androidx.work.ListenableWorker.Result.success();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(resultSuccess3, "success(...)");
            return resultSuccess3;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.update.BackgroundUpdateWorker backgroundUpdateWorker = this;
            obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.update.InternetNetworkSelector.INSTANCE.select(connectivityManager));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "network lookup failed", th2);
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        android.net.Network network = (android.net.Network) obj;
        if (network == null) {
            return fpReattemptOrGiveUp("no validated network");
        }
        java.lang.String str = getApplicationContext().getPackageManager().getPackageInfo(getApplicationContext().getPackageName(), 0).versionName;
        if (str == null || com.shilapi.xcertplay.update.UpdateVersion.INSTANCE.parse$common(str) == null) {
            androidx.work.ListenableWorker.Result resultSuccess4 = androidx.work.ListenableWorker.Result.success();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(resultSuccess4, "success(...)");
            return resultSuccess4;
        }
        try {
            com.shilapi.xcertplay.update.UpdateNotices updateNotices = com.shilapi.xcertplay.update.UpdateNotices.INSTANCE;
            android.content.Context applicationContext3 = getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            updateNotices.fpAuditClient(applicationContext3, network, str);
            androidx.work.ListenableWorker.Result resultSuccess5 = androidx.work.ListenableWorker.Result.success();
            kotlin.jvm.internal.Intrinsics.checkNotNull(resultSuccess5);
            return resultSuccess5;
        } catch (java.lang.Exception e) {
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "background update check failed", e);
            return fpReattemptOrGiveUp("fetch failed: " + e.getClass().getSimpleName());
        }
    }

    private final androidx.work.ListenableWorker.Result fpReattemptOrGiveUp(java.lang.String str) {
        androidx.work.ListenableWorker.Result resultSuccess;
        java.lang.String str2;
        com.shilapi.xcertplay.update.UpdateAvailability updateAvailability = com.shilapi.xcertplay.update.UpdateAvailability.INSTANCE;
        android.content.Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        updateAvailability.fpCaptureRes(applicationContext, java.lang.System.currentTimeMillis(), str + " (attempt " + (getRunAttemptCount() + 1) + ")");
        if (getRunAttemptCount() < 5) {
            resultSuccess = androidx.work.ListenableWorker.Result.retry();
            str2 = "retry(...)";
        } else {
            resultSuccess = androidx.work.ListenableWorker.Result.success();
            str2 = "success(...)";
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(resultSuccess, str2);
        return resultSuccess;
    }

    /* JADX INFO: compiled from: BackgroundUpdateWorker.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/update/BackgroundUpdateWorker$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_ATTEMPTS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
