package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayTcpAccepted.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayTcpAccepted;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "listener", "Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;", "internal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "acceptedAtNanos", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;ZJ)V", "getListener", "()Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;", "getInternal", "()Z", "getAcceptedAtNanos", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AirPlayTcpAccepted {
    private final long acceptedAtNanos;
    private final boolean internal;
    private final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity listener;

    public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayTcpAccepted copy$default(com.shilapi.xcertplay.airplay.AirPlayTcpAccepted airPlayTcpAccepted, com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity, boolean z, long j, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            airPlayListenerIdentity = airPlayTcpAccepted.listener;
        }
        if ((i & 2) != 0) {
            z = airPlayTcpAccepted.internal;
        }
        if ((i & 4) != 0) {
            j = airPlayTcpAccepted.acceptedAtNanos;
        }
        return airPlayTcpAccepted.copy(airPlayListenerIdentity, z, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getInternal() {
        return this.internal;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getAcceptedAtNanos() {
        return this.acceptedAtNanos;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayTcpAccepted copy(com.shilapi.xcertplay.airplay.AirPlayListenerIdentity listener, boolean internal, long acceptedAtNanos) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        return new com.shilapi.xcertplay.airplay.AirPlayTcpAccepted(listener, internal, acceptedAtNanos);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.AirPlayTcpAccepted)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.AirPlayTcpAccepted airPlayTcpAccepted = (com.shilapi.xcertplay.airplay.AirPlayTcpAccepted) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.listener, airPlayTcpAccepted.listener) && this.internal == airPlayTcpAccepted.internal && this.acceptedAtNanos == airPlayTcpAccepted.acceptedAtNanos;
    }

    public int hashCode() {
        return (((this.listener.hashCode() * 31) + java.lang.Boolean.hashCode(this.internal)) * 31) + java.lang.Long.hashCode(this.acceptedAtNanos);
    }

    public java.lang.String toString() {
        return "AirPlayTcpAccepted(listener=" + this.listener + ", internal=" + this.internal + ", acceptedAtNanos=" + this.acceptedAtNanos + ")";
    }

    public AirPlayTcpAccepted(com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity, boolean z, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayListenerIdentity, "listener");
        this.listener = airPlayListenerIdentity;
        this.internal = z;
        this.acceptedAtNanos = j;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity getListener() {
        return this.listener;
    }

    public final boolean fpFetchInner() {
        return this.internal;
    }

    public final long fpFetchAcceptedAtNanos() {
        return this.acceptedAtNanos;
    }
}
