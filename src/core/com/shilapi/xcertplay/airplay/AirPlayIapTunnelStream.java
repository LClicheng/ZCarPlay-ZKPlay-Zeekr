package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayIapTunnelStream.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001)B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0018\u001a\u00020\u0012J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bH\u0016J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\tH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\u0010\u0010 \u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\bH\u0002J\u0012\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010$\u001a\u00020\u001aH\u0002J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u0017H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayIapTunnelStream;", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "session", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "tunnel", "Lcom/shilapi/xcertplay/airplay/IapTunnel;", "sendCommand", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlaySession;Lcom/shilapi/xcertplay/airplay/IapTunnel;Lkotlin/jvm/functions/Function2;)V", "lock", "Ljava/lang/Object;", "pending", "Ljava/util/ArrayDeque;", "pendingBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closed", "terminalFailure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closeLocation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "listen", "send", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "data", "recv", "maxBytes", "timeoutMillis", "close", "offer", "bytes", "markFailed", "cause", "throwTerminalFailureLocked", "closedFailureLocked", "Ljava/io/IOException;", "closeCaller", "takePendingLocked", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayIapTunnelStream implements com.shilapi.xcertplay.transport.BlockingDuplexByteStream {
    private static final com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.Companion Companion = new com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.Companion(null);
    private static final byte[] EMPTY = new byte[0];

    @java.lang.Deprecated
    public static final long EVENT_READY_TIMEOUT_MILLIS = 10000;

    @java.lang.Deprecated
    public static final int MAX_PENDING_BYTES = 1048576;

    @java.lang.Deprecated
    public static final long NANOS_PER_MILLISECOND = 1000000;

    @java.lang.Deprecated
    public static final long PEER_CONNECT_TIMEOUT_MILLIS = 15000;
    private java.lang.String closeLocation;
    private boolean closed;
    private final java.lang.Object lock;
    private final java.util.ArrayDeque<byte[]> pending;
    private int pendingBytes;
    private final kotlin.jvm.functions.Function2<byte[], java.lang.Long, java.lang.Boolean> sendCommand;
    private final com.shilapi.xcertplay.airplay.AirPlaySession session;
    private java.lang.Throwable terminalFailure;
    private final com.shilapi.xcertplay.airplay.IapTunnel tunnel;

    /* JADX WARN: Multi-variable type inference failed */
    public AirPlayIapTunnelStream(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, com.shilapi.xcertplay.airplay.IapTunnel iapTunnel, kotlin.jvm.functions.Function2<? super byte[], ? super java.lang.Long, java.lang.Boolean> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iapTunnel, "tunnel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "sendCommand");
        this.session = airPlaySession;
        this.tunnel = iapTunnel;
        this.sendCommand = function2;
        this.lock = new java.lang.Object();
        this.pending = new java.util.ArrayDeque<>();
    }

    public /* synthetic */ AirPlayIapTunnelStream(final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, com.shilapi.xcertplay.airplay.IapTunnel iapTunnel, kotlin.jvm.functions.Function2 function2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(airPlaySession, iapTunnel, (i & 4) != 0 ? new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream._init_$lambda$0(airPlaySession, (byte[]) obj, ((java.lang.Long) obj2).longValue()));
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, byte[] bArr, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "data");
        return airPlaySession.fpTransmitIapPacket(bArr, j);
    }

    public final int listen() {
        return this.tunnel.listen(new com.shilapi.xcertplay.airplay.IapTunnel.Listener() { // from class: com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.listen.1
            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
            public void onOpen(java.lang.String remoteAddress) {
                com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.this.session;
                if (remoteAddress == null) {
                    remoteAddress = "unknown";
                }
                airPlaySession.logTrace$shared("AirPlay iAP tunnel connected remote=" + remoteAddress);
            }

            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
            public void onIap(byte[] bytes) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
                com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.this.offer(bytes);
            }

            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
            public void onDebug(java.lang.String message) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
                com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.this.session.logTrace$shared(message);
            }

            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
            public void onClosed(java.lang.Throwable cause) {
                java.lang.String simpleName;
                java.lang.String message;
                java.lang.Class<?> cls;
                com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.this.session;
                if (cause == null || (cls = cause.getClass()) == null || (simpleName = cls.getSimpleName()) == null) {
                    simpleName = "peer EOF";
                }
                if (cause == null || (message = cause.getMessage()) == null) {
                    message = "no detail";
                }
                airPlaySession.logTrace$shared("AirPlay iAP tunnel closed cause=" + simpleName + ": " + message);
                if (com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.this.fpFlagFailed(cause)) {
                    com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.this.session.close();
                }
            }
        });
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
    public void send(byte[] data) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
        synchronized (this.lock) {
            fpOpThrowTerminalFailureLocked();
            if (this.closed) {
                throw fpOpClosedFailureLocked();
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        if (!this.tunnel.fpAwaitPeerConn(15000L)) {
            throw new java.io.IOException("CarPlay iAP tunnel peer did not connect");
        }
        synchronized (this.lock) {
            fpOpThrowTerminalFailureLocked();
            if (this.closed) {
                throw fpOpClosedFailureLocked();
            }
            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
        }
        if (!((java.lang.Boolean) this.sendCommand.invoke(data, 10000L)).booleanValue()) {
            throw new java.io.IOException("AirPlay event channel rejected an iAP message");
        }
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream
    public byte[] recv(int maxBytes, long timeoutMillis) {
        if (maxBytes <= 0) {
            throw new java.lang.IllegalArgumentException("maxBytes must be positive".toString());
        }
        if (timeoutMillis < 0) {
            throw new java.lang.IllegalArgumentException("timeoutMillis must not be negative".toString());
        }
        long jNanoTime = java.lang.System.nanoTime() + (timeoutMillis * 1000000);
        synchronized (this.lock) {
            while (true) {
                byte[] bArrFpTakeQueuedLocked = fpTakeQueuedLocked(maxBytes);
                if (bArrFpTakeQueuedLocked != null) {
                    return bArrFpTakeQueuedLocked;
                }
                fpOpThrowTerminalFailureLocked();
                if (this.closed) {
                    return EMPTY;
                }
                long jNanoTime2 = jNanoTime - java.lang.System.nanoTime();
                if (jNanoTime2 <= 0) {
                    return null;
                }
                try {
                    this.lock.wait(jNanoTime2 / 1000000, (int) (jNanoTime2 % 1000000));
                } catch (java.lang.InterruptedException unused) {
                    java.lang.Thread.currentThread().interrupt();
                    return null;
                }
            }
        }
    }

    @Override // com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.lock) {
            if (this.closed) {
                return;
            }
            this.closed = true;
            this.closeLocation = fpShutCaller();
            this.lock.notifyAll();
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            this.tunnel.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void offer(byte[] bytes) {
        if (bytes.length == 0) {
            return;
        }
        synchronized (this.lock) {
            if (!this.closed && this.terminalFailure == null) {
                if (this.pendingBytes + bytes.length > 1048576) {
                    this.terminalFailure = new java.io.IOException("AirPlay iAP tunnel pending-data limit exceeded");
                    this.lock.notifyAll();
                    this.tunnel.close();
                    return;
                }
                java.util.ArrayDeque<byte[]> arrayDeque = this.pending;
                byte[] bArrCopyOf = java.util.Arrays.copyOf(bytes, bytes.length);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                arrayDeque.addLast(bArrCopyOf);
                this.pendingBytes += bytes.length;
                this.lock.notifyAll();
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpFlagFailed(java.lang.Throwable th) {
        synchronized (this.lock) {
            if (!this.closed && this.terminalFailure == null) {
                if (th == null) {
                    th = new java.io.IOException("AirPlay iAP tunnel terminated");
                }
                this.terminalFailure = th;
                this.lock.notifyAll();
                return true;
            }
            return false;
        }
    }

    private final void fpOpThrowTerminalFailureLocked() throws java.io.IOException {
        java.lang.Throwable th = this.terminalFailure;
        if (th == null) {
            return;
        }
        java.lang.String simpleName = th.getClass().getSimpleName();
        java.lang.String message = th.getMessage();
        if (message == null) {
            message = "unknown error";
        }
        throw new java.io.IOException("AirPlay iAP tunnel failed: " + simpleName + ": " + message, th);
    }

    private final java.io.IOException fpOpClosedFailureLocked() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("AirPlay iAP tunnel is closed");
        java.lang.String str = this.closeLocation;
        if (str != null) {
            sb.append("; requested by " + str);
        }
        return new java.io.IOException(sb.toString());
    }

    private final java.lang.String fpShutCaller() {
        java.lang.StackTraceElement[] stackTrace = java.lang.Thread.currentThread().getStackTrace();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.take(kotlin.collections.ArraysKt.drop(stackTrace, 2), 8), " <- ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.closeCaller$lambda$12((java.lang.StackTraceElement) obj);
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence closeCaller$lambda$12(java.lang.StackTraceElement stackTraceElement) {
        java.lang.String className = stackTraceElement.getClassName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        return kotlin.text.StringsKt.substringAfterLast$default(className, '.', (java.lang.String) null, 2, (java.lang.Object) null) + "." + stackTraceElement.getMethodName() + ":" + stackTraceElement.getLineNumber();
    }

    private final byte[] fpTakeQueuedLocked(int i) {
        byte[] bArrPollFirst = this.pending.pollFirst();
        if (bArrPollFirst == null) {
            return null;
        }
        this.pendingBytes -= bArrPollFirst.length;
        if (bArrPollFirst.length <= i) {
            return bArrPollFirst;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArrPollFirst, i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArrPollFirst, i, bArrPollFirst.length);
        this.pending.addFirst(bArrCopyOfRange);
        this.pendingBytes += bArrCopyOfRange.length;
        return bArrCopyOf;
    }

    /* JADX INFO: compiled from: AirPlayIapTunnelStream.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayIapTunnelStream$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_PENDING_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PEER_CONNECT_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "EVENT_READY_TIMEOUT_MILLIS", "NANOS_PER_MILLISECOND", "EMPTY", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getEMPTY", "()[B", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final byte[] getEMPTY() {
            return com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream.EMPTY;
        }
    }
}
