package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2IdentificationClient.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class Iap2IdentificationClient$identify$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<com.shilapi.xcertplay.iap2.wire.Iap2Frame, java.lang.Long, kotlin.Unit> {
    Iap2IdentificationClient$identify$4(java.lang.Object obj) {
        super(2, obj, com.shilapi.xcertplay.iap2.session.Iap2Session.class, "send", "send(Lcom/shilapi/xcertplay/iap2/wire/Iap2Frame;J)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
        invoke((com.shilapi.xcertplay.iap2.wire.Iap2Frame) obj, ((java.lang.Number) obj2).longValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(com.shilapi.xcertplay.iap2.wire.Iap2Frame iap2Frame, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Frame, "p0");
        ((com.shilapi.xcertplay.iap2.session.Iap2Session) this.receiver).send(iap2Frame, j);
    }
}
