package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ManualHotspotReadiness.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotInterfaceSnapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "up", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "addresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/net/InetAddress;", "wireless", "<init>", "(Ljava/lang/String;IZLjava/util/List;Z)V", "getName", "()Ljava/lang/String;", "getIndex", "()I", "getUp", "()Z", "getAddresses", "()Ljava/util/List;", "getWireless", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HotspotInterfaceSnapshot {
    private final java.util.List<java.net.InetAddress> addresses;
    private final int index;
    private final java.lang.String name;
    private final boolean up;
    private final boolean wireless;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.network.HotspotInterfaceSnapshot copy$default(com.shilapi.xcertplay.network.HotspotInterfaceSnapshot hotspotInterfaceSnapshot, java.lang.String str, int i, boolean z, java.util.List list, boolean z2, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = hotspotInterfaceSnapshot.name;
        }
        if ((i2 & 2) != 0) {
            i = hotspotInterfaceSnapshot.index;
        }
        if ((i2 & 4) != 0) {
            z = hotspotInterfaceSnapshot.up;
        }
        if ((i2 & 8) != 0) {
            list = hotspotInterfaceSnapshot.addresses;
        }
        if ((i2 & 16) != 0) {
            z2 = hotspotInterfaceSnapshot.wireless;
        }
        boolean z3 = z2;
        boolean z4 = z;
        return hotspotInterfaceSnapshot.copy(str, i, z4, list, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUp() {
        return this.up;
    }

    public final java.util.List<java.net.InetAddress> component4() {
        return this.addresses;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getWireless() {
        return this.wireless;
    }

    public final com.shilapi.xcertplay.network.HotspotInterfaceSnapshot copy(java.lang.String name, int index, boolean up, java.util.List<? extends java.net.InetAddress> addresses, boolean wireless) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(addresses, "addresses");
        return new com.shilapi.xcertplay.network.HotspotInterfaceSnapshot(name, index, up, addresses, wireless);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.network.HotspotInterfaceSnapshot)) {
            return false;
        }
        com.shilapi.xcertplay.network.HotspotInterfaceSnapshot hotspotInterfaceSnapshot = (com.shilapi.xcertplay.network.HotspotInterfaceSnapshot) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.name, hotspotInterfaceSnapshot.name) && this.index == hotspotInterfaceSnapshot.index && this.up == hotspotInterfaceSnapshot.up && kotlin.jvm.internal.Intrinsics.areEqual(this.addresses, hotspotInterfaceSnapshot.addresses) && this.wireless == hotspotInterfaceSnapshot.wireless;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + java.lang.Integer.hashCode(this.index)) * 31) + java.lang.Boolean.hashCode(this.up)) * 31) + this.addresses.hashCode()) * 31) + java.lang.Boolean.hashCode(this.wireless);
    }

    public java.lang.String toString() {
        return "HotspotInterfaceSnapshot(name=" + this.name + ", index=" + this.index + ", up=" + this.up + ", addresses=" + this.addresses + ", wireless=" + this.wireless + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotspotInterfaceSnapshot(java.lang.String str, int i, boolean z, java.util.List<? extends java.net.InetAddress> list, boolean z2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "addresses");
        this.name = str;
        this.index = i;
        this.up = z;
        this.addresses = list;
        this.wireless = z2;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final int getIndex() {
        return this.index;
    }

    public final boolean fpFetchUp() {
        return this.up;
    }

    public final java.util.List<java.net.InetAddress> getAddresses() {
        return this.addresses;
    }

    public final boolean fpFetchRadio() {
        return this.wireless;
    }
}
