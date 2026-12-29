package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaBridge.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayMediaBridge$standard$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> {
    CarPlayMediaBridge$standard$2(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.CarPlayMediaBridge.class, "onStandardFocusChanged", "onStandardFocusChanged(I)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke(((java.lang.Number) obj).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int i) {
        ((com.shilapi.xcertplay.CarPlayMediaBridge) this.receiver).onStandardFocusChanged(i);
    }
}
