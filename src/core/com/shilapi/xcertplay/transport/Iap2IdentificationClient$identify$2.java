package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2IdentificationClient.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class Iap2IdentificationClient$identify$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Long, java.lang.Boolean> {
    Iap2IdentificationClient$identify$2(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.iap2.session.Iap2Session.class, "awaitReady", "awaitReady(J)Z", 0);
    }

    public final java.lang.Boolean invoke(long j) {
        return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.iap2.session.Iap2Session) this.receiver).awaitReady(j));
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        return invoke(((java.lang.Number) obj).longValue());
    }
}
