package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: BufferedMultichannelPcm.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tJ$\u0010\n\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedMultichannelPcm;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "layouts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/BufferedMultichannelPcm$Layout;", "fromIndex", "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parseSetup", "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Layout", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BufferedMultichannelPcm {
    public static final com.shilapi.xcertplay.airplay.BufferedMultichannelPcm INSTANCE = new com.shilapi.xcertplay.airplay.BufferedMultichannelPcm();
    private static final java.util.List<com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout> layouts = kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout[]{new com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout(84, "7.1.4", 743676, 12582924, kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{2, 3, 4, 5, 11, 12, 6, 7, 14, 16, 17, 19})), new com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout(93, "9.1.6", 205215996, 12648464, kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{2, 3, 4, 5, 11, 12, 6, 7, 26, 27, 14, 16, 20, 21, 17, 19}))});

    /* JADX INFO: compiled from: BufferedMultichannelPcm.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0017\u001a\u00020\u0018J\u001f\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003JA\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedMultichannelPcm$Layout;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mask", "appleTag", "applePositions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;IILjava/util/List;)V", "getIndex", "()I", "getLabel", "()Ljava/lang/String;", "getMask", "getAppleTag", "getApplePositions", "()Ljava/util/List;", "channels", "getChannels", "androidOrder", "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "samples", "bytes", "declared", "(ILjava/lang/Integer;)I", "reorderNetwork", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Layout {
        private final java.util.List<java.lang.Integer> androidOrder;
        private final java.util.List<java.lang.Integer> applePositions;
        private final int appleTag;
        private final int index;
        private final java.lang.String label;
        private final int mask;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout copy$default(com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layout, int i, java.lang.String str, int i2, int i3, java.util.List list, int i4, java.lang.Object obj) {
            if ((i4 & 1) != 0) {
                i = layout.index;
            }
            if ((i4 & 2) != 0) {
                str = layout.label;
            }
            if ((i4 & 4) != 0) {
                i2 = layout.mask;
            }
            if ((i4 & 8) != 0) {
                i3 = layout.appleTag;
            }
            if ((i4 & 16) != 0) {
                list = layout.applePositions;
            }
            java.util.List list2 = list;
            int i5 = i2;
            return layout.copy(i, str, i5, i3, list2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMask() {
            return this.mask;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getAppleTag() {
            return this.appleTag;
        }

        public final java.util.List<java.lang.Integer> component5() {
            return this.applePositions;
        }

        public final com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout copy(int index, java.lang.String label, int mask, int appleTag, java.util.List<java.lang.Integer> applePositions) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applePositions, "applePositions");
            return new com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout(index, label, mask, appleTag, applePositions);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layout = (com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout) other;
            return this.index == layout.index && kotlin.jvm.internal.Intrinsics.areEqual(this.label, layout.label) && this.mask == layout.mask && this.appleTag == layout.appleTag && kotlin.jvm.internal.Intrinsics.areEqual(this.applePositions, layout.applePositions);
        }

        public int hashCode() {
            return (((((((java.lang.Integer.hashCode(this.index) * 31) + this.label.hashCode()) * 31) + java.lang.Integer.hashCode(this.mask)) * 31) + java.lang.Integer.hashCode(this.appleTag)) * 31) + this.applePositions.hashCode();
        }

        public java.lang.String toString() {
            return "Layout(index=" + this.index + ", label=" + this.label + ", mask=" + this.mask + ", appleTag=" + this.appleTag + ", applePositions=" + this.applePositions + ")";
        }

        public Layout(int i, java.lang.String str, int i2, int i3, java.util.List<java.lang.Integer> list) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "label");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "applePositions");
            this.index = i;
            this.label = str;
            this.mask = i2;
            this.appleTag = i3;
            this.applePositions = list;
            java.lang.Iterable intRange = new kotlin.ranges.IntRange(2, 31);
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : intRange) {
                if (((1 << ((java.lang.Number) obj).intValue()) & this.mask) != 0) {
                    arrayList.add(obj);
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            java.util.Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(java.lang.Integer.valueOf(this.applePositions.indexOf(java.lang.Integer.valueOf(((java.lang.Number) it.next()).intValue()))));
            }
            java.util.ArrayList arrayList4 = arrayList3;
            this.androidOrder = arrayList4;
            if (arrayList4.size() == getChannels()) {
                java.util.ArrayList arrayList5 = arrayList4;
                if ((arrayList5 instanceof java.util.Collection) && arrayList5.isEmpty()) {
                    return;
                }
                java.util.Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    if (((java.lang.Number) it2.next()).intValue() >= 0) {
                    }
                }
                return;
            }
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }

        public final int fpFetchAppleTag() {
            return this.appleTag;
        }

        public final int getIndex() {
            return this.index;
        }

        public final java.lang.String getLabel() {
            return this.label;
        }

        public final int getMask() {
            return this.mask;
        }

        public final java.util.List<java.lang.Integer> fpFetchApplePositions() {
            return this.applePositions;
        }

        public final int getChannels() {
            return this.applePositions.size();
        }

        public final com.shilapi.xcertplay.airplay.AudioFormat format() {
            return new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM, 48000, getChannels(), 103, "media", 0, this.mask, false, com.shilapi.xcertplay.airplay.CarPlayDisplayScale.MAX_PERCENT, null);
        }

        public static /* synthetic */ int samples$default(com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layout, int i, java.lang.Integer num, int i2, java.lang.Object obj) {
            if ((i2 & 2) != 0) {
                num = null;
            }
            return layout.samples(i, num);
        }

        public final int samples(int bytes, java.lang.Integer declared) throws java.io.IOException {
            int channels = getChannels();
            int i = channels * 2;
            if (i > bytes || bytes > channels * 16384 || bytes % i != 0) {
                throw new java.io.IOException("Multichannel LPCM payload is not bounded interleaved S16: index=" + this.index + " bytes=" + bytes);
            }
            int i2 = bytes / i;
            if (declared == null || i2 == declared.intValue()) {
                return i2;
            }
            throw new java.io.IOException("Multichannel LPCM sample count mismatch");
        }

        public final byte[] fpReorderNet(byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
            int iSamples$default = samples$default(this, bArr.length, null, 2, null);
            byte[] bArr2 = new byte[bArr.length];
            for (int i = 0; i < iSamples$default; i++) {
                int size = this.androidOrder.size();
                for (int i2 = 0; i2 < size; i2++) {
                    int channels = ((getChannels() * i) + this.androidOrder.get(i2).intValue()) * 2;
                    int channels2 = ((getChannels() * i) + i2) * 2;
                    bArr2[channels2] = bArr[channels];
                    bArr2[channels2 + 1] = bArr[channels + 1];
                }
            }
            return bArr2;
        }
    }

    private BufferedMultichannelPcm() {
    }

    public final com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout fromIndex(int index) {
        java.lang.Object next;
        java.util.Iterator<T> it = layouts.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout) next).getIndex() == index) {
                return (com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout) next;
            }
        }
        next = null;
        return (com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout) next;
    }

    public final com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout fpDecodeSetup(java.util.Map<java.lang.String, ? extends java.lang.Object> map, int i) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "stream");
        com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.Layout layoutFromIndex = fromIndex(i);
        if (layoutFromIndex == null) {
            throw new java.io.IOException("Unknown LPCM experiment index");
        }
        java.lang.Object obj = map.get("ct");
        java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
        if (number == null || number.longValue() != 1) {
            throw new java.io.IOException("LPCM experiment requires explicit ct=1");
        }
        for (kotlin.Pair pair : kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[]{kotlin.TuplesKt.to("sampleRate", 48000), kotlin.TuplesKt.to("sr", 48000), kotlin.TuplesKt.to("channels", java.lang.Integer.valueOf(layoutFromIndex.getChannels())), kotlin.TuplesKt.to("ch", java.lang.Integer.valueOf(layoutFromIndex.getChannels())), kotlin.TuplesKt.to("bitsPerSample", 16)})) {
            java.lang.String str = (java.lang.String) pair.component1();
            int iIntValue = ((java.lang.Number) pair.component2()).intValue();
            java.lang.Object obj2 = map.get(str);
            if (obj2 != null && ((!(obj2 instanceof java.lang.Byte) && !(obj2 instanceof java.lang.Short) && !(obj2 instanceof java.lang.Integer) && !(obj2 instanceof java.lang.Long)) || ((java.lang.Number) obj2).longValue() != iIntValue)) {
                throw new java.io.IOException("LPCM experiment conflicting " + str);
            }
        }
        return layoutFromIndex;
    }
}
