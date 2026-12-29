package com.zcplay.ext.cinema;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DlnaMediaRenderer.kt */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\b\u0000\u0018\u0000 t2\u00020\u0001:\u0001tBI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\u0003H\u0002J\r\u0010.\u001a\u00020)H\u0000¢\u0006\u0002\b/J\u001e\u00100\u001a\u00020)2\u0016\b\u0002\u00101\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204\u0018\u000102J(\u00105\u001a\u00020\u000e2\u0016\b\u0002\u00101\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204\u0018\u0001022\b\b\u0002\u00106\u001a\u00020)J\b\u00107\u001a\u00020\u000eH\u0002J\u0018\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u0002032\u0006\u0010:\u001a\u000204H\u0002J(\u0010;\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u00052\u0006\u0010A\u001a\u00020)H\u0002J\u000e\u0010E\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0005J\u0010\u0010G\u001a\u00020\u000e2\u0006\u0010H\u001a\u00020\u0015H\u0002J\u0010\u0010I\u001a\u00020\u000e2\u0006\u0010J\u001a\u00020\u001dH\u0002JK\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Q2\u0006\u0010R\u001a\u00020S2\b\b\u0002\u0010T\u001a\u00020)H\u0000¢\u0006\u0002\bUJP\u0010V\u001a\u00020L2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Q2\u0006\u0010R\u001a\u00020S2\"\u0010W\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Xj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`Y2\u0006\u0010T\u001a\u00020)H\u0002J4\u0010Z\u001a\u00020L2\u0006\u0010[\u001a\u00020\\2\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Q2\u0006\u0010O\u001a\u00020\u00052\u0006\u0010]\u001a\u00020^H\u0002JF\u0010_\u001a\u00020L2\u0006\u0010`\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00052\"\u0010a\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Xj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`Y2\b\b\u0002\u0010T\u001a\u00020)H\u0002JF\u0010b\u001a\u00020L2\u0006\u0010`\u001a\u00020\u00052\u0006\u0010R\u001a\u00020\u00052\"\u0010a\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Xj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`Y2\b\b\u0002\u0010T\u001a\u00020)H\u0002J>\u0010c\u001a\u00020L2\u0006\u0010`\u001a\u00020\u00052\"\u0010a\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Xj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`Y2\b\b\u0002\u0010T\u001a\u00020)H\u0002J \u0010d\u001a\u00020\u00052\u0006\u0010e\u001a\u00020\u00052\u0006\u0010f\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u0005H\u0002J\u0018\u0010h\u001a\u00020\u00052\u0006\u0010i\u001a\u00020\u00032\u0006\u0010j\u001a\u00020\u0005H\u0002J\b\u0010k\u001a\u00020\u0005H\u0002J\b\u0010l\u001a\u00020\u0005H\u0002J\u001c\u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050Q2\u0006\u0010n\u001a\u00020\u0005H\u0002J\u0010\u0010o\u001a\u00020\u00052\u0006\u0010p\u001a\u00020\u0005H\u0002J\u0012\u0010q\u001a\u0004\u0018\u00010\u00052\u0006\u0010[\u001a\u00020\\H\u0002J\u0006\u0010r\u001a\u00020\u000eJ\u0006\u0010s\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\"\u0010#\u001a\u0004\u0018\u00010\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010\"R\u0011\u0010(\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u0010B\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bC\u0010%R\u000e\u0010D\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006u"}, d2 = {"Lcom/zcplay/ext/cinema/DlnaMediaRenderer;", "", "port", "", "udn", "", "deviceNameProvider", "Lkotlin/Function0;", "uploadCacheDir", "Ljava/io/File;", "listener", "Lcom/zcplay/ext/cinema/DlnaRendererListener;", "onLog", "Lkotlin/Function1;", "", "<init>", "(ILjava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/io/File;Lcom/zcplay/ext/cinema/DlnaRendererListener;Lkotlin/jvm/functions/Function1;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ssdpLock", "httpServer", "Ljava/net/ServerSocket;", "ssdpSockets", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/net/MulticastSocket;", "httpThread", "Ljava/lang/Thread;", "ssdpThreads", "clientSockets", "Ljava/net/Socket;", "lastSsdpSignature", "value", "actualPort", "getActualPort", "()I", "boundIp", "getBoundIp", "()Ljava/lang/String;", "activeSsdpCount", "getActiveSsdpCount", "httpReady", "", "getHttpReady", "()Z", "listen", "bindPort", "ensureHttp", "ensureHttp$ext_airplay_cinema", "start", "preferredInterface", "Lkotlin/Pair;", "Ljava/net/NetworkInterface;", "Ljava/net/Inet4Address;", "refreshNetwork", "force", "stopSsdpLoopsLocked", "ssdpLoop", "iface", "localAddr", "sendSsdpNotify", "sock", "Ljava/net/DatagramSocket;", "group", "Ljava/net/InetAddress;", "location", "alive", "importToken", "getImportToken$ext_airplay_cinema", "importing", "webAddress", "ip", "httpAcceptLoop", "ss", "handleHttpClient", "socket", "routeHttpRequest", "Lcom/zcplay/ext/cinema/RtspHttpResponse;", "method", "cleanPath", "query", "headers", "", "body", "", "keepAlive", "routeHttpRequest$ext_airplay_cinema", "importSource", "response", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "handleStreamingUpload", "input", "Ljava/io/InputStream;", "contentLength", "", "handleAvTransportSoap", "soapAction", "respHeaders", "handleRenderingControlSoap", "handleConnectionManagerSoap", "wrapSoapResponse", "serviceUrn", "action", "innerXml", "wrapSoapFault", "code", "description", "buildDeviceXml", "buildWebCastHtml", "parseFormBody", "raw", "escapeJson", "s", "readAsciiLine", "cleanupOldUploads", "stop", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DlnaMediaRenderer {
    private static final int MAX_SOAP_BYTES = 524288;
    private static final long MAX_UPLOAD_BYTES = 2147483648L;
    private static final String SSDP_ADDR = "239.255.255.250";
    private static final int SSDP_PORT = 1900;
    private volatile int actualPort;
    private volatile String boundIp;
    private final CopyOnWriteArrayList<Socket> clientSockets;
    private final Function0<String> deviceNameProvider;
    private volatile ServerSocket httpServer;
    private Thread httpThread;
    private final String importToken;
    private final AtomicBoolean importing;
    private String lastSsdpSignature;
    private final DlnaRendererListener listener;
    private final Function1<String, Unit> onLog;
    private final int port;
    private final AtomicBoolean running;
    private final Object ssdpLock;
    private final CopyOnWriteArrayList<MulticastSocket> ssdpSockets;
    private final CopyOnWriteArrayList<Thread> ssdpThreads;
    private final String udn;
    private final File uploadCacheDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> SUPPORTED_SEARCH_TARGETS = SetsKt.setOf(new String[]{"ssdp:all", "upnp:rootdevice", "urn:schemas-upnp-org:device:MediaRenderer:1", "urn:schemas-upnp-org:service:AVTransport:1", "urn:schemas-upnp-org:service:RenderingControl:1", "urn:schemas-upnp-org:service:ConnectionManager:1"});

    /* JADX WARN: Multi-variable type inference failed */
    public DlnaMediaRenderer(int i, String str, Function0<String> function0, File file, DlnaRendererListener dlnaRendererListener, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(str, "udn");
        Intrinsics.checkNotNullParameter(function0, "deviceNameProvider");
        Intrinsics.checkNotNullParameter(file, "uploadCacheDir");
        Intrinsics.checkNotNullParameter(dlnaRendererListener, "listener");
        Intrinsics.checkNotNullParameter(function1, "onLog");
        this.port = i;
        this.udn = str;
        this.deviceNameProvider = function0;
        this.uploadCacheDir = file;
        this.listener = dlnaRendererListener;
        this.onLog = function1;
        this.running = new AtomicBoolean(false);
        this.ssdpLock = new Object();
        this.ssdpSockets = new CopyOnWriteArrayList<>();
        this.ssdpThreads = new CopyOnWriteArrayList<>();
        this.clientSockets = new CopyOnWriteArrayList<>();
        this.lastSsdpSignature = "";
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.importToken = string;
        this.importing = new AtomicBoolean();
    }

    /* JADX INFO: compiled from: DlnaMediaRenderer.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\b\f\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005J\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0007J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\"\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u0005J\u001e\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005J\u0018\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zcplay/ext/cinema/DlnaMediaRenderer$Companion;", "", "<init>", "()V", "SSDP_ADDR", "", "SSDP_PORT", "", "MAX_SOAP_BYTES", "MAX_UPLOAD_BYTES", "", "SUPPORTED_SEARCH_TARGETS", "", "formatHhMmSs", "ms", "parseHhMmSsToMs", "raw", "extractXmlTag", "xml", "localTagName", "escapeXml", "unescapeXml", "normalizeHttpPath", "rawPath", "readChunkedBody", "", "input", "Ljava/io/InputStream;", "maxBytes", "readAsciiLineStatic", "extractDlnaMediaUri", "soapBody", "uriTagName", "metaTagName", "buildSsdpResponse", "st", "udn", "locationUrl", "shouldRespondToSsdpSearch", "message", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String fpShapeHhMmSs(long j) {
            long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 0L) / 1000;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jCoerceAtLeast / 3600), Long.valueOf((jCoerceAtLeast % 3600) / 60), Long.valueOf(jCoerceAtLeast % 60)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final long fpDecodeHhMmSsToMs(String str) {
            long jCoerceAtLeast;
            Intrinsics.checkNotNullParameter(str, "raw");
            List listSplit$default = StringsKt.split$default(StringsKt.substringBefore$default(StringsKt.trim(str).toString(), '.', (String) null, 2, (Object) null), new char[]{':'}, false, 0, 6, (Object) null);
            int size = listSplit$default.size();
            if (size == 1) {
                Long longOrNull = StringsKt.toLongOrNull((String) listSplit$default.get(0));
                jCoerceAtLeast = RangesKt.coerceAtLeast(longOrNull != null ? longOrNull.longValue() : 0L, 0L);
            } else if (size == 2) {
                Long longOrNull2 = StringsKt.toLongOrNull((String) listSplit$default.get(0));
                long jLongValue = longOrNull2 != null ? longOrNull2.longValue() : 0L;
                Long longOrNull3 = StringsKt.toLongOrNull((String) listSplit$default.get(1));
                jCoerceAtLeast = RangesKt.coerceAtLeast((jLongValue * 60) + (longOrNull3 != null ? longOrNull3.longValue() : 0L), 0L);
            } else {
                if (size != 3) {
                    return 0L;
                }
                Long longOrNull4 = StringsKt.toLongOrNull((String) listSplit$default.get(0));
                long jLongValue2 = longOrNull4 != null ? longOrNull4.longValue() : 0L;
                Long longOrNull5 = StringsKt.toLongOrNull((String) listSplit$default.get(1));
                long jLongValue3 = longOrNull5 != null ? longOrNull5.longValue() : 0L;
                Long longOrNull6 = StringsKt.toLongOrNull((String) listSplit$default.get(2));
                jCoerceAtLeast = RangesKt.coerceAtLeast((jLongValue2 * 3600) + (jLongValue3 * 60) + (longOrNull6 != null ? longOrNull6.longValue() : 0L), 0L);
            }
            return jCoerceAtLeast * 1000;
        }

        public final String fpPeelXmlTag(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "xml");
            Intrinsics.checkNotNullParameter(str2, "localTagName");
            MatchResult matchResultFind$default = Regex.find$default(new Regex("<(?:[A-Za-z0-9_.-]+:)?" + Regex.Companion.escape(str2) + "(?:\\s[^>]*)?>(.*?)</(?:[A-Za-z0-9_.-]+:)?" + Regex.Companion.escape(str2) + ">", SetsKt.setOf(new RegexOption[]{RegexOption.DOT_MATCHES_ALL, RegexOption.IGNORE_CASE})), str, 0, 2, (Object) null);
            if (matchResultFind$default == null) {
                return null;
            }
            String string = StringsKt.trim((String) matchResultFind$default.getGroupValues().get(1)).toString();
            if (StringsKt.startsWith$default(string, "<![CDATA[", false, 2, (Object) null) && StringsKt.endsWith$default(string, "]]>", false, 2, (Object) null)) {
                String strSubstring = string.substring(9, string.length() - 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                string = StringsKt.trim(strSubstring).toString();
            }
            return fpOpUnescapeXml(string);
        }

        public final String fpOpEscapeXml(String str) {
            Intrinsics.checkNotNullParameter(str, "raw");
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null), "\"", "&quot;", false, 4, (Object) null), "'", "&apos;", false, 4, (Object) null);
        }

        public final String fpOpUnescapeXml(String str) {
            Intrinsics.checkNotNullParameter(str, "raw");
            return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "&lt;", "<", false, 4, (Object) null), "&gt;", ">", false, 4, (Object) null), "&quot;", "\"", false, 4, (Object) null), "&apos;", "'", false, 4, (Object) null), "&amp;", "&", false, 4, (Object) null);
        }

        public final String fpCanonHttpLoc(String str) {
            Intrinsics.checkNotNullParameter(str, "rawPath");
            String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.trim(str).toString(), '?', (String) null, 2, (Object) null);
            if (StringsKt.startsWith(strSubstringBefore$default, "http://", true) || StringsKt.startsWith(strSubstringBefore$default, "https://", true)) {
                String str2 = strSubstringBefore$default;
                int iIndexOf$default = StringsKt.indexOf$default(str2, '/', StringsKt.indexOf$default(str2, "://", 0, false, 6, (Object) null) + 3, false, 4, (Object) null);
                if (iIndexOf$default >= 0) {
                    strSubstringBefore$default = strSubstringBefore$default.substring(iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstringBefore$default, "substring(...)");
                } else {
                    strSubstringBefore$default = "/";
                }
            }
            if (strSubstringBefore$default.length() > 1 && StringsKt.endsWith$default(strSubstringBefore$default, '/', false, 2, (Object) null)) {
                strSubstringBefore$default = StringsKt.trimEnd(strSubstringBefore$default, new char[]{'/'});
            }
            String str3 = strSubstringBefore$default;
            return str3.length() != 0 ? str3 : "/";
        }

        public final byte[] fpScanChunkedBody(InputStream inputStream, int i) throws IOException {
            int iIntValue;
            String strFpScanAsciiLineStatic;
            Intrinsics.checkNotNullParameter(inputStream, "input");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
            while (true) {
                String strFpScanAsciiLineStatic2 = fpScanAsciiLineStatic(inputStream);
                if (strFpScanAsciiLineStatic2 == null) {
                    return null;
                }
                String string = StringsKt.trim(StringsKt.substringBefore$default(strFpScanAsciiLineStatic2, ';', (String) null, 2, (Object) null)).toString();
                if (string.length() != 0) {
                    Integer intOrNull = StringsKt.toIntOrNull(string, 16);
                    if (intOrNull == null || (iIntValue = intOrNull.intValue()) < 0 || iIntValue > i - byteArrayOutputStream.size()) {
                        return null;
                    }
                    if (iIntValue == 0) {
                        do {
                            strFpScanAsciiLineStatic = fpScanAsciiLineStatic(inputStream);
                            if (strFpScanAsciiLineStatic == null) {
                                break;
                            }
                        } while (strFpScanAsciiLineStatic.length() != 0);
                        return byteArrayOutputStream.toByteArray();
                    }
                    byte[] bArr = new byte[iIntValue];
                    int i2 = 0;
                    while (i2 < iIntValue) {
                        int i3 = inputStream.read(bArr, i2, iIntValue - i2);
                        if (i3 < 0) {
                            return null;
                        }
                        i2 += i3;
                    }
                    byteArrayOutputStream.write(bArr);
                    fpScanAsciiLineStatic(inputStream);
                }
            }
        }

        private final String fpScanAsciiLineStatic(InputStream inputStream) throws IOException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
            do {
                int i = inputStream.read();
                if (i < 0) {
                    if (byteArrayOutputStream.size() == 0) {
                        return null;
                    }
                    return byteArrayOutputStream.toString("US-ASCII");
                }
                if (i == 10) {
                    return byteArrayOutputStream.toString("US-ASCII");
                }
                if (i != 13) {
                    byteArrayOutputStream.write(i);
                }
            } while (byteArrayOutputStream.size() <= 8192);
            return null;
        }

        public static /* synthetic */ String extractDlnaMediaUri$default(Companion companion, String str, String str2, String str3, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = "CurrentURI";
            }
            if ((i & 4) != 0) {
                str3 = "CurrentURIMetaData";
            }
            return companion.fpPeelDlnaMediaUrl(str, str2, str3);
        }

        public final String fpPeelDlnaMediaUrl(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "soapBody");
            Intrinsics.checkNotNullParameter(str2, "uriTagName");
            Intrinsics.checkNotNullParameter(str3, "metaTagName");
            String strFpPeelXmlTag = fpPeelXmlTag(str, str2);
            if (strFpPeelXmlTag == null) {
                strFpPeelXmlTag = "";
            }
            String string = StringsKt.trim(strFpPeelXmlTag).toString();
            if (StringsKt.contains(string, "&amp;", true)) {
                string = StringsKt.trim(fpOpUnescapeXml(string)).toString();
            }
            if (!StringsKt.isBlank(string)) {
                return string;
            }
            String strFpPeelXmlTag2 = fpPeelXmlTag(str, str3);
            if (strFpPeelXmlTag2 == null) {
                strFpPeelXmlTag2 = "";
            }
            if (!StringsKt.isBlank(strFpPeelXmlTag2)) {
                String strFpPeelXmlTag3 = fpPeelXmlTag(strFpPeelXmlTag2, "res");
                if (strFpPeelXmlTag3 == null && (strFpPeelXmlTag3 = fpPeelXmlTag(fpOpUnescapeXml(strFpPeelXmlTag2), "res")) == null) {
                    strFpPeelXmlTag3 = "";
                }
                String string2 = StringsKt.trim(strFpPeelXmlTag3).toString();
                if (StringsKt.contains(string2, "&amp;", true)) {
                    string2 = StringsKt.trim(fpOpUnescapeXml(string2)).toString();
                }
                if (StringsKt.startsWith(string2, "http://", true) || StringsKt.startsWith(string2, "https://", true)) {
                    return string2;
                }
            }
            return "";
        }

        public final String fpComposeSsdpResp(String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(str, "st");
            Intrinsics.checkNotNullParameter(str2, "udn");
            Intrinsics.checkNotNullParameter(str3, "locationUrl");
            if (!Intrinsics.areEqual(str, str2)) {
                str2 = str2 + "::" + str;
            }
            StringBuilder sb = new StringBuilder(320);
            sb.append("HTTP/1.1 200 OK\r\nCACHE-CONTROL: max-age=1800\r\nEXT:\r\nLOCATION: ");
            sb.append(str3);
            sb.append("\r\nSERVER: Android/14 UPnP/1.0 ZCarPlayCinema/1.0\r\nST: ");
            sb.append(str);
            sb.append("\r\nUSN: ");
            sb.append(str2);
            sb.append("\r\n\r\n");
            return sb.toString();
        }

        public final String fpOpShouldRespondToSsdpSearch(String str, String str2) {
            Object next;
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(str2, "udn");
            Object obj = null;
            if (!StringsKt.startsWith(str, "M-SEARCH", true)) {
                return null;
            }
            Iterator it = StringsKt.lineSequence(str).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.startsWith(StringsKt.trim((String) next).toString(), "ST:", true));
            String str3 = (String) next;
            if (str3 == null) {
                return null;
            }
            String string = StringsKt.trim(StringsKt.substringAfter$default(str3, ':', (String) null, 2, (Object) null)).toString();
            if (StringsKt.equals(string, str2, true)) {
                return str2;
            }
            for (Object obj2 : DlnaMediaRenderer.SUPPORTED_SEARCH_TARGETS) {
                if (StringsKt.equals((String) obj2, string, true)) {
                    obj = obj2;
                    break;
                }
            }
            return (String) obj;
        }
    }

    /* JADX INFO: renamed from: fpFetchActualEp, reason: from getter */
    public final int getActualPort() {
        return this.actualPort;
    }

    /* JADX INFO: renamed from: fpFetchBoundIp, reason: from getter */
    public final String getBoundIp() {
        return this.boundIp;
    }

    public final int fpFetchLiveSsdpTally() {
        return this.ssdpThreads.size();
    }

    public final boolean fpFetchHttpPrimed() {
        ServerSocket serverSocket;
        Thread thread;
        return this.running.get() && this.actualPort > 0 && (serverSocket = this.httpServer) != null && !serverSocket.isClosed() && (thread = this.httpThread) != null && thread.isAlive();
    }

    private final ServerSocket listen(int bindPort) {
        ServerSocket serverSocket = new ServerSocket();
        try {
            serverSocket.setReuseAddress(true);
            serverSocket.setSoTimeout(1000);
            serverSocket.bind(new InetSocketAddress(bindPort));
            return serverSocket;
        } catch (Throwable th) {
            try {
                Result.Companion companion = Result.Companion;
                serverSocket.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            throw th;
        }
    }

    public final synchronized boolean ensureHttp$ext_airplay_cinema() {
        Object obj;
        Unit unit;
        final ServerSocket serverSocketListen;
        Unit unit2;
        if (fpFetchHttpPrimed()) {
            return true;
        }
        try {
            Result.Companion companion = Result.Companion;
            DlnaMediaRenderer dlnaMediaRenderer = this;
            ServerSocket serverSocket = this.httpServer;
            if (serverSocket != null) {
                serverSocket.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.running.set(true);
        try {
            Result.Companion companion3 = Result.Companion;
            DlnaMediaRenderer dlnaMediaRenderer2 = this;
            try {
                serverSocketListen = listen(this.port);
            } catch (SocketException e) {
                int i = this.port;
                if (i == 0) {
                    throw e;
                }
                this.onLog.invoke("DLNA HTTP port " + i + " unavailable (" + e.getClass().getSimpleName() + "), requesting a free port");
                serverSocketListen = listen(0);
            }
            this.httpServer = serverSocketListen;
            this.actualPort = serverSocketListen.getLocalPort();
            Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.DlnaMediaRenderer$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.fpOpHttpAcceptLoop(serverSocketListen);
                }
            }, "ZkCinema-DLNA-HTTP-" + this.actualPort);
            thread.setDaemon(true);
            thread.start();
            this.httpThread = thread;
            obj = Result.constructor-impl(true);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            this.onLog.invoke("DLNA HTTP server failed on port " + this.port + ": " + th3.getMessage());
            obj = false;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            this.running.set(false);
            try {
                Result.Companion companion5 = Result.Companion;
                DlnaMediaRenderer dlnaMediaRenderer3 = this;
                ServerSocket serverSocket2 = this.httpServer;
                if (serverSocket2 != null) {
                    serverSocket2.close();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th4) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
            this.httpServer = null;
            this.actualPort = 0;
        }
        return zBooleanValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean start$default(DlnaMediaRenderer dlnaMediaRenderer, Pair pair, int i, Object obj) {
        if ((i & 1) != 0) {
            pair = null;
        }
        return dlnaMediaRenderer.start(pair);
    }

    public final synchronized boolean start(Pair<NetworkInterface, Inet4Address> preferredInterface) {
        if (!ensureHttp$ext_airplay_cinema()) {
            return false;
        }
        fpSyncNet(preferredInterface, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void refreshNetwork$default(DlnaMediaRenderer dlnaMediaRenderer, Pair pair, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            pair = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        dlnaMediaRenderer.fpSyncNet(pair, z);
    }

    public final void fpSyncNet(Pair<NetworkInterface, Inet4Address> pair, boolean z) {
        Inet4Address inet4Address;
        if (!this.running.get() || this.actualPort <= 0) {
            return;
        }
        synchronized (this.ssdpLock) {
            List<LanEndpoint> listFpSelectEveryLanEndpoints = CinemaMdnsAdvertiser.INSTANCE.fpSelectEveryLanEndpoints();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listFpSelectEveryLanEndpoints) {
                if (((LanEndpoint) obj).getAddress() instanceof Inet4Address) {
                    arrayList.add(obj);
                }
            }
            ArrayList<LanEndpoint> arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            for (LanEndpoint lanEndpoint : arrayList2) {
                NetworkInterface networkInterfaceFpFetchIface = lanEndpoint.fpFetchIface();
                InetAddress address = lanEndpoint.getAddress();
                Intrinsics.checkNotNull(address, "null cannot be cast to non-null type java.net.Inet4Address");
                arrayList3.add(TuplesKt.to(networkInterfaceFpFetchIface, (Inet4Address) address));
            }
            List<Pair> listListOfNotNull = arrayList3;
            if (listListOfNotNull.isEmpty()) {
                listListOfNotNull = CollectionsKt.listOfNotNull(pair);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Pair pair2 : listListOfNotNull) {
                linkedHashMap.putIfAbsent(((NetworkInterface) pair2.getFirst()).getName() + ":" + ((Inet4Address) pair2.getSecond()).getHostAddress(), pair2);
            }
            Set setKeySet = linkedHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.sorted(setKeySet), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            if (pair == null || (inet4Address = (Inet4Address) pair.getSecond()) == null) {
                Collection collectionValues = linkedHashMap.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Pair pair3 = (Pair) CollectionsKt.firstOrNull(collectionValues);
                inet4Address = pair3 != null ? (Inet4Address) pair3.getSecond() : null;
            }
            String hostAddress = inet4Address != null ? inet4Address.getHostAddress() : null;
            if (!z && strJoinToString$default.length() > 0 && Intrinsics.areEqual(strJoinToString$default, this.lastSsdpSignature) && !this.ssdpThreads.isEmpty()) {
                this.boundIp = hostAddress;
                return;
            }
            fpHaltSsdpLoopsLocked();
            this.boundIp = hostAddress;
            this.lastSsdpSignature = strJoinToString$default;
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Pair pair4 = (Pair) ((Map.Entry) it.next()).getValue();
                final NetworkInterface networkInterface = (NetworkInterface) pair4.component1();
                final Inet4Address inet4Address2 = (Inet4Address) pair4.component2();
                Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.DlnaMediaRenderer$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.fpOpSsdpLoop(networkInterface, inet4Address2);
                    }
                }, "ZkCinema-SSDP-" + networkInterface.getName());
                thread.setDaemon(true);
                thread.start();
                this.ssdpThreads.add(thread);
            }
            Function1<String, Unit> function1 = this.onLog;
            String str = this.boundIp;
            if (str == null) {
                str = "0.0.0.0";
            }
            function1.invoke("DLNA & QR WebCast listening on http://" + str + ":" + this.actualPort + "/ (ssdpIfaces=" + linkedHashMap.size() + ")");
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void fpHaltSsdpLoopsLocked() {
        Iterator<MulticastSocket> it = this.ssdpSockets.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            MulticastSocket next = it.next();
            try {
                Result.Companion companion = Result.Companion;
                DlnaMediaRenderer dlnaMediaRenderer = this;
                next.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        this.ssdpSockets.clear();
        Iterator<Thread> it2 = this.ssdpThreads.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            it2.next().interrupt();
        }
        this.ssdpThreads.clear();
        this.lastSsdpSignature = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpSsdpLoop(NetworkInterface networkInterface, Inet4Address inet4Address) {
        Object obj;
        Object obj2;
        String str;
        List listListOf;
        String str2 = "UTF_8";
        try {
            Result.Companion companion = Result.Companion;
            DlnaMediaRenderer dlnaMediaRenderer = this;
            obj = Result.constructor-impl(InetAddress.getByName(SSDP_ADDR));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        InetAddress inetAddress = (InetAddress) obj;
        if (inetAddress == null) {
            return;
        }
        boolean z = true;
        try {
            Result.Companion companion3 = Result.Companion;
            DlnaMediaRenderer dlnaMediaRenderer2 = this;
            MulticastSocket multicastSocket = new MulticastSocket((SocketAddress) null);
            multicastSocket.setReuseAddress(true);
            multicastSocket.setSoTimeout(1000);
            multicastSocket.bind(new InetSocketAddress(SSDP_PORT));
            multicastSocket.joinGroup(new InetSocketAddress(inetAddress, SSDP_PORT), networkInterface);
            obj2 = Result.constructor-impl(multicastSocket);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj2);
        if (th3 != null) {
            this.onLog.invoke("SSDP multicast bind failed on " + networkInterface.getName() + " (non-fatal): " + th3.getMessage());
            return;
        }
        MulticastSocket multicastSocket2 = (MulticastSocket) obj2;
        this.ssdpSockets.add(multicastSocket2);
        String str3 = "http://" + inet4Address.getHostAddress() + ":" + this.actualPort + "/device.xml";
        MulticastSocket multicastSocket3 = multicastSocket2;
        fpTransmitSsdpSignal(multicastSocket3, inetAddress, str3, true);
        int i = 2048;
        byte[] bArr = new byte[2048];
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (this.running.get() && !multicastSocket2.isClosed()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis2 - jCurrentTimeMillis >= 30000) {
                fpTransmitSsdpSignal(multicastSocket3, inetAddress, str3, z);
                jCurrentTimeMillis = jCurrentTimeMillis2;
            }
            try {
                try {
                    DatagramPacket datagramPacket = new DatagramPacket(bArr, i);
                    multicastSocket2.receive(datagramPacket);
                    byte[] data = datagramPacket.getData();
                    Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                    int offset = datagramPacket.getOffset();
                    int length = datagramPacket.getLength();
                    Charset charset = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset, str2);
                    String strFpOpShouldRespondToSsdpSearch = INSTANCE.fpOpShouldRespondToSsdpSearch(new String(data, offset, length, charset), this.udn);
                    if (strFpOpShouldRespondToSsdpSearch != null) {
                        if (StringsKt.equals(strFpOpShouldRespondToSsdpSearch, "ssdp:all", true)) {
                            listListOf = CollectionsKt.listOf(new String[]{"upnp:rootdevice", this.udn, "urn:schemas-upnp-org:device:MediaRenderer:1", "urn:schemas-upnp-org:service:AVTransport:1", "urn:schemas-upnp-org:service:RenderingControl:1"});
                        } else {
                            listListOf = CollectionsKt.listOf(strFpOpShouldRespondToSsdpSearch);
                        }
                        Iterator it = listListOf.iterator();
                        while (it.hasNext()) {
                            String strFpComposeSsdpResp = INSTANCE.fpComposeSsdpResp((String) it.next(), this.udn, str3);
                            Charset charset2 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(charset2, str2);
                            byte[] bytes = strFpComposeSsdpResp.getBytes(charset2);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            try {
                                Result.Companion companion5 = Result.Companion;
                                DlnaMediaRenderer dlnaMediaRenderer3 = this;
                                str = str2;
                                try {
                                    multicastSocket2.send(new DatagramPacket(bytes, bytes.length, datagramPacket.getAddress(), datagramPacket.getPort()));
                                    Result.constructor-impl(Unit.INSTANCE);
                                } catch (Throwable th4) {
                                    th = th4;
                                    try {
                                        Result.Companion companion6 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th));
                                    } catch (SocketTimeoutException unused) {
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str = str2;
                            }
                            str2 = str;
                        }
                        str = str2;
                    } else {
                        str = str2;
                    }
                } catch (SocketTimeoutException unused2) {
                }
                str2 = str;
                z = true;
                i = 2048;
            } catch (Throwable th6) {
                if (this.running.get()) {
                    this.onLog.invoke("SSDP loop ended: " + th6.getMessage());
                }
            }
        }
        fpTransmitSsdpSignal(multicastSocket3, inetAddress, str3, false);
        try {
            Result.Companion companion7 = Result.Companion;
            DlnaMediaRenderer dlnaMediaRenderer4 = this;
            multicastSocket2.leaveGroup(new InetSocketAddress(inetAddress, SSDP_PORT), networkInterface);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th7) {
            Result.Companion companion8 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th7));
        }
        try {
            Result.Companion companion9 = Result.Companion;
            DlnaMediaRenderer dlnaMediaRenderer5 = this;
            multicastSocket2.close();
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th8) {
            Result.Companion companion10 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th8));
        }
    }

    private final void fpTransmitSsdpSignal(DatagramSocket datagramSocket, InetAddress inetAddress, String str, boolean z) {
        String str2 = z ? "ssdp:alive" : "ssdp:byebye";
        for (String str3 : CollectionsKt.listOf(new String[]{"upnp:rootdevice", "urn:schemas-upnp-org:device:MediaRenderer:1", "urn:schemas-upnp-org:service:AVTransport:1", "urn:schemas-upnp-org:service:RenderingControl:1"})) {
            StringBuilder sb = new StringBuilder(320);
            sb.append("NOTIFY * HTTP/1.1\r\nHOST: 239.255.255.250:1900\r\nCACHE-CONTROL: max-age=1800\r\nLOCATION: ");
            sb.append(str);
            sb.append("\r\nNT: ");
            sb.append(str3);
            sb.append("\r\nNTS: ");
            sb.append(str2);
            sb.append("\r\nSERVER: Android/14 UPnP/1.0 ZCarPlayCinema/1.0\r\nUSN: ");
            sb.append(this.udn);
            sb.append("::");
            sb.append(str3);
            sb.append("\r\n\r\n");
            String string = sb.toString();
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            byte[] bytes = string.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            try {
                Result.Companion companion = Result.Companion;
                DlnaMediaRenderer dlnaMediaRenderer = this;
                datagramSocket.send(new DatagramPacket(bytes, bytes.length, inetAddress, SSDP_PORT));
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: renamed from: getImportToken$ext_airplay_cinema, reason: from getter */
    public final String getImportToken() {
        return this.importToken;
    }

    public final String fpWebAddr(String str) {
        Intrinsics.checkNotNullParameter(str, "ip");
        if (StringsKt.isBlank(str) || !fpFetchHttpPrimed()) {
            return "";
        }
        return "http://" + str + ":" + this.actualPort + "/#import=" + this.importToken;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpOpHttpAcceptLoop(ServerSocket serverSocket) {
        while (this.running.get() && !serverSocket.isClosed()) {
            try {
                final Socket socketAccept = serverSocket.accept();
                socketAccept.setSoTimeout(30000);
                this.clientSockets.add(socketAccept);
                Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.DlnaMediaRenderer$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        DlnaMediaRenderer.httpAcceptLoop$lambda$23(this.f$0, socketAccept);
                    }
                }, "ZkCinema-DLNA-Req");
                thread.setDaemon(true);
                thread.start();
            } catch (SocketTimeoutException unused) {
            } catch (Throwable th) {
                if (this.running.get()) {
                    this.onLog.invoke("DLNA HTTP accept ended: " + th.getMessage());
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void httpAcceptLoop$lambda$23(DlnaMediaRenderer dlnaMediaRenderer, Socket socket) {
        Intrinsics.checkNotNull(socket);
        dlnaMediaRenderer.fpProcessHttpPeer(socket);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02de A[Catch: all -> 0x03ba, TryCatch #1 {all -> 0x03ba, blocks: (B:3:0x000a, B:6:0x0020, B:8:0x0028, B:11:0x0030, B:14:0x003b, B:16:0x0044, B:18:0x0063, B:19:0x0099, B:26:0x00c1, B:28:0x00cb, B:30:0x00d5, B:32:0x00e3, B:33:0x00fb, B:37:0x0108, B:39:0x0122, B:41:0x0128, B:43:0x0139, B:45:0x014e, B:47:0x0156, B:48:0x016f, B:55:0x018c, B:59:0x01b2, B:61:0x01bb, B:91:0x027f, B:93:0x028b, B:100:0x02d6, B:102:0x02de, B:110:0x02fa, B:112:0x0313, B:106:0x02ed, B:95:0x0293, B:99:0x02a1, B:64:0x01e1, B:66:0x01e6, B:67:0x0207, B:69:0x020d, B:77:0x022d, B:79:0x0233, B:81:0x023b, B:83:0x0247, B:84:0x0252, B:86:0x025a, B:88:0x026d, B:89:0x0273, B:90:0x027c, B:116:0x031f, B:118:0x0341), top: B:129:0x000a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:105:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f7 A[PHI: r14
      0x02f7: PHI (r14v16 boolean) = (r14v15 boolean), (r14v17 boolean) binds: [B:107:0x02f5, B:104:0x02eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:109:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:112:0x0313 A[Catch: all -> 0x03ba, TryCatch #1 {all -> 0x03ba, blocks: (B:3:0x000a, B:6:0x0020, B:8:0x0028, B:11:0x0030, B:14:0x003b, B:16:0x0044, B:18:0x0063, B:19:0x0099, B:26:0x00c1, B:28:0x00cb, B:30:0x00d5, B:32:0x00e3, B:33:0x00fb, B:37:0x0108, B:39:0x0122, B:41:0x0128, B:43:0x0139, B:45:0x014e, B:47:0x0156, B:48:0x016f, B:55:0x018c, B:59:0x01b2, B:61:0x01bb, B:91:0x027f, B:93:0x028b, B:100:0x02d6, B:102:0x02de, B:110:0x02fa, B:112:0x0313, B:106:0x02ed, B:95:0x0293, B:99:0x02a1, B:64:0x01e1, B:66:0x01e6, B:67:0x0207, B:69:0x020d, B:77:0x022d, B:79:0x0233, B:81:0x023b, B:83:0x0247, B:84:0x0252, B:86:0x025a, B:88:0x026d, B:89:0x0273, B:90:0x027c, B:116:0x031f, B:118:0x0341), top: B:129:0x000a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03a7 A[ADDED_TO_REGION, EDGE_INSN: B:141:0x03a7->B:123:0x03a7 BREAK  A[LOOP:0: B:4:0x001c->B:122:0x039f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x028b A[Catch: all -> 0x03ba, TryCatch #1 {all -> 0x03ba, blocks: (B:3:0x000a, B:6:0x0020, B:8:0x0028, B:11:0x0030, B:14:0x003b, B:16:0x0044, B:18:0x0063, B:19:0x0099, B:26:0x00c1, B:28:0x00cb, B:30:0x00d5, B:32:0x00e3, B:33:0x00fb, B:37:0x0108, B:39:0x0122, B:41:0x0128, B:43:0x0139, B:45:0x014e, B:47:0x0156, B:48:0x016f, B:55:0x018c, B:59:0x01b2, B:61:0x01bb, B:91:0x027f, B:93:0x028b, B:100:0x02d6, B:102:0x02de, B:110:0x02fa, B:112:0x0313, B:106:0x02ed, B:95:0x0293, B:99:0x02a1, B:64:0x01e1, B:66:0x01e6, B:67:0x0207, B:69:0x020d, B:77:0x022d, B:79:0x0233, B:81:0x023b, B:83:0x0247, B:84:0x0252, B:86:0x025a, B:88:0x026d, B:89:0x0273, B:90:0x027c, B:116:0x031f, B:118:0x0341), top: B:129:0x000a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0293 A[Catch: all -> 0x03ba, TryCatch #1 {all -> 0x03ba, blocks: (B:3:0x000a, B:6:0x0020, B:8:0x0028, B:11:0x0030, B:14:0x003b, B:16:0x0044, B:18:0x0063, B:19:0x0099, B:26:0x00c1, B:28:0x00cb, B:30:0x00d5, B:32:0x00e3, B:33:0x00fb, B:37:0x0108, B:39:0x0122, B:41:0x0128, B:43:0x0139, B:45:0x014e, B:47:0x0156, B:48:0x016f, B:55:0x018c, B:59:0x01b2, B:61:0x01bb, B:91:0x027f, B:93:0x028b, B:100:0x02d6, B:102:0x02de, B:110:0x02fa, B:112:0x0313, B:106:0x02ed, B:95:0x0293, B:99:0x02a1, B:64:0x01e1, B:66:0x01e6, B:67:0x0207, B:69:0x020d, B:77:0x022d, B:79:0x0233, B:81:0x023b, B:83:0x0247, B:84:0x0252, B:86:0x025a, B:88:0x026d, B:89:0x0273, B:90:0x027c, B:116:0x031f, B:118:0x0341), top: B:129:0x000a, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x029f  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a0  */
    private final void fpProcessHttpPeer(Socket socket) {
        String asciiLine;
        String str;
        String str2;
        boolean z;
        byte[] byteArray;
        String str3;
        int i;
        String str4;
        String str5;
        boolean z2;
        boolean z3;
        Long longOrNull;
        String str6 = "content-length";
        String str7 = "substring(...)";
        try {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(socket.getInputStream(), 32768);
                OutputStream outputStream = socket.getOutputStream();
                int i2 = 0;
                int i3 = 0;
                while (i3 < 16 && this.running.get() && !socket.isClosed() && (asciiLine = readAsciiLine(bufferedInputStream)) != null) {
                    if (!StringsKt.isBlank(asciiLine)) {
                        String str8 = asciiLine;
                        boolean z4 = true;
                        char[] cArr = new char[1];
                        cArr[i2] = ' ';
                        List listSplit$default = StringsKt.split$default(str8, cArr, false, 0, 6, (Object) null);
                        if (listSplit$default.size() < 3) {
                            break;
                        }
                        String string = StringsKt.trim((String) listSplit$default.get(i2)).toString();
                        String string2 = StringsKt.trim((String) listSplit$default.get(1)).toString();
                        char c = 2;
                        String string3 = StringsKt.trim((String) listSplit$default.get(2)).toString();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        while (true) {
                            String asciiLine2 = readAsciiLine(bufferedInputStream);
                            if (asciiLine2 == null) {
                                this.clientSockets.remove(socket);
                                Result.Companion companion = Result.Companion;
                                DlnaMediaRenderer dlnaMediaRenderer = this;
                                socket.close();
                                Result.constructor-impl(Unit.INSTANCE);
                                return;
                            }
                            if (asciiLine2.length() == 0) {
                                String str9 = (String) linkedHashMap.get("expect");
                                if (str9 != null && StringsKt.contains(str9, "100-continue", z4) == z4) {
                                    Charset charset = StandardCharsets.US_ASCII;
                                    Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
                                    byte[] bytes = "HTTP/1.1 100 Continue\r\n\r\n".getBytes(charset);
                                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                    outputStream.write(bytes);
                                    outputStream.flush();
                                }
                                String str10 = (String) linkedHashMap.get("transfer-encoding");
                                String str11 = "";
                                if (str10 == null) {
                                    str10 = "";
                                }
                                boolean zContains = StringsKt.contains(str10, "chunked", z4);
                                boolean zContainsKey = linkedHashMap.containsKey(str6);
                                String str12 = (String) linkedHashMap.get(str6);
                                String str13 = string3;
                                long jCoerceAtLeast = 0;
                                if (str12 != null && (longOrNull = StringsKt.toLongOrNull(str12)) != null) {
                                    jCoerceAtLeast = RangesKt.coerceAtLeast(longOrNull.longValue(), 0L);
                                }
                                Companion companion2 = INSTANCE;
                                long j = jCoerceAtLeast;
                                String strFpCanonHttpLoc = companion2.fpCanonHttpLoc(string2);
                                String strSubstringAfter = StringsKt.substringAfter(string2, '?', "");
                                if (!StringsKt.equals(string, "POST", true) || !Intrinsics.areEqual(strFpCanonHttpLoc, "/cast/upload")) {
                                    str = str6;
                                    String str14 = str7;
                                    boolean zAreEqual = Intrinsics.areEqual(strFpCanonHttpLoc, "/cast/sources");
                                    int i4 = zAreEqual ? 2097152 : 524288;
                                    if (zAreEqual && !zContains && !zContainsKey) {
                                        outputStream.write(new RtspHttpResponse("HTTP/1.1", 411, "Length Required", null, null, false, 56, null).fpOpToWireBytes());
                                        break;
                                    }
                                    if (!zContains) {
                                        if (zContainsKey == 0) {
                                            if (StringsKt.equals(string, "POST", true) && (str3 = (String) linkedHashMap.get("connection")) != null && StringsKt.contains(str3, "close", true)) {
                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                                                byte[] bArr = new byte[4096];
                                                while (byteArrayOutputStream.size() < 524288 && (i = bufferedInputStream.read(bArr, 0, Math.min(4096, 524288 - byteArrayOutputStream.size()))) >= 0) {
                                                    byteArrayOutputStream.write(bArr, 0, i);
                                                }
                                                byteArray = byteArrayOutputStream.toByteArray();
                                                Intrinsics.checkNotNull(byteArray);
                                            } else {
                                                z = false;
                                                byteArray = new byte[0];
                                            }
                                            if (StringsKt.startsWith$default(strFpCanonHttpLoc, "/ctrl/", z, 2, (Object) null)) {
                                                Function1<String, Unit> function1 = this.onLog;
                                                str4 = (String) linkedHashMap.get("soapaction");
                                                if (str4 != null) {
                                                    str11 = str4;
                                                }
                                                function1.invoke("DLNA [" + string + " " + strFpCanonHttpLoc + "] action=" + str11 + " body=" + byteArray.length + "B chunked=" + zContains);
                                            } else {
                                                Function1<String, Unit> function2 = this.onLog;
                                                str4 = (String) linkedHashMap.get("soapaction");
                                                if (str4 != null) {
                                                    str11 = str4;
                                                }
                                                function2.invoke("DLNA [" + string + " " + strFpCanonHttpLoc + "] action=" + str11 + " body=" + byteArray.length + "B chunked=" + zContains);
                                            }
                                            str5 = (String) linkedHashMap.get("connection");
                                            if (str5 != null) {
                                                z2 = true;
                                                if (StringsKt.contains(str5, "close", true)) {
                                                }
                                                z3 = z2;
                                                RtspHttpResponse rtspHttpResponseRouteHttpRequest$ext_airplay_cinema = routeHttpRequest$ext_airplay_cinema(string, strFpCanonHttpLoc, strSubstringAfter, linkedHashMap, byteArray, !z3);
                                                outputStream.write(rtspHttpResponseRouteHttpRequest$ext_airplay_cinema.fpOpToWireBytes());
                                                outputStream.flush();
                                                if (z3) {
                                                    str2 = str14;
                                                    break;
                                                    break;
                                                } else {
                                                    break;
                                                    break;
                                                }
                                            }
                                            z2 = true;
                                            if (StringsKt.equals(str13, "HTTP/1.0", z2)) {
                                                z3 = z2;
                                            } else {
                                                z3 = false;
                                            }
                                            RtspHttpResponse rtspHttpResponseRouteHttpRequest$ext_airplay_cinema2 = routeHttpRequest$ext_airplay_cinema(string, strFpCanonHttpLoc, strSubstringAfter, linkedHashMap, byteArray, !z3);
                                            outputStream.write(rtspHttpResponseRouteHttpRequest$ext_airplay_cinema2.fpOpToWireBytes());
                                            outputStream.flush();
                                            if (z3) {
                                                str2 = str14;
                                                break;
                                                break;
                                            } else {
                                                break;
                                                break;
                                            }
                                        }
                                        if (j > i4) {
                                            outputStream.write(new RtspHttpResponse("HTTP/1.1", 413, "Payload Too Large", null, null, false, 56, null).fpOpToWireBytes());
                                            outputStream.flush();
                                            break;
                                        }
                                        int i5 = (int) j;
                                        byte[] bArr2 = new byte[i5];
                                        int i6 = 0;
                                        while (i6 < i5) {
                                            int i7 = bufferedInputStream.read(bArr2, i6, i5 - i6);
                                            if (i7 < 0) {
                                                this.clientSockets.remove(socket);
                                                Result.Companion companion3 = Result.Companion;
                                                DlnaMediaRenderer dlnaMediaRenderer2 = this;
                                                socket.close();
                                                Result.constructor-impl(Unit.INSTANCE);
                                                return;
                                            }
                                            i6 += i7;
                                        }
                                        byteArray = bArr2;
                                        z = false;
                                        if (StringsKt.startsWith$default(strFpCanonHttpLoc, "/ctrl/", z, 2, (Object) null)) {
                                            Function1<String, Unit> function3 = this.onLog;
                                            str4 = (String) linkedHashMap.get("soapaction");
                                            if (str4 != null) {
                                                str11 = str4;
                                            }
                                            function3.invoke("DLNA [" + string + " " + strFpCanonHttpLoc + "] action=" + str11 + " body=" + byteArray.length + "B chunked=" + zContains);
                                        } else {
                                            Function1<String, Unit> function4 = this.onLog;
                                            str4 = (String) linkedHashMap.get("soapaction");
                                            if (str4 != null) {
                                                str11 = str4;
                                            }
                                            function4.invoke("DLNA [" + string + " " + strFpCanonHttpLoc + "] action=" + str11 + " body=" + byteArray.length + "B chunked=" + zContains);
                                        }
                                        str5 = (String) linkedHashMap.get("connection");
                                        if (str5 != null) {
                                            z2 = true;
                                            if (StringsKt.contains(str5, "close", true)) {
                                            }
                                            z3 = z2;
                                            RtspHttpResponse rtspHttpResponseRouteHttpRequest$ext_airplay_cinema3 = routeHttpRequest$ext_airplay_cinema(string, strFpCanonHttpLoc, strSubstringAfter, linkedHashMap, byteArray, !z3);
                                            outputStream.write(rtspHttpResponseRouteHttpRequest$ext_airplay_cinema3.fpOpToWireBytes());
                                            outputStream.flush();
                                            if (z3) {
                                                str2 = str14;
                                                break;
                                                break;
                                            } else {
                                                break;
                                                break;
                                            }
                                        }
                                        z2 = true;
                                        if (StringsKt.equals(str13, "HTTP/1.0", z2)) {
                                            z3 = z2;
                                        } else {
                                            z3 = false;
                                        }
                                        RtspHttpResponse rtspHttpResponseRouteHttpRequest$ext_airplay_cinema4 = routeHttpRequest$ext_airplay_cinema(string, strFpCanonHttpLoc, strSubstringAfter, linkedHashMap, byteArray, !z3);
                                        outputStream.write(rtspHttpResponseRouteHttpRequest$ext_airplay_cinema4.fpOpToWireBytes());
                                        outputStream.flush();
                                        if (z3) {
                                            str2 = str14;
                                            break;
                                            break;
                                        } else {
                                            break;
                                            break;
                                        }
                                    }
                                    byteArray = companion2.fpScanChunkedBody(bufferedInputStream, i4);
                                    if (byteArray != null) {
                                        z = false;
                                        if (StringsKt.startsWith$default(strFpCanonHttpLoc, "/ctrl/", z, 2, (Object) null) || Intrinsics.areEqual(strFpCanonHttpLoc, "/device.xml")) {
                                            Function1<String, Unit> function5 = this.onLog;
                                            str4 = (String) linkedHashMap.get("soapaction");
                                            if (str4 != null) {
                                                str11 = str4;
                                            }
                                            function5.invoke("DLNA [" + string + " " + strFpCanonHttpLoc + "] action=" + str11 + " body=" + byteArray.length + "B chunked=" + zContains);
                                        }
                                        str5 = (String) linkedHashMap.get("connection");
                                        if (str5 != null) {
                                            z2 = true;
                                            if (StringsKt.contains(str5, "close", true)) {
                                            }
                                            z3 = z2;
                                            RtspHttpResponse rtspHttpResponseRouteHttpRequest$ext_airplay_cinema5 = routeHttpRequest$ext_airplay_cinema(string, strFpCanonHttpLoc, strSubstringAfter, linkedHashMap, byteArray, !z3);
                                            outputStream.write(rtspHttpResponseRouteHttpRequest$ext_airplay_cinema5.fpOpToWireBytes());
                                            outputStream.flush();
                                            if (z3 || rtspHttpResponseRouteHttpRequest$ext_airplay_cinema5.fpFetchShutConn()) {
                                                break;
                                                break;
                                            } else {
                                                str2 = str14;
                                                break;
                                            }
                                        }
                                        z2 = true;
                                        if (StringsKt.equals(str13, "HTTP/1.0", z2)) {
                                            z3 = z2;
                                        } else {
                                            z3 = false;
                                        }
                                        RtspHttpResponse rtspHttpResponseRouteHttpRequest$ext_airplay_cinema6 = routeHttpRequest$ext_airplay_cinema(string, strFpCanonHttpLoc, strSubstringAfter, linkedHashMap, byteArray, !z3);
                                        outputStream.write(rtspHttpResponseRouteHttpRequest$ext_airplay_cinema6.fpOpToWireBytes());
                                        outputStream.flush();
                                        if (z3) {
                                            str2 = str14;
                                            break;
                                            break;
                                        }
                                        break;
                                    }
                                    outputStream.write(new RtspHttpResponse("HTTP/1.1", 400, "Bad Request", null, null, false, 56, null).fpOpToWireBytes());
                                    outputStream.flush();
                                    break;
                                }
                                outputStream.write(fpProcessStreamingPush(bufferedInputStream, linkedHashMap, strSubstringAfter, j).fpOpToWireBytes());
                                outputStream.flush();
                                break;
                            }
                            char c2 = c;
                            string3 = string3;
                            string2 = string2;
                            str6 = str6;
                            String str15 = str7;
                            i3 = i3;
                            boolean z5 = z4;
                            string = string;
                            int iIndexOf$default = StringsKt.indexOf$default(asciiLine2, ':', 0, false, 6, (Object) null);
                            if (iIndexOf$default > 0) {
                                String strSubstring = asciiLine2.substring(0, iIndexOf$default);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, str15);
                                String string4 = StringsKt.trim(strSubstring).toString();
                                Locale locale = Locale.US;
                                Intrinsics.checkNotNullExpressionValue(locale, "US");
                                String lowerCase = string4.toLowerCase(locale);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                String strSubstring2 = asciiLine2.substring(iIndexOf$default + 1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, str15);
                                linkedHashMap.put(lowerCase, StringsKt.trim(strSubstring2).toString());
                                str7 = str15;
                                z4 = true;
                                c = 2;
                            } else {
                                c = c2;
                                z4 = z5;
                                str7 = str15;
                            }
                        }
                    } else {
                        str = str6;
                        str2 = str7;
                        i3 = i3;
                    }
                    i3++;
                    str7 = str2;
                    str6 = str;
                    i2 = 0;
                }
                this.clientSockets.remove(socket);
                Result.Companion companion4 = Result.Companion;
                DlnaMediaRenderer dlnaMediaRenderer3 = this;
                socket.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable unused) {
                this.clientSockets.remove(socket);
                Result.Companion companion5 = Result.Companion;
                socket.close();
                Result.constructor-impl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            Result.Companion companion6 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public static /* synthetic */ RtspHttpResponse routeHttpRequest$ext_airplay_cinema$default(DlnaMediaRenderer dlnaMediaRenderer, String str, String str2, String str3, Map map, byte[] bArr, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = false;
        }
        return dlnaMediaRenderer.routeHttpRequest$ext_airplay_cinema(str, str2, str3, map, bArr, z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final RtspHttpResponse routeHttpRequest$ext_airplay_cinema(String method, String cleanPath, String query, Map<String, String> headers, byte[] body, boolean keepAlive) {
        String lowerCase;
        Long longOrNull;
        Float fFpDecodeDlnaVel;
        boolean z;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(cleanPath, "cleanPath");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, "body");
        String strFpCanonHttpLoc = INSTANCE.fpCanonHttpLoc(cleanPath);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("Server", "Android/14 UPnP/1.0 ZCarPlayCinema/1.0");
        pairArr[1] = TuplesKt.to("Connection", keepAlive ? "keep-alive" : "close");
        LinkedHashMap<String, String> linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(pairArr);
        if (StringsKt.equals(method, "GET", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/device.xml")) {
            linkedHashMapLinkedMapOf.put("Content-Type", "text/xml; charset=utf-8");
            String strFpComposeNodeXml = fpComposeNodeXml();
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            byte[] bytes = strFpComposeNodeXml.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes, !keepAlive);
        }
        if (StringsKt.equals(method, "GET", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/scpd/avt.xml")) {
            linkedHashMapLinkedMapOf.put("Content-Type", "text/xml; charset=utf-8");
            Charset charset2 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset2, "UTF_8");
            byte[] bytes2 = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<scpd xmlns=\"urn:schemas-upnp-org:service-1-0\">\n  <specVersion><major>1</major><minor>0</minor></specVersion>\n  <actionList>\n    <action>\n      <name>SetAVTransportURI</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>CurrentURI</name><direction>in</direction><relatedStateVariable>AVTransportURI</relatedStateVariable></argument>\n        <argument><name>CurrentURIMetaData</name><direction>in</direction><relatedStateVariable>AVTransportURIMetaData</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>SetNextAVTransportURI</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>NextURI</name><direction>in</direction><relatedStateVariable>NextAVTransportURI</relatedStateVariable></argument>\n        <argument><name>NextURIMetaData</name><direction>in</direction><relatedStateVariable>NextAVTransportURIMetaData</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>Play</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>Speed</name><direction>in</direction><relatedStateVariable>TransportPlaySpeed</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>Pause</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>Stop</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>Seek</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>Unit</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_SeekMode</relatedStateVariable></argument>\n        <argument><name>Target</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_SeekTarget</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>GetTransportInfo</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>CurrentTransportState</name><direction>out</direction><relatedStateVariable>TransportState</relatedStateVariable></argument>\n        <argument><name>CurrentTransportStatus</name><direction>out</direction><relatedStateVariable>TransportStatus</relatedStateVariable></argument>\n        <argument><name>CurrentSpeed</name><direction>out</direction><relatedStateVariable>TransportPlaySpeed</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>GetPositionInfo</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>Track</name><direction>out</direction><relatedStateVariable>CurrentTrack</relatedStateVariable></argument>\n        <argument><name>TrackDuration</name><direction>out</direction><relatedStateVariable>CurrentTrackDuration</relatedStateVariable></argument>\n        <argument><name>TrackMetaData</name><direction>out</direction><relatedStateVariable>CurrentTrackMetaData</relatedStateVariable></argument>\n        <argument><name>TrackURI</name><direction>out</direction><relatedStateVariable>CurrentTrackURI</relatedStateVariable></argument>\n        <argument><name>RelTime</name><direction>out</direction><relatedStateVariable>RelativeTimePosition</relatedStateVariable></argument>\n        <argument><name>AbsTime</name><direction>out</direction><relatedStateVariable>AbsoluteTimePosition</relatedStateVariable></argument>\n        <argument><name>RelCount</name><direction>out</direction><relatedStateVariable>RelativeCounterPosition</relatedStateVariable></argument>\n        <argument><name>AbsCount</name><direction>out</direction><relatedStateVariable>AbsoluteCounterPosition</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>GetMediaInfo</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>NrTracks</name><direction>out</direction><relatedStateVariable>NumberOfTracks</relatedStateVariable></argument>\n        <argument><name>MediaDuration</name><direction>out</direction><relatedStateVariable>CurrentMediaDuration</relatedStateVariable></argument>\n        <argument><name>CurrentURI</name><direction>out</direction><relatedStateVariable>AVTransportURI</relatedStateVariable></argument>\n        <argument><name>CurrentURIMetaData</name><direction>out</direction><relatedStateVariable>AVTransportURIMetaData</relatedStateVariable></argument>\n        <argument><name>NextURI</name><direction>out</direction><relatedStateVariable>NextAVTransportURI</relatedStateVariable></argument>\n        <argument><name>NextURIMetaData</name><direction>out</direction><relatedStateVariable>NextAVTransportURIMetaData</relatedStateVariable></argument>\n        <argument><name>PlayMedium</name><direction>out</direction><relatedStateVariable>PlaybackStorageMedium</relatedStateVariable></argument>\n        <argument><name>RecordMedium</name><direction>out</direction><relatedStateVariable>RecordStorageMedium</relatedStateVariable></argument>\n        <argument><name>WriteStatus</name><direction>out</direction><relatedStateVariable>RecordMediumWriteStatus</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>GetCurrentTransportActions</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>Actions</name><direction>out</direction><relatedStateVariable>CurrentTransportActions</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n  </actionList>\n  <serviceStateTable>\n    <stateVariable sendEvents=\"no\"><name>A_ARG_TYPE_InstanceID</name><dataType>ui4</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>A_ARG_TYPE_SeekMode</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>A_ARG_TYPE_SeekTarget</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>AVTransportURI</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>AVTransportURIMetaData</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>NextAVTransportURI</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>NextAVTransportURIMetaData</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>TransportState</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>TransportStatus</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>TransportPlaySpeed</name><dataType>string</dataType><allowedValueList><allowedValue>0.5</allowedValue><allowedValue>0.75</allowedValue><allowedValue>1</allowedValue><allowedValue>1.25</allowedValue><allowedValue>1.5</allowedValue><allowedValue>1.75</allowedValue><allowedValue>2</allowedValue><allowedValue>3</allowedValue></allowedValueList></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>CurrentTrack</name><dataType>ui4</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>NumberOfTracks</name><dataType>ui4</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>CurrentTrackDuration</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>CurrentMediaDuration</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>CurrentTrackMetaData</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>CurrentTrackURI</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>RelativeTimePosition</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>AbsoluteTimePosition</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>RelativeCounterPosition</name><dataType>i4</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>AbsoluteCounterPosition</name><dataType>i4</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>PlaybackStorageMedium</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>RecordStorageMedium</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>RecordMediumWriteStatus</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>CurrentTransportActions</name><dataType>string</dataType></stateVariable>\n  </serviceStateTable>\n</scpd>".getBytes(charset2);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes2, !keepAlive);
        }
        if (StringsKt.equals(method, "GET", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/scpd/rc.xml")) {
            linkedHashMapLinkedMapOf.put("Content-Type", "text/xml; charset=utf-8");
            Charset charset3 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset3, "UTF_8");
            byte[] bytes3 = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<scpd xmlns=\"urn:schemas-upnp-org:service-1-0\">\n  <specVersion><major>1</major><minor>0</minor></specVersion>\n  <actionList>\n    <action>\n      <name>GetVolume</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>Channel</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_Channel</relatedStateVariable></argument>\n        <argument><name>CurrentVolume</name><direction>out</direction><relatedStateVariable>Volume</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>SetVolume</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>Channel</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_Channel</relatedStateVariable></argument>\n        <argument><name>DesiredVolume</name><direction>in</direction><relatedStateVariable>Volume</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>GetMute</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>Channel</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_Channel</relatedStateVariable></argument>\n        <argument><name>CurrentMute</name><direction>out</direction><relatedStateVariable>Mute</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>SetMute</name>\n      <argumentList>\n        <argument><name>InstanceID</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_InstanceID</relatedStateVariable></argument>\n        <argument><name>Channel</name><direction>in</direction><relatedStateVariable>A_ARG_TYPE_Channel</relatedStateVariable></argument>\n        <argument><name>DesiredMute</name><direction>in</direction><relatedStateVariable>Mute</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n  </actionList>\n  <serviceStateTable>\n    <stateVariable sendEvents=\"no\"><name>A_ARG_TYPE_InstanceID</name><dataType>ui4</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>A_ARG_TYPE_Channel</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>Volume</name><dataType>ui2</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>Mute</name><dataType>boolean</dataType></stateVariable>\n  </serviceStateTable>\n</scpd>".getBytes(charset3);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes3, !keepAlive);
        }
        if (StringsKt.equals(method, "GET", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/scpd/cm.xml")) {
            linkedHashMapLinkedMapOf.put("Content-Type", "text/xml; charset=utf-8");
            Charset charset4 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset4, "UTF_8");
            byte[] bytes4 = "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<scpd xmlns=\"urn:schemas-upnp-org:service-1-0\">\n  <specVersion><major>1</major><minor>0</minor></specVersion>\n  <actionList>\n    <action>\n      <name>GetProtocolInfo</name>\n      <argumentList>\n        <argument><name>Source</name><direction>out</direction><relatedStateVariable>SourceProtocolInfo</relatedStateVariable></argument>\n        <argument><name>Sink</name><direction>out</direction><relatedStateVariable>SinkProtocolInfo</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n    <action>\n      <name>GetCurrentConnectionIDs</name>\n      <argumentList>\n        <argument><name>ConnectionIDs</name><direction>out</direction><relatedStateVariable>CurrentConnectionIDs</relatedStateVariable></argument>\n      </argumentList>\n    </action>\n  </actionList>\n  <serviceStateTable>\n    <stateVariable sendEvents=\"no\"><name>SourceProtocolInfo</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>SinkProtocolInfo</name><dataType>string</dataType></stateVariable>\n    <stateVariable sendEvents=\"no\"><name>CurrentConnectionIDs</name><dataType>string</dataType></stateVariable>\n  </serviceStateTable>\n</scpd>".getBytes(charset4);
            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes4, !keepAlive);
        }
        if (StringsKt.equals(method, "POST", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/ctrl/avt")) {
            String str = headers.get("soapaction");
            if (str == null) {
                str = "";
            }
            Charset charset5 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset5, "UTF_8");
            return fpProcessAvLinkSoap(str, new String(body, charset5), linkedHashMapLinkedMapOf, keepAlive);
        }
        if (StringsKt.equals(method, "POST", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/ctrl/rc")) {
            String str2 = headers.get("soapaction");
            if (str2 == null) {
                str2 = "";
            }
            Charset charset6 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset6, "UTF_8");
            return fpProcessRenderingControlSoap(str2, new String(body, charset6), linkedHashMapLinkedMapOf, keepAlive);
        }
        if (StringsKt.equals(method, "POST", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/ctrl/cm")) {
            String str3 = headers.get("soapaction");
            if (str3 == null) {
                str3 = "";
            }
            return fpProcessConnMgrSoap(str3, linkedHashMapLinkedMapOf, keepAlive);
        }
        if (StringsKt.equals(method, "SUBSCRIBE", true) && StringsKt.startsWith$default(strFpCanonHttpLoc, "/evt/", false, 2, (Object) null)) {
            LinkedHashMap<String, String> linkedHashMap = linkedHashMapLinkedMapOf;
            linkedHashMap.put("SID", "uuid:" + UUID.randomUUID());
            linkedHashMap.put("TIMEOUT", "Second-1800");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, null, !keepAlive, 16, null);
        }
        boolean z2 = true;
        if (StringsKt.equals(method, "UNSUBSCRIBE", true)) {
            if (StringsKt.startsWith$default(strFpCanonHttpLoc, "/evt/", false, 2, (Object) null)) {
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, null, !keepAlive, 16, null);
            }
            z2 = true;
        }
        if (StringsKt.equals(method, "GET", z2) && (Intrinsics.areEqual(strFpCanonHttpLoc, "/") || Intrinsics.areEqual(strFpCanonHttpLoc, "/index.html"))) {
            LinkedHashMap<String, String> linkedHashMap2 = linkedHashMapLinkedMapOf;
            linkedHashMap2.put("Cache-Control", "no-store");
            linkedHashMap2.put("Content-Type", "text/html; charset=utf-8");
            String strFpComposeWebMirrorHtml = fpComposeWebMirrorHtml();
            Charset charset7 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset7, "UTF_8");
            byte[] bytes5 = strFpComposeWebMirrorHtml.getBytes(charset7);
            Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes5, !keepAlive);
        }
        if (StringsKt.equals(method, "GET", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/cast/displays")) {
            String strJoinToString$default = CollectionsKt.joinToString$default(this.listener.queryWebDisplays(), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.zcplay.ext.cinema.DlnaMediaRenderer$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return DlnaMediaRenderer.routeHttpRequest$lambda$26(this.f$0, (CinemaDisplayChoice) obj);
                }
            }, 30, (Object) null);
            String str4 = "{\"active\":" + this.listener.queryWebActiveDisplay() + ",\"displays\":[" + strJoinToString$default + "]}";
            LinkedHashMap<String, String> linkedHashMap3 = linkedHashMapLinkedMapOf;
            linkedHashMap3.put("Content-Type", "application/json; charset=utf-8");
            linkedHashMap3.put("Cache-Control", "no-store");
            Charset charset8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset8, "UTF_8");
            byte[] bytes6 = str4.getBytes(charset8);
            Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes6, !keepAlive);
        }
        if (StringsKt.equals(method, "GET", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/cast/status")) {
            DlnaPlaybackSnapshot dlnaPlaybackSnapshotQueryDlnaSnapshot = this.listener.queryDlnaSnapshot();
            String str5 = "{\"state\":\"" + fpOpEscapeJson(dlnaPlaybackSnapshotQueryDlnaSnapshot.getState()) + "\",\"title\":\"" + fpOpEscapeJson(dlnaPlaybackSnapshotQueryDlnaSnapshot.getTitle()) + "\",\"positionMs\":" + dlnaPlaybackSnapshotQueryDlnaSnapshot.getPositionMs() + ",\"durationMs\":" + dlnaPlaybackSnapshotQueryDlnaSnapshot.getDurationMs() + ",\"speed\":" + dlnaPlaybackSnapshotQueryDlnaSnapshot.getPlaybackSpeed() + ",\"canAdjustSpeed\":" + dlnaPlaybackSnapshotQueryDlnaSnapshot.fpFetchCanAdjustVel() + ",\"surround\":" + dlnaPlaybackSnapshotQueryDlnaSnapshot.fpFetchSpatialEnabled() + ",\"airplayPort\":" + dlnaPlaybackSnapshotQueryDlnaSnapshot.fpFetchAirplayEp() + ",\"airplayListening\":" + dlnaPlaybackSnapshotQueryDlnaSnapshot.fpFetchAirplayListening() + ",\"mdnsActive\":" + dlnaPlaybackSnapshotQueryDlnaSnapshot.fpFetchMdnsLive() + ",\"mdnsStatus\":\"" + fpOpEscapeJson(dlnaPlaybackSnapshotQueryDlnaSnapshot.fpFetchMdnsState()) + "\",\"handshakeHint\":\"" + fpOpEscapeJson(dlnaPlaybackSnapshotQueryDlnaSnapshot.fpFetchHandshakeHint()) + "\",\"airplayConnections\":" + dlnaPlaybackSnapshotQueryDlnaSnapshot.fpFetchAirplayConnections() + "}";
            linkedHashMapLinkedMapOf.put("Content-Type", "application/json; charset=utf-8");
            Charset charset9 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset9, "UTF_8");
            byte[] bytes7 = str5.getBytes(charset9);
            Intrinsics.checkNotNullExpressionValue(bytes7, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes7, !keepAlive);
        }
        if (StringsKt.equals(method, "POST", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/cast/sources")) {
            return fpIngestOrigin(headers, body, linkedHashMapLinkedMapOf, keepAlive);
        }
        if (StringsKt.equals(method, "POST", true) && Intrinsics.areEqual(strFpCanonHttpLoc, "/cast/url")) {
            Charset charset10 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset10, "UTF_8");
            Map<String, String> mapFpDecodeFormBody = fpDecodeFormBody(new String(body, charset10));
            String str6 = mapFpDecodeFormBody.get("url");
            String string = str6 != null ? StringsKt.trim(str6).toString() : null;
            if (string == null) {
                string = "";
            }
            String str7 = mapFpDecodeFormBody.get("title");
            String string2 = str7 != null ? StringsKt.trim(str7).toString() : null;
            String str8 = string2 != null ? string2 : "";
            if (str8.length() == 0) {
                str8 = "扫码直投流媒体";
            }
            String str9 = str8;
            if (StringsKt.startsWith(string, "http://", true)) {
                z = true;
            } else {
                if (!StringsKt.startsWith(string, "https://", true)) {
                    linkedHashMapLinkedMapOf.put("Content-Type", "application/json; charset=utf-8");
                    Charset charset11 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset11, "UTF_8");
                    byte[] bytes8 = "{\"ok\":false,\"error\":\"invalid_url\"}".getBytes(charset11);
                    Intrinsics.checkNotNullExpressionValue(bytes8, "getBytes(...)");
                    return new RtspHttpResponse("HTTP/1.1", 400, "Bad Request", linkedHashMapLinkedMapOf, bytes8, !keepAlive);
                }
                z = true;
            }
            this.listener.onDlnaSetUri(string, str9, z);
            linkedHashMapLinkedMapOf.put("Content-Type", "application/json; charset=utf-8");
            Charset charset12 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset12, "UTF_8");
            byte[] bytes9 = "{\"ok\":true}".getBytes(charset12);
            Intrinsics.checkNotNullExpressionValue(bytes9, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes9, !keepAlive);
        }
        if (!StringsKt.equals(method, "POST", true) || !Intrinsics.areEqual(strFpCanonHttpLoc, "/cast/control")) {
            return new RtspHttpResponse("HTTP/1.1", 404, "Not Found", linkedHashMapLinkedMapOf, null, !keepAlive, 16, null);
        }
        Charset charset13 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset13, "UTF_8");
        Map<String, String> mapFpDecodeFormBody2 = fpDecodeFormBody(new String(body, charset13));
        String str10 = mapFpDecodeFormBody2.get("cmd");
        if (str10 != null) {
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, "US");
            lowerCase = str10.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -1929029175:
                    if (lowerCase.equals("toggle_surround")) {
                        this.listener.onWebToggleSurround();
                    }
                    break;
                case -1720712521:
                    if (lowerCase.equals("switch_display")) {
                        String str11 = mapFpDecodeFormBody2.get("display");
                        if (str11 == null) {
                            this.listener.onWebSwitchDisplay();
                        } else {
                            Integer intOrNull = StringsKt.toIntOrNull(str11);
                            if (intOrNull == null || !this.listener.onWebSelectDisplay(intOrNull.intValue())) {
                                linkedHashMapLinkedMapOf.put("Content-Type", "application/json; charset=utf-8");
                                Charset charset14 = StandardCharsets.UTF_8;
                                Intrinsics.checkNotNullExpressionValue(charset14, "UTF_8");
                                byte[] bytes10 = "{\"ok\":false,\"error\":\"display_unavailable\"}".getBytes(charset14);
                                Intrinsics.checkNotNullExpressionValue(bytes10, "getBytes(...)");
                                return new RtspHttpResponse("HTTP/1.1", 400, "Bad Request", linkedHashMapLinkedMapOf, bytes10, !keepAlive);
                            }
                        }
                    }
                    break;
                case -69455055:
                    if (lowerCase.equals("seek_delta")) {
                        String str12 = mapFpDecodeFormBody2.get("delta");
                        this.listener.onDlnaSeek(RangesKt.coerceAtLeast(this.listener.queryDlnaSnapshot().getPositionMs() + (((str12 == null || (longOrNull = StringsKt.toLongOrNull(str12)) == null) ? 0L : longOrNull.longValue()) * 1000), 0L));
                    }
                    break;
                case 3443508:
                    if (lowerCase.equals("play")) {
                        this.listener.onDlnaPlay();
                    }
                    break;
                case 3540994:
                    if (lowerCase.equals("stop")) {
                        this.listener.onDlnaStop();
                    }
                    break;
                case 106440182:
                    if (lowerCase.equals("pause")) {
                        this.listener.onDlnaPause();
                    }
                    break;
                case 931974698:
                    if (lowerCase.equals("set_speed") && ((fFpDecodeDlnaVel = CinemaPlaybackSpeed.INSTANCE.fpDecodeDlnaVel(mapFpDecodeFormBody2.get("speed"))) == null || !this.listener.onWebSetSpeed(fFpDecodeDlnaVel.floatValue()))) {
                        linkedHashMapLinkedMapOf.put("Content-Type", "application/json; charset=utf-8");
                        Charset charset15 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(charset15, "UTF_8");
                        byte[] bytes11 = "{\"ok\":false,\"error\":\"speed_unavailable\"}".getBytes(charset15);
                        Intrinsics.checkNotNullExpressionValue(bytes11, "getBytes(...)");
                        return new RtspHttpResponse("HTTP/1.1", 400, "Bad Request", linkedHashMapLinkedMapOf, bytes11, !keepAlive);
                    }
                    break;
            }
        }
        linkedHashMapLinkedMapOf.put("Content-Type", "application/json; charset=utf-8");
        Charset charset16 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset16, "UTF_8");
        byte[] bytes12 = "{\"ok\":true}".getBytes(charset16);
        Intrinsics.checkNotNullExpressionValue(bytes12, "getBytes(...)");
        return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes12, !keepAlive);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence routeHttpRequest$lambda$26(DlnaMediaRenderer dlnaMediaRenderer, CinemaDisplayChoice cinemaDisplayChoice) {
        Intrinsics.checkNotNullParameter(cinemaDisplayChoice, "screen");
        return "{\"id\":" + cinemaDisplayChoice.getDisplayId() + ",\"label\":\"" + dlnaMediaRenderer.fpOpEscapeJson(cinemaDisplayChoice.getLabel()) + "\"}";
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:63:0x0165 A[Catch: all -> 0x020c, Exception -> 0x020e, TryCatch #0 {Exception -> 0x020e, blocks: (B:18:0x0055, B:22:0x0062, B:23:0x0077, B:25:0x007d, B:27:0x0087, B:28:0x008a, B:29:0x008d, B:31:0x00ad, B:38:0x00c4, B:44:0x00d8, B:47:0x00e2, B:61:0x015f, B:63:0x0165, B:65:0x0171, B:67:0x0184, B:68:0x019e, B:71:0x01d0, B:72:0x01db, B:73:0x01dc, B:74:0x01e7, B:41:0x00ce, B:48:0x00f8, B:50:0x0100, B:52:0x0105, B:54:0x0114, B:56:0x0139, B:58:0x0150, B:59:0x0154, B:60:0x015b, B:75:0x01e8, B:76:0x01f3, B:77:0x01f4, B:78:0x01ff, B:79:0x0200), top: B:105:0x0055, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0171 A[Catch: all -> 0x020c, Exception -> 0x020e, TryCatch #0 {Exception -> 0x020e, blocks: (B:18:0x0055, B:22:0x0062, B:23:0x0077, B:25:0x007d, B:27:0x0087, B:28:0x008a, B:29:0x008d, B:31:0x00ad, B:38:0x00c4, B:44:0x00d8, B:47:0x00e2, B:61:0x015f, B:63:0x0165, B:65:0x0171, B:67:0x0184, B:68:0x019e, B:71:0x01d0, B:72:0x01db, B:73:0x01dc, B:74:0x01e7, B:41:0x00ce, B:48:0x00f8, B:50:0x0100, B:52:0x0105, B:54:0x0114, B:56:0x0139, B:58:0x0150, B:59:0x0154, B:60:0x015b, B:75:0x01e8, B:76:0x01f3, B:77:0x01f4, B:78:0x01ff, B:79:0x0200), top: B:105:0x0055, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0184 A[Catch: all -> 0x020c, Exception -> 0x020e, TryCatch #0 {Exception -> 0x020e, blocks: (B:18:0x0055, B:22:0x0062, B:23:0x0077, B:25:0x007d, B:27:0x0087, B:28:0x008a, B:29:0x008d, B:31:0x00ad, B:38:0x00c4, B:44:0x00d8, B:47:0x00e2, B:61:0x015f, B:63:0x0165, B:65:0x0171, B:67:0x0184, B:68:0x019e, B:71:0x01d0, B:72:0x01db, B:73:0x01dc, B:74:0x01e7, B:41:0x00ce, B:48:0x00f8, B:50:0x0100, B:52:0x0105, B:54:0x0114, B:56:0x0139, B:58:0x0150, B:59:0x0154, B:60:0x015b, B:75:0x01e8, B:76:0x01f3, B:77:0x01f4, B:78:0x01ff, B:79:0x0200), top: B:105:0x0055, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01d0 A[Catch: all -> 0x020c, Exception -> 0x020e, TRY_ENTER, TryCatch #0 {Exception -> 0x020e, blocks: (B:18:0x0055, B:22:0x0062, B:23:0x0077, B:25:0x007d, B:27:0x0087, B:28:0x008a, B:29:0x008d, B:31:0x00ad, B:38:0x00c4, B:44:0x00d8, B:47:0x00e2, B:61:0x015f, B:63:0x0165, B:65:0x0171, B:67:0x0184, B:68:0x019e, B:71:0x01d0, B:72:0x01db, B:73:0x01dc, B:74:0x01e7, B:41:0x00ce, B:48:0x00f8, B:50:0x0100, B:52:0x0105, B:54:0x0114, B:56:0x0139, B:58:0x0150, B:59:0x0154, B:60:0x015b, B:75:0x01e8, B:76:0x01f3, B:77:0x01f4, B:78:0x01ff, B:79:0x0200), top: B:105:0x0055, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01dc A[Catch: all -> 0x020c, Exception -> 0x020e, TryCatch #0 {Exception -> 0x020e, blocks: (B:18:0x0055, B:22:0x0062, B:23:0x0077, B:25:0x007d, B:27:0x0087, B:28:0x008a, B:29:0x008d, B:31:0x00ad, B:38:0x00c4, B:44:0x00d8, B:47:0x00e2, B:61:0x015f, B:63:0x0165, B:65:0x0171, B:67:0x0184, B:68:0x019e, B:71:0x01d0, B:72:0x01db, B:73:0x01dc, B:74:0x01e7, B:41:0x00ce, B:48:0x00f8, B:50:0x0100, B:52:0x0105, B:54:0x0114, B:56:0x0139, B:58:0x0150, B:59:0x0154, B:60:0x015b, B:75:0x01e8, B:76:0x01f3, B:77:0x01f4, B:78:0x01ff, B:79:0x0200), top: B:105:0x0055, outer: #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:67:0x0184, please report this as an issue */
    private final RtspHttpResponse fpIngestOrigin(Map<String, String> map, byte[] bArr, LinkedHashMap<String, String> linkedHashMap, boolean z) {
        String message;
        String str;
        CinemaPlaylist cinemaPlaylist;
        String str2;
        LinkedHashMap<String, String> linkedHashMap2 = linkedHashMap;
        linkedHashMap2.put("Content-Type", "text/plain; charset=utf-8");
        linkedHashMap2.put("Cache-Control", "no-store");
        if (!Intrinsics.areEqual(map.get("x-cinema-import"), this.importToken)) {
            return importSource$reply(linkedHashMap, z, 403, "请重新扫描车机二维码");
        }
        if (bArr.length > 2097152) {
            return importSource$reply(linkedHashMap, z, 413, "源列表最大支持 2 MB");
        }
        if (bArr.length == 0) {
            return importSource$reply(linkedHashMap, z, 400, "导入内容为空");
        }
        try {
            if (!this.importing.compareAndSet(false, true)) {
                return importSource$reply(linkedHashMap, z, 409, "正在导入其他源，请稍后重试");
            }
            try {
                String str3 = map.get("x-source-name");
                if (str3 == null) {
                    str3 = "";
                }
                String strDecode = URLDecoder.decode(str3, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                String str4 = strDecode;
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < str4.length(); i++) {
                    char cCharAt = str4.charAt(i);
                    if (!Character.isISOControl(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String strTake = StringsKt.take(StringsKt.trim(sb.toString()).toString(), 80);
                String str5 = map.get("x-source-kind");
                if (str5 != null) {
                    int iHashCode = str5.hashCode();
                    String str6 = null;
                    if (iHashCode == 116079) {
                        if (str5.equals("url")) {
                            if (bArr.length > 16384) {
                                throw new IllegalArgumentException("订阅链接过长".toString());
                            }
                            URL urlHttpUrl$default = CinemaPlaylistReader.httpUrl$default(CinemaPlaylistReader.INSTANCE, new String(bArr, Charsets.UTF_8), null, 2, null);
                            if (urlHttpUrl$default == null) {
                                throw new IllegalArgumentException("请输入 HTTP 或 HTTPS 订阅链接".toString());
                            }
                            String externalForm = urlHttpUrl$default.toExternalForm();
                            CinemaPlaylistReader cinemaPlaylistReader = CinemaPlaylistReader.INSTANCE;
                            Intrinsics.checkNotNull(externalForm);
                            Pair<URL, CinemaPlaylist> pairFpScanPeer = cinemaPlaylistReader.fpScanPeer(externalForm, DlnaMediaRenderer$importSource$3.INSTANCE);
                            URL url = (URL) pairFpScanPeer.component1();
                            CinemaPlaylist cinemaPlaylist2 = (CinemaPlaylist) pairFpScanPeer.component2();
                            String str7 = strTake;
                            if (StringsKt.isBlank(str7)) {
                                String path = url.getPath();
                                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                                String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(path, '/', (String) null, 2, (Object) null);
                                if (StringsKt.isBlank(strSubstringAfterLast$default)) {
                                    strSubstringAfterLast$default = url.getHost();
                                }
                                Intrinsics.checkNotNullExpressionValue(strSubstringAfterLast$default, "ifBlank(...)");
                                str7 = strSubstringAfterLast$default;
                            }
                            str = str7;
                            str6 = externalForm;
                            cinemaPlaylist = cinemaPlaylist2;
                            if (!cinemaPlaylist.fpVerifyHls()) {
                                throw new IllegalArgumentException("这是单条 HLS 播放流，请使用视频直链推送".toString());
                            }
                            if (!cinemaPlaylist.getChannels().isEmpty()) {
                                throw new IllegalArgumentException("没有可导入的 HTTP 或 HTTPS 频道".toString());
                            }
                            this.listener.onWebImportSource(StringsKt.take(str, 80), str6, cinemaPlaylist.getChannels());
                            RtspHttpResponse rtspHttpResponseImportSource$reply = importSource$reply(linkedHashMap, z, 200, "已保存 " + cinemaPlaylist.getChannels().size() + " 个频道" + (cinemaPlaylist.getSkipped() > 0 ? "，跳过 " + cinemaPlaylist.getSkipped() + " 条" : "") + "，请在车机「网络频道」查看");
                            this.importing.set(false);
                            return rtspHttpResponseImportSource$reply;
                        }
                    } else {
                        if (iHashCode != 3143036) {
                            if (iHashCode != 3556653 || !str5.equals("text")) {
                            }
                            str2 = strTake;
                            if (StringsKt.isBlank(str2)) {
                                str2 = "手机导入的 M3U";
                            }
                            str = str2;
                            cinemaPlaylist = CinemaPlaylistReader.parse$default(CinemaPlaylistReader.INSTANCE, CinemaPlaylistReader.INSTANCE.readText(new ByteArrayInputStream(bArr)), null, 2, null);
                        } else {
                            if (!str5.equals("file")) {
                            }
                            str2 = strTake;
                            if (StringsKt.isBlank(str2)) {
                                str2 = "手机导入的 M3U";
                            }
                            str = str2;
                            cinemaPlaylist = CinemaPlaylistReader.parse$default(CinemaPlaylistReader.INSTANCE, CinemaPlaylistReader.INSTANCE.readText(new ByteArrayInputStream(bArr)), null, 2, null);
                        }
                        if (!cinemaPlaylist.fpVerifyHls()) {
                            throw new IllegalArgumentException("这是单条 HLS 播放流，请使用视频直链推送".toString());
                        }
                        if (!cinemaPlaylist.getChannels().isEmpty()) {
                            throw new IllegalArgumentException("没有可导入的 HTTP 或 HTTPS 频道".toString());
                        }
                        this.listener.onWebImportSource(StringsKt.take(str, 80), str6, cinemaPlaylist.getChannels());
                        if (cinemaPlaylist.getSkipped() > 0) {
                        }
                        RtspHttpResponse rtspHttpResponseImportSource$reply2 = importSource$reply(linkedHashMap, z, 200, "已保存 " + cinemaPlaylist.getChannels().size() + " 个频道" + (cinemaPlaylist.getSkipped() > 0 ? "，跳过 " + cinemaPlaylist.getSkipped() + " 条" : "") + "，请在车机「网络频道」查看");
                        this.importing.set(false);
                        return rtspHttpResponseImportSource$reply2;
                    }
                }
                RtspHttpResponse rtspHttpResponseImportSource$reply3 = importSource$reply(linkedHashMap, z, 400, "请选择导入方式");
                this.importing.set(false);
                return rtspHttpResponseImportSource$reply3;
            } catch (Exception e) {
                if ((e instanceof IllegalArgumentException) || (e instanceof CinemaPlaylistReader.PlaylistHttpException)) {
                    message = e.getMessage();
                } else if (e instanceof UnknownHostException) {
                    message = "车机无法解析订阅域名，请检查车机网络或用手机上传文件";
                } else {
                    message = e instanceof SocketTimeoutException ? "车机获取订阅超时，请重试" : "获取或保存源列表失败，请检查网络及文件";
                }
                if (message == null) {
                    message = "导入失败，请检查源列表";
                }
                RtspHttpResponse rtspHttpResponseImportSource$reply4 = importSource$reply(linkedHashMap, z, 400, message);
                this.importing.set(false);
                return rtspHttpResponseImportSource$reply4;
            }
        } catch (Throwable th) {
            this.importing.set(false);
            throw th;
        }
    }

    private static final RtspHttpResponse importSource$reply(LinkedHashMap<String, String> linkedHashMap, boolean z, int i, String str) {
        String str2 = i == 200 ? "OK" : "Import Failed";
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new RtspHttpResponse("HTTP/1.1", i, str2, linkedHashMap, bytes, !z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v0, types: [long] */
    /* JADX WARN: Type inference failed for: r2v11, types: [long] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.String] */
    private final RtspHttpResponse fpProcessStreamingPush(InputStream inputStream, Map<String, String> map, String str, long j) throws IOException {
        Object rtspHttpResponse;
        ?? r2;
        Throwable th;
        ?? r3 = j;
        int i = 0;
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("Content-Type", "application/json; charset=utf-8"), TuplesKt.to("Connection", "close")});
        r3 = "getBytes(...)";
        String str2 = "UTF_8";
        if (r3 <= 0 || r3 > MAX_UPLOAD_BYTES) {
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, str2);
            byte[] bytes = "{\"ok\":false,\"error\":\"invalid_size\"}".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 400, "Bad Request", linkedHashMapLinkedMapOf, bytes, false, 32, null);
        }
        String str3 = map.get("content-type");
        if (str3 == null) {
            str3 = "";
        }
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = str3.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str4 = fpDecodeFormBody(str).get("name");
        String string = str4 != null ? StringsKt.trim(str4).toString() : null;
        if (string == null) {
            string = "";
        }
        String str5 = string;
        if (str5.length() == 0) {
            str5 = "本地投屏媒体";
        }
        String strTake = StringsKt.take(new Regex("[^a-zA-Z0-9._\\-\\u4e00-\\u9fa5]").replace(str5, "_"), 64);
        if ((StringsKt.startsWith$default(lowerCase, "image/", false, 2, (Object) null) || StringsKt.endsWith(strTake, ".jpg", true) || StringsKt.endsWith(strTake, ".jpeg", true) || StringsKt.endsWith(strTake, ".png", true) || StringsKt.endsWith(strTake, ".webp", true)) && r3 <= 16777216) {
            int i2 = (int) r3;
            byte[] bArr = new byte[i2];
            while (i < i2) {
                int i3 = inputStream.read(bArr, i, i2 - i);
                if (i3 < 0) {
                    break;
                }
                i += i3;
            }
            DlnaRendererListener dlnaRendererListener = this.listener;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            dlnaRendererListener.onWebCastImage(bArrCopyOf, strTake);
            Charset charset2 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset2, str2);
            byte[] bytes2 = "{\"ok\":true,\"kind\":\"image\"}".getBytes(charset2);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes2, false, 32, null);
        }
        fpReclaimOldUploads();
        this.uploadCacheDir.mkdirs();
        String strTake2 = StringsKt.take(StringsKt.substringAfterLast(strTake, '.', "mp4"), 8);
        String str6 = StringsKt.isBlank(strTake2) ? "mp4" : strTake2;
        File file = new File(this.uploadCacheDir, "cinema_upload_" + System.currentTimeMillis() + "." + str6);
        try {
            try {
                Result.Companion companion = Result.Companion;
                DlnaMediaRenderer dlnaMediaRenderer = this;
                byte[] bArr2 = new byte[65536];
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    FileOutputStream fileOutputStream2 = fileOutputStream;
                    ?? r4 = r3;
                    while (r4 > 0) {
                        try {
                            int i4 = inputStream.read(bArr2, 0, (int) Math.min(65536, (long) r4));
                            if (i4 < 0) {
                                break;
                            }
                            fileOutputStream2.write(bArr2, 0, i4);
                            r4 -= (long) i4;
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(fileOutputStream, th);
                                throw th3;
                            }
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
                    DlnaRendererListener dlnaRendererListener2 = this.listener;
                    String string2 = file.toURI().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    dlnaRendererListener2.onDlnaSetUri(string2, strTake, true);
                    String str7 = "HTTP/1.1";
                    String str8 = "OK";
                    Charset charset3 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset3, str2);
                    byte[] bytes3 = "{\"ok\":true,\"kind\":\"video\"}".getBytes(charset3);
                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                    str2 = str2;
                    r2 = "getBytes(...)";
                    rtspHttpResponse = Result.constructor-impl(new RtspHttpResponse(str7, 200, str8, linkedHashMapLinkedMapOf, bytes3, false, 32, null));
                    Throwable th4 = Result.exceptionOrNull-impl(rtspHttpResponse);
                    if (th4 != null) {
                        try {
                            Result.Companion companion2 = Result.Companion;
                            DlnaMediaRenderer dlnaMediaRenderer2 = this;
                            Result.constructor-impl(Boolean.valueOf(file.delete()));
                        } catch (Throwable th5) {
                            Result.Companion companion3 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th5));
                        }
                        String message = th4.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        String str9 = "{\"ok\":false,\"error\":\"" + fpOpEscapeJson(message) + "\"}";
                        Charset charset4 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(charset4, str2);
                        byte[] bytes4 = str9.getBytes(charset4);
                        Intrinsics.checkNotNullExpressionValue(bytes4, (String) r2);
                        rtspHttpResponse = new RtspHttpResponse("HTTP/1.1", 500, "Error", linkedHashMapLinkedMapOf, bytes4, false, 32, null);
                    }
                    return (RtspHttpResponse) rtspHttpResponse;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                Result.Companion companion4 = Result.Companion;
                rtspHttpResponse = Result.constructor-impl(ResultKt.createFailure(th));
                r2 = r3;
            }
        } catch (Throwable th8) {
            th = th8;
            r3 = "getBytes(...)";
            str2 = str2;
            Result.Companion companion5 = Result.Companion;
            rtspHttpResponse = Result.constructor-impl(ResultKt.createFailure(th));
            r2 = r3;
        }
    }

    static /* synthetic */ RtspHttpResponse handleAvTransportSoap$default(DlnaMediaRenderer dlnaMediaRenderer, String str, String str2, LinkedHashMap linkedHashMap, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return dlnaMediaRenderer.fpProcessAvLinkSoap(str, str2, linkedHashMap, z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:112:0x0302  */
    /* JADX WARN: Code duplicated, block: B:78:0x024d A[PHI: r5
      0x024d: PHI (r5v1 java.lang.String) = 
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v0 java.lang.String)
      (r5v7 java.lang.String)
      (r5v0 java.lang.String)
      (r5v10 java.lang.String)
      (r5v0 java.lang.String)
      (r5v12 java.lang.String)
      (r5v0 java.lang.String)
      (r5v13 java.lang.String)
     binds: [B:20:0x0088, B:80:0x0257, B:83:0x026c, B:75:0x0237, B:77:0x023a, B:68:0x0219, B:73:0x0227, B:64:0x020a, B:66:0x020d, B:43:0x0152, B:60:0x018e, B:39:0x0141, B:41:0x0145, B:35:0x0133, B:37:0x0137, B:31:0x00dc, B:33:0x00e0, B:27:0x00a1, B:29:0x00a5, B:23:0x0093, B:25:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RtspHttpResponse fpProcessAvLinkSoap(String str, String str2, LinkedHashMap<String, String> linkedHashMap, boolean z) {
        String str3;
        Object next;
        String str4 = "";
        String strSubstringAfter = StringsKt.substringAfter(StringsKt.trim(StringsKt.trim(str).toString(), new char[]{'\"', '\''}), '#', "");
        if (StringsKt.isBlank(strSubstringAfter)) {
            Iterator it = SequencesKt.map(Regex.findAll$default(new Regex("<(?:[A-Za-z0-9_.-]+:)?([A-Za-z0-9_]+)(?:\\s[^>]*)?>"), str2, 0, 2, (Object) null), new Function1() { // from class: com.zcplay.ext.cinema.DlnaMediaRenderer$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return DlnaMediaRenderer.handleAvTransportSoap$lambda$44$lambda$42((MatchResult) obj);
                }
            }).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str5 = (String) next;
                if (!StringsKt.equals(str5, "Envelope", true) && !StringsKt.equals(str5, "Header", true) && !StringsKt.equals(str5, "Body", true)) {
                    break;
                }
            }
            String str6 = (String) next;
            strSubstringAfter = str6 == null ? "" : str6;
        }
        String str7 = strSubstringAfter;
        String str8 = "DLNA 投屏视频";
        switch (str7.hashCode()) {
            case -2000126948:
                if (str7.equals("GetMediaInfo")) {
                    DlnaPlaybackSnapshot dlnaPlaybackSnapshotQueryDlnaSnapshot = this.listener.queryDlnaSnapshot();
                    Companion companion = INSTANCE;
                    str4 = "<NrTracks>1</NrTracks><MediaDuration>" + companion.fpShapeHhMmSs(dlnaPlaybackSnapshotQueryDlnaSnapshot.getDurationMs()) + "</MediaDuration><CurrentURI>" + companion.fpOpEscapeXml(dlnaPlaybackSnapshotQueryDlnaSnapshot.fpFetchActiveUrl()) + "</CurrentURI><CurrentURIMetaData></CurrentURIMetaData><NextURI></NextURI><NextURIMetaData></NextURIMetaData><PlayMedium>NETWORK</PlayMedium><RecordMedium>NOT_IMPLEMENTED</RecordMedium><WriteStatus>NOT_IMPLEMENTED</WriteStatus>";
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                byte[] bytes = strFpWrapSoapResp.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes, !z);
            case -618096170:
                if (str7.equals("GetTransportSettings")) {
                    str4 = "<PlayMode>NORMAL</PlayMode><RecQualityMode>NOT_IMPLEMENTED</RecQualityMode>";
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp2 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset2 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset2, "UTF_8");
                byte[] bytes2 = strFpWrapSoapResp2.getBytes(charset2);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes2, !z);
            case -94215187:
                if (str7.equals("SetNextAVTransportURI")) {
                    Companion companion2 = INSTANCE;
                    String strFpPeelDlnaMediaUrl = companion2.fpPeelDlnaMediaUrl(str2, "NextURI", "NextURIMetaData");
                    if (!StringsKt.isBlank(strFpPeelDlnaMediaUrl)) {
                        if (Intrinsics.areEqual(this.listener.queryDlnaSnapshot().getState(), "STOPPED")) {
                            String strFpPeelXmlTag = companion2.fpPeelXmlTag(str2, "NextURIMetaData");
                            if (strFpPeelXmlTag == null) {
                                strFpPeelXmlTag = "";
                            }
                            String strFpPeelXmlTag2 = companion2.fpPeelXmlTag(strFpPeelXmlTag, "title");
                            if (strFpPeelXmlTag2 == null) {
                                strFpPeelXmlTag2 = companion2.fpPeelXmlTag(companion2.fpOpUnescapeXml(strFpPeelXmlTag), "title");
                            }
                            DlnaRendererListener dlnaRendererListener = this.listener;
                            if (strFpPeelXmlTag2 != null) {
                                if (StringsKt.isBlank(strFpPeelXmlTag2)) {
                                    strFpPeelXmlTag2 = null;
                                }
                                if (strFpPeelXmlTag2 != null) {
                                    str8 = strFpPeelXmlTag2;
                                }
                            }
                            dlnaRendererListener.onDlnaSetUri(strFpPeelDlnaMediaUrl, str8, false);
                        }
                    }
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp3 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset3 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset3, "UTF_8");
                byte[] bytes3 = strFpWrapSoapResp3.getBytes(charset3);
                Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes3, !z);
            case 2490196:
                if (str7.equals("Play")) {
                    this.listener.onDlnaPlayWithSpeed(CinemaPlaybackSpeed.INSTANCE.fpDecodeDlnaVel(INSTANCE.fpPeelXmlTag(str2, "Speed")));
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp4 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset4 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset4, "UTF_8");
                byte[] bytes4 = strFpWrapSoapResp4.getBytes(charset4);
                Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes4, !z);
            case 2572952:
                if (str7.equals("Seek")) {
                    Companion companion3 = INSTANCE;
                    String strFpPeelXmlTag3 = companion3.fpPeelXmlTag(str2, "Target");
                    if (strFpPeelXmlTag3 == null) {
                        strFpPeelXmlTag3 = "";
                    }
                    this.listener.onDlnaSeek(companion3.fpDecodeHhMmSsToMs(strFpPeelXmlTag3));
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp5 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset5 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset5, "UTF_8");
                byte[] bytes5 = strFpWrapSoapResp5.getBytes(charset5);
                Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes5, !z);
            case 2587682:
                if (str7.equals("Stop")) {
                    this.listener.onDlnaStop();
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp6 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset6 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset6, "UTF_8");
                byte[] bytes6 = strFpWrapSoapResp6.getBytes(charset6);
                Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes6, !z);
            case 42267418:
                if (str7.equals("SetAVTransportURI")) {
                    Companion companion4 = INSTANCE;
                    String strFpPeelDlnaMediaUrl2 = companion4.fpPeelDlnaMediaUrl(str2, "CurrentURI", "CurrentURIMetaData");
                    String strFpPeelXmlTag4 = companion4.fpPeelXmlTag(str2, "CurrentURIMetaData");
                    if (strFpPeelXmlTag4 == null) {
                        strFpPeelXmlTag4 = "";
                    }
                    String strFpPeelXmlTag5 = companion4.fpPeelXmlTag(strFpPeelXmlTag4, "title");
                    if (strFpPeelXmlTag5 == null) {
                        strFpPeelXmlTag5 = companion4.fpPeelXmlTag(companion4.fpOpUnescapeXml(strFpPeelXmlTag4), "title");
                    }
                    if (strFpPeelXmlTag5 != null) {
                        String str9 = StringsKt.isBlank(strFpPeelXmlTag5) ? null : strFpPeelXmlTag5;
                        if (str9 != null) {
                            str8 = str9;
                        }
                    }
                    if (StringsKt.isBlank(strFpPeelDlnaMediaUrl2)) {
                        this.onLog.invoke("DLNA SetAVTransportURI rejected: empty CurrentURI (bodyLen=" + str2.length() + ")");
                        linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                        String strFpOpWrapSoapFault = fpOpWrapSoapFault(716, "Resource not found");
                        Charset charset7 = StandardCharsets.UTF_8;
                        Intrinsics.checkNotNullExpressionValue(charset7, "UTF_8");
                        byte[] bytes7 = strFpOpWrapSoapFault.getBytes(charset7);
                        Intrinsics.checkNotNullExpressionValue(bytes7, "getBytes(...)");
                        return new RtspHttpResponse("HTTP/1.1", 500, "Internal Server Error", linkedHashMap, bytes7, !z);
                    }
                    this.onLog.invoke("DLNA SetAVTransportURI title='" + str8 + "' uri='" + StringsKt.take(strFpPeelDlnaMediaUrl2, 180) + "'");
                    this.listener.onDlnaSetUri(strFpPeelDlnaMediaUrl2, str8, true);
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp7 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset8, "UTF_8");
                byte[] bytes8 = strFpWrapSoapResp7.getBytes(charset8);
                Intrinsics.checkNotNullExpressionValue(bytes8, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes8, !z);
            case 76887510:
                if (str7.equals("Pause")) {
                    this.listener.onDlnaPause();
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp8 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset9 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset9, "UTF_8");
                byte[] bytes9 = strFpWrapSoapResp8.getBytes(charset9);
                Intrinsics.checkNotNullExpressionValue(bytes9, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes9, !z);
            case 336618242:
                if (str7.equals("GetDeviceCapabilities")) {
                    str4 = "<PlayMedia>NETWORK</PlayMedia><RecMedia>NOT_IMPLEMENTED</RecMedia><RecQualityModes>NOT_IMPLEMENTED</RecQualityModes>";
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp9 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset10 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset10, "UTF_8");
                byte[] bytes10 = strFpWrapSoapResp9.getBytes(charset10);
                Intrinsics.checkNotNullExpressionValue(bytes10, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes10, !z);
            case 663224269:
                if (str7.equals("GetPositionInfo")) {
                    DlnaPlaybackSnapshot dlnaPlaybackSnapshotQueryDlnaSnapshot2 = this.listener.queryDlnaSnapshot();
                    Companion companion5 = INSTANCE;
                    String strFpShapeHhMmSs = companion5.fpShapeHhMmSs(dlnaPlaybackSnapshotQueryDlnaSnapshot2.getDurationMs());
                    String strFpShapeHhMmSs2 = companion5.fpShapeHhMmSs(dlnaPlaybackSnapshotQueryDlnaSnapshot2.getPositionMs());
                    str4 = "<Track>1</Track><TrackDuration>" + strFpShapeHhMmSs + "</TrackDuration><TrackMetaData></TrackMetaData><TrackURI>" + companion5.fpOpEscapeXml(dlnaPlaybackSnapshotQueryDlnaSnapshot2.fpFetchActiveUrl()) + "</TrackURI><RelTime>" + strFpShapeHhMmSs2 + "</RelTime><AbsTime>" + strFpShapeHhMmSs2 + "</AbsTime><RelCount>2147483647</RelCount><AbsCount>2147483647</AbsCount>";
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp10 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset11 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset11, "UTF_8");
                byte[] bytes11 = strFpWrapSoapResp10.getBytes(charset11);
                Intrinsics.checkNotNullExpressionValue(bytes11, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes11, !z);
            case 871896033:
                if (str7.equals("GetTransportInfo")) {
                    DlnaPlaybackSnapshot dlnaPlaybackSnapshotQueryDlnaSnapshot3 = this.listener.queryDlnaSnapshot();
                    str4 = "<CurrentTransportState>" + dlnaPlaybackSnapshotQueryDlnaSnapshot3.getState() + "</CurrentTransportState><CurrentTransportStatus>OK</CurrentTransportStatus><CurrentSpeed>" + CinemaPlaybackSpeed.INSTANCE.fpShapeDlnaVel(dlnaPlaybackSnapshotQueryDlnaSnapshot3.getPlaybackSpeed()) + "</CurrentSpeed>";
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp11 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset12 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset12, "UTF_8");
                byte[] bytes12 = strFpWrapSoapResp11.getBytes(charset12);
                Intrinsics.checkNotNullExpressionValue(bytes12, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes12, !z);
            case 2135436567:
                if (str7.equals("GetCurrentTransportActions")) {
                    str4 = "<Actions>Play,Stop,Pause,Seek</Actions>";
                }
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp12 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset13 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset13, "UTF_8");
                byte[] bytes13 = strFpWrapSoapResp12.getBytes(charset13);
                Intrinsics.checkNotNullExpressionValue(bytes13, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes13, !z);
            default:
                str3 = str7;
                if (StringsKt.isBlank(str3)) {
                    str3 = "Action";
                }
                String strFpWrapSoapResp13 = fpWrapSoapResp("urn:schemas-upnp-org:service:AVTransport:1", str3, str4);
                linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
                Charset charset14 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset14, "UTF_8");
                byte[] bytes14 = strFpWrapSoapResp13.getBytes(charset14);
                Intrinsics.checkNotNullExpressionValue(bytes14, "getBytes(...)");
                return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes14, !z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String handleAvTransportSoap$lambda$44$lambda$42(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        return (String) matchResult.getGroupValues().get(1);
    }

    static /* synthetic */ RtspHttpResponse handleRenderingControlSoap$default(DlnaMediaRenderer dlnaMediaRenderer, String str, String str2, LinkedHashMap linkedHashMap, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return dlnaMediaRenderer.fpProcessRenderingControlSoap(str, str2, linkedHashMap, z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final RtspHttpResponse fpProcessRenderingControlSoap(String str, String str2, LinkedHashMap<String, String> linkedHashMap, boolean z) {
        Integer intOrNull;
        String str3 = "";
        String strSubstringAfter = StringsKt.substringAfter(StringsKt.trim(StringsKt.trim(str).toString(), new char[]{'\"', '\''}), '#', "");
        switch (strSubstringAfter.hashCode()) {
            case -1620484612:
                if (strSubstringAfter.equals("SetVolume")) {
                    String strFpPeelXmlTag = INSTANCE.fpPeelXmlTag(str2, "DesiredVolume");
                    int iCoerceIn = 100;
                    if (strFpPeelXmlTag != null && (intOrNull = StringsKt.toIntOrNull(strFpPeelXmlTag)) != null) {
                        iCoerceIn = RangesKt.coerceIn(intOrNull.intValue(), 0, 100);
                    }
                    this.listener.onDlnaSetVolume(iCoerceIn);
                }
                break;
            case -1405867536:
                if (strSubstringAfter.equals("GetVolume")) {
                    str3 = "<CurrentVolume>" + this.listener.queryDlnaSnapshot().fpFetchGainPercent() + "</CurrentVolume>";
                }
                break;
            case -645523077:
                if (strSubstringAfter.equals("SetMute")) {
                    String strFpPeelXmlTag2 = INSTANCE.fpPeelXmlTag(str2, "DesiredMute");
                    String string = strFpPeelXmlTag2 != null ? StringsKt.trim(strFpPeelXmlTag2).toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    this.listener.onDlnaSetMute(Intrinsics.areEqual(string, "1") || StringsKt.equals(string, "true", true));
                }
                break;
            case 1589334639:
                if (strSubstringAfter.equals("GetMute")) {
                    str3 = "<CurrentMute>" + (this.listener.queryDlnaSnapshot().fpFetchMuted() ? 1 : 0) + "</CurrentMute>";
                }
                break;
            case 1661647574:
                if (strSubstringAfter.equals("ListPresets")) {
                    str3 = "<CurrentPresetNameList>FactoryDefaults</CurrentPresetNameList>";
                }
                break;
        }
        String str4 = strSubstringAfter;
        if (StringsKt.isBlank(str4)) {
            str4 = "Action";
        }
        String strFpWrapSoapResp = fpWrapSoapResp("urn:schemas-upnp-org:service:RenderingControl:1", str4, str3);
        linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = strFpWrapSoapResp.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes, !z);
    }

    static /* synthetic */ RtspHttpResponse handleConnectionManagerSoap$default(DlnaMediaRenderer dlnaMediaRenderer, String str, LinkedHashMap linkedHashMap, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return dlnaMediaRenderer.fpProcessConnMgrSoap(str, linkedHashMap, z);
    }

    private final RtspHttpResponse fpProcessConnMgrSoap(String str, LinkedHashMap<String, String> linkedHashMap, boolean z) {
        String str2 = "";
        String strSubstringAfter = StringsKt.substringAfter(StringsKt.trim(StringsKt.trim(str).toString(), new char[]{'\"', '\''}), '#', "");
        int iHashCode = strSubstringAfter.hashCode();
        if (iHashCode != -310136593) {
            if (iHashCode != 790209980) {
                if (iHashCode == 1929656951 && strSubstringAfter.equals("GetCurrentConnectionIDs")) {
                    str2 = "<ConnectionIDs>0</ConnectionIDs>";
                }
            } else if (strSubstringAfter.equals("GetProtocolInfo")) {
                str2 = "<Source></Source><Sink>http-get:*:video/*:*,http-get:*:audio/*:*,http-get:*:image/*:*,http-get:*:application/vnd.apple.mpegurl:*,http-get:*:application/x-mpegURL:*,http-get:*:*:*</Sink>";
            }
        } else if (strSubstringAfter.equals("GetCurrentConnectionInfo")) {
            str2 = "<RcsID>0</RcsID><AVTransportID>0</AVTransportID><ProtocolInfo></ProtocolInfo><PeerConnectionManager></PeerConnectionManager><PeerConnectionID>-1</PeerConnectionID><Direction>Input</Direction><Status>OK</Status>";
        }
        String str3 = strSubstringAfter;
        if (StringsKt.isBlank(str3)) {
            str3 = "Action";
        }
        String strFpWrapSoapResp = fpWrapSoapResp("urn:schemas-upnp-org:service:ConnectionManager:1", str3, str2);
        linkedHashMap.put("Content-Type", "text/xml; charset=utf-8");
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] bytes = strFpWrapSoapResp.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMap, bytes, !z);
    }

    private final String fpWrapSoapResp(String str, String str2, String str3) {
        return "<?xml version=\"1.0\" encoding=\"utf-8\"?><s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\"><s:Body><u:" + str2 + "Response xmlns:u=\"" + str + "\">" + str3 + "</u:" + str2 + "Response></s:Body></s:Envelope>";
    }

    private final String fpOpWrapSoapFault(int i, String str) {
        return "<?xml version=\"1.0\" encoding=\"utf-8\"?><s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\"><s:Body><s:Fault><faultcode>s:Client</faultcode><faultstring>UPnPError</faultstring><detail><UPnPError xmlns=\"urn:schemas-upnp-org:control-1-0\"><errorCode>" + i + "</errorCode><errorDescription>" + INSTANCE.fpOpEscapeXml(str) + "</errorDescription></UPnPError></detail></s:Fault></s:Body></s:Envelope>";
    }

    private final String fpComposeNodeXml() {
        return "<?xml version=\"1.0\" encoding=\"utf-8\"?>\n<root xmlns=\"urn:schemas-upnp-org:device-1-0\">\n  <specVersion><major>1</major><minor>0</minor></specVersion>\n  <device>\n    <deviceType>urn:schemas-upnp-org:device:MediaRenderer:1</deviceType>\n    <friendlyName>" + INSTANCE.fpOpEscapeXml((String) this.deviceNameProvider.invoke()) + "</friendlyName>\n    <manufacturer>ZCarPlay</manufacturer>\n    <modelName>ZCarPlay AirPlay Cinema</modelName>\n    <modelNumber>1.0</modelNumber>\n    <UDN>" + this.udn + "</UDN>\n    <serviceList>\n      <service>\n        <serviceType>urn:schemas-upnp-org:service:AVTransport:1</serviceType>\n        <serviceId>urn:upnp-org:serviceId:AVTransport</serviceId>\n        <SCPDURL>/scpd/avt.xml</SCPDURL>\n        <controlURL>/ctrl/avt</controlURL>\n        <eventSubURL>/evt/avt</eventSubURL>\n      </service>\n      <service>\n        <serviceType>urn:schemas-upnp-org:service:RenderingControl:1</serviceType>\n        <serviceId>urn:upnp-org:serviceId:RenderingControl</serviceId>\n        <SCPDURL>/scpd/rc.xml</SCPDURL>\n        <controlURL>/ctrl/rc</controlURL>\n        <eventSubURL>/evt/rc</eventSubURL>\n      </service>\n      <service>\n        <serviceType>urn:schemas-upnp-org:service:ConnectionManager:1</serviceType>\n        <serviceId>urn:upnp-org:serviceId:ConnectionManager</serviceId>\n        <SCPDURL>/scpd/cm.xml</SCPDURL>\n        <controlURL>/ctrl/cm</controlURL>\n        <eventSubURL>/evt/cm</eventSubURL>\n      </service>\n    </serviceList>\n  </device>\n</root>";
    }

    private final String fpComposeWebMirrorHtml() {
        String strFpOpEscapeXml = INSTANCE.fpOpEscapeXml((String) this.deviceNameProvider.invoke());
        return "<!doctype html>\n<html lang=\"zh-CN\">\n<head>\n<meta charset=\"utf-8\"/>\n<meta name=\"viewport\" content=\"width=device-width,initial-scale=1,maximum-scale=1\"/>\n<title>" + strFpOpEscapeXml + " · 扫码直投</title>\n<style>\nbody{margin:0;background:linear-gradient(135deg,#151719,#0f1318,#11151b);color:#eef3f9;font-family:-apple-system,BlinkMacSystemFont,\"Segoe UI\",sans-serif;padding:20px;min-height:100vh}\n.card{background:linear-gradient(180deg,rgba(28,34,43,.86),rgba(21,26,34,.86));border:1px solid rgba(212,227,244,.14);border-radius:20px;padding:18px;margin-bottom:16px}\nh1{font-size:20px;margin:0 0 6px;display:flex;align-items:center;gap:8px}\nh1::before{content:\"\";display:inline-block;width:3px;height:18px;border-radius:2px;background:linear-gradient(180deg,#d6b18a,#9c7b59)}\n.sub{color:#a3afbd;font-size:13px;margin:0 0 12px}\ntextarea,input[type=text],input[type=file],select{width:100%;box-sizing:border-box;padding:12px;border-radius:12px;border:1px solid rgba(212,227,244,.18);background:rgba(10,14,19,.55);color:#eef3f9;font-size:15px;margin-bottom:10px}\nbutton{width:100%;padding:13px;border:1px solid rgba(255,226,191,.35);border-radius:14px;background:linear-gradient(135deg,#f0c99f,#e6b080,#dba06e);color:#3b2d23;font-size:15px;font-weight:700;cursor:pointer}\n.grid{display:grid;grid-template-columns:1fr 1fr 1fr;gap:10px}\n.speed-grid{display:grid;grid-template-columns:repeat(4,1fr);gap:8px;margin-top:8px}\n.btn2{background:linear-gradient(180deg,rgba(42,50,61,.85),rgba(33,40,50,.85));color:#eef3f9;border:1px solid rgba(212,227,244,.15);font-weight:600}\n.btn2.active{background:linear-gradient(135deg,#f0c99f,#e6b080,#dba06e);color:#3b2d23;border-color:rgba(255,226,191,.45);font-weight:700}\n#sourceCard [hidden]{display:none}\n#sourceCard textarea{resize:vertical;font:16px/1.45 monospace}\n#sourceCard input,#sourceCard select{font-size:16px}\n#sourceCard button:disabled{opacity:.55}\n#sourceMsg{overflow-wrap:anywhere}\n.msg{margin-top:10px;font-size:13px;color:#b0cabb;min-height:18px}\n</style>\n</head>\n<body>\n<div class=\"card\">\n  <h1>" + strFpOpEscapeXml + "</h1>\n  <p class=\"sub\">无线影院扫码直投 · 支持本地视频/照片与直链播放</p>\n  <input id=\"fileInput\" type=\"file\" accept=\"video/*,image/*\"/>\n  <button onclick=\"uploadFile()\">直投本地视频 / 照片</button>\n  <div id=\"upMsg\" class=\"msg\"></div>\n</div>\n<div class=\"card\">\n  <label for=\"urlInput\" class=\"sub\" style=\"display:block\">视频直链 · 播放单条视频或直播流</label>\n  <input id=\"urlInput\" type=\"text\" placeholder=\"粘贴 MP4 / M3U8 直播或视频链接\"/>\n  <button onclick=\"castUrl()\">推送视频链接到车屏</button>\n  <div id=\"urlMsg\" class=\"msg\"></div>\n</div>\n<div class=\"card\" id=\"sourceCard\">\n  <h1>导入频道源</h1>\n  <p class=\"sub\">保存到车机「网络频道」，不会打断播放。列表最大 2 MB。</p>\n  <select id=\"sourceKind\" aria-label=\"导入方式\" onchange=\"chooseSourceKind()\">\n    <option value=\"url\">订阅链接</option>\n    <option value=\"file\">手机文件</option>\n    <option value=\"text\">粘贴 M3U 内容</option>\n  </select>\n  <input id=\"sourceName\" type=\"text\" placeholder=\"源名称（选填）\" maxlength=\"80\" aria-label=\"源名称\"/>\n  <input id=\"sourceUrl\" type=\"text\" inputmode=\"url\" placeholder=\"粘贴 M3U 订阅链接\" autocorrect=\"off\" autocapitalize=\"none\" spellcheck=\"false\"/>\n  <input id=\"sourceFile\" type=\"file\" aria-label=\"选择手机上的 M3U 文件\" hidden/>\n  <textarea id=\"sourceText\" rows=\"5\" placeholder=\"#EXTM3U\" autocorrect=\"off\" autocapitalize=\"none\" spellcheck=\"false\" hidden></textarea>\n  <button id=\"sourceSubmit\" onclick=\"importSource()\">导入到车机</button>\n  <div id=\"sourceMsg\" class=\"msg\" role=\"status\" aria-live=\"polite\"></div>\n</div>\n<div class=\"card\">\n  <div class=\"grid\">\n    <button class=\"btn2\" onclick=\"ctrl('play')\">播放</button>\n    <button class=\"btn2\" onclick=\"ctrl('pause')\">暂停</button>\n    <button class=\"btn2\" onclick=\"ctrl('stop')\">停止</button>\n    <button class=\"btn2\" onclick=\"ctrl('seek_delta',-15)\">快退15s</button>\n    <button class=\"btn2\" onclick=\"ctrl('seek_delta',15)\">快进15s</button>\n    <button class=\"btn2\" onclick=\"ctrl('toggle_surround')\">7.1.4音效</button>\n  </div>\n  <div class=\"sub\" style=\"margin-top:14px;margin-bottom:4px\" id=\"speedLabel\">播放倍速 · 1.0×（仅点播视频可用）</div>\n  <div class=\"speed-grid\" id=\"speedRow\">\n    <button class=\"btn2\" data-speed=\"0.5\" onclick=\"setSpeed(0.5)\">0.5×</button>\n    <button class=\"btn2\" data-speed=\"0.75\" onclick=\"setSpeed(0.75)\">0.75×</button>\n    <button class=\"btn2 active\" data-speed=\"1\" onclick=\"setSpeed(1)\">1.0×</button>\n    <button class=\"btn2\" data-speed=\"1.25\" onclick=\"setSpeed(1.25)\">1.25×</button>\n    <button class=\"btn2\" data-speed=\"1.5\" onclick=\"setSpeed(1.5)\">1.5×</button>\n    <button class=\"btn2\" data-speed=\"1.75\" onclick=\"setSpeed(1.75)\">1.75×</button>\n    <button class=\"btn2\" data-speed=\"2\" onclick=\"setSpeed(2)\">2.0×</button>\n    <button class=\"btn2\" data-speed=\"3\" onclick=\"setSpeed(3)\">3.0×</button>\n  </div>\n  <div id=\"speedMsg\" class=\"msg\" aria-live=\"polite\"></div>\n  <label for=\"displaySelect\" class=\"sub\" style=\"display:block;margin-top:14px\">播放屏幕</label>\n  <select id=\"displaySelect\" aria-label=\"播放屏幕\" disabled></select>\n  <button id=\"displayButton\" class=\"btn2\" onclick=\"switchDisplay()\" disabled>切换到所选屏幕</button>\n  <div id=\"displayMsg\" class=\"msg\" aria-live=\"polite\"></div>\n</div>\n<div class=\"card\">\n  <p class=\"sub\" id=\"apDiagInfo\">AirPlay 镜像通道状态读取中...</p>\n  <button class=\"btn2\" onclick=\"testAirPlayPort()\">检测 AirPlay 端口连通性</button>\n  <div id=\"apDiagMsg\" class=\"msg\"></div>\n</div>\n<script>\nconst sourceEl=id=>document.getElementById('source'+id);\nfunction chooseSourceKind(){\n  const kind=sourceEl('Kind').value;\n  ['Url','File','Text'].forEach(key=>{sourceEl(key).hidden=key.toLowerCase()!==kind;});\n  sourceEl('Msg').textContent='';\n}\nasync function importSource(){\n  const msg=sourceEl('Msg'), btn=sourceEl('Submit'), kind=sourceEl('Kind').value;\n  if(btn.disabled)return;\n  const token=new URLSearchParams(location.hash.slice(1)).get('import');\n  if(!token){msg.textContent='请重新扫描车机二维码后导入';return;}\n  const file=sourceEl('File').files[0];\n  const body=kind==='file'?file:sourceEl(kind==='url'?'Url':'Text').value.trim();\n  if(!body){msg.textContent=kind==='file'?'请选择手机上的 M3U 文件':'请输入订阅链接或 M3U 内容';return;}\n  if((kind==='file'?body.size:new Blob([body]).size)>2097152){msg.textContent='源列表最大支持 2 MB';return;}\n  const name=sourceEl('Name').value.trim()||(kind==='file'?file.name:'');\n  btn.disabled=true;sourceEl('Kind').disabled=true;\n  msg.textContent=kind==='url'?'车机正在获取订阅…':'正在导入…';\n  try{\n    const r=await fetch('/cast/sources',{method:'POST',body,headers:{\n      'Content-Type':'application/octet-stream','X-Cinema-Import':token,\n      'X-Source-Kind':kind,'X-Source-Name':encodeURIComponent(name.slice(0,80))\n    }});\n    msg.textContent=(await r.text())||(r.ok?'导入成功':'导入失败，请检查文件和网络');\n    if(r.ok){sourceEl('Name').value='';sourceEl(kind==='file'?'File':kind==='url'?'Url':'Text').value='';}\n  }catch(_){msg.textContent='未收到车机回复，请检查网络并确认车机是否已保存';}\n  finally{btn.disabled=false;sourceEl('Kind').disabled=false;}\n}\nlet apPortCache=0;\nasync function loadDiag(){\n  try{\n    const r=await fetch('/cast/status');\n    const d=await r.json();\n    apPortCache=d.airplayPort||0;\n    const el=document.getElementById('apDiagInfo');\n    el.textContent='AirPlay 端口：'+(d.airplayListening?(d.airplayPort+' 监听中'):'未监听')+' · 广播：'+(d.mdnsStatus||'未就绪')+' · 连接数：'+(d.airplayConnections||0)+(d.handshakeHint?' · '+d.handshakeHint:'');\n    syncSpeedUi(d.speed||1,!!d.canAdjustSpeed);\n  }catch(_){}\n}\nfunction syncSpeedUi(speed,enabled){\n  const lbl=document.getElementById('speedLabel');\n  const txt=Number(speed).toFixed(2).replace(/0+$/,'').replace(/\\.$/,'');\n  lbl.textContent='播放倍速 · '+(txt.includes('.')?txt:(txt+'.0'))+'×'+(enabled?'':'（当前仅点播视频可调）');\n  for(const b of document.querySelectorAll('#speedRow button')){\n    const v=parseFloat(b.dataset.speed||'1');\n    b.classList.toggle('active',Math.abs(v-speed)<0.02);\n  }\n}\nasync function setSpeed(v){\n  const m=document.getElementById('speedMsg');\n  try{\n    const r=await fetch('/cast/control',{method:'POST',headers:{'Content-Type':'application/x-www-form-urlencoded'},body:'cmd=set_speed&speed='+encodeURIComponent(String(v))});\n    if(r.ok){\n      syncSpeedUi(v,true);\n      m.textContent='已切换至 '+v+'× 倍速';\n    }else{\n      m.textContent='仅点播视频播放中可调整倍速';\n    }\n  }catch(_){m.textContent='发送失败，请检查与车机的连接';}\n}\nasync function testAirPlayPort(){\n  const m=document.getElementById('apDiagMsg');\n  if(!apPortCache){await loadDiag();}\n  if(!apPortCache){m.textContent='车机 AirPlay 端口未就绪，请在车屏点击「刷新广播」';return;}\n  m.textContent='正在检测 '+location.hostname+':'+apPortCache+' ...';\n  try{\n    const r=await fetch('http://'+location.hostname+':'+apPortCache+'/zcplay-ping',{mode:'cors'});\n    if(r.ok){\n      m.textContent='端口 '+apPortCache+' 局域网直连畅通！若本机正连着 CarPlay，iOS 会限制同机屏幕镜像，可用副驾手机镜像或先断开 CarPlay。';\n    }else{\n      m.textContent='端口返回异常 ('+r.status+')';\n    }\n  }catch(_){\n    m.textContent='手机无法直连车机 '+apPortCache+' 端口，请检查是否开启 VPN 或路由器 AP 隔离';\n  }\n}\nloadDiag();\nloadDisplays();\nasync function loadDisplays(){\n  const menu=document.getElementById('displaySelect');\n  const button=document.getElementById('displayButton');\n  const message=document.getElementById('displayMsg');\n  try {\n    const r=await fetch('/cast/displays',{cache:'no-store'});\n    if(!r.ok) throw new Error();\n    const data=await r.json();\n    menu.replaceChildren();\n    for(const d of data.displays) {\n      const option=document.createElement('option');\n      option.value=String(d.id);\n      option.textContent=d.label+(d.id===data.active?' · 当前':'');\n      option.selected=d.id===data.active;\n      menu.appendChild(option);\n    }\n    menu.disabled=button.disabled=data.displays.length===0;\n    if(menu.disabled) message.textContent='暂未检测到可用屏幕';\n  } catch(_) {\n    menu.disabled=button.disabled=true;\n    message.textContent='无法获取屏幕列表，请刷新网页';\n  }\n}\nasync function switchDisplay(){\n  const menu=document.getElementById('displaySelect');\n  const message=document.getElementById('displayMsg');\n  if(menu.value==='') return;\n  try {\n    const r=await fetch('/cast/control',{method:'POST',headers:{'Content-Type':'application/x-www-form-urlencoded'},\n      body:'cmd=switch_display&display='+encodeURIComponent(menu.value)});\n    message.textContent=r.ok?'已提交切屏请求':'该屏幕不可用，请重新选择';\n    setTimeout(loadDisplays,1450);\n  } catch(_) {\n    message.textContent='发送失败，请检查与车机的连接';\n  }\n}\nasync function castUrl(){\n  const u=document.getElementById('urlInput').value.trim();\n  const m=document.getElementById('urlMsg');\n  if(!u){m.textContent='请输入有效链接';return;}\n  m.textContent='推送中...';\n  const r=await fetch('/cast/url',{method:'POST',headers:{'Content-Type':'application/x-www-form-urlencoded'},body:'url='+encodeURIComponent(u)});\n  m.textContent=r.ok?'已推送至车屏开始播放':'链接无效，请检查 http/https 地址';\n}\nfunction uploadFile(){\n  const f=document.getElementById('fileInput').files[0];\n  const m=document.getElementById('upMsg');\n  if(!f){m.textContent='请先选择一个视频或照片';return;}\n  const xhr=new XMLHttpRequest();\n  xhr.open('POST','/cast/upload?name='+encodeURIComponent(f.name),true);\n  xhr.setRequestHeader('Content-Type',f.type||'application/octet-stream');\n  xhr.upload.onprogress=e=>{if(e.lengthComputable){m.textContent='传输中 '+Math.round(e.loaded*100/e.total)+'%';}};\n  xhr.onload=()=>{m.textContent=xhr.status===200?'传输完成，已在车屏播放':'传输失败 ('+xhr.status+')';};\n  xhr.onerror=()=>{m.textContent='传输中断，请确认与车机在同一 Wi-Fi';};\n  xhr.send(f);\n}\nasync function ctrl(cmd,delta){\n  let body='cmd='+encodeURIComponent(cmd);\n  if(delta!==undefined) body+='&delta='+delta;\n  await fetch('/cast/control',{method:'POST',headers:{'Content-Type':'application/x-www-form-urlencoded'},body});\n}\n</script>\n</body>\n</html>";
    }

    private final Map<String, String> fpDecodeFormBody(String str) {
        Object obj;
        Object obj2;
        String str2 = str;
        if (StringsKt.isBlank(str2)) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str3 : StringsKt.split$default(str2, new char[]{'&'}, false, 0, 6, (Object) null)) {
            int iIndexOf$default = StringsKt.indexOf$default(str3, '=', 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                try {
                    Result.Companion companion = Result.Companion;
                    DlnaMediaRenderer dlnaMediaRenderer = this;
                    String strSubstring = str3.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    obj = Result.constructor-impl(URLDecoder.decode(strSubstring, "UTF-8"));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                String strSubstring2 = str3.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                if (Result.isFailure-impl(obj)) {
                    obj = strSubstring2;
                }
                String str4 = (String) obj;
                try {
                    Result.Companion companion3 = Result.Companion;
                    DlnaMediaRenderer dlnaMediaRenderer2 = this;
                    String strSubstring3 = str3.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    obj2 = Result.constructor-impl(URLDecoder.decode(strSubstring3, "UTF-8"));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                String strSubstring4 = str3.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                if (Result.isFailure-impl(obj2)) {
                    obj2 = strSubstring4;
                }
                linkedHashMap.put(str4, (String) obj2);
            }
        }
        return linkedHashMap;
    }

    private final String fpOpEscapeJson(String str) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "\\", "\\\\", false, 4, (Object) null), "\"", "\\\"", false, 4, (Object) null), "\n", " ", false, 4, (Object) null), "\r", "", false, 4, (Object) null);
    }

    private final String readAsciiLine(InputStream input) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(128);
        do {
            int i = input.read();
            if (i < 0) {
                if (byteArrayOutputStream.size() == 0) {
                    return null;
                }
                return byteArrayOutputStream.toString("US-ASCII");
            }
            if (i == 10) {
                return byteArrayOutputStream.toString("US-ASCII");
            }
            if (i != 13) {
                byteArrayOutputStream.write(i);
            }
        } while (byteArrayOutputStream.size() <= 8192);
        return null;
    }

    public final void fpReclaimOldUploads() {
        try {
            Result.Companion companion = Result.Companion;
            DlnaMediaRenderer dlnaMediaRenderer = this;
            File[] fileArrListFiles = this.uploadCacheDir.listFiles();
            Unit unit = null;
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isFile()) {
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (StringsKt.startsWith$default(name, "cinema_upload_", false, 2, (Object) null)) {
                            file.delete();
                        }
                    }
                }
                unit = Unit.INSTANCE;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final synchronized void stop() {
        Unit unit;
        this.running.set(false);
        try {
            Result.Companion companion = Result.Companion;
            DlnaMediaRenderer dlnaMediaRenderer = this;
            ServerSocket serverSocket = this.httpServer;
            if (serverSocket != null) {
                serverSocket.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        synchronized (this.ssdpLock) {
            fpHaltSsdpLoopsLocked();
            Unit unit2 = Unit.INSTANCE;
        }
        this.httpServer = null;
        Thread thread = this.httpThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.httpThread = null;
        Iterator<Socket> it = this.clientSockets.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Socket next = it.next();
            try {
                Result.Companion companion3 = Result.Companion;
                DlnaMediaRenderer dlnaMediaRenderer2 = this;
                next.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        this.clientSockets.clear();
        fpReclaimOldUploads();
        this.actualPort = 0;
        this.boundIp = null;
    }
}
