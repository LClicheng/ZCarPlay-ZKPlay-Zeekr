package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: ManualHotspotReadiness.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BU\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019Jd\u0010!\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\u000b2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotNetworkSnapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "interfaces", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/network/HotspotInterfaceSnapshot;", "apInterfaces", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifiUpstreams", "defaultInterface", "consistent", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "apEnabled", "<init>", "(Ljava/util/List;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;ZLjava/lang/Boolean;)V", "getInterfaces", "()Ljava/util/List;", "getApInterfaces", "()Ljava/util/Set;", "getWifiUpstreams", "getDefaultInterface", "()Ljava/lang/String;", "getConsistent", "()Z", "getApEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;ZLjava/lang/Boolean;)Lcom/shilapi/xcertplay/network/HotspotNetworkSnapshot;", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HotspotNetworkSnapshot {
    private final java.lang.Boolean apEnabled;
    private final java.util.Set<java.lang.String> apInterfaces;
    private final boolean consistent;
    private final java.lang.String defaultInterface;
    private final java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> interfaces;
    private final java.util.Set<java.lang.String> wifiUpstreams;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.network.HotspotNetworkSnapshot copy$default(com.shilapi.xcertplay.network.HotspotNetworkSnapshot hotspotNetworkSnapshot, java.util.List list, java.util.Set set, java.util.Set set2, java.lang.String str, boolean z, java.lang.Boolean bool, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            list = hotspotNetworkSnapshot.interfaces;
        }
        if ((i & 2) != 0) {
            set = hotspotNetworkSnapshot.apInterfaces;
        }
        if ((i & 4) != 0) {
            set2 = hotspotNetworkSnapshot.wifiUpstreams;
        }
        if ((i & 8) != 0) {
            str = hotspotNetworkSnapshot.defaultInterface;
        }
        if ((i & 16) != 0) {
            z = hotspotNetworkSnapshot.consistent;
        }
        if ((i & 32) != 0) {
            bool = hotspotNetworkSnapshot.apEnabled;
        }
        boolean z2 = z;
        java.lang.Boolean bool2 = bool;
        return hotspotNetworkSnapshot.copy(list, set, set2, str, z2, bool2);
    }

    public final java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> component1() {
        return this.interfaces;
    }

    public final java.util.Set<java.lang.String> component2() {
        return this.apInterfaces;
    }

    public final java.util.Set<java.lang.String> component3() {
        return this.wifiUpstreams;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.String getDefaultInterface() {
        return this.defaultInterface;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getConsistent() {
        return this.consistent;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final java.lang.Boolean getApEnabled() {
        return this.apEnabled;
    }

    public final com.shilapi.xcertplay.network.HotspotNetworkSnapshot copy(java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> interfaces, java.util.Set<java.lang.String> apInterfaces, java.util.Set<java.lang.String> wifiUpstreams, java.lang.String defaultInterface, boolean consistent, java.lang.Boolean apEnabled) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(interfaces, "interfaces");
        return new com.shilapi.xcertplay.network.HotspotNetworkSnapshot(interfaces, apInterfaces, wifiUpstreams, defaultInterface, consistent, apEnabled);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.network.HotspotNetworkSnapshot)) {
            return false;
        }
        com.shilapi.xcertplay.network.HotspotNetworkSnapshot hotspotNetworkSnapshot = (com.shilapi.xcertplay.network.HotspotNetworkSnapshot) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.interfaces, hotspotNetworkSnapshot.interfaces) && kotlin.jvm.internal.Intrinsics.areEqual(this.apInterfaces, hotspotNetworkSnapshot.apInterfaces) && kotlin.jvm.internal.Intrinsics.areEqual(this.wifiUpstreams, hotspotNetworkSnapshot.wifiUpstreams) && kotlin.jvm.internal.Intrinsics.areEqual(this.defaultInterface, hotspotNetworkSnapshot.defaultInterface) && this.consistent == hotspotNetworkSnapshot.consistent && kotlin.jvm.internal.Intrinsics.areEqual(this.apEnabled, hotspotNetworkSnapshot.apEnabled);
    }

    public int hashCode() {
        int iHashCode = this.interfaces.hashCode() * 31;
        java.util.Set<java.lang.String> set = this.apInterfaces;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        java.util.Set<java.lang.String> set2 = this.wifiUpstreams;
        int iHashCode3 = (iHashCode2 + (set2 == null ? 0 : set2.hashCode())) * 31;
        java.lang.String str = this.defaultInterface;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + java.lang.Boolean.hashCode(this.consistent)) * 31;
        java.lang.Boolean bool = this.apEnabled;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "HotspotNetworkSnapshot(interfaces=" + this.interfaces + ", apInterfaces=" + this.apInterfaces + ", wifiUpstreams=" + this.wifiUpstreams + ", defaultInterface=" + this.defaultInterface + ", consistent=" + this.consistent + ", apEnabled=" + this.apEnabled + ")";
    }

    public HotspotNetworkSnapshot(java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> list, java.util.Set<java.lang.String> set, java.util.Set<java.lang.String> set2, java.lang.String str, boolean z, java.lang.Boolean bool) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "interfaces");
        this.interfaces = list;
        this.apInterfaces = set;
        this.wifiUpstreams = set2;
        this.defaultInterface = str;
        this.consistent = z;
        this.apEnabled = bool;
    }

    public final java.util.List<com.shilapi.xcertplay.network.HotspotInterfaceSnapshot> getInterfaces() {
        return this.interfaces;
    }

    public final java.util.Set<java.lang.String> fpFetchApInterfaces() {
        return this.apInterfaces;
    }

    public final java.util.Set<java.lang.String> fpFetchWlanUpstreams() {
        return this.wifiUpstreams;
    }

    public final java.lang.String fpFetchBaseInterface() {
        return this.defaultInterface;
    }

    public final boolean fpFetchConsistent() {
        return this.consistent;
    }

    public /* synthetic */ HotspotNetworkSnapshot(java.util.List list, java.util.Set set, java.util.Set set2, java.lang.String str, boolean z, java.lang.Boolean bool, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(list, set, set2, str, (i & 16) != 0 ? true : z, (i & 32) != 0 ? true : bool);
    }

    public final java.lang.Boolean fpFetchApEnabled() {
        return this.apEnabled;
    }
}
