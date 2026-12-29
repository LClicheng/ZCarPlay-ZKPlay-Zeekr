package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipNcmBridge.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\tH&J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\tH\u0016¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/EthernetFramePipe;", "Ljava/io/Closeable;", "recv", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "send", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offset", "length", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface EthernetFramePipe extends java.io.Closeable {
    byte[] recv(long timeoutMillis);

    void send(byte[] frame, int timeoutMillis);

    /* JADX INFO: compiled from: LwipNcmBridge.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static void send(com.shilapi.xcertplay.network.EthernetFramePipe ethernetFramePipe, byte[] bArr, int i, int i2, int i3) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "frame");
            com.shilapi.xcertplay.network.EthernetFramePipe.super.send(bArr, i, i2, i3);
        }
    }

    default void send(byte[] frame, int offset, int length, int timeoutMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        if (offset != 0 || length != frame.length) {
            frame = kotlin.collections.ArraysKt.copyOfRange(frame, offset, length + offset);
        }
        send(frame, timeoutMillis);
    }
}
