package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ManualHotspotReadiness.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0000J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotSelection;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address", "Ljava/net/InetAddress;", "<init>", "(Ljava/lang/String;ILjava/net/InetAddress;)V", "getName", "()Ljava/lang/String;", "getIndex", "()I", "getAddress", "()Ljava/net/InetAddress;", "sameAddress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "component1", "component2", "component3", "copy", "equals", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HotspotSelection {
    private final java.net.InetAddress address;
    private final int index;
    private final java.lang.String name;

    public static /* synthetic */ com.shilapi.xcertplay.network.HotspotSelection copy$default(com.shilapi.xcertplay.network.HotspotSelection hotspotSelection, java.lang.String str, int i, java.net.InetAddress inetAddress, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = hotspotSelection.name;
        }
        if ((i2 & 2) != 0) {
            i = hotspotSelection.index;
        }
        if ((i2 & 4) != 0) {
            inetAddress = hotspotSelection.address;
        }
        return hotspotSelection.copy(str, i, inetAddress);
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
    public final java.net.InetAddress getAddress() {
        return this.address;
    }

    public final com.shilapi.xcertplay.network.HotspotSelection copy(java.lang.String name, int index, java.net.InetAddress address) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
        return new com.shilapi.xcertplay.network.HotspotSelection(name, index, address);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.network.HotspotSelection)) {
            return false;
        }
        com.shilapi.xcertplay.network.HotspotSelection hotspotSelection = (com.shilapi.xcertplay.network.HotspotSelection) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.name, hotspotSelection.name) && this.index == hotspotSelection.index && kotlin.jvm.internal.Intrinsics.areEqual(this.address, hotspotSelection.address);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + java.lang.Integer.hashCode(this.index)) * 31) + this.address.hashCode();
    }

    public java.lang.String toString() {
        return "HotspotSelection(name=" + this.name + ", index=" + this.index + ", address=" + this.address + ")";
    }

    public HotspotSelection(java.lang.String str, int i, java.net.InetAddress inetAddress) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "address");
        this.name = str;
        this.index = i;
        this.address = inetAddress;
    }

    public final java.net.InetAddress getAddress() {
        return this.address;
    }

    public final int getIndex() {
        return this.index;
    }

    public final java.lang.String getName() {
        return this.name;
    }

    public final boolean fpSameAddr(com.shilapi.xcertplay.network.HotspotSelection hotspotSelection) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hotspotSelection, "other");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.name, hotspotSelection.name) || this.index != hotspotSelection.index || !java.util.Arrays.equals(this.address.getAddress(), hotspotSelection.address.getAddress())) {
            return false;
        }
        java.net.InetAddress inetAddress = this.address;
        java.net.Inet6Address inet6Address = inetAddress instanceof java.net.Inet6Address ? (java.net.Inet6Address) inetAddress : null;
        java.lang.Integer numValueOf = inet6Address != null ? java.lang.Integer.valueOf(inet6Address.getScopeId()) : null;
        java.net.InetAddress inetAddress2 = hotspotSelection.address;
        java.net.Inet6Address inet6Address2 = inetAddress2 instanceof java.net.Inet6Address ? (java.net.Inet6Address) inetAddress2 : null;
        return kotlin.jvm.internal.Intrinsics.areEqual(numValueOf, inet6Address2 != null ? java.lang.Integer.valueOf(inet6Address2.getScopeId()) : null);
    }
}
