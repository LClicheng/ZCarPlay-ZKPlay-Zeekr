package com.zcplay.ext.performance;

import android.os.SystemClock;
import com.zcplay.plugin.sdk.PluginMeta;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Sampling.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\u001a\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002\u001a\u0012\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\nH\u0000\u001a\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0000\u001a\n\u0010\r\u001a\u0004\u0018\u00010\fH\u0002\u001a!\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\nH\u0000¢\u0006\u0002\u0010\u0012\u001a\b\u0010\u0013\u001a\u00020\u000fH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"PERFORMANCE", "", "WHEELS", "WHEEL_MODULE", "MIN_WHEEL_VERSION", "", "wheelMeta", "Lcom/zcplay/plugin/sdk/PluginMeta;", "wheelHint", "en", "", "wheels", "Lcom/zcplay/plugin/sdk/VehicleTelemetryController;", "currentWheelController", "normalizePedalPercent", "", "raw", "fractionalHint", "(Ljava/lang/Double;Z)Ljava/lang/Double;", "nowSeconds", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class SamplingKt {
    private static final int MIN_WHEEL_VERSION = 20000;
    public static final String PERFORMANCE = "performance_test";
    public static final String WHEELS = "vehicle_telemetry_gps";
    private static final String WHEEL_MODULE = "ext-vehicle-telemetry";

    private static final PluginMeta fpAxleMeta() {
        Object next;
        Iterator it = PluginRegistry.INSTANCE.loadedPlugins().iterator();
        while (it.hasNext()) {
            next = it.next();
            PluginMeta pluginMeta = (PluginMeta) next;
            if (Intrinsics.areEqual(pluginMeta.getExtensionId(), WHEELS) && Intrinsics.areEqual(pluginMeta.getModuleId(), WHEEL_MODULE)) {
                return (PluginMeta) next;
            }
        }
        next = null;
        return (PluginMeta) next;
    }

    public static /* synthetic */ String wheelHint$default(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return fpAxleHint(z);
    }

    public static final String fpAxleHint(boolean z) {
        PluginMeta pluginMetaFpAxleMeta = fpAxleMeta();
        if (pluginMetaFpAxleMeta == null) {
            if (z) {
                return "Wheel speed is unavailable. Check vehicle telemetry status.";
            }
            return "轮速插件未加载，请检查「车况数据与车辆 GPS / 轮速」的安装和授权状态。";
        }
        if (pluginMetaFpAxleMeta.getVersionCode() < MIN_WHEEL_VERSION) {
            return z ? "Update Vehicle Data & GPS/Wheel Speed to 2.0.0 or later." : "请将「车况数据与车辆 GPS / 轮速」更新至 2.0.0 或更高版本。";
        }
        if (z) {
            return "Wheel speed is not ready. Reopen ZCarPlay and try again.";
        }
        return "轮速服务尚未就绪，请重新打开 ZCarPlay 后再试。";
    }

    public static final VehicleTelemetryController fpOpWheels() {
        PluginMeta pluginMetaFpAxleMeta = fpAxleMeta();
        if (pluginMetaFpAxleMeta != null && pluginMetaFpAxleMeta.getVersionCode() >= MIN_WHEEL_VERSION) {
            return fpActiveAxleCtl();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VehicleTelemetryController fpActiveAxleCtl() {
        if (PluginRegistry.INSTANCE.isExtensionLoaded(WHEELS)) {
            return PluginRegistry.INSTANCE.vehicleTelemetry();
        }
        return null;
    }

    public static final Double fpCanonPedalPercent(Double d, boolean z) {
        if (d != null && Math.abs(d.doubleValue()) <= Double.MAX_VALUE && d.doubleValue() >= 0.0d) {
            Double dValueOf = Double.valueOf((d.doubleValue() <= 1.05d && z) ? d.doubleValue() * 100.0d : d.doubleValue());
            double dDoubleValue = dValueOf.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 100.0d) {
                return dValueOf;
            }
        }
        return null;
    }

    public static final double fpOpNowSeconds() {
        return SystemClock.elapsedRealtimeNanos() / 1.0E9d;
    }
}
