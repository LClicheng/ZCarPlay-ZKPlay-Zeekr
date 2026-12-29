package com.zcplay.ext.cardsp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarDspBiquad.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u001e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017J\u001e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017J_\u0010\u001a\u001a\u00020\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u0017¢\u0006\u0002\u0010$J*\u0010%\u001a\u00020&2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u0017JK\u0010)\u001a\u00020&2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\u001c2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020&¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005J\u000e\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspResponseModel;", "", "<init>", "()V", "EQ_PEAKING_Q", "", "EQ_SHELF_SLOPE", "SUB_BASS_FREQ_HZ", "VOCAL_CLARITY_FREQ_HZ", "AIR_SHELF_FREQ_HZ", "configureEqBand", "", "filter", "Lcom/zcplay/ext/cardsp/MultiChannelBiquad;", "bandIndex", "", "sampleRate", "gainDb", "frontBandDb", "cfg", "Lcom/zcplay/ext/cardsp/CarDspConfig;", "i", "guard", "", "frontShelfDb", "svcBassDb", "configureFilterBank", "eqFilters", "", "subBassShelf", "vocalClarityPeak", "airShelf", "config", "svcBassBoostDb", "svcClarityBoostDb", "multichannelGuard", "([Lcom/zcplay/ext/cardsp/MultiChannelBiquad;Lcom/zcplay/ext/cardsp/MultiChannelBiquad;Lcom/zcplay/ext/cardsp/MultiChannelBiquad;Lcom/zcplay/ext/cardsp/MultiChannelBiquad;Lcom/zcplay/ext/cardsp/CarDspConfig;DDDZ)V", "evalTotalResponseDb", "", "freqHz", "includePreamp", "evalBankResponseDb", "extraDb", "([Lcom/zcplay/ext/cardsp/MultiChannelBiquad;Lcom/zcplay/ext/cardsp/MultiChannelBiquad;Lcom/zcplay/ext/cardsp/MultiChannelBiquad;Lcom/zcplay/ext/cardsp/MultiChannelBiquad;DDF)F", "dbToLinear", "db", "linearToDb", "lin", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspResponseModel {
    public static final double AIR_SHELF_FREQ_HZ = 10500.0d;
    public static final double EQ_PEAKING_Q = 1.25d;
    public static final double EQ_SHELF_SLOPE = 0.82d;
    public static final CarDspResponseModel INSTANCE = new CarDspResponseModel();
    public static final double SUB_BASS_FREQ_HZ = 62.0d;
    public static final double VOCAL_CLARITY_FREQ_HZ = 2700.0d;

    private CarDspResponseModel() {
    }

    public final void fpConfigureFilterFreq(MultiChannelBiquad multiChannelBiquad, int i, double d, double d2) {
        Intrinsics.checkNotNullParameter(multiChannelBiquad, "filter");
        double dCoerceIn = RangesKt.coerceIn(d, 16000.0d, 192000.0d);
        double d3 = CarDspBands.INSTANCE.fpFetchHz()[i];
        if (i == 0) {
            multiChannelBiquad.fpAssignLowShelf(dCoerceIn, d3, 0.82d, d2);
        } else if (i == 9) {
            multiChannelBiquad.fpAssignHighShelf(dCoerceIn, d3, 0.82d, d2);
        } else {
            multiChannelBiquad.setPeaking(dCoerceIn, d3, 1.25d, d2);
        }
    }

    public final double fpForeFreqDb(CarDspConfig carDspConfig, int i, boolean z) {
        Intrinsics.checkNotNullParameter(carDspConfig, "cfg");
        double d = carDspConfig.fpFetchFreqGainsDb()[i];
        if (z) {
            if (i < 3 && d > 0.0d) {
                return d * (i == 2 ? 0.8d : 0.55d);
            }
            if (i == 3 && carDspConfig.getProfile() == CarDspPreset.ZEEKR_HARMAN && d == -3.0d) {
                return -1.5d;
            }
        }
        return d;
    }

    public final double fpForeShelfDb(CarDspConfig carDspConfig, double d, boolean z) {
        Intrinsics.checkNotNullParameter(carDspConfig, "cfg");
        double dCoerceIn = (((double) RangesKt.coerceIn(carDspConfig.fpFetchSubBassPercent(), 0, 100)) / 100.0d) * 7.5d;
        return z ? (dCoerceIn * 0.35d) + Math.min(0.8d, d * 0.35d) : dCoerceIn + d;
    }

    public static /* synthetic */ void configureFilterBank$default(CarDspResponseModel carDspResponseModel, MultiChannelBiquad[] multiChannelBiquadArr, MultiChannelBiquad multiChannelBiquad, MultiChannelBiquad multiChannelBiquad2, MultiChannelBiquad multiChannelBiquad3, CarDspConfig carDspConfig, double d, double d2, double d3, boolean z, int i, Object obj) {
        carDspResponseModel.fpConfigureScreenBank(multiChannelBiquadArr, multiChannelBiquad, multiChannelBiquad2, multiChannelBiquad3, carDspConfig, d, (i & 64) != 0 ? 0.0d : d2, (i & 128) != 0 ? 0.0d : d3, (i & 256) != 0 ? false : z);
    }

    public final void fpConfigureScreenBank(MultiChannelBiquad[] multiChannelBiquadArr, MultiChannelBiquad multiChannelBiquad, MultiChannelBiquad multiChannelBiquad2, MultiChannelBiquad multiChannelBiquad3, CarDspConfig carDspConfig, double d, double d2, double d3, boolean z) {
        Intrinsics.checkNotNullParameter(multiChannelBiquadArr, "eqFilters");
        Intrinsics.checkNotNullParameter(multiChannelBiquad, "subBassShelf");
        Intrinsics.checkNotNullParameter(multiChannelBiquad2, "vocalClarityPeak");
        Intrinsics.checkNotNullParameter(multiChannelBiquad3, "airShelf");
        Intrinsics.checkNotNullParameter(carDspConfig, "config");
        double dCoerceIn = RangesKt.coerceIn(d, 16000.0d, 192000.0d);
        for (int i = 0; i < 10; i++) {
            fpConfigureFilterFreq(multiChannelBiquadArr[i], i, dCoerceIn, fpForeFreqDb(carDspConfig, i, z));
        }
        multiChannelBiquad.fpAssignLowShelf(dCoerceIn, 62.0d, 0.78d, fpForeShelfDb(carDspConfig, d2, z));
        multiChannelBiquad2.setPeaking(dCoerceIn, 2700.0d, 1.05d, ((((double) RangesKt.coerceIn(carDspConfig.fpFetchVocalClarityPercent(), 0, 100)) / 100.0d) * 5.5d) + d3);
        multiChannelBiquad3.fpAssignHighShelf(dCoerceIn, 10500.0d, 0.72d, (((double) RangesKt.coerceIn(carDspConfig.fpFetchVocalClarityPercent(), 0, 100)) / 100.0d) * 3.8d);
    }

    public static /* synthetic */ float evalTotalResponseDb$default(CarDspResponseModel carDspResponseModel, CarDspConfig carDspConfig, double d, double d2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            d2 = 48000.0d;
        }
        double d3 = d2;
        if ((i & 8) != 0) {
            z = false;
        }
        return carDspResponseModel.fpEvalTotalRespDb(carDspConfig, d, d3, z);
    }

    public final float fpEvalTotalRespDb(CarDspConfig carDspConfig, double d, double d2, boolean z) {
        Intrinsics.checkNotNullParameter(carDspConfig, "config");
        MultiChannelBiquad[] multiChannelBiquadArr = new MultiChannelBiquad[10];
        for (int i = 0; i < 10; i++) {
            multiChannelBiquadArr[i] = new MultiChannelBiquad(1);
        }
        MultiChannelBiquad multiChannelBiquad = new MultiChannelBiquad(1);
        MultiChannelBiquad multiChannelBiquad2 = new MultiChannelBiquad(1);
        MultiChannelBiquad multiChannelBiquad3 = new MultiChannelBiquad(1);
        configureFilterBank$default(this, multiChannelBiquadArr, multiChannelBiquad, multiChannelBiquad2, multiChannelBiquad3, carDspConfig, d2, 0.0d, 0.0d, false, 448, null);
        return fpEvalBankRespDb(multiChannelBiquadArr, multiChannelBiquad, multiChannelBiquad2, multiChannelBiquad3, d, d2, z ? carDspConfig.fpFetchPreampDb() : 0.0f);
    }

    public final float fpEvalBankRespDb(MultiChannelBiquad[] multiChannelBiquadArr, MultiChannelBiquad multiChannelBiquad, MultiChannelBiquad multiChannelBiquad2, MultiChannelBiquad multiChannelBiquad3, double d, double d2, float f) {
        Intrinsics.checkNotNullParameter(multiChannelBiquadArr, "eqFilters");
        Intrinsics.checkNotNullParameter(multiChannelBiquad, "subBassShelf");
        Intrinsics.checkNotNullParameter(multiChannelBiquad2, "vocalClarityPeak");
        Intrinsics.checkNotNullParameter(multiChannelBiquad3, "airShelf");
        double dFpOpMagnitudeSquared = 1.0d;
        for (MultiChannelBiquad multiChannelBiquad4 : multiChannelBiquadArr) {
            dFpOpMagnitudeSquared *= multiChannelBiquad4.fpOpMagnitudeSquared(d, d2);
        }
        return (float) ((Math.log10(RangesKt.coerceAtLeast(dFpOpMagnitudeSquared * multiChannelBiquad.fpOpMagnitudeSquared(d, d2) * multiChannelBiquad2.fpOpMagnitudeSquared(d, d2) * multiChannelBiquad3.fpOpMagnitudeSquared(d, d2), 1.0E-12d)) * 10.0d) + ((double) f));
    }

    public final double fpOpDbToLinear(double d) {
        return Math.pow(10.0d, d / 20.0d);
    }

    public final float fpOpLinearToDb(double d) {
        if (d <= 1.0E-6d) {
            return -60.0f;
        }
        return RangesKt.coerceIn((float) ((Math.log(d) * 20.0d) / Math.log(10.0d)), -60.0f, 6.0f);
    }
}
