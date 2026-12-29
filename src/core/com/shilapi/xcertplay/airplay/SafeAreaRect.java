package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: SafeArea.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/airplay/SafeAreaRect;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "left", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "top", "right", "bottom", "<init>", "(IIII)V", "getLeft", "()I", "getTop", "getRight", "getBottom", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, "getWidth", com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "getHeight", "clampTo", "widthPixels", "heightPixels", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SafeAreaRect {
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    public static /* synthetic */ com.shilapi.xcertplay.airplay.SafeAreaRect copy$default(com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect, int i, int i2, int i3, int i4, int i5, java.lang.Object obj) {
        if ((i5 & 1) != 0) {
            i = safeAreaRect.left;
        }
        if ((i5 & 2) != 0) {
            i2 = safeAreaRect.top;
        }
        if ((i5 & 4) != 0) {
            i3 = safeAreaRect.right;
        }
        if ((i5 & 8) != 0) {
            i4 = safeAreaRect.bottom;
        }
        return safeAreaRect.copy(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRight() {
        return this.right;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBottom() {
        return this.bottom;
    }

    public final com.shilapi.xcertplay.airplay.SafeAreaRect copy(int left, int top, int right, int bottom) {
        return new com.shilapi.xcertplay.airplay.SafeAreaRect(left, top, right, bottom);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.SafeAreaRect)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.SafeAreaRect safeAreaRect = (com.shilapi.xcertplay.airplay.SafeAreaRect) other;
        return this.left == safeAreaRect.left && this.top == safeAreaRect.top && this.right == safeAreaRect.right && this.bottom == safeAreaRect.bottom;
    }

    public int hashCode() {
        return (((((java.lang.Integer.hashCode(this.left) * 31) + java.lang.Integer.hashCode(this.top)) * 31) + java.lang.Integer.hashCode(this.right)) * 31) + java.lang.Integer.hashCode(this.bottom);
    }

    public java.lang.String toString() {
        return "SafeAreaRect(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ")";
    }

    public SafeAreaRect(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
        if (i < 0 || i2 < 0 || i3 <= i || i4 <= i2) {
            throw new java.lang.IllegalArgumentException("Safe area coordinates must describe a non-empty rectangle".toString());
        }
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getTop() {
        return this.top;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getWidth() {
        return this.right - this.left;
    }

    public final int getHeight() {
        return this.bottom - this.top;
    }

    public final com.shilapi.xcertplay.airplay.SafeAreaRect fpBoundTo(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new java.lang.IllegalArgumentException("Activity dimensions must be positive".toString());
        }
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(this.left, 0, i - 1);
        int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(this.top, 0, i2 - 1);
        return new com.shilapi.xcertplay.airplay.SafeAreaRect(iCoerceIn, iCoerceIn2, kotlin.ranges.RangesKt.coerceIn(this.right, iCoerceIn + 1, i), kotlin.ranges.RangesKt.coerceIn(this.bottom, iCoerceIn2 + 1, i2));
    }
}
