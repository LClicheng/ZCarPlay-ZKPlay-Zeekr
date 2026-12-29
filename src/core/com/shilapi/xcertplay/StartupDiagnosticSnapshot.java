package com.shilapi.xcertplay;

/* JADX INFO: compiled from: StartupDiagnosticSnapshot.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ \u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\r\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/StartupDiagnosticSnapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "received", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "launchEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "launchResult", "failure", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "report", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StartupDiagnosticSnapshot {
    public static final com.shilapi.xcertplay.StartupDiagnosticSnapshot INSTANCE = new com.shilapi.xcertplay.StartupDiagnosticSnapshot();
    private static final java.lang.String PREFS = "diplay_startup_diagnostics";

    private StartupDiagnosticSnapshot() {
    }

    public final void received(android.content.Context context, boolean launchEnabled) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.StartupDiagnosticSnapshot startupDiagnosticSnapshot = this;
            context.getSharedPreferences(PREFS, 0).edit().putLong("receivedAt", java.lang.System.currentTimeMillis()).putBoolean("launchEnabled", launchEnabled).putString("launchResult", launchEnabled ? "pending" : com.shilapi.xcertplay.MapEmbedService.ERROR_DISABLED).remove("failureClass").apply();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public static /* synthetic */ void launchResult$default(com.shilapi.xcertplay.StartupDiagnosticSnapshot startupDiagnosticSnapshot, android.content.Context context, java.lang.RuntimeException runtimeException, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            runtimeException = null;
        }
        startupDiagnosticSnapshot.launchResult(context, runtimeException);
    }

    public final void launchResult(android.content.Context context, java.lang.RuntimeException failure) {
        java.lang.Class<?> cls;
        java.lang.String simpleName;
        java.lang.String strTake;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.StartupDiagnosticSnapshot startupDiagnosticSnapshot = this;
            context.getSharedPreferences(PREFS, 0).edit().putString("launchResult", failure == null ? "startActivity-returned" : "failed").putString("failureClass", (failure == null || (cls = failure.getClass()) == null || (simpleName = cls.getSimpleName()) == null || (strTake = kotlin.text.StringsKt.take(simpleName, 80)) == null) ? null : new kotlin.text.Regex("[^A-Za-z0-9_$]").replace(strTake, "?")).apply();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final java.lang.String report(android.content.Context context) {
        java.lang.Object obj;
        java.lang.String str;
        java.lang.String str2 = "none";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.StartupDiagnosticSnapshot startupDiagnosticSnapshot = this;
            android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
            long j = sharedPreferences.getLong("receivedAt", 0L);
            if (j == 0) {
                str = "Boot diagnostics received=false; no boot delivery has been recorded by this version.";
            } else {
                boolean z = sharedPreferences.getBoolean("launchEnabled", false);
                java.lang.String string = sharedPreferences.getString("launchResult", "unknown");
                java.lang.String string2 = sharedPreferences.getString("failureClass", "none");
                if (string2 != null) {
                    str2 = string2;
                }
                str = "Boot diagnostics received=true receivedAtEpochMs=" + j + " launchEnabledAtBoot=" + z + " launchResult=" + string + " failureClass=" + str2 + "; startActivity-returned does not prove the OEM displayed the app.";
            }
            obj = kotlin.Result.constructor-impl(str);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = "Boot diagnostics unavailable.";
        }
        return (java.lang.String) obj;
    }
}
