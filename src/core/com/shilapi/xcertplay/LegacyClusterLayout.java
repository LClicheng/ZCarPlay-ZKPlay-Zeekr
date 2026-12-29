package com.shilapi.xcertplay;

/* JADX INFO: compiled from: LegacyClusterLayout.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\"\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/LegacyClusterLayout;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ASPECT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "step", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "minimum", "sanitize", "Lcom/shilapi/xcertplay/LegacyClusterLayout$Settings;", "settings", "plan", "Lcom/shilapi/xcertplay/LegacyClusterLayout$Plan;", "canvasWidth", "canvasHeight", "Settings", "Plan", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LegacyClusterLayout {
    private static final double ASPECT = 2.6666666666666665d;
    public static final com.shilapi.xcertplay.LegacyClusterLayout INSTANCE = new com.shilapi.xcertplay.LegacyClusterLayout();

    /* JADX INFO: compiled from: LegacyClusterLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/LegacyClusterLayout$Settings;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "horizontal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "vertical", "widthPercent", "<init>", "(III)V", "getHorizontal", "()I", "getVertical", "getWidthPercent", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Settings {
        private final int horizontal;
        private final int vertical;
        private final int widthPercent;

        public Settings() {
            this(0, 0, 0, 7, null);
        }

        public static /* synthetic */ com.shilapi.xcertplay.LegacyClusterLayout.Settings copy$default(com.shilapi.xcertplay.LegacyClusterLayout.Settings settings, int i, int i2, int i3, int i4, java.lang.Object obj) {
            if ((i4 & 1) != 0) {
                i = settings.horizontal;
            }
            if ((i4 & 2) != 0) {
                i2 = settings.vertical;
            }
            if ((i4 & 4) != 0) {
                i3 = settings.widthPercent;
            }
            return settings.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getHorizontal() {
            return this.horizontal;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getVertical() {
            return this.vertical;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getWidthPercent() {
            return this.widthPercent;
        }

        public final com.shilapi.xcertplay.LegacyClusterLayout.Settings copy(int horizontal, int vertical, int widthPercent) {
            return new com.shilapi.xcertplay.LegacyClusterLayout.Settings(horizontal, vertical, widthPercent);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.LegacyClusterLayout.Settings)) {
                return false;
            }
            com.shilapi.xcertplay.LegacyClusterLayout.Settings settings = (com.shilapi.xcertplay.LegacyClusterLayout.Settings) other;
            return this.horizontal == settings.horizontal && this.vertical == settings.vertical && this.widthPercent == settings.widthPercent;
        }

        public int hashCode() {
            return (((java.lang.Integer.hashCode(this.horizontal) * 31) + java.lang.Integer.hashCode(this.vertical)) * 31) + java.lang.Integer.hashCode(this.widthPercent);
        }

        public java.lang.String toString() {
            return "Settings(horizontal=" + this.horizontal + ", vertical=" + this.vertical + ", widthPercent=" + this.widthPercent + ")";
        }

        public Settings(int i, int i2, int i3) {
            this.horizontal = i;
            this.vertical = i2;
            this.widthPercent = i3;
        }

        public /* synthetic */ Settings(int i, int i2, int i3, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? 50 : i, (i4 & 2) != 0 ? 50 : i2, (i4 & 4) != 0 ? 50 : i3);
        }

        public final int fpFetchSpanPercent() {
            return this.widthPercent;
        }

        public final int getHorizontal() {
            return this.horizontal;
        }

        public final int getVertical() {
            return this.vertical;
        }
    }

    private LegacyClusterLayout() {
    }

    /* JADX INFO: compiled from: LegacyClusterLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/LegacyClusterLayout$Plan;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "left", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "top", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "<init>", "(IIII)V", "getLeft", "()I", "getTop", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Plan {
        private final int height;
        private final int left;
        private final int top;
        private final int width;

        public static /* synthetic */ com.shilapi.xcertplay.LegacyClusterLayout.Plan copy$default(com.shilapi.xcertplay.LegacyClusterLayout.Plan plan, int i, int i2, int i3, int i4, int i5, java.lang.Object obj) {
            if ((i5 & 1) != 0) {
                i = plan.left;
            }
            if ((i5 & 2) != 0) {
                i2 = plan.top;
            }
            if ((i5 & 4) != 0) {
                i3 = plan.width;
            }
            if ((i5 & 8) != 0) {
                i4 = plan.height;
            }
            return plan.copy(i, i2, i3, i4);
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

        public final com.shilapi.xcertplay.LegacyClusterLayout.Plan copy(int left, int top, int width, int height) {
            return new com.shilapi.xcertplay.LegacyClusterLayout.Plan(left, top, width, height);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.LegacyClusterLayout.Plan)) {
                return false;
            }
            com.shilapi.xcertplay.LegacyClusterLayout.Plan plan = (com.shilapi.xcertplay.LegacyClusterLayout.Plan) other;
            return this.left == plan.left && this.top == plan.top && this.width == plan.width && this.height == plan.height;
        }

        public int hashCode() {
            return (((((java.lang.Integer.hashCode(this.left) * 31) + java.lang.Integer.hashCode(this.top)) * 31) + java.lang.Integer.hashCode(this.width)) * 31) + java.lang.Integer.hashCode(this.height);
        }

        public java.lang.String toString() {
            return "Plan(left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ")";
        }

        public Plan(int i, int i2, int i3, int i4) {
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

    private final int step(int value, int minimum) {
        return ((kotlin.ranges.RangesKt.coerceIn(value, minimum, 100) + 2) / 5) * 5;
    }

    public final com.shilapi.xcertplay.LegacyClusterLayout.Settings sanitize(com.shilapi.xcertplay.LegacyClusterLayout.Settings settings) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settings, "settings");
        return new com.shilapi.xcertplay.LegacyClusterLayout.Settings(step(settings.getHorizontal(), 0), step(settings.getVertical(), 0), step(settings.fpFetchSpanPercent(), 25));
    }

    public static /* synthetic */ com.shilapi.xcertplay.LegacyClusterLayout.Plan plan$default(com.shilapi.xcertplay.LegacyClusterLayout legacyClusterLayout, int i, int i2, com.shilapi.xcertplay.LegacyClusterLayout.Settings settings, int i3, java.lang.Object obj) {
        if ((i3 & 4) != 0) {
            settings = new com.shilapi.xcertplay.LegacyClusterLayout.Settings(0, 0, 0, 7, null);
        }
        return legacyClusterLayout.plan(i, i2, settings);
    }

    public final com.shilapi.xcertplay.LegacyClusterLayout.Plan plan(int canvasWidth, int canvasHeight, com.shilapi.xcertplay.LegacyClusterLayout.Settings settings) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(settings, "settings");
        if (canvasWidth <= 0 || canvasHeight <= 0) {
            return null;
        }
        com.shilapi.xcertplay.LegacyClusterLayout.Settings settingsSanitize = sanitize(settings);
        int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(kotlin.math.MathKt.roundToInt((((double) canvasWidth) * (((double) settingsSanitize.fpFetchSpanPercent()) / 100.0d)) / ASPECT), 1, canvasHeight);
        int iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(kotlin.math.MathKt.roundToInt(((double) iCoerceIn) * ASPECT), 1, canvasWidth);
        return new com.shilapi.xcertplay.LegacyClusterLayout.Plan(kotlin.math.MathKt.roundToInt(((double) (canvasWidth - iCoerceIn2)) * (((double) settingsSanitize.getHorizontal()) / 100.0d)), kotlin.math.MathKt.roundToInt(((double) (canvasHeight - iCoerceIn)) * (((double) settingsSanitize.getVertical()) / 100.0d)), iCoerceIn2, iCoerceIn);
    }
}
