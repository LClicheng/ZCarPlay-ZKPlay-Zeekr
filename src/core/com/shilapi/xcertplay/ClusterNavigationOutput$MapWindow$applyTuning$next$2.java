package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterNavigation.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class ClusterNavigationOutput$MapWindow$applyTuning$next$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<android.view.Surface, kotlin.Unit> {
    ClusterNavigationOutput$MapWindow$applyTuning$next$2(java.lang.Object obj) {
        super(1, obj, com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow.class, "disconnect", "disconnect(Landroid/view/Surface;)V", 0);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        invoke((android.view.Surface) obj);
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(android.view.Surface surface) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(surface, "p0");
        ((com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow) this.receiver).disconnect(surface);
    }
}
