package com.freeplay.telemetry;

import android.content.Context;
import android.widget.Toast;
import com.zcplay.plugin.sdk.PluginMeta;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import com.zcplay.plugin.sdk.PluginSettingsAnchor;
import com.zcplay.plugin.sdk.PluginSettingsContributor;
import com.zcplay.plugin.sdk.PluginSettingsItem;
import com.zcplay.plugin.sdk.VehicleBusHook;
import com.zcplay.plugin.sdk.VehicleReadingSnapshot;
import com.zcplay.plugin.sdk.VehicleTelemetryController;
import com.zcplay.plugin.sdk.ZkExtensionPlugin;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;

/**
 * 自研车况数据与车辆 GPS / 轮速扩展入口类。
 * 实现宿主 ZkExtensionPlugin、VehicleBusHook、PluginSettingsContributor 契约，
 * 为 CarPlay 融合定位、车况面板、性能测试、声学引擎与转向补盲提供统一只读车况与轮速桥接。
 */
public final class TelemetryBridgePlugin
        implements ZkExtensionPlugin, VehicleBusHook, PluginSettingsContributor {
    public static final String EXTENSION_ID = "vehicle_telemetry_gps";
    public static final String MODULE_ID = "ext-vehicle-telemetry";
    public static final String VERSION_NAME = "1.0";
    public static final int VERSION_CODE = 20102;
    private static final String LOG_TAG = "ZCarPlay-VehicleTelemetry";

    private final PluginMeta meta = new PluginMeta(
            EXTENSION_ID,
            MODULE_ID,
            "车况数据与车辆 GPS / 轮速",
            VERSION_NAME,
            VERSION_CODE,
            "三通道只读车况与轮速桥接（极氪 Binder / ECARX / AAOS），支持车况面板、CarPlay 轮速档位融合定位及性能测试/声学引擎/补盲联动。"
    );

    private final TelemetryHubController controller = new TelemetryHubController();
    private volatile PluginRuntimeHost host;

    @Override
    public PluginMeta getMeta() {
        return meta;
    }

    @Override
    public String getExtensionId() {
        return EXTENSION_ID;
    }

    @Override
    public void onPluginAttach(PluginRuntimeHost host, PluginRegistry registry) {
        this.host = host;
        if (registry != null) {
            registry.registerVehicleHook(this);
            registry.registerSettingsContributor(this);
        }
        if (host != null) {
            try {
                boolean present = controller.isVehicleServicePresent(host.getApplicationContext());
                host.log(LOG_TAG, "车况与轮速扩展已挂载 v" + VERSION_NAME
                        + "，车辆服务探测=" + present + "，" + controller.status());
            } catch (Throwable ignored) {
            }
        }
    }

    @Override
    public void onPluginDetach() {
        controller.fpTeardown();
        PluginRuntimeHost currentHost = host;
        host = null;
        if (currentHost != null) {
            try {
                currentHost.log(LOG_TAG, "车况与轮速扩展已卸载并释放全部后端连接");
            } catch (Throwable ignored) {
            }
        }
    }

    @Override
    public VehicleTelemetryController vehicleTelemetryController() {
        return controller;
    }

    @Override
    public boolean onWheelKeyEvent(int keyCode, boolean isLongPress) {
        return false;
    }

    @Override
    public List<PluginSettingsItem> contributeSettings(PluginSettingsAnchor anchor, Context context) {
        if (anchor != PluginSettingsAnchor.VEHICLE_TELEMETRY) {
            return Collections.emptyList();
        }
        boolean servicePresent = context != null && controller.isVehicleServicePresent(context);
        String badge = servicePresent ? "已就绪" : "未探测到车机服务";
        String summary = "三路只读采集（极氪 Binder / ECARX / AAOS），点此查看实时状态：" + controller.status();
        PluginSettingsItem item = new PluginSettingsItem.ActionItem(
                EXTENSION_ID,
                "vehicle_telemetry_diag",
                "车况与轮速桥接状态",
                summary,
                badge,
                true,
                80,
                ctx -> {
                    fpDisplayBridgeToast(ctx);
                    return Unit.INSTANCE;
                }
        );
        return Collections.singletonList(item);
    }

    private void fpDisplayBridgeToast(Context ctx) {
        if (ctx == null) {
            return;
        }
        Context appCtx = ctx.getApplicationContext();
        Context toastCtx = appCtx != null ? appCtx : ctx;
        VehicleReadingSnapshot snap = controller.getLatestReading();
        String bat = snap != null && snap.getBatteryPercent() != null
                ? String.format(Locale.US, "%.0f%%", snap.getBatteryPercent()) : "--";
        String rng = snap != null && snap.getRangeKm() != null
                ? String.format(Locale.US, "%.0fkm", snap.getRangeKm()) : "--";
        String msg = "车况桥接 v" + VERSION_NAME + " | 电量 " + bat + " 续航 " + rng + "\n" + controller.status();
        try {
            Toast.makeText(toastCtx, msg, Toast.LENGTH_LONG).show();
        } catch (Throwable ignored) {
        }
    }
}
