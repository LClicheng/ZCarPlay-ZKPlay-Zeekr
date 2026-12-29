package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: BluetoothSuspendLease.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/hud/BluetoothPauseOutcome;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "describe", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "paused", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "radioBefore", "stillCurrent", "adbAccess", "(ZLjava/lang/Boolean;ZLjava/lang/String;)Ljava/lang/String;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothPauseOutcome {
    public static final com.shilapi.xcertplay.hud.BluetoothPauseOutcome INSTANCE = new com.shilapi.xcertplay.hud.BluetoothPauseOutcome();

    private BluetoothPauseOutcome() {
    }

    public final java.lang.String describe(boolean paused, java.lang.Boolean radioBefore, boolean stillCurrent, java.lang.String adbAccess) {
        if (paused) {
            return "car Bluetooth paused: Android Bluetooth is off until CarPlay ends";
        }
        if (!stillCurrent) {
            return "car Bluetooth pause cancelled: CarPlay ended first";
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(radioBefore, false)) {
            return "car Bluetooth pause skipped: Android Bluetooth was already off";
        }
        if (radioBefore == null) {
            return "car Bluetooth pause skipped: Android Bluetooth state unknown";
        }
        if (adbAccess == null || kotlin.jvm.internal.Intrinsics.areEqual(adbAccess, "READY")) {
            return "car Bluetooth pause failed: Android Bluetooth stayed on";
        }
        return "car Bluetooth pause failed: ADB access " + adbAccess;
    }
}
