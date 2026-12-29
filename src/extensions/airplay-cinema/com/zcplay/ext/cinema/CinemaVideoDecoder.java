package com.zcplay.ext.cinema;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaVideoDecoder.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 c2\u00020\u0001:\u0001cBU\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00128\b\u0002\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u00105\u001a\u00020\u0014H\u0000¢\u0006\u0002\b6J \u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u00122\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140:H\u0016J\u0010\u00107\u001a\u00020\u00052\b\u00108\u001a\u0004\u0018\u00010\u0012J\u001e\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u001a2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140:H\u0016J\u000e\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u001aJ6\u0010=\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u00142\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140:H\u0016J&\u0010=\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u0014J\u0018\u0010B\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u001a2\u0006\u00108\u001a\u00020\u0012H\u0002J:\u0010C\u001a\u0004\u0018\u00010\u00102\u0006\u0010D\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010E\u001a\u00020\u00182\u0006\u00108\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u0014H\u0002J\u0018\u0010G\u001a\u00020\u00142\u0006\u0010H\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0012H\u0002J6\u0010I\u001a\u00020\u00142\u0006\u0010J\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020\b2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140:H\u0002J\b\u0010L\u001a\u00020\u0005H\u0002J\b\u0010M\u001a\u00020\u0005H\u0016J\b\u0010N\u001a\u00020\u0005H\u0002J\b\u0010O\u001a\u00020\u0005H\u0002J\b\u0010P\u001a\u00020\u0005H\u0002J\u0010\u0010Q\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0010H\u0002J\b\u0010R\u001a\u00020\u0005H\u0002J\n\u0010S\u001a\u0004\u0018\u00010+H\u0002J\b\u0010T\u001a\u00020\u001dH\u0002J\u0012\u0010U\u001a\u00020\u00052\b\u0010V\u001a\u0004\u0018\u00010\u0010H\u0002J\u0018\u0010W\u001a\u00020\u00052\u0006\u0010X\u001a\u00020/2\u0006\u0010Y\u001a\u00020\u001dH\u0002J(\u0010Z\u001a\u00020\b2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u00042\u0006\u0010^\u001a\u00020\u00042\u0006\u0010_\u001a\u00020\u0004H\u0002J\b\u0010`\u001a\u00020\u0005H\u0016J\b\u0010a\u001a\u00020\u0005H\u0016J\b\u0010b\u001a\u00020\u0005H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0006\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006d"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoDecoder;", "Lcom/zcplay/ext/cinema/CinemaVideoFrameSink;", "onLog", "Lkotlin/Function1;", "", "", "onDecodedSizeChanged", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "width", "height", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "codec", "Landroid/media/MediaCodec;", "outputSurface", "Landroid/view/Surface;", "activeIsH265", "", "activeWidth", "activeHeight", "activeCsd", "", "lastConfig", "Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "lastKeyFrame", "lastKeyFramePtsUs", "", "awaitingKeyFrame", "firstFrameRendered", "syncBufferInfo", "Landroid/media/MediaCodec$BufferInfo;", "getSyncBufferInfo", "()Landroid/media/MediaCodec$BufferInfo;", "syncBufferInfo$delegate", "Lkotlin/Lazy;", "outputLock", "Ljava/lang/Object;", "activeCodec", "dequeuingCodec", "outputFailure", "", "outputThreadRunning", "outputSurfaceSwitching", "outputThread", "Ljava/lang/Thread;", "lastQueuedNanos", "renderedFrameCount", "consecutiveRecoveries", "lastRecoveryRenderedCount", "nextAllowedReconfigureNs", "hasCachedKeyFrameForTest", "hasCachedKeyFrameForTest$ext_airplay_cinema", "attachSurface", "surface", "shouldAbort", "Lkotlin/Function0;", "onConfig", "config", "onFrame", "annexB", "length", "ptsUs", "isKeyFrame", "configureLocked", "tryCreateAndStart", "mime", "csdAnnexB", "tuned", "switchOutputSurfaceLocked", "mc", "queueBufferLocked", "data", "flags", "handleRecoverableCodecFailure", "invalidateChain", "ensureOutputThreadLocked", "stopOutputThread", "runOutputLoop", "drainOutputSyncLocked", "notifyFrameQueued", "currentOutputFailure", "renderedFrames", "awaitNotDequeuingLocked", "target", "joinUninterruptibly", "thread", "timeoutMs", "resolveDecodedDimension", "fmt", "Landroid/media/MediaFormat;", "cropStartKey", "cropEndKey", "fallbackKey", "stopSession", "close", "releaseCodecOnly", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaVideoDecoder implements CinemaVideoFrameSink {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long INPUT_DEQUEUE_SLICE_US = 10000;

    @Deprecated
    public static final long INPUT_STALL_TIMEOUT_NS = 1500000000;

    @Deprecated
    public static final int MAX_CONSECUTIVE_RECOVERIES_WITH_CACHED_IDR = 2;

    @Deprecated
    public static final int OUTPUT_BURST_MAX = 4;

    @Deprecated
    public static final long OUTPUT_DEQUEUE_TIMEOUT_US = 10000;

    @Deprecated
    public static final long OUTPUT_EXIT_WAIT_MS = 500;

    @Deprecated
    public static final long OUTPUT_IDLE_WAIT_MS = 500;

    @Deprecated
    public static final long OUTPUT_STILL_WAIT_MS = 100;

    @Deprecated
    public static final long RECOVERY_COOLDOWN_NS = 500000000;

    @Deprecated
    public static final long STILL_SCREEN_GAP_NS = 500000000;
    private MediaCodec activeCodec;
    private byte[] activeCsd;
    private int activeHeight;
    private boolean activeIsH265;
    private int activeWidth;
    private boolean awaitingKeyFrame;
    private MediaCodec codec;
    private int consecutiveRecoveries;
    private MediaCodec dequeuingCodec;
    private volatile boolean firstFrameRendered;
    private MirrorVideoConfig lastConfig;
    private byte[] lastKeyFrame;
    private long lastKeyFramePtsUs;
    private long lastQueuedNanos;
    private long lastRecoveryRenderedCount;
    private long nextAllowedReconfigureNs;
    private final Function2<Integer, Integer, Unit> onDecodedSizeChanged;
    private final Function1<String, Unit> onLog;
    private Throwable outputFailure;
    private final Object outputLock;
    private Surface outputSurface;
    private boolean outputSurfaceSwitching;
    private Thread outputThread;
    private boolean outputThreadRunning;
    private long renderedFrameCount;

    /* JADX INFO: renamed from: syncBufferInfo$delegate, reason: from kotlin metadata */
    private final Lazy syncBufferInfo;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attachSurface$lambda$2() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onConfig$lambda$3() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onFrame$lambda$4() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CinemaVideoDecoder(Function1<? super String, Unit> function1, Function2<? super Integer, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function1, "onLog");
        Intrinsics.checkNotNullParameter(function2, "onDecodedSizeChanged");
        this.onLog = function1;
        this.onDecodedSizeChanged = function2;
        this.awaitingKeyFrame = true;
        this.syncBufferInfo = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoDecoder$$ExternalSyntheticLambda8
            public final Object invoke() {
                return CinemaVideoDecoder.syncBufferInfo_delegate$lambda$1();
            }
        });
        this.outputLock = new Object();
    }

    public /* synthetic */ CinemaVideoDecoder(Function1 function1, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, (i & 2) != 0 ? new Function2() { // from class: com.zcplay.ext.cinema.CinemaVideoDecoder$$ExternalSyntheticLambda3
            public final Object invoke(Object obj, Object obj2) {
                return CinemaVideoDecoder._init_$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(int i, int i2) {
        return Unit.INSTANCE;
    }

    private final MediaCodec.BufferInfo fpFetchReconcileRingMeta() {
        return (MediaCodec.BufferInfo) this.syncBufferInfo.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MediaCodec.BufferInfo syncBufferInfo_delegate$lambda$1() {
        return new MediaCodec.BufferInfo();
    }

    public final boolean hasCachedKeyFrameForTest$ext_airplay_cinema() {
        return this.lastKeyFrame != null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    @Override // com.zcplay.ext.cinema.CinemaVideoFrameSink
    public synchronized void attachSurface(Surface surface, Function0<Boolean> shouldAbort) throws Throwable {
        Throwable th;
        try {
            try {
                Intrinsics.checkNotNullParameter(shouldAbort, "shouldAbort");
                if (this.outputSurface == surface) {
                    return;
                }
                MediaCodec mediaCodec = this.codec;
                this.outputSurface = surface;
                if (surface == null || !surface.isValid()) {
                    fpDropCodecOnly();
                    return;
                }
                if (mediaCodec != null) {
                    try {
                        if (fpSwitchOutSurfaceLocked(mediaCodec, surface)) {
                            this.onLog.invoke("Cinema VideoDecoder output surface switched seamlessly");
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                fpDropCodecOnly();
                MirrorVideoConfig mirrorVideoConfig = this.lastConfig;
                if (mirrorVideoConfig != null && !mirrorVideoConfig.fpFetchSuspended()) {
                    fpOpConfigureLocked(mirrorVideoConfig, surface);
                    byte[] bArr = this.lastKeyFrame;
                    if (this.codec != null && bArr != null) {
                        if (!(bArr.length == 0)) {
                            this.awaitingKeyFrame = false;
                            if (fpFifoRingLocked(bArr, bArr.length, this.lastKeyFramePtsUs, 1, shouldAbort)) {
                                this.onLog.invoke("Cinema VideoDecoder replayed cached IDR (" + bArr.length + "B) immediately on surface attach");
                            }
                        }
                    }
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        throw th;
    }

    public final void attachSurface(Surface surface) throws Throwable {
        attachSurface(surface, new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoDecoder$$ExternalSyntheticLambda6
            public final Object invoke() {
                return Boolean.valueOf(CinemaVideoDecoder.attachSurface$lambda$2());
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    @Override // com.zcplay.ext.cinema.CinemaVideoFrameSink
    public synchronized void onConfig(MirrorVideoConfig config, Function0<Boolean> shouldAbort) throws Throwable {
        Throwable th;
        try {
            try {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(shouldAbort, "shouldAbort");
                MirrorVideoConfig mirrorVideoConfig = this.lastConfig;
                if (mirrorVideoConfig != null) {
                    try {
                        if (mirrorVideoConfig.fpVerifyH265() != config.fpVerifyH265() || mirrorVideoConfig.getWidth() != config.getWidth() || mirrorVideoConfig.getHeight() != config.getHeight() || !Arrays.equals(mirrorVideoConfig.fpFetchCsdAnnexB(), config.fpFetchCsdAnnexB())) {
                            this.lastKeyFrame = null;
                            this.lastKeyFramePtsUs = 0L;
                            this.consecutiveRecoveries = 0;
                            this.nextAllowedReconfigureNs = 0L;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    this.lastKeyFrame = null;
                    this.lastKeyFramePtsUs = 0L;
                    this.consecutiveRecoveries = 0;
                    this.nextAllowedReconfigureNs = 0L;
                }
                this.lastConfig = config;
                if (config.fpFetchSuspended()) {
                    return;
                }
                Surface surface = this.outputSurface;
                if (surface != null && surface.isValid()) {
                    byte[] bArr = this.activeCsd;
                    boolean z = bArr == null || !Arrays.equals(bArr, config.fpFetchCsdAnnexB());
                    if (this.codec == null || this.activeIsH265 != config.fpVerifyH265() || this.activeWidth != config.getWidth() || this.activeHeight != config.getHeight() || z) {
                        fpDropCodecOnly();
                        fpOpConfigureLocked(config, surface);
                    } else {
                        fpFifoRingLocked(config.fpFetchCsdAnnexB(), config.fpFetchCsdAnnexB().length, 0L, 2, shouldAbort);
                    }
                    return;
                }
                return;
            } catch (Throwable th3) {
                th = th3;
                th = th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        throw th;
    }

    public final void onConfig(MirrorVideoConfig config) throws Throwable {
        Intrinsics.checkNotNullParameter(config, "config");
        onConfig(config, new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoDecoder$$ExternalSyntheticLambda4
            public final Object invoke() {
                return Boolean.valueOf(CinemaVideoDecoder.onConfig$lambda$3());
            }
        });
    }

    @Override // com.zcplay.ext.cinema.CinemaVideoFrameSink
    public synchronized void onFrame(byte[] annexB, int length, long ptsUs, boolean isKeyFrame, Function0<Boolean> shouldAbort) {
        Intrinsics.checkNotNullParameter(annexB, "annexB");
        Intrinsics.checkNotNullParameter(shouldAbort, "shouldAbort");
        if (length > 0 && !((Boolean) shouldAbort.invoke()).booleanValue()) {
            if (isKeyFrame) {
                byte[] bArrCopyOf = Arrays.copyOf(annexB, length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                this.lastKeyFrame = bArrCopyOf;
                this.lastKeyFramePtsUs = ptsUs;
                this.consecutiveRecoveries = 0;
                this.nextAllowedReconfigureNs = 0L;
            }
            Surface surface = this.outputSurface;
            if (surface == null) {
                return;
            }
            if (surface.isValid()) {
                if (this.codec != null && fpActiveOutFailure() != null) {
                    Throwable thFpActiveOutFailure = fpActiveOutFailure();
                    this.onLog.invoke("Cinema VideoDecoder output error: " + (thFpActiveOutFailure != null ? thFpActiveOutFailure.getMessage() : null));
                    fpProcessRecoverableCodecFailure();
                }
                MediaCodec mediaCodec = this.codec;
                if (mediaCodec == null && !isKeyFrame && this.lastKeyFrame == null) {
                    return;
                }
                boolean z = true;
                if (mediaCodec == null) {
                    long jNanoTime = System.nanoTime();
                    if (!isKeyFrame) {
                        long j = this.nextAllowedReconfigureNs;
                        if (j != 0 && jNanoTime < j) {
                            return;
                        }
                    }
                    MirrorVideoConfig mirrorVideoConfig = this.lastConfig;
                    if (mirrorVideoConfig == null) {
                        return;
                    }
                    if (mirrorVideoConfig.fpFetchSuspended()) {
                        return;
                    }
                    fpOpConfigureLocked(mirrorVideoConfig, surface);
                    byte[] bArr = this.lastKeyFrame;
                    if (this.codec != null && !isKeyFrame && bArr != null) {
                        if (bArr.length != 0) {
                            z = false;
                        }
                        if (!z) {
                            this.awaitingKeyFrame = false;
                            if (!fpFifoRingLocked(bArr, bArr.length, this.lastKeyFramePtsUs, 1, shouldAbort)) {
                                return;
                            }
                        }
                    }
                }
                if (!this.awaitingKeyFrame || isKeyFrame) {
                    if (isKeyFrame) {
                        this.awaitingKeyFrame = false;
                    }
                    fpFifoRingLocked(annexB, length, ptsUs, isKeyFrame ? 1 : 0, shouldAbort);
                }
            }
        }
    }

    public final void onFrame(byte[] annexB, int length, long ptsUs, boolean isKeyFrame) {
        Intrinsics.checkNotNullParameter(annexB, "annexB");
        onFrame(annexB, length, ptsUs, isKeyFrame, new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoDecoder$$ExternalSyntheticLambda5
            public final Object invoke() {
                return Boolean.valueOf(CinemaVideoDecoder.onFrame$lambda$4());
            }
        });
    }

    private final void fpOpConfigureLocked(MirrorVideoConfig mirrorVideoConfig, Surface surface) {
        CinemaVideoDecoder cinemaVideoDecoder;
        String str = mirrorVideoConfig.fpVerifyH265() ? "video/hevc" : "video/avc";
        int iCoerceAtLeast = RangesKt.coerceAtLeast(mirrorVideoConfig.getWidth(), 128);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(mirrorVideoConfig.getHeight(), 128);
        MediaCodec mediaCodecFpAttemptSpawnAndLaunch = fpAttemptSpawnAndLaunch(str, iCoerceAtLeast, iCoerceAtLeast2, mirrorVideoConfig.fpFetchCsdAnnexB(), surface, true);
        if (mediaCodecFpAttemptSpawnAndLaunch == null) {
            cinemaVideoDecoder = this;
            mediaCodecFpAttemptSpawnAndLaunch = cinemaVideoDecoder.fpAttemptSpawnAndLaunch(str, iCoerceAtLeast, iCoerceAtLeast2, mirrorVideoConfig.fpFetchCsdAnnexB(), surface, false);
        } else {
            cinemaVideoDecoder = this;
        }
        if (mediaCodecFpAttemptSpawnAndLaunch == null) {
            fpDropCodecOnly();
            return;
        }
        fpGuardOutWorkerLocked();
        synchronized (cinemaVideoDecoder.outputLock) {
            cinemaVideoDecoder.activeCodec = mediaCodecFpAttemptSpawnAndLaunch;
            cinemaVideoDecoder.outputFailure = null;
            cinemaVideoDecoder.lastQueuedNanos = System.nanoTime();
            cinemaVideoDecoder.outputLock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
        cinemaVideoDecoder.codec = mediaCodecFpAttemptSpawnAndLaunch;
        cinemaVideoDecoder.activeIsH265 = mirrorVideoConfig.fpVerifyH265();
        cinemaVideoDecoder.activeWidth = mirrorVideoConfig.getWidth();
        cinemaVideoDecoder.activeHeight = mirrorVideoConfig.getHeight();
        byte[] bArrFpFetchCsdAnnexB = mirrorVideoConfig.fpFetchCsdAnnexB();
        byte[] bArrCopyOf = Arrays.copyOf(bArrFpFetchCsdAnnexB, bArrFpFetchCsdAnnexB.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        cinemaVideoDecoder.activeCsd = bArrCopyOf;
        cinemaVideoDecoder.awaitingKeyFrame = true;
        cinemaVideoDecoder.firstFrameRendered = false;
        cinemaVideoDecoder.onLog.invoke("Cinema VideoDecoder configured " + str + " " + mirrorVideoConfig.getWidth() + "x" + mirrorVideoConfig.getHeight());
    }

    private final MediaCodec fpAttemptSpawnAndLaunch(String str, int i, int i2, byte[] bArr, Surface surface, boolean z) {
        MediaCodec mediaCodec;
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            CinemaVideoDecoder cinemaVideoDecoder = this;
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i, i2);
            mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
            if (z) {
                mediaFormatCreateVideoFormat.setInteger("max-input-size", CinemaVideoDecoderKt.fpTheaterVisualMaxInDim(i, i2));
                mediaFormatCreateVideoFormat.setInteger("priority", 1);
            }
            Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "apply(...)");
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(str);
            Intrinsics.checkNotNullExpressionValue(mediaCodecCreateDecoderByType, "createDecoderByType(...)");
            try {
                mediaCodecCreateDecoderByType.configure(mediaFormatCreateVideoFormat, surface, (MediaCrypto) null, 0);
                mediaCodecCreateDecoderByType.start();
                obj = Result.constructor-impl(mediaCodecCreateDecoderByType);
                mediaCodec = null;
            } catch (Throwable th) {
                mediaCodec = mediaCodecCreateDecoderByType;
                th = th;
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
            mediaCodec = null;
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                CinemaVideoDecoder cinemaVideoDecoder2 = this;
                if (mediaCodec != null) {
                    mediaCodec.release();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
            if (!z) {
                this.onLog.invoke("Cinema VideoDecoder configure failed (" + str + "): " + th3.getMessage());
            }
        }
        return (MediaCodec) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final boolean fpSwitchOutSurfaceLocked(MediaCodec mediaCodec, Surface surface) {
        synchronized (this.outputLock) {
            if (this.activeCodec == mediaCodec && this.outputFailure == null) {
                this.outputSurfaceSwitching = true;
                fpOpAwaitNotDequeuingLocked(mediaCodec);
                Unit unit = Unit.INSTANCE;
                try {
                    mediaCodec.setOutputSurface(surface);
                    synchronized (this.outputLock) {
                        this.outputSurfaceSwitching = false;
                        this.outputLock.notifyAll();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    return true;
                } catch (Throwable unused) {
                    synchronized (this.outputLock) {
                        this.outputSurfaceSwitching = false;
                        this.outputLock.notifyAll();
                        Unit unit3 = Unit.INSTANCE;
                        return false;
                    }
                }
            }
            return false;
        }
    }

    private final boolean fpFifoRingLocked(byte[] bArr, int i, long j, int i2, final Function0<Boolean> function0) {
        final boolean z;
        Object obj;
        Surface surface;
        final MediaCodec mediaCodec = this.codec;
        if (mediaCodec == null) {
            return false;
        }
        synchronized (this.outputLock) {
            z = this.outputThread != null;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaVideoDecoder cinemaVideoDecoder = this;
            int iAcquire$default = CinemaDecoderInputPump.acquire$default(CinemaDecoderInputPump.INSTANCE, new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoDecoder$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return Boolean.valueOf(CinemaVideoDecoder.queueBufferLocked$lambda$18$lambda$13(function0, this, mediaCodec));
                }
            }, new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoDecoder$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return CinemaVideoDecoder.queueBufferLocked$lambda$18$lambda$14(z, this, mediaCodec);
                }
            }, new Function0() { // from class: com.zcplay.ext.cinema.CinemaVideoDecoder$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return Integer.valueOf(CinemaVideoDecoder.queueBufferLocked$lambda$18$lambda$15(mediaCodec));
                }
            }, null, INPUT_STALL_TIMEOUT_NS, 8, null);
            Throwable thFpActiveOutFailure = fpActiveOutFailure();
            if (thFpActiveOutFailure != null) {
                throw thFpActiveOutFailure;
            }
            if (((Boolean) function0.invoke()).booleanValue() || this.codec != mediaCodec || (surface = this.outputSurface) == null || !surface.isValid()) {
                return false;
            }
            if (iAcquire$default < 0) {
                throw new IllegalStateException("decoder input timeout (1500ms)".toString());
            }
            ByteBuffer inputBuffer = mediaCodec.getInputBuffer(iAcquire$default);
            if (inputBuffer == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            inputBuffer.clear();
            if (1 > i || i > inputBuffer.remaining() || i > bArr.length) {
                throw new IllegalStateException(("invalid access unit " + i + " (cap=" + inputBuffer.remaining() + ")").toString());
            }
            inputBuffer.put(bArr, 0, i);
            fpSignalSliceQueued();
            mediaCodec.queueInputBuffer(iAcquire$default, 0, i, j, i2);
            if (!z) {
                fpDrainOutReconcileLocked(mediaCodec);
            }
            obj = Result.constructor-impl(true);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th != null) {
                if (((Boolean) function0.invoke()).booleanValue()) {
                    return false;
                }
                Surface surface2 = this.outputSurface;
                if (surface2 == null || !surface2.isValid()) {
                    fpDropCodecOnly();
                    return false;
                }
                this.onLog.invoke("Cinema VideoDecoder queue error: " + th.getMessage());
                fpProcessRecoverableCodecFailure();
                obj = false;
            }
            return ((Boolean) obj).booleanValue();
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean queueBufferLocked$lambda$18$lambda$13(Function0 function0, CinemaVideoDecoder cinemaVideoDecoder, MediaCodec mediaCodec) {
        Surface surface;
        return !((Boolean) function0.invoke()).booleanValue() && cinemaVideoDecoder.codec == mediaCodec && (surface = cinemaVideoDecoder.outputSurface) != null && surface.isValid() && cinemaVideoDecoder.fpActiveOutFailure() == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit queueBufferLocked$lambda$18$lambda$14(boolean z, CinemaVideoDecoder cinemaVideoDecoder, MediaCodec mediaCodec) {
        if (!z) {
            cinemaVideoDecoder.fpDrainOutReconcileLocked(mediaCodec);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int queueBufferLocked$lambda$18$lambda$15(MediaCodec mediaCodec) {
        return mediaCodec.dequeueInputBuffer(10000L);
    }

    private final void fpProcessRecoverableCodecFailure() {
        long jFpOpRenderedFrames = fpOpRenderedFrames();
        if (jFpOpRenderedFrames > this.lastRecoveryRenderedCount) {
            this.consecutiveRecoveries = 0;
        }
        this.lastRecoveryRenderedCount = jFpOpRenderedFrames;
        this.consecutiveRecoveries++;
        fpDropCodecOnly();
        if (this.consecutiveRecoveries >= 2) {
            this.nextAllowedReconfigureNs = System.nanoTime() + 500000000;
        }
        int i = this.consecutiveRecoveries;
        if (i > 2) {
            this.lastKeyFrame = null;
            this.lastKeyFramePtsUs = 0L;
            this.onLog.invoke("Cinema VideoDecoder repeated failure (" + i + "); awaiting fresh keyframe");
        }
    }

    @Override // com.zcplay.ext.cinema.CinemaVideoFrameSink
    public synchronized void invalidateChain() {
        this.lastKeyFrame = null;
        this.lastKeyFramePtsUs = 0L;
        this.awaitingKeyFrame = true;
        this.consecutiveRecoveries = 0;
        this.nextAllowedReconfigureNs = 0L;
        fpDropCodecOnly();
    }

    private final void fpGuardOutWorkerLocked() {
        Thread thread;
        synchronized (this.outputLock) {
            if (this.outputThreadRunning && (thread = this.outputThread) != null && thread.isAlive()) {
                return;
            }
            this.outputThreadRunning = true;
            Thread thread2 = this.outputThread;
            if (thread2 == null || !thread2.isAlive()) {
                Thread thread3 = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaVideoDecoder$$ExternalSyntheticLambda7
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.fpRunOutLoop();
                    }
                }, "ZkCinema-video-out");
                thread3.setDaemon(true);
                synchronized (this.outputLock) {
                    this.outputThread = thread3;
                    Unit unit = Unit.INSTANCE;
                }
                thread3.start();
            }
        }
    }

    private final void fpHaltOutWorker() {
        Thread thread;
        synchronized (this.outputLock) {
            this.outputThreadRunning = false;
            thread = this.outputThread;
            this.outputThread = null;
            this.outputLock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
        if (thread == null || thread == Thread.currentThread()) {
            return;
        }
        thread.interrupt();
        joinUninterruptibly(thread, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpRunOutLoop() {
        MediaCodec mediaCodec;
        Pair pair;
        int iDequeueOutputBuffer;
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            synchronized (this.outputLock) {
                if (!this.outputThreadRunning) {
                    return;
                }
                mediaCodec = this.activeCodec;
                pair = null;
                if (mediaCodec == null || this.outputFailure != null || this.outputSurfaceSwitching) {
                    try {
                        this.outputLock.wait(500L);
                    } catch (InterruptedException unused) {
                        return;
                    }
                } else {
                    long jNanoTime = System.nanoTime();
                    long j = this.lastQueuedNanos;
                    long j2 = jNanoTime - j;
                    if (j == 0 || j2 > 500000000) {
                        try {
                            this.outputLock.wait(100L);
                            if (!this.outputThreadRunning || this.activeCodec != mediaCodec || this.outputFailure != null || this.outputSurfaceSwitching) {
                            }
                        } catch (InterruptedException unused2) {
                            return;
                        }
                    }
                    this.dequeuingCodec = mediaCodec;
                }
                mediaCodec = null;
            }
            if (mediaCodec != null) {
                try {
                    iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
                    th = null;
                } catch (Throwable th) {
                    th = th;
                    iDequeueOutputBuffer = -1;
                }
                synchronized (this.outputLock) {
                    this.dequeuingCodec = null;
                    this.outputLock.notifyAll();
                    if (this.activeCodec == mediaCodec) {
                        if (th != null) {
                            this.outputFailure = th;
                        } else {
                            int i = 0;
                            while (this.activeCodec == mediaCodec && this.outputThreadRunning && !this.outputSurfaceSwitching) {
                                try {
                                    if (iDequeueOutputBuffer < 0) {
                                        if (iDequeueOutputBuffer != -2) {
                                            break;
                                        }
                                        MediaFormat outputFormat = mediaCodec.getOutputFormat();
                                        Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                                        int iFpLocateDecodedDimension = fpLocateDecodedDimension(outputFormat, "crop-left", "crop-right", "width");
                                        int iFpLocateDecodedDimension2 = fpLocateDecodedDimension(outputFormat, "crop-top", "crop-bottom", "height");
                                        if (iFpLocateDecodedDimension > 0 && iFpLocateDecodedDimension2 > 0) {
                                            pair = TuplesKt.to(Integer.valueOf(iFpLocateDecodedDimension), Integer.valueOf(iFpLocateDecodedDimension2));
                                        }
                                    } else {
                                        mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                                        this.renderedFrameCount++;
                                        this.firstFrameRendered = true;
                                    }
                                    i++;
                                    if (i >= 4) {
                                        break;
                                    } else {
                                        iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                                    }
                                } catch (Throwable th2) {
                                    this.outputFailure = th2;
                                }
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
                if (pair != null) {
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    this.onLog.invoke("Cinema VideoDecoder output format changed: " + iIntValue + "x" + iIntValue2);
                    this.onDecodedSizeChanged.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                }
            }
        }
    }

    private final void fpDrainOutReconcileLocked(MediaCodec mediaCodec) {
        Object obj;
        if (this.codec != mediaCodec) {
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            CinemaVideoDecoder cinemaVideoDecoder = this;
            while (this.codec == mediaCodec) {
                int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(fpFetchReconcileRingMeta(), 0L);
                if (iDequeueOutputBuffer < 0) {
                    if (iDequeueOutputBuffer != -2) {
                        break;
                    }
                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                    Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                    int iFpLocateDecodedDimension = fpLocateDecodedDimension(outputFormat, "crop-left", "crop-right", "width");
                    int iFpLocateDecodedDimension2 = fpLocateDecodedDimension(outputFormat, "crop-top", "crop-bottom", "height");
                    if (iFpLocateDecodedDimension > 0 && iFpLocateDecodedDimension2 > 0) {
                        this.onLog.invoke("Cinema VideoDecoder output format changed: " + iFpLocateDecodedDimension + "x" + iFpLocateDecodedDimension2);
                        this.onDecodedSizeChanged.invoke(Integer.valueOf(iFpLocateDecodedDimension), Integer.valueOf(iFpLocateDecodedDimension2));
                    }
                } else {
                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, true);
                    synchronized (this.outputLock) {
                        this.renderedFrameCount++;
                    }
                    this.firstFrameRendered = true;
                }
            }
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            this.onLog.invoke("Cinema VideoDecoder drain error: " + th2.getMessage());
            fpProcessRecoverableCodecFailure();
        }
    }

    private final void fpSignalSliceQueued() {
        synchronized (this.outputLock) {
            this.lastQueuedNanos = System.nanoTime();
            this.outputLock.notifyAll();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final Throwable fpActiveOutFailure() {
        Throwable th;
        synchronized (this.outputLock) {
            th = this.outputFailure;
        }
        return th;
    }

    private final long fpOpRenderedFrames() {
        long j;
        synchronized (this.outputLock) {
            j = this.renderedFrameCount;
        }
        return j;
    }

    private final void fpOpAwaitNotDequeuingLocked(MediaCodec mediaCodec) {
        if (mediaCodec == null) {
            return;
        }
        long jNanoTime = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(500L);
        boolean z = false;
        while (this.dequeuingCodec == mediaCodec) {
            long millis = TimeUnit.NANOSECONDS.toMillis(jNanoTime - System.nanoTime());
            if (millis <= 0) {
                break;
            }
            try {
                this.outputLock.wait(millis);
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final void joinUninterruptibly(Thread thread, long timeoutMs) {
        long jNanoTime = System.nanoTime() + TimeUnit.MILLISECONDS.toNanos(timeoutMs);
        boolean z = false;
        while (thread.isAlive()) {
            long millis = TimeUnit.NANOSECONDS.toMillis(jNanoTime - System.nanoTime());
            if (millis <= 0) {
                break;
            }
            try {
                thread.join(millis);
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    private final int fpLocateDecodedDimension(MediaFormat mediaFormat, String str, String str2, String str3) {
        int integer;
        if (mediaFormat.containsKey(str) && mediaFormat.containsKey(str2) && (integer = (mediaFormat.getInteger(str2) - mediaFormat.getInteger(str)) + 1) > 0) {
            return integer;
        }
        if (mediaFormat.containsKey(str3)) {
            return mediaFormat.getInteger(str3);
        }
        return 0;
    }

    @Override // com.zcplay.ext.cinema.CinemaVideoFrameSink
    public synchronized void stopSession() {
        this.lastConfig = null;
        this.lastKeyFrame = null;
        this.lastKeyFramePtsUs = 0L;
        this.consecutiveRecoveries = 0;
        this.lastRecoveryRenderedCount = 0L;
        this.nextAllowedReconfigureNs = 0L;
        fpDropCodecOnly();
        fpHaltOutWorker();
    }

    @Override // com.zcplay.ext.cinema.CinemaVideoFrameSink, java.lang.AutoCloseable
    public synchronized void close() {
        this.outputSurface = null;
        stopSession();
    }

    private final void fpDropCodecOnly() {
        MediaCodec mediaCodec;
        synchronized (this.outputLock) {
            mediaCodec = this.activeCodec;
            this.activeCodec = null;
            this.codec = null;
            this.outputFailure = null;
            this.outputLock.notifyAll();
            fpOpAwaitNotDequeuingLocked(mediaCodec);
            Unit unit = Unit.INSTANCE;
        }
        this.activeWidth = 0;
        this.activeHeight = 0;
        this.activeCsd = null;
        this.awaitingKeyFrame = true;
        this.firstFrameRendered = false;
        if (mediaCodec != null) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaVideoDecoder cinemaVideoDecoder = this;
                mediaCodec.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.Companion;
                CinemaVideoDecoder cinemaVideoDecoder2 = this;
                mediaCodec.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX INFO: compiled from: CinemaVideoDecoder.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaVideoDecoder$Companion;", "", "<init>", "()V", "INPUT_DEQUEUE_SLICE_US", "", "INPUT_STALL_TIMEOUT_NS", "OUTPUT_DEQUEUE_TIMEOUT_US", "OUTPUT_IDLE_WAIT_MS", "OUTPUT_STILL_WAIT_MS", "OUTPUT_EXIT_WAIT_MS", "OUTPUT_BURST_MAX", "", "STILL_SCREEN_GAP_NS", "RECOVERY_COOLDOWN_NS", "MAX_CONSECUTIVE_RECOVERIES_WITH_CACHED_IDR", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
