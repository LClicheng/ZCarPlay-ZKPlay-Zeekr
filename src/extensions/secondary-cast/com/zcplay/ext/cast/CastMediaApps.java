package com.zcplay.ext.cast;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CastMediaApps.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006J&\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\nJ\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u0013\u001a\u00020\u0014J&\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\u0006\u0010\u0019\u001a\u00020\u0006H\u0002R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/cast/CastMediaApps;", "", "<init>", "()V", "MEDIA_KEYWORDS", "", "", "getMEDIA_KEYWORDS$ext_secondary_cast", "()Ljava/util/List;", "matchesMediaKeyword", "", "label", "packageName", "shouldIncludeApp", "selfPackageName", "isSystemApp", "isMediaApp", "collectMediaPackages", "", "pm", "Landroid/content/pm/PackageManager;", "addMimeHandlers", "", "media", "", "mime", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CastMediaApps {
    public static final CastMediaApps INSTANCE = new CastMediaApps();
    private static final List<String> MEDIA_KEYWORDS = CollectionsKt.listOf(new String[]{"爱奇艺", "iqiyi", "奇异果", "腾讯视频", "qqlive", "优酷", "youku", "芒果", "mgtv", "哔哩", "bilibili", "bili", "搜狐视频", "sohu", "乐视", "letv", "西瓜视频", "xigua", "抖音", "douyin", "tiktok", "快手", "kuaishou", "微视", "weishi", "央视频", "yangshipin", "咪咕", "migu", "pptv", "pplive", "暴风", "baofeng", "风行", "funshion", "1905", "人人视频", "rrsp", "韩剧", "埋堆堆", "南瓜电影", "百视通", "bestv", "华数", "wasu", "云视听", "极光", "电影", "影院", "影视", "视频", "播放器", "直播", "电视", "qq音乐", "qqmusic", "网易云", "netease", "cloudmusic", "酷狗", "kugou", "汽水", "soda", "luna", "唱歌", "ktv", "卡拉ok", "听歌", "播放", "歌曲", "酷我", "kuwo", "虾米", "xiami", "千千", "ttplayer", "咪咕音乐", "喜马拉雅", "ximalaya", "蜻蜓", "qingting", "荔枝", "lizhi", "猫耳", "missevan", "懒人听书", "lrts", "番茄畅听", "得到", "dedao", "樊登", "音乐", "music", "听书", "电台", "radio", "播客", "podcast", "有声", "audiobook", "k歌", "karaoke", "唱吧", "全民k歌", "youtube", "netflix", "hulu", "disney", "prime video", "primevideo", "amazon video", "hbo", "apple tv", "appletv", "plex", "vlc", "mx player", "mxplayer", "kodi", "iptv", "twitch", "vimeo", "dailymotion", "crunchyroll", "funimation", "peacock", "paramount", "showtime", "starz", "tubi", "pluto", "viki", "stream", "movie", "film", "cinema", "spotify", "tidal", "deezer", "soundcloud", "pandora", "audible", "tunein", "iheart", "qobuz", "napster", "stingray", "audio", "video", "media", "player"});

    private CastMediaApps() {
    }

    public final List<String> getMEDIA_KEYWORDS$ext_secondary_cast() {
        return MEDIA_KEYWORDS;
    }

    public final boolean fpOpMatchesMediaKeyword(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(str2, "packageName");
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Locale locale2 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
        String lowerCase2 = str2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        List<String> list = MEDIA_KEYWORDS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (String str3 : list) {
            if (StringsKt.contains$default(lowerCase, str3, false, 2, (Object) null) || StringsKt.contains$default(lowerCase2, str3, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final boolean fpShouldIncludeClient(String str, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(str2, "selfPackageName");
        if (StringsKt.isBlank(str) || Intrinsics.areEqual(str, str2)) {
            return false;
        }
        return !z || z2;
    }

    public final Set<String> fpOpCollectMediaPackages(PackageManager packageManager) {
        Object obj;
        String str;
        Object obj2;
        Intrinsics.checkNotNullParameter(packageManager, "pm");
        HashSet hashSet = new HashSet();
        try {
            Result.Companion companion = Result.Companion;
            CastMediaApps castMediaApps = this;
            obj = Result.constructor-impl(packageManager.getInstalledApplications(0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        List<ApplicationInfo> list = (List) obj;
        if (Build.VERSION.SDK_INT >= 26) {
            for (ApplicationInfo applicationInfo : list) {
                if (applicationInfo.category == 1 || applicationInfo.category == 2) {
                    hashSet.add(applicationInfo.packageName);
                }
            }
        }
        HashSet hashSet2 = hashSet;
        fpAppendMimeHandlers(packageManager, hashSet2, "video/*");
        fpAppendMimeHandlers(packageManager, hashSet2, "audio/*");
        for (ApplicationInfo applicationInfo2 : list) {
            try {
                Result.Companion companion3 = Result.Companion;
                CastMediaApps castMediaApps2 = this;
                obj2 = Result.constructor-impl(applicationInfo2.loadLabel(packageManager).toString());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = "";
            }
            String str2 = applicationInfo2.packageName;
            Intrinsics.checkNotNullExpressionValue(str2, "packageName");
            if (fpOpMatchesMediaKeyword((String) obj2, str2)) {
                hashSet.add(applicationInfo2.packageName);
            }
        }
        try {
            Result.Companion companion5 = Result.Companion;
            CastMediaApps castMediaApps3 = this;
            Iterator<ResolveInfo> it = packageManager.queryIntentServices(new Intent("android.media.browse.MediaBrowserService"), 0).iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null && (str = serviceInfo.packageName) != null) {
                    hashSet.add(str);
                }
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th3));
        }
        return hashSet2;
    }

    private final void fpAppendMimeHandlers(PackageManager packageManager, Set<String> set, String str) {
        String str2;
        try {
            Result.Companion companion = Result.Companion;
            CastMediaApps castMediaApps = this;
            Intent dataAndType = new Intent("android.intent.action.VIEW").setDataAndType(Uri.EMPTY, str);
            Intrinsics.checkNotNullExpressionValue(dataAndType, "setDataAndType(...)");
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(dataAndType, 0).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (str2 = activityInfo.packageName) != null) {
                    set.add(str2);
                }
            }
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }
}
