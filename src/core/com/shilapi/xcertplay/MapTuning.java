package com.shilapi.xcertplay;

/* JADX INFO: compiled from: MapTuning.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 $2\u00020\u0001:\u0001$B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0000J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0015\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/shilapi/xcertplay/MapTuning;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fade", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "zoom", "horizontal", "vertical", "widthExpand", "<init>", "(IIIII)V", "getFade", "()I", "getZoom", "getHorizontal", "getVertical", "getWidthExpand", "bounded", "transform", "Landroid/graphics/Matrix;", "w", "h", "needsTexture", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getNeedsTexture", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MapTuning {
    public static final int DEFAULT_FADE = 15;
    public static final int DEFAULT_WIDTH_EXPAND = 24;
    public static final int DEFAULT_ZOOM = 125;
    public static final int NIGHT_MASK = -16777216;
    private final int fade;
    private final int horizontal;
    private final int vertical;
    private final int widthExpand;
    private final int zoom;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.MapTuning.Companion INSTANCE = new com.shilapi.xcertplay.MapTuning.Companion(null);
    private static final kotlin.ranges.IntRange FADE_RANGE = new kotlin.ranges.IntRange(0, 150);
    private static final kotlin.ranges.IntRange ZOOM_RANGE = new kotlin.ranges.IntRange(100, 150);
    private static final kotlin.ranges.IntRange WIDTH_EXPAND_RANGE = new kotlin.ranges.IntRange(0, com.shilapi.xcertplay.airplay.CarPlayDisplayScale.MAX_PERCENT);

    public MapTuning() {
        this(0, 0, 0, 0, 0, 31, null);
    }

    public static /* synthetic */ com.shilapi.xcertplay.MapTuning copy$default(com.shilapi.xcertplay.MapTuning mapTuning, int i, int i2, int i3, int i4, int i5, int i6, java.lang.Object obj) {
        if ((i6 & 1) != 0) {
            i = mapTuning.fade;
        }
        if ((i6 & 2) != 0) {
            i2 = mapTuning.zoom;
        }
        if ((i6 & 4) != 0) {
            i3 = mapTuning.horizontal;
        }
        if ((i6 & 8) != 0) {
            i4 = mapTuning.vertical;
        }
        if ((i6 & 16) != 0) {
            i5 = mapTuning.widthExpand;
        }
        int i7 = i5;
        int i8 = i3;
        return mapTuning.copy(i, i2, i8, i4, i7);
    }

    private static final float transform$shift(int i, float f, int i2) {
        float f2 = i;
        return (f2 - (f * f2)) * ((100 - i2) / 200.0f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFade() {
        return this.fade;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getZoom() {
        return this.zoom;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHorizontal() {
        return this.horizontal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVertical() {
        return this.vertical;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWidthExpand() {
        return this.widthExpand;
    }

    public final com.shilapi.xcertplay.MapTuning copy(int fade, int zoom, int horizontal, int vertical, int widthExpand) {
        return new com.shilapi.xcertplay.MapTuning(fade, zoom, horizontal, vertical, widthExpand);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.MapTuning)) {
            return false;
        }
        com.shilapi.xcertplay.MapTuning mapTuning = (com.shilapi.xcertplay.MapTuning) other;
        return this.fade == mapTuning.fade && this.zoom == mapTuning.zoom && this.horizontal == mapTuning.horizontal && this.vertical == mapTuning.vertical && this.widthExpand == mapTuning.widthExpand;
    }

    public int hashCode() {
        return (((((((java.lang.Integer.hashCode(this.fade) * 31) + java.lang.Integer.hashCode(this.zoom)) * 31) + java.lang.Integer.hashCode(this.horizontal)) * 31) + java.lang.Integer.hashCode(this.vertical)) * 31) + java.lang.Integer.hashCode(this.widthExpand);
    }

    public java.lang.String toString() {
        return "MapTuning(fade=" + this.fade + ", zoom=" + this.zoom + ", horizontal=" + this.horizontal + ", vertical=" + this.vertical + ", widthExpand=" + this.widthExpand + ")";
    }

    public MapTuning(int i, int i2, int i3, int i4, int i5) {
        this.fade = i;
        this.zoom = i2;
        this.horizontal = i3;
        this.vertical = i4;
        this.widthExpand = i5;
    }

    public /* synthetic */ MapTuning(int i, int i2, int i3, int i4, int i5, int i6, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 15 : i, (i6 & 2) != 0 ? DEFAULT_ZOOM : i2, (i6 & 4) != 0 ? 0 : i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 24 : i5);
    }

    public final int fpFetchFade() {
        return this.fade;
    }

    public final int getZoom() {
        return this.zoom;
    }

    public final int getHorizontal() {
        return this.horizontal;
    }

    public final int getVertical() {
        return this.vertical;
    }

    public final int fpFetchSpanExpand() {
        return this.widthExpand;
    }

    public final com.shilapi.xcertplay.MapTuning fpOpBounded() {
        return copy(kotlin.ranges.RangesKt.coerceIn(this.fade, FADE_RANGE), kotlin.ranges.RangesKt.coerceIn(this.zoom, ZOOM_RANGE), kotlin.ranges.RangesKt.coerceIn(this.horizontal, -100, 100), kotlin.ranges.RangesKt.coerceIn(this.vertical, -100, 100), kotlin.ranges.RangesKt.coerceIn(this.widthExpand, WIDTH_EXPAND_RANGE));
    }

    public final android.graphics.Matrix transform(int w, int h) {
        float f = this.zoom / 100.0f;
        float f2 = ((h <= 0 || w <= kotlin.math.MathKt.roundToInt((((double) h) * 16.0d) / 9.0d)) ? 1.0f : (w * 9.0f) / (h * 16.0f)) * f;
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        matrix.setScale(f, f2);
        matrix.postTranslate(transform$shift(w, f, this.horizontal), transform$shift(h, f2, this.vertical));
        return matrix;
    }

    public final boolean fpFetchNeedsTexture() {
        return this.fade > 0 || this.zoom > 100;
    }

    /* JADX INFO: compiled from: MapTuning.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/MapTuning$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DEFAULT_FADE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEFAULT_ZOOM", "DEFAULT_WIDTH_EXPAND", "NIGHT_MASK", "FADE_RANGE", "Lkotlin/ranges/IntRange;", "getFADE_RANGE", "()Lkotlin/ranges/IntRange;", "ZOOM_RANGE", "getZOOM_RANGE", "WIDTH_EXPAND_RANGE", "getWIDTH_EXPAND_RANGE", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final kotlin.ranges.IntRange fpFetchEndurance() {
            return com.shilapi.xcertplay.MapTuning.FADE_RANGE;
        }

        public final kotlin.ranges.IntRange fpFetchEnduranceImpl() {
            return com.shilapi.xcertplay.MapTuning.ZOOM_RANGE;
        }

        public final kotlin.ranges.IntRange fpFetchEnduranceCore() {
            return com.shilapi.xcertplay.MapTuning.WIDTH_EXPAND_RANGE;
        }
    }
}
