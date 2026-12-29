package com.shilapi.xcertplay.media;

import kotlin.Metadata;

/* JADX INFO: compiled from: LiveVideoMeter.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/LiveVideoCounters;", "", "received", "", "rendered", "decodeNanos", "decodeSamples", "<init>", "(JJJJ)V", "getReceived", "()J", "getRendered", "getDecodeNanos", "getDecodeSamples", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LiveVideoCounters {
    private final long decodeNanos;
    private final long decodeSamples;
    private final long received;
    private final long rendered;

    public static /* synthetic */ LiveVideoCounters copy$default(LiveVideoCounters liveVideoCounters, long j, long j2, long j3, long j4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = liveVideoCounters.received;
        }
        long j5 = j;
        if ((i & 2) != 0) {
            j2 = liveVideoCounters.rendered;
        }
        long j6 = j2;
        if ((i & 4) != 0) {
            j3 = liveVideoCounters.decodeNanos;
        }
        return liveVideoCounters.copy(j5, j6, j3, (i & 8) != 0 ? liveVideoCounters.decodeSamples : j4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getReceived() {
        return this.received;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getRendered() {
        return this.rendered;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getDecodeNanos() {
        return this.decodeNanos;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDecodeSamples() {
        return this.decodeSamples;
    }

    public final LiveVideoCounters copy(long received, long rendered, long decodeNanos, long decodeSamples) {
        return new LiveVideoCounters(received, rendered, decodeNanos, decodeSamples);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiveVideoCounters)) {
            return false;
        }
        LiveVideoCounters liveVideoCounters = (LiveVideoCounters) other;
        return this.received == liveVideoCounters.received && this.rendered == liveVideoCounters.rendered && this.decodeNanos == liveVideoCounters.decodeNanos && this.decodeSamples == liveVideoCounters.decodeSamples;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.received) * 31) + Long.hashCode(this.rendered)) * 31) + Long.hashCode(this.decodeNanos)) * 31) + Long.hashCode(this.decodeSamples);
    }

    public String toString() {
        return "LiveVideoCounters(received=" + this.received + ", rendered=" + this.rendered + ", decodeNanos=" + this.decodeNanos + ", decodeSamples=" + this.decodeSamples + ")";
    }

    public LiveVideoCounters(long j, long j2, long j3, long j4) {
        this.received = j;
        this.rendered = j2;
        this.decodeNanos = j3;
        this.decodeSamples = j4;
    }

    public final long getReceived() {
        return this.received;
    }

    public final long getRendered() {
        return this.rendered;
    }

    public final long fpFetchUnpackNanos() {
        return this.decodeNanos;
    }

    public final long fpFetchUnpackSamples() {
        return this.decodeSamples;
    }
}
