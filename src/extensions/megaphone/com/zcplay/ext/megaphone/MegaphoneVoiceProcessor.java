package com.zcplay.ext.megaphone;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MegaphoneVoiceProcessor.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u0012\n\u0002\b\n\b\u0000\u0018\u0000 $2\u00020\u0001:\u0002#$B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003J\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\nH\u0002J\u0010\u0010\"\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneVoiceProcessor;", "", "sampleRate", "", "<init>", "(I)V", "highPass", "Lcom/zcplay/ext/megaphone/MegaphoneVoiceProcessor$Biquad;", "lowPass", "envAttack", "", "envRelease", "gainAttack", "gainRelease", "holdSamples", "levelRelease", "floorRiseMultiplier", "autoUp", "autoDown", "env", "floor", "gate", "hold", "level", "auto", "process", "pcm", "", "length", "volumePercent", "boost", "autoStep", "x", "currentGate", "gateStep", "Biquad", "Companion", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneVoiceProcessor {
    public static final float BASE_GAIN = 20.0f;
    public static final float CLOSED = 0.063f;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final float LIMITER_KNEE = 24000.0f;
    public static final float MAX_AUTO = 4.0f;
    public static final float MIN_OPEN = 500.0f;
    public static final float OPEN_RATIO = 4.0f;
    public static final float TARGET = 23000.0f;
    private float auto;
    private final float autoDown;
    private final float autoUp;
    private float env;
    private final float envAttack;
    private final float envRelease;
    private float floor;
    private final float floorRiseMultiplier;
    private final float gainAttack;
    private final float gainRelease;
    private float gate;
    private final Biquad highPass;
    private int hold;
    private final int holdSamples;
    private float level;
    private final float levelRelease;
    private final Biquad lowPass;

    public MegaphoneVoiceProcessor(int i) {
        this.highPass = Biquad.INSTANCE.highPass(i, 150.0d);
        this.lowPass = Biquad.INSTANCE.fpOpLowPass(i, 5000.0d);
        Companion companion = INSTANCE;
        this.envAttack = companion.fpOpCoeff(i, 0.003d);
        this.envRelease = companion.fpOpCoeff(i, 0.04d);
        this.gainAttack = companion.fpOpCoeff(i, 0.002d);
        this.gainRelease = companion.fpOpCoeff(i, 0.08d);
        this.holdSamples = RangesKt.coerceAtLeast((i * 120) / 1000, 1);
        double d = i;
        this.levelRelease = (float) Math.exp((-1.0d) / (2.0d * d));
        this.floorRiseMultiplier = (float) Math.exp(0.69314718d / d);
        this.autoUp = companion.fpOpCoeff(i, 0.6d);
        this.autoDown = companion.fpOpCoeff(i, 0.01d);
        this.floor = -1.0f;
        this.gate = 0.063f;
        this.auto = 1.0f;
    }

    public final int process(byte[] pcm, int length, int volumePercent, int boost) {
        int iMin;
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        if (length < 2 || (iMin = Math.min(length, pcm.length) & (-2)) < 2) {
            return 0;
        }
        int iCoerceIn = RangesKt.coerceIn(volumePercent, 0, 100);
        if (iCoerceIn <= 0) {
            ArraysKt.fill(pcm, (byte) 0, 0, iMin);
            return 0;
        }
        float f = iCoerceIn / 100.0f;
        float fCoerceIn = RangesKt.coerceIn(boost, 1, 3);
        int i = 0;
        for (int i2 = 0; i2 < iMin; i2 += 2) {
            int i3 = i2 + 1;
            float fStep = this.lowPass.step(this.highPass.step((short) ((pcm[i2] & 255) | (pcm[i3] << 8)))) * 20.0f;
            float fFpOpGateStep = fpOpGateStep(fStep);
            int iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(INSTANCE.fpOpSoftLimit(fFpOpGateStep * fStep * fpSmartStep(fStep, fFpOpGateStep) * f * fCoerceIn)), -32768, 32767);
            pcm[i2] = (byte) iCoerceIn2;
            pcm[i3] = (byte) (iCoerceIn2 >> 8);
            int iAbs = iCoerceIn2 == -32768 ? 32768 : Math.abs(iCoerceIn2);
            if (iAbs > i) {
                i = iAbs;
            }
        }
        if (i >= 32767) {
            return 100;
        }
        return (i * 100) / 32767;
    }

    private final float fpSmartStep(float f, float f2) {
        if (f2 > 0.5f) {
            float fAbs = Math.abs(f);
            float f3 = this.level;
            if (fAbs <= f3) {
                fAbs = this.levelRelease * f3;
            }
            this.level = fAbs;
            if (fAbs > 500.0f) {
                float fCoerceIn = RangesKt.coerceIn(23000.0f / fAbs, 1.0f, 4.0f);
                float f4 = this.auto;
                this.auto = f4 + ((fCoerceIn < f4 ? this.autoDown : this.autoUp) * (fCoerceIn - f4));
            }
        }
        return this.auto;
    }

    private final float fpOpGateStep(float f) {
        float fAbs = Math.abs(f);
        float f2 = this.env;
        float f3 = f2 + ((fAbs > f2 ? this.envAttack : this.envRelease) * (fAbs - f2));
        this.env = f3;
        if (this.floor < 0.0f) {
            this.floor = f3;
        }
        float f4 = this.floor;
        float f5 = f3 < f4 ? f3 : f4 * this.floorRiseMultiplier;
        this.floor = f5;
        boolean z = f3 > Math.max(500.0f, f5 * 4.0f);
        if (z) {
            this.hold = this.holdSamples;
        } else {
            int i = this.hold;
            if (i > 0) {
                this.hold = i - 1;
            }
        }
        float f6 = (z || this.hold > 0) ? 1.0f : 0.063f;
        float f7 = this.gate;
        float f8 = f7 + ((f6 > f7 ? this.gainAttack : this.gainRelease) * (f6 - f7));
        this.gate = f8;
        return f8;
    }

    /* JADX INFO: compiled from: MegaphoneVoiceProcessor.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneVoiceProcessor$Biquad;", "", "b0", "", "b1", "b2", "a0", "a1", "a2", "<init>", "(DDDDDD)V", "", "x1", "x2", "y1", "y2", "step", "x", "Companion", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    public static final class Biquad {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final float a1;
        private final float a2;
        private final float b0;
        private final float b1;
        private final float b2;
        private float x1;
        private float x2;
        private float y1;
        private float y2;

        public /* synthetic */ Biquad(double d, double d2, double d3, double d4, double d5, double d6, DefaultConstructorMarker defaultConstructorMarker) {
            this(d, d2, d3, d4, d5, d6);
        }

        private Biquad(double d, double d2, double d3, double d4, double d5, double d6) {
            this.b0 = (float) (d / d4);
            this.b1 = (float) (d2 / d4);
            this.b2 = (float) (d3 / d4);
            this.a1 = (float) (d5 / d4);
            this.a2 = (float) (d6 / d4);
        }

        public final float step(float x) {
            float f = this.b0 * x;
            float f2 = this.b1;
            float f3 = this.x1;
            float f4 = f + (f2 * f3) + (this.b2 * this.x2);
            float f5 = this.a1;
            float f6 = this.y1;
            float f7 = (f4 - (f5 * f6)) - (this.a2 * this.y2);
            this.x2 = f3;
            this.x1 = x;
            this.y2 = f6;
            this.y1 = f7;
            return f7;
        }

        /* JADX INFO: compiled from: MegaphoneVoiceProcessor.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneVoiceProcessor$Biquad$Companion;", "", "<init>", "()V", "highPass", "Lcom/zcplay/ext/megaphone/MegaphoneVoiceProcessor$Biquad;", "rate", "", "hz", "", "lowPass", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Biquad highPass(int rate, double hz) {
                double d = (6.283185307179586d * hz) / ((double) rate);
                double dCos = Math.cos(d);
                double dSin = Math.sin(d) / 1.4142d;
                double d2 = dCos + 1.0d;
                double d3 = d2 / 2.0d;
                return new Biquad(d3, -d2, d3, dSin + 1.0d, (-2.0d) * dCos, 1.0d - dSin, null);
            }

            public final Biquad fpOpLowPass(int i, double d) {
                double d2 = (6.283185307179586d * d) / ((double) i);
                double dCos = Math.cos(d2);
                double dSin = Math.sin(d2) / 1.4142d;
                double d3 = 1.0d - dCos;
                double d4 = d3 / 2.0d;
                return new Biquad(d4, d3, d4, dSin + 1.0d, (-2.0d) * dCos, 1.0d - dSin, null);
            }
        }
    }

    /* JADX INFO: compiled from: MegaphoneVoiceProcessor.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneVoiceProcessor$Companion;", "", "<init>", "()V", "BASE_GAIN", "", "CLOSED", "OPEN_RATIO", "MIN_OPEN", "TARGET", "MAX_AUTO", "LIMITER_KNEE", "coeff", "rate", "", "seconds", "", "softLimit", "y", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float fpOpCoeff(int i, double d) {
            return 1.0f - ((float) Math.exp((-1.0d) / (((double) i) * d)));
        }

        public final float fpOpSoftLimit(float f) {
            float fAbs = Math.abs(f);
            return fAbs <= MegaphoneVoiceProcessor.LIMITER_KNEE ? f : Math.copySign((((float) Math.tanh((fAbs - MegaphoneVoiceProcessor.LIMITER_KNEE) / 8767.0f)) * 8767.0f) + MegaphoneVoiceProcessor.LIMITER_KNEE, f);
        }
    }
}
