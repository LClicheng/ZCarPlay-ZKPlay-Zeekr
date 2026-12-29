package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: P2pStartupRecovery.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pHotspotConflict;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PROMPT_REPLY_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "failure", "Lcom/shilapi/xcertplay/network/WirelessStartupException;", "sdk", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hotspotOn", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rejection", "Lcom/shilapi/xcertplay/network/P2pCreateRejected;", "(ILjava/lang/Boolean;Lcom/shilapi/xcertplay/network/P2pCreateRejected;)Lcom/shilapi/xcertplay/network/WirelessStartupException;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class P2pHotspotConflict {
    public static final com.shilapi.xcertplay.network.P2pHotspotConflict INSTANCE = new com.shilapi.xcertplay.network.P2pHotspotConflict();
    public static final long PROMPT_REPLY_MILLIS = 1000;

    private P2pHotspotConflict() {
    }

    public final com.shilapi.xcertplay.network.WirelessStartupException failure(int sdk, java.lang.Boolean hotspotOn, com.shilapi.xcertplay.network.P2pCreateRejected rejection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rejection, "rejection");
        if (sdk < 33 || !kotlin.jvm.internal.Intrinsics.areEqual(hotspotOn, true) || rejection.getReason() != 2) {
            return null;
        }
        java.lang.Long replyMillis = rejection.getReplyMillis();
        if ((replyMillis != null ? replyMillis.longValue() : 0L) < 1000) {
            return null;
        }
        com.shilapi.xcertplay.network.WirelessStartupException wirelessStartupException = new com.shilapi.xcertplay.network.WirelessStartupException(com.shilapi.xcertplay.network.WirelessStartupFailure.WIFI_DIRECT_BESIDE_HOTSPOT, "Android was not allowed to turn the car hotspot off for Wi-Fi Direct", null, 4, null);
        wirelessStartupException.initCause(rejection);
        return wirelessStartupException;
    }
}
