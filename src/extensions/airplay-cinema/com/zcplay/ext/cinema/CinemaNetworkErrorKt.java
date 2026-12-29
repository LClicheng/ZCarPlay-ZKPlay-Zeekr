package com.zcplay.ext.cinema;

import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaNetworkError.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\u001a!\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\u0006\u001a(\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\bH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"CINEMA_DEFAULT_USER_AGENT", "", "cinemaLoadStage", "loadType", "", "path", "(Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "cinemaPlaybackHeaders", "", "headers", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaNetworkErrorKt {
    public static final String CINEMA_DEFAULT_USER_AGENT = "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 Chrome/126.0.0.0 Mobile Safari/537.36";

    public static final String fpTheaterPullStage(Integer num, String str) {
        if (num != null && num.intValue() == 4) {
            return "播放清单加载";
        }
        if (num != null && num.intValue() == 3) {
            return "媒体密钥请求";
        }
        if (str != null && StringsKt.endsWith(str, ".m3u8", true)) {
            return "播放清单加载";
        }
        if (str == null || !StringsKt.endsWith(str, ".ts", true)) {
            return (str == null || !StringsKt.endsWith(str, ".m4s", true)) ? "媒体请求" : "媒体分片加载";
        }
        return "媒体分片加载";
    }

    public static final Map<String, String> fpTheaterPlaybackHeaders(Map<String, String> map) {
        MatchResult matchResultMatchEntire;
        Intrinsics.checkNotNullParameter(map, "headers");
        String str = map.get("Referer");
        if (str == null || (matchResultMatchEntire = new Regex("^(https?):/([^/].*)$", RegexOption.IGNORE_CASE).matchEntire(str)) == null) {
            return map;
        }
        String str2 = matchResultMatchEntire.getGroupValues().get(1) + "://" + matchResultMatchEntire.getGroupValues().get(2);
        return CinemaPlaylistReader.httpUrl$default(CinemaPlaylistReader.INSTANCE, str2, null, 2, null) != null ? MapsKt.plus(map, TuplesKt.to("Referer", str2)) : map;
    }
}
