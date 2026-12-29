package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010JB\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/zcplay/ext/performance/Fix;", "", "t", "", "lat", "lon", "error", "bearing", "<init>", "(DDDDLjava/lang/Double;)V", "getT", "()D", "getLat", "getLon", "getError", "getBearing", "()Ljava/lang/Double;", "Ljava/lang/Double;", "component1", "component2", "component3", "component4", "component5", "copy", "(DDDDLjava/lang/Double;)Lcom/zcplay/ext/performance/Fix;", "equals", "", "other", "hashCode", "", "toString", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final /* data */ class Fix {
    private final Double bearing;
    private final double error;
    private final double lat;
    private final double lon;
    private final double t;

    public static /* synthetic */ Fix copy$default(Fix fix, double d, double d2, double d3, double d4, Double d5, int i, Object obj) {
        if ((i & 1) != 0) {
            d = fix.t;
        }
        double d6 = d;
        if ((i & 2) != 0) {
            d2 = fix.lat;
        }
        return fix.copy(d6, d2, (i & 4) != 0 ? fix.lon : d3, (i & 8) != 0 ? fix.error : d4, (i & 16) != 0 ? fix.bearing : d5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getT() {
        return this.t;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLon() {
        return this.lon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getBearing() {
        return this.bearing;
    }

    public final Fix copy(double t, double lat, double lon, double error, Double bearing) {
        return new Fix(t, lat, lon, error, bearing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Fix)) {
            return false;
        }
        Fix fix = (Fix) other;
        return Double.compare(this.t, fix.t) == 0 && Double.compare(this.lat, fix.lat) == 0 && Double.compare(this.lon, fix.lon) == 0 && Double.compare(this.error, fix.error) == 0 && Intrinsics.areEqual(this.bearing, fix.bearing);
    }

    public int hashCode() {
        int iHashCode = ((((((Double.hashCode(this.t) * 31) + Double.hashCode(this.lat)) * 31) + Double.hashCode(this.lon)) * 31) + Double.hashCode(this.error)) * 31;
        Double d = this.bearing;
        return iHashCode + (d == null ? 0 : d.hashCode());
    }

    public String toString() {
        return "Fix(t=" + this.t + ", lat=" + this.lat + ", lon=" + this.lon + ", error=" + this.error + ", bearing=" + this.bearing + ")";
    }

    public Fix(double d, double d2, double d3, double d4, Double d5) {
        this.t = d;
        this.lat = d2;
        this.lon = d3;
        this.error = d4;
        this.bearing = d5;
    }

    public final double fpFetchLat() {
        return this.lat;
    }

    public final double fpFetchLon() {
        return this.lon;
    }

    public final Double getBearing() {
        return this.bearing;
    }

    public final double getError() {
        return this.error;
    }

    public final double getT() {
        return this.t;
    }
}
