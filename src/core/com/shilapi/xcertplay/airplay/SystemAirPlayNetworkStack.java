package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayNetworkStack.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\"\u0010\r\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/airplay/SystemAirPlayNetworkStack;", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "<init>", "()V", "openServerSocket", "Ljava/net/ServerSocket;", "bindAddress", "Ljava/net/InetAddress;", "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "backlog", "openDatagramSocket", "Ljava/net/DatagramSocket;", "bindDatagramSocket", "reuseAddress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class SystemAirPlayNetworkStack implements com.shilapi.xcertplay.airplay.AirPlayNetworkStack {
    public static final com.shilapi.xcertplay.airplay.SystemAirPlayNetworkStack INSTANCE = new com.shilapi.xcertplay.airplay.SystemAirPlayNetworkStack();

    private SystemAirPlayNetworkStack() {
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayNetworkStack
    public java.net.ServerSocket openServerSocket(java.net.InetAddress bindAddress, int port, int backlog) {
        java.net.InetSocketAddress inetSocketAddress;
        java.net.ServerSocket serverSocket = new java.net.ServerSocket();
        try {
            serverSocket.setReuseAddress(true);
            if (bindAddress != null) {
                inetSocketAddress = new java.net.InetSocketAddress(bindAddress, port);
            } else {
                inetSocketAddress = new java.net.InetSocketAddress(port);
            }
            serverSocket.bind(inetSocketAddress, backlog);
            return serverSocket;
        } catch (java.lang.Throwable th) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                serverSocket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            throw th;
        }
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayNetworkStack
    public java.net.DatagramSocket openDatagramSocket(final java.net.InetAddress bindAddress, int port) {
        if (port > 0) {
            return fpWireDatagramPipe(bindAddress, port, true);
        }
        return com.shilapi.xcertplay.airplay.EphemeralUdpPortGuard.INSTANCE.fpEnterExclusive(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.airplay.SystemAirPlayNetworkStack$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.airplay.SystemAirPlayNetworkStack.openDatagramSocket$lambda$1(bindAddress);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.net.DatagramSocket openDatagramSocket$lambda$1(java.net.InetAddress inetAddress) {
        return INSTANCE.fpWireDatagramPipe(inetAddress, 0, false);
    }

    private final java.net.DatagramSocket fpWireDatagramPipe(java.net.InetAddress inetAddress, int i, boolean z) {
        java.net.InetSocketAddress inetSocketAddress;
        java.net.DatagramSocket datagramSocket = new java.net.DatagramSocket((java.net.SocketAddress) null);
        try {
            datagramSocket.setReuseAddress(z);
            if (inetAddress != null) {
                inetSocketAddress = new java.net.InetSocketAddress(inetAddress, i);
            } else {
                inetSocketAddress = new java.net.InetSocketAddress(i);
            }
            datagramSocket.bind(inetSocketAddress);
            return datagramSocket;
        } catch (java.lang.Throwable th) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                datagramSocket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            throw th;
        }
    }
}
