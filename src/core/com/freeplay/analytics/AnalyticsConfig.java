package com.freeplay.analytics;

/**
 * 遥测与诊断上报配置占位类。
 * 源码仓库中仅保留安全占位，绝不存放真实线上地址、优选引导域或鉴权密钥；
 * 正式构建时由打包脚本在独立临时目录从本机受控配置文件动态注入。
 */
public final class AnalyticsConfig {
    public static final String APP_ID = "freeplay";
    public static final String APP_DISPLAY_NAME = "ZCarPlay";
    public static final String ENDPOINT_URL = "";
    public static final String RELEASE_URL = "";
    public static final String API_KEY_HEADER = "X-Api-Key";
    public static final String API_KEY = "";
    /** 可选：自有灰云优选引导域名（用于首次冷启解析大陆优选边缘 IP） */
    public static final String EDGE_DNS_HOST = "";
    /** 可选：静态兜底优选 IPv4 列表（逗号分隔，仅作第 3 级兜底） */
    public static final String FALLBACK_IPS_CSV = "";

    private AnalyticsConfig() {
    }

    public static boolean fpIsEnabled() {
        return AnalyticsPolicy.fpIsValidHttpsDomain(ENDPOINT_URL)
                && API_KEY != null
                && API_KEY.trim().length() >= 16;
    }

    public static boolean fpIsUpdateEnabled() {
        return AnalyticsPolicy.fpIsValidHttpsDomain(RELEASE_URL)
                && API_KEY != null
                && API_KEY.trim().length() >= 16;
    }
}
