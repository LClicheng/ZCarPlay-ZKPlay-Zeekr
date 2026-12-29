package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterNavigation.kt */
@kotlin.Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/shilapi/xcertplay/ClusterNavigationOutput$MapWindow$applyTuning$next$3$1", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "v", "Landroid/view/View;", "onViewDetachedFromWindow", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterNavigationOutput$MapWindow$applyTuning$next$3$1 implements android.view.View.OnAttachStateChangeListener {
    final /* synthetic */ com.shilapi.xcertplay.MapTuning $value;
    final /* synthetic */ com.shilapi.xcertplay.ClusterNavigationOutput this$0;
    final /* synthetic */ com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow this$1;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View v) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v, "v");
    }

    ClusterNavigationOutput$MapWindow$applyTuning$next$3$1(com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput, com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow, com.shilapi.xcertplay.MapTuning mapTuning) {
        this.this$0 = clusterNavigationOutput;
        this.this$1 = mapWindow;
        this.$value = mapTuning;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(final android.view.View v) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v, "v");
        if (v.isHardwareAccelerated()) {
            return;
        }
        final com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput = this.this$0;
        final com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow = this.this$1;
        final com.shilapi.xcertplay.MapTuning mapTuning = this.$value;
        v.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.ClusterNavigationOutput$MapWindow$applyTuning$next$3$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.ClusterNavigationOutput$MapWindow$applyTuning$next$3$1.onViewAttachedToWindow$lambda$0(clusterNavigationOutput, mapWindow, v, mapTuning);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewAttachedToWindow$lambda$0(com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput, com.shilapi.xcertplay.ClusterNavigationOutput.MapWindow mapWindow, android.view.View view, com.shilapi.xcertplay.MapTuning mapTuning) {
        if (clusterNavigationOutput.current == mapWindow && mapWindow.video == view) {
            com.shilapi.xcertplay.MapTuning mapTuning2 = mapWindow.last;
            mapWindow.fpSkipClip("hardware acceleration unavailable", (mapTuning2 != null ? mapTuning2.getZoom() : mapTuning.getZoom()) > 100);
            mapWindow.fpCommitTuning();
        }
    }
}
