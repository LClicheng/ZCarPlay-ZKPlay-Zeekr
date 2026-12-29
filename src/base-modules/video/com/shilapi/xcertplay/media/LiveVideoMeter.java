package com.shilapi.xcertplay.media;

import kotlin.Metadata;

/* JADX INFO: compiled from: LiveVideoMeter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\rR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/media/LiveVideoMeter;", "", "<init>", "()V", "last", "Lcom/shilapi/xcertplay/media/LiveVideoCounters;", "lastNanos", "", "update", "Lcom/shilapi/xcertplay/media/LiveVideoReading;", "counters", "nowNanos", "reset", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LiveVideoMeter {
    private LiveVideoCounters last;
    private long lastNanos;

    public final LiveVideoReading update(LiveVideoCounters counters, long nowNanos) {
        LiveVideoCounters liveVideoCounters = this.last;
        long j = nowNanos - this.lastNanos;
        this.last = counters;
        this.lastNanos = nowNanos;
        if (counters == null || liveVideoCounters == null || j <= 0 || counters.getReceived() < liveVideoCounters.getReceived() || counters.getRendered() < liveVideoCounters.getRendered()) {
            return null;
        }
        double d = j / 1.0E9d;
        long jFpFetchUnpackSamples = counters.fpFetchUnpackSamples() - liveVideoCounters.fpFetchUnpackSamples();
        return new LiveVideoReading((int) Math.round((counters.getRendered() - liveVideoCounters.getRendered()) / d), (int) Math.round((counters.getReceived() - liveVideoCounters.getReceived()) / d), jFpFetchUnpackSamples > 0 ? (int) (((counters.fpFetchUnpackNanos() - liveVideoCounters.fpFetchUnpackNanos()) / jFpFetchUnpackSamples) / ((long) 1000000)) : -1);
    }

    public final void reset() {
        this.last = null;
        this.lastNanos = 0L;
    }
}
