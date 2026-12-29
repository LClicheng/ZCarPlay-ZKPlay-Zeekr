package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: TcpLiveness.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\rJ\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/network/TcpLiveness;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TCP_KEEPIDLE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TCP_KEEPINTVL", "TCP_KEEPCNT", "configure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "socket", "Ljava/net/Socket;", "diagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tune", "fd", "Ljava/io/FileDescriptor;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TcpLiveness {
    public static final com.shilapi.xcertplay.network.TcpLiveness INSTANCE = new com.shilapi.xcertplay.network.TcpLiveness();
    private static final int TCP_KEEPCNT = 6;
    private static final int TCP_KEEPIDLE = 4;
    private static final int TCP_KEEPINTVL = 5;

    private TcpLiveness() {
    }

    public final void configure(java.net.Socket socket, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> diagnostic) throws java.net.SocketException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(socket, "socket");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diagnostic, "diagnostic");
        socket.setKeepAlive(true);
        if (socket instanceof com.shilapi.xcertplay.network.LwipSocket) {
            diagnostic.invoke("TCP peer health enabled via user-space lwIP keepalive idle=10s interval=3s count=3");
            return;
        }
        if (android.os.Build.VERSION.SDK_INT < 26) {
            diagnostic.invoke("TCP peer health tuning unavailable: API " + android.os.Build.VERSION.SDK_INT);
            return;
        }
        try {
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                android.os.ParcelFileDescriptor parcelFileDescriptorFromSocket = android.os.ParcelFileDescriptor.fromSocket(socket);
                try {
                    com.shilapi.xcertplay.network.TcpLiveness tcpLiveness = INSTANCE;
                    java.io.FileDescriptor fileDescriptor = parcelFileDescriptorFromSocket.getFileDescriptor();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(fileDescriptor, "getFileDescriptor(...)");
                    tcpLiveness.fpOpTune(fileDescriptor);
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    kotlin.io.CloseableKt.closeFinally(parcelFileDescriptorFromSocket, (java.lang.Throwable) null);
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.io.CloseableKt.closeFinally(parcelFileDescriptorFromSocket, th);
                        throw th2;
                    }
                }
            } else {
                java.lang.Object objInvoke = socket.getClass().getMethod("getFileDescriptor$", null).invoke(socket, null);
                kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.io.FileDescriptor");
                fpOpTune((java.io.FileDescriptor) objInvoke);
            }
            diagnostic.invoke("TCP peer health enabled idle=10s interval=3s count=3 deadline=20000ms; no video-idle timeout");
        } catch (java.lang.Exception e) {
            diagnostic.invoke("TCP peer health tuning unavailable: " + e.getClass().getSimpleName());
        }
    }

    private final void fpOpTune(java.io.FileDescriptor fileDescriptor) throws android.system.ErrnoException {
        android.system.Os.setsockoptInt(fileDescriptor, android.system.OsConstants.IPPROTO_TCP, 4, 10);
        android.system.Os.setsockoptInt(fileDescriptor, android.system.OsConstants.IPPROTO_TCP, 5, 3);
        android.system.Os.setsockoptInt(fileDescriptor, android.system.OsConstants.IPPROTO_TCP, 6, 3);
        android.system.Os.setsockoptInt(fileDescriptor, android.system.OsConstants.IPPROTO_TCP, android.system.OsConstants.TCP_USER_TIMEOUT, 20000);
    }
}
