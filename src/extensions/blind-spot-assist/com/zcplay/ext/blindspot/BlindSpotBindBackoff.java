package com.zcplay.ext.blindspot;

/**
 * 转向灯被动服务重绑指数退避辅助类：
 * 防止在不支持 PilotService 的车机/固件上每 5 秒无限重绑并持续刷日志。
 */
public final class BlindSpotBindBackoff {
    private static final long[] DELAYS_MS = {5_000L, 15_000L, 60_000L, 300_000L};

    private int failCount;
    private long nextRetryAtMs;
    private boolean unavailableLogged;

    public synchronized boolean shouldAttempt(long nowMs) {
        if (failCount == 0) {
            return true;
        }
        // 处理时钟回退
        if (nowMs < nextRetryAtMs && nextRetryAtMs - nowMs > 600_000L) {
            nextRetryAtMs = nowMs;
        }
        return nowMs >= nextRetryAtMs;
    }

    /**
     * 记录一次绑定失败，返回 true 表示本次是首次失败（可打印一条提醒日志）。
     */
    public synchronized boolean recordFailure(long nowMs) {
        int idx = Math.min(failCount, DELAYS_MS.length - 1);
        long delay = DELAYS_MS[idx];
        failCount = Math.min(failCount + 1, DELAYS_MS.length);
        nextRetryAtMs = nowMs + delay;
        if (!unavailableLogged) {
            unavailableLogged = true;
            return true;
        }
        return false;
    }

    public synchronized void recordSuccess() {
        failCount = 0;
        nextRetryAtMs = 0L;
        unavailableLogged = false;
    }
}
