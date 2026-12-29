package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlaySession.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayDeviceInfo;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceId", "wifiMac", "model", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDeviceId", "getWifiMac", "getModel", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AirPlayDeviceInfo {
    private final java.lang.String deviceId;
    private final java.lang.String model;
    private final java.lang.String name;
    private final java.lang.String wifiMac;

    public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayDeviceInfo copy$default(com.shilapi.xcertplay.airplay.AirPlayDeviceInfo airPlayDeviceInfo, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = airPlayDeviceInfo.name;
        }
        if ((i & 2) != 0) {
            str2 = airPlayDeviceInfo.deviceId;
        }
        if ((i & 4) != 0) {
            str3 = airPlayDeviceInfo.wifiMac;
        }
        if ((i & 8) != 0) {
            str4 = airPlayDeviceInfo.model;
        }
        return airPlayDeviceInfo.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getWifiMac() {
        return this.wifiMac;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.String getModel() {
        return this.model;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayDeviceInfo copy(java.lang.String name, java.lang.String deviceId, java.lang.String wifiMac, java.lang.String model) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifiMac, "wifiMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(model, "model");
        return new com.shilapi.xcertplay.airplay.AirPlayDeviceInfo(name, deviceId, wifiMac, model);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.AirPlayDeviceInfo)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.AirPlayDeviceInfo airPlayDeviceInfo = (com.shilapi.xcertplay.airplay.AirPlayDeviceInfo) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.name, airPlayDeviceInfo.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.deviceId, airPlayDeviceInfo.deviceId) && kotlin.jvm.internal.Intrinsics.areEqual(this.wifiMac, airPlayDeviceInfo.wifiMac) && kotlin.jvm.internal.Intrinsics.areEqual(this.model, airPlayDeviceInfo.model);
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.wifiMac.hashCode()) * 31) + this.model.hashCode();
    }

    public java.lang.String toString() {
        return "AirPlayDeviceInfo(name=" + this.name + ", deviceId=" + this.deviceId + ", wifiMac=" + this.wifiMac + ", model=" + this.model + ")";
    }

    public AirPlayDeviceInfo(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "deviceId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "wifiMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "model");
        this.name = str;
        this.deviceId = str2;
        this.wifiMac = str3;
        this.model = str4;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final java.lang.String getDeviceId() {
        return this.deviceId;
    }

    public final java.lang.String fpFetchWlanMac() {
        return this.wifiMac;
    }

    public final java.lang.String getModel() {
        return this.model;
    }
}
