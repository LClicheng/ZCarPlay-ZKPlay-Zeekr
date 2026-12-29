package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: FirstTcpWatchdog.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class FirstTcpWatchdog$startSessionSent$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    FirstTcpWatchdog$startSessionSent$1(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.orchestration.FirstTcpWatchdog.class, "expire", "expire()V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m704invoke();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m704invoke() {
        ((com.shilapi.xcertplay.orchestration.FirstTcpWatchdog) this.receiver).expire();
    }
}
