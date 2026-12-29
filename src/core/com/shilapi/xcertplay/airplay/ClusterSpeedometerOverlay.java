package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: ClusterSpeedometerOverlay.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u001c\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/airplay/ClusterSpeedometerOverlay;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT_X_PERCENT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEFAULT_Y_PERCENT", "DEFAULT_SIZE_PERCENT", "DEFAULT_OPACITY_PERCENT", "xPercents", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getXPercents", "()Ljava/util/List;", "yPercents", "getYPercents", "sizePercents", "getSizePercents", "opacityPercents", "getOpacityPercents", "rect", "Lcom/shilapi/xcertplay/airplay/ClusterSpeedometerOverlay$Rect;", "panelWidth", "panelHeight", "xPercent", "yPercent", "sizePercent", "snap", "value", "choices", "Rect", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterSpeedometerOverlay {
    public static final int DEFAULT_OPACITY_PERCENT = 85;
    public static final int DEFAULT_SIZE_PERCENT = 50;
    public static final int DEFAULT_X_PERCENT = 82;
    public static final int DEFAULT_Y_PERCENT = 30;
    public static final com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay INSTANCE = new com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay();
    private static final java.util.List<java.lang.Integer> xPercents = kotlin.collections.CollectionsKt.toList(kotlin.ranges.RangesKt.step(new kotlin.ranges.IntRange(8, 92), 1));
    private static final java.util.List<java.lang.Integer> yPercents = kotlin.collections.CollectionsKt.toList(kotlin.ranges.RangesKt.step(new kotlin.ranges.IntRange(12, 72), 1));
    private static final java.util.List<java.lang.Integer> sizePercents = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{30, 35, 40, 45, 50, 55, 60, 65, 70, 75, 80, 85, 90, 95});
    private static final java.util.List<java.lang.Integer> opacityPercents = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{20, 25, 30, 35, 40, 45, 50, 55, 60, 65, 70, 75, 80, 85, 90, 95, 100});

    /* JADX INFO: compiled from: ClusterSpeedometerOverlay.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/airplay/ClusterSpeedometerOverlay$Rect;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "left", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "top", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "<init>", "(IIII)V", "getLeft", "()I", "getTop", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Rect {
        private final int height;
        private final int left;
        private final int top;
        private final int width;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect copy$default(com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect rect, int i, int i2, int i3, int i4, int i5, java.lang.Object obj) {
            if ((i5 & 1) != 0) {
                i = rect.left;
            }
            if ((i5 & 2) != 0) {
                i2 = rect.top;
            }
            if ((i5 & 4) != 0) {
                i3 = rect.width;
            }
            if ((i5 & 8) != 0) {
                i4 = rect.height;
            }
            return rect.copy(i, i2, i3, i4);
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

        public final com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect copy(int left, int top, int width, int height) {
            return new com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect(left, top, width, height);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect rect = (com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect) other;
            return this.left == rect.left && this.top == rect.top && this.width == rect.width && this.height == rect.height;
        }

        public int hashCode() {
            return (((((java.lang.Integer.hashCode(this.left) * 31) + java.lang.Integer.hashCode(this.top)) * 31) + java.lang.Integer.hashCode(this.width)) * 31) + java.lang.Integer.hashCode(this.height);
        }

        public java.lang.String toString() {
            return "Rect(left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public Rect(int i, int i2, int i3, int i4) {
            this.left = i;
            this.top = i2;
            this.width = i3;
            this.height = i4;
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

        public final int getHeight() {
            return this.height;
        }
    }

    private ClusterSpeedometerOverlay() {
    }

    public final java.util.List<java.lang.Integer> fpFetchXPercents() {
        return xPercents;
    }

    public final java.util.List<java.lang.Integer> fpFetchYPercents() {
        return yPercents;
    }

    public final java.util.List<java.lang.Integer> fpFetchDimPercents() {
        return sizePercents;
    }

    public final java.util.List<java.lang.Integer> fpFetchOpacityPercents() {
        return opacityPercents;
    }

    public final com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect rect(int panelWidth, int panelHeight, int xPercent, int yPercent, int sizePercent) {
        if (panelWidth <= 0 || panelHeight <= 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        int iCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost(kotlin.ranges.RangesKt.coerceAtLeast((int) (((panelHeight * 0.3f) * snap(sizePercent, sizePercents)) / 50), 80), java.lang.Math.min(panelWidth, panelHeight));
        int i = iCoerceAtMost / 2;
        return new com.shilapi.xcertplay.airplay.ClusterSpeedometerOverlay.Rect(kotlin.ranges.RangesKt.coerceIn(((snap(xPercent, xPercents) * panelWidth) / 100) - i, 0, panelWidth - iCoerceAtMost), kotlin.ranges.RangesKt.coerceIn(((snap(yPercent, yPercents) * panelHeight) / 100) - i, 0, panelHeight - iCoerceAtMost), iCoerceAtMost, iCoerceAtMost);
    }

    public final int snap(int value, java.util.List<java.lang.Integer> choices) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(choices, "choices");
        java.util.Iterator<T> it = choices.iterator();
        if (it.hasNext()) {
            java.lang.Object next = it.next();
            if (it.hasNext()) {
                int iAbs = java.lang.Math.abs(((java.lang.Number) next).intValue() - value);
                do {
                    java.lang.Object next2 = it.next();
                    int iAbs2 = java.lang.Math.abs(((java.lang.Number) next2).intValue() - value);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        java.lang.Integer num = (java.lang.Integer) obj;
        return num != null ? num.intValue() : ((java.lang.Number) kotlin.collections.CollectionsKt.first(choices)).intValue();
    }
}
