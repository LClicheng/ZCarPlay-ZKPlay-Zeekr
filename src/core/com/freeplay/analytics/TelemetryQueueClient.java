package com.freeplay.analytics;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;

import javax.net.ssl.HttpsURLConnection;

/**
 * 异步持久化上报引擎：
 * - 严格 HTTPS 域名直传 + Gzip 压缩 + X-Api-Key 鉴权；
 * - 磁盘持久化离线队列（崩溃 > 报错 > 埋点优先级淘汰），弱网/断网不丢数据；
 * - 指数退避重试（15s -> 45s -> 2m -> 5m -> 15m）+ 网络恢复自动补传；
 * - 全局未捕获异常同步落盘，下次启动自动补传（不破坏宿主原有 CrashRecord 链）。
 */
public final class TelemetryQueueClient {
    public interface SnapshotFactory {
        JSONObject fpBuildPayload(String eventType, String reason, boolean hasError, String errorDetail, boolean crashFastPath);
    }

    public interface FeedbackPayloadSupplier {
        JSONObject fpBuildFeedbackPayload();
    }

    public interface FeedbackSubmitCallback {
        void fpOnFeedbackResult(int statusCode, String message);
    }

    private static final class SendOutcome {
        final int classified;
        final int httpCode;
        final String errorCode;

        SendOutcome(int classified, int httpCode, String errorCode) {
            this.classified = classified;
            this.httpCode = httpCode;
            this.errorCode = errorCode == null ? "" : errorCode;
        }
    }

    private static final class FeedbackDeliverRunnable implements Runnable {
        private final FeedbackSubmitCallback callback;
        private final int statusCode;
        private final String message;

        FeedbackDeliverRunnable(FeedbackSubmitCallback callback, int statusCode, String message) {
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

    private static final class FeedbackSubmitTask implements Runnable {
        private final TelemetryQueueClient client;
        private final FeedbackPayloadSupplier supplier;
        private final FeedbackSubmitCallback callback;

        FeedbackSubmitTask(
                TelemetryQueueClient client,
                FeedbackPayloadSupplier supplier,
                FeedbackSubmitCallback callback) {
            this.client = client;
            this.supplier = supplier;
            this.callback = callback;
        }

        @Override
        public void run() {
            client.fpRunSubmitFeedbackOnNetThread(supplier, callback);
        }
    }

    private static final String QUEUE_DIR_NAME = "fp_telemetry_queue";
    private static final int CONNECT_TIMEOUT_MS = 10_000;
    private static final int READ_TIMEOUT_MS = 15_000;
    private static final int FEEDBACK_CONNECT_TIMEOUT_MS = 3_500;
    private static final int FEEDBACK_READ_TIMEOUT_MS = 6_000;
    private static final long FEEDBACK_TOTAL_BUDGET_MS = 12_000L;

    private static final TelemetryQueueClient INSTANCE = new TelemetryQueueClient();
    private static volatile String lastSuccessRoute = "";

    public static String fpGetLastSuccessRoute() {
        return lastSuccessRoute;
    }

    public int fpGetQueuedCount() {
        try {
            File dir = fpGetQueueDir();
            if (dir == null) {
                return 0;
            }
            File[] files = fpListQueueFiles(dir);
            return files == null ? 0 : files.length;
        } catch (Throwable ignored) {
            return 0;
        }
    }

    private static final class DaemonThreadFactory implements ThreadFactory {
        private final String threadName;

        DaemonThreadFactory(String threadName) {
            this.threadName = threadName;
        }

        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(r, threadName);
            t.setDaemon(true);
            return t;
        }
    }

    private static final class RetryFlushRunnable implements Runnable {
        private final TelemetryQueueClient client;

        RetryFlushRunnable(TelemetryQueueClient client) {
            this.client = client;
        }

        @Override
        public void run() {
            client.fpFlushAsync(false);
        }
    }

    private static final class QueueFileFilter implements java.io.FilenameFilter {
        @Override
        public boolean accept(File d, String name) {
            return name != null && name.endsWith(".qjson");
        }
    }

    private static final class NameFileComparator implements Comparator<File> {
        @Override
        public int compare(File a, File b) {
            return a.getName().compareTo(b.getName());
        }
    }

    private static final class PriorityFileComparator implements Comparator<File> {
        private final Map<String, Integer> prioCache;

        PriorityFileComparator(Map<String, Integer> prioCache) {
            this.prioCache = prioCache;
        }

        @Override
        public int compare(File a, File b) {
            Integer paObj = prioCache.get(a.getName());
            Integer pbObj = prioCache.get(b.getName());
            int pa = paObj != null ? paObj.intValue() : 0;
            int pb = pbObj != null ? pbObj.intValue() : 0;
            if (pa != pb) {
                return pa - pb;
            }
            return Long.compare(a.lastModified(), b.lastModified());
        }
    }

    private static final class EnqueueTask implements Runnable {
        private final TelemetryQueueClient client;
        private final String eventType;
        private final String reason;
        private final boolean hasError;
        private final String errorDetail;
        private final String dedupKey;
        private final long throttleWindowMs;
        private final Runnable onPersisted;

        EnqueueTask(
                TelemetryQueueClient client,
                String eventType,
                String reason,
                boolean hasError,
                String errorDetail,
                String dedupKey,
                long throttleWindowMs,
                Runnable onPersisted) {
            this.client = client;
            this.eventType = eventType;
            this.reason = reason;
            this.hasError = hasError;
            this.errorDetail = errorDetail;
            this.dedupKey = dedupKey;
            this.throttleWindowMs = throttleWindowMs;
            this.onPersisted = onPersisted;
        }

        @Override
        public void run() {
            client.fpRunEnqueueOnScheduler(eventType, reason, hasError, errorDetail, dedupKey, throttleWindowMs, onPersisted);
        }
    }

    private static final class FlushTask implements Runnable {
        private final TelemetryQueueClient client;

        FlushTask(TelemetryQueueClient client) {
            this.client = client;
        }

        @Override
        public void run() {
            client.fpRunFlushOnNetThread();
        }
    }

    private static final class CrashHandlerWrapper implements Thread.UncaughtExceptionHandler {
        private final TelemetryQueueClient client;
        private final Thread.UncaughtExceptionHandler previous;

        CrashHandlerWrapper(TelemetryQueueClient client, Thread.UncaughtExceptionHandler previous) {
            this.client = client;
            this.previous = previous;
        }

        @Override
        public void uncaughtException(Thread thread, Throwable throwable) {
            client.fpHandleUncaughtCrash(thread, throwable, previous);
        }
    }

    private static final class DefaultNetCallback extends ConnectivityManager.NetworkCallback {
        private final TelemetryQueueClient client;

        DefaultNetCallback(TelemetryQueueClient client) {
            this.client = client;
        }

        @Override
        public void onAvailable(Network network) {
            client.fpFlushAsync(true);
        }

        @Override
        public void onCapabilitiesChanged(Network network, NetworkCapabilities caps) {
            if (caps != null && caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)) {
                client.fpFlushAsync(false);
            }
        }
    }

    private static final class ScheduleRetryTask implements Runnable {
        private final TelemetryQueueClient client;
        private final long delayMs;

        ScheduleRetryTask(TelemetryQueueClient client, long delayMs) {
            this.client = client;
            this.delayMs = delayMs;
        }

        @Override
        public void run() {
            client.fpScheduleRetryOnScheduler(delayMs);
        }
    }

    private static final QueueFileFilter QJSON_FILTER = new QueueFileFilter();
    private static final NameFileComparator NAME_FILE_COMPARATOR = new NameFileComparator();

    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(
            new DaemonThreadFactory("fp-telemetry-sched"));
    private final ExecutorService netExecutor = Executors.newSingleThreadExecutor(
            new DaemonThreadFactory("fp-telemetry-net"));
    private final ExecutorService feedbackExecutor = Executors.newSingleThreadExecutor(
            new DaemonThreadFactory("fp-feedback-net"));
    private final Runnable retryFlushAction = new RetryFlushRunnable(this);

    private final Object queueLock = new Object();
    private final Map<String, Long> throttleMap = new HashMap<String, Long>();
    private final AtomicBoolean flushRunning = new AtomicBoolean(false);
    private final AtomicBoolean morePending = new AtomicBoolean(false);
    private final AtomicBoolean forceRetryPending = new AtomicBoolean(false);
    private final AtomicInteger seqCounter = new AtomicInteger(0);

    private volatile Context appContext;
    private volatile SnapshotFactory snapshotFactory;
    private boolean crashInstalled;
    private boolean networkWatcherInstalled;
    private ScheduledFuture<?> retryFuture;

    private TelemetryQueueClient() {
    }

    public static TelemetryQueueClient fpInstance() {
        return INSTANCE;
    }

    public synchronized void fpInit(Context context, SnapshotFactory factory) {
        if (context == null) {
            return;
        }
        this.appContext = context.getApplicationContext();
        if (factory != null) {
            this.snapshotFactory = factory;
        }
        if (!AnalyticsConfig.fpIsEnabled()) {
            return;
        }
        if (!crashInstalled) {
            fpInstallCrashHook();
            crashInstalled = true;
        }
        if (!networkWatcherInstalled) {
            fpRegisterNetworkWatcher(this.appContext);
            networkWatcherInstalled = true;
        }
        // 冷启动即尝试补传上次遗留的离线队列与崩溃记录
        fpFlushAsync(false);
    }

    /** 异步构建快照、写入持久化队列并立即尝试发送。 */
    public void fpEnqueueAsync(
            final String eventType,
            final String reason,
            final boolean hasError,
            final String errorDetail,
            final String dedupKey,
            final long throttleWindowMs) {
        fpEnqueueAsync(eventType, reason, hasError, errorDetail, dedupKey, throttleWindowMs, null);
    }

    /** 异步构建快照、写入持久化队列，仅在真正落盘成功后执行 onPersisted 回调并立即触发发送。 */
    public void fpEnqueueAsync(
            final String eventType,
            final String reason,
            final boolean hasError,
            final String errorDetail,
            final String dedupKey,
            final long throttleWindowMs,
            final Runnable onPersisted) {
        if (appContext == null || snapshotFactory == null || !AnalyticsConfig.fpIsEnabled()) {
            return;
        }
        scheduler.execute(new EnqueueTask(
                this, eventType, reason, hasError, errorDetail, dedupKey, throttleWindowMs, onPersisted));
    }

    void fpRunEnqueueOnScheduler(
            String eventType,
            String reason,
            boolean hasError,
            String errorDetail,
            String dedupKey,
            long throttleWindowMs,
            Runnable onPersisted) {
        try {
            long now = System.currentTimeMillis();
            if (dedupKey != null && !dedupKey.trim().isEmpty() && throttleWindowMs > 0L) {
                if (AnalyticsPolicy.fpShouldThrottle(dedupKey, now, throttleWindowMs, throttleMap)) {
                    return;
                }
            }
            SnapshotFactory factory = snapshotFactory;
            if (factory == null) {
                return;
            }
            JSONObject payload = factory.fpBuildPayload(
                    eventType,
                    reason == null ? "" : reason,
                    hasError,
                    errorDetail == null ? "" : errorDetail,
                    false);
            if (payload == null) {
                return;
            }
            boolean persisted = fpPersistRecord(eventType, payload, now);
            if (persisted) {
                if (onPersisted != null) {
                    try {
                        onPersisted.run();
                    } catch (Throwable ignored) {
                    }
                }
                fpFlushAsync(false);
            }
        } catch (Throwable ignored) {
        }
    }

    /** 前台异步提交用户意见反馈：走专属域名四级优选链路，断网/超时自动落盘补传并向界面返回即时结果。 */
    public void fpSubmitFeedbackAsync(FeedbackPayloadSupplier supplier, FeedbackSubmitCallback callback) {
        if (appContext == null || supplier == null || !AnalyticsConfig.fpIsEnabled()) {
            fpDeliverFeedbackResult(callback, -2, "反馈通道未配置，暂不可提交");
            return;
        }
        feedbackExecutor.execute(new FeedbackSubmitTask(this, supplier, callback));
    }

    void fpRunSubmitFeedbackOnNetThread(FeedbackPayloadSupplier supplier, FeedbackSubmitCallback callback) {
        try {
            JSONObject payload = supplier.fpBuildFeedbackPayload();
            if (payload == null) {
                fpDeliverFeedbackResult(callback, -2, "请至少选择一个问题分类或填写反馈说明");
                return;
            }
            long now = System.currentTimeMillis();
            String recId = now + "_" + seqCounter.incrementAndGet() + "_feedback";
            if (!payload.has("client_record_id") || payload.optString("client_record_id", "").isEmpty()) {
                payload.put("client_record_id", recId);
            }
            byte[] plainUtf8 = AnalyticsPolicy.fpFitJsonPayloadBytes(payload, AnalyticsPolicy.MAX_SINGLE_PAYLOAD_BYTES);
            SendOutcome outcome = fpPostGzipJsonDetailed(
                    plainUtf8, FEEDBACK_CONNECT_TIMEOUT_MS, FEEDBACK_READ_TIMEOUT_MS, FEEDBACK_TOTAL_BUDGET_MS);
            if (outcome.classified == 0) {
                fpDeliverFeedbackResult(callback, 0, "反馈已提交，感谢支持！");
                return;
            }
            if (outcome.httpCode == 429 || "feedback_rate_limited".equals(outcome.errorCode)) {
                fpDeliverFeedbackResult(callback, 429, "提交过于频繁，请稍后再试");
                return;
            }
            if (outcome.classified == -2) {
                if ("empty_feedback".equals(outcome.errorCode)) {
                    fpDeliverFeedbackResult(callback, -2, "请至少选择一个问题分类或填写反馈说明");
                } else {
                    fpDeliverFeedbackResult(callback, -2, "提交未通过校验（" + outcome.httpCode + "），请稍后重试");
                }
                return;
            }
            // 网络波动/超时/5xx：写入高优先级离线队列，联网后自动补传
            boolean persisted = fpPersistRecord("feedback", payload, now);
            if (persisted) {
                fpScheduleRetry(15_000L);
                fpDeliverFeedbackResult(callback, 1, "当前网络波动，反馈已暂存，联网后将自动补传");
            } else {
                fpDeliverFeedbackResult(callback, -1, "当前网络异常且暂存失败，请检查网络后重试");
            }
        } catch (Throwable ignored) {
            fpDeliverFeedbackResult(callback, -1, "提交过程出现异常，请稍后重试");
        }
    }

    private static void fpDeliverFeedbackResult(FeedbackSubmitCallback callback, int statusCode, String message) {
        if (callback == null) {
            return;
        }
        try {
            new Handler(Looper.getMainLooper()).post(new FeedbackDeliverRunnable(callback, statusCode, message));
        } catch (Throwable ignored) {
        }
    }

    /** 触发一次异步队列冲刷；forceRetry=true 时忽略退避时间（例如网络刚恢复）。 */
    public void fpFlushAsync(boolean forceRetry) {
        if (appContext == null || !AnalyticsConfig.fpIsEnabled()) {
            return;
        }
        if (forceRetry) {
            forceRetryPending.set(true);
        }
        morePending.set(true);
        if (!flushRunning.compareAndSet(false, true)) {
            return;
        }
        netExecutor.execute(new FlushTask(this));
    }

    void fpRunFlushOnNetThread() {
        try {
            while (morePending.getAndSet(false)) {
                boolean force = forceRetryPending.getAndSet(false);
                fpDrainQueueSync(force);
            }
        } catch (Throwable ignored) {
        } finally {
            flushRunning.set(false);
            if (morePending.get()) {
                fpFlushAsync(false);
            }
        }
    }

    private void fpInstallCrashHook() {
        Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new CrashHandlerWrapper(this, previous));
    }

    void fpHandleUncaughtCrash(Thread thread, Throwable throwable, Thread.UncaughtExceptionHandler previous) {
        try {
            SnapshotFactory factory = snapshotFactory;
            if (appContext != null && factory != null && AnalyticsConfig.fpIsEnabled()) {
                String detail = "thread=" + (thread != null ? thread.getName() : "unknown")
                        + "\n" + fpFormatThrowable(throwable);
                JSONObject payload = factory.fpBuildPayload(
                        "crash",
                        "应用未捕获异常退出",
                        true,
                        detail,
                        true);
                if (payload != null) {
                    fpPersistRecord("crash", payload, System.currentTimeMillis());
                }
            }
        } catch (Throwable ignored) {
        } finally {
            if (previous != null) {
                previous.uncaughtException(thread, throwable);
            }
        }
    }

    private void fpRegisterNetworkWatcher(Context app) {
        try {
            ConnectivityManager cm = (ConnectivityManager) app.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm == null) {
                return;
            }
            cm.registerDefaultNetworkCallback(new DefaultNetCallback(this));
        } catch (Throwable ignored) {
        }
    }

    private boolean fpPersistRecord(String eventType, JSONObject payload, long nowMs) {
        File dir = fpGetQueueDir();
        if (dir == null) {
            return false;
        }
        try {
            String recId = nowMs + "_" + seqCounter.incrementAndGet() + "_"
                    + AnalyticsPolicy.fpSanitizeSlug(eventType, "evt", 24);
            if (!payload.has("client_record_id") || payload.optString("client_record_id", "").isEmpty()) {
                payload.put("client_record_id", recId);
            }
            byte[] jsonBytes = AnalyticsPolicy.fpFitJsonPayloadBytes(payload, AnalyticsPolicy.MAX_SINGLE_PAYLOAD_BYTES);
            int basePriority = AnalyticsPolicy.fpEventPriority(eventType);
            int finalPriority = payload.optBoolean("has_error", false) ? Math.max(2, basePriority) : basePriority;
            JSONObject wrapper = new JSONObject();
            wrapper.put("created_at_ms", nowMs);
            wrapper.put("next_retry_at_ms", 0L);
            wrapper.put("attempts", 0);
            wrapper.put("priority", finalPriority);
            wrapper.put("event_type", eventType == null ? "" : eventType);
            wrapper.put("payload_json", new String(jsonBytes, StandardCharsets.UTF_8));

            synchronized (queueLock) {
                File tmp = new File(dir, recId + ".tmp");
                File target = new File(dir, recId + ".qjson");
                fpWriteBytes(tmp, wrapper.toString().getBytes(StandardCharsets.UTF_8));
                if (!tmp.renameTo(target)) {
                    fpWriteBytes(target, wrapper.toString().getBytes(StandardCharsets.UTF_8));
                    tmp.delete();
                }
                fpPruneQueueLocked(dir, nowMs);
                // 必须在队列裁剪后确认最终目标文件仍存活，避免满队列淘汰导致误提交游标
                return target.isFile() && target.length() > 0L;
            }
        } catch (Throwable ignored) {
            return false;
        }
    }

    private void fpDrainQueueSync(boolean forceRetry) {
        if (!AnalyticsConfig.fpIsEnabled()) {
            return;
        }
        File dir = fpGetQueueDir();
        if (dir == null) {
            return;
        }
        File[] files;
        synchronized (queueLock) {
            files = fpListQueueFiles(dir);
        }
        if (files == null || files.length == 0) {
            return;
        }
        // 按优先级降序、创建时间升序消费，避免旧低优埋点队头阻塞新入队的高优崩溃/反馈记录
        final Map<String, Integer> drainPrio = new HashMap<String, Integer>();
        synchronized (queueLock) {
            for (File f : files) {
                JSONObject w = fpReadJsonFile(f);
                drainPrio.put(f.getName(), w != null ? w.optInt("priority", 1) : 0);
            }
        }
        Arrays.sort(files, new Comparator<File>() {
            @Override
            public int compare(File a, File b) {
                Integer paObj = drainPrio.get(a.getName());
                Integer pbObj = drainPrio.get(b.getName());
                int pa = paObj != null ? paObj.intValue() : 0;
                int pb = pbObj != null ? pbObj.intValue() : 0;
                if (pa != pb) {
                    return pb - pa;
                }
                return a.getName().compareTo(b.getName());
            }
        });

        long earliestNextRetryMs = Long.MAX_VALUE;
        for (File file : files) {
            long now = System.currentTimeMillis();
            JSONObject wrapper;
            synchronized (queueLock) {
                if (!file.isFile()) {
                    continue;
                }
                wrapper = fpReadJsonFile(file);
            }
            if (wrapper == null) {
                synchronized (queueLock) {
                    file.delete();
                }
                continue;
            }
            long createdAt = wrapper.optLong("created_at_ms", 0L);
            long nextRetryAt = wrapper.optLong("next_retry_at_ms", 0L);
            // 车机 RTC 时钟回拨保护：将超长 nextRetryAt 夹紧至 now + 最大退避时长
            long maxRetryAt = now + AnalyticsPolicy.fpComputeBackoffMs(10);
            if (nextRetryAt > maxRetryAt) {
                nextRetryAt = maxRetryAt;
            }
            int attempts = wrapper.optInt("attempts", 0);
            String payloadJson = wrapper.optString("payload_json", "");

            if (payloadJson.isEmpty() || AnalyticsPolicy.fpIsRecordExpired(createdAt, attempts, now)) {
                synchronized (queueLock) {
                    file.delete();
                }
                continue;
            }
            if (!forceRetry && nextRetryAt > now) {
                if (nextRetryAt < earliestNextRetryMs) {
                    earliestNextRetryMs = nextRetryAt;
                }
                continue;
            }

            int sendStatus = fpPostGzipJson(payloadJson.getBytes(StandardCharsets.UTF_8));
            if (sendStatus == 0) {
                // 上报成功，删除队列文件
                synchronized (queueLock) {
                    file.delete();
                }
            } else if (sendStatus == -2) {
                // 不可重试的客户端 4xx（非 429），丢弃防死循环
                synchronized (queueLock) {
                    file.delete();
                }
            } else {
                // 网络错误、429 或 5xx：原子写回退避元数据，防止车机掉电半写损毁队列文件
                int nextAttempts = attempts + 1;
                long delay = AnalyticsPolicy.fpComputeBackoffMs(nextAttempts);
                long retryAt = System.currentTimeMillis() + delay;
                try {
                    wrapper.put("attempts", nextAttempts);
                    wrapper.put("next_retry_at_ms", retryAt);
                    byte[] updatedBytes = wrapper.toString().getBytes(StandardCharsets.UTF_8);
                    synchronized (queueLock) {
                        if (file.isFile()) {
                            File tmp = new File(file.getParentFile(), file.getName() + ".upd.tmp");
                            fpWriteBytes(tmp, updatedBytes);
                            if (!tmp.renameTo(file)) {
                                fpWriteBytes(file, updatedBytes);
                                tmp.delete();
                            }
                        }
                    }
                } catch (Throwable ignored) {
                }
                if (retryAt < earliestNextRetryMs) {
                    earliestNextRetryMs = retryAt;
                }
                break;
            }
        }

        if (earliestNextRetryMs < Long.MAX_VALUE) {
            long waitMs = Math.max(5_000L, earliestNextRetryMs - System.currentTimeMillis());
            fpScheduleRetry(waitMs);
        }
    }

    /**
     * 按四级大陆动态优选 IP 策略发送 Gzip+JSON（TLS SNI 与 Host 严格保持原域名）：
     *  0 = 上报成功；
     * -1 = 临时失败（断网/超时/429/5xx，需退避重试）；
     * -2 = 永久拒绝（400/401/403/404/413 或业务明确 4xx 拒绝，丢弃避免死循环）。
     */
    private int fpPostGzipJson(byte[] plainUtf8) {
        return fpPostGzipJsonDetailed(plainUtf8, CONNECT_TIMEOUT_MS, READ_TIMEOUT_MS, 0L).classified;
    }

    private SendOutcome fpPostGzipJsonDetailed(byte[] plainUtf8, int connectTimeoutMs, int readTimeoutMs, long totalBudgetMs) {
        if (!AnalyticsConfig.fpIsEnabled()) {
            return new SendOutcome(-2, 0, "disabled");
        }
        byte[] gz;
        URL url;
        try {
            gz = fpGzip(plainUtf8);
            url = new URL(AnalyticsConfig.ENDPOINT_URL);
        } catch (Throwable ignored) {
            return new SendOutcome(-2, 0, "invalid_payload");
        }

        long deadlineMs = totalBudgetMs > 0L ? (android.os.SystemClock.elapsedRealtime() + totalBudgetMs) : 0L;
        List<String> routes = EdgeRouteManager.fpBuildStagedRoutes(appContext);
        SendOutcome lastOutcome = new SendOutcome(-1, 0, "network_error");
        for (int i = 0; i < routes.size(); i++) {
            if (deadlineMs > 0L && i > 0 && android.os.SystemClock.elapsedRealtime() >= deadlineMs) {
                break;
            }
            String pinnedIp = routes.get(i);
            SendOutcome res = fpPostSingleRouteDetailed(url, gz, pinnedIp, connectTimeoutMs, readTimeoutMs);
            if (res.classified == 0) {
                lastSuccessRoute = (pinnedIp == null || pinnedIp.isEmpty()) ? "direct" : pinnedIp;
                EdgeRouteManager.fpMarkRouteSuccess(appContext, pinnedIp);
                return res;
            }
            if (res.classified == -2 || res.httpCode == 429) {
                return res;
            }
            EdgeRouteManager.fpMarkRouteFailure(appContext, pinnedIp);
            lastOutcome = res;
        }
        return lastOutcome;
    }

    private SendOutcome fpPostSingleRouteDetailed(
            URL url, byte[] gz, String pinnedIp, int connectTimeoutMs, int readTimeoutMs) {
        HttpsURLConnection conn = null;
        try {
            conn = EdgeRouteManager.fpOpenPinnedConnection(url, pinnedIp);
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(connectTimeoutMs);
            conn.setReadTimeout(readTimeoutMs);
            conn.setDoOutput(true);
            conn.setUseCaches(false);
            conn.setInstanceFollowRedirects(false);
            conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            conn.setRequestProperty("Content-Encoding", "gzip");
            conn.setRequestProperty("Accept", "application/json");
            conn.setRequestProperty(AnalyticsConfig.API_KEY_HEADER, AnalyticsConfig.API_KEY);
            conn.setFixedLengthStreamingMode(gz.length);

            OutputStream os = null;
            try {
                os = conn.getOutputStream();
                os.write(gz);
                os.flush();
            } finally {
                if (os != null) {
                    try {
                        os.close();
                    } catch (Throwable ignored) {
                    }
                }
            }

            int code = conn.getResponseCode();
            String respText = fpReadResponseQuiet(code >= 200 && code < 300 ? conn.getInputStream() : conn.getErrorStream());
            int classified = AnalyticsPolicy.fpClassifyHttpResult(code, respText);
            String errCode = "";
            if (respText != null && !respText.isEmpty()) {
                try {
                    JSONObject respObj = new JSONObject(respText);
                    errCode = respObj.optString("error", "");
                    if (classified == 0) {
                        EdgeRouteManager.fpSaveServerNodes(appContext, respObj);
                    }
                } catch (Throwable ignored) {
                }
            }
            return new SendOutcome(classified, code, errCode);
        } catch (Throwable ignored) {
            return new SendOutcome(-1, 0, "network_error");
        } finally {
            if (conn != null) {
                try {
                    conn.disconnect();
                } catch (Throwable ignored) {
                }
            }
        }
    }

    private void fpScheduleRetry(long delayMs) {
        scheduler.execute(new ScheduleRetryTask(this, delayMs));
    }

    void fpScheduleRetryOnScheduler(long delayMs) {
        try {
            if (retryFuture != null && !retryFuture.isDone()) {
                retryFuture.cancel(false);
            }
            retryFuture = scheduler.schedule(retryFlushAction, delayMs, TimeUnit.MILLISECONDS);
        } catch (Throwable ignored) {
        }
    }

    private void fpPruneQueueLocked(File dir, long nowMs) {
        File[] files = fpListQueueFiles(dir);
        if (files == null || files.length == 0) {
            return;
        }
        long totalBytes = 0L;
        for (File f : files) {
            totalBytes += f.length();
        }
        if (files.length <= AnalyticsPolicy.MAX_QUEUE_RECORDS && totalBytes <= AnalyticsPolicy.MAX_QUEUE_TOTAL_BYTES) {
            return;
        }
        // 优先淘汰低优先级且最旧的记录
        final Map<String, Integer> prioCache = new HashMap<String, Integer>();
        for (File f : files) {
            JSONObject obj = fpReadJsonFile(f);
            int p = obj != null ? obj.optInt("priority", 1) : 0;
            prioCache.put(f.getName(), p);
        }
        Arrays.sort(files, new PriorityFileComparator(prioCache));
        int remain = files.length;
        for (File f : files) {
            if (remain <= AnalyticsPolicy.MAX_QUEUE_RECORDS && totalBytes <= AnalyticsPolicy.MAX_QUEUE_TOTAL_BYTES) {
                break;
            }
            long sz = f.length();
            if (f.delete()) {
                remain--;
                totalBytes -= sz;
            }
        }
    }

    private File fpGetQueueDir() {
        Context app = appContext;
        if (app == null) {
            return null;
        }
        File dir = new File(app.getFilesDir(), QUEUE_DIR_NAME);
        if (!dir.isDirectory()) {
            dir.mkdirs();
        }
        return dir.isDirectory() ? dir : null;
    }

    private static File[] fpListQueueFiles(File dir) {
        return dir.listFiles(QJSON_FILTER);
    }

    private static byte[] fpGzip(byte[] input) throws Exception {
        ByteArrayOutputStream bos = new ByteArrayOutputStream(Math.max(256, input.length / 2));
        GZIPOutputStream gos = new GZIPOutputStream(bos);
        try {
            gos.write(input);
        } finally {
            gos.close();
        }
        return bos.toByteArray();
    }

    private static void fpWriteBytes(File file, byte[] data) throws Exception {
        FileOutputStream fos = new FileOutputStream(file);
        try {
            fos.write(data);
            fos.flush();
        } finally {
            fos.close();
        }
    }

    private static JSONObject fpReadJsonFile(File file) {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(file);
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = fis.read(buf)) > 0) {
                bos.write(buf, 0, n);
            }
            return new JSONObject(new String(bos.toByteArray(), StandardCharsets.UTF_8));
        } catch (Throwable ignored) {
            return null;
        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (Throwable ignored) {
                }
            }
        }
    }

    private static String fpReadResponseQuiet(InputStream is) {
        if (is == null) {
            return "";
        }
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            byte[] buf = new byte[1024];
            int n;
            int total = 0;
            while ((n = is.read(buf)) > 0 && total < 4096) {
                bos.write(buf, 0, n);
                total += n;
            }
            return new String(bos.toByteArray(), StandardCharsets.UTF_8);
        } catch (Throwable ignored) {
            return "";
        } finally {
            try {
                is.close();
            } catch (Throwable ignored) {
            }
        }
    }

    private static String fpFormatThrowable(Throwable t) {
        if (t == null) {
            return "";
        }
        try {
            StringWriter sw = new StringWriter();
            PrintWriter pw = new PrintWriter(sw);
            t.printStackTrace(pw);
            pw.flush();
            return AnalyticsPolicy.fpTrimUtf8Bytes(
                    AnalyticsPolicy.fpScrubSensitive(sw.toString(), AnalyticsConfig.API_KEY), 16 * 1024);
        } catch (Throwable ignored) {
            return String.valueOf(t);
        }
    }
}
