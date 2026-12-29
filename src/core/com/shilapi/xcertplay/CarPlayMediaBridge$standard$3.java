package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaBridge.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayMediaBridge$standard$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    CarPlayMediaBridge$standard$3(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.CarPlayMediaBridge.class, "restorePhoneMediaFocus", "restorePhoneMediaFocus()V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m156invoke();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m156invoke() {
        ((com.shilapi.xcertplay.CarPlayMediaBridge) this.receiver).restorePhoneMediaFocus();
    }
}
