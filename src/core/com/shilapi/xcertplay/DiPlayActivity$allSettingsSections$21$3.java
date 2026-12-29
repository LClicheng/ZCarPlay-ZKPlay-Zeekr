package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DiPlayActivity$allSettingsSections$21$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> {
    DiPlayActivity$allSettingsSections$21$3(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.DiPlayActivity.class, "onLocationReportingChanged", "onLocationReportingChanged(Z)V", 0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) throws kotlin.NoWhenBranchMatchedException, java.io.IOException {
        invoke(((java.lang.Boolean) obj).booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void invoke(boolean z) throws kotlin.NoWhenBranchMatchedException, java.io.IOException {
        ((com.shilapi.xcertplay.DiPlayActivity) this.receiver).onLocationReportingChanged(z);
    }
}
