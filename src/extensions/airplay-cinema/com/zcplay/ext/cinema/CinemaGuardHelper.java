package com.zcplay.ext.cinema;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AirPlay 影院局域网直投辅助类：
 * 1. /cast/sources 持久化片源导入接口的常量时间令牌校验；
 * 2. 上传前可用磁盘空间预检（保留 512 MiB 安全余量，防写满车机分区）；
 * 3. 活跃上传与当前播放文件保护，防止并发清理误删正在写入或播放的视频。
 */
public final class CinemaGuardHelper {
    public static final long MIN_FREE_RESERVE_BYTES = 512L * 1024L * 1024L;
    private static final Set<String> ACTIVE_UPLOADS = ConcurrentHashMap.newKeySet();
    private static volatile String lastCompletedUpload;

    private CinemaGuardHelper() {}

    public static boolean isAuthorized(Map<String, String> headers, String expectedToken) {
        if (headers == null || expectedToken == null || expectedToken.isEmpty()) {
            return false;
        }
        String provided = headers.get("x-cinema-import");
        if (provided == null) {
            for (Map.Entry<String, String> e : headers.entrySet()) {
                String k = e.getKey();
                if (k != null && k.toLowerCase(Locale.US).equals("x-cinema-import")) {
                    provided = e.getValue();
                    break;
                }
            }
        }
        if (provided == null || provided.isEmpty()) {
            return false;
        }
        return MessageDigest.isEqual(
                provided.getBytes(StandardCharsets.UTF_8),
                expectedToken.getBytes(StandardCharsets.UTF_8));
    }

    public static boolean hasUploadSpace(File dir, long contentLength) {
        if (dir == null || contentLength <= 0L) {
            return false;
        }
        try {
            dir.mkdirs();
        } catch (Throwable ignored) {
        }
        File probe = dir;
        while (probe != null && !probe.exists()) {
            probe = probe.getParentFile();
        }
        if (probe == null) {
            return false;
        }
        long usable = probe.getUsableSpace();
        if (usable <= 0L) {
            return false;
        }
        if (contentLength > Long.MAX_VALUE - MIN_FREE_RESERVE_BYTES) {
            return false;
        }
        return usable >= contentLength + MIN_FREE_RESERVE_BYTES;
    }

    public static void markUploadActive(File file) {
        if (file != null) {
            ACTIVE_UPLOADS.add(file.getName());
        }
    }

    public static void unmarkUploadActive(File file, boolean completed) {
        if (file != null) {
            String name = file.getName();
            ACTIVE_UPLOADS.remove(name);
            if (completed) {
                lastCompletedUpload = name;
            }
        }
    }

    public static boolean canDeleteUpload(File file) {
        if (file == null || !file.isFile()) {
            return false;
        }
        String name = file.getName();
        if (!name.startsWith("cinema_upload_")) {
            return false;
        }
        if (ACTIVE_UPLOADS.contains(name)) {
            return false;
        }
        String latest = lastCompletedUpload;
        return latest == null || !latest.equals(name);
    }

    public static void clearUploadStateForStop() {
        ACTIVE_UPLOADS.clear();
        lastCompletedUpload = null;
    }
}
