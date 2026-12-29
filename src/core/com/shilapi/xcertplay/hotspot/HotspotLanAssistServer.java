package com.shilapi.xcertplay.hotspot;

/* JADX INFO: compiled from: HotspotLanAssistServer.kt */
@kotlin.Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 E2\u00020\u0001:\u0004BCDEBK\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010(\u001a\u0004\u0018\u00010)2\b\b\u0002\u0010*\u001a\u00020\u001cJ\u0006\u0010+\u001a\u00020\fJ\u0006\u0010,\u001a\u00020\fJ\u0012\u0010-\u001a\u0004\u0018\u00010\u00102\u0006\u0010.\u001a\u00020\u001cH\u0002J\b\u0010/\u001a\u00020\fH\u0002J\u0010\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\u0017H\u0002J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0002J*\u00106\u001a\u0002032\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u0002092\u0010\b\u0002\u0010:\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007H\u0002J\u001a\u0010;\u001a\u0004\u0018\u0001052\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0002J\u0018\u0010@\u001a\u00020\f2\u0006\u0010>\u001a\u00020?2\u0006\u0010A\u001a\u000203H\u0002R\u001c\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006F"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotLanAssistServer;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "decodeQrImage", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;", "onShowCastScreenRequested", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onCredentialsReceived", "Lkotlin/Function2;", "Lcom/shilapi/xcertplay/hotspot/HotspotLanAssistServer$Source;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "server", "Ljava/net/ServerSocket;", "acceptThread", "Ljava/lang/Thread;", "pool", "Ljava/util/concurrent/ExecutorService;", "openSockets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/net/Socket;", "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closed", "idleTimeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getIdleTimeoutMillis", "()I", "setIdleTimeoutMillis", "(I)V", "onIdle", "getOnIdle", "()Lkotlin/jvm/functions/Function0;", "setOnIdle", "(Lkotlin/jvm/functions/Function0;)V", "isRunning", "()Z", "start", "Lcom/shilapi/xcertplay/hotspot/HotspotLanEndpoint;", "preferredPort", "stopAccepting", "stop", "bindSocket", "port", "acceptLoop", "handleClient", "socket", "route", "Lcom/shilapi/xcertplay/hotspot/HotspotLanAssistServer$HttpResponse;", "request", "Lcom/shilapi/xcertplay/hotspot/HotspotLanAssistServer$HttpRequest;", "jsonResponse", "status", "json", "Lorg/json/JSONObject;", "afterSend", "readHttpRequest", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "writeHttpResponse", "response", "Source", "HttpRequest", "HttpResponse", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotLanAssistServer {
    private static final int ACCEPT_POLL_MILLIS = 250;
    private static final int BACKLOG = 4;
    public static final int DEFAULT_IDLE_TIMEOUT_MILLIS = 300000;
    private static final int MAX_BODY_BYTES = 10485760;
    private static final int MAX_CONNECTIONS = 8;
    private static final int MAX_HEADER_BYTES = 16384;
    private static final byte[] MOBILE_ASSIST_HTML_BYTES;
    private static final byte TLS_HANDSHAKE = 22;
    private java.lang.Thread acceptThread;
    private volatile boolean closed;
    private final kotlin.jvm.functions.Function1<byte[], com.shilapi.xcertplay.network.CarHotspotSavedCredentials> decodeQrImage;
    private int idleTimeoutMillis;
    private final kotlin.jvm.functions.Function2<com.shilapi.xcertplay.network.CarHotspotSavedCredentials, com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source, kotlin.Unit> onCredentialsReceived;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onIdle;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> onShowCastScreenRequested;
    private final java.util.Set<java.net.Socket> openSockets;
    private java.util.concurrent.ExecutorService pool;
    private java.net.ServerSocket server;
    private java.lang.String token;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion INSTANCE = new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion(null);
    private static final java.util.List<java.lang.String> NON_LAN_PREFIXES = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"rmnet", "ccmni", "wwan", "pdp", "tun", "tap", "ppp", "dummy", "lo", "v4-", "clat", "ipsec", "vlan", "veth", "vt", "macvlan", "lxcbr", "br-", "docker", "virbr"});

    /* JADX INFO: compiled from: HotspotLanAssistServer.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotLanAssistServer$Source;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "QR_PHOTO", "MANUAL_FORM", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Source {
        QR_PHOTO,
        MANUAL_FORM;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source> getEntries() {
            return $ENTRIES;
        }
    }

    public HotspotLanAssistServer() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$1, reason: invalid class name */
    /* JADX INFO: compiled from: HotspotLanAssistServer.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<byte[], com.shilapi.xcertplay.network.CarHotspotSavedCredentials> {
        AnonymousClass1(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.hotspot.HotspotQrImageDecoder.class, "decodeCredentials", "decodeCredentials([B)Lcom/shilapi/xcertplay/network/CarHotspotSavedCredentials;", 0);
        }

        public final com.shilapi.xcertplay.network.CarHotspotSavedCredentials invoke(byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "p0");
            return ((com.shilapi.xcertplay.hotspot.HotspotQrImageDecoder) this.receiver).decodeCredentials(bArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HotspotLanAssistServer(kotlin.jvm.functions.Function1<? super byte[], com.shilapi.xcertplay.network.CarHotspotSavedCredentials> function1, kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function2<? super com.shilapi.xcertplay.network.CarHotspotSavedCredentials, ? super com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "decodeQrImage");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onShowCastScreenRequested");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onCredentialsReceived");
        this.decodeQrImage = function1;
        this.onShowCastScreenRequested = function0;
        this.onCredentialsReceived = function2;
        java.util.Set<java.net.Socket> setNewSetFromMap = java.util.Collections.newSetFromMap(new java.util.concurrent.ConcurrentHashMap());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        this.openSockets = setNewSetFromMap;
        this.token = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        this.closed = true;
        this.idleTimeoutMillis = DEFAULT_IDLE_TIMEOUT_MILLIS;
    }

    public /* synthetic */ HotspotLanAssistServer(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.AnonymousClass1 anonymousClass1, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function2 function2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.AnonymousClass1(com.shilapi.xcertplay.hotspot.HotspotQrImageDecoder.INSTANCE) : anonymousClass1, (i & 2) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$$ExternalSyntheticLambda4
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer._init_$lambda$0());
            }
        } : function0, (i & 4) != 0 ? new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$$ExternalSyntheticLambda5
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer._init_$lambda$1((com.shilapi.xcertplay.network.CarHotspotSavedCredentials) obj, (com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source) obj2);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$1(com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials, com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carHotspotSavedCredentials, "<unused var>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "<unused var>");
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: HotspotLanAssistServer.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotLanAssistServer$HttpRequest;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "method", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "path", "headers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "body", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[B)V", "getMethod", "()Ljava/lang/String;", "getPath", "getHeaders", "()Ljava/util/Map;", "getBody", "()[B", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class HttpRequest {
        private final byte[] body;
        private final java.util.Map<java.lang.String, java.lang.String> headers;
        private final java.lang.String method;
        private final java.lang.String path;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest copy$default(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest httpRequest, java.lang.String str, java.lang.String str2, java.util.Map map, byte[] bArr, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = httpRequest.method;
            }
            if ((i & 2) != 0) {
                str2 = httpRequest.path;
            }
            if ((i & 4) != 0) {
                map = httpRequest.headers;
            }
            if ((i & 8) != 0) {
                bArr = httpRequest.body;
            }
            return httpRequest.copy(str, str2, map, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getMethod() {
            return this.method;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getPath() {
            return this.path;
        }

        public final java.util.Map<java.lang.String, java.lang.String> component3() {
            return this.headers;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getBody() {
            return this.body;
        }

        public final com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest copy(java.lang.String method, java.lang.String path, java.util.Map<java.lang.String, java.lang.String> headers, byte[] body) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(headers, "headers");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
            return new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest(method, path, headers, body);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest)) {
                return false;
            }
            com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest httpRequest = (com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.method, httpRequest.method) && kotlin.jvm.internal.Intrinsics.areEqual(this.path, httpRequest.path) && kotlin.jvm.internal.Intrinsics.areEqual(this.headers, httpRequest.headers) && kotlin.jvm.internal.Intrinsics.areEqual(this.body, httpRequest.body);
        }

        public int hashCode() {
            return (((((this.method.hashCode() * 31) + this.path.hashCode()) * 31) + this.headers.hashCode()) * 31) + java.util.Arrays.hashCode(this.body);
        }

        public java.lang.String toString() {
            return "HttpRequest(method=" + this.method + ", path=" + this.path + ", headers=" + this.headers + ", body=" + java.util.Arrays.toString(this.body) + ")";
        }

        public HttpRequest(java.lang.String str, java.lang.String str2, java.util.Map<java.lang.String, java.lang.String> map, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "method");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "path");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "headers");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "body");
            this.method = str;
            this.path = str2;
            this.headers = map;
            this.body = bArr;
        }

        public final java.lang.String getMethod() {
            return this.method;
        }

        public final java.lang.String getPath() {
            return this.path;
        }

        public final java.util.Map<java.lang.String, java.lang.String> getHeaders() {
            return this.headers;
        }

        public final byte[] getBody() {
            return this.body;
        }
    }

    /* JADX INFO: compiled from: HotspotLanAssistServer.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003JC\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotLanAssistServer$HttpResponse;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "statusText", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "contentType", "body", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "afterSend", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;Ljava/lang/String;[BLkotlin/jvm/functions/Function0;)V", "getStatus", "()I", "getStatusText", "()Ljava/lang/String;", "getContentType", "getBody", "()[B", "getAfterSend", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class HttpResponse {
        private final kotlin.jvm.functions.Function0<kotlin.Unit> afterSend;
        private final byte[] body;
        private final java.lang.String contentType;
        private final int status;
        private final java.lang.String statusText;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse copy$default(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse httpResponse, int i, java.lang.String str, java.lang.String str2, byte[] bArr, kotlin.jvm.functions.Function0 function0, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = httpResponse.status;
            }
            if ((i2 & 2) != 0) {
                str = httpResponse.statusText;
            }
            if ((i2 & 4) != 0) {
                str2 = httpResponse.contentType;
            }
            if ((i2 & 8) != 0) {
                bArr = httpResponse.body;
            }
            if ((i2 & 16) != 0) {
                function0 = httpResponse.afterSend;
            }
            kotlin.jvm.functions.Function0 function1 = function0;
            java.lang.String str3 = str2;
            return httpResponse.copy(i, str, str3, bArr, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getStatusText() {
            return this.statusText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getContentType() {
            return this.contentType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getBody() {
            return this.body;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> component5() {
            return this.afterSend;
        }

        public final com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse copy(int status, java.lang.String statusText, java.lang.String contentType, byte[] body, kotlin.jvm.functions.Function0<kotlin.Unit> afterSend) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(statusText, "statusText");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(contentType, "contentType");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
            return new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse(status, statusText, contentType, body, afterSend);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse)) {
                return false;
            }
            com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse httpResponse = (com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse) other;
            return this.status == httpResponse.status && kotlin.jvm.internal.Intrinsics.areEqual(this.statusText, httpResponse.statusText) && kotlin.jvm.internal.Intrinsics.areEqual(this.contentType, httpResponse.contentType) && kotlin.jvm.internal.Intrinsics.areEqual(this.body, httpResponse.body) && kotlin.jvm.internal.Intrinsics.areEqual(this.afterSend, httpResponse.afterSend);
        }

        public int hashCode() {
            int iHashCode = ((((((java.lang.Integer.hashCode(this.status) * 31) + this.statusText.hashCode()) * 31) + this.contentType.hashCode()) * 31) + java.util.Arrays.hashCode(this.body)) * 31;
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.afterSend;
            return iHashCode + (function0 == null ? 0 : function0.hashCode());
        }

        public java.lang.String toString() {
            return "HttpResponse(status=" + this.status + ", statusText=" + this.statusText + ", contentType=" + this.contentType + ", body=" + java.util.Arrays.toString(this.body) + ", afterSend=" + this.afterSend + ")";
        }

        public HttpResponse(int i, java.lang.String str, java.lang.String str2, byte[] bArr, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "statusText");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "contentType");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "body");
            this.status = i;
            this.statusText = str;
            this.contentType = str2;
            this.body = bArr;
            this.afterSend = function0;
        }

        public /* synthetic */ HttpResponse(int i, java.lang.String str, java.lang.String str2, byte[] bArr, kotlin.jvm.functions.Function0 function0, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, str2, bArr, (i2 & 16) != 0 ? null : function0);
        }

        public final int getStatus() {
            return this.status;
        }

        public final java.lang.String getStatusText() {
            return this.statusText;
        }

        public final java.lang.String getContentType() {
            return this.contentType;
        }

        public final byte[] getBody() {
            return this.body;
        }

        public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchAfterTransmit() {
            return this.afterSend;
        }
    }

    public final void fpAssignIdleDeadlineMs(int i) {
        this.idleTimeoutMillis = i;
    }

    /* JADX INFO: renamed from: fpFetchIdleDeadlineMs, reason: from getter */
    public final int getIdleTimeoutMillis() {
        return this.idleTimeoutMillis;
    }

    public final void fpAssignOnIdle(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        this.onIdle = function0;
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchOnIdle() {
        return this.onIdle;
    }

    public final boolean isRunning() {
        return (this.closed || this.server == null) ? false : true;
    }

    public static /* synthetic */ com.shilapi.xcertplay.hotspot.HotspotLanEndpoint start$default(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return hotspotLanAssistServer.start(i);
    }

    public final com.shilapi.xcertplay.hotspot.HotspotLanEndpoint start(int preferredPort) {
        stop();
        java.net.ServerSocket serverSocketFpWirePipe = fpWirePipe(preferredPort);
        if (serverSocketFpWirePipe == null) {
            serverSocketFpWirePipe = preferredPort != 0 ? fpWirePipe(0) : null;
        }
        if (serverSocketFpWirePipe == null) {
            return null;
        }
        byte[] bArr = new byte[8];
        new java.security.SecureRandom().nextBytes(bArr);
        this.token = kotlin.collections.ArraysKt.joinToString$default(bArr, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$$ExternalSyntheticLambda6
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.start$lambda$2(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
        this.server = serverSocketFpWirePipe;
        this.pool = new java.util.concurrent.ThreadPoolExecutor(0, 8, 30L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.SynchronousQueue(), new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$$ExternalSyntheticLambda7
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.start$lambda$4(runnable);
            }
        });
        this.closed = false;
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() throws java.io.IOException {
                this.f$0.acceptLoop();
            }
        }, "hotspot-lan-assist");
        thread.setDaemon(true);
        thread.start();
        this.acceptThread = thread;
        return new com.shilapi.xcertplay.hotspot.HotspotLanEndpoint(serverSocketFpWirePipe.getLocalPort(), this.token);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence start$lambda$2(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread start$lambda$4(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "hotspot-lan-assist-conn");
        thread.setDaemon(true);
        return thread;
    }

    public final void fpHaltAccepting() {
        kotlin.Unit unit;
        this.closed = true;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer = this;
            java.net.ServerSocket serverSocket = this.server;
            if (serverSocket != null) {
                serverSocket.close();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        this.server = null;
    }

    public final void stop() {
        kotlin.Unit unit;
        this.closed = true;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer = this;
            java.net.ServerSocket serverSocket = this.server;
            if (serverSocket != null) {
                serverSocket.close();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        this.server = null;
        java.lang.Thread thread = this.acceptThread;
        this.acceptThread = null;
        java.util.concurrent.ExecutorService executorService = this.pool;
        if (executorService != null) {
            executorService.shutdown();
        }
        this.pool = null;
        for (java.net.Socket socket : this.openSockets) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer2 = this;
                socket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
        }
        if (thread == null || thread == java.lang.Thread.currentThread()) {
            return;
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer3 = this;
            thread.join(500L);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
    }

    private final java.net.ServerSocket fpWirePipe(int i) {
        java.net.ServerSocket serverSocket = new java.net.ServerSocket();
        try {
            try {
                serverSocket.setReuseAddress(true);
                serverSocket.setSoTimeout(java.lang.Math.min(this.idleTimeoutMillis, 250));
                serverSocket.bind(new java.net.InetSocketAddress(i), 4);
                return serverSocket;
            } catch (java.lang.Throwable unused) {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                serverSocket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                return null;
            }
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acceptLoop() throws java.io.IOException {
        long jNanoTime = java.lang.System.nanoTime();
        while (!this.closed) {
            final java.net.Socket socketAccept = null;
            try {
                java.net.ServerSocket serverSocket = this.server;
                if (serverSocket != null) {
                    socketAccept = serverSocket.accept();
                }
            } catch (java.net.SocketTimeoutException unused) {
                if (this.closed) {
                    return;
                }
                if (java.lang.System.nanoTime() - jNanoTime < java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(this.idleTimeoutMillis)) {
                    continue;
                } else {
                    stop();
                    kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.onIdle;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            } catch (java.lang.Throwable unused2) {
            }
            if (socketAccept == null) {
                return;
            }
            jNanoTime = java.lang.System.nanoTime();
            try {
                try {
                    java.util.concurrent.ExecutorService executorService = this.pool;
                    if (executorService != null) {
                        executorService.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() throws java.lang.Throwable {
                                this.f$0.handleClient(socketAccept);
                            }
                        });
                    } else {
                        socketAccept.close();
                    }
                } catch (java.util.concurrent.RejectedExecutionException unused3) {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    socketAccept.close();
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                }
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:72:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public final void handleClient(java.net.Socket socket) throws java.lang.Throwable {
        com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer;
        kotlin.jvm.functions.Function0<kotlin.Unit> function0FpFetchAfterTransmit;
        java.lang.Object obj;
        java.lang.Object objJsonResponse$default;
        this.openSockets.add(socket);
        if (this.closed) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer2 = this;
                socket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            this.openSockets.remove(socket);
            return;
        }
        try {
            try {
                java.net.Socket socket2 = socket;
                try {
                    java.net.Socket socket3 = socket2;
                    try {
                        try {
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer3 = this;
                            socket3.setSoTimeout(15000);
                            socket3.setTcpNoDelay(true);
                            java.io.OutputStream outputStream = socket3.getOutputStream();
                            java.io.InputStream inputStream = socket3.getInputStream();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                            kotlin.jvm.internal.Intrinsics.checkNotNull(outputStream);
                            com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest httpRequestFpScanHttpReq = fpScanHttpReq(inputStream, outputStream);
                            if (httpRequestFpScanHttpReq != null) {
                                try {
                                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                                    objJsonResponse$default = kotlin.Result.constructor-impl(route(httpRequestFpScanHttpReq));
                                } catch (java.lang.Throwable th2) {
                                    kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                                    objJsonResponse$default = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                                }
                                if (kotlin.Result.exceptionOrNull-impl(objJsonResponse$default) == null) {
                                    hotspotLanAssistServer = this;
                                } else {
                                    org.json.JSONObject jSONObjectPut = new org.json.JSONObject().put("ok", false).put(com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "internal_error");
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                    hotspotLanAssistServer = this;
                                    try {
                                        objJsonResponse$default = jsonResponse$default(hotspotLanAssistServer, 500, jSONObjectPut, null, 4, null);
                                    } catch (java.lang.Throwable th3) {
                                        th = th3;
                                        function0FpFetchAfterTransmit = null;
                                    }
                                }
                                com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse httpResponse = (com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse) objJsonResponse$default;
                                fpEmitHttpResp(outputStream, httpResponse);
                                try {
                                    kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                                    socket3.shutdownOutput();
                                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                } catch (java.lang.Throwable th4) {
                                    kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                                }
                                function0FpFetchAfterTransmit = httpResponse.fpFetchAfterTransmit();
                                try {
                                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                } catch (java.lang.Throwable th5) {
                                    th = th5;
                                    kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                }
                                kotlin.io.CloseableKt.closeFinally(socket2, (java.lang.Throwable) null);
                                hotspotLanAssistServer.openSockets.remove(socket);
                                if (function0FpFetchAfterTransmit != null) {
                                    try {
                                        kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                                        function0FpFetchAfterTransmit.invoke();
                                        obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                    } catch (java.lang.Throwable th6) {
                                        kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                                        obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th6));
                                    }
                                    kotlin.Result.box-impl(obj);
                                    return;
                                }
                                return;
                            }
                            kotlin.io.CloseableKt.closeFinally(socket2, (java.lang.Throwable) null);
                            this.openSockets.remove(socket);
                            return;
                        } catch (java.lang.Throwable th7) {
                            th = th7;
                            hotspotLanAssistServer = this;
                        }
                        kotlin.Result.Companion companion11 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        kotlin.io.CloseableKt.closeFinally(socket2, (java.lang.Throwable) null);
                        hotspotLanAssistServer.openSockets.remove(socket);
                        if (function0FpFetchAfterTransmit != null) {
                            kotlin.Result.Companion companion12 = kotlin.Result.Companion;
                            function0FpFetchAfterTransmit.invoke();
                            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            kotlin.Result.box-impl(obj);
                            return;
                        }
                        return;
                    } catch (java.lang.Throwable th8) {
                        th = th8;
                        java.lang.Throwable th9 = th;
                        try {
                            throw th9;
                        } catch (java.lang.Throwable th10) {
                            kotlin.io.CloseableKt.closeFinally(socket2, th9);
                            throw th10;
                        }
                    }
                    function0FpFetchAfterTransmit = null;
                } catch (java.lang.Throwable th11) {
                    th = th11;
                    hotspotLanAssistServer = this;
                }
            } catch (java.lang.Throwable th12) {
                th = th12;
                hotspotLanAssistServer = this;
                hotspotLanAssistServer.openSockets.remove(socket);
                throw th;
            }
        } catch (java.lang.Throwable th13) {
            th = th13;
            hotspotLanAssistServer.openSockets.remove(socket);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x02de  */
    private final com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse route(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest request) throws org.json.JSONException {
        java.lang.Object obj;
        com.shilapi.xcertplay.orchestration.ManualHotspotSecurity manualHotspotSecurity;
        java.lang.String lowerCase;
        java.lang.String strName;
        java.lang.Object obj2;
        java.lang.String strSubstringBefore$default = kotlin.text.StringsKt.substringBefore$default(request.getPath(), '?', (java.lang.String) null, 2, (java.lang.Object) null);
        java.lang.String str = "/h/" + this.token;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(strSubstringBefore$default, str)) {
            if (!kotlin.text.StringsKt.startsWith$default(strSubstringBefore$default, str + "/", false, 2, (java.lang.Object) null)) {
                byte[] bytes = "Not found".getBytes(kotlin.text.Charsets.UTF_8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse(404, "Not Found", "text/plain; charset=utf-8", bytes, null, 16, null);
            }
        }
        java.lang.String strTrim = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removePrefix(strSubstringBefore$default, str), new char[]{'/'});
        if (strTrim.length() == 0 && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "GET")) {
            return new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse(200, "OK", "text/html; charset=utf-8", MOBILE_ASSIST_HTML_BYTES, null, 16, null);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strTrim, "show-cast") && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "POST")) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer = this;
                java.lang.Boolean bool = (java.lang.Boolean) this.onShowCastScreenRequested.invoke();
                bool.booleanValue();
                obj2 = kotlin.Result.constructor-impl(bool);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj2)) {
                obj2 = false;
            }
            org.json.JSONObject jSONObjectPut = new org.json.JSONObject().put("ok", true).put("opened", ((java.lang.Boolean) obj2).booleanValue());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jsonResponse$default(this, 200, jSONObjectPut, null, 4, null);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strTrim, "decode-qr") && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "POST")) {
            if (request.getBody().length == 0) {
                org.json.JSONObject jSONObjectPut2 = new org.json.JSONObject().put("ok", false).put(com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "empty_image");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                return jsonResponse$default(this, 400, jSONObjectPut2, null, 4, null);
            }
            final com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials = (com.shilapi.xcertplay.network.CarHotspotSavedCredentials) this.decodeQrImage.invoke(request.getBody());
            if (carHotspotSavedCredentials == null) {
                org.json.JSONObject jSONObjectPut3 = new org.json.JSONObject().put("ok", false).put(com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "qr_not_found");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                return jsonResponse$default(this, 200, jSONObjectPut3, null, 4, null);
            }
            org.json.JSONObject jSONObjectPut4 = new org.json.JSONObject().put("ok", true).put("ssid", carHotspotSavedCredentials.getSsid()).put("security", carHotspotSavedCredentials.fpFetchSecurity().name());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
            return fpJsonResp(200, jSONObjectPut4, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.route$lambda$22(this.f$0, carHotspotSavedCredentials);
                }
            });
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strTrim, "submit") && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "POST")) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer2 = this;
                obj = kotlin.Result.constructor-impl(new org.json.JSONObject(new java.lang.String(request.getBody(), kotlin.text.Charsets.UTF_8)));
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            org.json.JSONObject jSONObject = (org.json.JSONObject) (kotlin.Result.isFailure-impl(obj) ? null : obj);
            if (jSONObject == null) {
                org.json.JSONObject jSONObjectPut5 = new org.json.JSONObject().put("ok", false).put(com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "invalid_json");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, "put(...)");
                return jsonResponse$default(this, 400, jSONObjectPut5, null, 4, null);
            }
            java.lang.String strOptString = jSONObject.optString("ssid");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            java.lang.String string = kotlin.text.StringsKt.trim(strOptString).toString();
            final com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials2 = com.shilapi.xcertplay.hotspot.WifiQrParser.INSTANCE.parse(string);
            if (carHotspotSavedCredentials2 != null) {
                org.json.JSONObject jSONObjectPut6 = new org.json.JSONObject().put("ok", true).put("ssid", carHotspotSavedCredentials2.getSsid()).put("security", carHotspotSavedCredentials2.fpFetchSecurity().name());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
                return fpJsonResp(200, jSONObjectPut6, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$$ExternalSyntheticLambda1
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.route$lambda$24(this.f$0, carHotspotSavedCredentials2);
                    }
                });
            }
            java.lang.String strOptString2 = jSONObject.optString("passphrase");
            java.lang.String strOptString3 = jSONObject.optString("security", "WPA2");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            java.util.Locale locale = java.util.Locale.ROOT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            java.lang.String upperCase = strOptString3.toUpperCase(locale);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString2);
            if (strOptString2.length() == 0) {
                manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.OPEN;
            } else if (kotlin.jvm.internal.Intrinsics.areEqual(upperCase, "WPA3")) {
                manualHotspotSecurity = com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3;
            } else {
                manualHotspotSecurity = kotlin.jvm.internal.Intrinsics.areEqual(upperCase, "WPA3_TRANSITION") ? com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA3_TRANSITION : com.shilapi.xcertplay.orchestration.ManualHotspotSecurity.WPA2;
            }
            com.shilapi.xcertplay.orchestration.ManualHotspotValidation.Error error = com.shilapi.xcertplay.orchestration.ManualHotspotValidation.INSTANCE.error(string, strOptString2);
            if (kotlin.text.StringsKt.isBlank(string) || error != null) {
                org.json.JSONObject jSONObjectPut7 = new org.json.JSONObject().put("ok", false);
                if (error == null || (strName = error.name()) == null) {
                    lowerCase = "invalid_credentials";
                } else {
                    java.util.Locale locale2 = java.util.Locale.ROOT;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
                    lowerCase = strName.toLowerCase(locale2);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase == null) {
                        lowerCase = "invalid_credentials";
                    }
                }
                org.json.JSONObject jSONObjectPut8 = jSONObjectPut7.put(com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, lowerCase);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut8, "put(...)");
                return jsonResponse$default(this, 200, jSONObjectPut8, null, 4, null);
            }
            final com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials3 = new com.shilapi.xcertplay.network.CarHotspotSavedCredentials(string, strOptString2, manualHotspotSecurity);
            org.json.JSONObject jSONObjectPut9 = new org.json.JSONObject().put("ok", true).put("ssid", carHotspotSavedCredentials3.getSsid()).put("security", carHotspotSavedCredentials3.fpFetchSecurity().name());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut9, "put(...)");
            return fpJsonResp(200, jSONObjectPut9, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$$ExternalSyntheticLambda2
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.route$lambda$25(this.f$0, carHotspotSavedCredentials3);
                }
            });
        }
        byte[] bytes2 = "Not found".getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse(404, "Not Found", "text/plain; charset=utf-8", bytes2, null, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit route$lambda$22(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer, com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials) {
        hotspotLanAssistServer.onCredentialsReceived.invoke(carHotspotSavedCredentials, com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source.QR_PHOTO);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit route$lambda$24(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer, com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials) {
        hotspotLanAssistServer.onCredentialsReceived.invoke(carHotspotSavedCredentials, com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source.MANUAL_FORM);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit route$lambda$25(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer, com.shilapi.xcertplay.network.CarHotspotSavedCredentials carHotspotSavedCredentials) {
        hotspotLanAssistServer.onCredentialsReceived.invoke(carHotspotSavedCredentials, com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Source.MANUAL_FORM);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse jsonResponse$default(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer hotspotLanAssistServer, int i, org.json.JSONObject jSONObject, kotlin.jvm.functions.Function0 function0, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        return hotspotLanAssistServer.fpJsonResp(i, jSONObject, function0);
    }

    private final com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse fpJsonResp(int i, org.json.JSONObject jSONObject, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        java.lang.String str = i == 200 ? "OK" : "Bad Request";
        java.lang.String string = jSONObject.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse(i, str, "application/json; charset=utf-8", bytes, function0);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    private final com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest fpScanHttpReq(java.io.InputStream inputStream, java.io.OutputStream outputStream) throws java.io.IOException {
        java.util.List listSplit$default;
        java.lang.Integer intOrNull;
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        char c = 0;
        while (byteArrayOutputStream.size() <= 16384) {
            try {
                int i = inputStream.read();
                if (i < 0) {
                    return null;
                }
                if (byteArrayOutputStream.size() == 0 && ((byte) i) == 22) {
                    return null;
                }
                byteArrayOutputStream.write(i);
                if (c == 0 && i == 13) {
                    c = 1;
                } else if (c == 1 && i == 10) {
                    c = 2;
                } else if (c == 2 && i == 13) {
                    c = 3;
                } else if (c == 3 && i == 10) {
                    c = 4;
                } else if (i == 13) {
                    c = 1;
                } else {
                    c = 0;
                }
                if (c == 4) {
                    break;
                }
            } catch (java.net.SocketTimeoutException unused) {
                return null;
            }
        }
        if (c != 4) {
            return null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
        java.util.List listSplit$default2 = kotlin.text.StringsKt.split$default(new java.lang.String(byteArray, 0, byteArray.length - 4, kotlin.text.Charsets.US_ASCII), new java.lang.String[]{"\r\n"}, false, 0, 6, (java.lang.Object) null);
        java.lang.String str = (java.lang.String) kotlin.collections.CollectionsKt.firstOrNull(listSplit$default2);
        if (str == null || (listSplit$default = kotlin.text.StringsKt.split$default(str, new char[]{' '}, false, 3, 2, (java.lang.Object) null)) == null || listSplit$default.size() < 2) {
            return null;
        }
        java.util.HashMap map = new java.util.HashMap();
        for (java.lang.String str2 : kotlin.collections.CollectionsKt.drop(listSplit$default2, 1)) {
            int iIndexOf$default = kotlin.text.StringsKt.indexOf$default(str2, ':', 0, false, 6, (java.lang.Object) null);
            if (iIndexOf$default > 0) {
                java.lang.String strSubstring = str2.substring(0, iIndexOf$default);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                java.lang.String string = kotlin.text.StringsKt.trim(strSubstring).toString();
                java.util.Locale locale = java.util.Locale.ROOT;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                java.lang.String lowerCase = string.toLowerCase(locale);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                java.lang.String strSubstring2 = str2.substring(iIndexOf$default + 1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                map.put(lowerCase, kotlin.text.StringsKt.trim(strSubstring2).toString());
            }
        }
        java.lang.String str3 = (java.lang.String) map.get("content-length");
        int iIntValue = (str3 == null || (intOrNull = kotlin.text.StringsKt.toIntOrNull(str3)) == null) ? 0 : intOrNull.intValue();
        if (iIntValue >= 0 && iIntValue <= 10485760) {
            java.lang.String str4 = (java.lang.String) map.get("expect");
            if (str4 != null && kotlin.text.StringsKt.equals(str4, "100-continue", true)) {
                byte[] bytes = "HTTP/1.1 100 Continue\r\n\r\n".getBytes(kotlin.text.Charsets.US_ASCII);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream.write(bytes);
                outputStream.flush();
            }
            byte[] bArr = new byte[iIntValue];
            int i2 = 0;
            while (i2 < iIntValue) {
                int i3 = inputStream.read(bArr, i2, iIntValue - i2);
                if (i3 <= 0) {
                    return null;
                }
                i2 += i3;
            }
            java.lang.String str5 = (java.lang.String) listSplit$default.get(0);
            java.util.Locale locale2 = java.util.Locale.ROOT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
            java.lang.String upperCase = str5.toUpperCase(locale2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return new com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpRequest(upperCase, (java.lang.String) listSplit$default.get(1), map, bArr);
        }
        return null;
    }

    private final void fpEmitHttpResp(java.io.OutputStream outputStream, com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.HttpResponse httpResponse) throws java.io.IOException {
        byte[] bytes = ("HTTP/1.1 " + httpResponse.getStatus() + ' ' + httpResponse.getStatusText() + "\r\nContent-Type: " + httpResponse.getContentType() + "\r\nContent-Length: " + httpResponse.getBody().length + "\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n").getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        outputStream.write(bytes);
        outputStream.write(httpResponse.getBody());
        outputStream.flush();
    }

    /* JADX INFO: compiled from: HotspotLanAssistServer.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0015J\u001f\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0002\b\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/hotspot/HotspotLanAssistServer$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "BACKLOG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_CONNECTIONS", "DEFAULT_IDLE_TIMEOUT_MILLIS", "ACCEPT_POLL_MILLIS", "MAX_HEADER_BYTES", "MAX_BODY_BYTES", "TLS_HANDSHAKE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "NON_LAN_PREFIXES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hotspotLanAddresses", "preferredInterface", "isExcludedInterface", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", "isExcludedInterface$common", "rankInterface", "preferred", "rankInterface$common", "MOBILE_ASSIST_HTML_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ java.util.List hotspotLanAddresses$default(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion companion, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.fpApLanAddresses(str);
        }

        public final java.util.List<java.lang.String> fpApLanAddresses(java.lang.String str) {
            java.lang.Object obj;
            java.lang.String string;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion companion2 = this;
                final java.lang.String str2 = null;
                if (str != null && (string = kotlin.text.StringsKt.trim(str).toString()) != null && string.length() > 0) {
                    str2 = string;
                }
                java.util.Enumeration<java.net.NetworkInterface> networkInterfaces = java.net.NetworkInterface.getNetworkInterfaces();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
                java.util.ArrayList list = java.util.Collections.list(networkInterfaces);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                obj = kotlin.Result.constructor-impl(kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.distinct(kotlin.sequences.SequencesKt.map(kotlin.sequences.SequencesKt.sortedWith(kotlin.sequences.SequencesKt.mapNotNull(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.flatMap(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.filter(kotlin.collections.CollectionsKt.asSequence(list), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$Companion$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion.hotspotLanAddresses$lambda$9$lambda$1((java.net.NetworkInterface) obj2));
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$Companion$$ExternalSyntheticLambda1
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion.hotspotLanAddresses$lambda$9$lambda$2(this.f$0, (java.net.NetworkInterface) obj2));
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$Companion$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion.hotspotLanAddresses$lambda$9$lambda$4((java.net.NetworkInterface) obj2);
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$Companion$$ExternalSyntheticLambda3
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion.hotspotLanAddresses$lambda$9$lambda$5((kotlin.Pair) obj2));
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$Companion$$ExternalSyntheticLambda4
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion.hotspotLanAddresses$lambda$9$lambda$6(this.f$0, str2, (kotlin.Pair) obj2);
                    }
                }), new java.util.Comparator() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$Companion$hotspotLanAddresses$lambda$9$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return kotlin.comparisons.ComparisonsKt.compareValues((java.lang.Integer) ((kotlin.Pair) t).getFirst(), (java.lang.Integer) ((kotlin.Pair) t2).getFirst());
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$Companion$$ExternalSyntheticLambda5
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion.hotspotLanAddresses$lambda$9$lambda$8((kotlin.Pair) obj2);
                    }
                }))));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = listEmptyList;
            }
            return (java.util.List) obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean hotspotLanAddresses$lambda$9$lambda$1(java.net.NetworkInterface networkInterface) {
            return (!networkInterface.isUp() || networkInterface.isLoopback() || networkInterface.isVirtual()) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean hotspotLanAddresses$lambda$9$lambda$2(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion companion, java.net.NetworkInterface networkInterface) {
            java.lang.String name = networkInterface.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return !companion.isExcludedInterface$common(name);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.sequences.Sequence hotspotLanAddresses$lambda$9$lambda$4(final java.net.NetworkInterface networkInterface) {
            java.util.Enumeration<java.net.InetAddress> inetAddresses = networkInterface.getInetAddresses();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
            java.util.ArrayList list = java.util.Collections.list(inetAddresses);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            return kotlin.sequences.SequencesKt.map(kotlin.collections.CollectionsKt.asSequence(list), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hotspot.HotspotLanAssistServer$Companion$$ExternalSyntheticLambda6
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion.hotspotLanAddresses$lambda$9$lambda$4$lambda$3(networkInterface, (java.net.InetAddress) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Pair hotspotLanAddresses$lambda$9$lambda$4$lambda$3(java.net.NetworkInterface networkInterface, java.net.InetAddress inetAddress) {
            return kotlin.TuplesKt.to(networkInterface.getName(), inetAddress);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean hotspotLanAddresses$lambda$9$lambda$5(kotlin.Pair pair) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, "<destruct>");
            java.net.InetAddress inetAddress = (java.net.InetAddress) pair.component2();
            if (!(inetAddress instanceof java.net.Inet4Address)) {
                return false;
            }
            java.net.Inet4Address inet4Address = (java.net.Inet4Address) inetAddress;
            return (inet4Address.isLoopbackAddress() || inet4Address.isLinkLocalAddress()) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Pair hotspotLanAddresses$lambda$9$lambda$6(com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.Companion companion, java.lang.String str, kotlin.Pair pair) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, "<destruct>");
            java.lang.String str2 = (java.lang.String) pair.component1();
            java.net.InetAddress inetAddress = (java.net.InetAddress) pair.component2();
            kotlin.jvm.internal.Intrinsics.checkNotNull(inetAddress, "null cannot be cast to non-null type java.net.Inet4Address");
            java.lang.String hostAddress = ((java.net.Inet4Address) inetAddress).getHostAddress();
            if (hostAddress == null) {
                return null;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(str2);
            return kotlin.TuplesKt.to(java.lang.Integer.valueOf(companion.rankInterface$common(str2, str)), hostAddress);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.String hotspotLanAddresses$lambda$9$lambda$8(kotlin.Pair pair) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return (java.lang.String) pair.getSecond();
        }

        public final boolean isExcludedInterface$common(java.lang.String name) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            java.util.Locale locale = java.util.Locale.ROOT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            java.lang.String lowerCase = name.toLowerCase(locale);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            java.util.List list = com.shilapi.xcertplay.hotspot.HotspotLanAssistServer.NON_LAN_PREFIXES;
            if ((list instanceof java.util.Collection) && list.isEmpty()) {
                return false;
            }
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                if (kotlin.text.StringsKt.startsWith$default(lowerCase, (java.lang.String) it.next(), false, 2, (java.lang.Object) null)) {
                    return true;
                }
            }
            return false;
        }

        public final int rankInterface$common(java.lang.String name, java.lang.String preferred) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            java.util.Locale locale = java.util.Locale.ROOT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            java.lang.String lowerCase = name.toLowerCase(locale);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (preferred != null && kotlin.text.StringsKt.equals(lowerCase, preferred, true)) {
                return 0;
            }
            if (kotlin.text.StringsKt.startsWith$default(lowerCase, "ap", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "swlan", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "softap", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "uap", false, 2, (java.lang.Object) null)) {
                return 1;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, "wlan1") || kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, "wlan2")) {
                return 2;
            }
            if (kotlin.text.StringsKt.startsWith$default(lowerCase, "wlan", false, 2, (java.lang.Object) null)) {
                return 3;
            }
            return kotlin.text.StringsKt.startsWith$default(lowerCase, "p2p", false, 2, (java.lang.Object) null) ? 4 : 5;
        }
    }

    static {
        byte[] bytes = "<!DOCTYPE html>\n<html lang=\"zh-CN\">\n<head>\n<meta charset=\"utf-8\">\n<meta name=\"viewport\" content=\"width=device-width,initial-scale=1,maximum-scale=1,user-scalable=no\">\n<title>ZCarPlay Hotspot</title>\n<style>\n:root{color-scheme:dark;--bg:#0E121B;--card:#181E2C;--border:#2A3348;--text:#F2F5FA;--muted:#98A3B8;--accent:#3B82F6;--ok:#10B981;--err:#F43F5E}\n*{box-sizing:border-box;-webkit-tap-highlight-color:transparent}\nbody{margin:0;padding:18px 16px 36px;background:var(--bg);color:var(--text);font:15px/1.5 -apple-system,BlinkMacSystemFont,\"Segoe UI\",Roboto,sans-serif}\n.wrap{max-width:440px;margin:0 auto}\nh1{font-size:21px;margin:6px 0 6px}\n.sub{color:var(--muted);font-size:13.5px;margin:0 0 16px}\n.card{background:var(--card);border:1px solid var(--border);border-radius:16px;padding:16px;margin-bottom:14px}\n.btn{display:flex;align-items:center;justify-content:center;width:100%;min-height:52px;border-radius:12px;border:none;font-size:16px;font-weight:600;cursor:pointer;padding:12px 16px;text-align:center}\n.btn-primary{background:var(--accent);color:#fff}\n.btn-secondary{background:#232B3E;color:var(--text);border:1px solid var(--border);margin-top:10px;font-size:14.5px;min-height:46px}\n.btn:disabled{opacity:.55}\ninput,select{width:100%;height:46px;border-radius:10px;border:1px solid var(--border);background:#101521;color:var(--text);padding:0 12px;font-size:15px;margin-top:8px}\nlabel{display:block;font-size:13px;color:var(--muted);margin-top:10px}\n.status{display:none;border-radius:12px;padding:13px 14px;margin-bottom:14px;font-size:14.5px;font-weight:500;word-break:break-word}\n.status.ok{display:block;background:rgba(16,185,129,.16);border:1px solid var(--ok);color:#A7F3D0}\n.status.err{display:block;background:rgba(244,63,94,.16);border:1px solid var(--err);color:#FECDD3}\n.status.busy{display:block;background:rgba(59,130,246,.16);border:1px solid var(--accent);color:#BFDBFE}\ndetails summary{cursor:pointer;font-weight:600;font-size:14.5px;color:var(--text);outline:none}\n.file-in{display:none}\n</style>\n</head>\n<body>\n<div class=\"wrap\">\n  <h1 id=\"t_title\">车机热点自动填入</h1>\n  <p class=\"sub\" id=\"t_sub\">拍一下车机「投屏」界面的二维码，自动识别热点名称与密码并填入 ZCarPlay（车机无需打字）。</p>\n  <div id=\"status\" class=\"status\"></div>\n\n  <div class=\"card\">\n    <button type=\"button\" id=\"btnSnap\" class=\"btn btn-primary\">📸 车机亮出二维码并打开相机拍照</button>\n    <button type=\"button\" id=\"btnPick\" class=\"btn btn-secondary\">🖼️ 从手机相册选择刚拍的二维码照片</button>\n    <input id=\"inCam\" class=\"file-in\" type=\"file\" accept=\"image/*\" capture=\"environment\">\n    <input id=\"inGallery\" class=\"file-in\" type=\"file\" accept=\"image/*\">\n  </div>\n\n  <div class=\"card\">\n    <details id=\"manualBox\">\n      <summary id=\"t_manual\">⌨️ 或在手机上粘贴 / 输入热点密码</summary>\n      <label id=\"t_ssid_lbl\">热点名称（SSID，也可直接粘贴 WIFI:... 文本）</label>\n      <input id=\"inSsid\" type=\"text\" autocomplete=\"off\" autocapitalize=\"none\" spellcheck=\"false\" placeholder=\"例如 ZEEKR_XXXX\">\n      <label id=\"t_pwd_lbl\">热点密码（iOS「设置 → Wi-Fi → ⓘ → 密码」可一键拷贝）</label>\n      <input id=\"inPwd\" type=\"text\" autocomplete=\"off\" autocapitalize=\"none\" spellcheck=\"false\" placeholder=\"8-63 位热点密码\">\n      <label id=\"t_sec_lbl\">加密方式</label>\n      <select id=\"inSec\">\n        <option value=\"WPA2\" selected>WPA2 / WPA</option>\n        <option value=\"WPA3_TRANSITION\">WPA2 / WPA3 混合</option>\n        <option value=\"WPA3\">WPA3 (SAE)</option>\n      </select>\n      <button type=\"button\" id=\"btnSubmit\" class=\"btn btn-secondary\" style=\"margin-top:14px;background:var(--accent);color:#fff;border:none\">发送到车机 ZCarPlay</button>\n    </details>\n  </div>\n</div>\n<script>\n(function(){\n  var zh = (navigator.language || 'zh').toLowerCase().indexOf('zh') === 0;\n  var S = zh ? {\n    title:'车机热点自动填入',\n    sub:'拍一下车机「投屏」界面的二维码，自动识别热点名称与密码并填入 ZCarPlay（车机无需打字）。',\n    snap:'📸 车机亮出二维码并打开相机拍照',\n    pick:'🖼️ 从手机相册选择刚拍的二维码照片',\n    manual:'⌨️ 或在手机上粘贴 / 输入热点密码',\n    ssidLbl:'热点名称（SSID，也可直接粘贴 WIFI:... 文本）',\n    pwdLbl:'热点密码（iOS「设置 → Wi-Fi → ⓘ → 密码」可一键拷贝）',\n    secLbl:'加密方式',\n    send:'发送到车机 ZCarPlay',\n    working:'正在上传并识别二维码，请稍候…',\n    saving:'正在发送到车机…',\n    okPrefix:'✅ 已成功填入 ZCarPlay：',\n    okSuffix:'。现在可直接返回车机 ZCarPlay 连接无线 CarPlay！',\n    qrMiss:'未能识别到热点二维码，请靠近车机二维码重新拍一张清晰照片，或在下方粘贴输入。',\n    invalid:'热点名称或密码格式不正确（加密热点密码需 8–63 位）。',\n    netErr:'与车机连接中断，请确认手机仍连在车机热点上后重试。'\n  } : {\n    title:'Auto-Fill Car Hotspot',\n    sub:'Snap the Wi-Fi QR code on the car casting screen to fill SSID and password into ZCarPlay automatically.',\n    snap:'📸 Show QR on Car & Open Camera',\n    pick:'🖼️ Choose QR Photo from Library',\n    manual:'⌨️ Or Paste / Type Hotspot Details',\n    ssidLbl:'Hotspot Name (SSID)',\n    pwdLbl:'Password (tap Password in iOS Wi-Fi settings to copy)',\n    secLbl:'Security',\n    send:'Send to ZCarPlay',\n    working:'Decoding Wi-Fi QR code…',\n    saving:'Sending to car…',\n    okPrefix:'✅ Saved to ZCarPlay: ',\n    okSuffix:'. Return to ZCarPlay on the car screen to start CarPlay!',\n    qrMiss:'Could not detect a Wi-Fi QR code. Move closer to the QR code and try again, or enter below.',\n    invalid:'Invalid hotspot name or password (WPA2/WPA3 requires 8–63 characters).',\n    netErr:'Connection to head unit lost. Make sure your iPhone stays on the car hotspot.'\n  };\n  document.getElementById('t_title').textContent = S.title;\n  document.getElementById('t_sub').textContent = S.sub;\n  document.getElementById('btnSnap').textContent = S.snap;\n  document.getElementById('btnPick').textContent = S.pick;\n  document.getElementById('t_manual').textContent = S.manual;\n  document.getElementById('t_ssid_lbl').textContent = S.ssidLbl;\n  document.getElementById('t_pwd_lbl').textContent = S.pwdLbl;\n  document.getElementById('t_sec_lbl').textContent = S.secLbl;\n  document.getElementById('btnSubmit').textContent = S.send;\n\n  var st = document.getElementById('status');\n  function showStatus(cls, msg){ st.className = 'status ' + cls; st.textContent = msg; }\n\n  var inCam = document.getElementById('inCam');\n  var inGallery = document.getElementById('inGallery');\n  document.getElementById('btnSnap').onclick = function(){\n    try { fetch('./show-cast', {method:'POST', keepalive:true}).catch(function(){}); } catch(e){}\n    inCam.value = '';\n    inCam.click();\n  };\n  document.getElementById('btnPick').onclick = function(){\n    inGallery.value = '';\n    inGallery.click();\n  };\n\n  function compressImage(file, cb){\n    if (!window.FileReader || !window.Image) { cb(file); return; }\n    var url = URL.createObjectURL(file);\n    var img = new Image();\n    img.onload = function(){\n      try {\n        var maxSide = 1440;\n        var w = img.naturalWidth || img.width, h = img.naturalHeight || img.height;\n        if (w > maxSide || h > maxSide) {\n          var r = Math.min(maxSide / w, maxSide / h);\n          w = Math.round(w * r); h = Math.round(h * r);\n        }\n        var c = document.createElement('canvas');\n        c.width = w; c.height = h;\n        var ctx = c.getContext('2d');\n        ctx.drawImage(img, 0, 0, w, h);\n        URL.revokeObjectURL(url);\n        if (c.toBlob) {\n          c.toBlob(function(blob){ cb(blob || file); }, 'image/jpeg', 0.9);\n        } else {\n          cb(file);\n        }\n      } catch(e) { URL.revokeObjectURL(url); cb(file); }\n    };\n    img.onerror = function(){ URL.revokeObjectURL(url); cb(file); };\n    img.src = url;\n  }\n\n  function handleFile(file){\n    if (!file) return;\n    showStatus('busy', S.working);\n    compressImage(file, function(payload){\n      fetch('./decode-qr', {\n        method: 'POST',\n        headers: {'Content-Type': 'application/octet-stream'},\n        body: payload\n      }).then(function(r){ return r.json(); }).then(function(res){\n        if (res && res.ok) {\n          showStatus('ok', S.okPrefix + res.ssid + ' (' + res.security + ')' + S.okSuffix);\n        } else {\n          showStatus('err', S.qrMiss);\n          document.getElementById('manualBox').open = true;\n        }\n      }).catch(function(){ showStatus('err', S.netErr); });\n    });\n  }\n  inCam.onchange = function(){ handleFile(inCam.files && inCam.files[0]); };\n  inGallery.onchange = function(){ handleFile(inGallery.files && inGallery.files[0]); };\n\n  document.getElementById('btnSubmit').onclick = function(){\n    var ssid = document.getElementById('inSsid').value || '';\n    var pwd = document.getElementById('inPwd').value || '';\n    var sec = document.getElementById('inSec').value || 'WPA2';\n    showStatus('busy', S.saving);\n    fetch('./submit', {\n      method: 'POST',\n      headers: {'Content-Type': 'application/json'},\n      body: JSON.stringify({ssid: ssid, passphrase: pwd, security: sec})\n    }).then(function(r){ return r.json(); }).then(function(res){\n      if (res && res.ok) {\n        showStatus('ok', S.okPrefix + res.ssid + ' (' + res.security + ')' + S.okSuffix);\n      } else {\n        showStatus('err', S.invalid);\n      }\n    }).catch(function(){ showStatus('err', S.netErr); });\n  };\n})();\n</script>\n</body>\n</html>".getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        MOBILE_ASSIST_HTML_BYTES = bytes;
    }
}
