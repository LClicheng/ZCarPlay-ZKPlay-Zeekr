package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotJoinElement.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinElement;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "apple5Ghz", "Lcom/shilapi/xcertplay/network/HotspotJoinElement$Element;", "getApple5Ghz", "()Lcom/shilapi/xcertplay/network/HotspotJoinElement$Element;", "merge", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "api", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bands", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "existing", "Element", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinElement {
    public static final com.shilapi.xcertplay.network.HotspotJoinElement INSTANCE = new com.shilapi.xcertplay.network.HotspotJoinElement();
    private static final com.shilapi.xcertplay.network.HotspotJoinElement.Element apple5Ghz = new com.shilapi.xcertplay.network.HotspotJoinElement.Element(221, 0, "00a0400000020021");

    /* JADX INFO: compiled from: HotspotJoinElement.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinElement$Element;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "idExt", "payload", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(IILjava/lang/String;)V", "getId", "()I", "getIdExt", "getPayload", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Element {
        private final int id;
        private final int idExt;
        private final java.lang.String payload;

        public static /* synthetic */ com.shilapi.xcertplay.network.HotspotJoinElement.Element copy$default(com.shilapi.xcertplay.network.HotspotJoinElement.Element element, int i, int i2, java.lang.String str, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                i = element.id;
            }
            if ((i3 & 2) != 0) {
                i2 = element.idExt;
            }
            if ((i3 & 4) != 0) {
                str = element.payload;
            }
            return element.copy(i, i2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getIdExt() {
            return this.idExt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getPayload() {
            return this.payload;
        }

        public final com.shilapi.xcertplay.network.HotspotJoinElement.Element copy(int id, int idExt, java.lang.String payload) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
            return new com.shilapi.xcertplay.network.HotspotJoinElement.Element(id, idExt, payload);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.HotspotJoinElement.Element)) {
                return false;
            }
            com.shilapi.xcertplay.network.HotspotJoinElement.Element element = (com.shilapi.xcertplay.network.HotspotJoinElement.Element) other;
            return this.id == element.id && this.idExt == element.idExt && kotlin.jvm.internal.Intrinsics.areEqual(this.payload, element.payload);
        }

        public int hashCode() {
            return (((java.lang.Integer.hashCode(this.id) * 31) + java.lang.Integer.hashCode(this.idExt)) * 31) + this.payload.hashCode();
        }

        public java.lang.String toString() {
            return "Element(id=" + this.id + ", idExt=" + this.idExt + ", payload=" + this.payload + ")";
        }

        public Element(int i, int i2, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "payload");
            this.id = i;
            this.idExt = i2;
            this.payload = str;
        }

        public final int getId() {
            return this.id;
        }

        public final int getIdExt() {
            return this.idExt;
        }

        public final java.lang.String getPayload() {
            return this.payload;
        }
    }

    private HotspotJoinElement() {
    }

    public final com.shilapi.xcertplay.network.HotspotJoinElement.Element fpFetchApple5Ghz() {
        return apple5Ghz;
    }

    public final java.util.List<com.shilapi.xcertplay.network.HotspotJoinElement.Element> merge(int api, int[] bands, java.util.List<com.shilapi.xcertplay.network.HotspotJoinElement.Element> existing) {
        int length;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bands, "bands");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(existing, "existing");
        if (api >= 33 && java.util.Arrays.equals(bands, new int[]{2})) {
            java.util.List<com.shilapi.xcertplay.network.HotspotJoinElement.Element> list = existing;
            if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
                for (com.shilapi.xcertplay.network.HotspotJoinElement.Element element : list) {
                    if (element.getId() == 221 && element.getIdExt() == 0 && 6 <= (length = element.getPayload().length()) && length < 511 && element.getPayload().length() % 2 == 0) {
                        if (!new kotlin.text.Regex("[0-9a-f]+").matches(element.getPayload())) {
                        }
                    }
                    return null;
                }
            }
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : list) {
                if (kotlin.text.StringsKt.startsWith$default(((com.shilapi.xcertplay.network.HotspotJoinElement.Element) obj).getPayload(), "00a04000", false, 2, (java.lang.Object) null)) {
                    arrayList.add(obj);
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            if (arrayList2.size() <= 1) {
                java.util.ArrayList arrayList3 = arrayList2;
                if (!(arrayList3 instanceof java.util.Collection) || !arrayList3.isEmpty()) {
                    java.util.Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual((com.shilapi.xcertplay.network.HotspotJoinElement.Element) it.next(), apple5Ghz)) {
                        }
                    }
                }
                com.shilapi.xcertplay.network.HotspotJoinElement.Element element2 = apple5Ghz;
                return existing.contains(element2) ? existing : kotlin.collections.CollectionsKt.plus(existing, element2);
            }
        }
        return null;
    }
}
