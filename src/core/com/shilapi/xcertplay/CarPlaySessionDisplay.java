package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\"J\t\u00105\u001a\u00020\u0007HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u0010\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010&J\u000b\u00108\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J¤\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020\u00072\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\u0003HÖ\u0001J\t\u0010?\u001a\u00020@HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010'\u001a\u0004\b%\u0010&R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010'\u001a\u0004\b(\u0010&R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001b¨\u0006A"}, d2 = {"Lcom/shilapi/xcertplay/CarPlaySessionDisplay;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "rotation", "hideTopBar", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hideBottomBar", "windowWidth", "windowHeight", "viewAreas", "Lcom/shilapi/xcertplay/CarPlayViewAreas;", "statusBarShown", "multiWindow", "widthPhysicalMm", "heightPhysicalMm", "safeArea", "Lcom/shilapi/xcertplay/airplay/AirPlayInsets;", "wireless", "<init>", "(IIIZZIILcom/shilapi/xcertplay/CarPlayViewAreas;Ljava/lang/Boolean;ZLjava/lang/Integer;Ljava/lang/Integer;Lcom/shilapi/xcertplay/airplay/AirPlayInsets;Z)V", "getWidth", "()I", "getHeight", "getRotation", "getHideTopBar", "()Z", "getHideBottomBar", "getWindowWidth", "getWindowHeight", "getViewAreas", "()Lcom/shilapi/xcertplay/CarPlayViewAreas;", "getStatusBarShown", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMultiWindow", "getWidthPhysicalMm", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeightPhysicalMm", "getSafeArea", "()Lcom/shilapi/xcertplay/airplay/AirPlayInsets;", "getWireless", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(IIIZZIILcom/shilapi/xcertplay/CarPlayViewAreas;Ljava/lang/Boolean;ZLjava/lang/Integer;Ljava/lang/Integer;Lcom/shilapi/xcertplay/airplay/AirPlayInsets;Z)Lcom/shilapi/xcertplay/CarPlaySessionDisplay;", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlaySessionDisplay {
    private final int height;
    private final java.lang.Integer heightPhysicalMm;
    private final boolean hideBottomBar;
    private final boolean hideTopBar;
    private final boolean multiWindow;
    private final int rotation;
    private final com.shilapi.xcertplay.airplay.AirPlayInsets safeArea;
    private final java.lang.Boolean statusBarShown;
    private final com.shilapi.xcertplay.CarPlayViewAreas viewAreas;
    private final int width;
    private final java.lang.Integer widthPhysicalMm;
    private final int windowHeight;
    private final int windowWidth;
    private final boolean wireless;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getMultiWindow() {
        return this.multiWindow;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final java.lang.Integer getWidthPhysicalMm() {
        return this.widthPhysicalMm;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final java.lang.Integer getHeightPhysicalMm() {
        return this.heightPhysicalMm;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AirPlayInsets getSafeArea() {
        return this.safeArea;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getWireless() {
        return this.wireless;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRotation() {
        return this.rotation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getHideTopBar() {
        return this.hideTopBar;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getHideBottomBar() {
        return this.hideBottomBar;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getWindowWidth() {
        return this.windowWidth;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getWindowHeight() {
        return this.windowHeight;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final com.shilapi.xcertplay.CarPlayViewAreas getViewAreas() {
        return this.viewAreas;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final java.lang.Boolean getStatusBarShown() {
        return this.statusBarShown;
    }

    public final com.shilapi.xcertplay.CarPlaySessionDisplay copy(int width, int height, int rotation, boolean hideTopBar, boolean hideBottomBar, int windowWidth, int windowHeight, com.shilapi.xcertplay.CarPlayViewAreas viewAreas, java.lang.Boolean statusBarShown, boolean multiWindow, java.lang.Integer widthPhysicalMm, java.lang.Integer heightPhysicalMm, com.shilapi.xcertplay.airplay.AirPlayInsets safeArea, boolean wireless) {
        return new com.shilapi.xcertplay.CarPlaySessionDisplay(width, height, rotation, hideTopBar, hideBottomBar, windowWidth, windowHeight, viewAreas, statusBarShown, multiWindow, widthPhysicalMm, heightPhysicalMm, safeArea, wireless);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.CarPlaySessionDisplay)) {
            return false;
        }
        com.shilapi.xcertplay.CarPlaySessionDisplay carPlaySessionDisplay = (com.shilapi.xcertplay.CarPlaySessionDisplay) other;
        return this.width == carPlaySessionDisplay.width && this.height == carPlaySessionDisplay.height && this.rotation == carPlaySessionDisplay.rotation && this.hideTopBar == carPlaySessionDisplay.hideTopBar && this.hideBottomBar == carPlaySessionDisplay.hideBottomBar && this.windowWidth == carPlaySessionDisplay.windowWidth && this.windowHeight == carPlaySessionDisplay.windowHeight && kotlin.jvm.internal.Intrinsics.areEqual(this.viewAreas, carPlaySessionDisplay.viewAreas) && kotlin.jvm.internal.Intrinsics.areEqual(this.statusBarShown, carPlaySessionDisplay.statusBarShown) && this.multiWindow == carPlaySessionDisplay.multiWindow && kotlin.jvm.internal.Intrinsics.areEqual(this.widthPhysicalMm, carPlaySessionDisplay.widthPhysicalMm) && kotlin.jvm.internal.Intrinsics.areEqual(this.heightPhysicalMm, carPlaySessionDisplay.heightPhysicalMm) && kotlin.jvm.internal.Intrinsics.areEqual(this.safeArea, carPlaySessionDisplay.safeArea) && this.wireless == carPlaySessionDisplay.wireless;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((java.lang.Integer.hashCode(this.width) * 31) + java.lang.Integer.hashCode(this.height)) * 31) + java.lang.Integer.hashCode(this.rotation)) * 31) + java.lang.Boolean.hashCode(this.hideTopBar)) * 31) + java.lang.Boolean.hashCode(this.hideBottomBar)) * 31) + java.lang.Integer.hashCode(this.windowWidth)) * 31) + java.lang.Integer.hashCode(this.windowHeight)) * 31;
        com.shilapi.xcertplay.CarPlayViewAreas carPlayViewAreas = this.viewAreas;
        int iHashCode2 = (iHashCode + (carPlayViewAreas == null ? 0 : carPlayViewAreas.hashCode())) * 31;
        java.lang.Boolean bool = this.statusBarShown;
        int iHashCode3 = (((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + java.lang.Boolean.hashCode(this.multiWindow)) * 31;
        java.lang.Integer num = this.widthPhysicalMm;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.Integer num2 = this.heightPhysicalMm;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets = this.safeArea;
        return ((iHashCode5 + (airPlayInsets != null ? airPlayInsets.hashCode() : 0)) * 31) + java.lang.Boolean.hashCode(this.wireless);
    }

    public java.lang.String toString() {
        return "CarPlaySessionDisplay(width=" + this.width + ", height=" + this.height + ", rotation=" + this.rotation + ", hideTopBar=" + this.hideTopBar + ", hideBottomBar=" + this.hideBottomBar + ", windowWidth=" + this.windowWidth + ", windowHeight=" + this.windowHeight + ", viewAreas=" + this.viewAreas + ", statusBarShown=" + this.statusBarShown + ", multiWindow=" + this.multiWindow + ", widthPhysicalMm=" + this.widthPhysicalMm + ", heightPhysicalMm=" + this.heightPhysicalMm + ", safeArea=" + this.safeArea + ", wireless=" + this.wireless + ")";
    }

    public CarPlaySessionDisplay(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5, com.shilapi.xcertplay.CarPlayViewAreas carPlayViewAreas, java.lang.Boolean bool, boolean z3, java.lang.Integer num, java.lang.Integer num2, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets, boolean z4) {
        this.width = i;
        this.height = i2;
        this.rotation = i3;
        this.hideTopBar = z;
        this.hideBottomBar = z2;
        this.windowWidth = i4;
        this.windowHeight = i5;
        this.viewAreas = carPlayViewAreas;
        this.statusBarShown = bool;
        this.multiWindow = z3;
        this.widthPhysicalMm = num;
        this.heightPhysicalMm = num2;
        this.safeArea = airPlayInsets;
        this.wireless = z4;
    }

    public /* synthetic */ CarPlaySessionDisplay(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5, com.shilapi.xcertplay.CarPlayViewAreas carPlayViewAreas, java.lang.Boolean bool, boolean z3, java.lang.Integer num, java.lang.Integer num2, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets, boolean z4, int i6, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, z, z2, i4, i5, (i6 & 128) != 0 ? null : carPlayViewAreas, (i6 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? null : bool, (i6 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? false : z3, (i6 & 1024) != 0 ? null : num, (i6 & 2048) != 0 ? null : num2, (i6 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? null : airPlayInsets, (i6 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? false : z4);
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getRotation() {
        return this.rotation;
    }

    public final boolean fpFetchConcealTopStrip() {
        return this.hideTopBar;
    }

    public final boolean fpFetchConcealBottomStrip() {
        return this.hideBottomBar;
    }

    public final int fpFetchViewportSpan() {
        return this.windowWidth;
    }

    public final int fpFetchViewportTall() {
        return this.windowHeight;
    }

    public final com.shilapi.xcertplay.CarPlayViewAreas fpFetchWidgetAreas() {
        return this.viewAreas;
    }

    public final java.lang.Boolean fpFetchStateStripShown() {
        return this.statusBarShown;
    }

    public final boolean fpFetchMultiViewport() {
        return this.multiWindow;
    }

    public final java.lang.Integer fpFetchSpanPhysicalMm() {
        return this.widthPhysicalMm;
    }

    public final java.lang.Integer fpFetchTallPhysicalMm() {
        return this.heightPhysicalMm;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayInsets fpFetchGuardedArea() {
        return this.safeArea;
    }

    public final boolean fpFetchRadio() {
        return this.wireless;
    }
}
