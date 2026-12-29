package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotTethering.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarHotspotTethering$enable$startAdb$1$2$1$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<java.lang.String, java.lang.Integer, java.lang.String> {
    CarHotspotTethering$enable$startAdb$1$2$1$2(java.lang.Object obj) {
        super(2, obj, com.shilapi.xcertplay.adb.LocalAdb.class, "shell", "shell(Ljava/lang/String;I)Ljava/lang/String;", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
        return invoke((java.lang.String) obj, ((java.lang.Number) obj2).intValue());
    }

    public final java.lang.String invoke(java.lang.String str, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
        return ((com.shilapi.xcertplay.adb.LocalAdb) this.receiver).shell(str, i);
    }
}
