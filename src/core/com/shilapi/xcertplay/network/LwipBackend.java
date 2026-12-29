package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipNcmBridge.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u000b\b`\u0018\u0000 22\u00020\u0001:\u00012J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H&J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH&J \u0010\u000f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bH&J*\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH&J\u0018\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u000bH&J(\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000bH&J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u000bH&J8\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH&J8\u0010 \u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH&J0\u0010\"\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000bH&J \u0010&\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020(H&J\"\u0010)\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u000bH&J\u0018\u0010*\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u000bH&J@\u0010,\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH&J8\u0010/\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u000bH&J\u0018\u00101\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u000bH&¨\u00063À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipBackend;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "open", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "linkLocalIpv6", "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "handle", "inputEthernet", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", "offset", "length", "pollTxEthernet", "outFrame", "waitMillis", "tcpListen", "bindIp", "port", "backlog", "tcpListenerPort", "listenerId", "tcpAccept", "endpointOut", "timeoutMillis", "tcpCloseListener", "tcpRead", "connId", "buffer", "maxLength", "tcpWrite", "data", "tcpConfigure", "tcpNoDelay", "keepAlive", "abortOnClose", "tcpClose", "forceAbort", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "udpOpen", "udpLocalPort", "udpId", "udpSend", "dstIp", "dstPort", "udpRecv", "sourceOut", "udpClose", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LwipBackend {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.network.LwipBackend.Companion INSTANCE = com.shilapi.xcertplay.network.LwipBackend.Companion.$$INSTANCE;
    public static final int RC_ADDR_IN_USE = -8;
    public static final int RC_CLOSED = -3;
    public static final int RC_EOF = -1;
    public static final int RC_INVALID = -4;
    public static final int RC_IO = -5;
    public static final int RC_TIMEOUT = -2;

    void close(long handle);

    int inputEthernet(long handle, byte[] frame, int offset, int length);

    long open(byte[] hostMac, byte[] linkLocalIpv6);

    int pollTxEthernet(long handle, byte[] outFrame, int waitMillis);

    int tcpAccept(long handle, int listenerId, byte[] endpointOut, int timeoutMillis);

    void tcpClose(long handle, int connId, boolean forceAbort);

    void tcpCloseListener(long handle, int listenerId);

    void tcpConfigure(long handle, int connId, int tcpNoDelay, int keepAlive, int abortOnClose);

    int tcpListen(long handle, byte[] bindIp, int port, int backlog);

    int tcpListenerPort(long handle, int listenerId);

    int tcpRead(long handle, int connId, byte[] buffer, int offset, int maxLength, int timeoutMillis);

    int tcpWrite(long handle, int connId, byte[] data, int offset, int length, int timeoutMillis);

    void udpClose(long handle, int udpId);

    int udpLocalPort(long handle, int udpId);

    int udpOpen(long handle, byte[] bindIp, int port);

    int udpRecv(long handle, int udpId, byte[] buffer, int maxLength, byte[] sourceOut, int timeoutMillis);

    int udpSend(long handle, int udpId, byte[] dstIp, int dstPort, byte[] data, int offset, int length);

    /* JADX INFO: compiled from: LwipNcmBridge.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipBackend$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "RC_EOF", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RC_TIMEOUT", "RC_CLOSED", "RC_INVALID", "RC_IO", "RC_ADDR_IN_USE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.shilapi.xcertplay.network.LwipBackend.Companion $$INSTANCE = new com.shilapi.xcertplay.network.LwipBackend.Companion();
        public static final int RC_ADDR_IN_USE = -8;
        public static final int RC_CLOSED = -3;
        public static final int RC_EOF = -1;
        public static final int RC_INVALID = -4;
        public static final int RC_IO = -5;
        public static final int RC_TIMEOUT = -2;

        private Companion() {
        }
    }
}
