package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DiPlayActivity$musicEffectsControls$slider$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.String> {
    final /* synthetic */ java.text.NumberFormat $percentFormat;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DiPlayActivity$musicEffectsControls$slider$1(java.text.NumberFormat numberFormat) {
        super(1, kotlin.jvm.internal.Intrinsics.Kotlin.class, "percent", "musicEffectsControls$percent(Ljava/text/NumberFormat;I)Ljava/lang/String;", 0);
        this.$percentFormat = numberFormat;
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        return invoke(((java.lang.Number) obj).intValue());
    }

    public final java.lang.String invoke(int i) {
        return com.shilapi.xcertplay.DiPlayActivity.musicEffectsControls$percent(this.$percentFormat, i);
    }
}
