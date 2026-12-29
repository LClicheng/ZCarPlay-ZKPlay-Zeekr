package com.freeplay.bootstrap;

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.os.Build;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 启动期运行时权限一次性批量申请助手。
 * 在主界面打开时按当前系统 API 级别收齐所有尚未授予的危险权限并一次性请求，
 * 避免后续开启 CarPlay、车外喊话、转向补盲、流媒体后视镜或导航融合定位时中途打断。
 */
public final class LaunchPermissionCoordinator {
    private static final int REQUEST_CODE_STARTUP_PERMISSIONS = 0x4650;
    private static final AtomicBoolean REQUESTED_IN_PROCESS = new AtomicBoolean(false);

    private LaunchPermissionCoordinator() {
    }

    public static void fpEnsureStartupGrants(final Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        final String[] missing = fpResolvePendingGrants(activity);
        if (missing.length == 0) {
            return;
        }
        // 每次进程冷启动仅批量发起一次，避免用户拒绝某项权限后旋转屏幕或重建页面时循环弹窗
        if (!REQUESTED_IN_PROCESS.compareAndSet(false, true)) {
            return;
        }
        Runnable task = new Runnable() {
            @Override
            public void run() {
                if (activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                String[] stillMissing = fpResolvePendingGrants(activity);
                if (stillMissing.length == 0) {
                    return;
                }
                try {
                    if (Build.VERSION.SDK_INT >= 33) {
                        SharedPreferences prefs = activity.getSharedPreferences("diplay", 0);
                        if (prefs != null) {
                            prefs.edit().putBoolean("notification_asked", true).apply();
                        }
                    }
                    activity.requestPermissions(stillMissing, REQUEST_CODE_STARTUP_PERMISSIONS);
                } catch (Throwable ignored) {
                }
            }
        };
        Window window = activity.getWindow();
        View decor = window != null ? window.getDecorView() : null;
        if (decor != null) {
            decor.post(task);
        } else {
            task.run();
        }
    }

    static String[] fpResolvePendingGrants(Activity activity) {
        List<String> candidates = new ArrayList<String>(10);
        // 定位（无线 CarPlay / 热点 / 车机 GPS 融合）
        candidates.add("android.permission.ACCESS_FINE_LOCATION");
        candidates.add("android.permission.ACCESS_COARSE_LOCATION");
        // 麦克风（CarPlay 语音/通话、车外喊话）
        candidates.add("android.permission.RECORD_AUDIO");
        // 摄像头（流媒体后视镜、转向补盲）
        candidates.add("android.permission.CAMERA");

        int sdk = Build.VERSION.SDK_INT;
        if (sdk >= 31) {
            // Android 12+ 蓝牙连接（无线 CarPlay 握手、自动重连）
            candidates.add("android.permission.BLUETOOTH_CONNECT");
        }
        if (sdk >= 33) {
            // Android 13+ 附近 Wi-Fi 设备与通知权限
            candidates.add("android.permission.NEARBY_WIFI_DEVICES");
            candidates.add("android.permission.POST_NOTIFICATIONS");
        }
        if (sdk <= 32) {
            candidates.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        if (sdk <= 28) {
            candidates.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        // Android 17+ (API 37+) 本地网络权限及 AAOS 车机可动态申请的车辆权限：按当前设备实际声明的 dangerous 级别按需纳入
        if (sdk >= 37 || fpIsRuntimeDangerousPermission(activity, "android.permission.ACCESS_LOCAL_NETWORK")) {
            candidates.add("android.permission.ACCESS_LOCAL_NETWORK");
        }
        String[] carPerms = {
                "android.car.permission.CAR_SPEED",
                "android.car.permission.CAR_POWERTRAIN",
                "android.car.permission.CAR_ENERGY",
                "android.car.permission.CAR_MILEAGE",
                "android.car.permission.CAR_EXTERIOR_ENVIRONMENT",
                "android.car.permission.CAR_TIRES"
        };
        for (int i = 0; i < carPerms.length; i++) {
            if (fpIsRuntimeDangerousPermission(activity, carPerms[i])) {
                candidates.add(carPerms[i]);
            }
        }

        List<String> missing = new ArrayList<String>(candidates.size());
        for (int i = 0; i < candidates.size(); i++) {
            String perm = candidates.get(i);
            try {
                if (activity.checkSelfPermission(perm) != PackageManager.PERMISSION_GRANTED) {
                    missing.add(perm);
                }
            } catch (Throwable ignored) {
            }
        }
        return missing.toArray(new String[0]);
    }

    private static boolean fpIsRuntimeDangerousPermission(Activity activity, String perm) {
        try {
            PackageManager pm = activity.getPackageManager();
            if (pm == null) {
                return false;
            }
            PermissionInfo info = pm.getPermissionInfo(perm, 0);
            if (info == null) {
                return false;
            }
            int baseLevel = info.protectionLevel & PermissionInfo.PROTECTION_MASK_BASE;
            return baseLevel == PermissionInfo.PROTECTION_DANGEROUS;
        } catch (Throwable ignored) {
            return false;
        }
    }
}
