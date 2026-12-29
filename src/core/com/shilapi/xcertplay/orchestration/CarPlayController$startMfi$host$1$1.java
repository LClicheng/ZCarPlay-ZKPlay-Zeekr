package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayController$startMfi$host$1$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult, kotlin.Unit> {
    CarPlayController$startMfi$host$1$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "onCh341Permission", "onCh341Permission(Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult;)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws kotlin.NoWhenBranchMatchedException {
        invoke((com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult) obj);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult permissionResult) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(permissionResult, "p0");
        ((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).onCh341Permission(permissionResult);
    }
}
