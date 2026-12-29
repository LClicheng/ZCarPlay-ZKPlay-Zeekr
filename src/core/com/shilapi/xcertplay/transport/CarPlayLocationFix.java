package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Iap2LocationClient.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010$\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010%\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001cJj\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\fHÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0016\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0017\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c¨\u0006."}, d2 = {"Lcom/shilapi/xcertplay/transport/CarPlayLocationFix;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "latitudeDegrees", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "longitudeDegrees", "altitudeMeters", "bearingDegrees", "speedMetersPerSecond", "accuracyMeters", "timestampMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "satellitesUsed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;)V", "getLatitudeDegrees", "()D", "getLongitudeDegrees", "getAltitudeMeters", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getBearingDegrees", "getSpeedMetersPerSecond", "getAccuracyMeters", "getTimestampMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSatellitesUsed", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;)Lcom/shilapi/xcertplay/transport/CarPlayLocationFix;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlayLocationFix {
    private final java.lang.Double accuracyMeters;
    private final java.lang.Double altitudeMeters;
    private final java.lang.Double bearingDegrees;
    private final double latitudeDegrees;
    private final double longitudeDegrees;
    private final java.lang.Integer satellitesUsed;
    private final java.lang.Double speedMetersPerSecond;
    private final java.lang.Long timestampMillis;

    public static /* synthetic */ com.shilapi.xcertplay.transport.CarPlayLocationFix copy$default(com.shilapi.xcertplay.transport.CarPlayLocationFix carPlayLocationFix, double d, double d2, java.lang.Double d3, java.lang.Double d4, java.lang.Double d5, java.lang.Double d6, java.lang.Long l, java.lang.Integer num, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            d = carPlayLocationFix.latitudeDegrees;
        }
        double d7 = d;
        if ((i & 2) != 0) {
            d2 = carPlayLocationFix.longitudeDegrees;
        }
        return carPlayLocationFix.copy(d7, d2, (i & 4) != 0 ? carPlayLocationFix.altitudeMeters : d3, (i & 8) != 0 ? carPlayLocationFix.bearingDegrees : d4, (i & 16) != 0 ? carPlayLocationFix.speedMetersPerSecond : d5, (i & 32) != 0 ? carPlayLocationFix.accuracyMeters : d6, (i & 64) != 0 ? carPlayLocationFix.timestampMillis : l, (i & 128) != 0 ? carPlayLocationFix.satellitesUsed : num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLatitudeDegrees() {
        return this.latitudeDegrees;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLongitudeDegrees() {
        return this.longitudeDegrees;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.Double getAltitudeMeters() {
        return this.altitudeMeters;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.Double getBearingDegrees() {
        return this.bearingDegrees;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final java.lang.Double getSpeedMetersPerSecond() {
        return this.speedMetersPerSecond;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final java.lang.Double getAccuracyMeters() {
        return this.accuracyMeters;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final java.lang.Long getTimestampMillis() {
        return this.timestampMillis;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final java.lang.Integer getSatellitesUsed() {
        return this.satellitesUsed;
    }

    public final com.shilapi.xcertplay.transport.CarPlayLocationFix copy(double latitudeDegrees, double longitudeDegrees, java.lang.Double altitudeMeters, java.lang.Double bearingDegrees, java.lang.Double speedMetersPerSecond, java.lang.Double accuracyMeters, java.lang.Long timestampMillis, java.lang.Integer satellitesUsed) {
        return new com.shilapi.xcertplay.transport.CarPlayLocationFix(latitudeDegrees, longitudeDegrees, altitudeMeters, bearingDegrees, speedMetersPerSecond, accuracyMeters, timestampMillis, satellitesUsed);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.transport.CarPlayLocationFix)) {
            return false;
        }
        com.shilapi.xcertplay.transport.CarPlayLocationFix carPlayLocationFix = (com.shilapi.xcertplay.transport.CarPlayLocationFix) other;
        return java.lang.Double.compare(this.latitudeDegrees, carPlayLocationFix.latitudeDegrees) == 0 && java.lang.Double.compare(this.longitudeDegrees, carPlayLocationFix.longitudeDegrees) == 0 && kotlin.jvm.internal.Intrinsics.areEqual(this.altitudeMeters, carPlayLocationFix.altitudeMeters) && kotlin.jvm.internal.Intrinsics.areEqual(this.bearingDegrees, carPlayLocationFix.bearingDegrees) && kotlin.jvm.internal.Intrinsics.areEqual(this.speedMetersPerSecond, carPlayLocationFix.speedMetersPerSecond) && kotlin.jvm.internal.Intrinsics.areEqual(this.accuracyMeters, carPlayLocationFix.accuracyMeters) && kotlin.jvm.internal.Intrinsics.areEqual(this.timestampMillis, carPlayLocationFix.timestampMillis) && kotlin.jvm.internal.Intrinsics.areEqual(this.satellitesUsed, carPlayLocationFix.satellitesUsed);
    }

    public int hashCode() {
        int iHashCode = ((java.lang.Double.hashCode(this.latitudeDegrees) * 31) + java.lang.Double.hashCode(this.longitudeDegrees)) * 31;
        java.lang.Double d = this.altitudeMeters;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        java.lang.Double d2 = this.bearingDegrees;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        java.lang.Double d3 = this.speedMetersPerSecond;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        java.lang.Double d4 = this.accuracyMeters;
        int iHashCode5 = (iHashCode4 + (d4 == null ? 0 : d4.hashCode())) * 31;
        java.lang.Long l = this.timestampMillis;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        java.lang.Integer num = this.satellitesUsed;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "CarPlayLocationFix(latitudeDegrees=" + this.latitudeDegrees + ", longitudeDegrees=" + this.longitudeDegrees + ", altitudeMeters=" + this.altitudeMeters + ", bearingDegrees=" + this.bearingDegrees + ", speedMetersPerSecond=" + this.speedMetersPerSecond + ", accuracyMeters=" + this.accuracyMeters + ", timestampMillis=" + this.timestampMillis + ", satellitesUsed=" + this.satellitesUsed + ")";
    }

    public CarPlayLocationFix(double d, double d2, java.lang.Double d3, java.lang.Double d4, java.lang.Double d5, java.lang.Double d6, java.lang.Long l, java.lang.Integer num) {
        this.latitudeDegrees = d;
        this.longitudeDegrees = d2;
        this.altitudeMeters = d3;
        this.bearingDegrees = d4;
        this.speedMetersPerSecond = d5;
        this.accuracyMeters = d6;
        this.timestampMillis = l;
        this.satellitesUsed = num;
        if (java.lang.Math.abs(d) > Double.MAX_VALUE || -90.0d > d || d > 90.0d) {
            throw new java.lang.IllegalArgumentException("latitudeDegrees must be between -90 and 90".toString());
        }
        if (java.lang.Math.abs(d2) > Double.MAX_VALUE || -180.0d > d2 || d2 > 180.0d) {
            throw new java.lang.IllegalArgumentException("longitudeDegrees must be between -180 and 180".toString());
        }
    }

    public /* synthetic */ CarPlayLocationFix(double d, double d2, java.lang.Double d3, java.lang.Double d4, java.lang.Double d5, java.lang.Double d6, java.lang.Long l, java.lang.Integer num, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, (i & 4) != 0 ? null : d3, (i & 8) != 0 ? null : d4, (i & 16) != 0 ? null : d5, (i & 32) != 0 ? null : d6, (i & 64) != 0 ? null : l, (i & 128) != 0 ? null : num);
    }

    public final double fpFetchLatitudeDegrees() {
        return this.latitudeDegrees;
    }

    public final double fpFetchLongitudeDegrees() {
        return this.longitudeDegrees;
    }

    public final java.lang.Double fpFetchAltitudeMeters() {
        return this.altitudeMeters;
    }

    public final java.lang.Double fpFetchBearingDegrees() {
        return this.bearingDegrees;
    }

    public final java.lang.Double fpFetchVelMetersPerSecond() {
        return this.speedMetersPerSecond;
    }

    public final java.lang.Double fpFetchAccuracyMeters() {
        return this.accuracyMeters;
    }

    public final java.lang.Long getTimestampMillis() {
        return this.timestampMillis;
    }

    public final java.lang.Integer fpFetchSatellitesUsed() {
        return this.satellitesUsed;
    }
}
