package com.shilapi.xcertplay;

import android.content.Context;
import com.shilapi.xcertplay.transport.VehicleSpeedReading;
import com.shilapi.xcertplay.transport.VehicleSpeedSource;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZeekrVehicleSignals.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0005J\n\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrWheelSpeed;", "Lcom/shilapi/xcertplay/transport/VehicleSpeedSource;", "<init>", "()V", "attachedContext", "Landroid/content/Context;", "delegate", "attach", "appContext", "resolveDelegate", "start", "", "stop", "drain", "Lcom/shilapi/xcertplay/transport/VehicleSpeedReading;", "status", "", "latest", "", "()Ljava/lang/Double;", "pendingSampleCount", "", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrWheelSpeed implements VehicleSpeedSource {
    public static final ZeekrWheelSpeed INSTANCE = new ZeekrWheelSpeed();
    private static volatile Context attachedContext;
    private static volatile VehicleSpeedSource delegate;

    private ZeekrWheelSpeed() {
    }

    public final ZeekrWheelSpeed attach(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        attachedContext = appContext.getApplicationContext();
        VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = PluginRegistry.INSTANCE.vehicleTelemetry();
        Object objCreateWheelSpeedSource = vehicleTelemetryControllerVehicleTelemetry != null ? vehicleTelemetryControllerVehicleTelemetry.createWheelSpeedSource(appContext) : null;
        delegate = objCreateWheelSpeedSource instanceof VehicleSpeedSource ? (VehicleSpeedSource) objCreateWheelSpeedSource : null;
        return this;
    }

    private final VehicleSpeedSource fpLocateDelegate() {
        VehicleSpeedSource vehicleSpeedSource = delegate;
        if (vehicleSpeedSource != null) {
            return vehicleSpeedSource;
        }
        Context context = attachedContext;
        if (context == null) {
            return null;
        }
        VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = PluginRegistry.INSTANCE.vehicleTelemetry();
        Object objCreateWheelSpeedSource = vehicleTelemetryControllerVehicleTelemetry != null ? vehicleTelemetryControllerVehicleTelemetry.createWheelSpeedSource(context) : null;
        VehicleSpeedSource vehicleSpeedSource2 = objCreateWheelSpeedSource instanceof VehicleSpeedSource ? (VehicleSpeedSource) objCreateWheelSpeedSource : null;
        if (vehicleSpeedSource2 == null) {
            return null;
        }
        delegate = vehicleSpeedSource2;
        return vehicleSpeedSource2;
    }

    public void start() {
        VehicleSpeedSource vehicleSpeedSourceFpLocateDelegate = fpLocateDelegate();
        if (vehicleSpeedSourceFpLocateDelegate != null) {
            vehicleSpeedSourceFpLocateDelegate.start();
        }
    }

    public void stop() {
        VehicleSpeedSource vehicleSpeedSource = delegate;
        if (vehicleSpeedSource != null) {
            vehicleSpeedSource.stop();
        }
    }

    public VehicleSpeedReading drain() {
        VehicleSpeedSource vehicleSpeedSourceFpLocateDelegate = fpLocateDelegate();
        if (vehicleSpeedSourceFpLocateDelegate != null) {
            return vehicleSpeedSourceFpLocateDelegate.drain();
        }
        return null;
    }

    public String status() {
        String strStatus;
        VehicleSpeedSource vehicleSpeedSourceFpLocateDelegate = fpLocateDelegate();
        return (vehicleSpeedSourceFpLocateDelegate == null || (strStatus = vehicleSpeedSourceFpLocateDelegate.status()) == null) ? "service=plugin_not_installed" : strStatus;
    }

    public Double latest() {
        VehicleSpeedSource vehicleSpeedSourceFpLocateDelegate = fpLocateDelegate();
        if (vehicleSpeedSourceFpLocateDelegate != null) {
            return vehicleSpeedSourceFpLocateDelegate.latest();
        }
        return null;
    }

    public int pendingSampleCount() {
        VehicleSpeedSource vehicleSpeedSourceFpLocateDelegate = fpLocateDelegate();
        if (vehicleSpeedSourceFpLocateDelegate != null) {
            return vehicleSpeedSourceFpLocateDelegate.pendingSampleCount();
        }
        return 0;
    }
}
