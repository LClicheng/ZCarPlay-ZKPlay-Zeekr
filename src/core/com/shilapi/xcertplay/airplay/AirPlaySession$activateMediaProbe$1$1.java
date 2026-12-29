package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlaySession.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class AirPlaySession$activateMediaProbe$1$1 extends kotlin.jvm.internal.AdaptedFunctionReference implements kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> {
    AirPlaySession$activateMediaProbe$1$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.airplay.AirPlaySession.class, "debugLog", "debugLog(Ljava/lang/String;Z)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((java.lang.String) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
        com.shilapi.xcertplay.airplay.AirPlaySession.debugLog$default((com.shilapi.xcertplay.airplay.AirPlaySession) this.receiver, str, false, 2, null);
    }
}
