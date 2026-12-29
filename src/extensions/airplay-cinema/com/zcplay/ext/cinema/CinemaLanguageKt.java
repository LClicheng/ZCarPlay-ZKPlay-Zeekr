package com.zcplay.ext.cinema;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaLanguage.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0005\u001a\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0012\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002\u001a\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u000e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\r\u001a\u00020\u0001H\u0000\"\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"cinemaChinese", "", "context", "Landroid/content/Context;", "readCinemaSavedChinese", "(Landroid/content/Context;)Ljava/lang/Boolean;", "readCinemaConfigLanguage", "", "isCinemaZhCode", "lang", "statusText", "", "cinemaMirrorReconnectTip", "chinese", "cinemaStatus", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaLanguageKt {
    private static final Map<String, String> statusText = MapsKt.mapOf(new Pair[]{TuplesKt.to("未启动", "Not started"), TuplesKt.to("缓冲超时", "Buffering timed out"), TuplesKt.to("播放器初始化失败", "Could not start player"), TuplesKt.to("已验证播放", "Playback verified"), TuplesKt.to("播放失败", "Playback failed"), TuplesKt.to("正在初始化镜像引擎", "Starting mirroring…"), TuplesKt.to("镜像引擎就绪", "Mirroring ready"), TuplesKt.to("未找到镜像库，请重新导入插件", "Mirroring library missing. Reimport the extension."), TuplesKt.to("旧实例占用镜像库，请重启应用", "Mirroring library in use. Restart FreePlay."), TuplesKt.to("镜像库架构不兼容", "Incompatible mirroring library architecture"), TuplesKt.to("镜像库接口版本不匹配", "Mirroring library version mismatch"), TuplesKt.to("镜像库接口或依赖缺失", "Missing mirroring interface or dependency"), TuplesKt.to("系统拒绝加载镜像库", "System blocked the mirroring library"), TuplesKt.to("镜像库加载失败，点刷新广播重试", "Mirroring library failed to load. Tap Refresh to retry."), TuplesKt.to("AirPlay 端口未就绪", "AirPlay port not ready"), TuplesKt.to("未检测到活跃 Wi-Fi / 热点 IPv4 网卡", "No active Wi-Fi or hotspot IPv4 connection"), TuplesKt.to("系统 NSD", "System NSD"), TuplesKt.to("广播未就绪，请检查 Wi-Fi 或热点", "Discovery unavailable. Check Wi-Fi or hotspot."), TuplesKt.to("端口绑定失败", "Port unavailable"), TuplesKt.to("已收到连接", "Incoming connection"), TuplesKt.to("设备信息已发送 · 等待镜像请求", "Device info sent · Waiting for mirroring"), TuplesKt.to("连接中断于", "Disconnected during"), TuplesKt.to("正在交换设备信息", "Exchanging device info"), TuplesKt.to("配对握手", "Pairing"), TuplesKt.to("密钥校验失败", "Key verification failed"), TuplesKt.to("密钥验证通过", "Key verified"), TuplesKt.to("密钥协商中", "Negotiating key"), TuplesKt.to("FairPlay 握手失败", "FairPlay handshake failed"), TuplesKt.to("FairPlay 握手通过", "FairPlay handshake complete"), TuplesKt.to("FairPlay 协商中", "Negotiating FairPlay"), TuplesKt.to("FairPlay 密钥解密失败", "FairPlay key decryption failed"), TuplesKt.to("正在建立镜像会话", "Starting mirroring session"), TuplesKt.to("当前系统限制 HTTP 明文链接，请选择 HTTPS 源", "HTTP blocked. Choose an HTTPS source."), TuplesKt.to("链接无效", "Invalid URL"), TuplesKt.to("可连接", "Online"), TuplesKt.to("异常", "Failed"), TuplesKt.to("未检测", "Untested"), TuplesKt.to("链接受网络策略限制", "Blocked by network policy"), TuplesKt.to("连接超时", "Connection timed out"), TuplesKt.to("网络连接失败", "Network connection failed"), TuplesKt.to("重定向地址无效", "Invalid redirect"), TuplesKt.to("源站返回网页或错误信息", "Source returned a web page or error"), TuplesKt.to("源站未返回媒体数据", "Source returned no media"), TuplesKt.to("源站返回文本而非媒体", "Source returned text instead of media"), TuplesKt.to("清单读取超时", "Playlist timed out"), TuplesKt.to("清单没有可检测的媒体", "No testable media in playlist"), TuplesKt.to("重定向过多", "Too many redirects"), TuplesKt.to("源站要求授权", "Authorization required"), TuplesKt.to("源站拒绝访问", "Access denied by source"), TuplesKt.to("地址已失效或源站资源已移除", "Expired URL or content removed"), TuplesKt.to("源站不支持当前读取位置", "Source does not support seeking here"), TuplesKt.to("请求过于频繁，请稍后重试", "Too many requests. Try again later."), TuplesKt.to("源站暂时不可用", "Source temporarily unavailable"), TuplesKt.to("源站未返回可播放内容", "Source returned no playable content"), TuplesKt.to("播放清单加载", "Playlist request"), TuplesKt.to("媒体密钥请求", "Media key request"), TuplesKt.to("媒体分片加载", "Media segment request"), TuplesKt.to("媒体请求", "Media request"), TuplesKt.to("文件不是有效的 M3U 列表", "Invalid M3U playlist"), TuplesKt.to("请输入 HTTP 或 HTTPS 地址", "Enter an HTTP or HTTPS URL"), TuplesKt.to("源链接重定向无效", "Invalid source redirect"), TuplesKt.to("源链接重定向次数过多", "Too many source redirects"), TuplesKt.to("获取源列表失败", "Playlist request failed"), TuplesKt.to("最多可保存 20 个源列表", "You can save up to 20 playlists"), TuplesKt.to("该源已删除", "Source removed"), TuplesKt.to("新列表为空，已保留原列表", "Empty playlist. Your previous list was kept."), TuplesKt.to("该订阅已存在", "Already subscribed"), TuplesKt.to("最多可收藏 500 个频道", "You can save up to 500 favorites"), TuplesKt.to("频道总数超过 10,000，请先移除不使用的源", "Over 10,000 channels. Remove unused sources first."), TuplesKt.to("源列表存储已满，请先移除不使用的源", "Playlist storage full. Remove unused sources first."), TuplesKt.to("待机", "Idle"), TuplesKt.to("已停止", "Stopped"), TuplesKt.to("全部状态", "All results"), TuplesKt.to("网络策略限制", "Blocked by network policy"), TuplesKt.to("检测未完成", "Test incomplete"), TuplesKt.to("源列表最大支持 2 MB", "Playlists must be 2 MB or smaller"), TuplesKt.to("等待网络", "Waiting for network"), TuplesKt.to("无法读取此文件", "Cannot read file"), TuplesKt.to("此列表没有可导入的 HTTP / HTTPS 频道", "No HTTP or HTTPS channels found"), TuplesKt.to("地址 HTTP ", "URL HTTP "), TuplesKt.to("清单 HTTP ", "Playlist HTTP "), TuplesKt.to("分片 HTTP ", "Segment HTTP "), TuplesKt.to("失败（HTTP ", " failed (HTTP "), TuplesKt.to("）", ")")});

    public static final boolean fpTheaterChinese(Context context) {
        if (context != null) {
            Boolean boolFpScanTheaterSavedChinese = fpScanTheaterSavedChinese(context);
            if (boolFpScanTheaterSavedChinese != null) {
                return boolFpScanTheaterSavedChinese.booleanValue();
            }
            String strFpScanTheaterSpecLanguage = fpScanTheaterSpecLanguage(context);
            if (strFpScanTheaterSpecLanguage != null && strFpScanTheaterSpecLanguage.length() > 0) {
                return fpVerifyTheaterZhCode(strFpScanTheaterSpecLanguage);
            }
        }
        return fpVerifyTheaterZhCode(Locale.getDefault().getLanguage());
    }

    private static final Boolean fpScanTheaterSavedChinese(Context context) {
        String string;
        boolean z = false;
        try {
            string = context.getSharedPreferences("diplay", 0).getString("app_language", null);
        } catch (Throwable unused) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        int i = 0;
        while (i < length && Intrinsics.compare(lowerCase.charAt(i), 32) <= 0) {
            i++;
        }
        while (length > i && Intrinsics.compare(lowerCase.charAt(length - 1), 32) <= 0) {
            length--;
        }
        if (length <= i) {
            return null;
        }
        if (i != 0 || length != lowerCase.length()) {
            lowerCase = lowerCase.substring(i, length);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "substring(...)");
        }
        if (Intrinsics.areEqual(lowerCase, "system")) {
            return null;
        }
        int length2 = lowerCase.length();
        if (length2 == 2) {
            if (lowerCase.charAt(0) == 'z' && lowerCase.charAt(1) == 'h') {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        if (length2 > 2 && lowerCase.charAt(0) == 'z' && lowerCase.charAt(1) == 'h' && (lowerCase.charAt(2) == '-' || lowerCase.charAt(2) == '_')) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    private static final String fpScanTheaterSpecLanguage(Context context) {
        Configuration configuration;
        Locale locale;
        try {
            Resources resources = context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null && (locale = configuration.locale) != null) {
                return locale.getLanguage();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static final boolean fpVerifyTheaterZhCode(String str) {
        if (str == null || str.length() != 2) {
            return false;
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        return (cCharAt == 'z' || cCharAt == 'Z') && (cCharAt2 == 'h' || cCharAt2 == 'H');
    }

    public static final String fpTheaterFlipReconnectTip(boolean z) {
        if (z) {
            return "连接镜像时，如未能弹窗，请在iPhone手动断开重新连接。";
        }
        return "If mirroring does not pop up, disconnect and reconnect from your iPhone.";
    }

    public static final String fpTheaterState(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!z) {
            String str2 = str;
            if (str2.length() == 0) {
                return str;
            }
            String str3 = statusText.get(str);
            if (str3 != null) {
                return str3;
            }
            for (int i = 0; i < str2.length(); i++) {
                char cCharAt = str2.charAt(i);
                if (19968 <= cCharAt && cCharAt < 40870) {
                    String strReplace$default = str;
                    for (Map.Entry<String, String> entry : statusText.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (StringsKt.contains$default(strReplace$default, key, false, 2, (Object) null)) {
                            strReplace$default = StringsKt.replace$default(strReplace$default, key, value, false, 4, (Object) null);
                        }
                    }
                    return strReplace$default;
                }
            }
        }
        return str;
    }
}
