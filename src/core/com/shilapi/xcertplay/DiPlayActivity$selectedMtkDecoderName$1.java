package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DiPlayActivity$selectedMtkDecoderName$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.String, java.lang.String> {
    DiPlayActivity$selectedMtkDecoderName$1(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.media.MtkDecoderTuning.class, "selectedDecoderName", "selectedDecoderName(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    public final java.lang.String invoke(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
        return ((com.shilapi.xcertplay.media.MtkDecoderTuning) this.receiver).selectedDecoderName(str);
    }
}
