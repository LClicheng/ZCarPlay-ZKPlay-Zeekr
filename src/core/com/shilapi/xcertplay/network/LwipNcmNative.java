package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: LwipNcmBridge.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0012\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0016J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J \u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0014H\u0016J*\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0016J\u0018\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0014H\u0016J(\u0010!\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0014H\u0016J\u0018\u0010$\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0014H\u0016J8\u0010%\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0016J8\u0010)\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0016J0\u0010+\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0014H\u0016J \u0010/\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u00100\u001a\u000201H\u0016J\"\u00102\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u0014H\u0016J\u0018\u00103\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u00104\u001a\u00020\u0014H\u0016J@\u00105\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u00104\u001a\u00020\u00142\u0006\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0016J8\u00108\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u00104\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0014H\u0016J\u0018\u0010:\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u00104\u001a\u00020\u0014H\u0016J\u0019\u0010;\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0083 J\u0011\u0010<\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rH\u0083 J&\u0010>\u001a\u0002012\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0014J)\u0010C\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0014H\u0083 J)\u0010D\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0083 J!\u0010E\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0014H\u0083 J+\u0010F\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0083 J\u0019\u0010G\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0014H\u0083 J)\u0010H\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0014H\u0083 J\u0019\u0010I\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0014H\u0083 J9\u0010J\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0083 J9\u0010K\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0083 J1\u0010L\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0014H\u0083 J!\u0010M\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u00142\u0006\u00100\u001a\u000201H\u0083 J#\u0010N\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u0014H\u0083 J\u0019\u0010O\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u00104\u001a\u00020\u0014H\u0083 JA\u0010P\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u00104\u001a\u00020\u00142\u0006\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0083 J9\u0010Q\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u00104\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0014H\u0083 J\u0019\u0010R\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u00104\u001a\u00020\u0014H\u0083 R\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010=\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/shilapi/xcertplay/network/LwipNcmNative;", "Lcom/shilapi/xcertplay/network/LwipBackend;", "<init>", "()V", "loadError", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getLoadError", "()Ljava/lang/Throwable;", "loadError$delegate", "Lkotlin/Lazy;", "ensureLoaded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "open", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hostMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "linkLocalIpv6", "close", "handle", "inputEthernet", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frame", "offset", "length", "pollTxEthernet", "outFrame", "waitMillis", "tcpListen", "bindIp", "port", "backlog", "tcpListenerPort", "listenerId", "tcpAccept", "endpointOut", "timeoutMillis", "tcpCloseListener", "tcpRead", "connId", "buffer", "maxLength", "tcpWrite", "data", "tcpConfigure", "tcpNoDelay", "keepAlive", "abortOnClose", "tcpClose", "forceAbort", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "udpOpen", "udpLocalPort", "udpId", "udpSend", "dstIp", "dstPort", "udpRecv", "sourceOut", "udpClose", "nativeOpen", "nativeClose", "batchSupported", "inputBatch", "block", "ranges", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "count", "nativeInputBatch", "nativeInputEthernet", "nativePollTxEthernet", "nativeTcpListen", "nativeTcpListenerPort", "nativeTcpAccept", "nativeTcpCloseListener", "nativeTcpRead", "nativeTcpWrite", "nativeTcpConfigure", "nativeTcpClose", "nativeUdpOpen", "nativeUdpLocalPort", "nativeUdpSend", "nativeUdpRecv", "nativeUdpClose", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LwipNcmNative implements com.shilapi.xcertplay.network.LwipBackend {
    public static final com.shilapi.xcertplay.network.LwipNcmNative INSTANCE = new com.shilapi.xcertplay.network.LwipNcmNative();

    /* JADX INFO: renamed from: loadError$delegate, reason: from kotlin metadata */
    private static final kotlin.Lazy loadError = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.LwipNcmNative$$ExternalSyntheticLambda0
        public final java.lang.Object invoke() {
            return com.shilapi.xcertplay.network.LwipNcmNative.loadError_delegate$lambda$1();
        }
    });
    private static volatile boolean batchSupported = true;

    @kotlin.jvm.JvmStatic
    private static final native void nativeClose(long handle);

    @kotlin.jvm.JvmStatic
    private static final native int nativeInputBatch(long handle, byte[] block, int[] ranges, int count);

    @kotlin.jvm.JvmStatic
    private static final native int nativeInputEthernet(long handle, byte[] frame, int offset, int length);

    @kotlin.jvm.JvmStatic
    private static final native long nativeOpen(byte[] hostMac, byte[] linkLocalIpv6);

    @kotlin.jvm.JvmStatic
    private static final native int nativePollTxEthernet(long handle, byte[] outFrame, int waitMillis);

    @kotlin.jvm.JvmStatic
    private static final native int nativeTcpAccept(long handle, int listenerId, byte[] endpointOut, int timeoutMillis);

    @kotlin.jvm.JvmStatic
    private static final native void nativeTcpClose(long handle, int connId, boolean forceAbort);

    @kotlin.jvm.JvmStatic
    private static final native void nativeTcpCloseListener(long handle, int listenerId);

    @kotlin.jvm.JvmStatic
    private static final native void nativeTcpConfigure(long handle, int connId, int tcpNoDelay, int keepAlive, int abortOnClose);

    @kotlin.jvm.JvmStatic
    private static final native int nativeTcpListen(long handle, byte[] bindIp, int port, int backlog);

    @kotlin.jvm.JvmStatic
    private static final native int nativeTcpListenerPort(long handle, int listenerId);

    @kotlin.jvm.JvmStatic
    private static final native int nativeTcpRead(long handle, int connId, byte[] buffer, int offset, int maxLength, int timeoutMillis);

    @kotlin.jvm.JvmStatic
    private static final native int nativeTcpWrite(long handle, int connId, byte[] data, int offset, int length, int timeoutMillis);

    @kotlin.jvm.JvmStatic
    private static final native void nativeUdpClose(long handle, int udpId);

    @kotlin.jvm.JvmStatic
    private static final native int nativeUdpLocalPort(long handle, int udpId);

    @kotlin.jvm.JvmStatic
    private static final native int nativeUdpOpen(long handle, byte[] bindIp, int port);

    @kotlin.jvm.JvmStatic
    private static final native int nativeUdpRecv(long handle, int udpId, byte[] buffer, int maxLength, byte[] sourceOut, int timeoutMillis);

    @kotlin.jvm.JvmStatic
    private static final native int nativeUdpSend(long handle, int udpId, byte[] dstIp, int dstPort, byte[] data, int offset, int length);

    private LwipNcmNative() {
    }

    private final java.lang.Throwable fpFetchPullFault() {
        return (java.lang.Throwable) loadError.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Throwable loadError_delegate$lambda$1() {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            java.lang.String property = java.lang.System.getProperty("xcertplay.lwip.library.path");
            java.lang.String str = property;
            if (str != null && !kotlin.text.StringsKt.isBlank(str)) {
                java.lang.System.load(property);
            } else {
                java.lang.System.loadLibrary("lwip_ncm");
            }
            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return kotlin.Result.exceptionOrNull-impl(obj);
    }

    public final void ensureLoaded() throws java.io.IOException {
        java.lang.Throwable thFpFetchPullFault = fpFetchPullFault();
        if (thFpFetchPullFault != null) {
            java.lang.String message = thFpFetchPullFault.getMessage();
            if (message == null) {
                message = thFpFetchPullFault.getClass().getSimpleName();
            }
            throw new java.io.IOException("Could not load native lwip_ncm library: " + message, thFpFetchPullFault);
        }
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public long open(byte[] hostMac, byte[] linkLocalIpv6) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostMac, "hostMac");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(linkLocalIpv6, "linkLocalIpv6");
        ensureLoaded();
        return nativeOpen(hostMac, linkLocalIpv6);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public void close(long handle) {
        if (fpFetchPullFault() == null) {
            nativeClose(handle);
        }
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int inputEthernet(long handle, byte[] frame, int offset, int length) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
        return nativeInputEthernet(handle, frame, offset, length);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int pollTxEthernet(long handle, byte[] outFrame, int waitMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(outFrame, "outFrame");
        return nativePollTxEthernet(handle, outFrame, waitMillis);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int tcpListen(long handle, byte[] bindIp, int port, int backlog) {
        return nativeTcpListen(handle, bindIp, port, backlog);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int tcpListenerPort(long handle, int listenerId) {
        return nativeTcpListenerPort(handle, listenerId);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int tcpAccept(long handle, int listenerId, byte[] endpointOut, int timeoutMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(endpointOut, "endpointOut");
        return nativeTcpAccept(handle, listenerId, endpointOut, timeoutMillis);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public void tcpCloseListener(long handle, int listenerId) {
        nativeTcpCloseListener(handle, listenerId);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int tcpRead(long handle, int connId, byte[] buffer, int offset, int maxLength, int timeoutMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        return nativeTcpRead(handle, connId, buffer, offset, maxLength, timeoutMillis);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int tcpWrite(long handle, int connId, byte[] data, int offset, int length, int timeoutMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        return nativeTcpWrite(handle, connId, data, offset, length, timeoutMillis);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public void tcpConfigure(long handle, int connId, int tcpNoDelay, int keepAlive, int abortOnClose) {
        nativeTcpConfigure(handle, connId, tcpNoDelay, keepAlive, abortOnClose);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public void tcpClose(long handle, int connId, boolean forceAbort) {
        nativeTcpClose(handle, connId, forceAbort);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int udpOpen(long handle, byte[] bindIp, int port) {
        return nativeUdpOpen(handle, bindIp, port);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int udpLocalPort(long handle, int udpId) {
        return nativeUdpLocalPort(handle, udpId);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int udpSend(long handle, int udpId, byte[] dstIp, int dstPort, byte[] data, int offset, int length) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dstIp, "dstIp");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        return nativeUdpSend(handle, udpId, dstIp, dstPort, data, offset, length);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public int udpRecv(long handle, int udpId, byte[] buffer, int maxLength, byte[] sourceOut, int timeoutMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sourceOut, "sourceOut");
        return nativeUdpRecv(handle, udpId, buffer, maxLength, sourceOut, timeoutMillis);
    }

    @Override // com.shilapi.xcertplay.network.LwipBackend
    public void udpClose(long handle, int udpId) {
        nativeUdpClose(handle, udpId);
    }

    public final boolean fpInBatch(long j, byte[] bArr, int[] iArr, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "block");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "ranges");
        if (batchSupported) {
            try {
                return nativeInputBatch(j, bArr, iArr, i) != -3;
            } catch (java.lang.UnsatisfiedLinkError unused) {
                batchSupported = false;
            }
        }
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            if (nativeInputEthernet(j, bArr, iArr[i3], iArr[i3 + 1]) == -3) {
                return false;
            }
        }
        return true;
    }
}
