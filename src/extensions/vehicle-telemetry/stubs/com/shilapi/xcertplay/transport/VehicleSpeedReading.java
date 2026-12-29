package com.shilapi.xcertplay.transport;

import java.util.List;

/** 编译期桩：对应宿主核心 0.5.3 的 VehicleSpeedReading。 */
public final class VehicleSpeedReading {
    private final VehicleGear gear;
    private final List<VehicleSpeedSample> samples;

    public VehicleSpeedReading(VehicleGear gear, List<VehicleSpeedSample> samples) {
        this.gear = gear;
        this.samples = samples;
    }

    public final VehicleGear getGear() {
        return gear;
    }

    public final List<VehicleSpeedSample> getSamples() {
        return samples;
    }
}
