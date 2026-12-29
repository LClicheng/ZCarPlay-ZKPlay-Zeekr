package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MediaClockTrim.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0000\u0018\u0000 22\u00020\u0001:\u000212B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005J\u0006\u0010\u001d\u001a\u00020\u001bJ4\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\t2\b\b\u0002\u0010%\u001a\u00020\u0007J(\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0007H\u0002J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0007H\u0002J\u0018\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007H\u0002J\u0015\u0010/\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaClockTrim;", "", "sampleRate", "", "targetFrames", "", "integral", "", "measuresTarget", "", "minTargetFrames", "<init>", "(IJDZJ)V", "level", "Ljava/lang/Double;", "value", "lastSampleNs", "getLastSampleNs", "()J", "lastBuffered", "lastUpdateNs", "Ljava/lang/Long;", "compressedBacklog", "recoveryUntilNs", "measuring", "Lcom/shilapi/xcertplay/media/MediaClockTrim$Measuring;", "onUnderrun", "", "nowNs", "measureAgain", "rate", "getRate", "()I", "sample", "queuedFrames", "compressedFrames", "headMoving", "arrivedFrameNs", "addToMeasurement", "measure", "elapsedNs", "meanSinceLastWrite", "error", "frames", "drainedMean", "start", "drained", "rateDue", "(J)Ljava/lang/Integer;", "Measuring", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MediaClockTrim {
    public static final double AVERAGE_NS = 5.0E9d;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final double HALVES_AGREE_SECONDS = 0.2d;
    public static final double KI = 0.001d;
    public static final double KP = 0.03d;
    public static final double MAX_STEP_SECONDS = 2.0d;
    public static final double MAX_TRIM = 0.015d;
    public static final long MEASURE_HALF_NS = 1500000000;
    public static final long STALE_NS = 1000000000;
    public static final long UPDATE_NS = 1000000000;
    private static volatile double learnedTrim;
    private boolean compressedBacklog;
    private double integral;
    private long lastBuffered;
    private long lastSampleNs;
    private Long lastUpdateNs;
    private Double level;
    private final boolean measuresTarget;
    private Measuring measuring;
    private final long minTargetFrames;
    private int rate;
    private long recoveryUntilNs;
    private final int sampleRate;
    private long targetFrames;

    private final double fpOpDrainedMean(double d, double d2) {
        if (d2 <= 0.0d) {
            return d;
        }
        return d2 <= d ? d - (d2 / ((double) 2)) : (d * d) / (((double) 2) * d2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaClockTrim(int i, long j, double d, boolean z, long j2) {
        this.sampleRate = i;
        this.targetFrames = j;
        this.integral = d;
        this.measuresTarget = z;
        this.minTargetFrames = j2;
        this.recoveryUntilNs = Long.MIN_VALUE;
        Measuring measuring = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (z) {
            measuring = new Measuring(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        this.measuring = measuring;
        this.rate = i;
    }

    public /* synthetic */ MediaClockTrim(int i, long j, double d, boolean z, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, (i2 & 4) != 0 ? learnedTrim : d, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? 0L : j2);
    }

    /* JADX INFO: compiled from: MediaClockTrim.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaClockTrim$Measuring;", "", "halfStartNs", "", "earlierHalfMean", "", "<init>", "(Ljava/lang/Long;Ljava/lang/Double;)V", "getHalfStartNs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEarlierHalfMean", "()Ljava/lang/Double;", "Ljava/lang/Double;", "levelFrameNs", "getLevelFrameNs", "()D", "setLevelFrameNs", "(D)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class Measuring {
        private final Double earlierHalfMean;
        private final Long halfStartNs;
        private double levelFrameNs;

        /* JADX WARN: Multi-variable type inference failed */
        public Measuring() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public Measuring(Long l, Double d) {
            this.halfStartNs = l;
            this.earlierHalfMean = d;
        }

        public /* synthetic */ Measuring(Long l, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : d);
        }

        /* JADX INFO: renamed from: fpFetchEarlierHalfMean, reason: from getter */
        public final Double getEarlierHalfMean() {
            return this.earlierHalfMean;
        }

        /* JADX INFO: renamed from: fpFetchHalfLaunchNs, reason: from getter */
        public final Long getHalfStartNs() {
            return this.halfStartNs;
        }

        public final void fpAssignTierSliceNs(double d) {
            this.levelFrameNs = d;
        }

        /* JADX INFO: renamed from: fpFetchTierSliceNs, reason: from getter */
        public final double getLevelFrameNs() {
            return this.levelFrameNs;
        }
    }

    /* JADX INFO: renamed from: fpFetchFinalSampleNs, reason: from getter */
    public final long getLastSampleNs() {
        return this.lastSampleNs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onUnderrun(long nowNs) {
        this.recoveryUntilNs = nowNs + 3000000000L;
        this.integral = 0.0d;
        learnedTrim = 0.0d;
        Measuring measuring = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        this.lastUpdateNs = null;
        this.level = null;
        if (this.measuresTarget) {
            measuring = new Measuring(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        this.measuring = measuring;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void fpGaugeAgain() {
        if (this.measuresTarget) {
            this.measuring = new Measuring(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    public final int getRate() {
        return this.rate;
    }

    public final void sample(long queuedFrames, long nowNs, long compressedFrames, boolean headMoving, double arrivedFrameNs) {
        long j;
        Double dValueOf;
        long j2 = this.targetFrames;
        if (j2 <= 0) {
            return;
        }
        this.compressedBacklog = compressedFrames > j2;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(queuedFrames, 0L) + RangesKt.coerceIn(compressedFrames, 0L, ((long) this.sampleRate) * 16);
        long j3 = nowNs - this.lastSampleNs;
        double dFpOpDrainedMean = fpOpDrainedMean(this.lastBuffered, (((long) this.rate) * j3) / 1.0E9d) + (j3 > 0 ? arrivedFrameNs / j3 : 0.0d);
        Measuring measuring = this.measuring;
        if (measuring == null) {
            j = nowNs;
            Double d = this.level;
            if (d == null || j3 > 1000000000) {
                dValueOf = Double.valueOf(error(jCoerceAtLeast));
            } else {
                dValueOf = Double.valueOf(d.doubleValue() + ((error(dFpOpDrainedMean) - d.doubleValue()) * (1.0d - Math.exp((-j3) / 5.0E9d))));
            }
            this.level = dValueOf;
        } else {
            if (!headMoving) {
                return;
            }
            j = nowNs;
            fpAppendToMeasurement(measuring, j, j3, dFpOpDrainedMean);
        }
        this.lastBuffered = jCoerceAtLeast;
        this.lastSampleNs = j;
    }

    private final void fpAppendToMeasurement(Measuring measuring, long j, long j2, double d) {
        Long halfStartNs = measuring.getHalfStartNs();
        Double d2 = null;
        if (halfStartNs == null) {
            this.measuring = new Measuring(Long.valueOf(j), d2, 2, d2);
            return;
        }
        measuring.fpAssignTierSliceNs(measuring.getLevelFrameNs() + (d * j2));
        if (j - halfStartNs.longValue() < 1500000000) {
            return;
        }
        double levelFrameNs = measuring.getLevelFrameNs() / (j - halfStartNs.longValue());
        Double earlierHalfMean = measuring.getEarlierHalfMean();
        if (earlierHalfMean == null || Math.abs(levelFrameNs - earlierHalfMean.doubleValue()) > ((double) this.sampleRate) * 0.2d) {
            this.measuring = new Measuring(Long.valueOf(j), Double.valueOf(levelFrameNs));
            return;
        }
        this.targetFrames = Math.max(MathKt.roundToLong(earlierHalfMean.doubleValue()), this.minTargetFrames);
        this.level = Double.valueOf(0.0d);
        this.measuring = null;
    }

    private final double error(double frames) {
        long j = this.targetFrames;
        return (frames - j) / j;
    }

    public final Integer fpFreqDue(long j) {
        if (j < this.recoveryUntilNs) {
            int i = this.rate;
            int i2 = this.sampleRate;
            if (i == i2) {
                return null;
            }
            this.rate = i2;
            return Integer.valueOf(i2);
        }
        if (this.measuring != null) {
            int iRoundToInt = MathKt.roundToInt(((double) this.sampleRate) * (this.integral + 1.0d));
            if (iRoundToInt == this.rate) {
                return null;
            }
            this.rate = iRoundToInt;
            return Integer.valueOf(iRoundToInt);
        }
        Double d = this.level;
        if (d == null) {
            return null;
        }
        double dDoubleValue = d.doubleValue();
        if (j - this.lastSampleNs > 1000000000) {
            return null;
        }
        Long l = this.lastUpdateNs;
        if (l != null && j - l.longValue() < 1000000000) {
            return null;
        }
        double dCoerceAtMost = l == null ? 0.0d : RangesKt.coerceAtMost((j - l.longValue()) / 1.0E9d, 2.0d);
        this.lastUpdateNs = Long.valueOf(j);
        if (!this.compressedBacklog) {
            double dCoerceIn = RangesKt.coerceIn(this.integral + (0.001d * dDoubleValue * dCoerceAtMost), -0.015d, 0.015d);
            this.integral = dCoerceIn;
            learnedTrim = dCoerceIn;
        }
        int iRoundToInt2 = MathKt.roundToInt(((double) this.sampleRate) * (RangesKt.coerceIn((dDoubleValue * 0.03d) + this.integral, -0.015d, 0.015d) + 1.0d));
        if (iRoundToInt2 == this.rate) {
            return null;
        }
        this.rate = iRoundToInt2;
        return Integer.valueOf(iRoundToInt2);
    }

    /* JADX INFO: compiled from: MediaClockTrim.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/media/MediaClockTrim$Companion;", "", "<init>", "()V", "MAX_TRIM", "", "KP", "KI", "AVERAGE_NS", "UPDATE_NS", "", "STALE_NS", "MAX_STEP_SECONDS", "MEASURE_HALF_NS", "HALVES_AGREE_SECONDS", "learnedTrim", "getLearnedTrim", "()D", "setLearnedTrim", "(D)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void fpAssignLearnedClip(double d) {
            MediaClockTrim.learnedTrim = d;
        }

        public final double fpFetchLearnedClip() {
            return MediaClockTrim.learnedTrim;
        }
    }
}
