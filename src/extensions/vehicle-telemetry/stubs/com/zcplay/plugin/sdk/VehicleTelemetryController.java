package com.zcplay.plugin.sdk;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/** 编译期桩：对应宿主 0.5.3 的 VehicleTelemetryController。 */
public interface VehicleTelemetryController {
    AutoCloseable acquire(Context context, boolean speed);

    VehiclePanelViewHandle createVehiclePanel(Context context, boolean darkMode, Function0<Unit> onCollapse);

    default Object createWheelSpeedSource(Context context) {
        return null;
    }

    VehicleReadingSnapshot getLatestReading();

    boolean isVehicleServicePresent(Context context);

    Function0<Unit> observe(Function1<? super VehicleReadingSnapshot, Unit> listener);

    Function0<Unit> observeSpeed(Function1<? super Float, Unit> listener);

    String status();
}
