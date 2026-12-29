package com.shilapi.xcertplay;

/* JADX INFO: compiled from: PhoneBluetoothReceiver.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/PhoneWakeDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "record", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "result", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhoneWakeDiagnostics {
    public static final com.shilapi.xcertplay.PhoneWakeDiagnostics INSTANCE = new com.shilapi.xcertplay.PhoneWakeDiagnostics();
    private static final java.lang.String PREFS = "diplay_phone_wake_diagnostics";

    private PhoneWakeDiagnostics() {
    }

    public static /* synthetic */ void record$default(com.shilapi.xcertplay.PhoneWakeDiagnostics phoneWakeDiagnostics, android.content.Context context, java.lang.String str, java.lang.Throwable th, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            th = null;
        }
        phoneWakeDiagnostics.record(context, str, th);
    }

    public final void record(android.content.Context context, java.lang.String result, java.lang.Throwable error) {
        java.lang.String simpleName;
        java.lang.Class<?> cls;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(result, "result");
        android.content.SharedPreferences.Editor editorPutString = context.getSharedPreferences(PREFS, 0).edit().putLong("at", java.lang.System.currentTimeMillis()).putString("result", result);
        if (error == null || (cls = error.getClass()) == null || (simpleName = cls.getSimpleName()) == null) {
            simpleName = "none";
        }
        editorPutString.putString("failureClass", simpleName).apply();
    }

    public final java.lang.String report(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        long j = sharedPreferences.getLong("at", 0L);
        if (j == 0) {
            return "Phone Bluetooth wake: no matching event recorded";
        }
        return "Phone Bluetooth wake: matchedAtEpochMs=" + j + " result=" + sharedPreferences.getString("result", "unknown") + " failureClass=" + sharedPreferences.getString("failureClass", "none") + "; startActivity-returned does not prove the car displayed ZCarPlay.";
    }
}
