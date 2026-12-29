package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\rHÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0011HÆ\u0003Jw\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u00106\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020;HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0011\u0010&\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b&\u0010\u0017R\u0011\u0010'\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b'\u0010\u0017R\u0011\u0010(\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u0017¨\u0006<"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "", "activeSide", "Lcom/zcplay/ext/blindspot/BlindSpotSide;", "fisheyeDewarpEnabled", "", "showLowSpeedPip", "showCameraLabels", "clusterCenterFit169", "speedKmh", "", "speedKnown", "calibration", "Lcom/zcplay/ext/blindspot/BlindSpotSideCalibration;", "pipDragHighlight", "hudProjection", "hudTone", "Lcom/zcplay/ext/blindspot/HudTone;", "<init>", "(Lcom/zcplay/ext/blindspot/BlindSpotSide;ZZZZFZLcom/zcplay/ext/blindspot/BlindSpotSideCalibration;ZZLcom/zcplay/ext/blindspot/HudTone;)V", "getActiveSide", "()Lcom/zcplay/ext/blindspot/BlindSpotSide;", "getFisheyeDewarpEnabled", "()Z", "getShowLowSpeedPip", "getShowCameraLabels", "getClusterCenterFit169", "getSpeedKmh", "()F", "getSpeedKnown", "getCalibration", "()Lcom/zcplay/ext/blindspot/BlindSpotSideCalibration;", "getPipDragHighlight", "getHudProjection", "getHudTone", "()Lcom/zcplay/ext/blindspot/HudTone;", "outputTone", "getOutputTone", "isBlindSpotActive", "isRightSide", "effectivePipVisible", "getEffectivePipVisible", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BlindSpotRenderSpec {
    private final BlindSpotSide activeSide;
    private final BlindSpotSideCalibration calibration;
    private final boolean clusterCenterFit169;
    private final boolean fisheyeDewarpEnabled;
    private final boolean hudProjection;
    private final HudTone hudTone;
    private final boolean pipDragHighlight;
    private final boolean showCameraLabels;
    private final boolean showLowSpeedPip;
    private final float speedKmh;
    private final boolean speedKnown;

    public BlindSpotRenderSpec() {
        this(null, false, false, false, false, 0.0f, false, null, false, false, null, 2047, null);
    }

    public static /* synthetic */ BlindSpotRenderSpec copy$default(BlindSpotRenderSpec blindSpotRenderSpec, BlindSpotSide blindSpotSide, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, BlindSpotSideCalibration blindSpotSideCalibration, boolean z6, boolean z7, HudTone hudTone, int i, Object obj) {
        if ((i & 1) != 0) {
            blindSpotSide = blindSpotRenderSpec.activeSide;
        }
        if ((i & 2) != 0) {
            z = blindSpotRenderSpec.fisheyeDewarpEnabled;
        }
        if ((i & 4) != 0) {
            z2 = blindSpotRenderSpec.showLowSpeedPip;
        }
        if ((i & 8) != 0) {
            z3 = blindSpotRenderSpec.showCameraLabels;
        }
        if ((i & 16) != 0) {
            z4 = blindSpotRenderSpec.clusterCenterFit169;
        }
        if ((i & 32) != 0) {
            f = blindSpotRenderSpec.speedKmh;
        }
        if ((i & 64) != 0) {
            z5 = blindSpotRenderSpec.speedKnown;
        }
        if ((i & 128) != 0) {
            blindSpotSideCalibration = blindSpotRenderSpec.calibration;
        }
        if ((i & 256) != 0) {
            z6 = blindSpotRenderSpec.pipDragHighlight;
        }
        if ((i & 512) != 0) {
            z7 = blindSpotRenderSpec.hudProjection;
        }
        if ((i & 1024) != 0) {
            hudTone = blindSpotRenderSpec.hudTone;
        }
        boolean z8 = z7;
        HudTone hudTone2 = hudTone;
        BlindSpotSideCalibration blindSpotSideCalibration2 = blindSpotSideCalibration;
        boolean z9 = z6;
        float f2 = f;
        boolean z10 = z5;
        boolean z11 = z4;
        boolean z12 = z2;
        return blindSpotRenderSpec.copy(blindSpotSide, z, z12, z3, z11, f2, z10, blindSpotSideCalibration2, z9, z8, hudTone2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BlindSpotSide getActiveSide() {
        return this.activeSide;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getHudProjection() {
        return this.hudProjection;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final HudTone getHudTone() {
        return this.hudTone;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getFisheyeDewarpEnabled() {
        return this.fisheyeDewarpEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowLowSpeedPip() {
        return this.showLowSpeedPip;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowCameraLabels() {
        return this.showCameraLabels;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getClusterCenterFit169() {
        return this.clusterCenterFit169;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getSpeedKmh() {
        return this.speedKmh;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSpeedKnown() {
        return this.speedKnown;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final BlindSpotSideCalibration getCalibration() {
        return this.calibration;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPipDragHighlight() {
        return this.pipDragHighlight;
    }

    public final BlindSpotRenderSpec copy(BlindSpotSide activeSide, boolean fisheyeDewarpEnabled, boolean showLowSpeedPip, boolean showCameraLabels, boolean clusterCenterFit169, float speedKmh, boolean speedKnown, BlindSpotSideCalibration calibration, boolean pipDragHighlight, boolean hudProjection, HudTone hudTone) {
        Intrinsics.checkNotNullParameter(activeSide, "activeSide");
        Intrinsics.checkNotNullParameter(calibration, "calibration");
        Intrinsics.checkNotNullParameter(hudTone, "hudTone");
        return new BlindSpotRenderSpec(activeSide, fisheyeDewarpEnabled, showLowSpeedPip, showCameraLabels, clusterCenterFit169, speedKmh, speedKnown, calibration, pipDragHighlight, hudProjection, hudTone);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlindSpotRenderSpec)) {
            return false;
        }
        BlindSpotRenderSpec blindSpotRenderSpec = (BlindSpotRenderSpec) other;
        return this.activeSide == blindSpotRenderSpec.activeSide && this.fisheyeDewarpEnabled == blindSpotRenderSpec.fisheyeDewarpEnabled && this.showLowSpeedPip == blindSpotRenderSpec.showLowSpeedPip && this.showCameraLabels == blindSpotRenderSpec.showCameraLabels && this.clusterCenterFit169 == blindSpotRenderSpec.clusterCenterFit169 && Float.compare(this.speedKmh, blindSpotRenderSpec.speedKmh) == 0 && this.speedKnown == blindSpotRenderSpec.speedKnown && Intrinsics.areEqual(this.calibration, blindSpotRenderSpec.calibration) && this.pipDragHighlight == blindSpotRenderSpec.pipDragHighlight && this.hudProjection == blindSpotRenderSpec.hudProjection && Intrinsics.areEqual(this.hudTone, blindSpotRenderSpec.hudTone);
    }

    public int hashCode() {
        return (((((((((((((((((((this.activeSide.hashCode() * 31) + Boolean.hashCode(this.fisheyeDewarpEnabled)) * 31) + Boolean.hashCode(this.showLowSpeedPip)) * 31) + Boolean.hashCode(this.showCameraLabels)) * 31) + Boolean.hashCode(this.clusterCenterFit169)) * 31) + Float.hashCode(this.speedKmh)) * 31) + Boolean.hashCode(this.speedKnown)) * 31) + this.calibration.hashCode()) * 31) + Boolean.hashCode(this.pipDragHighlight)) * 31) + Boolean.hashCode(this.hudProjection)) * 31) + this.hudTone.hashCode();
    }

    public String toString() {
        return "BlindSpotRenderSpec(activeSide=" + this.activeSide + ", fisheyeDewarpEnabled=" + this.fisheyeDewarpEnabled + ", showLowSpeedPip=" + this.showLowSpeedPip + ", showCameraLabels=" + this.showCameraLabels + ", clusterCenterFit169=" + this.clusterCenterFit169 + ", speedKmh=" + this.speedKmh + ", speedKnown=" + this.speedKnown + ", calibration=" + this.calibration + ", pipDragHighlight=" + this.pipDragHighlight + ", hudProjection=" + this.hudProjection + ", hudTone=" + this.hudTone + ")";
    }

    public BlindSpotRenderSpec(BlindSpotSide blindSpotSide, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, BlindSpotSideCalibration blindSpotSideCalibration, boolean z6, boolean z7, HudTone hudTone) {
        Intrinsics.checkNotNullParameter(blindSpotSide, "activeSide");
        Intrinsics.checkNotNullParameter(blindSpotSideCalibration, "calibration");
        Intrinsics.checkNotNullParameter(hudTone, "hudTone");
        this.activeSide = blindSpotSide;
        this.fisheyeDewarpEnabled = z;
        this.showLowSpeedPip = z2;
        this.showCameraLabels = z3;
        this.clusterCenterFit169 = z4;
        this.speedKmh = f;
        this.speedKnown = z5;
        this.calibration = blindSpotSideCalibration;
        this.pipDragHighlight = z6;
        this.hudProjection = z7;
        this.hudTone = hudTone;
    }

    public /* synthetic */ BlindSpotRenderSpec(BlindSpotSide blindSpotSide, boolean z, boolean z2, boolean z3, boolean z4, float f, boolean z5, BlindSpotSideCalibration blindSpotSideCalibration, boolean z6, boolean z7, HudTone hudTone, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? BlindSpotSide.NONE : blindSpotSide, (i & 2) != 0 ? true : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) == 0 ? z4 : true, (i & 32) != 0 ? 0.0f : f, (i & 64) != 0 ? false : z5, (i & 128) != 0 ? new BlindSpotSideCalibration(0, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 127, null) : blindSpotSideCalibration, (i & 256) != 0 ? false : z6, (i & 512) == 0 ? z7 : false, (i & 1024) != 0 ? HudTone.INSTANCE.fpFetchNeutral() : hudTone);
    }

    public final BlindSpotSide fpFetchLiveSide() {
        return this.activeSide;
    }

    public final boolean fpFetchFisheyeDewarpEnabled() {
        return this.fisheyeDewarpEnabled;
    }

    public final boolean fpFetchPresentLowVelPip() {
        return this.showLowSpeedPip;
    }

    public final boolean fpFetchPresentLensLabels() {
        return this.showCameraLabels;
    }

    public final boolean fpFetchDashCenterFit169() {
        return this.clusterCenterFit169;
    }

    public final float fpFetchVelKmh() {
        return this.speedKmh;
    }

    public final boolean fpFetchVelKnown() {
        return this.speedKnown;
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

    public final HudTone fpFetchHudTone() {
        return this.hudTone;
    }

    public final HudTone fpFetchOutTone() {
        return this.hudProjection ? this.hudTone : HudTone.INSTANCE.fpFetchNeutral();
    }

    public final boolean fpVerifySideZoneLive() {
        return this.activeSide != BlindSpotSide.NONE;
    }

    public final boolean fpVerifyRhSide() {
        return this.activeSide == BlindSpotSide.RIGHT;
    }

    public final boolean fpFetchEffectivePipVisible() {
        return fpVerifySideZoneLive() && this.fisheyeDewarpEnabled && this.showLowSpeedPip;
    }
}
