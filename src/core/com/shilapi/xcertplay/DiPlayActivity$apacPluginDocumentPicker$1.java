package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class DiPlayActivity$apacPluginDocumentPicker$1 implements androidx.activity.result.ActivityResultCallback, kotlin.jvm.internal.FunctionAdapter {
    final /* synthetic */ com.shilapi.xcertplay.DiPlayActivity $tmp0;

    DiPlayActivity$apacPluginDocumentPicker$1(com.shilapi.xcertplay.DiPlayActivity diPlayActivity) {
        this.$tmp0 = diPlayActivity;
    }

    public final boolean equals(java.lang.Object obj) {
        if ((obj instanceof androidx.activity.result.ActivityResultCallback) && (obj instanceof kotlin.jvm.internal.FunctionAdapter)) {
            return kotlin.jvm.internal.Intrinsics.areEqual(getFunctionDelegate(), ((kotlin.jvm.internal.FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    public final kotlin.Function<?> getFunctionDelegate() {
        return new kotlin.jvm.internal.FunctionReferenceImpl<>(1, this.$tmp0, com.shilapi.xcertplay.DiPlayActivity.class, "previewLocalExtensions", "previewLocalExtensions(Ljava/util/List;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onActivityResult(java.util.List<? extends android.net.Uri> list) throws kotlin.NoWhenBranchMatchedException, java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "p0");
        this.$tmp0.previewLocalExtensions(list);
    }
}
