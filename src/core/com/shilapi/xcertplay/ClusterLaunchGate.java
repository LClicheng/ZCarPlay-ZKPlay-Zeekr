package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterLaunchGate.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bJ\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bJ\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/ClusterLaunchGate;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "focusWaitMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(J)V", "awaitingFocusSince", "awaitingFocus", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getAwaitingFocus", "()Z", "request", "now", "hostFocused", "due", "hostVisible", "reset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "launch", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterLaunchGate {
    public static final long FOCUS_WAIT_MILLIS = 1500;
    public static final long TICK_MILLIS = 100;
    private long awaitingFocusSince;
    private final long focusWaitMillis;

    public ClusterLaunchGate() {
        this(0L, 1, null);
    }

    public ClusterLaunchGate(long j) {
        this.focusWaitMillis = j;
        this.awaitingFocusSince = -1L;
    }

    public /* synthetic */ ClusterLaunchGate(long j, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1500L : j);
    }

    public final boolean fpFetchAwaitingSel() {
        return this.awaitingFocusSince >= 0;
    }

    public final boolean request(long now, boolean hostFocused) {
        if (hostFocused) {
            return launch();
        }
        if (this.awaitingFocusSince >= 0) {
            return false;
        }
        this.awaitingFocusSince = now;
        return false;
    }

    public final boolean fpOpDue(long j, boolean z, boolean z2) {
        long j2 = this.awaitingFocusSince;
        if (j2 < 0) {
            return false;
        }
        if (z || !z2 || j - j2 >= this.focusWaitMillis) {
            return launch();
        }
        return false;
    }

    public final void reset() {
        this.awaitingFocusSince = -1L;
    }

    private final boolean launch() {
        this.awaitingFocusSince = -1L;
        return true;
    }
}
