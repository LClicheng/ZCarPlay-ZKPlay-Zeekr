package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayController$startWirelessTunnelControl$channel$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.transport.Iap2ArtworkTransfer, kotlin.Unit> {
    CarPlayController$startWirelessTunnelControl$channel$2(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "onArtworkTransfer", "onArtworkTransfer(Lcom/shilapi/xcertplay/transport/Iap2ArtworkTransfer;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((com.shilapi.xcertplay.transport.Iap2ArtworkTransfer) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransfer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2ArtworkTransfer, "p0");
        ((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).onArtworkTransfer(iap2ArtworkTransfer);
    }
}
