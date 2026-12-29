package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: EngineSynthCore.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0013\n\u0002\b#\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010S\u001a\u00020TJ\b\u0010U\u001a\u00020 H\u0002J \u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020%2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020 H\u0002JF\u0010[\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\u00032\u0006\u0010_\u001a\u00020 2\u0006\u0010`\u001a\u00020 2\u0006\u0010a\u001a\u00020 2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020 2\u0006\u0010e\u001a\u00020%JX\u0010f\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\u00032\u0006\u0010g\u001a\u00020\u00032\u0006\u0010_\u001a\u00020 2\u0006\u0010`\u001a\u00020 2\u0006\u0010a\u001a\u00020 2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020 2\u0006\u0010e\u001a\u00020%2\b\b\u0002\u0010h\u001a\u00020%JH\u0010i\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\u00032\u0006\u0010j\u001a\u00020 2\u0006\u0010k\u001a\u00020 2\u0006\u0010l\u001a\u00020 2\u0006\u0010m\u001a\u00020 2\u0006\u0010n\u001a\u00020 2\u0006\u0010o\u001a\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0005R\u001e\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u001e\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020 @BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b$\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006p"}, d2 = {"Lcom/zcplay/ext/performance/EngineSynthCore;", "", "sampleRate", "", "<init>", "(I)V", "box", "Lcom/zcplay/ext/performance/SoundDrivetrain;", "field", "Lcom/zcplay/ext/performance/EngineSoundField;", "flatSamples", "Lcom/zcplay/ext/performance/EngineClips;", "getFlatSamples", "()Lcom/zcplay/ext/performance/EngineClips;", "setFlatSamples", "(Lcom/zcplay/ext/performance/EngineClips;)V", "v8Samples", "getV8Samples", "setV8Samples", "mode", "Lcom/zcplay/ext/performance/DriveMode;", "getMode", "()Lcom/zcplay/ext/performance/DriveMode;", "setMode", "(Lcom/zcplay/ext/performance/DriveMode;)V", "value", "profile", "getProfile", "()I", "setProfile", "virtualGear", "getVirtualGear", "", "currentRpm", "getCurrentRpm", "()D", "isSilent", "", "()Z", "bodyL", "Lcom/zcplay/ext/performance/SmoothBiquad;", "bodyR", "throatF", "lpfL", "lpfR", "evLpf", "dt", "pipeDelay", "", "delayPtr", "halfPhase", "seed", "pitchDrift", "ampDrift", "load", "presence", "volume", "flap", "resonance", "combustionSmooth", "airLp1", "airLp2", "turboPhase", "bfActive", "bfTime", "bfDur", "bfPhase", "bfFreqStart", "bfFreqEnd", "bfDecayRate", "bfLevel", "bfPan", "bfRumbleLp", "bfBarkLp", "secondaryDelay", "secondaryLevel", "evPhaseL", "evPhaseR", "regenPhase", "prevSpeed", "evShift", "evBrake", "wasActive", "reset", "", "noise", "triggerBackfire", "v8", "event", "Lcom/zcplay/ext/performance/ExhaustEvent;", "level", "renderStereoPcm16", "out", "", "frames", "speedMps", "throttle", "brake", "gear", "Lcom/zcplay/ext/performance/GearState;", "masterGain", "signalActive", "render", "mask", "measuredPedal", "electric", "speed", "th", "br", "gain", "awake", "seconds", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class EngineSynthCore {
    private double airLp1;
    private double airLp2;
    private double ampDrift;
    private boolean bfActive;
    private double bfBarkLp;
    private double bfDecayRate;
    private double bfDur;
    private double bfFreqEnd;
    private double bfFreqStart;
    private double bfLevel;
    private double bfPan;
    private double bfPhase;
    private double bfRumbleLp;
    private double bfTime;
    private final SmoothBiquad bodyL;
    private final SmoothBiquad bodyR;
    private final SoundDrivetrain box;
    private double combustionSmooth;
    private volatile double currentRpm;
    private int delayPtr;
    private final double dt;
    private double evBrake;
    private final SmoothBiquad evLpf;
    private double evPhaseL;
    private double evPhaseR;
    private double evShift;
    private final EngineSoundField field;
    private double flap;
    private EngineClips flatSamples;
    private double halfPhase;
    private double load;
    private final SmoothBiquad lpfL;
    private final SmoothBiquad lpfR;
    private DriveMode mode;
    private final double[] pipeDelay;
    private double pitchDrift;
    private double presence;
    private double prevSpeed;
    private int profile;
    private double regenPhase;
    private double resonance;
    private final int sampleRate;
    private int secondaryDelay;
    private double secondaryLevel;
    private int seed;
    private final SmoothBiquad throatF;
    private double turboPhase;
    private EngineClips v8Samples;
    private volatile int virtualGear;
    private double volume;
    private boolean wasActive;

    /* JADX INFO: compiled from: EngineSynthCore.kt */
    @Metadata(k = 3, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ExhaustEvent.values().length];
            try {
                iArr[ExhaustEvent.SHIFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExhaustEvent.LIFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ExhaustEvent.CRACKLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ExhaustEvent.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DriveMode.values().length];
            try {
                iArr2[DriveMode.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DriveMode.SPORT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DriveMode.SPORT_PLUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public EngineSynthCore() {
        this(0, 1, null);
    }

    public EngineSynthCore(int i) {
        this.sampleRate = i;
        this.box = new SoundDrivetrain();
        this.field = new EngineSoundField();
        this.mode = DriveMode.SPORT;
        this.virtualGear = 1;
        this.currentRpm = 940.0d;
        this.bodyL = new SmoothBiquad(i);
        this.bodyR = new SmoothBiquad(i);
        this.throatF = new SmoothBiquad(i);
        this.lpfL = new SmoothBiquad(i);
        this.lpfR = new SmoothBiquad(i);
        this.evLpf = new SmoothBiquad(i);
        this.dt = 1.0d / ((double) i);
        this.pipeDelay = new double[1024];
        this.seed = 987522945;
        this.combustionSmooth = 1.0d;
        this.bfDur = 0.1d;
        this.bfFreqStart = 96.0d;
        this.bfFreqEnd = 40.0d;
        this.bfDecayRate = 3.5d;
    }

    public /* synthetic */ EngineSynthCore(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EngineAudioBufferPlan.SAMPLE_RATE : i);
    }

    public final void fpAssignFlatSamples(EngineClips engineClips) {
        this.flatSamples = engineClips;
    }

    /* JADX INFO: renamed from: fpFetchFlatSamples, reason: from getter */
    public final EngineClips getFlatSamples() {
        return this.flatSamples;
    }

    public final void fpAssignV8Samples(EngineClips engineClips) {
        this.v8Samples = engineClips;
    }

    /* JADX INFO: renamed from: fpFetchV8Samples, reason: from getter */
    public final EngineClips getV8Samples() {
        return this.v8Samples;
    }

    public final DriveMode getMode() {
        return this.mode;
    }

    public final void setMode(DriveMode driveMode) {
        Intrinsics.checkNotNullParameter(driveMode, "<set-?>");
        this.mode = driveMode;
    }

    public final int getProfile() {
        return this.profile;
    }

    public final void setProfile(int i) {
        int iNormalize = SoundProfile.INSTANCE.normalize(i);
        if (iNormalize != this.profile) {
            this.profile = iNormalize;
            reset();
        }
    }

    /* JADX INFO: renamed from: fpFetchVirtualShift, reason: from getter */
    public final int getVirtualGear() {
        return this.virtualGear;
    }

    /* JADX INFO: renamed from: fpFetchActiveRpm, reason: from getter */
    public final double getCurrentRpm() {
        return this.currentRpm;
    }

    public final boolean isSilent() {
        return this.presence <= 1.0E-5d || this.volume <= 1.0E-5d;
    }

    public final void reset() {
        this.box.reset(this.profile == 2 ? EngineSpec.TWIN_TURBO_V8 : EngineSpec.FLAT_SIX);
        this.currentRpm = this.box.getRpm();
        this.virtualGear = 1;
        this.bodyL.clear();
        this.bodyR.clear();
        this.throatF.clear();
        this.lpfL.clear();
        this.lpfR.clear();
        this.evLpf.clear();
        this.field.reset();
        EngineClips engineClips = this.flatSamples;
        if (engineClips != null) {
            engineClips.reset();
        }
        EngineClips engineClips2 = this.v8Samples;
        if (engineClips2 != null) {
            engineClips2.reset();
        }
        ArraysKt.fill$default(this.pipeDelay, 0.0d, 0, 0, 6, (Object) null);
        this.delayPtr = 0;
        this.halfPhase = 0.0d;
        this.pitchDrift = 0.0d;
        this.ampDrift = 0.0d;
        this.load = 0.0d;
        this.presence = 0.0d;
        this.volume = 0.0d;
        this.flap = 0.0d;
        this.resonance = 0.0d;
        this.combustionSmooth = 1.0d;
        this.airLp1 = 0.0d;
        this.airLp2 = 0.0d;
        this.turboPhase = 0.0d;
        this.bfActive = false;
        this.bfTime = 0.0d;
        this.bfPhase = 0.0d;
        this.bfLevel = 0.0d;
        this.bfPan = 0.0d;
        this.bfRumbleLp = 0.0d;
        this.bfBarkLp = 0.0d;
        this.secondaryDelay = 0;
        this.secondaryLevel = 0.0d;
        this.evPhaseL = 0.0d;
        this.evPhaseR = 0.0d;
        this.regenPhase = 0.0d;
        this.prevSpeed = 0.0d;
        this.evShift = 0.0d;
        this.evBrake = 0.0d;
        this.wasActive = false;
    }

    private final double fpOpNoise() {
        int i = this.seed;
        int i2 = i ^ (i << 13);
        int i3 = i2 ^ (i2 >>> 17);
        int i4 = i3 ^ (i3 << 5);
        this.seed = i4;
        return ((double) i4) * 4.656612873077393E-10d;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpFireBackfire(boolean z, ExhaustEvent exhaustEvent, double d) throws NoWhenBranchMatchedException {
        double dFpOpNoise = (fpOpNoise() * 0.09d) + 1.0d;
        this.bfActive = true;
        this.bfTime = 0.0d;
        this.bfPhase = 0.0d;
        this.bfPan = fpOpNoise() * (z ? 0.32d : 0.18d);
        int i = WhenMappings.$EnumSwitchMapping$0[exhaustEvent.ordinal()];
        if (i == 1) {
            this.bfFreqStart = (z ? 88.0d : 128.0d) * dFpOpNoise;
            this.bfFreqEnd = (z ? 38.0d : 54.0d) * dFpOpNoise;
            this.bfDur = (z ? 0.105d : 0.075d) * dFpOpNoise;
            this.bfDecayRate = z ? 3.4d : 4.2d;
            this.bfLevel = RangesKt.coerceIn(d * (z ? 1.3d : 1.05d), 0.28d, 1.35d);
            this.secondaryDelay = 0;
            this.secondaryLevel = 0.0d;
            return;
        }
        if (i == 2) {
            this.bfFreqStart = (z ? 98.0d : 142.0d) * dFpOpNoise;
            this.bfFreqEnd = (z ? 40.0d : 58.0d) * dFpOpNoise;
            this.bfDur = (z ? 0.135d : 0.092d) * dFpOpNoise;
            this.bfDecayRate = z ? 3.0d : 3.8d;
            this.bfLevel = RangesKt.coerceIn(d * (z ? 1.35d : 1.05d), 0.3d, 1.4d);
            this.secondaryDelay = (int) ((z ? 0.042d : 0.03d) * ((fpOpNoise() * 0.22d) + 1.0d) * ((double) this.sampleRate));
            this.secondaryLevel = this.bfLevel * (z ? 0.62d : 0.45d);
            return;
        }
        if (i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.bfActive = false;
            return;
        }
        this.bfFreqStart = (z ? 112.0d : 156.0d) * dFpOpNoise;
        this.bfFreqEnd = (z ? 44.0d : 62.0d) * dFpOpNoise;
        this.bfDur = (z ? 0.098d : 0.068d) * dFpOpNoise;
        this.bfDecayRate = z ? 3.5d : 4.4d;
        this.bfLevel = RangesKt.coerceIn(d * (z ? 1.25d : 0.95d), 0.22d, 1.2d);
        this.secondaryDelay = 0;
        this.secondaryLevel = 0.0d;
    }

    public final int fpPaintStereoPcm16(byte[] bArr, int i, double d, double d2, double d3, GearState gearState, double d4, boolean z) {
        Intrinsics.checkNotNullParameter(bArr, "out");
        Intrinsics.checkNotNullParameter(gearState, "gear");
        return render$default(this, bArr, i, 12, d, d2, d3, gearState, d4, z, false, 512, null);
    }

    public static /* synthetic */ int render$default(EngineSynthCore engineSynthCore, byte[] bArr, int i, int i2, double d, double d2, double d3, GearState gearState, double d4, boolean z, boolean z2, int i3, Object obj) {
        return engineSynthCore.render(bArr, i, i2, d, d2, d3, gearState, d4, z, (i3 & 512) != 0 ? true : z2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:153:0x092b  */
    public final int render(byte[] out, int frames, int mask, double speedMps, double throttle, double brake, GearState gear, double masterGain, boolean signalActive, boolean measuredPedal) throws NoWhenBranchMatchedException {
        double d;
        double d2;
        double d3;
        double d4;
        EngineClips engineClips;
        double d5;
        double d6;
        double d7;
        double dSin;
        double d8;
        double dFpOpSoftSat;
        double dSin2;
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(gear, "gear");
        int iConfigure = this.field.configure(mask);
        if (frames <= 0 || frames > out.length / (iConfigure * 2)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        boolean z = signalActive && Math.abs(speedMps) <= Double.MAX_VALUE && Math.abs(throttle) <= Double.MAX_VALUE && Math.abs(brake) <= Double.MAX_VALUE;
        if (z && !this.wasActive && this.presence < 0.001d) {
            reset();
        }
        this.wasActive = z;
        double dCoerceIn = z ? RangesKt.coerceIn(speedMps, 0.0d, 100.0d) : 0.0d;
        double dCoerceIn2 = z ? RangesKt.coerceIn(throttle, 0.0d, 1.0d) : 0.0d;
        double dCoerceIn3 = z ? RangesKt.coerceIn(brake, 0.0d, 1.0d) : 0.0d;
        double dCoerceIn4 = Math.abs(masterGain) <= Double.MAX_VALUE ? RangesKt.coerceIn(masterGain, 0.0d, 1.0d) : 0.0d;
        boolean z2 = z;
        if (!z2) {
            d = dCoerceIn4;
            d2 = 0.0d;
        } else if (dCoerceIn > 0.35d || dCoerceIn2 > 0.025d) {
            d = dCoerceIn4;
            d2 = gear == GearState.REVERSE ? 0.5d : 1.0d;
        } else if (gear == GearState.PARK) {
            d2 = 0.42d;
            d = dCoerceIn4;
        } else {
            d = dCoerceIn4;
            d2 = 0.56d;
        }
        double d9 = frames;
        double d10 = this.dt * d9;
        int i = this.profile;
        if (i == 1) {
            return fpOpElectric(out, frames, dCoerceIn, dCoerceIn2, dCoerceIn3, d, d2, d10);
        }
        double d11 = dCoerceIn2;
        int i2 = frames;
        double d12 = d;
        double d13 = dCoerceIn3;
        double d14 = d2;
        double d15 = dCoerceIn;
        EngineSynthCore engineSynthCore = this;
        boolean z3 = i == 2;
        EngineClips engineClips2 = z3 ? engineSynthCore.v8Samples : engineSynthCore.flatSamples;
        double d16 = engineSynthCore.currentRpm;
        engineSynthCore.box.step(d10, d15, d11, d13, gear, engineSynthCore.mode, z2 && measuredPedal);
        engineSynthCore.currentRpm = engineSynthCore.box.getRpm();
        engineSynthCore.virtualGear = engineSynthCore.box.getGear();
        double d17 = (engineSynthCore.currentRpm - d16) / d9;
        double dCoerceIn5 = RangesKt.coerceIn(engineSynthCore.currentRpm / engineSynthCore.box.getSpec().getLimit(), 0.0d, 1.0d);
        double dMax = Math.max(d11, engineSynthCore.box.getBlip() * 0.9d);
        int i3 = WhenMappings.$EnumSwitchMapping$1[engineSynthCore.mode.ordinal()];
        if (i3 == 1) {
            d3 = 0.005d;
        } else if (i3 == 2) {
            d3 = 0.0082d;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            d3 = 0.0115d;
        }
        double d18 = d3;
        double dCoerceIn6 = RangesKt.coerceIn(((dCoerceIn5 - 0.38d) * 2.1d) + (dMax * 0.92d) + (engineSynthCore.mode.getHold() * 0.55d), 0.0d, 1.0d);
        double d19 = engineSynthCore.flap;
        double d20 = 1.0d;
        engineSynthCore.flap = d19 + (Math.min(1.0d, 14.0d * d10) * (dCoerceIn6 - d19));
        if (dCoerceIn5 > 0.72d) {
            d4 = 1.0d;
        } else {
            d4 = dCoerceIn5 > 0.44d ? 0.55d : 0.0d;
        }
        double d21 = engineSynthCore.resonance;
        engineSynthCore.resonance = d21 + ((d4 - d21) * Math.min(1.0d, d10 * 16.0d));
        if (z3) {
            engineSynthCore.bodyL.setPeaking((engineSynthCore.flap * 22.0d) + 66.0d + (14.0d * dCoerceIn5), 1.25d, (engineSynthCore.load * 2.4d) + 6.2d);
            engineSynthCore.bodyR.setPeaking((engineSynthCore.flap * 24.0d) + 72.0d + (16.0d * dCoerceIn5), 1.25d, (engineSynthCore.load * 2.4d) + 6.2d);
            engineSynthCore.throatF.setPeaking((135.0d * dCoerceIn5) + 175.0d + (engineSynthCore.flap * 65.0d), 1.45d, (engineSynthCore.load * 3.2d) + 3.2d);
            double d22 = (engineSynthCore.load * 920.0d) + 340.0d + (dCoerceIn5 * 720.0d) + (engineSynthCore.flap * 320.0d);
            engineSynthCore.lpfL.fpAssignLowpass(d22, 0.78d);
            engineSynthCore.lpfR.fpAssignLowpass(d22 * 0.95d, 0.78d);
        } else {
            double d23 = 25.0d * dCoerceIn5;
            engineSynthCore.bodyL.setPeaking((engineSynthCore.flap * 48.0d) + 122.0d + d23, 1.35d, (engineSynthCore.load * 2.0d) + 3.8d);
            engineSynthCore.bodyR.setPeaking((engineSynthCore.flap * 50.0d) + 129.0d + d23, 1.35d, (engineSynthCore.load * 2.0d) + 3.8d);
            SmoothBiquad smoothBiquad = engineSynthCore.throatF;
            double d24 = engineSynthCore.resonance;
            smoothBiquad.setPeaking((400.0d * d24) + 430.0d + (520.0d * dCoerceIn5), 1.75d, (engineSynthCore.load * 3.2d) + 3.2d + (d24 * 2.4d));
            double d25 = (engineSynthCore.load * 1500.0d) + 480.0d + (dCoerceIn5 * 1950.0d) + (engineSynthCore.resonance * 680.0d);
            engineSynthCore.lpfL.fpAssignLowpass(d25, 0.8d);
            engineSynthCore.lpfR.fpAssignLowpass(d25 * 1.03d, 0.8d);
        }
        if (engineSynthCore.box.getEvent() != ExhaustEvent.NONE) {
            engineSynthCore.fpFireBackfire(z3, engineSynthCore.box.getEvent(), engineSynthCore.box.getEventLevel());
            engineClips = engineClips2;
            if (engineClips != null) {
                engineClips.fpFire(engineSynthCore.box.getEvent(), engineSynthCore.box.getEventLevel());
                Unit unit = Unit.INSTANCE;
            }
        } else {
            engineClips = engineClips2;
        }
        int i4 = z3 ? 283 : 149;
        double d26 = z3 ? 0.92d : 0.88d;
        int i5 = 0;
        int iWrite = 0;
        while (true) {
            double d27 = d16;
            if (i5 >= i2) {
                return iWrite;
            }
            double d28 = d27 + d17;
            double d29 = engineSynthCore.volume;
            engineSynthCore.volume = d29 + ((d12 - d29) * 0.0042d);
            double d30 = engineSynthCore.presence;
            double d31 = d30 + ((d14 - d30) * 0.0038d);
            engineSynthCore.presence = d31;
            if (!z2 && d31 < 1.2E-4d) {
                engineSynthCore.presence = 0.0d;
            }
            double d32 = d20;
            double d33 = engineSynthCore.load;
            engineSynthCore.load = d33 + ((dMax - d33) * (dMax > d33 ? d18 : 0.0032d));
            engineSynthCore.combustionSmooth += (engineSynthCore.box.getCombustion() - engineSynthCore.combustionSmooth) * 0.012d;
            double dFpOpNoise = engineSynthCore.fpOpNoise();
            double d34 = engineSynthCore.pitchDrift;
            engineSynthCore.pitchDrift = d34 + ((dFpOpNoise - d34) * 0.0014d);
            int i6 = i5;
            engineSynthCore.ampDrift += (engineSynthCore.fpOpNoise() - engineSynthCore.ampDrift) * 0.002d;
            double dCoerceIn7 = RangesKt.coerceIn(d28 / engineSynthCore.box.getSpec().getLimit(), 0.0d, 1.0d);
            double d35 = d32 - dCoerceIn7;
            double d36 = (d28 / 120.0d) * ((engineSynthCore.pitchDrift * ((0.0038d * d35) + 0.001d)) + d32);
            double d37 = engineSynthCore.halfPhase + (engineSynthCore.dt * d36);
            engineSynthCore.halfPhase = d37;
            if (d37 >= d32) {
                engineSynthCore.halfPhase = d37 - d32;
            }
            double d38 = engineSynthCore.halfPhase * 6.283185307179586d;
            double dCos = Math.cos(d38);
            double dSin3 = Math.sin(d38);
            double d39 = (dCos * dCos) - (dSin3 * dSin3);
            double d40 = dSin3 * 2.0d * dCos;
            double d41 = (d39 * dCos) - (d40 * dSin3);
            double d42 = (d40 * dCos) + (d39 * dSin3);
            double d43 = (d39 * d39) - (d40 * d40);
            double d44 = d40 * 2.0d * d39;
            double d45 = (d43 * dCos) - (d44 * dSin3);
            double d46 = (d44 * dCos) + (d43 * dSin3);
            double d47 = (d43 * d39) - (d44 * d40);
            double d48 = (d44 * d39) + (d43 * d40);
            double d49 = (d43 * d43) - (d44 * d44);
            double d50 = d44 * 2.0d * d43;
            double d51 = (dCos * d50) + (dSin3 * d49);
            double d52 = (d50 * d39) + (d40 * d49);
            double d53 = (d49 * d43) - (d50 * d44);
            double d54 = (d50 * d43) + (d49 * d44);
            double d55 = (d53 * d41) - (d54 * d42);
            double d56 = (d49 * d49) - (d50 * d50);
            double d57 = d50 * 2.0d * d49;
            double d58 = (d54 * d47) + (d53 * d48);
            double d59 = (d56 * d43) - (d57 * d44);
            double d60 = (d53 * d53) - (d54 * d54);
            double boost = engineSynthCore.combustionSmooth * ((engineSynthCore.load * 0.62d) + 0.34d + (dCoerceIn7 * 0.14d) + (engineSynthCore.box.getBoost() * 0.12d)) * ((engineSynthCore.ampDrift * (0.075d - (0.035d * dCoerceIn7))) + d32);
            if (z3) {
                double d61 = 0.95d - (0.45d * dCoerceIn7);
                double d62 = engineSynthCore.load;
                double d63 = d61 * ((0.4d * d62) + 0.6d);
                double d64 = ((d32 - (0.4d * dCoerceIn7)) * 0.24d) + (d62 * 0.12d);
                double d65 = d63 * 0.38d;
                double d66 = (d35 * 0.22d) + 0.76d + (d62 * 0.18d);
                double d67 = d63 * 0.3d;
                double d68 = (d62 * 0.26d) + 0.34d;
                double d69 = (d62 * 0.26d) + 0.84d;
                double d70 = (0.36d * d62) + 0.26d;
                double d71 = engineSynthCore.flap;
                double d72 = (d62 * 0.18d) + 0.1d + (d71 * 0.1d);
                double d73 = (d64 * d39) + (d66 * d43) + (d69 * d50);
                double d74 = (d70 + (d71 * 0.14d)) * d54;
                double d75 = ((0.3d * d62) + 0.2d + (dCoerceIn7 * 0.16d)) * d56;
                double dCoerceIn8 = ((d62 * 0.12d) + 0.06d + (0.08d * dCoerceIn7)) * (d32 - RangesKt.coerceIn((d36 * 24.0d) / 6000.0d, 0.0d, 0.8d)) * d60;
                double d76 = (d73 + (d41 * d65) + (d46 * d67) + (d68 * d47) + d74 + d75 + (d72 * d59) + dCoerceIn8) * 0.28d;
                double d77 = (((d73 + (d65 * d42)) - (d67 * d45)) + (d68 * ((d47 * 0.9d) + (d48 * 0.43d))) + d74 + d75 + (d72 * ((d59 * 0.86d) - (d52 * 0.5d))) + dCoerceIn8) * 0.28d;
                double d78 = (engineSynthCore.load * 1.05d) + 1.08d + (engineSynthCore.flap * 0.34d);
                double dFpOpSoftSat2 = EngineSynthCoreKt.fpOpSoftSat(d76 * d78);
                double dFpOpSoftSat3 = EngineSynthCoreKt.fpOpSoftSat(d77 * d78);
                double dProcess = engineSynthCore.lpfL.process(engineSynthCore.bodyL.process(dFpOpSoftSat2));
                double dProcess2 = engineSynthCore.lpfR.process(engineSynthCore.bodyR.process(dFpOpSoftSat3));
                double dProcess3 = engineSynthCore.throatF.process((dProcess + dProcess2) * 0.5d);
                d5 = ((d39 * 0.18d) + (d43 * 0.56d) + (d50 * 0.38d)) * ((engineSynthCore.load * 0.45d) + 0.52d);
                double boost2 = engineSynthCore.turboPhase + (engineSynthCore.dt * ((950.0d * dCoerceIn7) + 1350.0d + (engineSynthCore.box.getBoost() * 420.0d)));
                engineSynthCore.turboPhase = boost2;
                if (boost2 >= d32) {
                    engineSynthCore.turboPhase = boost2 - d32;
                }
                d7 = dProcess2;
                dSin = Math.sin(engineSynthCore.turboPhase * 6.283185307179586d) * ((engineSynthCore.box.getBoost() * engineSynthCore.box.getBoost() * 0.022d) + (engineSynthCore.box.getRelease() * 0.036d));
                d6 = dProcess;
                d8 = dProcess3;
            } else {
                double d79 = (0.72d - (dCoerceIn7 * 0.28d)) * 0.36d;
                double d80 = (d32 - (0.45d * dCoerceIn7)) * 0.28d;
                double d81 = engineSynthCore.load;
                double d82 = (0.22d * d81) + 0.86d;
                double d83 = (d81 * 0.18d) + 0.24d;
                double d84 = engineSynthCore.resonance;
                double dCoerceIn9 = (d80 * d43) + (d82 * d48) + (((d81 * 0.34d) + 0.36d + (dCoerceIn7 * 0.26d)) * d53) + (((0.32d * dCoerceIn7) + 0.14d + (0.28d * d84) + (d81 * 0.2d)) * d58) + (((dCoerceIn7 * 0.16d) + 0.06d + (d84 * 0.18d)) * (d32 - RangesKt.coerceIn((d36 * 24.0d) / 7500.0d, 0.0d, 0.85d)) * d60);
                double d85 = (d79 * d41) + ((d83 + (d84 * 0.12d)) * d51) + (((d84 * 0.14d) + 0.12d + (0.1d * d81)) * d55);
                double d86 = (dCoerceIn9 + d85) * 0.3d;
                double d87 = (dCoerceIn9 - d85) * 0.3d;
                double d88 = (engineSynthCore.load * 0.88d) + 0.96d + (engineSynthCore.resonance * 0.32d);
                double dFpOpSoftSat4 = EngineSynthCoreKt.fpOpSoftSat(d86 * d88);
                double dFpOpSoftSat5 = EngineSynthCoreKt.fpOpSoftSat(d87 * d88);
                double dProcess4 = engineSynthCore.lpfL.process(engineSynthCore.bodyL.process(dFpOpSoftSat4));
                double dProcess5 = engineSynthCore.lpfR.process(engineSynthCore.bodyR.process(dFpOpSoftSat5));
                double dProcess6 = engineSynthCore.throatF.process((dProcess4 + dProcess5) * 0.5d);
                d5 = ((d43 * 0.36d) + (d48 * 0.64d)) * ((engineSynthCore.load * 0.32d) + 0.34d);
                d6 = dProcess4;
                d7 = dProcess5;
                dSin = 0.0d;
                d8 = dProcess6;
            }
            double d89 = engineSynthCore.airLp1;
            double d90 = d89 + ((z3 ? 0.075d : 0.12d) * (dFpOpNoise - d89));
            engineSynthCore.airLp1 = d90;
            double d91 = engineSynthCore.airLp2;
            double d92 = d91 + ((d90 - d91) * 0.022d);
            engineSynthCore.airLp2 = d92;
            double d93 = d90 - d92;
            double d94 = engineSynthCore.load;
            double tip = ((d94 * d94 * (z3 ? 0.032d : 0.048d)) + (engineSynthCore.box.getTip() * 0.055d)) * d93;
            int i7 = engineSynthCore.secondaryDelay;
            if (i7 > 0) {
                int i8 = i7 - 1;
                engineSynthCore.secondaryDelay = i8;
                if (i8 == 0) {
                    engineSynthCore.bfActive = true;
                    engineSynthCore.bfTime = 0.0d;
                    engineSynthCore.bfPhase = 0.0d;
                    engineSynthCore.bfFreqStart = (z3 ? 84.0d : 124.0d) * ((engineSynthCore.fpOpNoise() * 0.08d) + d32);
                    engineSynthCore.bfFreqEnd = (z3 ? 38.0d : 54.0d) * ((engineSynthCore.fpOpNoise() * 0.06d) + d32);
                    engineSynthCore.bfDur = z3 ? 0.105d : 0.072d;
                    engineSynthCore.bfDecayRate = z3 ? 3.4d : 4.2d;
                    engineSynthCore.bfLevel = engineSynthCore.secondaryLevel;
                    engineSynthCore.bfPan = -engineSynthCore.bfPan;
                }
            }
            if (engineSynthCore.bfActive) {
                double d95 = engineSynthCore.bfTime + engineSynthCore.dt;
                engineSynthCore.bfTime = d95;
                double d96 = engineSynthCore.bfDur;
                if (d95 >= d96) {
                    engineSynthCore.bfActive = false;
                    dFpOpSoftSat = 0.0d;
                    dSin2 = 0.0d;
                } else {
                    double dCos2 = 0.5d - (Math.cos(Math.min(d32, d95 / 0.0022d) * 3.141592653589793d) * 0.5d);
                    double d97 = -(d95 / d96);
                    engineSynthCore = this;
                    double dExp = dCos2 * Math.exp(engineSynthCore.bfDecayRate * d97) * engineSynthCore.bfLevel;
                    double d98 = engineSynthCore.bfFreqEnd;
                    double dExp2 = engineSynthCore.bfPhase + (engineSynthCore.dt * (d98 + ((engineSynthCore.bfFreqStart - d98) * Math.exp(d97 * 4.8d))));
                    engineSynthCore.bfPhase = dExp2;
                    if (dExp2 >= 1.0d) {
                        engineSynthCore.bfPhase = dExp2 - 1.0d;
                    }
                    double d99 = engineSynthCore.bfPhase * 6.283185307179586d;
                    double d100 = z3 ? 0.042d : 0.064d;
                    double d101 = engineSynthCore.bfRumbleLp;
                    double d102 = d101 + ((dFpOpNoise - d101) * d100);
                    engineSynthCore.bfRumbleLp = d102;
                    double d103 = engineSynthCore.bfBarkLp;
                    double d104 = d103 + (d100 * (d102 - d103));
                    engineSynthCore.bfBarkLp = d104;
                    double d105 = d99 * 2.0d;
                    dFpOpSoftSat = EngineSynthCoreKt.fpOpSoftSat((((Math.sin(d99) + (Math.sin(d105) * 0.42d) + (Math.sin(3.0d * d99) * 0.14d)) * 0.84d) + (d104 * 1.15d * 0.62d)) * 1.38d) * dExp * (z3 ? 0.96d : 0.72d);
                    dSin2 = (z3 ? 1.1d : 0.74d) * ((Math.sin(d99) * 0.8d) + (Math.sin(d105) * 0.2d)) * dExp;
                }
            } else {
                dFpOpSoftSat = 0.0d;
                dSin2 = 0.0d;
            }
            double d106 = dFpOpSoftSat;
            double next = engineClips != null ? engineClips.next(d28, engineSynthCore.load) : 0.0d;
            double[] dArr = engineSynthCore.pipeDelay;
            int i9 = engineSynthCore.delayPtr;
            double d107 = dArr[(i9 - i4) & 1023];
            double d108 = d6 + d7;
            dArr[i9] = (0.18d * d108) + (0.22d * d106) + (d107 * 0.16d);
            engineSynthCore.delayPtr = (i9 + 1) & 1023;
            double d109 = ((0.52d * d8) + (d108 * 0.26d)) * boost;
            double d110 = ((0.24d * d8) + tip + dSin) * boost;
            double d111 = d8 * 0.16d;
            double d112 = d107 * 0.26d;
            double d113 = ((d6 * 0.66d) + d111 + d112) * boost;
            double d114 = d106 + next;
            double d115 = engineSynthCore.bfPan;
            boolean z4 = z3;
            d16 = d28;
            iWrite = engineSynthCore.field.write(out, iWrite, z4, d109, d110, d113 + ((d115 + 1.0d) * d114), (((0.66d * d7) + d111 + d112) * boost) + (d114 * (1.0d - d115)), (d5 * boost * (z3 ? 0.92d : 0.56d)) + dSin2, engineSynthCore.volume * engineSynthCore.presence * d26);
            i5 = i6 + 1;
            engineSynthCore = this;
            i2 = frames;
            z3 = z4;
            d20 = 1.0d;
        }
    }

    private final int fpOpElectric(byte[] bArr, int i, double d, double d2, double d3, double d4, double d5, double d6) {
        int i2;
        double hold = (this.mode.getHold() * 6.0d) + 24.0d;
        if (d > hold) {
            i2 = 2;
        } else {
            i2 = d < hold - 5.0d ? 1 : this.virtualGear;
        }
        if (i2 != this.virtualGear) {
            this.evShift = 0.085d;
        }
        this.virtualGear = i2;
        double d7 = 1.0d;
        double d8 = i2 == 2 ? 0.78d : 1.0d;
        this.currentRpm = 171.0d * d * d8;
        double hold2 = (this.mode.getHold() * 0.38d) + 1.0d;
        double dMax = Math.max(d3, RangesKt.coerceIn(((this.prevSpeed - d) / d6) * 0.058d, 0.0d, 0.52d));
        this.prevSpeed = d;
        this.evLpf.fpAssignLowpass((this.load * 1350.0d) + 320.0d + (Math.min(1.0d, d / 45.0d) * 680.0d), 0.85d);
        int i3 = 0;
        int iWrite = 0;
        while (i3 < i) {
            double d9 = d7;
            double d10 = this.load;
            this.load = d10 + ((d2 - d10) * 0.0085d * hold2);
            double d11 = this.evBrake;
            this.evBrake = d11 + ((dMax - d11) * 0.0012d);
            double d12 = this.volume;
            this.volume = d12 + ((d4 - d12) * 0.0042d);
            double d13 = this.presence;
            double d14 = d13 + ((d5 - d13) * 0.0038d);
            this.presence = d14;
            if (d5 == 0.0d && d14 < 1.2E-4d) {
                this.presence = 0.0d;
            }
            int i4 = i3;
            this.evShift = Math.max(0.0d, this.evShift - this.dt);
            double d15 = this.load;
            double d16 = (5.2d * d * d8) + 52.0d + (36.0d * d15);
            double d17 = this.evPhaseL;
            double d18 = this.dt;
            double d19 = d17 + (d16 * d18);
            this.evPhaseL = d19;
            if (d19 >= 2.0d) {
                this.evPhaseL = d19 - 2.0d;
            }
            double d20 = this.evPhaseR + (1.0035d * d16 * d18);
            this.evPhaseR = d20;
            if (d20 >= 2.0d) {
                this.evPhaseR = d20 - 2.0d;
            }
            double d21 = this.regenPhase + (((14.0d * d) + 165.0d) * d18);
            this.regenPhase = d21;
            if (d21 >= d9) {
                this.regenPhase = d21 - d9;
            }
            double dMin = ((d15 * 0.64d * hold2) + 0.14d + (Math.min(d9, d / 40.0d) * 0.16d)) * (d9 - (this.evShift * 3.5d));
            double d22 = this.evPhaseL * 6.283185307179586d;
            double d23 = this.evPhaseR * 6.283185307179586d;
            double dSin = (Math.sin(d22 * 0.5d) + Math.sin(d23 * 0.5d)) * 0.34d * dMin;
            double dSin2 = ((Math.sin(d22) * 0.52d) + (Math.sin(d22 * 1.5d) * ((this.load * 0.16d) + 0.28d)) + (((this.load * 0.24d) + 0.12d) * Math.sin(d22 * 2.0d)) + (Math.sin(d22 * 3.0d) * ((this.load * 0.12d) + 0.04d))) * dMin;
            double dSin3 = ((Math.sin(d23) * 0.52d) + (Math.sin(d23 * 1.5d) * ((this.load * 0.16d) + 0.28d)) + (Math.sin(d23 * 2.0d) * ((this.load * 0.24d) + 0.12d)) + (Math.sin(d23 * 3.0d) * ((this.load * 0.12d) + 0.04d))) * dMin;
            double dProcess = this.evLpf.process((dSin2 + dSin3) * 0.5d);
            double d24 = this.regenPhase * 6.283185307179586d;
            double dSin4 = ((Math.sin(d24) * 0.72d) + (Math.sin(d24 * 1.5d) * 0.28d)) * this.evBrake * Math.min(1.0d, d / 4.0d) * 0.32d;
            double d25 = dSin4 + (dProcess * 0.24d);
            double d26 = 0.42d * dSin;
            double d27 = dSin4 * 0.25d;
            iWrite = this.field.write(bArr, iWrite, false, (dProcess * 0.72d) + (0.35d * dSin), d25, (dSin2 * 0.58d) + d26 + d27, (0.58d * dSin3) + d26 + d27, dSin * 0.95d, this.volume * this.presence * 0.62d);
            i3 = i4 + 1;
            d7 = 1.0d;
        }
        return iWrite;
    }
}
