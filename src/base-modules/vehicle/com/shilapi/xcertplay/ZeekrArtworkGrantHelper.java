package com.shilapi.xcertplay;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/**
 * 极氪车机专辑封面 URI 只读权限分发助手：
 * - FileProvider 按 Android 安全规范必须保持 exported=false；
 * - 极氪 8295 OS 实车上除 com.zeekr.mediacenter 外，系统桌面、SystemUI 及仪表卡片等 uid=1000
 *   系统进程同样会通过媒体中心转传的封面 URI 读取专辑图；
 * - 统一向媒体中心与 "android"(uid=1000) 及常见极氪系统消费方授予只读 URI 权限，并逐项容错跳过未安装包名。
 */
public final class ZeekrArtworkGrantHelper {
    private static final String[] TARGET_PACKAGES = new String[] {
            "com.zeekr.mediacenter",
            "android",
            "com.android.systemui",
            "com.zeekr.carlauncher",
            "com.zeekr.launcher",
            "com.ecarx.mediacenter"
    };

    private ZeekrArtworkGrantHelper() {
    }

    /** 返回封面只读授权目标包名列表副本（供单元测试核验）。 */
    public static String[] getTargetPackages() {
        String[] copy = new String[TARGET_PACKAGES.length];
        System.arraycopy(TARGET_PACKAGES, 0, copy, 0, TARGET_PACKAGES.length);
        return copy;
    }

    /** 向极氪媒体中心及系统桌面/仪表等消费方授予封面只读权限，单包不存在时静默忽略。 */
    public static void grantReadPermission(Context context, Uri uri) {
        if (context == null || uri == null) {
            return;
        }
        for (int i = 0; i < TARGET_PACKAGES.length; i++) {
            try {
                context.grantUriPermission(TARGET_PACKAGES[i], uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
            } catch (Throwable ignored) {
            }
        }
    }
}
