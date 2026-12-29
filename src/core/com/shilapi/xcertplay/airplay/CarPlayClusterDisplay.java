package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayClusterDisplay.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001:B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ,\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020\fJe\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u00122\b\b\u0002\u0010/\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00102\u001a\u00020\f¢\u0006\u0002\u00103JO\u00104\u001a\u00020\f2\u0006\u00105\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u00102\u001a\u00020\fH\u0002¢\u0006\u0002\u00107J\u0010\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020!H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u000e\u0010%\u001a\u00020!X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u000e\u0010)\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayClusterDisplay;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAP_URL", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "usesCustomTurnCard", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "content", "Lcom/shilapi/xcertplay/airplay/CarPlayClusterDisplay$Content;", "usesOfficialTurnCard", "SAFE_AREA_PERCENT", "Lcom/shilapi/xcertplay/airplay/AirPlayInsets;", "getSAFE_AREA_PERCENT", "()Lcom/shilapi/xcertplay/airplay/AirPlayInsets;", "VIRTUAL_SAFE_AREA_PERCENT", "getVIRTUAL_SAFE_AREA_PERCENT", "MARKER_STEP_PERCENT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "horizontalSteps", "Lkotlin/ranges/IntRange;", "getHorizontalSteps", "()Lkotlin/ranges/IntRange;", "verticalSteps", "getVerticalSteps", "markerXPercents", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getMarkerXPercents", "()Ljava/util/List;", "markerYPercents", "getMarkerYPercents", "markerPercent", "Lkotlin/Pair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "horizontalStep", "verticalStep", "area", "MARKER_MARGIN", "STREAM_SCALE_PERCENT", "scalePresets", "getScalePresets", "WIDTH_PHYSICAL_MM", "FPS", "config", "Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "widthPixels", "heightPixels", "scalePercent", "markerXPercent", "markerYPercent", "baseSafeArea", "(IIIIILcom/shilapi/xcertplay/airplay/CarPlayClusterDisplay$Content;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/shilapi/xcertplay/airplay/AirPlayInsets;)Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "safeArea", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "(IIIILjava/lang/Integer;Ljava/lang/Integer;Lcom/shilapi/xcertplay/airplay/AirPlayInsets;)Lcom/shilapi/xcertplay/airplay/AirPlayInsets;", "roundTo8", "value", "Content", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayClusterDisplay {
    private static final int FPS = 30;
    public static final java.lang.String MAP_URL = "maps:/car/instrumentcluster/map";
    private static final double MARKER_MARGIN = 5.0d;
    public static final int MARKER_STEP_PERCENT = 10;
    public static final int STREAM_SCALE_PERCENT = 83;
    private static final int WIDTH_PHYSICAL_MM = 292;
    public static final com.shilapi.xcertplay.airplay.CarPlayClusterDisplay INSTANCE = new com.shilapi.xcertplay.airplay.CarPlayClusterDisplay();
    private static final com.shilapi.xcertplay.airplay.AirPlayInsets SAFE_AREA_PERCENT = new com.shilapi.xcertplay.airplay.AirPlayInsets(16, 25, 35, 36);
    private static final com.shilapi.xcertplay.airplay.AirPlayInsets VIRTUAL_SAFE_AREA_PERCENT = new com.shilapi.xcertplay.airplay.AirPlayInsets(8, 8, 8, 8);
    private static final kotlin.ranges.IntRange horizontalSteps = new kotlin.ranges.IntRange(-4, 4);
    private static final kotlin.ranges.IntRange verticalSteps = new kotlin.ranges.IntRange(-3, 3);
    private static final java.util.List<java.lang.Integer> markerXPercents = kotlin.collections.CollectionsKt.toList(kotlin.ranges.RangesKt.step(new kotlin.ranges.IntRange(5, 95), 1));
    private static final java.util.List<java.lang.Integer> markerYPercents = kotlin.collections.CollectionsKt.toList(kotlin.ranges.RangesKt.step(new kotlin.ranges.IntRange(5, 95), 1));
    private static final java.util.List<java.lang.Integer> scalePresets = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{100, 83, 67, java.lang.Integer.valueOf(com.shilapi.xcertplay.MapTuning.DEFAULT_ZOOM)});

    private CarPlayClusterDisplay() {
    }

    /* JADX INFO: compiled from: CarPlayClusterDisplay.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayClusterDisplay$Content;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "url", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "MAP", "TURN_CARD", "INSTRUMENTS", "MAP_WITH_CUSTOM_CARD", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Content {
        MAP(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.MAP_URL),
        TURN_CARD("maps:/car/instrumentcluster/instructioncard"),
        INSTRUMENTS("maps:/car/instrumentcluster"),
        MAP_WITH_CUSTOM_CARD(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.MAP_URL);

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
        private final java.lang.String url;

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content> getEntries() {
            return $ENTRIES;
        }

        Content(java.lang.String str) {
            this.url = str;
        }

        public final java.lang.String getUrl() {
            return this.url;
        }
    }

    public final boolean fpUsesCustomTurnTile(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content content) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
        return content == com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content.MAP_WITH_CUSTOM_CARD;
    }

    public final boolean fpUsesOfficialTurnTile(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content content) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
        return content == com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content.TURN_CARD || content == com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content.INSTRUMENTS;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayInsets fpFetchPercent() {
        return SAFE_AREA_PERCENT;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayInsets fpFetchPercentCore() {
        return VIRTUAL_SAFE_AREA_PERCENT;
    }

    public final kotlin.ranges.IntRange fpFetchHorizontalSteps() {
        return horizontalSteps;
    }

    public final kotlin.ranges.IntRange fpFetchVerticalSteps() {
        return verticalSteps;
    }

    public final java.util.List<java.lang.Integer> fpFetchMarkerXPercents() {
        return markerXPercents;
    }

    public final java.util.List<java.lang.Integer> fpFetchMarkerYPercents() {
        return markerYPercents;
    }

    public static /* synthetic */ kotlin.Pair markerPercent$default(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay carPlayClusterDisplay, int i, int i2, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets, int i3, java.lang.Object obj) {
        if ((i3 & 4) != 0) {
            airPlayInsets = SAFE_AREA_PERCENT;
        }
        return carPlayClusterDisplay.fpOpMarkerPercent(i, i2, airPlayInsets);
    }

    public final kotlin.Pair<java.lang.Double, java.lang.Double> fpOpMarkerPercent(int i, int i2, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayInsets, "area");
        return kotlin.TuplesKt.to(java.lang.Double.valueOf(kotlin.ranges.RangesKt.coerceIn((((double) ((airPlayInsets.getLeft() + 100) - airPlayInsets.getRight())) / 2.0d) + ((double) (kotlin.ranges.RangesKt.coerceIn(i, horizontalSteps) * 10)), MARKER_MARGIN, 95.0d)), java.lang.Double.valueOf(kotlin.ranges.RangesKt.coerceIn((((double) ((airPlayInsets.getTop() + 100) - airPlayInsets.getBottom())) / 2.0d) + ((double) (kotlin.ranges.RangesKt.coerceIn(i2, verticalSteps) * 10)), MARKER_MARGIN, 95.0d)));
    }

    public final java.util.List<java.lang.Integer> fpFetchScalePresets() {
        return scalePresets;
    }

    public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayDisplayConfig config$default(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay carPlayClusterDisplay, int i, int i2, int i3, int i4, int i5, com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content content, java.lang.Integer num, java.lang.Integer num2, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets, int i6, java.lang.Object obj) {
        if ((i6 & 4) != 0) {
            i3 = 83;
        }
        return carPlayClusterDisplay.config(i, i2, i3, (i6 & 8) != 0 ? 0 : i4, (i6 & 16) != 0 ? 0 : i5, (i6 & 32) != 0 ? com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content.MAP : content, (i6 & 64) != 0 ? null : num, (i6 & 128) != 0 ? null : num2, (i6 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? SAFE_AREA_PERCENT : airPlayInsets);
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig config(int widthPixels, int heightPixels, int scalePercent, int horizontalStep, int verticalStep, com.shilapi.xcertplay.airplay.CarPlayClusterDisplay.Content content, java.lang.Integer markerXPercent, java.lang.Integer markerYPercent, com.shilapi.xcertplay.airplay.AirPlayInsets baseSafeArea) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(content, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(baseSafeArea, "baseSafeArea");
        int iFpOpRoundTo8 = fpOpRoundTo8(((double) (kotlin.ranges.RangesKt.coerceIn(scalePercent, 25, 150) * heightPixels)) / 100.0d);
        double d = iFpOpRoundTo8;
        int iFpOpRoundTo9 = fpOpRoundTo8((((double) widthPixels) * d) / ((double) heightPixels));
        int iRound = (int) java.lang.Math.round((((double) WIDTH_PHYSICAL_MM) * d) / ((double) iFpOpRoundTo9));
        return new com.shilapi.xcertplay.airplay.AirPlayDisplayConfig(iFpOpRoundTo9, iFpOpRoundTo8, java.lang.Integer.valueOf(WIDTH_PHYSICAL_MM), java.lang.Integer.valueOf(iRound), 30, 0, null, safeArea(iFpOpRoundTo9, iFpOpRoundTo8, horizontalStep, verticalStep, markerXPercent, markerYPercent, baseSafeArea), true, content.getUrl(), 0, null, 0, null, false, false, 63552, null);
    }

    static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayInsets safeArea$default(com.shilapi.xcertplay.airplay.CarPlayClusterDisplay carPlayClusterDisplay, int i, int i2, int i3, int i4, java.lang.Integer num, java.lang.Integer num2, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets, int i5, java.lang.Object obj) {
        if ((i5 & 16) != 0) {
            num = null;
        }
        if ((i5 & 32) != 0) {
            num2 = null;
        }
        if ((i5 & 64) != 0) {
            airPlayInsets = SAFE_AREA_PERCENT;
        }
        return carPlayClusterDisplay.safeArea(i, i2, i3, i4, num, num2, airPlayInsets);
    }

    private final com.shilapi.xcertplay.airplay.AirPlayInsets safeArea(int width, int height, int horizontalStep, int verticalStep, java.lang.Integer markerXPercent, java.lang.Integer markerYPercent, com.shilapi.xcertplay.airplay.AirPlayInsets baseSafeArea) {
        com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets;
        kotlin.Pair<java.lang.Double, java.lang.Double> pairFpOpMarkerPercent;
        if (markerXPercent != null && markerYPercent != null) {
            airPlayInsets = baseSafeArea;
            pairFpOpMarkerPercent = kotlin.TuplesKt.to(java.lang.Double.valueOf(kotlin.ranges.RangesKt.coerceIn(markerXPercent.intValue(), 5, 95)), java.lang.Double.valueOf(kotlin.ranges.RangesKt.coerceIn(markerYPercent.intValue(), 5, 95)));
        } else {
            airPlayInsets = baseSafeArea;
            pairFpOpMarkerPercent = fpOpMarkerPercent(horizontalStep, verticalStep, airPlayInsets);
        }
        double dDoubleValue = ((java.lang.Number) pairFpOpMarkerPercent.component1()).doubleValue();
        double dDoubleValue2 = ((java.lang.Number) pairFpOpMarkerPercent.component2()).doubleValue();
        double d = 100;
        double d2 = d - dDoubleValue;
        double dMin = java.lang.Math.min(((double) ((100 - airPlayInsets.getLeft()) - airPlayInsets.getRight())) / 2.0d, java.lang.Math.min(dDoubleValue, d2));
        double d3 = d - dDoubleValue2;
        double dMin2 = java.lang.Math.min(((double) ((100 - airPlayInsets.getTop()) - airPlayInsets.getBottom())) / 2.0d, java.lang.Math.min(dDoubleValue2, d3));
        double d4 = height;
        int i = (int) (((dDoubleValue2 - dMin2) * d4) / d);
        int i2 = (int) ((d4 * (d3 - dMin2)) / d);
        double d5 = width;
        return new com.shilapi.xcertplay.airplay.AirPlayInsets(i, i2, (int) (((dDoubleValue - dMin) * d5) / d), (int) ((d5 * (d2 - dMin)) / d));
    }

    private final int fpOpRoundTo8(double d) {
        return kotlin.ranges.RangesKt.coerceAtLeast((int) (java.lang.Math.round(d / ((double) 8)) * ((long) 8)), 8);
    }
}
