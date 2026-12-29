package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0018J\u000b\u0010/\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u00100\u001a\u00020\u000fHÆ\u0003J\t\u00101\u001a\u00020\u0011HÆ\u0003J\u0096\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001¢\u0006\u0002\u00103J\u0013\u00104\u001a\u00020\u000f2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u000209HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001c\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001d\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001e\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006:"}, d2 = {"Lcom/zcplay/ext/performance/Reading;", "", "t", "", "speed", "lonG", "latG", "throttle", "brake", "altitude", "temp", "battery", "fix", "Lcom/zcplay/ext/performance/Fix;", "reversing", "", "gear", "Lcom/zcplay/ext/performance/GearState;", "<init>", "(DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/zcplay/ext/performance/Fix;ZLcom/zcplay/ext/performance/GearState;)V", "getT", "()D", "getSpeed", "getLonG", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLatG", "getThrottle", "getBrake", "getAltitude", "getTemp", "getBattery", "getFix", "()Lcom/zcplay/ext/performance/Fix;", "getReversing", "()Z", "getGear", "()Lcom/zcplay/ext/performance/GearState;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(DDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/zcplay/ext/performance/Fix;ZLcom/zcplay/ext/performance/GearState;)Lcom/zcplay/ext/performance/Reading;", "equals", "other", "hashCode", "", "toString", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final /* data */ class Reading {
    private final Double altitude;
    private final Double battery;
    private final Double brake;
    private final Fix fix;
    private final GearState gear;
    private final Double latG;
    private final Double lonG;
    private final boolean reversing;
    private final double speed;
    private final double t;
    private final Double temp;
    private final Double throttle;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getT() {
        return this.t;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Fix getFix() {
        return this.fix;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getReversing() {
        return this.reversing;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final GearState getGear() {
        return this.gear;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getLonG() {
        return this.lonG;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getLatG() {
        return this.latG;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getThrottle() {
        return this.throttle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getBrake() {
        return this.brake;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getAltitude() {
        return this.altitude;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getTemp() {
        return this.temp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Double getBattery() {
        return this.battery;
    }

    public final Reading copy(double t, double speed, Double lonG, Double latG, Double throttle, Double brake, Double altitude, Double temp, Double battery, Fix fix, boolean reversing, GearState gear) {
        Intrinsics.checkNotNullParameter(gear, "gear");
        return new Reading(t, speed, lonG, latG, throttle, brake, altitude, temp, battery, fix, reversing, gear);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Reading)) {
            return false;
        }
        Reading reading = (Reading) other;
        return Double.compare(this.t, reading.t) == 0 && Double.compare(this.speed, reading.speed) == 0 && Intrinsics.areEqual(this.lonG, reading.lonG) && Intrinsics.areEqual(this.latG, reading.latG) && Intrinsics.areEqual(this.throttle, reading.throttle) && Intrinsics.areEqual(this.brake, reading.brake) && Intrinsics.areEqual(this.altitude, reading.altitude) && Intrinsics.areEqual(this.temp, reading.temp) && Intrinsics.areEqual(this.battery, reading.battery) && Intrinsics.areEqual(this.fix, reading.fix) && this.reversing == reading.reversing && this.gear == reading.gear;
    }

    public int hashCode() {
        int iHashCode = ((Double.hashCode(this.t) * 31) + Double.hashCode(this.speed)) * 31;
        Double d = this.lonG;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.latG;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.throttle;
        int iHashCode4 = (iHashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.brake;
        int iHashCode5 = (iHashCode4 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Double d5 = this.altitude;
        int iHashCode6 = (iHashCode5 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.temp;
        int iHashCode7 = (iHashCode6 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.battery;
        int iHashCode8 = (iHashCode7 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Fix fix = this.fix;
        return ((((iHashCode8 + (fix != null ? fix.hashCode() : 0)) * 31) + Boolean.hashCode(this.reversing)) * 31) + this.gear.hashCode();
    }

    public String toString() {
        return "Reading(t=" + this.t + ", speed=" + this.speed + ", lonG=" + this.lonG + ", latG=" + this.latG + ", throttle=" + this.throttle + ", brake=" + this.brake + ", altitude=" + this.altitude + ", temp=" + this.temp + ", battery=" + this.battery + ", fix=" + this.fix + ", reversing=" + this.reversing + ", gear=" + this.gear + ")";
    }

    public Reading(double d, double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Fix fix, boolean z, GearState gearState) {
        Intrinsics.checkNotNullParameter(gearState, "gear");
        this.t = d;
        this.speed = d2;
        this.lonG = d3;
        this.latG = d4;
        this.throttle = d5;
        this.brake = d6;
        this.altitude = d7;
        this.temp = d8;
        this.battery = d9;
        this.fix = fix;
        this.reversing = z;
        this.gear = gearState;
    }

    public final double getT() {
        return this.t;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final Double fpFetchLonG() {
        return this.lonG;
    }

    public final Double fpFetchLatG() {
        return this.latG;
    }

    public final Double getThrottle() {
        return this.throttle;
    }

    public final Double fpFetchBrake() {
        return this.brake;
    }

    public final Double getAltitude() {
        return this.altitude;
    }

    public final Double fpFetchThermal() {
        return this.temp;
    }

    public final Double fpFetchSoc() {
        return this.battery;
    }

    public final Fix fpFetchFix() {
        return this.fix;
    }

    public final boolean fpFetchReversing() {
        return this.reversing;
    }

    public /* synthetic */ Reading(double d, double d2, Double d3, Double d4, Double d5, Double d6, Double d7, Double d8, Double d9, Fix fix, boolean z, GearState gearState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, (i & 4) != 0 ? null : d3, (i & 8) != 0 ? null : d4, (i & 16) != 0 ? null : d5, (i & 32) != 0 ? null : d6, (i & 64) != 0 ? null : d7, (i & 128) != 0 ? null : d8, (i & 256) != 0 ? null : d9, (i & 512) != 0 ? null : fix, (i & 1024) != 0 ? false : z, (i & 2048) != 0 ? GearState.UNKNOWN : gearState);
    }

    public final GearState getGear() {
        return this.gear;
    }
}
