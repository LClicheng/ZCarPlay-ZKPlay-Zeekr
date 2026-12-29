package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotSettings.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\nJ\u001d\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotSettings;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "enabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "configWrite", "setConfigWrite", "shouldEnable", "wireless", "mode", "Lcom/shilapi/xcertplay/orchestration/WirelessHotspotMode;", "offReportIgnored", "setOffReportIgnored", "ignored", "reportedOff", "state", "(Landroid/content/Context;Ljava/lang/Boolean;)Z", "hotspotNeverCameUp", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarHotspotSettings {
    public static final com.shilapi.xcertplay.network.CarHotspotSettings INSTANCE = new com.shilapi.xcertplay.network.CarHotspotSettings();

    private CarHotspotSettings() {
    }

    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return context.getSharedPreferences("diplay_car_hotspot", 0);
    }

    public final boolean enabled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("auto_enable", false);
    }

    public final void setEnabled(android.content.Context context, boolean enabled) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("auto_enable", enabled).apply();
    }

    public final boolean fpSpecEmit(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("config_write", false);
    }

    public final void fpAssignSpecEmit(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("config_write", z).apply();
    }

    public final boolean fpShouldActivate(android.content.Context context, boolean z, com.shilapi.xcertplay.orchestration.WirelessHotspotMode wirelessHotspotMode) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wirelessHotspotMode, "mode");
        return enabled(context) && z && wirelessHotspotMode == com.shilapi.xcertplay.orchestration.WirelessHotspotMode.MANUAL;
    }

    public final boolean fpOffDigestIgnored(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("ignore_off_report", false);
    }

    public final void fpAssignOffDigestIgnored(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("ignore_off_report", z).apply();
    }

    public final boolean fpOpReportedOff(android.content.Context context, java.lang.Boolean bool) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(bool, true)) {
            return kotlin.jvm.internal.Intrinsics.areEqual(bool, false) && !fpOffDigestIgnored(context);
        }
        if (fpOffDigestIgnored(context)) {
            fpAssignOffDigestIgnored(context, false);
        }
        return false;
    }

    public final boolean fpApNeverCameUp(android.content.Context context, java.lang.Boolean bool) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(bool, false) || !fpOffDigestIgnored(context)) {
            return false;
        }
        fpAssignOffDigestIgnored(context, false);
        return true;
    }
}
