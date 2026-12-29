package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipAirPlaySockets.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u001a\u0010\r\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipAirPlayNetworkStack;", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "bridge", "Lcom/shilapi/xcertplay/network/LwipNcmBridge;", "<init>", "(Lcom/shilapi/xcertplay/network/LwipNcmBridge;)V", "openServerSocket", "Ljava/net/ServerSocket;", "bindAddress", "Ljava/net/InetAddress;", "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "backlog", "openDatagramSocket", "Ljava/net/DatagramSocket;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LwipAirPlayNetworkStack implements com.shilapi.xcertplay.airplay.AirPlayNetworkStack {
    private final com.shilapi.xcertplay.network.LwipNcmBridge bridge;

    public LwipAirPlayNetworkStack(com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lwipNcmBridge, "bridge");
        this.bridge = lwipNcmBridge;
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayNetworkStack
    public java.net.ServerSocket openServerSocket(java.net.InetAddress bindAddress, int port, int backlog) {
        com.shilapi.xcertplay.network.LwipServerSocket lwipServerSocket = new com.shilapi.xcertplay.network.LwipServerSocket(this.bridge);
        try {
            lwipServerSocket.setReuseAddress(true);
            if (bindAddress == null) {
                bindAddress = this.bridge.getLinkLocalAddress();
            }
            lwipServerSocket.bind(new java.net.InetSocketAddress(bindAddress, port), backlog);
            return lwipServerSocket;
        } catch (java.lang.Throwable th) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                lwipServerSocket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            throw th;
        }
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayNetworkStack
    public java.net.DatagramSocket openDatagramSocket(java.net.InetAddress bindAddress, int port) {
        com.shilapi.xcertplay.network.LwipDatagramSocket lwipDatagramSocket = new com.shilapi.xcertplay.network.LwipDatagramSocket(this.bridge);
        try {
            lwipDatagramSocket.setReuseAddress(port > 0);
            if (bindAddress == null) {
                bindAddress = java.net.InetAddress.getByName("::");
            }
            lwipDatagramSocket.bind(new java.net.InetSocketAddress(bindAddress, port));
            return lwipDatagramSocket;
        } catch (java.lang.Throwable th) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                lwipDatagramSocket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            throw th;
        }
    }
}
