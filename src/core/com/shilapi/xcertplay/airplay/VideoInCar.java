package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: VideoInCar.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002?@B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u0011J\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 J$\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u0011J(\u0010#\u001a\u0004\u0018\u00010$2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\b\b\u0002\u0010\u001d\u001a\u00020\u0011J#\u0010&\u001a\u0004\u0018\u00010\r2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"¢\u0006\u0002\u0010'J2\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\b\u0010)\u001a\u0004\u0018\u00010\u00012\b\u0010*\u001a\u0004\u0018\u00010\u00012\b\u0010+\u001a\u0004\u0018\u00010,J\u001e\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\b\u0010)\u001a\u0004\u0018\u00010\u0001J2\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\b\u0010)\u001a\u0004\u0018\u00010\u00012\b\u0010/\u001a\u0004\u0018\u00010\u00012\b\u0010+\u001a\u0004\u0018\u00010,J&\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\b\u0010*\u001a\u0004\u0018\u00010\u00012\u0006\u00101\u001a\u00020\rJ&\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\u0006\u00103\u001a\u00020\u00112\b\u0010*\u001a\u0004\u0018\u00010\u0001J\u001c\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\u0006\u00105\u001a\u000206JP\u00107\u001a:\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"08j\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"`92\u0006\u0010:\u001a\u0002062\u0006\u0010;\u001a\u000206H\u0002J(\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"*\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"H\u0002J\u001f\u00105\u001a\u0004\u0018\u0001062\u000e\u0010=\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\"H\u0002¢\u0006\u0002\u0010>R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/shilapi/xcertplay/airplay/VideoInCar;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "FEATURE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "UI_URL", "SETTINGS_CHANNEL_UUID", "REMOTE_CONTROL_UUIDS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getREMOTE_CONTROL_UUIDS", "()Ljava/util/Set;", "ERROR_NETWORK", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ERROR_DECODER", "ERROR_INCOMPATIBLE_ASSET", "allowed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getAllowed", "()Z", "setAllowed", "(Z)V", "ADDITIONAL_FEATURE_BITS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "APP_SCHEME", "Lkotlin/text/Regex;", "NOT_APP_SCHEMES", "isPlayableUrl", "url", "iphoneLoadsAppSchemes", "featuresEx", "legacyFeatures", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "info", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "parseItem", "Lcom/shilapi/xcertplay/airplay/VideoInCar$Item;", "message", "seekMillis", "(Ljava/util/Map;)Ljava/lang/Integer;", "playbackInfoResponse", "messageId", "itemUuid", "state", "Lcom/shilapi/xcertplay/airplay/VideoInCar$PlayerState;", "seekResponse", "propertyResponse", "key", "errorNotification", "code", "playbackStateNotification", "playing", "cmTime", "seconds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "range", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "start", "duration", "withoutNulls", "time", "(Ljava/util/Map;)Ljava/lang/Double;", "Item", "PlayerState", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VideoInCar {
    public static final int ERROR_DECODER = -12911;
    public static final int ERROR_INCOMPATIBLE_ASSET = -12927;
    public static final int ERROR_NETWORK = -17221;
    public static final java.lang.String FEATURE = "videoPlayback";
    public static final java.lang.String SETTINGS_CHANNEL_UUID = "BB493F61-A6B8-4769-8D74-80C23A9F71C4";
    public static final java.lang.String UI_URL = "videoplayback:";
    private static volatile boolean allowed;
    public static final com.shilapi.xcertplay.airplay.VideoInCar INSTANCE = new com.shilapi.xcertplay.airplay.VideoInCar();
    private static final java.util.Set<java.lang.String> REMOTE_CONTROL_UUIDS = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"A6B27562-B43A-4F2D-B75F-82391E250194", "E3DC3EA6-E6C3-4B30-847C-B7ACFEBEA654"});
    private static final java.util.List<java.lang.Integer> ADDITIONAL_FEATURE_BITS = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{0, 64});
    private static final kotlin.text.Regex APP_SCHEME = new kotlin.text.Regex("[a-z][a-z0-9+.-]*");
    private static final java.util.Set<java.lang.String> NOT_APP_SCHEMES = kotlin.collections.SetsKt.setOf(new java.lang.String[]{"file", "content", "asset", "rawresource", "android.resource", "skd"});

    private VideoInCar() {
    }

    public final java.util.Set<java.lang.String> fpFetchUuids() {
        return REMOTE_CONTROL_UUIDS;
    }

    public final void fpAssignAllowed(boolean z) {
        allowed = z;
    }

    public final boolean getAllowed() {
        return allowed;
    }

    public static /* synthetic */ boolean isPlayableUrl$default(com.shilapi.xcertplay.airplay.VideoInCar videoInCar, java.lang.String str, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return videoInCar.fpVerifyPlayableUri(str, z);
    }

    public final boolean fpVerifyPlayableUri(java.lang.String str, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "url");
        java.lang.String lowerCase = kotlin.text.StringsKt.substringBefore(str, ':', com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO).toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, "http") || kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, "https")) {
            return true;
        }
        return z && APP_SCHEME.matches(lowerCase) && !NOT_APP_SCHEMES.contains(lowerCase);
    }

    public final java.lang.String featuresEx(long legacyFeatures) {
        java.util.List listEmptyList;
        java.math.BigInteger bigIntegerValueOf = java.math.BigInteger.valueOf(legacyFeatures);
        java.util.Iterator<T> it = ADDITIONAL_FEATURE_BITS.iterator();
        while (it.hasNext()) {
            bigIntegerValueOf = bigIntegerValueOf.setBit(((java.lang.Number) it.next()).intValue());
        }
        byte[] byteArray = bigIntegerValueOf.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        byte[] bArrReversedArray = kotlin.collections.ArraysKt.reversedArray(byteArray);
        for (int lastIndex = kotlin.collections.ArraysKt.getLastIndex(bArrReversedArray); -1 < lastIndex; lastIndex--) {
            if (bArrReversedArray[lastIndex] != 0) {
                listEmptyList = kotlin.collections.ArraysKt.take(bArrReversedArray, lastIndex + 1);
                return com.shilapi.xcertplay.compat.Base64Compat.INSTANCE.encode(kotlin.collections.CollectionsKt.toByteArray(listEmptyList));
            }
        }
        listEmptyList = kotlin.collections.CollectionsKt.emptyList();
        return com.shilapi.xcertplay.compat.Base64Compat.INSTANCE.encode(kotlin.collections.CollectionsKt.toByteArray(listEmptyList));
    }

    public final java.util.Map<java.lang.String, java.lang.Object> info(long legacyFeatures, boolean allowed2) {
        return kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("videoPlaybackAllowed", java.lang.Boolean.valueOf(allowed2)), kotlin.TuplesKt.to("featuresEx", featuresEx(legacyFeatures)), kotlin.TuplesKt.to("playbackCapabilities", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("supportsOfflineHLS", false), kotlin.TuplesKt.to("supportsAirPlayVideoWithSharePlay", false), kotlin.TuplesKt.to("supportsInterstitials", false), kotlin.TuplesKt.to("supportsIntegratedTimeline", false), kotlin.TuplesKt.to("supportsAVMetrics", false), kotlin.TuplesKt.to("supportsUIForAudioOnlyContent", true), kotlin.TuplesKt.to("supportsFPSSecureStop", false)}))});
    }

    /* JADX INFO: compiled from: VideoInCar.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/airplay/VideoInCar$Item;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "uuid", "url", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "startMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/Object;Ljava/lang/String;I)V", "getUuid", "()Ljava/lang/Object;", "getUrl", "()Ljava/lang/String;", "getStartMillis", "()I", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Item {
        private final int startMillis;
        private final java.lang.String url;
        private final java.lang.Object uuid;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.VideoInCar.Item copy$default(com.shilapi.xcertplay.airplay.VideoInCar.Item item, java.lang.Object obj, java.lang.String str, int i, int i2, java.lang.Object obj2) {
            if ((i2 & 1) != 0) {
                obj = item.uuid;
            }
            if ((i2 & 2) != 0) {
                str = item.url;
            }
            if ((i2 & 4) != 0) {
                i = item.startMillis;
            }
            return item.copy(obj, str, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.Object getUuid() {
            return this.uuid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStartMillis() {
            return this.startMillis;
        }

        public final com.shilapi.xcertplay.airplay.VideoInCar.Item copy(java.lang.Object uuid, java.lang.String url, int startMillis) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
            return new com.shilapi.xcertplay.airplay.VideoInCar.Item(uuid, url, startMillis);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.VideoInCar.Item)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.VideoInCar.Item item = (com.shilapi.xcertplay.airplay.VideoInCar.Item) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.uuid, item.uuid) && kotlin.jvm.internal.Intrinsics.areEqual(this.url, item.url) && this.startMillis == item.startMillis;
        }

        public int hashCode() {
            java.lang.Object obj = this.uuid;
            return ((((obj == null ? 0 : obj.hashCode()) * 31) + this.url.hashCode()) * 31) + java.lang.Integer.hashCode(this.startMillis);
        }

        public java.lang.String toString() {
            return "Item(uuid=" + this.uuid + ", url=" + this.url + ", startMillis=" + this.startMillis + ")";
        }

        public Item(java.lang.Object obj, java.lang.String str, int i) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "url");
            this.uuid = obj;
            this.url = str;
            this.startMillis = i;
        }

        public final int fpFetchLaunchMs() {
            return this.startMillis;
        }

        public final java.lang.String getUrl() {
            return this.url;
        }

        public final java.lang.Object getUuid() {
            return this.uuid;
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.airplay.VideoInCar.Item parseItem$default(com.shilapi.xcertplay.airplay.VideoInCar videoInCar, java.util.Map map, boolean z, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return videoInCar.fpDecodeEntry(map, z);
    }

    public final com.shilapi.xcertplay.airplay.VideoInCar.Item fpDecodeEntry(java.util.Map<java.lang.String, ? extends java.lang.Object> map, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "message");
        java.lang.Object obj = map.get("item");
        java.lang.Double dFpOpSeconds = null;
        java.util.Map map2 = obj instanceof java.util.Map ? (java.util.Map) obj : null;
        if (map2 == null) {
            return null;
        }
        java.lang.Object obj2 = map2.get("Content-Location");
        java.lang.String str = obj2 instanceof java.lang.String ? (java.lang.String) obj2 : null;
        if (str == null || !fpVerifyPlayableUri(str, z)) {
            return null;
        }
        java.lang.Object obj3 = map2.get("Start-Position-Seconds");
        java.lang.Number number = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
        if (number != null) {
            dFpOpSeconds = java.lang.Double.valueOf(number.doubleValue());
        } else {
            java.lang.Object obj4 = map2.get("Start-Position");
            java.util.Map<?, ?> map3 = obj4 instanceof java.util.Map ? (java.util.Map) obj4 : null;
            if (map3 != null) {
                dFpOpSeconds = fpOpSeconds(map3);
            }
        }
        return new com.shilapi.xcertplay.airplay.VideoInCar.Item(map2.get("uuid"), str, dFpOpSeconds != null ? (int) kotlin.ranges.RangesKt.coerceIn((long) (dFpOpSeconds.doubleValue() * ((double) 1000)), 0L, 2147483647L) : 0);
    }

    public final java.lang.Integer fpJumpMs(java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        java.lang.Double dFpOpSeconds;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "message");
        java.lang.Object obj = map.get("time");
        java.util.Map<?, ?> map2 = obj instanceof java.util.Map ? (java.util.Map) obj : null;
        if (map2 == null || (dFpOpSeconds = fpOpSeconds(map2)) == null) {
            return null;
        }
        return java.lang.Integer.valueOf((int) kotlin.ranges.RangesKt.coerceIn((long) (dFpOpSeconds.doubleValue() * ((double) 1000)), 0L, 2147483647L));
    }

    /* JADX INFO: compiled from: VideoInCar.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/airplay/VideoInCar$PlayerState;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "prepared", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "playing", "positionSeconds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "durationSeconds", "bufferedSeconds", "<init>", "(ZZDDD)V", "getPrepared", "()Z", "getPlaying", "getPositionSeconds", "()D", "getDurationSeconds", "getBufferedSeconds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PlayerState {
        private final double bufferedSeconds;
        private final double durationSeconds;
        private final boolean playing;
        private final double positionSeconds;
        private final boolean prepared;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.VideoInCar.PlayerState copy$default(com.shilapi.xcertplay.airplay.VideoInCar.PlayerState playerState, boolean z, boolean z2, double d, double d2, double d3, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                z = playerState.prepared;
            }
            if ((i & 2) != 0) {
                z2 = playerState.playing;
            }
            if ((i & 4) != 0) {
                d = playerState.positionSeconds;
            }
            if ((i & 8) != 0) {
                d2 = playerState.durationSeconds;
            }
            if ((i & 16) != 0) {
                d3 = playerState.bufferedSeconds;
            }
            double d4 = d3;
            double d5 = d2;
            return playerState.copy(z, z2, d, d5, d4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getPrepared() {
            return this.prepared;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPlaying() {
            return this.playing;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final double getPositionSeconds() {
            return this.positionSeconds;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getDurationSeconds() {
            return this.durationSeconds;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final double getBufferedSeconds() {
            return this.bufferedSeconds;
        }

        public final com.shilapi.xcertplay.airplay.VideoInCar.PlayerState copy(boolean prepared, boolean playing, double positionSeconds, double durationSeconds, double bufferedSeconds) {
            return new com.shilapi.xcertplay.airplay.VideoInCar.PlayerState(prepared, playing, positionSeconds, durationSeconds, bufferedSeconds);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.VideoInCar.PlayerState)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.VideoInCar.PlayerState playerState = (com.shilapi.xcertplay.airplay.VideoInCar.PlayerState) other;
            return this.prepared == playerState.prepared && this.playing == playerState.playing && java.lang.Double.compare(this.positionSeconds, playerState.positionSeconds) == 0 && java.lang.Double.compare(this.durationSeconds, playerState.durationSeconds) == 0 && java.lang.Double.compare(this.bufferedSeconds, playerState.bufferedSeconds) == 0;
        }

        public int hashCode() {
            return (((((((java.lang.Boolean.hashCode(this.prepared) * 31) + java.lang.Boolean.hashCode(this.playing)) * 31) + java.lang.Double.hashCode(this.positionSeconds)) * 31) + java.lang.Double.hashCode(this.durationSeconds)) * 31) + java.lang.Double.hashCode(this.bufferedSeconds);
        }

        public java.lang.String toString() {
            return "PlayerState(prepared=" + this.prepared + ", playing=" + this.playing + ", positionSeconds=" + this.positionSeconds + ", durationSeconds=" + this.durationSeconds + ", bufferedSeconds=" + this.bufferedSeconds + ")";
        }

        public PlayerState(boolean z, boolean z2, double d, double d2, double d3) {
            this.prepared = z;
            this.playing = z2;
            this.positionSeconds = d;
            this.durationSeconds = d2;
            this.bufferedSeconds = d3;
        }

        public final boolean fpFetchPrepared() {
            return this.prepared;
        }

        public final boolean getPlaying() {
            return this.playing;
        }

        public final double fpFetchPosSeconds() {
            return this.positionSeconds;
        }

        public final double fpFetchDurationSeconds() {
            return this.durationSeconds;
        }

        public final double fpFetchBufferedSeconds() {
            return this.bufferedSeconds;
        }
    }

    public final java.util.Map<java.lang.String, java.lang.Object> fpPlaybackMetaResp(java.lang.Object obj, java.lang.Object obj2, com.shilapi.xcertplay.airplay.VideoInCar.PlayerState playerState) {
        java.lang.String str;
        boolean z = playerState != null && playerState.fpFetchPrepared();
        double dFpFetchDurationSeconds = playerState != null ? playerState.fpFetchDurationSeconds() : 0.0d;
        kotlin.Pair[] pairArr = new kotlin.Pair[4];
        pairArr[0] = kotlin.TuplesKt.to("item", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("uuid", obj2)}));
        pairArr[1] = kotlin.TuplesKt.to("rate", java.lang.Double.valueOf((playerState == null || !playerState.getPlaying()) ? 0.0d : 1.0d));
        pairArr[2] = kotlin.TuplesKt.to("readyToPlay", java.lang.Boolean.valueOf(z));
        pairArr[3] = kotlin.TuplesKt.to("playbackLikelyToKeepUp", java.lang.Boolean.valueOf(z));
        java.util.LinkedHashMap linkedHashMapLinkedMapOf = kotlin.collections.MapsKt.linkedMapOf(pairArr);
        if (playerState != null && z) {
            java.util.LinkedHashMap linkedHashMap = linkedHashMapLinkedMapOf;
            linkedHashMap.put("position", fpCmClk(playerState.fpFetchPosSeconds()));
            linkedHashMap.put("duration", fpCmClk(dFpFetchDurationSeconds));
            linkedHashMap.put("seekableTimeRanges", kotlin.collections.CollectionsKt.listOf(range(0.0d, dFpFetchDurationSeconds)));
            linkedHashMap.put("loadedTimeRanges", kotlin.collections.CollectionsKt.listOf(range(0.0d, playerState.fpFetchBufferedSeconds())));
        }
        java.util.LinkedHashMap linkedHashMap2 = linkedHashMapLinkedMapOf;
        linkedHashMap2.put("droppedVideoFrames", 0L);
        linkedHashMap2.put("totalVideoFrames", 0L);
        linkedHashMap2.put("decodedFrameCount", 0L);
        if (playerState == null || !z) {
            str = "loading";
        } else {
            str = playerState.getPlaying() ? "playing" : "paused";
        }
        linkedHashMap2.put("playbackState", str);
        linkedHashMap2.put("interstitialInfo", new java.util.LinkedHashMap());
        return fpOpWithoutNulls(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("info", linkedHashMapLinkedMapOf), kotlin.TuplesKt.to("kind", "response"), kotlin.TuplesKt.to("type", "playbackInfo"), kotlin.TuplesKt.to("messageID", obj)}));
    }

    public final java.util.Map<java.lang.String, java.lang.Object> fpJumpResp(java.lang.Object obj) {
        return fpOpWithoutNulls(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "seek"), kotlin.TuplesKt.to("kind", "response"), kotlin.TuplesKt.to("messageID", obj)}));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    public final java.util.Map<java.lang.String, java.lang.Object> fpPropertyResp(java.lang.Object obj, java.lang.Object obj2, com.shilapi.xcertplay.airplay.VideoInCar.PlayerState playerState) {
        java.lang.Object objListOf;
        boolean z = playerState != null && playerState.fpFetchPrepared();
        if (kotlin.jvm.internal.Intrinsics.areEqual(obj2, "hasEnabledAudio")) {
            objListOf = true;
        } else if (kotlin.jvm.internal.Intrinsics.areEqual(obj2, "muted")) {
            objListOf = false;
        } else if (kotlin.jvm.internal.Intrinsics.areEqual(obj2, "seekableTimeRanges")) {
            if (z) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(playerState);
                objListOf = kotlin.collections.CollectionsKt.listOf(range(0.0d, playerState.fpFetchDurationSeconds()));
            } else {
                objListOf = null;
            }
        } else if (kotlin.jvm.internal.Intrinsics.areEqual(obj2, "loadedTimeRanges") && z) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(playerState);
            objListOf = kotlin.collections.CollectionsKt.listOf(range(0.0d, playerState.fpFetchBufferedSeconds()));
        } else {
            objListOf = null;
        }
        return fpOpWithoutNulls(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("key", obj2), kotlin.TuplesKt.to("value", objListOf), kotlin.TuplesKt.to("kind", "response"), kotlin.TuplesKt.to("type", "property"), kotlin.TuplesKt.to("messageID", obj)}));
    }

    public final java.util.Map<java.lang.String, java.lang.Object> fpFaultAlert(java.lang.Object obj, int i) {
        return fpOpWithoutNulls(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR), kotlin.TuplesKt.to(com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("domain", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO), kotlin.TuplesKt.to("code", java.lang.Long.valueOf(i))})), kotlin.TuplesKt.to("uuid", obj)}));
    }

    public final java.util.Map<java.lang.String, java.lang.Object> fpPlaybackPhaseAlert(boolean z, java.lang.Object obj) {
        return z ? fpOpWithoutNulls(kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "playbackState"), kotlin.TuplesKt.to("name", "playing"), kotlin.TuplesKt.to("item", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("uuid", obj)}))})) : kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "playbackState"), kotlin.TuplesKt.to("name", "paused")});
    }

    public final java.util.Map<java.lang.String, java.lang.Object> fpCmClk(double d) {
        return kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("value", java.lang.Long.valueOf(java.lang.Math.round(d * ((double) 1000)))), kotlin.TuplesKt.to("timescale", 1000L), kotlin.TuplesKt.to("flags", 1L), kotlin.TuplesKt.to("epoch", 0L)});
    }

    private final java.util.LinkedHashMap<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>> range(double start, double duration) {
        return kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("start", fpCmClk(start)), kotlin.TuplesKt.to("duration", fpCmClk(duration))});
    }

    private static final java.lang.Object withoutNulls$strip(java.lang.Object obj) {
        if (!(obj instanceof java.util.Map)) {
            if (!(obj instanceof java.util.List)) {
                return obj;
            }
            java.util.List listFilterNotNull = kotlin.collections.CollectionsKt.filterNotNull((java.lang.Iterable) obj);
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listFilterNotNull, 10));
            java.util.Iterator it = listFilterNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(withoutNulls$strip(it.next()));
            }
            return arrayList;
        }
        java.util.Set setEntrySet = ((java.util.Map) obj).entrySet();
        java.util.ArrayList<java.util.Map.Entry> arrayList2 = new java.util.ArrayList();
        for (java.lang.Object obj2 : setEntrySet) {
            if (((java.util.Map.Entry) obj2).getValue() != null) {
                arrayList2.add(obj2);
            }
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.util.Map.Entry entry : arrayList2) {
            kotlin.Pair pair = kotlin.TuplesKt.to(java.lang.String.valueOf(entry.getKey()), withoutNulls$strip(entry.getValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    private final java.util.Map<java.lang.String, java.lang.Object> fpOpWithoutNulls(java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        java.lang.Object objWithoutNulls$strip = withoutNulls$strip(map);
        kotlin.jvm.internal.Intrinsics.checkNotNull(objWithoutNulls$strip, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
        return (java.util.Map) objWithoutNulls$strip;
    }

    private final java.lang.Double fpOpSeconds(java.util.Map<?, ?> map) {
        java.lang.Object obj = map.get("value");
        java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
        if (number != null) {
            double dDoubleValue = number.doubleValue();
            java.lang.Object obj2 = map.get("timescale");
            java.lang.Number number2 = obj2 instanceof java.lang.Number ? (java.lang.Number) obj2 : null;
            if (number2 != null) {
                java.lang.Double dValueOf = java.lang.Double.valueOf(number2.doubleValue());
                if (dValueOf.doubleValue() <= 0.0d) {
                    dValueOf = null;
                }
                if (dValueOf != null) {
                    return java.lang.Double.valueOf(dDoubleValue / dValueOf.doubleValue());
                }
            }
        }
        return null;
    }
}
