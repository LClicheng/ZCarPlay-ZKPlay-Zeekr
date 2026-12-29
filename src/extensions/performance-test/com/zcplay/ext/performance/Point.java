package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010#\u001a\u00020\tHÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J~\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001a\u0010\u0015R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001b\u0010\u0015R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001c\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001d\u0010\u0015¨\u00061"}, d2 = {"Lcom/zcplay/ext/performance/Point;", "", "time", "", "speed", "distance", "lonG", "latG", "input", "Lcom/zcplay/ext/performance/Reading;", "pedalDistance", "pedalSpeed", "slope", "rise", "<init>", "(DDDLjava/lang/Double;Ljava/lang/Double;Lcom/zcplay/ext/performance/Reading;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "getTime", "()D", "getSpeed", "getDistance", "getLonG", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLatG", "getInput", "()Lcom/zcplay/ext/performance/Reading;", "getPedalDistance", "getPedalSpeed", "getSlope", "getRise", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(DDDLjava/lang/Double;Ljava/lang/Double;Lcom/zcplay/ext/performance/Reading;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)Lcom/zcplay/ext/performance/Point;", "equals", "", "other", "hashCode", "", "toString", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final /* data */ class Point {
    private final double distance;
    private final Reading input;
    private final Double latG;
    private final Double lonG;
    private final Double pedalDistance;
    private final Double pedalSpeed;
    private final Double rise;
    private final Double slope;
    private final double speed;
    private final double time;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Double getRise() {
        return this.rise;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getLonG() {
        return this.lonG;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getLatG() {
        return this.latG;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Reading getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getPedalDistance() {
        return this.pedalDistance;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getPedalSpeed() {
        return this.pedalSpeed;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getSlope() {
        return this.slope;
    }

    public final Point copy(double time, double speed, double distance, Double lonG, Double latG, Reading input, Double pedalDistance, Double pedalSpeed, Double slope, Double rise) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new Point(time, speed, distance, lonG, latG, input, pedalDistance, pedalSpeed, slope, rise);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Point)) {
            return false;
        }
        Point point = (Point) other;
        return Double.compare(this.time, point.time) == 0 && Double.compare(this.speed, point.speed) == 0 && Double.compare(this.distance, point.distance) == 0 && Intrinsics.areEqual(this.lonG, point.lonG) && Intrinsics.areEqual(this.latG, point.latG) && Intrinsics.areEqual(this.input, point.input) && Intrinsics.areEqual(this.pedalDistance, point.pedalDistance) && Intrinsics.areEqual(this.pedalSpeed, point.pedalSpeed) && Intrinsics.areEqual(this.slope, point.slope) && Intrinsics.areEqual(this.rise, point.rise);
    }

    public int hashCode() {
        int iHashCode = ((((Double.hashCode(this.time) * 31) + Double.hashCode(this.speed)) * 31) + Double.hashCode(this.distance)) * 31;
        Double d = this.lonG;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.latG;
        int iHashCode3 = (((iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31) + this.input.hashCode()) * 31;
        Double d3 = this.pedalDistance;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.pedalSpeed;
        int iHashCode5 = (iHashCode4 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.slope;
        int iHashCode6 = (iHashCode5 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.rise;
        return iHashCode6 + (d6 != null ? d6.hashCode() : 0);
    }

    public String toString() {
        return "Point(time=" + this.time + ", speed=" + this.speed + ", distance=" + this.distance + ", lonG=" + this.lonG + ", latG=" + this.latG + ", input=" + this.input + ", pedalDistance=" + this.pedalDistance + ", pedalSpeed=" + this.pedalSpeed + ", slope=" + this.slope + ", rise=" + this.rise + ")";
    }

    public Point(double d, double d2, double d3, Double d4, Double d5, Reading reading, Double d6, Double d7, Double d8, Double d9) {
        Intrinsics.checkNotNullParameter(reading, "input");
        this.time = d;
        this.speed = d2;
        this.distance = d3;
        this.lonG = d4;
        this.latG = d5;
        this.input = reading;
        this.pedalDistance = d6;
        this.pedalSpeed = d7;
        this.slope = d8;
        this.rise = d9;
    }

    public final double getTime() {
        return this.time;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final double getDistance() {
        return this.distance;
    }

    public final Double fpFetchLonG() {
        return this.lonG;
    }

    public final Double fpFetchLatG() {
        return this.latG;
    }

    public final Reading getInput() {
        return this.input;
    }

    public final Double fpFetchPedalDistance() {
        return this.pedalDistance;
    }

    public final Double fpFetchPedalVel() {
        return this.pedalSpeed;
    }

    public final Double fpFetchSlope() {
        return this.slope;
    }

    public final Double fpFetchRise() {
        return this.rise;
    }
}
