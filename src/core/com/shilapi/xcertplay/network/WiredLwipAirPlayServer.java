package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WiredLwipAirPlayServer.kt */
@kotlin.Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000 M2\u00020\u0001:\u0003KLMB\u0013\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006JP\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-JW\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u0002002\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0000¢\u0006\u0002\b1J\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u000205J\r\u00106\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u00107J\u0006\u00108\u001a\u000203J\b\u00109\u001a\u000203H\u0016J \u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0015H\u0002J\u0018\u0010@\u001a\u0002032\u0006\u0010A\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u0011H\u0002J\u0010\u0010C\u001a\u0002032\u0006\u0010D\u001a\u00020\rH\u0002J\u0012\u0010E\u001a\u0002032\b\u0010D\u001a\u0004\u0018\u00010\rH\u0002J\b\u0010F\u001a\u000205H\u0002J \u0010G\u001a\u0002032\u0006\u0010A\u001a\u00020\u00152\u0006\u0010*\u001a\u00020+2\u0006\u0010H\u001a\u00020IH\u0002J\b\u0010J\u001a\u000203H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006N"}, d2 = {"Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer;", "Ljava/io/Closeable;", "backend", "Lcom/shilapi/xcertplay/network/LwipBackend;", "<init>", "(Lcom/shilapi/xcertplay/network/LwipBackend;)V", "()V", "active", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sessionsLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sessions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "attachment", "Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$Attachment;", "serverSocket", "Ljava/net/ServerSocket;", "bridge", "Lcom/shilapi/xcertplay/network/LwipNcmBridge;", "attachGeneration", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastAttachFailure", "getLastAttachFailure", "()Ljava/lang/String;", "attach", "Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$AttachResult;", "ncm", "Lcom/shilapi/xcertplay/transport/NcmUsbBridge;", "linkLocal", "hostMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "config", "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "pairings", "Lcom/shilapi/xcertplay/airplay/PairingStore;", "mfi", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "listener", "Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", "media", "Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", "attachPipe", "pipe", "Lcom/shilapi/xcertplay/network/EthernetFramePipe;", "attachPipe$shared", "detach", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isAttached", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "boundPort", "()Ljava/lang/Integer;", "announceNeighbor", "close", "bindControlPort", "stack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "address", "Ljava/net/InetAddress;", "preferredPort", "acceptLoop", "generation", "server", "addSession", "session", "removeSession", "closeSessionsLocked", "onTransportError", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "releaseLocked", "AttachResult", "Attachment", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WiredLwipAirPlayServer implements java.io.Closeable {
    private static final com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Companion Companion = new com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Companion(null);

    @java.lang.Deprecated
    public static final java.lang.String TAG = "xcertplay-usb";

    @java.lang.Deprecated
    public static final long TEARDOWN_FIN_FLUSH_MILLIS = 150;
    private final java.util.concurrent.atomic.AtomicBoolean active;
    private int attachGeneration;
    private volatile com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment attachment;
    private final com.shilapi.xcertplay.network.LwipBackend backend;
    private com.shilapi.xcertplay.network.LwipNcmBridge bridge;
    private volatile java.lang.String lastAttachFailure;
    private java.net.ServerSocket serverSocket;
    private final java.util.Set<com.shilapi.xcertplay.airplay.AirPlaySession> sessions;
    private final java.lang.Object sessionsLock;

    public WiredLwipAirPlayServer(com.shilapi.xcertplay.network.LwipBackend lwipBackend) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lwipBackend, "backend");
        this.backend = lwipBackend;
        this.active = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.sessionsLock = new java.lang.Object();
        this.sessions = new java.util.LinkedHashSet();
    }

    public /* synthetic */ WiredLwipAirPlayServer(com.shilapi.xcertplay.network.LwipNcmNative lwipNcmNative, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? com.shilapi.xcertplay.network.LwipNcmNative.INSTANCE : lwipNcmNative);
    }

    public WiredLwipAirPlayServer() {
        this(com.shilapi.xcertplay.network.LwipNcmNative.INSTANCE);
    }

    /* JADX INFO: compiled from: WiredLwipAirPlayServer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$AttachResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Started", "Failed", "Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$AttachResult$Failed;", "Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$AttachResult$Started;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AttachResult {
        public /* synthetic */ AttachResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: WiredLwipAirPlayServer.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$AttachResult$Started;", "Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$AttachResult;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Started extends com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult {
            public static final com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Started INSTANCE = new com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Started();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Started)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -262733860;
            }

            public java.lang.String toString() {
                return "Started";
            }

            private Started() {
                super(null);
            }
        }

        private AttachResult() {
        }

        /* JADX INFO: compiled from: WiredLwipAirPlayServer.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$AttachResult$Failed;", "Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$AttachResult;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failed extends com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult {
            private final java.lang.String message;

            public static /* synthetic */ com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed copy$default(com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed failed, java.lang.String str, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = failed.message;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getMessage() {
                return this.message;
            }

            public final com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed copy(java.lang.String message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                return new com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed(message);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed) && kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public java.lang.String toString() {
                return "Failed(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(java.lang.String str) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
                this.message = str;
            }

            public final java.lang.String getMessage() {
                return this.message;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WiredLwipAirPlayServer.kt */
    @kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003JQ\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$Attachment;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "config", "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "pairings", "Lcom/shilapi/xcertplay/airplay/PairingStore;", "mfi", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "listener", "Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", "media", "Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlayConfig;Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;Lcom/shilapi/xcertplay/airplay/PairingStore;Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;)V", "getConfig", "()Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "getIdentity", "()Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "getPairings", "()Lcom/shilapi/xcertplay/airplay/PairingStore;", "getMfi", "()Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "getListener", "()Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", "getMedia", "()Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", "getNetworkStack", "()Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class Attachment {
        private final com.shilapi.xcertplay.airplay.AirPlayConfig config;
        private final com.shilapi.xcertplay.airplay.AirPlayIdentity identity;
        private final com.shilapi.xcertplay.airplay.AirPlaySessionListener listener;
        private final com.shilapi.xcertplay.airplay.AirPlayMediaHandler media;
        private final com.shilapi.xcertplay.mfi.MfiAuthenticator mfi;
        private final com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack;
        private final com.shilapi.xcertplay.airplay.PairingStore pairings;

        public static /* synthetic */ com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment copy$default(com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment attachment, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                airPlayConfig = attachment.config;
            }
            if ((i & 2) != 0) {
                airPlayIdentity = attachment.identity;
            }
            if ((i & 4) != 0) {
                pairingStore = attachment.pairings;
            }
            if ((i & 8) != 0) {
                mfiAuthenticator = attachment.mfi;
            }
            if ((i & 16) != 0) {
                airPlaySessionListener = attachment.listener;
            }
            if ((i & 32) != 0) {
                airPlayMediaHandler = attachment.media;
            }
            if ((i & 64) != 0) {
                airPlayNetworkStack = attachment.networkStack;
            }
            com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler2 = airPlayMediaHandler;
            com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack2 = airPlayNetworkStack;
            com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener2 = airPlaySessionListener;
            com.shilapi.xcertplay.airplay.PairingStore pairingStore2 = pairingStore;
            return attachment.copy(airPlayConfig, airPlayIdentity, pairingStore2, mfiAuthenticator, airPlaySessionListener2, airPlayMediaHandler2, airPlayNetworkStack2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlayConfig getConfig() {
            return this.config;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlayIdentity getIdentity() {
            return this.identity;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final com.shilapi.xcertplay.airplay.PairingStore getPairings() {
            return this.pairings;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final com.shilapi.xcertplay.mfi.MfiAuthenticator getMfi() {
            return this.mfi;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlaySessionListener getListener() {
            return this.listener;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlayMediaHandler getMedia() {
            return this.media;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlayNetworkStack getNetworkStack() {
            return this.networkStack;
        }

        public final com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment copy(com.shilapi.xcertplay.airplay.AirPlayConfig config, com.shilapi.xcertplay.airplay.AirPlayIdentity identity, com.shilapi.xcertplay.airplay.PairingStore pairings, com.shilapi.xcertplay.mfi.MfiAuthenticator mfi, com.shilapi.xcertplay.airplay.AirPlaySessionListener listener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler media, com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identity, "identity");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairings, "pairings");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(media, "media");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkStack, "networkStack");
            return new com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment(config, identity, pairings, mfi, listener, media, networkStack);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment)) {
                return false;
            }
            com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment attachment = (com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.config, attachment.config) && kotlin.jvm.internal.Intrinsics.areEqual(this.identity, attachment.identity) && kotlin.jvm.internal.Intrinsics.areEqual(this.pairings, attachment.pairings) && kotlin.jvm.internal.Intrinsics.areEqual(this.mfi, attachment.mfi) && kotlin.jvm.internal.Intrinsics.areEqual(this.listener, attachment.listener) && kotlin.jvm.internal.Intrinsics.areEqual(this.media, attachment.media) && kotlin.jvm.internal.Intrinsics.areEqual(this.networkStack, attachment.networkStack);
        }

        public int hashCode() {
            int iHashCode = ((((this.config.hashCode() * 31) + this.identity.hashCode()) * 31) + this.pairings.hashCode()) * 31;
            com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator = this.mfi;
            return ((((((iHashCode + (mfiAuthenticator == null ? 0 : mfiAuthenticator.hashCode())) * 31) + this.listener.hashCode()) * 31) + this.media.hashCode()) * 31) + this.networkStack.hashCode();
        }

        public java.lang.String toString() {
            return "Attachment(config=" + this.config + ", identity=" + this.identity + ", pairings=" + this.pairings + ", mfi=" + this.mfi + ", listener=" + this.listener + ", media=" + this.media + ", networkStack=" + this.networkStack + ")";
        }

        public Attachment(com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "config");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairingStore, "pairings");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySessionListener, "listener");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayMediaHandler, "media");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayNetworkStack, "networkStack");
            this.config = airPlayConfig;
            this.identity = airPlayIdentity;
            this.pairings = pairingStore;
            this.mfi = mfiAuthenticator;
            this.listener = airPlaySessionListener;
            this.media = airPlayMediaHandler;
            this.networkStack = airPlayNetworkStack;
        }

        public final com.shilapi.xcertplay.airplay.AirPlayConfig getConfig() {
            return this.config;
        }

        public final com.shilapi.xcertplay.airplay.AirPlayIdentity getIdentity() {
            return this.identity;
        }

        public final com.shilapi.xcertplay.airplay.PairingStore fpFetchPairings() {
            return this.pairings;
        }

        public final com.shilapi.xcertplay.mfi.MfiAuthenticator fpFetchMfi() {
            return this.mfi;
        }

        public final com.shilapi.xcertplay.airplay.AirPlaySessionListener getListener() {
            return this.listener;
        }

        public final com.shilapi.xcertplay.airplay.AirPlayMediaHandler fpFetchMedia() {
            return this.media;
        }

        public final com.shilapi.xcertplay.airplay.AirPlayNetworkStack getNetworkStack() {
            return this.networkStack;
        }
    }

    /* JADX INFO: renamed from: fpFetchFinalMountFailure, reason: from getter */
    public final java.lang.String getLastAttachFailure() {
        return this.lastAttachFailure;
    }

    public final com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult attach(com.shilapi.xcertplay.transport.NcmUsbBridge ncm, java.lang.String linkLocal, byte[] hostMac, com.shilapi.xcertplay.airplay.AirPlayConfig config, com.shilapi.xcertplay.airplay.AirPlayIdentity identity, com.shilapi.xcertplay.airplay.PairingStore pairings, com.shilapi.xcertplay.mfi.MfiAuthenticator mfi, com.shilapi.xcertplay.airplay.AirPlaySessionListener listener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler media) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ncm, "ncm");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(linkLocal, "linkLocal");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostMac, "hostMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identity, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairings, "pairings");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(media, "media");
        return attachPipe$shared(com.shilapi.xcertplay.network.LwipNcmBridgeKt.fpAsEthernetSlicePipe(ncm), linkLocal, hostMac, config, identity, pairings, mfi, listener, media);
    }

    public final synchronized com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult attachPipe$shared(com.shilapi.xcertplay.network.EthernetFramePipe pipe, java.lang.String linkLocal, byte[] hostMac, com.shilapi.xcertplay.airplay.AirPlayConfig config, com.shilapi.xcertplay.airplay.AirPlayIdentity identity, com.shilapi.xcertplay.airplay.PairingStore pairings, com.shilapi.xcertplay.mfi.MfiAuthenticator mfi, final com.shilapi.xcertplay.airplay.AirPlaySessionListener listener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler media) {
        java.lang.Exception exc;
        com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed failed;
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pipe, "pipe");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(linkLocal, "linkLocal");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostMac, "hostMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identity, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairings, "pairings");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(media, "media");
        if (this.active.get()) {
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "replacing stale wired lwIP/NCM attachment");
            fpDropLocked();
        }
        boolean z2 = true;
        this.active.set(true);
        final int i = this.attachGeneration + 1;
        this.attachGeneration = i;
        try {
            java.net.Inet6Address inet6AddressFpDecodeLinkNativeIpv6 = com.shilapi.xcertplay.network.LwipNcmBridge.INSTANCE.fpDecodeLinkNativeIpv6(linkLocal);
            if (hostMac.length != 6) {
                throw new java.lang.IllegalArgumentException("hostMac must be 6 bytes".toString());
            }
            com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge = new com.shilapi.xcertplay.network.LwipNcmBridge(pipe, hostMac, inet6AddressFpDecodeLinkNativeIpv6, this.backend, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.WiredLwipAirPlayServer$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.network.WiredLwipAirPlayServer.attachPipe$lambda$1(this.f$0, i, listener, (java.lang.Throwable) obj);
                }
            });
            try {
                lwipNcmBridge.start();
                this.bridge = lwipNcmBridge;
                final java.net.ServerSocket serverSocketFpWireControlEp = fpWireControlEp(lwipNcmBridge.getNetworkStack(), inet6AddressFpDecodeLinkNativeIpv6, config.getPort());
                try {
                    z = true;
                    try {
                        this.attachment = new com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment(com.shilapi.xcertplay.airplay.AirPlayConfig.copy$default(config, null, null, null, null, null, null, false, serverSocketFpWireControlEp.getLocalPort(), 0, false, false, false, false, null, null, null, null, false, false, false, false, null, null, null, null, 33554303, null), identity, pairings, mfi, listener, media, lwipNcmBridge.getNetworkStack());
                        this.serverSocket = serverSocketFpWireControlEp;
                        try {
                            kotlin.Result.Companion companion = kotlin.Result.Companion;
                            com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer = this;
                            listener.onDebugLog("wired lwIP airplay listener ready family=IPv6 port=" + serverSocketFpWireControlEp.getLocalPort());
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th) {
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        }
                        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.WiredLwipAirPlayServer$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.acceptLoop(i, serverSocketFpWireControlEp);
                            }
                        }, "airplay-lwip-accept");
                        thread.setDaemon(true);
                        thread.start();
                        failed = com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Started.INSTANCE;
                    } catch (java.lang.Exception e) {
                        e = e;
                        exc = e;
                        z2 = z;
                        if (!z2) {
                            try {
                                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                                pipe.close();
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (java.lang.Throwable th2) {
                                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                            }
                        }
                        fpDropLocked();
                        this.lastAttachFailure = com.shilapi.xcertplay.network.CarPlayVpnService.INSTANCE.attachFailure$shared(exc);
                        java.lang.String message = exc.getMessage();
                        if (message == null) {
                            message = exc.getClass().getSimpleName();
                        }
                        kotlin.jvm.internal.Intrinsics.checkNotNull(message);
                        failed = new com.shilapi.xcertplay.network.WiredLwipAirPlayServer.AttachResult.Failed(message);
                    }
                } catch (java.lang.Exception e2) {
                    e = e2;
                    z = true;
                }
            } catch (java.lang.Exception e3) {
                exc = e3;
            }
        } catch (java.lang.Exception e4) {
            exc = e4;
            z2 = false;
        }
        return failed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit attachPipe$lambda$1(com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer, int i, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        wiredLwipAirPlayServer.fpOnLinkFault(i, airPlaySessionListener, th);
        return kotlin.Unit.INSTANCE;
    }

    public final synchronized void detach() {
        fpDropLocked();
    }

    public final boolean isAttached() {
        return this.active.get() && this.attachment != null;
    }

    public final java.lang.Integer fpBoundEp() {
        com.shilapi.xcertplay.airplay.AirPlayConfig config;
        com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment attachment = this.attachment;
        if (attachment == null || (config = attachment.getConfig()) == null) {
            return null;
        }
        return java.lang.Integer.valueOf(config.getPort());
    }

    public final void fpOpAnnounceNeighbor() {
        com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge = this.bridge;
        if (lwipNcmBridge != null) {
            lwipNcmBridge.fpTransmitUnsolicitedNeighborAdvertisement();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        detach();
    }

    private final java.net.ServerSocket fpWireControlEp(com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, java.net.InetAddress inetAddress, int i) throws java.net.BindException {
        java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(java.lang.Integer.valueOf(i));
        java.lang.Iterable iterableFpFetchPorts = com.shilapi.xcertplay.network.AirPlayPortSelector.INSTANCE.fpFetchPorts();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : iterableFpFetchPorts) {
            if (((java.lang.Number) obj).intValue() != i) {
                arrayList.add(obj);
            }
        }
        java.util.Iterator it = kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.plus(listListOf, arrayList), 0).iterator();
        java.net.BindException e = null;
        while (it.hasNext()) {
            try {
                java.net.ServerSocket serverSocketOpenServerSocket = airPlayNetworkStack.openServerSocket(inetAddress, ((java.lang.Number) it.next()).intValue(), 50);
                if (i != 0 && serverSocketOpenServerSocket.getLocalPort() != i) {
                    com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "lwIP AirPlay port " + i + " is in use; listening on " + serverSocketOpenServerSocket.getLocalPort() + " instead");
                }
                return serverSocketOpenServerSocket;
            } catch (java.net.BindException e2) {
                e = e2;
            }
        }
        if (e != null) {
            throw e;
        }
        throw new java.net.BindException("No lwIP AirPlay port available");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acceptLoop(int generation, java.net.ServerSocket server) {
        com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment attachment;
        com.shilapi.xcertplay.airplay.AirPlaySessionListener listener;
        com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        while (this.active.get()) {
            try {
                java.net.Socket socketAccept = server.accept();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(socketAccept, "accept(...)");
                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "wired lwIP airplay connection accepted from " + socketAccept.getRemoteSocketAddress());
                socketAccept.setTcpNoDelay(true);
                socketAccept.setKeepAlive(true);
                socketAccept.setSoLinger(true, 0);
                synchronized (this) {
                    if (!this.active.get() || generation != this.attachGeneration || this.serverSocket != server) {
                        try {
                            kotlin.Result.Companion companion = kotlin.Result.Companion;
                            com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer = this;
                            socketAccept.close();
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th) {
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        }
                        return;
                    }
                    final com.shilapi.xcertplay.network.WiredLwipAirPlayServer.Attachment attachment2 = this.attachment;
                    if (attachment2 == null) {
                        try {
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer2 = this;
                            socketAccept.close();
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th2) {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                        }
                        return;
                    }
                    try {
                        kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                        com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer3 = this;
                        attachment2.getListener().onDebugLog("airplay TCP accepted transport=lwip-ncm family=" + (socketAccept.getInetAddress() instanceof java.net.Inet6Address ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6 : com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4));
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (java.lang.Throwable th3) {
                        kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                    }
                    airPlaySession = new com.shilapi.xcertplay.airplay.AirPlaySession(socketAccept, attachment2.getConfig(), attachment2.getIdentity(), attachment2.fpFetchPairings(), attachment2.fpFetchMfi(), new com.shilapi.xcertplay.airplay.AirPlaySessionListener(this) { // from class: com.shilapi.xcertplay.network.WiredLwipAirPlayServer$acceptLoop$session$1$4
                        private final /* synthetic */ com.shilapi.xcertplay.airplay.AirPlaySessionListener $$delegate_0;
                        final /* synthetic */ com.shilapi.xcertplay.network.WiredLwipAirPlayServer this$0;

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public boolean getWantsTrace() {
                            return this.$$delegate_0.getWantsTrace();
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onCommand(com.shilapi.xcertplay.airplay.AirPlaySession session, java.lang.String type, java.util.Map<java.lang.String, ? extends java.lang.Object> params) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(params, "params");
                            this.$$delegate_0.onCommand(session, type, params);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onCornerMask(com.shilapi.xcertplay.airplay.AirPlaySession session, byte[] png, int displayWidth) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(png, "png");
                            this.$$delegate_0.onCornerMask(session, png, displayWidth);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onDebugLog(java.lang.String message) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                            this.$$delegate_0.onDebugLog(message);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onDeviceInfo(com.shilapi.xcertplay.airplay.AirPlaySession session, com.shilapi.xcertplay.airplay.AirPlayDeviceInfo info) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
                            this.$$delegate_0.onDeviceInfo(session, info);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onHostUiRequested(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                            this.$$delegate_0.onHostUiRequested(session);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onRemoteControlMessage(com.shilapi.xcertplay.airplay.AirPlaySession session, long streamId, java.util.Map<java.lang.String, ? extends java.lang.Object> message) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                            this.$$delegate_0.onRemoteControlMessage(session, streamId, message);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onSessionActive(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                            this.$$delegate_0.onSessionActive(session);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onTcpAccepted(com.shilapi.xcertplay.airplay.AirPlayTcpAccepted event) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(event, "event");
                            this.$$delegate_0.onTcpAccepted(event);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onTransportError(java.lang.String message) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                            this.$$delegate_0.onTransportError(message);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onVideoFrameRendered(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                            this.$$delegate_0.onVideoFrameRendered(session);
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onVideoPlaybackUiRequested(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                            this.$$delegate_0.onVideoPlaybackUiRequested(session);
                        }

                        {
                            this.this$0 = this;
                            this.$$delegate_0 = this.$current.getListener();
                        }

                        @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                        public void onSessionEnded(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                            this.this$0.fpDropSess(session);
                            this.$current.getListener().onSessionEnded(session);
                        }
                    }, attachment2.fpFetchMedia(), attachment2.getNetworkStack());
                    fpAppendSess(airPlaySession);
                    throw th;
                }
                airPlaySession.start();
            } catch (java.io.IOException e) {
                if (!this.active.get() || generation != this.attachGeneration || (attachment = this.attachment) == null || (listener = attachment.getListener()) == null) {
                    return;
                }
                fpOnLinkFault(generation, listener, e);
                return;
            }
        }
    }

    private final void fpAppendSess(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        synchronized (this.sessionsLock) {
            this.sessions.add(airPlaySession);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpDropSess(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        if (airPlaySession == null) {
            return;
        }
        synchronized (this.sessionsLock) {
            this.sessions.remove(airPlaySession);
        }
    }

    private final boolean fpShutSessionsLocked() {
        java.util.List list;
        synchronized (this.sessionsLock) {
            list = kotlin.collections.CollectionsKt.toList(this.sessions);
            this.sessions.clear();
        }
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((com.shilapi.xcertplay.airplay.AirPlaySession) it.next()).close();
            } catch (java.lang.Exception e) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Wired AirPlay session close failed", e);
            }
        }
        return !list.isEmpty();
    }

    private final void fpOnLinkFault(final int i, final com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, java.lang.Throwable th) {
        final java.lang.String message = th.getMessage();
        if (message == null) {
            message = th.getClass().getSimpleName();
        }
        com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", "Wired lwIP CarPlay transport stopped: " + message, th);
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.WiredLwipAirPlayServer$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.network.WiredLwipAirPlayServer.onTransportError$lambda$17(this.f$0, airPlaySessionListener, message, i);
            }
        }, "airplay-lwip-teardown");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTransportError$lambda$17(com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, java.lang.String str, int i) {
        synchronized (wiredLwipAirPlayServer) {
            if (i != wiredLwipAirPlayServer.attachGeneration) {
                return;
            }
            wiredLwipAirPlayServer.fpDropLocked();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            kotlin.jvm.internal.Intrinsics.checkNotNull(str);
            airPlaySessionListener.onTransportError(str);
        }
    }

    private final void fpDropLocked() {
        kotlin.Unit unit;
        kotlin.Unit unit2;
        this.attachGeneration++;
        this.active.set(false);
        this.attachment = null;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer = this;
            java.net.ServerSocket serverSocket = this.serverSocket;
            if (serverSocket != null) {
                serverSocket.close();
                unit2 = kotlin.Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            kotlin.Result.constructor-impl(unit2);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        this.serverSocket = null;
        if (fpShutSessionsLocked() && this.bridge != null) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer2 = this;
                java.lang.Thread.sleep(150L);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WiredLwipAirPlayServer wiredLwipAirPlayServer3 = this;
            com.shilapi.xcertplay.network.LwipNcmBridge lwipNcmBridge = this.bridge;
            if (lwipNcmBridge != null) {
                lwipNcmBridge.close();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        this.bridge = null;
    }

    /* JADX INFO: compiled from: WiredLwipAirPlayServer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/network/WiredLwipAirPlayServer$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TEARDOWN_FIN_FLUSH_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
