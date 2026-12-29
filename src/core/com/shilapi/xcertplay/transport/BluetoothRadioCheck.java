package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: BluetoothRadioCheck.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007J'\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/transport/BluetoothRadioCheck;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "blocker", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "adapterPresent", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "enabled", "pausedByDiPlay", "blockerForState", "state", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(ZLjava/lang/Integer;Z)Ljava/lang/String;", "failure", "Ljava/io/IOException;", "NO_ADAPTER", "RADIO_OFF_MARK", "RADIO_OFF", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BluetoothRadioCheck {
    public static final com.shilapi.xcertplay.transport.BluetoothRadioCheck INSTANCE = new com.shilapi.xcertplay.transport.BluetoothRadioCheck();
    public static final java.lang.String NO_ADAPTER = "Bluetooth adapter is unavailable: Android on this head unit cannot open connections for apps";
    public static final java.lang.String RADIO_OFF = "Turn on Bluetooth in the head unit's settings, then reconnect";
    public static final java.lang.String RADIO_OFF_MARK = "Turn on Bluetooth";

    private BluetoothRadioCheck() {
    }

    public final java.lang.String blocker(boolean adapterPresent, boolean enabled, boolean pausedByDiPlay) {
        if (!adapterPresent) {
            return NO_ADAPTER;
        }
        if (enabled || pausedByDiPlay) {
            return null;
        }
        return RADIO_OFF;
    }

    public final java.lang.String fpBlockerForPhase(boolean z, java.lang.Integer num, boolean z2) {
        if (!z || num == null) {
            return NO_ADAPTER;
        }
        if ((num.intValue() == 10 || num.intValue() == 13) && !z2) {
            return RADIO_OFF;
        }
        return null;
    }

    public final java.io.IOException failure(java.lang.String blocker) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(blocker, "blocker");
        return kotlin.jvm.internal.Intrinsics.areEqual(blocker, NO_ADAPTER) ? new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.BLUETOOTH_UNUSABLE, blocker, null, 4, null) : new java.io.IOException(blocker);
    }
}
