package com.freeplay.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URL;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SNIServerName;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/**
 * 大陆四级动态优选边缘节点路由器（真正接管 Android HttpsURLConnection TCP 目标 IP + 严格 TLS SNI & 证书校验）：
 * - Stage 1：服务端最近一次 HTTP 200 下发并持久化在本地的未过期 nodes（最多尝试 2 个）；
 * - Stage 2：Stage 1 无缓存或全部失败时，解析自有灰云可控引导域 EDGE_DNS_HOST（最多尝试 2 个）；
 * - Stage 3：Stage 2 失败时，尝试构建期注入的静态香港兜底 IPv4（最多尝试 2 个）；
 * - Stage 4：全部优选 IP 建连失败时，回退原始域名走系统默认 DNS。
 *
 * 关键实现原理（兼容 Android 7~17 内置 OkHttp RealConnection）：
 * 将连接 URL 主机改写为优选 IP（确保底层 TCP Socket 必然直连目标 IP:443，绕开异常或慢速默认 DNS），
 * 同时通过 SniPinnedSslSocketFactory 将 TLS SNI 强制设为原始目标域名，
 * 通过 SniPinnedHostnameVerifier 严格委托系统默认 HostnameVerifier 校验原始域名证书，
 * 并显式设置 HTTP Host 请求头为原始域名（不降低任何 TLS 安全性）。
 */
public final class EdgeRouteManager {
    private static final String PREF_EDGE = "fp_analytics_edge_nodes";
    private static final String KEY_NODES_CSV = "nodes_csv";
    private static final String KEY_EXPIRES_AT_MS = "expires_at_ms";
    private static final String KEY_FASTEST_IP = "fastest_ip";
    private static final int PROBE_TIMEOUT_MS = 1800;
    private static final int MAX_PROBE_CANDIDATES = 4;
    private static final int MAX_PER_STAGE = 2;

    /**
     * 强制锁定 TLS SNI 的 SSLSocket 代理包装：
     * Android 7~14 内置 OkHttp RealConnection 在 createSocket 返回后会调用 Platform.configureTlsExtensions，
     * 将 IP 文本回写到 Conscrypt 导致 SNI 丢失；通过包装 SSLSocket 并在 startHandshake 前
     * 再次写入标准 API 24+ SNIHostName，仅在旧系统或标准 API 失败时回退反射 setHostname，
     * 避免在 Android 11+ 上反复触发 max-target-q 隐藏 API 反射拦截告警。
     */
    private static final class SniPinnedSslSocket extends SSLSocket {
        private static volatile boolean legacySetHostnameBlocked;
        private final SSLSocket delegate;
        private final String sniHost;

        SniPinnedSslSocket(SSLSocket delegate, String sniHost) {
            this.delegate = delegate;
            this.sniHost = sniHost;
            fpApplySni(delegate, sniHost);
        }

        private static void fpApplySni(SSLSocket socket, String host) {
            if (socket == null || host == null || host.isEmpty()) {
                return;
            }
            boolean standardApplied = false;
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    SSLParameters params = socket.getSSLParameters();
                    if (params != null) {
                        params.setServerNames(Collections.<SNIServerName>singletonList(new SNIHostName(host)));
                        socket.setSSLParameters(params);
                        standardApplied = true;
                    }
                } catch (Throwable ignored) {
                }
            }
            if (!standardApplied && !legacySetHostnameBlocked) {
                try {
                    Method setHost = socket.getClass().getMethod("setHostname", String.class);
                    setHost.invoke(socket, host);
                } catch (NoSuchMethodException e) {
                    legacySetHostnameBlocked = true;
                } catch (SecurityException e) {
                    legacySetHostnameBlocked = true;
                } catch (Throwable ignored) {
                }
            }
        }

        @Override
        public void startHandshake() throws IOException {
            fpApplySni(delegate, sniHost);
            delegate.startHandshake();
        }

        @Override
        public void setSSLParameters(SSLParameters params) {
            if (params != null && Build.VERSION.SDK_INT >= 24) {
                try {
                    params.setServerNames(Collections.<SNIServerName>singletonList(new SNIHostName(sniHost)));
                } catch (Throwable ignored) {
                }
            }
            delegate.setSSLParameters(params);
        }

        @Override public SSLParameters getSSLParameters() { return delegate.getSSLParameters(); }
        @Override public String[] getSupportedCipherSuites() { return delegate.getSupportedCipherSuites(); }
        @Override public String[] getEnabledCipherSuites() { return delegate.getEnabledCipherSuites(); }
        @Override public void setEnabledCipherSuites(String[] suites) { delegate.setEnabledCipherSuites(suites); }
        @Override public String[] getSupportedProtocols() { return delegate.getSupportedProtocols(); }
        @Override public String[] getEnabledProtocols() { return delegate.getEnabledProtocols(); }
        @Override public void setEnabledProtocols(String[] protocols) { delegate.setEnabledProtocols(protocols); }
        @Override public SSLSession getSession() { return delegate.getSession(); }
        @Override public SSLSession getHandshakeSession() { return delegate.getHandshakeSession(); }
        @Override public void addHandshakeCompletedListener(HandshakeCompletedListener l) { delegate.addHandshakeCompletedListener(l); }
        @Override public void removeHandshakeCompletedListener(HandshakeCompletedListener l) { delegate.removeHandshakeCompletedListener(l); }
        @Override public void setUseClientMode(boolean mode) { delegate.setUseClientMode(mode); }
        @Override public boolean getUseClientMode() { return delegate.getUseClientMode(); }
        @Override public void setNeedClientAuth(boolean need) { delegate.setNeedClientAuth(need); }
        @Override public boolean getNeedClientAuth() { return delegate.getNeedClientAuth(); }
        @Override public void setWantClientAuth(boolean want) { delegate.setWantClientAuth(want); }
        @Override public boolean getWantClientAuth() { return delegate.getWantClientAuth(); }
        @Override public void setEnableSessionCreation(boolean flag) { delegate.setEnableSessionCreation(flag); }
        @Override public boolean getEnableSessionCreation() { return delegate.getEnableSessionCreation(); }
        @Override public void bind(SocketAddress bindpoint) throws IOException { delegate.bind(bindpoint); }
        @Override public synchronized void close() throws IOException { delegate.close(); }
        @Override public void connect(SocketAddress endpoint) throws IOException { delegate.connect(endpoint); }
        @Override public void connect(SocketAddress endpoint, int timeout) throws IOException { delegate.connect(endpoint, timeout); }
        @Override public SocketChannel getChannel() { return delegate.getChannel(); }
        @Override public InetAddress getInetAddress() { return delegate.getInetAddress(); }
        @Override public InputStream getInputStream() throws IOException { return delegate.getInputStream(); }
        @Override public boolean getKeepAlive() throws SocketException { return delegate.getKeepAlive(); }
        @Override public InetAddress getLocalAddress() { return delegate.getLocalAddress(); }
        @Override public int getLocalPort() { return delegate.getLocalPort(); }
        @Override public SocketAddress getLocalSocketAddress() { return delegate.getLocalSocketAddress(); }
        @Override public boolean getOOBInline() throws SocketException { return delegate.getOOBInline(); }
        @Override public OutputStream getOutputStream() throws IOException { return delegate.getOutputStream(); }
        @Override public int getPort() { return delegate.getPort(); }
        @Override public synchronized int getReceiveBufferSize() throws SocketException { return delegate.getReceiveBufferSize(); }
        @Override public SocketAddress getRemoteSocketAddress() { return delegate.getRemoteSocketAddress(); }
        @Override public boolean getReuseAddress() throws SocketException { return delegate.getReuseAddress(); }
        @Override public synchronized int getSendBufferSize() throws SocketException { return delegate.getSendBufferSize(); }
        @Override public int getSoLinger() throws SocketException { return delegate.getSoLinger(); }
        @Override public synchronized int getSoTimeout() throws SocketException { return delegate.getSoTimeout(); }
        @Override public boolean getTcpNoDelay() throws SocketException { return delegate.getTcpNoDelay(); }
        @Override public int getTrafficClass() throws SocketException { return delegate.getTrafficClass(); }
        @Override public boolean isBound() { return delegate.isBound(); }
        @Override public boolean isClosed() { return delegate.isClosed(); }
        @Override public boolean isConnected() { return delegate.isConnected(); }
        @Override public boolean isInputShutdown() { return delegate.isInputShutdown(); }
        @Override public boolean isOutputShutdown() { return delegate.isOutputShutdown(); }
        @Override public void sendUrgentData(int data) throws IOException { delegate.sendUrgentData(data); }
        @Override public void setKeepAlive(boolean on) throws SocketException { delegate.setKeepAlive(on); }
        @Override public void setOOBInline(boolean on) throws SocketException { delegate.setOOBInline(on); }
        @Override public void setPerformancePreferences(int ct, int lat, int bw) { delegate.setPerformancePreferences(ct, lat, bw); }
        @Override public synchronized void setReceiveBufferSize(int size) throws SocketException { delegate.setReceiveBufferSize(size); }
        @Override public void setReuseAddress(boolean on) throws SocketException { delegate.setReuseAddress(on); }
        @Override public synchronized void setSendBufferSize(int size) throws SocketException { delegate.setSendBufferSize(size); }
        @Override public void setSoLinger(boolean on, int linger) throws SocketException { delegate.setSoLinger(on, linger); }
        @Override public synchronized void setSoTimeout(int timeout) throws SocketException { delegate.setSoTimeout(timeout); }
        @Override public void setTcpNoDelay(boolean on) throws SocketException { delegate.setTcpNoDelay(on); }
        @Override public void setTrafficClass(int tc) throws SocketException { delegate.setTrafficClass(tc); }
        @Override public void shutdownInput() throws IOException { delegate.shutdownInput(); }
        @Override public void shutdownOutput() throws IOException { delegate.shutdownOutput(); }
        @Override public String toString() { return delegate.toString(); }
    }

    /** 严格保持 SNI 为原始域名的 SSLSocketFactory 包装器，同时覆盖 Android RealConnection 使用的 4 参包装重载。 */
    private static final class SniPinnedSslSocketFactory extends SSLSocketFactory {
        private final SSLSocketFactory delegate;
        private final String sniHost;

        SniPinnedSslSocketFactory(SSLSocketFactory delegate, String sniHost) {
            this.delegate = delegate;
            this.sniHost = sniHost;
        }

        private Socket fpConfigureSni(Socket socket) {
            if (socket instanceof SSLSocket) {
                return new SniPinnedSslSocket((SSLSocket) socket, sniHost);
            }
            return socket;
        }

        @Override
        public String[] getDefaultCipherSuites() {
            return delegate.getDefaultCipherSuites();
        }

        @Override
        public String[] getSupportedCipherSuites() {
            return delegate.getSupportedCipherSuites();
        }

        @Override
        public Socket createSocket(Socket s, String host, int port, boolean autoClose) throws IOException {
            return fpConfigureSni(delegate.createSocket(s, sniHost, port, autoClose));
        }

        @Override
        public Socket createSocket(String host, int port) throws IOException {
            return fpConfigureSni(delegate.createSocket(host, port));
        }

        @Override
        public Socket createSocket(String host, int port, InetAddress localHost, int localPort) throws IOException {
            return fpConfigureSni(delegate.createSocket(host, port, localHost, localPort));
        }

        @Override
        public Socket createSocket(InetAddress host, int port) throws IOException {
            return fpConfigureSni(delegate.createSocket(host, port));
        }

        @Override
        public Socket createSocket(InetAddress address, int port, InetAddress localAddress, int localPort) throws IOException {
            return fpConfigureSni(delegate.createSocket(address, port, localAddress, localPort));
        }
    }

    /** 严格委托系统默认 HostnameVerifier 针对原始域名校验服务端证书，绝不放宽或跳过校验。 */
    private static final class SniPinnedHostnameVerifier implements HostnameVerifier {
        private final HostnameVerifier delegate;
        private final String expectedHost;

        SniPinnedHostnameVerifier(HostnameVerifier delegate, String expectedHost) {
            this.delegate = delegate;
            this.expectedHost = expectedHost;
        }

        @Override
        public boolean verify(String hostname, SSLSession session) {
            return delegate.verify(expectedHost, session);
        }
    }

    private EdgeRouteManager() {
    }

    /** 服务端 HTTP 200 返回 nodes / nodes_ttl 时持久化到本地缓存。 */
    public static void fpSaveServerNodes(Context app, JSONObject resp) {
        if (app == null || resp == null) {
            return;
        }
        try {
            JSONArray arr = resp.optJSONArray("nodes");
            if (arr == null || arr.length() == 0) {
                return;
            }
            List<String> valid = new ArrayList<String>();
            for (int i = 0; i < arr.length() && valid.size() < 8; i++) {
                String ip = AnalyticsPolicy.fpSafeTrim(arr.optString(i, ""));
                if (AnalyticsPolicy.fpIsValidIpv4(ip) && !valid.contains(ip)) {
                    valid.add(ip);
                }
            }
            if (valid.isEmpty()) {
                return;
            }
            long ttlSec = resp.optLong("nodes_ttl", 21600L);
            if (ttlSec < 600L) ttlSec = 600L;
            if (ttlSec > 86400L) ttlSec = 86400L;
            long expiresAt = System.currentTimeMillis() + ttlSec * 1000L;
            StringBuilder csv = new StringBuilder();
            for (int i = 0; i < valid.size(); i++) {
                if (i > 0) csv.append(',');
                csv.append(valid.get(i));
            }
            SharedPreferences sp = app.getApplicationContext().getSharedPreferences(PREF_EDGE, Context.MODE_PRIVATE);
            sp.edit()
                    .putString(KEY_NODES_CSV, csv.toString())
                    .putLong(KEY_EXPIRES_AT_MS, expiresAt)
                    .apply();
        } catch (Throwable ignored) {
        }
    }

    /**
     * 按四级容灾分阶段构造路由计划：
     * Stage 1（服务端动态 nodes，最多 2 个）-> Stage 2（引导域 EDGE_DNS_HOST，最多 2 个）
     * -> Stage 3（静态兜底 IPv4，最多 2 个）-> Stage 4（null 表示系统默认 DNS 回退）。
     * 各级拥有独立尝试预算，不会因前一级节点数量多而挤占后级容灾名额。
     */
    public static List<String> fpBuildStagedRoutes(Context app) {
        Set<String> seen = new LinkedHashSet<String>();
        List<String> plan = new ArrayList<String>(8);
        long now = System.currentTimeMillis();

        String fastest = "";
        List<String> serverNodes = new ArrayList<String>();
        if (app != null) {
            try {
                SharedPreferences sp = app.getApplicationContext().getSharedPreferences(PREF_EDGE, Context.MODE_PRIVATE);
                fastest = AnalyticsPolicy.fpSafeTrim(sp.getString(KEY_FASTEST_IP, ""));
                long exp = sp.getLong(KEY_EXPIRES_AT_MS, 0L);
                if (exp > now) {
                    serverNodes = fpParseCsvIpv4(sp.getString(KEY_NODES_CSV, ""));
                }
            } catch (Throwable ignored) {
            }
        }

        // Stage 1: 未过期服务端动态 nodes（有 fastest 时置顶，否则先轻量测速挑最快）
        if (!serverNodes.isEmpty()) {
            List<String> stage1 = new ArrayList<String>(serverNodes.size());
            if (AnalyticsPolicy.fpIsValidIpv4(fastest) && serverNodes.contains(fastest)) {
                stage1.add(fastest);
            } else {
                String best = fpProbeFastestIpv4(serverNodes);
                if (!best.isEmpty()) {
                    stage1.add(best);
                    fpRememberFastest(app, best);
                }
            }
            for (String ip : serverNodes) {
                if (!stage1.contains(ip)) {
                    stage1.add(ip);
                }
            }
            fpAppendStageBudget(plan, seen, stage1, MAX_PER_STAGE);
        }

        // Stage 2: 可控引导域 EDGE_DNS_HOST（无论 Stage 1 是否有缓存，均独立保留预算作二级容灾）
        List<String> guideIps = fpResolveGuideDnsIpv4(AnalyticsConfig.EDGE_DNS_HOST);
        if (!guideIps.isEmpty()) {
            List<String> stage2 = new ArrayList<String>(guideIps.size());
            if (plan.isEmpty()) {
                String best = fpProbeFastestIpv4(guideIps);
                if (!best.isEmpty()) {
                    stage2.add(best);
                    fpRememberFastest(app, best);
                }
            }
            for (String ip : guideIps) {
                if (!stage2.contains(ip)) {
                    stage2.add(ip);
                }
            }
            fpAppendStageBudget(plan, seen, stage2, MAX_PER_STAGE);
        }

        // Stage 3: 静态香港兜底 IPv4
        List<String> fallbackIps = fpParseCsvIpv4(AnalyticsConfig.FALLBACK_IPS_CSV);
        fpAppendStageBudget(plan, seen, fallbackIps, MAX_PER_STAGE);

        // Stage 4: 系统默认 DNS 终极兜底
        plan.add(null);
        return plan;
    }

    /** 打开直连目标优选 IP（或系统默认 DNS）的 HttpsURLConnection，并绑定严格 SNI 与证书校验。 */
    public static HttpsURLConnection fpOpenPinnedConnection(URL originalUrl, String pinnedIp) throws IOException {
        if (!AnalyticsPolicy.fpIsValidIpv4(pinnedIp)) {
            return (HttpsURLConnection) originalUrl.openConnection();
        }
        String originalHost = originalUrl.getHost();
        int port = originalUrl.getPort();
        String file = originalUrl.getFile();
        URL ipUrl = new URL("https", pinnedIp, port, file);
        HttpsURLConnection conn = (HttpsURLConnection) ipUrl.openConnection();
        conn.setRequestProperty("Host", port > 0 && port != 443 ? (originalHost + ":" + port) : originalHost);
        conn.setSSLSocketFactory(new SniPinnedSslSocketFactory(HttpsURLConnection.getDefaultSSLSocketFactory(), originalHost));
        conn.setHostnameVerifier(new SniPinnedHostnameVerifier(HttpsURLConnection.getDefaultHostnameVerifier(), originalHost));
        return conn;
    }

    public static void fpMarkRouteSuccess(Context app, String ip) {
        if (app != null && AnalyticsPolicy.fpIsValidIpv4(ip)) {
            fpRememberFastest(app, ip);
        }
    }

    public static void fpMarkRouteFailure(Context app, String ip) {
        if (app == null || !AnalyticsPolicy.fpIsValidIpv4(ip)) {
            return;
        }
        try {
            SharedPreferences sp = app.getApplicationContext().getSharedPreferences(PREF_EDGE, Context.MODE_PRIVATE);
            if (ip.equals(sp.getString(KEY_FASTEST_IP, ""))) {
                sp.edit().remove(KEY_FASTEST_IP).apply();
            }
        } catch (Throwable ignored) {
        }
    }

    private static void fpAppendStageBudget(List<String> plan, Set<String> seen, List<String> candidates, int budget) {
        int added = 0;
        for (int i = 0; i < candidates.size() && added < budget; i++) {
            String ip = candidates.get(i);
            if (AnalyticsPolicy.fpIsValidIpv4(ip) && seen.add(ip)) {
                plan.add(ip);
                added++;
            }
        }
    }

    private static void fpRememberFastest(Context app, String ip) {
        if (app == null || !AnalyticsPolicy.fpIsValidIpv4(ip)) {
            return;
        }
        try {
            app.getApplicationContext()
                    .getSharedPreferences(PREF_EDGE, Context.MODE_PRIVATE)
                    .edit()
                    .putString(KEY_FASTEST_IP, ip)
                    .apply();
        } catch (Throwable ignored) {
        }
    }

    private static List<String> fpResolveGuideDnsIpv4(String host) {
        List<String> out = new ArrayList<String>();
        String clean = AnalyticsPolicy.fpSafeTrim(host);
        if (clean.isEmpty()) {
            return out;
        }
        try {
            InetAddress[] addrs = InetAddress.getAllByName(clean);
            if (addrs != null) {
                for (InetAddress addr : addrs) {
                    if (addr instanceof Inet4Address) {
                        String ip = addr.getHostAddress();
                        if (AnalyticsPolicy.fpIsValidIpv4(ip) && !out.contains(ip)) {
                            out.add(ip);
                        }
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    private static String fpProbeFastestIpv4(List<String> candidates) {
        if (candidates == null || candidates.isEmpty()) {
            return "";
        }
        if (candidates.size() == 1) {
            return candidates.get(0);
        }
        String bestIp = "";
        long bestRtt = Long.MAX_VALUE;
        int limit = Math.min(candidates.size(), MAX_PROBE_CANDIDATES);
        for (int i = 0; i < limit; i++) {
            String ip = candidates.get(i);
            long t0 = System.nanoTime();
            Socket s = new Socket();
            try {
                s.connect(new InetSocketAddress(InetAddress.getByName(ip), 443), PROBE_TIMEOUT_MS);
                long rtt = System.nanoTime() - t0;
                if (rtt < bestRtt) {
                    bestRtt = rtt;
                    bestIp = ip;
                }
            } catch (Throwable ignored) {
            } finally {
                try {
                    s.close();
                } catch (Throwable ignored) {
                }
            }
        }
        return bestIp;
    }

    static List<String> fpParseCsvIpv4(String csv) {
        List<String> out = new ArrayList<String>();
        String clean = AnalyticsPolicy.fpSafeTrim(csv);
        if (clean.isEmpty()) {
            return out;
        }
        String[] parts = clean.split(",");
        for (String p : parts) {
            String ip = AnalyticsPolicy.fpSafeTrim(p);
            if (AnalyticsPolicy.fpIsValidIpv4(ip) && !out.contains(ip)) {
                out.add(ip);
            }
        }
        return out;
    }
}
