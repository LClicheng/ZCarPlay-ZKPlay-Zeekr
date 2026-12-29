package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: NcmUsbBridge.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class NcmUsbBridge$Companion$retryUsbSetup$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> {
    public static final com.shilapi.xcertplay.transport.NcmUsbBridge$Companion$retryUsbSetup$1 INSTANCE = new com.shilapi.xcertplay.transport.NcmUsbBridge$Companion$retryUsbSetup$1();

    NcmUsbBridge$Companion$retryUsbSetup$1() {
        super(1, java.lang.Thread.class, "sleep", "sleep(J)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws java.lang.InterruptedException {
        invoke(((java.lang.Number) obj).longValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(long j) throws java.lang.InterruptedException {
        java.lang.Thread.sleep(j);
    }
}
