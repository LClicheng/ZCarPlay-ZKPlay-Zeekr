package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: FeedbackPositionMonitor.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0003J*\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/airplay/FeedbackPositionMonitor;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sampleRate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "repeatNs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(IJ)V", "received", "Ljava/lang/Long;", "baselineLogged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastOverrunNs", "observeRtp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sample", "onFeedback", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "type", "connectionId", "reported", "nowNs", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FeedbackPositionMonitor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.FeedbackPositionMonitor.Companion INSTANCE = new com.shilapi.xcertplay.airplay.FeedbackPositionMonitor.Companion(null);
    public static final double OVERRUN_SECONDS = 0.1d;
    private boolean baselineLogged;
    private java.lang.Long lastOverrunNs;
    private java.lang.Long received;
    private final long repeatNs;
    private final int sampleRate;

    public FeedbackPositionMonitor(int i, long j) {
        this.sampleRate = i;
        this.repeatNs = j;
    }

    public /* synthetic */ FeedbackPositionMonitor(int i, long j, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? com.shilapi.xcertplay.orchestration.ConnectionIoDiagnostics.REPORT_INTERVAL_NANOS : j);
    }

    public final synchronized void fpTrackRtp(int i) {
        long j = ((long) i) & 4294967295L;
        java.lang.Long l = this.received;
        if (l == null || INSTANCE.fpOpSamplesAhead(j, l.longValue()) > 0) {
            this.received = java.lang.Long.valueOf(j);
        }
    }

    public final synchronized java.lang.String fpOpOnFeedback(int i, java.lang.Object obj, long j, long j2) {
        java.lang.Long l;
        java.lang.Long l2 = this.received;
        if (l2 == null) {
            return null;
        }
        long jLongValue = l2.longValue();
        long jFpOpSamplesAhead = INSTANCE.fpOpSamplesAhead(j, jLongValue);
        boolean z = ((double) jFpOpSamplesAhead) > ((double) this.sampleRate) * 0.1d;
        boolean z2 = this.baselineLogged;
        if (z2 && !z) {
            return null;
        }
        if (z2 && (l = this.lastOverrunNs) != null && j2 - l.longValue() < this.repeatNs) {
            return null;
        }
        this.baselineLogged = true;
        if (z) {
            this.lastOverrunNs = java.lang.Long.valueOf(j2);
        }
        return "Audio: feedback type=" + i + " id=" + (obj == null ? 0 : obj) + " reported=" + j + " received=" + jLongValue + " aheadMs=" + ((jFpOpSamplesAhead * ((long) 1000)) / ((long) this.sampleRate)) + (z ? " overrun=true" : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
    }

    /* JADX INFO: compiled from: FeedbackPositionMonitor.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/airplay/FeedbackPositionMonitor$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "OVERRUN_SECONDS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "samplesAhead", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sample", "base", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long fpOpSamplesAhead(long j, long j2) {
            return (int) ((j - j2) & 4294967295L);
        }

        private Companion() {
        }
    }
}
