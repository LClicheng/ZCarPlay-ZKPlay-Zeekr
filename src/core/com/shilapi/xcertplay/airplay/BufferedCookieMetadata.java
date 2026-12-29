package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayNativeProfile.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\"\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedCookieMetadata;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "parse", "Lcom/shilapi/xcertplay/airplay/BufferedCookieMetadata$Format;", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "aac", "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "end", "Format", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BufferedCookieMetadata {
    public static final com.shilapi.xcertplay.airplay.BufferedCookieMetadata INSTANCE = new com.shilapi.xcertplay.airplay.BufferedCookieMetadata();

    /* JADX INFO: compiled from: CarPlayNativeProfile.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedCookieMetadata$Format;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "codec", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sampleRate", "<init>", "(Ljava/lang/String;II)V", "getCodec", "()Ljava/lang/String;", "getChannels", "()I", "getSampleRate", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Format {
        private final int channels;
        private final java.lang.String codec;
        private final int sampleRate;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format copy$default(com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format format, java.lang.String str, int i, int i2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                str = format.codec;
            }
            if ((i3 & 2) != 0) {
                i = format.channels;
            }
            if ((i3 & 4) != 0) {
                i2 = format.sampleRate;
            }
            return format.copy(str, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getCodec() {
            return this.codec;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getChannels() {
            return this.channels;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSampleRate() {
            return this.sampleRate;
        }

        public final com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format copy(java.lang.String codec, int channels, int sampleRate) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
            return new com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format(codec, channels, sampleRate);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format format = (com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.codec, format.codec) && this.channels == format.channels && this.sampleRate == format.sampleRate;
        }

        public int hashCode() {
            return (((this.codec.hashCode() * 31) + java.lang.Integer.hashCode(this.channels)) * 31) + java.lang.Integer.hashCode(this.sampleRate);
        }

        public java.lang.String toString() {
            return "Format(codec=" + this.codec + ", channels=" + this.channels + ", sampleRate=" + this.sampleRate + ")";
        }

        public Format(java.lang.String str, int i, int i2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "codec");
            this.codec = str;
            this.channels = i;
            this.sampleRate = i2;
        }

        public final int getChannels() {
            return this.channels;
        }

        public final java.lang.String getCodec() {
            return this.codec;
        }

        public final int getSampleRate() {
            return this.sampleRate;
        }
    }

    private BufferedCookieMetadata() {
    }

    /* JADX WARN: Code duplicated, block: B:77:0x00fa A[LOOP:0: B:7:0x0014->B:77:0x00fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format parse(byte[] bytes) {
        int i;
        int i2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        int length = bytes.length;
        if (8 <= length && length < 65537) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < 16 && (i = i4 + 8) <= bytes.length) {
                long j = parse$u32(bytes, i4);
                if (j >= 8 && j <= bytes.length - i4) {
                    int i5 = ((int) j) + i4;
                    java.lang.String str = parse$kind(bytes, i4 + 4);
                    switch (str.hashCode()) {
                        case 3000465:
                            if (!str.equals("apac") || j < 12 || parse$u32(bytes, i) != 0) {
                            }
                            if (i5 == bytes.length) {
                                return null;
                            }
                            i3++;
                            i4 = i5;
                            break;
                        case 3075886:
                            if (str.equals("dapa") && j >= 18 && bytes[i4 + 12] == 8 && bytes[i4 + 13] == 0) {
                                long j2 = parse$u32(bytes, i4 + 14);
                                int i6 = ((int) (j2 >>> 15)) & 63;
                                if (i6 == 0) {
                                    i2 = 96000;
                                } else if (i6 == 1) {
                                    i2 = 88200;
                                } else if (i6 == 2) {
                                    i2 = 64000;
                                } else if (i6 == 3) {
                                    i2 = 48000;
                                } else {
                                    if (i6 != 4) {
                                        return null;
                                    }
                                    i2 = 44100;
                                }
                                int i7 = ((int) (j2 >>> 1)) & 255;
                                if (i7 != 0 && (j2 & 32256) == 0) {
                                    return new com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format("APAC", i7, i2);
                                }
                            }
                            return null;
                        case 3122621:
                            if (str.equals("esds")) {
                                return INSTANCE.aac(bytes, i4 + 12, i5);
                            }
                            break;
                        case 3151712:
                            if (!str.equals("frma") || j != 12 || !kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"apac", "aac "}).contains(parse$kind(bytes, i))) {
                                return null;
                            }
                            if (i5 == bytes.length) {
                                return null;
                            }
                            i3++;
                            i4 = i5;
                            break;
                        default:
                            break;
                    }
                }
            }
            return null;
        }
        return null;
    }

    private static final long parse$u32(byte[] bArr, int i) {
        kotlin.collections.IntIterator it = new kotlin.ranges.IntRange(0, 3).iterator();
        long j = 0;
        while (it.hasNext()) {
            j = (j << 8) | (((long) bArr[it.nextInt() + i]) & 255);
        }
        return j;
    }

    private static final java.lang.String parse$kind(byte[] bArr, int i) {
        return new java.lang.String(bArr, i, 4, kotlin.text.Charsets.US_ASCII);
    }

    private final com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format aac(byte[] bytes, int start, int end) {
        int i;
        kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
        intRef.element = start;
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pairAac$descriptor = aac$descriptor(intRef, bytes, end);
        if (pairAac$descriptor == null || ((java.lang.Number) pairAac$descriptor.getFirst()).intValue() != 3 || intRef.element + 3 > ((java.lang.Number) pairAac$descriptor.getSecond()).intValue()) {
            return null;
        }
        intRef.element += 2;
        int i2 = intRef.element;
        intRef.element = i2 + 1;
        byte b = bytes[i2];
        if ((b & 128) != 0) {
            intRef.element += 2;
        }
        if ((b & 64) != 0) {
            if (intRef.element >= ((java.lang.Number) pairAac$descriptor.getSecond()).intValue()) {
                return null;
            }
            intRef.element += (bytes[intRef.element] & 255) + 1;
        }
        if ((b & 32) != 0) {
            intRef.element += 2;
        }
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pairAac$descriptor2 = aac$descriptor(intRef, bytes, ((java.lang.Number) pairAac$descriptor.getSecond()).intValue());
        if (pairAac$descriptor2 == null || ((java.lang.Number) pairAac$descriptor2.getFirst()).intValue() != 4 || intRef.element + 13 > ((java.lang.Number) pairAac$descriptor2.getSecond()).intValue() || bytes[intRef.element] != 64 || ((bytes[intRef.element + 1] >>> 2) & 63) != 5) {
            return null;
        }
        intRef.element += 13;
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pairAac$descriptor3 = aac$descriptor(intRef, bytes, ((java.lang.Number) pairAac$descriptor2.getSecond()).intValue());
        if (pairAac$descriptor3 == null || ((java.lang.Number) pairAac$descriptor3.getFirst()).intValue() != 5 || intRef.element + 2 > ((java.lang.Number) pairAac$descriptor3.getSecond()).intValue()) {
            return null;
        }
        byte b2 = bytes[intRef.element];
        int i3 = bytes[intRef.element + 1] & 255;
        int i4 = (b2 & 255) >>> 3;
        int i5 = ((b2 & 7) << 1) | (i3 >>> 7);
        int i6 = (i3 >>> 3) & 15;
        if (i5 == 3) {
            i = 48000;
        } else {
            if (i5 != 4) {
                return null;
            }
            i = 44100;
        }
        if (i4 != 2 || 1 > i6 || i6 >= 3) {
            return null;
        }
        return new com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format("AAC-LC", i6, i);
    }

    private static final kotlin.Pair<java.lang.Integer, java.lang.Integer> aac$descriptor(kotlin.jvm.internal.Ref.IntRef intRef, byte[] bArr, int i) {
        if (intRef.element >= i) {
            return null;
        }
        int i2 = intRef.element;
        intRef.element = i2 + 1;
        int i3 = bArr[i2] & 255;
        int i4 = 0;
        for (int i5 = 0; i5 < 4 && intRef.element < i; i5++) {
            int i6 = intRef.element;
            intRef.element = i6 + 1;
            int i7 = bArr[i6];
            i4 = (i4 << 7) | (i7 & 127);
            if ((i7 & 128) == 0) {
                if (i4 <= i - intRef.element) {
                    return kotlin.TuplesKt.to(java.lang.Integer.valueOf(i3), java.lang.Integer.valueOf(intRef.element + i4));
                }
                return null;
            }
        }
        return null;
    }
}
