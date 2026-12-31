package com.zcplay.ext.performance;

import android.os.Handler;
import android.os.Looper;

/**
 * 性能测试插件卸载同步辅助类：
 * 已在主线程时同步执行卸载清理，避免快速关闭再开启插件时旧的异步清理任务与新实例竞态。
 */
public final class PerformanceDetachGuard {
    private PerformanceDetachGuard() {}

    public static void runOnMainSyncOrPost(Handler ui, Runnable action) {
        if (action == null) {
            return;
        }
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                action.run();
                return;
            }
        } catch (Throwable ignored) {
        }
        if (ui != null) {
            ui.post(action);
        } else {
            action.run();
        }
    }
}
