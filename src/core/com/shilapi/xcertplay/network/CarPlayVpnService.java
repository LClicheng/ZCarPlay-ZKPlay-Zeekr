package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarPlayVpnService.kt */
@kotlin.Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u0000 J2\u00020\u0001:\u0004GHIJB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\\\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020!0\u00122\n\b\u0002\u0010/\u001a\u0004\u0018\u000100J\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u0002022\u0006\u00104\u001a\u000200J\u0006\u00105\u001a\u000206J\r\u00107\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u00108J\b\u00109\u001a\u000202H\u0016J\u0018\u0010:\u001a\u0002022\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u000eH\u0002J\u0018\u0010=\u001a\u0002022\u0006\u0010;\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u0010H\u0002J\u0010\u0010?\u001a\u0002022\u0006\u0010@\u001a\u00020\fH\u0002J\u0012\u0010A\u001a\u0002022\b\u0010@\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010B\u001a\u000202H\u0002J \u0010C\u001a\u0002022\u0006\u0010;\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+2\u0006\u0010D\u001a\u00020EH\u0002J\b\u0010F\u001a\u000202H\u0002R\u0012\u0010\u0004\u001a\u00060\u0005R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006K"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayVpnService;", "Landroid/app/Service;", "<init>", "()V", "binder", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$LocalBinder;", "active", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sessionsLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sessions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "attachment", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$AirPlayAttachment;", "serverSocket", "Ljava/net/ServerSocket;", "additionalServers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "attachGeneration", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastAttachFailure", "getLastAttachFailure", "()Ljava/lang/String;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "attachWireless", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult;", "bindAddress", "Ljava/net/InetAddress;", "config", "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "pairings", "Lcom/shilapi/xcertplay/airplay/PairingStore;", "mfi", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "listener", "Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", "media", "Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", "additionalBindAddresses", "listenerIdentity", "Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;", "detach", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "detachWireless", "owner", "isAttached", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "boundPort", "()Ljava/lang/Integer;", "onDestroy", "startAirPlayServer", "generation", "replacement", "acceptLoop", "server", "addSession", "session", "removeSession", "closeSessionsLocked", "onTransportError", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "releaseLocked", "LocalBinder", "AttachResult", "AirPlayAttachment", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayVpnService extends android.app.Service {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.CarPlayVpnService.Companion INSTANCE = new com.shilapi.xcertplay.network.CarPlayVpnService.Companion(null);
    private static final java.lang.String TAG = "xcertplay-usb";
    private int attachGeneration;
    private volatile com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment attachment;
    private volatile java.lang.String lastAttachFailure;
    private java.net.ServerSocket serverSocket;
    private final com.shilapi.xcertplay.network.CarPlayVpnService.LocalBinder binder = new com.shilapi.xcertplay.network.CarPlayVpnService.LocalBinder();
    private final java.util.concurrent.atomic.AtomicBoolean active = new java.util.concurrent.atomic.AtomicBoolean(false);
    private final java.lang.Object sessionsLock = new java.lang.Object();
    private final java.util.Set<com.shilapi.xcertplay.airplay.AirPlaySession> sessions = new java.util.LinkedHashSet();
    private java.util.List<? extends java.net.ServerSocket> additionalServers = kotlin.collections.CollectionsKt.emptyList();

    /* JADX INFO: compiled from: CarPlayVpnService.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayVpnService$LocalBinder;", "Landroid/os/Binder;", "<init>", "(Lcom/shilapi/xcertplay/network/CarPlayVpnService;)V", "service", "Lcom/shilapi/xcertplay/network/CarPlayVpnService;", "getService", "()Lcom/shilapi/xcertplay/network/CarPlayVpnService;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class LocalBinder extends android.os.Binder {
        public LocalBinder() {
        }

        /* JADX INFO: renamed from: getService, reason: from getter */
        public final com.shilapi.xcertplay.network.CarPlayVpnService getThis$0() {
            return com.shilapi.xcertplay.network.CarPlayVpnService.this;
        }
    }

    /* JADX INFO: compiled from: CarPlayVpnService.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Started", "AlreadyStarted", "Failed", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult$AlreadyStarted;", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult$Failed;", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult$Started;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class AttachResult {
        public /* synthetic */ AttachResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: CarPlayVpnService.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult$Started;", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Started extends com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult {
            public static final com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Started INSTANCE = new com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Started();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Started)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1118797777;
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

        /* JADX INFO: compiled from: CarPlayVpnService.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult$AlreadyStarted;", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AlreadyStarted extends com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult {
            public static final com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.AlreadyStarted INSTANCE = new com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.AlreadyStarted();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.AlreadyStarted)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 233601977;
            }

            public java.lang.String toString() {
                return "AlreadyStarted";
            }

            private AlreadyStarted() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: CarPlayVpnService.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult$Failed;", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$AttachResult;", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failed extends com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult {
            private final java.lang.String message;

            public static /* synthetic */ com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed copy$default(com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed failed, java.lang.String str, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = failed.message;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getMessage() {
                return this.message;
            }

            public final com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed copy(java.lang.String message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                return new com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed(message);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed) && kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed) other).message);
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
    /* JADX INFO: compiled from: CarPlayVpnService.kt */
    @kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0013HÆ\u0003Jm\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u000208HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00069"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayVpnService$AirPlayAttachment;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address", "Ljava/net/InetAddress;", "config", "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "pairings", "Lcom/shilapi/xcertplay/airplay/PairingStore;", "mfi", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "listener", "Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", "media", "Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", "additionalAddresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "listenerIdentity", "Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;", "<init>", "(Ljava/net/InetAddress;Lcom/shilapi/xcertplay/airplay/AirPlayConfig;Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;Lcom/shilapi/xcertplay/airplay/PairingStore;Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;Ljava/util/List;Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;)V", "getAddress", "()Ljava/net/InetAddress;", "getConfig", "()Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "getIdentity", "()Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "getPairings", "()Lcom/shilapi/xcertplay/airplay/PairingStore;", "getMfi", "()Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "getListener", "()Lcom/shilapi/xcertplay/airplay/AirPlaySessionListener;", "getMedia", "()Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", "getAdditionalAddresses", "()Ljava/util/List;", "getListenerIdentity", "()Lcom/shilapi/xcertplay/airplay/AirPlayListenerIdentity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class AirPlayAttachment {
        private final java.util.List<java.net.InetAddress> additionalAddresses;
        private final java.net.InetAddress address;
        private final com.shilapi.xcertplay.airplay.AirPlayConfig config;
        private final com.shilapi.xcertplay.airplay.AirPlayIdentity identity;
        private final com.shilapi.xcertplay.airplay.AirPlaySessionListener listener;
        private final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity listenerIdentity;
        private final com.shilapi.xcertplay.airplay.AirPlayMediaHandler media;
        private final com.shilapi.xcertplay.mfi.MfiAuthenticator mfi;
        private final com.shilapi.xcertplay.airplay.PairingStore pairings;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment copy$default(com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment airPlayAttachment, java.net.InetAddress inetAddress, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, java.util.List list, com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                inetAddress = airPlayAttachment.address;
            }
            if ((i & 2) != 0) {
                airPlayConfig = airPlayAttachment.config;
            }
            if ((i & 4) != 0) {
                airPlayIdentity = airPlayAttachment.identity;
            }
            if ((i & 8) != 0) {
                pairingStore = airPlayAttachment.pairings;
            }
            if ((i & 16) != 0) {
                mfiAuthenticator = airPlayAttachment.mfi;
            }
            if ((i & 32) != 0) {
                airPlaySessionListener = airPlayAttachment.listener;
            }
            if ((i & 64) != 0) {
                airPlayMediaHandler = airPlayAttachment.media;
            }
            if ((i & 128) != 0) {
                list = airPlayAttachment.additionalAddresses;
            }
            if ((i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
                airPlayListenerIdentity = airPlayAttachment.listenerIdentity;
            }
            java.util.List list2 = list;
            com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity2 = airPlayListenerIdentity;
            com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener2 = airPlaySessionListener;
            com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler2 = airPlayMediaHandler;
            com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator2 = mfiAuthenticator;
            com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity2 = airPlayIdentity;
            return airPlayAttachment.copy(inetAddress, airPlayConfig, airPlayIdentity2, pairingStore, mfiAuthenticator2, airPlaySessionListener2, airPlayMediaHandler2, list2, airPlayListenerIdentity2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.net.InetAddress getAddress() {
            return this.address;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlayConfig getConfig() {
            return this.config;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlayIdentity getIdentity() {
            return this.identity;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final com.shilapi.xcertplay.airplay.PairingStore getPairings() {
            return this.pairings;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final com.shilapi.xcertplay.mfi.MfiAuthenticator getMfi() {
            return this.mfi;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlaySessionListener getListener() {
            return this.listener;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlayMediaHandler getMedia() {
            return this.media;
        }

        public final java.util.List<java.net.InetAddress> component8() {
            return this.additionalAddresses;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity getListenerIdentity() {
            return this.listenerIdentity;
        }

        public final com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment copy(java.net.InetAddress address, com.shilapi.xcertplay.airplay.AirPlayConfig config, com.shilapi.xcertplay.airplay.AirPlayIdentity identity, com.shilapi.xcertplay.airplay.PairingStore pairings, com.shilapi.xcertplay.mfi.MfiAuthenticator mfi, com.shilapi.xcertplay.airplay.AirPlaySessionListener listener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler media, java.util.List<? extends java.net.InetAddress> additionalAddresses, com.shilapi.xcertplay.airplay.AirPlayListenerIdentity listenerIdentity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(identity, "identity");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairings, "pairings");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(listener, "listener");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(media, "media");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(additionalAddresses, "additionalAddresses");
            return new com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment(address, config, identity, pairings, mfi, listener, media, additionalAddresses, listenerIdentity);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment)) {
                return false;
            }
            com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment airPlayAttachment = (com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.address, airPlayAttachment.address) && kotlin.jvm.internal.Intrinsics.areEqual(this.config, airPlayAttachment.config) && kotlin.jvm.internal.Intrinsics.areEqual(this.identity, airPlayAttachment.identity) && kotlin.jvm.internal.Intrinsics.areEqual(this.pairings, airPlayAttachment.pairings) && kotlin.jvm.internal.Intrinsics.areEqual(this.mfi, airPlayAttachment.mfi) && kotlin.jvm.internal.Intrinsics.areEqual(this.listener, airPlayAttachment.listener) && kotlin.jvm.internal.Intrinsics.areEqual(this.media, airPlayAttachment.media) && kotlin.jvm.internal.Intrinsics.areEqual(this.additionalAddresses, airPlayAttachment.additionalAddresses) && kotlin.jvm.internal.Intrinsics.areEqual(this.listenerIdentity, airPlayAttachment.listenerIdentity);
        }

        public int hashCode() {
            int iHashCode = ((((((this.address.hashCode() * 31) + this.config.hashCode()) * 31) + this.identity.hashCode()) * 31) + this.pairings.hashCode()) * 31;
            com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator = this.mfi;
            int iHashCode2 = (((((((iHashCode + (mfiAuthenticator == null ? 0 : mfiAuthenticator.hashCode())) * 31) + this.listener.hashCode()) * 31) + this.media.hashCode()) * 31) + this.additionalAddresses.hashCode()) * 31;
            com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity = this.listenerIdentity;
            return iHashCode2 + (airPlayListenerIdentity != null ? airPlayListenerIdentity.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "AirPlayAttachment(address=" + this.address + ", config=" + this.config + ", identity=" + this.identity + ", pairings=" + this.pairings + ", mfi=" + this.mfi + ", listener=" + this.listener + ", media=" + this.media + ", additionalAddresses=" + this.additionalAddresses + ", listenerIdentity=" + this.listenerIdentity + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public AirPlayAttachment(java.net.InetAddress inetAddress, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, java.util.List<? extends java.net.InetAddress> list, com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "address");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "config");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairingStore, "pairings");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySessionListener, "listener");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayMediaHandler, "media");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "additionalAddresses");
            this.address = inetAddress;
            this.config = airPlayConfig;
            this.identity = airPlayIdentity;
            this.pairings = pairingStore;
            this.mfi = mfiAuthenticator;
            this.listener = airPlaySessionListener;
            this.media = airPlayMediaHandler;
            this.additionalAddresses = list;
            this.listenerIdentity = airPlayListenerIdentity;
        }

        public final java.net.InetAddress getAddress() {
            return this.address;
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

        public /* synthetic */ AirPlayAttachment(java.net.InetAddress inetAddress, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, java.util.List list, com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(inetAddress, airPlayConfig, airPlayIdentity, pairingStore, mfiAuthenticator, airPlaySessionListener, airPlayMediaHandler, (i & 128) != 0 ? kotlin.collections.CollectionsKt.emptyList() : list, (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? null : airPlayListenerIdentity);
        }

        public final java.util.List<java.net.InetAddress> fpFetchAdditionalAddresses() {
            return this.additionalAddresses;
        }

        public final com.shilapi.xcertplay.airplay.AirPlayListenerIdentity fpFetchSinkIdentity() {
            return this.listenerIdentity;
        }
    }

    /* JADX INFO: renamed from: fpFetchFinalMountFailure, reason: from getter */
    public final java.lang.String getLastAttachFailure() {
        return this.lastAttachFailure;
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        return this.binder;
    }

    public final synchronized com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult fpMountRadio(java.net.InetAddress inetAddress, com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore, com.shilapi.xcertplay.mfi.MfiAuthenticator mfiAuthenticator, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, com.shilapi.xcertplay.airplay.AirPlayMediaHandler airPlayMediaHandler, java.util.List<? extends java.net.InetAddress> list, com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity) {
        com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed failed;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "bindAddress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "config");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairingStore, "pairings");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySessionListener, "listener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayMediaHandler, "media");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "additionalBindAddresses");
        if (this.active.get()) {
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "replacing stale local-only Wi-Fi attachment");
            fpDropLocked();
        }
        this.active.set(true);
        int i = this.attachGeneration + 1;
        this.attachGeneration = i;
        try {
            fpLaunchAirStreamSrv(i, new com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment(inetAddress, airPlayConfig, airPlayIdentity, pairingStore, mfiAuthenticator, airPlaySessionListener, airPlayMediaHandler, list, airPlayListenerIdentity));
            failed = com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Started.INSTANCE;
        } catch (java.lang.Exception e) {
            fpDropLocked();
            this.lastAttachFailure = INSTANCE.attachFailure$shared(e);
            java.lang.String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(message);
            failed = new com.shilapi.xcertplay.network.CarPlayVpnService.AttachResult.Failed(message);
        }
        return failed;
    }

    public final synchronized void detach() {
        fpDropLocked();
    }

    public final synchronized void fpUnmountRadio(com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayListenerIdentity, "owner");
        com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment airPlayAttachment = this.attachment;
        if ((airPlayAttachment != null ? airPlayAttachment.fpFetchSinkIdentity() : null) == airPlayListenerIdentity) {
            fpDropLocked();
        }
    }

    public final boolean isAttached() {
        return this.active.get() && this.attachment != null;
    }

    public final java.lang.Integer fpBoundEp() {
        com.shilapi.xcertplay.airplay.AirPlayConfig config;
        com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment airPlayAttachment = this.attachment;
        if (airPlayAttachment == null || (config = airPlayAttachment.getConfig()) == null) {
            return null;
        }
        return java.lang.Integer.valueOf(config.getPort());
    }

    @Override // android.app.Service
    public void onDestroy() {
        detach();
        super.onDestroy();
    }

    private final void fpLaunchAirStreamSrv(final int i, com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment airPlayAttachment) {
        java.util.List listBindAll$default;
        if (airPlayAttachment.fpFetchAdditionalAddresses().isEmpty()) {
            listBindAll$default = kotlin.collections.CollectionsKt.listOf(com.shilapi.xcertplay.network.AirPlayPortSelector.bind$default(com.shilapi.xcertplay.network.AirPlayPortSelector.INSTANCE, airPlayAttachment.getAddress(), airPlayAttachment.getConfig().getPort(), null, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.network.CarPlayVpnService$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return com.shilapi.xcertplay.network.CarPlayVpnService.startAirPlayServer$lambda$0(((java.lang.Integer) obj).intValue(), ((java.lang.Integer) obj2).intValue());
                }
            }, 4, null));
        } else {
            listBindAll$default = com.shilapi.xcertplay.network.AirPlayPortSelector.bindAll$default(com.shilapi.xcertplay.network.AirPlayPortSelector.INSTANCE, kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.listOf(airPlayAttachment.getAddress()), airPlayAttachment.fpFetchAdditionalAddresses()), airPlayAttachment.getConfig().getPort(), null, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.network.CarPlayVpnService$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return com.shilapi.xcertplay.network.CarPlayVpnService.startAirPlayServer$lambda$1(((java.lang.Integer) obj).intValue(), ((java.lang.Integer) obj2).intValue());
                }
            }, 4, null);
        }
        java.net.ServerSocket serverSocket = (java.net.ServerSocket) kotlin.collections.CollectionsKt.first(listBindAll$default);
        this.attachment = com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment.copy$default(airPlayAttachment, null, com.shilapi.xcertplay.airplay.AirPlayConfig.copy$default(airPlayAttachment.getConfig(), null, null, null, null, null, null, false, serverSocket.getLocalPort(), 0, false, false, false, false, null, null, null, null, false, false, false, false, null, null, null, null, 33554303, null), null, null, null, null, null, null, null, 509, null);
        this.serverSocket = serverSocket;
        java.util.List<java.net.ServerSocket> list = listBindAll$default;
        this.additionalServers = kotlin.collections.CollectionsKt.drop(list, 1);
        for (final java.net.ServerSocket serverSocket2 : list) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService = this;
                com.shilapi.xcertplay.airplay.AirPlaySessionListener listener = airPlayAttachment.getListener();
                java.lang.String str = serverSocket2.getInetAddress() instanceof java.net.Inet6Address ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6 : com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4;
                listener.onDebugLog("airplay listener ready family=" + str + " port=" + serverSocket2.getLocalPort());
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayVpnService$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.acceptLoop(i, serverSocket2);
                }
            }, "airplay-accept");
            thread.setDaemon(true);
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startAirPlayServer$lambda$0(int i, int i2) {
        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "AirPlay port " + i + " is in use; listening on " + i2 + " instead");
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit startAirPlayServer$lambda$1(int i, int i2) {
        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "AirPlay port " + i + " is in use; listening on " + i2 + " instead");
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acceptLoop(int generation, java.net.ServerSocket server) {
        com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment airPlayAttachment;
        com.shilapi.xcertplay.airplay.AirPlaySessionListener listener;
        com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession;
        while (this.active.get()) {
            try {
                java.net.Socket socketAccept = server.accept();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(socketAccept, "accept(...)");
                long jNanoTime = java.lang.System.nanoTime();
                com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "airplay connection accepted from " + socketAccept.getRemoteSocketAddress());
                socketAccept.setTcpNoDelay(true);
                socketAccept.setKeepAlive(true);
                socketAccept.setSoLinger(true, 0);
                synchronized (this) {
                    if (this.active.get() && generation == this.attachGeneration) {
                        if (this.serverSocket != server) {
                            java.util.List<? extends java.net.ServerSocket> list = this.additionalServers;
                            if (!(list instanceof java.util.Collection) || !list.isEmpty()) {
                                java.util.Iterator<T> it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((java.net.ServerSocket) it.next()) == server) {
                                        }
                                    }
                                }
                            }
                        }
                        final com.shilapi.xcertplay.network.CarPlayVpnService.AirPlayAttachment airPlayAttachment2 = this.attachment;
                        if (airPlayAttachment2 == null) {
                            socketAccept.close();
                            return;
                        }
                        java.net.InetAddress inetAddress = socketAccept.getInetAddress();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inetAddress, "getInetAddress(...)");
                        java.net.InetAddress localAddress = socketAccept.getLocalAddress();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(localAddress, "getLocalAddress(...)");
                        final boolean zFpVerifyInnerAirStreamPeer = com.shilapi.xcertplay.airplay.AirPlayTcpAcceptedKt.fpVerifyInnerAirStreamPeer(inetAddress, localAddress);
                        com.shilapi.xcertplay.airplay.AirPlayListenerIdentity airPlayListenerIdentityFpFetchSinkIdentity = airPlayAttachment2.fpFetchSinkIdentity();
                        if (airPlayListenerIdentityFpFetchSinkIdentity != null) {
                            airPlayAttachment2.getListener().onTcpAccepted(new com.shilapi.xcertplay.airplay.AirPlayTcpAccepted(airPlayListenerIdentityFpFetchSinkIdentity, zFpVerifyInnerAirStreamPeer, jNanoTime));
                        }
                        try {
                            kotlin.Result.Companion companion = kotlin.Result.Companion;
                            com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService = this;
                            airPlayAttachment2.getListener().onDebugLog("airplay TCP accepted family=" + (socketAccept.getInetAddress() instanceof java.net.Inet6Address ? com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV6 : com.shilapi.xcertplay.network.HotspotAddressPolicy.FAMILY_IPV4));
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th) {
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        }
                        airPlaySession = new com.shilapi.xcertplay.airplay.AirPlaySession(socketAccept, airPlayAttachment2.getConfig(), airPlayAttachment2.getIdentity(), airPlayAttachment2.fpFetchPairings(), airPlayAttachment2.fpFetchMfi(), new com.shilapi.xcertplay.airplay.AirPlaySessionListener(zFpVerifyInnerAirStreamPeer, this) { // from class: com.shilapi.xcertplay.network.CarPlayVpnService$acceptLoop$session$1$4
                            private final /* synthetic */ com.shilapi.xcertplay.airplay.AirPlaySessionListener $$delegate_0;
                            final /* synthetic */ boolean $internalPeer;
                            final /* synthetic */ com.shilapi.xcertplay.network.CarPlayVpnService this$0;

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

                            {
                                this.$internalPeer = zFpVerifyInnerAirStreamPeer;
                                this.this$0 = this;
                                this.$$delegate_0 = this.$current.getListener();
                            }

                            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                            public void onSessionActive(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                                if (this.$current.fpFetchSinkIdentity() == null || !this.$internalPeer) {
                                    this.$current.getListener().onSessionActive(session);
                                }
                            }

                            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                            public void onRemoteControlMessage(com.shilapi.xcertplay.airplay.AirPlaySession session, long streamId, java.util.Map<java.lang.String, ? extends java.lang.Object> message) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                                this.$current.getListener().onRemoteControlMessage(session, streamId, message);
                            }

                            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                            public void onVideoPlaybackUiRequested(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                                this.$current.getListener().onVideoPlaybackUiRequested(session);
                            }

                            @Override // com.shilapi.xcertplay.airplay.AirPlaySessionListener
                            public void onSessionEnded(com.shilapi.xcertplay.airplay.AirPlaySession session) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                                this.this$0.fpDropSess(session);
                                if (this.$current.fpFetchSinkIdentity() == null || !this.$internalPeer) {
                                    this.$current.getListener().onSessionEnded(session);
                                }
                            }
                        }, airPlayAttachment2.fpFetchMedia(), null, 128, null);
                        fpAppendSess(airPlaySession);
                    }
                    socketAccept.close();
                    return;
                }
                airPlaySession.start();
            } catch (java.io.IOException e) {
                if (!this.active.get() || generation != this.attachGeneration || (airPlayAttachment = this.attachment) == null || (listener = airPlayAttachment.getListener()) == null) {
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

    private final void fpShutSessionsLocked() {
        synchronized (this.sessionsLock) {
            java.util.Iterator it = kotlin.collections.CollectionsKt.toList(this.sessions).iterator();
            while (it.hasNext()) {
                try {
                    ((com.shilapi.xcertplay.airplay.AirPlaySession) it.next()).close();
                } catch (java.lang.Exception e) {
                    com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "AirPlay session replacement failed", e);
                }
            }
            this.sessions.clear();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpOnLinkFault(final int i, final com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, java.lang.Throwable th) {
        final java.lang.String message = th.getMessage();
        if (message == null) {
            message = th.getClass().getSimpleName();
        }
        com.shilapi.xcertplay.DiagnosticLog.e("xcertplay-usb", "CarPlay transport stopped: " + message, th);
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarPlayVpnService$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.network.CarPlayVpnService.onTransportError$lambda$17(this.f$0, airPlaySessionListener, message, i);
            }
        }, "airplay-teardown");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTransportError$lambda$17(com.shilapi.xcertplay.network.CarPlayVpnService carPlayVpnService, com.shilapi.xcertplay.airplay.AirPlaySessionListener airPlaySessionListener, java.lang.String str, int i) {
        synchronized (carPlayVpnService) {
            if (i != carPlayVpnService.attachGeneration) {
                return;
            }
            carPlayVpnService.fpDropLocked();
            int i2 = carPlayVpnService.attachGeneration;
            kotlin.jvm.internal.Intrinsics.checkNotNull(str);
            airPlaySessionListener.onTransportError(str);
            synchronized (carPlayVpnService) {
                if (carPlayVpnService.attachGeneration == i2 && !carPlayVpnService.active.get()) {
                    carPlayVpnService.stopSelf();
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    private final void fpDropLocked() throws java.io.IOException {
        this.attachGeneration++;
        this.active.set(false);
        this.attachment = null;
        java.net.ServerSocket serverSocket = this.serverSocket;
        if (serverSocket != null) {
            serverSocket.close();
        }
        this.serverSocket = null;
        java.util.Iterator<T> it = this.additionalServers.iterator();
        while (it.hasNext()) {
            ((java.net.ServerSocket) it.next()).close();
        }
        this.additionalServers = kotlin.collections.CollectionsKt.emptyList();
        fpShutSessionsLocked();
    }

    /* JADX INFO: compiled from: CarPlayVpnService.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0000¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayVpnService$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "selectTunnelInterface", "Lcom/shilapi/xcertplay/network/CarPlayVpnService$Companion$TunnelCandidate;", "address", "Ljava/net/Inet6Address;", "interfaces", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "selectTunnelInterface$shared", "attachFailure", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "attachFailure$shared", "TunnelCandidate", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: compiled from: CarPlayVpnService.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/network/CarPlayVpnService$Companion$TunnelCandidate;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "addresses", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/net/InetAddress;", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "getName", "()Ljava/lang/String;", "getIndex", "()I", "getAddresses", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TunnelCandidate {
            private final java.util.List<java.net.InetAddress> addresses;
            private final int index;
            private final java.lang.String name;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate copy$default(com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate tunnelCandidate, java.lang.String str, int i, java.util.List list, int i2, java.lang.Object obj) {
                if ((i2 & 1) != 0) {
                    str = tunnelCandidate.name;
                }
                if ((i2 & 2) != 0) {
                    i = tunnelCandidate.index;
                }
                if ((i2 & 4) != 0) {
                    list = tunnelCandidate.addresses;
                }
                return tunnelCandidate.copy(str, i, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getName() {
                return this.name;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getIndex() {
                return this.index;
            }

            public final java.util.List<java.net.InetAddress> component3() {
                return this.addresses;
            }

            public final com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate copy(java.lang.String name, int index, java.util.List<? extends java.net.InetAddress> addresses) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(addresses, "addresses");
                return new com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate(name, index, addresses);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate)) {
                    return false;
                }
                com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate tunnelCandidate = (com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate) other;
                return kotlin.jvm.internal.Intrinsics.areEqual(this.name, tunnelCandidate.name) && this.index == tunnelCandidate.index && kotlin.jvm.internal.Intrinsics.areEqual(this.addresses, tunnelCandidate.addresses);
            }

            public int hashCode() {
                return (((this.name.hashCode() * 31) + java.lang.Integer.hashCode(this.index)) * 31) + this.addresses.hashCode();
            }

            public java.lang.String toString() {
                return "TunnelCandidate(name=" + this.name + ", index=" + this.index + ", addresses=" + this.addresses + ")";
            }

            /* JADX WARN: Multi-variable type inference failed */
            public TunnelCandidate(java.lang.String str, int i, java.util.List<? extends java.net.InetAddress> list) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "name");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "addresses");
                this.name = str;
                this.index = i;
                this.addresses = list;
            }

            public final java.util.List<java.net.InetAddress> getAddresses() {
                return this.addresses;
            }

            public final int getIndex() {
                return this.index;
            }

            public final java.lang.String getName() {
                return this.name;
            }
        }

        public final com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate selectTunnelInterface$shared(java.net.Inet6Address address, java.util.List<com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate> interfaces) {
            java.lang.Object obj;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(address, "address");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(interfaces, "interfaces");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj2 : interfaces) {
                com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate tunnelCandidate = (com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate) obj2;
                if (tunnelCandidate.getIndex() > 0) {
                    java.util.List<java.net.InetAddress> addresses = tunnelCandidate.getAddresses();
                    if (!(addresses instanceof java.util.Collection) || !addresses.isEmpty()) {
                        for (java.net.InetAddress inetAddress : addresses) {
                            if ((inetAddress instanceof java.net.Inet6Address) && java.util.Arrays.equals(((java.net.Inet6Address) inetAddress).getAddress(), address.getAddress())) {
                                arrayList.add(obj2);
                                break;
                            }
                        }
                    }
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            java.util.Iterator it = arrayList2.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                java.lang.Object next = it.next();
                if (kotlin.text.StringsKt.startsWith$default(((com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate) next).getName(), "tun", false, 2, (java.lang.Object) null)) {
                    obj = next;
                    break;
                }
            }
            com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate tunnelCandidate2 = (com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate) obj;
            return tunnelCandidate2 == null ? (com.shilapi.xcertplay.network.CarPlayVpnService.Companion.TunnelCandidate) kotlin.collections.CollectionsKt.firstOrNull(arrayList2) : tunnelCandidate2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.Throwable attachFailure$lambda$3(java.lang.Throwable th) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return th.getCause();
        }

        public final java.lang.String attachFailure$shared(java.lang.Throwable error) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
            java.lang.String strJoinToString$default = kotlin.sequences.SequencesKt.joinToString$default(kotlin.sequences.SequencesKt.take(kotlin.sequences.SequencesKt.generateSequence(error, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.CarPlayVpnService$Companion$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.network.CarPlayVpnService.Companion.attachFailure$lambda$3((java.lang.Throwable) obj);
                }
            }), 4), " <- ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.CarPlayVpnService$Companion$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.network.CarPlayVpnService.Companion.attachFailure$lambda$4((java.lang.Throwable) obj);
                }
            }, 30, (java.lang.Object) null);
            java.lang.StackTraceElement[] stackTrace = error.getStackTrace();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            java.lang.StackTraceElement stackTraceElement = (java.lang.StackTraceElement) kotlin.collections.ArraysKt.firstOrNull(stackTrace);
            java.lang.String str = null;
            if (stackTraceElement != null) {
                java.lang.String className = stackTraceElement.getClassName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                str = " at " + kotlin.text.StringsKt.substringAfterLast$default(className, '.', (java.lang.String) null, 2, (java.lang.Object) null) + "." + stackTraceElement.getMethodName();
            }
            if (str == null) {
                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            return strJoinToString$default + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.CharSequence attachFailure$lambda$4(java.lang.Throwable th) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, "failure");
            java.lang.String simpleName = th.getClass().getSimpleName();
            java.lang.String message = th.getMessage();
            if (message == null) {
                message = "no message";
            }
            return simpleName + ": " + message;
        }
    }
}
