package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayRotation.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayRotation$squareSide$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function3<java.lang.String, java.lang.String, java.lang.Integer, java.lang.Boolean> {
    CarPlayRotation$squareSide$1(java.lang.Object obj) {
        super(3, obj, com.shilapi.xcertplay.CarPlayRotation.class, "configures", "configures(Ljava/lang/String;Ljava/lang/String;I)Z", 0);
    }

    public final java.lang.Boolean invoke(java.lang.String str, java.lang.String str2, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "p1");
        return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.CarPlayRotation) this.receiver).configures(str, str2, i));
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        return invoke((java.lang.String) obj, (java.lang.String) obj2, ((java.lang.Number) obj3).intValue());
    }
}
