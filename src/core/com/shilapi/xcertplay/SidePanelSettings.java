package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SidePanel.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/SidePanelSettings;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "KEY_ENABLED", com.shilapi.xcertplay.SidePanelSettings.KEY_ENABLED, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "setEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requestedVisible", "setRequestedVisible", "visible", "sixths", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setSixths", "KEY_SIXTHS", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SidePanelSettings {
    public static final com.shilapi.xcertplay.SidePanelSettings INSTANCE = new com.shilapi.xcertplay.SidePanelSettings();
    private static final java.lang.String KEY_ENABLED = "enabled";
    private static final java.lang.String KEY_SIXTHS = "carplay_sixths";
    private static final java.lang.String PREFS = "diplay_side_panel";

    private SidePanelSettings() {
    }

    public final boolean enabled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS, 0).getBoolean(KEY_ENABLED, false);
    }

    public final void setEnabled(android.content.Context context, boolean enabled) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS, 0).edit().putBoolean(KEY_ENABLED, enabled).apply();
    }

    public final boolean fpOpRequestedVisible(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS, 0).getBoolean("visible", true);
    }

    public final void fpAssignRequestedVisible(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS, 0).edit().putBoolean("visible", z).apply();
    }

    public final int fpOpSixths(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(context.getSharedPreferences(PREFS, 0).getInt(KEY_SIXTHS, 4));
        if (!com.shilapi.xcertplay.CarPlayViewAreas.INSTANCE.fpFetchSixths().contains(java.lang.Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 4;
    }

    public final void fpAssignSixths(android.content.Context context, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS, 0).edit().putInt(KEY_SIXTHS, i).apply();
    }
}
