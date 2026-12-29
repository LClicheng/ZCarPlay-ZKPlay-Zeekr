package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaBridge.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayMediaButtonReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayMediaButtonReceiver extends android.content.BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (kotlin.jvm.internal.Intrinsics.areEqual(intent.getAction(), "android.intent.action.MEDIA_BUTTON")) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "media-button-receiver", null, 4, null);
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.CarPlayMediaButtonReceiver carPlayMediaButtonReceiver = this;
                com.shilapi.xcertplay.CarPlayMediaKeys.INSTANCE.fpProcessMediaCtrl(intent);
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE.recordInput("standard-input", "receiver-failed", th2);
            }
        }
    }
}
