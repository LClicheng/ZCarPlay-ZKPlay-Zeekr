package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayVideoSurface.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/CarPlaySurfaceBounds;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "left", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "top", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "<init>", "(IIII)V", "getLeft", "()I", "getTop", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlaySurfaceBounds {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.CarPlaySurfaceBounds.Companion INSTANCE = new com.shilapi.xcertplay.CarPlaySurfaceBounds.Companion(null);
    private final int height;
    private final int left;
    private final int top;
    private final int width;

    public static /* synthetic */ com.shilapi.xcertplay.CarPlaySurfaceBounds copy$default(com.shilapi.xcertplay.CarPlaySurfaceBounds carPlaySurfaceBounds, int i, int i2, int i3, int i4, int i5, java.lang.Object obj) {
        if ((i5 & 1) != 0) {
            i = carPlaySurfaceBounds.left;
        }
        if ((i5 & 2) != 0) {
            i2 = carPlaySurfaceBounds.top;
        }
        if ((i5 & 4) != 0) {
            i3 = carPlaySurfaceBounds.width;
        }
        if ((i5 & 8) != 0) {
            i4 = carPlaySurfaceBounds.height;
        }
        return carPlaySurfaceBounds.copy(i, i2, i3, i4);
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
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final com.shilapi.xcertplay.CarPlaySurfaceBounds copy(int left, int top, int width, int height) {
        return new com.shilapi.xcertplay.CarPlaySurfaceBounds(left, top, width, height);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.CarPlaySurfaceBounds)) {
            return false;
        }
        com.shilapi.xcertplay.CarPlaySurfaceBounds carPlaySurfaceBounds = (com.shilapi.xcertplay.CarPlaySurfaceBounds) other;
        return this.left == carPlaySurfaceBounds.left && this.top == carPlaySurfaceBounds.top && this.width == carPlaySurfaceBounds.width && this.height == carPlaySurfaceBounds.height;
    }

    public int hashCode() {
        return (((((java.lang.Integer.hashCode(this.left) * 31) + java.lang.Integer.hashCode(this.top)) * 31) + java.lang.Integer.hashCode(this.width)) * 31) + java.lang.Integer.hashCode(this.height);
    }

    public java.lang.String toString() {
        return "CarPlaySurfaceBounds(left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ")";
    }

    /* JADX INFO: compiled from: CarPlayVideoSurface.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/CarPlaySurfaceBounds$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "from", "Lcom/shilapi/xcertplay/CarPlaySurfaceBounds;", "content", "Lcom/shilapi/xcertplay/media/CarPlayVideoLayout;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.CarPlaySurfaceBounds from(com.shilapi.xcertplay.media.CarPlayVideoLayout content) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
            int iRoundToInt = kotlin.math.MathKt.roundToInt(content.getLeft());
            int iRoundToInt2 = kotlin.math.MathKt.roundToInt(content.getTop());
            return new com.shilapi.xcertplay.CarPlaySurfaceBounds(iRoundToInt, iRoundToInt2, kotlin.ranges.RangesKt.coerceAtLeast(kotlin.math.MathKt.roundToInt(content.getLeft() + content.getWidth()) - iRoundToInt, 1), kotlin.ranges.RangesKt.coerceAtLeast(kotlin.math.MathKt.roundToInt(content.getTop() + content.getHeight()) - iRoundToInt2, 1));
        }
    }

    public CarPlaySurfaceBounds(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.width = i3;
        this.height = i4;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getTop() {
        return this.top;
    }

    public final int getWidth() {
        return this.width;
    }
}
