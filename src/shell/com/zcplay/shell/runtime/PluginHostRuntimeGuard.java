package com.zcplay.shell.runtime;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.shell.api.LoadedModuleHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/**
 * 壳层插件宿主运行时防护类（v1.0.20）：
 * 1. 不覆写 android.app.Service 的 final startForeground/stopForeground 方法，彻底消除 ART VerifyError；
 *    改为在 onStartCommand 前后通过 getForegroundServiceType() 观察真实前台服务状态并追踪各插件掩码；
 * 2. 插件销毁时若剩余活跃插件不再需要高权限类型位（CAMERA / MICROPHONE / LOCATION / MEDIA_PLAYBACK），
 *    立即调用 service.startForeground 降级清除残留位；最后一个前台插件销毁时调用 service.stopForeground(1)；
 * 3. 兜底所有 startForegroundService() 路径，在服务未进入前台时补一次瞬态 startForeground+stopForeground，
 *    防止 Android 12+ 5 秒 ForegroundServiceDidNotStartInTimeException；
 * 4. 处理 Android 15+ dataSync 前台服务 onTimeout 回调；
 * 5. 记录插件宿主服务启动/停止失败日志至 Logcat 与诊断日志通道，防止 VerifyError/SecurityException 被静默吞掉；
 * 6. 为 PluginHostActivity 注册插件热卸载监听，卸载时自动 finish 防止僵尸页面与 ClassLoader 泄漏。
 */
public final class PluginHostRuntimeGuard {
    public static final int MANIFEST_FGS_MASK = 0xdb;
    public static final int FGS_DATA_SYNC = 0x01;
    public static final int FGS_MEDIA_PLAYBACK = 0x02;
    public static final int FGS_LOCATION = 0x08;
    public static final int FGS_CAMERA = 0x40;
    public static final int FGS_MICROPHONE = 0x80;
    public static final int PRIVILEGED_FGS_MASK = FGS_MEDIA_PLAYBACK | FGS_LOCATION | FGS_CAMERA | FGS_MICROPHONE;
    public static final int TRANSIENT_GUARD_NOTIF_ID = 0x5a4b5001;
    public static final int MAX_RETIRED_LOADERS = 32;
    private static final String TRANSIENT_CHANNEL_ID = "zcplay_plugin_service_guard";
    private static final String TAG = "ZCarPlayShell";
    private static final Object RETIRED_LOADERS_LOCK = new Object();
    private static final ArrayDeque<ClassLoader> RETIRED_LOADERS = new ArrayDeque<>(MAX_RETIRED_LOADERS + 1);

    /**
     * 纯逻辑前台服务类型追踪器（独立可测，不依赖 Android 运行时）。
     */
    public static final class FgsTracker {
        public enum CommandAction {
            NONE,
            TRANSIENT_START_STOP
        }

        public static final class RemoveResult {
            public final boolean stopForeground;
            public final int downgradeMask;
            public final int combinedMask;

            public RemoveResult(boolean stopForeground, int downgradeMask, int combinedMask) {
                this.stopForeground = stopForeground;
                this.downgradeMask = downgradeMask;
                this.combinedMask = combinedMask;
            }
        }

        private final LinkedHashMap<String, Integer> activeOwnMasks = new LinkedHashMap<>();
        private int preCommandMask;
        private int lastKnownServiceMask;
        private boolean inForeground;

        public static int allowedMaskForExtension(String extId) {
            if ("blind_spot_assist".equals(extId)) {
                return FGS_DATA_SYNC | FGS_CAMERA;
            }
            if ("megaphone".equals(extId)) {
                return FGS_DATA_SYNC | FGS_MICROPHONE;
            }
            if ("performance_test".equals(extId)) {
                return FGS_DATA_SYNC | FGS_MEDIA_PLAYBACK | FGS_LOCATION;
            }
            if ("airplay_cinema".equals(extId) || "secondary_cast".equals(extId)) {
                return FGS_DATA_SYNC;
            }
            return MANIFEST_FGS_MASK;
        }

        public static int sanitizeOwnMask(String extId, int observedMask) {
            int clean = Math.max(0, observedMask) & MANIFEST_FGS_MASK;
            int allowed = allowedMaskForExtension(extId);
            int own = clean & allowed;
            if (own == 0) {
                own = FGS_DATA_SYNC;
            }
            return own;
        }

        public synchronized void beginStartCommand(int preServiceMask) {
            int cleanPre = Math.max(0, preServiceMask) & MANIFEST_FGS_MASK;
            this.preCommandMask = cleanPre;
            if (cleanPre != 0) {
                this.inForeground = true;
                this.lastKnownServiceMask = cleanPre;
            }
        }

        public synchronized void endStartCommand() {
            this.preCommandMask = 0;
        }

        public synchronized CommandAction recordCommandCompletion(
                String extId,
                boolean isForegroundStart,
                boolean delegateStillActive,
                int postServiceMask) {
            int cleanPost = Math.max(0, postServiceMask) & MANIFEST_FGS_MASK;
            if (cleanPost != 0) {
                this.inForeground = true;
                this.lastKnownServiceMask = cleanPost;
                boolean hasExt = extId != null && !extId.isEmpty();
                boolean newlyRaisedBits = (cleanPost & ~this.preCommandMask) != 0;
                if (delegateStillActive && hasExt
                        && (isForegroundStart || newlyRaisedBits || activeOwnMasks.containsKey(extId))) {
                    int ownMask = sanitizeOwnMask(extId, cleanPost);
                    activeOwnMasks.put(extId, ownMask);
                }
                return CommandAction.NONE;
            }
            this.inForeground = false;
            this.lastKnownServiceMask = 0;
            this.activeOwnMasks.clear();
            return isForegroundStart ? CommandAction.TRANSIENT_START_STOP : CommandAction.NONE;
        }

        public synchronized boolean needsTransientForegroundGuard(boolean isForegroundStart, int currentServiceMask) {
            if (!isForegroundStart) {
                return false;
            }
            int cleanCur = Math.max(0, currentServiceMask) & MANIFEST_FGS_MASK;
            if (cleanCur != 0 && !activeOwnMasks.isEmpty()) {
                this.inForeground = true;
                this.lastKnownServiceMask = cleanCur;
                return false;
            }
            return true;
        }

        public synchronized void markTransientSatisfiedAndStopped() {
            if (activeOwnMasks.isEmpty()) {
                this.inForeground = false;
                this.lastKnownServiceMask = 0;
            }
        }

        public synchronized RemoveResult removeExtension(String extId, int currentServiceMask) {
            int cleanCur = Math.max(0, currentServiceMask) & MANIFEST_FGS_MASK;
            if (cleanCur != 0) {
                this.lastKnownServiceMask = cleanCur;
            }
            if (extId == null) {
                return new RemoveResult(false, 0, this.lastKnownServiceMask);
            }
            Integer removed = activeOwnMasks.remove(extId);
            if (removed == null) {
                return new RemoveResult(false, 0, this.lastKnownServiceMask);
            }
            if (activeOwnMasks.isEmpty()) {
                this.inForeground = false;
                this.lastKnownServiceMask = 0;
                return new RemoveResult(true, 0, 0);
            }
            int combined = 0;
            for (Map.Entry<String, Integer> e : activeOwnMasks.entrySet()) {
                Integer v = e.getValue();
                if (v != null) {
                    combined |= v;
                }
            }
            combined &= MANIFEST_FGS_MASK;
            if (combined == 0) {
                combined = FGS_DATA_SYNC;
            }
            int referenceMask = cleanCur != 0 ? cleanCur : this.lastKnownServiceMask;
            int droppedPrivilegedBits = (referenceMask & ~combined) & PRIVILEGED_FGS_MASK;
            if (droppedPrivilegedBits != 0) {
                this.lastKnownServiceMask = combined;
                return new RemoveResult(false, combined, combined);
            }
            return new RemoveResult(false, 0, referenceMask != 0 ? referenceMask : combined);
        }

        public synchronized void clearAll() {
            activeOwnMasks.clear();
            preCommandMask = 0;
            lastKnownServiceMask = 0;
            inForeground = false;
        }

        public synchronized int getActiveCombinedMask() {
            return lastKnownServiceMask;
        }

        public synchronized boolean isInForeground() {
            return inForeground;
        }

        public synchronized boolean hasActiveExtension(String extId) {
            return extId != null && activeOwnMasks.containsKey(extId);
        }
    }

    private final FgsTracker tracker = new FgsTracker();

    private int readCurrentServiceMask(PluginHostService service, boolean fallbackWhenApiBelow29) {
        if (service == null) {
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                return Math.max(0, service.getForegroundServiceType()) & MANIFEST_FGS_MASK;
            } catch (Throwable ignored) {
                return 0;
            }
        }
        return (fallbackWhenApiBelow29 || tracker.isInForeground()) ? FGS_DATA_SYNC : 0;
    }

    private Notification buildGuardNotification(PluginHostService service) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager nm = service.getSystemService(NotificationManager.class);
            if (nm != null && nm.getNotificationChannel(TRANSIENT_CHANNEL_ID) == null) {
                NotificationChannel ch = new NotificationChannel(
                        TRANSIENT_CHANNEL_ID, "ZCarPlay Plugin Service", NotificationManager.IMPORTANCE_MIN);
                ch.setShowBadge(false);
                ch.setSound(null, null);
                nm.createNotificationChannel(ch);
            }
        }
        int icon = 0x1080080;
        ApplicationInfo ai = service.getApplicationInfo();
        if (ai != null && ai.icon != 0) {
            icon = ai.icon;
        }
        Notification.Builder builder = Build.VERSION.SDK_INT >= 26
                ? new Notification.Builder(service, TRANSIENT_CHANNEL_ID)
                : new Notification.Builder(service);
        return builder
                .setContentTitle("ZCarPlay")
                .setSmallIcon(icon)
                .setOngoing(false)
                .build();
    }

    private void runTransientStartAndStop(PluginHostService service) {
        try {
            Notification notif = buildGuardNotification(service);
            if (Build.VERSION.SDK_INT >= 29) {
                service.startForeground(TRANSIENT_GUARD_NOTIF_ID, notif, FGS_DATA_SYNC);
            } else {
                service.startForeground(TRANSIENT_GUARD_NOTIF_ID, notif);
            }
            service.stopForeground(1);
            tracker.markTransientSatisfiedAndStopped();
        } catch (Throwable t) {
            logServiceHostFailure("transientFgsGuard", "host", t);
        }
    }

    public void beginStartCommand(PluginHostService service, String extId) {
        int preMask = readCurrentServiceMask(service, false);
        tracker.beginStartCommand(preMask);
    }

    public void endStartCommand() {
        tracker.endStartCommand();
    }

    public void onStartCommandCompleted(
            PluginHostService service,
            String extId,
            boolean isForegroundStart,
            boolean delegateStillActive) {
        int postMask = readCurrentServiceMask(service, isForegroundStart);
        FgsTracker.CommandAction action = tracker.recordCommandCompletion(
                extId, isForegroundStart, delegateStillActive, postMask);
        if (action == FgsTracker.CommandAction.TRANSIENT_START_STOP && Build.VERSION.SDK_INT >= 26) {
            runTransientStartAndStop(service);
        }
    }

    public void onDelegateDestroyed(PluginHostService service, String extId) {
        int curMask = readCurrentServiceMask(service, false);
        FgsTracker.RemoveResult res = tracker.removeExtension(extId, curMask);
        if (res.stopForeground) {
            try {
                service.stopForeground(1);
            } catch (Throwable ignored) {
            }
            return;
        }
        if (res.downgradeMask != 0 && Build.VERSION.SDK_INT >= 29) {
            try {
                Notification notif = buildGuardNotification(service);
                try {
                    service.startForeground(TRANSIENT_GUARD_NOTIF_ID, notif, res.downgradeMask);
                } catch (SecurityException se) {
                    service.startForeground(TRANSIENT_GUARD_NOTIF_ID, notif, FGS_DATA_SYNC);
                }
            } catch (Throwable t) {
                logServiceHostFailure("downgradeFgsType", extId, t);
            }
        }
    }

    public void satisfyTransientForegroundIfNeeded(PluginHostService service, boolean isForegroundStart) {
        if (!isForegroundStart || Build.VERSION.SDK_INT < 26) {
            return;
        }
        int curMask = readCurrentServiceMask(service, false);
        if (!tracker.needsTransientForegroundGuard(isForegroundStart, curMask)) {
            return;
        }
        runTransientStartAndStop(service);
    }

    public void onFgsTimeout(PluginHostService service, int startId, int fgsType) {
        Log.w(TAG, "PluginHostService onTimeout startId=" + startId + " fgsType=" + fgsType);
        tracker.clearAll();
        try {
            service.stopForeground(1);
        } catch (Throwable ignored) {
        }
        try {
            service.stopSelf(startId);
        } catch (Throwable ignored) {
        }
    }

    public void onServiceDestroyed() {
        tracker.clearAll();
    }

    public static void logServiceHostFailure(String op, String extId, Throwable error) {
        if (error == null) {
            return;
        }
        String safeOp = op != null ? op : "serviceOp";
        String safeExt = extId != null ? extId : "";
        String msg = error.getMessage();
        String detail = error.getClass().getSimpleName() + (msg != null ? (": " + msg) : "");
        String line = safeOp + " failed ext=" + safeExt + " err=" + detail;
        try {
            Log.w(TAG, line, error);
        } catch (Throwable ignored) {
        }
        try {
            Function2<String, String, Unit> sink = PluginRegistry.INSTANCE.getDiagnosticLogSink();
            if (sink != null) {
                sink.invoke(TAG, line);
            }
        } catch (Throwable ignored) {
        }
    }

    public static Function0<Unit> registerUnloadGuard(Activity activity, final String extId) {
        if (activity == null || extId == null || extId.isEmpty()) {
            return null;
        }
        final WeakReference<Activity> ref = new WeakReference<>(activity);
        final Handler main = new Handler(Looper.getMainLooper());
        Function0<Unit> listener = new Function0<Unit>() {
            @Override
            public Unit invoke() {
                try {
                    if (!PluginRegistry.INSTANCE.registered(extId)) {
                        final Activity act = ref.get();
                        if (act != null && !act.isFinishing() && !act.isDestroyed()) {
                            Runnable finishTask = new Runnable() {
                                @Override
                                public void run() {
                                    try {
                                        if (!act.isFinishing() && !act.isDestroyed()) {
                                            act.finish();
                                        }
                                    } catch (Throwable ignored) {
                                    }
                                }
                            };
                            if (Looper.myLooper() == Looper.getMainLooper()) {
                                finishTask.run();
                            } else {
                                main.post(finishTask);
                            }
                        }
                    }
                } catch (Throwable ignored) {
                }
                return Unit.INSTANCE;
            }
        };
        try {
            PluginRegistry.INSTANCE.addChangeListener(listener);
            // 注册后立即复核一次，覆盖 onCreate 到注册之间的极短卸载窗口
            listener.invoke();
        } catch (Throwable ignored) {
        }
        return listener;
    }

    public static void unregisterUnloadGuard(Function0<Unit> listener) {
        if (listener == null) {
            return;
        }
        try {
            PluginRegistry.INSTANCE.removeChangeListener(listener);
        } catch (Throwable ignored) {
        }
    }

    /**
     * 扩展热禁用或热更新替换后，在有界池内保留已退役的 InMemoryDexClassLoader 引用，
     * 避免 ART 在仍有类表/UI 回调残留时于 FinalizerDaemon 触发 DexFile.finalize() AssertionError。
     */
    public static void retainRetiredModuleHandle(LoadedModuleHandle handle) {
        if (handle == null) {
            return;
        }
        try {
            retainRetiredClassLoader(handle.getClassLoader());
        } catch (Throwable ignored) {
        }
    }

    public static void retainRetiredClassLoader(ClassLoader classLoader) {
        if (classLoader == null) {
            return;
        }
        synchronized (RETIRED_LOADERS_LOCK) {
            Iterator<ClassLoader> it = RETIRED_LOADERS.iterator();
            while (it.hasNext()) {
                if (it.next() == classLoader) {
                    it.remove();
                    break;
                }
            }
            while (RETIRED_LOADERS.size() >= MAX_RETIRED_LOADERS) {
                RETIRED_LOADERS.pollFirst();
            }
            RETIRED_LOADERS.offerLast(classLoader);
        }
    }

    public static int getRetiredLoaderCountForTests() {
        synchronized (RETIRED_LOADERS_LOCK) {
            return RETIRED_LOADERS.size();
        }
    }

    public static boolean containsRetiredLoaderForTests(ClassLoader classLoader) {
        if (classLoader == null) {
            return false;
        }
        synchronized (RETIRED_LOADERS_LOCK) {
            for (ClassLoader cl : RETIRED_LOADERS) {
                if (cl == classLoader) {
                    return true;
                }
            }
            return false;
        }
    }

    public static void clearRetiredLoadersForTests() {
        synchronized (RETIRED_LOADERS_LOCK) {
            RETIRED_LOADERS.clear();
        }
    }
}
