package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipNcmBridge.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"asEthernetFramePipe", "Lcom/shilapi/xcertplay/network/EthernetFramePipe;", "Lcom/shilapi/xcertplay/transport/NcmUsbBridge;", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class LwipNcmBridgeKt {
    public static final com.shilapi.xcertplay.network.EthernetFramePipe fpAsEthernetSlicePipe(final com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ncmUsbBridge, "<this>");
        return new com.shilapi.xcertplay.network.BatchFramePipe() { // from class: com.shilapi.xcertplay.network.LwipNcmBridgeKt$asEthernetFramePipe$1
            @Override // com.shilapi.xcertplay.network.BatchFramePipe
            public boolean receiveBatch(long timeout, kotlin.jvm.functions.Function3<? super byte[], ? super int[], ? super java.lang.Integer, java.lang.Boolean> consume) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(consume, "consume");
                return ncmUsbBridge.recvBatch$shared(timeout, consume);
            }

            @Override // com.shilapi.xcertplay.network.EthernetFramePipe
            public byte[] recv(long timeoutMillis) {
                return ncmUsbBridge.recv(timeoutMillis);
            }

            @Override // com.shilapi.xcertplay.network.EthernetFramePipe
            public void send(byte[] frame, int timeoutMillis) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
                ncmUsbBridge.send(frame, timeoutMillis);
            }

            @Override // com.shilapi.xcertplay.network.EthernetFramePipe
            public void send(byte[] frame, int offset, int length, int timeoutMillis) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
                ncmUsbBridge.send(frame, offset, length, timeoutMillis);
            }

            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                ncmUsbBridge.close();
            }
        };
    }
}
