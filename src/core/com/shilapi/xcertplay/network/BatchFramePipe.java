package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipNcmBridge.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\b`\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\u0007H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/BatchFramePipe;", "Lcom/shilapi/xcertplay/network/EthernetFramePipe;", "receiveBatch", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timeout", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "consume", "Lkotlin/Function3;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BatchFramePipe extends com.shilapi.xcertplay.network.EthernetFramePipe {
    boolean receiveBatch(long timeout, kotlin.jvm.functions.Function3<? super byte[], ? super int[], ? super java.lang.Integer, java.lang.Boolean> consume);

    /* JADX INFO: compiled from: LwipNcmBridge.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static void send(com.shilapi.xcertplay.network.BatchFramePipe batchFramePipe, byte[] bArr, int i, int i2, int i3) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "frame");
            com.shilapi.xcertplay.network.BatchFramePipe.super.send(bArr, i, i2, i3);
        }
    }
}
