package com.zcplay.ext.performance;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PerformanceLanguage.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\fJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u001a\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0019J\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u001d\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010 \u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u001fJ\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010#\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u001fJ\u000e\u0010%\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010&\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u001fJ\u000e\u0010'\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010(\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u0019J\u000e\u0010*\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010+\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u0019J\u000e\u0010-\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010.\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u001fJ\u000e\u0010/\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u00100\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u001fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/zcplay/ext/performance/PerformancePrefs;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_INSTRUMENT_DISPLAY", "KEY_CLUSTER_FIT_MODE", "KEY_FRACTION_PEDALS", "KEY_ROLLOUT_1FT", "KEY_SOUND_MODE", "loadDriveMode", "Lcom/zcplay/ext/performance/DriveMode;", "context", "Landroid/content/Context;", "saveDriveMode", "", "mode", "KEY_SOUND_ENABLED", "KEY_SOUND_PROFILE", "KEY_SOUND_VOLUME", "KEY_SOUND_BG_DRIVING", "sp", "Landroid/content/SharedPreferences;", "loadDisplayId", "", "saveDisplayId", "id", "loadClusterFitMode", "saveClusterFitMode", "loadFractionalPedals", "", "saveFractionalPedals", "fractional", "loadRollout1ft", "saveRollout1ft", "enabled", "loadSoundEnabled", "saveSoundEnabled", "loadSoundProfile", "saveSoundProfile", "profile", "loadSoundVolume", "saveSoundVolume", "vol", "loadSoundBgDriving", "saveSoundBgDriving", "loadDockEnabled", "saveDockEnabled", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class PerformancePrefs {
    public static final PerformancePrefs INSTANCE = new PerformancePrefs();
    public static final String KEY_CLUSTER_FIT_MODE = "cluster_fit_mode";
    public static final String KEY_FRACTION_PEDALS = "fraction";
    public static final String KEY_INSTRUMENT_DISPLAY = "instrument_display";
    public static final String KEY_ROLLOUT_1FT = "rollout_1ft";
    public static final String KEY_SOUND_BG_DRIVING = "sound_bg_driving";
    public static final String KEY_SOUND_ENABLED = "sound_enabled";
    private static final String KEY_SOUND_MODE = "sound_mode";
    public static final String KEY_SOUND_PROFILE = "sound_profile";
    public static final String KEY_SOUND_VOLUME = "sound_volume";
    private static final String PREFS_NAME = "performance_display";

    private PerformancePrefs() {
    }

    public final DriveMode fpPullDriveProfile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DriveMode.INSTANCE.fromId(sp(context).getInt(KEY_SOUND_MODE, DriveMode.SPORT.ordinal()));
    }

    public final void fpStoreDriveProfile(Context context, DriveMode driveMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(driveMode, "mode");
        sp(context).edit().putInt(KEY_SOUND_MODE, driveMode.ordinal()).apply();
    }

    private final SharedPreferences sp(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final int loadDisplayId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getInt(KEY_INSTRUMENT_DISPLAY, 0);
    }

    public final void saveDisplayId(Context context, int id) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putInt(KEY_INSTRUMENT_DISPLAY, RangesKt.coerceAtLeast(id, 0)).apply();
    }

    public final String fpPullDashFitProfile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ClusterFitMode.INSTANCE.normalize(sp(context).getString(KEY_CLUSTER_FIT_MODE, ClusterFitMode.AUTO));
    }

    public final void fpStoreDashFitProfile(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "mode");
        sp(context).edit().putString(KEY_CLUSTER_FIT_MODE, ClusterFitMode.INSTANCE.normalize(str)).apply();
    }

    public final boolean fpPullFractionalPedals(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_FRACTION_PEDALS, false);
    }

    public final void fpStoreFractionalPedals(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_FRACTION_PEDALS, z).apply();
    }

    public final boolean fpPullRollout1Ft(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_ROLLOUT_1FT, false);
    }

    public final void fpStoreRollout1Ft(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_ROLLOUT_1FT, z).apply();
    }

    public final boolean fpPullSoundEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_SOUND_ENABLED, false);
    }

    public final void fpStoreSoundEnabled(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_SOUND_ENABLED, z).apply();
    }

    public final int fpPullSoundProfile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SoundProfile.INSTANCE.normalize(sp(context).getInt(KEY_SOUND_PROFILE, 0));
    }

    public final void fpStoreSoundProfile(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putInt(KEY_SOUND_PROFILE, SoundProfile.INSTANCE.normalize(i)).apply();
    }

    public final int fpPullSoundGain(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return RangesKt.coerceIn(sp(context).getInt(KEY_SOUND_VOLUME, 65), 10, 100);
    }

    public final void fpStoreSoundGain(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putInt(KEY_SOUND_VOLUME, RangesKt.coerceIn(i, 10, 100)).apply();
    }

    public final boolean fpPullSoundBgDriving(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(KEY_SOUND_BG_DRIVING, false);
    }

    public final void fpStoreSoundBgDriving(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(KEY_SOUND_BG_DRIVING, z).apply();
    }

    public final boolean fpPullTrayEnabled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return sp(context).getBoolean(PerformanceDockKt.DOCK_ENABLED, true);
    }

    public final void fpStoreTrayEnabled(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        sp(context).edit().putBoolean(PerformanceDockKt.DOCK_ENABLED, z).apply();
    }
}
