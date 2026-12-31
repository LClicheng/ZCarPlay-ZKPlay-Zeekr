package com.shilapi.xcertplay;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/**
 * 宿主生命周期执行器与异步挂起句柄保护辅助类：
 * 1. safeExecute：线程池已关闭时安全忽略非关键指令，避免 RejectedExecutionException 崩溃；
 * 2. executeOrFallbackThread：关闭/重启清理任务在线程池已关闭时回退到独立守护线程执行，
 *    确保底层资源释放与 stopWaiters 回调必然完成、不发生死锁；
 * 3. completeAndClearPendingUrls：在 CarPlayVideo.detach 时立即以 null 完结并清空所有挂起 Future，
 *    避免 resolveOnIphone 阻塞长达 10 秒超时。
 */
public final class CarPlayExecutorGuard {
    private CarPlayExecutorGuard() {}

    public static boolean safeExecute(ExecutorService executor, Runnable task) {
        if (executor == null || task == null) {
            return false;
        }
        try {
            executor.execute(task);
            return true;
        } catch (RejectedExecutionException ignored) {
            return false;
        }
    }

    public static boolean executeOrFallbackThread(
            ExecutorService executor, Runnable task, String fallbackThreadName) {
        if (task == null) {
            return false;
        }
        if (executor != null) {
            try {
                executor.execute(task);
                return true;
            } catch (RejectedExecutionException ignored) {
            }
        }
        String name = (fallbackThreadName != null && !fallbackThreadName.isEmpty())
                ? fallbackThreadName
                : "carplay-fallback";
        Thread fallback = new Thread(task, name);
        fallback.setDaemon(true);
        fallback.start();
        return true;
    }

    public static int completeAndClearPendingUrls(ConcurrentHashMap<?, ?> pendingUrls) {
        if (pendingUrls == null || pendingUrls.isEmpty()) {
            return 0;
        }
        int completed = 0;
        Object[] keys = pendingUrls.keySet().toArray();
        for (Object key : keys) {
            Object removed = pendingUrls.remove(key);
            if (removed instanceof CompletableFuture) {
                try {
                    if (((CompletableFuture<?>) removed).complete(null)) {
                        completed++;
                    }
                } catch (Throwable ignored) {
                }
            }
        }
        return completed;
    }
}
