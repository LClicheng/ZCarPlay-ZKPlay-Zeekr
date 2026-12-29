package com.zcplay.ext.performance;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Results.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001c\u001a\u00020\u0012J%\u0010\u001d\u001a\u00020\u001e*\u00020\u00122\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120 \"\u00020\u0012H\u0002¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020#H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019¨\u0006$"}, d2 = {"Lcom/zcplay/ext/performance/ReportLink;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "detailHtmlBytes", "", "posterPngBytes", "runId", "", "<init>", "([B[BJ)V", "server", "Ljava/net/ServerSocket;", "pool", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "transferring", "Ljava/net/Socket;", "token", "", "basePath", "indexPath", "posterPath", "detailPath", "landingBytes", "getLandingBytes", "()[B", "landingBytes$delegate", "Lkotlin/Lazy;", "start", "startsWithAny", "", "names", "", "(Ljava/lang/String;[Ljava/lang/String;)Z", "close", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class ReportLink implements AutoCloseable {
    private final String basePath;
    private final byte[] detailHtmlBytes;
    private final String detailPath;
    private final String indexPath;

    /* JADX INFO: renamed from: landingBytes$delegate, reason: from kotlin metadata */
    private final Lazy landingBytes;
    private final ScheduledExecutorService pool;
    private final String posterPath;
    private final byte[] posterPngBytes;
    private final long runId;
    private final ServerSocket server;
    private final String token;
    private volatile Socket transferring;

    public ReportLink(byte[] bArr, byte[] bArr2, long j) {
        Intrinsics.checkNotNullParameter(bArr, "detailHtmlBytes");
        this.detailHtmlBytes = bArr;
        this.posterPngBytes = bArr2;
        this.runId = j;
        this.server = new ServerSocket();
        this.pool = Executors.newScheduledThreadPool(2);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.token = string;
        String str = "/" + string;
        this.basePath = str;
        this.indexPath = str + "/ZCarPlay-Performance.html";
        this.posterPath = str + "/poster.png";
        this.detailPath = str + "/detail.html";
        this.landingBytes = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.performance.ReportLink$$ExternalSyntheticLambda0
            public final Object invoke() {
                return ReportLink.landingBytes_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ ReportLink(byte[] bArr, byte[] bArr2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, (i & 2) != 0 ? null : bArr2, (i & 4) != 0 ? System.currentTimeMillis() : j);
    }

    private final byte[] fpFetchLandingBytes() {
        return (byte[]) this.landingBytes.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] landingBytes_delegate$lambda$0(ReportLink reportLink) {
        if (reportLink.posterPngBytes == null) {
            return reportLink.detailHtmlBytes;
        }
        String str = reportLink.posterPath;
        byte[] bytes = ("<!doctype html><html lang=\"zh-CN\"><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><title>ZCarPlay Performance · 高清战报</title>\n<style>*{box-sizing:border-box}body{margin:0;background:#070709;color:#f5f5f7;font:15px -apple-system,BlinkMacSystemFont,sans-serif;padding:18px 14px 36px;display:flex;flex-direction:column;align-items:center}\n.wrap{width:100%;max-width:520px;display:flex;flex-direction:column;gap:14px}\nimg{width:100%;border-radius:18px;border:1px solid #2b2b33;box-shadow:0 20px 50px #000a;display:block}\n.tip{text-align:center;color:#a5a5b0;font-size:13px;margin:2px 0}\n.actions{display:flex;gap:10px}\na{flex:1;text-align:center;text-decoration:none;padding:14px 12px;border-radius:14px;font-weight:600;font-size:15px}\n.hot{background:linear-gradient(110deg,#f3302a,#ce0919);color:#fff}\n.sub{background:#18181d;color:#e6e6ee;border:1px solid #30303a}\n</style></head><body><div class=\"wrap\">\n<img src=\"" + str + "\" alt=\"ZCarPlay Performance 战报长图\">\n<div class=\"tip\">长按上方战报图可直接保存至相册，或点击下方按钮下载原图</div>\n<div class=\"actions\"><a class=\"hot\" href=\"" + str + "\" download=\"ZCarPlay-Performance-" + reportLink.runId + ".png\">保存高清战报图 (PNG)</a><a class=\"sub\" href=\"" + reportLink.detailPath + "\">完整采样明细</a></div>\n</div></body></html>").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public final String start() throws IOException {
        Object next;
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
        ArrayList list = Collections.list(networkInterfaces);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            NetworkInterface networkInterface = (NetworkInterface) obj;
            if (networkInterface.isUp() && !networkInterface.isLoopback() && !networkInterface.isVirtual()) {
                String name = networkInterface.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (fpOpStartsWithAny(lowerCase, "wlan", "ap", "swlan", "softap", "eth", "wifi", "wi-fi", "wireless", "br")) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Enumeration<InetAddress> inetAddresses = ((NetworkInterface) it.next()).getInetAddresses();
            Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
            ArrayList list2 = Collections.list(inetAddresses);
            Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
            CollectionsKt.addAll(arrayList2, list2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (obj2 instanceof Inet4Address) {
                arrayList3.add(obj2);
            }
        }
        Iterator it2 = arrayList3.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((Inet4Address) next).isSiteLocalAddress());
        Inet4Address inet4Address = (Inet4Address) next;
        if (inet4Address == null) {
            throw new IllegalStateException("需要连接同一局域网".toString());
        }
        this.server.bind(new InetSocketAddress(inet4Address, 0), 4);
        this.pool.schedule(new Runnable() { // from class: com.zcplay.ext.performance.ReportLink$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.close();
            }
        }, 5L, TimeUnit.MINUTES);
        this.pool.execute(new Runnable() { // from class: com.zcplay.ext.performance.ReportLink$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                ReportLink.start$lambda$8(this.f$0);
            }
        });
        return "http://" + inet4Address.getHostAddress() + ":" + this.server.getLocalPort() + this.indexPath;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:53:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0177 A[Catch: all -> 0x01d4, TryCatch #0 {all -> 0x01d4, blocks: (B:15:0x0033, B:17:0x0040, B:19:0x004f, B:21:0x005c, B:23:0x0067, B:24:0x006c, B:26:0x0074, B:33:0x0083, B:34:0x0088, B:37:0x00ae, B:40:0x00c1, B:42:0x00c9, B:44:0x00d1, B:46:0x00ea, B:58:0x01c5, B:48:0x0129, B:50:0x0131, B:52:0x0135, B:54:0x0177, B:56:0x017f, B:57:0x01b7, B:22:0x005f, B:59:0x01c8), top: B:71:0x0033, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01b7 A[Catch: all -> 0x01d4, TryCatch #0 {all -> 0x01d4, blocks: (B:15:0x0033, B:17:0x0040, B:19:0x004f, B:21:0x005c, B:23:0x0067, B:24:0x006c, B:26:0x0074, B:33:0x0083, B:34:0x0088, B:37:0x00ae, B:40:0x00c1, B:42:0x00c9, B:44:0x00d1, B:46:0x00ea, B:58:0x01c5, B:48:0x0129, B:50:0x0131, B:52:0x0135, B:54:0x0177, B:56:0x017f, B:57:0x01b7, B:22:0x005f, B:59:0x01c8), top: B:71:0x0033, outer: #3 }] */
    public static final void start$lambda$8(ReportLink reportLink) {
        Object obj;
        byte[] bArr;
        int i;
        while (!reportLink.server.isClosed()) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(reportLink.server.accept());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Socket socket = (Socket) obj;
            if (socket == null) {
                return;
            }
            try {
                Result.Companion companion3 = Result.Companion;
                Socket socket2 = socket;
                try {
                    Socket socket3 = socket2;
                    reportLink.transferring = socket3;
                    if (!reportLink.server.isClosed()) {
                        socket3.setSoTimeout(3000);
                        if (socket3.getInetAddress().isSiteLocalAddress()) {
                            InputStream inputStream = socket3.getInputStream();
                            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                            BufferedInputStream bufferedInputStream = inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, 8192);
                            StringBuilder sb = new StringBuilder();
                            while (sb.length() < 256 && (i = bufferedInputStream.read()) >= 0 && i != 13 && i != 10) {
                                sb.append((char) i);
                            }
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            String str = (String) CollectionsKt.getOrNull(StringsKt.split$default(string, new char[]{' '}, false, 0, 6, (Object) null), 1);
                            if (str == null) {
                                str = "";
                            }
                            boolean zStartsWith$default = StringsKt.startsWith$default(string, "GET ", false, 2, (Object) null);
                            OutputStream outputStream = socket3.getOutputStream();
                            if (zStartsWith$default) {
                                if (!Intrinsics.areEqual(str, reportLink.indexPath) && !Intrinsics.areEqual(str, reportLink.basePath)) {
                                    if (!Intrinsics.areEqual(str, reportLink.basePath + "/")) {
                                        if (!zStartsWith$default) {
                                            if (!zStartsWith$default) {
                                                byte[] bytes = "HTTP/1.1 404 Not Found\r\nContent-Length: 0\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n".getBytes(Charsets.UTF_8);
                                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                                outputStream.write(bytes);
                                            } else {
                                                byte[] bytes2 = "HTTP/1.1 404 Not Found\r\nContent-Length: 0\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n".getBytes(Charsets.UTF_8);
                                                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                                outputStream.write(bytes2);
                                            }
                                        } else if (!zStartsWith$default) {
                                            byte[] bytes3 = "HTTP/1.1 404 Not Found\r\nContent-Length: 0\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n".getBytes(Charsets.UTF_8);
                                            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                                            outputStream.write(bytes3);
                                        } else {
                                            byte[] bytes4 = "HTTP/1.1 404 Not Found\r\nContent-Length: 0\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n".getBytes(Charsets.UTF_8);
                                            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                                            outputStream.write(bytes4);
                                        }
                                    }
                                }
                                byte[] bytes5 = ("HTTP/1.1 " + ("200 OK\r\nContent-Type: text/html; charset=utf-8\r\nContent-Security-Policy: default-src 'none'; img-src 'self' data:; style-src 'unsafe-inline'\r\nContent-Length: " + reportLink.fpFetchLandingBytes().length) + "\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n").getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                                outputStream.write(bytes5);
                                outputStream.write(reportLink.fpFetchLandingBytes());
                            } else if (!zStartsWith$default && Intrinsics.areEqual(str, reportLink.posterPath) && (bArr = reportLink.posterPngBytes) != null) {
                                byte[] bytes6 = ("HTTP/1.1 " + ("200 OK\r\nContent-Type: image/png\r\nContent-Disposition: inline; filename=\"ZCarPlay-Performance-" + reportLink.runId + ".png\"\r\nContent-Length: " + bArr.length) + "\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n").getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
                                outputStream.write(bytes6);
                                outputStream.write(reportLink.posterPngBytes);
                            } else if (!zStartsWith$default && Intrinsics.areEqual(str, reportLink.detailPath)) {
                                byte[] bytes7 = ("HTTP/1.1 " + ("200 OK\r\nContent-Type: text/html; charset=utf-8\r\nContent-Security-Policy: default-src 'none'; style-src 'unsafe-inline'\r\nContent-Length: " + reportLink.detailHtmlBytes.length) + "\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n").getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes7, "getBytes(...)");
                                outputStream.write(bytes7);
                                outputStream.write(reportLink.detailHtmlBytes);
                            } else {
                                byte[] bytes8 = "HTTP/1.1 404 Not Found\r\nContent-Length: 0\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n".getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes8, "getBytes(...)");
                                outputStream.write(bytes8);
                            }
                            outputStream.flush();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(socket2, (Throwable) null);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(socket2, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            ReportLink reportLink = this;
            this.server.close();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            ReportLink reportLink2 = this;
            Socket socket = this.transferring;
            if (socket != null) {
                socket.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        this.pool.shutdownNow();
    }

    private final boolean fpOpStartsWithAny(String str, String... strArr) {
        for (String str2 : strArr) {
            if (StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
