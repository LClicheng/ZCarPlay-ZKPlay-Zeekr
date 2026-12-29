package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MicrophoneVoiceLeveler.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0013\n\u0002\b\u0012\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u0000 :2\u00020\u0001:\u0001:BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020,J\u0016\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J(\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u00102\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u00103\u001a\u00020\b2\b\b\u0002\u00104\u001a\u00020.J\u0018\u00105\u001a\u00020\u00032\u0006\u0010+\u001a\u00020,2\u0006\u00106\u001a\u00020\u0003H\u0002J\u0010\u00107\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u00108\u001a\u00020\b2\u0006\u00109\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/shilapi/xcertplay/media/MicrophoneVoiceLeveler;", "", "sampleRate", "", "channels", "report", "Lkotlin/Function1;", "", "", "targetPeakDbfs", "nowNs", "Lkotlin/Function0;", "", "<init>", "(IILkotlin/jvm/functions/Function1;ILkotlin/jvm/functions/Function0;)V", "targetPeakAmplitude", "", "value", "gain", "getGain$shared", "()D", "envelope", "sinceVoice", "noiseRms", "winDt", "", "winRms", "winCrest", "winHead", "winSize", "winSeconds", "windowStart", "frames", "boostedFrames", "limitedFrames", "inputPeak", "outputPeak", "outputSquareSum", "outputSamples", "maxGain", "farEndHold", "echoLimitedFrames", "process", "pcm", "", "farEndActive", "", "updateStationaryNoiseFloor", "peak", "rms", "seconds", "flush", "ended", "sample", "index", "db", "emit", "line", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MicrophoneVoiceLeveler {
    private static final double ATTACK_TAU = 0.1d;
    private static final double BROADBAND_NOISE_MIN_CREST = 2.4d;
    private static final double ENVELOPE_RELEASE_TAU = 0.25d;
    private static final double FAR_END_HOLD_SECONDS = 0.22d;
    private static final double FAR_END_MAX_GAIN = 1.0d;
    private static final double FAST_RELEASE_TAU = 0.025d;
    private static final double FULL_SCALE = 32768.0d;
    private static final double HOLD_SECONDS = 0.4d;
    private static final double INITIAL_NOISE_RMS = 18.0d;
    private static final double MAX_GAIN = 31.622776601683793d;
    private static final double MAX_NOISE_RMS = 650.0d;
    private static final double MIN_NOISE_RMS = 10.0d;
    private static final int MIN_VOICE_PEAK = 48;
    private static final double MIN_VOICE_RMS = 10.0d;
    private static final double NOISE_DOWN_TAU = 0.12d;
    private static final double NOISE_UP_TAU = 0.45d;
    private static final double SAFE_PEAK_CEILING = 30000.0d;
    private static final int SAFE_PEAK_CEILING_INT = 30000;
    private static final double SILENCE_RELEASE_TAU = 0.15d;
    public static final int SPEECH_TARGET_PEAK_DBFS = -10;
    private static final double STATIONARITY_CONFIRM_SECONDS = 0.4d;
    private static final double STATIONARITY_MAX_MIN_RATIO = 2.2d;
    private static final int STATIONARITY_RING_CAPACITY = 64;
    private static final double STATIONARITY_WINDOW_MAX_SECONDS = 0.48d;
    public static final int TELEPHONY_TARGET_PEAK_DBFS = -8;
    private static final double VOICE_SNR_RATIO = 1.85d;
    private long boostedFrames;
    private final int channels;
    private long echoLimitedFrames;
    private double envelope;
    private double farEndHold;
    private long frames;
    private double gain;
    private int inputPeak;
    private long limitedFrames;
    private double maxGain;
    private double noiseRms;
    private final Function0<Long> nowNs;
    private int outputPeak;
    private long outputSamples;
    private double outputSquareSum;
    private final Function1<String, Unit> report;
    private final int sampleRate;
    private double sinceVoice;
    private final double targetPeakAmplitude;
    private final int targetPeakDbfs;
    private final double[] winCrest;
    private final double[] winDt;
    private int winHead;
    private final double[] winRms;
    private double winSeconds;
    private int winSize;
    private long windowStart;

    /* JADX WARN: Multi-variable type inference failed */
    public MicrophoneVoiceLeveler(int i, int i2, Function1<? super String, Unit> function1, int i3, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function1, "report");
        Intrinsics.checkNotNullParameter(function0, "nowNs");
        this.sampleRate = i;
        this.channels = i2;
        this.report = function1;
        this.targetPeakDbfs = i3;
        this.nowNs = function0;
        this.targetPeakAmplitude = Math.pow(10.0d, ((double) RangesKt.coerceIn(i3, -20, -3)) / 20.0d) * FULL_SCALE;
        this.gain = FAR_END_MAX_GAIN;
        this.sinceVoice = 8.988465674311579E307d;
        this.noiseRms = INITIAL_NOISE_RMS;
        this.winDt = new double[64];
        this.winRms = new double[64];
        this.winCrest = new double[64];
        this.windowStart = ((Number) function0.invoke()).longValue();
        this.maxGain = FAR_END_MAX_GAIN;
        emit("Microphone: leveler enabled maxGainDb=30 targetPeakDbfs=" + i3);
    }

    public /* synthetic */ MicrophoneVoiceLeveler(int i, int i2, Function1 function1, int i3, AnonymousClass2 anonymousClass2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i4 & 4) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneVoiceLeveler$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MicrophoneVoiceLeveler._init_$lambda$0((String) obj);
            }
        } : function1, (i4 & 8) != 0 ? -8 : i3, (i4 & 16) != 0 ? AnonymousClass2.INSTANCE : anonymousClass2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.MicrophoneVoiceLeveler$2, reason: invalid class name */
    /* JADX INFO: compiled from: MicrophoneVoiceLeveler.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m31invoke() {
            return Long.valueOf(System.nanoTime());
        }
    }

    /* JADX INFO: renamed from: getGain$shared, reason: from getter */
    public final double getGain() {
        return this.gain;
    }

    public final void process(byte[] pcm) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        process(pcm, false);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0198  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e5  */
    public final void process(byte[] pcm, boolean farEndActive) {
        double d;
        double d2;
        double dMin;
        double dMin2;
        double d3;
        double d4;
        double dCoerceIn;
        double dMin3;
        boolean z;
        int iCoerceAtLeast;
        int i;
        int i2;
        int iSample;
        double d5;
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        int length = pcm.length / 2;
        if (length == 0) {
            return;
        }
        double d6 = 0.0d;
        int iMax = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int iSample2 = sample(pcm, i3);
            iMax = Math.max(iMax, Math.abs(iSample2));
            double d7 = iSample2;
            d6 += d7 * d7;
        }
        double d8 = length;
        double dSqrt = Math.sqrt(d6 / d8);
        double dCoerceAtLeast = (d8 / ((double) RangesKt.coerceAtLeast(this.channels, 1))) / ((double) RangesKt.coerceAtLeast(this.sampleRate, 1));
        double dCoerceAtLeast2 = farEndActive ? FAR_END_HOLD_SECONDS : RangesKt.coerceAtLeast(this.farEndHold - dCoerceAtLeast, 0.0d);
        this.farEndHold = dCoerceAtLeast2;
        double dMax = MAX_GAIN;
        double d9 = dCoerceAtLeast2;
        double d10 = dCoerceAtLeast2 > 0.0d ? FAR_END_MAX_GAIN : 31.622776601683793d;
        if (d9 > 0.0d) {
            this.echoLimitedFrames++;
        }
        this.gain = Math.min(this.gain, d10);
        int i4 = iMax;
        fpPatchStationaryNoiseFloor(i4, dSqrt, dCoerceAtLeast, farEndActive);
        double dCoerceIn2 = RangesKt.coerceIn(this.noiseRms, 10.0d, MAX_NOISE_RMS);
        double d11 = d10;
        double d12 = i4;
        double d13 = -dCoerceAtLeast;
        this.envelope = Math.max(d12, this.envelope * Math.exp(d13 / ENVELOPE_RELEASE_TAU));
        boolean z2 = i4 >= 48 && dSqrt >= Math.max(10.0d, dCoerceIn2 * VOICE_SNR_RATIO) && this.envelope < this.targetPeakAmplitude;
        this.sinceVoice = z2 ? 0.0d : this.sinceVoice + dCoerceAtLeast;
        if (i4 == 0) {
            d = FAR_END_MAX_GAIN;
        } else {
            double d14 = SAFE_PEAK_CEILING / d12;
            d = FAR_END_MAX_GAIN;
            dMax = Math.max(FAR_END_MAX_GAIN, d14);
        }
        double dMin4 = Math.min(d11, dMax);
        if (d11 > d && i4 < SAFE_PEAK_CEILING_INT) {
            if (z2) {
                double dMin5 = Math.min(this.gain, dMin4);
                double dCoerceIn3 = RangesKt.coerceIn(this.targetPeakAmplitude / RangesKt.coerceAtLeast(this.envelope, d), FAR_END_MAX_GAIN, d11);
                d2 = dMin4;
                dMin = Math.min(dCoerceIn3, d2);
                d3 = dMin < dMin5 ? 0.025d : ATTACK_TAU;
                dMin2 = dMin5;
            } else {
                d2 = dMin4;
                double d15 = this.envelope;
                double d16 = this.targetPeakAmplitude;
                if (d15 < d16) {
                    double d17 = this.gain;
                    if (d17 > FAR_END_MAX_GAIN && this.sinceVoice <= 0.4d) {
                        dMin = Math.min(d17, d2);
                        dMin2 = dMin;
                        d3 = ATTACK_TAU;
                    }
                }
                if (d15 < d16) {
                    double d18 = this.gain;
                    if (d18 > FAR_END_MAX_GAIN) {
                        d3 = 0.15d;
                        dMin2 = Math.min(d18, d2);
                        dMin = FAR_END_MAX_GAIN;
                    }
                }
            }
            d4 = dMin;
            dCoerceIn = RangesKt.coerceIn(dMin2 + ((dMin - dMin2) * (((double) 1) - Math.exp(d13 / d3))), FAR_END_MAX_GAIN, MAX_GAIN);
            if (d4 == FAR_END_MAX_GAIN || dCoerceIn >= 1.01d) {
                dMin3 = Math.min(dCoerceIn, d2);
            } else {
                dMin3 = 1.0d;
            }
            if (this.gain <= d2 || d4 > d2) {
                this.limitedFrames++;
            }
            if (dMin3 > 1.01d) {
                this.boostedFrames++;
            }
            z = true;
            iCoerceAtLeast = RangesKt.coerceAtLeast(this.channels, 1);
            i = ((length + iCoerceAtLeast) - 1) / iCoerceAtLeast;
            i2 = 0;
            while (i2 < length) {
                iSample = sample(pcm, i2);
                int i5 = i2;
                d5 = (((dMin3 - dMin2) * ((double) ((i2 / iCoerceAtLeast) + 1))) / ((double) i)) + dMin2;
                if (d5 <= 1.000001d) {
                    iSample = RangesKt.coerceIn(MathKt.roundToInt(((double) iSample) * d5), -30000, SAFE_PEAK_CEILING_INT);
                }
                int i6 = i5 * 2;
                pcm[i6] = (byte) iSample;
                z = true;
                pcm[i6 + 1] = (byte) (iSample >> 8);
                this.outputPeak = Math.max(this.outputPeak, Math.abs(iSample));
                double d19 = iSample;
                this.outputSquareSum += d19 * d19;
                i2 = i5 + 1;
            }
            this.outputSamples += (long) length;
            this.gain = dMin3;
            this.inputPeak = Math.max(this.inputPeak, i4);
            this.maxGain = Math.max(this.maxGain, Math.max(dMin2, dMin3));
            this.frames++;
        }
        d2 = dMin4;
        dMin = FAR_END_MAX_GAIN;
        dMin2 = FAR_END_MAX_GAIN;
        d3 = ATTACK_TAU;
        d4 = dMin;
        dCoerceIn = RangesKt.coerceIn(dMin2 + ((dMin - dMin2) * (((double) 1) - Math.exp(d13 / d3))), FAR_END_MAX_GAIN, MAX_GAIN);
        if (d4 == FAR_END_MAX_GAIN) {
            dMin3 = Math.min(dCoerceIn, d2);
        } else {
            dMin3 = Math.min(dCoerceIn, d2);
        }
        if (this.gain <= d2) {
            this.limitedFrames++;
        } else {
            this.limitedFrames++;
        }
        if (dMin3 > 1.01d) {
            this.boostedFrames++;
        }
        z = true;
        iCoerceAtLeast = RangesKt.coerceAtLeast(this.channels, 1);
        i = ((length + iCoerceAtLeast) - 1) / iCoerceAtLeast;
        i2 = 0;
        while (i2 < length) {
            iSample = sample(pcm, i2);
            int i7 = i2;
            d5 = (((dMin3 - dMin2) * ((double) ((i2 / iCoerceAtLeast) + 1))) / ((double) i)) + dMin2;
            if (d5 <= 1.000001d) {
                iSample = RangesKt.coerceIn(MathKt.roundToInt(((double) iSample) * d5), -30000, SAFE_PEAK_CEILING_INT);
            }
            int i8 = i7 * 2;
            pcm[i8] = (byte) iSample;
            z = true;
            pcm[i8 + 1] = (byte) (iSample >> 8);
            this.outputPeak = Math.max(this.outputPeak, Math.abs(iSample));
            double d110 = iSample;
            this.outputSquareSum += d110 * d110;
            i2 = i7 + 1;
        }
        this.outputSamples += (long) length;
        this.gain = dMin3;
        this.inputPeak = Math.max(this.inputPeak, i4);
        this.maxGain = Math.max(this.maxGain, Math.max(dMin2, dMin3));
        this.frames++;
    }

    private final void fpPatchStationaryNoiseFloor(int i, double d, double d2, boolean z) {
        double d3;
        if (i > 0) {
            double d4 = 0.0d;
            if (d <= 0.0d || d2 <= 0.0d) {
                return;
            }
            double d5 = ((double) i) / d;
            int i2 = this.winHead;
            int i3 = this.winSize;
            int i4 = (i2 + i3) % 64;
            if (i3 == 64) {
                this.winSeconds = RangesKt.coerceAtLeast(this.winSeconds - this.winDt[i2], 0.0d);
                this.winHead = (this.winHead + 1) % 64;
                this.winSize--;
            }
            this.winDt[i4] = d2;
            this.winRms[i4] = d;
            this.winCrest[i4] = d5;
            this.winSize++;
            this.winSeconds += d2;
            while (true) {
                d3 = this.winSeconds;
                if (d3 <= STATIONARITY_WINDOW_MAX_SECONDS || this.winSize <= 1) {
                    break;
                }
                this.winSeconds = RangesKt.coerceAtLeast(d3 - this.winDt[this.winHead], 0.0d);
                this.winHead = (this.winHead + 1) % 64;
                this.winSize--;
            }
            if (d < this.noiseRms) {
                double dExp = FAR_END_MAX_GAIN - Math.exp((-d2) / NOISE_DOWN_TAU);
                double d6 = this.noiseRms;
                this.noiseRms = d6 + ((d - d6) * dExp);
                return;
            }
            if (d3 < 0.4d || z || d >= MAX_NOISE_RMS) {
                return;
            }
            int i5 = this.winSize;
            double d7 = Double.MAX_VALUE;
            int i6 = 0;
            double d8 = 0.0d;
            double d9 = 0.0d;
            while (i6 < i5) {
                double d10 = d4;
                int i7 = (this.winHead + i6) % 64;
                double d11 = this.winRms[i7];
                if (d11 < d7) {
                    d7 = d11;
                }
                if (d11 > d9) {
                    d9 = d11;
                }
                d8 += this.winCrest[i7];
                i6++;
                d4 = d10;
            }
            double d12 = d4;
            double d13 = d8 / ((double) this.winSize);
            if (d7 <= d12 || d9 / d7 >= STATIONARITY_MAX_MIN_RATIO || d13 < BROADBAND_NOISE_MIN_CREST) {
                return;
            }
            double dExp2 = FAR_END_MAX_GAIN - Math.exp((-d2) / NOISE_UP_TAU);
            double d14 = this.noiseRms;
            this.noiseRms = d14 + ((d - d14) * dExp2);
        }
    }

    public static /* synthetic */ void flush$default(MicrophoneVoiceLeveler microphoneVoiceLeveler, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        microphoneVoiceLeveler.flush(z);
    }

    public final void flush(boolean ended) {
        long j;
        long jLongValue = ((Number) this.nowNs.invoke()).longValue();
        if (ended || jLongValue - this.windowStart >= AudioRenderer.STATS_WINDOW_NS) {
            if (this.frames > 0) {
                long j2 = this.outputSamples;
                int iRoundToInt = j2 > 0 ? MathKt.roundToInt(Math.sqrt(this.outputSquareSum / j2)) : 0;
                emit("Microphone: leveler gainDb=" + db(this.gain) + " maxGainDb=" + db(this.maxGain) + " inputPeakDbfs=" + MicrophoneCaptureStats.INSTANCE.peakDbfs$shared(this.inputPeak) + " outputPeakDbfs=" + MicrophoneCaptureStats.INSTANCE.peakDbfs$shared(this.outputPeak) + " outputRmsDbfs=" + MicrophoneCaptureStats.INSTANCE.peakDbfs$shared(iRoundToInt) + " boostedFrames=" + this.boostedFrames + " frames=" + this.frames + " limitedFrames=" + this.limitedFrames + " echoLimitedFrames=" + this.echoLimitedFrames + " ended=" + ended);
                j = jLongValue;
            } else {
                j = jLongValue;
            }
            this.windowStart = j;
            this.frames = 0L;
            this.boostedFrames = 0L;
            this.limitedFrames = 0L;
            this.echoLimitedFrames = 0L;
            this.inputPeak = 0;
            this.outputPeak = 0;
            this.outputSquareSum = 0.0d;
            this.outputSamples = 0L;
            this.maxGain = FAR_END_MAX_GAIN;
        }
    }

    private final int sample(byte[] pcm, int index) {
        int i = index * 2;
        return (pcm[i + 1] << 8) | (pcm[i] & 255);
    }

    private final int db(double value) {
        return MathKt.roundToInt(((double) 20) * Math.log10(RangesKt.coerceAtLeast(value, FAR_END_MAX_GAIN)));
    }

    private final void emit(String line) {
        try {
            Result.Companion companion = Result.Companion;
            MicrophoneVoiceLeveler microphoneVoiceLeveler = this;
            this.report.invoke(line);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
