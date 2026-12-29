package com.shilapi.xcertplay.transport;

/** 编译期桩：对应宿主核心 0.5.3 的 VehicleSpeedSample。 */
public final class VehicleSpeedSample {
    private final long elapsedMillis;
    private final double metersPerSecond;

    public VehicleSpeedSample(long elapsedMillis, double metersPerSecond) {
        this.elapsedMillis = elapsedMillis;
        this.metersPerSecond = metersPerSecond;
    }

    public final long getElapsedMillis() {
        return elapsedMillis;
    }

    public final double getMetersPerSecond() {
        return metersPerSecond;
    }
}
