package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SettingsContact.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class SettingsContact$refresh$1$1$delay$1$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<com.shilapi.xcertplay.ContactCard, kotlin.Unit> {
    SettingsContact$refresh$1$1$delay$1$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.SettingsContact.class, "publish", "publish(Lcom/shilapi/xcertplay/ContactCard;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((com.shilapi.xcertplay.ContactCard) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(com.shilapi.xcertplay.ContactCard contactCard) {
        ((com.shilapi.xcertplay.SettingsContact) this.receiver).publish(contactCard);
    }
}
