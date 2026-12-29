package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2WirelessControlClient.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/transport/Iap2StartSessionSent;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sentAtNanos", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(J)V", "getSentAtNanos", "()J", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Iap2StartSessionSent {
    private final long sentAtNanos;

    public static /* synthetic */ com.shilapi.xcertplay.transport.Iap2StartSessionSent copy$default(com.shilapi.xcertplay.transport.Iap2StartSessionSent iap2StartSessionSent, long j, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            j = iap2StartSessionSent.sentAtNanos;
        }
        return iap2StartSessionSent.copy(j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSentAtNanos() {
        return this.sentAtNanos;
    }

    public final com.shilapi.xcertplay.transport.Iap2StartSessionSent copy(long sentAtNanos) {
        return new com.shilapi.xcertplay.transport.Iap2StartSessionSent(sentAtNanos);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof com.shilapi.xcertplay.transport.Iap2StartSessionSent) && this.sentAtNanos == ((com.shilapi.xcertplay.transport.Iap2StartSessionSent) other).sentAtNanos;
    }

    public int hashCode() {
        return java.lang.Long.hashCode(this.sentAtNanos);
    }

    public java.lang.String toString() {
        return "Iap2StartSessionSent(sentAtNanos=" + this.sentAtNanos + ")";
    }

    public Iap2StartSessionSent(long j) {
        this.sentAtNanos = j;
    }

    public final long fpFetchSentAtNanos() {
        return this.sentAtNanos;
    }
}
