package com.shilapi.xcertplay;

import android.content.Context;
import android.os.SystemClock;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.VehicleReadingSnapshot;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZeekrVehicleSignals.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u001c\u0010\u000e\u001a\u00060\u000fj\u0002`\u00102\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u000bJ \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00140\u0016J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00140\u0016J\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/ZeekrVehicleSignals;", "", "<init>", "()V", "STALE_MS", "", "latest", "Lcom/shilapi/xcertplay/ZeekrVehicleReading;", "getLatest", "()Lcom/shilapi/xcertplay/ZeekrVehicleReading;", "present", "", "context", "Landroid/content/Context;", "acquire", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "speed", "observe", "Lkotlin/Function0;", "", "listener", "Lkotlin/Function1;", "observeSpeed", "", "fresh", "status", "", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrVehicleSignals {
    public static final ZeekrVehicleSignals INSTANCE = new ZeekrVehicleSignals();
    private static final long STALE_MS = 30000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void acquire$lambda$0() {
    }

    private ZeekrVehicleSignals() {
    }

    public final ZeekrVehicleReading getLatest() {
        VehicleReadingSnapshot latestReading;
        ZeekrVehicleReading zeekrVehicleReadingFpOpFromSdk;
        VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = PluginRegistry.INSTANCE.vehicleTelemetry();
        return (vehicleTelemetryControllerVehicleTelemetry == null || (latestReading = vehicleTelemetryControllerVehicleTelemetry.getLatestReading()) == null || (zeekrVehicleReadingFpOpFromSdk = ZeekrVehicleReading.INSTANCE.fpOpFromSdk(latestReading)) == null) ? new ZeekrVehicleReading(null, null, null, null, null, null, 0L, 127, null) : zeekrVehicleReadingFpOpFromSdk;
    }

    public final boolean present(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = PluginRegistry.INSTANCE.vehicleTelemetry();
        return vehicleTelemetryControllerVehicleTelemetry != null && vehicleTelemetryControllerVehicleTelemetry.isVehicleServicePresent(context);
    }

    public static /* synthetic */ AutoCloseable acquire$default(ZeekrVehicleSignals zeekrVehicleSignals, Context context, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return zeekrVehicleSignals.acquire(context, z);
    }

    public final AutoCloseable acquire(Context context, boolean speed) {
        AutoCloseable autoCloseableAcquire;
        Intrinsics.checkNotNullParameter(context, "context");
        VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = PluginRegistry.INSTANCE.vehicleTelemetry();
        return (vehicleTelemetryControllerVehicleTelemetry == null || (autoCloseableAcquire = vehicleTelemetryControllerVehicleTelemetry.acquire(context, speed)) == null) ? new AutoCloseable() { // from class: com.shilapi.xcertplay.ZeekrVehicleSignals$$ExternalSyntheticLambda3
            @Override // java.lang.AutoCloseable
            public final void close() {
                ZeekrVehicleSignals.acquire$lambda$0();
            }
        } : autoCloseableAcquire;
    }

    public final Function0<Unit> observe(final Function1<? super ZeekrVehicleReading, Unit> listener) {
        Function0<Unit> function0Observe;
        Intrinsics.checkNotNullParameter(listener, "listener");
        VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = PluginRegistry.INSTANCE.vehicleTelemetry();
        return (vehicleTelemetryControllerVehicleTelemetry == null || (function0Observe = vehicleTelemetryControllerVehicleTelemetry.observe(new Function1() { // from class: com.shilapi.xcertplay.ZeekrVehicleSignals$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ZeekrVehicleSignals.observe$lambda$1(listener, (VehicleReadingSnapshot) obj);
            }
        })) == null) ? new Function0() { // from class: com.shilapi.xcertplay.ZeekrVehicleSignals$$ExternalSyntheticLambda1
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0Observe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observe$lambda$1(Function1 function1, VehicleReadingSnapshot vehicleReadingSnapshot) {
        Intrinsics.checkNotNullParameter(vehicleReadingSnapshot, "snap");
        function1.invoke(ZeekrVehicleReading.INSTANCE.fpOpFromSdk(vehicleReadingSnapshot));
        return Unit.INSTANCE;
    }

    public final Function0<Unit> observeSpeed(Function1<? super Float, Unit> listener) {
        Function0<Unit> function0ObserveSpeed;
        Intrinsics.checkNotNullParameter(listener, "listener");
        VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = PluginRegistry.INSTANCE.vehicleTelemetry();
        return (vehicleTelemetryControllerVehicleTelemetry == null || (function0ObserveSpeed = vehicleTelemetryControllerVehicleTelemetry.observeSpeed(listener)) == null) ? new Function0() { // from class: com.shilapi.xcertplay.ZeekrVehicleSignals$$ExternalSyntheticLambda2
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0ObserveSpeed;
    }

    public final ZeekrVehicleReading fresh() {
        ZeekrVehicleReading latest = getLatest();
        if (!latest.getHasAnything() || latest.getElapsedMillis() <= 0 || SystemClock.elapsedRealtime() - latest.getElapsedMillis() > STALE_MS) {
            return null;
        }
        return latest;
    }

    public final String status() {
        String strStatus;
        VehicleTelemetryController vehicleTelemetryControllerVehicleTelemetry = PluginRegistry.INSTANCE.vehicleTelemetry();
        return (vehicleTelemetryControllerVehicleTelemetry == null || (strStatus = vehicleTelemetryControllerVehicleTelemetry.status()) == null) ? "service=plugin_not_installed" : strStatus;
    }
}
