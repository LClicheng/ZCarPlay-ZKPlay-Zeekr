package com.zcplay.ext.surround;

import com.zcplay.plugin.sdk.PcmUpmixerSession;
import com.zcplay.plugin.sdk.SurroundLayoutSpec;
import com.zcplay.plugin.sdk.SurroundLevelsSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MusicSurroundUpmixerEngine.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0014\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b$\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 q2\u00020\u0001:\u0002pqB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\nJ\u0006\u0010L\u001a\u00020\nJ\u000e\u0010M\u001a\u00020J2\u0006\u0010K\u001a\u00020\nJ\u0006\u0010N\u001a\u00020\nJ\u0010\u0010O\u001a\u00020J2\u0006\u0010P\u001a\u00020\u0007H\u0016J\b\u0010Q\u001a\u00020JH\u0016J\u0010\u0010R\u001a\u00020\u00152\u0006\u0010S\u001a\u00020\u0003H\u0002J \u0010T\u001a\u00020\u00032\u0006\u0010U\u001a\u0002052\u0006\u0010V\u001a\u00020\u00032\u0006\u0010W\u001a\u00020\u0003H\u0016J\u0090\u0001\u0010X\u001a\u00020\u00032\u0006\u0010Y\u001a\u0002052\u0006\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020\u00152\u0006\u0010]\u001a\u00020\u00152\u0006\u0010^\u001a\u00020\u00152\u0006\u0010_\u001a\u00020\u00152\u0006\u0010`\u001a\u00020\u00152\u0006\u0010a\u001a\u00020\u00152\u0006\u0010b\u001a\u00020\u00152\u0006\u0010c\u001a\u00020\u00152\u0006\u0010d\u001a\u00020\u00152\u0006\u0010e\u001a\u00020\u00152\u0006\u0010f\u001a\u00020\u00152\u0006\u0010g\u001a\u00020\u00152\u0006\u0010h\u001a\u00020\u00152\u0006\u0010i\u001a\u00020\nH\u0002J\u0090\u0001\u0010j\u001a\u00020\u00032\u0006\u0010Y\u001a\u0002052\u0006\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u00152\u0006\u0010\\\u001a\u00020\u00152\u0006\u0010]\u001a\u00020\u00152\u0006\u0010^\u001a\u00020\u00152\u0006\u0010_\u001a\u00020\u00152\u0006\u0010`\u001a\u00020\u00152\u0006\u0010a\u001a\u00020\u00152\u0006\u0010b\u001a\u00020\u00152\u0006\u0010c\u001a\u00020\u00152\u0006\u0010d\u001a\u00020\u00152\u0006\u0010e\u001a\u00020\u00152\u0006\u0010f\u001a\u00020\u00152\u0006\u0010g\u001a\u00020\u00152\u0006\u0010h\u001a\u00020\u00152\u0006\u0010i\u001a\u00020\nH\u0002J(\u0010k\u001a\u00020\u00032\u0006\u0010Y\u001a\u0002052\u0006\u0010l\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\u00152\u0006\u0010m\u001a\u00020\nH\u0002J\b\u0010n\u001a\u00020oH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010F\u001a\u0002052\u0006\u0010E\u001a\u000205@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\bG\u0010H¨\u0006r"}, d2 = {"Lcom/zcplay/ext/surround/MusicSurroundUpmixerEngine;", "Lcom/zcplay/plugin/sdk/PcmUpmixerSession;", "sampleRate", "", "layout", "Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "initialLevels", "Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;", "mixedMask", "initialSoftLimiterEnabled", "", "initialCleanBassControlEnabled", "<init>", "(ILcom/zcplay/plugin/sdk/SurroundLayoutSpec;Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;IZZ)V", "getLayout", "()Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "positions", "", "mixedPositions", "fast714", "lowAlpha", "", "ambientAlpha", "highAlpha", "lfeB0", "lfeB1", "lfeB2", "lfeA1", "lfeA2", "lfeEnvAttack", "lfeEnvRelease", "lfeGainSmoothAlpha", "rearSideDelay", "", "rearMidDelay", "cursor", "low", "lfeZ1", "lfeZ2", "lfeEnv", "lfeSmoothCompGain", "cleanBassMix", "cleanBassSeeded", "centerAlpha", "centerLow", "midHighPass", "Lcom/zcplay/ext/surround/SurroundHighPass;", "sideHighPass", "ambientLowMid", "ambientLowSide", "highL", "highR", "pending", "", "pendingBytes", "lastOutputBytes", "rampFrames", "rampRemaining", "targetLevels", "surroundGain", "Lcom/zcplay/ext/surround/MusicSurroundUpmixerEngine$Gain;", "widthGain", "bassGain", "cleanBassGain", "centerGain", "heightGain", "outputGain", "softLimiterEnabled", "cleanBassControlEnabled", "value", "output", "getOutput", "()[B", "setSoftLimiterEnabled", "", "enabled", "isSoftLimiterEnabled", "setCleanBassControlEnabled", "isCleanBassControlEnabled", "setLevels", "levels", "reset", "amplitude", "db", "process", "input", "offset", "length", "write714Frame", "out", "dst", "left", "right", "mid", "lfeSample", "rearSide", "rearMid", "ambientSide", "sideMid", "heightL", "heightR", "cGain", "sGain", "hGain", "oGain", "useSoftLimiter", "writeGenericFrame", "writeS16", "index", "softLimit", "diagnosticSummary", "", "Gain", "Companion", "ext-surround-upmix"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MusicSurroundUpmixerEngine implements PcmUpmixerSession {
    private static final float CLEAN_LFE_BASE_GAIN = 0.42f;
    private static final float CLEAN_LFE_EXCESS_RATIO = 2.5f;
    private static final float CLEAN_LFE_KNEE = 4115.5f;
    private static final float CLEAN_LFE_THRESHOLD = 6538.0f;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final float SOFT_KNEE_HEADROOM = 1566.0f;
    private static final float SOFT_KNEE_THRESHOLD = 31200.0f;
    private final float ambientAlpha;
    private float ambientLowMid;
    private float ambientLowSide;
    private final Gain bassGain;
    private final float centerAlpha;
    private final Gain centerGain;
    private float centerLow;
    private volatile boolean cleanBassControlEnabled;
    private final Gain cleanBassGain;
    private float cleanBassMix;
    private boolean cleanBassSeeded;
    private int cursor;
    private final boolean fast714;
    private final Gain heightGain;
    private final float highAlpha;
    private float highL;
    private float highR;
    private int lastOutputBytes;
    private final SurroundLayoutSpec layout;
    private final float lfeA1;
    private final float lfeA2;
    private final float lfeB0;
    private final float lfeB1;
    private final float lfeB2;
    private float lfeEnv;
    private final float lfeEnvAttack;
    private final float lfeEnvRelease;
    private final float lfeGainSmoothAlpha;
    private float lfeSmoothCompGain;
    private float lfeZ1;
    private float lfeZ2;
    private float low;
    private final float lowAlpha;
    private final SurroundHighPass midHighPass;
    private final int[] mixedPositions;
    private byte[] output;
    private final Gain outputGain;
    private final byte[] pending;
    private int pendingBytes;
    private final int[] positions;
    private final int rampFrames;
    private int rampRemaining;
    private final float[] rearMidDelay;
    private final float[] rearSideDelay;
    private final SurroundHighPass sideHighPass;
    private volatile boolean softLimiterEnabled;
    private final Gain surroundGain;
    private SurroundLevelsSpec targetLevels;
    private final Gain widthGain;

    @JvmStatic
    public static final float fpCommitSoftKneeLimiter(float f) {
        return INSTANCE.fpCommitSoftKneeLimiter(f);
    }

    public MusicSurroundUpmixerEngine(int i, SurroundLayoutSpec surroundLayoutSpec, SurroundLevelsSpec surroundLevelsSpec, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(surroundLayoutSpec, "layout");
        Intrinsics.checkNotNullParameter(surroundLevelsSpec, "initialLevels");
        this.layout = surroundLayoutSpec;
        if (i <= 0 || getLayout().getChannels() <= 2 || (getLayout().getMask() & i2) != i2) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Iterable intRange = new IntRange(2, 31);
        ArrayList arrayList = new ArrayList();
        for (Object obj : intRange) {
            if (((1 << ((Number) obj).intValue()) & getLayout().getMask()) != 0) {
                arrayList.add(obj);
            }
        }
        int[] intArray = CollectionsKt.toIntArray(arrayList);
        this.positions = intArray;
        if (i2 != getLayout().getMask()) {
            ArrayList arrayList2 = new ArrayList(intArray.length);
            for (int i3 : intArray) {
                if (((1 << i3) & i2) == 0) {
                    i3 = -1;
                }
                arrayList2.add(Integer.valueOf(i3));
            }
            intArray = CollectionsKt.toIntArray(arrayList2);
        }
        this.mixedPositions = intArray;
        this.fast714 = getLayout().getMask() == 743676 && i2 == getLayout().getMask();
        double d = i;
        this.lowAlpha = (float) (1.0d - Math.exp((-502.6548245743669d) / d));
        double d2 = 0.4d * d;
        this.ambientAlpha = (float) (1.0d - Math.exp((Math.min(160.0d, d2) * (-6.283185307179586d)) / d));
        this.highAlpha = (float) (1.0d - Math.exp((Math.min(700.0d, d2) * (-6.283185307179586d)) / d));
        this.lfeEnvAttack = (float) (1.0d - Math.exp((-1.0d) / (0.012d * d)));
        this.lfeEnvRelease = (float) (1.0d - Math.exp((-1.0d) / (0.22d * d)));
        this.lfeGainSmoothAlpha = (float) (1.0d - Math.exp((-1.0d) / (0.015d * d)));
        double dMin = (Math.min(80.0d, d2) * 6.283185307179586d) / d;
        double dCos = Math.cos(dMin);
        double dSin = Math.sin(dMin) / 1.3d;
        double d3 = 1.0d / (dSin + 1.0d);
        double d4 = 1.0d - dCos;
        float f = (float) (0.5d * d4 * d3);
        this.lfeB0 = f;
        this.lfeB1 = (float) (d4 * d3);
        this.lfeB2 = f;
        this.lfeA1 = (float) (dCos * (-2.0d) * d3);
        this.lfeA2 = (float) ((1.0d - dSin) * d3);
        float[] fArr = new float[RangesKt.coerceAtLeast((i * 8) / 1000, 1)];
        this.rearSideDelay = fArr;
        this.rearMidDelay = new float[fArr.length];
        this.lfeSmoothCompGain = 1.0f;
        this.cleanBassMix = z2 ? 1.0f : 0.0f;
        this.cleanBassSeeded = z2;
        this.centerAlpha = (float) (1.0d - Math.exp((-471.23889803846896d) / d));
        this.midHighPass = new SurroundHighPass(i, 180.0d);
        this.sideHighPass = new SurroundHighPass(i, 130.0d);
        this.pending = new byte[4];
        this.rampFrames = RangesKt.coerceAtLeast(i / 50, 1);
        this.targetLevels = surroundLevelsSpec;
        this.surroundGain = new Gain(surroundLevelsSpec.getSurround() / 100.0f);
        this.widthGain = new Gain(surroundLevelsSpec.getWidth() / 100.0f);
        this.bassGain = new Gain(surroundLevelsSpec.getBass() / 100.0f);
        this.cleanBassGain = new Gain(INSTANCE.fpTidyBassScaleFor(surroundLevelsSpec));
        this.centerGain = new Gain(fpOpAmplitude(surroundLevelsSpec.getCenterDb()));
        this.heightGain = new Gain(surroundLevelsSpec.getHeight() / 100.0f);
        this.outputGain = new Gain(fpOpAmplitude(surroundLevelsSpec.getGainDb()));
        this.softLimiterEnabled = z;
        this.cleanBassControlEnabled = z2;
        this.output = new byte[0];
    }

    public SurroundLayoutSpec getLayout() {
        return this.layout;
    }

    public /* synthetic */ MusicSurroundUpmixerEngine(int i, SurroundLayoutSpec surroundLayoutSpec, SurroundLevelsSpec surroundLevelsSpec, int i2, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, surroundLayoutSpec, (i3 & 4) != 0 ? new SurroundLevelsSpec(0, 0, 0, 0, 0, 0, 63, (DefaultConstructorMarker) null) : surroundLevelsSpec, (i3 & 8) != 0 ? surroundLayoutSpec.getMask() : i2, (i3 & 16) != 0 ? true : z, (i3 & 32) != 0 ? false : z2);
    }

    public byte[] getOutput() {
        return this.output;
    }

    public final void setSoftLimiterEnabled(boolean enabled) {
        this.softLimiterEnabled = enabled;
    }

    /* JADX INFO: renamed from: fpVerifySoftLimiterEnabled, reason: from getter */
    public final boolean getSoftLimiterEnabled() {
        return this.softLimiterEnabled;
    }

    public final void setCleanBassControlEnabled(boolean enabled) {
        this.cleanBassControlEnabled = enabled;
    }

    /* JADX INFO: renamed from: fpVerifyTidyBassControlEnabled, reason: from getter */
    public final boolean getCleanBassControlEnabled() {
        return this.cleanBassControlEnabled;
    }

    public void setLevels(SurroundLevelsSpec levels) {
        Intrinsics.checkNotNullParameter(levels, "levels");
        if (Intrinsics.areEqual(levels, this.targetLevels)) {
            return;
        }
        this.targetLevels = levels;
        this.rampRemaining = this.rampFrames;
        this.surroundGain.fpOpRampTo(levels.getSurround() / 100.0f, this.rampFrames);
        this.widthGain.fpOpRampTo(levels.getWidth() / 100.0f, this.rampFrames);
        this.bassGain.fpOpRampTo(levels.getBass() / 100.0f, this.rampFrames);
        this.cleanBassGain.fpOpRampTo(INSTANCE.fpTidyBassScaleFor(levels), this.rampFrames);
        this.centerGain.fpOpRampTo(fpOpAmplitude(levels.getCenterDb()), this.rampFrames);
        this.heightGain.fpOpRampTo(levels.getHeight() / 100.0f, this.rampFrames);
        this.outputGain.fpOpRampTo(fpOpAmplitude(levels.getGainDb()), this.rampFrames);
    }

    public void reset() {
        ArraysKt.fill$default(this.rearSideDelay, 0.0f, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(this.rearMidDelay, 0.0f, 0, 0, 6, (Object) null);
        this.cursor = 0;
        this.low = 0.0f;
        this.lfeZ1 = 0.0f;
        this.lfeZ2 = 0.0f;
        this.lfeEnv = 0.0f;
        this.lfeSmoothCompGain = 1.0f;
        this.cleanBassMix = this.cleanBassControlEnabled ? 1.0f : 0.0f;
        this.cleanBassSeeded = this.cleanBassControlEnabled;
        this.centerLow = 0.0f;
        this.midHighPass.reset();
        this.sideHighPass.reset();
        this.ambientLowMid = 0.0f;
        this.ambientLowSide = 0.0f;
        this.highL = 0.0f;
        this.highR = 0.0f;
        this.pendingBytes = 0;
        this.lastOutputBytes = 0;
    }

    private final float fpOpAmplitude(int i) {
        return (float) Math.pow(10.0d, ((double) i) / 20.0d);
    }

    /* JADX INFO: compiled from: MusicSurroundUpmixerEngine.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011R\u001e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/surround/MusicSurroundUpmixerEngine$Gain;", "", "multiplier", "", "<init>", "(F)V", "value", "getValue", "()F", "target", "step", "rampTo", "", "frames", "", "advance", "last", "", "ext-surround-upmix"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Gain {
        private float step;
        private float target;
        private float value;

        public Gain(float f) {
            this.value = f;
            this.target = f;
        }

        public final float getValue() {
            return this.value;
        }

        public final void fpOpRampTo(float f, int i) {
            this.target = f;
            this.step = (f - this.value) / i;
        }

        public final void advance(boolean last) {
            this.value = last ? this.target : this.value + this.step;
        }
    }

    public int process(byte[] input, int offset, int length) {
        float f;
        float fAbs;
        byte b;
        byte b2;
        byte b3;
        int i;
        int i2;
        int i3;
        int i4;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        byte[] bArr;
        float f9;
        int iFpEmitGenericSlice;
        MusicSurroundUpmixerEngine musicSurroundUpmixerEngine = this;
        Intrinsics.checkNotNullParameter(input, "input");
        if (offset < 0 || length < 0 || offset > input.length - length) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int i5 = musicSurroundUpmixerEngine.pendingBytes;
        int i6 = i5 + length;
        int i7 = i6 / 4;
        int channels = musicSurroundUpmixerEngine.getLayout().getChannels() * i7 * 2;
        if (musicSurroundUpmixerEngine.getOutput().length < channels) {
            musicSurroundUpmixerEngine.output = new byte[channels];
        }
        byte[] output = musicSurroundUpmixerEngine.getOutput();
        int length2 = musicSurroundUpmixerEngine.rearSideDelay.length;
        int i8 = length2 / 2;
        float f10 = musicSurroundUpmixerEngine.lowAlpha;
        float f11 = musicSurroundUpmixerEngine.ambientAlpha;
        float f12 = musicSurroundUpmixerEngine.highAlpha;
        float value = musicSurroundUpmixerEngine.widthGain.getValue();
        float value2 = musicSurroundUpmixerEngine.surroundGain.getValue();
        float value3 = musicSurroundUpmixerEngine.bassGain.getValue();
        float value4 = musicSurroundUpmixerEngine.cleanBassGain.getValue();
        float value5 = musicSurroundUpmixerEngine.centerGain.getValue();
        float value6 = musicSurroundUpmixerEngine.heightGain.getValue();
        float value7 = musicSurroundUpmixerEngine.outputGain.getValue();
        boolean z = musicSurroundUpmixerEngine.softLimiterEnabled;
        boolean z2 = musicSurroundUpmixerEngine.cleanBassControlEnabled;
        float f13 = 1.0f / musicSurroundUpmixerEngine.rampFrames;
        float f14 = 1.0f;
        float f15 = musicSurroundUpmixerEngine.cleanBassMix;
        float f16 = musicSurroundUpmixerEngine.lfeZ1;
        float f17 = musicSurroundUpmixerEngine.lfeZ2;
        float f18 = musicSurroundUpmixerEngine.lfeEnv;
        float f19 = musicSurroundUpmixerEngine.lfeSmoothCompGain;
        boolean z3 = z2 || f15 > 1.0E-4f;
        if (!z3 || musicSurroundUpmixerEngine.cleanBassSeeded) {
            if (!z3) {
                musicSurroundUpmixerEngine.cleanBassSeeded = false;
            }
            f = f16;
            fAbs = f18;
        } else {
            musicSurroundUpmixerEngine.centerLow = musicSurroundUpmixerEngine.low;
            musicSurroundUpmixerEngine.midHighPass.reset();
            musicSurroundUpmixerEngine.sideHighPass.reset();
            float f20 = musicSurroundUpmixerEngine.low;
            float f21 = (1.0f - musicSurroundUpmixerEngine.lfeB0) * f20;
            float f22 = (musicSurroundUpmixerEngine.lfeB2 - musicSurroundUpmixerEngine.lfeA2) * f20;
            fAbs = Math.abs(f20);
            musicSurroundUpmixerEngine.cleanBassSeeded = true;
            f = f21;
            f17 = f22;
            f19 = 1.0f;
        }
        float f23 = musicSurroundUpmixerEngine.lfeB0;
        float f24 = musicSurroundUpmixerEngine.lfeB1;
        float f25 = musicSurroundUpmixerEngine.lfeB2;
        float f26 = musicSurroundUpmixerEngine.lfeA1;
        float f27 = musicSurroundUpmixerEngine.lfeA2;
        float f28 = musicSurroundUpmixerEngine.lfeEnvAttack;
        float f29 = musicSurroundUpmixerEngine.lfeEnvRelease;
        float f30 = musicSurroundUpmixerEngine.lfeGainSmoothAlpha;
        float f31 = musicSurroundUpmixerEngine.low;
        float f32 = musicSurroundUpmixerEngine.ambientLowMid;
        float f33 = musicSurroundUpmixerEngine.ambientLowSide;
        float f34 = musicSurroundUpmixerEngine.highL;
        byte[] bArr2 = output;
        float f35 = musicSurroundUpmixerEngine.highR;
        float f36 = fAbs;
        float value8 = value7;
        float f37 = value3;
        float f38 = f32;
        float f39 = value4;
        float f40 = f33;
        float value9 = value5;
        float f41 = f34;
        float f42 = f17;
        float f43 = f19;
        int i9 = 0;
        float f44 = value;
        float f45 = f;
        float value10 = value6;
        float f46 = f31;
        float value11 = value2;
        float fCoerceAtLeast = f15;
        int i10 = channels;
        int i11 = musicSurroundUpmixerEngine.cursor;
        int i12 = 0;
        while (i12 < i7) {
            int i13 = i12;
            int i14 = musicSurroundUpmixerEngine.rampRemaining;
            if (i14 > 0) {
                int i15 = i14 - 1;
                musicSurroundUpmixerEngine.rampRemaining = i15;
                boolean z4 = i15 == 0;
                musicSurroundUpmixerEngine.surroundGain.advance(z4);
                musicSurroundUpmixerEngine.widthGain.advance(z4);
                musicSurroundUpmixerEngine.bassGain.advance(z4);
                musicSurroundUpmixerEngine.cleanBassGain.advance(z4);
                musicSurroundUpmixerEngine.centerGain.advance(z4);
                musicSurroundUpmixerEngine.heightGain.advance(z4);
                musicSurroundUpmixerEngine.outputGain.advance(z4);
                float value12 = musicSurroundUpmixerEngine.widthGain.getValue();
                value11 = musicSurroundUpmixerEngine.surroundGain.getValue();
                float value13 = musicSurroundUpmixerEngine.bassGain.getValue();
                float value14 = musicSurroundUpmixerEngine.cleanBassGain.getValue();
                value9 = musicSurroundUpmixerEngine.centerGain.getValue();
                f37 = value13;
                f39 = value14;
                value10 = musicSurroundUpmixerEngine.heightGain.getValue();
                f44 = value12;
                value8 = musicSurroundUpmixerEngine.outputGain.getValue();
            }
            if (i13 == 0 && i5 > 0) {
                byte[] bArr3 = musicSurroundUpmixerEngine.pending;
                int i16 = bArr3[0] & 255;
                int i17 = (1 < i5 ? bArr3[1] : input[(offset + 1) - i5]) & 255;
                int i18 = (2 < i5 ? bArr3[2] : input[(offset + 2) - i5]) & 255;
                i2 = i16;
                i3 = input[(offset + 3) - i5] & 255;
                i4 = i17;
                i = i18;
            } else {
                int i19 = (offset + (i13 * 4)) - i5;
                int i20 = input[i19] & 255;
                int i21 = input[i19 + 1] & 255;
                i = input[i19 + 2] & 255;
                i2 = i20;
                i3 = input[i19 + 3] & 255;
                i4 = i21;
            }
            float f47 = (short) (i2 | (i4 << 8));
            float f48 = (short) (i | (i3 << 8));
            float f49 = (f47 + f48) * 0.5f;
            float f50 = (f47 - f48) * 0.5f;
            int i22 = i5;
            float f51 = f50 * f44;
            float f52 = f51 - f50;
            float f53 = f47 + f52;
            float f54 = f48 - f52;
            float f55 = f46 + ((f49 - f46) * f10);
            float f56 = f38 + ((f49 - f38) * f11);
            float f57 = f40 + ((f51 - f40) * f11);
            float f58 = f41 + ((f53 - f41) * f12);
            float f59 = f35 + ((f54 - f35) * f12);
            if (z3) {
                if (z2) {
                    if (fCoerceAtLeast < f14) {
                        fCoerceAtLeast = RangesKt.coerceAtMost(fCoerceAtLeast + f13, f14);
                    }
                } else if (fCoerceAtLeast > 0.0f) {
                    fCoerceAtLeast = RangesKt.coerceAtLeast(fCoerceAtLeast - f13, 0.0f);
                }
                float f60 = (f23 * f49) + f45;
                f45 = ((f24 * f49) - (f26 * f60)) + f42;
                f42 = (f25 * f49) - (f27 * f60);
                float fAbs2 = Math.abs(f60);
                f36 += (fAbs2 > f36 ? f28 : f29) * (fAbs2 - f36);
                if (f36 > CLEAN_LFE_THRESHOLD) {
                    float f61 = f36 - CLEAN_LFE_THRESHOLD;
                    f2 = ((f61 / (((CLEAN_LFE_EXCESS_RATIO * f61) / (f61 + CLEAN_LFE_KNEE)) + 1.0f)) + CLEAN_LFE_THRESHOLD) / f36;
                } else {
                    f2 = 1.0f;
                }
                f43 += (f2 - f43) * f30;
                float f62 = f60 * f43 * CLEAN_LFE_BASE_GAIN * f39 * value8;
                if (fCoerceAtLeast >= 0.9999f) {
                    f3 = f62;
                    f14 = 1.0f;
                } else {
                    f14 = 1.0f;
                    f3 = (0.82f * f55 * f37 * value8 * (1.0f - fCoerceAtLeast)) + (f62 * fCoerceAtLeast);
                }
            } else {
                f3 = 0.82f * f55 * f37 * value8;
            }
            float f63 = f36;
            float f64 = f42;
            float f65 = f43;
            float f66 = f45;
            float f67 = fCoerceAtLeast;
            float f68 = f49 - f56;
            float fProcess = f51 - f57;
            if (z3) {
                float f69 = musicSurroundUpmixerEngine.centerLow;
                float f70 = f69 + (musicSurroundUpmixerEngine.centerAlpha * (f49 - f69));
                musicSurroundUpmixerEngine.centerLow = f70;
                float f71 = f49 - (f70 * f67);
                float fProcess2 = f68 + ((musicSurroundUpmixerEngine.midHighPass.process(f49) - f68) * f67);
                fProcess += (musicSurroundUpmixerEngine.sideHighPass.process(f51) - fProcess) * f67;
                f5 = fProcess2;
                f4 = f71;
            } else {
                f4 = f49;
                f5 = f68;
            }
            float fCoerceIn = RangesKt.coerceIn(f5, -32768.0f, 32767.0f);
            float fCoerceIn2 = RangesKt.coerceIn(fProcess, -32768.0f, 32767.0f);
            float[] fArr = musicSurroundUpmixerEngine.rearSideDelay;
            float f72 = fArr[i11];
            float[] fArr2 = musicSurroundUpmixerEngine.rearMidDelay;
            float f73 = fArr2[i11];
            int i23 = i11 + i8;
            if (i23 >= length2) {
                i23 -= length2;
            }
            float f74 = fArr2[i23];
            fArr[i11] = fCoerceIn2;
            fArr2[i11] = fCoerceIn;
            int i24 = i11 + 1;
            if (i24 == length2) {
                i24 = 0;
            }
            float f75 = f53 - f58;
            float f76 = f54 - f59;
            if (musicSurroundUpmixerEngine.fast714) {
                f6 = value8;
                f7 = value11;
                f8 = value9;
                float f77 = f3;
                bArr = bArr2;
                f9 = value10;
                iFpEmitGenericSlice = musicSurroundUpmixerEngine.fpEmit714Slice(bArr, i9, f53, f54, f4, f77, f72, f73, fCoerceIn2, f74, f75, f76, f8, f7, f9, f6, z);
                musicSurroundUpmixerEngine = this;
            } else {
                f6 = value8;
                f7 = value11;
                f8 = value9;
                float f78 = f3;
                bArr = bArr2;
                f9 = value10;
                iFpEmitGenericSlice = musicSurroundUpmixerEngine.fpEmitGenericSlice(bArr, i9, f53, f54, f4, f78, f72, f73, fCoerceIn2, f74, f75, f76, f8, f7, f9, f6, z);
            }
            byte[] bArr4 = bArr;
            i9 = iFpEmitGenericSlice;
            i11 = i24;
            i5 = i22;
            i12 = i13 + 1;
            value9 = f8;
            value11 = f7;
            value10 = f9;
            length2 = length2;
            f46 = f55;
            f38 = f56;
            f40 = f57;
            f41 = f58;
            f35 = f59;
            f36 = f63;
            f42 = f64;
            f43 = f65;
            f45 = f66;
            fCoerceAtLeast = f67;
            bArr2 = bArr4;
            value8 = f6;
            i7 = i7;
            i10 = i10;
        }
        int i25 = i5;
        int i26 = i10;
        musicSurroundUpmixerEngine.low = f46;
        musicSurroundUpmixerEngine.lfeZ1 = f45;
        musicSurroundUpmixerEngine.lfeZ2 = f42;
        musicSurroundUpmixerEngine.lfeEnv = f36;
        musicSurroundUpmixerEngine.lfeSmoothCompGain = f43;
        musicSurroundUpmixerEngine.cleanBassMix = fCoerceAtLeast;
        musicSurroundUpmixerEngine.ambientLowMid = f38;
        musicSurroundUpmixerEngine.ambientLowSide = f40;
        musicSurroundUpmixerEngine.highL = f41;
        musicSurroundUpmixerEngine.highR = f35;
        musicSurroundUpmixerEngine.cursor = i11;
        int i27 = i7 * 4;
        int i28 = i6 - i27;
        if (i28 > 0) {
            b = i27 < i25 ? musicSurroundUpmixerEngine.pending[i27] : input[(offset + i27) - i25];
        } else {
            b = 0;
        }
        if (i28 > 1) {
            int i29 = i27 + 1;
            b2 = i29 < i25 ? musicSurroundUpmixerEngine.pending[i29] : input[((offset + i27) + 1) - i25];
        } else {
            b2 = 0;
        }
        if (i28 > 2) {
            int i30 = i27 + 2;
            b3 = i30 < i25 ? musicSurroundUpmixerEngine.pending[i30] : input[((offset + i27) + 2) - i25];
        } else {
            b3 = 0;
        }
        byte[] bArr5 = musicSurroundUpmixerEngine.pending;
        bArr5[0] = b;
        bArr5[1] = b2;
        bArr5[2] = b3;
        musicSurroundUpmixerEngine.pendingBytes = i28;
        musicSurroundUpmixerEngine.lastOutputBytes = i26;
        return i26;
    }

    private final int fpEmit714Slice(byte[] bArr, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, boolean z) {
        int iFpEmitS16 = fpEmitS16(bArr, fpEmitS16(bArr, fpEmitS16(bArr, fpEmitS16(bArr, i, f * 0.84f * f14, z), f2 * 0.84f * f14, z), f3 * 0.38f * f11 * f14, z), f4, z);
        float f15 = 0.3f * f6;
        int iFpEmitS17 = fpEmitS16(bArr, fpEmitS16(bArr, iFpEmitS16, ((f5 * 0.78f) + f15) * f12 * f14, z), (((-f5) * 0.78f) + f15) * f12 * f14, z);
        float f16 = 0.24f * f8;
        int iFpEmitS18 = fpEmitS16(bArr, fpEmitS16(bArr, fpEmitS16(bArr, fpEmitS16(bArr, iFpEmitS17, ((f7 * 0.65f) + f16) * f12 * f14, z), (((-f7) * 0.65f) + f16) * f12 * f14, z), f9 * 0.43f * f13 * f14, z), 0.43f * f10 * f13 * f14, z);
        float f17 = f5 * 0.21f;
        float f18 = 0.14f * f6;
        return fpEmitS16(bArr, fpEmitS16(bArr, iFpEmitS18, ((f9 * 0.23f) + f17 + f18) * f13 * f14, z), (((0.23f * f10) - f17) + f18) * f13 * f14, z);
    }

    private final int fpEmitGenericSlice(byte[] bArr, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, boolean z) {
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        int iFpEmitS16 = i;
        for (int i2 : this.mixedPositions) {
            switch (i2) {
                case 2:
                    f15 = 0.84f * f;
                    f16 = f15 * f14;
                    break;
                case 3:
                    f15 = 0.84f * f2;
                    f16 = f15 * f14;
                    break;
                case 4:
                    f17 = 0.38f * f3 * f11;
                    f16 = f17 * f14;
                    break;
                case 5:
                    f16 = f4;
                    break;
                case 6:
                    f18 = f5 * 0.78f;
                    f19 = f18 + (0.3f * f6);
                    f17 = f19 * f12;
                    f16 = f17 * f14;
                    break;
                case 7:
                    f18 = (-f5) * 0.78f;
                    f19 = f18 + (0.3f * f6);
                    f17 = f19 * f12;
                    f16 = f17 * f14;
                    break;
                case 8:
                case 26:
                    f20 = 0.3f * f;
                    f16 = f20 * f14;
                    break;
                case 9:
                case 27:
                    f20 = 0.3f * f2;
                    f16 = f20 * f14;
                    break;
                case 10:
                    f21 = 0.23f * f6 * f12;
                    f16 = f21 * f14;
                    break;
                case 11:
                    f22 = f7 * 0.65f;
                    f19 = f22 + (0.24f * f8);
                    f17 = f19 * f12;
                    f16 = f17 * f14;
                    break;
                case 12:
                    f22 = (-f7) * 0.65f;
                    f19 = f22 + (0.24f * f8);
                    f17 = f19 * f12;
                    f16 = f17 * f14;
                    break;
                case 13:
                case 15:
                case 18:
                    f17 = (f9 + f10) * 0.14f * f13;
                    f16 = f17 * f14;
                    break;
                case 14:
                    f23 = 0.43f * f9;
                    f16 = f23 * f13 * f14;
                    break;
                case 16:
                    f23 = 0.43f * f10;
                    f16 = f23 * f13 * f14;
                    break;
                case 17:
                    f24 = (0.23f * f9) + (f5 * 0.21f);
                    f21 = (f24 + (0.14f * f6)) * f13;
                    f16 = f21 * f14;
                    break;
                case 19:
                    f24 = (0.23f * f10) - (f5 * 0.21f);
                    f21 = (f24 + (0.14f * f6)) * f13;
                    f16 = f21 * f14;
                    break;
                case 20:
                    f25 = 0.3f * f9;
                    f20 = (f25 + (0.18f * f8)) * f13;
                    f16 = f20 * f14;
                    break;
                case 21:
                    f25 = 0.3f * f10;
                    f20 = (f25 + (0.18f * f8)) * f13;
                    f16 = f20 * f14;
                    break;
                case 22:
                    f26 = 0.2f * f;
                    f16 = f26 * f14;
                    break;
                case 23:
                    f26 = 0.2f * f3 * f11;
                    f16 = f26 * f14;
                    break;
                case 24:
                    f26 = 0.2f * f2;
                    f16 = f26 * f14;
                    break;
                case 25:
                    f16 = 0.5f * f4;
                    break;
                default:
                    f16 = 0.0f;
                    break;
            }
            iFpEmitS16 = fpEmitS16(bArr, iFpEmitS16, f16, z);
        }
        return iFpEmitS16;
    }

    private final int fpEmitS16(byte[] bArr, int i, float f, boolean z) {
        if (z) {
            f = INSTANCE.fpCommitSoftKneeLimiter(f);
        }
        int iCoerceIn = RangesKt.coerceIn(Math.round(f), -32768, 32767);
        bArr[i] = (byte) iCoerceIn;
        bArr[i + 1] = (byte) (iCoerceIn >> 8);
        return i + 2;
    }

    public String diagnosticSummary() {
        int[] iArr = this.positions;
        final int length = iArr.length * 2;
        return CollectionsKt.joinToString$default(ArraysKt.getIndices(iArr), ",", "lastPcmPeakByMaskBit=", " cleanBass=" + this.cleanBassControlEnabled, 0, (CharSequence) null, new Function1() { // from class: com.zcplay.ext.surround.MusicSurroundUpmixerEngine$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MusicSurroundUpmixerEngine.diagnosticSummary$lambda$2(this.f$0, length, ((Integer) obj).intValue());
            }
        }, 24, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence diagnosticSummary$lambda$2(MusicSurroundUpmixerEngine musicSurroundUpmixerEngine, int i, int i2) {
        String str;
        int i3 = i2 * 2;
        int iMax = 0;
        while (i3 < Math.min(musicSurroundUpmixerEngine.lastOutputBytes, i * 1024)) {
            iMax = Math.max(iMax, Math.abs((int) ((short) ((musicSurroundUpmixerEngine.getOutput()[i3] & 255) | (musicSurroundUpmixerEngine.getOutput()[i3 + 1] << 8)))));
            i3 += i;
        }
        if (iMax <= 0) {
            str = "-inf";
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(Math.log10(((double) iMax) / 32768.0d) * 20.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        return musicSurroundUpmixerEngine.positions[i2] + ":" + str;
    }

    /* JADX INFO: compiled from: MusicSurroundUpmixerEngine.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/surround/MusicSurroundUpmixerEngine$Companion;", "", "<init>", "()V", "SOFT_KNEE_THRESHOLD", "", "SOFT_KNEE_HEADROOM", "CLEAN_LFE_BASE_GAIN", "CLEAN_LFE_THRESHOLD", "CLEAN_LFE_KNEE", "CLEAN_LFE_EXCESS_RATIO", "cleanBassScaleFor", "levels", "Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;", "applySoftKneeLimiter", "value", "ext-surround-upmix"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float fpTidyBassScaleFor(SurroundLevelsSpec surroundLevelsSpec) {
            return surroundLevelsSpec.getBass() / 100.0f;
        }

        @JvmStatic
        public final float fpCommitSoftKneeLimiter(float f) {
            float fAbs = Math.abs(f);
            if (fAbs <= MusicSurroundUpmixerEngine.SOFT_KNEE_THRESHOLD) {
                return f;
            }
            float f2 = fAbs - MusicSurroundUpmixerEngine.SOFT_KNEE_THRESHOLD;
            float f3 = ((f2 / (f2 + MusicSurroundUpmixerEngine.SOFT_KNEE_HEADROOM)) * MusicSurroundUpmixerEngine.SOFT_KNEE_HEADROOM) + MusicSurroundUpmixerEngine.SOFT_KNEE_THRESHOLD;
            return f < 0.0f ? -f3 : f3;
        }
    }
}
