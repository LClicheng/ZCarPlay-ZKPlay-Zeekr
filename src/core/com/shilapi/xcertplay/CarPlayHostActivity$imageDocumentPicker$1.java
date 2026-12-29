package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayHostActivity$imageDocumentPicker$1 implements androidx.activity.result.ActivityResultCallback, kotlin.jvm.internal.FunctionAdapter {
    final /* synthetic */ com.shilapi.xcertplay.CarPlayHostActivity $tmp0;

    CarPlayHostActivity$imageDocumentPicker$1(com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivity) {
        this.$tmp0 = carPlayHostActivity;
    }

    public final boolean equals(java.lang.Object obj) {
        if ((obj instanceof androidx.activity.result.ActivityResultCallback) && (obj instanceof kotlin.jvm.internal.FunctionAdapter)) {
            return kotlin.jvm.internal.Intrinsics.areEqual(getFunctionDelegate(), ((kotlin.jvm.internal.FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    public final kotlin.Function<?> getFunctionDelegate() {
        return new kotlin.jvm.internal.FunctionReferenceImpl<>(1, this.$tmp0, com.shilapi.xcertplay.CarPlayHostActivity.class, "cropSelectedImage", "cropSelectedImage(Landroid/net/Uri;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    public final void onActivityResult(android.net.Uri uri) {
        this.$tmp0.cropSelectedImage(uri);
    }
}
