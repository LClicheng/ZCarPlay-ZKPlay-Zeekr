package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DiPlayActivity$musicEffectsControls$controls$5 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.String> {
    final /* synthetic */ java.text.NumberFormat $integerFormat;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DiPlayActivity$musicEffectsControls$controls$5(java.text.NumberFormat numberFormat) {
        super(1, kotlin.jvm.internal.Intrinsics.Kotlin.class, "decibels", "musicEffectsControls$decibels(Ljava/text/NumberFormat;I)Ljava/lang/String;", 0);
        this.$integerFormat = numberFormat;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        return invoke(((java.lang.Number) obj).intValue());
    }

    public final java.lang.String invoke(int i) {
        return com.shilapi.xcertplay.DiPlayActivity.musicEffectsControls$decibels(this.$integerFormat, i);
    }
}
