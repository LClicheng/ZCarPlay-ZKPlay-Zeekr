package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterMusicSettings.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\fJ\u0016\u0010\u0015\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\fJ\u001e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000fJ\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00192\u0006\u0010\t\u001a\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/ClusterMusicSettings;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFIX", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "enabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "permanent", "x", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "y", "size", "saveEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "savePermanent", "save", "key", "observe", "Lkotlin/Function0;", "changed", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterMusicSettings {
    public static final com.shilapi.xcertplay.ClusterMusicSettings INSTANCE = new com.shilapi.xcertplay.ClusterMusicSettings();
    private static final java.lang.String PREFIX = "cluster_music_";

    private ClusterMusicSettings() {
    }

    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return context.getSharedPreferences("xcertplay_airplay", 0);
    }

    public final boolean enabled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("cluster_music_enabled", false);
    }

    public final boolean fpOpPermanent(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("cluster_music_permanent", false);
    }

    public final int x(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return kotlin.ranges.RangesKt.coerceIn(prefs(context).getInt("cluster_music_x", 50), 5, 95);
    }

    public final int y(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return kotlin.ranges.RangesKt.coerceIn(prefs(context).getInt("cluster_music_y", 75), 5, 95);
    }

    public final int size(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return kotlin.ranges.RangesKt.coerceIn(prefs(context).getInt("cluster_music_size", 100), 50, 300);
    }

    public final void saveEnabled(android.content.Context context, boolean value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("cluster_music_enabled", value).apply();
    }

    public final void fpStorePermanent(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("cluster_music_permanent", z).apply();
    }

    public final void save(android.content.Context context, java.lang.String key, int value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        if (!kotlin.collections.SetsKt.setOf(new java.lang.String[]{"x", "y", "size"}).contains(key)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        prefs(context).edit().putInt(PREFIX + key, kotlin.ranges.RangesKt.coerceIn(value, (kotlin.ranges.ClosedRange) (kotlin.jvm.internal.Intrinsics.areEqual(key, "size") ? new kotlin.ranges.IntRange(50, 300) : new kotlin.ranges.IntRange(5, 95)))).apply();
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> observe(android.content.Context context, final kotlin.jvm.functions.Function0<kotlin.Unit> changed) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(changed, "changed");
        final android.content.SharedPreferences sharedPreferencesPrefs = prefs(context);
        final android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new android.content.SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.shilapi.xcertplay.ClusterMusicSettings$$ExternalSyntheticLambda0
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(android.content.SharedPreferences sharedPreferences, java.lang.String str) {
                com.shilapi.xcertplay.ClusterMusicSettings.observe$lambda$0(changed, sharedPreferences, str);
            }
        };
        sharedPreferencesPrefs.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        return new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.ClusterMusicSettings$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.ClusterMusicSettings.observe$lambda$1(sharedPreferencesPrefs, onSharedPreferenceChangeListener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$0(kotlin.jvm.functions.Function0 function0, android.content.SharedPreferences sharedPreferences, java.lang.String str) {
        if (str == null || kotlin.text.StringsKt.startsWith$default(str, PREFIX, false, 2, (java.lang.Object) null)) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit observe$lambda$1(android.content.SharedPreferences sharedPreferences, android.content.SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        sharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        return kotlin.Unit.INSTANCE;
    }
}
