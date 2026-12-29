package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessStartupPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessStartupFailure;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "HOTSPOT_NOT_READY", "FIRST_TCP_TIMEOUT", "HOTSPOT_CONFIGURATION", "BLUETOOTH_UNUSABLE", "WIFI_DIRECT_BESIDE_HOTSPOT", "retryable", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getRetryable", "()Z", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum WirelessStartupFailure {
    HOTSPOT_NOT_READY,
    FIRST_TCP_TIMEOUT,
    HOTSPOT_CONFIGURATION,
    BLUETOOTH_UNUSABLE,
    WIFI_DIRECT_BESIDE_HOTSPOT;

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.WirelessStartupFailure> getEntries() {
        return $ENTRIES;
    }

    public final boolean getRetryable() {
        return (this == HOTSPOT_CONFIGURATION || this == BLUETOOTH_UNUSABLE || this == WIFI_DIRECT_BESIDE_HOTSPOT) ? false : true;
    }
}
