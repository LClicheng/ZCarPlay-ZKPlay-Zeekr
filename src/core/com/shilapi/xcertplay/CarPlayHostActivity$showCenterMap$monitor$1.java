package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayHostActivity$showCenterMap$monitor$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> {
    CarPlayHostActivity$showCenterMap$monitor$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.CarPlayHostActivity.class, "onHomeScreenVisible", "onHomeScreenVisible(Z)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke(((java.lang.Boolean) obj).booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ((com.shilapi.xcertplay.CarPlayHostActivity) this.receiver).onHomeScreenVisible(z);
    }
}
