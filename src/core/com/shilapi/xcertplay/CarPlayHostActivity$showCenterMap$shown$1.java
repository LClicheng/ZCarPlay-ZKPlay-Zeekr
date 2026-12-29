package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayHostActivity$showCenterMap$shown$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<android.view.Surface, kotlin.Unit> {
    CarPlayHostActivity$showCenterMap$shown$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.CarPlayHostActivity.class, "onCenterMapSurface", "onCenterMapSurface(Landroid/view/Surface;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((android.view.Surface) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(android.view.Surface surface) {
        ((com.shilapi.xcertplay.CarPlayHostActivity) this.receiver).onCenterMapSurface(surface);
    }
}
