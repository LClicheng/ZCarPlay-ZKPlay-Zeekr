package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayTcpAccepted.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u001a,\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u000b0\nH\u0000¨\u0006\f"}, d2 = {"isInternalAirPlayPeer", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "peer", "Ljava/net/InetAddress;", "local", "acceptFrom", "Ljava/net/Socket;", "Ljava/net/ServerSocket;", "expected", "onRejected", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AirPlayTcpAcceptedKt {
    public static final boolean fpVerifyInnerAirStreamPeer(java.net.InetAddress inetAddress, java.net.InetAddress inetAddress2) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "peer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress2, "local");
        if (inetAddress.isLoopbackAddress() || kotlin.jvm.internal.Intrinsics.areEqual(inetAddress, inetAddress2)) {
            return true;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(java.net.NetworkInterface.getByInetAddress(inetAddress) != null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = true;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    public static /* synthetic */ java.net.Socket acceptFrom$default(java.net.ServerSocket serverSocket, java.net.InetAddress inetAddress, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AirPlayTcpAcceptedKt$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.airplay.AirPlayTcpAcceptedKt.acceptFrom$lambda$1((java.net.InetAddress) obj2);
                }
            };
        }
        return fpOpAcceptFrom(serverSocket, inetAddress, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit acceptFrom$lambda$1(java.net.InetAddress inetAddress) {
        return kotlin.Unit.INSTANCE;
    }

    public static final java.net.Socket fpOpAcceptFrom(java.net.ServerSocket serverSocket, java.net.InetAddress inetAddress, kotlin.jvm.functions.Function1<? super java.net.InetAddress, kotlin.Unit> function1) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serverSocket, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "expected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onRejected");
        while (true) {
            java.net.Socket socketAccept = serverSocket.accept();
            if (kotlin.jvm.internal.Intrinsics.areEqual(socketAccept.getInetAddress(), inetAddress)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(socketAccept);
                return socketAccept;
            }
            function1.invoke(socketAccept.getInetAddress());
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                socketAccept.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }
}
