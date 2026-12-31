package com.zcplay.ext.performance;

/**
 * 后台声浪采样驻车退避节流器：
 * 仅当连续处于 P 档、静止（车速 <= 0.1 m/s）且未踩油门（<= 1%）超过 5 秒时，
 * 将 Binder IPC 轮询由 66.7 Hz 降频至 5 Hz（200 ms），并在每次唤醒帧返回
 * ACTION_WAKE_FULL(2) 以强制读取车速、刹车与档位，保证切出 P 档或踩油门后 <= 200 ms 即恢复全速；
 * D/N/R 档（含红灯停车与起步准备）始终保持 66.7 Hz 全速采样。
 */
public final class PerfSamplerThrottle {
    public static final int ACTION_NORMAL = 0;
    public static final int ACTION_SKIP = 1;
    public static final int ACTION_WAKE_FULL = 2;

    private static final long IDLE_ARM_MS = 5000L;
    private static final long PARK_INTERVAL_MS = 200L;
    private static final double SPEED_STOP_EPS_MPS = 0.1d;
    private static final double THROTTLE_WAKE_PCT = 1.0d;

    private long idleSinceMs = -1L;
    private long lastPollMs = -1L;
    private boolean throttleActive = false;

    public synchronized int pollAction(long nowMs, boolean isParked, Double speedMps) {
        boolean stationaryPark = isParked
                && !throttleActive
                && (speedMps == null
                || (!Double.isNaN(speedMps) && speedMps >= 0.0d && speedMps <= SPEED_STOP_EPS_MPS));
        if (!stationaryPark) {
            idleSinceMs = -1L;
            lastPollMs = nowMs;
            return ACTION_NORMAL;
        }
        if (idleSinceMs < 0L || nowMs < idleSinceMs) {
            idleSinceMs = nowMs;
            lastPollMs = nowMs;
            return ACTION_NORMAL;
        }
        if (nowMs - idleSinceMs < IDLE_ARM_MS) {
            lastPollMs = nowMs;
            return ACTION_NORMAL;
        }
        if (lastPollMs >= 0L && nowMs >= lastPollMs && nowMs - lastPollMs < PARK_INTERVAL_MS) {
            return ACTION_SKIP;
        }
        lastPollMs = nowMs;
        return ACTION_WAKE_FULL;
    }

    public synchronized void recordThrottle(Double throttlePct) {
        boolean active = throttlePct != null
                && !Double.isNaN(throttlePct)
                && throttlePct > THROTTLE_WAKE_PCT;
        throttleActive = active;
        if (active) {
            idleSinceMs = -1L;
        }
    }

    public synchronized boolean shouldSkipPoll(long nowMs, boolean isParked, Double speedMps) {
        return pollAction(nowMs, isParked, speedMps) == ACTION_SKIP;
    }

    public synchronized void reset() {
        idleSinceMs = -1L;
        lastPollMs = -1L;
        throttleActive = false;
    }
}
