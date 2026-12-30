package com.shilapi.xcertplay.orchestration;

@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class FirstTcpWatchdog$startSessionSent$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    FirstTcpWatchdog$startSessionSent$1(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.orchestration.FirstTcpWatchdog.class, "expire", "expire()V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m704invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void m704invoke() {
        ((com.shilapi.xcertplay.orchestration.FirstTcpWatchdog) this.receiver).expire();
    }
}
