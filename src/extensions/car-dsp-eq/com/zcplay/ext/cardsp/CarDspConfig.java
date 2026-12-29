package com.zcplay.ext.cardsp;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarDspModels.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \\2\u00020\u0001:\u0001\\Bã\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\t\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010@\u001a\u00020\u00032\b\u0010A\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010B\u001a\u00020\u000bH\u0016J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0007HÆ\u0003J\t\u0010F\u001a\u00020\tHÆ\u0003J\t\u0010G\u001a\u00020\u000bHÆ\u0003J\t\u0010H\u001a\u00020\u000bHÆ\u0003J\t\u0010I\u001a\u00020\u000bHÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\t\u0010K\u001a\u00020\u000bHÆ\u0003J\t\u0010L\u001a\u00020\u000bHÆ\u0003J\t\u0010M\u001a\u00020\u000bHÆ\u0003J\t\u0010N\u001a\u00020\u000bHÆ\u0003J\t\u0010O\u001a\u00020\u0014HÆ\u0003J\t\u0010P\u001a\u00020\tHÆ\u0003J\t\u0010Q\u001a\u00020\u000bHÆ\u0003J\t\u0010R\u001a\u00020\u000bHÆ\u0003J\t\u0010S\u001a\u00020\u0019HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u000bHÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003Jå\u0001\u0010Y\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u0005HÆ\u0001J\t\u0010Z\u001a\u00020[HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010*R\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b/\u0010*R\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010*R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0015\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0011\u0010\u0016\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010*R\u0011\u0010\u0017\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010*R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u001a\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R\u0011\u0010\u001b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0011\u0010\u001d\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b<\u0010*R\u0011\u0010\u001e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0011\u0010>\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b?\u0010$¨\u0006]"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspConfig;", "", "enabled", "", "preset", "Lcom/zcplay/ext/cardsp/CarDspPreset;", "bandGainsDb", "", "preampDb", "", "subBassPercent", "", "vocalClarityPercent", "stageWidthPercent", "hallAmbiencePercent", "exciterPercent", "dynamicPolishPercent", "stage3dPercent", "tubeWarmthPercent", "seatMode", "Lcom/zcplay/ext/cardsp/ListeningSeatMode;", "driverDelayMs", "balance", "fader", "svcMode", "Lcom/zcplay/ext/cardsp/SvcMode;", "softLimiterEnabled", "lfeStackGuardEnabled", "floatingButtonEnabled", "revision", "basePreset", "<init>", "(ZLcom/zcplay/ext/cardsp/CarDspPreset;[FFIIIIIIIILcom/zcplay/ext/cardsp/ListeningSeatMode;FIILcom/zcplay/ext/cardsp/SvcMode;ZZZILcom/zcplay/ext/cardsp/CarDspPreset;)V", "getEnabled", "()Z", "getPreset", "()Lcom/zcplay/ext/cardsp/CarDspPreset;", "getBandGainsDb", "()[F", "getPreampDb", "()F", "getSubBassPercent", "()I", "getVocalClarityPercent", "getStageWidthPercent", "getHallAmbiencePercent", "getExciterPercent", "getDynamicPolishPercent", "getStage3dPercent", "getTubeWarmthPercent", "getSeatMode", "()Lcom/zcplay/ext/cardsp/ListeningSeatMode;", "getDriverDelayMs", "getBalance", "getFader", "getSvcMode", "()Lcom/zcplay/ext/cardsp/SvcMode;", "getSoftLimiterEnabled", "getLfeStackGuardEnabled", "getFloatingButtonEnabled", "getRevision", "getBasePreset", "profile", "getProfile", "equals", "other", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "toString", "", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarDspConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicInteger revCounter = new AtomicInteger(1);
    private final int balance;
    private final float[] bandGainsDb;
    private final CarDspPreset basePreset;
    private final float driverDelayMs;
    private final int dynamicPolishPercent;
    private final boolean enabled;
    private final int exciterPercent;
    private final int fader;
    private final boolean floatingButtonEnabled;
    private final int hallAmbiencePercent;
    private final boolean lfeStackGuardEnabled;
    private final float preampDb;
    private final CarDspPreset preset;
    private final int revision;
    private final ListeningSeatMode seatMode;
    private final boolean softLimiterEnabled;
    private final int stage3dPercent;
    private final int stageWidthPercent;
    private final int subBassPercent;
    private final SvcMode svcMode;
    private final int tubeWarmthPercent;
    private final int vocalClarityPercent;

    public CarDspConfig() {
        this(false, null, null, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, null, 0.0f, 0, 0, null, false, false, false, 0, null, 4194303, null);
    }

    public static /* synthetic */ CarDspConfig copy$default(CarDspConfig carDspConfig, boolean z, CarDspPreset carDspPreset, float[] fArr, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, ListeningSeatMode listeningSeatMode, float f2, int i9, int i10, SvcMode svcMode, boolean z2, boolean z3, boolean z4, int i11, CarDspPreset carDspPreset2, int i12, Object obj) {
        CarDspPreset carDspPreset3;
        int i13;
        boolean z5 = (i12 & 1) != 0 ? carDspConfig.enabled : z;
        CarDspPreset carDspPreset4 = (i12 & 2) != 0 ? carDspConfig.preset : carDspPreset;
        float[] fArr2 = (i12 & 4) != 0 ? carDspConfig.bandGainsDb : fArr;
        float f3 = (i12 & 8) != 0 ? carDspConfig.preampDb : f;
        int i14 = (i12 & 16) != 0 ? carDspConfig.subBassPercent : i;
        int i15 = (i12 & 32) != 0 ? carDspConfig.vocalClarityPercent : i2;
        int i16 = (i12 & 64) != 0 ? carDspConfig.stageWidthPercent : i3;
        int i17 = (i12 & 128) != 0 ? carDspConfig.hallAmbiencePercent : i4;
        int i18 = (i12 & 256) != 0 ? carDspConfig.exciterPercent : i5;
        int i19 = (i12 & 512) != 0 ? carDspConfig.dynamicPolishPercent : i6;
        int i20 = (i12 & 1024) != 0 ? carDspConfig.stage3dPercent : i7;
        int i21 = (i12 & 2048) != 0 ? carDspConfig.tubeWarmthPercent : i8;
        ListeningSeatMode listeningSeatMode2 = (i12 & 4096) != 0 ? carDspConfig.seatMode : listeningSeatMode;
        float f4 = (i12 & 8192) != 0 ? carDspConfig.driverDelayMs : f2;
        boolean z6 = z5;
        int i22 = (i12 & 16384) != 0 ? carDspConfig.balance : i9;
        int i23 = (i12 & 32768) != 0 ? carDspConfig.fader : i10;
        SvcMode svcMode2 = (i12 & 65536) != 0 ? carDspConfig.svcMode : svcMode;
        boolean z7 = (i12 & 131072) != 0 ? carDspConfig.softLimiterEnabled : z2;
        boolean z8 = (i12 & 262144) != 0 ? carDspConfig.lfeStackGuardEnabled : z3;
        boolean z9 = (i12 & 524288) != 0 ? carDspConfig.floatingButtonEnabled : z4;
        int i24 = (i12 & 1048576) != 0 ? carDspConfig.revision : i11;
        if ((i12 & 2097152) != 0) {
            i13 = i24;
            carDspPreset3 = carDspConfig.basePreset;
        } else {
            carDspPreset3 = carDspPreset2;
            i13 = i24;
        }
        return carDspConfig.copy(z6, carDspPreset4, fArr2, f3, i14, i15, i16, i17, i18, i19, i20, i21, listeningSeatMode2, f4, i22, i23, svcMode2, z7, z8, z9, i13, carDspPreset3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getDynamicPolishPercent() {
        return this.dynamicPolishPercent;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getStage3dPercent() {
        return this.stage3dPercent;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getTubeWarmthPercent() {
        return this.tubeWarmthPercent;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final ListeningSeatMode getSeatMode() {
        return this.seatMode;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getDriverDelayMs() {
        return this.driverDelayMs;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getFader() {
        return this.fader;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final SvcMode getSvcMode() {
        return this.svcMode;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getSoftLimiterEnabled() {
        return this.softLimiterEnabled;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getLfeStackGuardEnabled() {
        return this.lfeStackGuardEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CarDspPreset getPreset() {
        return this.preset;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getFloatingButtonEnabled() {
        return this.floatingButtonEnabled;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final CarDspPreset getBasePreset() {
        return this.basePreset;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float[] getBandGainsDb() {
        return this.bandGainsDb;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getPreampDb() {
        return this.preampDb;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getSubBassPercent() {
        return this.subBassPercent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getVocalClarityPercent() {
        return this.vocalClarityPercent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getStageWidthPercent() {
        return this.stageWidthPercent;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getHallAmbiencePercent() {
        return this.hallAmbiencePercent;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getExciterPercent() {
        return this.exciterPercent;
    }

    public final CarDspConfig copy(boolean enabled, CarDspPreset preset, float[] bandGainsDb, float preampDb, int subBassPercent, int vocalClarityPercent, int stageWidthPercent, int hallAmbiencePercent, int exciterPercent, int dynamicPolishPercent, int stage3dPercent, int tubeWarmthPercent, ListeningSeatMode seatMode, float driverDelayMs, int balance, int fader, SvcMode svcMode, boolean softLimiterEnabled, boolean lfeStackGuardEnabled, boolean floatingButtonEnabled, int revision, CarDspPreset basePreset) {
        Intrinsics.checkNotNullParameter(preset, "preset");
        Intrinsics.checkNotNullParameter(bandGainsDb, "bandGainsDb");
        Intrinsics.checkNotNullParameter(seatMode, "seatMode");
        Intrinsics.checkNotNullParameter(svcMode, "svcMode");
        Intrinsics.checkNotNullParameter(basePreset, "basePreset");
        return new CarDspConfig(enabled, preset, bandGainsDb, preampDb, subBassPercent, vocalClarityPercent, stageWidthPercent, hallAmbiencePercent, exciterPercent, dynamicPolishPercent, stage3dPercent, tubeWarmthPercent, seatMode, driverDelayMs, balance, fader, svcMode, softLimiterEnabled, lfeStackGuardEnabled, floatingButtonEnabled, revision, basePreset);
    }

    public String toString() {
        return "CarDspConfig(enabled=" + this.enabled + ", preset=" + this.preset + ", bandGainsDb=" + Arrays.toString(this.bandGainsDb) + ", preampDb=" + this.preampDb + ", subBassPercent=" + this.subBassPercent + ", vocalClarityPercent=" + this.vocalClarityPercent + ", stageWidthPercent=" + this.stageWidthPercent + ", hallAmbiencePercent=" + this.hallAmbiencePercent + ", exciterPercent=" + this.exciterPercent + ", dynamicPolishPercent=" + this.dynamicPolishPercent + ", stage3dPercent=" + this.stage3dPercent + ", tubeWarmthPercent=" + this.tubeWarmthPercent + ", seatMode=" + this.seatMode + ", driverDelayMs=" + this.driverDelayMs + ", balance=" + this.balance + ", fader=" + this.fader + ", svcMode=" + this.svcMode + ", softLimiterEnabled=" + this.softLimiterEnabled + ", lfeStackGuardEnabled=" + this.lfeStackGuardEnabled + ", floatingButtonEnabled=" + this.floatingButtonEnabled + ", revision=" + this.revision + ", basePreset=" + this.basePreset + ")";
    }

    public CarDspConfig(boolean z, CarDspPreset carDspPreset, float[] fArr, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, ListeningSeatMode listeningSeatMode, float f2, int i9, int i10, SvcMode svcMode, boolean z2, boolean z3, boolean z4, int i11, CarDspPreset carDspPreset2) {
        Intrinsics.checkNotNullParameter(carDspPreset, "preset");
        Intrinsics.checkNotNullParameter(fArr, "bandGainsDb");
        Intrinsics.checkNotNullParameter(listeningSeatMode, "seatMode");
        Intrinsics.checkNotNullParameter(svcMode, "svcMode");
        Intrinsics.checkNotNullParameter(carDspPreset2, "basePreset");
        this.enabled = z;
        this.preset = carDspPreset;
        this.bandGainsDb = fArr;
        this.preampDb = f;
        this.subBassPercent = i;
        this.vocalClarityPercent = i2;
        this.stageWidthPercent = i3;
        this.hallAmbiencePercent = i4;
        this.exciterPercent = i5;
        this.dynamicPolishPercent = i6;
        this.stage3dPercent = i7;
        this.tubeWarmthPercent = i8;
        this.seatMode = listeningSeatMode;
        this.driverDelayMs = f2;
        this.balance = i9;
        this.fader = i10;
        this.svcMode = svcMode;
        this.softLimiterEnabled = z2;
        this.lfeStackGuardEnabled = z3;
        this.floatingButtonEnabled = z4;
        this.revision = i11;
        this.basePreset = carDspPreset2;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CarDspConfig(boolean z, CarDspPreset carDspPreset, float[] fArr, float f, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, ListeningSeatMode listeningSeatMode, float f2, int i9, int i10, SvcMode svcMode, boolean z2, boolean z3, boolean z4, int i11, CarDspPreset carDspPreset2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        float[] fArrCopyOf;
        CarDspPreset carDspPreset3;
        CarDspPreset carDspPreset4;
        boolean z5 = (i12 & 1) != 0 ? true : z;
        CarDspPreset carDspPreset5 = (i12 & 2) != 0 ? CarDspPreset.ZEEKR_HARMAN : carDspPreset;
        if ((i12 & 4) != 0) {
            float[] gainsDb = CarDspPreset.ZEEKR_HARMAN.getGainsDb();
            fArrCopyOf = Arrays.copyOf(gainsDb, gainsDb.length);
            Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        } else {
            fArrCopyOf = fArr;
        }
        float preampDb = (i12 & 8) != 0 ? CarDspPreset.ZEEKR_HARMAN.getPreampDb() : f;
        int subBassPercent = (i12 & 16) != 0 ? CarDspPreset.ZEEKR_HARMAN.getSubBassPercent() : i;
        int vocalClarityPercent = (i12 & 32) != 0 ? CarDspPreset.ZEEKR_HARMAN.getVocalClarityPercent() : i2;
        int stageWidthPercent = (i12 & 64) != 0 ? CarDspPreset.ZEEKR_HARMAN.getStageWidthPercent() : i3;
        int hallAmbiencePercent = (i12 & 128) != 0 ? CarDspPreset.ZEEKR_HARMAN.getHallAmbiencePercent() : i4;
        int exciterPercent = (i12 & 256) != 0 ? CarDspPreset.ZEEKR_HARMAN.getExciterPercent() : i5;
        int dynamicPolishPercent = (i12 & 512) != 0 ? CarDspPreset.ZEEKR_HARMAN.getDynamicPolishPercent() : i6;
        int stage3dPercent = (i12 & 1024) != 0 ? CarDspPreset.ZEEKR_HARMAN.getStage3dPercent() : i7;
        int tubeWarmthPercent = (i12 & 2048) != 0 ? CarDspPreset.ZEEKR_HARMAN.getTubeWarmthPercent() : i8;
        ListeningSeatMode listeningSeatMode2 = (i12 & 4096) != 0 ? ListeningSeatMode.DRIVER_SWEET_SPOT : listeningSeatMode;
        float f3 = (i12 & 8192) != 0 ? 1.45f : f2;
        int i13 = (i12 & 16384) != 0 ? 0 : i9;
        int i14 = (i12 & 32768) != 0 ? 0 : i10;
        SvcMode svcMode2 = (i12 & 65536) != 0 ? SvcMode.MEDIUM : svcMode;
        boolean z6 = (i12 & 131072) != 0 ? true : z2;
        boolean z7 = (i12 & 262144) != 0 ? false : z3;
        boolean z8 = (i12 & 524288) == 0 ? z4 : false;
        int iFpUpcomingRevision = (i12 & 1048576) != 0 ? INSTANCE.fpUpcomingRevision() : i11;
        if ((i12 & 2097152) != 0) {
            carDspPreset4 = carDspPreset5;
            carDspPreset3 = carDspPreset4;
        } else {
            carDspPreset3 = carDspPreset2;
            carDspPreset4 = carDspPreset5;
        }
        this(z5, carDspPreset4, fArrCopyOf, preampDb, subBassPercent, vocalClarityPercent, stageWidthPercent, hallAmbiencePercent, exciterPercent, dynamicPolishPercent, stage3dPercent, tubeWarmthPercent, listeningSeatMode2, f3, i13, i14, svcMode2, z6, z7, z8, iFpUpcomingRevision, carDspPreset3);
    }

    public final CarDspPreset getPreset() {
        return this.preset;
    }

    public final float[] fpFetchFreqGainsDb() {
        return this.bandGainsDb;
    }

    public final float fpFetchPreampDb() {
        return this.preampDb;
    }

    public final int fpFetchSubBassPercent() {
        return this.subBassPercent;
    }

    public final int fpFetchVocalClarityPercent() {
        return this.vocalClarityPercent;
    }

    public final int fpFetchStageSpanPercent() {
        return this.stageWidthPercent;
    }

    public final int fpFetchHallAmbiencePercent() {
        return this.hallAmbiencePercent;
    }

    public final int fpFetchExciterPercent() {
        return this.exciterPercent;
    }

    public final int fpFetchDynamicPolishPercent() {
        return this.dynamicPolishPercent;
    }

    public final int fpFetchStage3DPercent() {
        return this.stage3dPercent;
    }

    public final int fpFetchTubeWarmthPercent() {
        return this.tubeWarmthPercent;
    }

    public final ListeningSeatMode fpFetchSeatProfile() {
        return this.seatMode;
    }

    public final float fpFetchDriverWaitMs() {
        return this.driverDelayMs;
    }

    public final int fpFetchBalance() {
        return this.balance;
    }

    public final int fpFetchFader() {
        return this.fader;
    }

    public final SvcMode fpFetchSvcProfile() {
        return this.svcMode;
    }

    public final boolean fpFetchSoftLimiterEnabled() {
        return this.softLimiterEnabled;
    }

    public final boolean fpFetchLfeStackGuardEnabled() {
        return this.lfeStackGuardEnabled;
    }

    public final boolean fpFetchFloatCtrlEnabled() {
        return this.floatingButtonEnabled;
    }

    public final int getRevision() {
        return this.revision;
    }

    public final CarDspPreset fpFetchBaseTune() {
        return this.basePreset;
    }

    public final CarDspPreset getProfile() {
        return this.preset == CarDspPreset.CUSTOM ? this.basePreset : this.preset;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDspConfig)) {
            return false;
        }
        CarDspConfig carDspConfig = (CarDspConfig) other;
        return this.enabled == carDspConfig.enabled && this.preset == carDspConfig.preset && getProfile() == carDspConfig.getProfile() && Arrays.equals(this.bandGainsDb, carDspConfig.bandGainsDb) && this.preampDb == carDspConfig.preampDb && this.subBassPercent == carDspConfig.subBassPercent && this.vocalClarityPercent == carDspConfig.vocalClarityPercent && this.stageWidthPercent == carDspConfig.stageWidthPercent && this.hallAmbiencePercent == carDspConfig.hallAmbiencePercent && this.exciterPercent == carDspConfig.exciterPercent && this.dynamicPolishPercent == carDspConfig.dynamicPolishPercent && this.stage3dPercent == carDspConfig.stage3dPercent && this.tubeWarmthPercent == carDspConfig.tubeWarmthPercent && this.seatMode == carDspConfig.seatMode && this.driverDelayMs == carDspConfig.driverDelayMs && this.balance == carDspConfig.balance && this.fader == carDspConfig.fader && this.svcMode == carDspConfig.svcMode && this.softLimiterEnabled == carDspConfig.softLimiterEnabled && this.lfeStackGuardEnabled == carDspConfig.lfeStackGuardEnabled && this.floatingButtonEnabled == carDspConfig.floatingButtonEnabled && this.revision == carDspConfig.revision;
    }

    public int hashCode() {
        return (((((((((((((((((((((Boolean.hashCode(this.enabled) * 31) + this.preset.hashCode()) * 31) + getProfile().hashCode()) * 31) + Arrays.hashCode(this.bandGainsDb)) * 31) + this.hallAmbiencePercent) * 31) + this.exciterPercent) * 31) + this.dynamicPolishPercent) * 31) + this.stage3dPercent) * 31) + this.tubeWarmthPercent) * 31) + Boolean.hashCode(this.lfeStackGuardEnabled)) * 31) + Boolean.hashCode(this.floatingButtonEnabled)) * 31) + this.revision;
    }

    /* JADX INFO: compiled from: CarDspModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspConfig$Companion;", "", "<init>", "()V", "revCounter", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextRevision", "", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int fpUpcomingRevision() {
            return CarDspConfig.revCounter.incrementAndGet();
        }
    }
}
