package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: AndroidMediaSink.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class AndroidMediaSink$audioRenderer$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    AndroidMediaSink$audioRenderer$1(java.lang.Object obj) {
        super(0, obj, com.shilapi.xcertplay.media.AndroidMediaSink.class, "onRegularMediaPcm", "onRegularMediaPcm()V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke() {
        m563invoke();
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m563invoke() {
        ((com.shilapi.xcertplay.media.AndroidMediaSink) this.receiver).onRegularMediaPcm();
    }
}
