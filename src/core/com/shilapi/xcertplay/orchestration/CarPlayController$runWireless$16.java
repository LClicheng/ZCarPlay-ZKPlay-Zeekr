package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayController$runWireless$16 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> {
    CarPlayController$runWireless$16(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "startWirelessTunnelControl", "startWirelessTunnelControl(Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;)Z", 0);
    }

    public final java.lang.Boolean invoke(com.shilapi.xcertplay.transport.BlockingDuplexByteStream blockingDuplexByteStream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(blockingDuplexByteStream, "p0");
        return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).startWirelessTunnelControl(blockingDuplexByteStream));
    }
}
