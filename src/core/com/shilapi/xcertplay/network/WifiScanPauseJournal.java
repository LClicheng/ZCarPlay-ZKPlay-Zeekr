package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiScanPauseSession.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiScanPauseJournal;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "initialPending", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "commit", "Lkotlin/Function1;", "<init>", "(ZLkotlin/jvm/functions/Function1;)V", "value", "pending", "getPending", "()Z", "save", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiScanPauseJournal {
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, java.lang.Boolean> commit;
    private boolean pending;

    /* JADX WARN: Multi-variable type inference failed */
    public WifiScanPauseJournal(boolean z, kotlin.jvm.functions.Function1<? super java.lang.Boolean, java.lang.Boolean> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "commit");
        this.commit = function1;
        this.pending = z;
    }

    /* JADX INFO: renamed from: fpFetchQueued, reason: from getter */
    public final boolean getPending() {
        return this.pending;
    }

    public final boolean save(boolean value) {
        java.lang.Boolean bool = (java.lang.Boolean) this.commit.invoke(java.lang.Boolean.valueOf(value));
        if (bool.booleanValue()) {
            this.pending = value;
        }
        return bool.booleanValue();
    }
}
