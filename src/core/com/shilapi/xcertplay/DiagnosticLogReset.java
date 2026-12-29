package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiagnosticLogReset.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000e\u001a\n \u000f*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0010\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/DiagnosticLogReset;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SINCE", "clear", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "nowMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "time", "kotlin.jvm.PlatformType", "value", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiagnosticLogReset {
    public static final com.shilapi.xcertplay.DiagnosticLogReset INSTANCE = new com.shilapi.xcertplay.DiagnosticLogReset();
    private static final java.lang.String PREFS = "diplay_diagnostic_capture";
    private static final java.lang.String SINCE = "since_millis";

    private DiagnosticLogReset() {
    }

    public static /* synthetic */ void clear$default(com.shilapi.xcertplay.DiagnosticLogReset diagnosticLogReset, android.content.Context context, long j, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = java.lang.System.currentTimeMillis();
        }
        diagnosticLogReset.clear(context, j);
    }

    public final void clear(android.content.Context context, long nowMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.io.File file = new java.io.File(context.getFilesDir(), "logs");
        com.shilapi.xcertplay.SessionLogFile.INSTANCE.clearAll(file, "Diagnostic logs cleared at " + time(nowMillis));
        java.io.File file2 = new java.io.File(file, "last-crash.txt");
        if (file2.exists() && !file2.delete()) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        com.shilapi.xcertplay.WheelKeyLog.INSTANCE.clear();
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE.clear();
        com.shilapi.xcertplay.LastConnectionProblem.INSTANCE.clear(context);
        if (!context.getSharedPreferences(PREFS, 0).edit().putLong(SINCE, nowMillis).commit()) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "diagnostics", "logs-cleared", null, 4, null);
    }

    public final java.lang.String report(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.Long lValueOf = java.lang.Long.valueOf(context.getSharedPreferences(PREFS, 0).getLong(SINCE, 0L));
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return null;
        }
        return "Diagnostic capture since: " + INSTANCE.time(lValueOf.longValue()) + "; current-state snapshots may predate capture";
    }

    private final java.lang.String time(long value) {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS Z", java.util.Locale.US).format(new java.util.Date(value));
    }
}
