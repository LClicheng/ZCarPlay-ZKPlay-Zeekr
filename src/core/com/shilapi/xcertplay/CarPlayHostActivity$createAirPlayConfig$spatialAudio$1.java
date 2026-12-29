package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayHostActivity$createAirPlayConfig$spatialAudio$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> {
    CarPlayHostActivity$createAirPlayConfig$spatialAudio$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.CarPlayHostActivity.class, "appendLog", "appendLog(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.String) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
        ((com.shilapi.xcertplay.CarPlayHostActivity) this.receiver).appendLog(str);
    }
}
