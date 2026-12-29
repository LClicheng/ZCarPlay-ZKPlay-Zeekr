package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LocationReportingSnapshot.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0007J\u001f\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0002\u0010\u001cJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012JF\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0005HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/transport/LocationReportingSnapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requested", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "satellitesUsed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "positionSentAtMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wheelSpeedRequested", "wheelSpeedSentAtMillis", "<init>", "(ZLjava/lang/Integer;Ljava/lang/Long;ZLjava/lang/Long;)V", "getRequested", "()Z", "getSatellitesUsed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPositionSentAtMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWheelSpeedRequested", "getWheelSpeedSentAtMillis", "positionRecent", "nowMillis", "wheelSpeedRecent", "recent", "at", "now", "(Ljava/lang/Long;J)Z", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLjava/lang/Integer;Ljava/lang/Long;ZLjava/lang/Long;)Lcom/shilapi/xcertplay/transport/LocationReportingSnapshot;", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationReportingSnapshot {
    private final java.lang.Long positionSentAtMillis;
    private final boolean requested;
    private final java.lang.Integer satellitesUsed;
    private final boolean wheelSpeedRequested;
    private final java.lang.Long wheelSpeedSentAtMillis;

    public LocationReportingSnapshot() {
        this(false, null, null, false, null, 31, null);
    }

    public static /* synthetic */ com.shilapi.xcertplay.transport.LocationReportingSnapshot copy$default(com.shilapi.xcertplay.transport.LocationReportingSnapshot locationReportingSnapshot, boolean z, java.lang.Integer num, java.lang.Long l, boolean z2, java.lang.Long l2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = locationReportingSnapshot.requested;
        }
        if ((i & 2) != 0) {
            num = locationReportingSnapshot.satellitesUsed;
        }
        if ((i & 4) != 0) {
            l = locationReportingSnapshot.positionSentAtMillis;
        }
        if ((i & 8) != 0) {
            z2 = locationReportingSnapshot.wheelSpeedRequested;
        }
        if ((i & 16) != 0) {
            l2 = locationReportingSnapshot.wheelSpeedSentAtMillis;
        }
        java.lang.Long l3 = l2;
        java.lang.Long l4 = l;
        return locationReportingSnapshot.copy(z, num, l4, z2, l3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRequested() {
        return this.requested;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.Integer getSatellitesUsed() {
        return this.satellitesUsed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.Long getPositionSentAtMillis() {
        return this.positionSentAtMillis;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getWheelSpeedRequested() {
        return this.wheelSpeedRequested;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final java.lang.Long getWheelSpeedSentAtMillis() {
        return this.wheelSpeedSentAtMillis;
    }

    public final com.shilapi.xcertplay.transport.LocationReportingSnapshot copy(boolean requested, java.lang.Integer satellitesUsed, java.lang.Long positionSentAtMillis, boolean wheelSpeedRequested, java.lang.Long wheelSpeedSentAtMillis) {
        return new com.shilapi.xcertplay.transport.LocationReportingSnapshot(requested, satellitesUsed, positionSentAtMillis, wheelSpeedRequested, wheelSpeedSentAtMillis);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.transport.LocationReportingSnapshot)) {
            return false;
        }
        com.shilapi.xcertplay.transport.LocationReportingSnapshot locationReportingSnapshot = (com.shilapi.xcertplay.transport.LocationReportingSnapshot) other;
        return this.requested == locationReportingSnapshot.requested && kotlin.jvm.internal.Intrinsics.areEqual(this.satellitesUsed, locationReportingSnapshot.satellitesUsed) && kotlin.jvm.internal.Intrinsics.areEqual(this.positionSentAtMillis, locationReportingSnapshot.positionSentAtMillis) && this.wheelSpeedRequested == locationReportingSnapshot.wheelSpeedRequested && kotlin.jvm.internal.Intrinsics.areEqual(this.wheelSpeedSentAtMillis, locationReportingSnapshot.wheelSpeedSentAtMillis);
    }

    public int hashCode() {
        int iHashCode = java.lang.Boolean.hashCode(this.requested) * 31;
        java.lang.Integer num = this.satellitesUsed;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.Long l = this.positionSentAtMillis;
        int iHashCode3 = (((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + java.lang.Boolean.hashCode(this.wheelSpeedRequested)) * 31;
        java.lang.Long l2 = this.wheelSpeedSentAtMillis;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "LocationReportingSnapshot(requested=" + this.requested + ", satellitesUsed=" + this.satellitesUsed + ", positionSentAtMillis=" + this.positionSentAtMillis + ", wheelSpeedRequested=" + this.wheelSpeedRequested + ", wheelSpeedSentAtMillis=" + this.wheelSpeedSentAtMillis + ")";
    }

    public LocationReportingSnapshot(boolean z, java.lang.Integer num, java.lang.Long l, boolean z2, java.lang.Long l2) {
        this.requested = z;
        this.satellitesUsed = num;
        this.positionSentAtMillis = l;
        this.wheelSpeedRequested = z2;
        this.wheelSpeedSentAtMillis = l2;
    }

    public /* synthetic */ LocationReportingSnapshot(boolean z, java.lang.Integer num, java.lang.Long l, boolean z2, java.lang.Long l2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : l, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : l2);
    }

    public final boolean fpFetchRequested() {
        return this.requested;
    }

    public final java.lang.Integer fpFetchSatellitesUsed() {
        return this.satellitesUsed;
    }

    public final java.lang.Long fpFetchPosSentAtMs() {
        return this.positionSentAtMillis;
    }

    public final boolean fpFetchAxleVelRequested() {
        return this.wheelSpeedRequested;
    }

    public final java.lang.Long fpFetchAxleVelSentAtMs() {
        return this.wheelSpeedSentAtMillis;
    }

    public final boolean fpPosRecent(long j) {
        return fpOpRecent(this.positionSentAtMillis, j);
    }

    public final boolean fpAxleVelRecent(long j) {
        return fpOpRecent(this.wheelSpeedSentAtMillis, j);
    }

    private final boolean fpOpRecent(java.lang.Long l, long j) {
        if (l == null) {
            return false;
        }
        long jLongValue = j - l.longValue();
        return 0 <= jLongValue && jLongValue < 5001;
    }
}
