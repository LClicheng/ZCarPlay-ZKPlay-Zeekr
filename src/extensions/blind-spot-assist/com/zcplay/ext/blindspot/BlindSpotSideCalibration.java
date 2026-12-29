package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006%"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotSideCalibration;", "", "rotationDegrees", "", "horizontalFlip", "", "zoom", "", "pitchDeg", "pipNormX", "pipNormY", "pipWidthFraction", "<init>", "(IZFFFFF)V", "getRotationDegrees", "()I", "getHorizontalFlip", "()Z", "getZoom", "()F", "getPitchDeg", "getPipNormX", "getPipNormY", "getPipWidthFraction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BlindSpotSideCalibration {
    private final boolean horizontalFlip;
    private final float pipNormX;
    private final float pipNormY;
    private final float pipWidthFraction;
    private final float pitchDeg;
    private final int rotationDegrees;
    private final float zoom;

    public BlindSpotSideCalibration() {
        this(0, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 127, null);
    }

    public static /* synthetic */ BlindSpotSideCalibration copy$default(BlindSpotSideCalibration blindSpotSideCalibration, int i, boolean z, float f, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = blindSpotSideCalibration.rotationDegrees;
        }
        if ((i2 & 2) != 0) {
            z = blindSpotSideCalibration.horizontalFlip;
        }
        if ((i2 & 4) != 0) {
            f = blindSpotSideCalibration.zoom;
        }
        if ((i2 & 8) != 0) {
            f2 = blindSpotSideCalibration.pitchDeg;
        }
        if ((i2 & 16) != 0) {
            f3 = blindSpotSideCalibration.pipNormX;
        }
        if ((i2 & 32) != 0) {
            f4 = blindSpotSideCalibration.pipNormY;
        }
        if ((i2 & 64) != 0) {
            f5 = blindSpotSideCalibration.pipWidthFraction;
        }
        float f6 = f4;
        float f7 = f5;
        float f8 = f3;
        float f9 = f;
        return blindSpotSideCalibration.copy(i, z, f9, f2, f8, f6, f7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRotationDegrees() {
        return this.rotationDegrees;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHorizontalFlip() {
        return this.horizontalFlip;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getZoom() {
        return this.zoom;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getPitchDeg() {
        return this.pitchDeg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getPipNormX() {
        return this.pipNormX;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getPipNormY() {
        return this.pipNormY;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getPipWidthFraction() {
        return this.pipWidthFraction;
    }

    public final BlindSpotSideCalibration copy(int rotationDegrees, boolean horizontalFlip, float zoom, float pitchDeg, float pipNormX, float pipNormY, float pipWidthFraction) {
        return new BlindSpotSideCalibration(rotationDegrees, horizontalFlip, zoom, pitchDeg, pipNormX, pipNormY, pipWidthFraction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlindSpotSideCalibration)) {
            return false;
        }
        BlindSpotSideCalibration blindSpotSideCalibration = (BlindSpotSideCalibration) other;
        return this.rotationDegrees == blindSpotSideCalibration.rotationDegrees && this.horizontalFlip == blindSpotSideCalibration.horizontalFlip && Float.compare(this.zoom, blindSpotSideCalibration.zoom) == 0 && Float.compare(this.pitchDeg, blindSpotSideCalibration.pitchDeg) == 0 && Float.compare(this.pipNormX, blindSpotSideCalibration.pipNormX) == 0 && Float.compare(this.pipNormY, blindSpotSideCalibration.pipNormY) == 0 && Float.compare(this.pipWidthFraction, blindSpotSideCalibration.pipWidthFraction) == 0;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.rotationDegrees) * 31) + Boolean.hashCode(this.horizontalFlip)) * 31) + Float.hashCode(this.zoom)) * 31) + Float.hashCode(this.pitchDeg)) * 31) + Float.hashCode(this.pipNormX)) * 31) + Float.hashCode(this.pipNormY)) * 31) + Float.hashCode(this.pipWidthFraction);
    }

    public String toString() {
        return "BlindSpotSideCalibration(rotationDegrees=" + this.rotationDegrees + ", horizontalFlip=" + this.horizontalFlip + ", zoom=" + this.zoom + ", pitchDeg=" + this.pitchDeg + ", pipNormX=" + this.pipNormX + ", pipNormY=" + this.pipNormY + ", pipWidthFraction=" + this.pipWidthFraction + ")";
    }

    public BlindSpotSideCalibration(int i, boolean z, float f, float f2, float f3, float f4, float f5) {
        this.rotationDegrees = i;
        this.horizontalFlip = z;
        this.zoom = f;
        this.pitchDeg = f2;
        this.pipNormX = f3;
        this.pipNormY = f4;
        this.pipWidthFraction = f5;
    }

    public /* synthetic */ BlindSpotSideCalibration(int i, boolean z, float f, float f2, float f3, float f4, float f5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 1.0f : f, (i2 & 8) != 0 ? 0.0f : f2, (i2 & 16) != 0 ? 0.0f : f3, (i2 & 32) != 0 ? 0.0f : f4, (i2 & 64) != 0 ? 0.3f : f5);
    }

    public final int getRotationDegrees() {
        return this.rotationDegrees;
    }

    public final boolean fpFetchHorizontalFlip() {
        return this.horizontalFlip;
    }

    public final float getZoom() {
        return this.zoom;
    }

    public final float fpFetchPitchDeg() {
        return this.pitchDeg;
    }

    public final float fpFetchPipNormX() {
        return this.pipNormX;
    }

    public final float fpFetchPipNormY() {
        return this.pipNormY;
    }

    public final float fpFetchPipSpanFraction() {
        return this.pipWidthFraction;
    }
}
