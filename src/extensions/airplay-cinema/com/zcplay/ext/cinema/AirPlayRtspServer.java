package com.zcplay.ext.cinema;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AirPlayRtspServer.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\f\b\u0000\u0018\u0000 J2\u00020\u0001:\u0003JKLBY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010)\u001a\u00020\rJ\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0016H\u0002J\u0010\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u001bH\u0002J\u0018\u00100\u001a\u00020\r2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0002J!\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\n\u00107\u001a\u000608R\u00020\u0000H\u0000¢\u0006\u0002\b9J<\u0010:\u001a\u0002042\u0006\u0010;\u001a\u00020\u00062\"\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060=j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`>2\u0006\u00105\u001a\u000206H\u0002JH\u0010?\u001a\u0002042\u0006\u0010;\u001a\u00020\u00062\"\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060=j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`>2\u0006\u0010@\u001a\u00020A2\n\u00107\u001a\u000608R\u00020\u0000H\u0002JH\u0010B\u001a\u0002042\u0006\u0010;\u001a\u00020\u00062\"\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060=j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`>2\u0006\u00105\u001a\u0002062\n\u00107\u001a\u000608R\u00020\u0000H\u0002JH\u0010C\u001a\u0002042\u0006\u0010;\u001a\u00020\u00062\"\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060=j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`>2\u0006\u0010@\u001a\u00020A2\n\u00107\u001a\u000608R\u00020\u0000H\u0002JD\u0010D\u001a\u0002042\u0006\u0010;\u001a\u00020\u00062\"\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060=j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`>2\u0006\u0010E\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\u0006H\u0002J\u001a\u0010G\u001a\u0004\u0018\u00010\u00062\u0006\u0010F\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u0006H\u0002J\u0006\u0010I\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010%\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010!R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayRtspServer;", "", "port", "", "deviceNameProvider", "Lkotlin/Function0;", "", "deviceMac", "identity", "Lcom/zcplay/ext/cinema/AirPlayIdentity;", "listener", "Lcom/zcplay/ext/cinema/AirPlayServerListener;", "hevcEnabledProvider", "", "onLog", "Lkotlin/Function1;", "", "<init>", "(ILkotlin/jvm/functions/Function0;Ljava/lang/String;Lcom/zcplay/ext/cinema/AirPlayIdentity;Lcom/zcplay/ext/cinema/AirPlayServerListener;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "serverSocket", "Ljava/net/ServerSocket;", "acceptThread", "Ljava/lang/Thread;", "clientSockets", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/net/Socket;", "acceptedConnections", "Ljava/util/concurrent/atomic/AtomicInteger;", "value", "actualPort", "getActualPort", "()I", "lastBindError", "getLastBindError", "()Ljava/lang/String;", "isListening", "()Z", "totalAcceptedConnections", "getTotalAcceptedConnections", "start", "acceptLoop", "ss", "handleClientSocket", "socket", "mirrorOwner", "Lcom/zcplay/ext/cinema/AirPlayRtspServer$MirrorOwner;", "matchesPath", "cleanPath", "suffix", "routeRequest", "Lcom/zcplay/ext/cinema/RtspHttpResponse;", "req", "Lcom/zcplay/ext/cinema/RtspHttpRequest;", "state", "Lcom/zcplay/ext/cinema/AirPlayRtspServer$ConnectionState;", "routeRequest$ext_airplay_cinema", "handleGetInfo", "proto", "headers", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "handleFairPlaySetup", "body", "", "handleSetup", "handleTeardown", "handleScrub", "method", "query", "parseQueryParam", "key", "stop", "Companion", "MirrorOwner", "ConnectionState", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayRtspServer {
    private static final int MAX_BODY_BYTES = 16777216;
    private Thread acceptThread;
    private final AtomicInteger acceptedConnections;
    private volatile int actualPort;
    private final CopyOnWriteArrayList<Socket> clientSockets;
    private final String deviceMac;
    private final Function0<String> deviceNameProvider;
    private final Function0<Boolean> hevcEnabledProvider;
    private final AirPlayIdentity identity;
    private volatile String lastBindError;
    private final AirPlayServerListener listener;
    private volatile MirrorOwner mirrorOwner;
    private final Function1<String, Unit> onLog;
    private final int port;
    private final AtomicBoolean running;
    private ServerSocket serverSocket;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicLong nextMirrorSessionId = new AtomicLong(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AirPlayRtspServer(int i, Function0<String> function0, String str, AirPlayIdentity airPlayIdentity, AirPlayServerListener airPlayServerListener, Function0<Boolean> function1, Function1<? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(function0, "deviceNameProvider");
        Intrinsics.checkNotNullParameter(str, "deviceMac");
        Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
        Intrinsics.checkNotNullParameter(airPlayServerListener, "listener");
        Intrinsics.checkNotNullParameter(function1, "hevcEnabledProvider");
        Intrinsics.checkNotNullParameter(function2, "onLog");
        this.port = i;
        this.deviceNameProvider = function0;
        this.deviceMac = str;
        this.identity = airPlayIdentity;
        this.listener = airPlayServerListener;
        this.hevcEnabledProvider = function1;
        this.onLog = function2;
        this.running = new AtomicBoolean(false);
        this.clientSockets = new CopyOnWriteArrayList<>();
        this.acceptedConnections = new AtomicInteger(0);
        this.lastBindError = "";
    }

    public /* synthetic */ AirPlayRtspServer(int i, Function0 function0, String str, AirPlayIdentity airPlayIdentity, AirPlayServerListener airPlayServerListener, Function0 function1, Function1 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, function0, str, airPlayIdentity, airPlayServerListener, (i2 & 32) != 0 ? new Function0() { // from class: com.zcplay.ext.cinema.AirPlayRtspServer$$ExternalSyntheticLambda6
            public final Object invoke() {
                return Boolean.valueOf(AirPlayRtspServer._init_$lambda$0());
            }
        } : function1, function2);
    }

    /* JADX INFO: compiled from: AirPlayRtspServer.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayRtspServer$Companion;", "", "<init>", "()V", "nextMirrorSessionId", "Ljava/util/concurrent/atomic/AtomicLong;", "MAX_BODY_BYTES", "", "candidatePorts", "", "preferredPort", "parseRequest", "Lcom/zcplay/ext/cinema/RtspHttpRequest;", "input", "Ljava/io/InputStream;", "readAsciiLine", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int[] fpOpCandidatePorts(int i) {
            if (i <= 0) {
                return new int[]{0};
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(Integer.valueOf(i));
            int[] iArr = {2, 4, 6, 10, 12};
            for (int i2 = 0; i2 < 5; i2++) {
                int i3 = iArr[i2] + i;
                if (1024 <= i3 && i3 < 65536 && i3 != 7108 && i3 != 7000) {
                    linkedHashSet.add(Integer.valueOf(i3));
                }
            }
            linkedHashSet.add(0);
            return CollectionsKt.toIntArray(linkedHashSet);
        }

        public final RtspHttpRequest fpDecodeReq(InputStream inputStream) throws IOException {
            String str;
            Integer intOrNull;
            Intrinsics.checkNotNullParameter(inputStream, "input");
            do {
                String asciiLine = readAsciiLine(inputStream);
                if (asciiLine == null) {
                    return null;
                }
                str = asciiLine;
            } while (str.length() <= 0);
            int i = 0;
            List listSplit$default = StringsKt.split$default(str, new char[]{' '}, false, 0, 6, (Object) null);
            if (listSplit$default.size() < 3) {
                return null;
            }
            String string = StringsKt.trim((String) listSplit$default.get(0)).toString();
            String string2 = StringsKt.trim((String) listSplit$default.get(1)).toString();
            String string3 = StringsKt.trim((String) listSplit$default.get(2)).toString();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                String asciiLine2 = readAsciiLine(inputStream);
                if (asciiLine2 == null) {
                    return null;
                }
                String str2 = asciiLine2;
                if (str2.length() != 0) {
                    int iIndexOf$default = StringsKt.indexOf$default(str2, ':', 0, false, 6, (Object) null);
                    if (iIndexOf$default > 0) {
                        String strSubstring = asciiLine2.substring(0, iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String string4 = StringsKt.trim(strSubstring).toString();
                        Locale locale = Locale.US;
                        Intrinsics.checkNotNullExpressionValue(locale, "US");
                        String lowerCase = string4.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        String strSubstring2 = asciiLine2.substring(iIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        linkedHashMap.put(lowerCase, StringsKt.trim(strSubstring2).toString());
                    }
                } else {
                    String str3 = (String) linkedHashMap.get("content-length");
                    int iCoerceAtLeast = (str3 == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) ? 0 : RangesKt.coerceAtLeast(intOrNull.intValue(), 0);
                    if (iCoerceAtLeast > 16777216) {
                        return null;
                    }
                    byte[] bArr = new byte[iCoerceAtLeast];
                    while (i < iCoerceAtLeast) {
                        int i2 = inputStream.read(bArr, i, iCoerceAtLeast - i);
                        if (i2 < 0) {
                            return null;
                        }
                        i += i2;
                    }
                    return new RtspHttpRequest(string, string2, string3, linkedHashMap, bArr);
                }
            }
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
    }

    /* JADX INFO: renamed from: fpFetchActualEp, reason: from getter */
    public final int getActualPort() {
        return this.actualPort;
    }

    /* JADX INFO: renamed from: fpFetchFinalWireFault, reason: from getter */
    public final String getLastBindError() {
        return this.lastBindError;
    }

    public final boolean fpVerifyListening() {
        ServerSocket serverSocket;
        return this.running.get() && this.actualPort > 0 && (serverSocket = this.serverSocket) != null && !serverSocket.isClosed();
    }

    public final int fpFetchTotalAcceptedConnections() {
        return this.acceptedConnections.get();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    public final boolean start() {
        final ServerSocket serverSocket;
        String message;
        Class<?> cls;
        if (!this.running.compareAndSet(false, true)) {
            return fpVerifyListening();
        }
        this.lastBindError = "";
        int[] iArrFpOpCandidatePorts = INSTANCE.fpOpCandidatePorts(this.port);
        int length = iArrFpOpCandidatePorts.length;
        String simpleName = null;
        int i = 0;
        Throwable th = null;
        while (true) {
            if (i >= length) {
                serverSocket = null;
                break;
            }
            int i2 = iArrFpOpCandidatePorts[i];
            try {
                serverSocket = new ServerSocket();
                serverSocket.setReuseAddress(true);
                serverSocket.bind(new InetSocketAddress(i2));
                serverSocket.setSoTimeout(1000);
                break;
            } catch (Throwable th2) {
                th = th2;
                this.onLog.invoke("AirPlay RTSP bind failed on port " + i2 + ": " + th.getClass().getSimpleName() + ": " + th.getMessage());
                i++;
            }
        }
        if (serverSocket == null) {
            this.running.set(false);
            this.actualPort = 0;
            if (th == null || (message = th.getMessage()) == null) {
                if (th != null && (cls = th.getClass()) != null) {
                    simpleName = cls.getSimpleName();
                }
                if (simpleName == null) {
                    message = "端口绑定失败";
                } else {
                    message = simpleName;
                }
            } else {
                if (StringsKt.isBlank(message)) {
                    message = null;
                }
                if (message == null) {
                    if (th != null) {
                        simpleName = cls.getSimpleName();
                    }
                    if (simpleName == null) {
                        message = "端口绑定失败";
                    } else {
                        message = simpleName;
                    }
                }
            }
            this.lastBindError = message;
            this.onLog.invoke("AirPlay RTSP server failed on all candidate ports: " + this.lastBindError);
            return false;
        }
        this.serverSocket = serverSocket;
        this.actualPort = serverSocket.getLocalPort();
        Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.AirPlayRtspServer$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.acceptLoop(serverSocket);
            }
        }, "ZkCinema-AirPlay-" + this.actualPort);
        thread.setDaemon(true);
        thread.start();
        this.acceptThread = thread;
        this.onLog.invoke("AirPlay RTSP/HTTP server listening on 0.0.0.0:" + this.actualPort + " (preferred=" + this.port + ")");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acceptLoop(ServerSocket ss) {
        while (this.running.get() && !ss.isClosed()) {
            try {
                final Socket socketAccept = ss.accept();
                socketAccept.setTcpNoDelay(true);
                socketAccept.setSoTimeout(60000);
                this.clientSockets.add(socketAccept);
                Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.AirPlayRtspServer$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AirPlayRtspServer.acceptLoop$lambda$5(this.f$0, socketAccept);
                    }
                }, "ZkCinema-APClient-" + socketAccept.getInetAddress().getHostAddress());
                thread.setDaemon(true);
                thread.start();
            } catch (SocketTimeoutException unused) {
            } catch (Throwable th) {
                if (this.running.get()) {
                    this.onLog.invoke("AirPlay accept stopped: " + th.getMessage());
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void acceptLoop$lambda$5(AirPlayRtspServer airPlayRtspServer, Socket socket) {
        Intrinsics.checkNotNull(socket);
        airPlayRtspServer.fpProcessPeerPipe(socket);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0166  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fa A[Catch: all -> 0x0251, TRY_LEAVE, TryCatch #0 {all -> 0x0251, blocks: (B:72:0x01f2, B:74:0x01fa), top: B:97:0x01f2 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0226 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x01fa, please report this as an issue */
    private final void fpProcessPeerPipe(Socket socket) {
        boolean z;
        String str;
        boolean z2;
        RtspHttpResponse rtspHttpResponseRouteRequest$ext_airplay_cinema;
        String str2;
        BufferedInputStream bufferedInputStream;
        String str3 = "连接中断于 ";
        String hostAddress = socket.getInetAddress().getHostAddress();
        String str4 = "";
        if (hostAddress == null) {
            hostAddress = "";
        }
        InetAddress inetAddress = socket.getInetAddress();
        Intrinsics.checkNotNullExpressionValue(inetAddress, "getInetAddress(...)");
        ConnectionState connectionState = new ConnectionState(this, inetAddress, this.identity.fpNewPairConfirmSess());
        int iIncrementAndGet = this.acceptedConnections.incrementAndGet();
        this.onLog.invoke("AirPlay client #" + iIncrementAndGet + " connected: " + hostAddress);
        boolean z3 = false;
        try {
            try {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(socket.getInputStream(), 32768);
                OutputStream outputStream = socket.getOutputStream();
                Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
                boolean z4 = false;
                while (true) {
                    try {
                        if (this.running.get()) {
                            try {
                                if (!socket.isClosed()) {
                                    try {
                                        RtspHttpRequest rtspHttpRequestFpDecodeReq = INSTANCE.fpDecodeReq(bufferedInputStream2);
                                        if (rtspHttpRequestFpDecodeReq != null) {
                                            String strSubstringBefore$default = StringsKt.substringBefore$default(rtspHttpRequestFpDecodeReq.getPath(), '?', (String) null, 2, (Object) null);
                                            if (!StringsKt.endsWith$default(strSubstringBefore$default, "/zcplay-ping", z3, 2, (Object) null)) {
                                                if (!z4) {
                                                    try {
                                                        str4 = "已收到连接 (" + hostAddress + ")";
                                                        this.listener.onHandshakeTrace(str4);
                                                        z4 = true;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        socket = socket;
                                                        z = true;
                                                        if (this.running.get()) {
                                                            this.onLog.invoke("AirPlay client " + hostAddress + " closed: " + th.getMessage());
                                                        }
                                                        boolean mirrorActive = connectionState.getMirrorActive();
                                                        connectionState.cleanup(true);
                                                        if (z) {
                                                            this.listener.onHandshakeTrace(str3 + str4);
                                                        }
                                                        this.clientSockets.remove(socket);
                                                        Result.Companion companion = Result.Companion;
                                                        socket.close();
                                                        Result.constructor-impl(Unit.INSTANCE);
                                                    }
                                                }
                                                str4 = rtspHttpRequestFpDecodeReq.getMethod() + " " + strSubstringBefore$default;
                                                rtspHttpResponseRouteRequest$ext_airplay_cinema = routeRequest$ext_airplay_cinema(rtspHttpRequestFpDecodeReq, connectionState);
                                                Function1<String, Unit> function1 = this.onLog;
                                                String method = rtspHttpRequestFpDecodeReq.getMethod();
                                                str2 = str4;
                                                String path = rtspHttpRequestFpDecodeReq.getPath();
                                                String protocol = rtspHttpRequestFpDecodeReq.getProtocol();
                                                int length = rtspHttpRequestFpDecodeReq.getBody().length;
                                                bufferedInputStream = bufferedInputStream2;
                                                int statusCode = rtspHttpResponseRouteRequest$ext_airplay_cinema.getStatusCode();
                                                z2 = z4;
                                                int length2 = rtspHttpResponseRouteRequest$ext_airplay_cinema.getBody().length;
                                                StringBuilder sb = new StringBuilder();
                                                str = str3;
                                                sb.append("AirPlay [");
                                                sb.append(hostAddress);
                                                sb.append("] ");
                                                sb.append(method);
                                                sb.append(" ");
                                                sb.append(path);
                                                sb.append(" ");
                                                sb.append(protocol);
                                                sb.append(" (");
                                                sb.append(length);
                                                sb.append("B) -> ");
                                                sb.append(statusCode);
                                                sb.append(" (");
                                                sb.append(length2);
                                                sb.append("B)");
                                                function1.invoke(sb.toString());
                                                outputStream.write(rtspHttpResponseRouteRequest$ext_airplay_cinema.fpOpToWireBytes());
                                                outputStream.flush();
                                                if (fpMatchesLoc(strSubstringBefore$default, "/info")) {
                                                    this.listener.onHandshakeTrace("设备信息已发送 · 等待镜像请求");
                                                }
                                                str4 = str2;
                                                if (rtspHttpResponseRouteRequest$ext_airplay_cinema.fpFetchShutConn()) {
                                                    z4 = z2;
                                                    break;
                                                }
                                                bufferedInputStream2 = bufferedInputStream;
                                                z4 = z2;
                                                str3 = str;
                                                z3 = false;
                                            } else {
                                                try {
                                                    rtspHttpResponseRouteRequest$ext_airplay_cinema = routeRequest$ext_airplay_cinema(rtspHttpRequestFpDecodeReq, connectionState);
                                                    Function1<String, Unit> function2 = this.onLog;
                                                    String method2 = rtspHttpRequestFpDecodeReq.getMethod();
                                                    str2 = str4;
                                                    try {
                                                        String path2 = rtspHttpRequestFpDecodeReq.getPath();
                                                        String protocol2 = rtspHttpRequestFpDecodeReq.getProtocol();
                                                        int length3 = rtspHttpRequestFpDecodeReq.getBody().length;
                                                        bufferedInputStream = bufferedInputStream2;
                                                        int statusCode2 = rtspHttpResponseRouteRequest$ext_airplay_cinema.getStatusCode();
                                                        z2 = z4;
                                                        try {
                                                            int length4 = rtspHttpResponseRouteRequest$ext_airplay_cinema.getBody().length;
                                                            StringBuilder sb2 = new StringBuilder();
                                                            str = str3;
                                                            try {
                                                                sb2.append("AirPlay [");
                                                                sb2.append(hostAddress);
                                                                sb2.append("] ");
                                                                sb2.append(method2);
                                                                sb2.append(" ");
                                                                sb2.append(path2);
                                                                sb2.append(" ");
                                                                sb2.append(protocol2);
                                                                sb2.append(" (");
                                                                sb2.append(length3);
                                                                sb2.append("B) -> ");
                                                                sb2.append(statusCode2);
                                                                sb2.append(" (");
                                                                sb2.append(length4);
                                                                sb2.append("B)");
                                                                function2.invoke(sb2.toString());
                                                                outputStream.write(rtspHttpResponseRouteRequest$ext_airplay_cinema.fpOpToWireBytes());
                                                                outputStream.flush();
                                                                if (fpMatchesLoc(strSubstringBefore$default, "/info") && !connectionState.getMirrorActive() && connectionState.getSessionAesKey16() == null) {
                                                                    this.listener.onHandshakeTrace("设备信息已发送 · 等待镜像请求");
                                                                }
                                                                str4 = str2;
                                                                if (rtspHttpResponseRouteRequest$ext_airplay_cinema.fpFetchShutConn()) {
                                                                    z4 = z2;
                                                                    break;
                                                                }
                                                                bufferedInputStream2 = bufferedInputStream;
                                                                z4 = z2;
                                                                str3 = str;
                                                                z3 = false;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                socket = socket;
                                                                str4 = str2;
                                                                z = z2;
                                                                str3 = str;
                                                                try {
                                                                    if (this.running.get()) {
                                                                        this.onLog.invoke("AirPlay client " + hostAddress + " closed: " + th.getMessage());
                                                                    }
                                                                    boolean mirrorActive2 = connectionState.getMirrorActive();
                                                                    connectionState.cleanup(true);
                                                                    if (z) {
                                                                        this.listener.onHandshakeTrace(str3 + str4);
                                                                    }
                                                                    this.clientSockets.remove(socket);
                                                                    Result.Companion companion2 = Result.Companion;
                                                                    socket.close();
                                                                    Result.constructor-impl(Unit.INSTANCE);
                                                                } catch (Throwable th3) {
                                                                    boolean mirrorActive3 = connectionState.getMirrorActive();
                                                                    connectionState.cleanup(true);
                                                                    if (z && !mirrorActive3 && this.running.get()) {
                                                                        this.listener.onHandshakeTrace(str3 + str4);
                                                                    }
                                                                    this.clientSockets.remove(socket);
                                                                    try {
                                                                        Result.Companion companion3 = Result.Companion;
                                                                        socket.close();
                                                                        Result.constructor-impl(Unit.INSTANCE);
                                                                        throw th3;
                                                                    } catch (Throwable th4) {
                                                                        Result.Companion companion4 = Result.Companion;
                                                                        Result.constructor-impl(ResultKt.createFailure(th4));
                                                                        throw th3;
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            str4 = str2;
                                                            z = z2;
                                                            if (this.running.get()) {
                                                                this.onLog.invoke("AirPlay client " + hostAddress + " closed: " + th.getMessage());
                                                            }
                                                            boolean mirrorActive4 = connectionState.getMirrorActive();
                                                            connectionState.cleanup(true);
                                                            if (z && !mirrorActive4 && this.running.get()) {
                                                                this.listener.onHandshakeTrace(str3 + str4);
                                                            }
                                                            this.clientSockets.remove(socket);
                                                            Result.Companion companion5 = Result.Companion;
                                                            socket.close();
                                                            Result.constructor-impl(Unit.INSTANCE);
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        z2 = z4;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    z2 = z4;
                                                }
                                            }
                                        }
                                    } catch (SocketTimeoutException unused) {
                                        str = str3;
                                        bufferedInputStream2 = bufferedInputStream2;
                                    }
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                socket = socket;
                                z = z4;
                                if (this.running.get()) {
                                    this.onLog.invoke("AirPlay client " + hostAddress + " closed: " + th.getMessage());
                                }
                                boolean mirrorActive5 = connectionState.getMirrorActive();
                                connectionState.cleanup(true);
                                if (z) {
                                    this.listener.onHandshakeTrace(str3 + str4);
                                }
                                this.clientSockets.remove(socket);
                                Result.Companion companion6 = Result.Companion;
                                socket.close();
                                Result.constructor-impl(Unit.INSTANCE);
                            }
                        }
                        str = str3;
                        break;
                    } catch (Throwable th9) {
                        th = th9;
                    }
                }
                boolean mirrorActive6 = connectionState.getMirrorActive();
                connectionState.cleanup(true);
                if (z4 && !mirrorActive6 && this.running.get()) {
                    this.listener.onHandshakeTrace(str + str4);
                }
                this.clientSockets.remove(socket);
                Result.Companion companion7 = Result.Companion;
                AirPlayRtspServer airPlayRtspServer = this;
                socket.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th10) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th10));
            }
        } catch (Throwable th11) {
            th = th11;
            socket = socket;
            z = false;
        }
    }

    /* JADX INFO: compiled from: AirPlayRtspServer.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayRtspServer$MirrorOwner;", "", "address", "Ljava/net/InetAddress;", "uuid", "", "id", "", "<init>", "(Ljava/net/InetAddress;Ljava/lang/String;J)V", "getAddress", "()Ljava/net/InetAddress;", "getUuid", "()Ljava/lang/String;", "getId", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class MirrorOwner {
        private final InetAddress address;
        private final long id;
        private final String uuid;

        public static /* synthetic */ MirrorOwner copy$default(MirrorOwner mirrorOwner, InetAddress inetAddress, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                inetAddress = mirrorOwner.address;
            }
            if ((i & 2) != 0) {
                str = mirrorOwner.uuid;
            }
            if ((i & 4) != 0) {
                j = mirrorOwner.id;
            }
            return mirrorOwner.copy(inetAddress, str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InetAddress getAddress() {
            return this.address;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUuid() {
            return this.uuid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getId() {
            return this.id;
        }

        public final MirrorOwner copy(InetAddress address, String uuid, long id) {
            Intrinsics.checkNotNullParameter(address, "address");
            return new MirrorOwner(address, uuid, id);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MirrorOwner)) {
                return false;
            }
            MirrorOwner mirrorOwner = (MirrorOwner) other;
            return Intrinsics.areEqual(this.address, mirrorOwner.address) && Intrinsics.areEqual(this.uuid, mirrorOwner.uuid) && this.id == mirrorOwner.id;
        }

        public int hashCode() {
            int iHashCode = this.address.hashCode() * 31;
            String str = this.uuid;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.id);
        }

        public String toString() {
            return "MirrorOwner(address=" + this.address + ", uuid=" + this.uuid + ", id=" + this.id + ")";
        }

        public MirrorOwner(InetAddress inetAddress, String str, long j) {
            Intrinsics.checkNotNullParameter(inetAddress, "address");
            this.address = inetAddress;
            this.uuid = str;
            this.id = j;
        }

        public final InetAddress getAddress() {
            return this.address;
        }

        public final long getId() {
            return this.id;
        }

        public final String getUuid() {
            return this.uuid;
        }
    }

    /* JADX INFO: compiled from: AirPlayRtspServer.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010B\u001a\u000201J\u0016\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u0002012\u0006\u0010F\u001a\u000201J\u001a\u0010G\u001a\u00020D2\b\b\u0002\u0010H\u001a\u0002012\b\b\u0002\u0010I\u001a\u00020+J\u000e\u0010J\u001a\u00020D2\u0006\u0010K\u001a\u00020+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001e\u00106\u001a\u0004\u0018\u000101X\u0086\u000e¢\u0006\u0010\n\u0002\u0010;\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010<\u001a\u0004\u0018\u00010=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006L"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayRtspServer$ConnectionState;", "", "remoteAddr", "Ljava/net/InetAddress;", "pairVerify", "Lcom/zcplay/ext/cinema/PairVerifySession;", "<init>", "(Lcom/zcplay/ext/cinema/AirPlayRtspServer;Ljava/net/InetAddress;Lcom/zcplay/ext/cinema/PairVerifySession;)V", "getRemoteAddr", "()Ljava/net/InetAddress;", "getPairVerify", "()Lcom/zcplay/ext/cinema/PairVerifySession;", "fpKeyMsg164", "", "getFpKeyMsg164", "()[B", "setFpKeyMsg164", "([B)V", "sessionAesKey16", "getSessionAesKey16", "setSessionAesKey16", "sessionEiv16", "getSessionEiv16", "setSessionEiv16", "ntpResponder", "Lcom/zcplay/ext/cinema/AirPlayNtpResponder;", "getNtpResponder", "()Lcom/zcplay/ext/cinema/AirPlayNtpResponder;", "setNtpResponder", "(Lcom/zcplay/ext/cinema/AirPlayNtpResponder;)V", "mirrorReceiver", "Lcom/zcplay/ext/cinema/AirPlayMirrorReceiver;", "getMirrorReceiver", "()Lcom/zcplay/ext/cinema/AirPlayMirrorReceiver;", "setMirrorReceiver", "(Lcom/zcplay/ext/cinema/AirPlayMirrorReceiver;)V", "audioReceiver", "Lcom/zcplay/ext/cinema/AirPlayAudioReceiver;", "getAudioReceiver", "()Lcom/zcplay/ext/cinema/AirPlayAudioReceiver;", "setAudioReceiver", "(Lcom/zcplay/ext/cinema/AirPlayAudioReceiver;)V", "mirrorActive", "", "getMirrorActive", "()Z", "setMirrorActive", "(Z)V", "mirrorSessionId", "", "getMirrorSessionId", "()J", "setMirrorSessionId", "(J)V", "mirrorStreamId", "getMirrorStreamId", "()Ljava/lang/Long;", "setMirrorStreamId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "sessionUuid", "", "getSessionUuid", "()Ljava/lang/String;", "setSessionUuid", "(Ljava/lang/String;)V", "audioMirrorId", "startMirror", "", "streamId", "sid", "endMirror", "expected", "notify", "cleanup", "notifyMirrorStop", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ConnectionState {
        private volatile AirPlayAudioReceiver audioReceiver;
        private byte[] fpKeyMsg164;
        private volatile boolean mirrorActive;
        private AirPlayMirrorReceiver mirrorReceiver;
        private volatile long mirrorSessionId;
        private Long mirrorStreamId;
        private AirPlayNtpResponder ntpResponder;
        private final PairVerifySession pairVerify;
        private final InetAddress remoteAddr;
        private byte[] sessionAesKey16;
        private byte[] sessionEiv16;
        private String sessionUuid;
        final /* synthetic */ AirPlayRtspServer this$0;

        public ConnectionState(AirPlayRtspServer airPlayRtspServer, InetAddress inetAddress, PairVerifySession pairVerifySession) {
            Intrinsics.checkNotNullParameter(inetAddress, "remoteAddr");
            Intrinsics.checkNotNullParameter(pairVerifySession, "pairVerify");
            this.this$0 = airPlayRtspServer;
            this.remoteAddr = inetAddress;
            this.pairVerify = pairVerifySession;
        }

        /* JADX INFO: renamed from: fpFetchPeerAddr, reason: from getter */
        public final InetAddress getRemoteAddr() {
            return this.remoteAddr;
        }

        /* JADX INFO: renamed from: fpFetchPairConfirm, reason: from getter */
        public final PairVerifySession getPairVerify() {
            return this.pairVerify;
        }

        public final void fpAssignFpTokPkt164(byte[] bArr) {
            this.fpKeyMsg164 = bArr;
        }

        /* JADX INFO: renamed from: fpFetchFpTokPkt164, reason: from getter */
        public final byte[] getFpKeyMsg164() {
            return this.fpKeyMsg164;
        }

        public final void fpAssignSessAesTok16(byte[] bArr) {
            this.sessionAesKey16 = bArr;
        }

        /* JADX INFO: renamed from: fpFetchSessAesTok16, reason: from getter */
        public final byte[] getSessionAesKey16() {
            return this.sessionAesKey16;
        }

        public final void fpAssignSessEiv16(byte[] bArr) {
            this.sessionEiv16 = bArr;
        }

        /* JADX INFO: renamed from: fpFetchSessEiv16, reason: from getter */
        public final byte[] getSessionEiv16() {
            return this.sessionEiv16;
        }

        public final void fpAssignNtpResponder(AirPlayNtpResponder airPlayNtpResponder) {
            this.ntpResponder = airPlayNtpResponder;
        }

        /* JADX INFO: renamed from: fpFetchNtpResponder, reason: from getter */
        public final AirPlayNtpResponder getNtpResponder() {
            return this.ntpResponder;
        }

        public final void fpAssignFlipReceiver(AirPlayMirrorReceiver airPlayMirrorReceiver) {
            this.mirrorReceiver = airPlayMirrorReceiver;
        }

        /* JADX INFO: renamed from: fpFetchFlipReceiver, reason: from getter */
        public final AirPlayMirrorReceiver getMirrorReceiver() {
            return this.mirrorReceiver;
        }

        public final void fpAssignSoundReceiver(AirPlayAudioReceiver airPlayAudioReceiver) {
            this.audioReceiver = airPlayAudioReceiver;
        }

        /* JADX INFO: renamed from: fpFetchSoundReceiver, reason: from getter */
        public final AirPlayAudioReceiver getAudioReceiver() {
            return this.audioReceiver;
        }

        public final void fpAssignFlipLive(boolean z) {
            this.mirrorActive = z;
        }

        /* JADX INFO: renamed from: fpFetchFlipLive, reason: from getter */
        public final boolean getMirrorActive() {
            return this.mirrorActive;
        }

        public final void fpAssignFlipSessUid(long j) {
            this.mirrorSessionId = j;
        }

        /* JADX INFO: renamed from: fpFetchFlipSessUid, reason: from getter */
        public final long getMirrorSessionId() {
            return this.mirrorSessionId;
        }

        public final void fpAssignFlipStreamUid(Long l) {
            this.mirrorStreamId = l;
        }

        /* JADX INFO: renamed from: fpFetchFlipStreamUid, reason: from getter */
        public final Long getMirrorStreamId() {
            return this.mirrorStreamId;
        }

        public final void fpAssignSessUuid(String str) {
            this.sessionUuid = str;
        }

        /* JADX INFO: renamed from: fpFetchSessUuid, reason: from getter */
        public final String getSessionUuid() {
            return this.sessionUuid;
        }

        public final long fpSoundFlipUid() {
            MirrorOwner mirrorOwner = this.this$0.mirrorOwner;
            if (mirrorOwner == null) {
                return 0L;
            }
            long j = this.mirrorSessionId;
            if (j != 0) {
                if (this.mirrorActive && mirrorOwner.getId() == j) {
                    return j;
                }
                return 0L;
            }
            if (this.mirrorStreamId == null && mirrorOwner.getUuid() != null && Intrinsics.areEqual(mirrorOwner.getUuid(), this.sessionUuid) && Intrinsics.areEqual(mirrorOwner.getAddress(), this.remoteAddr)) {
                return mirrorOwner.getId();
            }
            return 0L;
        }

        public final synchronized void fpLaunchFlip(long j, long j2) {
            this.mirrorStreamId = Long.valueOf(j);
            this.mirrorSessionId = j2;
            this.mirrorActive = true;
            AirPlayRtspServer airPlayRtspServer = this.this$0;
            synchronized (airPlayRtspServer) {
                airPlayRtspServer.mirrorOwner = new MirrorOwner(this.remoteAddr, this.sessionUuid, j2);
                AirPlayServerListener airPlayServerListener = airPlayRtspServer.listener;
                String hostAddress = this.remoteAddr.getHostAddress();
                if (hostAddress == null) {
                    hostAddress = "";
                }
                airPlayServerListener.onMirrorStarted(hostAddress, j2);
                Unit unit = Unit.INSTANCE;
            }
        }

        public static /* synthetic */ void endMirror$default(ConnectionState connectionState, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                j = connectionState.mirrorSessionId;
            }
            if ((i & 2) != 0) {
                z = true;
            }
            connectionState.fpEndFlip(j, z);
        }

        public final synchronized void fpEndFlip(long j, boolean z) {
            if (j != this.mirrorSessionId) {
                return;
            }
            boolean z2 = this.mirrorActive;
            this.mirrorActive = false;
            this.mirrorSessionId = 0L;
            AirPlayRtspServer airPlayRtspServer = this.this$0;
            synchronized (airPlayRtspServer) {
                MirrorOwner mirrorOwner = airPlayRtspServer.mirrorOwner;
                if (mirrorOwner != null && mirrorOwner.getId() == j) {
                    airPlayRtspServer.mirrorOwner = null;
                }
                Unit unit = Unit.INSTANCE;
            }
            if (z2 && z) {
                this.this$0.listener.onMirrorStopped(j);
            }
        }

        public final void cleanup(boolean notifyMirrorStop) {
            endMirror$default(this, 0L, notifyMirrorStop, 1, null);
            AirPlayMirrorReceiver airPlayMirrorReceiver = this.mirrorReceiver;
            if (airPlayMirrorReceiver != null) {
                airPlayMirrorReceiver.stop();
            }
            this.mirrorReceiver = null;
            AirPlayAudioReceiver airPlayAudioReceiver = this.audioReceiver;
            if (airPlayAudioReceiver != null) {
                airPlayAudioReceiver.stop();
            }
            this.audioReceiver = null;
            AirPlayNtpResponder airPlayNtpResponder = this.ntpResponder;
            if (airPlayNtpResponder != null) {
                airPlayNtpResponder.stop();
            }
            this.ntpResponder = null;
        }
    }

    private final boolean fpMatchesLoc(String str, String str2) {
        return Intrinsics.areEqual(str, str2) || StringsKt.endsWith$default(str, str2, false, 2, (Object) null);
    }

    public final RtspHttpResponse routeRequest$ext_airplay_cinema(RtspHttpRequest req, ConnectionState state) {
        Double doubleOrNull;
        Double doubleOrNull2;
        List groupValues;
        String str;
        Float floatOrNull;
        List groupValues2;
        String str2;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(state, "state");
        boolean zStartsWith = StringsKt.startsWith(req.getProtocol(), "RTSP", true);
        String str3 = zStartsWith ? "RTSP/1.0" : "HTTP/1.1";
        LinkedHashMap<String, String> linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("Server", "AirTunes/220.68")});
        String strHeader = req.header("cseq");
        if (strHeader != null) {
            linkedHashMapLinkedMapOf.put("CSeq", strHeader);
        }
        if (zStartsWith && !StringsKt.equals(req.getMethod(), "RECORD", true)) {
            linkedHashMapLinkedMapOf.put("Audio-Jack-Status", "connected; type=digital");
        }
        String strSubstringBefore$default = StringsKt.substringBefore$default(req.getPath(), '?', (String) null, 2, (Object) null);
        String strSubstringAfter = StringsKt.substringAfter(req.getPath(), '?', "");
        if (StringsKt.equals(req.getMethod(), "GET", true) && fpMatchesLoc(strSubstringBefore$default, "/zcplay-ping")) {
            LinkedHashMap<String, String> linkedHashMap = linkedHashMapLinkedMapOf;
            linkedHashMap.put("Content-Type", "application/json; charset=utf-8");
            linkedHashMap.put("Access-Control-Allow-Origin", "*");
            linkedHashMap.put("Cache-Control", "no-store");
            String str4 = "{\"ok\":true,\"port\":" + this.actualPort + ",\"connections\":" + this.acceptedConnections.get() + "}";
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
            byte[] bytes = str4.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new RtspHttpResponse("HTTP/1.1", 200, "OK", linkedHashMapLinkedMapOf, bytes, true);
        }
        if (StringsKt.equals(req.getMethod(), "GET", true) && fpMatchesLoc(strSubstringBefore$default, "/info")) {
            this.listener.onHandshakeTrace("正在交换设备信息 (/info)");
            return fpProcessFetchMeta(str3, linkedHashMapLinkedMapOf, req);
        }
        if (StringsKt.equals(req.getMethod(), "GET", true) && fpMatchesLoc(strSubstringBefore$default, "/server-info")) {
            String strFpComposeSrvMetaXml = CinemaBplist.INSTANCE.fpComposeSrvMetaXml(this.deviceMac, CinemaMdnsAdvertiser.INSTANCE.fpAirStreamFeaturesInt64(((Boolean) this.hevcEnabledProvider.invoke()).booleanValue()));
            linkedHashMapLinkedMapOf.put("Content-Type", "text/x-apple-plist+xml");
            Charset charset2 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset2, "UTF_8");
            byte[] bytes2 = strFpComposeSrvMetaXml.getBytes(charset2);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, bytes2, false, 32, null);
        }
        if (StringsKt.equals(req.getMethod(), "POST", true) && fpMatchesLoc(strSubstringBefore$default, "/pair-setup")) {
            this.listener.onHandshakeTrace("配对握手 (/pair-setup)");
            linkedHashMapLinkedMapOf.put("Content-Type", "application/octet-stream");
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, this.identity.getPublicKeyBytes(), false, 32, null);
        }
        if (StringsKt.equals(req.getMethod(), "POST", true) && fpMatchesLoc(strSubstringBefore$default, "/pair-verify")) {
            byte[] bArrFpProcessPairConfirm = state.getPairVerify().fpProcessPairConfirm(req.getBody());
            if (bArrFpProcessPairConfirm == null) {
                this.listener.onHandshakeTrace("密钥校验失败 (/pair-verify)");
                return new RtspHttpResponse(str3, 401, "Unauthorized", linkedHashMapLinkedMapOf, null, true, 16, null);
            }
            if (state.getPairVerify().getIsVerified()) {
                this.listener.onHandshakeTrace("密钥验证通过 (/pair-verify #2)");
            } else {
                this.listener.onHandshakeTrace("密钥协商中 (/pair-verify #1)");
            }
            linkedHashMapLinkedMapOf.put("Content-Type", "application/octet-stream");
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, bArrFpProcessPairConfirm, false, 32, null);
        }
        if (StringsKt.equals(req.getMethod(), "POST", true) && fpMatchesLoc(strSubstringBefore$default, "/fp-setup")) {
            return fpProcessFairStreamSetup(str3, linkedHashMapLinkedMapOf, req.getBody(), state);
        }
        if (StringsKt.equals(req.getMethod(), "OPTIONS", true)) {
            linkedHashMapLinkedMapOf.put("Public", "SETUP, RECORD, FLUSH, TEARDOWN, OPTIONS, GET_PARAMETER, SET_PARAMETER, POST, GET");
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        if (StringsKt.equals(req.getMethod(), "SETUP", true)) {
            return handleSetup(str3, linkedHashMapLinkedMapOf, req, state);
        }
        if (StringsKt.equals(req.getMethod(), "RECORD", true)) {
            LinkedHashMap<String, String> linkedHashMap2 = linkedHashMapLinkedMapOf;
            linkedHashMap2.put("Audio-Latency", "11025");
            linkedHashMap2.put("Audio-Jack-Status", "connected; type=analog");
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        if (StringsKt.equals(req.getMethod(), "POST", true) && (fpMatchesLoc(strSubstringBefore$default, "/feedback") || fpMatchesLoc(strSubstringBefore$default, "/audioMode"))) {
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        if (StringsKt.equals(req.getMethod(), "FLUSH", true)) {
            String strHeader2 = req.header("rtp-info");
            MatchResult matchResultFind$default = Regex.find$default(new Regex("seq=(\\d+)"), strHeader2 == null ? "" : strHeader2, 0, 2, (Object) null);
            int iIntValue = (matchResultFind$default == null || (groupValues2 = matchResultFind$default.getGroupValues()) == null || (str2 = (String) CollectionsKt.getOrNull(groupValues2, 1)) == null || (intOrNull = StringsKt.toIntOrNull(str2)) == null) ? -1 : intOrNull.intValue();
            AirPlayAudioReceiver audioReceiver = state.getAudioReceiver();
            if (audioReceiver != null) {
                audioReceiver.flush(iIntValue);
            }
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        if (StringsKt.equals(req.getMethod(), "GET_PARAMETER", true)) {
            linkedHashMapLinkedMapOf.put("Content-Type", "text/parameters");
            Charset charset3 = StandardCharsets.US_ASCII;
            Intrinsics.checkNotNullExpressionValue(charset3, "US_ASCII");
            byte[] bytes3 = "volume: 0.0\r\n".getBytes(charset3);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, bytes3, false, 32, null);
        }
        if (StringsKt.equals(req.getMethod(), "SET_PARAMETER", true)) {
            String strHeader3 = req.header("content-type");
            if (strHeader3 == null) {
                strHeader3 = "";
            }
            if (StringsKt.startsWith(strHeader3, "text/parameters", true)) {
                byte[] body = req.getBody();
                Charset charset4 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(charset4, "UTF_8");
                MatchResult matchResultFind$default2 = Regex.find$default(new Regex("volume:\\s*([-0-9.]+)"), new String(body, charset4), 0, 2, (Object) null);
                if (matchResultFind$default2 != null && (groupValues = matchResultFind$default2.getGroupValues()) != null && (str = (String) CollectionsKt.getOrNull(groupValues, 1)) != null && (floatOrNull = StringsKt.toFloatOrNull(str)) != null) {
                    float fFloatValue = floatOrNull.floatValue();
                    AirPlayAudioReceiver audioReceiver2 = state.getAudioReceiver();
                    if (audioReceiver2 != null) {
                        audioReceiver2.fpAssignGainDb(fFloatValue);
                    }
                }
            }
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        if (StringsKt.equals(req.getMethod(), "TEARDOWN", true)) {
            return handleTeardown(str3, linkedHashMapLinkedMapOf, req.getBody(), state);
        }
        double dDoubleValue = 0.0d;
        if (StringsKt.equals(req.getMethod(), "POST", true) && Intrinsics.areEqual(strSubstringBefore$default, "/play")) {
            Map<String, String> mapFpDecodeStreamReqBody = CinemaBplist.INSTANCE.fpDecodeStreamReqBody(req.getBody());
            String str5 = mapFpDecodeStreamReqBody.get("Content-Location");
            if (str5 == null) {
                str5 = mapFpDecodeStreamReqBody.get("content-location");
            }
            String str6 = mapFpDecodeStreamReqBody.get("Start-Position");
            if (str6 == null) {
                str6 = mapFpDecodeStreamReqBody.get("start-position");
            }
            if (str6 != null && (doubleOrNull2 = StringsKt.toDoubleOrNull(str6)) != null) {
                dDoubleValue = doubleOrNull2.doubleValue();
            }
            String str7 = str5;
            if (str7 != null && !StringsKt.isBlank(str7)) {
                this.listener.onAirPlayVideoPlay(str5, dDoubleValue);
                return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
            }
            return new RtspHttpResponse(str3, 400, "Bad Request", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        if (Intrinsics.areEqual(strSubstringBefore$default, "/scrub")) {
            return fpProcessScrub(str3, linkedHashMapLinkedMapOf, req.getMethod(), strSubstringAfter);
        }
        if (StringsKt.equals(req.getMethod(), "POST", true) && Intrinsics.areEqual(strSubstringBefore$default, "/rate")) {
            String strFpDecodeProbeParam = fpDecodeProbeParam(strSubstringAfter, "value");
            this.listener.onAirPlayVideoRate((strFpDecodeProbeParam == null || (doubleOrNull = StringsKt.toDoubleOrNull(strFpDecodeProbeParam)) == null) ? 1.0d : doubleOrNull.doubleValue());
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        if (StringsKt.equals(req.getMethod(), "POST", true) && Intrinsics.areEqual(strSubstringBefore$default, "/stop")) {
            this.listener.onAirPlayVideoStop();
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        if (StringsKt.equals(req.getMethod(), "GET", true) && Intrinsics.areEqual(strSubstringBefore$default, "/playback-info")) {
            Triple<Double, Double, Double> tripleQueryAirPlayPlaybackState = this.listener.queryAirPlayPlaybackState();
            double dDoubleValue2 = ((Number) tripleQueryAirPlayPlaybackState.component1()).doubleValue();
            double dDoubleValue3 = ((Number) tripleQueryAirPlayPlaybackState.component2()).doubleValue();
            double dDoubleValue4 = ((Number) tripleQueryAirPlayPlaybackState.component3()).doubleValue();
            String strFpComposePlaybackMetaXml = CinemaBplist.INSTANCE.fpComposePlaybackMetaXml(dDoubleValue2, dDoubleValue3, dDoubleValue4, dDoubleValue2 > 0.0d || dDoubleValue4 > 0.0d);
            linkedHashMapLinkedMapOf.put("Content-Type", "text/x-apple-plist+xml");
            Charset charset5 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(charset5, "UTF_8");
            byte[] bytes4 = strFpComposePlaybackMetaXml.getBytes(charset5);
            Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, bytes4, false, 32, null);
        }
        if (StringsKt.equals(req.getMethod(), "POST", true) && Intrinsics.areEqual(strSubstringBefore$default, "/reverse")) {
            LinkedHashMap<String, String> linkedHashMap3 = linkedHashMapLinkedMapOf;
            linkedHashMap3.put("Upgrade", "PTTH/1.0");
            linkedHashMap3.put("Connection", "Upgrade");
            return new RtspHttpResponse(str3, 101, "Switching Protocols", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        if (StringsKt.equals(req.getMethod(), "PUT", true) && Intrinsics.areEqual(strSubstringBefore$default, "/photo")) {
            if (!(req.getBody().length == 0)) {
                this.listener.onAirPlayPhoto(req.getBody());
            }
            return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
        }
        return new RtspHttpResponse(str3, 200, "OK", linkedHashMapLinkedMapOf, null, false, 48, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0347  */
    private final RtspHttpResponse fpProcessFetchMeta(String str, LinkedHashMap<String, String> linkedHashMap, RtspHttpRequest rtspHttpRequest) {
        ArrayList arrayListListOf;
        String publicKeyHex = this.identity.getPublicKeyHex();
        boolean zBooleanValue = ((Boolean) this.hevcEnabledProvider.invoke()).booleanValue();
        byte[] bArrFpPackDnsSdTxt = CinemaMdnsAdvertiser.INSTANCE.fpPackDnsSdTxt(CinemaMdnsAdvertiser.INSTANCE.fpComposeAirStreamTxtAtlas(this.deviceMac, publicKeyHex, zBooleanValue));
        byte[] bArrFpPackDnsSdTxt2 = CinemaMdnsAdvertiser.INSTANCE.fpPackDnsSdTxt(CinemaMdnsAdvertiser.INSTANCE.fpComposeRaopTxtAtlas(publicKeyHex, zBooleanValue));
        List listSplit$default = StringsKt.split$default(StringsKt.substringAfter(rtspHttpRequest.getPath(), '?', ""), new char[]{'&'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            arrayList.add(StringsKt.substringBefore$default((String) it.next(), '=', (String) null, 2, (Object) null));
        }
        ArrayList arrayList2 = arrayList;
        Object objDecode = CinemaBplist.INSTANCE.decode(rtspHttpRequest.getBody());
        Map map = objDecode instanceof Map ? (Map) objDecode : null;
        Object obj = map != null ? map.get("qualifier") : null;
        if (obj instanceof List) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                if (obj2 instanceof String) {
                    arrayList3.add(obj2);
                }
            }
            arrayListListOf = arrayList3;
        } else {
            arrayListListOf = obj instanceof String ? CollectionsKt.listOf(obj) : CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt.plus(arrayListListOf, arrayList2);
        LinkedHashMap linkedHashMapLinkedMapOf = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("deviceID", this.deviceMac), TuplesKt.to("macAddress", this.deviceMac), TuplesKt.to("pk", this.identity.getPublicKeyBytes()), TuplesKt.to("features", Long.valueOf(CinemaMdnsAdvertiser.INSTANCE.fpAirStreamFeaturesInt64(zBooleanValue))), TuplesKt.to("name", this.deviceNameProvider.invoke()), TuplesKt.to("pi", CinemaMdnsAdvertiser.AIRPLAY_PI), TuplesKt.to("vv", 2L), TuplesKt.to("statusFlags", 68L), TuplesKt.to("keepAliveLowPower", true), TuplesKt.to("keepAliveSendStatsAsBody", true), TuplesKt.to("sourceVersion", CinemaMdnsAdvertiser.AIRPLAY_SRCVERS), TuplesKt.to("model", CinemaMdnsAdvertiser.AIRPLAY_MODEL), TuplesKt.to("initialVolume", Double.valueOf(0.0d)), TuplesKt.to("audioLatencies", CollectionsKt.listOf(new LinkedHashMap[]{MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("type", 100L), TuplesKt.to("audioType", "default"), TuplesKt.to("inputLatencyMicros", 0L), TuplesKt.to("outputLatencyMicros", 0L)}), MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("type", 101L), TuplesKt.to("audioType", "default"), TuplesKt.to("inputLatencyMicros", 0L), TuplesKt.to("outputLatencyMicros", 0L)})})), TuplesKt.to("audioFormats", CollectionsKt.listOf(new LinkedHashMap[]{MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("type", 100L), TuplesKt.to("audioInputFormats", 67108860L), TuplesKt.to("audioOutputFormats", 67108860L)}), MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("type", 101L), TuplesKt.to("audioInputFormats", 67108860L), TuplesKt.to("audioOutputFormats", 67108860L)})})), TuplesKt.to("displays", CollectionsKt.listOf(MapsKt.linkedMapOf(new Pair[]{TuplesKt.to("uuid", "e0ff8a27-6738-3d56-8a16-cc53aacee925"), TuplesKt.to("widthPhysical", 0L), TuplesKt.to("heightPhysical", 0L), TuplesKt.to("width", 1920L), TuplesKt.to("height", 1080L), TuplesKt.to("widthPixels", 1920L), TuplesKt.to("heightPixels", 1080L), TuplesKt.to("rotation", false), TuplesKt.to("refreshRate", Double.valueOf(0.03333333333333333d)), TuplesKt.to("maxFPS", 30L), TuplesKt.to("overscanned", false), TuplesKt.to("features", 14L)})))});
        linkedHashMap.put("Content-Type", "application/x-apple-binary-plist");
        if (listPlus.contains("txtAirPlay")) {
            linkedHashMapLinkedMapOf.put("txtAirPlay", bArrFpPackDnsSdTxt);
        } else if (!(rtspHttpRequest.getBody().length == 0)) {
            linkedHashMapLinkedMapOf.put("txtAirPlay", bArrFpPackDnsSdTxt);
        }
        if (listPlus.contains("txtRAOP")) {
            linkedHashMapLinkedMapOf.put("txtRAOP", bArrFpPackDnsSdTxt2);
        }
        return new RtspHttpResponse(str, 200, "OK", linkedHashMap, CinemaBplist.INSTANCE.encode(linkedHashMapLinkedMapOf), false, 32, null);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0039  */
    /* JADX WARN: Code duplicated, block: B:17:0x0087  */
    /* JADX WARN: Code duplicated, block: B:19:0x008a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    private final RtspHttpResponse fpProcessFairStreamSetup(String str, LinkedHashMap<String, String> linkedHashMap, byte[] bArr, ConnectionState connectionState) {
        byte[] bArrHandleSetup;
        byte[] bArr2;
        int length = bArr.length;
        if (length != 16) {
            if (length != 164) {
                bArr2 = null;
            } else {
                bArrHandleSetup = FairPlayNative.INSTANCE.fpProcessHandshake(bArr);
                if (bArrHandleSetup != null) {
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                    Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    connectionState.fpAssignFpTokPkt164(bArrCopyOf);
                }
            }
            if (bArr2 == null) {
                Function1<String, Unit> function1 = this.onLog;
                int length2 = bArr.length;
                Byte orNull = ArraysKt.getOrNull(bArr, 4);
                function1.invoke("fp-setup rejected size=" + length2 + " ver=" + (orNull != null ? Integer.valueOf(orNull.byteValue() & 255) : null));
                this.listener.onHandshakeTrace("FairPlay 握手失败 (len=" + bArr.length + ")");
                return new RtspHttpResponse(str, 400, "Bad Request", linkedHashMap, null, false, 48, null);
            }
            if (bArr.length == 164) {
                this.listener.onHandshakeTrace("FairPlay 握手通过 (#2)");
            } else {
                this.listener.onHandshakeTrace("FairPlay 协商中 (#1)");
            }
            linkedHashMap.put("Content-Type", "application/octet-stream");
            return new RtspHttpResponse(str, 200, "OK", linkedHashMap, bArr2, false, 32, null);
        }
        bArrHandleSetup = FairPlayNative.INSTANCE.handleSetup(bArr);
        bArr2 = bArrHandleSetup;
        if (bArr2 == null) {
            Function1<String, Unit> function2 = this.onLog;
            int length3 = bArr.length;
            Byte orNull2 = ArraysKt.getOrNull(bArr, 4);
            if (orNull2 != null) {
            }
            function2.invoke("fp-setup rejected size=" + length3 + " ver=" + (orNull2 != null ? Integer.valueOf(orNull2.byteValue() & 255) : null));
            this.listener.onHandshakeTrace("FairPlay 握手失败 (len=" + bArr.length + ")");
            return new RtspHttpResponse(str, 400, "Bad Request", linkedHashMap, null, false, 48, null);
        }
        if (bArr.length == 164) {
            this.listener.onHandshakeTrace("FairPlay 握手通过 (#2)");
        } else {
            this.listener.onHandshakeTrace("FairPlay 协商中 (#1)");
        }
        linkedHashMap.put("Content-Type", "application/octet-stream");
        return new RtspHttpResponse(str, 200, "OK", linkedHashMap, bArr2, false, 32, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Number] */
    private final RtspHttpResponse handleSetup(String proto, LinkedHashMap<String, String> headers, RtspHttpRequest req, final ConnectionState state) throws SocketException {
        ?? r13;
        Iterator it;
        char c;
        int i;
        byte[] sessionEiv16;
        AirPlayAudioReceiver airPlayAudioReceiver;
        AirPlayAudioReceiver airPlayAudioReceiver2;
        Long mirrorStreamId;
        Number number;
        Object objDecode = CinemaBplist.INSTANCE.decode(req.getBody());
        Map map = null;
        Map map2 = objDecode instanceof Map ? (Map) objDecode : null;
        if (map2 == null) {
            return new RtspHttpResponse(proto, 400, "Bad Request", headers, null, false, 48, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = map2.get("sessionUUID");
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                state.fpAssignSessUuid(str);
            }
        }
        Object obj2 = map2.get("ekey");
        byte[] bArr = obj2 instanceof byte[] ? (byte[]) obj2 : null;
        Object obj3 = map2.get("eiv");
        byte[] bArr2 = obj3 instanceof byte[] ? (byte[]) obj3 : null;
        long jLongValue = 0;
        char c2 = 1;
        int i2 = 0;
        if (bArr != null && bArr2 != null) {
            byte[] fpKeyMsg164 = state.getFpKeyMsg164();
            if (fpKeyMsg164 == null || bArr.length != 72 || bArr2.length != 16) {
                return new RtspHttpResponse(proto, 400, "Bad Request", headers, null, false, 48, null);
            }
            byte[] bArrFpDecipherAesTok = FairPlayNative.INSTANCE.fpDecipherAesTok(fpKeyMsg164, bArr);
            if (bArrFpDecipherAesTok == null) {
                this.listener.onHandshakeTrace("FairPlay 密钥解密失败");
                return new RtspHttpResponse(proto, 500, "FairPlay Unavailable", headers, null, false, 48, null);
            }
            this.listener.onHandshakeTrace("正在建立镜像会话 (SETUP)");
            String strHeader = req.header("user-agent");
            if (strHeader == null) {
                strHeader = "";
            }
            if (!StringsKt.contains(strHeader, "AirMyPC", true)) {
                bArrFpDecipherAesTok = AirPlayIdentity.INSTANCE.fpDeriveSessAesTok(bArrFpDecipherAesTok, state.getPairVerify().getEcdhSecret());
            }
            state.fpAssignFlipStreamUid(null);
            state.fpAssignSessAesTok16(bArrFpDecipherAesTok);
            byte[] bArrCopyOf = Arrays.copyOf(bArr2, bArr2.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            state.fpAssignSessEiv16(bArrCopyOf);
            Object obj4 = map2.get("timingPort");
            Number number2 = obj4 instanceof Number ? (Number) obj4 : null;
            int iIntValue = number2 != null ? number2.intValue() : 0;
            AirPlayNtpResponder ntpResponder = state.getNtpResponder();
            if (ntpResponder != null) {
                ntpResponder.stop();
            }
            AirPlayNtpResponder airPlayNtpResponder = new AirPlayNtpResponder(state.getRemoteAddr(), iIntValue, this.onLog);
            int iStart = airPlayNtpResponder.start();
            state.fpAssignNtpResponder(airPlayNtpResponder);
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            linkedHashMap2.put("timingPort", Long.valueOf(iStart));
            linkedHashMap2.put("eventPort", 0L);
        }
        Object obj5 = map2.get("streams");
        List list = obj5 instanceof List ? (List) obj5 : null;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Map map3 = next instanceof Map ? (Map) next : map;
                if (map3 != null) {
                    Object obj6 = map3.get("type");
                    if (obj6 instanceof Number) {
                        number = (Number) obj6;
                    } else {
                        r13 = map;
                    }
                    if (r13 != 0) {
                        r13 = number;
                        int iIntValue2 = r13.intValue();
                        if (iIntValue2 == 96) {
                            it = it2;
                            jLongValue = jLongValue;
                            c = c2;
                            i = i2;
                            byte[] sessionAesKey16 = state.getSessionAesKey16();
                            if (sessionAesKey16 != null && (sessionEiv16 = state.getSessionEiv16()) != null) {
                                Object obj7 = map3.get("controlPort");
                                Number number3 = obj7 instanceof Number ? (Number) obj7 : null;
                                int iIntValue3 = number3 != null ? number3.intValue() : i;
                                Object obj8 = map3.get("ct");
                                Number number4 = obj8 instanceof Number ? (Number) obj8 : null;
                                int iIntValue4 = number4 != null ? number4.intValue() : 8;
                                AirPlayAudioReceiver audioReceiver = state.getAudioReceiver();
                                if (audioReceiver != null) {
                                    audioReceiver.stop();
                                }
                                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                objectRef.element = new AirPlayAudioReceiver(state.getRemoteAddr(), iIntValue3, new RaopAudioDecryptor(sessionAesKey16, sessionEiv16), iIntValue4, 44100, new Function4() { // from class: com.zcplay.ext.cinema.AirPlayRtspServer$$ExternalSyntheticLambda4
                                    public final Object invoke(Object obj9, Object obj10, Object obj11, Object obj12) {
                                        return AirPlayRtspServer.handleSetup$lambda$17(state, objectRef, this, (byte[]) obj9, ((Integer) obj10).intValue(), ((Integer) obj11).intValue(), ((Integer) obj12).intValue());
                                    }
                                }, this.onLog);
                                if (objectRef.element == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("audioRx");
                                    airPlayAudioReceiver = null;
                                } else {
                                    airPlayAudioReceiver = (AirPlayAudioReceiver) objectRef.element;
                                }
                                Pair<Integer, Integer> pairStart = airPlayAudioReceiver.start();
                                int iIntValue5 = ((Number) pairStart.component1()).intValue();
                                int iIntValue6 = ((Number) pairStart.component2()).intValue();
                                if (objectRef.element == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("audioRx");
                                    airPlayAudioReceiver2 = null;
                                } else {
                                    airPlayAudioReceiver2 = (AirPlayAudioReceiver) objectRef.element;
                                }
                                state.fpAssignSoundReceiver(airPlayAudioReceiver2);
                                Pair[] pairArr = new Pair[3];
                                pairArr[i] = TuplesKt.to("type", 96L);
                                pairArr[c] = TuplesKt.to("dataPort", Long.valueOf(iIntValue5));
                                pairArr[2] = TuplesKt.to("controlPort", Long.valueOf(iIntValue6));
                                arrayList.add(MapsKt.linkedMapOf(pairArr));
                            }
                        } else if (iIntValue2 != 110) {
                            it = it2;
                            jLongValue = jLongValue;
                            c = c2;
                            i = i2;
                        } else {
                            byte[] sessionAesKey17 = state.getSessionAesKey16();
                            if (sessionAesKey17 != null) {
                                Object obj9 = map3.get("streamConnectionID");
                                Number number5 = obj9 instanceof Number ? (Number) obj9 : null;
                                if (number5 != null) {
                                    jLongValue = number5.longValue();
                                }
                                AirPlayMirrorReceiver mirrorReceiver = state.getMirrorReceiver();
                                if (jLongValue != jLongValue && state.getMirrorActive() && (mirrorStreamId = state.getMirrorStreamId()) != null && mirrorStreamId.longValue() == jLongValue && mirrorReceiver != null && mirrorReceiver.getLocalPort() > 0) {
                                    Pair[] pairArr2 = new Pair[2];
                                    pairArr2[i2] = TuplesKt.to("type", 110L);
                                    pairArr2[c2] = TuplesKt.to("dataPort", Long.valueOf(mirrorReceiver.getLocalPort()));
                                    arrayList.add(MapsKt.linkedMapOf(pairArr2));
                                    jLongValue = jLongValue;
                                } else {
                                    c = c2;
                                    i = i2;
                                    final long jIncrementAndGet = nextMirrorSessionId.incrementAndGet();
                                    it = it2;
                                    AirPlayMirrorReceiver airPlayMirrorReceiver = new AirPlayMirrorReceiver(new MirrorStreamDecryptor(sessionAesKey17, jLongValue), new Function1() { // from class: com.zcplay.ext.cinema.AirPlayRtspServer$$ExternalSyntheticLambda1
                                        public final Object invoke(Object obj10) {
                                            return AirPlayRtspServer.handleSetup$lambda$14(state, jIncrementAndGet, this, (MirrorVideoConfig) obj10);
                                        }
                                    }, new Function4() { // from class: com.zcplay.ext.cinema.AirPlayRtspServer$$ExternalSyntheticLambda2
                                        public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                                            return AirPlayRtspServer.handleSetup$lambda$15(state, jIncrementAndGet, this, (byte[]) obj10, ((Integer) obj11).intValue(), ((Long) obj12).longValue(), ((Boolean) obj13).booleanValue());
                                        }
                                    }, new Function0() { // from class: com.zcplay.ext.cinema.AirPlayRtspServer$$ExternalSyntheticLambda3
                                        public final Object invoke() {
                                            return AirPlayRtspServer.handleSetup$lambda$16(state, jIncrementAndGet);
                                        }
                                    }, this.onLog);
                                    int iStart2 = airPlayMirrorReceiver.start();
                                    state.fpAssignFlipReceiver(airPlayMirrorReceiver);
                                    state.fpLaunchFlip(jLongValue, jIncrementAndGet);
                                    if (mirrorReceiver != null) {
                                        mirrorReceiver.stop();
                                    }
                                    Pair[] pairArr3 = new Pair[2];
                                    pairArr3[i] = TuplesKt.to("type", 110L);
                                    pairArr3[c] = TuplesKt.to("dataPort", Long.valueOf(iStart2));
                                    arrayList.add(MapsKt.linkedMapOf(pairArr3));
                                }
                            }
                            map = null;
                        }
                        jLongValue = jLongValue;
                        c2 = c;
                        i2 = i;
                        it2 = it;
                        map = null;
                    } else {
                        r13 = number;
                    }
                }
            }
            linkedHashMap.put("streams", arrayList);
        }
        headers.put("Content-Type", "application/x-apple-binary-plist");
        return new RtspHttpResponse(proto, 200, "OK", headers, CinemaBplist.INSTANCE.encode(linkedHashMap), false, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSetup$lambda$14(ConnectionState connectionState, long j, AirPlayRtspServer airPlayRtspServer, MirrorVideoConfig mirrorVideoConfig) {
        Intrinsics.checkNotNullParameter(mirrorVideoConfig, "it");
        if (connectionState.getMirrorSessionId() == j) {
            airPlayRtspServer.listener.onMirrorConfigFor(j, mirrorVideoConfig);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSetup$lambda$15(ConnectionState connectionState, long j, AirPlayRtspServer airPlayRtspServer, byte[] bArr, int i, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        if (connectionState.getMirrorSessionId() == j) {
            airPlayRtspServer.listener.onMirrorFrameFor(j, bArr, i, j2, z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSetup$lambda$16(ConnectionState connectionState, long j) {
        ConnectionState.endMirror$default(connectionState, j, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSetup$lambda$17(ConnectionState connectionState, Ref.ObjectRef objectRef, AirPlayRtspServer airPlayRtspServer, byte[] bArr, int i, int i2, int i3) {
        AirPlayAudioReceiver airPlayAudioReceiver;
        Intrinsics.checkNotNullParameter(bArr, "pcm");
        long jFpSoundFlipUid = connectionState.fpSoundFlipUid();
        if (jFpSoundFlipUid != 0) {
            AirPlayAudioReceiver audioReceiver = connectionState.getAudioReceiver();
            if (objectRef.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("audioRx");
                airPlayAudioReceiver = null;
            } else {
                airPlayAudioReceiver = (AirPlayAudioReceiver) objectRef.element;
            }
            if (audioReceiver == airPlayAudioReceiver) {
                airPlayRtspServer.listener.onMirrorAudioFor(jFpSoundFlipUid, bArr, i, i2, i3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    private final RtspHttpResponse handleTeardown(String proto, LinkedHashMap<String, String> headers, byte[] body, ConnectionState state) {
        boolean z;
        boolean z2;
        ConnectionState connectionState;
        if ((body.length == 0) || !CinemaBplist.INSTANCE.fpVerifyBinaryPlist(body)) {
            z = false;
            z2 = false;
        } else {
            Object objDecode = CinemaBplist.INSTANCE.decode(body);
            Map map = objDecode instanceof Map ? (Map) objDecode : null;
            Object obj = map != null ? map.get("streams") : null;
            List list = obj instanceof List ? (List) obj : null;
            if (list != null) {
                z = false;
                z2 = false;
                for (Object obj2 : list) {
                    Map map2 = obj2 instanceof Map ? (Map) obj2 : null;
                    Object obj3 = map2 != null ? map2.get("type") : null;
                    Number number = obj3 instanceof Number ? (Number) obj3 : null;
                    Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
                    if (numValueOf != null && numValueOf.intValue() == 96) {
                        z = true;
                    }
                    if (numValueOf != null && numValueOf.intValue() == 110) {
                        z2 = true;
                    }
                }
            } else {
                z = false;
                z2 = false;
            }
        }
        boolean z3 = (z || z2) ? false : true;
        if (z3) {
            headers.put("Connection", "close");
        }
        if (z) {
            AirPlayAudioReceiver audioReceiver = state.getAudioReceiver();
            if (audioReceiver != null) {
                audioReceiver.stop();
            }
            state.fpAssignSoundReceiver(null);
        }
        if (z2) {
            AirPlayMirrorReceiver mirrorReceiver = state.getMirrorReceiver();
            if (mirrorReceiver != null) {
                mirrorReceiver.stop();
            }
            state.fpAssignFlipReceiver(null);
            connectionState = state;
            ConnectionState.endMirror$default(connectionState, 0L, false, 3, null);
        } else {
            connectionState = state;
        }
        if (z3) {
            connectionState.cleanup(true);
        }
        return new RtspHttpResponse(proto, 200, "OK", headers, null, z3, 16, null);
    }

    private final RtspHttpResponse fpProcessScrub(String str, LinkedHashMap<String, String> linkedHashMap, String str2, String str3) {
        Double doubleOrNull;
        if (StringsKt.equals(str2, "POST", true)) {
            String strFpDecodeProbeParam = fpDecodeProbeParam(str3, "position");
            if (strFpDecodeProbeParam != null && (doubleOrNull = StringsKt.toDoubleOrNull(strFpDecodeProbeParam)) != null) {
                this.listener.onAirPlayVideoScrub(doubleOrNull.doubleValue());
            }
            return new RtspHttpResponse(str, 200, "OK", linkedHashMap, null, false, 48, null);
        }
        Triple<Double, Double, Double> tripleQueryAirPlayPlaybackState = this.listener.queryAirPlayPlaybackState();
        double dDoubleValue = ((Number) tripleQueryAirPlayPlaybackState.component1()).doubleValue();
        double dDoubleValue2 = ((Number) tripleQueryAirPlayPlaybackState.component2()).doubleValue();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str4 = String.format(Locale.US, "duration: %.6f\nposition: %.6f\n", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue), Double.valueOf(dDoubleValue2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        linkedHashMap.put("Content-Type", "text/parameters");
        Charset charset = StandardCharsets.US_ASCII;
        Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
        byte[] bytes = str4.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new RtspHttpResponse(str, 200, "OK", linkedHashMap, bytes, false, 32, null);
    }

    private final String fpDecodeProbeParam(String str, String str2) {
        String str3 = str;
        if (str3.length() == 0) {
            return null;
        }
        for (String str4 : StringsKt.split$default(str3, new char[]{'&'}, false, 0, 6, (Object) null)) {
            int iIndexOf$default = StringsKt.indexOf$default(str4, '=', 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                String strSubstring = str4.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (Intrinsics.areEqual(strSubstring, str2)) {
                    String strSubstring2 = str4.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    return strSubstring2;
                }
            }
        }
        return null;
    }

    public final void stop() {
        Unit unit;
        this.running.set(false);
        try {
            Result.Companion companion = Result.Companion;
            AirPlayRtspServer airPlayRtspServer = this;
            ServerSocket serverSocket = this.serverSocket;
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
        this.serverSocket = null;
        Thread thread = this.acceptThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.acceptThread = null;
        Iterator<Socket> it = this.clientSockets.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Socket next = it.next();
            try {
                Result.Companion companion3 = Result.Companion;
                AirPlayRtspServer airPlayRtspServer2 = this;
                next.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        this.clientSockets.clear();
        this.actualPort = 0;
    }
}
