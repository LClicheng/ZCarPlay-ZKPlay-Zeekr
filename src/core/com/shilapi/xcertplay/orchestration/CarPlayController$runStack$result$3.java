package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayController$runStack$result$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain> {
    final /* synthetic */ com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint $endpoint;
    final /* synthetic */ com.shilapi.xcertplay.transport.NcmUsbBridge $ncm;
    final /* synthetic */ kotlin.jvm.internal.Ref.ObjectRef<java.lang.Long> $wiredLastRetryAtNanos;
    final /* synthetic */ kotlin.jvm.internal.Ref.IntRef $wiredStartRetryCount;
    final /* synthetic */ com.shilapi.xcertplay.orchestration.CarPlayController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CarPlayController$runStack$result$3(com.shilapi.xcertplay.transport.NcmUsbBridge ncmUsbBridge, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.transport.Iap2WiredCarPlayEndpoint iap2WiredCarPlayEndpoint, kotlin.jvm.internal.Ref.IntRef intRef, kotlin.jvm.internal.Ref.ObjectRef<java.lang.Long> objectRef) {
        super(0, kotlin.jvm.internal.Intrinsics.Kotlin.class, "startAgain", "runStack$startAgain(Lcom/shilapi/xcertplay/transport/NcmUsbBridge;Lcom/shilapi/xcertplay/orchestration/CarPlayController;Lcom/shilapi/xcertplay/transport/Iap2WiredCarPlayEndpoint;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$ObjectRef;)Lcom/shilapi/xcertplay/transport/Iap2WiredControlClient$StartAgain;", 0);
        this.$ncm = ncmUsbBridge;
        this.this$0 = carPlayController;
        this.$endpoint = iap2WiredCarPlayEndpoint;
        this.$wiredStartRetryCount = intRef;
        this.$wiredLastRetryAtNanos = objectRef;
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final com.shilapi.xcertplay.transport.Iap2WiredControlClient.StartAgain m698invoke() {
        return com.shilapi.xcertplay.orchestration.CarPlayController.runStack$startAgain(this.$ncm, this.this$0, this.$endpoint, this.$wiredStartRetryCount, this.$wiredLastRetryAtNanos);
    }
}
