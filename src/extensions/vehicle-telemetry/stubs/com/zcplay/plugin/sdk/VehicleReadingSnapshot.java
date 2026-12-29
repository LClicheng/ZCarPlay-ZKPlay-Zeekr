package com.zcplay.plugin.sdk;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/** 编译期桩：对应宿主 0.5.3 的 VehicleReadingSnapshot。 */
public final class VehicleReadingSnapshot {
    private final Float batteryPercent;
    private final Float rangeKm;
    private final Float odometerKm;
    private final Float outsideCelsius;
    private final Float insideCelsius;
    private final List<Float> tirePressureKpa;
    private final long elapsedMillis;

    public VehicleReadingSnapshot() {
        this(null, null, null, null, null, Arrays.asList(null, null, null, null), 0L);
    }

    public VehicleReadingSnapshot(
            Float batteryPercent,
            Float rangeKm,
            Float odometerKm,
            Float outsideCelsius,
            Float insideCelsius,
            List<Float> tirePressureKpa,
            long elapsedMillis) {
        this.batteryPercent = batteryPercent;
        this.rangeKm = rangeKm;
        this.odometerKm = odometerKm;
        this.outsideCelsius = outsideCelsius;
        this.insideCelsius = insideCelsius;
        this.tirePressureKpa = tirePressureKpa;
        this.elapsedMillis = elapsedMillis;
    }

    public final Float getBatteryPercent() {
        return batteryPercent;
    }

    public final Float getRangeKm() {
        return rangeKm;
    }

    public final Float getOdometerKm() {
        return odometerKm;
    }

    public final Float getOutsideCelsius() {
        return outsideCelsius;
    }

    public final Float getInsideCelsius() {
        return insideCelsius;
    }

    public final List<Float> getTirePressureKpa() {
        return tirePressureKpa;
    }

    public final long getElapsedMillis() {
        return elapsedMillis;
    }

    public final boolean getHasAnything() {
        if (batteryPercent != null || rangeKm != null || odometerKm != null
                || outsideCelsius != null || insideCelsius != null) {
            return true;
        }
        if (tirePressureKpa != null) {
            for (Float p : tirePressureKpa) {
                if (p != null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof VehicleReadingSnapshot)) return false;
        VehicleReadingSnapshot that = (VehicleReadingSnapshot) o;
        return elapsedMillis == that.elapsedMillis
                && Objects.equals(batteryPercent, that.batteryPercent)
                && Objects.equals(rangeKm, that.rangeKm)
                && Objects.equals(odometerKm, that.odometerKm)
                && Objects.equals(outsideCelsius, that.outsideCelsius)
                && Objects.equals(insideCelsius, that.insideCelsius)
                && Objects.equals(tirePressureKpa, that.tirePressureKpa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(batteryPercent, rangeKm, odometerKm, outsideCelsius, insideCelsius, tirePressureKpa, elapsedMillis);
    }
}
