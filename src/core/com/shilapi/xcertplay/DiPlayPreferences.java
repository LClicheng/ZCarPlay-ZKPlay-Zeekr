package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayBootstrap.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0015J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0015¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/DiPlayPreferences;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "phoneAddress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "phoneName", "savePhone", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address", "name", "defaultConnectionMode", "Lcom/shilapi/xcertplay/DefaultConnectionMode;", "saveDefaultConnectionMode", "mode", "autoConnectWireless", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nextConnectionWireless", "autoConnect", "saveAutoConnect", "value", "connectOnPhoneBluetooth", "saveConnectOnPhoneBluetooth", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiPlayPreferences {
    public static final com.shilapi.xcertplay.DiPlayPreferences INSTANCE = new com.shilapi.xcertplay.DiPlayPreferences();

    private DiPlayPreferences() {
    }

    private final android.content.SharedPreferences prefs(android.content.Context context) {
        return context.getSharedPreferences("diplay", 0);
    }

    public final java.lang.String fpHandsetAddr(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getString("phone_address", null);
    }

    public final java.lang.String fpHandsetTag(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String string = prefs(context).getString("phone_name", null);
        return string == null ? "Your iPhone" : string;
    }

    public final void fpStoreHandset(android.content.Context context, java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "address");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "name");
        prefs(context).edit().putString("phone_address", str).putString("phone_name", str2).apply();
    }

    public final com.shilapi.xcertplay.DefaultConnectionMode fpBaseConnProfile(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return com.shilapi.xcertplay.DefaultConnectionMode.INSTANCE.fromKey(prefs(context).getString("default_connection_mode", null));
    }

    public final void fpStoreBaseConnProfile(android.content.Context context, com.shilapi.xcertplay.DefaultConnectionMode defaultConnectionMode) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(defaultConnectionMode, "mode");
        prefs(context).edit().putString("default_connection_mode", defaultConnectionMode.getKey()).apply();
    }

    public final boolean fpSmartAttachRadio(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return fpBaseConnProfile(context).wireless(com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullRadioEnabled(context));
    }

    public final boolean fpUpcomingConnRadio(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return fpBaseConnProfile(context).constrain(com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullRadioEnabled(context));
    }

    public final boolean autoConnect(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("auto_connect", false);
    }

    public final void fpStoreSmartAttach(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("auto_connect", z).apply();
    }

    public final boolean fpAttachOnHandsetBt(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return prefs(context).getBoolean("connect_on_phone_bluetooth", false);
    }

    public final void fpStoreAttachOnHandsetBt(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        prefs(context).edit().putBoolean("connect_on_phone_bluetooth", z).apply();
    }
}
