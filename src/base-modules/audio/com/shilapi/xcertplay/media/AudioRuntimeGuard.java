package com.shilapi.xcertplay.media;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.SystemClock;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 音频模块运行时守护辅助类：
 * 1. 导航播报音频焦点被车机拒绝时执行 500ms 退避冷却，消除 20ms/帧触发的 50Hz AudioManager 焦点请求风暴；
 *    新播报 onDuck / 焦点释放 / 关闭时立即清零冷却，保证首帧响应零延迟。
 * 2. 缓存平台 Opus 编解码器可用性，缺失或初始化失败后同进程直接走软件 Opus，
 *    避免每次导航播报与语音交互重复触发 MediaCodec-JNI 析构告警与初始化卡顿。
 */
public final class AudioRuntimeGuard {
    public static final long NAV_FOCUS_RETRY_COOLDOWN_MS = 500L;
    private static final String MIME_OPUS = "audio/opus";

    private static final Object NAV_LOCK = new Object();
    private static final WeakHashMap<Object, Long> NAV_FAIL_UPTIME_MS = new WeakHashMap<>();

    private static final AtomicBoolean OPUS_DECODER_SCANNED = new AtomicBoolean(false);
    private static final AtomicBoolean OPUS_DECODER_UNAVAILABLE = new AtomicBoolean(false);
    private static final AtomicBoolean OPUS_ENCODER_SCANNED = new AtomicBoolean(false);
    private static final AtomicBoolean OPUS_ENCODER_UNAVAILABLE = new AtomicBoolean(false);

    private AudioRuntimeGuard() {
    }

    public static boolean isNavFocusRetryBlocked(Object owner) {
        return isNavFocusRetryBlocked(owner, SystemClock.uptimeMillis());
    }

    public static boolean isNavFocusRetryBlocked(Object owner, long nowUptimeMs) {
        if (owner == null) {
            return false;
        }
        synchronized (NAV_LOCK) {
            Long failedAt = NAV_FAIL_UPTIME_MS.get(owner);
            if (failedAt == null) {
                return false;
            }
            long elapsed = nowUptimeMs - failedAt.longValue();
            if (elapsed < 0L || elapsed >= NAV_FOCUS_RETRY_COOLDOWN_MS) {
                NAV_FAIL_UPTIME_MS.remove(owner);
                return false;
            }
            return true;
        }
    }

    public static void recordNavFocusFailure(Object owner) {
        recordNavFocusResult(owner, false, SystemClock.uptimeMillis());
    }

    public static void recordNavFocusResult(Object owner, boolean granted, long nowUptimeMs) {
        if (owner == null) {
            return;
        }
        synchronized (NAV_LOCK) {
            if (granted) {
                NAV_FAIL_UPTIME_MS.remove(owner);
            } else {
                NAV_FAIL_UPTIME_MS.put(owner, Long.valueOf(nowUptimeMs));
            }
        }
    }

    public static void clearNavFocusCooldown(Object owner) {
        if (owner == null) {
            return;
        }
        synchronized (NAV_LOCK) {
            NAV_FAIL_UPTIME_MS.remove(owner);
        }
    }

    public static boolean shouldTryPlatformOpusDecoder() {
        if (OPUS_DECODER_UNAVAILABLE.get()) {
            return false;
        }
        if (OPUS_DECODER_SCANNED.compareAndSet(false, true)) {
            if (!scanPlatformSupportsOpus(false)) {
                OPUS_DECODER_UNAVAILABLE.set(true);
                return false;
            }
        }
        return !OPUS_DECODER_UNAVAILABLE.get();
    }

    public static void markPlatformOpusDecoderUnavailable(Throwable error) {
        if (error instanceof InterruptedException) {
            return;
        }
        OPUS_DECODER_SCANNED.set(true);
        OPUS_DECODER_UNAVAILABLE.set(true);
    }

    public static boolean shouldTryPlatformOpusEncoder() {
        if (OPUS_ENCODER_UNAVAILABLE.get()) {
            return false;
        }
        if (OPUS_ENCODER_SCANNED.compareAndSet(false, true)) {
            if (!scanPlatformSupportsOpus(true)) {
                OPUS_ENCODER_UNAVAILABLE.set(true);
                return false;
            }
        }
        return !OPUS_ENCODER_UNAVAILABLE.get();
    }

    public static void markPlatformOpusEncoderUnavailable(Throwable error) {
        if (error instanceof InterruptedException) {
            return;
        }
        OPUS_ENCODER_SCANNED.set(true);
        OPUS_ENCODER_UNAVAILABLE.set(true);
    }

    /**
     * 纯逻辑判定（便于 JVM 单测验证）：当已知不可用或系统列表中不存在对应 Opus 编解码器时直接走软件路径。
     */
    public static boolean shouldTryPlatformCodec(boolean cachedUnavailable, boolean hasPlatformCodec) {
        return !cachedUnavailable && hasPlatformCodec;
    }

    private static boolean scanPlatformSupportsOpus(boolean encoder) {
        try {
            MediaCodecInfo[] infos = new MediaCodecList(MediaCodecList.REGULAR_CODECS).getCodecInfos();
            if (infos == null) {
                return true;
            }
            for (MediaCodecInfo info : infos) {
                if (info == null || info.isEncoder() != encoder) {
                    continue;
                }
                String[] types = info.getSupportedTypes();
                if (types == null) {
                    continue;
                }
                for (String type : types) {
                    if (MIME_OPUS.equalsIgnoreCase(type)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable ignored) {
            // 某些非标准 ROM 探测 MediaCodecList 异常时回退为允许尝试一次
            return true;
        }
    }

    static void resetForTests() {
        synchronized (NAV_LOCK) {
            NAV_FAIL_UPTIME_MS.clear();
        }
        OPUS_DECODER_SCANNED.set(false);
        OPUS_DECODER_UNAVAILABLE.set(false);
        OPUS_ENCODER_SCANNED.set(false);
        OPUS_ENCODER_UNAVAILABLE.set(false);
    }
}
