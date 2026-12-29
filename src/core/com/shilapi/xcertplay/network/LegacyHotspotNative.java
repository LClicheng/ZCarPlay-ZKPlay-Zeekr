package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LegacyHotspotRadio.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000e\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086 ¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/network/LegacyHotspotNative;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "query", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaceName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class LegacyHotspotNative {
    public static final com.shilapi.xcertplay.network.LegacyHotspotNative INSTANCE = new com.shilapi.xcertplay.network.LegacyHotspotNative();

    public final native int[] query(java.lang.String interfaceName);

    private LegacyHotspotNative() {
    }

    static {
        java.lang.System.loadLibrary("local_hotspot_radio");
    }
}
