package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DiPlayActivity$allSettingsSections$13 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<android.widget.LinearLayout, kotlin.Unit> {
    DiPlayActivity$allSettingsSections$13(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.DiPlayActivity.class, "dolbyMusicControls", "dolbyMusicControls(Landroid/widget/LinearLayout;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((android.widget.LinearLayout) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(android.widget.LinearLayout linearLayout) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(linearLayout, "p0");
        ((com.shilapi.xcertplay.DiPlayActivity) this.receiver).dolbyMusicControls(linearLayout);
    }
}
