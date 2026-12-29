package com.zcplay.ext.cardsp;

import android.content.SharedPreferences;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarDspPrefs.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\tJ\u0006\u0010\u0016\u001a\u00020\u0017J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J6\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspPrefs;", "", "sp", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "customBase", "Lcom/zcplay/ext/cardsp/CarDspPreset;", "loadConfig", "Lcom/zcplay/ext/cardsp/CarDspConfig;", "saveConfig", "cfg", "applyPreset", "preset", "saveCustomProfile", "saveCustomCurve", "updateBandGain", "bandIndex", "", "gainDb", "", "resetToFlat", "hasSavedCustomProfile", "", "loadFloatingPosition", "Lcom/zcplay/ext/cardsp/RememberedDspButtonPosition;", "saveFloatingPosition", "", "leftPx", "topPx", "viewWidthPx", "viewHeightPx", "buttonWidthPx", "buttonHeightPx", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspPrefs {
    private static final int CURRENT_TUNING_VERSION = 10;
    private static final String KEY_BALANCE = "dsp_balance";
    private static final String KEY_BAND_PREFIX = "dsp_band_";
    private static final String KEY_CUSTOM_BAND_PREFIX = "dsp_custom_band_";
    private static final String KEY_CUSTOM_BASE = "dsp_custom_base_preset";
    private static final String KEY_CUSTOM_DYNAMIC_POLISH = "dsp_custom_dynamic_polish";
    private static final String KEY_CUSTOM_EXCITER = "dsp_custom_exciter";
    private static final String KEY_CUSTOM_HALL_AMBIENCE = "dsp_custom_hall_ambience";
    private static final String KEY_CUSTOM_PREAMP_DB = "dsp_custom_preamp_db";
    private static final String KEY_CUSTOM_STAGE_3D = "dsp_custom_stage_3d";
    private static final String KEY_CUSTOM_STAGE_WIDTH = "dsp_custom_stage_width";
    private static final String KEY_CUSTOM_SUB_BASS = "dsp_custom_sub_bass";
    private static final String KEY_CUSTOM_TUBE_WARMTH = "dsp_custom_tube_warmth";
    private static final String KEY_CUSTOM_VOCAL_CLARITY = "dsp_custom_vocal_clarity";
    private static final String KEY_DRIVER_DELAY_MS = "dsp_driver_delay_ms";
    private static final String KEY_DYNAMIC_POLISH = "dsp_dynamic_polish";
    private static final String KEY_ENABLED = "dsp_enabled";
    private static final String KEY_EXCITER = "dsp_exciter";
    private static final String KEY_FADER = "dsp_fader";
    private static final String KEY_FLOATING_BUTTON = "dsp_floating_button";
    private static final String KEY_FLOAT_POS_BOTTOM_DIST = "dsp_float_pos_bottom_dist";
    private static final String KEY_FLOAT_POS_LEFT = "dsp_float_pos_left";
    private static final String KEY_FLOAT_POS_NORM_X = "dsp_float_pos_norm_x";
    private static final String KEY_FLOAT_POS_NORM_Y = "dsp_float_pos_norm_y";
    private static final String KEY_FLOAT_POS_RIGHT_DIST = "dsp_float_pos_right_dist";
    private static final String KEY_FLOAT_POS_SET = "dsp_float_pos_set";
    private static final String KEY_FLOAT_POS_TOP = "dsp_float_pos_top";
    private static final String KEY_FLOAT_POS_VIEW_H = "dsp_float_pos_view_h";
    private static final String KEY_FLOAT_POS_VIEW_W = "dsp_float_pos_view_w";
    private static final String KEY_HALL_AMBIENCE = "dsp_hall_ambience";
    private static final String KEY_HAS_CUSTOM_PROFILE = "dsp_has_custom_profile";
    private static final String KEY_LFE_STACK_GUARD = "dsp_lfe_stack_guard";
    private static final String KEY_PREAMP_DB = "dsp_preamp_db";
    private static final String KEY_PRESET = "dsp_preset";
    private static final String KEY_SEAT_MODE = "dsp_seat_mode";
    private static final String KEY_SOFT_LIMITER = "dsp_soft_limiter";
    private static final String KEY_STAGE_3D = "dsp_stage_3d";
    private static final String KEY_STAGE_WIDTH = "dsp_stage_width";
    private static final String KEY_SUB_BASS = "dsp_sub_bass";
    private static final String KEY_SVC_MODE = "dsp_svc_mode";
    private static final String KEY_TUBE_WARMTH = "dsp_tube_warmth";
    private static final String KEY_TUNING_VERSION = "dsp_tuning_ver";
    private static final String KEY_VOCAL_CLARITY = "dsp_vocal_clarity";
    private final SharedPreferences sp;

    public CarDspPrefs(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sp");
        this.sp = sharedPreferences;
    }

    private final CarDspPreset fpOpCustomBase() {
        Object obj = null;
        String string = this.sp.getString(KEY_CUSTOM_BASE, null);
        for (Object obj2 : CarDspPreset.getEntries()) {
            if (Intrinsics.areEqual(((CarDspPreset) obj2).getKey(), string)) {
                obj = obj2;
                break;
            }
        }
        CarDspPreset carDspPreset = (CarDspPreset) obj;
        return carDspPreset == null ? CarDspPreset.CUSTOM : carDspPreset;
    }

    public final CarDspConfig fpPullSpec() {
        boolean z = this.sp.getBoolean(KEY_ENABLED, true);
        CarDspPreset carDspPresetFromKey = CarDspPreset.INSTANCE.fromKey(this.sp.getString(KEY_PRESET, CarDspPreset.ZEEKR_HARMAN.getKey()));
        int i = this.sp.getInt(KEY_TUNING_VERSION, 1);
        boolean z2 = i < 10 && carDspPresetFromKey != CarDspPreset.CUSTOM;
        float[] fArr = new float[10];
        for (int i2 = 0; i2 < 10; i2++) {
            float fFpBoundGainDb = carDspPresetFromKey.getGainsDb()[i2];
            if (!z2) {
                fFpBoundGainDb = CarDspBands.INSTANCE.fpBoundGainDb(this.sp.getFloat(KEY_BAND_PREFIX + i2, fFpBoundGainDb));
            }
            fArr[i2] = fFpBoundGainDb;
        }
        CarDspConfig carDspConfig = new CarDspConfig(z, carDspPresetFromKey, fArr, z2 ? carDspPresetFromKey.getPreampDb() : RangesKt.coerceIn(this.sp.getFloat(KEY_PREAMP_DB, carDspPresetFromKey.getPreampDb()), -6.0f, 6.0f), z2 ? carDspPresetFromKey.getSubBassPercent() : RangesKt.coerceIn(this.sp.getInt(KEY_SUB_BASS, carDspPresetFromKey.getSubBassPercent()), 0, 100), z2 ? carDspPresetFromKey.getVocalClarityPercent() : RangesKt.coerceIn(this.sp.getInt(KEY_VOCAL_CLARITY, carDspPresetFromKey.getVocalClarityPercent()), 0, 100), z2 ? carDspPresetFromKey.getStageWidthPercent() : RangesKt.coerceIn(this.sp.getInt(KEY_STAGE_WIDTH, carDspPresetFromKey.getStageWidthPercent()), 60, 140), z2 ? carDspPresetFromKey.getHallAmbiencePercent() : RangesKt.coerceIn(this.sp.getInt(KEY_HALL_AMBIENCE, carDspPresetFromKey.getHallAmbiencePercent()), 0, 100), z2 ? carDspPresetFromKey.getExciterPercent() : RangesKt.coerceIn(this.sp.getInt(KEY_EXCITER, carDspPresetFromKey.getExciterPercent()), 0, 100), z2 ? carDspPresetFromKey.getDynamicPolishPercent() : RangesKt.coerceIn(this.sp.getInt(KEY_DYNAMIC_POLISH, carDspPresetFromKey.getDynamicPolishPercent()), 0, 100), z2 ? carDspPresetFromKey.getStage3dPercent() : RangesKt.coerceIn(this.sp.getInt(KEY_STAGE_3D, carDspPresetFromKey.getStage3dPercent()), 0, 100), z2 ? carDspPresetFromKey.getTubeWarmthPercent() : RangesKt.coerceIn(this.sp.getInt(KEY_TUBE_WARMTH, carDspPresetFromKey.getTubeWarmthPercent()), 0, 100), ListeningSeatMode.INSTANCE.fromKey(this.sp.getString(KEY_SEAT_MODE, ListeningSeatMode.DRIVER_SWEET_SPOT.getKey())), RangesKt.coerceIn(this.sp.getFloat(KEY_DRIVER_DELAY_MS, 1.45f), 0.0f, 3.5f), RangesKt.coerceIn(this.sp.getInt(KEY_BALANCE, 0), -10, 10), RangesKt.coerceIn(this.sp.getInt(KEY_FADER, 0), -10, 10), SvcMode.INSTANCE.fromKey(this.sp.getString(KEY_SVC_MODE, SvcMode.MEDIUM.getKey())), this.sp.getBoolean(KEY_SOFT_LIMITER, true), this.sp.getBoolean(KEY_LFE_STACK_GUARD, false), this.sp.getBoolean(KEY_FLOATING_BUTTON, false), 0, carDspPresetFromKey == CarDspPreset.CUSTOM ? fpOpCustomBase() : carDspPresetFromKey, 1048576, null);
        if (i < 10) {
            if (carDspPresetFromKey == CarDspPreset.CUSTOM && !this.sp.getBoolean(KEY_HAS_CUSTOM_PROFILE, false)) {
                fpStoreCustomProfile(carDspConfig);
                return carDspConfig;
            }
            fpStoreSpec(carDspConfig);
        }
        return carDspConfig;
    }

    public final CarDspConfig fpStoreSpec(CarDspConfig carDspConfig) {
        Intrinsics.checkNotNullParameter(carDspConfig, "cfg");
        CarDspPreset profile = carDspConfig.getProfile();
        float[] fArrFpFetchFreqGainsDb = carDspConfig.fpFetchFreqGainsDb();
        float[] fArrCopyOf = Arrays.copyOf(fArrFpFetchFreqGainsDb, fArrFpFetchFreqGainsDb.length);
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        CarDspConfig carDspConfigCopy$default = CarDspConfig.copy$default(carDspConfig, false, null, fArrCopyOf, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, CarDspConfig.INSTANCE.fpUpcomingRevision(), profile, 1048571, null);
        SharedPreferences.Editor editorEdit = this.sp.edit();
        editorEdit.putInt(KEY_TUNING_VERSION, 10);
        editorEdit.putBoolean(KEY_ENABLED, carDspConfigCopy$default.getEnabled());
        editorEdit.putString(KEY_PRESET, carDspConfigCopy$default.getPreset().getKey());
        if (carDspConfigCopy$default.getPreset() == CarDspPreset.CUSTOM) {
            editorEdit.putString(KEY_CUSTOM_BASE, carDspConfigCopy$default.getProfile().getKey());
        }
        for (int i = 0; i < 10; i++) {
            editorEdit.putFloat(KEY_BAND_PREFIX + i, CarDspBands.INSTANCE.fpBoundGainDb(carDspConfigCopy$default.fpFetchFreqGainsDb()[i]));
        }
        editorEdit.putFloat(KEY_PREAMP_DB, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchPreampDb(), -6.0f, 6.0f));
        editorEdit.putInt(KEY_SUB_BASS, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchSubBassPercent(), 0, 100));
        editorEdit.putInt(KEY_VOCAL_CLARITY, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchVocalClarityPercent(), 0, 100));
        editorEdit.putInt(KEY_STAGE_WIDTH, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchStageSpanPercent(), 60, 140));
        editorEdit.putInt(KEY_HALL_AMBIENCE, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchHallAmbiencePercent(), 0, 100));
        editorEdit.putInt(KEY_EXCITER, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchExciterPercent(), 0, 100));
        editorEdit.putInt(KEY_DYNAMIC_POLISH, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchDynamicPolishPercent(), 0, 100));
        editorEdit.putInt(KEY_STAGE_3D, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchStage3DPercent(), 0, 100));
        editorEdit.putInt(KEY_TUBE_WARMTH, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchTubeWarmthPercent(), 0, 100));
        editorEdit.putString(KEY_SEAT_MODE, carDspConfigCopy$default.fpFetchSeatProfile().getKey());
        editorEdit.putFloat(KEY_DRIVER_DELAY_MS, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchDriverWaitMs(), 0.0f, 3.5f));
        editorEdit.putInt(KEY_BALANCE, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchBalance(), -10, 10));
        editorEdit.putInt(KEY_FADER, RangesKt.coerceIn(carDspConfigCopy$default.fpFetchFader(), -10, 10));
        editorEdit.putString(KEY_SVC_MODE, carDspConfigCopy$default.fpFetchSvcProfile().getKey());
        editorEdit.putBoolean(KEY_SOFT_LIMITER, carDspConfigCopy$default.fpFetchSoftLimiterEnabled());
        editorEdit.putBoolean(KEY_LFE_STACK_GUARD, carDspConfigCopy$default.fpFetchLfeStackGuardEnabled());
        editorEdit.putBoolean(KEY_FLOATING_BUTTON, carDspConfigCopy$default.fpFetchFloatCtrlEnabled());
        editorEdit.apply();
        CarDspLiveState.INSTANCE.publishConfig(carDspConfigCopy$default);
        return carDspConfigCopy$default;
    }

    public final CarDspConfig fpCommitTune(CarDspPreset carDspPreset) {
        CarDspConfig carDspConfigCopy$default;
        Intrinsics.checkNotNullParameter(carDspPreset, "preset");
        CarDspConfig carDspConfigFpPullSpec = fpPullSpec();
        if (carDspPreset == CarDspPreset.CUSTOM) {
            boolean z = this.sp.getBoolean(KEY_HAS_CUSTOM_PROFILE, false) || this.sp.contains("dsp_custom_band_0");
            float[] fArr = new float[10];
            for (int i = 0; i < 10; i++) {
                float f = z ? 0.0f : carDspConfigFpPullSpec.fpFetchFreqGainsDb()[i];
                fArr[i] = CarDspBands.INSTANCE.fpBoundGainDb(this.sp.getFloat(KEY_CUSTOM_BAND_PREFIX + i, f));
            }
            if (z) {
                carDspConfigCopy$default = CarDspConfig.copy$default(carDspConfigFpPullSpec, false, CarDspPreset.CUSTOM, fArr, RangesKt.coerceIn(this.sp.getFloat(KEY_CUSTOM_PREAMP_DB, carDspConfigFpPullSpec.fpFetchPreampDb()), -6.0f, 6.0f), RangesKt.coerceIn(this.sp.getInt(KEY_CUSTOM_SUB_BASS, carDspConfigFpPullSpec.fpFetchSubBassPercent()), 0, 100), RangesKt.coerceIn(this.sp.getInt(KEY_CUSTOM_VOCAL_CLARITY, carDspConfigFpPullSpec.fpFetchVocalClarityPercent()), 0, 100), RangesKt.coerceIn(this.sp.getInt(KEY_CUSTOM_STAGE_WIDTH, carDspConfigFpPullSpec.fpFetchStageSpanPercent()), 60, 140), RangesKt.coerceIn(this.sp.getInt(KEY_CUSTOM_HALL_AMBIENCE, carDspConfigFpPullSpec.fpFetchHallAmbiencePercent()), 0, 100), RangesKt.coerceIn(this.sp.getInt(KEY_CUSTOM_EXCITER, CarDspPreset.CUSTOM.getExciterPercent()), 0, 100), RangesKt.coerceIn(this.sp.getInt(KEY_CUSTOM_DYNAMIC_POLISH, CarDspPreset.CUSTOM.getDynamicPolishPercent()), 0, 100), RangesKt.coerceIn(this.sp.getInt(KEY_CUSTOM_STAGE_3D, CarDspPreset.CUSTOM.getStage3dPercent()), 0, 100), RangesKt.coerceIn(this.sp.getInt(KEY_CUSTOM_TUBE_WARMTH, CarDspPreset.CUSTOM.getTubeWarmthPercent()), 0, 100), null, 0.0f, 0, 0, null, false, false, false, 0, fpOpCustomBase(), 2093057, null);
            } else {
                return fpStoreCustomProfile(CarDspConfig.copy$default(carDspConfigFpPullSpec, false, CarDspPreset.CUSTOM, fArr, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, 0, null, 4194297, null));
            }
        } else {
            float[] gainsDb = carDspPreset.getGainsDb();
            float[] fArrCopyOf = Arrays.copyOf(gainsDb, gainsDb.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            carDspConfigCopy$default = CarDspConfig.copy$default(carDspConfigFpPullSpec, false, carDspPreset, fArrCopyOf, carDspPreset.getPreampDb(), carDspPreset.getSubBassPercent(), carDspPreset.getVocalClarityPercent(), carDspPreset.getStageWidthPercent(), carDspPreset.getHallAmbiencePercent(), carDspPreset.getExciterPercent(), carDspPreset.getDynamicPolishPercent(), carDspPreset.getStage3dPercent(), carDspPreset.getTubeWarmthPercent(), null, 0.0f, 0, 0, null, false, false, false, 0, null, 4190209, null);
        }
        return fpStoreSpec(carDspConfigCopy$default);
    }

    public final CarDspConfig fpStoreCustomProfile(CarDspConfig carDspConfig) {
        Intrinsics.checkNotNullParameter(carDspConfig, "cfg");
        float[] fArr = new float[10];
        for (int i = 0; i < 10; i++) {
            fArr[i] = CarDspBands.INSTANCE.fpBoundGainDb(carDspConfig.fpFetchFreqGainsDb()[i]);
        }
        float fCoerceIn = RangesKt.coerceIn(carDspConfig.fpFetchPreampDb(), -6.0f, 6.0f);
        int iCoerceIn = RangesKt.coerceIn(carDspConfig.fpFetchSubBassPercent(), 0, 100);
        int iCoerceIn2 = RangesKt.coerceIn(carDspConfig.fpFetchVocalClarityPercent(), 0, 100);
        int iCoerceIn3 = RangesKt.coerceIn(carDspConfig.fpFetchStageSpanPercent(), 60, 140);
        int iCoerceIn4 = RangesKt.coerceIn(carDspConfig.fpFetchHallAmbiencePercent(), 0, 100);
        int iCoerceIn5 = RangesKt.coerceIn(carDspConfig.fpFetchExciterPercent(), 0, 100);
        int iCoerceIn6 = RangesKt.coerceIn(carDspConfig.fpFetchDynamicPolishPercent(), 0, 100);
        int iCoerceIn7 = RangesKt.coerceIn(carDspConfig.fpFetchStage3DPercent(), 0, 100);
        int iCoerceIn8 = RangesKt.coerceIn(carDspConfig.fpFetchTubeWarmthPercent(), 0, 100);
        SharedPreferences.Editor editorEdit = this.sp.edit();
        editorEdit.putBoolean(KEY_HAS_CUSTOM_PROFILE, true);
        int i2 = 0;
        for (int i3 = 10; i2 < i3; i3 = 10) {
            editorEdit.putFloat(KEY_CUSTOM_BAND_PREFIX + i2, fArr[i2]);
            i2++;
        }
        editorEdit.putFloat(KEY_CUSTOM_PREAMP_DB, fCoerceIn);
        editorEdit.putInt(KEY_CUSTOM_SUB_BASS, iCoerceIn);
        editorEdit.putInt(KEY_CUSTOM_VOCAL_CLARITY, iCoerceIn2);
        editorEdit.putInt(KEY_CUSTOM_STAGE_WIDTH, iCoerceIn3);
        editorEdit.putInt(KEY_CUSTOM_HALL_AMBIENCE, iCoerceIn4);
        editorEdit.putInt(KEY_CUSTOM_EXCITER, iCoerceIn5);
        editorEdit.putInt(KEY_CUSTOM_DYNAMIC_POLISH, iCoerceIn6);
        editorEdit.putInt(KEY_CUSTOM_STAGE_3D, iCoerceIn7);
        editorEdit.putInt(KEY_CUSTOM_TUBE_WARMTH, iCoerceIn8);
        editorEdit.apply();
        return fpStoreSpec(CarDspConfig.copy$default(carDspConfig, false, CarDspPreset.CUSTOM, fArr, fCoerceIn, iCoerceIn, iCoerceIn2, iCoerceIn3, iCoerceIn4, iCoerceIn5, iCoerceIn6, iCoerceIn7, iCoerceIn8, null, 0.0f, 0, 0, null, false, false, false, 0, carDspConfig.getProfile(), 2093057, null));
    }

    public final CarDspConfig fpStoreCustomCurve(CarDspConfig carDspConfig) {
        Intrinsics.checkNotNullParameter(carDspConfig, "cfg");
        return fpStoreCustomProfile(carDspConfig);
    }

    public final CarDspConfig fpPatchFreqGain(int i, float f) {
        CarDspConfig carDspConfigFpPullSpec = fpPullSpec();
        if (i >= 0 && i < 10) {
            float[] fArrFpFetchFreqGainsDb = carDspConfigFpPullSpec.fpFetchFreqGainsDb();
            float[] fArrCopyOf = Arrays.copyOf(fArrFpFetchFreqGainsDb, fArrFpFetchFreqGainsDb.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
            fArrCopyOf[i] = CarDspBands.INSTANCE.fpBoundGainDb(f);
            return fpStoreCustomCurve(CarDspConfig.copy$default(carDspConfigFpPullSpec, false, null, fArrCopyOf, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, 0, null, 4194299, null));
        }
        return carDspConfigFpPullSpec;
    }

    public final CarDspConfig fpRewindToFlat() {
        CarDspConfig carDspConfigFpPullSpec = fpPullSpec();
        CarDspPreset carDspPreset = CarDspPreset.FLAT;
        float[] gainsDb = CarDspPreset.FLAT.getGainsDb();
        float[] fArrCopyOf = Arrays.copyOf(gainsDb, gainsDb.length);
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        return fpStoreSpec(CarDspConfig.copy$default(carDspConfigFpPullSpec, false, carDspPreset, fArrCopyOf, 0.0f, 0, 0, 100, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, 0, null, 4141057, null));
    }

    public final boolean fpHoldsSavedCustomProfile() {
        return this.sp.getBoolean(KEY_HAS_CUSTOM_PROFILE, false) || this.sp.contains("dsp_custom_band_0");
    }

    public final RememberedDspButtonPosition fpPullFloatPos() {
        if (this.sp.getBoolean(KEY_FLOAT_POS_SET, false)) {
            return new RememberedDspButtonPosition(this.sp.getInt(KEY_FLOAT_POS_LEFT, 0), this.sp.getInt(KEY_FLOAT_POS_TOP, 0), this.sp.getInt(KEY_FLOAT_POS_VIEW_W, 0), this.sp.getInt(KEY_FLOAT_POS_VIEW_H, 0), this.sp.getInt(KEY_FLOAT_POS_RIGHT_DIST, 0), this.sp.getInt(KEY_FLOAT_POS_BOTTOM_DIST, 0), this.sp.getFloat(KEY_FLOAT_POS_NORM_X, 0.0f), this.sp.getFloat(KEY_FLOAT_POS_NORM_Y, 0.0f));
        }
        return null;
    }

    public final void fpStoreFloatPos(int i, int i2, int i3, int i4, int i5, int i6) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 0);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(i3 - i5, 0);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(i4 - i6, 0);
        int iCoerceAtLeast5 = i3 > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast3 - iCoerceAtLeast, 0) : 0;
        this.sp.edit().putBoolean(KEY_FLOAT_POS_SET, true).putInt(KEY_FLOAT_POS_LEFT, iCoerceAtLeast).putInt(KEY_FLOAT_POS_TOP, iCoerceAtLeast2).putInt(KEY_FLOAT_POS_VIEW_W, RangesKt.coerceAtLeast(i3, 0)).putInt(KEY_FLOAT_POS_VIEW_H, RangesKt.coerceAtLeast(i4, 0)).putInt(KEY_FLOAT_POS_RIGHT_DIST, iCoerceAtLeast5).putInt(KEY_FLOAT_POS_BOTTOM_DIST, i4 > 0 ? RangesKt.coerceAtLeast(iCoerceAtLeast4 - iCoerceAtLeast2, 0) : 0).putFloat(KEY_FLOAT_POS_NORM_X, iCoerceAtLeast3 > 0 ? RangesKt.coerceIn(iCoerceAtLeast / iCoerceAtLeast3, 0.0f, 1.0f) : 0.0f).putFloat(KEY_FLOAT_POS_NORM_Y, iCoerceAtLeast4 > 0 ? RangesKt.coerceIn(iCoerceAtLeast2 / iCoerceAtLeast4, 0.0f, 1.0f) : 0.0f).apply();
    }
}
