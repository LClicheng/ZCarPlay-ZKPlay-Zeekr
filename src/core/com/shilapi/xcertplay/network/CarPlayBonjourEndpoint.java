package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarPlayBonjour.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayBonjourEndpoint;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "serviceName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "host", "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bluetoothId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getServiceName", "()Ljava/lang/String;", "getHost", "getPort", "()I", "getBluetoothId", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlayBonjourEndpoint {
    private final java.lang.String bluetoothId;
    private final java.lang.String host;
    private final int port;
    private final java.lang.String serviceName;

    public static /* synthetic */ com.shilapi.xcertplay.network.CarPlayBonjourEndpoint copy$default(com.shilapi.xcertplay.network.CarPlayBonjourEndpoint carPlayBonjourEndpoint, java.lang.String str, java.lang.String str2, int i, java.lang.String str3, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = carPlayBonjourEndpoint.serviceName;
        }
        if ((i2 & 2) != 0) {
            str2 = carPlayBonjourEndpoint.host;
        }
        if ((i2 & 4) != 0) {
            i = carPlayBonjourEndpoint.port;
        }
        if ((i2 & 8) != 0) {
            str3 = carPlayBonjourEndpoint.bluetoothId;
        }
        return carPlayBonjourEndpoint.copy(str, str2, i, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getServiceName() {
        return this.serviceName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.String getBluetoothId() {
        return this.bluetoothId;
    }

    public final com.shilapi.xcertplay.network.CarPlayBonjourEndpoint copy(java.lang.String serviceName, java.lang.String host, int port, java.lang.String bluetoothId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(host, "host");
        return new com.shilapi.xcertplay.network.CarPlayBonjourEndpoint(serviceName, host, port, bluetoothId);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.network.CarPlayBonjourEndpoint)) {
            return false;
        }
        com.shilapi.xcertplay.network.CarPlayBonjourEndpoint carPlayBonjourEndpoint = (com.shilapi.xcertplay.network.CarPlayBonjourEndpoint) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.serviceName, carPlayBonjourEndpoint.serviceName) && kotlin.jvm.internal.Intrinsics.areEqual(this.host, carPlayBonjourEndpoint.host) && this.port == carPlayBonjourEndpoint.port && kotlin.jvm.internal.Intrinsics.areEqual(this.bluetoothId, carPlayBonjourEndpoint.bluetoothId);
    }

    public int hashCode() {
        int iHashCode = ((((this.serviceName.hashCode() * 31) + this.host.hashCode()) * 31) + java.lang.Integer.hashCode(this.port)) * 31;
        java.lang.String str = this.bluetoothId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public java.lang.String toString() {
        return "CarPlayBonjourEndpoint(serviceName=" + this.serviceName + ", host=" + this.host + ", port=" + this.port + ", bluetoothId=" + this.bluetoothId + ")";
    }

    public CarPlayBonjourEndpoint(java.lang.String str, java.lang.String str2, int i, java.lang.String str3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "serviceName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "host");
        this.serviceName = str;
        this.host = str2;
        this.port = i;
        this.bluetoothId = str3;
    }

    public final java.lang.String getServiceName() {
        return this.serviceName;
    }

    public final java.lang.String getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final java.lang.String fpFetchBtUid() {
        return this.bluetoothId;
    }
}
