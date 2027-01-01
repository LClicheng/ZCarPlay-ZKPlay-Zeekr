package com.freeplay.analytics;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * FreePlay 埋点与诊断日志总控入口（标准用户态兼容）：
 * 1. 冷启动初始化：后台预热标准用户态设备/车型画像、注册全局崩溃捕获、网络恢复补传、延迟 4 秒上报 startup_baseline；
 * 2. CarPlay 会话全生命周期埋点：通过宿主公共 SDK ProtocolHook 无感监听 device_info / active / video_ready / ended / transport_error，
 *    自动记录连接耗时、首帧耗时、投屏时长与传输异常（严格不上传用户设备人名）；
 * 3. 诊断日志自动随行上报：自动采集已加载扩展清单、宿主 logs/diplay.log 脱敏尾部、上次崩溃记录 logs/last-crash.txt、
 *    Android 11+ 自有进程历史退出原因，在退后台/会话结束/异常时打包上报至 FreePlay 日志服务器。
 */
public final class FreePlayAnalytics {
    private static final String PREF_STATE = "fp_analytics_state";
    private static final String KEY_LAUNCH_COUNT = "launch_count";
    private static final String KEY_LAST_CRASH_MTIME = "last_crash_mtime";
    private static final String HOOK_EXT_ID = "freeplay.analytics.observer";
    private static final int MAX_LOG_TAIL_LINES = 140;
    private static final int MAX_LOGCAT_LINES = 60;
    private static final int MAX_SESSION_BREADCRUMBS = 24;
    private static final long STARTUP_BASELINE_DELAY_MS = 4_000L;
    private static final long TEARDOWN_RACE_WINDOW_MS = 3_000L;

    private static final AtomicBoolean INITIALIZED = new AtomicBoolean(false);
    private static final AtomicBoolean BASELINE_QUEUED = new AtomicBoolean(false);
    private static final AtomicInteger LIVE_ACTIVITIES = new AtomicInteger(0);
    private static final AtomicInteger SESSION_CONNECTED_COUNT = new AtomicInteger(0);
    private static final AtomicInteger SESSION_ERROR_COUNT = new AtomicInteger(0);
    private static final Object SESSION_STATS_LOCK = new Object();
    private static final ArrayDeque<String> SESSION_BREADCRUMBS = new ArrayDeque<String>(MAX_SESSION_BREADCRUMBS + 2);

    private static volatile Context appContext;
    private static volatile long processStartElapsedMs;
    private static volatile long currentSessionStartMs;
    private static volatile long currentSessionActiveMs;
    private static volatile boolean currentSessionFirstFrameReported;
    private static volatile long lastNormalEndElapsedMs;
    private static volatile long lastTransportErrorClosedSessionElapsedMs;
    private static volatile long totalConnectedDurationSec;
    private static volatile String lastPeerModel = "";
    private static volatile String lastSessionState = "idle";
    private static volatile String lastTransportError = "";
    private static volatile long lastUsageFlushMs;

    private FreePlayAnalytics() {
    }

    private static final class FeedbackPayloadBuilder implements TelemetryQueueClient.FeedbackPayloadSupplier {
        private final Context app;
        private final JSONObject sanitizedFeedback;
        private final boolean includeDiagnostics;

        FeedbackPayloadBuilder(Context app, JSONObject sanitizedFeedback, boolean includeDiagnostics) {
            this.app = app;
            this.sanitizedFeedback = sanitizedFeedback;
            this.includeDiagnostics = includeDiagnostics;
        }

        @Override
        public JSONObject fpBuildFeedbackPayload() {
            return fpAssembleFeedbackPayload(app, sanitizedFeedback, includeDiagnostics);
        }
    }

    private static final class FeedbackErrorDeliver implements Runnable {
        private final TelemetryQueueClient.FeedbackSubmitCallback callback;
        private final int statusCode;
        private final String message;

        FeedbackErrorDeliver(TelemetryQueueClient.FeedbackSubmitCallback callback, int statusCode, String message) {
            this.callback = callback;
            this.statusCode = statusCode;
            this.message = message;
        }

        @Override
        public void run() {
            if (callback != null) {
                try {
                    callback.fpOnFeedbackResult(statusCode, message);
                } catch (Throwable ignored) {
                }
            }
        }
    }

    /** 提交应用内意见反馈（走 FreePlay 专属域名与四级优选加速链路，不阻塞主线程）。 */
    public static void fpSubmitFeedbackAsync(
            Context context,
            List<String> tags,
            String content,
            String contact,
            boolean includeDiagnostics,
            TelemetryQueueClient.FeedbackSubmitCallback callback) {
        if (context == null || !AnalyticsConfig.fpIsEnabled()) {
            fpPostFeedbackError(callback, -2, "当前版本未启用反馈通道");
            return;
        }
        JSONObject sanitized = AnalyticsPolicy.fpSanitizeFeedback(
                tags, content, contact, includeDiagnostics, AnalyticsConfig.API_KEY);
        if (sanitized == null) {
            fpPostFeedbackError(callback, -2, "请至少选择一个问题分类或填写反馈说明");
            return;
        }
        Context app = context.getApplicationContext();
        fpBootstrap(app);
        TelemetryQueueClient.fpInstance().fpSubmitFeedbackAsync(
                new FeedbackPayloadBuilder(app, sanitized, includeDiagnostics),
                callback);
    }

    private static void fpPostFeedbackError(
            TelemetryQueueClient.FeedbackSubmitCallback callback,
            int statusCode,
            String message) {
        if (callback == null) {
            return;
        }
        try {
            new Handler(Looper.getMainLooper()).post(new FeedbackErrorDeliver(callback, statusCode, message));
        } catch (Throwable ignored) {
        }
    }

    private static JSONObject fpAssembleFeedbackPayload(
            Context app,
            JSONObject sanitizedFeedback,
            boolean includeDiagnostics) {
        String reason = AnalyticsPolicy.fpBuildFeedbackReason(sanitizedFeedback);
        JSONObject root;
        if (includeDiagnostics) {
            root = fpAssemblePayload(app, "feedback", reason, false, "", false);
        } else {
            root = fpBuildMinimalFeedbackPayload(app, reason);
        }
        try {
            root.put("feedback", sanitizedFeedback);
        } catch (Throwable ignored) {
        }
        return root;
    }

    /** 用户取消勾选“附带诊断日志”时，仅发送最小必要元信息与匿名标识，不附带 VIN、权限与日志。 */
    private static JSONObject fpBuildMinimalFeedbackPayload(Context app, String reason) {
        JSONObject root = new JSONObject();
        try {
            root.put("app_id", AnalyticsConfig.APP_ID);
            root.put("app_name", AnalyticsConfig.APP_DISPLAY_NAME);
            root.put("package_name", app.getPackageName());
            String verName = "1.0";
            long verCode = 0L;
            try {
                PackageInfo pi = app.getPackageManager().getPackageInfo(app.getPackageName(), 0);
                if (pi != null) {
                    if (pi.versionName != null) {
                        verName = pi.versionName;
                    }
                    verCode = Build.VERSION.SDK_INT >= 28 ? pi.getLongVersionCode() : pi.versionCode;
                }
            } catch (Throwable ignored) {
            }
            root.put("version_name", verName);
            root.put("version_code", verCode);
            root.put("event_type", "feedback");
            root.put("reason", AnalyticsPolicy.fpScrubSensitive(
                    AnalyticsPolicy.fpTrimUtf8Bytes(reason == null ? "用户意见反馈" : reason, 240),
                    AnalyticsConfig.API_KEY));
            root.put("has_error", false);
            root.put("client_time", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date()));

            String installId = DeviceProfileCollector.fpGetInstallId(app);
            String[] anonId = AnalyticsPolicy.fpResolveVehicleId("", "", "", installId);
            JSONObject vehicle = new JSONObject();
            vehicle.put("vehicle_id", anonId[0]);
            vehicle.put("vehicle_id_source", anonId[1]);
            vehicle.put("vehicle_slug", AnalyticsPolicy.fpSanitizeSlug(Build.MODEL, "unknown_vehicle", 64));
            vehicle.put("display_label", Build.MODEL == null ? "未知设备" : Build.MODEL);
            vehicle.put("install_id", installId);
            vehicle.put("model", Build.MODEL == null ? "" : Build.MODEL);
            vehicle.put("android_release", Build.VERSION.RELEASE == null ? "" : Build.VERSION.RELEASE);
            vehicle.put("sdk_int", Build.VERSION.SDK_INT);
            vehicle.put("aosp_privileged_mode", false);
            root.put("vehicle", vehicle);
        } catch (Throwable ignored) {
        }
        return root;
    }

    /** 记录内置扩展热开关切换事件，便于定位扩展卸载/热重载耗时与异常。 */
    public static void fpReportExtensionToggle(
            Context context,
            String extId,
            boolean targetEnabled,
            boolean hotOk,
            long elapsedMs) {
        if (context == null || !AnalyticsConfig.fpIsEnabled()) {
            return;
        }
        try {
            Context app = context.getApplicationContext();
            fpBootstrap(app);
            String safeId = extId == null ? "unknown" : extId.trim();
            String action = targetEnabled ? "启用" : "禁用";
            String reason = "扩展开关: " + safeId + " -> " + action
                    + " (hot=" + hotOk + ", " + Math.max(0L, elapsedMs) + "ms)";
            fpRecordBreadcrumb("ext=" + safeId + "->" + (targetEnabled ? "on" : "off")
                    + " hot=" + hotOk + " " + Math.max(0L, elapsedMs) + "ms");
            String throttleKey = "ext_toggle:" + safeId + ":" + targetEnabled;
            TelemetryQueueClient.fpInstance().fpEnqueueAsync(
                    "extension_toggle",
                    reason,
                    !hotOk,
                    hotOk ? "" : ("热切换未立即生效: " + safeId + " -> " + action),
                    throttleKey,
                    3_000L);
        } catch (Throwable ignored) {
        }
    }

    /** 由主界面冷启动阶段调用，幂等防重入，不阻塞主线程。 */
    public static void fpBootstrap(Context context) {
        if (context == null || !AnalyticsConfig.fpIsEnabled()) {
            return;
        }
        final Context app = context.getApplicationContext();
        appContext = app;
        if (!INITIALIZED.compareAndSet(false, true)) {
            TelemetryQueueClient.fpInstance().fpFlushAsync(false);
            return;
        }
        processStartElapsedMs = SystemClock.elapsedRealtime();

        try {
            SharedPreferences sp = app.getSharedPreferences(PREF_STATE, Context.MODE_PRIVATE);
            int launches = sp.getInt(KEY_LAUNCH_COUNT, 0) + 1;
            sp.edit().putInt(KEY_LAUNCH_COUNT, launches).apply();
        } catch (Throwable ignored) {
        }

        DeviceProfileCollector.fpWarmUpAsync(app);
        TelemetryQueueClient.fpInstance().fpInit(app, new TelemetryQueueClient.SnapshotFactory() {
            @Override
            public JSONObject fpBuildPayload(
                    String eventType,
                    String reason,
                    boolean hasError,
                    String errorDetail,
                    boolean crashFastPath) {
                return fpAssemblePayload(app, eventType, reason, hasError, errorDetail, crashFastPath);
            }
        });

        fpRegisterSessionProtocolHook();
        fpRegisterLifecycleCallbacks(app);

        // 等待内置 10 个扩展挂载完毕后再上报冷启动基线与历史崩溃（落盘确认后再推进崩溃文件游标）
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                if (!BASELINE_QUEUED.compareAndSet(false, true)) {
                    return;
                }
                final long[] crashMtimeHolder = new long[1];
                String prevCrash = fpPeekUnreportedCrashFile(app, crashMtimeHolder);
                boolean hasPrevCrash = !prevCrash.isEmpty();
                Runnable commitCursor = hasPrevCrash && crashMtimeHolder[0] > 0L
                        ? new Runnable() {
                            @Override
                            public void run() {
                                fpCommitCrashReportedMtime(app, crashMtimeHolder[0]);
                            }
                        }
                        : null;
                TelemetryQueueClient.fpInstance().fpEnqueueAsync(
                        "startup_baseline",
                        hasPrevCrash ? "冷启动基线（含上次崩溃记录）" : "应用冷启动基线",
                        hasPrevCrash,
                        prevCrash,
                        null,
                        0L,
                        commitCursor);
            }
        }, STARTUP_BASELINE_DELAY_MS);
    }

    /** 通过反射向宿主公共 SDK PluginRegistry 注册 ProtocolHook，零侵入接收 CarPlay 会话生命周期事件。 */
    private static void fpRegisterSessionProtocolHook() {
        try {
            Class<?> registryCls = Class.forName("com.zcplay.plugin.sdk.PluginRegistry");
            Class<?> hookIface = Class.forName("com.zcplay.plugin.sdk.ProtocolHook");
            Field instField = registryCls.getField("INSTANCE");
            Object registry = instField.get(null);
            if (registry == null) {
                return;
            }
            Object proxy = Proxy.newProxyInstance(
                    hookIface.getClassLoader(),
                    new Class<?>[] { hookIface },
                    new InvocationHandler() {
                        @Override
                        public Object invoke(Object proxyObj, Method method, Object[] args) {
                            String name = method.getName();
                            if ("getExtensionId".equals(name)) {
                                return HOOK_EXT_ID;
                            }
                            if ("onSessionEvent".equals(name) && args != null && args.length == 1 && args[0] != null) {
                                fpHandleSessionEvent(args[0]);
                                return null;
                            }
                            if ("patchAirPlayInfoPlist".equals(name)) {
                                return null;
                            }
                            if ("toString".equals(name)) {
                                return "FreePlayAnalyticsProtocolHook";
                            }
                            if ("hashCode".equals(name)) {
                                return Integer.valueOf(System.identityHashCode(proxyObj));
                            }
                            if ("equals".equals(name)) {
                                return Boolean.valueOf(args != null && args.length == 1 && proxyObj == args[0]);
                            }
                            return null;
                        }
                    });
            Method registerMethod = registryCls.getMethod("registerProtocolHook", hookIface);
            registerMethod.invoke(registry, proxy);
        } catch (Throwable ignored) {
        }
    }

    private static void fpHandleSessionEvent(Object eventObj) {
        try {
            String state = fpInvokeStringGetter(eventObj, "getState");
            String detail = fpInvokeStringGetter(eventObj, "getDetail");
            // 严禁读取或上传 event.getDeviceName()（包含用户 iPhone 个人昵称）
            if (state.isEmpty()) {
                return;
            }
            long now = SystemClock.elapsedRealtime();
            lastSessionState = state;
            if ("device_info".equals(state)) {
                if (!detail.isEmpty()) {
                    lastPeerModel = AnalyticsPolicy.fpTrimUtf8Bytes(detail, 64);
                }
                synchronized (SESSION_STATS_LOCK) {
                    if (currentSessionStartMs == 0L) {
                        currentSessionStartMs = now;
                    }
                }
                fpRecordBreadcrumb("device_info" + (lastPeerModel.isEmpty() ? "" : (" model=" + lastPeerModel)));
            } else if ("active".equals(state)) {
                synchronized (SESSION_STATS_LOCK) {
                    if (currentSessionActiveMs > 0L) {
                        totalConnectedDurationSec += Math.max(0L, (now - currentSessionActiveMs) / 1000L);
                    }
                    currentSessionActiveMs = now;
                    currentSessionFirstFrameReported = false;
                    lastNormalEndElapsedMs = 0L;
                    lastTransportErrorClosedSessionElapsedMs = 0L;
                    if (currentSessionStartMs == 0L) {
                        currentSessionStartMs = now;
                    }
                }
                int count = SESSION_CONNECTED_COUNT.incrementAndGet();
                fpRecordBreadcrumb("active #" + count + (lastPeerModel.isEmpty() ? "" : (" " + lastPeerModel)));
            } else if ("video_ready".equals(state)) {
                long activeMs;
                boolean shouldReport;
                synchronized (SESSION_STATS_LOCK) {
                    activeMs = currentSessionActiveMs;
                    shouldReport = activeMs > 0L && !currentSessionFirstFrameReported;
                    if (shouldReport) {
                        currentSessionFirstFrameReported = true;
                    }
                }
                if (!shouldReport) {
                    fpRecordBreadcrumb("video_ready(resume)");
                    return;
                }
                long firstFrameMs = Math.max(0L, now - activeMs);
                fpRecordBreadcrumb("video_ready firstFrame=" + firstFrameMs + "ms"
                        + (lastPeerModel.isEmpty() ? "" : (" " + lastPeerModel)));
                String reason = "CarPlay 首帧就绪"
                        + (lastPeerModel.isEmpty() ? "" : (" (" + lastPeerModel + ")"))
                        + " 耗时=" + firstFrameMs + "ms";
                TelemetryQueueClient.fpInstance().fpEnqueueAsync(
                        "carplay_connected",
                        reason,
                        false,
                        "",
                        "carplay_connected",
                        60_000L);
            } else if ("ended".equals(state)) {
                long durSec = 0L;
                boolean wasActive;
                boolean hadFirstFrame;
                boolean skipDuplicateAfterError = false;
                synchronized (SESSION_STATS_LOCK) {
                    wasActive = currentSessionActiveMs > 0L;
                    hadFirstFrame = currentSessionFirstFrameReported;
                    if (!wasActive
                            && lastTransportErrorClosedSessionElapsedMs > 0L
                            && now >= lastTransportErrorClosedSessionElapsedMs
                            && (now - lastTransportErrorClosedSessionElapsedMs) <= TEARDOWN_RACE_WINDOW_MS) {
                        lastTransportErrorClosedSessionElapsedMs = 0L;
                        skipDuplicateAfterError = true;
                    } else if (wasActive) {
                        durSec = Math.max(0L, (now - currentSessionActiveMs) / 1000L);
                        totalConnectedDurationSec += durSec;
                        lastNormalEndElapsedMs = now;
                    }
                    currentSessionActiveMs = 0L;
                    currentSessionStartMs = 0L;
                    currentSessionFirstFrameReported = false;
                }
                if (skipDuplicateAfterError) {
                    return;
                }
                String endedPeerModel = lastPeerModel;
                lastPeerModel = "";
                fpRecordBreadcrumb("ended dur=" + durSec + "s frame=" + hadFirstFrame
                        + (endedPeerModel.isEmpty() ? "" : (" " + endedPeerModel)));
                if (!wasActive || durSec <= 0L) {
                    return;
                }
                String reason = "CarPlay 会话结束（持续 " + durSec + "s"
                        + (endedPeerModel.isEmpty() ? "" : (", " + endedPeerModel)) + "）";
                TelemetryQueueClient.fpInstance().fpEnqueueAsync(
                        "carplay_session_end",
                        reason,
                        false,
                        "",
                        "carplay_session_end",
                        30_000L);
            } else if ("transport_error".equals(state)) {
                String safeErr = AnalyticsPolicy.fpScrubSensitive(
                        AnalyticsPolicy.fpTrimUtf8Bytes(detail, 512), AnalyticsConfig.API_KEY);
                boolean wasActive;
                boolean hadFirstFrame;
                long durSec = 0L;
                String suppressedTag = null;
                synchronized (SESSION_STATS_LOCK) {
                    wasActive = currentSessionActiveMs > 0L;
                    hadFirstFrame = currentSessionFirstFrameReported;
                    if (wasActive) {
                        durSec = Math.max(0L, (now - currentSessionActiveMs) / 1000L);
                        totalConnectedDurationSec += durSec;
                        lastTransportErrorClosedSessionElapsedMs = now;
                    } else {
                        suppressedTag = fpClassifyNonActiveTransportError(safeErr, now, lastNormalEndElapsedMs);
                    }
                    currentSessionActiveMs = 0L;
                    currentSessionStartMs = 0L;
                    currentSessionFirstFrameReported = false;
                }
                if (suppressedTag != null) {
                    lastSessionState = "idle_socket_closed".equals(suppressedTag) ? "idle" : "ended";
                    fpRecordBreadcrumb(suppressedTag);
                    return;
                }
                SESSION_ERROR_COUNT.incrementAndGet();
                lastTransportError = safeErr;
                String errPeerModel = lastPeerModel;
                lastPeerModel = "";
                String errSummary = safeErr.isEmpty() ? "unknown" : AnalyticsPolicy.fpTrimUtf8Bytes(safeErr, 140);
                if (wasActive) {
                    fpRecordBreadcrumb("transport_error: " + errSummary + " dur=" + durSec + "s frame=" + hadFirstFrame
                            + (errPeerModel.isEmpty() ? "" : (" " + errPeerModel)));
                } else {
                    fpRecordBreadcrumb("transport_error: " + errSummary);
                }
                TelemetryQueueClient.fpInstance().fpEnqueueAsync(
                        "carplay_error",
                        "CarPlay 传输异常: " + (safeErr.isEmpty() ? "unknown" : AnalyticsPolicy.fpTrimUtf8Bytes(safeErr, 120)),
                        true,
                        safeErr,
                        "carplay_error:" + AnalyticsPolicy.fpTrimUtf8Bytes(safeErr, 48),
                        AnalyticsPolicy.ERROR_THROTTLE_WINDOW_MS);
            } else {
                String safeDetail = detail.isEmpty() ? "" : (" " + AnalyticsPolicy.fpScrubSensitive(
                        AnalyticsPolicy.fpTrimUtf8Bytes(detail, 120), AnalyticsConfig.API_KEY));
                fpRecordBreadcrumb("state=" + state + safeDetail);
            }
        } catch (Throwable ignored) {
        }
    }

    /** 判断错误摘要是否为底层断连导致的 Socket closed 尾随异常。 */
    public static boolean fpIsSocketClosedError(String msg) {
        return msg != null && "socket closed".equalsIgnoreCase(msg.trim());
    }

    /** 判断错误摘要是否为有线 USB NCM 拔线/关闭导致的预期断连异常。 */
    public static boolean fpIsWiredDisconnectError(String msg) {
        if (msg == null) {
            return false;
        }
        String lower = msg.trim().toLowerCase(Locale.US);
        return lower.startsWith("android could not queue the ncm read request")
                || lower.startsWith("android could not initialize the ncm read request")
                || lower.startsWith("android returned no ncm read request")
                || lower.startsWith("ncm bridge is closed")
                || lower.startsWith("ncm read failed");
    }

    /**
     * 对无活跃 CarPlay 会话时的 transport_error 做分类去重：
     * - 正常结束 3 秒窗口内的 Socket closed -> "teardown_socket_closed"
     * - 正常结束 3 秒窗口内的有线 NCM 断连 -> "teardown_usb_disconnect"
     * - 无活跃会话的空闲监听 Socket closed -> "idle_socket_closed"
     * - 其他真实异常返回 null，正常记录 carplay_error。
     */
    public static String fpClassifyNonActiveTransportError(
            String safeErr,
            long nowElapsedMs,
            long lastNormalEndMs) {
        boolean inTeardownWindow = lastNormalEndMs > 0L
                && nowElapsedMs >= lastNormalEndMs
                && (nowElapsedMs - lastNormalEndMs) <= TEARDOWN_RACE_WINDOW_MS;
        if (inTeardownWindow && fpIsSocketClosedError(safeErr)) {
            return "teardown_socket_closed";
        }
        if (inTeardownWindow && fpIsWiredDisconnectError(safeErr)) {
            return "teardown_usb_disconnect";
        }
        if (fpIsSocketClosedError(safeErr)) {
            return "idle_socket_closed";
        }
        return null;
    }

    private static void fpRegisterLifecycleCallbacks(Context app) {
        if (!(app instanceof Application)) {
            return;
        }
        ((Application) app).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            }

            @Override
            public void onActivityStarted(Activity activity) {
                LIVE_ACTIVITIES.incrementAndGet();
            }

            @Override
            public void onActivityResumed(Activity activity) {
            }

            @Override
            public void onActivityPaused(Activity activity) {
            }

            @Override
            public void onActivityStopped(Activity activity) {
                int remaining = LIVE_ACTIVITIES.decrementAndGet();
                if (remaining <= 0) {
                    LIVE_ACTIVITIES.set(0);
                    fpMaybeReportBackgroundSummary();
                }
            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            }

            @Override
            public void onActivityDestroyed(Activity activity) {
            }
        });
    }

    private static void fpMaybeReportBackgroundSummary() {
        long now = SystemClock.elapsedRealtime();
        // 至少运行超过 45 秒且距离上次退后台汇总超过 10 分钟才报一次轻量使用汇总
        if ((now - processStartElapsedMs) < 45_000L) {
            return;
        }
        if (lastUsageFlushMs > 0L && (now - lastUsageFlushMs) < 600_000L) {
            TelemetryQueueClient.fpInstance().fpFlushAsync(false);
            return;
        }
        lastUsageFlushMs = now;
        long uptimeSec = Math.max(0L, (now - processStartElapsedMs) / 1000L);
        String reason = "进程退后台汇总（运行 " + uptimeSec + "s，连接 " + SESSION_CONNECTED_COUNT.get() + " 次）";
        TelemetryQueueClient.fpInstance().fpEnqueueAsync(
                "usage_summary",
                reason,
                false,
                "",
                "usage_summary",
                600_000L);
    }

    private static JSONObject fpAssemblePayload(
            Context app,
            String eventType,
            String reason,
            boolean hasError,
            String errorDetail,
            boolean crashFastPath) {
        JSONObject root = new JSONObject();
        try {
            root.put("app_id", AnalyticsConfig.APP_ID);
            root.put("app_name", AnalyticsConfig.APP_DISPLAY_NAME);
            root.put("package_name", app.getPackageName());
            String verName = "1.0";
            long verCode = 0L;
            try {
                PackageInfo pi = app.getPackageManager().getPackageInfo(app.getPackageName(), 0);
                if (pi != null) {
                    if (pi.versionName != null) {
                        verName = pi.versionName;
                    }
                    verCode = Build.VERSION.SDK_INT >= 28 ? pi.getLongVersionCode() : pi.versionCode;
                }
            } catch (Throwable ignored) {
            }
            root.put("version_name", verName);
            root.put("version_code", verCode);
            root.put("event_type", eventType == null ? "manual" : eventType);
            root.put("reason", AnalyticsPolicy.fpScrubSensitive(
                    AnalyticsPolicy.fpTrimUtf8Bytes(reason == null ? "" : reason, 240), AnalyticsConfig.API_KEY));
            root.put("has_error", hasError);
            root.put("client_time", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date()));

            // 车辆/设备画像（崩溃快路径仅用轻量 Build + install_id，避免阻塞崩溃退出）
            JSONObject vehicle = crashFastPath
                    ? fpBuildFastCrashVehicle(app)
                    : DeviceProfileCollector.fpCollectVehicleProfile(app);
            root.put("vehicle", vehicle);

            if (!crashFastPath) {
                root.put("permissions", DeviceProfileCollector.fpCollectStandardPermissions(app));
                root.put("status", fpCollectRuntimeStatus(app));
                root.put("logs", fpCollectRecentDiagnosticLogs(app));
            } else {
                JSONObject st = new JSONObject();
                st.put("aosp_privileged_mode", false);
                st.put("session_state", lastSessionState);
                st.put("uptime_sec", Math.max(0L, (SystemClock.elapsedRealtime() - processStartElapsedMs) / 1000L));
                root.put("status", st);
            }

            if (errorDetail != null && !errorDetail.trim().isEmpty()) {
                root.put("error_detail", AnalyticsPolicy.fpScrubSensitive(
                        AnalyticsPolicy.fpTrimUtf8Bytes(errorDetail.trim(), 16 * 1024), AnalyticsConfig.API_KEY));
            }
        } catch (Throwable ignored) {
        }
        return root;
    }

    private static JSONObject fpBuildFastCrashVehicle(Context app) {
        JSONObject out = new JSONObject();
        try {
            String installId = DeviceProfileCollector.fpGetInstallId(app);
            String[] cached = DeviceProfileCollector.fpReadCachedVehicleIdentity(app);
            out.put("vehicle_id", cached[0]);
            out.put("vehicle_id_source", cached[1]);
            out.put("vehicle_slug", cached[2].isEmpty()
                    ? AnalyticsPolicy.fpSanitizeSlug(Build.MODEL, "unknown_vehicle", 64) : cached[2]);
            out.put("display_label", cached[3].isEmpty()
                    ? (Build.MODEL == null ? "未知设备" : Build.MODEL) : cached[3]);
            out.put("install_id", installId);
            out.put("brand", Build.BRAND == null ? "" : Build.BRAND);
            out.put("manufacturer", Build.MANUFACTURER == null ? "" : Build.MANUFACTURER);
            out.put("model", Build.MODEL == null ? "" : Build.MODEL);
            out.put("device", Build.DEVICE == null ? "" : Build.DEVICE);
            out.put("android_release", Build.VERSION.RELEASE == null ? "" : Build.VERSION.RELEASE);
            out.put("sdk_int", Build.VERSION.SDK_INT);
            out.put("aosp_privileged_mode", false);
        } catch (Throwable ignored) {
        }
        return out;
    }

    private static JSONObject fpCollectRuntimeStatus(Context app) {
        JSONObject st = new JSONObject();
        try {
            SharedPreferences sp = app.getSharedPreferences(PREF_STATE, Context.MODE_PRIVATE);
            st.put("aosp_privileged_mode", false);
            st.put("launch_count", sp.getInt(KEY_LAUNCH_COUNT, 1));
            st.put("uptime_sec", Math.max(0L, (SystemClock.elapsedRealtime() - processStartElapsedMs) / 1000L));
            st.put("session_state", lastSessionState);
            st.put("session_connected_count", SESSION_CONNECTED_COUNT.get());
            st.put("session_error_count", SESSION_ERROR_COUNT.get());
            long totalSecSnapshot;
            synchronized (SESSION_STATS_LOCK) {
                long activeStartMs = currentSessionActiveMs;
                long liveSec = activeStartMs > 0L
                        ? Math.max(0L, (SystemClock.elapsedRealtime() - activeStartMs) / 1000L)
                        : 0L;
                totalSecSnapshot = totalConnectedDurationSec + liveSec;
            }
            st.put("session_connected_duration_sec", totalSecSnapshot);
            if (!lastPeerModel.isEmpty()) {
                st.put("peer_device_model", lastPeerModel);
            }
            if (!lastTransportError.isEmpty()) {
                st.put("last_transport_error", lastTransportError);
            }

            // 已加载内置扩展清单（通过公共 SDK PluginRegistry.loadedPlugins 获取）
            JSONArray loadedExts = fpReadLoadedExtensions();
            st.put("loaded_extension_count", loadedExts.length());
            st.put("loaded_extensions", loadedExts);

            // 用户主动禁用的内置扩展清单
            JSONArray disabledExts = fpReadDisabledExtensions(app);
            st.put("disabled_extension_count", disabledExts.length());
            if (disabledExts.length() > 0) {
                st.put("disabled_extensions", disabledExts);
            }

            // 车况/轮速 4 通道实时状态（zeekr_binder / ecarx_adaptapi / zeekr_car_sensor / aaos_property）
            String telemetryStatus = fpReadTelemetryChannelStatus();
            if (!telemetryStatus.isEmpty()) {
                st.put("telemetry_channel_status", telemetryStatus);
            }

            // 壳层扩展加载/恢复失败诊断（CoreBootLoader.lastExtensionRestoreErrors）
            String restoreErrors = fpReadExtensionRestoreErrors();
            if (!restoreErrors.isEmpty()) {
                st.put("extension_restore_errors", restoreErrors);
            }

            // 内存占用与网络/优选路由状态，便于排查车机 OOM 与弱网问题
            Runtime rt = Runtime.getRuntime();
            long usedMb = Math.max(0L, (rt.totalMemory() - rt.freeMemory()) / (1024L * 1024L));
            long maxMb = Math.max(1L, rt.maxMemory() / (1024L * 1024L));
            st.put("heap_used_mb", usedMb);
            st.put("heap_max_mb", maxMb);
            try {
                Debug.MemoryInfo mi = new Debug.MemoryInfo();
                Debug.getMemoryInfo(mi);
                int pssKb = mi.getTotalPss();
                if (pssKb > 0) {
                    st.put("memory_pss_mb", Math.round(pssKb / 1024.0f));
                }
            } catch (Throwable ignored) {
            }
            st.put("network_type", fpReadNetworkType(app));
            String lastRoute = TelemetryQueueClient.fpGetLastSuccessRoute();
            if (!lastRoute.isEmpty()) {
                st.put("last_edge_route", lastRoute);
            }
            st.put("queued_event_count", TelemetryQueueClient.fpInstance().fpGetQueuedCount());

            // Android 11+ 自有进程历史退出原因（纯普通应用标准 API）
            String exitSummary = fpReadProcessExitReasons(app);
            if (!exitSummary.isEmpty()) {
                st.put("recent_process_exits", exitSummary);
            }
        } catch (Throwable ignored) {
        }
        return st;
    }

    private static JSONArray fpReadDisabledExtensions(Context app) {
        JSONArray arr = new JSONArray();
        try {
            SharedPreferences sp = app.getSharedPreferences("fp_extension_toggles", Context.MODE_PRIVATE);
            Map<String, ?> all = sp != null ? sp.getAll() : null;
            if (all != null) {
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String k = entry.getKey();
                    if (k != null && k.startsWith("disabled_") && Boolean.TRUE.equals(entry.getValue())) {
                        String extId = k.substring("disabled_".length()).trim();
                        if (!extId.isEmpty()) {
                            arr.put(extId);
                        }
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return arr;
    }

    private static String fpReadTelemetryChannelStatus() {
        try {
            Class<?> registryCls = Class.forName("com.zcplay.plugin.sdk.PluginRegistry");
            Object registry = registryCls.getField("INSTANCE").get(null);
            if (registry == null) {
                return "";
            }
            Object ctrl = registryCls.getMethod("vehicleTelemetry").invoke(registry);
            if (ctrl == null) {
                return "";
            }
            Object status = ctrl.getClass().getMethod("status").invoke(ctrl);
            if (status == null) {
                return "";
            }
            return AnalyticsPolicy.fpTrimUtf8Bytes(String.valueOf(status).trim(), 320);
        } catch (Throwable ignored) {
            return "";
        }
    }

    private static String fpReadExtensionRestoreErrors() {
        try {
            Class<?> cblCls = Class.forName("com.zcplay.shell.runtime.CoreBootLoader");
            Object cbl = cblCls.getField("INSTANCE").get(null);
            if (cbl == null) {
                return "";
            }
            Object raw = null;
            try {
                raw = cblCls.getMethod("extensionRestoreErrors").invoke(cbl);
            } catch (Throwable ignored) {
                try {
                    Field f = cblCls.getDeclaredField("lastExtensionRestoreErrors");
                    f.setAccessible(true);
                    raw = f.get(cbl);
                } catch (Throwable ignored2) {
                }
            }
            if (raw == null) {
                return "";
            }
            String s = String.valueOf(raw).trim();
            if (s.isEmpty() || "[]".equals(s) || "{}".equals(s)) {
                return "";
            }
            return AnalyticsPolicy.fpScrubSensitive(
                    AnalyticsPolicy.fpTrimUtf8Bytes(s, 600), AnalyticsConfig.API_KEY);
        } catch (Throwable ignored) {
            return "";
        }
    }

    private static String fpReadNetworkType(Context app) {
        try {
            ConnectivityManager cm = (ConnectivityManager) app.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm == null) {
                return "unknown";
            }
            Network net = cm.getActiveNetwork();
            if (net == null) {
                return "none";
            }
            NetworkCapabilities caps = cm.getNetworkCapabilities(net);
            if (caps == null) {
                return "unknown";
            }
            if (caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) return "wifi";
            if (caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)) return "cellular";
            if (caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)) return "ethernet";
            if (caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN)) return "vpn";
            return "other";
        } catch (Throwable ignored) {
            return "unknown";
        }
    }

    private static JSONArray fpReadLoadedExtensions() {
        JSONArray arr = new JSONArray();
        try {
            Class<?> registryCls = Class.forName("com.zcplay.plugin.sdk.PluginRegistry");
            Object registry = registryCls.getField("INSTANCE").get(null);
            if (registry == null) {
                return arr;
            }
            Object listObj = registryCls.getMethod("loadedPlugins").invoke(registry);
            if (listObj instanceof List) {
                for (Object item : (List<?>) listObj) {
                    if (item == null) {
                        continue;
                    }
                    String id = fpInvokeStringGetter(item, "getExtensionId");
                    String ver = fpInvokeStringGetter(item, "getVersion");
                    if (!id.isEmpty()) {
                        arr.put(ver.isEmpty() ? id : (id + "@" + ver));
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return arr;
    }

    private static String fpReadProcessExitReasons(Context app) {
        if (Build.VERSION.SDK_INT < 30) {
            return "";
        }
        try {
            ActivityManager am = (ActivityManager) app.getSystemService(Context.ACTIVITY_SERVICE);
            if (am == null) {
                return "";
            }
            Method m = am.getClass().getMethod("getHistoricalProcessExitReasons", String.class, int.class, int.class);
            Object res = m.invoke(am, app.getPackageName(), 0, 3);
            if (!(res instanceof List)) {
                return "";
            }
            List<?> list = (List<?>) res;
            if (list.isEmpty()) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size() && i < 3; i++) {
                Object info = list.get(i);
                if (info == null) continue;
                if (sb.length() > 0) sb.append(" | ");
                Object reasonCode = info.getClass().getMethod("getReason").invoke(info);
                Object status = info.getClass().getMethod("getStatus").invoke(info);
                Object desc = info.getClass().getMethod("getDescription").invoke(info);
                sb.append("reason=").append(reasonCode).append(" status=").append(status);
                if (desc != null && !String.valueOf(desc).trim().isEmpty()) {
                    sb.append(" desc=").append(AnalyticsPolicy.fpTrimUtf8Bytes(String.valueOf(desc).trim(), 80));
                }
            }
            return sb.toString();
        } catch (Throwable ignored) {
            return "";
        }
    }

    private static String fpPeekUnreportedCrashFile(Context app, long[] outMtime) {
        try {
            File f = new File(app.getFilesDir(), "logs/last-crash.txt");
            if (!f.isFile() || f.length() <= 0L) {
                return "";
            }
            long mtime = f.lastModified();
            SharedPreferences sp = app.getSharedPreferences(PREF_STATE, Context.MODE_PRIVATE);
            long lastReported = sp.getLong(KEY_LAST_CRASH_MTIME, 0L);
            if (mtime <= lastReported) {
                return "";
            }
            String content = fpReadSmallTextFile(f, 12 * 1024);
            if (outMtime != null && outMtime.length > 0) {
                outMtime[0] = mtime;
            }
            return AnalyticsPolicy.fpScrubSensitive(content, AnalyticsConfig.API_KEY);
        } catch (Throwable ignored) {
            return "";
        }
    }

    private static void fpCommitCrashReportedMtime(Context app, long mtime) {
        if (mtime <= 0L) {
            return;
        }
        try {
            app.getSharedPreferences(PREF_STATE, Context.MODE_PRIVATE)
                    .edit()
                    .putLong(KEY_LAST_CRASH_MTIME, mtime)
                    .apply();
        } catch (Throwable ignored) {
        }
    }

    private static void fpRecordBreadcrumb(String entry) {
        if (entry == null || entry.trim().isEmpty()) {
            return;
        }
        try {
            String ts = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date());
            String safe = AnalyticsPolicy.fpTrimUtf8Bytes(
                    AnalyticsPolicy.fpScrubSensitive(entry.trim(), AnalyticsConfig.API_KEY), 220);
            String line = "[session " + ts + "] " + safe;
            synchronized (SESSION_BREADCRUMBS) {
                if (SESSION_BREADCRUMBS.size() >= MAX_SESSION_BREADCRUMBS) {
                    SESSION_BREADCRUMBS.pollFirst();
                }
                SESSION_BREADCRUMBS.offerLast(line);
            }
        } catch (Throwable ignored) {
        }
    }

    private static JSONArray fpCollectRecentDiagnosticLogs(Context app) {
        JSONArray arr = new JSONArray();
        try {
            File logFile = new File(app.getFilesDir(), "logs/diplay.log");
            if (logFile.isFile() && logFile.length() > 0L) {
                ArrayDeque<String> tail = new ArrayDeque<String>(MAX_LOG_TAIL_LINES + 4);
                BufferedReader br = new BufferedReader(
                        new InputStreamReader(new FileInputStream(logFile), StandardCharsets.UTF_8));
                try {
                    String line;
                    while ((line = br.readLine()) != null) {
                        String trimmed = line.trim();
                        if (trimmed.isEmpty()) {
                            continue;
                        }
                        if (tail.size() >= MAX_LOG_TAIL_LINES) {
                            tail.pollFirst();
                        }
                        tail.offerLast(AnalyticsPolicy.fpTrimUtf8Bytes(
                                AnalyticsPolicy.fpScrubSensitive(trimmed, AnalyticsConfig.API_KEY), 400));
                    }
                } finally {
                    br.close();
                }
                for (String s : tail) {
                    arr.put(s);
                }
            }
        } catch (Throwable ignored) {
        }
        // 补充采集自有进程近期关键 logcat（含扩展加载、音频/DSP、车况通道、崩溃/异常栈），解决 diplay.log 为空时的排障盲区
        fpAppendOwnProcessLogcat(arr);
        // 会话时间线面包屑追加在尾部，避免 400KB 超限从头部裁剪时优先丢失关键时间线
        try {
            synchronized (SESSION_BREADCRUMBS) {
                for (String crumb : SESSION_BREADCRUMBS) {
                    arr.put(crumb);
                }
            }
        } catch (Throwable ignored) {
        }
        return arr;
    }

    private static void fpAppendOwnProcessLogcat(JSONArray out) {
        java.lang.Process proc = null;
        try {
            int pid = Process.myPid();
            ProcessBuilder pb = new ProcessBuilder(
                    "logcat", "-d", "-t", "500", "-v", "time", "--pid=" + pid);
            pb.redirectErrorStream(true);
            proc = pb.start();
            final java.lang.Process pRef = proc;
            final ArrayDeque<String> matched = new ArrayDeque<String>(MAX_LOGCAT_LINES + 4);
            Thread reader = new Thread(new Runnable() {
                @Override
                public void run() {
                    BufferedReader br = null;
                    try {
                        br = new BufferedReader(
                                new InputStreamReader(pRef.getInputStream(), StandardCharsets.UTF_8));
                        String line;
                        while ((line = br.readLine()) != null) {
                            String trimmed = line.trim();
                            if (trimmed.isEmpty() || trimmed.startsWith("--------- beginning of")) {
                                continue;
                            }
                            if (!fpIsRelevantLogcatLine(trimmed)) {
                                continue;
                            }
                            synchronized (matched) {
                                if (matched.size() >= MAX_LOGCAT_LINES) {
                                    matched.pollFirst();
                                }
                                matched.offerLast("[logcat] " + AnalyticsPolicy.fpTrimUtf8Bytes(
                                        AnalyticsPolicy.fpScrubSensitive(trimmed, AnalyticsConfig.API_KEY), 380));
                            }
                        }
                    } catch (Throwable ignored) {
                    } finally {
                        if (br != null) {
                            try {
                                br.close();
                            } catch (Throwable ignored) {
                            }
                        }
                    }
                }
            }, "fp-logcat-tail");
            reader.setDaemon(true);
            reader.start();
            reader.join(1200L);
            if (Build.VERSION.SDK_INT >= 26) {
                proc.waitFor(300L, TimeUnit.MILLISECONDS);
            }
            synchronized (matched) {
                for (String s : matched) {
                    out.put(s);
                }
            }
        } catch (Throwable ignored) {
        } finally {
            if (proc != null) {
                try {
                    proc.destroy();
                } catch (Throwable ignored) {
                }
            }
        }
    }

    static boolean fpIsRelevantLogcatLine(String line) {
        if (line == null || line.isEmpty()) {
            return false;
        }
        // Codec2Client / Adreno-GSL_RPC 仅过滤常规信息行，保留明确错误/崩溃/超时线索
        String lower = line.toLowerCase(Locale.US);
        boolean isCriticalCodecOrGpu = lower.contains("fatal") || lower.contains("crash")
                || lower.contains("died") || lower.contains("abort")
                || lower.contains("timed_out") || lower.contains("error")
                || lower.contains("fail") || line.contains(" F/");
        // 先过滤高频车机 UI / HAL 噪音（避免被 DiPlayActivity / SameTaskCarPlayHostActivity 关键字短路绕过）
        if ((line.contains("Choreographer") && line.contains("Frame time is"))
                || line.contains("detachBuffer: ")
                || ((line.contains("Codec2Client") || line.contains("Adreno-GSL_RPC")) && !isCriticalCodecOrGpu)
                || (line.contains("ViewRootImpl") && (line.contains("playSoundEffect")
                        || line.contains("processKeyEvent")
                        || line.contains("use blastSync")))
                || (line.contains("SurfaceControl") && (line.contains("setPosition ")
                        || line.contains("transaction mNativeObject")))
                || (line.contains("OpenGLRenderer") && line.contains("Surface doesn't have any previously queued frames"))
                || (line.contains("PhoneWindow") && line.contains("Activity name :"))
                || (line.contains("AudioManager") && (line.contains("requestAudio response from ext policy granted request")
                        || line.contains("notifyResult=1")
                        || line.contains("requestAudioFocus wait time:")))
                || (line.contains("ColorUtils") && line.contains("expected specified color aspects"))
                || (line.contains("CCodec") && (line.contains("block-align2:0")
                        || line.contains("requested max input size")))
                || line.contains("requestLayout() improperly called")
                || line.contains("SLF4J:")
                || line.contains("lwIP assert: sizeof(struct ip6_reass_helper)")) {
            return false;
        }
        if (line.contains("FreePlay") || line.contains("ZCarPlay") || line.contains("xcertplay")
                || line.contains("CarDsp") || line.contains("Telemetry") || line.contains("Megaphone")
                || line.contains("BlindSpot") || line.contains("SpatialDolby") || line.contains("AirPlay")
                || line.contains("CarPlay") || line.contains("DiPlay") || line.contains("AndroidRuntime")
                || line.contains("System.err") || line.contains("FATAL") || line.contains("Exception")
                || line.contains("TIMED_OUT")) {
            return true;
        }
        // 同时保留自有进程的 E/W 级别日志（time 格式形如 "12-28 14:06:49.514 E/Tag( 123): ..."）
        return line.contains(" E/") || line.contains(" W/") || line.contains(" F/");
    }

    private static String fpReadSmallTextFile(File file, int maxBytes) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                if (sb.length() > maxBytes) {
                    break;
                }
                sb.append(line).append('\n');
            }
            return sb.toString().trim();
        } catch (Throwable ignored) {
            return "";
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (Throwable ignored) {
                }
            }
        }
    }

    private static String fpInvokeStringGetter(Object obj, String methodName) {
        try {
            Object v = obj.getClass().getMethod(methodName).invoke(obj);
            return v == null ? "" : String.valueOf(v).trim();
        } catch (Throwable ignored) {
            return "";
        }
    }
}
