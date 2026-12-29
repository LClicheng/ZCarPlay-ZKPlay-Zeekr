package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2WirelessControlStage;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "IDENTIFIED", "AUTHENTICATED", "SUBSCRIBED", "WIFI_CONFIG_SENT", "CARPLAY_START_SENT", "TRANSPORT_NOTIFIED", "POST_TRANSPORT_WIFI_CONFIG_SENT", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum Iap2WirelessControlStage {
    IDENTIFIED,
    AUTHENTICATED,
    SUBSCRIBED,
    WIFI_CONFIG_SENT,
    CARPLAY_START_SENT,
    TRANSPORT_NOTIFIED,
    POST_TRANSPORT_WIFI_CONFIG_SENT;

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.transport.Iap2WirelessControlStage> getEntries() {
        return $ENTRIES;
    }
}
