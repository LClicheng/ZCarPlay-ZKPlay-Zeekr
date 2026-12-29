package com.zcplay.ext.blindspot;

import kotlin.Metadata;

/* JADX INFO: compiled from: BlindSpotUiTheme.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/zcplay/ext/blindspot/RememberedBlindSpotWindowBounds;", "", "leftPx", "", "topPx", "widthPx", "heightPx", "viewportWidthPx", "viewportHeightPx", "<init>", "(IIIIII)V", "getLeftPx", "()I", "getTopPx", "getWidthPx", "getHeightPx", "getViewportWidthPx", "getViewportHeightPx", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RememberedBlindSpotWindowBounds {
    private final int heightPx;
    private final int leftPx;
    private final int topPx;
    private final int viewportHeightPx;
    private final int viewportWidthPx;
    private final int widthPx;

    public static /* synthetic */ RememberedBlindSpotWindowBounds copy$default(RememberedBlindSpotWindowBounds rememberedBlindSpotWindowBounds, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = rememberedBlindSpotWindowBounds.leftPx;
        }
        if ((i7 & 2) != 0) {
            i2 = rememberedBlindSpotWindowBounds.topPx;
        }
        if ((i7 & 4) != 0) {
            i3 = rememberedBlindSpotWindowBounds.widthPx;
        }
        if ((i7 & 8) != 0) {
            i4 = rememberedBlindSpotWindowBounds.heightPx;
        }
        if ((i7 & 16) != 0) {
            i5 = rememberedBlindSpotWindowBounds.viewportWidthPx;
        }
        if ((i7 & 32) != 0) {
            i6 = rememberedBlindSpotWindowBounds.viewportHeightPx;
        }
        int i8 = i5;
        int i9 = i6;
        return rememberedBlindSpotWindowBounds.copy(i, i2, i3, i4, i8, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLeftPx() {
        return this.leftPx;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTopPx() {
        return this.topPx;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWidthPx() {
        return this.widthPx;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeightPx() {
        return this.heightPx;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getViewportWidthPx() {
        return this.viewportWidthPx;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getViewportHeightPx() {
        return this.viewportHeightPx;
    }

    public final RememberedBlindSpotWindowBounds copy(int leftPx, int topPx, int widthPx, int heightPx, int viewportWidthPx, int viewportHeightPx) {
        return new RememberedBlindSpotWindowBounds(leftPx, topPx, widthPx, heightPx, viewportWidthPx, viewportHeightPx);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RememberedBlindSpotWindowBounds)) {
            return false;
        }
        RememberedBlindSpotWindowBounds rememberedBlindSpotWindowBounds = (RememberedBlindSpotWindowBounds) other;
        return this.leftPx == rememberedBlindSpotWindowBounds.leftPx && this.topPx == rememberedBlindSpotWindowBounds.topPx && this.widthPx == rememberedBlindSpotWindowBounds.widthPx && this.heightPx == rememberedBlindSpotWindowBounds.heightPx && this.viewportWidthPx == rememberedBlindSpotWindowBounds.viewportWidthPx && this.viewportHeightPx == rememberedBlindSpotWindowBounds.viewportHeightPx;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.leftPx) * 31) + Integer.hashCode(this.topPx)) * 31) + Integer.hashCode(this.widthPx)) * 31) + Integer.hashCode(this.heightPx)) * 31) + Integer.hashCode(this.viewportWidthPx)) * 31) + Integer.hashCode(this.viewportHeightPx);
    }

    public String toString() {
        return "RememberedBlindSpotWindowBounds(leftPx=" + this.leftPx + ", topPx=" + this.topPx + ", widthPx=" + this.widthPx + ", heightPx=" + this.heightPx + ", viewportWidthPx=" + this.viewportWidthPx + ", viewportHeightPx=" + this.viewportHeightPx + ")";
    }

    public RememberedBlindSpotWindowBounds(int i, int i2, int i3, int i4, int i5, int i6) {
        this.leftPx = i;
        this.topPx = i2;
        this.widthPx = i3;
        this.heightPx = i4;
        this.viewportWidthPx = i5;
        this.viewportHeightPx = i6;
    }

    public final int getLeftPx() {
        return this.leftPx;
    }

    public final int getTopPx() {
        return this.topPx;
    }

    public final int getWidthPx() {
        return this.widthPx;
    }

    public final int getHeightPx() {
        return this.heightPx;
    }

    public final int getViewportWidthPx() {
        return this.viewportWidthPx;
    }

    public final int getViewportHeightPx() {
        return this.viewportHeightPx;
    }
}
