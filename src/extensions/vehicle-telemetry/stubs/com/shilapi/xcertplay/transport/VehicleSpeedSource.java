package com.shilapi.xcertplay.transport;

/** 编译期桩：对应宿主核心 0.5.3 的 VehicleSpeedSource。 */
public interface VehicleSpeedSource {
    VehicleSpeedReading drain();

    default Double latest() {
        return null;
    }

    default int pendingSampleCount() {
        return 0;
    }

    void start();

    default String status() {
        return null;
    }

    void stop();
}
