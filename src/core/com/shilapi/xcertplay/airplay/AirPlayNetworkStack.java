package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayNetworkStack.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ(\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H&J\u001e\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "openServerSocket", "Ljava/net/ServerSocket;", "bindAddress", "Ljava/net/InetAddress;", "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "backlog", "openDatagramSocket", "Ljava/net/DatagramSocket;", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AirPlayNetworkStack {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.AirPlayNetworkStack.Companion INSTANCE = com.shilapi.xcertplay.airplay.AirPlayNetworkStack.Companion.$$INSTANCE;

    java.net.DatagramSocket openDatagramSocket(java.net.InetAddress bindAddress, int port);

    java.net.ServerSocket openServerSocket(java.net.InetAddress bindAddress, int port, int backlog);

    /* JADX INFO: compiled from: AirPlayNetworkStack.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ java.net.ServerSocket openServerSocket$default(com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, java.net.InetAddress inetAddress, int i, int i2, int i3, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openServerSocket");
        }
        if ((i3 & 1) != 0) {
            inetAddress = null;
        }
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = 50;
        }
        return airPlayNetworkStack.openServerSocket(inetAddress, i, i2);
    }

    static /* synthetic */ java.net.DatagramSocket openDatagramSocket$default(com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, java.net.InetAddress inetAddress, int i, int i2, java.lang.Object obj) {
        if (obj != null) {
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openDatagramSocket");
        }
        if ((i2 & 1) != 0) {
            inetAddress = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return airPlayNetworkStack.openDatagramSocket(inetAddress, i);
    }

    /* JADX INFO: compiled from: AirPlayNetworkStack.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "SYSTEM", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "getSYSTEM", "()Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayNetworkStack.Companion $$INSTANCE = new com.shilapi.xcertplay.airplay.AirPlayNetworkStack.Companion();
        private static final com.shilapi.xcertplay.airplay.AirPlayNetworkStack SYSTEM = com.shilapi.xcertplay.airplay.SystemAirPlayNetworkStack.INSTANCE;

        private Companion() {
        }

        public final com.shilapi.xcertplay.airplay.AirPlayNetworkStack fpFetchSys() {
            return SYSTEM;
        }
    }
}
