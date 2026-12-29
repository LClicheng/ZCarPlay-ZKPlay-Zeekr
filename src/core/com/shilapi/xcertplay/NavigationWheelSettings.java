package com.shilapi.xcertplay;

/* JADX INFO: compiled from: NavigationWheelSettings.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\u000eJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0000¢\u0006\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/NavigationWheelSettings;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "enabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "recordAuthorization", "recordAuthorization$common", "restoreAllowed", "restoreAllowed$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NavigationWheelSettings {
    public static final com.shilapi.xcertplay.NavigationWheelSettings INSTANCE = new com.shilapi.xcertplay.NavigationWheelSettings();

    private NavigationWheelSettings() {
    }

    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return context.getSharedPreferences("diplay_navigation_wheel", 0);
    }

    public final boolean enabled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("enabled", false);
    }

    public final void setEnabled(android.content.Context context, boolean enabled) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("enabled", enabled).apply();
        com.shilapi.xcertplay.WheelKeyService.Companion.settingsChanged();
        if (enabled) {
            com.shilapi.xcertplay.WheelKeyService.Companion.restoreIfNeeded(context);
        }
    }

    public final void recordAuthorization$common(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("authorized", true).apply();
    }

    public final boolean restoreAllowed$common(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return enabled(context) && prefs(context).getBoolean("authorized", false);
    }
}
