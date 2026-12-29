package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayMediaEngine.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayMediaEngine$onBufferedAudio$buffered$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> {
    CarPlayMediaEngine$onBufferedAudio$buffered$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.airplay.AirPlaySession.class, "logDebug", "logDebug$shared(Ljava/lang/String;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.String) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
        ((com.shilapi.xcertplay.airplay.AirPlaySession) this.receiver).logDebug$shared(str);
    }
}
