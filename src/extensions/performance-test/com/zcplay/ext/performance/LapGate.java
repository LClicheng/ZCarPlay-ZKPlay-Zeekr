package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0018\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0003J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0003J\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0003¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/zcplay/ext/performance/LapGate;", "", "halfWidthM", "", "<init>", "(D)V", "start", "Lcom/zcplay/ext/performance/Fix;", "last", "away", "", "before", "side", "lastCrossAt", "lastTime", "getLastTime", "()Ljava/lang/Double;", "hasStart", "getHasStart", "()Z", "currentStartLine", "Lcom/zcplay/ext/performance/GateLine;", "setManualStart", "f", "fallbackBearing", "resetAwayForNextLap", "", "crossTime", "pass", "v", "(Lcom/zcplay/ext/performance/Fix;D)Ljava/lang/Double;", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class LapGate {
    private boolean away;
    private double before;
    private final double halfWidthM;
    private Fix last;
    private double lastCrossAt;
    private double side;
    private Fix start;

    public LapGate() {
        this(0.0d, 1, null);
    }

    public LapGate(double d) {
        this.halfWidthM = d;
        this.lastCrossAt = -100.0d;
    }

    public /* synthetic */ LapGate(double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 25.0d : d);
    }

    public final Double fpFetchFinalClk() {
        Fix fix = this.last;
        if (fix != null) {
            return Double.valueOf(fix.getT());
        }
        return null;
    }

    public final boolean fpFetchHoldsLaunch() {
        return this.start != null;
    }

    public final GateLine fpActiveLaunchLine() {
        Double bearing;
        Fix fix = this.start;
        if (fix == null || (bearing = fix.getBearing()) == null) {
            return null;
        }
        return new GateLine(fix.fpFetchLat(), fix.fpFetchLon(), bearing.doubleValue(), this.halfWidthM);
    }

    public static /* synthetic */ double setManualStart$default(LapGate lapGate, Fix fix, double d, int i, Object obj) {
        if ((i & 2) != 0) {
            d = 0.0d;
        }
        return lapGate.fpAssignCustomLaunch(fix, d);
    }

    public final double fpAssignCustomLaunch(Fix fix, double d) {
        Intrinsics.checkNotNullParameter(fix, "f");
        Double bearing = fix.getBearing();
        if (bearing != null) {
            d = bearing.doubleValue();
        }
        Fix fixCopy$default = Fix.copy$default(fix, 0.0d, 0.0d, 0.0d, 0.0d, Double.valueOf(d), 15, null);
        this.start = fixCopy$default;
        this.last = fixCopy$default;
        this.away = false;
        this.before = 0.0d;
        this.side = 0.0d;
        this.lastCrossAt = fix.getT();
        return fix.getT();
    }

    public final void fpRewindAwayForUpcomingLap(double d) {
        this.away = false;
        this.lastCrossAt = d;
    }

    public final Double pass(Fix f, double v) {
        Intrinsics.checkNotNullParameter(f, "f");
        double error = f.getError();
        Double dValueOf = null;
        if (0.0d <= error && error <= 12.0d) {
            Fix fix = this.last;
            if ((fix != null ? fix.getT() : -1.0d) < f.getT()) {
                Fix fix2 = this.start;
                if (fix2 == null) {
                    if (f.getBearing() == null || v < 4.0d) {
                        return null;
                    }
                    this.start = f;
                    this.last = f;
                    this.lastCrossAt = f.getT();
                    return Double.valueOf(f.getT());
                }
                Double bearing = fix2.getBearing();
                Intrinsics.checkNotNull(bearing);
                double radians = Math.toRadians(bearing.doubleValue());
                double dFpFetchLon = (f.fpFetchLon() - fix2.fpFetchLon()) * 111320.0d * Math.cos(Math.toRadians(fix2.fpFetchLat()));
                double dFpFetchLat = (f.fpFetchLat() - fix2.fpFetchLat()) * 111320.0d;
                double dSin = (Math.sin(radians) * dFpFetchLon) + (Math.cos(radians) * dFpFetchLat);
                double dCos = (Math.cos(radians) * dFpFetchLon) - (Math.sin(radians) * dFpFetchLat);
                Fix fix3 = this.last;
                Intrinsics.checkNotNull(fix3);
                if (Math.hypot(dFpFetchLon, dFpFetchLat) > 50.0d) {
                    this.away = true;
                }
                if (this.away && this.before < 0.0d && dSin >= 0.0d && f.getT() - this.lastCrossAt >= 10.0d && f.getT() - fix3.getT() <= 3.5d && v > 2.0d && dSin - this.before <= ((f.getT() - fix3.getT()) * 110.0d) + 8.0d) {
                    double d = this.before;
                    double dCoerceIn = RangesKt.coerceIn((-d) / (dSin - d), 0.0d, 1.0d);
                    double d2 = this.side;
                    if (Math.abs(d2 + ((dCos - d2) * dCoerceIn)) <= this.halfWidthM) {
                        dValueOf = Double.valueOf(fix3.getT() + ((f.getT() - fix3.getT()) * dCoerceIn));
                    }
                }
                this.last = f;
                this.before = dSin;
                this.side = dCos;
            }
        }
        return dValueOf;
    }
}
