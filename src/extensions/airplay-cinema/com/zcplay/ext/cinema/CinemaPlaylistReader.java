package com.zcplay.ext.cinema;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaPlaylist.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000bH\u0002J$\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00182\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J,\u0010\u001a\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u00182\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002J\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012J.\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0 2\u0006\u0010!\u001a\u00020\u000b2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00160#J\u0017\u0010$\u001a\u0004\u0018\u00010\u00122\u0006\u0010%\u001a\u00020\u0012H\u0000¢\u0006\u0002\b&J0\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000f0 2\u0006\u0010(\u001a\u00020\u00122\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00160#H\u0002J\u000e\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaPlaylistReader;", "", "<init>", "()V", "MAX_CHANNELS", "", "MAX_BYTES", "attribute", "Lkotlin/text/Regex;", "hlsTags", "", "", "headerNames", "", "parse", "Lcom/zcplay/ext/cinema/CinemaPlaylist;", "text", "base", "Ljava/net/URL;", "titleDelimiter", "info", "addHeaderPair", "", "headers", "", "pair", "addHeader", "name", "rawValue", "httpUrl", "raw", "readRemote", "Lkotlin/Pair;", "address", "checkNetwork", "Lkotlin/Function1;", "aptvUpstreamUrl", "url", "aptvUpstreamUrl$ext_airplay_cinema", "readRemoteUrl", "initialUrl", "readText", "input", "Ljava/io/InputStream;", "PlaylistHttpException", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaPlaylistReader {
    public static final int MAX_BYTES = 2097152;
    public static final int MAX_CHANNELS = 3000;
    public static final CinemaPlaylistReader INSTANCE = new CinemaPlaylistReader();
    private static final Regex attribute = new Regex("([A-Za-z0-9_-]+)\\s*=\\s*(?:\"([^\"]*)\"|'([^']*)'|([^\\s]+))");
    private static final List<String> hlsTags = CollectionsKt.listOf(new String[]{"#EXT-X-TARGETDURATION:", "#EXT-X-STREAM-INF:", "#EXT-X-MEDIA-SEQUENCE:", "#EXT-X-PLAYLIST-TYPE:", "#EXT-X-I-FRAME-STREAM-INF:", "#EXT-X-ENDLIST"});
    private static final Map<String, String> headerNames = MapsKt.mapOf(new Pair[]{TuplesKt.to("user-agent", "User-Agent"), TuplesKt.to("referer", "Referer"), TuplesKt.to("referrer", "Referer"), TuplesKt.to("origin", "Origin")});

    private CinemaPlaylistReader() {
    }

    public static /* synthetic */ CinemaPlaylist parse$default(CinemaPlaylistReader cinemaPlaylistReader, String str, URL url, int i, Object obj) {
        if ((i & 2) != 0) {
            url = null;
        }
        return cinemaPlaylistReader.parse(str, url);
    }

    public final CinemaPlaylist parse(String text, URL base) {
        String str;
        Object next;
        String str2;
        int i;
        String strSubstring;
        String string;
        List listSplit$default;
        String value;
        Intrinsics.checkNotNullParameter(text, "text");
        Sequence<String> map = SequencesKt.map(StringsKt.lineSequence(StringsKt.removePrefix(text, "\ufeff")), CinemaPlaylistReader$parse$lines$1.INSTANCE);
        Iterator it = map.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((String) next).length() <= 0);
        String str3 = (String) next;
        if (str3 != null) {
            boolean z = true;
            if (StringsKt.startsWith(str3, "#EXTM3U", true)) {
                for (String str4 : map) {
                    List<String> list = hlsTags;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (StringsKt.startsWith(str4, (String) it2.next(), true)) {
                                return new CinemaPlaylist(CollectionsKt.emptyList(), true, 0, 4, null);
                            }
                        }
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                int i2 = 0;
                int i3 = 0;
                String str5 = "";
                String string2 = str5;
                for (String str6 : map) {
                    String str7 = str6;
                    if (str7.length() == 0) {
                        str2 = str;
                        i = i2;
                    } else {
                        boolean zStartsWith = StringsKt.startsWith(str6, "#EXTINF:", z);
                        int i4 = 2;
                        if (zStartsWith) {
                            String strSubstringAfter$default = StringsKt.substringAfter$default(str6, ':', str, 2, str);
                            int iFpHeadingDelimiter = fpHeadingDelimiter(strSubstringAfter$default);
                            Regex regex = attribute;
                            if (iFpHeadingDelimiter < 0) {
                                strSubstring = strSubstringAfter$default;
                            } else {
                                strSubstring = strSubstringAfter$default.substring(i2, iFpHeadingDelimiter);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            }
                            Sequence<MatchResult> sequenceFindAll$default = Regex.findAll$default(regex, strSubstring, i2, 2, str);
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            for (MatchResult matchResult : sequenceFindAll$default) {
                                String str8 = (String) matchResult.getGroupValues().get(1);
                                Locale locale = Locale.ROOT;
                                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                                String lowerCase = str8.toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                IntIterator it3 = new IntRange(i4, 4).iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        value = null;
                                        break;
                                    }
                                    MatchGroup matchGroup = matchResult.getGroups().get(it3.nextInt());
                                    value = matchGroup != null ? matchGroup.getValue() : null;
                                } while (value == null);
                                if (value != null) {
                                    Pair pair = TuplesKt.to(lowerCase, value);
                                    linkedHashMap3.put(pair.getFirst(), pair.getSecond());
                                    i4 = 2;
                                } else {
                                    throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
                                }
                            }
                            if (iFpHeadingDelimiter < 0) {
                                string = "";
                            } else {
                                String strSubstring2 = strSubstringAfter$default.substring(iFpHeadingDelimiter + 1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                string = StringsKt.trim(strSubstring2).toString();
                            }
                            String str9 = string;
                            if (StringsKt.isBlank(str9) && (str9 = (String) linkedHashMap3.get("tvg-name")) == null) {
                                str9 = "";
                            }
                            str5 = str9;
                            String str10 = (String) linkedHashMap3.get("group-title");
                            string2 = str10 == null ? "" : str10;
                            linkedHashMap2 = new LinkedHashMap();
                            for (Map.Entry entry : linkedHashMap3.entrySet()) {
                                String str11 = (String) entry.getKey();
                                String str12 = (String) entry.getValue();
                                if (StringsKt.startsWith$default(str11, "http-", false, 2, (Object) null)) {
                                    addHeader(linkedHashMap2, StringsKt.removePrefix(str11, "http-"), str12);
                                }
                            }
                            String str13 = (String) linkedHashMap3.get("http-header");
                            if (str13 != null && (listSplit$default = StringsKt.split$default(str13, new char[]{'|'}, false, 0, 6, (Object) null)) != null) {
                                Iterator it4 = listSplit$default.iterator();
                                while (it4.hasNext()) {
                                    INSTANCE.fpAppendTopPair(linkedHashMap2, (String) it4.next());
                                }
                            }
                            str = null;
                            z = true;
                        } else {
                            z = true;
                            if (StringsKt.startsWith(str6, "#EXTGRP:", true)) {
                                str = null;
                                string2 = StringsKt.trim(StringsKt.substringAfter$default(str6, ':', (String) null, 2, (Object) null)).toString();
                            } else if (StringsKt.startsWith(str6, "#EXTVLCOPT:", true)) {
                                String strSubstringAfter$default2 = StringsKt.substringAfter$default(str6, ':', (String) null, 2, (Object) null);
                                if (StringsKt.startsWith(strSubstringAfter$default2, "http-", true)) {
                                    fpAppendTopPair(linkedHashMap2, StringsKt.drop(strSubstringAfter$default2, 5));
                                }
                                str2 = null;
                                i = 0;
                            } else {
                                i = 0;
                                if (StringsKt.startsWith$default(str7, '#', false, 2, (Object) null)) {
                                    str2 = null;
                                } else {
                                    URL urlFpHttpUri = fpHttpUri(StringsKt.substringBefore$default(str6, '|', (String) null, 2, (Object) null), base);
                                    Map<String, String> mutableMap = MapsKt.toMutableMap(linkedHashMap2);
                                    Iterator it5 = StringsKt.split$default(StringsKt.substringAfter(str6, '|', ""), new char[]{'&', '|'}, false, 0, 6, (Object) null).iterator();
                                    while (it5.hasNext()) {
                                        INSTANCE.fpAppendTopPair(mutableMap, (String) it5.next());
                                    }
                                    if (urlFpHttpUri == null || linkedHashMap.size() >= 3000) {
                                        str2 = null;
                                        Integer.valueOf(i3);
                                        i3++;
                                    } else {
                                        String externalForm = urlFpHttpUri.toExternalForm();
                                        Intrinsics.checkNotNullExpressionValue(externalForm, "toExternalForm(...)");
                                        String str14 = str5;
                                        if (StringsKt.isBlank(str14)) {
                                            String path = urlFpHttpUri.getPath();
                                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                                            str2 = null;
                                            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(path, '/', (String) null, 2, (Object) null);
                                            if (StringsKt.isBlank(strSubstringAfterLast$default)) {
                                                strSubstringAfterLast$default = urlFpHttpUri.getHost();
                                            }
                                            str14 = strSubstringAfterLast$default;
                                        } else {
                                            str2 = null;
                                        }
                                        Intrinsics.checkNotNullExpressionValue(str14, "ifBlank(...)");
                                        CinemaChannel cinemaChannel = new CinemaChannel(externalForm, StringsKt.take(str14, 150), StringsKt.take(string2, 100), MapsKt.toMap(mutableMap));
                                        linkedHashMap.putIfAbsent(cinemaChannel.fpFetchBookmarkTok(), cinemaChannel);
                                    }
                                    linkedHashMap2 = new LinkedHashMap();
                                    str5 = "";
                                    string2 = str5;
                                }
                                i2 = i;
                                str = str2;
                            }
                        }
                        i2 = 0;
                    }
                    i2 = i;
                    str = str2;
                }
                Collection collectionValues = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                return new CinemaPlaylist(CollectionsKt.toList(collectionValues), false, i3, 2, null);
            }
        }
        throw new IllegalArgumentException("文件不是有效的 M3U 列表".toString());
    }

    private final int fpHeadingDelimiter(String str) {
        int length = str.length();
        Character chValueOf = null;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (chValueOf != null) {
                if (cCharAt == chValueOf.charValue()) {
                    chValueOf = null;
                }
            } else if (cCharAt == '\"' || cCharAt == '\'') {
                chValueOf = Character.valueOf(cCharAt);
            } else if (cCharAt == ',') {
                return i;
            }
        }
        return -1;
    }

    private final void fpAppendTopPair(Map<String, String> map, String str) {
        int iIndexOf$default = StringsKt.indexOf$default(str, '=', 0, false, 6, (Object) null);
        if (iIndexOf$default > 0) {
            String strSubstring = str.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = str.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            addHeader(map, strSubstring, strSubstring2);
        }
    }

    private final void addHeader(Map<String, String> headers, String name, String rawValue) {
        Map<String, String> map = headerNames;
        String string = StringsKt.trim(name).toString();
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = map.get(lowerCase);
        if (str == null) {
            return;
        }
        String string2 = StringsKt.trim(rawValue).toString();
        String str2 = string2;
        if (str2.length() <= 0 || string2.length() > 512) {
            return;
        }
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (' ' > cCharAt || cCharAt >= 127) {
                return;
            }
        }
        headers.put(str, string2);
    }

    public static /* synthetic */ URL httpUrl$default(CinemaPlaylistReader cinemaPlaylistReader, String str, URL url, int i, Object obj) {
        if ((i & 2) != 0) {
            url = null;
        }
        return cinemaPlaylistReader.fpHttpUri(str, url);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0076  */
    public final URL fpHttpUri(String str, URL url) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "raw");
        try {
            Result.Companion companion = Result.Companion;
            CinemaPlaylistReader cinemaPlaylistReader = this;
            String string = StringsKt.trim(str).toString();
            int length = string.length();
            if (1 <= length && length < 4097) {
                String str2 = string;
                for (int i = 0; i < str2.length(); i++) {
                    if (!Character.isISOControl(str2.charAt(i))) {
                    }
                }
                URL url2 = new URL(url, StringsKt.replace$default(string, " ", "%20", false, 4, (Object) null));
                if (SetsKt.setOf(new String[]{"http", "https"}).contains(url2.getProtocol())) {
                    String host = url2.getHost();
                    Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
                    if (StringsKt.isBlank(host) || url2.getUserInfo() != null) {
                        url2 = null;
                    }
                } else {
                    url2 = null;
                }
                obj = Result.constructor-impl(url2);
                return (URL) (Result.isFailure-impl(obj) ? null : obj);
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final Pair<URL, CinemaPlaylist> fpScanPeer(String str, Function1<? super URL, Unit> function1) throws IOException {
        Intrinsics.checkNotNullParameter(str, "address");
        Intrinsics.checkNotNullParameter(function1, "checkNetwork");
        URL urlHttpUrl$default = httpUrl$default(this, str, null, 2, null);
        if (urlHttpUrl$default == null) {
            throw new IllegalArgumentException("请输入 HTTP 或 HTTPS 地址".toString());
        }
        try {
            return fpScanPeerUri(urlHttpUrl$default, function1);
        } catch (IOException e) {
            URL urlAptvUpstreamUrl$ext_airplay_cinema = aptvUpstreamUrl$ext_airplay_cinema(urlHttpUrl$default);
            if (urlAptvUpstreamUrl$ext_airplay_cinema == null) {
                throw e;
            }
            return fpScanPeerUri(urlAptvUpstreamUrl$ext_airplay_cinema, function1);
        }
    }

    public final URL aptvUpstreamUrl$ext_airplay_cinema(URL url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(url.getProtocol(), "https") && Intrinsics.areEqual(url.getHost(), "gh.aptv.app")) {
            String file = url.getFile();
            Intrinsics.checkNotNullExpressionValue(file, "getFile(...)");
            URL urlHttpUrl$default = httpUrl$default(this, StringsKt.removePrefix(file, "/"), null, 2, null);
            if (urlHttpUrl$default != null && Intrinsics.areEqual(urlHttpUrl$default.getProtocol(), "https") && Intrinsics.areEqual(urlHttpUrl$default.getHost(), "raw.githubusercontent.com")) {
                return urlHttpUrl$default;
            }
        }
        return null;
    }

    private final Pair<URL, CinemaPlaylist> fpScanPeerUri(URL url, Function1<? super URL, Unit> function1) throws IOException {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = url;
        for (int i = 0; i < 6; i++) {
            function1.invoke(objectRef.element);
            URLConnection uRLConnectionOpenConnection = ((URL) objectRef.element).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(8000);
                httpURLConnection.setRequestProperty("User-Agent", "ZCarPlay-AirPlay");
                int responseCode = httpURLConnection.getResponseCode();
                if (!CollectionsKt.listOf(new Integer[]{301, 302, 303, 307, 308}).contains(Integer.valueOf(responseCode))) {
                    if (200 > responseCode || responseCode >= 300) {
                        throw new PlaylistHttpException(responseCode);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    CinemaPlaylistReader cinemaPlaylistReader = INSTANCE;
                    try {
                        String text = cinemaPlaylistReader.readText(inputStream);
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                        Pair<URL, CinemaPlaylist> pair = TuplesKt.to(objectRef.element, cinemaPlaylistReader.parse(text, (URL) objectRef.element));
                        httpURLConnection.disconnect();
                        return pair;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStream, th);
                            throw th2;
                        }
                    }
                }
                CinemaPlaylistReader cinemaPlaylistReader2 = INSTANCE;
                String headerField = httpURLConnection.getHeaderField("Location");
                if (headerField == null) {
                    headerField = "";
                }
                URL urlFpHttpUri = cinemaPlaylistReader2.fpHttpUri(headerField, (URL) objectRef.element);
                if (urlFpHttpUri == null) {
                    throw new IllegalArgumentException("源链接重定向无效".toString());
                }
                objectRef.element = urlFpHttpUri;
                httpURLConnection.disconnect();
            } catch (Throwable th3) {
                httpURLConnection.disconnect();
                throw th3;
            }
        }
        throw new IllegalStateException("源链接重定向次数过多".toString());
    }

    /* JADX INFO: compiled from: CinemaPlaylist.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaPlaylistReader$PlaylistHttpException;", "Ljava/io/IOException;", "status", "", "<init>", "(I)V", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class PlaylistHttpException extends IOException {
        public PlaylistHttpException(int i) {
            super("获取源列表失败（HTTP " + i + "）");
        }
    }

    public final String readText(InputStream input) throws IOException {
        byte b;
        Intrinsics.checkNotNullParameter(input, "input");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = input.read(bArr);
            if (i >= 0) {
                if (byteArrayOutputStream.size() + i > 2097152) {
                    throw new IllegalArgumentException("源列表最大支持 2 MB".toString());
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (byteArray.length >= 2 && (((b = byteArray[0]) == -1 && byteArray[1] == -2) || (b == -2 && byteArray[1] == -1))) {
                    Intrinsics.checkNotNull(byteArray);
                    return new String(byteArray, Charsets.UTF_16);
                }
                Intrinsics.checkNotNull(byteArray);
                return new String(byteArray, Charsets.UTF_8);
            }
        }
    }
}
