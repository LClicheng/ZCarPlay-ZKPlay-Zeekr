package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaBridge.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayMediaBridge$standard$1 extends kotlin.jvm.internal.AdaptedFunctionReference implements kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> {
    CarPlayMediaBridge$standard$1(java.lang.Object obj) {
        super(2, obj, com.shilapi.xcertplay.CarPlayMediaBridge.class, "send", "send(ILjava/lang/String;)Z", 8);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
        invoke(((java.lang.Number) obj).intValue(), (java.lang.String) obj2);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int i, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p1");
        ((com.shilapi.xcertplay.CarPlayMediaBridge) this.receiver).send(i, str);
    }
}
