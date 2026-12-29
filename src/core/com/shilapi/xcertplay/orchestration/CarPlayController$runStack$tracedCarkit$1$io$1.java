package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayController$runStack$tracedCarkit$1$io$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> {
    CarPlayController$runStack$tracedCarkit$1$io$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "connectionDiagnostic", "connectionDiagnostic(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.String) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
        ((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).connectionDiagnostic(str);
    }
}
