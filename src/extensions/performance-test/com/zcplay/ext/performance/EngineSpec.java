package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SoundDrivetrain.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/performance/EngineSpec;", "", "ratios", "", "finalDrive", "", "tyreHeightMm", "reverse", "idle", "limit", "<init>", "(Ljava/lang/String;I[DDDDDD)V", "getRatios", "()[D", "getFinalDrive", "()D", "getReverse", "getIdle", "getLimit", "FLAT_SIX", "TWIN_TURBO_V8", "rpmScale", "coupled", "speed", "gear", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public enum EngineSpec {
    FLAT_SIX(new double[]{3.75d, 2.38d, 1.72d, 1.34d, 1.11d, 0.96d, 0.84d}, 4.27d, 100.5d, 3.42d, 940.0d, 9000.0d),
    TWIN_TURBO_V8(new double[]{5.97d, 3.22d, 2.08d, 1.42d, 1.05d, 0.84d, 0.68d, 0.53d}, 3.36d, 97.5d, 5.32d, 700.0d, 6800.0d);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final double finalDrive;
    private final double idle;
    private final double limit;
    private final double[] ratios;
    private final double reverse;
    private final double rpmScale;

    public static EnumEntries<EngineSpec> getEntries() {
        return $ENTRIES;
    }

    EngineSpec(double[] dArr, double d, double d2, double d3, double d4, double d5) {
        this.ratios = dArr;
        this.finalDrive = d;
        this.reverse = d3;
        this.idle = d4;
        this.limit = d5;
        this.rpmScale = (d * 60.0d) / ((((d2 * 2.0d) + 533.4d) * 3.141592653589793d) / 1000.0d);
    }

    public final double getFinalDrive() {
        return this.finalDrive;
    }

    public final double[] getRatios() {
        return this.ratios;
    }

    public final double getReverse() {
        return this.reverse;
    }

    public final double getIdle() {
        return this.idle;
    }

    public final double getLimit() {
        return this.limit;
    }

    public final double coupled(double speed, int gear) {
        return speed * this.rpmScale * (gear < 0 ? this.reverse : this.ratios[gear - 1]);
    }
}
