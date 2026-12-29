package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayConfig.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b6\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0016\u001a\u00020\r\u0012\b\b\u0002\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0018\u0010\u0019J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010<\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u0010\u0010@\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010'J\t\u0010A\u001a\u00020\rHÆ\u0003J\t\u0010B\u001a\u00020\rHÆ\u0003JÆ\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010DJ\u0013\u0010E\u001a\u00020\r2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u0003HÖ\u0001J\t\u0010H\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b \u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b+\u0010\u001eR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010(\u001a\u0004\b/\u0010'R\u0011\u0010\u0016\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0017\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b2\u00101¨\u0006I"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "widthPixels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "heightPixels", "widthPhysicalMm", "heightPhysicalMm", "fps", "primaryInputDevice", "viewArea", "Lcom/shilapi/xcertplay/airplay/AirPlayInsets;", "safeArea", "safeAreaDrawOutside", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "initialUrl", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "features", "viewAreas", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/AirPlayViewArea;", "initialViewArea", "mainDisplayCornerMasks", "useIphoneCornerMask", "mainDisplayDisableSafeArea", "<init>", "(IILjava/lang/Integer;Ljava/lang/Integer;IILcom/shilapi/xcertplay/airplay/AirPlayInsets;Lcom/shilapi/xcertplay/airplay/AirPlayInsets;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;ILjava/lang/Boolean;ZZ)V", "getWidthPixels", "()I", "getHeightPixels", "getWidthPhysicalMm", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getHeightPhysicalMm", "getFps", "getPrimaryInputDevice", "getViewArea", "()Lcom/shilapi/xcertplay/airplay/AirPlayInsets;", "getSafeArea", "getSafeAreaDrawOutside", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getInitialUrl", "()Ljava/lang/String;", "getFeatures", "getViewAreas", "()Ljava/util/List;", "getInitialViewArea", "getMainDisplayCornerMasks", "getUseIphoneCornerMask", "()Z", "getMainDisplayDisableSafeArea", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(IILjava/lang/Integer;Ljava/lang/Integer;IILcom/shilapi/xcertplay/airplay/AirPlayInsets;Lcom/shilapi/xcertplay/airplay/AirPlayInsets;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;ILjava/lang/Boolean;ZZ)Lcom/shilapi/xcertplay/airplay/AirPlayDisplayConfig;", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AirPlayDisplayConfig {
    private final java.lang.Integer features;
    private final int fps;
    private final java.lang.Integer heightPhysicalMm;
    private final int heightPixels;
    private final java.lang.String initialUrl;
    private final int initialViewArea;
    private final java.lang.Boolean mainDisplayCornerMasks;
    private final boolean mainDisplayDisableSafeArea;
    private final int primaryInputDevice;
    private final com.shilapi.xcertplay.airplay.AirPlayInsets safeArea;
    private final java.lang.Boolean safeAreaDrawOutside;
    private final boolean useIphoneCornerMask;
    private final com.shilapi.xcertplay.airplay.AirPlayInsets viewArea;
    private final java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> viewAreas;
    private final java.lang.Integer widthPhysicalMm;
    private final int widthPixels;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayDisplayConfig copy$default(com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig, int i, int i2, java.lang.Integer num, java.lang.Integer num2, int i3, int i4, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets2, java.lang.Boolean bool, java.lang.String str, java.lang.Integer num3, java.util.List list, int i5, java.lang.Boolean bool2, boolean z, boolean z2, int i6, java.lang.Object obj) {
        int i7 = (i6 & 1) != 0 ? airPlayDisplayConfig.widthPixels : i;
        return airPlayDisplayConfig.copy(i7, (i6 & 2) != 0 ? airPlayDisplayConfig.heightPixels : i2, (i6 & 4) != 0 ? airPlayDisplayConfig.widthPhysicalMm : num, (i6 & 8) != 0 ? airPlayDisplayConfig.heightPhysicalMm : num2, (i6 & 16) != 0 ? airPlayDisplayConfig.fps : i3, (i6 & 32) != 0 ? airPlayDisplayConfig.primaryInputDevice : i4, (i6 & 64) != 0 ? airPlayDisplayConfig.viewArea : airPlayInsets, (i6 & 128) != 0 ? airPlayDisplayConfig.safeArea : airPlayInsets2, (i6 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? airPlayDisplayConfig.safeAreaDrawOutside : bool, (i6 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? airPlayDisplayConfig.initialUrl : str, (i6 & 1024) != 0 ? airPlayDisplayConfig.features : num3, (i6 & 2048) != 0 ? airPlayDisplayConfig.viewAreas : list, (i6 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? airPlayDisplayConfig.initialViewArea : i5, (i6 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) != 0 ? airPlayDisplayConfig.mainDisplayCornerMasks : bool2, (i6 & 16384) != 0 ? airPlayDisplayConfig.useIphoneCornerMask : z, (i6 & 32768) != 0 ? airPlayDisplayConfig.mainDisplayDisableSafeArea : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidthPixels() {
        return this.widthPixels;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final java.lang.String getInitialUrl() {
        return this.initialUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final java.lang.Integer getFeatures() {
        return this.features;
    }

    public final java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> component12() {
        return this.viewAreas;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getInitialViewArea() {
        return this.initialViewArea;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final java.lang.Boolean getMainDisplayCornerMasks() {
        return this.mainDisplayCornerMasks;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getUseIphoneCornerMask() {
        return this.useIphoneCornerMask;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getMainDisplayDisableSafeArea() {
        return this.mainDisplayDisableSafeArea;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeightPixels() {
        return this.heightPixels;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.Integer getWidthPhysicalMm() {
        return this.widthPhysicalMm;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.Integer getHeightPhysicalMm() {
        return this.heightPhysicalMm;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFps() {
        return this.fps;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPrimaryInputDevice() {
        return this.primaryInputDevice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AirPlayInsets getViewArea() {
        return this.viewArea;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AirPlayInsets getSafeArea() {
        return this.safeArea;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final java.lang.Boolean getSafeAreaDrawOutside() {
        return this.safeAreaDrawOutside;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDisplayConfig copy(int widthPixels, int heightPixels, java.lang.Integer widthPhysicalMm, java.lang.Integer heightPhysicalMm, int fps, int primaryInputDevice, com.shilapi.xcertplay.airplay.AirPlayInsets viewArea, com.shilapi.xcertplay.airplay.AirPlayInsets safeArea, java.lang.Boolean safeAreaDrawOutside, java.lang.String initialUrl, java.lang.Integer features, java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> viewAreas, int initialViewArea, java.lang.Boolean mainDisplayCornerMasks, boolean useIphoneCornerMask, boolean mainDisplayDisableSafeArea) {
        return new com.shilapi.xcertplay.airplay.AirPlayDisplayConfig(widthPixels, heightPixels, widthPhysicalMm, heightPhysicalMm, fps, primaryInputDevice, viewArea, safeArea, safeAreaDrawOutside, initialUrl, features, viewAreas, initialViewArea, mainDisplayCornerMasks, useIphoneCornerMask, mainDisplayDisableSafeArea);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.AirPlayDisplayConfig)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.AirPlayDisplayConfig airPlayDisplayConfig = (com.shilapi.xcertplay.airplay.AirPlayDisplayConfig) other;
        return this.widthPixels == airPlayDisplayConfig.widthPixels && this.heightPixels == airPlayDisplayConfig.heightPixels && kotlin.jvm.internal.Intrinsics.areEqual(this.widthPhysicalMm, airPlayDisplayConfig.widthPhysicalMm) && kotlin.jvm.internal.Intrinsics.areEqual(this.heightPhysicalMm, airPlayDisplayConfig.heightPhysicalMm) && this.fps == airPlayDisplayConfig.fps && this.primaryInputDevice == airPlayDisplayConfig.primaryInputDevice && kotlin.jvm.internal.Intrinsics.areEqual(this.viewArea, airPlayDisplayConfig.viewArea) && kotlin.jvm.internal.Intrinsics.areEqual(this.safeArea, airPlayDisplayConfig.safeArea) && kotlin.jvm.internal.Intrinsics.areEqual(this.safeAreaDrawOutside, airPlayDisplayConfig.safeAreaDrawOutside) && kotlin.jvm.internal.Intrinsics.areEqual(this.initialUrl, airPlayDisplayConfig.initialUrl) && kotlin.jvm.internal.Intrinsics.areEqual(this.features, airPlayDisplayConfig.features) && kotlin.jvm.internal.Intrinsics.areEqual(this.viewAreas, airPlayDisplayConfig.viewAreas) && this.initialViewArea == airPlayDisplayConfig.initialViewArea && kotlin.jvm.internal.Intrinsics.areEqual(this.mainDisplayCornerMasks, airPlayDisplayConfig.mainDisplayCornerMasks) && this.useIphoneCornerMask == airPlayDisplayConfig.useIphoneCornerMask && this.mainDisplayDisableSafeArea == airPlayDisplayConfig.mainDisplayDisableSafeArea;
    }

    public int hashCode() {
        int iHashCode = ((java.lang.Integer.hashCode(this.widthPixels) * 31) + java.lang.Integer.hashCode(this.heightPixels)) * 31;
        java.lang.Integer num = this.widthPhysicalMm;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        java.lang.Integer num2 = this.heightPhysicalMm;
        int iHashCode3 = (((((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31) + java.lang.Integer.hashCode(this.fps)) * 31) + java.lang.Integer.hashCode(this.primaryInputDevice)) * 31;
        com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets = this.viewArea;
        int iHashCode4 = (iHashCode3 + (airPlayInsets == null ? 0 : airPlayInsets.hashCode())) * 31;
        com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets2 = this.safeArea;
        int iHashCode5 = (iHashCode4 + (airPlayInsets2 == null ? 0 : airPlayInsets2.hashCode())) * 31;
        java.lang.Boolean bool = this.safeAreaDrawOutside;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        java.lang.String str = this.initialUrl;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        java.lang.Integer num3 = this.features;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> list = this.viewAreas;
        int iHashCode9 = (((iHashCode8 + (list == null ? 0 : list.hashCode())) * 31) + java.lang.Integer.hashCode(this.initialViewArea)) * 31;
        java.lang.Boolean bool2 = this.mainDisplayCornerMasks;
        return ((((iHashCode9 + (bool2 != null ? bool2.hashCode() : 0)) * 31) + java.lang.Boolean.hashCode(this.useIphoneCornerMask)) * 31) + java.lang.Boolean.hashCode(this.mainDisplayDisableSafeArea);
    }

    public java.lang.String toString() {
        return "AirPlayDisplayConfig(widthPixels=" + this.widthPixels + ", heightPixels=" + this.heightPixels + ", widthPhysicalMm=" + this.widthPhysicalMm + ", heightPhysicalMm=" + this.heightPhysicalMm + ", fps=" + this.fps + ", primaryInputDevice=" + this.primaryInputDevice + ", viewArea=" + this.viewArea + ", safeArea=" + this.safeArea + ", safeAreaDrawOutside=" + this.safeAreaDrawOutside + ", initialUrl=" + this.initialUrl + ", features=" + this.features + ", viewAreas=" + this.viewAreas + ", initialViewArea=" + this.initialViewArea + ", mainDisplayCornerMasks=" + this.mainDisplayCornerMasks + ", useIphoneCornerMask=" + this.useIphoneCornerMask + ", mainDisplayDisableSafeArea=" + this.mainDisplayDisableSafeArea + ")";
    }

    public AirPlayDisplayConfig(int i, int i2, java.lang.Integer num, java.lang.Integer num2, int i3, int i4, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets2, java.lang.Boolean bool, java.lang.String str, java.lang.Integer num3, java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> list, int i5, java.lang.Boolean bool2, boolean z, boolean z2) {
        this.widthPixels = i;
        this.heightPixels = i2;
        this.widthPhysicalMm = num;
        this.heightPhysicalMm = num2;
        this.fps = i3;
        this.primaryInputDevice = i4;
        this.viewArea = airPlayInsets;
        this.safeArea = airPlayInsets2;
        this.safeAreaDrawOutside = bool;
        this.initialUrl = str;
        this.features = num3;
        this.viewAreas = list;
        this.initialViewArea = i5;
        this.mainDisplayCornerMasks = bool2;
        this.useIphoneCornerMask = z;
        this.mainDisplayDisableSafeArea = z2;
    }

    public final int fpFetchSpanPixels() {
        return this.widthPixels;
    }

    public final int fpFetchTallPixels() {
        return this.heightPixels;
    }

    public final java.lang.Integer fpFetchSpanPhysicalMm() {
        return this.widthPhysicalMm;
    }

    public final java.lang.Integer fpFetchTallPhysicalMm() {
        return this.heightPhysicalMm;
    }

    public final int fpFetchFps() {
        return this.fps;
    }

    public final int fpFetchMainInNode() {
        return this.primaryInputDevice;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayInsets fpFetchWidgetArea() {
        return this.viewArea;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayInsets fpFetchGuardedArea() {
        return this.safeArea;
    }

    public final java.lang.Boolean fpFetchGuardedAreaSketchOutside() {
        return this.safeAreaDrawOutside;
    }

    public final java.lang.String fpFetchInitialUri() {
        return this.initialUrl;
    }

    public final java.lang.Integer getFeatures() {
        return this.features;
    }

    public final java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> fpFetchWidgetAreas() {
        return this.viewAreas;
    }

    public final int fpFetchInitialWidgetArea() {
        return this.initialViewArea;
    }

    public final java.lang.Boolean fpFetchMainPanelCornerMasks() {
        return this.mainDisplayCornerMasks;
    }

    public final boolean fpFetchUseHandsetCornerMask() {
        return this.useIphoneCornerMask;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AirPlayDisplayConfig(int i, int i2, java.lang.Integer num, java.lang.Integer num2, int i3, int i4, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets, com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets2, java.lang.Boolean bool, java.lang.String str, java.lang.Integer num3, java.util.List list, int i5, java.lang.Boolean bool2, boolean z, boolean z2, int i6, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        java.lang.Integer num4 = (i6 & 4) != 0 ? null : num;
        java.lang.Integer num5 = (i6 & 8) != 0 ? null : num2;
        int i7 = (i6 & 16) != 0 ? 60 : i3;
        int i8 = (i6 & 32) != 0 ? 1 : i4;
        com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets3 = (i6 & 64) != 0 ? null : airPlayInsets;
        com.shilapi.xcertplay.airplay.AirPlayInsets airPlayInsets4 = (i6 & 128) != 0 ? null : airPlayInsets2;
        java.lang.Boolean bool3 = (i6 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? null : bool;
        java.lang.String str2 = (i6 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? null : str;
        java.lang.Integer num6 = (i6 & 1024) != 0 ? null : num3;
        java.util.List list2 = (i6 & 2048) != 0 ? null : list;
        int i9 = (i6 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? 0 : i5;
        java.lang.Boolean bool4 = (i6 & com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES) == 0 ? bool2 : null;
        this(i, i2, num4, num5, i7, i8, airPlayInsets3, airPlayInsets4, bool3, str2, num6, list2, i9, bool4, (i6 & 16384) != 0 ? false : z, (i6 & 32768) != 0 ? kotlin.jvm.internal.Intrinsics.areEqual(bool4, true) : z2);
    }

    public final boolean fpFetchMainPanelSuspendGuardedArea() {
        return this.mainDisplayDisableSafeArea;
    }
}
