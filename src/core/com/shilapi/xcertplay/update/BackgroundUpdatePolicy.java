package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: BackgroundUpdateWorker.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/update/BackgroundUpdatePolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "connectionBusy", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hasSession", "active", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BackgroundUpdatePolicy {
    public static final com.shilapi.xcertplay.update.BackgroundUpdatePolicy INSTANCE = new com.shilapi.xcertplay.update.BackgroundUpdatePolicy();

    public final boolean fpConnBusy(boolean z, boolean z2) {
        return z && !z2;
    }

    private BackgroundUpdatePolicy() {
    }
}
