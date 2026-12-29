package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderStore.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/RememberedFolderPosition;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "leftPx", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "topPx", "viewWidthPx", "viewHeightPx", "rightDistPx", "bottomDistPx", "normX", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "normY", "<init>", "(IIIIIIFF)V", "getLeftPx", "()I", "getTopPx", "getViewWidthPx", "getViewHeightPx", "getRightDistPx", "getBottomDistPx", "getNormX", "()F", "getNormY", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class RememberedFolderPosition {
    private final int bottomDistPx;
    private final int leftPx;
    private final float normX;
    private final float normY;
    private final int rightDistPx;
    private final int topPx;
    private final int viewHeightPx;
    private final int viewWidthPx;

    public static /* synthetic */ com.shilapi.xcertplay.RememberedFolderPosition copy$default(com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition, int i, int i2, int i3, int i4, int i5, int i6, float f, float f2, int i7, java.lang.Object obj) {
        if ((i7 & 1) != 0) {
            i = rememberedFolderPosition.leftPx;
        }
        if ((i7 & 2) != 0) {
            i2 = rememberedFolderPosition.topPx;
        }
        if ((i7 & 4) != 0) {
            i3 = rememberedFolderPosition.viewWidthPx;
        }
        if ((i7 & 8) != 0) {
            i4 = rememberedFolderPosition.viewHeightPx;
        }
        if ((i7 & 16) != 0) {
            i5 = rememberedFolderPosition.rightDistPx;
        }
        if ((i7 & 32) != 0) {
            i6 = rememberedFolderPosition.bottomDistPx;
        }
        if ((i7 & 64) != 0) {
            f = rememberedFolderPosition.normX;
        }
        if ((i7 & 128) != 0) {
            f2 = rememberedFolderPosition.normY;
        }
        float f3 = f;
        float f4 = f2;
        int i8 = i5;
        int i9 = i6;
        return rememberedFolderPosition.copy(i, i2, i3, i4, i8, i9, f3, f4);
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
    public final int getViewWidthPx() {
        return this.viewWidthPx;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getViewHeightPx() {
        return this.viewHeightPx;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRightDistPx() {
        return this.rightDistPx;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBottomDistPx() {
        return this.bottomDistPx;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getNormX() {
        return this.normX;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final float getNormY() {
        return this.normY;
    }

    public final com.shilapi.xcertplay.RememberedFolderPosition copy(int leftPx, int topPx, int viewWidthPx, int viewHeightPx, int rightDistPx, int bottomDistPx, float normX, float normY) {
        return new com.shilapi.xcertplay.RememberedFolderPosition(leftPx, topPx, viewWidthPx, viewHeightPx, rightDistPx, bottomDistPx, normX, normY);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.RememberedFolderPosition)) {
            return false;
        }
        com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition = (com.shilapi.xcertplay.RememberedFolderPosition) other;
        return this.leftPx == rememberedFolderPosition.leftPx && this.topPx == rememberedFolderPosition.topPx && this.viewWidthPx == rememberedFolderPosition.viewWidthPx && this.viewHeightPx == rememberedFolderPosition.viewHeightPx && this.rightDistPx == rememberedFolderPosition.rightDistPx && this.bottomDistPx == rememberedFolderPosition.bottomDistPx && java.lang.Float.compare(this.normX, rememberedFolderPosition.normX) == 0 && java.lang.Float.compare(this.normY, rememberedFolderPosition.normY) == 0;
    }

    public int hashCode() {
        return (((((((((((((java.lang.Integer.hashCode(this.leftPx) * 31) + java.lang.Integer.hashCode(this.topPx)) * 31) + java.lang.Integer.hashCode(this.viewWidthPx)) * 31) + java.lang.Integer.hashCode(this.viewHeightPx)) * 31) + java.lang.Integer.hashCode(this.rightDistPx)) * 31) + java.lang.Integer.hashCode(this.bottomDistPx)) * 31) + java.lang.Float.hashCode(this.normX)) * 31) + java.lang.Float.hashCode(this.normY);
    }

    public java.lang.String toString() {
        return "RememberedFolderPosition(leftPx=" + this.leftPx + ", topPx=" + this.topPx + ", viewWidthPx=" + this.viewWidthPx + ", viewHeightPx=" + this.viewHeightPx + ", rightDistPx=" + this.rightDistPx + ", bottomDistPx=" + this.bottomDistPx + ", normX=" + this.normX + ", normY=" + this.normY + ")";
    }

    public RememberedFolderPosition(int i, int i2, int i3, int i4, int i5, int i6, float f, float f2) {
        this.leftPx = i;
        this.topPx = i2;
        this.viewWidthPx = i3;
        this.viewHeightPx = i4;
        this.rightDistPx = i5;
        this.bottomDistPx = i6;
        this.normX = f;
        this.normY = f2;
    }

    public final int getLeftPx() {
        return this.leftPx;
    }

    public final int getTopPx() {
        return this.topPx;
    }

    public final int getViewWidthPx() {
        return this.viewWidthPx;
    }

    public final int getViewHeightPx() {
        return this.viewHeightPx;
    }

    public final int getRightDistPx() {
        return this.rightDistPx;
    }

    public final int getBottomDistPx() {
        return this.bottomDistPx;
    }

    public final float getNormX() {
        return this.normX;
    }

    public final float getNormY() {
        return this.normY;
    }
}
