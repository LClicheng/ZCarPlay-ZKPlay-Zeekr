package com.zcplay.shell.runtime;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.zcplay.shell.api.ModuleInstallResult;
import com.zcplay.shell.api.ModuleSlotStatus;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: LanModuleTransferServer.kt */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 I2\u00020\u0001:\u0002HIBu\u0012$\u0010\u0002\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\t\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u001f\u001a\u00020\u001eJ\b\u0010 \u001a\u0004\u0018\u00010\u001eJ\b\u0010!\u001a\u00020\"H\u0016J\u0018\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u001eH\u0002J\u0018\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(2\u0006\u0010%\u001a\u00020\u001eH\u0002J.\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020+0*2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00052\b\u0010.\u001a\u0004\u0018\u00010\u0005H\u0002J \u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020+2\u0006\u00102\u001a\u00020\u0010H\u0002J\u0012\u00103\u001a\u0004\u0018\u00010\u00052\u0006\u00104\u001a\u00020\u0004H\u0002J\u0018\u00105\u001a\u00020+2\u0006\u00104\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0010H\u0002J\u001c\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005082\u0006\u00109\u001a\u00020\u0005H\u0002J \u0010:\u001a\u00020\"2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00102\u0006\u0010>\u001a\u00020?H\u0002J(\u0010@\u001a\u00020\"2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u00052\u0006\u0010A\u001a\u00020+H\u0002J\u001a\u0010B\u001a\u00020\u00182\b\u0010C\u001a\u0004\u0018\u00010\u00052\u0006\u0010D\u001a\u00020\u0010H\u0002J\b\u0010E\u001a\u00020\u0005H\u0002J\u0010\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u0005H\u0002R,\u0010\u0002\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/zcplay/shell/runtime/LanModuleTransferServer;", "Ljava/io/Closeable;", "onInstallUpload", "Lkotlin/Function3;", "Ljava/io/InputStream;", "", "", "Lcom/zcplay/shell/api/ModuleInstallResult;", "onListStatuses", "Lkotlin/Function0;", "Lcom/zcplay/shell/api/ModuleSlotStatus;", "onRollbackModule", "Lkotlin/Function1;", "", "bindHost", "preferredPort", "", "ttlMillis", "", "<init>", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;IJ)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "serverSocket", "Ljava/net/ServerSocket;", "acceptThread", "Ljava/lang/Thread;", "workers", "Ljava/util/concurrent/ExecutorService;", "session", "Lcom/zcplay/shell/runtime/LanModuleTransferServer$SessionInfo;", TtmlNode.START, "currentSession", "close", "", "acceptLoop", "server", "info", "handleClient", "socket", "Ljava/net/Socket;", "extractUploadedPayload", "Lkotlin/Pair;", "", "rawBody", "contentType", "queryFileName", "indexOfBytes", "haystack", "needle", "fromIndex", "readLineCrLf", "input", "readExactBytes", "length", "parseQuery", "", "raw", "writeJson", "output", "Ljava/io/OutputStream;", "statusCode", "json", "Lorg/json/JSONObject;", "writeResponse", TtmlNode.TAG_BODY, "openServerSocket", "host", "port", "buildLoginHtml", "buildTransferUiHtml", "tokenPrefix", "SessionInfo", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LanModuleTransferServer implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long MAX_UPLOAD_BYTES = 67108864;
    private Thread acceptThread;
    private final String bindHost;
    private final Function3<InputStream, String, String, List<ModuleInstallResult>> onInstallUpload;
    private final Function0<List<ModuleSlotStatus>> onListStatuses;
    private final Function1<String, Boolean> onRollbackModule;
    private final int preferredPort;
    private final AtomicBoolean running;
    private ServerSocket serverSocket;
    private SessionInfo session;
    private final long ttlMillis;
    private ExecutorService workers;

    /* JADX WARN: Multi-variable type inference failed */
    public LanModuleTransferServer(Function3<? super InputStream, ? super String, ? super String, ? extends List<? extends ModuleInstallResult>> onInstallUpload, Function0<? extends List<ModuleSlotStatus>> onListStatuses, Function1<? super String, Boolean> onRollbackModule, String str, int i, long j) {
        Intrinsics.checkNotNullParameter(onInstallUpload, "onInstallUpload");
        Intrinsics.checkNotNullParameter(onListStatuses, "onListStatuses");
        Intrinsics.checkNotNullParameter(onRollbackModule, "onRollbackModule");
        this.onInstallUpload = onInstallUpload;
        this.onListStatuses = onListStatuses;
        this.onRollbackModule = onRollbackModule;
        this.bindHost = str;
        this.preferredPort = i;
        this.ttlMillis = j;
        this.running = new AtomicBoolean(false);
    }

    public /* synthetic */ LanModuleTransferServer(Function3 function3, Function0 function0, Function1 function1, String str, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(function3, function0, function1, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? 900000L : j);
    }

    /* JADX INFO: compiled from: LanModuleTransferServer.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/zcplay/shell/runtime/LanModuleTransferServer$SessionInfo;", "", "port", "", "pairingCode", "", "sessionToken", "baseUrls", "", "qrDirectUrl", "expiresAtMs", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;J)V", "getPort", "()I", "getPairingCode", "()Ljava/lang/String;", "getSessionToken", "getBaseUrls", "()Ljava/util/List;", "getQrDirectUrl", "getExpiresAtMs", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SessionInfo {
        private final List<String> baseUrls;
        private final long expiresAtMs;
        private final String pairingCode;
        private final int port;
        private final String qrDirectUrl;
        private final String sessionToken;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SessionInfo copy$default(SessionInfo sessionInfo, int i, String str, String str2, List list, String str3, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = sessionInfo.port;
            }
            if ((i2 & 2) != 0) {
                str = sessionInfo.pairingCode;
            }
            if ((i2 & 4) != 0) {
                str2 = sessionInfo.sessionToken;
            }
            if ((i2 & 8) != 0) {
                list = sessionInfo.baseUrls;
            }
            if ((i2 & 16) != 0) {
                str3 = sessionInfo.qrDirectUrl;
            }
            if ((i2 & 32) != 0) {
                j = sessionInfo.expiresAtMs;
            }
            long j2 = j;
            String str4 = str3;
            String str5 = str2;
            return sessionInfo.copy(i, str, str5, list, str4, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPort() {
            return this.port;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPairingCode() {
            return this.pairingCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSessionToken() {
            return this.sessionToken;
        }

        public final List<String> component4() {
            return this.baseUrls;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getQrDirectUrl() {
            return this.qrDirectUrl;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getExpiresAtMs() {
            return this.expiresAtMs;
        }

        public final SessionInfo copy(int port, String pairingCode, String sessionToken, List<String> baseUrls, String qrDirectUrl, long expiresAtMs) {
            Intrinsics.checkNotNullParameter(pairingCode, "pairingCode");
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(baseUrls, "baseUrls");
            Intrinsics.checkNotNullParameter(qrDirectUrl, "qrDirectUrl");
            return new SessionInfo(port, pairingCode, sessionToken, baseUrls, qrDirectUrl, expiresAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionInfo)) {
                return false;
            }
            SessionInfo sessionInfo = (SessionInfo) other;
            return this.port == sessionInfo.port && Intrinsics.areEqual(this.pairingCode, sessionInfo.pairingCode) && Intrinsics.areEqual(this.sessionToken, sessionInfo.sessionToken) && Intrinsics.areEqual(this.baseUrls, sessionInfo.baseUrls) && Intrinsics.areEqual(this.qrDirectUrl, sessionInfo.qrDirectUrl) && this.expiresAtMs == sessionInfo.expiresAtMs;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.port) * 31) + this.pairingCode.hashCode()) * 31) + this.sessionToken.hashCode()) * 31) + this.baseUrls.hashCode()) * 31) + this.qrDirectUrl.hashCode()) * 31) + Long.hashCode(this.expiresAtMs);
        }

        public String toString() {
            return "SessionInfo(port=" + this.port + ", pairingCode=" + this.pairingCode + ", sessionToken=" + this.sessionToken + ", baseUrls=" + this.baseUrls + ", qrDirectUrl=" + this.qrDirectUrl + ", expiresAtMs=" + this.expiresAtMs + ")";
        }

        public SessionInfo(int i, String pairingCode, String sessionToken, List<String> baseUrls, String qrDirectUrl, long j) {
            Intrinsics.checkNotNullParameter(pairingCode, "pairingCode");
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(baseUrls, "baseUrls");
            Intrinsics.checkNotNullParameter(qrDirectUrl, "qrDirectUrl");
            this.port = i;
            this.pairingCode = pairingCode;
            this.sessionToken = sessionToken;
            this.baseUrls = baseUrls;
            this.qrDirectUrl = qrDirectUrl;
            this.expiresAtMs = j;
        }

        public final int getPort() {
            return this.port;
        }

        public final String getPairingCode() {
            return this.pairingCode;
        }

        public final String getSessionToken() {
            return this.sessionToken;
        }

        public final List<String> getBaseUrls() {
            return this.baseUrls;
        }

        public final String getQrDirectUrl() {
            return this.qrDirectUrl;
        }

        public final long getExpiresAtMs() {
            return this.expiresAtMs;
        }
    }

    public final SessionInfo start() throws UnknownHostException {
        SessionInfo sessionInfo = this.session;
        if (sessionInfo != null && this.running.get()) {
            return sessionInfo;
        }
        SecureRandom secureRandom = new SecureRandom();
        String str = String.format("%06d", Arrays.copyOf(new Object[]{Integer.valueOf(secureRandom.nextInt(1000000))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        byte[] bArr = new byte[12];
        secureRandom.nextBytes(bArr);
        String strJoinToString$default = ArraysKt.joinToString$default(bArr, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.zcplay.shell.runtime.LanModuleTransferServer$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LanModuleTransferServer.start$lambda$2(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        final ServerSocket serverSocketOpenServerSocket = openServerSocket(this.bindHost, this.preferredPort);
        int localPort = serverSocketOpenServerSocket.getLocalPort();
        String str2 = this.bindHost;
        List<String> listDiscoverLanIpv4Addresses = (str2 == null || StringsKt.isBlank(str2)) ? INSTANCE.discoverLanIpv4Addresses() : CollectionsKt.listOf(this.bindHost);
        if (listDiscoverLanIpv4Addresses.isEmpty()) {
            listDiscoverLanIpv4Addresses = CollectionsKt.listOf("127.0.0.1");
        }
        List<String> list = listDiscoverLanIpv4Addresses;
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add("http://" + ((String) it.next()) + ":" + localPort + "/");
        }
        final SessionInfo sessionInfo2 = new SessionInfo(localPort, str, strJoinToString$default, arrayList, "http://" + CollectionsKt.first((List) list) + ":" + localPort + "/u/" + strJoinToString$default + "/", System.currentTimeMillis() + this.ttlMillis);
        this.serverSocket = serverSocketOpenServerSocket;
        this.session = sessionInfo2;
        this.running.set(true);
        this.workers = Executors.newFixedThreadPool(4);
        Thread thread = new Thread(new Runnable() { // from class: com.zcplay.shell.runtime.LanModuleTransferServer$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.acceptLoop(serverSocketOpenServerSocket, sessionInfo2);
            }
        }, "ZCarPlay-LanTransfer");
        thread.setDaemon(true);
        thread.start();
        this.acceptThread = thread;
        return sessionInfo2;
    }

    static final CharSequence start$lambda$2(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final SessionInfo currentSession() {
        if (this.running.get()) {
            return this.session;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Unit unit;
        this.running.set(false);
        try {
            Result.Companion companion = Result.INSTANCE;
            LanModuleTransferServer lanModuleTransferServer = this;
            ServerSocket serverSocket = this.serverSocket;
            if (serverSocket != null) {
                serverSocket.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m511constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        this.serverSocket = null;
        ExecutorService executorService = this.workers;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        this.workers = null;
        this.session = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acceptLoop(ServerSocket server, final SessionInfo info) {
        Object objM511constructorimpl;
        while (this.running.get()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                LanModuleTransferServer lanModuleTransferServer = this;
                objM511constructorimpl = Result.m511constructorimpl(server.accept());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl)) {
                objM511constructorimpl = null;
            }
            final Socket socket = (Socket) objM511constructorimpl;
            if (socket == null) {
                return;
            }
            if (System.currentTimeMillis() > info.getExpiresAtMs()) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    LanModuleTransferServer lanModuleTransferServer2 = this;
                    socket.close();
                    Result.m511constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th2));
                }
                close();
                return;
            }
            ExecutorService executorService = this.workers;
            if (executorService != null) {
                executorService.execute(new Runnable() { // from class: com.zcplay.shell.runtime.LanModuleTransferServer$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        this.f$0.handleClient(socket, info);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleClient(Socket socket, SessionInfo info) throws IOException {
        Throwable th;
        String strSubstring;
        Map<String, String> mapEmptyMap;
        Object objM511constructorimpl;
        Object objM511constructorimpl2;
        Long longOrNull;
        String str = HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST;
        Socket socket2 = socket;
        try {
            Socket socket3 = socket2;
            socket3.setSoTimeout(30000);
            BufferedInputStream bufferedInputStream = new BufferedInputStream(socket3.getInputStream());
            OutputStream outputStream = socket3.getOutputStream();
            String strFpScanLineCrLf = fpScanLineCrLf(bufferedInputStream);
            if (strFpScanLineCrLf == null) {
                CloseableKt.closeFinally(socket2, null);
                return;
            }
            String str2 = strFpScanLineCrLf;
            boolean z = true;
            List listSplit$default = StringsKt.split$default((CharSequence) str2, new char[]{' '}, false, 0, 6, (Object) null);
            String str3 = "text/plain; charset=utf-8";
            try {
                if (listSplit$default.size() < 2) {
                    Intrinsics.checkNotNull(outputStream);
                    byte[] bytes = "Bad Request".getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    fpEmitResp(outputStream, 400, "text/plain; charset=utf-8", bytes);
                    CloseableKt.closeFinally(socket2, null);
                    return;
                }
                String upperCase = ((String) listSplit$default.get(0)).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                String str4 = (String) listSplit$default.get(1);
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str4, '?', 0, false, 6, (Object) null);
                if (iIndexOf$default >= 0) {
                    strSubstring = str4.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = str4;
                }
                if (iIndexOf$default >= 0) {
                    String strSubstring2 = str4.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    mapEmptyMap = fpDecodeProbe(strSubstring2);
                } else {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    String strFpScanLineCrLf2 = fpScanLineCrLf(bufferedInputStream);
                    if (strFpScanLineCrLf2 != null && strFpScanLineCrLf2.length() != 0) {
                        BufferedInputStream bufferedInputStream2 = bufferedInputStream;
                        z = z;
                        String str5 = str3;
                        mapEmptyMap = mapEmptyMap;
                        socket2 = socket2;
                        linkedHashMap = linkedHashMap;
                        try {
                            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) strFpScanLineCrLf2, ':', 0, false, 6, (Object) null);
                            if (iIndexOf$default2 > 0) {
                                String str6 = str;
                                String strSubstring3 = strFpScanLineCrLf2.substring(0, iIndexOf$default2);
                                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                                String lowerCase = StringsKt.trim((CharSequence) strSubstring3).toString().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                String strSubstring4 = strFpScanLineCrLf2.substring(iIndexOf$default2 + 1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                                linkedHashMap.put(lowerCase, StringsKt.trim((CharSequence) strSubstring4).toString());
                                str = str6;
                            }
                            str3 = str5;
                            bufferedInputStream = bufferedInputStream2;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    th = th2;
                }
                String str7 = (String) linkedHashMap.get("content-length");
                long jLongValue = (str7 == null || (longOrNull = StringsKt.toLongOrNull(str7)) == null) ? 0L : longOrNull.longValue();
                BufferedInputStream bufferedInputStream3 = bufferedInputStream;
                if (jLongValue < 0 || jLongValue > MAX_UPLOAD_BYTES) {
                    Socket socket4 = socket2;
                    Intrinsics.checkNotNull(outputStream);
                    JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("error", "payload-too-large");
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    fpEmitJson(outputStream, 413, jSONObjectPut);
                    CloseableKt.closeFinally(socket4, null);
                    return;
                }
                String str8 = str3;
                Socket socket5 = socket2;
                try {
                    Map<String, String> map = mapEmptyMap;
                    String str9 = "/u/" + info.getSessionToken();
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    if (Intrinsics.areEqual(upperCase, "GET")) {
                        try {
                            if (Intrinsics.areEqual(strSubstring, "/") || Intrinsics.areEqual(strSubstring, "/index.html")) {
                                Intrinsics.checkNotNull(outputStream);
                                byte[] bytes2 = fpComposeLoginHtml().getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                                fpEmitResp(outputStream, 200, "text/html; charset=utf-8", bytes2);
                            }
                            socket2 = socket5;
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(socket2, null);
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            socket2 = socket5;
                        }
                    }
                    Object obj = "";
                    if (Intrinsics.areEqual(upperCase, str) && Intrinsics.areEqual(strSubstring, "/api/auth")) {
                        byte[] bArrFpScanExactBytes = fpScanExactBytes(bufferedInputStream3, (int) jLongValue);
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            LanModuleTransferServer lanModuleTransferServer = this;
                            String strOptString = new JSONObject(new String(bArrFpScanExactBytes, Charsets.UTF_8)).optString("code");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            objM511constructorimpl2 = Result.m511constructorimpl(StringsKt.trim((CharSequence) strOptString).toString());
                        } catch (Throwable th4) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th4));
                        }
                        if (!Result.m517isFailureimpl(objM511constructorimpl2)) {
                            obj = objM511constructorimpl2;
                        }
                        if (Intrinsics.areEqual((String) obj, info.getPairingCode())) {
                            Intrinsics.checkNotNull(outputStream);
                            JSONObject jSONObjectPut2 = new JSONObject().put("ok", true).put("redirect", str9 + "/");
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                            fpEmitJson(outputStream, 200, jSONObjectPut2);
                        } else {
                            Intrinsics.checkNotNull(outputStream);
                            JSONObject jSONObjectPut3 = new JSONObject().put("ok", false).put("error", "invalid-pairing-code");
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                            fpEmitJson(outputStream, 403, jSONObjectPut3);
                        }
                    } else if (Intrinsics.areEqual(upperCase, "GET") && (Intrinsics.areEqual(strSubstring, str9) || Intrinsics.areEqual(strSubstring, str9 + "/"))) {
                        Intrinsics.checkNotNull(outputStream);
                        byte[] bytes3 = fpComposeTransferUiHtml(str9).getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                        fpEmitResp(outputStream, 200, "text/html; charset=utf-8", bytes3);
                    } else {
                        if (Intrinsics.areEqual(upperCase, "GET") && Intrinsics.areEqual(strSubstring, str9 + "/status")) {
                            JSONArray jSONArray = new JSONArray();
                            for (ModuleSlotStatus moduleSlotStatus : this.onListStatuses.invoke()) {
                                JSONObject jSONObjectPut4 = new JSONObject().put("moduleId", moduleSlotStatus.getModuleId()).put("category", moduleSlotStatus.getCategory().name());
                                String activeVersion = moduleSlotStatus.getActiveVersion();
                                if (activeVersion == null) {
                                    activeVersion = "";
                                }
                                JSONObject jSONObjectPut5 = jSONObjectPut4.put("activeVersion", activeVersion).put("activeVersionCode", moduleSlotStatus.getActiveVersionCode());
                                String previousVersion = moduleSlotStatus.getPreviousVersion();
                                if (previousVersion == null) {
                                    previousVersion = "";
                                }
                                JSONObject jSONObjectPut6 = jSONObjectPut5.put("previousVersion", previousVersion).put("confirmed", moduleSlotStatus.getConfirmed()).put("reloadMode", moduleSlotStatus.getReloadMode().name()).put("source", moduleSlotStatus.getSource());
                                String previousSlotKey = moduleSlotStatus.getPreviousSlotKey();
                                jSONArray.put(jSONObjectPut6.put("canRollback", !(previousSlotKey == null || StringsKt.isBlank(previousSlotKey))));
                            }
                            Intrinsics.checkNotNull(outputStream);
                            JSONObject jSONObjectPut7 = new JSONObject().put("ok", true).put("modules", jSONArray);
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut7, "put(...)");
                            fpEmitJson(outputStream, 200, jSONObjectPut7);
                        } else if (Intrinsics.areEqual(upperCase, str) && Intrinsics.areEqual(strSubstring, str9 + "/upload")) {
                            try {
                                byte[] bArrFpScanExactBytes2 = fpScanExactBytes(bufferedInputStream3, (int) jLongValue);
                                String str10 = (String) linkedHashMap2.get("content-type");
                                if (str10 == null) {
                                    str10 = "";
                                }
                                String str11 = map.get("filename");
                                if (str11 == null) {
                                    str11 = (String) linkedHashMap2.get("x-file-name");
                                }
                                Pair<String, byte[]> pairFpPeelUploadedPayload = fpPeelUploadedPayload(bArrFpScanExactBytes2, str10, str11);
                                String strComponent1 = pairFpPeelUploadedPayload.component1();
                                byte[] bArrComponent2 = pairFpPeelUploadedPayload.component2();
                                if (bArrComponent2.length == 0) {
                                    Intrinsics.checkNotNull(outputStream);
                                    JSONObject jSONObjectPut8 = new JSONObject().put("ok", false).put("error", "empty-upload");
                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut8, "put(...)");
                                    fpEmitJson(outputStream, 400, jSONObjectPut8);
                                    CloseableKt.closeFinally(socket5, null);
                                    return;
                                }
                                List<ModuleInstallResult> listInvoke = this.onInstallUpload.invoke(new ByteArrayInputStream(bArrComponent2), strComponent1, "lan-hotspot:" + strComponent1);
                                JSONArray jSONArray2 = new JSONArray();
                                boolean z2 = !listInvoke.isEmpty();
                                boolean z3 = false;
                                for (ModuleInstallResult moduleInstallResult : listInvoke) {
                                    if (moduleInstallResult instanceof ModuleInstallResult.Installed) {
                                        if (Intrinsics.areEqual(((ModuleInstallResult.Installed) moduleInstallResult).getReloadMode().name(), "RESTART_PROCESS")) {
                                            z3 = true;
                                        }
                                        jSONArray2.put(new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "installed").put("moduleId", ((ModuleInstallResult.Installed) moduleInstallResult).getDescriptor().getId()).put("version", ((ModuleInstallResult.Installed) moduleInstallResult).getDescriptor().getVersion()).put("reloadMode", ((ModuleInstallResult.Installed) moduleInstallResult).getReloadMode().name()).put("appliedImmediately", ((ModuleInstallResult.Installed) moduleInstallResult).getAppliedImmediately()));
                                    } else {
                                        if (moduleInstallResult instanceof ModuleInstallResult.Rejected) {
                                            JSONObject jSONObjectPut9 = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "rejected");
                                            String moduleId = ((ModuleInstallResult.Rejected) moduleInstallResult).getModuleId();
                                            if (moduleId == null) {
                                                moduleId = "";
                                            }
                                            jSONArray2.put(jSONObjectPut9.put("moduleId", moduleId).put("reason", ((ModuleInstallResult.Rejected) moduleInstallResult).getReason()));
                                        } else {
                                            if (!(moduleInstallResult instanceof ModuleInstallResult.Failed)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            JSONObject jSONObjectPut10 = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "failed");
                                            String moduleId2 = ((ModuleInstallResult.Failed) moduleInstallResult).getModuleId();
                                            if (moduleId2 == null) {
                                                moduleId2 = "";
                                            }
                                            JSONObject jSONObjectPut11 = jSONObjectPut10.put("moduleId", moduleId2).put("reason", ((ModuleInstallResult.Failed) moduleInstallResult).getReason());
                                            String detail = ((ModuleInstallResult.Failed) moduleInstallResult).getDetail();
                                            if (detail == null) {
                                                detail = "";
                                            }
                                            jSONArray2.put(jSONObjectPut11.put("detail", detail));
                                        }
                                        z2 = false;
                                    }
                                }
                                Intrinsics.checkNotNull(outputStream);
                                int i = z2 ? 200 : 422;
                                JSONObject jSONObjectPut12 = new JSONObject().put("ok", z2).put("fileName", strComponent1).put("restartNeeded", z3).put("results", jSONArray2);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut12, "put(...)");
                                fpEmitJson(outputStream, i, jSONObjectPut12);
                                socket2 = socket5;
                            } catch (Throwable th5) {
                                th = th5;
                                socket2 = socket5;
                                th = th;
                                socket2 = socket2;
                                throw th;
                            }
                        } else {
                            socket2 = socket5;
                            if (Intrinsics.areEqual(upperCase, str) && Intrinsics.areEqual(strSubstring, str9 + "/rollback")) {
                                byte[] bArrFpScanExactBytes3 = fpScanExactBytes(bufferedInputStream3, (int) jLongValue);
                                String str12 = map.get("moduleId");
                                if (str12 == null) {
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        LanModuleTransferServer lanModuleTransferServer2 = this;
                                        objM511constructorimpl = Result.m511constructorimpl(new JSONObject(new String(bArrFpScanExactBytes3, Charsets.UTF_8)).optString("moduleId"));
                                    } catch (Throwable th6) {
                                        Result.Companion companion4 = Result.INSTANCE;
                                        objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th6));
                                    }
                                    if (!Result.m517isFailureimpl(objM511constructorimpl)) {
                                        obj = objM511constructorimpl;
                                    }
                                    str12 = (String) obj;
                                }
                                Intrinsics.checkNotNull(str12);
                                boolean z4 = !StringsKt.isBlank(str12) && this.onRollbackModule.invoke(StringsKt.trim((CharSequence) str12).toString()).booleanValue();
                                Intrinsics.checkNotNull(outputStream);
                                int i2 = z4 ? 200 : 400;
                                JSONObject jSONObjectPut13 = new JSONObject().put("ok", z4).put("moduleId", str12);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut13, "put(...)");
                                fpEmitJson(outputStream, i2, jSONObjectPut13);
                            } else {
                                Intrinsics.checkNotNull(outputStream);
                                byte[] bytes4 = "Not Found".getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                                fpEmitResp(outputStream, 404, str8, bytes4);
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(socket2, null);
                        return;
                    }
                    socket2 = socket5;
                    Unit unit3 = Unit.INSTANCE;
                    CloseableKt.closeFinally(socket2, null);
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    socket2 = socket5;
                    th = th;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable th9) {
            th = th9;
            socket2 = socket2;
        }
        th = th;
        try {
            throw th;
        } catch (Throwable th10) {
            CloseableKt.closeFinally(socket2, th);
            throw th10;
        }
    }

    private final Pair<String, byte[]> fpPeelUploadedPayload(byte[] bArr, String str, String str2) {
        List<String> groupValues;
        String str3;
        String strSubstringAfterLast$default;
        String strSubstringAfterLast$default2;
        String string = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
        String str4 = string;
        if (str4 == null || str4.length() == 0) {
            string = null;
        }
        if (string == null) {
            string = "upload.zkmod";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (!StringsKt.startsWith$default(lowerCase, "multipart/form-data", false, 2, (Object) null)) {
            return TuplesKt.to(string, bArr);
        }
        MatchResult matchResultFind$default = Regex.find$default(new Regex("boundary=([^;\\s]+)", RegexOption.IGNORE_CASE), str, 0, 2, null);
        if (matchResultFind$default == null) {
            return TuplesKt.to(string, bArr);
        }
        byte[] bytes = ("--" + StringsKt.trim(matchResultFind$default.getGroupValues().get(1), Typography.quote)).getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bytes2 = "\r\n\r\n".getBytes(Charsets.ISO_8859_1);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        int iFpSlotOfBytes = fpSlotOfBytes(bArr, bytes, 0);
        if (iFpSlotOfBytes < 0) {
            return TuplesKt.to(string, bArr);
        }
        int length = iFpSlotOfBytes + bytes.length + 2;
        int iFpSlotOfBytes2 = fpSlotOfBytes(bArr, bytes2, length);
        if (iFpSlotOfBytes2 < 0) {
            return TuplesKt.to(string, bArr);
        }
        MatchResult matchResultFind$default2 = Regex.find$default(new Regex("filename=\"([^\"]+)\""), new String(bArr, length, iFpSlotOfBytes2 - length, Charsets.UTF_8), 0, 2, null);
        if (matchResultFind$default2 != null && (groupValues = matchResultFind$default2.getGroupValues()) != null && (str3 = (String) CollectionsKt.getOrNull(groupValues, 1)) != null && (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(str3, '/', (String) null, 2, (Object) null)) != null && (strSubstringAfterLast$default2 = StringsKt.substringAfterLast$default(strSubstringAfterLast$default, '\\', (String) null, 2, (Object) null)) != null) {
            string = strSubstringAfterLast$default2;
        }
        int length2 = iFpSlotOfBytes2 + bytes2.length;
        int iFpSlotOfBytes3 = fpSlotOfBytes(bArr, bytes, length2);
        return TuplesKt.to(string, ArraysKt.copyOfRange(bArr, length2, RangesKt.coerceAtLeast(iFpSlotOfBytes3 >= 2 ? iFpSlotOfBytes3 - 2 : bArr.length, length2)));
    }

    private final int fpSlotOfBytes(byte[] bArr, byte[] bArr2, int i) {
        int length;
        if (bArr2.length != 0 && i >= 0 && i <= (length = bArr.length - bArr2.length)) {
            while (true) {
                int length2 = bArr2.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    if (bArr[i + i2] != bArr2[i2]) {
                        if (i != length) {
                            i++;
                        }
                    }
                }
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0035  */
    private final String fpScanLineCrLf(InputStream inputStream) throws IOException {
        int length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = -1;
        boolean z = false;
        while (true) {
            int i2 = inputStream.read();
            if (i2 == -1) {
                if (z) {
                    return byteArrayOutputStream.toString("UTF-8");
                }
                return null;
            }
            if (i2 == 10) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                if (i == 13) {
                    Intrinsics.checkNotNull(byteArray);
                    if (byteArray.length == 0) {
                        length = byteArray.length;
                    } else {
                        length = byteArray.length - 1;
                    }
                } else {
                    length = byteArray.length;
                }
                Intrinsics.checkNotNull(byteArray);
                return new String(byteArray, 0, length, Charsets.UTF_8);
            }
            byteArrayOutputStream.write(i2);
            if (byteArrayOutputStream.size() > 8192) {
                return null;
            }
            i = i2;
            z = true;
        }
    }

    private final byte[] fpScanExactBytes(InputStream inputStream, int i) throws IOException {
        int i2 = 0;
        if (i <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 <= 0) {
                break;
            }
            i2 += i3;
        }
        if (i2 == i) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    private final Map<String, String> fpDecodeProbe(String str) {
        String strSubstring;
        String strSubstring2;
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        for (String str2 : StringsKt.split$default((CharSequence) str, new char[]{Typography.amp}, false, 0, 6, (Object) null)) {
            String str3 = str2;
            if (!StringsKt.isBlank(str3)) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str3, '=', 0, false, 6, (Object) null);
                if (iIndexOf$default >= 0) {
                    strSubstring = str2.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = str2;
                }
                if (iIndexOf$default >= 0) {
                    strSubstring2 = str2.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                } else {
                    strSubstring2 = "";
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                    String strDecode2 = URLDecoder.decode(strSubstring2, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(...)");
                    Result.m511constructorimpl((String) mapCreateMapBuilder.put(strDecode, strDecode2));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m511constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        return MapsKt.build(mapCreateMapBuilder);
    }

    private final void fpEmitJson(OutputStream outputStream, int i, JSONObject jSONObject) throws IOException {
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        fpEmitResp(outputStream, i, "application/json; charset=utf-8", bytes);
    }

    private final void fpEmitResp(OutputStream outputStream, int i, String str, byte[] bArr) throws IOException {
        String str2;
        if (i == 200) {
            str2 = "OK";
        } else if (i == 400) {
            str2 = "Bad Request";
        } else if (i == 413) {
            str2 = "Payload Too Large";
        } else if (i == 422) {
            str2 = "Unprocessable Entity";
        } else if (i == 403) {
            str2 = "Forbidden";
        } else if (i == 404) {
            str2 = "Not Found";
        } else {
            str2 = "Error";
        }
        StringBuilder sb = new StringBuilder("HTTP/1.1 ");
        sb.append(i).append(' ').append(str2).append("\r\nContent-Type: ");
        sb.append(str).append("\r\nContent-Length: ");
        sb.append(bArr.length).append("\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n");
        byte[] bytes = sb.toString().getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        outputStream.write(bytes);
        outputStream.write(bArr);
        outputStream.flush();
    }

    private final ServerSocket openServerSocket(String host, int port) throws UnknownHostException {
        Object objM511constructorimpl;
        InetAddress byName = null;
        if (host != null) {
            if (StringsKt.isBlank(host)) {
                host = null;
            }
            if (host != null) {
                byName = InetAddress.getByName(host);
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            LanModuleTransferServer lanModuleTransferServer = this;
            objM511constructorimpl = Result.m511constructorimpl(byName != null ? new ServerSocket(port, 16, byName) : new ServerSocket(port, 16));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m514exceptionOrNullimpl(objM511constructorimpl) != null) {
            objM511constructorimpl = byName != null ? new ServerSocket(0, 16, byName) : new ServerSocket(0, 16);
        }
        return (ServerSocket) objM511constructorimpl;
    }

    private final String fpComposeLoginHtml() {
        return "<!doctype html><html lang=\"zh-CN\"><head><meta charset=\"utf-8\"/>\n<meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"/>\n<title>ZCarPlay 手机上传更新</title>\n<style>\n  body{margin:0;background:#0e1117;color:#f3f4f6;font-family:system-ui,-apple-system,sans-serif;padding:24px;}\n  .card{max-width:420px;margin:40px auto;background:#161b22;border:1px solid #2b3440;border-radius:16px;padding:24px;}\n  input{width:100%;box-sizing:border-box;font-size:24px;letter-spacing:6px;text-align:center;padding:12px;border-radius:10px;border:1px solid #3b4656;background:#0d1117;color:#fff;margin:14px 0;}\n  button{width:100%;padding:14px;font-size:16px;font-weight:600;border:0;border-radius:10px;background:#f59e0b;color:#111;cursor:pointer;}\n  .err{color:#f87171;margin-top:10px;min-height:20px;font-size:14px;}\n</style></head><body>\n<div class=\"card\">\n  <h2>ZCarPlay 手机上传更新</h2>\n  <p style=\"color:#9ca3af;font-size:14px;\">请输入车机屏幕上显示的 6 位验证码：</p>\n  <input id=\"code\" inputmode=\"numeric\" maxlength=\"6\" placeholder=\"000000\"/>\n  <button onclick=\"login()\">进入上传页面</button>\n  <div id=\"err\" class=\"err\"></div>\n</div>\n<script>\n  async function login(){\n    const code=document.getElementById('code').value.trim();\n    const r=await fetch('/api/auth',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({code})});\n    const j=await r.json();\n    if(j.ok){location.href=j.redirect;}else{document.getElementById('err').textContent='验证码不正确，请重新输入';}\n  }\n</script></body></html>";
    }

    private final String fpComposeTransferUiHtml(String str) {
        return StringsKt.trimIndent("\n        <!doctype html><html lang=\"zh-CN\"><head><meta charset=\"utf-8\"/>\n        <meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"/>\n        <title>ZCarPlay 更新中心</title>\n        <style>\n          body{margin:0;background:#0e1117;color:#f3f4f6;font-family:system-ui,-apple-system,sans-serif;padding:18px;}\n          .wrap{max-width:560px;margin:0 auto;}\n          .card{background:#161b22;border:1px solid #2b3440;border-radius:16px;padding:18px;margin-bottom:16px;}\n          h2,h3{margin:0 0 10px 0;}\n          .btn{display:inline-block;padding:12px 18px;border:0;border-radius:10px;font-weight:600;background:#f59e0b;color:#111;cursor:pointer;}\n          .btn-sub{background:#2d3748;color:#e5e7eb;padding:8px 12px;font-size:13px;}\n          .row{display:flex;justify-content:space-between;align-items:center;padding:10px 0;border-top:1px solid #252d38;}\n          .muted{color:#9ca3af;font-size:13px;}\n          #log{white-space:pre-wrap;font-size:13px;background:#0d1117;padding:12px;border-radius:10px;margin-top:12px;color:#93c5fd;}\n        </style></head><body><div class=\"wrap\">\n          <div class=\"card\">\n            <h2>ZCarPlay 手机扫码上传</h2>\n            <p class=\"muted\">选择手机中的 <code>.zkmod</code> 或 <code>.zkbundle</code> 更新包即可上传至车机安装。</p>\n            <input id=\"file\" type=\"file\" style=\"margin:10px 0;width:100%;\"/>\n            <button class=\"btn\" onclick=\"upload()\">上传并安装</button>\n            <div id=\"log\">等待选择文件...</div>\n          </div>\n          <div class=\"card\">\n            <h3>当前版本</h3>\n            <div id=\"mods\" class=\"muted\">加载中...</div>\n          </div>\n        </div>\n        <script>\n          const base='" + str + "';\n          async function refresh(){\n            const r=await fetch(base+'/status'); const j=await r.json();\n            const box=document.getElementById('mods');\n            if(!j.modules||!j.modules.length){box.textContent='当前已是默认版本';return;}\n            box.innerHTML=j.modules.map(m=>\n              '<div class=\"row\"><div><b>当前核心包版本</b> <span class=\"muted\">v'+m.activeVersion+'</span></div>'+\n              (m.canRollback?'<button class=\"btn btn-sub\" onclick=\"rb(\\''+m.moduleId+'\\')\">恢复上一版本</button>':'')+\n              '</div>').join('');\n          }\n          async function upload(){\n            const f=document.getElementById('file').files[0];\n            if(!f){alert('请先选择 .zkmod 或 .zkbundle 文件');return;}\n            const log=document.getElementById('log');\n            log.textContent='正在上传 '+f.name+' ('+Math.round(f.size/1024)+' KB)...';\n            const r=await fetch(base+'/upload?filename='+encodeURIComponent(f.name),{method:'POST',headers:{'Content-Type':'application/octet-stream'},body:f});\n            const j=await r.json();\n            log.textContent=j.ok?'上传并安装成功，请在车机重启应用':'安装失败，请检查文件是否完整有效';\n            refresh();\n          }\n          async function rb(id){\n            const r=await fetch(base+'/rollback?moduleId='+encodeURIComponent(id),{method:'POST'});\n            const j=await r.json();\n            document.getElementById('log').textContent=j.ok?'已恢复至上一版本，重启应用后生效':'恢复失败';\n            refresh();\n          }\n          refresh();\n        </script></body></html>\n    ");
    }

    /* JADX INFO: compiled from: LanModuleTransferServer.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/zcplay/shell/runtime/LanModuleTransferServer$Companion;", "", "<init>", "()V", "MAX_UPLOAD_BYTES", "", "discoverLanIpv4Addresses", "", "", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> discoverLanIpv4Addresses() {
            Object objM511constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                ArrayList arrayList = new ArrayList();
                Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                if (networkInterfaces == null) {
                    return CollectionsKt.emptyList();
                }
                while (networkInterfaces.hasMoreElements()) {
                    NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                    if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
                        String name = networkInterfaceNextElement.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        String lowerCase = name.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        int i = 2;
                        if (StringsKt.startsWith$default(lowerCase, "ap", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "swlan", false, 2, (Object) null)) {
                            i = 1;
                        } else if (!StringsKt.startsWith$default(lowerCase, "wlan", false, 2, (Object) null)) {
                            i = (StringsKt.startsWith$default(lowerCase, "rndis", false, 2, (Object) null) || StringsKt.startsWith$default(lowerCase, "eth", false, 2, (Object) null)) ? 3 : 4;
                        }
                        Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if ((inetAddressNextElement instanceof Inet4Address) && !((Inet4Address) inetAddressNextElement).isLoopbackAddress() && !((Inet4Address) inetAddressNextElement).isLinkLocalAddress()) {
                                Integer numValueOf = Integer.valueOf(i);
                                String hostAddress = ((Inet4Address) inetAddressNextElement).getHostAddress();
                                if (hostAddress != null) {
                                    arrayList.add(TuplesKt.to(numValueOf, hostAddress));
                                }
                            }
                        }
                    }
                }
                List listSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zcplay.shell.runtime.LanModuleTransferServer$Companion$discoverLanIpv4Addresses$lambda$2$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues((Integer) ((Pair) t).getFirst(), (Integer) ((Pair) t2).getFirst());
                    }
                });
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    arrayList2.add((String) ((Pair) it.next()).getSecond());
                }
                objM511constructorimpl = Result.m511constructorimpl(CollectionsKt.distinct(arrayList2));
                List listEmptyList = CollectionsKt.emptyList();
                if (Result.m517isFailureimpl(objM511constructorimpl)) {
                    objM511constructorimpl = listEmptyList;
                }
                return (List) objM511constructorimpl;
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
