package com.zcplay.ext.cinema;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaVideoWorker.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 ?2\u00060\u0001j\u0002`\u0002:\u0002>?Bs\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00060\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010(\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010*J\u000e\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020-J&\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020#J\u0006\u00103\u001a\u00020\u0006J\b\u00104\u001a\u00020\u0006H\u0016J\b\u00105\u001a\u00020\u0006H\u0002J\u0010\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\tH\u0002J\u0010\u00108\u001a\u00020\u00062\u0006\u00109\u001a\u00020\u001fH\u0002J\u0014\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0;H\u0002J\b\u0010<\u001a\u00020\u0006H\u0002J\b\u0010=\u001a\u00020\u0006H\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n \u0019*\u0004\u0018\u00010\u00180\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoWorker;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "onLog", "Lkotlin/Function1;", "", "", "onDecodedSizeChanged", "Lkotlin/Function2;", "", "sinkOverride", "Lcom/zcplay/ext/cinema/CinemaVideoFrameSink;", "softBackpressureFrames", "maxQueuedFrames", "softBackpressureBytes", "maxQueuedBytes", "backpressureWaitMs", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/zcplay/ext/cinema/CinemaVideoFrameSink;IIIIJ)V", "sink", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "notEmpty", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "notFull", "queue", "Ljava/util/ArrayDeque;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem;", "pool", "", "queuedFrames", "queuedBytes", "needsKey", "", "closed", "generation", "workerThread", "Ljava/lang/Thread;", "attachSurface", "surface", "Landroid/view/Surface;", "onConfig", "config", "Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "onFrame", "data", "length", "ptsUs", "key", "stopSession", "close", "runWorkerLoop", "acquireBufferLocked", "minSize", "recycleBuffer", "buffer", "discardQueuedFramesLocked", "Lkotlin/Pair;", "discardSessionItemsLocked", "discardAllItemsLocked", "WorkItem", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaVideoWorker implements AutoCloseable {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long DEFAULT_BACKPRESSURE_WAIT_MS = 40;

    @Deprecated
    public static final int DEFAULT_MAX_QUEUED_BYTES = 16777216;

    @Deprecated
    public static final int DEFAULT_MAX_QUEUED_FRAMES = 64;

    @Deprecated
    public static final int DEFAULT_SOFT_BACKPRESSURE_BYTES = 12582912;

    @Deprecated
    public static final int DEFAULT_SOFT_BACKPRESSURE_FRAMES = 40;

    @Deprecated
    public static final int MAX_POOL_BUFFERS = 12;

    @Deprecated
    public static final int MAX_POOL_BUFFER_BYTES = 524288;
    private final long backpressureWaitMs;
    private boolean closed;
    private volatile long generation;
    private final ReentrantLock lock;
    private final int maxQueuedBytes;
    private final int maxQueuedFrames;
    private boolean needsKey;
    private final Condition notEmpty;
    private final Condition notFull;
    private final Function1<String, Unit> onLog;
    private final ArrayDeque<byte[]> pool;
    private final ArrayDeque<WorkItem> queue;
    private int queuedBytes;
    private int queuedFrames;
    private final CinemaVideoFrameSink sink;
    private final int softBackpressureBytes;
    private final int softBackpressureFrames;
    private final Thread workerThread;

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaVideoWorker(Function1<? super String, Unit> function1, Function2<? super Integer, ? super Integer, Unit> function2, CinemaVideoDecoder cinemaVideoDecoder, int i, int i2, int i3, int i4, long j) {
        Intrinsics.checkNotNullParameter(function1, "onLog");
        Intrinsics.checkNotNullParameter(function2, "onDecodedSizeChanged");
        this.onLog = function1;
        this.softBackpressureFrames = i;
        this.maxQueuedFrames = i2;
        this.softBackpressureBytes = i3;
        this.maxQueuedBytes = i4;
        this.backpressureWaitMs = j;
        this.sink = cinemaVideoDecoder == null ? new CinemaVideoDecoder(function1, function2) : cinemaVideoDecoder;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.notEmpty = reentrantLock.newCondition();
        this.notFull = reentrantLock.newCondition();
        this.queue = new ArrayDeque<>();
        this.pool = new ArrayDeque<>();
        this.needsKey = true;
        Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaVideoWorker$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpOpRunWorkerLoop();
            }
        }, "ZkCinema-video");
        thread.setDaemon(true);
        thread.start();
        this.workerThread = thread;
    }

    public /* synthetic */ CinemaVideoWorker(Function1 function1, Function2 function2, CinemaVideoFrameSink cinemaVideoFrameSink, int i, int i2, int i3, int i4, long j, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function2, (i5 & 4) != 0 ? null : cinemaVideoFrameSink, (i5 & 8) != 0 ? 40 : i, (i5 & 16) != 0 ? 64 : i2, (i5 & 32) != 0 ? 12582912 : i3, (i5 & 64) != 0 ? 16777216 : i4, (i5 & 128) != 0 ? 40L : j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CinemaVideoWorker.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem;", "", "AttachSurface", "Config", "Frame", "InvalidateChain", "StopSession", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$AttachSurface;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$Config;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$Frame;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$InvalidateChain;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$StopSession;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    interface WorkItem {

        /* JADX INFO: compiled from: CinemaVideoWorker.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$AttachSurface;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem;", "surface", "Landroid/view/Surface;", "<init>", "(Landroid/view/Surface;)V", "getSurface", "()Landroid/view/Surface;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AttachSurface implements WorkItem {
            private final Surface surface;

            public static /* synthetic */ AttachSurface copy$default(AttachSurface attachSurface, Surface surface, int i, Object obj) {
                if ((i & 1) != 0) {
                    surface = attachSurface.surface;
                }
                return attachSurface.copy(surface);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Surface getSurface() {
                return this.surface;
            }

            public final AttachSurface copy(Surface surface) {
                return new AttachSurface(surface);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof AttachSurface) && Intrinsics.areEqual(this.surface, ((AttachSurface) other).surface);
            }

            public int hashCode() {
                Surface surface = this.surface;
                if (surface == null) {
                    return 0;
                }
                return surface.hashCode();
            }

            public String toString() {
                return "AttachSurface(surface=" + this.surface + ")";
            }

            public AttachSurface(Surface surface) {
                this.surface = surface;
            }

            public final Surface getSurface() {
                return this.surface;
            }
        }

        /* JADX INFO: compiled from: CinemaVideoWorker.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$Config;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem;", "config", "Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "epoch", "", "<init>", "(Lcom/zcplay/ext/cinema/MirrorVideoConfig;J)V", "getConfig", "()Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "getEpoch", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Config implements WorkItem {
            private final MirrorVideoConfig config;
            private final long epoch;

            public static /* synthetic */ Config copy$default(Config config, MirrorVideoConfig mirrorVideoConfig, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    mirrorVideoConfig = config.config;
                }
                if ((i & 2) != 0) {
                    j = config.epoch;
                }
                return config.copy(mirrorVideoConfig, j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MirrorVideoConfig getConfig() {
                return this.config;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getEpoch() {
                return this.epoch;
            }

            public final Config copy(MirrorVideoConfig config, long epoch) {
                Intrinsics.checkNotNullParameter(config, "config");
                return new Config(config, epoch);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Config)) {
                    return false;
                }
                Config config = (Config) other;
                return Intrinsics.areEqual(this.config, config.config) && this.epoch == config.epoch;
            }

            public int hashCode() {
                return (this.config.hashCode() * 31) + Long.hashCode(this.epoch);
            }

            public String toString() {
                return "Config(config=" + this.config + ", epoch=" + this.epoch + ")";
            }

            public Config(MirrorVideoConfig mirrorVideoConfig, long j) {
                Intrinsics.checkNotNullParameter(mirrorVideoConfig, "config");
                this.config = mirrorVideoConfig;
                this.epoch = j;
            }

            public final long fpFetchEpoch() {
                return this.epoch;
            }

            public final MirrorVideoConfig getConfig() {
                return this.config;
            }
        }

        /* JADX INFO: compiled from: CinemaVideoWorker.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\""}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$Frame;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem;", "data", "", "length", "", "ptsUs", "", "key", "", "epoch", "<init>", "([BIJZJ)V", "getData", "()[B", "getLength", "()I", "getPtsUs", "()J", "getKey", "()Z", "getEpoch", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Frame implements WorkItem {
            private final byte[] data;
            private final long epoch;
            private final boolean key;
            private final int length;
            private final long ptsUs;

            public static /* synthetic */ Frame copy$default(Frame frame, byte[] bArr, int i, long j, boolean z, long j2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    bArr = frame.data;
                }
                if ((i2 & 2) != 0) {
                    i = frame.length;
                }
                if ((i2 & 4) != 0) {
                    j = frame.ptsUs;
                }
                if ((i2 & 8) != 0) {
                    z = frame.key;
                }
                if ((i2 & 16) != 0) {
                    j2 = frame.epoch;
                }
                boolean z2 = z;
                long j3 = j;
                return frame.copy(bArr, i, j3, z2, j2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final byte[] getData() {
                return this.data;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getLength() {
                return this.length;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final long getPtsUs() {
                return this.ptsUs;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getKey() {
                return this.key;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final long getEpoch() {
                return this.epoch;
            }

            public final Frame copy(byte[] data, int length, long ptsUs, boolean key, long epoch) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Frame(data, length, ptsUs, key, epoch);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Frame)) {
                    return false;
                }
                Frame frame = (Frame) other;
                return Intrinsics.areEqual(this.data, frame.data) && this.length == frame.length && this.ptsUs == frame.ptsUs && this.key == frame.key && this.epoch == frame.epoch;
            }

            public int hashCode() {
                return (((((((Arrays.hashCode(this.data) * 31) + Integer.hashCode(this.length)) * 31) + Long.hashCode(this.ptsUs)) * 31) + Boolean.hashCode(this.key)) * 31) + Long.hashCode(this.epoch);
            }

            public String toString() {
                return "Frame(data=" + Arrays.toString(this.data) + ", length=" + this.length + ", ptsUs=" + this.ptsUs + ", key=" + this.key + ", epoch=" + this.epoch + ")";
            }

            public Frame(byte[] bArr, int i, long j, boolean z, long j2) {
                Intrinsics.checkNotNullParameter(bArr, "data");
                this.data = bArr;
                this.length = i;
                this.ptsUs = j;
                this.key = z;
                this.epoch = j2;
            }

            public final byte[] getData() {
                return this.data;
            }

            public final int getLength() {
                return this.length;
            }

            public final long fpFetchPtsUs() {
                return this.ptsUs;
            }

            public final boolean getKey() {
                return this.key;
            }

            public final long fpFetchEpoch() {
                return this.epoch;
            }
        }

        /* JADX INFO: compiled from: CinemaVideoWorker.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$InvalidateChain;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class InvalidateChain implements WorkItem {
            public static final InvalidateChain INSTANCE = new InvalidateChain();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InvalidateChain)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1152232406;
            }

            public String toString() {
                return "InvalidateChain";
            }

            private InvalidateChain() {
            }
        }

        /* JADX INFO: compiled from: CinemaVideoWorker.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem$StopSession;", "Lcom/zcplay/ext/cinema/CinemaVideoWorker$WorkItem;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class StopSession implements WorkItem {
            public static final StopSession INSTANCE = new StopSession();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof StopSession)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1351097796;
            }

            public String toString() {
                return "StopSession";
            }

            private StopSession() {
            }
        }
    }

    public final void attachSurface(Surface surface) {
        if (surface == null || !surface.isValid()) {
            surface = null;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                return;
            }
            this.queue.addLast(new WorkItem.AttachSurface(surface));
            this.notEmpty.signal();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void onConfig(MirrorVideoConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                return;
            }
            this.queue.addLast(new WorkItem.Config(config, this.generation));
            this.notEmpty.signal();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void onFrame(byte[] data, int length, long ptsUs, boolean key) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (1 > length || length > data.length || length > this.maxQueuedBytes) {
            this.onLog.invoke("Cinema video skipped invalid frame length=" + length);
            return;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!this.closed && (!this.needsKey || key)) {
                long j = this.generation;
                if (this.queuedFrames >= this.softBackpressureFrames || this.queuedBytes + length > this.softBackpressureBytes) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(RangesKt.coerceAtLeast(this.backpressureWaitMs, 1L));
                    while (!this.closed && this.generation == j && ((this.queuedFrames >= this.softBackpressureFrames || this.queuedBytes + length > this.softBackpressureBytes) && nanos > 0)) {
                        try {
                            nanos = this.notFull.awaitNanos(nanos);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            reentrantLock.unlock();
                            return;
                        }
                    }
                    if (!this.closed) {
                        if (this.generation == j) {
                            if (this.needsKey && !key) {
                            }
                        }
                    }
                    reentrantLock.unlock();
                    return;
                }
                if (this.queuedFrames >= this.maxQueuedFrames || this.queuedBytes + length > this.maxQueuedBytes) {
                    Pair<Integer, Integer> pairFpOpDiscardQueuedFramesLocked = fpOpDiscardQueuedFramesLocked();
                    int iIntValue = ((Number) pairFpOpDiscardQueuedFramesLocked.component1()).intValue();
                    int iIntValue2 = ((Number) pairFpOpDiscardQueuedFramesLocked.component2()).intValue();
                    if (key) {
                        this.onLog.invoke("Cinema video backlog trimmed for fresh IDR frames=" + iIntValue + " bytes=" + iIntValue2);
                    } else {
                        this.needsKey = true;
                        this.queue.addLast(WorkItem.InvalidateChain.INSTANCE);
                        this.notEmpty.signal();
                        this.onLog.invoke("Cinema video backlog overflow frames=" + iIntValue + " bytes=" + iIntValue2);
                        reentrantLock.unlock();
                        return;
                    }
                }
                this.needsKey = false;
                byte[] bArrFpAcquireRingLocked = fpAcquireRingLocked(length);
                ArraysKt.copyInto$default(data, bArrFpAcquireRingLocked, 0, 0, length, 6, (Object) null);
                this.queue.addLast(new WorkItem.Frame(bArrFpAcquireRingLocked, length, ptsUs, key, j));
                this.queuedFrames++;
                this.queuedBytes += length;
                this.notEmpty.signal();
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void stopSession() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                return;
            }
            this.generation++;
            this.needsKey = true;
            fpDiscardSessEntriesLocked();
            this.queue.addLast(WorkItem.StopSession.INSTANCE);
            this.notEmpty.signal();
            this.notFull.signalAll();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.closed) {
                return;
            }
            this.generation++;
            this.needsKey = true;
            this.closed = true;
            fpDiscardEveryEntriesLocked();
            this.pool.clear();
            this.queue.addLast(WorkItem.StopSession.INSTANCE);
            this.notEmpty.signalAll();
            this.notFull.signalAll();
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpRunWorkerLoop() {
        Object obj;
        Object obj2;
        Object obj3;
        loop0: while (true) {
            try {
                ReentrantLock reentrantLock = this.lock;
                reentrantLock.lock();
                while (this.queue.isEmpty() && !this.closed) {
                    try {
                        try {
                            this.notEmpty.await();
                        } catch (InterruptedException unused) {
                            if (this.closed) {
                                reentrantLock.unlock();
                                Result.Companion companion = Result.Companion;
                                this.sink.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
                if (!this.queue.isEmpty() || !this.closed) {
                    final WorkItem workItemRemoveFirst = this.queue.removeFirst();
                    if (workItemRemoveFirst instanceof WorkItem.Frame) {
                        this.queuedFrames--;
                        this.queuedBytes -= ((WorkItem.Frame) workItemRemoveFirst).getLength();
                        this.notFull.signalAll();
                    }
                    reentrantLock.unlock();
                    Intrinsics.checkNotNullExpressionValue(workItemRemoveFirst, "withLock(...)");
                    if (workItemRemoveFirst instanceof WorkItem.AttachSurface) {
                        final long j = this.generation;
                        try {
                            Result.Companion companion2 = Result.Companion;
                            CinemaVideoWorker cinemaVideoWorker = this;
                            this.sink.attachSurface(((WorkItem.AttachSurface) workItemRemoveFirst).getSurface(), new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoWorker$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return Boolean.valueOf(CinemaVideoWorker.runWorkerLoop$lambda$10$lambda$9(this.f$0, j));
                                }
                            });
                            obj = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion3 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        Result.box-impl(obj);
                    } else if (workItemRemoveFirst instanceof WorkItem.Config) {
                        if (!this.closed && this.generation == ((WorkItem.Config) workItemRemoveFirst).fpFetchEpoch()) {
                            try {
                                Result.Companion companion4 = Result.Companion;
                                CinemaVideoWorker cinemaVideoWorker2 = this;
                                this.sink.onConfig(((WorkItem.Config) workItemRemoveFirst).getConfig(), new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoWorker$$ExternalSyntheticLambda1
                                    public final Object invoke() {
                                        return Boolean.valueOf(CinemaVideoWorker.runWorkerLoop$lambda$12$lambda$11(this.f$0, workItemRemoveFirst));
                                    }
                                });
                                Result.constructor-impl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                                Result.Companion companion5 = Result.Companion;
                                Result.constructor-impl(ResultKt.createFailure(th3));
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                    } else if (workItemRemoveFirst instanceof WorkItem.Frame) {
                        try {
                            if (!this.closed && this.generation == ((WorkItem.Frame) workItemRemoveFirst).fpFetchEpoch()) {
                                try {
                                    Result.Companion companion6 = Result.Companion;
                                    CinemaVideoWorker cinemaVideoWorker3 = this;
                                    this.sink.onFrame(((WorkItem.Frame) workItemRemoveFirst).getData(), ((WorkItem.Frame) workItemRemoveFirst).getLength(), ((WorkItem.Frame) workItemRemoveFirst).fpFetchPtsUs(), ((WorkItem.Frame) workItemRemoveFirst).getKey(), new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoWorker$$ExternalSyntheticLambda2
                                        public final Object invoke() {
                                            return Boolean.valueOf(CinemaVideoWorker.runWorkerLoop$lambda$14$lambda$13(this.f$0, workItemRemoveFirst));
                                        }
                                    });
                                    Result.constructor-impl(Unit.INSTANCE);
                                } catch (Throwable th4) {
                                    Result.Companion companion7 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th4));
                                }
                            }
                            fpRecycleRing(((WorkItem.Frame) workItemRemoveFirst).getData());
                            Unit unit2 = Unit.INSTANCE;
                        } catch (Throwable th5) {
                            fpRecycleRing(((WorkItem.Frame) workItemRemoveFirst).getData());
                            throw th5;
                        }
                    } else if (Intrinsics.areEqual(workItemRemoveFirst, WorkItem.InvalidateChain.INSTANCE)) {
                        try {
                            Result.Companion companion8 = Result.Companion;
                            CinemaVideoWorker cinemaVideoWorker4 = this;
                            this.sink.invalidateChain();
                            obj3 = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th6) {
                            Result.Companion companion9 = Result.Companion;
                            obj3 = Result.constructor-impl(ResultKt.createFailure(th6));
                        }
                        Result.box-impl(obj3);
                    } else {
                        if (!Intrinsics.areEqual(workItemRemoveFirst, WorkItem.StopSession.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        try {
                            Result.Companion companion10 = Result.Companion;
                            CinemaVideoWorker cinemaVideoWorker5 = this;
                            this.sink.stopSession();
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th7) {
                            Result.Companion companion11 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th7));
                        }
                        Result.box-impl(obj2);
                    }
                } else {
                    reentrantLock.unlock();
                    Result.Companion companion12 = Result.Companion;
                    break;
                }
            } catch (Throwable th8) {
                try {
                    Result.Companion companion13 = Result.Companion;
                    this.sink.close();
                    Result.constructor-impl(Unit.INSTANCE);
                    throw th8;
                } catch (Throwable th9) {
                    Result.Companion companion14 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th9));
                    throw th8;
                }
            }
        }
        this.sink.close();
        Result.constructor-impl(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runWorkerLoop$lambda$10$lambda$9(CinemaVideoWorker cinemaVideoWorker, long j) {
        return cinemaVideoWorker.closed || cinemaVideoWorker.generation != j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runWorkerLoop$lambda$12$lambda$11(CinemaVideoWorker cinemaVideoWorker, WorkItem workItem) {
        return cinemaVideoWorker.closed || cinemaVideoWorker.generation != ((WorkItem.Config) workItem).fpFetchEpoch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean runWorkerLoop$lambda$14$lambda$13(CinemaVideoWorker cinemaVideoWorker, WorkItem workItem) {
        return cinemaVideoWorker.closed || cinemaVideoWorker.generation != ((WorkItem.Frame) workItem).fpFetchEpoch();
    }

    private final byte[] fpAcquireRingLocked(int i) {
        Iterator<byte[]> it = this.pool.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            byte[] next = it.next();
            if (next.length >= i) {
                it.remove();
                Intrinsics.checkNotNull(next);
                return next;
            }
        }
        return new byte[i];
    }

    private final void fpRecycleRing(byte[] bArr) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (!this.closed && bArr.length <= 524288 && this.pool.size() < 12) {
                this.pool.addLast(bArr);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    private final Pair<Integer, Integer> fpOpDiscardQueuedFramesLocked() {
        Iterator<WorkItem> it = this.queue.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        int i = 0;
        int length = 0;
        while (it.hasNext()) {
            WorkItem next = it.next();
            if (next instanceof WorkItem.Frame) {
                it.remove();
                i++;
                WorkItem.Frame frame = (WorkItem.Frame) next;
                length += frame.getLength();
                this.queuedFrames--;
                this.queuedBytes -= frame.getLength();
                if (!this.closed && frame.getData().length <= 524288 && this.pool.size() < 12) {
                    this.pool.addLast(frame.getData());
                }
            }
        }
        this.notFull.signalAll();
        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(length));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpDiscardSessEntriesLocked() throws NoWhenBranchMatchedException {
        Iterator<WorkItem> it = this.queue.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WorkItem next = it.next();
            if (next instanceof WorkItem.Frame) {
                it.remove();
                this.queuedFrames--;
                WorkItem.Frame frame = (WorkItem.Frame) next;
                this.queuedBytes -= frame.getLength();
                if (!this.closed && frame.getData().length <= 524288 && this.pool.size() < 12) {
                    this.pool.addLast(frame.getData());
                }
            } else if ((next instanceof WorkItem.Config) || Intrinsics.areEqual(next, WorkItem.InvalidateChain.INSTANCE)) {
                it.remove();
            } else if (!(next instanceof WorkItem.AttachSurface) && !Intrinsics.areEqual(next, WorkItem.StopSession.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final void fpDiscardEveryEntriesLocked() {
        this.queue.clear();
        this.queuedFrames = 0;
        this.queuedBytes = 0;
    }

    /* JADX INFO: compiled from: CinemaVideoWorker.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoWorker$Companion;", "", "<init>", "()V", "DEFAULT_SOFT_BACKPRESSURE_FRAMES", "", "DEFAULT_MAX_QUEUED_FRAMES", "DEFAULT_SOFT_BACKPRESSURE_BYTES", "DEFAULT_MAX_QUEUED_BYTES", "DEFAULT_BACKPRESSURE_WAIT_MS", "", "MAX_POOL_BUFFERS", "MAX_POOL_BUFFER_BYTES", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
