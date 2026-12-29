package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: RtpClockProbe.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/airplay/RtpClockProbe;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "windowNs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(J)V", "firstSample", "firstNs", "started", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "done", "observe", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sample", "nowNs", "(IJ)Ljava/lang/Integer;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RtpClockProbe {
    private boolean done;
    private long firstNs;
    private long firstSample;
    private boolean started;
    private final long windowNs;

    public RtpClockProbe() {
        this(0L, 1, null);
    }

    public RtpClockProbe(long j) {
        this.windowNs = j;
    }

    public /* synthetic */ RtpClockProbe(long j, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 2000000000L : j);
    }

    public final synchronized java.lang.Integer observe(int sample, long nowNs) {
        if (this.done) {
            return null;
        }
        long j = ((long) sample) & 4294967295L;
        if (!this.started) {
            this.started = true;
            this.firstSample = j;
            this.firstNs = nowNs;
            return null;
        }
        long j2 = nowNs - this.firstNs;
        if (j2 < this.windowNs) {
            return null;
        }
        this.done = true;
        return java.lang.Integer.valueOf((int) java.lang.Math.round((((j - this.firstSample) & 4294967295L) * 1.0E9d) / j2));
    }
}
