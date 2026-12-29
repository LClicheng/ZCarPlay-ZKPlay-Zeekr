package com.shilapi.xcertplay;

/* JADX INFO: compiled from: WirelessStartupRetryBudget.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u000bJ\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/WirelessStartupRetryBudget;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "retries", "getRetries", "()I", "frameSession", "firstFrameMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nextDelayMillis", "()Ljava/lang/Long;", "firstFrame", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "nowMillis", "resetIfStable", "disconnected", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "manualRetry", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WirelessStartupRetryBudget {
    private long firstFrameMillis;
    private java.lang.Object frameSession;
    private int retries;

    /* JADX INFO: renamed from: fpFetchRetries, reason: from getter */
    public final int getRetries() {
        return this.retries;
    }

    public final java.lang.Long fpUpcomingWaitMs() {
        int i = this.retries;
        if (i >= 5) {
            return null;
        }
        this.retries = i + 1;
        return java.lang.Long.valueOf(kotlin.ranges.RangesKt.coerceAtMost((1 << i) * 2000, 30000L));
    }

    public final boolean fpInitialSlice(java.lang.Object obj, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "session");
        if (this.frameSession == obj) {
            return false;
        }
        this.frameSession = obj;
        this.firstFrameMillis = j;
        return true;
    }

    public final boolean fpRewindIfStable(java.lang.Object obj, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "session");
        if (this.frameSession != obj || j - this.firstFrameMillis < 60000) {
            return false;
        }
        this.retries = 0;
        return true;
    }

    public final void disconnected() {
        this.frameSession = null;
    }

    public final void fpCustomReattempt() {
        this.retries = 0;
        disconnected();
    }
}
