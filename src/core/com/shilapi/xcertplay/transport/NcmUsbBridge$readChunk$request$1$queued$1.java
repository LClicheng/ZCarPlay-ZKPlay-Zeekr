package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: NcmUsbBridge.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class NcmUsbBridge$readChunk$request$1$queued$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    NcmUsbBridge$readChunk$request$1$queued$1(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.transport.NcmUsbBridge.class, "checkOpenLocked", "checkOpenLocked()V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() throws com.shilapi.xcertplay.transport.IphoneUsbException {
        m749invoke();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m749invoke() throws com.shilapi.xcertplay.transport.IphoneUsbException {
        ((com.shilapi.xcertplay.transport.NcmUsbBridge) this.receiver).checkOpenLocked();
    }
}
