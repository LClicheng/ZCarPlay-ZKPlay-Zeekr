package com.freeplay.analytics;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * 埋点与诊断上报纯策略工具（零 Android 依赖，便于纯 JVM 单元测试）：
 * 1. 强校验上报地址必须为 HTTPS 域名（严禁明文 HTTP 与 IP 直连）；
 * 2. 纯非 AOSP 环境下的极氪车型归一化、芯片平台归一与稳定 vehicle_id 生成；
 * 3. 队列优先级、指数退避、节流去重、敏感文本脱敏与 JSON 安全体积裁剪。
 */
public final class AnalyticsPolicy {
    public static final int MAX_QUEUE_RECORDS = 30;
    public static final long MAX_QUEUE_TOTAL_BYTES = 4L * 1024L * 1024L;
    public static final int MAX_SINGLE_PAYLOAD_BYTES = 400 * 1024;
    public static final int MAX_RETRY_ATTEMPTS = 10;
    public static final long RECORD_TTL_MS = 7L * 24L * 3600L * 1000L;
    public static final long ERROR_THROTTLE_WINDOW_MS = 3L * 60L * 1000L;
    public static final int MAX_FEEDBACK_TAGS = 8;
    public static final int MAX_FEEDBACK_TAG_CHARS = 32;
    public static final int MAX_FEEDBACK_CONTENT_CHARS = 1000;
    public static final int MAX_FEEDBACK_CONTACT_CHARS = 80;

    /** 指数退避间隔：15 秒 -> 45 秒 -> 2 分钟 -> 5 分钟 -> 15 分钟 */
    public static final long[] RETRY_BACKOFF_MS = {
            15_000L, 45_000L, 120_000L, 300_000L, 900_000L
    };

    private static final Pattern IPV4_PATTERN = Pattern.compile("^\\d{1,3}(\\.\\d{1,3}){3}$");
    private static final Pattern VIN_PATTERN = Pattern.compile("^[A-HJ-NPR-Z0-9]{17}$");
    private static final Pattern SLUG_BAD_CHARS = Pattern.compile("[^\\u4e00-\\u9fa5A-Za-z0-9_-]+");
    private static final Pattern PHONE_PATTERN = Pattern.compile("(?<!\\d)1[3-9]\\d{9}(?!\\d)");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    private static final Pattern BEARER_PATTERN = Pattern.compile("(?i)(Bearer\\s+)[A-Za-z0-9._~+/=-]{4,}");
    private static final Pattern HEADER_COOKIE_PATTERN = Pattern.compile("(?i)((?:Cookie|Set-Cookie|Authorization)\\s*[:=]\\s*)([^\\r\\n;,]{4,})");
    private static final Pattern KV_SECRET_PATTERN = Pattern.compile(
            "(?i)((?:\\\\\"|\")?(?:password|passwd|pwd|psk|passphrase|wifi_password|token|access_token|refresh_token|secret|client_secret|api_key|apikey|x-api-key|auth_code|private_key|session_id)(?:\\\\\"|\")?\\s*[:=]\\s*)(?:\\\\\"(?:(?!\\\\\")[^\\r\\n])+\\\\\"|\"[^\"\\r\\n]+\"|'[^'\\r\\n]+'|[^\\s\"',;&}\\]]{2,})");
    private static final Pattern NAME_KV_PATTERN = Pattern.compile(
            "(?i)((?:\\\\\"|\")?(?:phone|device|peer|host)name(?:\\\\\"|\")?\\s*[:=]\\s*)(?:\\\\\"(?:(?!\\\\\")[^\\r\\n])+\\\\\"|\"[^\"\\r\\n]+\"|'[^'\\r\\n]+'|[^\\s\"',;&}\\]]+)");
    private static final Pattern SSID_BOUNDED_PATTERN = Pattern.compile(
            "(?i)(\\bssid\\s*=\\s*)(?!<REDACTED_SSID>)([^\\r\\n]*?)(?=\\s+(?:security|band|channel|bssid|address|psk|passphrase|password)\\s*=)");
    private static final Pattern SSID_KV_PATTERN = Pattern.compile(
            "(?i)((?:\\\\\"|\")?\\bssid(?:\\\\\"|\")?\\s*[:=]\\s*)(?!<REDACTED_SSID>)(?:\\\\\"(?:(?!\\\\\")[^\\r\\n])+\\\\\"|\"[^\"\\r\\n]+\"|'[^'\\r\\n]+'|[^\\s\"',;&}\\]]+)");
    private static final Pattern BARE_PEER_NAME_STRICT_PATTERN = Pattern.compile(
            "(?i)(\\bname\\s*=\\s*)([^\\r\\n]*)(?=\\s+(?:deviceId|address)\\s*=)");
    private static final Pattern BARE_PEER_NAME_BOUNDED_PATTERN = Pattern.compile(
            "(?i)(\\bname\\s*=\\s*)(.*?)(?=\\s+(?:address|deviceId|wifiMac|model|localBt|btMac|mac)\\s*=)");
    private static final Pattern BARE_PEER_NAME_FALLBACK_PATTERN = Pattern.compile(
            "(?i)((?:Bluetooth\\s+target|device\\s+info)\\s+name\\s*=\\s*)(?!<REDACTED_NAME>)[^\\r\\n]+");
    private static final Pattern MAC_PATTERN = Pattern.compile(
            "(?i)(?<![0-9a-f])(?:[0-9a-f]{2}:){5}[0-9a-f]{2}(?![0-9a-f])");
    private static final Pattern IPV4_INLINE_PATTERN = Pattern.compile(
            "(?<![0-9.])(?:(?:25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}(?:25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)(?![0-9.])");
    private static final Pattern IPV6_INLINE_PATTERN = Pattern.compile(
            "(?i)(?<![0-9a-z_:])(?:(?:[0-9a-f]{1,4}:){7}[0-9a-f]{1,4}|(?:fe80|fc[0-9a-f]{2}|fd[0-9a-f]{2}):(?:[0-9a-f]{0,4}:){0,6}[0-9a-f]{0,4}(?:%[a-z0-9_.-]+)?|(?:[0-9a-f]{1,4}:){2,6}:[0-9a-f]{0,4}(?::[0-9a-f]{1,4}){0,4}(?:%[a-z0-9_.-]+)?|(?=[0-9a-f:]*\\d)[0-9a-f]{1,4}::[0-9a-f]{1,4}(?::[0-9a-f]{1,4}){0,4}(?:%[a-z0-9_.-]+)?|::(?:[0-9a-f]{1,4}:){1,6}[0-9a-f]{1,4})(?![0-9a-z_:])");
    private static final Pattern VIN_INLINE_PATTERN = Pattern.compile(
            "(?<![A-Za-z0-9_])(?=[A-HJ-NPR-Z0-9]*\\d)(?=[A-HJ-NPR-Z0-9]*[A-HJ-NPR-Z])[A-HJ-NPR-Z0-9]{17}(?![A-Za-z0-9_])");

    private AnalyticsPolicy() {
    }

    /** 校验上报地址：必须为合法 HTTPS 域名，拒绝明文 HTTP、IPv4/IPv6 与 localhost。 */
    public static boolean fpIsValidHttpsDomain(String url) {
        if (url == null) {
            return false;
        }
        String trimmed = url.trim();
        if (!trimmed.startsWith("https://")) {
            return false;
        }
        try {
            URI uri = URI.create(trimmed);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (!"https".equalsIgnoreCase(scheme) || host == null || host.trim().isEmpty()) {
                return false;
            }
            String lower = host.trim().toLowerCase(Locale.US);
            if ("localhost".equals(lower) || lower.endsWith(".local")) {
                return false;
            }
            if (lower.indexOf(':') >= 0 || lower.startsWith("[") || lower.endsWith("]")) {
                return false;
            }
            if (IPV4_PATTERN.matcher(lower).matches()) {
                return false;
            }
            int dot = lower.lastIndexOf('.');
            if (dot <= 0 || dot >= lower.length() - 1) {
                return false;
            }
            String tld = lower.substring(dot + 1);
            boolean allDigits = true;
            for (int i = 0; i < tld.length(); i++) {
                if (!Character.isDigit(tld.charAt(i))) {
                    allDigits = false;
                    break;
                }
            }
            return !allDigits;
        } catch (Throwable ignored) {
            return false;
        }
    }

    /** 根据已失败次数计算下一次退避延迟（毫秒）。 */
    public static long fpComputeBackoffMs(int failedAttempts) {
        int idx = Math.max(0, Math.min(failedAttempts - 1, RETRY_BACKOFF_MS.length - 1));
        return RETRY_BACKOFF_MS[idx];
    }

    /** 判断队列记录是否已过期或超过重试上限。 */
    public static boolean fpIsRecordExpired(long createdAtMs, int attempts, long nowMs) {
        if (attempts >= MAX_RETRY_ATTEMPTS) {
            return true;
        }
        return createdAtMs > 0L && nowMs > createdAtMs && (nowMs - createdAtMs) > RECORD_TTL_MS;
    }

    /** 事件优先级：崩溃/用户反馈(3) > 连接/运行报错(2) > 会话/启动基线/汇总(1)。 */
    public static int fpEventPriority(String eventType) {
        String t = fpSafeTrim(eventType).toLowerCase(Locale.US);
        if (t.contains("crash") || "feedback".equals(t)) {
            return 3;
        }
        if (t.contains("error") || t.contains("fail")) {
            return 2;
        }
        return 1;
    }

    /** 同类事件在窗口内节流，避免断连风暴刷爆服务端限流。 */
    public static boolean fpShouldThrottle(String key, long nowMs, long windowMs, Map<String, Long> history) {
        String cleanKey = fpSafeTrim(key);
        if (cleanKey.isEmpty() || windowMs <= 0L || history == null) {
            return false;
        }
        Long prev = history.get(cleanKey);
        if (prev != null && nowMs >= prev && (nowMs - prev) < windowMs) {
            return true;
        }
        history.put(cleanKey, nowMs);
        return false;
    }

    /**
     * 生成与看板完全兼容的跨重启稳定 vehicle_id（格式 CAR-XXXXXXXXXXXX）：
     * 优先使用普通应用若可读到的车机 VIN / IHU ID；否则自动平滑降级到 App 作用域 ANDROID_ID 与安装实例 ID。
     * 不依赖任何 AOSP 特权序列号或蓝牙 MAC。
     */
    public static String[] fpResolveVehicleId(String vin, String ihuId, String androidId, String installId) {
        if (fpIsUsableToken(vin, 6)) {
            return new String[] { "CAR-" + fpSha256Hex12("vin:" + vin.trim().toUpperCase(Locale.US)), "vin" };
        }
        if (fpIsUsableToken(ihuId, 5)) {
            return new String[] { "CAR-" + fpSha256Hex12("ihu:" + ihuId.trim().toUpperCase(Locale.US)), "ihu_id" };
        }
        if (fpIsUsableToken(androidId, 6)) {
            return new String[] { "CAR-" + fpSha256Hex12("aid:" + androidId.trim().toLowerCase(Locale.US)), "android_id" };
        }
        String inst = fpSafeTrim(installId);
        if (inst.isEmpty()) {
            inst = "unknown";
        }
        return new String[] { "CAR-" + fpSha256Hex12("inst:" + inst.toLowerCase(Locale.US)), "install_id" };
    }

    public static boolean fpIsUsableToken(String raw, int minLen) {
        String s = fpSafeTrim(raw);
        if (s.length() < minLen) {
            return false;
        }
        String lower = s.toLowerCase(Locale.US);
        if ("unknown".equals(lower) || "null".equals(lower) || "none".equals(lower)
                || "default".equals(lower) || "n/a".equals(lower)
                || "0123456789abcdef".equals(lower) || "9774d56d682e549c".equals(lower)) {
            return false;
        }
        boolean allZeroOrSep = true;
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (c != '0' && c != '-' && c != ':' && c != '_') {
                allZeroOrSep = false;
                break;
            }
        }
        return !allZeroOrSep;
    }

    /** 校验 17 位标准车架号 VIN（排除 I/O/Q、全零或单字符重复占位值）。 */
    public static boolean fpIsValidVin(String raw) {
        String s = fpSafeTrim(raw).toUpperCase(Locale.US);
        if (!VIN_PATTERN.matcher(s).matches()) {
            return false;
        }
        if (!fpIsUsableToken(s, 17)) {
            return false;
        }
        char first = s.charAt(0);
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != first) {
                return true;
            }
        }
        return false;
    }

    /** 从多个非 AOSP 采集通道候选中返回首个合法的 17 位标准 VIN（自动转大写）。 */
    public static String fpFirstValidVin(String... candidates) {
        if (candidates == null) {
            return "";
        }
        for (String c : candidates) {
            if (fpIsValidVin(c)) {
                return c.trim().toUpperCase(Locale.US);
            }
        }
        return "";
    }

    /**
     * 无第三方依赖解码 protobuf field 1 (wire type 2) UTF-8 字符串（对齐 com.zeekr.coreservice 返回载荷）。
     * 若数据为 0 字节则返回空串；格式非法返回 null。
     */
    public static String fpDecodeProtoField1String(byte[] data) {
        if (data == null || data.length > 65536) {
            return null;
        }
        if (data.length == 0) {
            return "";
        }
        int cursor = 0;
        String found = null;
        int fieldCount = 0;
        while (cursor < data.length) {
            if (++fieldCount > 128) {
                return null;
            }
            long tag = 0L;
            int shift = 0;
            boolean ok = false;
            while (cursor < data.length && shift < 64) {
                int b = data[cursor++] & 0xFF;
                tag |= ((long) (b & 0x7F)) << shift;
                if ((b & 0x80) == 0) {
                    ok = true;
                    break;
                }
                shift += 7;
            }
            if (!ok) {
                return null;
            }
            int fieldNum = (int) (tag >>> 3);
            int wireType = (int) (tag & 0x07);
            if (fieldNum <= 0) {
                return null;
            }
            if (wireType == 0) {
                boolean vOk = false;
                int vShift = 0;
                while (cursor < data.length && vShift < 64) {
                    int b = data[cursor++] & 0xFF;
                    if ((b & 0x80) == 0) {
                        vOk = true;
                        break;
                    }
                    vShift += 7;
                }
                if (!vOk) {
                    return null;
                }
            } else if (wireType == 1) {
                if (data.length - cursor < 8) return null;
                cursor += 8;
            } else if (wireType == 5) {
                if (data.length - cursor < 4) return null;
                cursor += 4;
            } else if (wireType == 2) {
                long len = 0L;
                int lShift = 0;
                boolean lOk = false;
                while (cursor < data.length && lShift < 35) {
                    int b = data[cursor++] & 0xFF;
                    len |= ((long) (b & 0x7F)) << lShift;
                    if ((b & 0x80) == 0) {
                        lOk = true;
                        break;
                    }
                    lShift += 7;
                }
                if (!lOk || len < 0 || len > (data.length - cursor)) {
                    return null;
                }
                if (fieldNum == 1) {
                    String s = new String(data, cursor, (int) len, StandardCharsets.UTF_8);
                    if (s.indexOf('\u0000') < 0) {
                        found = s.trim();
                    }
                }
                cursor += (int) len;
            } else {
                return null;
            }
        }
        return found;
    }

    public static String fpFirstUsableToken(int minLen, String... values) {
        if (values == null) {
            return "";
        }
        for (String v : values) {
            if (fpIsUsableToken(v, minLen)) {
                return v.trim();
            }
        }
        return "";
    }

    public static String fpFirstNonEmpty(String... values) {
        if (values == null) {
            return "";
        }
        for (String v : values) {
            String t = fpSafeTrim(v);
            if (!t.isEmpty()) {
                return t;
            }
        }
        return "";
    }

    public static String fpSanitizeVersion(String raw) {
        String s = fpSafeTrim(raw);
        if (s.isEmpty()) {
            return "";
        }
        String lower = s.toLowerCase(Locale.US);
        if ("unknown".equals(lower) || "null".equals(lower) || "none".equals(lower)
                || "n/a".equals(lower) || "default".equals(lower) || "-".equals(lower)) {
            return "";
        }
        return s;
    }

    public static String[] fpFirstLabeledVersion(String... pairs) {
        if (pairs == null) {
            return new String[] { "", "" };
        }
        for (int i = 0; i + 1 < pairs.length; i += 2) {
            String src = fpSafeTrim(pairs[i]);
            String val = fpSanitizeVersion(pairs[i + 1]);
            if (!val.isEmpty()) {
                return new String[] { val, src };
            }
        }
        return new String[] { "", "" };
    }

    /** 映射极氪内部代号与 VIN 前缀为可读车型名。 */
    public static String fpMapZeekrModel(String vehicleType, String projectCode, String vin) {
        String combined = (fpSafeTrim(vehicleType) + " " + fpSafeTrim(projectCode)).toUpperCase(Locale.US);
        if (combined.contains("DC1E")) return "极氪001";
        if (combined.contains("EF1E")) return "极氪009";
        if (combined.contains("BX1E")) return "极氪X";
        if (combined.contains("CS1E")) return "极氪007";
        if (combined.contains("CC1E")) return "极氪007GT";
        if (combined.contains("CX1E")) return "极氪7X";
        if (combined.contains("CM2E")) return "极氪MIX";
        if (combined.contains("EX1E") || combined.contains("UXCA")) return "极氪9X";
        if (combined.contains("DX1E")) return "极氪8X";
        String cleanVin = fpSafeTrim(vin).toUpperCase(Locale.US);
        if (cleanVin.length() >= 6) {
            if (cleanVin.startsWith("L6T79Z")) return "极氪001";
            if (cleanVin.startsWith("L6T796")) return "极氪9X";
            if (cleanVin.startsWith("L6T79J")) return "焕新极氪001";
            if (cleanVin.startsWith("L6T79M")) return "极氪7X";
        }
        return "";
    }

    /** 归一化极氪 8295/8155 芯片平台标识。 */
    public static String fpNormalizeSocPlatform(
            String rawPlatform,
            String vehicleType,
            String projectCode,
            String brand,
            String device,
            int sdkInt) {
        String raw = fpSafeTrim(rawPlatform);
        String rawUp = raw.toUpperCase(Locale.US);
        if (rawUp.contains("8295") || rawUp.contains("MAKENA") || rawUp.contains("LEMANS")) {
            return "SA8295P";
        }
        String vtUp = fpSafeTrim(vehicleType).toUpperCase(Locale.US);
        String pcUp = fpSafeTrim(projectCode).toUpperCase(Locale.US);
        String brandUp = fpSafeTrim(brand).toUpperCase(Locale.US);
        String devUp = fpSafeTrim(device).toUpperCase(Locale.US);
        boolean legacyQcomAlias = rawUp.isEmpty() || rawUp.startsWith("MSMNILE") || "QCOM".equals(rawUp);
        if (pcUp.contains("DHU7A") || pcUp.contains("DHU7") || pcUp.contains("UXCA") || devUp.contains("SA8295")) {
            return "SA8295P";
        }
        if (legacyQcomAlias) {
            if (vtUp.contains("DC1E-A2") || vtUp.contains("CS1E") || vtUp.contains("CC1E")
                    || vtUp.contains("CX1E") || vtUp.contains("CM2E")
                    || vtUp.contains("EX1E") || vtUp.contains("DX1E")
                    || pcUp.contains("CS1E") || pcUp.contains("CC1E")
                    || pcUp.contains("CX1E") || pcUp.contains("CM2E")) {
                return "SA8295P";
            }
            if ("APTIV".equals(brandUp) && devUp.contains("ZEEKR_DHU") && sdkInt >= 31) {
                return "SA8295P";
            }
        }
        return raw;
    }

    public static String fpBuildDisplayLabel(
            String vehicleType,
            String projectCode,
            String buildModel,
            String socPlatform,
            String vin) {
        String code = fpFirstNonEmpty(vehicleType, projectCode);
        String mapped = fpMapZeekrModel(vehicleType, projectCode, vin);
        String soc = fpSafeTrim(socPlatform);
        StringBuilder sb = new StringBuilder();
        if (!mapped.isEmpty()) {
            sb.append(mapped);
            if (!code.isEmpty()) {
                sb.append(" (").append(code).append(")");
            }
        } else if (!code.isEmpty()) {
            sb.append(code);
        } else {
            String model = fpSafeTrim(buildModel);
            sb.append(model.isEmpty() ? "未知设备" : model);
        }
        if (!soc.isEmpty() && !sb.toString().toLowerCase(Locale.US).contains(soc.toLowerCase(Locale.US))) {
            sb.append(" [").append(soc).append("]");
        }
        return sb.toString();
    }

    public static String fpBuildVehicleSlug(
            String vehicleType,
            String projectCode,
            String buildModel,
            String socPlatform,
            String vin) {
        String code = fpFirstNonEmpty(vehicleType, projectCode);
        String mapped = fpMapZeekrModel(vehicleType, projectCode, vin);
        String soc = fpSafeTrim(socPlatform);
        StringBuilder raw = new StringBuilder();
        if (!mapped.isEmpty()) {
            raw.append(mapped);
            if (!code.isEmpty()) {
                raw.append('_').append(code);
            }
        } else if (!code.isEmpty()) {
            raw.append(code);
        } else {
            raw.append(fpFirstNonEmpty(buildModel, "unknown_vehicle"));
        }
        if (!soc.isEmpty() && !raw.toString().toLowerCase(Locale.US).contains(soc.toLowerCase(Locale.US))) {
            raw.append('_').append(soc);
        }
        return fpSanitizeSlug(raw.toString(), "unknown_vehicle", 64);
    }

    public static String fpSanitizeSlug(String raw, String fallback, int maxLen) {
        String trimmed = fpSafeTrim(raw);
        if (trimmed.isEmpty()) {
            return fallback;
        }
        String clean = SLUG_BAD_CHARS.matcher(trimmed).replaceAll("_");
        while (clean.startsWith("_") || clean.startsWith("-")) {
            clean = clean.substring(1);
        }
        while (clean.endsWith("_") || clean.endsWith("-")) {
            clean = clean.substring(0, clean.length() - 1);
        }
        if (clean.isEmpty() || ".".equals(clean) || "..".equals(clean)) {
            return fallback;
        }
        if (clean.length() > maxLen) {
            clean = clean.substring(0, maxLen);
        }
        return clean.isEmpty() ? fallback : clean;
    }

    /** 清理日志和错误文本中的密钥、鉴权令牌、口令、Cookie、手机号、邮箱、MAC、IP、VIN 与设备名等敏感信息。 */
    public static String fpScrubSensitive(String text, String secretKey) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        String out = text;
        if (secretKey != null && secretKey.length() >= 8) {
            out = out.replace(secretKey, "<REDACTED_KEY>");
        }
        out = BEARER_PATTERN.matcher(out).replaceAll("$1<REDACTED_TOKEN>");
        out = HEADER_COOKIE_PATTERN.matcher(out).replaceAll("$1<REDACTED_SECRET>");
        out = KV_SECRET_PATTERN.matcher(out).replaceAll("$1<REDACTED_SECRET>");
        out = NAME_KV_PATTERN.matcher(out).replaceAll("$1<REDACTED_NAME>");
        out = SSID_BOUNDED_PATTERN.matcher(out).replaceAll("$1<REDACTED_SSID>");
        out = SSID_KV_PATTERN.matcher(out).replaceAll("$1<REDACTED_SSID>");
        out = BARE_PEER_NAME_STRICT_PATTERN.matcher(out).replaceAll("$1<REDACTED_NAME>");
        out = BARE_PEER_NAME_BOUNDED_PATTERN.matcher(out).replaceAll("$1<REDACTED_NAME>");
        out = BARE_PEER_NAME_FALLBACK_PATTERN.matcher(out).replaceAll("$1<REDACTED_NAME>");
        out = MAC_PATTERN.matcher(out).replaceAll("<REDACTED_MAC>");
        out = IPV6_INLINE_PATTERN.matcher(out).replaceAll("<REDACTED_IP>");
        out = IPV4_INLINE_PATTERN.matcher(out).replaceAll("<REDACTED_IP>");
        out = VIN_INLINE_PATTERN.matcher(out).replaceAll("<REDACTED_VIN>");
        out = PHONE_PATTERN.matcher(out).replaceAll("<REDACTED_PHONE>");
        out = EMAIL_PATTERN.matcher(out).replaceAll("<REDACTED_EMAIL>");
        return out;
    }

    /** 按 UTF-8 字节预算安全截断文本，避免劈断多字节中文或代理对。 */
    public static String fpTrimUtf8Bytes(String text, int maxBytes) {
        if (text == null || text.isEmpty() || maxBytes <= 0) {
            return "";
        }
        byte[] full = text.getBytes(StandardCharsets.UTF_8);
        if (full.length <= maxBytes) {
            return text;
        }
        int used = 0;
        int idx = 0;
        int len = text.length();
        while (idx < len) {
            int cp = text.codePointAt(idx);
            int charCount = Character.charCount(cp);
            int cpBytes = cp <= 0x7F ? 1 : (cp <= 0x7FF ? 2 : (cp <= 0xFFFF ? 3 : 4));
            if (used + cpBytes > maxBytes) {
                break;
            }
            used += cpBytes;
            idx += charCount;
        }
        return text.substring(0, idx);
    }

    /** JSON 级安全体积裁剪：确保序列化后不超过 maxBytes，同时保持完整合法 JSON 结构。 */
    public static byte[] fpFitJsonPayloadBytes(JSONObject payload, int maxBytes) {
        byte[] raw = payload.toString().getBytes(StandardCharsets.UTF_8);
        if (raw.length <= maxBytes) {
            return raw;
        }
        try {
            JSONObject copy = new JSONObject(payload.toString());
            // 优先裁剪 logs 数组，保留尾部最新行
            JSONArray logs = copy.optJSONArray("logs");
            if (logs != null && logs.length() > 20) {
                int keep = Math.max(20, logs.length() / 2);
                while (copy.toString().getBytes(StandardCharsets.UTF_8).length > maxBytes && keep >= 0) {
                    JSONArray trimmed = new JSONArray();
                    if (keep > 0) {
                        int start = Math.max(0, logs.length() - keep);
                        for (int i = start; i < logs.length(); i++) {
                            trimmed.put(logs.opt(i));
                        }
                    }
                    copy.put("logs", trimmed);
                    if (keep == 0) {
                        break;
                    }
                    keep = keep > 40 ? keep / 2 : (keep > 10 ? 10 : 0);
                }
            }
            // 再裁剪较长的 error_detail
            if (copy.toString().getBytes(StandardCharsets.UTF_8).length > maxBytes) {
                String err = copy.optString("error_detail", "");
                if (err.length() > 4096) {
                    copy.put("error_detail", fpTrimUtf8Bytes(err, 8192));
                }
            }
            byte[] fitted = copy.toString().getBytes(StandardCharsets.UTF_8);
            if (fitted.length <= maxBytes) {
                return fitted;
            }
            // 极端情况下移除可选辅助诊断子表，保留核心 vehicle / status / permissions
            copy.remove("logs");
            JSONObject veh = copy.optJSONObject("vehicle");
            if (veh != null) {
                veh.remove("system_properties");
                veh.remove("system_packages");
                veh.remove("ecarx_device");
                veh.remove("car_device");
            }
            return copy.toString().getBytes(StandardCharsets.UTF_8);
        } catch (Throwable ignored) {
            return raw;
        }
    }

    private static String fpSha256Hex12(String input) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(input.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(12);
            for (int i = 0; i < 6 && i < digest.length; i++) {
                sb.append(String.format(Locale.US, "%02X", digest[i] & 0xFF));
            }
            return sb.toString();
        } catch (Throwable ignored) {
            return String.format(Locale.US, "%012X", Math.abs((long) input.hashCode()));
        }
    }

    /** 校验标准 IPv4 地址（仅接受 4 段 0-255 合法数字，排除私有/环回地址以防污染优选节点）。 */
    public static boolean fpIsValidIpv4(String raw) {
        String s = fpSafeTrim(raw);
        if (!IPV4_PATTERN.matcher(s).matches()) {
            return false;
        }
        String[] parts = s.split("\\.");
        if (parts.length != 4) {
            return false;
        }
        try {
            int a = Integer.parseInt(parts[0]);
            int b = Integer.parseInt(parts[1]);
            int c = Integer.parseInt(parts[2]);
            int d = Integer.parseInt(parts[3]);
            if (a < 0 || a > 255 || b < 0 || b > 255 || c < 0 || c > 255 || d < 0 || d > 255) {
                return false;
            }
            if (a == 0 || a == 10 || a == 127) {
                return false;
            }
            if (a == 192 && b == 168) {
                return false;
            }
            if (a == 172 && b >= 16 && b <= 31) {
                return false;
            }
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    /**
     * 按服务端响应契约判定发送结果：
     *  0 = 成功（仅限 HTTP 200 且响应 JSON 显式返回 code == 0 或 ok == true）；
     * -1 = 可重试临时失败（429 / 5xx / 200 非预期响应体 / 服务端业务临时失败）；
     * -2 = 不可重试客户端拒绝（400/401/403/404/413 或 200 中明确返回 4xx 业务码）。
     */
    public static int fpClassifyHttpResult(int httpCode, String responseBody) {
        if (httpCode == 200) {
            try {
                if (responseBody == null || responseBody.trim().isEmpty()) {
                    return -1;
                }
                JSONObject resp = new JSONObject(responseBody);
                if (resp.has("code")) {
                    int bizCode = resp.optInt("code", -1);
                    if (bizCode == 0) {
                        return 0;
                    }
                    if (bizCode >= 400 && bizCode < 500 && bizCode != 429) {
                        return -2;
                    }
                    return -1;
                }
                if (resp.optBoolean("ok", false)) {
                    return 0;
                }
                return -1;
            } catch (Throwable ignored) {
                return -1;
            }
        }
        if (httpCode == 429 || httpCode >= 500) {
            return -1;
        }
        if (httpCode >= 400 && httpCode < 500) {
            return -2;
        }
        return -1;
    }

    /**
     * 规范化并校验用户反馈数据（严格对齐服务端 carlog_sanitize_feedback 契约）：
     * - tags 最多 8 个、去重、单标签最长 32 字符；
     * - content 最长 1000 字符、保留换行并清除控制字符；
     * - contact 选填、最长 80 字符（不误伤用户主动填写的联系方式，仅脱敏内置 API Key）；
     * - tags 与 content 不可同时为空，否则返回 null。
     */
    public static JSONObject fpSanitizeFeedback(
            List<String> tags,
            String content,
            String contact,
            boolean includeDiagnostics,
            String secretKey) {
        List<String> cleanTags = new ArrayList<String>();
        if (tags != null) {
            for (String rawTag : tags) {
                if (rawTag == null) {
                    continue;
                }
                String t = fpCleanSingleLineControlChars(fpScrubApiKeyOnly(rawTag, secretKey));
                t = fpTrimChars(t, MAX_FEEDBACK_TAG_CHARS);
                if (!t.isEmpty() && !cleanTags.contains(t)) {
                    cleanTags.add(t);
                    if (cleanTags.size() >= MAX_FEEDBACK_TAGS) {
                        break;
                    }
                }
            }
        }

        String rawContent = content == null ? "" : content.replace("\r\n", "\n").replace('\r', '\n');
        rawContent = fpCleanMultilineControlChars(fpScrubApiKeyOnly(rawContent, secretKey));
        String cleanContent = fpTrimChars(rawContent.trim(), MAX_FEEDBACK_CONTENT_CHARS);

        String cleanContact = fpTrimChars(
                fpCleanSingleLineControlChars(fpScrubApiKeyOnly(contact == null ? "" : contact, secretKey)),
                MAX_FEEDBACK_CONTACT_CHARS);

        if (cleanTags.isEmpty() && cleanContent.isEmpty()) {
            return null;
        }

        JSONObject obj = new JSONObject();
        try {
            JSONArray tagArr = new JSONArray();
            for (String t : cleanTags) {
                tagArr.put(t);
            }
            obj.put("tags", tagArr);
            obj.put("content", cleanContent);
            obj.put("contact", cleanContact);
            obj.put("include_diagnostics", includeDiagnostics);
        } catch (Throwable ignored) {
            return null;
        }
        return obj;
    }

    /** 为看板列表 reason 栏生成简明可读的中文反馈摘要。 */
    public static String fpBuildFeedbackReason(JSONObject feedbackObj) {
        if (feedbackObj == null) {
            return "用户意见反馈";
        }
        StringBuilder sb = new StringBuilder("用户反馈");
        JSONArray tags = feedbackObj.optJSONArray("tags");
        if (tags != null && tags.length() > 0) {
            sb.append(" [");
            for (int i = 0; i < tags.length() && i < 3; i++) {
                if (i > 0) {
                    sb.append('/');
                }
                sb.append(tags.optString(i, ""));
            }
            sb.append(']');
        }
        String content = fpSafeTrim(feedbackObj.optString("content", "")).replace('\n', ' ');
        if (!content.isEmpty()) {
            sb.append(": ").append(content);
        }
        return fpTrimUtf8Bytes(sb.toString(), 220);
    }

    /** 按 Unicode 码点安全截断最大字符数，避免劈断代理对。 */
    public static String fpTrimChars(String text, int maxChars) {
        if (text == null || text.isEmpty() || maxChars <= 0) {
            return "";
        }
        int len = text.length();
        int idx = 0;
        int count = 0;
        while (idx < len && count < maxChars) {
            int cp = text.codePointAt(idx);
            idx += Character.charCount(cp);
            count++;
        }
        return idx >= len ? text : text.substring(0, idx);
    }

    private static String fpScrubApiKeyOnly(String text, String secretKey) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        if (secretKey != null && secretKey.length() >= 8) {
            return text.replace(secretKey, "<REDACTED_KEY>");
        }
        return text;
    }

    private static String fpCleanSingleLineControlChars(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(s.length());
        boolean prevSpace = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c <= 0x1F || c == 0x7F) {
                if (!prevSpace) {
                    sb.append(' ');
                    prevSpace = true;
                }
            } else {
                sb.append(c);
                prevSpace = false;
            }
        }
        return sb.toString().trim();
    }

    private static String fpCleanMultilineControlChars(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\n' || c == '\t' || (c >= 0x20 && c != 0x7F)) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * 按车机/手机屏幕分辨率与 DPI 自适应计算全自制弹框目标宽度与最大高度（像素），返回 int[]{widthPx, maxHeightPx}。
     */
    public static int[] fpComputeAdaptiveDialogBoundsPx(
            int screenWidthPx,
            int screenHeightPx,
            float density,
            int preferredMaxWidthDp,
            float preferredMaxHeightRatio) {
        float safeDensity = density > 0.25f ? density : 1.0f;
        int safeW = Math.max(320, screenWidthPx);
        int safeH = Math.max(320, screenHeightPx);
        float screenWidthDp = safeW / safeDensity;
        float maxWCapPx = Math.max(320, preferredMaxWidthDp) * safeDensity;
        float heightRatio = preferredMaxHeightRatio > 0.4f && preferredMaxHeightRatio <= 0.94f
                ? preferredMaxHeightRatio : 0.86f;

        float targetW;
        if (screenWidthDp >= 1100f) {
            targetW = Math.min(maxWCapPx, Math.max(540f * safeDensity, safeW * 0.56f));
            heightRatio = Math.min(heightRatio, 0.84f);
        } else if (screenWidthDp >= 720f) {
            targetW = Math.min(maxWCapPx, Math.max(460f * safeDensity, safeW * 0.68f));
            heightRatio = Math.min(heightRatio, 0.86f);
        } else if (screenWidthDp >= 480f) {
            targetW = Math.min(maxWCapPx, safeW * 0.84f);
            heightRatio = Math.min(heightRatio, 0.88f);
        } else {
            targetW = Math.min(maxWCapPx, safeW * 0.92f);
            heightRatio = Math.min(heightRatio, 0.86f);
        }

        int finalW = Math.min((int) (safeW * 0.94f), Math.max((int) (280f * safeDensity), Math.round(targetW)));
        int finalMaxH = Math.max((int) (240f * safeDensity), Math.round(safeH * heightRatio));
        return new int[] { finalW, finalMaxH };
    }

    /**
     * 校验并解析专属站点 /v1/release 返回的版本清单：
     * - 强校验 code == 0、version_code > 0、apk_url 为合法 HTTPS 且与期望专属域名同源（防止跨站劫持）；
     * - 强校验 sha256 为 64 位十六进制、size_bytes 处于合理范围（1MB~300MB）；
     * - 返回规范化 JSONObject（含 has_update 布尔标记），不合法返回 null。
     */
    public static JSONObject fpParseReleaseManifest(String jsonText, long currentVersionCode, String expectedHost) {
        if (jsonText == null || jsonText.trim().isEmpty()) {
            return null;
        }
        try {
            JSONObject obj = new JSONObject(jsonText);
            if (obj.optInt("code", -1) != 0) {
                return null;
            }
            long remoteCode = obj.optLong("version_code", 0L);
            String verName = fpSafeTrim(obj.optString("version_name", ""));
            String apkUrl = fpSafeTrim(obj.optString("apk_url", ""));
            String sha256 = fpSafeTrim(obj.optString("sha256", "")).toLowerCase(Locale.US);
            long sizeBytes = obj.optLong("size_bytes", 0L);
            if (remoteCode <= 0L || verName.isEmpty() || !fpIsValidHttpsDomain(apkUrl)) {
                return null;
            }
            if (expectedHost != null && !expectedHost.trim().isEmpty()) {
                URI apkUri = URI.create(apkUrl);
                String apkHost = apkUri.getHost();
                int apkPort = apkUri.getPort();
                if (apkHost == null || !apkHost.equalsIgnoreCase(expectedHost.trim())) {
                    return null;
                }
                if (apkUri.getUserInfo() != null) {
                    return null;
                }
                if (apkPort != -1 && apkPort != 443) {
                    return null;
                }
            }
            if (sha256.length() != 64) {
                return null;
            }
            for (int i = 0; i < 64; i++) {
                char c = sha256.charAt(i);
                boolean hex = (c >= '0' && c <= '9') || (c >= 'a' && c <= 'f');
                if (!hex) {
                    return null;
                }
            }
            if (sizeBytes < 1024L * 1024L || sizeBytes > 300L * 1024L * 1024L) {
                return null;
            }
            JSONObject out = new JSONObject();
            out.put("version_code", remoteCode);
            out.put("version_name", fpTrimChars(verName, 32));
            out.put("title", fpTrimChars(fpFirstNonEmpty(obj.optString("title", ""), "ZCarPlay v" + verName), 64));
            out.put("changelog", fpTrimChars(fpSafeTrim(obj.optString("changelog", "")), 1200));
            out.put("apk_url", apkUrl);
            out.put("sha256", sha256);
            out.put("size_bytes", sizeBytes);
            out.put("force", obj.optBoolean("force", false));
            out.put("uninstall_required", obj.optBoolean("uninstall_required", false));
            out.put("install_hint", fpTrimChars(fpSafeTrim(obj.optString("install_hint", "")), 200));
            out.put("has_update", remoteCode > currentVersionCode);
            return out;
        } catch (Throwable ignored) {
            return null;
        }
    }

    /** 计算原始字节数组的 SHA-256 小写十六进制前缀（用于上报 APK 签名证书指纹前缀）。 */
    public static String fpSha256HexPrefix(byte[] rawBytes, int maxHexChars) {
        if (rawBytes == null || rawBytes.length == 0 || maxHexChars <= 0) {
            return "";
        }
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(rawBytes);
            int limit = Math.min(maxHexChars, digest.length * 2);
            char[] hexChars = "0123456789abcdef".toCharArray();
            StringBuilder sb = new StringBuilder(limit);
            for (int i = 0; i < digest.length && sb.length() < limit; i++) {
                int v = digest[i] & 0xFF;
                sb.append(hexChars[v >>> 4]);
                if (sb.length() < limit) {
                    sb.append(hexChars[v & 0x0F]);
                }
            }
            return sb.toString();
        } catch (Throwable ignored) {
            return "";
        }
    }

    /** 清洗用于 HTTP 请求头的短文本（仅保留可打印 ASCII，拒绝 CR/LF 与非法控制符）。 */
    public static String fpSanitizeHeaderValue(String raw, int maxLen) {
        if (raw == null || maxLen <= 0) {
            return "";
        }
        String trimmed = raw.trim();
        StringBuilder sb = new StringBuilder(Math.min(trimmed.length(), maxLen));
        for (int i = 0; i < trimmed.length() && sb.length() < maxLen; i++) {
            char c = trimmed.charAt(i);
            if (c >= 0x20 && c <= 0x7E) {
                sb.append(c);
            }
        }
        return sb.toString().trim();
    }

    /** 构造专属更新接口 User-Agent（命中服务端 ZCarPlay/ 白名单并附带版本号信息）。 */
    public static String fpBuildReleaseUserAgent(String versionName, long versionCode) {
        String raw = fpSafeTrim(versionName);
        StringBuilder sb = new StringBuilder(32);
        for (int i = 0; i < raw.length() && sb.length() < 32; i++) {
            char c = raw.charAt(i);
            boolean ok = (c >= '0' && c <= '9')
                    || (c >= 'A' && c <= 'Z')
                    || (c >= 'a' && c <= 'z')
                    || c == '.' || c == '-' || c == '_' || c == '+';
            if (ok) {
                sb.append(c);
            } else if (c == ' ') {
                sb.append('_');
            } else if (c == '\r' || c == '\n') {
                break;
            }
        }
        String cleanVer = sb.toString();
        if (cleanVer.isEmpty()) {
            cleanVer = "1.0";
        }
        if (versionCode > 0L) {
            return "ZCarPlay/" + cleanVer + " (vc=" + versionCode + ")";
        }
        return "ZCarPlay/" + cleanVer;
    }

    public static String fpSafeTrim(String s) {
        return s == null ? "" : s.trim();
    }
}
