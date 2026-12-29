package com.zcplay.plugin.sdk;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u001e\u0010\n\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0007H&J\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0012H&J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u0012H&J\b\u0010\u0015\u001a\u00020\u0016H&J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\tH\u0016J(\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00072\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/VehicleTelemetryController;", "", "latestReading", "Lcom/zcplay/plugin/sdk/VehicleReadingSnapshot;", "getLatestReading", "()Lcom/zcplay/plugin/sdk/VehicleReadingSnapshot;", "isVehicleServicePresent", "", "context", "Landroid/content/Context;", "acquire", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "speed", "observe", "Lkotlin/Function0;", "", "listener", "Lkotlin/Function1;", "observeSpeed", "", NotificationCompat.CATEGORY_STATUS, "", "createWheelSpeedSource", "createVehiclePanel", "Lcom/zcplay/plugin/sdk/VehiclePanelViewHandle;", "darkMode", "onCollapse", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VehicleTelemetryController {
    AutoCloseable acquire(Context context, boolean speed);

    VehiclePanelViewHandle createVehiclePanel(Context context, boolean darkMode, Function0<Unit> onCollapse);

    default Object createWheelSpeedSource(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    VehicleReadingSnapshot getLatestReading();

    boolean isVehicleServicePresent(Context context);

    Function0<Unit> observe(Function1<? super VehicleReadingSnapshot, Unit> listener);

    Function0<Unit> observeSpeed(Function1<? super Float, Unit> listener);

    String status();

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static Object createWheelSpeedSource(VehicleTelemetryController vehicleTelemetryController, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return VehicleTelemetryController.super.createWheelSpeedSource(context);
        }
    }

    static /* synthetic */ AutoCloseable acquire$default(VehicleTelemetryController vehicleTelemetryController, Context context, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: acquire");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return vehicleTelemetryController.acquire(context, z);
    }
}
