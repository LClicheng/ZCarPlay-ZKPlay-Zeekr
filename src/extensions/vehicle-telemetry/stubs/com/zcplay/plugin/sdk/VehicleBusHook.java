package com.zcplay.plugin.sdk;

/** 编译期桩：对应宿主 0.5.3 的 VehicleBusHook。 */
public interface VehicleBusHook {
    String getExtensionId();

    default boolean onWheelKeyEvent(int keyCode, boolean isLongPress) {
        return false;
    }

    default VehicleTelemetryController vehicleTelemetryController() {
        return null;
    }
}
