package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2IdentificationClient.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class Iap2IdentificationClient$identify$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Long, com.shilapi.xcertplay.iap2.wire.Iap2Frame> {
    Iap2IdentificationClient$identify$3(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.iap2.session.Iap2Session.class, "recv", "recv(J)Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;", 0);
    }

    public final com.shilapi.xcertplay.iap2.wire.Iap2Frame invoke(long j) {
        return ((com.shilapi.xcertplay.iap2.session.Iap2Session) this.receiver).recv(j);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        return invoke(((java.lang.Number) obj).longValue());
    }
}
