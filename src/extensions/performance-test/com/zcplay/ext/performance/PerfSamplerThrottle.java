package com.zcplay.ext.performance;

/**
 * 后台声浪采样驻车/怠速退避节流器：
 * 连续处于 P 档或车速 <= 0.1 m/s 超过 5 秒时，将 Binder IPC 轮询由 66.7 Hz 降频至
 * 2 Hz（P 档）或 4 Hz（D/N 静止），离开静止态或状态变化时立即恢复 66.7 Hz 全速。
 */
public final class PerfSamplerThrottle {
    private static final long IDLE_ARM_MS = 5000L;
    private static final long PARK_INTERVAL_MS = 500L;
    private static final long STOP_INTERVAL_MS = 250L;

    private long idleSinceMs = -1L;
    private long lastPollMs = -1L;

    public synchronized boolean shouldSkipPoll(long nowMs, boolean isParked, Double speedMps) {
        boolean stationary = isParked || (speedMps != null && speedMps >= 0.0d && speedMps <= 0.1d);
        if (!stationary) {
            idleSinceMs = -1L;
            lastPollMs = nowMs;
            return false;
        }
        if (idleSinceMs < 0L || nowMs < idleSinceMs) {
            idleSinceMs = nowMs;
            lastPollMs = nowMs;
            return false;
        }
        if (nowMs - idleSinceMs < IDLE_ARM_MS) {
            lastPollMs = nowMs;
            return false;
        }
        long interval = isParked ? PARK_INTERVAL_MS : STOP_INTERVAL_MS;
        if (lastPollMs >= 0L && nowMs >= lastPollMs && nowMs - lastPollMs < interval) {
            return true;
        }
        lastPollMs = nowMs;
        return false;
    }

    public synchronized void reset() {
        idleSinceMs = -1L;
        lastPollMs = -1L;
    }
}
