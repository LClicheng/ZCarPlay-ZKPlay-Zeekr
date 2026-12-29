package com.zcplay.ext.cast;

import kotlin.Metadata;

/* JADX INFO: compiled from: SecondaryCastOverlayHandle.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/zcplay/ext/cast/CastGridMetrics;", "", "cols", "", "iconSizeDp", "labelTextSp", "", "compactLayout", "", "<init>", "(IIFZ)V", "getCols", "()I", "getIconSizeDp", "getLabelTextSp", "()F", "getCompactLayout", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CastGridMetrics {
    private final int cols;
    private final boolean compactLayout;
    private final int iconSizeDp;
    private final float labelTextSp;

    public static /* synthetic */ CastGridMetrics copy$default(CastGridMetrics castGridMetrics, int i, int i2, float f, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = castGridMetrics.cols;
        }
        if ((i3 & 2) != 0) {
            i2 = castGridMetrics.iconSizeDp;
        }
        if ((i3 & 4) != 0) {
            f = castGridMetrics.labelTextSp;
        }
        if ((i3 & 8) != 0) {
            z = castGridMetrics.compactLayout;
        }
        return castGridMetrics.copy(i, i2, f, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCols() {
        return this.cols;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIconSizeDp() {
        return this.iconSizeDp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getLabelTextSp() {
        return this.labelTextSp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCompactLayout() {
        return this.compactLayout;
    }

    public final CastGridMetrics copy(int cols, int iconSizeDp, float labelTextSp, boolean compactLayout) {
        return new CastGridMetrics(cols, iconSizeDp, labelTextSp, compactLayout);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastGridMetrics)) {
            return false;
        }
        CastGridMetrics castGridMetrics = (CastGridMetrics) other;
        return this.cols == castGridMetrics.cols && this.iconSizeDp == castGridMetrics.iconSizeDp && Float.compare(this.labelTextSp, castGridMetrics.labelTextSp) == 0 && this.compactLayout == castGridMetrics.compactLayout;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.cols) * 31) + Integer.hashCode(this.iconSizeDp)) * 31) + Float.hashCode(this.labelTextSp)) * 31) + Boolean.hashCode(this.compactLayout);
    }

    public String toString() {
        return "CastGridMetrics(cols=" + this.cols + ", iconSizeDp=" + this.iconSizeDp + ", labelTextSp=" + this.labelTextSp + ", compactLayout=" + this.compactLayout + ")";
    }

    public CastGridMetrics(int i, int i2, float f, boolean z) {
        this.cols = i;
        this.iconSizeDp = i2;
        this.labelTextSp = f;
        this.compactLayout = z;
    }

    public final int fpFetchCols() {
        return this.cols;
    }

    public final int fpFetchGlyphDimDp() {
        return this.iconSizeDp;
    }

    public final float fpFetchCaptionCopySp() {
        return this.labelTextSp;
    }

    public final boolean fpFetchMiniGrid() {
        return this.compactLayout;
    }
}
