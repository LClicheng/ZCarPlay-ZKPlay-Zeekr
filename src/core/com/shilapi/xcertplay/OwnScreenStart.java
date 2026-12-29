package com.shilapi.xcertplay;

/* JADX INFO: compiled from: OwnScreenStart.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/OwnScreenStart;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activity", "Landroid/app/Activity;", "intent", "Landroid/content/Intent;", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_MESSAGE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OwnScreenStart {
    public static final com.shilapi.xcertplay.OwnScreenStart INSTANCE = new com.shilapi.xcertplay.OwnScreenStart();
    private static final int MAX_MESSAGE = 120;
    private static final java.lang.String TAG = "DiPlay";

    private OwnScreenStart() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean start$default(com.shilapi.xcertplay.OwnScreenStart ownScreenStart, android.app.Activity activity, android.content.Intent intent, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.OwnScreenStart$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.OwnScreenStart.start$lambda$0((java.lang.String) obj2);
                }
            };
        }
        return ownScreenStart.start(activity, intent, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit start$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.DiagnosticLog.w(TAG, str);
        return kotlin.Unit.INSTANCE;
    }

    public final boolean start(android.app.Activity activity, android.content.Intent intent, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        java.lang.String strSubstringAfterLast$default;
        kotlin.sequences.Sequence sequenceLineSequence;
        java.lang.String str;
        java.lang.String className;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        android.content.ComponentName component = intent.getComponent();
        java.lang.String strTake = null;
        if (component == null || (className = component.getClassName()) == null || (strSubstringAfterLast$default = kotlin.text.StringsKt.substringAfterLast$default(className, '.', (java.lang.String) null, 2, (java.lang.Object) null)) == null) {
            strSubstringAfterLast$default = "screen";
        }
        try {
            activity.startActivity(intent);
            return true;
        } catch (java.lang.IllegalArgumentException e) {
            java.lang.String message = e.getMessage();
            if (message != null && (sequenceLineSequence = kotlin.text.StringsKt.lineSequence(message)) != null && (str = (java.lang.String) kotlin.sequences.SequencesKt.firstOrNull(sequenceLineSequence)) != null) {
                strTake = kotlin.text.StringsKt.take(str, MAX_MESSAGE);
            }
            log.invoke("Opening " + strSubstringAfterLast$default + " refused: " + strTake + "; retrying in a new task");
            try {
                activity.getApplicationContext().startActivity(new android.content.Intent(intent).addFlags(268435456));
                return true;
            } catch (java.lang.RuntimeException e2) {
                log.invoke("Opening " + strSubstringAfterLast$default + " in a new task failed: " + e2.getClass().getSimpleName());
                return false;
            }
        }
    }
}
