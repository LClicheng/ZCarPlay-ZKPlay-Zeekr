package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: IphoneUsbHost.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class Iap2UsbSession$read$1$queueResult$1$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    Iap2UsbSession$read$1$queueResult$1$1(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.transport.Iap2UsbSession.class, "checkOpenLocked", "checkOpenLocked()V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() throws com.shilapi.xcertplay.transport.IphoneUsbException {
        m726invoke();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m726invoke() throws com.shilapi.xcertplay.transport.IphoneUsbException {
        ((com.shilapi.xcertplay.transport.Iap2UsbSession) this.receiver).checkOpenLocked();
    }
}
