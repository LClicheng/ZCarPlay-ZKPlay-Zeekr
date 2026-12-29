package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EngineSoundPlayer.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003J\u000e\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010$\u001a\u00020\u000bHÆ\u0003JZ\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006-"}, d2 = {"Lcom/zcplay/ext/performance/DriveSnapshot;", "", "arrival", "", "pedalTime", "speed", "", "throttle", "brake", "g", "gear", "Lcom/zcplay/ext/performance/GearState;", "<init>", "(JJDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/zcplay/ext/performance/GearState;)V", "getArrival", "()J", "getPedalTime", "getSpeed", "()D", "getThrottle", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getBrake", "getG", "getGear", "()Lcom/zcplay/ext/performance/GearState;", "fresh", "", "now", "pedalFresh", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JJDLjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lcom/zcplay/ext/performance/GearState;)Lcom/zcplay/ext/performance/DriveSnapshot;", "equals", "other", "hashCode", "", "toString", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final /* data */ class DriveSnapshot {
    private final long arrival;
    private final Double brake;
    private final Double g;
    private final GearState gear;
    private final long pedalTime;
    private final double speed;
    private final Double throttle;

    public static /* synthetic */ DriveSnapshot copy$default(DriveSnapshot driveSnapshot, long j, long j2, double d, Double d2, Double d3, Double d4, GearState gearState, int i, Object obj) {
        if ((i & 1) != 0) {
            j = driveSnapshot.arrival;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = driveSnapshot.pedalTime;
        }
        return driveSnapshot.copy(j3, j2, (i & 4) != 0 ? driveSnapshot.speed : d, (i & 8) != 0 ? driveSnapshot.throttle : d2, (i & 16) != 0 ? driveSnapshot.brake : d3, (i & 32) != 0 ? driveSnapshot.g : d4, (i & 64) != 0 ? driveSnapshot.gear : gearState);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getArrival() {
        return this.arrival;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getPedalTime() {
        return this.pedalTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getSpeed() {
        return this.speed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getThrottle() {
        return this.throttle;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getBrake() {
        return this.brake;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getG() {
        return this.g;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final GearState getGear() {
        return this.gear;
    }

    public final DriveSnapshot copy(long arrival, long pedalTime, double speed, Double throttle, Double brake, Double g, GearState gear) {
        Intrinsics.checkNotNullParameter(gear, "gear");
        return new DriveSnapshot(arrival, pedalTime, speed, throttle, brake, g, gear);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DriveSnapshot)) {
            return false;
        }
        DriveSnapshot driveSnapshot = (DriveSnapshot) other;
        return this.arrival == driveSnapshot.arrival && this.pedalTime == driveSnapshot.pedalTime && Double.compare(this.speed, driveSnapshot.speed) == 0 && Intrinsics.areEqual(this.throttle, driveSnapshot.throttle) && Intrinsics.areEqual(this.brake, driveSnapshot.brake) && Intrinsics.areEqual(this.g, driveSnapshot.g) && this.gear == driveSnapshot.gear;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.arrival) * 31) + Long.hashCode(this.pedalTime)) * 31) + Double.hashCode(this.speed)) * 31;
        Double d = this.throttle;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.brake;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.g;
        return ((iHashCode3 + (d3 != null ? d3.hashCode() : 0)) * 31) + this.gear.hashCode();
    }

    public String toString() {
        return "DriveSnapshot(arrival=" + this.arrival + ", pedalTime=" + this.pedalTime + ", speed=" + this.speed + ", throttle=" + this.throttle + ", brake=" + this.brake + ", g=" + this.g + ", gear=" + this.gear + ")";
    }

    public DriveSnapshot(long j, long j2, double d, Double d2, Double d3, Double d4, GearState gearState) {
        Intrinsics.checkNotNullParameter(gearState, "gear");
        this.arrival = j;
        this.pedalTime = j2;
        this.speed = d;
        this.throttle = d2;
        this.brake = d3;
        this.g = d4;
        this.gear = gearState;
    }

    public final long fpFetchArrival() {
        return this.arrival;
    }

    public final long fpFetchPedalClk() {
        return this.pedalTime;
    }

    public final double getSpeed() {
        return this.speed;
    }

    public final Double getThrottle() {
        return this.throttle;
    }

    public final Double fpFetchBrake() {
        return this.brake;
    }

    public final Double getG() {
        return this.g;
    }

    public final GearState getGear() {
        return this.gear;
    }

    public final boolean fresh(long now) {
        long j = now - this.arrival;
        return 0 <= j && j < 801;
    }

    public final boolean fpOpPedalFresh(long j) {
        long j2 = j - this.pedalTime;
        return 0 <= j2 && j2 < 351;
    }
}
