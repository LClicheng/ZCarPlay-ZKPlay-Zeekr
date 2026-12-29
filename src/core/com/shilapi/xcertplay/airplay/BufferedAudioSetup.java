package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: BufferedAudioSetup.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0003\u0014\u0015\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u001e\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002J\u001c\u0010\u000f\u001a\u00020\b2\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007J\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "parse", "Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Selection;", "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offered", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parseSoundCheckTargets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "raw", "diagnostic", "exactInteger", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "(Ljava/lang/Object;)Ljava/lang/Long;", "Transport", "Selection", "Rejected", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BufferedAudioSetup {
    public static final com.shilapi.xcertplay.airplay.BufferedAudioSetup INSTANCE = new com.shilapi.xcertplay.airplay.BufferedAudioSetup();

    /* JADX INFO: compiled from: BufferedAudioSetup.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Transport;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "LEGACY_RTP", "ENHANCED_APAP", "DETECT", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Transport {
        LEGACY_RTP,
        ENHANCED_APAP,
        DETECT;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport> getEntries() {
            return $ENTRIES;
        }
    }

    private BufferedAudioSetup() {
    }

    /* JADX INFO: compiled from: BufferedAudioSetup.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JN\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Selection;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "transport", "Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Transport;", "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "samples", "soundCheckTargets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/AudioFormat;Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Transport;Ljava/lang/Integer;ILjava/util/Map;)V", "getFormat", "()Lcom/shilapi/xcertplay/airplay/AudioFormat;", "getTransport", "()Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Transport;", "getIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSamples", "()I", "getSoundCheckTargets", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/shilapi/xcertplay/airplay/AudioFormat;Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Transport;Ljava/lang/Integer;ILjava/util/Map;)Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Selection;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Selection {
        private final com.shilapi.xcertplay.airplay.AudioFormat format;
        private final java.lang.Integer index;
        private final int samples;
        private final java.util.Map<java.lang.Integer, java.lang.Float> soundCheckTargets;
        private final com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection copy$default(com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection selection, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport, java.lang.Integer num, int i, java.util.Map map, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                audioFormat = selection.format;
            }
            if ((i2 & 2) != 0) {
                transport = selection.transport;
            }
            if ((i2 & 4) != 0) {
                num = selection.index;
            }
            if ((i2 & 8) != 0) {
                i = selection.samples;
            }
            if ((i2 & 16) != 0) {
                map = selection.soundCheckTargets;
            }
            java.util.Map map2 = map;
            java.lang.Integer num2 = num;
            return selection.copy(audioFormat, transport, num2, i, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport getTransport() {
            return this.transport;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Integer getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSamples() {
            return this.samples;
        }

        public final java.util.Map<java.lang.Integer, java.lang.Float> component5() {
            return this.soundCheckTargets;
        }

        public final com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection copy(com.shilapi.xcertplay.airplay.AudioFormat format, com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport, java.lang.Integer index, int samples, java.util.Map<java.lang.Integer, java.lang.Float> soundCheckTargets) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transport, "transport");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(soundCheckTargets, "soundCheckTargets");
            return new com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection(format, transport, index, samples, soundCheckTargets);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection selection = (com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.format, selection.format) && this.transport == selection.transport && kotlin.jvm.internal.Intrinsics.areEqual(this.index, selection.index) && this.samples == selection.samples && kotlin.jvm.internal.Intrinsics.areEqual(this.soundCheckTargets, selection.soundCheckTargets);
        }

        public int hashCode() {
            int iHashCode = ((this.format.hashCode() * 31) + this.transport.hashCode()) * 31;
            java.lang.Integer num = this.index;
            return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + java.lang.Integer.hashCode(this.samples)) * 31) + this.soundCheckTargets.hashCode();
        }

        public java.lang.String toString() {
            return "Selection(format=" + this.format + ", transport=" + this.transport + ", index=" + this.index + ", samples=" + this.samples + ", soundCheckTargets=" + this.soundCheckTargets + ")";
        }

        public Selection(com.shilapi.xcertplay.airplay.AudioFormat audioFormat, com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport, java.lang.Integer num, int i, java.util.Map<java.lang.Integer, java.lang.Float> map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioFormat, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transport, "transport");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "soundCheckTargets");
            this.format = audioFormat;
            this.transport = transport;
            this.index = num;
            this.samples = i;
            this.soundCheckTargets = map;
        }

        public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
            return this.format;
        }

        public final com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport fpFetchLink() {
            return this.transport;
        }

        public final java.lang.Integer getIndex() {
            return this.index;
        }

        public final int getSamples() {
            return this.samples;
        }

        public /* synthetic */ Selection(com.shilapi.xcertplay.airplay.AudioFormat audioFormat, com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport, java.lang.Integer num, int i, java.util.Map map, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(audioFormat, transport, num, i, (i2 & 16) != 0 ? kotlin.collections.MapsKt.emptyMap() : map);
        }

        public final java.util.Map<java.lang.Integer, java.lang.Float> fpFetchSoundAuditTargets() {
            return this.soundCheckTargets;
        }
    }

    /* JADX INFO: compiled from: BufferedAudioSetup.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Rejected;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Rejected extends java.lang.IllegalArgumentException {
        private final java.lang.String reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rejected(java.lang.String str) {
            super(str);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "reason");
            this.reason = str;
        }

        public final java.lang.String getReason() {
            return this.reason;
        }
    }

    private static final java.lang.Void parse$reject(java.lang.String str) {
        throw new com.shilapi.xcertplay.airplay.BufferedAudioSetup.Rejected(str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final java.lang.Long parse$integer(java.util.Map<java.lang.String, ? extends java.lang.Object> map, java.lang.String str) throws kotlin.KotlinNothingValueException {
        java.lang.Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        java.lang.Long lFpOpExactInteger = INSTANCE.fpOpExactInteger(obj);
        if (lFpOpExactInteger != null) {
            lFpOpExactInteger.longValue();
            return lFpOpExactInteger;
        }
        parse$reject("invalid-" + str + "-type-or-range");
        throw new kotlin.KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private static final java.lang.Boolean parse$flag(java.util.Map<java.lang.String, ? extends java.lang.Object> map, java.lang.String str) throws kotlin.KotlinNothingValueException {
        boolean z;
        java.lang.Object obj = map.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.lang.Boolean) {
            return (java.lang.Boolean) obj;
        }
        java.lang.Long lFpOpExactInteger = INSTANCE.fpOpExactInteger(obj);
        if (lFpOpExactInteger != null && lFpOpExactInteger.longValue() == 0) {
            z = false;
        } else {
            if (lFpOpExactInteger == null || lFpOpExactInteger.longValue() != 1) {
                parse$reject("invalid-" + str + "-boolean");
                throw new kotlin.KotlinNothingValueException();
            }
            z = true;
        }
        return java.lang.Boolean.valueOf(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection parse(java.util.Map<java.lang.String, ? extends java.lang.Object> stream, java.util.List<java.lang.Integer> offered) throws kotlin.NoWhenBranchMatchedException, kotlin.KotlinNothingValueException {
        com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport;
        com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(offered, "offered");
        java.util.Map<java.lang.Integer, java.lang.Float> mapFpDecodeSoundAuditTargets = fpDecodeSoundAuditTargets(stream.get("soundCheckMediaKind"));
        java.lang.Object obj = stream.get("audioType");
        if (obj != null && !kotlin.jvm.internal.Intrinsics.areEqual(obj, "media")) {
            parse$reject("non-media-audioType");
            throw new kotlin.KotlinNothingValueException();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(parse$flag(stream, "isMedia"), false)) {
            parse$reject("isMedia-false");
            throw new kotlin.KotlinNothingValueException();
        }
        java.lang.Boolean bool = parse$flag(stream, "packetFormatAPAP");
        java.lang.Long l = parse$integer(stream, "audioFormatIndex");
        if (l != null && !new kotlin.ranges.LongRange(0L, 2147483647L).contains(l.longValue())) {
            parse$reject("invalid-audioFormatIndex-range");
            throw new kotlin.KotlinNothingValueException();
        }
        java.lang.Integer numValueOf = l != null ? java.lang.Integer.valueOf((int) l.longValue()) : null;
        java.lang.Long l2 = parse$integer(stream, "audioFormat");
        long jLongValue = l2 != null ? l2.longValue() : 0L;
        java.lang.Long l3 = parse$integer(stream, "ct");
        java.lang.Long l4 = parse$integer(stream, "spf");
        if (l4 != null) {
            if (!kotlin.ranges.RangesKt.intRangeContains(new kotlin.ranges.IntRange(1, com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES), l4.longValue())) {
                parse$reject("invalid-spf-range");
                throw new kotlin.KotlinNothingValueException();
            }
        }
        if (com.shilapi.xcertplay.airplay.BufferedPcmFormats.INSTANCE.matches(numValueOf, jLongValue)) {
            if (!offered.contains(15)) {
                parse$reject("unadvertised-audioFormatIndex");
                throw new kotlin.KotlinNothingValueException();
            }
            if (jLongValue != 0 && jLongValue != com.shilapi.xcertplay.airplay.BufferedPcmFormats.BITS) {
                parse$reject("PCM-index-bits-mismatch");
                throw new kotlin.KotlinNothingValueException();
            }
            if (l3 != null && l3.longValue() != 1) {
                parse$reject("PCM-ct-mismatch");
                throw new kotlin.KotlinNothingValueException();
            }
            com.shilapi.xcertplay.airplay.AudioFormat audioFormat = com.shilapi.xcertplay.airplay.BufferedPcmFormats.INSTANCE.format();
            if (kotlin.jvm.internal.Intrinsics.areEqual(bool, true)) {
                transport2 = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.ENHANCED_APAP;
            } else if (kotlin.jvm.internal.Intrinsics.areEqual(bool, false)) {
                transport2 = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.LEGACY_RTP;
            } else {
                if (bool != null) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                transport2 = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.DETECT;
            }
            return new com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection(audioFormat, transport2, 15, l4 != null ? (int) l4.longValue() : 1024, mapFpDecodeSoundAuditTargets);
        }
        if ((numValueOf != null && numValueOf.intValue() == 18) || ((numValueOf != null && numValueOf.intValue() == 21) || (numValueOf == null && kotlin.collections.CollectionsKt.listOf(new java.lang.Long[]{262144L, 2097152L}).contains(java.lang.Long.valueOf(jLongValue))))) {
            parse$reject("ALAC-decoder-unavailable");
            throw new kotlin.KotlinNothingValueException();
        }
        com.shilapi.xcertplay.airplay.BufferedAacFormats bufferedAacFormats = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE;
        com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex = numValueOf != null ? bufferedAacFormats.fromIndex(numValueOf) : bufferedAacFormats.fromBits(jLongValue);
        if (entryFromIndex != null) {
            if (entryFromIndex.getIndex() == 22 && kotlin.jvm.internal.Intrinsics.areEqual(bool, true) && !offered.contains(22)) {
                parse$reject("unsupported-audioFormatIndex");
                throw new kotlin.KotlinNothingValueException();
            }
            if (entryFromIndex.getChannels() > 2 && !offered.contains(java.lang.Integer.valueOf(entryFromIndex.getIndex()))) {
                parse$reject("unadvertised-audioFormatIndex");
                throw new kotlin.KotlinNothingValueException();
            }
            if (jLongValue != 0 && jLongValue != entryFromIndex.getBits()) {
                parse$reject("AAC-index-bits-mismatch");
                throw new kotlin.KotlinNothingValueException();
            }
            if (l3 != null && l3.longValue() != 4) {
                parse$reject("AAC-ct-mismatch");
                throw new kotlin.KotlinNothingValueException();
            }
            if (l4 != null && l4.longValue() != 1024) {
                parse$reject("AAC-spf-mismatch");
                throw new kotlin.KotlinNothingValueException();
            }
            com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entry = entryFromIndex;
            java.lang.Integer num = numValueOf;
            com.shilapi.xcertplay.airplay.AudioFormat audioFormat2 = entry.format();
            if (kotlin.jvm.internal.Intrinsics.areEqual(bool, true)) {
                transport = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.ENHANCED_APAP;
            } else if (kotlin.jvm.internal.Intrinsics.areEqual(bool, false)) {
                transport = com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.LEGACY_RTP;
            } else {
                if (bool != null) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                transport = entry.getIndex() == 22 ? com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.LEGACY_RTP : com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.DETECT;
            }
            return new com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection(audioFormat2, transport, java.lang.Integer.valueOf(num != null ? num.intValue() : entry.getIndex()), 1024, mapFpDecodeSoundAuditTargets);
        }
        java.lang.Integer num2 = numValueOf;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (kotlin.jvm.internal.Intrinsics.areEqual(bool, false)) {
                parse$reject("non-AAC-index-with-legacy-framing");
                throw new kotlin.KotlinNothingValueException();
            }
            if (!offered.contains(num2)) {
                parse$reject("unadvertised-audioFormatIndex");
                throw new kotlin.KotlinNothingValueException();
            }
            java.lang.Integer numChannels = com.shilapi.xcertplay.airplay.CarPlayNativeProfile.INSTANCE.channels(iIntValue);
            if (numChannels != null) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(bool, true)) {
                    parse$reject("APAC-requires-APAP");
                    throw new kotlin.KotlinNothingValueException();
                }
                if (jLongValue != 0) {
                    parse$reject("APAC-bits-mismatch");
                    throw new kotlin.KotlinNothingValueException();
                }
                if (l3 != null && l3.longValue() != 0) {
                    parse$reject("APAC-ct-mismatch");
                    throw new kotlin.KotlinNothingValueException();
                }
                if (l4 == null || l4.longValue() == 1024) {
                    return new com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection(new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.APAC, 48000, numChannels.intValue(), 103, "media", 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null), com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.ENHANCED_APAP, num2, 1024, mapFpDecodeSoundAuditTargets);
                }
                parse$reject("APAC-spf-mismatch");
                throw new kotlin.KotlinNothingValueException();
            }
            com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKindCodec = com.shilapi.xcertplay.airplay.DolbyAudioFormats.INSTANCE.codec(iIntValue);
            if (audioCodecKindCodec == null) {
                parse$reject("unsupported-audioFormatIndex");
                throw new kotlin.KotlinNothingValueException();
            }
            java.lang.Integer numChannels2 = com.shilapi.xcertplay.airplay.DolbyAudioFormats.INSTANCE.channels(iIntValue);
            kotlin.jvm.internal.Intrinsics.checkNotNull(numChannels2);
            return new com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection(new com.shilapi.xcertplay.airplay.AudioFormat(audioCodecKindCodec, 48000, numChannels2.intValue(), 103, "media", 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null), kotlin.jvm.internal.Intrinsics.areEqual(bool, true) ? com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.ENHANCED_APAP : com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.DETECT, num2, l4 != null ? (int) l4.longValue() : 1536, mapFpDecodeSoundAuditTargets);
        }
        parse$reject(kotlin.jvm.internal.Intrinsics.areEqual(bool, true) ? "APAP-missing-audioFormatIndex" : "legacy-AAC-index-bits-mismatch");
        throw new kotlin.KotlinNothingValueException();
    }

    private final java.util.Map<java.lang.Integer, java.lang.Float> fpDecodeSoundAuditTargets(java.lang.Object obj) {
        java.lang.Integer intOrNull;
        java.util.Map map = obj instanceof java.util.Map ? (java.util.Map) obj : null;
        if (map == null) {
            return kotlin.collections.MapsKt.emptyMap();
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry entry : map.entrySet()) {
            java.lang.Object key = entry.getKey();
            java.lang.Object value = entry.getValue();
            if (key instanceof java.lang.Number) {
                intOrNull = java.lang.Integer.valueOf(((java.lang.Number) key).intValue());
            } else {
                intOrNull = key instanceof java.lang.String ? kotlin.text.StringsKt.toIntOrNull(kotlin.text.StringsKt.trim((java.lang.String) key).toString()) : null;
            }
            if (intOrNull != null) {
                intOrNull.intValue();
                java.lang.Number number = value instanceof java.lang.Number ? (java.lang.Number) value : null;
                if (number != null) {
                    java.lang.Float fValueOf = java.lang.Float.valueOf(number.floatValue());
                    if (java.lang.Math.abs(fValueOf.floatValue()) > Float.MAX_VALUE) {
                        fValueOf = null;
                    }
                    if (fValueOf != null) {
                        fValueOf.floatValue();
                        linkedHashMap.put(intOrNull, fValueOf);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public final java.lang.String diagnostic(final java.util.Map<java.lang.String, ? extends java.lang.Object> stream) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"audioType", "audioMode", "isMedia", "packetFormatAPAP", "audioFormatIndex", "audioFormat", "ct", "spf"}), " ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.BufferedAudioSetup$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.BufferedAudioSetup.diagnostic$lambda$1(stream, (java.lang.String) obj);
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence diagnostic$lambda$1(java.util.Map map, java.lang.String str) {
        java.lang.String strTake;
        java.lang.String simpleName;
        java.lang.Class<?> cls;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
        java.lang.Object obj = map.get(str);
        if (obj == null) {
            strTake = "absent";
        } else if (obj instanceof java.lang.String) {
            strTake = kotlin.text.StringsKt.take(new kotlin.text.Regex("[\\r\\n\\t]").replace((java.lang.CharSequence) obj, " "), 48);
        } else if ((obj instanceof java.lang.Boolean) || (obj instanceof java.lang.Number)) {
            strTake = kotlin.text.StringsKt.take(obj.toString(), 48);
        } else {
            strTake = com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        if (obj == null || (cls = obj.getClass()) == null || (simpleName = cls.getSimpleName()) == null) {
            simpleName = "none";
        }
        return str + "=" + strTake + "(" + simpleName + ")";
    }

    private final java.lang.Long fpOpExactInteger(java.lang.Object obj) {
        java.lang.Object obj2;
        if ((obj instanceof java.lang.Byte) || (obj instanceof java.lang.Short) || (obj instanceof java.lang.Integer) || (obj instanceof java.lang.Long)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
            return java.lang.Long.valueOf(((java.lang.Number) obj).longValue());
        }
        if (!(obj instanceof java.math.BigInteger)) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.airplay.BufferedAudioSetup bufferedAudioSetup = this;
            obj2 = kotlin.Result.constructor-impl(java.lang.Long.valueOf(((java.math.BigInteger) obj).longValueExact()));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (java.lang.Long) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
    }
}
