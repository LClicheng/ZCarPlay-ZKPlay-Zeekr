package com.zcplay.ext.performance;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: RaceEngine.kt */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u0000 \u0089\u00012\u00020\u0001:\u0002\u0089\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020\rJ\u0006\u0010p\u001a\u00020nJ\u0010\u0010q\u001a\u00020n2\u0006\u0010r\u001a\u00020\u0017H\u0002J(\u0010s\u001a\u00020n2\u0006\u0010t\u001a\u00020\u00192\u0006\u0010u\u001a\u00020\u00192\u0006\u0010r\u001a\u00020\u00172\u0006\u0010v\u001a\u00020\u0019H\u0002J2\u0010w\u001a\u00020n2\u0006\u0010t\u001a\u00020\u00192\u0006\u0010u\u001a\u00020\u00192\u0006\u0010r\u001a\u00020\u00172\u0006\u0010v\u001a\u00020\u00192\b\b\u0002\u0010x\u001a\u00020\u001fH\u0002J\u0018\u0010y\u001a\u00020n2\u0006\u0010r\u001a\u00020\u00172\u0006\u0010z\u001a\u00020\u0019H\u0002J\u0010\u0010{\u001a\u00020n2\u0006\u0010|\u001a\u00020(H\u0002J(\u0010}\u001a\u00020(2\u0006\u0010r\u001a\u00020\u00172\u0006\u0010~\u001a\u00020\u00192\u0006\u0010z\u001a\u00020\u00192\u0006\u0010\u007f\u001a\u00020\u0019H\u0002J\u0011\u0010\u0080\u0001\u001a\u00020n2\u0006\u0010|\u001a\u00020(H\u0002J2\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0082\u00012\u0007\u0010\u0083\u0001\u001a\u00020(2\u000e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020(0\u0082\u00012\u0007\u0010\u0085\u0001\u001a\u00020\u001fH\u0002J\u0011\u0010\u0086\u0001\u001a\u00020n2\u0006\u0010|\u001a\u00020(H\u0002J\u0007\u0010\u0087\u0001\u001a\u00020nJ\u000f\u0010\u0088\u0001\u001a\u00020n2\u0006\u0010r\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u001c\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010$\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0012\u0010&\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010*\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010-\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010.\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u00100\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u00101\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u00109\u001a\u0004\u0018\u0001082\b\u0010\b\u001a\u0004\u0018\u000108@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\"\u0010<\u001a\u0004\u0018\u0001082\b\u0010\b\u001a\u0004\u0018\u000108@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010;R\u001e\u0010>\u001a\u0002042\u0006\u0010\b\u001a\u000204@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u001e\u0010A\u001a\u0002042\u0006\u0010\b\u001a\u000204@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bB\u0010@R\u001e\u0010C\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u001e\u0010F\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\u001f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u001e\u0010I\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010ER$\u0010K\u001a\u0004\u0018\u00010\u00192\b\u0010\b\u001a\u0004\u0018\u00010\u0019@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\bL\u0010MR$\u0010N\u001a\u0004\u0018\u00010\u00192\b\u0010\b\u001a\u0004\u0018\u00010\u0019@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\bO\u0010MR$\u0010P\u001a\u0004\u0018\u00010\u00192\b\u0010\b\u001a\u0004\u0018\u00010\u0019@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\bQ\u0010MR\u001e\u0010S\u001a\u00020R2\u0006\u0010\b\u001a\u00020R@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bT\u0010UR!\u0010V\u001a\u0012\u0012\u0004\u0012\u00020X0Wj\b\u0012\u0004\u0012\u00020X`Y¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[R!\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020(0Wj\b\u0012\u0004\u0012\u00020(`Y¢\u0006\b\n\u0000\u001a\u0004\b]\u0010[R!\u0010^\u001a\u0012\u0012\u0004\u0012\u00020(0Wj\b\u0012\u0004\u0012\u00020(`Y¢\u0006\b\n\u0000\u001a\u0004\b_\u0010[R\"\u0010`\u001a\u0004\u0018\u00010(2\b\u0010\b\u001a\u0004\u0018\u00010(@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0011\u0010c\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\bd\u0010HR\u0011\u0010e\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bf\u0010ER\u0013\u0010g\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\bh\u0010MR\u0013\u0010i\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\bj\u0010MR\u0011\u0010k\u001a\u0002048F¢\u0006\u0006\u001a\u0004\bl\u0010@¨\u0006\u008a\u0001"}, d2 = {"Lcom/zcplay/ext/performance/RaceEngine;", "", "target", "Lcom/zcplay/ext/performance/Target;", "<init>", "(Lcom/zcplay/ext/performance/Target;)V", "getTarget", "()Lcom/zcplay/ext/performance/Target;", "value", "Lcom/zcplay/ext/performance/Phase;", "phase", "getPhase", "()Lcom/zcplay/ext/performance/Phase;", "", "reason", "getReason", "()Ljava/lang/String;", "gate", "Lcom/zcplay/ext/performance/LapGate;", "stageStartDetector", "Lcom/zcplay/ext/performance/LineCrossingDetector;", "stageFinishDetector", "last", "Lcom/zcplay/ext/performance/Reading;", "armedAt", "", "Ljava/lang/Double;", "stillSince", "launchOrigin", "Lkotlin/Pair;", "rolloutPending", "", "rolloutOriginPath", "started", "origin", "altitude", "path", "pedalAt", "pedalSpeed", "zero", "Lcom/zcplay/ext/performance/Point;", "previousG", "estimate", "oldHeading", "Lcom/zcplay/ext/performance/Fix;", "gpsLateral", "gpsAt", "anchor", "slope", "lastChange", "oldAt", "consecutiveJumpCount", "", "lastGoodFix", "lastValidBearing", "manualStartLineRequested", "Lcom/zcplay/ext/performance/GateLine;", "capturedStartGate", "getCapturedStartGate", "()Lcom/zcplay/ext/performance/GateLine;", "capturedFinishGate", "getCapturedFinishGate", "count", "getCount", "()I", "changes", "getChanges", "maxGap", "getMaxGap", "()D", "slowSource", "getSlowSource", "()Z", "maxSpeedMps", "getMaxSpeedMps", "peakAccelG", "getPeakAccelG", "()Ljava/lang/Double;", "peakBrakeG", "getPeakBrakeG", "peakLatG", "getPeakLatG", "Lcom/zcplay/ext/performance/GearState;", "currentGear", "getCurrentGear", "()Lcom/zcplay/ext/performance/GearState;", "completedLaps", "Ljava/util/ArrayList;", "Lcom/zcplay/ext/performance/CompletedLap;", "Lkotlin/collections/ArrayList;", "getCompletedLaps", "()Ljava/util/ArrayList;", "samples", "getSamples", "splits", "getSplits", "point", "getPoint", "()Lcom/zcplay/ext/performance/Point;", "terminal", "getTerminal", "hz", "getHz", "bestLapSec", "getBestLapSec", "lastLapSec", "getLastLapSec", "currentLapNumber", "getCurrentLapNumber", "fail", "", "msg", "requestManualStartLine", "estimateLateral", "r", "resetRunMetrics", "t", "distance", "speed", "start", "withRollout", "resetBrakeToReady", "v", "updatePeaks", "p", "makePoint", "time", "dist", "record", "buildQuarterSplits", "", "endPoint", "traceSamples", "byDistance", "complete", "manualFinish", "feed", "Companion", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class RaceEngine {
    public static final double LAP_GPS_LOSS_TIMEOUT_SEC = 10.0d;
    public static final double ROLLOUT_1FT_METERS = 0.3048d;
    public static final double RUN_HARD_GAP_SEC = 1.0d;
    public static final double RUN_SLOW_GAP_SEC = 0.25d;
    public static final double WAIT_TIMEOUT_SEC = 600.0d;
    private Double altitude;
    private Pair<Double, Double> anchor;
    private Double armedAt;
    private GateLine capturedFinishGate;
    private GateLine capturedStartGate;
    private int changes;
    private final ArrayList<CompletedLap> completedLaps;
    private int consecutiveJumpCount;
    private int count;
    private GearState currentGear;
    private Double estimate;
    private final LapGate gate;
    private double gpsAt;
    private Double gpsLateral;
    private Reading last;
    private double lastChange;
    private Fix lastGoodFix;
    private double lastValidBearing;
    private Pair<Double, Double> launchOrigin;
    private boolean manualStartLineRequested;
    private double maxGap;
    private double maxSpeedMps;
    private double oldAt;
    private Fix oldHeading;
    private double origin;
    private double path;
    private Double peakAccelG;
    private Double peakBrakeG;
    private Double peakLatG;
    private Double pedalAt;
    private Double pedalSpeed;
    private Phase phase;
    private Point point;
    private Reading previousG;
    private String reason;
    private double rolloutOriginPath;
    private boolean rolloutPending;
    private final ArrayList<Point> samples;
    private Double slope;
    private boolean slowSource;
    private final ArrayList<Point> splits;
    private final LineCrossingDetector stageFinishDetector;
    private final LineCrossingDetector stageStartDetector;
    private double started;
    private Double stillSince;
    private final Target target;
    private Point zero;

    /* JADX INFO: compiled from: RaceEngine.kt */
    @Metadata(k = 3, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Event.values().length];
            try {
                iArr[Event.LAUNCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Event.DISTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Event.ROLL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Event.BRAKE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Event.LAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Event.DYNAMICS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final double feed$dist(double d, double d2, double d3, double d4, double d5) {
        return d + (d2 * d5 * (d3 + ((d4 - d3) * d5 * 0.5d)));
    }

    public RaceEngine(Target target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.target = target;
        this.phase = Phase.WAIT;
        this.reason = "";
        this.gate = new LapGate(25.0d);
        CustomStage customStageFpFetchCustomStage = target.fpFetchCustomStage();
        this.stageStartDetector = customStageFpFetchCustomStage != null ? new LineCrossingDetector(customStageFpFetchCustomStage.getStart()) : null;
        CustomStage customStageFpFetchCustomStage2 = target.fpFetchCustomStage();
        this.stageFinishDetector = customStageFpFetchCustomStage2 != null ? new LineCrossingDetector(customStageFpFetchCustomStage2.fpFetchFinish()) : null;
        this.gpsAt = -10.0d;
        this.currentGear = GearState.UNKNOWN;
        this.completedLaps = new ArrayList<>();
        this.samples = new ArrayList<>();
        this.splits = new ArrayList<>(4);
    }

    public final Target getTarget() {
        return this.target;
    }

    public final Phase getPhase() {
        return this.phase;
    }

    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: fpFetchCapturedLaunchGate, reason: from getter */
    public final GateLine getCapturedStartGate() {
        return this.capturedStartGate;
    }

    /* JADX INFO: renamed from: fpFetchCapturedFinishGate, reason: from getter */
    public final GateLine getCapturedFinishGate() {
        return this.capturedFinishGate;
    }

    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: fpFetchChanges, reason: from getter */
    public final int getChanges() {
        return this.changes;
    }

    /* JADX INFO: renamed from: fpFetchMaxGap, reason: from getter */
    public final double getMaxGap() {
        return this.maxGap;
    }

    /* JADX INFO: renamed from: fpFetchSlowOrigin, reason: from getter */
    public final boolean getSlowSource() {
        return this.slowSource;
    }

    /* JADX INFO: renamed from: fpFetchMaxVelMps, reason: from getter */
    public final double getMaxSpeedMps() {
        return this.maxSpeedMps;
    }

    /* JADX INFO: renamed from: fpFetchPeakAccelG, reason: from getter */
    public final Double getPeakAccelG() {
        return this.peakAccelG;
    }

    /* JADX INFO: renamed from: fpFetchPeakBrakeG, reason: from getter */
    public final Double getPeakBrakeG() {
        return this.peakBrakeG;
    }

    /* JADX INFO: renamed from: fpFetchPeakLatG, reason: from getter */
    public final Double getPeakLatG() {
        return this.peakLatG;
    }

    /* JADX INFO: renamed from: fpFetchActiveShift, reason: from getter */
    public final GearState getCurrentGear() {
        return this.currentGear;
    }

    public final ArrayList<CompletedLap> fpFetchCompletedLaps() {
        return this.completedLaps;
    }

    public final ArrayList<Point> getSamples() {
        return this.samples;
    }

    public final ArrayList<Point> fpFetchSplits() {
        return this.splits;
    }

    public final Point getPoint() {
        return this.point;
    }

    public final boolean getTerminal() {
        return this.phase == Phase.DONE || this.phase == Phase.FAILED;
    }

    public final double fpFetchHz() {
        int i = this.count;
        if (i < 2) {
            return 0.0d;
        }
        double d = i - 1;
        Reading reading = this.last;
        return d / RangesKt.coerceAtLeast((reading != null ? reading.getT() : 0.0d) - this.oldAt, 0.001d);
    }

    public final Double fpFetchBestLapSec() {
        Object next;
        Iterator<T> it = this.completedLaps.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                double dFpFetchClkSec = ((CompletedLap) next).fpFetchClkSec();
                do {
                    Object next2 = it.next();
                    double dFpFetchClkSec2 = ((CompletedLap) next2).fpFetchClkSec();
                    if (Double.compare(dFpFetchClkSec, dFpFetchClkSec2) > 0) {
                        next = next2;
                        dFpFetchClkSec = dFpFetchClkSec2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        CompletedLap completedLap = (CompletedLap) next;
        if (completedLap != null) {
            return Double.valueOf(completedLap.fpFetchClkSec());
        }
        return null;
    }

    public final Double fpFetchFinalLapSec() {
        CompletedLap completedLap = (CompletedLap) CollectionsKt.lastOrNull(this.completedLaps);
        if (completedLap != null) {
            return Double.valueOf(completedLap.fpFetchClkSec());
        }
        return null;
    }

    public final int fpFetchActiveLapNumber() {
        return this.completedLaps.size() + 1;
    }

    public final void fail(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (getTerminal()) {
            return;
        }
        this.phase = Phase.FAILED;
        this.reason = msg;
    }

    public final void fpReqCustomLaunchLine() {
        if (this.target.getEvent() != Event.LAP || getTerminal() || this.phase == Phase.RUN) {
            return;
        }
        this.manualStartLineRequested = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c0  */
    private final void fpOpEstimateLateral(Reading reading) {
        Double dValueOf;
        Fix fixFpFetchFix = reading.fpFetchFix();
        if (fixFpFetchFix == null || fixFpFetchFix.getError() > 8.0d || fixFpFetchFix.getBearing() == null || reading.getSpeed() < 6.0d) {
            fixFpFetchFix = null;
        } else {
            double t = reading.getT() - fixFpFetchFix.getT();
            if (-0.05d > t || t > 1.5d) {
                fixFpFetchFix = null;
            }
        }
        if (fixFpFetchFix == null) {
            this.oldHeading = null;
            this.gpsLateral = null;
            return;
        }
        Fix fix = this.oldHeading;
        if (fix == null) {
            this.oldHeading = fixFpFetchFix;
            return;
        }
        double t2 = fixFpFetchFix.getT() - fix.getT();
        if (t2 >= 0.35d) {
            Double bearing = fixFpFetchFix.getBearing();
            Intrinsics.checkNotNull(bearing);
            double dDoubleValue = bearing.doubleValue();
            Double bearing2 = fix.getBearing();
            Intrinsics.checkNotNull(bearing2);
            double dDoubleValue2 = (((dDoubleValue - bearing2.doubleValue()) + 540.0d) % 360.0d) - 180.0d;
            if (t2 > 1.8d || Math.abs(dDoubleValue2) >= 65.0d) {
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(((Math.toRadians(dDoubleValue2) * reading.getSpeed()) / t2) / 9.80665d);
                if (Math.abs(dValueOf.doubleValue()) >= 2.0d) {
                    dValueOf = null;
                }
            }
            this.gpsLateral = dValueOf;
            this.gpsAt = fixFpFetchFix.getT();
            this.oldHeading = fixFpFetchFix;
        }
        if (reading.getT() - this.gpsAt > 1.2d) {
            this.gpsLateral = null;
        }
    }

    private final void fpRewindRunMetrics(double d, double d2, Reading reading, double d3) {
        this.started = d;
        this.origin = d2;
        this.altitude = reading.getAltitude();
        this.oldAt = d;
        this.count = 0;
        this.changes = 0;
        this.maxGap = 0.0d;
        this.lastChange = d;
        this.maxSpeedMps = d3;
        this.peakAccelG = null;
        this.peakBrakeG = null;
        this.peakLatG = null;
        this.zero = null;
        this.samples.clear();
        this.splits.clear();
    }

    static /* synthetic */ void start$default(RaceEngine raceEngine, double d, double d2, Reading reading, double d3, boolean z, int i, Object obj) {
        raceEngine.start(d, d2, reading, d3, (i & 16) != 0 ? false : z);
    }

    private final void start(double t, double distance, Reading r, double speed, boolean withRollout) {
        this.phase = Phase.RUN;
        this.rolloutPending = withRollout;
        this.rolloutOriginPath = distance;
        fpRewindRunMetrics(t, distance, r, speed);
        if (withRollout) {
            return;
        }
        Point pointFpCraftPoint = fpCraftPoint(r, t, speed, distance);
        fpPatchPeaks(pointFpCraftPoint);
        this.samples.add(pointFpCraftPoint);
    }

    private final void fpRewindBrakeToPrimed(Reading reading, double d) {
        this.phase = Phase.READY;
        this.rolloutPending = false;
        this.samples.clear();
        this.splits.clear();
        this.pedalAt = null;
        this.pedalSpeed = null;
        this.zero = null;
        this.maxSpeedMps = 0.0d;
        this.peakAccelG = null;
        this.peakBrakeG = null;
        this.peakLatG = null;
        this.point = fpCraftPoint(reading, reading.getT(), d, this.path);
    }

    private final void fpPatchPeaks(Point point) {
        if (point.getSpeed() > this.maxSpeedMps) {
            this.maxSpeedMps = point.getSpeed();
        }
        Double dFpFetchLonG = point.fpFetchLonG();
        if (dFpFetchLonG != null) {
            double dDoubleValue = dFpFetchLonG.doubleValue();
            if (dDoubleValue > 0.0d) {
                Double d = this.peakAccelG;
                if (d == null || dDoubleValue > d.doubleValue()) {
                    this.peakAccelG = Double.valueOf(dDoubleValue);
                }
            } else if (dDoubleValue < 0.0d) {
                double d2 = -dDoubleValue;
                Double d3 = this.peakBrakeG;
                if (d3 == null || d2 > d3.doubleValue()) {
                    this.peakBrakeG = Double.valueOf(d2);
                }
            }
        }
        Double dFpFetchLatG = point.fpFetchLatG();
        if (dFpFetchLatG != null) {
            double dAbs = Math.abs(dFpFetchLatG.doubleValue());
            Double d4 = this.peakLatG;
            if (d4 == null || dAbs > d4.doubleValue()) {
                this.peakLatG = Double.valueOf(dAbs);
            }
        }
    }

    private final Point fpCraftPoint(Reading reading, double d, double d2, double d3) {
        Double dValueOf;
        boolean z = this.phase == Phase.RUN && !this.rolloutPending;
        Double d4 = this.altitude;
        if (d4 != null) {
            double dDoubleValue = d4.doubleValue();
            Double altitude = reading.getAltitude();
            dValueOf = altitude != null ? Double.valueOf(altitude.doubleValue() - dDoubleValue) : null;
        } else {
            dValueOf = null;
        }
        double dMax = z ? Math.max(0.0d, d - this.started) : 0.0d;
        double dMax2 = z ? Math.max(0.0d, d3 - this.origin) : 0.0d;
        Double dFpFetchLonG = reading.fpFetchLonG();
        if (dFpFetchLonG == null) {
            dFpFetchLonG = this.estimate;
        }
        Double d5 = dFpFetchLonG;
        Double dFpFetchLatG = reading.fpFetchLatG();
        if (dFpFetchLatG == null) {
            dFpFetchLatG = this.gpsLateral;
        }
        Double d6 = dFpFetchLatG;
        Double d7 = this.pedalAt;
        return new Point(dMax, d2, dMax2, d5, d6, reading, d7 != null ? Double.valueOf(Math.max(0.0d, d3 - d7.doubleValue())) : null, this.pedalSpeed, reading.getAltitude() != null ? this.slope : null, dValueOf);
    }

    private final void record(Point p) {
        int i;
        if (this.samples.isEmpty() || p.getTime() > ((Point) CollectionsKt.last(this.samples)).getTime()) {
            this.samples.add(p);
            if (this.samples.size() > 3000) {
                IntProgression intProgressionStep = RangesKt.step(RangesKt.until(2, this.samples.size()), 2);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                int i2 = 1;
                if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                    while (true) {
                        ArrayList<Point> arrayList = this.samples;
                        i = i2 + 1;
                        arrayList.set(i2, arrayList.get(first));
                        if (first == last) {
                            break;
                        }
                        first += step;
                        i2 = i;
                    }
                    i2 = i;
                }
                ArrayList<Point> arrayList2 = this.samples;
                arrayList2.subList(i2, arrayList2.size()).clear();
            }
        }
    }

    private final List<Point> fpComposeQuarterSplits(Point point, List<Point> list, boolean z) {
        int i = 4;
        ArrayList arrayList = new ArrayList(4);
        double dBuildQuarterSplits$axis = buildQuarterSplits$axis(z, point);
        int i2 = 1;
        while (i2 < 5) {
            double d = (((double) i2) / 4.0d) * dBuildQuarterSplits$axis;
            Iterator<Point> it = list.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                }
                if (buildQuarterSplits$axis(z, it.next()) >= d) {
                    break;
                }
                i3++;
            }
            if (i3 <= 0 || i2 == i) {
                arrayList.add(point);
            } else {
                Point point2 = list.get(i3 - 1);
                Point point3 = list.get(i3);
                double dCoerceIn = RangesKt.coerceIn((d - buildQuarterSplits$axis(z, point2)) / RangesKt.coerceAtLeast(buildQuarterSplits$axis(z, point3) - buildQuarterSplits$axis(z, point2), 1.0E-9d), 0.0d, 1.0d);
                arrayList.add(point3.copy((1016 & 1) != 0 ? point3.time : ((point3.getTime() - point2.getTime()) * dCoerceIn) + point2.getTime(), (1016 & 2) != 0 ? point3.speed : point2.getSpeed() + (dCoerceIn * (point3.getSpeed() - point2.getSpeed())), (1016 & 4) != 0 ? point3.distance : point2.getDistance() + ((point3.getDistance() - point2.getDistance()) * dCoerceIn), (1016 & 8) != 0 ? point3.lonG : null, (1016 & 16) != 0 ? point3.latG : null, (1016 & 32) != 0 ? point3.input : null, (1016 & 64) != 0 ? point3.pedalDistance : null, (1016 & 128) != 0 ? point3.pedalSpeed : null, (1016 & 256) != 0 ? point3.slope : null, (1016 & 512) != 0 ? point3.rise : null));
            }
            i2++;
            dBuildQuarterSplits$axis = dBuildQuarterSplits$axis;
            i = 4;
        }
        return arrayList;
    }

    private static final double buildQuarterSplits$axis(boolean z, Point point) {
        return z ? point.getDistance() : point.getTime();
    }

    private final void complete(Point p) {
        Fix fix;
        while (!this.samples.isEmpty() && ((Point) CollectionsKt.last(this.samples)).getTime() >= p.getTime()) {
            ArrayList<Point> arrayList = this.samples;
            arrayList.remove(CollectionsKt.getLastIndex(arrayList));
        }
        fpPatchPeaks(p);
        record(p);
        this.point = p;
        this.phase = Phase.DONE;
        if (this.target.getEvent() == Event.LAP || this.target.getEvent() == Event.DYNAMICS) {
            this.splits.clear();
            this.splits.addAll(fpComposeQuarterSplits(p, this.samples, this.target.getEvent() == Event.LAP));
        }
        if (!this.target.fpVerifyFreeStage() || (fix = this.lastGoodFix) == null) {
            return;
        }
        double dFpFetchLat = fix.fpFetchLat();
        double dFpFetchLon = fix.fpFetchLon();
        Double bearing = fix.getBearing();
        this.capturedFinishGate = new GateLine(dFpFetchLat, dFpFetchLon, bearing != null ? bearing.doubleValue() : this.lastValidBearing, 25.0d);
    }

    public final void fpCustomFinish() {
        Object next;
        if (getTerminal()) {
            return;
        }
        Point point = this.point;
        if (this.target.getEvent() == Event.DYNAMICS && this.phase == Phase.RUN) {
            if ((point != null ? point.getTime() : 0.0d) >= 1.0d) {
                Intrinsics.checkNotNull(point);
                complete(point);
                return;
            }
        }
        if (this.target.getEvent() != Event.LAP || !this.target.fpVerifyCircuitMultiLap() || this.completedLaps.isEmpty()) {
            if (this.target.getEvent() == Event.LAP && this.phase == Phase.RUN) {
                if ((point != null ? point.getTime() : 0.0d) >= 2.0d) {
                    if ((point != null ? point.getDistance() : 0.0d) >= 10.0d) {
                        Intrinsics.checkNotNull(point);
                        complete(point);
                        return;
                    }
                }
            }
            fail("已取消，本次不计成绩");
            return;
        }
        Iterator<T> it = this.completedLaps.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                double dFpFetchClkSec = ((CompletedLap) next).fpFetchClkSec();
                do {
                    Object next2 = it.next();
                    double dFpFetchClkSec2 = ((CompletedLap) next2).fpFetchClkSec();
                    if (Double.compare(dFpFetchClkSec, dFpFetchClkSec2) > 0) {
                        next = next2;
                        dFpFetchClkSec = dFpFetchClkSec2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Intrinsics.checkNotNull(next);
        CompletedLap completedLap = (CompletedLap) next;
        this.samples.clear();
        this.samples.addAll(completedLap.getSamples());
        this.splits.clear();
        this.splits.addAll(completedLap.fpFetchSplits());
        this.maxSpeedMps = Math.max(this.maxSpeedMps, completedLap.fpFetchMaxVelMps());
        this.point = completedLap.getPoint();
        this.phase = Phase.DONE;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0240  */
    /* JADX WARN: Code duplicated, block: B:118:0x0287  */
    /* JADX WARN: Code duplicated, block: B:121:0x028c  */
    /* JADX WARN: Code duplicated, block: B:168:0x038d  */
    /* JADX WARN: Code duplicated, block: B:282:0x0688  */
    /* JADX WARN: Code duplicated, block: B:360:0x0834  */
    /* JADX WARN: Code duplicated, block: B:361:0x0837  */
    /* JADX WARN: Code duplicated, block: B:365:0x0847  */
    /* JADX WARN: Code duplicated, block: B:372:0x085d  */
    /* JADX WARN: Code duplicated, block: B:375:0x08be  */
    /* JADX WARN: Code duplicated, block: B:378:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:380:0x08e5 A[LOOP:3: B:376:0x08c7->B:380:0x08e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:383:0x095d  */
    /* JADX WARN: Code duplicated, block: B:461:0x0aba  */
    /* JADX WARN: Code duplicated, block: B:463:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:465:0x0ad8  */
    /* JADX WARN: Code duplicated, block: B:466:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:469:0x0aed  */
    /* JADX WARN: Code duplicated, block: B:474:0x0b2d A[LOOP:4: B:423:0x0a06->B:474:0x0b2d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:487:0x0857 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:0x08ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:495:0x0b29 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v19 kotlin.Pair<java.lang.Double, java.lang.Double>, still in use, count: 2, list:
          (r7v19 kotlin.Pair<java.lang.Double, java.lang.Double>) from 0x0830: PHI (r7 I:??) = (r7v12 kotlin.Pair<java.lang.Double, java.lang.Double>), (r7v19 kotlin.Pair<java.lang.Double, java.lang.Double>) binds: [B:357:0x082f, B:485:0x0830] A[DONT_GENERATE, DONT_INLINE]
          (r7v19 kotlin.Pair<java.lang.Double, java.lang.Double>) from 0x0824: CHECK_CAST (com.zcplay.ext.performance.Point) (r7v19 kotlin.Pair<java.lang.Double, java.lang.Double>)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final void feed(com.zcplay.ext.performance.Reading r60) {
        /*
            Method dump skipped, instruction units count: 2932
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zcplay.ext.performance.RaceEngine.feed(com.zcplay.ext.performance.Reading):void");
    }

    private static final double feed$at(Reading reading, double d, double d2) {
        return reading.getT() - (d * (1.0d - d2));
    }

    private static final double feed$ratio(double d, double d2, double d3) {
        if (d == d2) {
            return 1.0d;
        }
        return RangesKt.coerceIn((d3 - d2) / (d - d2), 0.0d, 1.0d);
    }
}
