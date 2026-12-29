package com.shilapi.xcertplay;

/* JADX INFO: compiled from: LauncherBubbleLayout.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006J.\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rJ\u001e\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006J.\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006JB\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060 2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0006J.\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006J\u001e\u0010*\u001a\u00020+2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/shilapi/xcertplay/LauncherBubbleLayout;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "sizePercents", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getSizePercents", "()Ljava/util/List;", "DEFAULT_SIZE_PERCENT", "MARGIN_DP", "DRAG_SLOP_DP", "DEFAULT_ICON_RATIO", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MIN_HEIGHT_DP", "DEFAULT_Y_SHARE", "snapSizePercent", "percent", "initialBox", "Lcom/shilapi/xcertplay/LauncherBubbleLayout$Box;", "screenWidthPx", "screenHeightPx", "sizePercent", "iconRatio", "density", "clamp", "box", "drag", "origin", "dx", "dy", "area", "Lkotlin/Pair;", "left", "top", "right", "bottom", "labelBox", "bubble", "labelWidthPx", "labelHeightPx", "gapPx", "isDrag", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "slopPx", "Box", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LauncherBubbleLayout {
    public static final float DEFAULT_ICON_RATIO = 1.75f;
    public static final int DEFAULT_SIZE_PERCENT = 10;
    private static final float DEFAULT_Y_SHARE = 0.45f;
    public static final int DRAG_SLOP_DP = 6;
    public static final int MARGIN_DP = 24;
    private static final int MIN_HEIGHT_DP = 36;
    public static final com.shilapi.xcertplay.LauncherBubbleLayout INSTANCE = new com.shilapi.xcertplay.LauncherBubbleLayout();
    private static final java.util.List<java.lang.Integer> sizePercents = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{8, 10, 12, 16});

    private LauncherBubbleLayout() {
    }

    public final java.util.List<java.lang.Integer> fpFetchDimPercents() {
        return sizePercents;
    }

    /* JADX INFO: compiled from: LauncherBubbleLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/LauncherBubbleLayout$Box;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "x", "y", "<init>", "(IIII)V", "getWidth", "()I", "getHeight", "getX", "getY", "bottom", "getBottom", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Box {
        private final int height;
        private final int width;
        private final int x;
        private final int y;

        public static /* synthetic */ com.shilapi.xcertplay.LauncherBubbleLayout.Box copy$default(com.shilapi.xcertplay.LauncherBubbleLayout.Box box, int i, int i2, int i3, int i4, int i5, java.lang.Object obj) {
            if ((i5 & 1) != 0) {
                i = box.width;
            }
            if ((i5 & 2) != 0) {
                i2 = box.height;
            }
            if ((i5 & 4) != 0) {
                i3 = box.x;
            }
            if ((i5 & 8) != 0) {
                i4 = box.y;
            }
            return box.copy(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getX() {
            return this.x;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getY() {
            return this.y;
        }

        public final com.shilapi.xcertplay.LauncherBubbleLayout.Box copy(int width, int height, int x, int y) {
            return new com.shilapi.xcertplay.LauncherBubbleLayout.Box(width, height, x, y);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.LauncherBubbleLayout.Box)) {
                return false;
            }
            com.shilapi.xcertplay.LauncherBubbleLayout.Box box = (com.shilapi.xcertplay.LauncherBubbleLayout.Box) other;
            return this.width == box.width && this.height == box.height && this.x == box.x && this.y == box.y;
        }

        public int hashCode() {
            return (((((java.lang.Integer.hashCode(this.width) * 31) + java.lang.Integer.hashCode(this.height)) * 31) + java.lang.Integer.hashCode(this.x)) * 31) + java.lang.Integer.hashCode(this.y);
        }

        public java.lang.String toString() {
            return "Box(width=" + this.width + ", height=" + this.height + ", x=" + this.x + ", y=" + this.y + ")";
        }

        public Box(int i, int i2, int i3, int i4) {
            this.width = i;
            this.height = i2;
            this.x = i3;
            this.y = i4;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }

        public final int getBottom() {
            return this.y + this.height;
        }
    }

    public final int fpSnapDimPercent(int i) {
        java.lang.Object obj;
        java.util.Iterator<T> it = sizePercents.iterator();
        if (it.hasNext()) {
            java.lang.Object next = it.next();
            if (it.hasNext()) {
                int iAbs = java.lang.Math.abs(((java.lang.Number) next).intValue() - i);
                do {
                    java.lang.Object next2 = it.next();
                    int iAbs2 = java.lang.Math.abs(((java.lang.Number) next2).intValue() - i);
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
        if (num != null) {
            return num.intValue();
        }
        return 10;
    }

    public final com.shilapi.xcertplay.LauncherBubbleLayout.Box fpOpInitialBox(int i, int i2, int i3, float f, float f2) {
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((i3 * i2) / 100, kotlin.math.MathKt.roundToInt(36 * f2));
        int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(kotlin.math.MathKt.roundToInt(iCoerceAtLeast * f), 1);
        return clamp(new com.shilapi.xcertplay.LauncherBubbleLayout.Box(iCoerceAtLeast2, iCoerceAtLeast, kotlin.ranges.RangesKt.coerceAtLeast((i - iCoerceAtLeast2) - kotlin.math.MathKt.roundToInt(24 * f2), 0), kotlin.math.MathKt.roundToInt(i2 * DEFAULT_Y_SHARE)), i, i2);
    }

    public final com.shilapi.xcertplay.LauncherBubbleLayout.Box clamp(com.shilapi.xcertplay.LauncherBubbleLayout.Box box, int screenWidthPx, int screenHeightPx) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(box, "box");
        return com.shilapi.xcertplay.LauncherBubbleLayout.Box.copy$default(box, 0, 0, kotlin.ranges.RangesKt.coerceIn(box.getX(), 0, kotlin.ranges.RangesKt.coerceAtLeast(screenWidthPx - box.getWidth(), 0)), kotlin.ranges.RangesKt.coerceIn(box.getY(), 0, kotlin.ranges.RangesKt.coerceAtLeast(screenHeightPx - box.getHeight(), 0)), 3, null);
    }

    public final com.shilapi.xcertplay.LauncherBubbleLayout.Box fpOpDrag(com.shilapi.xcertplay.LauncherBubbleLayout.Box box, int i, int i2, int i3, int i4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(box, "origin");
        return clamp(com.shilapi.xcertplay.LauncherBubbleLayout.Box.copy$default(box, 0, 0, box.getX() + i, box.getY() + i2, 3, null), i3, i4);
    }

    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> area(int screenWidthPx, int screenHeightPx, int left, int top, int right, int bottom) {
        return kotlin.TuplesKt.to(java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast((screenWidthPx - left) - right, 1)), java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast((screenHeightPx - top) - bottom, 1)));
    }

    public final com.shilapi.xcertplay.LauncherBubbleLayout.Box fpCaptionBox(com.shilapi.xcertplay.LauncherBubbleLayout.Box box, int i, int i2, int i3, int i4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(box, "bubble");
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(box.getX() + ((box.getWidth() - i) / 2), 0, kotlin.ranges.RangesKt.coerceAtLeast(i4 - i, 0));
        java.lang.Integer numValueOf = java.lang.Integer.valueOf((box.getY() - i2) - i3);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        return new com.shilapi.xcertplay.LauncherBubbleLayout.Box(i, i2, iCoerceIn, numValueOf != null ? numValueOf.intValue() : box.getBottom() + i3);
    }

    public final boolean fpVerifyDrag(int i, int i2, int i3) {
        return java.lang.Math.abs(i) > i3 || java.lang.Math.abs(i2) > i3;
    }
}
