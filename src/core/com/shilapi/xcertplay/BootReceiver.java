package com.shilapi.xcertplay;

/* JADX INFO: compiled from: BootReceiver.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/BootReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BootReceiver extends android.content.BroadcastReceiver {
    private static final com.shilapi.xcertplay.BootReceiver.Companion Companion = new com.shilapi.xcertplay.BootReceiver.Companion(null);

    @java.lang.Deprecated
    public static final java.lang.String TAG = "xcertplay-boot";

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.syncDiagnosticReportingState(context);
        if (kotlin.jvm.internal.Intrinsics.areEqual(intent.getAction(), "android.intent.action.BOOT_COMPLETED")) {
            com.shilapi.xcertplay.telecom.PhoneAudioRoute.INSTANCE.attach(context);
            boolean zFpPullSmartLaunchOnBoot = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullSmartLaunchOnBoot(context);
            com.shilapi.xcertplay.StartupDiagnosticSnapshot.INSTANCE.received(context, zFpPullSmartLaunchOnBoot);
            if (zFpPullSmartLaunchOnBoot) {
                android.content.Intent intent2 = new android.content.Intent(context, (java.lang.Class<?>) com.shilapi.xcertplay.DiPlayActivity.class);
                intent2.setAction("android.intent.action.MAIN");
                intent2.addCategory("android.intent.category.LAUNCHER");
                intent2.addFlags(872415232);
                try {
                    context.startActivity(intent2);
                    com.shilapi.xcertplay.StartupDiagnosticSnapshot.launchResult$default(com.shilapi.xcertplay.StartupDiagnosticSnapshot.INSTANCE, context, null, 2, null);
                } catch (java.lang.RuntimeException e) {
                    com.shilapi.xcertplay.StartupDiagnosticSnapshot.INSTANCE.launchResult(context, e);
                    com.shilapi.xcertplay.DiagnosticLog.w(TAG, "Boot auto-start could not launch DiPlayActivity", e);
                }
            }
        }
    }

    /* JADX INFO: compiled from: BootReceiver.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/BootReceiver$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
