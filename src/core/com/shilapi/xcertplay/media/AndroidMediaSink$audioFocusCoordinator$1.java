package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: AndroidMediaSink.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class AndroidMediaSink$audioFocusCoordinator$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function3<java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, kotlin.Unit> {
    AndroidMediaSink$audioFocusCoordinator$1(java.lang.Object obj) {
        super(3, obj, com.shilapi.xcertplay.media.AndroidMediaSink.class, "priorityVoiceChanged", "priorityVoiceChanged(ZZZ)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        invoke(((java.lang.Boolean) obj).booleanValue(), ((java.lang.Boolean) obj2).booleanValue(), ((java.lang.Boolean) obj3).booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(boolean z, boolean z2, boolean z3) {
        ((com.shilapi.xcertplay.media.AndroidMediaSink) this.receiver).priorityVoiceChanged(z, z2, z3);
    }
}
