package com.shilapi.xcertplay.media;

import com.shilapi.xcertplay.DiagnosticLog;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VideoStats.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\fJ\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u001aJ\u000e\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0006J\u0006\u0010 \u001a\u00020\u001aJ\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u0006J\b\u0010\"\u001a\u00020\u0003H\u0002J\b\u0010#\u001a\u0004\u0018\u00010\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoStats;", "", "label", "", "nanoTime", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "windowStartNs", "lastArrivalNs", "received", "", "rendered", "recoveries", "bytes", "maxArrivalGapNs", "touchSamples", "touchLatencySumNs", "maxTouchLatencyNs", "decodeMicros", "", "decodeSamples", "late", "pacingDelayNanos", "onReceived", "", "size", "onRendered", "onRecovery", "onDecodeLatency", "ns", "onLate", "onPacingDelay", "decodeSummary", "logIfDue", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoStats {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long IDLE_GAP_NS = 2000000000;

    @Deprecated
    public static final String TAG = "DiPlay-VideoStats";

    @Deprecated
    public static final long WINDOW_NS = 5000000000L;
    private long bytes;
    private final int[] decodeMicros;
    private int decodeSamples;
    private final String label;
    private long lastArrivalNs;
    private int late;
    private long maxArrivalGapNs;
    private long maxTouchLatencyNs;
    private final Function0<Long> nanoTime;
    private long pacingDelayNanos;
    private int received;
    private int recoveries;
    private int rendered;
    private long touchLatencySumNs;
    private int touchSamples;
    private long windowStartNs;

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoStats() {
        String str = null;
        this(str, str, 3, str);
    }

    public VideoStats(String str, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(function0, "nanoTime");
        this.label = str;
        this.nanoTime = function0;
        this.windowStartNs = ((Number) function0.invoke()).longValue();
        this.decodeMicros = new int[1024];
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.VideoStats$1, reason: invalid class name */
    /* JADX INFO: compiled from: VideoStats.kt */
    @Metadata(k = VideoDecoder.PAUSE_HELD_FRAMES, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m10invoke() {
            return Long.valueOf(System.nanoTime());
        }
    }

    public /* synthetic */ VideoStats(String str, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final synchronized void fpOpOnReceived(int i) {
        long jLongValue = ((Number) this.nanoTime.invoke()).longValue();
        long j = this.lastArrivalNs;
        long j2 = jLongValue - j;
        if (j != 0 && j2 < IDLE_GAP_NS) {
            this.maxArrivalGapNs = Math.max(this.maxArrivalGapNs, j2);
        }
        this.lastArrivalNs = jLongValue;
        long jOnFrame = this.label.length() == 0 ? TouchLatencyProbe.INSTANCE.onFrame(jLongValue) : -1L;
        if (jOnFrame >= 0) {
            this.touchSamples++;
            this.touchLatencySumNs += jOnFrame;
            this.maxTouchLatencyNs = Math.max(this.maxTouchLatencyNs, jOnFrame);
        }
        this.received++;
        this.bytes += (long) i;
    }

    public final synchronized void fpOpOnRendered() {
        this.rendered++;
    }

    public final synchronized void fpOnRescue() {
        this.recoveries++;
    }

    public final synchronized void fpOnUnpackLatency(long j) {
        int i = this.decodeSamples;
        int[] iArr = this.decodeMicros;
        if (i < iArr.length) {
            this.decodeSamples = i + 1;
            iArr[i] = (int) RangesKt.coerceIn(j / ((long) 1000), 0L, 2147483647L);
        }
    }

    public final synchronized void fpOpOnLate() {
        this.late++;
    }

    public final synchronized void fpOnPacingWait(long j) {
        this.pacingDelayNanos = j;
    }

    private final String fpUnpackBrief() {
        int i = this.decodeSamples;
        String str = "";
        if (i == 0) {
            return "";
        }
        int[] iArrCopyOf = Arrays.copyOf(this.decodeMicros, i);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        ArraysKt.sort(iArrCopyOf);
        long j = this.pacingDelayNanos;
        if (j > 0) {
            str = String.format(" delay=%dms", Arrays.copyOf(new Object[]{Long.valueOf(j / ((long) 1000000))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        String str2 = String.format(" decode p50=%dms p90=%dms late=%d", Arrays.copyOf(new Object[]{Integer.valueOf(decodeSummary$percentileMs(iArrCopyOf, this, 50)), Integer.valueOf(decodeSummary$percentileMs(iArrCopyOf, this, 90)), Integer.valueOf(this.late)}, 3));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2 + str;
    }

    private static final int decodeSummary$percentileMs(int[] iArr, VideoStats videoStats, int i) {
        return iArr[((videoStats.decodeSamples - 1) * i) / 100] / 1000;
    }

    public final synchronized String fpTraceIfDue() {
        long jLongValue = ((Number) this.nanoTime.invoke()).longValue();
        long j = jLongValue - this.windowStartNs;
        if (j < WINDOW_NS) {
            return null;
        }
        double d = j / 1.0E9d;
        if (this.received == 0 && this.touchSamples == 0) {
            this.windowStartNs = jLongValue;
            return null;
        }
        int i = this.touchSamples;
        long j2 = i == 0 ? -1L : (this.touchLatencySumNs / ((long) i)) / ((long) 1000000);
        long j3 = 1000000;
        String str = String.format("video stats" + this.label + " rx=%.1ffps shown=%.1ffps maxGap=%dms kbps=%d recoveries=%d touch2frame avg=%dms max=%dms n=%d touchSendMax=%dms", Arrays.copyOf(new Object[]{Double.valueOf(((double) this.received) / d), Double.valueOf(((double) this.rendered) / d), Long.valueOf(this.maxArrivalGapNs / j3), Long.valueOf((long) (((this.bytes * ((long) 8)) / ((long) 1000)) / d)), Integer.valueOf(this.recoveries), Long.valueOf(j2), Long.valueOf(this.maxTouchLatencyNs / j3), Integer.valueOf(this.touchSamples), Long.valueOf(TouchLatencyProbe.INSTANCE.fpFetchMaxTransmitNs() / j3)}, 9));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = str + fpUnpackBrief();
        TouchLatencyProbe.INSTANCE.fpAssignMaxTransmitNs(0L);
        DiagnosticLog.i(TAG, str2);
        this.windowStartNs = jLongValue;
        this.received = 0;
        this.rendered = 0;
        this.recoveries = 0;
        this.bytes = 0L;
        this.maxArrivalGapNs = 0L;
        this.touchSamples = 0;
        this.touchLatencySumNs = 0L;
        this.maxTouchLatencyNs = 0L;
        this.decodeSamples = 0;
        this.late = 0;
        return str2;
    }

    /* JADX INFO: compiled from: VideoStats.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/media/VideoStats$Companion;", "", "<init>", "()V", "TAG", "", "WINDOW_NS", "", "IDLE_GAP_NS", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
