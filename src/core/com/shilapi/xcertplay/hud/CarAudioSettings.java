package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: CarAudioSettings.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007J\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007J\u0018\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00122\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/hud/CarAudioSettings;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "phoneAudioRoute", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "setPhoneAudioRoute", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "enabled", "phoneAudioRouteApps", "setPhoneAudioRouteApps", "callControls", "setCallControls", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarAudioSettings {
    public static final com.shilapi.xcertplay.hud.CarAudioSettings INSTANCE = new com.shilapi.xcertplay.hud.CarAudioSettings();
    private static final java.lang.String PREFS = "zcplay_audio_route";

    private CarAudioSettings() {
    }

    public final boolean fpHandsetSoundCourse(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("carplay_calls", false);
    }

    public final void fpAssignHandsetSoundCourse(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("carplay_calls", z).apply();
    }

    public final boolean phoneAudioRouteApps(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("other_voip_calls", false);
    }

    public final void fpAssignHandsetSoundCourseApps(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("other_voip_calls", z).apply();
    }

    public final boolean callControls(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("call_keys", false);
    }

    public final void fpAssignCallControls(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("call_keys", z).apply();
    }

    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return context.getSharedPreferences(PREFS, 0);
    }
}
