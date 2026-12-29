package com.zcplay.ext.performance;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003J[\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018¨\u0006("}, d2 = {"Lcom/zcplay/ext/performance/CompletedLap;", "", "lapNumber", "", "timeSec", "", "distanceM", "maxSpeedMps", "point", "Lcom/zcplay/ext/performance/Point;", "splits", "", "samples", "<init>", "(IDDDLcom/zcplay/ext/performance/Point;Ljava/util/List;Ljava/util/List;)V", "getLapNumber", "()I", "getTimeSec", "()D", "getDistanceM", "getMaxSpeedMps", "getPoint", "()Lcom/zcplay/ext/performance/Point;", "getSplits", "()Ljava/util/List;", "getSamples", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final /* data */ class CompletedLap {
    private final double distanceM;
    private final int lapNumber;
    private final double maxSpeedMps;
    private final Point point;
    private final List<Point> samples;
    private final List<Point> splits;
    private final double timeSec;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CompletedLap copy$default(CompletedLap completedLap, int i, double d, double d2, double d3, Point point, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = completedLap.lapNumber;
        }
        if ((i2 & 2) != 0) {
            d = completedLap.timeSec;
        }
        if ((i2 & 4) != 0) {
            d2 = completedLap.distanceM;
        }
        if ((i2 & 8) != 0) {
            d3 = completedLap.maxSpeedMps;
        }
        if ((i2 & 16) != 0) {
            point = completedLap.point;
        }
        if ((i2 & 32) != 0) {
            list = completedLap.splits;
        }
        if ((i2 & 64) != 0) {
            list2 = completedLap.samples;
        }
        List list3 = list2;
        Point point2 = point;
        double d4 = d3;
        double d5 = d2;
        return completedLap.copy(i, d, d5, d4, point2, list, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLapNumber() {
        return this.lapNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getTimeSec() {
        return this.timeSec;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getDistanceM() {
        return this.distanceM;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getMaxSpeedMps() {
        return this.maxSpeedMps;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Point getPoint() {
        return this.point;
    }

    public final List<Point> component6() {
        return this.splits;
    }

    public final List<Point> component7() {
        return this.samples;
    }

    public final CompletedLap copy(int lapNumber, double timeSec, double distanceM, double maxSpeedMps, Point point, List<Point> splits, List<Point> samples) {
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(splits, "splits");
        Intrinsics.checkNotNullParameter(samples, "samples");
        return new CompletedLap(lapNumber, timeSec, distanceM, maxSpeedMps, point, splits, samples);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompletedLap)) {
            return false;
        }
        CompletedLap completedLap = (CompletedLap) other;
        return this.lapNumber == completedLap.lapNumber && Double.compare(this.timeSec, completedLap.timeSec) == 0 && Double.compare(this.distanceM, completedLap.distanceM) == 0 && Double.compare(this.maxSpeedMps, completedLap.maxSpeedMps) == 0 && Intrinsics.areEqual(this.point, completedLap.point) && Intrinsics.areEqual(this.splits, completedLap.splits) && Intrinsics.areEqual(this.samples, completedLap.samples);
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.lapNumber) * 31) + Double.hashCode(this.timeSec)) * 31) + Double.hashCode(this.distanceM)) * 31) + Double.hashCode(this.maxSpeedMps)) * 31) + this.point.hashCode()) * 31) + this.splits.hashCode()) * 31) + this.samples.hashCode();
    }

    public String toString() {
        return "CompletedLap(lapNumber=" + this.lapNumber + ", timeSec=" + this.timeSec + ", distanceM=" + this.distanceM + ", maxSpeedMps=" + this.maxSpeedMps + ", point=" + this.point + ", splits=" + this.splits + ", samples=" + this.samples + ")";
    }

    public CompletedLap(int i, double d, double d2, double d3, Point point, List<Point> list, List<Point> list2) {
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(list, "splits");
        Intrinsics.checkNotNullParameter(list2, "samples");
        this.lapNumber = i;
        this.timeSec = d;
        this.distanceM = d2;
        this.maxSpeedMps = d3;
        this.point = point;
        this.splits = list;
        this.samples = list2;
    }

    public final int fpFetchLapNumber() {
        return this.lapNumber;
    }

    public final double fpFetchClkSec() {
        return this.timeSec;
    }

    public final double fpFetchDistanceM() {
        return this.distanceM;
    }

    public final double fpFetchMaxVelMps() {
        return this.maxSpeedMps;
    }

    public final Point getPoint() {
        return this.point;
    }

    public final List<Point> fpFetchSplits() {
        return this.splits;
    }

    public final List<Point> getSamples() {
        return this.samples;
    }
}
