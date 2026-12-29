package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayController$start$2$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Boolean> {
    CarPlayController$start$2$1(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.orchestration.CarPlayVideoListener.class, "readParked", "readParked()Ljava/lang/Boolean;", 0);
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final java.lang.Boolean m701invoke() {
        return ((com.shilapi.xcertplay.orchestration.CarPlayVideoListener) this.receiver).readParked();
    }
}
