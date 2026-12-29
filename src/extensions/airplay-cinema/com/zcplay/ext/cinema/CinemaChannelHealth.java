package com.zcplay.ext.cinema;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaChannelHealth.kt */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\"B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nJ$\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0012JP\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00132\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00182\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0012H\u0002J.\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006#"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaChannelHealth;", "", "<init>", "()V", "EXPIRY_MS", "", "checks", "com/zcplay/ext/cinema/CinemaChannelHealth$checks$1", "Lcom/zcplay/ext/cinema/CinemaChannelHealth$checks$1;", "get", "Lcom/zcplay/ext/cinema/CinemaChannelCheck;", "channel", "Lcom/zcplay/ext/cinema/CinemaChannel;", "put", "", "result", "check", "networkPolicy", "Lkotlin/Function1;", "Ljava/net/URL;", "probe", "url", "headers", "", "", "allowPlaylist", "", "depth", "", "stage", "nextHlsProbe", "Lkotlin/Pair;", "text", "base", "ProbeFailure", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaChannelHealth {
    private static final long EXPIRY_MS = 600000;
    public static final CinemaChannelHealth INSTANCE = new CinemaChannelHealth();
    private static final CinemaChannelHealth$checks$1 checks = new CinemaChannelHealth$checks$1();

    private CinemaChannelHealth() {
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    public final synchronized CinemaChannelCheck get(CinemaChannel channel) {
        CinemaChannelCheck cinemaChannelCheck;
        Intrinsics.checkNotNullParameter(channel, "channel");
        cinemaChannelCheck = (CinemaChannelCheck) checks.get((Object) channel.fpFetchBookmarkTok());
        if (cinemaChannelCheck != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - cinemaChannelCheck.fpFetchCheckedAt();
            if (0 > jCurrentTimeMillis || jCurrentTimeMillis >= 600001) {
                cinemaChannelCheck = null;
            }
        } else {
            cinemaChannelCheck = null;
        }
        return cinemaChannelCheck;
    }

    public final synchronized void put(CinemaChannel channel, CinemaChannelCheck result) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(result, "result");
        checks.put(channel.fpFetchBookmarkTok(), result);
    }

    /* JADX INFO: renamed from: com.zcplay.ext.cinema.CinemaChannelHealth$check$1, reason: invalid class name */
    /* JADX INFO: compiled from: CinemaChannelHealth.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<URL, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, CinemaSourcesDialogKt.class, "verifyCinemaUrlNetwork", "verifyCinemaUrlNetwork(Ljava/net/URL;)V", 1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((URL) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(URL url) {
            Intrinsics.checkNotNullParameter(url, "p0");
            CinemaSourcesDialogKt.verifyCinemaUrlNetwork(url);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CinemaChannelCheck check$default(CinemaChannelHealth cinemaChannelHealth, CinemaChannel cinemaChannel, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = AnonymousClass1.INSTANCE;
        }
        return cinemaChannelHealth.check(cinemaChannel, function1);
    }

    public final CinemaChannelCheck check(CinemaChannel channel, Function1<? super URL, Unit> networkPolicy) throws InterruptedIOException {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(networkPolicy, "networkPolicy");
        URL urlHttpUrl$default = CinemaPlaylistReader.httpUrl$default(CinemaPlaylistReader.INSTANCE, channel.getUrl(), null, 2, null);
        if (urlHttpUrl$default == null) {
            return new CinemaChannelCheck(false, "链接无效", 0L, 4, null);
        }
        try {
            probe(urlHttpUrl$default, CinemaNetworkErrorKt.fpTheaterPlaybackHeaders(channel.getHeaders()), true, 0, "地址", networkPolicy);
            return new CinemaChannelCheck(true, "可连接", 0L, 4, null);
        } catch (ProbeFailure e) {
            return new CinemaChannelCheck(false, e.getLabel(), 0L, 4, null);
        } catch (InterruptedIOException e2) {
            if (Thread.currentThread().isInterrupted()) {
                throw e2;
            }
            return new CinemaChannelCheck(false, "连接超时", 0L, 4, null);
        } catch (IOException unused) {
            return new CinemaChannelCheck(false, "网络连接失败", 0L, 4, null);
        } catch (IllegalArgumentException e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "链接受网络策略限制";
            }
            return new CinemaChannelCheck(false, message, 0L, 4, null);
        }
    }

    /* JADX INFO: compiled from: CinemaChannelHealth.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaChannelHealth$ProbeFailure;", "Ljava/io/IOException;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ProbeFailure extends IOException {
        private final String label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProbeFailure(String str) {
            super(str);
            Intrinsics.checkNotNullParameter(str, "label");
            this.label = str;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    private final void probe(URL url, Map<String, String> headers, boolean allowPlaylist, int depth, String stage, Function1<? super URL, Unit> networkPolicy) throws IOException {
        boolean z;
        URL urlFpHttpUri = url;
        for (int i = 0; i < 4; i++) {
            if (Thread.currentThread().isInterrupted()) {
                throw new InterruptedIOException();
            }
            networkPolicy.invoke(urlFpHttpUri);
            URLConnection uRLConnectionOpenConnection = urlFpHttpUri.openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            try {
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setConnectTimeout(4000);
                httpURLConnection.setReadTimeout(4000);
                String str = headers.get("User-Agent");
                if (str == null) {
                    str = CinemaNetworkErrorKt.CINEMA_DEFAULT_USER_AGENT;
                }
                httpURLConnection.setRequestProperty("User-Agent", str);
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                }
                int responseCode = httpURLConnection.getResponseCode();
                String str2 = "";
                if (!CollectionsKt.listOf(new Integer[]{301, 302, 303, 307, 308}).contains(Integer.valueOf(responseCode))) {
                    if (200 > responseCode || responseCode >= 300) {
                        throw new ProbeFailure(stage + " HTTP " + responseCode);
                    }
                    String contentType = httpURLConnection.getContentType();
                    if (contentType != null) {
                        str2 = contentType;
                    }
                    Locale locale = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                    String lowerCase = str2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    boolean z2 = true;
                    if (!StringsKt.contains$default(lowerCase, "mpegurl", false, 2, (Object) null)) {
                        String path = urlFpHttpUri.getPath();
                        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                        z = StringsKt.endsWith(path, ".m3u8", true);
                    }
                    if (StringsKt.contains$default(lowerCase, "text/html", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "application/json", false, 2, (Object) null)) {
                        throw new ProbeFailure("源站返回网页或错误信息");
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStream2 = inputStream;
                        int i2 = inputStream2.read();
                        if (i2 < 0) {
                            throw new ProbeFailure("源站未返回媒体数据");
                        }
                        if (StringsKt.startsWith$default(lowerCase, "text/", false, 2, (Object) null) && !z && 32 <= i2 && i2 < 127 && i2 != 35 && i2 != 71 && i2 != 70 && i2 != 73) {
                            throw new ProbeFailure("源站返回文本而非媒体");
                        }
                        if (allowPlaylist && (z || i2 == 35 || i2 == 239)) {
                            byte[] bArr = new byte[4096];
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(i2);
                            long jNanoTime = System.nanoTime() + 6000000000L;
                            int i3 = 98303;
                            while (true) {
                                if (i3 <= 0 || Thread.currentThread().isInterrupted()) {
                                    break;
                                }
                                if (System.nanoTime() > jNanoTime) {
                                    throw new ProbeFailure("清单读取超时");
                                }
                                boolean z3 = z2;
                                int i4 = inputStream2.read(bArr, 0, Math.min(4096, i3));
                                if (i4 < 0) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i4);
                                i3 -= i4;
                                z2 = z3;
                            }
                            if (Thread.currentThread().isInterrupted()) {
                                throw new InterruptedIOException();
                            }
                            String string = byteArrayOutputStream.toString(Charsets.UTF_8.name());
                            CloseableKt.closeFinally(inputStream, (Throwable) null);
                            CinemaChannelHealth cinemaChannelHealth = INSTANCE;
                            Intrinsics.checkNotNull(string);
                            Pair<URL, Boolean> pairFpUpcomingHlsProbe = cinemaChannelHealth.fpUpcomingHlsProbe(string, urlFpHttpUri, depth);
                            if (pairFpUpcomingHlsProbe == null) {
                                throw new ProbeFailure("清单没有可检测的媒体");
                            }
                            cinemaChannelHealth.probe((URL) pairFpUpcomingHlsProbe.getFirst(), headers, ((Boolean) pairFpUpcomingHlsProbe.getSecond()).booleanValue(), depth + 1, ((Boolean) pairFpUpcomingHlsProbe.getSecond()).booleanValue() ? "清单" : "分片", networkPolicy);
                            httpURLConnection.disconnect();
                            return;
                        }
                        CloseableKt.closeFinally(inputStream, (Throwable) null);
                        httpURLConnection.disconnect();
                        return;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(inputStream, th);
                            throw th2;
                        }
                    }
                }
                CinemaPlaylistReader cinemaPlaylistReader = CinemaPlaylistReader.INSTANCE;
                String headerField = httpURLConnection.getHeaderField("Location");
                if (headerField != null) {
                    str2 = headerField;
                }
                urlFpHttpUri = cinemaPlaylistReader.fpHttpUri(str2, urlFpHttpUri);
                if (urlFpHttpUri == null) {
                    throw new ProbeFailure("重定向地址无效");
                }
                httpURLConnection.disconnect();
            } catch (Throwable th3) {
                httpURLConnection.disconnect();
                throw th3;
            }
        }
        throw new ProbeFailure("重定向过多");
    }

    private final Pair<URL, Boolean> fpUpcomingHlsProbe(String str, URL url, int i) {
        URL urlFpHttpUri;
        Object next;
        URL urlFpHttpUri2;
        List list = SequencesKt.toList(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(StringsKt.removePrefix(str, "\ufeff")), CinemaChannelHealth$nextHlsProbe$lines$1.INSTANCE), CinemaChannelHealth$nextHlsProbe$lines$2.INSTANCE));
        String str2 = (String) CollectionsKt.firstOrNull(list);
        if (str2 != null && StringsKt.startsWith$default(str2, "#EXTM3U", false, 2, (Object) null)) {
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (StringsKt.startsWith$default((String) it.next(), "#EXT-X-STREAM-INF:", false, 2, (Object) null)) {
                    break;
                }
                i2++;
            }
            if (i2 >= 0) {
                if (i >= 2) {
                    return null;
                }
                Iterator it2 = CollectionsKt.drop(list, i2 + 1).iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (StringsKt.startsWith$default((String) next, '#', false, 2, (Object) null));
                String str3 = (String) next;
                if (str3 == null || (urlFpHttpUri2 = CinemaPlaylistReader.INSTANCE.fpHttpUri(str3, url)) == null) {
                    return null;
                }
                return TuplesKt.to(urlFpHttpUri2, true);
            }
            List<String> list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                for (String str4 : list2) {
                    if (StringsKt.startsWith$default(str4, "#EXT-X-TARGETDURATION:", false, 2, (Object) null) || StringsKt.startsWith$default(str4, "#EXT-X-MEDIA-SEQUENCE:", false, 2, (Object) null)) {
                        ArrayList arrayList = new ArrayList();
                        int i3 = 0;
                        for (Object obj : list2) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            String str5 = (String) obj;
                            if (i3 > 0 && !StringsKt.startsWith$default(str5, '#', false, 2, (Object) null)) {
                                arrayList.add(obj);
                            }
                            i3 = i4;
                        }
                        ArrayList arrayList2 = arrayList;
                        String str6 = (String) CollectionsKt.getOrNull(arrayList2, arrayList2.size() - 2);
                        if ((str6 == null && (str6 = (String) CollectionsKt.lastOrNull(arrayList2)) == null) || (urlFpHttpUri = CinemaPlaylistReader.INSTANCE.fpHttpUri(str6, url)) == null) {
                            break;
                        }
                        return TuplesKt.to(urlFpHttpUri, false);
                    }
                }
            }
        }
        return null;
    }
}
