package com.shilapi.xcertplay;

import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/**
 * 流媒体后视镜运行时防护类：
 * 1. 共享摄像头线程安全排空退出：插件热卸载时延迟退出旧线程并复用当前排空线程的 Handler，
 *    避免 closeCameraLocked 触发死线程异常或反向新建孤儿线程钉死已卸载 ClassLoader；
 * 2. 缺失/未知摄像头设备退避防护：识别永久性未知镜头 ID（如 IllegalArgumentException / -2），
 *    采用指数退避并在连续确认不存在后暂停看门狗高频重试，同时保留 onCameraAvailable 自动恢复能力；
 * 3. 关闭会话前先调用 stopRepeating() 停止重复请求，退出与 SurfaceTexture 销毁时将关闭任务插队至相机线程队首
 *    并有界等待（默认 120ms），确保相机在 SurfaceTexture 释放前完成停流，消除 BufferQueue has been abandoned 报错。
 */
public final class MirrorRuntimeGuard {
    private static final long DRAIN_QUIT_DELAY_MS = 300L;
    public static final long RELEASE_AWAIT_TIMEOUT_MS = 120L;
    private static final long[] MISSING_BACKOFF_MS = new long[] {2000L, 5000L, 15000L, 30000L, 60000L};
    private static final int MAX_MISSING_PROBES = 5;

    private static final Object THREAD_LOCK = new Object();
    private static HandlerThread activeCamThread;
    private static Handler activeCamHandler;
    private static final ConcurrentHashMap<Thread, Handler> drainingHandlers = new ConcurrentHashMap<>();

    private static final Object MISSING_LOCK = new Object();
    private static final WeakHashMap<Object, MissingState> missingStates = new WeakHashMap<>();

    private static final class MissingState {
        String cameraId;
        int consecutiveFailures;
        long nextAllowedProbeAtMs;
        boolean exhausted;
    }

    private MirrorRuntimeGuard() {}

    public static HandlerThread getOrCreateCamThread() {
        synchronized (THREAD_LOCK) {
            if (activeCamThread != null && activeCamThread.isAlive() && activeCamThread.getLooper() != null) {
                return activeCamThread;
            }
            HandlerThread thread = new HandlerThread("zcarplay-mirror-camera", -1);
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

    public static void releaseSharedCameraThread() {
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

    public static boolean isUnknownCameraError(Throwable error) {
        if (error == null) {
            return false;
        }
        if (error instanceof IllegalArgumentException) {
            return true;
        }
        String msg = error.getMessage();
        if (msg == null) {
            return false;
        }
        String lower = msg.toLowerCase(Locale.ROOT);
        return lower.contains("unknown device")
                || lower.contains("unknown camera")
                || lower.contains("no such file or directory")
                || lower.contains("does not match any");
    }

    public static boolean isCameraIdAbsent(Context context, String cameraId) {
        if (context == null || cameraId == null || cameraId.trim().isEmpty()) {
            return true;
        }
        try {
            Object svc = context.getSystemService("camera");
            if (!(svc instanceof CameraManager)) {
                return false;
            }
            String[] ids = ((CameraManager) svc).getCameraIdList();
            if (ids == null) {
                return false;
            }
            for (String id : ids) {
                if (cameraId.equals(id)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    /**
     * 记录摄像头打开失败并计算下一次重试延时：
     * - 非未知镜头异常返回 fallbackDelayMs（保持原有退避行为）；
     * - 未知镜头异常返回逐级拉长的退避延时，连续达到上限后返回 -1L 暂停重试直到相机恢复上线或切换镜头。
     */
    public static long computeNextOpenRetryMs(
            Object controller,
            Context context,
            String cameraId,
            Throwable error,
            long fallbackDelayMs) {
        return recordOpenFailure(controller, context, cameraId, error, fallbackDelayMs, SystemClock.elapsedRealtime());
    }

    public static long recordOpenFailure(
            Object controller,
            Context context,
            String cameraId,
            Throwable error,
            long fallbackDelayMs,
            long nowMs) {
        if (controller == null) {
            return fallbackDelayMs;
        }
        if (!isUnknownCameraError(error)) {
            resetMissingCamera(controller);
            return fallbackDelayMs;
        }
        boolean absent = isCameraIdAbsent(context, cameraId);
        return recordMissingFailurePure(controller, cameraId, absent, nowMs);
    }

    public static long recordMissingFailurePure(
            Object controller,
            String cameraId,
            boolean confirmedAbsent,
            long nowMs) {
        synchronized (MISSING_LOCK) {
            MissingState st = missingStates.get(controller);
            if (st == null || !safeEquals(st.cameraId, cameraId)) {
                st = new MissingState();
                st.cameraId = cameraId;
                missingStates.put(controller, st);
            }
            st.consecutiveFailures++;
            if (confirmedAbsent && st.consecutiveFailures >= MAX_MISSING_PROBES) {
                st.exhausted = true;
                st.nextAllowedProbeAtMs = Long.MAX_VALUE;
                return -1L;
            }
            int idx = Math.min(st.consecutiveFailures - 1, MISSING_BACKOFF_MS.length - 1);
            long delay = MISSING_BACKOFF_MS[Math.max(0, idx)];
            st.exhausted = false;
            st.nextAllowedProbeAtMs = nowMs + delay;
            return delay;
        }
    }

    public static boolean shouldSuppressWatchdog(Object controller, String desiredCameraId, long nowMs) {
        if (controller == null) {
            return false;
        }
        synchronized (MISSING_LOCK) {
            MissingState st = missingStates.get(controller);
            if (st == null || !safeEquals(st.cameraId, desiredCameraId)) {
                return false;
            }
            return st.exhausted || nowMs < st.nextAllowedProbeAtMs;
        }
    }

    public static void resetMissingCamera(Object controller) {
        if (controller == null) {
            return;
        }
        synchronized (MISSING_LOCK) {
            missingStates.remove(controller);
        }
    }

    public static void stopAndCloseCaptureSession(CameraCaptureSession session) {
        if (session == null) {
            return;
        }
        try {
            session.stopRepeating();
        } catch (Throwable ignored) {
        }
        try {
            session.close();
        } catch (Throwable ignored) {
        }
    }

    public static void postReleaseAndAwaitBrief(Handler camHandler, Runnable releaseTask) {
        postReleaseAndAwaitBrief(camHandler, releaseTask, RELEASE_AWAIT_TIMEOUT_MS);
    }

    public static boolean postReleaseAndAwaitBrief(final Handler camHandler, final Runnable releaseTask, long maxWaitMs) {
        if (releaseTask == null) {
            return true;
        }
        if (camHandler == null) {
            releaseTask.run();
            return true;
        }
        boolean onSameThread = false;
        try {
            Looper looper = camHandler.getLooper();
            onSameThread = (looper != null && looper.getThread() == Thread.currentThread());
        } catch (Throwable ignored) {
        }
        if (onSameThread) {
            try {
                releaseTask.run();
            } catch (Throwable ignored) {
            }
            return true;
        }
        return runAndAwaitOnDispatcher(
                new java.util.function.Function<Runnable, Boolean>() {
                    @Override
                    public Boolean apply(Runnable wrapped) {
                        boolean posted = false;
                        try {
                            posted = camHandler.postAtFrontOfQueue(wrapped);
                        } catch (Throwable ignored) {
                        }
                        if (!posted) {
                            try {
                                posted = camHandler.post(wrapped);
                            } catch (Throwable ignored) {
                            }
                        }
                        return Boolean.valueOf(posted);
                    }
                },
                releaseTask,
                maxWaitMs);
    }

    /**
     * 纯 JVM 同步等待辅助（供回归单元测试验证队列调度与超时边界）。
     */
    public static boolean runAndAwaitOnDispatcher(
            java.util.function.Function<Runnable, Boolean> dispatcher,
            final Runnable task,
            long maxWaitMs) {
        if (task == null) {
            return true;
        }
        if (dispatcher == null) {
            task.run();
            return true;
        }
        final CountDownLatch latch = new CountDownLatch(1);
        Runnable wrapped = new Runnable() {
            @Override
            public void run() {
                try {
                    task.run();
                } finally {
                    latch.countDown();
                }
            }
        };
        Boolean accepted = dispatcher.apply(wrapped);
        if (accepted == null || !accepted.booleanValue()) {
            return false;
        }
        if (maxWaitMs <= 0L) {
            return false;
        }
        try {
            return latch.await(maxWaitMs, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private static boolean safeEquals(String a, String b) {
        return a == null ? b == null : a.equals(b);
    }
}
