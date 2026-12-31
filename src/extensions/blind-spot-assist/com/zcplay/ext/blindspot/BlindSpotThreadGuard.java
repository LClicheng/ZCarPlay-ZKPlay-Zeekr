package com.zcplay.ext.blindspot;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 转向补盲线程生命周期防护类：
 * 1. 共享摄像头线程安全排空退出：热卸载后保留 450ms（覆盖 CLOSE_TIMEOUT_MS=350ms）排空窗口，
 *    排空期间同线程调用 getCamHandler() 复用当前排空线程，杜绝卸载后反向重建孤儿线程与死线程异常；
 * 2. 主线程同步卸载兜底：已在主线程时直接同步执行卸载清理，消除快速热开关竞态。
 */
public final class BlindSpotThreadGuard {
    private static final long DRAIN_QUIT_DELAY_MS = 450L;

    private static final Object THREAD_LOCK = new Object();
    private static HandlerThread activeCamThread;
    private static Handler activeCamHandler;
    private static final ConcurrentHashMap<Thread, Handler> drainingHandlers = new ConcurrentHashMap<>();

    private BlindSpotThreadGuard() {}

    public static HandlerThread getOrCreateCamThread() {
        synchronized (THREAD_LOCK) {
            if (activeCamThread != null && activeCamThread.isAlive() && activeCamThread.getLooper() != null) {
                return activeCamThread;
            }
            HandlerThread thread = new HandlerThread("zcarplay-blindspot-cam", -1);
            thread.start();
            activeCamThread = thread;
            activeCamHandler = null;
            return thread;
        }
    }

    public static Handler getOrCreateCamHandler() {
        Handler draining = drainingHandlers.get(Thread.currentThread());
        if (draining != null) {
            return draining;
        }
        synchronized (THREAD_LOCK) {
            Handler drainingLocked = drainingHandlers.get(Thread.currentThread());
            if (drainingLocked != null) {
                return drainingLocked;
            }
            HandlerThread thread = getOrCreateCamThread();
            if (activeCamHandler == null) {
                activeCamHandler = new Handler(thread.getLooper());
            }
            return activeCamHandler;
        }
    }

    public static void releaseSharedCamThread() {
        final HandlerThread oldThread;
        final Handler oldHandler;
        synchronized (THREAD_LOCK) {
            oldThread = activeCamThread;
            oldHandler = activeCamHandler;
            activeCamThread = null;
            activeCamHandler = null;
            if (oldThread != null && oldHandler != null && oldThread.isAlive()) {
                drainingHandlers.put(oldThread, oldHandler);
            }
        }
        if (oldThread == null) {
            return;
        }
        if (oldHandler != null && oldThread.isAlive()) {
            Runnable quitTask = new Runnable() {
                @Override
                public void run() {
                    drainingHandlers.remove(oldThread);
                    try {
                        oldThread.quitSafely();
                    } catch (Throwable ignored) {
                    }
                }
            };
            boolean posted = false;
            try {
                posted = oldHandler.postDelayed(quitTask, DRAIN_QUIT_DELAY_MS);
            } catch (Throwable ignored) {
            }
            if (!posted) {
                drainingHandlers.remove(oldThread);
                try {
                    oldThread.quitSafely();
                } catch (Throwable ignored) {
                }
            }
        } else {
            drainingHandlers.remove(oldThread);
            try {
                oldThread.quitSafely();
            } catch (Throwable ignored) {
            }
        }
    }

    public static void runOnMainSyncOrPost(Handler mainHandler, Runnable action) {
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
        if (mainHandler != null) {
            mainHandler.post(action);
        } else {
            action.run();
        }
    }
}
