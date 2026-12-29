package com.zcplay.plugin.sdk;

import kotlin.Metadata;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\tH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/VehicleBusHook;", "", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "vehicleTelemetryController", "Lcom/zcplay/plugin/sdk/VehicleTelemetryController;", "onWheelKeyEvent", "", "keyCode", "", "isLongPress", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VehicleBusHook {
    String getExtensionId();

    default boolean onWheelKeyEvent(int keyCode, boolean isLongPress) {
        return false;
    }

    default VehicleTelemetryController vehicleTelemetryController() {
        return null;
    }

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static VehicleTelemetryController vehicleTelemetryController(VehicleBusHook vehicleBusHook) {
            return VehicleBusHook.super.vehicleTelemetryController();
        }

        @Deprecated
        public static boolean onWheelKeyEvent(VehicleBusHook vehicleBusHook, int i, boolean z) {
            return VehicleBusHook.super.onWheelKeyEvent(i, z);
        }
    }
}
