package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: BufferedAacFormats.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\rJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0005J\u001c\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0005R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAacFormats;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "entries", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/BufferedAacFormats$Entry;", "fromIndex", "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/Integer;)Lcom/shilapi/xcertplay/airplay/BufferedAacFormats$Entry;", "fromBits", "bits", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fromSsrc", "ssrc", "containsMultichannelBits", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "multichannelIndices", "channels", "outputMask", "stereoRate", "Entry", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BufferedAacFormats {
    public static final com.shilapi.xcertplay.airplay.BufferedAacFormats INSTANCE = new com.shilapi.xcertplay.airplay.BufferedAacFormats();
    private static final java.util.List<com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry> entries = kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry[]{new com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry(22, 44100, 2), new com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry(23, 48000, 2), new com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry(39, 48000, 6), new com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry(40, 48000, 8)});

    /* JADX INFO: compiled from: BufferedAacFormats.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAacFormats$Entry;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sampleRate", "channels", "<init>", "(III)V", "getIndex", "()I", "getSampleRate", "getChannels", "bits", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getBits", "()J", "ssrc", "getSsrc", "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Entry {
        private final int channels;
        private final int index;
        private final int sampleRate;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry copy$default(com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entry, int i, int i2, int i3, int i4, java.lang.Object obj) {
            if ((i4 & 1) != 0) {
                i = entry.index;
            }
            if ((i4 & 2) != 0) {
                i2 = entry.sampleRate;
            }
            if ((i4 & 4) != 0) {
                i3 = entry.channels;
            }
            return entry.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSampleRate() {
            return this.sampleRate;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getChannels() {
            return this.channels;
        }

        public final com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry copy(int index, int sampleRate, int channels) {
            return new com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry(index, sampleRate, channels);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entry = (com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) other;
            return this.index == entry.index && this.sampleRate == entry.sampleRate && this.channels == entry.channels;
        }

        public int hashCode() {
            return (((java.lang.Integer.hashCode(this.index) * 31) + java.lang.Integer.hashCode(this.sampleRate)) * 31) + java.lang.Integer.hashCode(this.channels);
        }

        public java.lang.String toString() {
            return "Entry(index=" + this.index + ", sampleRate=" + this.sampleRate + ", channels=" + this.channels + ")";
        }

        public Entry(int i, int i2, int i3) {
            this.index = i;
            this.sampleRate = i2;
            this.channels = i3;
        }

        public final int getChannels() {
            return this.channels;
        }

        public final int getIndex() {
            return this.index;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }

        public final long getBits() {
            return 1 << this.index;
        }

        public final long fpFetchSsrc() {
            return ((long) this.index) << 24;
        }

        public final com.shilapi.xcertplay.airplay.AudioFormat format() {
            return new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.AAC_LC, this.sampleRate, this.channels, 103, "media", 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null);
        }
    }

    private BufferedAacFormats() {
    }

    public final com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry fromIndex(java.lang.Integer index) {
        java.lang.Object next;
        java.util.Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            next = it.next();
            int index2 = ((com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) next).getIndex();
            if (index != null && index2 == index.intValue()) {
                return (com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) next;
            }
        }
        next = null;
        return (com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) next;
    }

    public final com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry fromBits(long bits) {
        java.lang.Object next;
        java.util.Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) next).getBits() == bits) {
                return (com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) next;
            }
        }
        next = null;
        return (com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) next;
    }

    public final com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry fpOpFromSsrc(long j) {
        java.lang.Object next;
        java.util.Iterator<T> it = entries.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) next).fpFetchSsrc() == j) {
                return (com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) next;
            }
        }
        next = null;
        return (com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) next;
    }

    public final boolean fpOpContainsMultichannelBits(long j) {
        java.util.List<com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry> list = entries;
        if ((list instanceof java.util.Collection) && list.isEmpty()) {
            return false;
        }
        for (com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entry : list) {
            if (entry.getChannels() > 2 && (entry.getBits() & j) != 0) {
                return true;
            }
        }
        return false;
    }

    public final java.util.List<java.lang.Integer> fpOpMultichannelIndices(java.util.List<java.lang.Integer> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "channels");
        java.util.List<com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry> list2 = entries;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : list2) {
            com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entry = (com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) obj;
            if (entry.getChannels() > 2 && list.contains(java.lang.Integer.valueOf(entry.getChannels()))) {
                arrayList.add(obj);
            }
        }
        java.util.List listSortedWith = kotlin.collections.CollectionsKt.sortedWith(arrayList, new java.util.Comparator() { // from class: com.shilapi.xcertplay.airplay.BufferedAacFormats$multichannelIndices$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return kotlin.comparisons.ComparisonsKt.compareValues(java.lang.Integer.valueOf(((com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) t2).getChannels()), java.lang.Integer.valueOf(((com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) t).getChannels()));
            }
        });
        java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        java.util.Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList2.add(java.lang.Integer.valueOf(((com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry) it.next()).getIndex()));
        }
        return arrayList2;
    }

    public final long fpOutMask(int i, java.util.List<java.lang.Integer> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "channels");
        java.util.List<java.lang.Integer> listFpOpMultichannelIndices = fpOpMultichannelIndices(list);
        long jIntValue = 8388608;
        if (listFpOpMultichannelIndices.isEmpty()) {
            return i == 48000 ? 8388608L : 4194304L;
        }
        java.util.Iterator<T> it = listFpOpMultichannelIndices.iterator();
        while (it.hasNext()) {
            jIntValue |= 1 << ((java.lang.Number) it.next()).intValue();
        }
        return jIntValue;
    }
}
