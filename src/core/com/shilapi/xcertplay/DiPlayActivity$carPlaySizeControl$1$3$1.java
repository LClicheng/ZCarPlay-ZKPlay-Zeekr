package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DiPlayActivity$carPlaySizeControl$1$3$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ com.shilapi.xcertplay.DiPlayActivity.SettingButton $button;
    final /* synthetic */ java.lang.String $title;
    final /* synthetic */ com.shilapi.xcertplay.DiPlayActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DiPlayActivity$carPlaySizeControl$1$3$1(com.shilapi.xcertplay.DiPlayActivity diPlayActivity, com.shilapi.xcertplay.DiPlayActivity.SettingButton settingButton, java.lang.String str) {
        super(1, kotlin.jvm.internal.Intrinsics.Kotlin.class, "apply", "carPlaySizeControl$apply(Lcom/shilapi/xcertplay/DiPlayActivity;Lcom/shilapi/xcertplay/DiPlayActivity$SettingButton;Ljava/lang/String;I)V", 0);
        this.this$0 = diPlayActivity;
        this.$button = settingButton;
        this.$title = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws kotlin.NoWhenBranchMatchedException, java.io.IOException {
        invoke(((java.lang.Number) obj).intValue());
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(int i) throws kotlin.NoWhenBranchMatchedException, java.io.IOException {
        com.shilapi.xcertplay.DiPlayActivity.carPlaySizeControl$apply(this.this$0, this.$button, this.$title, i);
    }
}
