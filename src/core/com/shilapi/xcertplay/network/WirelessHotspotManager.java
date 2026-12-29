package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WirelessHotspotManager.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/WirelessHotspotManager;", "Ljava/io/Closeable;", "start", "Lcom/shilapi/xcertplay/network/WirelessHotspotInfo;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "validateReady", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onCarPlayConfirmed", "connectionDiagnosticSnapshot", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface WirelessHotspotManager extends java.io.Closeable {
    default void onCarPlayConfirmed() {
    }

    com.shilapi.xcertplay.network.WirelessHotspotInfo start(long timeoutMillis);

    default void validateReady() {
    }

    /* JADX INFO: compiled from: WirelessHotspotManager.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static void fpInspectPrimed(com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager) {
            com.shilapi.xcertplay.network.WirelessHotspotManager.super.validateReady();
        }

        @java.lang.Deprecated
        public static void fpOnAutoStreamConfirmed(com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager) {
            com.shilapi.xcertplay.network.WirelessHotspotManager.super.onCarPlayConfirmed();
        }

        @java.lang.Deprecated
        public static java.lang.String fpConnDiagSnapshot(com.shilapi.xcertplay.network.WirelessHotspotManager wirelessHotspotManager) {
            return com.shilapi.xcertplay.network.WirelessHotspotManager.super.connectionDiagnosticSnapshot();
        }
    }

    default java.lang.String connectionDiagnosticSnapshot() {
        return "association=not_exposed";
    }
}
