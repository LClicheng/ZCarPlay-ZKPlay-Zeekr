package com.shilapi.xcertplay;

import java.net.HttpURLConnection;

/**
 * 诊断上传目标地址校验与连接安全回收辅助类。
 * 仅允许私有局域网 IPv4（RFC1918）或本机回环 127.0.0.1 及合法端口。
 */
public final class DiagEndpointValidator {
    private DiagEndpointValidator() {}

    public static String normalizeAndValidate(String raw) {
        if (raw == null) {
            return null;
        }
        String s = raw.trim();
        if (s.isEmpty()) {
            return null;
        }
        // 拒绝协议头、userinfo、路径、参数、片段及空白字符
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c <= 0x20 || c == '/' || c == '\\' || c == '?' || c == '#' || c == '@') {
                return null;
            }
        }
        String host = s;
        String portStr = "8899";
        int colon = s.indexOf(':');
        if (colon >= 0) {
            // 仅允许单个冒号（IPv4:port）
            if (s.indexOf(':', colon + 1) >= 0) {
                return null;
            }
            host = s.substring(0, colon);
            portStr = s.substring(colon + 1);
            if (portStr.isEmpty()) {
                return null;
            }
        }
        if (!isAllowedPrivateIpv4(host)) {
            return null;
        }
        int port;
        try {
            if (portStr.length() > 5) {
                return null;
            }
            for (int i = 0; i < portStr.length(); i++) {
                char c = portStr.charAt(i);
                if (c < '0' || c > '9') {
                    return null;
                }
            }
            port = Integer.parseInt(portStr);
        } catch (NumberFormatException e) {
            return null;
        }
        if (port < 1 || port > 65535) {
            return null;
        }
        return host + ":" + port;
    }

    public static boolean isAllowedPrivateIpv4(String host) {
        if (host == null || host.isEmpty()) {
            return false;
        }
        String[] parts = host.split("\\.", -1);
        if (parts.length != 4) {
            return false;
        }
        int[] octets = new int[4];
        for (int i = 0; i < 4; i++) {
            String p = parts[i];
            if (p.isEmpty() || p.length() > 3) {
                return false;
            }
            // 禁止前导零（如 010.0.0.1），避免八进制解析歧义
            if (p.length() > 1 && p.charAt(0) == '0') {
                return false;
            }
            for (int j = 0; j < p.length(); j++) {
                char c = p.charAt(j);
                if (c < '0' || c > '9') {
                    return false;
                }
            }
            int v = Integer.parseInt(p);
            if (v < 0 || v > 255) {
                return false;
            }
            octets[i] = v;
        }
        if (octets[0] == 10) {
            return true;
        }
        if (octets[0] == 172 && octets[1] >= 16 && octets[1] <= 31) {
            return true;
        }
        if (octets[0] == 192 && octets[1] == 168) {
            return true;
        }
        return octets[0] == 127 && octets[1] == 0 && octets[2] == 0 && octets[3] == 1;
    }

    public static void disconnectQuietly(HttpURLConnection conn) {
        if (conn == null) {
            return;
        }
        try {
            conn.disconnect();
        } catch (Throwable ignored) {
        }
    }
}
