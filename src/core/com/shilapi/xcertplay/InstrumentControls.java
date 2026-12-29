package com.shilapi.xcertplay;

/* JADX INFO: compiled from: MapTuning.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0001R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/InstrumentControls;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "output", "Ljava/lang/ref/WeakReference;", "Lcom/shilapi/xcertplay/ClusterNavigationOutput;", "owner", "value", "Lcom/shilapi/xcertplay/MapTuning;", "draft", "getDraft", "()Lcom/shilapi/xcertplay/MapTuning;", "attach", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "map", "detach", "preview", "token", "end", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InstrumentControls {
    public static final com.shilapi.xcertplay.InstrumentControls INSTANCE = new com.shilapi.xcertplay.InstrumentControls();
    private static com.shilapi.xcertplay.MapTuning draft;
    private static java.lang.ref.WeakReference<com.shilapi.xcertplay.ClusterNavigationOutput> output;
    private static java.lang.Object owner;

    private InstrumentControls() {
    }

    public final com.shilapi.xcertplay.MapTuning fpFetchDraft() {
        return draft;
    }

    public final void attach(com.shilapi.xcertplay.ClusterNavigationOutput map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
        output = new java.lang.ref.WeakReference<>(map);
    }

    public final void detach(com.shilapi.xcertplay.ClusterNavigationOutput map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "map");
        java.lang.ref.WeakReference<com.shilapi.xcertplay.ClusterNavigationOutput> weakReference = output;
        if ((weakReference != null ? weakReference.get() : null) == map) {
            output = null;
        }
    }

    public final void preview(java.lang.Object token, com.shilapi.xcertplay.MapTuning value) {
        com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        owner = token;
        draft = value.fpOpBounded();
        java.lang.ref.WeakReference<com.shilapi.xcertplay.ClusterNavigationOutput> weakReference = output;
        if (weakReference == null || (clusterNavigationOutput = weakReference.get()) == null) {
            return;
        }
        clusterNavigationOutput.fpCommitPrefs();
    }

    public final void end(java.lang.Object token) {
        com.shilapi.xcertplay.ClusterNavigationOutput clusterNavigationOutput;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        if (owner != token) {
            return;
        }
        owner = null;
        draft = null;
        java.lang.ref.WeakReference<com.shilapi.xcertplay.ClusterNavigationOutput> weakReference = output;
        if (weakReference == null || (clusterNavigationOutput = weakReference.get()) == null) {
            return;
        }
        clusterNavigationOutput.fpCommitPrefs();
    }
}
