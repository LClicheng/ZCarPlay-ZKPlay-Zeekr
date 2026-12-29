package com.zcplay.plugin.sdk;

/** 编译期桩：对应宿主 0.5.3 的 PluginRegistry。 */
public final class PluginRegistry {
    public static final PluginRegistry INSTANCE = new PluginRegistry();

    private PluginRegistry() {
    }

    public final void registerVehicleHook(VehicleBusHook hook) {
    }

    public final void registerSettingsContributor(PluginSettingsContributor contributor) {
    }

    public final VehicleTelemetryController vehicleTelemetry() {
        return null;
    }

    public final boolean isExtensionLoaded(String extensionId) {
        return false;
    }
}
