package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayController$sendMediaButtonToPhone$1$1$1$1$1$1$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Boolean> {
    CarPlayController$sendMediaButtonToPhone$1$1$1$1$1$1$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.airplay.AirPlaySession.class, "sendMediaReport", "sendMediaReport(I)Z", 0);
    }

    public final java.lang.Boolean invoke(int i) {
        return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.airplay.AirPlaySession) this.receiver).sendMediaReport(i));
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        return invoke(((java.lang.Number) obj).intValue());
    }
}
