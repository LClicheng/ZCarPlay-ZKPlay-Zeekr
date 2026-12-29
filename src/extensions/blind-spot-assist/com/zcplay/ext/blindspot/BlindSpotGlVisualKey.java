package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotGlVisualKey;", "", "activeSide", "Lcom/zcplay/ext/blindspot/BlindSpotSide;", "fisheyeDewarpEnabled", "", "effectivePipVisible", "clusterCenterFit169", "calibration", "Lcom/zcplay/ext/blindspot/BlindSpotSideCalibration;", "pipDragHighlight", "hudProjection", "tone", "Lcom/zcplay/ext/blindspot/HudTone;", "<init>", "(Lcom/zcplay/ext/blindspot/BlindSpotSide;ZZZLcom/zcplay/ext/blindspot/BlindSpotSideCalibration;ZZLcom/zcplay/ext/blindspot/HudTone;)V", "getActiveSide", "()Lcom/zcplay/ext/blindspot/BlindSpotSide;", "getFisheyeDewarpEnabled", "()Z", "getEffectivePipVisible", "getClusterCenterFit169", "getCalibration", "()Lcom/zcplay/ext/blindspot/BlindSpotSideCalibration;", "getPipDragHighlight", "getHudProjection", "getTone", "()Lcom/zcplay/ext/blindspot/HudTone;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BlindSpotGlVisualKey {
    private final BlindSpotSide activeSide;
    private final BlindSpotSideCalibration calibration;
    private final boolean clusterCenterFit169;
    private final boolean effectivePipVisible;
    private final boolean fisheyeDewarpEnabled;
    private final boolean hudProjection;
    private final boolean pipDragHighlight;
    private final HudTone tone;

    public static /* synthetic */ BlindSpotGlVisualKey copy$default(BlindSpotGlVisualKey blindSpotGlVisualKey, BlindSpotSide blindSpotSide, boolean z, boolean z2, boolean z3, BlindSpotSideCalibration blindSpotSideCalibration, boolean z4, boolean z5, HudTone hudTone, int i, Object obj) {
        if ((i & 1) != 0) {
            blindSpotSide = blindSpotGlVisualKey.activeSide;
        }
        if ((i & 2) != 0) {
            z = blindSpotGlVisualKey.fisheyeDewarpEnabled;
        }
        if ((i & 4) != 0) {
            z2 = blindSpotGlVisualKey.effectivePipVisible;
        }
        if ((i & 8) != 0) {
            z3 = blindSpotGlVisualKey.clusterCenterFit169;
        }
        if ((i & 16) != 0) {
            blindSpotSideCalibration = blindSpotGlVisualKey.calibration;
        }
        if ((i & 32) != 0) {
            z4 = blindSpotGlVisualKey.pipDragHighlight;
        }
        if ((i & 64) != 0) {
            z5 = blindSpotGlVisualKey.hudProjection;
        }
        if ((i & 128) != 0) {
            hudTone = blindSpotGlVisualKey.tone;
        }
        boolean z6 = z5;
        HudTone hudTone2 = hudTone;
        BlindSpotSideCalibration blindSpotSideCalibration2 = blindSpotSideCalibration;
        boolean z7 = z4;
        return blindSpotGlVisualKey.copy(blindSpotSide, z, z2, z3, blindSpotSideCalibration2, z7, z6, hudTone2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BlindSpotSide getActiveSide() {
        return this.activeSide;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFisheyeDewarpEnabled() {
        return this.fisheyeDewarpEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEffectivePipVisible() {
        return this.effectivePipVisible;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getClusterCenterFit169() {
        return this.clusterCenterFit169;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final BlindSpotSideCalibration getCalibration() {
        return this.calibration;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getPipDragHighlight() {
        return this.pipDragHighlight;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHudProjection() {
        return this.hudProjection;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final HudTone getTone() {
        return this.tone;
    }

    public final BlindSpotGlVisualKey copy(BlindSpotSide activeSide, boolean fisheyeDewarpEnabled, boolean effectivePipVisible, boolean clusterCenterFit169, BlindSpotSideCalibration calibration, boolean pipDragHighlight, boolean hudProjection, HudTone tone) {
        Intrinsics.checkNotNullParameter(activeSide, "activeSide");
        Intrinsics.checkNotNullParameter(calibration, "calibration");
        Intrinsics.checkNotNullParameter(tone, "tone");
        return new BlindSpotGlVisualKey(activeSide, fisheyeDewarpEnabled, effectivePipVisible, clusterCenterFit169, calibration, pipDragHighlight, hudProjection, tone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlindSpotGlVisualKey)) {
            return false;
        }
        BlindSpotGlVisualKey blindSpotGlVisualKey = (BlindSpotGlVisualKey) other;
        return this.activeSide == blindSpotGlVisualKey.activeSide && this.fisheyeDewarpEnabled == blindSpotGlVisualKey.fisheyeDewarpEnabled && this.effectivePipVisible == blindSpotGlVisualKey.effectivePipVisible && this.clusterCenterFit169 == blindSpotGlVisualKey.clusterCenterFit169 && Intrinsics.areEqual(this.calibration, blindSpotGlVisualKey.calibration) && this.pipDragHighlight == blindSpotGlVisualKey.pipDragHighlight && this.hudProjection == blindSpotGlVisualKey.hudProjection && Intrinsics.areEqual(this.tone, blindSpotGlVisualKey.tone);
    }

    public int hashCode() {
        return (((((((((((((this.activeSide.hashCode() * 31) + Boolean.hashCode(this.fisheyeDewarpEnabled)) * 31) + Boolean.hashCode(this.effectivePipVisible)) * 31) + Boolean.hashCode(this.clusterCenterFit169)) * 31) + this.calibration.hashCode()) * 31) + Boolean.hashCode(this.pipDragHighlight)) * 31) + Boolean.hashCode(this.hudProjection)) * 31) + this.tone.hashCode();
    }

    public String toString() {
        return "BlindSpotGlVisualKey(activeSide=" + this.activeSide + ", fisheyeDewarpEnabled=" + this.fisheyeDewarpEnabled + ", effectivePipVisible=" + this.effectivePipVisible + ", clusterCenterFit169=" + this.clusterCenterFit169 + ", calibration=" + this.calibration + ", pipDragHighlight=" + this.pipDragHighlight + ", hudProjection=" + this.hudProjection + ", tone=" + this.tone + ")";
    }

    public BlindSpotGlVisualKey(BlindSpotSide blindSpotSide, boolean z, boolean z2, boolean z3, BlindSpotSideCalibration blindSpotSideCalibration, boolean z4, boolean z5, HudTone hudTone) {
        Intrinsics.checkNotNullParameter(blindSpotSide, "activeSide");
        Intrinsics.checkNotNullParameter(blindSpotSideCalibration, "calibration");
        Intrinsics.checkNotNullParameter(hudTone, "tone");
        this.activeSide = blindSpotSide;
        this.fisheyeDewarpEnabled = z;
        this.effectivePipVisible = z2;
        this.clusterCenterFit169 = z3;
        this.calibration = blindSpotSideCalibration;
        this.pipDragHighlight = z4;
        this.hudProjection = z5;
        this.tone = hudTone;
    }

    public final BlindSpotSide fpFetchLiveSide() {
        return this.activeSide;
    }

    public final boolean fpFetchFisheyeDewarpEnabled() {
        return this.fisheyeDewarpEnabled;
    }

    public final boolean fpFetchEffectivePipVisible() {
        return this.effectivePipVisible;
    }

    public final boolean fpFetchDashCenterFit169() {
        return this.clusterCenterFit169;
    }

    public final BlindSpotSideCalibration fpFetchCalibration() {
        return this.calibration;
    }

    public final boolean fpFetchPipDragHighlight() {
        return this.pipDragHighlight;
    }

    public final boolean fpFetchHudProjection() {
        return this.hudProjection;
    }

    public /* synthetic */ BlindSpotGlVisualKey(BlindSpotSide blindSpotSide, boolean z, boolean z2, boolean z3, BlindSpotSideCalibration blindSpotSideCalibration, boolean z4, boolean z5, HudTone hudTone, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(blindSpotSide, z, z2, z3, blindSpotSideCalibration, z4, z5, (i & 128) != 0 ? HudTone.INSTANCE.fpFetchNeutral() : hudTone);
    }

    public final HudTone getTone() {
        return this.tone;
    }
}
