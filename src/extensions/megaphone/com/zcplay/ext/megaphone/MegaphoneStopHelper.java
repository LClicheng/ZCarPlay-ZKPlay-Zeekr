package com.zcplay.ext.megaphone;

import android.media.AudioTrack;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;

/**
 * 车外喊话停止加速与主线程防卡顿辅助类：
 * 1. 停止前先对所有活跃 AudioTrack 执行 pause/flush/stop，立即打断 WRITE_BLOCKING 阻塞写；
 * 2. 在主线程调用 stop() 时使用 120ms 有界等待（非主线程保持 800ms），避免音频 HAL 卡顿拖死 UI 线程。
 */
public final class MegaphoneStopHelper {
    private static final long MAIN_THREAD_JOIN_MS = 120L;
    private static final long BG_THREAD_JOIN_MS = 800L;

    private MegaphoneStopHelper() {}

    public static void abortTracks(List<AudioTrack> tracks) {
        if (tracks == null) {
            return;
        }
        List<AudioTrack> snapshot;
        try {
            snapshot = new ArrayList<>(tracks);
        } catch (Throwable ignored) {
            return;
        }
        for (AudioTrack track : snapshot) {
            if (track == null) {
                continue;
            }
            try {
                track.pause();
            } catch (Throwable ignored) {
            }
            try {
                track.flush();
            } catch (Throwable ignored) {
            }
            try {
                track.stop();
            } catch (Throwable ignored) {
            }
        }
    }

    public static void joinWorkerSafely(Thread worker) {
        if (worker == null || Thread.currentThread() == worker) {
            return;
        }
        boolean onMain = false;
        try {
            onMain = Looper.myLooper() == Looper.getMainLooper();
        } catch (Throwable ignored) {
        }
        joinWorkerWithBudget(worker, onMain ? MAIN_THREAD_JOIN_MS : BG_THREAD_JOIN_MS);
    }

    public static void joinWorkerWithBudget(Thread worker, long timeoutMs) {
        if (worker == null || Thread.currentThread() == worker) {
            return;
        }
        worker.interrupt();
        try {
            worker.join(Math.max(1L, timeoutMs));
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }
}
