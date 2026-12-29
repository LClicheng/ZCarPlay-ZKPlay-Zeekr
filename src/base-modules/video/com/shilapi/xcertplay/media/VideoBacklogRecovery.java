package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: VideoBacklogRecovery.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fJ-\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0013R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoBacklogRecovery;", "", "<init>", "()V", "episodeStartNs", "", "Ljava/lang/Long;", "initialSpanNs", "initialPendingFrames", "", "lastObservedNs", "reset", "", "observe", "", "nowNs", "currentReceivedNs", "pendingFrames", "newestPendingReceivedNs", "(JJILjava/lang/Long;)Z", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoBacklogRecovery {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int FRAME_GROWTH = 4;

    @Deprecated
    public static final long GRACE_NS = 750000000;

    @Deprecated
    public static final long HARD_AGE_NS = 1500000000;

    @Deprecated
    public static final long LOW_AGE_NS = 150000000;

    @Deprecated
    public static final long LOW_SPAN_NS = 50000000;

    @Deprecated
    public static final long SOFT_AGE_NS = 250000000;

    @Deprecated
    public static final long SOFT_SPAN_NS = 100000000;

    @Deprecated
    public static final long SPAN_GROWTH_NS = 100000000;
    private Long episodeStartNs;
    private int initialPendingFrames;
    private long initialSpanNs;
    private Long lastObservedNs;

    public final void reset() {
        this.episodeStartNs = null;
        this.initialSpanNs = 0L;
        this.initialPendingFrames = 0;
        this.lastObservedNs = null;
    }

    public final boolean observe(long nowNs, long currentReceivedNs, int pendingFrames, Long newestPendingReceivedNs) {
        Long l;
        if (pendingFrames <= 0 || newestPendingReceivedNs == null || currentReceivedNs > nowNs || newestPendingReceivedNs.longValue() > nowNs || newestPendingReceivedNs.longValue() < currentReceivedNs || ((l = this.lastObservedNs) != null && nowNs < l.longValue())) {
            reset();
            return false;
        }
        this.lastObservedNs = Long.valueOf(nowNs);
        long j = nowNs - currentReceivedNs;
        long jLongValue = newestPendingReceivedNs.longValue() - currentReceivedNs;
        if (j <= LOW_AGE_NS || jLongValue <= 50000000) {
            reset();
            return false;
        }
        if (j >= HARD_AGE_NS && jLongValue >= 100000000) {
            reset();
            return true;
        }
        if (j > SOFT_AGE_NS && jLongValue >= 100000000) {
            Long l2 = this.episodeStartNs;
            if (l2 == null) {
                this.episodeStartNs = Long.valueOf(nowNs);
                this.initialSpanNs = jLongValue;
                this.initialPendingFrames = pendingFrames;
                return false;
            }
            boolean z = jLongValue - this.initialSpanNs >= 100000000 || pendingFrames - this.initialPendingFrames >= 4;
            if (nowNs - l2.longValue() >= GRACE_NS && z) {
                reset();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: compiled from: VideoBacklogRecovery.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoBacklogRecovery$Companion;", "", "<init>", "()V", "SOFT_AGE_NS", "", "SOFT_SPAN_NS", "LOW_AGE_NS", "LOW_SPAN_NS", "HARD_AGE_NS", "GRACE_NS", "SPAN_GROWTH_NS", "FRAME_GROWTH", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
