package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: NavigationOutputs.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class NavigationOutputs$register$worker$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    NavigationOutputs$register$worker$1(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.hud.VehicleNavigationOutput.class, "clear", "clear()V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m532invoke();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m532invoke() {
        ((com.shilapi.xcertplay.hud.VehicleNavigationOutput) this.receiver).clear();
    }
}
