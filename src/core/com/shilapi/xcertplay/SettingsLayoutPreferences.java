package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SettingsLayoutPreferences.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/SettingsLayoutPreferences;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "isActive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "forceFull", "saveForceFull", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "enabled", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SettingsLayoutPreferences {
    public static final com.shilapi.xcertplay.SettingsLayoutPreferences INSTANCE = new com.shilapi.xcertplay.SettingsLayoutPreferences();

    private SettingsLayoutPreferences() {
    }

    public final boolean isActive(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return fpForceComplete(context) && context.getResources().getConfiguration().orientation == 2;
    }

    public final boolean fpForceComplete(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences("diplay", 0).getBoolean("settings_force_full_layout", false);
    }

    public final void fpStoreForceComplete(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences("diplay", 0).edit().putBoolean("settings_force_full_layout", z).apply();
    }
}
