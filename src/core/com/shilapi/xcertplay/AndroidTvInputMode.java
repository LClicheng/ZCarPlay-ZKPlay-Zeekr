package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AndroidTvInputMode.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/AndroidTvInputMode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "isTelevision", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "shouldUseKnobAsPrimaryInput", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AndroidTvInputMode {
    public static final com.shilapi.xcertplay.AndroidTvInputMode INSTANCE = new com.shilapi.xcertplay.AndroidTvInputMode();

    private AndroidTvInputMode() {
    }

    public final boolean fpVerifyTelevision(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.pm.PackageManager packageManager = context.getPackageManager();
        if (packageManager.hasSystemFeature("android.software.leanback") || packageManager.hasSystemFeature("android.hardware.type.television")) {
            return true;
        }
        java.lang.Object systemService = context.getSystemService("uimode");
        android.app.UiModeManager uiModeManager = systemService instanceof android.app.UiModeManager ? (android.app.UiModeManager) systemService : null;
        return (uiModeManager != null && uiModeManager.getCurrentModeType() == 4) || (context.getResources().getConfiguration().uiMode & 15) == 4;
    }

    public final boolean fpShouldUseKnobAsMainIn(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return fpVerifyTelevision(context) || context.getResources().getConfiguration().touchscreen == 1;
    }
}
