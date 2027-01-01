package com.shilapi.xcertplay;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * 极氪车机专辑封面 URI 只读权限分发助手：
 * - FileProvider 按 Android 安全规范必须保持 exported=false；
 * - 极氪 8295 OS 实车上除 com.zeekr.mediacenter 外，系统桌面、SystemUI 及仪表卡片等 uid=1000
 *   系统进程同样会通过媒体中心转传的封面 URI 读取专辑图；
 * - 统一向媒体中心、"android"(uid=1000) 及常见极氪系统消费方授予只读 URI 权限，并支持冷启动回补授权与缓存命中重授权。
 */
public final class ZeekrArtworkGrantHelper {
    public static final int RETAINED_COVER_COUNT = 32;

    private static final String[] TARGET_PACKAGES = new String[] {
            "com.zeekr.mediacenter",
            "android",
            "com.android.systemui",
            "com.zeekr.systemui",
            "com.zeekr.carlauncher",
            "com.zeekr.launcher",
            "com.zeekr.dim",
            "com.zeekr.hmi",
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

    /** 选取封面目录中按修改时间倒序排列的最近 maxCount 个 cover-*.jpg 文件（纯 JVM 可测）。 */
    public static List<File> selectRecentCoverFiles(File directory, int maxCount) {
        if (directory == null || maxCount <= 0 || !directory.isDirectory()) {
            return Collections.emptyList();
        }
        File[] files = directory.listFiles();
        if (files == null || files.length == 0) {
            return Collections.emptyList();
        }
        List<File> matches = new ArrayList<>();
        for (int i = 0; i < files.length; i++) {
            File f = files[i];
            if (f == null || !f.isFile()) {
                continue;
            }
            String name = f.getName();
            if (name != null && name.startsWith("cover-") && name.endsWith(".jpg")) {
                matches.add(f);
            }
        }
        if (matches.isEmpty()) {
            return Collections.emptyList();
        }
        Collections.sort(matches, new Comparator<File>() {
            @Override
            public int compare(File a, File b) {
                int byTime = Long.compare(b.lastModified(), a.lastModified());
                if (byTime != 0) {
                    return byTime;
                }
                String na = a.getName();
                String nb = b.getName();
                if (na == null) {
                    return nb == null ? 0 : 1;
                }
                return nb == null ? -1 : nb.compareTo(na);
            }
        });
        if (matches.size() <= maxCount) {
            return matches;
        }
        return new ArrayList<>(matches.subList(0, maxCount));
    }

    /** 进程重启或媒体中心重连时，为磁盘上保留的近期封面文件补授只读权限，防止系统进程延迟拉取旧 URI 报 Permission Denial。 */
    public static void grantExistingCovers(Context context, File directory) {
        if (context == null || directory == null) {
            return;
        }
        try {
            List<File> covers = selectRecentCoverFiles(directory, RETAINED_COVER_COUNT);
            if (covers.isEmpty()) {
                return;
            }
            String authority = context.getPackageName() + ".zeekr-artwork";
            for (int i = 0; i < covers.size(); i++) {
                try {
                    Uri uri = FileProvider.getUriForFile(context, authority, covers.get(i));
                    if (uri != null) {
                        grantReadPermission(context, uri);
                    }
                } catch (Throwable ignored) {
                }
            }
        } catch (Throwable ignored) {
        }
    }
}
