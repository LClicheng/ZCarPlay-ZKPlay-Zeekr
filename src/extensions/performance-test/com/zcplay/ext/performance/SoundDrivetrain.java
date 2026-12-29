package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SoundDrivetrain.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u0005J\b\u00108\u001a\u00020\tH\u0002J \u00109\u001a\u0002062\u0006\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\tH\u0002J0\u0010>\u001a\u0002062\u0006\u0010?\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010;\u001a\u00020<2\u0006\u0010@\u001a\u00020+2\u0006\u0010A\u001a\u00020+H\u0002J@\u0010B\u001a\u0002062\u0006\u0010?\u001a\u00020\t2\u0006\u0010C\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020%2\u0006\u0010;\u001a\u00020<2\b\b\u0002\u0010A\u001a\u00020+R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u001e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u001e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\fR\u001e\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\fR\u001e\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\fR\u001e\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010\fR\u001e\u0010!\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\fR\u000e\u0010#\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/zcplay/ext/performance/SoundDrivetrain;", "", "<init>", "()V", "value", "Lcom/zcplay/ext/performance/EngineSpec;", "spec", "getSpec", "()Lcom/zcplay/ext/performance/EngineSpec;", "", "rpm", "getRpm", "()D", "", "gear", "getGear", "()I", "combustion", "getCombustion", "blip", "getBlip", "Lcom/zcplay/ext/performance/ExhaustEvent;", "event", "getEvent", "()Lcom/zcplay/ext/performance/ExhaustEvent;", "eventLevel", "getEventLevel", "heat", "getHeat", "tip", "getTip", "release", "getRelease", "boost", "getBoost", "lastPedal", "previousGear", "Lcom/zcplay/ext/performance/GearState;", "hold", "shiftLength", "shiftElapsed", "shiftRpm", "shiftingUp", "", "shiftImpact", "nextCrackle", "cracklesLeft", "loaded", "seed", "initialized", "pedalPeak", "liftHold", "previousMeasured", "reset", "", "engine", "random", "shift", "to", "mode", "Lcom/zcplay/ext/performance/DriveMode;", "pedal", "exhaust", "dt", "driving", "valid", "step", "speed", "brake", "selector", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class SoundDrivetrain {
    private double blip;
    private double boost;
    private double combustion;
    private int cracklesLeft;
    private ExhaustEvent event;
    private double eventLevel;
    private int gear;
    private double heat;
    private double hold;
    private boolean initialized;
    private double lastPedal;
    private double liftHold;
    private double loaded;
    private double nextCrackle;
    private double pedalPeak;
    private GearState previousGear;
    private boolean previousMeasured;
    private double release;
    private double rpm;
    private int seed;
    private double shiftElapsed;
    private boolean shiftImpact;
    private double shiftLength;
    private double shiftRpm;
    private boolean shiftingUp;
    private EngineSpec spec;
    private double tip;

    public SoundDrivetrain() {
        EngineSpec engineSpec = EngineSpec.FLAT_SIX;
        this.spec = engineSpec;
        this.rpm = engineSpec.getIdle();
        this.gear = 1;
        this.combustion = 1.0d;
        this.event = ExhaustEvent.NONE;
        this.previousGear = GearState.UNKNOWN;
        this.shiftLength = 0.1d;
        this.shiftElapsed = 1.0d;
        this.shiftRpm = this.rpm;
        this.seed = 89321;
    }

    public final EngineSpec getSpec() {
        return this.spec;
    }

    /* JADX INFO: renamed from: fpFetchRpm, reason: from getter */
    public final double getRpm() {
        return this.rpm;
    }

    public final int getGear() {
        return this.gear;
    }

    /* JADX INFO: renamed from: fpFetchCombustion, reason: from getter */
    public final double getCombustion() {
        return this.combustion;
    }

    /* JADX INFO: renamed from: fpFetchBlip, reason: from getter */
    public final double getBlip() {
        return this.blip;
    }

    public final ExhaustEvent getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: fpFetchEvtTier, reason: from getter */
    public final double getEventLevel() {
        return this.eventLevel;
    }

    /* JADX INFO: renamed from: fpFetchHeat, reason: from getter */
    public final double getHeat() {
        return this.heat;
    }

    /* JADX INFO: renamed from: fpFetchTip, reason: from getter */
    public final double getTip() {
        return this.tip;
    }

    public final double getRelease() {
        return this.release;
    }

    /* JADX INFO: renamed from: fpFetchBoost, reason: from getter */
    public final double getBoost() {
        return this.boost;
    }

    public final void reset(EngineSpec engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.spec = engine;
        this.gear = 1;
        double idle = engine.getIdle();
        this.rpm = idle;
        this.shiftRpm = idle;
        this.shiftElapsed = 1.0d;
        this.hold = 0.0d;
        this.previousGear = GearState.UNKNOWN;
        this.lastPedal = 0.0d;
        this.pedalPeak = 0.0d;
        this.liftHold = 0.0d;
        this.previousMeasured = false;
        this.initialized = false;
        this.combustion = 1.0d;
        this.blip = 0.0d;
        this.boost = 0.0d;
        this.release = 0.0d;
        this.tip = 0.0d;
        this.heat = 0.0d;
        this.loaded = 0.0d;
        this.event = ExhaustEvent.NONE;
        this.eventLevel = 0.0d;
        this.cracklesLeft = 0;
        this.nextCrackle = 0.0d;
        this.shiftImpact = false;
    }

    private final double random() {
        int i = (this.seed * 1664525) + 1013904223;
        this.seed = i;
        return ((double) (i >>> 8)) / 1.6777216E7d;
    }

    private final void shift(int to, DriveMode mode, double pedal) {
        this.shiftingUp = to > this.gear;
        double shiftTime = mode.getShiftTime();
        boolean z = this.shiftingUp;
        this.shiftLength = shiftTime * (z ? 1.0d : 1.45d) * (1.06d - (0.15d * pedal));
        this.shiftElapsed = 0.0d;
        double d = this.rpm;
        this.shiftRpm = d;
        this.shiftImpact = z && pedal > 0.57d && d > this.spec.getLimit() * 0.57d && this.loaded > 0.08d;
        this.hold = this.shiftLength + (this.shiftingUp ? 0.17d : 0.32d + mode.getHold());
        this.gear = to;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x016b  */
    private final void exhaust(double dt, double pedal, DriveMode mode, boolean driving, boolean valid) {
        double d;
        int i;
        double dCoerceIn = RangesKt.coerceIn(this.rpm / this.spec.getLimit(), 0.0d, 1.0d);
        double d2 = ((0.7d * dCoerceIn) + 0.3d) * pedal;
        double d3 = this.heat;
        this.heat = d3 + ((d2 - d3) * Math.min(1.0d, (d2 > d3 ? 2.6d : 0.65d) * dt));
        if (pedal > 0.34d && dCoerceIn > 0.34d) {
            this.loaded = Math.min(1.2d, this.loaded + dt);
        }
        if (pedal > 0.14d || !valid || !driving) {
            this.cracklesLeft = 0;
        }
        double d4 = this.nextCrackle - dt;
        this.nextCrackle = d4;
        if (valid && driving && pedal < 0.11d) {
            d = d4;
            if (this.lastPedal >= 0.11d && this.pedalPeak - pedal > 0.32d && dCoerceIn > 0.4d) {
                double d5 = this.heat;
                if (d5 > 0.17d && this.loaded >= 0.1d) {
                    double dMin = Math.min(1.0d, (d5 * 0.95d) + (dCoerceIn * 0.34d));
                    this.event = ExhaustEvent.LIFT;
                    this.eventLevel = dMin * ((mode.getCrackle() * 0.74d) + 0.12d);
                    if (mode == DriveMode.NORMAL || this.heat < 0.26d) {
                        i = 0;
                    } else {
                        i = (mode == DriveMode.SPORT || this.heat < 0.43d) ? 1 : 2;
                    }
                    this.cracklesLeft = i;
                    this.nextCrackle = (random() * 0.086d) + 0.065d;
                    this.loaded = 0.0d;
                    this.pedalPeak = 0.0d;
                }
            }
            if (pedal < 0.34d) {
                this.loaded = Math.max(0.0d, this.loaded - (1.9d * dt));
            }
            this.pedalPeak = Math.max(pedal, this.pedalPeak - (1.55d * dt));
        }
        d = d4;
        if (this.cracklesLeft > 0 && d <= 0.0d) {
            if (dCoerceIn > 0.32d && this.heat > 0.12d) {
                this.event = ExhaustEvent.CRACKLE;
                this.eventLevel = ((random() * 0.26d) + 0.09d) * mode.getCrackle() * Math.min(1.0d, this.heat * 2.0d);
            }
            this.cracklesLeft--;
            this.nextCrackle = (random() * 0.127d) + 0.09d;
        }
        if (pedal < 0.34d) {
            this.loaded = Math.max(0.0d, this.loaded - (1.9d * dt));
        }
        this.pedalPeak = Math.max(pedal, this.pedalPeak - (1.55d * dt));
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:118:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:139:0x031d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0321  */
    /* JADX WARN: Code duplicated, block: B:155:0x036b  */
    /* JADX WARN: Code duplicated, block: B:209:? A[SYNTHETIC] */
    public final void step(double dt, double speed, double pedal, double brake, GearState selector, DriveMode mode, boolean valid) {
        double d;
        double d2;
        double dCoerceIn;
        double dMax;
        double d3;
        double d4;
        double d5;
        double limit;
        double d6;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.event = ExhaustEvent.NONE;
        this.eventLevel = 0.0d;
        boolean z = selector == GearState.DRIVE || selector == GearState.UNKNOWN;
        boolean z2 = selector == GearState.PARK || selector == GearState.NEUTRAL;
        double d7 = (this.initialized && valid && this.previousMeasured) ? pedal - this.lastPedal : 0.0d;
        boolean z3 = d7 > 0.2d && pedal > 0.6d;
        double d8 = -dt;
        this.tip = Math.max(this.tip * Math.exp(((double) 24) * d8), RangesKt.coerceAtLeast(d7, 0.0d));
        this.release = Math.max(this.release * Math.exp(((double) 10) * d8), (-d7) * this.boost);
        if (this.spec == EngineSpec.TWIN_TURBO_V8) {
            double dCoerceIn2 = RangesKt.coerceIn((1.22d * pedal) - 0.19d, 0.0d, 1.0d) * RangesKt.coerceIn((this.rpm - ((double) 1100)) / ((double) 1950), 0.0d, 1.0d);
            double d9 = this.boost;
            this.boost = d9 + ((dCoerceIn2 - d9) * Math.min(1.0d, (dCoerceIn2 > d9 ? 6.5d : 14.0d) * dt));
        }
        if (!this.initialized || selector == this.previousGear || (selector == GearState.DRIVE && this.previousGear == GearState.UNKNOWN)) {
            d = 0.0d;
        } else {
            this.initialized = false;
            this.shiftElapsed = 1.0d;
            d = 0.0d;
            this.hold = 0.0d;
            this.loaded = 0.0d;
            this.cracklesLeft = 0;
            this.liftHold = 0.0d;
            this.pedalPeak = 0.0d;
        }
        this.previousGear = selector;
        this.liftHold = Math.max(d, this.liftHold - dt);
        if (this.initialized && z && pedal < 0.25d && (this.pedalPeak - pedal > 0.32d || d7 < -0.34d)) {
            this.liftHold = (mode.getHold() * 1.85d) + 0.4d;
        }
        if (z && brake > 0.12d) {
            this.liftHold = Math.max(this.liftHold, (mode.getHold() * 0.62d) + 0.23d);
        }
        if (pedal > 0.33d) {
            this.liftHold = 0.0d;
        }
        exhaust(dt, pedal, mode, z && speed > 1.5d, valid && this.previousMeasured && this.initialized);
        this.previousMeasured = valid;
        this.lastPedal = pedal;
        this.hold = Math.max(0.0d, this.hold - dt);
        boolean z4 = this.spec == EngineSpec.TWIN_TURBO_V8;
        double lightShift = mode.getLightShift() * (z4 ? 0.8d : 1.0d);
        double limit2 = lightShift + (((this.spec.getLimit() * 0.975d) - lightShift) * Math.pow(pedal, mode == DriveMode.NORMAL ? 1.65d : 1.26d));
        boolean z5 = z4;
        double dMin = Math.min(0.65d * limit2, this.spec.getIdle() + ((double) 195) + (((double) 1060) * mode.getHold()) + (((double) 1750) * pedal));
        double limit3 = this.spec.getLimit() * 0.952d;
        if (!this.initialized) {
            this.gear = 1;
            if (z) {
                while (this.gear < this.spec.getRatios().length && this.spec.coupled(speed, this.gear) > limit2 && this.spec.coupled(speed, this.gear + 1) > dMin) {
                    this.gear++;
                }
                this.rpm = RangesKt.coerceIn(this.spec.coupled(speed, this.gear), this.spec.getIdle(), this.spec.getLimit());
            }
            this.initialized = true;
        }
        if (z) {
            double d10 = 0.3d;
            if (speed < 0.3d) {
                this.gear = 1;
                this.shiftElapsed = 1.0d;
                this.hold = 0.0d;
                this.shiftImpact = false;
            } else if (this.shiftElapsed >= this.shiftLength) {
                double dCoupled = this.spec.coupled(speed, this.gear);
                if (brake > 0.16d) {
                    d4 = dCoupled;
                    limit = this.spec.getLimit();
                    d6 = brake * 0.3d;
                } else {
                    d4 = dCoupled;
                    if (pedal > 0.67d) {
                        limit = this.spec.getLimit();
                        d10 = 0.39d;
                        d6 = 0.25d * pedal;
                    } else {
                        d5 = 0.0d;
                    }
                    double dMax2 = Math.max(dMin, d5);
                    if (brake > 0.16d) {
                        limit3 = Math.min(limit3, limit2 * 0.94d);
                    }
                    if (!z3 || pedal > 0.85d) {
                        i = 3;
                    } else {
                        i = 1;
                    }
                    i2 = this.gear;
                    if (this.hold > 0.0d || z3) {
                        while (i2 > 1 && this.gear - i2 < i && this.spec.coupled(speed, i2) < dMax2 && this.spec.coupled(speed, i2 - 1) <= limit3) {
                            i2--;
                        }
                    }
                    i3 = this.gear;
                    if (i2 != i3) {
                        shift(i2, mode, pedal);
                    } else if (i3 < this.spec.getRatios().length && brake < 0.07d && (((this.hold <= 0.0d && this.liftHold <= 0.0d) || d4 >= this.spec.getLimit()) && d4 >= limit2 && this.spec.coupled(speed, this.gear + 1) > 1.06d * dMin)) {
                        shift(this.gear + 1, mode, pedal);
                    }
                }
                d5 = limit * (d6 + d10);
                double dMax3 = Math.max(dMin, d5);
                if (brake > 0.16d) {
                    limit3 = Math.min(limit3, limit2 * 0.94d);
                }
                if (z3) {
                    i = 3;
                } else {
                    i = 3;
                }
                i2 = this.gear;
                if (this.hold > 0.0d) {
                    while (i2 > 1) {
                        i2--;
                    }
                } else {
                    while (i2 > 1) {
                        i2--;
                    }
                }
                i3 = this.gear;
                if (i2 != i3) {
                    shift(i2, mode, pedal);
                } else if (i3 < this.spec.getRatios().length) {
                    shift(this.gear + 1, mode, pedal);
                }
            }
        } else {
            this.gear = 1;
            this.shiftElapsed = 1.0d;
            this.hold = 0.0d;
            this.shiftImpact = false;
        }
        double dCoupled2 = this.spec.coupled(speed, selector == GearState.REVERSE ? -1 : this.gear);
        if (this.gear != 1 || z2) {
            d2 = 10.0d;
            dCoerceIn = 0.0d;
        } else {
            double idle = this.spec.getIdle();
            double d11 = z5 ? 2020.0d : 2820.0d;
            d2 = 10.0d;
            dCoerceIn = (idle + (d11 * pedal * (((double) 1) - brake))) * RangesKt.coerceIn(1.0d - (speed / 10.0d), 0.0d, 1.0d);
        }
        if (z2) {
            dMax = this.spec.getIdle() + (((this.spec.getLimit() * 0.83d) - this.spec.getIdle()) * pedal);
        } else {
            dMax = Math.max(dCoerceIn, dCoupled2);
        }
        double dCoerceIn3 = RangesKt.coerceIn(dMax, this.spec.getIdle(), this.spec.getLimit());
        this.blip = 0.0d;
        this.combustion = 1.0d;
        double d12 = this.shiftElapsed;
        double d13 = this.shiftLength;
        if (d12 < d13) {
            double dMin2 = Math.min(d13, d12 + dt);
            this.shiftElapsed = dMin2;
            double d14 = dMin2 / this.shiftLength;
            double d15 = d14 * d14 * (((double) 3) - (((double) 2) * d14));
            double d16 = ((double) 4) * d14 * (((double) 1) - d14);
            if (this.shiftingUp) {
                this.combustion = 1.0d - (d16 * ((0.45d * pedal) + 0.28d));
                if (this.shiftImpact && d14 >= 0.36d && valid && pedal > 0.48d && this.event == ExhaustEvent.NONE) {
                    this.event = ExhaustEvent.SHIFT;
                    this.eventLevel = ((mode.getCrackle() * 0.52d) + 0.15d) * pedal;
                    this.shiftImpact = false;
                }
            } else {
                this.blip = d16 * RangesKt.coerceIn((dCoerceIn3 - this.shiftRpm) / 2200.0d, 0.18d, 0.96d);
            }
            double d17 = this.shiftRpm;
            this.rpm = RangesKt.coerceIn(d17 + ((dCoerceIn3 - d17) * d15) + (this.blip * ((double) 165)), this.spec.getIdle(), this.spec.getLimit());
            return;
        }
        if (z2) {
            d3 = dCoerceIn3 > this.rpm ? d2 : 4.4d;
        } else {
            d3 = (this.gear != 1 || speed >= 4.0d) ? 31.0d : 13.0d;
        }
        double d18 = this.rpm;
        this.rpm = d18 + ((dCoerceIn3 - d18) * (((double) 1) - Math.exp(d8 * d3)));
    }
}
