package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiagnosticLog.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J&\u0010\u0010\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010\u0014\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J&\u0010\u0014\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J&\u0010\u0015\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J&\u0010\u0016\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001c\u0010\u0016\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J&\u0010\u0017\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\u001c\u0010\u0018\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0007J&\u0010\u0018\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\"\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J\u0012\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/DiagnosticLog;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "VERBOSE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEBUG", "INFO", "WARN", "ERROR", "ASSERT", "isLoggable", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tag", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "level", "v", "msg", com.shilapi.xcertplay.AppLocale.TURKISH, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "d", "i", "w", "e", "wtf", "println", "priority", "getStackTraceString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiagnosticLog {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final com.shilapi.xcertplay.DiagnosticLog INSTANCE = new com.shilapi.xcertplay.DiagnosticLog();
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    private DiagnosticLog() {
    }

    @kotlin.jvm.JvmStatic
    public static final boolean isLoggable(java.lang.String tag, int level) {
        return com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled() && android.util.Log.isLoggable(tag, level);
    }

    @kotlin.jvm.JvmStatic
    public static final int v(java.lang.String tag, java.lang.String msg) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.v(tag, msg);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int v(java.lang.String tag, java.lang.String msg, java.lang.Throwable tr) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.v(tag, msg, tr);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int d(java.lang.String tag, java.lang.String msg) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.d(tag, msg);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int d(java.lang.String tag, java.lang.String msg, java.lang.Throwable tr) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.d(tag, msg, tr);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int i(java.lang.String tag, java.lang.String msg) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.i(tag, msg);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int i(java.lang.String tag, java.lang.String msg, java.lang.Throwable tr) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.i(tag, msg, tr);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int w(java.lang.String tag, java.lang.String msg) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.w(tag, msg);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int w(java.lang.String tag, java.lang.String msg, java.lang.Throwable tr) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.w(tag, msg, tr);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int w(java.lang.String tag, java.lang.Throwable tr) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.w(tag, tr);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int e(java.lang.String tag, java.lang.String msg) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.e(tag, msg);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int e(java.lang.String tag, java.lang.String msg, java.lang.Throwable tr) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.e(tag, msg, tr);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int wtf(java.lang.String tag, java.lang.String msg) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.wtf(tag, msg);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int wtf(java.lang.String tag, java.lang.String msg, java.lang.Throwable tr) {
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.wtf(tag, msg, tr);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final int println(int priority, java.lang.String tag, java.lang.String msg) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(msg, "msg");
        if (com.shilapi.xcertplay.DiagnosticReportingState.INSTANCE.isEnabled()) {
            return android.util.Log.println(priority, tag, msg);
        }
        return 0;
    }

    @kotlin.jvm.JvmStatic
    public static final java.lang.String getStackTraceString(java.lang.Throwable tr) {
        java.lang.String stackTraceString = android.util.Log.getStackTraceString(tr);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        return stackTraceString;
    }
}
