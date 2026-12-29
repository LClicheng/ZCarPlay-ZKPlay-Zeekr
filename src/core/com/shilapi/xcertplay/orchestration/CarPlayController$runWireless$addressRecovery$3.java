package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayController$runWireless$addressRecovery$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> {
    public static final com.shilapi.xcertplay.orchestration.CarPlayController$runWireless$addressRecovery$3 INSTANCE = new com.shilapi.xcertplay.orchestration.CarPlayController$runWireless$addressRecovery$3();

    CarPlayController$runWireless$addressRecovery$3() {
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
