package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DisplayDiagnosticSnapshot.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00050\u0005H\u0002J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010\u0013\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rJ \u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/DisplayDiagnosticSnapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fields", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stamp", "kotlin.jvm.PlatformType", "selection", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "previous", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "selected", "reconnect", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "begin", "request", "capability", "effective", "currentAttempt", "record", "attempt", "message", "report", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DisplayDiagnosticSnapshot {
    private static final java.lang.String PREFS = "diplay_display_diagnostics";
    public static final com.shilapi.xcertplay.DisplayDiagnosticSnapshot INSTANCE = new com.shilapi.xcertplay.DisplayDiagnosticSnapshot();
    private static final java.util.List<java.lang.String> fields = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"selection", "request", "capability", "effective", "phone", "decoder", "output"});

    private DisplayDiagnosticSnapshot() {
    }

    private final java.lang.String fpOpStamp() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", java.util.Locale.US).format(new java.util.Date());
    }

    public final synchronized void selection(android.content.Context context, int previous, int selected, boolean reconnect) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS, 0).edit().putString("selection", fpOpStamp() + " Size setting previous=" + previous + "% selected=" + selected + "% reconnect=" + reconnect).apply();
    }

    public final synchronized java.lang.String begin(android.content.Context context, java.lang.String request, java.lang.String capability, java.lang.String effective) {
        java.lang.String string;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(request, "request");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(capability, "capability");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(effective, "effective");
        string = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        android.content.SharedPreferences.Editor editorEdit = context.getSharedPreferences(PREFS, 0).edit();
        java.util.List<java.lang.String> list = fields;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual((java.lang.String) obj, "selection")) {
                arrayList.add(obj);
            }
        }
        java.util.Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            editorEdit.remove((java.lang.String) it.next());
        }
        editorEdit.putString("attempt", string);
        for (kotlin.Pair pair : kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[]{kotlin.TuplesKt.to("request", request), kotlin.TuplesKt.to("capability", capability), kotlin.TuplesKt.to("effective", effective)})) {
            java.lang.String str = (java.lang.String) pair.component1();
            java.lang.String strRedact = com.shilapi.xcertplay.DiagnosticRedactor.INSTANCE.redact((java.lang.String) pair.component2());
            if (strRedact != null) {
                editorEdit.putString(str, INSTANCE.fpOpStamp() + " " + strRedact);
            }
        }
        editorEdit.apply();
        return string;
    }

    public final synchronized java.lang.String fpActiveAttempt(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS, 0).getString("attempt", null);
    }

    public final synchronized void record(android.content.Context context, java.lang.String attempt, java.lang.String message) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        if (attempt != null && kotlin.jvm.internal.Intrinsics.areEqual(sharedPreferences.getString("attempt", null), attempt)) {
            if (kotlin.text.StringsKt.startsWith$default(message, "Phone display peer ", false, 2, (java.lang.Object) null)) {
                str = "phone";
            } else if (kotlin.text.StringsKt.startsWith$default(message, "Video: decoder=", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(message, "Video: decoder configuration failed", false, 2, (java.lang.Object) null)) {
                str = "decoder";
            } else if (!kotlin.text.StringsKt.startsWith$default(message, "Video: output format ", false, 2, (java.lang.Object) null)) {
                return;
            } else {
                str = "output";
            }
            java.lang.String strRedact = com.shilapi.xcertplay.DiagnosticRedactor.INSTANCE.redact(message);
            if (strRedact == null) {
                return;
            }
            sharedPreferences.edit().putString(str, fpOpStamp() + " " + strRedact).apply();
        }
    }

    public final synchronized java.lang.String report(android.content.Context context) {
        java.lang.String strJoinToString$default;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS, 0);
        java.util.List<java.lang.String> list = fields;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            java.lang.String string = sharedPreferences.getString((java.lang.String) it.next(), null);
            java.lang.String strRedact = string != null ? com.shilapi.xcertplay.DiagnosticRedactor.INSTANCE.redact(string) : null;
            if (strRedact != null) {
                arrayList.add(strRedact);
            }
        }
        strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(arrayList, "\n", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = "No display negotiation recorded yet.";
        }
        return strJoinToString$default;
    }
}
