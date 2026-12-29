package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: EnhancedAudioReceiver.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 92\u00020\u0001:\u0003789Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010&\u001a\u00020\f2\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010(0\u0011J\u0018\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0003H\u0002J\u001e\u0010,\u001a\u0004\u0018\u00010\u00032\b\u0010-\u001a\u0004\u0018\u00010\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0003H\u0002J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\b\u00103\u001a\u00020\fH\u0016J\u0010\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0003H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00030\u0016j\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0003`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/shilapi/xcertplay/airplay/EnhancedAudioReceiver;", "Ljava/io/Closeable;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offered", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "initialIndex", "setupSamples", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "probe", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream;", "apacSessionChannels", "soundCheckTargets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([BLjava/util/List;IILkotlin/jvm/functions/Function1;Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream;ILjava/util/Map;)V", "cookies", "Ljava/util/LinkedHashMap;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/collections/LinkedHashMap;", "currentCookieId", "Ljava/lang/Long;", "cookieMisses", "evictions", "selectedIndex", "currentCookie", "failures", "opened", "emptyPackets", "lastReport", "lastFormat", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remember", "body", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cacheCookie", "id", "cookie", "selectCookie", "idBytes", "inline", "read", "Lcom/shilapi/xcertplay/airplay/EnhancedAudioReceiver$Packet;", "input", "Ljava/io/DataInputStream;", "close", "parse", "Lcom/shilapi/xcertplay/airplay/EnhancedAudioReceiver$Metadata;", "data", "Packet", "Metadata", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EnhancedAudioReceiver implements java.io.Closeable {
    private static final int COOKIE_LIMIT = 16;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Companion INSTANCE = new com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Companion(null);
    private static final int EMPTY_PACKET_LOG_LIMIT = 12;
    private final int apacSessionChannels;
    private volatile boolean closed;
    private int cookieMisses;
    private final java.util.LinkedHashMap<java.lang.Long, byte[]> cookies;
    private byte[] currentCookie;
    private java.lang.Long currentCookieId;
    private int emptyPackets;
    private int evictions;
    private int failures;
    private final byte[] key;
    private int lastFormat;
    private long lastReport;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private final java.util.List<java.lang.Integer> offered;
    private long opened;
    private final com.shilapi.xcertplay.airplay.MediaFormatProbeStream probe;
    private int selectedIndex;
    private final int setupSamples;
    private final java.util.Map<java.lang.Integer, java.lang.Float> soundCheckTargets;

    /* JADX WARN: Multi-variable type inference failed */
    public EnhancedAudioReceiver(byte[] bArr, java.util.List<java.lang.Integer> list, int i, int i2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, com.shilapi.xcertplay.airplay.MediaFormatProbeStream mediaFormatProbeStream, int i3, java.util.Map<java.lang.Integer, java.lang.Float> map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "offered");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "log");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "soundCheckTargets");
        this.offered = list;
        this.setupSamples = i2;
        this.log = function1;
        this.probe = mediaFormatProbeStream;
        this.apacSessionChannels = i3;
        this.soundCheckTargets = map;
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        this.key = bArrCopyOf;
        this.cookies = new java.util.LinkedHashMap<>(16, 0.75f, true);
        this.selectedIndex = i;
        this.lastFormat = -1;
    }

    public /* synthetic */ EnhancedAudioReceiver(byte[] bArr, java.util.List list, int i, int i2, kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.airplay.MediaFormatProbeStream mediaFormatProbeStream, int i3, java.util.Map map, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, list, i, i2, function1, (i4 & 32) != 0 ? null : mediaFormatProbeStream, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? kotlin.collections.MapsKt.emptyMap() : map);
    }

    /* JADX INFO: compiled from: EnhancedAudioReceiver.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/airplay/EnhancedAudioReceiver$Packet;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timestamp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sequence", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "rtp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "samples", "<init>", "(JILcom/shilapi/xcertplay/airplay/AudioFormat;[BI)V", "getTimestamp", "()J", "getSequence", "()I", "getFormat", "()Lcom/shilapi/xcertplay/airplay/AudioFormat;", "getRtp", "()[B", "getSamples", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Packet {
        private final com.shilapi.xcertplay.airplay.AudioFormat format;
        private final byte[] rtp;
        private final int samples;
        private final int sequence;
        private final long timestamp;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet copy$default(com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet packet, long j, int i, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, byte[] bArr, int i2, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                j = packet.timestamp;
            }
            long j2 = j;
            if ((i3 & 2) != 0) {
                i = packet.sequence;
            }
            int i4 = i;
            if ((i3 & 4) != 0) {
                audioFormat = packet.format;
            }
            com.shilapi.xcertplay.airplay.AudioFormat audioFormat2 = audioFormat;
            if ((i3 & 8) != 0) {
                bArr = packet.rtp;
            }
            byte[] bArr2 = bArr;
            if ((i3 & 16) != 0) {
                i2 = packet.samples;
            }
            return packet.copy(j2, i4, audioFormat2, bArr2, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSequence() {
            return this.sequence;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getRtp() {
            return this.rtp;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getSamples() {
            return this.samples;
        }

        public final com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet copy(long timestamp, int sequence, com.shilapi.xcertplay.airplay.AudioFormat format, byte[] rtp, int samples) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rtp, "rtp");
            return new com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet(timestamp, sequence, format, rtp, samples);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet packet = (com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet) other;
            return this.timestamp == packet.timestamp && this.sequence == packet.sequence && kotlin.jvm.internal.Intrinsics.areEqual(this.format, packet.format) && kotlin.jvm.internal.Intrinsics.areEqual(this.rtp, packet.rtp) && this.samples == packet.samples;
        }

        public int hashCode() {
            return (((((((java.lang.Long.hashCode(this.timestamp) * 31) + java.lang.Integer.hashCode(this.sequence)) * 31) + this.format.hashCode()) * 31) + java.util.Arrays.hashCode(this.rtp)) * 31) + java.lang.Integer.hashCode(this.samples);
        }

        public java.lang.String toString() {
            return "Packet(timestamp=" + this.timestamp + ", sequence=" + this.sequence + ", format=" + this.format + ", rtp=" + java.util.Arrays.toString(this.rtp) + ", samples=" + this.samples + ")";
        }

        public Packet(long j, int i, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, byte[] bArr, int i2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioFormat, "format");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "rtp");
            this.timestamp = j;
            this.sequence = i;
            this.format = audioFormat;
            this.rtp = bArr;
            this.samples = i2;
        }

        public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
            return this.format;
        }

        public final byte[] getRtp() {
            return this.rtp;
        }

        public final int getSamples() {
            return this.samples;
        }

        public final int getSequence() {
            return this.sequence;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }
    }

    public final synchronized void fpMemo(java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "body");
        java.lang.Object obj = map.get("magicCookieID");
        java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
        if (number == null) {
            throw new java.io.IOException("Enhanced audio cookie ID missing");
        }
        long jLongValue = number.longValue();
        java.lang.Object obj2 = map.get("magicCookie");
        byte[] bArr = obj2 instanceof byte[] ? (byte[]) obj2 : null;
        if (bArr == null) {
            throw new java.io.IOException("Enhanced audio cookie missing");
        }
        fpMemoCookie(jLongValue, bArr);
    }

    private final void fpMemoCookie(long j, byte[] bArr) throws java.io.IOException {
        int length = bArr.length;
        if (1 > length || length >= 65536) {
            throw new java.io.IOException("Enhanced audio cookie size invalid");
        }
        if (this.closed) {
            return;
        }
        byte[] bArr2 = this.cookies.get(java.lang.Long.valueOf(j));
        if (bArr2 == null || !java.util.Arrays.equals(bArr2, bArr)) {
            if (this.cookies.size() >= 16 && !this.cookies.containsKey(java.lang.Long.valueOf(j))) {
                java.util.LinkedHashMap<java.lang.Long, byte[]> linkedHashMap = this.cookies;
                java.util.Set<java.lang.Long> setKeySet = linkedHashMap.keySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                for (java.lang.Object obj : setKeySet) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Long) obj, this.currentCookieId)) {
                        linkedHashMap.remove(obj);
                        int i = this.evictions + 1;
                        this.evictions = i;
                        if (i <= 3) {
                            this.log.invoke("APAP transport: cookie cache evicted least recently used inactive entry");
                        }
                    }
                }
                throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
            }
            java.util.LinkedHashMap<java.lang.Long, byte[]> linkedHashMap2 = this.cookies;
            java.lang.Long lValueOf = java.lang.Long.valueOf(j);
            byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, bArr.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            linkedHashMap2.put(lValueOf, bArrCopyOf);
            this.log.invoke("APAP transport: cookie received id=" + j + " bytes=" + bArr.length);
        }
    }

    private final synchronized byte[] fpOpSelectCookie(byte[] bArr, byte[] bArr2) {
        if (this.closed) {
            return null;
        }
        if (bArr != null) {
            long jFpOpUnsigned = INSTANCE.fpOpUnsigned(bArr);
            if (bArr2 != null) {
                fpMemoCookie(jFpOpUnsigned, bArr2);
            }
            this.currentCookieId = java.lang.Long.valueOf(jFpOpUnsigned);
        } else if (bArr2 != null) {
            int length = bArr2.length;
            if (1 > length || length >= 65536) {
                throw new java.io.IOException("Enhanced audio cookie size invalid");
            }
            this.currentCookieId = null;
            this.currentCookie = bArr2;
        }
        java.lang.Long l = this.currentCookieId;
        if (l != null) {
            long jLongValue = l.longValue();
            byte[] bArr3 = this.cookies.get(java.lang.Long.valueOf(jLongValue));
            this.currentCookie = bArr3;
            if (bArr3 == null && bArr != null) {
                int i = this.cookieMisses + 1;
                this.cookieMisses = i;
                if (i <= 4) {
                    this.log.invoke("APAP transport: missing cookie id=" + jLongValue + " cacheSize=" + this.cookies.size());
                }
            }
        }
        return this.currentCookie;
    }

    /* JADX WARN: Code duplicated, block: B:177:0x054e  */
    /* JADX WARN: Code duplicated, block: B:178:0x0557  */
    /* JADX WARN: Code duplicated, block: B:180:0x055a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0562 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:182:0x0564  */
    /* JADX WARN: Code duplicated, block: B:183:0x0569 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x056b  */
    /* JADX WARN: Code duplicated, block: B:185:0x056d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0571  */
    /* JADX WARN: Code duplicated, block: B:188:0x0574 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x0576  */
    /* JADX WARN: Code duplicated, block: B:190:0x057f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0282  */
    /* JADX WARN: Multi-variable type inference failed */
    public final com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet read(java.io.DataInputStream input) throws java.io.IOException {
        int i;
        int i2;
        boolean z;
        byte[] bArrFpChachaEnterCore;
        long jFpMediaClkToRtp;
        int i3;
        byte[] bArrFpFetchSound;
        int iAacKindFor;
        java.lang.Integer numChannels;
        int iIntValue;
        com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata metadata;
        java.lang.String str;
        com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKindCodec;
        byte[] bArr;
        java.lang.Integer numValueOf;
        int iIntValue2;
        java.lang.Integer numChannels2;
        int iIntValue3;
        com.shilapi.xcertplay.airplay.EnhancedAudioReceiver enhancedAudioReceiver = this;
        java.io.DataInputStream dataInputStream = input;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dataInputStream, "input");
        while (true) {
            if (!enhancedAudioReceiver.closed) {
                long j = ((long) dataInputStream.readInt()) & 4294967295L;
                if (43 > j || j >= 1048581) {
                    throw new java.io.IOException("Enhanced audio record length invalid");
                }
                int i4 = (int) j;
                int i5 = i4 - 4;
                byte[] bArr2 = new byte[i5];
                dataInputStream.readFully(bArr2);
                byte[] bArr3 = new byte[12];
                int i6 = i4 - 12;
                int i7 = 0;
                kotlin.collections.ArraysKt.copyInto$default(bArr2, bArr3, 4, i6, 0, 8, (java.lang.Object) null);
                byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArr2, 15, i6);
                int[] iArr = {4, 0};
                int i8 = 0;
                while (true) {
                    if (i8 >= 2) {
                        i = i7;
                        i2 = 2;
                        z = i;
                        bArrFpChachaEnterCore = null;
                        break;
                    }
                    int i9 = iArr[i8];
                    i2 = 2;
                    try {
                        i = i7;
                        try {
                            bArrFpChachaEnterCore = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpChachaEnterCore(enhancedAudioReceiver.key, bArr3, bArrCopyOfRange, kotlin.collections.ArraysKt.copyOfRange(bArr2, i9, 12));
                        } catch (org.bouncycastle.crypto.InvalidCipherTextException | javax.crypto.AEADBadTagException unused) {
                            bArrFpChachaEnterCore = null;
                        }
                    } catch (org.bouncycastle.crypto.InvalidCipherTextException | javax.crypto.AEADBadTagException unused2) {
                        i = i7;
                    }
                    if (bArrFpChachaEnterCore != null) {
                        if (i9 != 0) {
                            z = i;
                            break;
                        }
                        z = 1;
                        break;
                    }
                    i8++;
                    i7 = i;
                }
                if (bArrFpChachaEnterCore == null) {
                    int i10 = enhancedAudioReceiver.failures;
                    enhancedAudioReceiver.failures = i10 + 1;
                    if (i10 < 4) {
                        enhancedAudioReceiver.log.invoke("APAP transport: authentication failed packetBytes=" + i5 + "; dropped");
                    }
                } else {
                    java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(bArr2);
                    long j2 = byteBufferWrap.getLong();
                    int i11 = byteBufferWrap.getInt();
                    if (i11 <= 0) {
                        throw new java.io.IOException("Enhanced audio invalid media timescale");
                    }
                    com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Companion companion = INSTANCE;
                    jFpMediaClkToRtp = companion.fpMediaClkToRtp(j2, i11);
                    i3 = ((bArr2[13] & 255) << 8) | ((bArr2[12] & 255) << 16) | (bArr2[14] & 255);
                    com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata metadata2 = z != 0 ? enhancedAudioReceiver.parse(bArrFpChachaEnterCore) : new com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata(kotlin.collections.MapsKt.emptyMap(), kotlin.collections.CollectionsKt.emptyList(), bArrFpChachaEnterCore);
                    byte[] bArr4 = metadata2.getFields().get(java.lang.Integer.valueOf(i2));
                    if (bArr4 != null) {
                        enhancedAudioReceiver.selectedIndex = companion.fpOpCheckedInt(bArr4);
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
                    }
                    if (!enhancedAudioReceiver.offered.contains(java.lang.Integer.valueOf(enhancedAudioReceiver.selectedIndex)) && enhancedAudioReceiver.probe == null) {
                        throw new java.io.IOException("iPhone selected unadvertised audio format " + enhancedAudioReceiver.selectedIndex);
                    }
                    byte[] bArrFpOpSelectCookie = enhancedAudioReceiver.fpOpSelectCookie(metadata2.getFields().get(17), metadata2.getFields().get(18));
                    bArrFpFetchSound = metadata2.fpFetchSound();
                    if (bArrFpFetchSound.length == 0) {
                        int i12 = enhancedAudioReceiver.emptyPackets + 1;
                        enhancedAudioReceiver.emptyPackets = i12;
                        if (i12 <= 12) {
                            enhancedAudioReceiver.log.invoke("APAP transport: metadata-only packet seq=" + i3 + " rtp=" + jFpMediaClkToRtp + " mediaTime=" + j2 + " timescale=" + i11 + " packetBytes=" + i5 + " tags=" + metadata2.fpFetchTagIds() + " selectedIndex=" + enhancedAudioReceiver.selectedIndex + " cookieBytes=" + (bArrFpOpSelectCookie != null ? bArrFpOpSelectCookie.length : i));
                        }
                    } else {
                        com.shilapi.xcertplay.airplay.MediaFormatProbeStream mediaFormatProbeStream = enhancedAudioReceiver.probe;
                        if (mediaFormatProbeStream != null) {
                            int i13 = enhancedAudioReceiver.selectedIndex;
                            byte[] bArr5 = metadata2.getFields().get(8);
                            com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded decodedInspect = mediaFormatProbeStream.inspect(i13, bArrFpFetchSound, "ENHANCED_APAP", bArr5 != null ? java.lang.Integer.valueOf(companion.fpOpCheckedInt(bArr5)) : null, bArrFpOpSelectCookie);
                            if (decodedInspect != null) {
                                byte[] bArrFpFetchReorderedPcm = decodedInspect.fpFetchReorderedPcm();
                                if (bArrFpFetchReorderedPcm != null) {
                                    bArrFpFetchSound = bArrFpFetchReorderedPcm;
                                }
                                byte[] bArr6 = new byte[bArrFpFetchSound.length + 12];
                                bArr6[i] = -128;
                                bArr6[1] = 96;
                                bArr6[i2] = (byte) (i3 >>> 8);
                                bArr6[3] = (byte) i3;
                                for (int i14 = i; i14 < 4; i14++) {
                                    bArr6[i14 + 4] = (byte) (jFpMediaClkToRtp >>> (24 - (i14 * 8)));
                                }
                                kotlin.collections.ArraysKt.copyInto$default(bArrFpFetchSound, bArr6, 12, 0, 0, 12, (java.lang.Object) null);
                                return new com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet(jFpMediaClkToRtp, i3, decodedInspect.getFormat(), bArr6, decodedInspect.getSamples());
                            }
                        } else {
                            int iCoerceAtLeast = 1024;
                            if (enhancedAudioReceiver.apacSessionChannels > 0) {
                                int i15 = enhancedAudioReceiver.selectedIndex == 15 ? 1 : i;
                                com.shilapi.xcertplay.airplay.BufferedCookieMetadata.Format format = (i15 == 0 && bArrFpOpSelectCookie != null) ? com.shilapi.xcertplay.airplay.BufferedCookieMetadata.INSTANCE.parse(bArrFpOpSelectCookie) : null;
                                if (i15 != 0) {
                                    iAacKindFor = 3;
                                } else if (kotlin.jvm.internal.Intrinsics.areEqual(format != null ? format.getCodec() : null, "APAC")) {
                                    iAacKindFor = 1;
                                } else if (kotlin.jvm.internal.Intrinsics.areEqual(format != null ? format.getCodec() : null, "AAC-LC")) {
                                    iAacKindFor = com.shilapi.xcertplay.media.ApacStreamEnvelope.INSTANCE.aacKindFor(format.getSampleRate(), format.getChannels());
                                } else if (com.shilapi.xcertplay.airplay.CarPlayNativeProfile.INSTANCE.channels(enhancedAudioReceiver.selectedIndex) != null) {
                                    iAacKindFor = 1;
                                } else {
                                    int i16 = enhancedAudioReceiver.selectedIndex;
                                    if (i16 == 23) {
                                        iAacKindFor = i2;
                                    } else {
                                        if (i16 != 22) {
                                            throw new java.io.IOException("Unsupported APAC-session format " + enhancedAudioReceiver.selectedIndex);
                                        }
                                        iAacKindFor = 4;
                                    }
                                }
                                byte[] bArr7 = metadata2.getFields().get(8);
                                java.lang.Integer numValueOf2 = bArr7 != null ? java.lang.Integer.valueOf(companion.fpOpCheckedInt(bArr7)) : null;
                                if (iAacKindFor == 3) {
                                    iCoerceAtLeast = com.shilapi.xcertplay.airplay.BufferedPcmFormats.INSTANCE.samples(bArrFpFetchSound.length, numValueOf2);
                                } else {
                                    int iIntValue4 = numValueOf2 != null ? numValueOf2.intValue() : 1024;
                                    if (iIntValue4 != 1024) {
                                        throw new java.io.IOException("Enhanced APAC/AAC samples-per-frame invalid: " + iIntValue4);
                                    }
                                }
                                int iFpClipFramesAt48K = companion.fpClipFramesAt48K(metadata2.getFields().get(4));
                                int iFpClipFramesAt48K2 = companion.fpClipFramesAt48K(metadata2.getFields().get(5));
                                byte[] bArr8 = metadata2.getFields().get(12);
                                com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata metadata3 = metadata2;
                                int i17 = i15;
                                float fComputeSoundCheckGain = com.shilapi.xcertplay.media.ApacStreamEnvelope.INSTANCE.computeSoundCheckGain(enhancedAudioReceiver.soundCheckTargets, bArr8 != null ? java.lang.Integer.valueOf((int) companion.fpOpUnsigned(bArr8)) : null, metadata3.getFields().get(11));
                                if (format != null) {
                                    iIntValue = format.getChannels();
                                } else {
                                    iIntValue = (iAacKindFor == 3 || (numChannels = com.shilapi.xcertplay.airplay.CarPlayNativeProfile.INSTANCE.channels(enhancedAudioReceiver.selectedIndex)) == null) ? i2 : numChannels.intValue();
                                }
                                int i18 = iAacKindFor;
                                byte[] bArrPackIntoRtp = com.shilapi.xcertplay.media.ApacStreamEnvelope.INSTANCE.packIntoRtp(i3, jFpMediaClkToRtp, i18, enhancedAudioReceiver.selectedIndex, iFpClipFramesAt48K, iFpClipFramesAt48K2, fComputeSoundCheckGain, i17 != 0 ? null : bArrFpOpSelectCookie, bArrFpFetchSound);
                                int i19 = iFpClipFramesAt48K;
                                enhancedAudioReceiver.opened++;
                                long jNanoTime = java.lang.System.nanoTime();
                                int i20 = (i18 << 16) | (iIntValue & 255);
                                if (enhancedAudioReceiver.lastFormat != i20 || jNanoTime - enhancedAudioReceiver.lastReport >= com.shilapi.xcertplay.airplay.CarPlaySpeechState.SIRI_REQUEST_NANOS) {
                                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = enhancedAudioReceiver.log;
                                    long j3 = enhancedAudioReceiver.opened;
                                    int i21 = enhancedAudioReceiver.failures;
                                    int i22 = enhancedAudioReceiver.selectedIndex;
                                    java.lang.String strKindLabel = com.shilapi.xcertplay.media.ApacStreamEnvelope.INSTANCE.kindLabel(i18);
                                    byte[] bArr9 = metadata3.getFields().get(20);
                                    java.lang.Object objValueOf = bArr9 != null ? java.lang.Long.valueOf(companion.fpOpUnsigned(bArr9)) : "unknown";
                                    boolean z2 = z;
                                    java.lang.String str2 = java.lang.String.format(java.util.Locale.US, "%.3f", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Float.valueOf(fComputeSoundCheckGain)}, 1));
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                    int length = bArrFpFetchSound.length;
                                    int length2 = bArrFpOpSelectCookie != null ? bArrFpOpSelectCookie.length : i;
                                    java.lang.StringBuilder sb = new java.lang.StringBuilder("APAP transport: authenticated=");
                                    sb.append(j3);
                                    sb.append(" failures=");
                                    sb.append(i21);
                                    sb.append(" selectedIndex=");
                                    sb.append(i22);
                                    sb.append(" codec=");
                                    sb.append(strKindLabel);
                                    sb.append(" inputChannels=");
                                    sb.append(iIntValue);
                                    sb.append(" sourceIndex=");
                                    sb.append(objValueOf);
                                    sb.append(" samples=");
                                    sb.append(iCoerceAtLeast);
                                    sb.append(" trimStart=");
                                    i19 = i19;
                                    sb.append(i19);
                                    sb.append(" trimEnd=");
                                    sb.append(iFpClipFramesAt48K2);
                                    sb.append(" soundCheckGain=");
                                    sb.append(str2);
                                    sb.append(" audioBytes=");
                                    sb.append(length);
                                    sb.append(" cookieBytes=");
                                    sb.append(length2);
                                    sb.append(" metadataHeader=");
                                    sb.append(z2);
                                    function1.invoke(sb.toString());
                                    enhancedAudioReceiver = this;
                                    enhancedAudioReceiver.lastFormat = i20;
                                    enhancedAudioReceiver.lastReport = jNanoTime;
                                }
                                int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast((iCoerceAtLeast - i19) - iFpClipFramesAt48K2, i);
                                if (iCoerceAtLeast2 > 0) {
                                    iCoerceAtLeast = iCoerceAtLeast2;
                                }
                                if (com.shilapi.xcertplay.media.ApacStreamEnvelope.INSTANCE.isAacKind(i18) && com.shilapi.xcertplay.media.ApacStreamEnvelope.INSTANCE.aacSampleRate(i18) == 44100) {
                                    iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((int) (((((long) iCoerceAtLeast) * 48000) + 22050) / 44100), 1);
                                }
                                return new com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet(jFpMediaClkToRtp, i3, new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.APAC, 48000, enhancedAudioReceiver.apacSessionChannels, 103, "media", 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null), bArrPackIntoRtp, iCoerceAtLeast);
                            }
                            metadata = metadata2;
                            str = " cookieBytes=";
                            com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromIndex(java.lang.Integer.valueOf(enhancedAudioReceiver.selectedIndex));
                            boolean z3 = enhancedAudioReceiver.selectedIndex == 15;
                            if (z3) {
                                audioCodecKindCodec = com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM;
                            } else {
                                if (entryFromIndex == null || (audioCodecKindCodec = com.shilapi.xcertplay.airplay.AudioCodecKind.AAC_LC) == null) {
                                    audioCodecKindCodec = com.shilapi.xcertplay.airplay.DolbyAudioFormats.INSTANCE.codec(enhancedAudioReceiver.selectedIndex);
                                    if (audioCodecKindCodec == null) {
                                        throw new java.io.IOException("Unsupported enhanced audio format " + enhancedAudioReceiver.selectedIndex);
                                    }
                                }
                                bArr = metadata.getFields().get(8);
                                if (bArr != null) {
                                    numValueOf = java.lang.Integer.valueOf(companion.fpOpCheckedInt(bArr));
                                } else {
                                    numValueOf = null;
                                }
                                if (z3) {
                                    iIntValue2 = com.shilapi.xcertplay.airplay.BufferedPcmFormats.INSTANCE.samples(bArrFpFetchSound.length, numValueOf);
                                } else if (numValueOf != null) {
                                    iIntValue2 = numValueOf.intValue();
                                } else if (entryFromIndex != null) {
                                    iIntValue2 = 1024;
                                } else {
                                    iIntValue2 = enhancedAudioReceiver.setupSamples;
                                }
                                if (z3) {
                                    iIntValue3 = i2;
                                } else {
                                    if (entryFromIndex != null) {
                                        numChannels2 = java.lang.Integer.valueOf(entryFromIndex.getChannels());
                                    } else {
                                        numChannels2 = com.shilapi.xcertplay.airplay.DolbyAudioFormats.INSTANCE.channels(enhancedAudioReceiver.selectedIndex);
                                    }
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(numChannels2);
                                    iIntValue3 = numChannels2.intValue();
                                }
                                if (entryFromIndex == null && iIntValue2 != 1024) {
                                    throw new java.io.IOException("Enhanced AAC samples-per-frame invalid");
                                }
                                if (1 <= iIntValue2 || iIntValue2 >= 8193) {
                                    throw new java.io.IOException("Enhanced audio samples-per-frame invalid");
                                }
                                if (!audioCodecKindCodec.getDolby()) {
                                    break;
                                }
                                com.shilapi.xcertplay.media.DolbyBitstream.Header headerInspect = com.shilapi.xcertplay.media.DolbyBitstream.INSTANCE.inspect(bArrFpFetchSound);
                                if (headerInspect == null || headerInspect.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.AC3 || headerInspect.getSampleRate() != 48000) {
                                    int i23 = enhancedAudioReceiver.failures;
                                    enhancedAudioReceiver.failures = i23 + 1;
                                    if (i23 < 4) {
                                        enhancedAudioReceiver.log.invoke("Dolby transport: selectedIndex=" + enhancedAudioReceiver.selectedIndex + " packet rejected: no valid 48k EAC3 syncframe");
                                    }
                                } else {
                                    iIntValue2 = headerInspect.getSamples();
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(headerInspect.getJoc(), true)) {
                                        break;
                                    }
                                    audioCodecKindCodec = com.shilapi.xcertplay.airplay.AudioCodecKind.EAC3_JOC;
                                    break;
                                }
                            }
                            bArr = metadata.getFields().get(8);
                            if (bArr != null) {
                                numValueOf = java.lang.Integer.valueOf(companion.fpOpCheckedInt(bArr));
                            } else {
                                numValueOf = null;
                            }
                            if (z3) {
                                iIntValue2 = com.shilapi.xcertplay.airplay.BufferedPcmFormats.INSTANCE.samples(bArrFpFetchSound.length, numValueOf);
                            } else if (numValueOf != null) {
                                iIntValue2 = numValueOf.intValue();
                            } else if (entryFromIndex != null) {
                                iIntValue2 = 1024;
                            } else {
                                iIntValue2 = enhancedAudioReceiver.setupSamples;
                            }
                            if (z3) {
                                iIntValue3 = i2;
                            } else {
                                if (entryFromIndex != null) {
                                    numChannels2 = java.lang.Integer.valueOf(entryFromIndex.getChannels());
                                } else {
                                    numChannels2 = com.shilapi.xcertplay.airplay.DolbyAudioFormats.INSTANCE.channels(enhancedAudioReceiver.selectedIndex);
                                }
                                kotlin.jvm.internal.Intrinsics.checkNotNull(numChannels2);
                                iIntValue3 = numChannels2.intValue();
                            }
                            if (entryFromIndex == null) {
                            }
                            if (1 <= iIntValue2) {
                            }
                            throw new java.io.IOException("Enhanced audio samples-per-frame invalid");
                        }
                    }
                    dataInputStream = input;
                }
            } else {
                throw new java.io.IOException("Enhanced audio closed");
            }
        }
        byte[] bArr10 = new byte[bArrFpFetchSound.length + 12];
        bArr10[0] = -128;
        bArr10[1] = 96;
        bArr10[i2] = (byte) (i3 >>> 8);
        bArr10[3] = (byte) i3;
        int i24 = 0;
        while (i24 < 4) {
            bArr10[i24 + 4] = (byte) (jFpMediaClkToRtp >>> (24 - (i24 * 8)));
            i24++;
            str = str;
        }
        java.lang.String str3 = str;
        kotlin.collections.ArraysKt.copyInto$default(bArrFpFetchSound, bArr10, 12, 0, 0, 12, (java.lang.Object) null);
        enhancedAudioReceiver.opened++;
        long jNanoTime2 = java.lang.System.nanoTime();
        int i25 = enhancedAudioReceiver.lastFormat;
        int i26 = enhancedAudioReceiver.selectedIndex;
        if (i25 != i26 || jNanoTime2 - enhancedAudioReceiver.lastReport >= com.shilapi.xcertplay.airplay.CarPlaySpeechState.SIRI_REQUEST_NANOS) {
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function2 = enhancedAudioReceiver.log;
            long j4 = enhancedAudioReceiver.opened;
            int i27 = enhancedAudioReceiver.failures;
            byte[] bArr11 = metadata.getFields().get(20);
            java.lang.Object objValueOf2 = bArr11 != null ? java.lang.Long.valueOf(INSTANCE.fpOpUnsigned(bArr11)) : "unknown";
            int length3 = bArrFpFetchSound.length;
            byte[] bArr12 = metadata.getFields().get(18);
            function2.invoke("APAP transport: authenticated=" + j4 + " failures=" + i27 + " selectedIndex=" + i26 + " codec=" + audioCodecKindCodec + " inputChannels=" + iIntValue3 + " sourceIndex=" + objValueOf2 + " samples=" + iIntValue2 + " audioBytes=" + length3 + str3 + (bArr12 != null ? bArr12.length : 0) + " metadataHeader=" + z + "; selection-is-not-output-proof");
            enhancedAudioReceiver.lastFormat = enhancedAudioReceiver.selectedIndex;
            enhancedAudioReceiver.lastReport = jNanoTime2;
        }
        return new com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Packet(jFpMediaClkToRtp, i3, new com.shilapi.xcertplay.airplay.AudioFormat(audioCodecKindCodec, 48000, iIntValue3, 103, "media", 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null), bArr10, iIntValue2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.closed = true;
        kotlin.collections.ArraysKt.fill$default(this.key, (byte) 0, 0, 0, 6, (java.lang.Object) null);
        this.currentCookieId = null;
        this.currentCookie = null;
        this.cookies.clear();
    }

    /* JADX INFO: compiled from: EnhancedAudioReceiver.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J9\u0010\u0015\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/airplay/EnhancedAudioReceiver$Metadata;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fields", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tagIds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "audio", "<init>", "(Ljava/util/Map;Ljava/util/List;[B)V", "getFields", "()Ljava/util/Map;", "getTagIds", "()Ljava/util/List;", "getAudio", "()[B", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class Metadata {
        private final byte[] audio;
        private final java.util.Map<java.lang.Integer, byte[]> fields;
        private final java.util.List<java.lang.Long> tagIds;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata copy$default(com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata metadata, java.util.Map map, java.util.List list, byte[] bArr, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                map = metadata.fields;
            }
            if ((i & 2) != 0) {
                list = metadata.tagIds;
            }
            if ((i & 4) != 0) {
                bArr = metadata.audio;
            }
            return metadata.copy(map, list, bArr);
        }

        public final java.util.Map<java.lang.Integer, byte[]> component1() {
            return this.fields;
        }

        public final java.util.List<java.lang.Long> component2() {
            return this.tagIds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getAudio() {
            return this.audio;
        }

        public final com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata copy(java.util.Map<java.lang.Integer, byte[]> fields, java.util.List<java.lang.Long> tagIds, byte[] audio) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(fields, "fields");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tagIds, "tagIds");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audio, "audio");
            return new com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata(fields, tagIds, audio);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata metadata = (com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.fields, metadata.fields) && kotlin.jvm.internal.Intrinsics.areEqual(this.tagIds, metadata.tagIds) && kotlin.jvm.internal.Intrinsics.areEqual(this.audio, metadata.audio);
        }

        public int hashCode() {
            return (((this.fields.hashCode() * 31) + this.tagIds.hashCode()) * 31) + java.util.Arrays.hashCode(this.audio);
        }

        public java.lang.String toString() {
            return "Metadata(fields=" + this.fields + ", tagIds=" + this.tagIds + ", audio=" + java.util.Arrays.toString(this.audio) + ")";
        }

        public Metadata(java.util.Map<java.lang.Integer, byte[]> map, java.util.List<java.lang.Long> list, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "fields");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "tagIds");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "audio");
            this.fields = map;
            this.tagIds = list;
            this.audio = bArr;
        }

        public final byte[] fpFetchSound() {
            return this.audio;
        }

        public final java.util.List<java.lang.Long> fpFetchTagIds() {
            return this.tagIds;
        }

        public final java.util.Map<java.lang.Integer, byte[]> getFields() {
            return this.fields;
        }
    }

    private final com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata parse(byte[] data) throws java.io.IOException {
        kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.util.ArrayList arrayList = new java.util.ArrayList(8);
        for (int i = 0; i < 64; i++) {
            long j = parse$number(intRef, data);
            if (j == 0) {
                return new com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Metadata(linkedHashMap, arrayList, kotlin.collections.ArraysKt.copyOfRange(data, intRef.element, data.length));
            }
            long j2 = parse$number(intRef, data);
            if (j2 > data.length - intRef.element) {
                throw new java.io.IOException("Truncated enhanced audio metadata body");
            }
            arrayList.add(java.lang.Long.valueOf(j));
            if (kotlin.collections.SetsKt.setOf(new java.lang.Long[]{2L, 4L, 5L, 8L, 10L, 11L, 12L, 17L, 18L, 20L}).contains(java.lang.Long.valueOf(j)) && linkedHashMap.put(java.lang.Integer.valueOf((int) j), kotlin.collections.ArraysKt.copyOfRange(data, intRef.element, intRef.element + ((int) j2))) != null) {
                throw new java.io.IOException("Duplicate enhanced audio metadata");
            }
            intRef.element += (int) j2;
        }
        throw new java.io.IOException("Enhanced audio metadata field limit");
    }

    private static final long parse$number(kotlin.jvm.internal.Ref.IntRef intRef, byte[] bArr) throws java.io.IOException {
        long j = 0;
        for (int i = 0; i < 9; i++) {
            if (intRef.element == bArr.length) {
                throw new java.io.IOException("Truncated enhanced audio metadata");
            }
            int i2 = intRef.element;
            intRef.element = i2 + 1;
            byte b = bArr[i2];
            j |= ((long) (b & 127)) << (i * 7);
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw new java.io.IOException("Enhanced audio metadata integer overflow");
    }

    /* JADX INFO: compiled from: EnhancedAudioReceiver.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0016\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u000f\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ#\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/airplay/EnhancedAudioReceiver$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "COOKIE_LIMIT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "EMPTY_PACKET_LOG_LIMIT", "unsigned", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "checkedInt", "mediaTimeToRtp", "value", "scale", "trimFramesAt48k", "controlTime", "body", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/util/Map;)Ljava/lang/Long;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long fpOpUnsigned(byte[] bArr) throws java.io.IOException {
            int length = bArr.length;
            if (1 > length || length >= 9) {
                throw new java.io.IOException("Enhanced audio integer width invalid");
            }
            long j = 0;
            for (byte b : bArr) {
                j = (j << 8) | (((long) b) & 255);
            }
            return j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int fpOpCheckedInt(byte[] bArr) throws java.io.IOException {
            long jFpOpUnsigned = fpOpUnsigned(bArr);
            if (0 > jFpOpUnsigned || jFpOpUnsigned >= 2147483648L) {
                throw new java.io.IOException("Enhanced audio integer out of range");
            }
            return (int) jFpOpUnsigned;
        }

        public final long fpMediaClkToRtp(long j, int i) throws java.io.IOException {
            if (i <= 0) {
                throw new java.io.IOException("Enhanced audio timescale invalid");
            }
            java.math.BigInteger[] bigIntegerArrDivideAndRemainder = java.math.BigInteger.valueOf(j).multiply(java.math.BigInteger.valueOf(48000L)).divideAndRemainder(java.math.BigInteger.valueOf(i));
            kotlin.jvm.internal.Intrinsics.checkNotNull(bigIntegerArrDivideAndRemainder);
            java.math.BigInteger bigIntegerSubtract = bigIntegerArrDivideAndRemainder[0];
            if (bigIntegerArrDivideAndRemainder[1].signum() < 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(bigIntegerSubtract);
                java.math.BigInteger bigInteger = java.math.BigInteger.ONE;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigInteger, "ONE");
                bigIntegerSubtract = bigIntegerSubtract.subtract(bigInteger);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerSubtract, "subtract(...)");
            }
            return bigIntegerSubtract.and(java.math.BigInteger.valueOf(4294967295L)).longValue();
        }

        public final int fpClipFramesAt48K(byte[] bArr) {
            if (bArr != null && bArr.length >= 12) {
                java.nio.ByteBuffer byteBufferWrap = java.nio.ByteBuffer.wrap(bArr);
                long j = byteBufferWrap.getLong();
                int i = byteBufferWrap.getInt();
                if (j > 0 && i > 0) {
                    return kotlin.ranges.RangesKt.coerceAtLeast(java.math.BigInteger.valueOf(j).multiply(java.math.BigInteger.valueOf(48000L)).divide(java.math.BigInteger.valueOf(i)).min(java.math.BigInteger.valueOf(8192L)).intValue(), 0);
                }
            }
            return 0;
        }

        public final java.lang.Long fpControlClk(java.util.Map<java.lang.String, ? extends java.lang.Object> map) throws java.io.IOException {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "body");
            java.lang.Object obj = map.get("rtpTime");
            java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
            if (number != null) {
                return java.lang.Long.valueOf(number.longValue() & 4294967295L);
            }
            java.lang.Object obj2 = map.get("mediaTimeValue");
            java.lang.Number number2 = obj2 instanceof java.lang.Number ? (java.lang.Number) obj2 : null;
            if (number2 == null) {
                return null;
            }
            long jLongValue = number2.longValue();
            com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Companion companion = com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.INSTANCE;
            java.lang.Object obj3 = map.get("mediaTimeScale");
            java.lang.Number number3 = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
            if (number3 != null) {
                return java.lang.Long.valueOf(companion.fpMediaClkToRtp(jLongValue, number3.intValue()));
            }
            throw new java.io.IOException("Media timescale missing");
        }
    }
}
