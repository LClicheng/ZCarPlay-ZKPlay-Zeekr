package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayLyrics.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000  2\u00020\u0001:\u0001 B1\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J)\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0002\u0010\u0014J1\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0002\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0002J\u0018\u0010\u001e\u001a\n \u001f*\u0004\u0018\u00010\u00040\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/LrcLibClient;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "open", "Ljava/net/URL;", "Ljava/net/HttpURLConnection;", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "value", "lastMatchedArtist", "getLastMatchedArtist", "()Ljava/lang/String;", "fetch", "title", "artist", "durationMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/String;", "fromLrcCx", "fromLrcLib", "candidate", "song", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Ljava/lang/String;", "synced", "get", "address", "encode", "kotlin.jvm.PlatformType", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LrcLibClient {
    public static final java.lang.String BASE = "https://lrclib.net/api";
    public static final int CONNECT_TIMEOUT_MILLIS = 2500;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.LrcLibClient.Companion INSTANCE = new com.shilapi.xcertplay.LrcLibClient.Companion(null);
    private static final java.util.List<java.lang.String> JSON_LYRIC_KEYS = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"lrc", "lyric", "syncedLyrics", "lyrics"});
    private static final java.lang.String LRC_CX = "https://api.lrc.cx/lyrics";
    public static final int MAX_BODY_BYTES = 524288;
    public static final int READ_TIMEOUT_MILLIS = 3500;
    public static final java.lang.String USER_AGENT = "ZCarPlay";
    private volatile java.lang.String lastMatchedArtist;
    private final kotlin.jvm.functions.Function1<java.net.URL, java.net.HttpURLConnection> open;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> report;

    /* JADX WARN: Multi-variable type inference failed */
    public LrcLibClient(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super java.net.URL, ? extends java.net.HttpURLConnection> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "open");
        this.report = function1;
        this.open = function2;
        this.lastMatchedArtist = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
    }

    public /* synthetic */ LrcLibClient(kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.LrcLibClient$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.LrcLibClient._init_$lambda$0((java.lang.String) obj);
            }
        } : function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: fpFetchFinalMatchedArtist, reason: from getter */
    public final java.lang.String getLastMatchedArtist() {
        return this.lastMatchedArtist;
    }

    public final java.lang.String fetch(final java.lang.String title, final java.lang.String artist, final java.lang.Long durationMillis) throws java.lang.Throwable {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(title, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(artist, "artist");
        this.lastMatchedArtist = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        kotlin.Pair pair = kotlin.TuplesKt.to("lrc.cx", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.LrcLibClient$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.LrcLibClient.fetch$lambda$2(this.f$0, title, artist, durationMillis);
            }
        });
        kotlin.Pair pair2 = kotlin.TuplesKt.to("lrclib", new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.LrcLibClient$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return this.f$0.fpOpFromLrcLib(title, artist, durationMillis);
            }
        });
        java.lang.Throwable th = null;
        for (kotlin.Pair pair3 : (durationMillis == null || durationMillis.longValue() <= 0) ? kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[]{pair, pair2}) : kotlin.collections.CollectionsKt.listOf(new kotlin.Pair[]{pair2, pair})) {
            java.lang.String str = (java.lang.String) pair3.component1();
            try {
                java.lang.String str2 = (java.lang.String) ((kotlin.jvm.functions.Function0) pair3.component2()).invoke();
                if (str2 != null) {
                    this.report.invoke("Lyrics: provider=" + str + " recordingDurationMatched=" + (kotlin.jvm.internal.Intrinsics.areEqual(str, "lrclib") && durationMillis != null));
                    return str2;
                }
                continue;
            } catch (java.lang.InterruptedException e) {
                java.lang.Thread.currentThread().interrupt();
                throw e;
            } catch (java.lang.Throwable th2) {
                if (th == null) {
                    th = th2;
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
        if (th == null) {
            return null;
        }
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String fetch$lambda$2(com.shilapi.xcertplay.LrcLibClient lrcLibClient, java.lang.String str, java.lang.String str2, java.lang.Long l) {
        java.lang.String strFpOpFromLrcCx = lrcLibClient.fpOpFromLrcCx(str, str2);
        if (strFpOpFromLrcCx == null || !com.shilapi.xcertplay.LrcParser.INSTANCE.fpOpFits(com.shilapi.xcertplay.LrcParser.INSTANCE.parse(strFpOpFromLrcCx), l)) {
            return null;
        }
        return strFpOpFromLrcCx;
    }

    private final java.lang.String fpOpFromLrcCx(java.lang.String str, java.lang.String str2) {
        java.lang.String str3 = get("https://api.lrc.cx/lyrics?title=" + encode(str) + "&artist=" + encode(str2));
        if (str3 != null) {
            return INSTANCE.fpOpLrcIn(str3);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0050  */
    public final java.lang.String fpOpFromLrcLib(java.lang.String str, java.lang.String str2, final java.lang.Long l) {
        java.lang.String str3;
        java.lang.String strCandidate;
        java.lang.String str4 = "track_name=" + encode(str) + "&artist_name=" + encode(str2);
        if (l == null) {
            str3 = null;
        } else {
            java.lang.Long l2 = l.longValue() > 0 ? l : null;
            if (l2 != null) {
                str3 = "&duration=" + ((l2.longValue() + ((long) com.shilapi.xcertplay.settings.ZCarPlayDashboard.HERO_ART_MIN_WIDTH_DP)) / ((long) 1000));
            } else {
                str3 = null;
            }
        }
        if (str3 == null) {
            str3 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String str5 = get("https://lrclib.net/api/get?" + str4 + str3);
        if (str5 != null && (strCandidate = candidate(new org.json.JSONObject(str5), str, str2, l)) != null) {
            return strCandidate;
        }
        java.lang.String str6 = get("https://lrclib.net/api/search?" + str4);
        if (str6 == null) {
            return null;
        }
        org.json.JSONArray jSONArray = new org.json.JSONArray(str6);
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, jSONArray.length());
        java.util.ArrayList arrayList = new java.util.ArrayList();
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            org.json.JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(it.nextInt());
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(jSONObjectOptJSONObject);
            }
        }
        java.util.Iterator it2 = kotlin.collections.CollectionsKt.sortedWith(arrayList, new java.util.Comparator() { // from class: com.shilapi.xcertplay.LrcLibClient$fromLrcLib$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                double dAbs;
                org.json.JSONObject jSONObject = (org.json.JSONObject) t;
                java.lang.Long l3 = l;
                double dAbs2 = 0.0d;
                if (l3 != null) {
                    dAbs = java.lang.Math.abs((jSONObject.optDouble("duration", 0.0d) * ((double) 1000)) - l3.longValue());
                } else {
                    dAbs = 0.0d;
                }
                java.lang.Double dValueOf = java.lang.Double.valueOf(dAbs);
                org.json.JSONObject jSONObject2 = (org.json.JSONObject) t2;
                java.lang.Long l4 = l;
                if (l4 != null) {
                    dAbs2 = java.lang.Math.abs((jSONObject2.optDouble("duration", 0.0d) * ((double) 1000)) - l4.longValue());
                }
                return kotlin.comparisons.ComparisonsKt.compareValues(dValueOf, java.lang.Double.valueOf(dAbs2));
            }
        }).iterator();
        while (it2.hasNext()) {
            java.lang.String strCandidate2 = candidate((org.json.JSONObject) it2.next(), str, str2, l);
            if (strCandidate2 != null) {
                return strCandidate2;
            }
        }
        return null;
    }

    private final java.lang.String candidate(org.json.JSONObject song, java.lang.String title, java.lang.String artist, java.lang.Long durationMillis) {
        java.lang.String strOptString = song.optString("trackName");
        java.lang.String strOptString2 = song.optString("artistName");
        double dOptDouble = song.optDouble("duration", 0.0d);
        if (durationMillis != null && durationMillis.longValue() > 0 && dOptDouble > 0.0d && java.lang.Math.abs((((double) 1000) * dOptDouble) - durationMillis.longValue()) > 4000.0d) {
            return null;
        }
        boolean z = durationMillis != null && durationMillis.longValue() > 0 && dOptDouble > 0.0d && java.lang.Math.abs((dOptDouble * ((double) 1000)) - ((double) durationMillis.longValue())) <= 3000.0d;
        com.shilapi.xcertplay.LyricMatcher lyricMatcher = com.shilapi.xcertplay.LyricMatcher.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
        if (!lyricMatcher.fpHeadingMatches(title, strOptString, z)) {
            return null;
        }
        com.shilapi.xcertplay.LyricMatcher lyricMatcher2 = com.shilapi.xcertplay.LyricMatcher.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString2);
        if (!com.shilapi.xcertplay.LyricMatcher.artistMatches$default(lyricMatcher2, artist, strOptString2, null, 4, null)) {
            return null;
        }
        java.lang.String strFpOpSynced = fpOpSynced(song);
        if (strFpOpSynced != null) {
            if (!com.shilapi.xcertplay.LrcParser.INSTANCE.fpOpFits(com.shilapi.xcertplay.LrcParser.INSTANCE.parse(strFpOpSynced), durationMillis)) {
                strFpOpSynced = null;
            }
            if (strFpOpSynced != null) {
                this.lastMatchedArtist = strOptString2;
                return strFpOpSynced;
            }
        }
        return null;
    }

    private final java.lang.String fpOpSynced(org.json.JSONObject jSONObject) {
        java.lang.String strOptString = jSONObject.optString("syncedLyrics");
        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
        if (kotlin.text.StringsKt.isBlank(strOptString) || kotlin.jvm.internal.Intrinsics.areEqual(strOptString, "null")) {
            return null;
        }
        return strOptString;
    }

    private final java.lang.String get(java.lang.String address) {
        java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) this.open.invoke(new java.net.URL(address));
        try {
            httpURLConnection.setConnectTimeout(2500);
            httpURLConnection.setReadTimeout(3500);
            httpURLConnection.setRequestProperty("User-Agent", com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME);
            httpURLConnection.setRequestProperty("Accept", "*/*");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 404) {
                httpURLConnection.disconnect();
                return null;
            }
            if (responseCode != 200) {
                throw new java.lang.IllegalStateException(("lyrics request status " + responseCode).toString());
            }
            java.io.InputStream inputStream = httpURLConnection.getInputStream();
            try {
                java.io.InputStream inputStream2 = inputStream;
                byte[] bArr = new byte[com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES];
                java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
                do {
                    int i = inputStream2.read(bArr);
                    if (i >= 0) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        java.lang.String string = byteArrayOutputStream.toString(kotlin.text.Charsets.UTF_8.name());
                        kotlin.io.CloseableKt.closeFinally(inputStream, (java.lang.Throwable) null);
                        httpURLConnection.disconnect();
                        return string;
                    }
                } while (byteArrayOutputStream.size() <= 524288);
                throw new java.lang.IllegalStateException("lyrics response too large".toString());
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(inputStream, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            httpURLConnection.disconnect();
            throw th3;
        }
    }

    private final java.lang.String encode(java.lang.String value) {
        return java.net.URLEncoder.encode(value, "UTF-8");
    }

    /* JADX INFO: compiled from: CarPlayLyrics.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/LrcLibClient$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "JSON_LYRIC_KEYS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lrcIn", "body", "LRC_CX", "BASE", "USER_AGENT", "CONNECT_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "READ_TIMEOUT_MILLIS", "MAX_BODY_BYTES", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.lang.String fpOpLrcIn(java.lang.String str) {
            java.lang.Object obj;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "body");
            java.lang.String string = kotlin.text.StringsKt.trim(str).toString();
            if (!com.shilapi.xcertplay.LrcParser.INSTANCE.parse(string).isEmpty()) {
                return string;
            }
            if (!kotlin.text.StringsKt.startsWith$default(string, "{", false, 2, (java.lang.Object) null)) {
                return null;
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.LrcLibClient.Companion companion2 = this;
                obj = kotlin.Result.constructor-impl(new org.json.JSONObject(string));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            org.json.JSONObject jSONObject = (org.json.JSONObject) obj;
            if (jSONObject == null) {
                return null;
            }
            java.util.Iterator it = com.shilapi.xcertplay.LrcLibClient.JSON_LYRIC_KEYS.iterator();
            while (it.hasNext()) {
                java.lang.String strOptString = jSONObject.optString((java.lang.String) it.next());
                com.shilapi.xcertplay.LrcParser lrcParser = com.shilapi.xcertplay.LrcParser.INSTANCE;
                kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
                if (lrcParser.parse(strOptString).isEmpty()) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    return strOptString;
                }
            }
            return null;
        }
    }
}
