package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LocalOnlyHotspotInterfacePolicy.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\f\u001a\u0004\u0018\u00010\n¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotInterfacePolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "select", "Lcom/shilapi/xcertplay/network/LocalOnlyHotspotInterfacePolicy$Candidate;", "candidates", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "previousAddresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "upstreamInterfaces", "configuredBssid", "Candidate", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocalOnlyHotspotInterfacePolicy {
    public static final com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy INSTANCE = new com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy();

    /* JADX INFO: compiled from: LocalOnlyHotspotInterfacePolicy.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/network/LocalOnlyHotspotInterfacePolicy$Candidate;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ipv4", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bssid", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getIpv4", "()Ljava/util/Set;", "getBssid", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Candidate {
        private final java.lang.String bssid;
        private final java.util.Set<java.lang.String> ipv4;
        private final java.lang.String name;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate copy$default(com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate candidate, java.lang.String str, java.util.Set set, java.lang.String str2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = candidate.name;
            }
            if ((i & 2) != 0) {
                set = candidate.ipv4;
            }
            if ((i & 4) != 0) {
                str2 = candidate.bssid;
            }
            return candidate.copy(str, set, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getName() {
            return this.name;
        }

        public final java.util.Set<java.lang.String> component2() {
            return this.ipv4;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getBssid() {
            return this.bssid;
        }

        public final com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate copy(java.lang.String name, java.util.Set<java.lang.String> ipv4, java.lang.String bssid) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ipv4, "ipv4");
            return new com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate(name, ipv4, bssid);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate)) {
                return false;
            }
            com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate candidate = (com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.name, candidate.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.ipv4, candidate.ipv4) && kotlin.jvm.internal.Intrinsics.areEqual(this.bssid, candidate.bssid);
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + this.ipv4.hashCode()) * 31;
            java.lang.String str = this.bssid;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public java.lang.String toString() {
            return "Candidate(name=" + this.name + ", ipv4=" + this.ipv4 + ", bssid=" + this.bssid + ")";
        }

        public Candidate(java.lang.String str, java.util.Set<java.lang.String> set, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "ipv4");
            this.name = str;
            this.ipv4 = set;
            this.bssid = str2;
        }

        public final java.lang.String getBssid() {
            return this.bssid;
        }

        public final java.util.Set<java.lang.String> getIpv4() {
            return this.ipv4;
        }

        public final java.lang.String getName() {
            return this.name;
        }
    }

    private LocalOnlyHotspotInterfacePolicy() {
    }

    public final com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate select(java.util.List<com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate> candidates, java.util.Set<java.lang.String> previousAddresses, java.util.Set<java.lang.String> upstreamInterfaces, java.lang.String configuredBssid) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(candidates, "candidates");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(previousAddresses, "previousAddresses");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(upstreamInterfaces, "upstreamInterfaces");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : candidates) {
            com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate candidate = (com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate) obj;
            if (!upstreamInterfaces.contains(candidate.getName()) && !candidate.getIpv4().isEmpty()) {
                if (new kotlin.text.Regex("(?:ap|wlan|swlan|softap)[0-9]+").matches(candidate.getName())) {
                    arrayList.add(obj);
                }
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (configuredBssid != null) {
            java.lang.Object obj2 = null;
            boolean z = false;
            java.lang.Object obj3 = null;
            for (java.lang.Object obj4 : arrayList2) {
                if (kotlin.text.StringsKt.equals(((com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate) obj4).getBssid(), configuredBssid, true)) {
                    if (z) {
                        return (com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate) obj2;
                    }
                    obj3 = obj4;
                    z = true;
                }
            }
            if (z) {
                obj2 = obj3;
            }
            return (com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate) obj2;
        }
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        for (java.lang.Object obj5 : arrayList2) {
            java.util.Set<java.lang.String> ipv4 = ((com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate) obj5).getIpv4();
            if (!(ipv4 instanceof java.util.Collection) || !ipv4.isEmpty()) {
                java.util.Iterator<T> it = ipv4.iterator();
                while (it.hasNext()) {
                    if (!previousAddresses.contains((java.lang.String) it.next())) {
                        arrayList3.add(obj5);
                        break;
                    }
                }
            }
        }
        return (com.shilapi.xcertplay.network.LocalOnlyHotspotInterfacePolicy.Candidate) kotlin.collections.CollectionsKt.singleOrNull(arrayList3);
    }
}
