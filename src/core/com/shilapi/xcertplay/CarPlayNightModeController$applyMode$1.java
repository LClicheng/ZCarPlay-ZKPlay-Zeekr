package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayNightMode.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayNightModeController$applyMode$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Float, kotlin.Unit> {
    CarPlayNightModeController$applyMode$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.CarPlayNightModeController.class, "onLux", "onLux(F)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke(((java.lang.Number) obj).floatValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(float f) {
        ((com.shilapi.xcertplay.CarPlayNightModeController) this.receiver).onLux(f);
    }
}
