package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/performance/GateLine;", "", "lat", "", "lon", "bearing", "halfWidthM", "<init>", "(DDDD)V", "getLat", "()D", "getLon", "getBearing", "getHalfWidthM", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final /* data */ class GateLine {
    private final double bearing;
    private final double halfWidthM;
    private final double lat;
    private final double lon;

    public static /* synthetic */ GateLine copy$default(GateLine gateLine, double d, double d2, double d3, double d4, int i, Object obj) {
        if ((i & 1) != 0) {
            d = gateLine.lat;
        }
        double d5 = d;
        if ((i & 2) != 0) {
            d2 = gateLine.lon;
        }
        double d6 = d2;
        if ((i & 4) != 0) {
            d3 = gateLine.bearing;
        }
        return gateLine.copy(d5, d6, d3, (i & 8) != 0 ? gateLine.halfWidthM : d4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLon() {
        return this.lon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getBearing() {
        return this.bearing;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getHalfWidthM() {
        return this.halfWidthM;
    }

    public final GateLine copy(double lat, double lon, double bearing, double halfWidthM) {
        return new GateLine(lat, lon, bearing, halfWidthM);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GateLine)) {
            return false;
        }
        GateLine gateLine = (GateLine) other;
        return Double.compare(this.lat, gateLine.lat) == 0 && Double.compare(this.lon, gateLine.lon) == 0 && Double.compare(this.bearing, gateLine.bearing) == 0 && Double.compare(this.halfWidthM, gateLine.halfWidthM) == 0;
    }

    public int hashCode() {
        return (((((Double.hashCode(this.lat) * 31) + Double.hashCode(this.lon)) * 31) + Double.hashCode(this.bearing)) * 31) + Double.hashCode(this.halfWidthM);
    }

    public String toString() {
        return "GateLine(lat=" + this.lat + ", lon=" + this.lon + ", bearing=" + this.bearing + ", halfWidthM=" + this.halfWidthM + ")";
    }

    public GateLine(double d, double d2, double d3, double d4) {
        this.lat = d;
        this.lon = d2;
        this.bearing = d3;
        this.halfWidthM = d4;
    }

    public /* synthetic */ GateLine(double d, double d2, double d3, double d4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, (i & 8) != 0 ? 25.0d : d4);
    }

    public final double fpFetchLat() {
        return this.lat;
    }

    public final double fpFetchLon() {
        return this.lon;
    }

    public final double getBearing() {
        return this.bearing;
    }

    public final double fpFetchHalfSpanM() {
        return this.halfWidthM;
    }
}
