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
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/**
 * 壳层插件宿主运行时防护类：
 * 1. 按当前活跃扩展动态维护 PluginHostService 前台服务类型并集，插件销毁时立即降级清除
 *    残留的 CAMERA / MICROPHONE 等高权限类型位，避免后续插件被 Android 14+ 拒绝；
 * 2. 兜底所有 startForegroundService() 进入路径，避免其他非前台 delegate 存在时漏调 startForeground
 *    引发 5 秒 ForegroundServiceDidNotStartInTimeException；
 * 3. 处理 Android 15+ dataSync 前台服务 onTimeout 回调；
 * 4. 为 PluginHostActivity 注册插件热卸载监听，卸载时自动 finish 防止僵尸页面与 ClassLoader 泄漏。
 */
public final class PluginHostRuntimeGuard {
    public static final int MANIFEST_FGS_MASK = 0xdb;
    public static final int FGS_DATA_SYNC = 0x01;
    public static final int FGS_MEDIA_PLAYBACK = 0x02;
    public static final int FGS_LOCATION = 0x08;
    public static final int FGS_CAMERA = 0x40;
    public static final int FGS_MICROPHONE = 0x80;
    public static final int TRANSIENT_GUARD_NOTIF_ID = 0x5a4b5001;
    private static final String TRANSIENT_CHANNEL_ID = "zcplay_plugin_service_guard";
    private static final String TAG = "ZCarPlayShell";

    /**
     * 纯逻辑前台服务类型追踪器（独立可测，不依赖 Android 运行时）。
     */
    public static final class FgsTracker {
        public static final class Entry {
            public final String extId;
            public final int notifId;
            public final Object notification;
            public final int ownMask;

            public Entry(String extId, int notifId, Object notification, int ownMask) {
                this.extId = extId;
                this.notifId = notifId;
                this.notification = notification;
                this.ownMask = ownMask;
            }
        }

        public static final class RemoveResult {
            public final boolean stopForeground;
            public final Entry refreshEntry;
            public final int combinedMask;

            public RemoveResult(boolean stopForeground, Entry refreshEntry, int combinedMask) {
                this.stopForeground = stopForeground;
                this.refreshEntry = refreshEntry;
                this.combinedMask = combinedMask;
            }
        }

        private final LinkedHashMap<String, Entry> activeByExt = new LinkedHashMap<>();
        private final HashMap<Integer, String> notifIdToExt = new HashMap<>();
        private String currentDispatchExtId;
        private boolean fgSatisfiedInCurrentCommand;
        private int lastAppliedMask;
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

        public static String knownExtForNotifId(int notifId) {
            if (notifId == 0x5a4b4253) {
                return "blind_spot_assist";
            }
            if (notifId == 0x5a4b4301) {
                return "secondary_cast";
            }
            if (notifId == 0xa080) {
                return "airplay_cinema";
            }
            return null;
        }

        public synchronized void beginStartCommand(String extId) {
            this.currentDispatchExtId = (extId != null && !extId.isEmpty()) ? extId : null;
            this.fgSatisfiedInCurrentCommand = false;
        }

        public synchronized void endStartCommand() {
            this.currentDispatchExtId = null;
        }

        public synchronized boolean needsTransientForegroundGuard(boolean isForegroundStart) {
            return isForegroundStart && !fgSatisfiedInCurrentCommand && activeByExt.isEmpty();
        }

        public synchronized Entry activeEntryForRefreshIfNeeded(boolean isForegroundStart) {
            if (!isForegroundStart || fgSatisfiedInCurrentCommand || activeByExt.isEmpty()) {
                return null;
            }
            Entry last = null;
            for (Entry e : activeByExt.values()) {
                last = e;
            }
            return last;
        }

        public synchronized void markCommandForegroundSatisfied() {
            this.fgSatisfiedInCurrentCommand = true;
        }

        public synchronized String resolveOwnerExtId(int notifId) {
            if (currentDispatchExtId != null && !currentDispatchExtId.isEmpty()) {
                return currentDispatchExtId;
            }
            String known = knownExtForNotifId(notifId);
            if (known != null) {
                return known;
            }
            String mapped = notifIdToExt.get(notifId);
            if (mapped != null) {
                return mapped;
            }
            return "notif:" + notifId;
        }

        public synchronized int sanitizeOwnMask(String extId, int requestedType) {
            int clean = Math.max(0, requestedType) & MANIFEST_FGS_MASK;
            int allowed = allowedMaskForExtension(extId);
            int own = clean & allowed;
            if (own == 0) {
                own = FGS_DATA_SYNC;
            }
            return own;
        }

        public synchronized int previewCombinedMask(String extId, int ownMask) {
            int combined = ownMask;
            for (Map.Entry<String, Entry> e : activeByExt.entrySet()) {
                if (!e.getKey().equals(extId)) {
                    combined |= e.getValue().ownMask;
                }
            }
            return (combined & MANIFEST_FGS_MASK) == 0 ? FGS_DATA_SYNC : (combined & MANIFEST_FGS_MASK);
        }

        public synchronized void commitStart(String extId, int notifId, Object notification, int ownMask, int combinedMask) {
            this.fgSatisfiedInCurrentCommand = true;
            this.inForeground = true;
            this.lastAppliedMask = combinedMask;
            if (notifId == TRANSIENT_GUARD_NOTIF_ID) {
                return;
            }
            Entry old = activeByExt.remove(extId);
            if (old != null) {
                notifIdToExt.remove(old.notifId);
            }
            activeByExt.put(extId, new Entry(extId, notifId, notification, ownMask));
            notifIdToExt.put(notifId, extId);
        }

        public synchronized void markTransientSatisfiedAndStopped() {
            this.fgSatisfiedInCurrentCommand = true;
            if (activeByExt.isEmpty()) {
                this.inForeground = false;
                this.lastAppliedMask = 0;
            }
        }

        public synchronized RemoveResult removeExtension(String extId) {
            if (extId == null) {
                return new RemoveResult(false, null, lastAppliedMask);
            }
            Entry removed = activeByExt.remove(extId);
            if (removed == null) {
                return new RemoveResult(false, null, lastAppliedMask);
            }
            notifIdToExt.remove(removed.notifId);
            if (activeByExt.isEmpty()) {
                this.inForeground = false;
                this.lastAppliedMask = 0;
                return new RemoveResult(true, null, 0);
            }
            int combined = 0;
            Entry lastEntry = null;
            for (Entry e : activeByExt.values()) {
                combined |= e.ownMask;
                lastEntry = e;
            }
            combined &= MANIFEST_FGS_MASK;
            if (combined == 0) {
                combined = FGS_DATA_SYNC;
            }
            if (combined != lastAppliedMask && lastEntry != null) {
                this.lastAppliedMask = combined;
                return new RemoveResult(false, lastEntry, combined);
            }
            return new RemoveResult(false, null, combined);
        }

        public synchronized void clearAll() {
            activeByExt.clear();
            notifIdToExt.clear();
            currentDispatchExtId = null;
            fgSatisfiedInCurrentCommand = false;
            lastAppliedMask = 0;
            inForeground = false;
        }

        public synchronized int getActiveCombinedMask() {
            return lastAppliedMask;
        }

        public synchronized boolean isInForeground() {
            return inForeground;
        }
    }

    private final FgsTracker tracker = new FgsTracker();

    public void beginStartCommand(String extId) {
        tracker.beginStartCommand(extId);
    }

    public void endStartCommand() {
        tracker.endStartCommand();
    }

    public void onStartForeground3(PluginHostService service, int id, Notification notification, int requestedType) {
        if (id == TRANSIENT_GUARD_NOTIF_ID) {
            int clean = (Math.max(0, requestedType) & MANIFEST_FGS_MASK);
            if (clean == 0) {
                clean = FGS_DATA_SYNC;
            }
            service.callSuperStartForeground(id, notification, clean);
            tracker.commitStart("__guard__", id, notification, clean, clean);
            return;
        }
        String extId = tracker.resolveOwnerExtId(id);
        int ownMask = tracker.sanitizeOwnMask(extId, requestedType);
        int combined = tracker.previewCombinedMask(extId, ownMask);
        // 允许上层 SecurityException 正常抛出以触发插件自带的 DATA_SYNC 降级重试
        service.callSuperStartForeground(id, notification, combined);
        tracker.commitStart(extId, id, notification, ownMask, combined);
    }

    public void onStartForeground2(PluginHostService service, int id, Notification notification) {
        if (id == TRANSIENT_GUARD_NOTIF_ID) {
            service.callSuperStartForeground2(id, notification);
            tracker.commitStart("__guard__", id, notification, FGS_DATA_SYNC, FGS_DATA_SYNC);
            return;
        }
        String extId = tracker.resolveOwnerExtId(id);
        int ownMask = FGS_DATA_SYNC;
        int combined = tracker.previewCombinedMask(extId, ownMask);
        if (Build.VERSION.SDK_INT >= 29) {
            service.callSuperStartForeground(id, notification, combined);
        } else {
            service.callSuperStartForeground2(id, notification);
        }
        tracker.commitStart(extId, id, notification, ownMask, combined);
    }

    public void onDelegateDestroyed(PluginHostService service, String extId) {
        FgsTracker.RemoveResult res = tracker.removeExtension(extId);
        if (res.stopForeground) {
            try {
                service.callSuperStopForeground(1);
            } catch (Throwable ignored) {
            }
            return;
        }
        if (res.refreshEntry != null && res.refreshEntry.notification instanceof Notification) {
            try {
                Notification notif = (Notification) res.refreshEntry.notification;
                if (Build.VERSION.SDK_INT >= 29) {
                    service.callSuperStartForeground(res.refreshEntry.notifId, notif, res.combinedMask);
                } else {
                    service.callSuperStartForeground2(res.refreshEntry.notifId, notif);
                }
            } catch (Throwable ignored) {
            }
        }
    }

    public void satisfyTransientForegroundIfNeeded(PluginHostService service, boolean isForegroundStart) {
        if (!isForegroundStart || Build.VERSION.SDK_INT < 26) {
            return;
        }
        FgsTracker.Entry active = tracker.activeEntryForRefreshIfNeeded(isForegroundStart);
        if (active != null && active.notification instanceof Notification) {
            try {
                Notification notif = (Notification) active.notification;
                int mask = tracker.getActiveCombinedMask();
                if (mask == 0) {
                    mask = FGS_DATA_SYNC;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    service.callSuperStartForeground(active.notifId, notif, mask);
                } else {
                    service.callSuperStartForeground2(active.notifId, notif);
                }
                tracker.markCommandForegroundSatisfied();
            } catch (Throwable ignored) {
            }
            return;
        }
        if (!tracker.needsTransientForegroundGuard(isForegroundStart)) {
            return;
        }
        try {
            NotificationManager nm = service.getSystemService(NotificationManager.class);
            if (nm != null && nm.getNotificationChannel(TRANSIENT_CHANNEL_ID) == null) {
                NotificationChannel ch = new NotificationChannel(
                        TRANSIENT_CHANNEL_ID, "ZCarPlay Plugin Service", NotificationManager.IMPORTANCE_MIN);
                ch.setShowBadge(false);
                ch.setSound(null, null);
                nm.createNotificationChannel(ch);
            }
            int icon = 0x1080080;
            ApplicationInfo ai = service.getApplicationInfo();
            if (ai != null && ai.icon != 0) {
                icon = ai.icon;
            }
            Notification notif = new Notification.Builder(service, TRANSIENT_CHANNEL_ID)
                    .setContentTitle("ZCarPlay")
                    .setSmallIcon(icon)
                    .setOngoing(false)
                    .build();
            if (Build.VERSION.SDK_INT >= 29) {
                service.callSuperStartForeground(TRANSIENT_GUARD_NOTIF_ID, notif, FGS_DATA_SYNC);
            } else {
                service.callSuperStartForeground2(TRANSIENT_GUARD_NOTIF_ID, notif);
            }
            service.callSuperStopForeground(1);
            tracker.markTransientSatisfiedAndStopped();
        } catch (Throwable ignored) {
        }
    }

    public void onFgsTimeout(PluginHostService service, int startId, int fgsType) {
        Log.w(TAG, "PluginHostService onTimeout startId=" + startId + " fgsType=" + fgsType);
        tracker.clearAll();
        try {
            service.callSuperStopForeground(1);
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
}
