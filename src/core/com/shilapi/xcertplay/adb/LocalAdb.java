package com.shilapi.xcertplay.adb;

/* JADX INFO: compiled from: LocalAdb.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u0001:\u0003()*B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u0005J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007J\"\u0010\u0017\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u0005J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0006\u0010 \u001a\u00020\u001fJ\u0010\u0010!\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0002J\u0010\u0010#\u001a\u00020\u001f2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/shilapi/xcertplay/adb/LocalAdb;", "Ljava/io/Closeable;", "key", "Ljava/security/KeyPair;", "host", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "port", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/security/KeyPair;Ljava/lang/String;I)V", "socket", "Ljava/net/Socket;", com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED, "Ljava/util/concurrent/atomic/AtomicBoolean;", "input", "Ljava/io/InputStream;", "output", "Ljava/io/OutputStream;", "nextStreamId", "connect", "Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", "mayAsk", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shell", "command", "readTimeoutMillis", "stdin", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "openShell", "Lcom/shilapi/xcertplay/adb/LocalAdb$InteractiveShell;", "close", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cancelPendingOperations", "handshake", "awaitApproval", "send", "packet", "Lcom/shilapi/xcertplay/adb/AdbPacket;", "receive", "closeQuietly", "Access", "InteractiveShell", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocalAdb implements java.io.Closeable {
    public static final int APPROVAL_RECHECK_MS = 1000;
    public static final int APPROVAL_TIMEOUT_MS = 60000;
    public static final int CONNECT_TIMEOUT_MS = 2000;
    public static final int LOOPBACK_CONNECT_TIMEOUT_MS = 300;
    public static final int MAX_COMMAND_TIMEOUT_MS = 30000;
    public static final int READ_TIMEOUT_MS = 5000;
    private final java.util.concurrent.atomic.AtomicBoolean cancelled;
    private final java.lang.String host;
    private java.io.InputStream input;
    private final java.security.KeyPair key;
    private int nextStreamId;
    private java.io.OutputStream output;
    private final int port;
    private volatile java.net.Socket socket;

    /* JADX INFO: compiled from: LocalAdb.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/adb/LocalAdb$Access;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "READY", "NOT_APPROVED", "UNREACHABLE", "UNSUPPORTED", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Access {
        READY,
        NOT_APPROVED,
        UNREACHABLE,
        UNSUPPORTED;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.adb.LocalAdb.Access> getEntries() {
            return $ENTRIES;
        }
    }

    public LocalAdb(java.security.KeyPair keyPair, java.lang.String str, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(keyPair, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "host");
        this.key = keyPair;
        this.host = str;
        this.port = i;
        this.cancelled = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.nextStreamId = 1;
    }

    public /* synthetic */ LocalAdb(java.security.KeyPair keyPair, java.lang.String str, int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(keyPair, (i2 & 2) != 0 ? "127.0.0.1" : str, (i2 & 4) != 0 ? 5555 : i);
    }

    public final synchronized com.shilapi.xcertplay.adb.LocalAdb.Access connect(boolean mayAsk) {
        com.shilapi.xcertplay.adb.LocalAdb.Access accessFpOpHandshake;
        if (this.cancelled.get()) {
            return com.shilapi.xcertplay.adb.LocalAdb.Access.UNREACHABLE;
        }
        java.net.Socket socket = this.socket;
        if (socket != null && !socket.isClosed()) {
            return com.shilapi.xcertplay.adb.LocalAdb.Access.READY;
        }
        try {
            java.net.InetSocketAddress inetSocketAddress = new java.net.InetSocketAddress(this.host, this.port);
            int i = (kotlin.jvm.internal.Intrinsics.areEqual(this.host, "127.0.0.1") || kotlin.jvm.internal.Intrinsics.areEqual(this.host, "::1") || kotlin.text.StringsKt.equals(this.host, "localhost", true)) ? 300 : 2000;
            java.net.Socket socket2 = new java.net.Socket();
            this.socket = socket2;
            if (this.cancelled.get()) {
                throw new java.io.IOException("ADB operation cancelled");
            }
            socket2.connect(inetSocketAddress, i);
            socket2.setSoTimeout(READ_TIMEOUT_MS);
            socket2.setTcpNoDelay(true);
            this.socket = socket2;
            this.input = new java.io.BufferedInputStream(socket2.getInputStream());
            this.output = socket2.getOutputStream();
            byte[] bytes = "host::\u0000".getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            send(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.CNXN, com.shilapi.xcertplay.adb.AdbPacket.VERSION, 262144, bytes));
            accessFpOpHandshake = fpOpHandshake(mayAsk);
            if (accessFpOpHandshake != com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                closeQuietly();
            }
            return accessFpOpHandshake;
        } catch (java.net.SocketTimeoutException unused) {
            closeQuietly();
            accessFpOpHandshake = mayAsk ? com.shilapi.xcertplay.adb.LocalAdb.Access.NOT_APPROVED : com.shilapi.xcertplay.adb.LocalAdb.Access.UNREACHABLE;
        } catch (java.io.IOException unused2) {
            closeQuietly();
            accessFpOpHandshake = com.shilapi.xcertplay.adb.LocalAdb.Access.UNREACHABLE;
        }
    }

    public final java.lang.String shell(java.lang.String command) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
        return shell(command, READ_TIMEOUT_MS);
    }

    public final synchronized java.lang.String shell(java.lang.String command, int readTimeoutMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
        return shell(command, readTimeoutMillis, null);
    }

    public final synchronized java.lang.String shell(java.lang.String command, int readTimeoutMillis, byte[] stdin) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(command, "command");
        java.lang.String str = null;
        if (this.cancelled.get()) {
            return null;
        }
        java.net.Socket socket = this.socket;
        if ((socket == null || socket.isClosed()) && connect(false) != com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
            return null;
        }
        try {
            if (1 > readTimeoutMillis || readTimeoutMillis >= 30001) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            java.net.Socket socket2 = this.socket;
            if (socket2 != null) {
                socket2.setSoTimeout(readTimeoutMillis);
            }
            int i = this.nextStreamId;
            this.nextStreamId = i + 1;
            byte[] bytes = ("shell:" + command + "\u0000").getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            send(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.OPEN, i, 0, bytes));
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            boolean z = false;
            boolean z2 = false;
            int arg0 = 0;
            while (!z) {
                com.shilapi.xcertplay.adb.AdbPacket adbPacketReceive = receive();
                if (adbPacketReceive.getCommand() == 1497451343 && adbPacketReceive.getArg1() == i) {
                    arg0 = adbPacketReceive.getArg0();
                    if (stdin != null && !z2) {
                        send(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.WRTE, i, arg0, stdin));
                        z2 = true;
                    }
                } else if (adbPacketReceive.getCommand() == 1163154007 && adbPacketReceive.getArg1() == i) {
                    sb.append(new java.lang.String(adbPacketReceive.getPayload(), kotlin.text.Charsets.UTF_8));
                    send(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.OKAY, i, adbPacketReceive.getArg0(), new byte[0]));
                } else if (adbPacketReceive.getCommand() == 1163086915 && adbPacketReceive.getArg1() == i) {
                    if (arg0 != 0) {
                        send(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.CLSE, i, arg0, new byte[0]));
                    }
                    z = true;
                } else if (adbPacketReceive.getCommand() == 1163154007) {
                    send(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.CLSE, adbPacketReceive.getArg1(), adbPacketReceive.getArg0(), new byte[0]));
                }
            }
            java.lang.String string = sb.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            java.lang.String string2 = kotlin.text.StringsKt.trim(string).toString();
            java.net.Socket socket3 = this.socket;
            if (socket3 != null) {
                socket3.setSoTimeout(READ_TIMEOUT_MS);
            }
            str = string2;
            return str;
        } catch (java.io.IOException unused) {
            closeQuietly();
        }
    }

    public final synchronized com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell fpEnterHost(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "command");
        com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell interactiveShell = null;
        if (this.cancelled.get()) {
            return null;
        }
        java.net.Socket socket = this.socket;
        if ((socket == null || socket.isClosed()) && connect(false) != com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
            return null;
        }
        try {
            int i = this.nextStreamId;
            this.nextStreamId = i + 1;
            byte[] bytes = ("shell:" + str + "\u0000").getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            send(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.OPEN, i, 0, bytes));
            com.shilapi.xcertplay.adb.AdbPacket adbPacketReceive = receive();
            if (adbPacketReceive.getCommand() != 1497451343 || adbPacketReceive.getArg1() != i) {
                throw new java.io.IOException("interactive open rejected");
            }
            interactiveShell = new com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell(i, adbPacketReceive.getArg0(), new com.shilapi.xcertplay.adb.LocalAdb$openShell$1(this), new com.shilapi.xcertplay.adb.LocalAdb$openShell$2(this), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.adb.LocalAdb$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.adb.LocalAdb.openShell$lambda$4(this.f$0, ((java.lang.Integer) obj).intValue());
                }
            }, new com.shilapi.xcertplay.adb.LocalAdb$openShell$4(this));
            return interactiveShell;
        } catch (java.io.IOException unused) {
            closeQuietly();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit openShell$lambda$4(com.shilapi.xcertplay.adb.LocalAdb localAdb, int i) throws java.net.SocketException {
        java.net.Socket socket = localAdb.socket;
        if (socket != null) {
            socket.setSoTimeout(i);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: LocalAdb.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B]\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0003J\b\u0010\u0015\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/adb/LocalAdb$InteractiveShell;", "Ljava/io/Closeable;", "local", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remote", "sendPacket", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/adb/AdbPacket;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readPacket", "Lkotlin/Function0;", "setTimeout", "closeConnection", "<init>", "(IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "exchangeBounded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "request", "timeoutMillis", "close", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class InteractiveShell implements java.io.Closeable {
        private static final com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell.Companion Companion = new com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell.Companion(null);
        private static final java.util.concurrent.ScheduledExecutorService deadlines = java.util.concurrent.Executors.newSingleThreadScheduledExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.adb.LocalAdb$InteractiveShell$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell.deadlines$lambda$3(runnable);
            }
        });
        private final kotlin.jvm.functions.Function0<kotlin.Unit> closeConnection;
        private volatile boolean closed;
        private final int local;
        private final kotlin.jvm.functions.Function0<com.shilapi.xcertplay.adb.AdbPacket> readPacket;
        private final int remote;
        private final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.adb.AdbPacket, kotlin.Unit> sendPacket;
        private final kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> setTimeout;

        /* JADX WARN: Multi-variable type inference failed */
        public InteractiveShell(int i, int i2, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.adb.AdbPacket, kotlin.Unit> function1, kotlin.jvm.functions.Function0<com.shilapi.xcertplay.adb.AdbPacket> function0, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function2, kotlin.jvm.functions.Function0<kotlin.Unit> function3) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "sendPacket");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "readPacket");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "setTimeout");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "closeConnection");
            this.local = i;
            this.remote = i2;
            this.sendPacket = function1;
            this.readPacket = function0;
            this.setTimeout = function2;
            this.closeConnection = function3;
        }

        /* JADX INFO: compiled from: LocalAdb.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/adb/LocalAdb$InteractiveShell$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "deadlines", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "getDeadlines", "()Ljava/util/concurrent/ScheduledExecutorService;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final java.util.concurrent.ScheduledExecutorService fpFetchDeadlines() {
                return com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell.deadlines;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.Thread deadlines$lambda$3(java.lang.Runnable runnable) {
            java.lang.Thread thread = new java.lang.Thread(runnable, "diplay-adb-stream-deadline");
            thread.setDaemon(true);
            return thread;
        }

        public static /* synthetic */ java.lang.String exchangeBounded$default(com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell interactiveShell, java.lang.String str, int i, int i2, java.lang.Object obj) {
            if ((i2 & 2) != 0) {
                i = com.shilapi.xcertplay.adb.LocalAdb.READ_TIMEOUT_MS;
            }
            return interactiveShell.fpOpExchangeBounded(str, i);
        }

        public final synchronized java.lang.String fpOpExchangeBounded(java.lang.String str, int i) {
            java.lang.String str2;
            java.lang.String strText;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "request");
            java.lang.String str3 = null;
            if (!this.closed) {
                byte[] bytes = str.getBytes(kotlin.text.Charsets.UTF_8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                if (bytes.length <= 1024 && !kotlin.text.StringsKt.contains$default(str, '\n', false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.contains$default(str, '\r', false, 2, (java.lang.Object) null)) {
                    int i2 = 1;
                    long jCoerceIn = kotlin.ranges.RangesKt.coerceIn(i, 1, com.shilapi.xcertplay.CarPlayVideo.SKIP_MILLIS);
                    java.util.concurrent.ScheduledFuture<?> scheduledFutureSchedule = deadlines.schedule(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.adb.LocalAdb$InteractiveShell$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell.exchangeBounded$lambda$0(this.f$0);
                        }
                    }, jCoerceIn, java.util.concurrent.TimeUnit.MILLISECONDS);
                    try {
                        try {
                            long j = 1000000;
                            long jNanoTime = java.lang.System.nanoTime() + (jCoerceIn * 1000000);
                            kotlin.jvm.functions.Function1<com.shilapi.xcertplay.adb.AdbPacket, kotlin.Unit> function1 = this.sendPacket;
                            int i3 = this.local;
                            int i4 = this.remote;
                            byte[] bytes2 = (str + "\n").getBytes(kotlin.text.Charsets.UTF_8);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                            function1.invoke(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.WRTE, i3, i4, bytes2));
                            com.shilapi.xcertplay.adb.InteractiveResponseBuffer interactiveResponseBuffer = new com.shilapi.xcertplay.adb.InteractiveResponseBuffer();
                            int i5 = 0;
                            int i6 = 0;
                            while (true) {
                                if (i5 != 0 && interactiveResponseBuffer.getComplete()) {
                                    strText = interactiveResponseBuffer.text();
                                    scheduledFutureSchedule.cancel(false);
                                    break;
                                }
                                i6 += i2;
                                if (i6 > 64) {
                                    throw new java.io.IOException("interactive packet limit");
                                }
                                long jNanoTime2 = (jNanoTime - java.lang.System.nanoTime()) / j;
                                if (jNanoTime2 <= 0) {
                                    throw new java.net.SocketTimeoutException("interactive deadline");
                                }
                                this.setTimeout.invoke(java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast((int) jNanoTime2, i2)));
                                com.shilapi.xcertplay.adb.AdbPacket adbPacket = (com.shilapi.xcertplay.adb.AdbPacket) this.readPacket.invoke();
                                if (adbPacket.getArg0() != this.remote || adbPacket.getArg1() != this.local) {
                                    throw new java.io.IOException("wrong interactive stream");
                                }
                                int command = adbPacket.getCommand();
                                if (command == 1163086915) {
                                    throw new java.io.IOException("interactive stream ended");
                                }
                                if (command == 1163154007) {
                                    str2 = str3;
                                    try {
                                        this.sendPacket.invoke(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.OKAY, this.local, this.remote, new byte[0]));
                                        interactiveResponseBuffer.accept(adbPacket.getPayload());
                                        str3 = str2;
                                        i2 = 1;
                                        j = 1000000;
                                    } catch (java.io.IOException unused) {
                                        close();
                                        scheduledFutureSchedule.cancel(false);
                                        strText = str2;
                                        return strText;
                                    }
                                } else {
                                    if (command != 1497451343) {
                                        throw new java.io.IOException("unexpected interactive packet");
                                    }
                                    i5 = i2;
                                }
                            }
                        } catch (java.lang.Throwable th) {
                            scheduledFutureSchedule.cancel(false);
                            throw th;
                        }
                    } catch (java.io.IOException unused2) {
                        str2 = null;
                    }
                    return strText;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void exchangeBounded$lambda$0(com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell interactiveShell) {
            interactiveShell.closed = true;
            interactiveShell.closeConnection.invoke();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.closed) {
                return;
            }
            this.closed = true;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.adb.LocalAdb.InteractiveShell interactiveShell = this;
                this.sendPacket.invoke(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.CLSE, this.local, this.remote, new byte[0]));
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            this.closeConnection.invoke();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        closeQuietly();
    }

    public final void fpAbortQueuedOperations() {
        kotlin.Unit unit;
        this.cancelled.set(true);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.adb.LocalAdb localAdb = this;
            java.net.Socket socket = this.socket;
            if (socket != null) {
                socket.close();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    private final com.shilapi.xcertplay.adb.LocalAdb.Access fpOpHandshake(boolean z) throws java.io.IOException {
        com.shilapi.xcertplay.adb.AdbPacket adbPacketReceive = receive();
        if (adbPacketReceive.getCommand() == 1397511251) {
            return com.shilapi.xcertplay.adb.LocalAdb.Access.UNSUPPORTED;
        }
        if (adbPacketReceive.getCommand() == 1314410051) {
            return com.shilapi.xcertplay.adb.LocalAdb.Access.READY;
        }
        if (adbPacketReceive.getCommand() != 1213486401 || adbPacketReceive.getArg0() != 1) {
            return com.shilapi.xcertplay.adb.LocalAdb.Access.UNREACHABLE;
        }
        com.shilapi.xcertplay.adb.AdbKeys adbKeys = com.shilapi.xcertplay.adb.AdbKeys.INSTANCE;
        byte[] payload = adbPacketReceive.getPayload();
        java.security.PrivateKey privateKey = this.key.getPrivate();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(privateKey, "getPrivate(...)");
        send(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.AUTH, 2, 0, adbKeys.sign(payload, privateKey)));
        if (receive().getCommand() == 1314410051) {
            return com.shilapi.xcertplay.adb.LocalAdb.Access.READY;
        }
        if (!z) {
            return com.shilapi.xcertplay.adb.LocalAdb.Access.NOT_APPROVED;
        }
        com.shilapi.xcertplay.adb.AdbKeys adbKeys2 = com.shilapi.xcertplay.adb.AdbKeys.INSTANCE;
        java.security.PublicKey publicKey = this.key.getPublic();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(publicKey, "getPublic(...)");
        send(new com.shilapi.xcertplay.adb.AdbPacket(com.shilapi.xcertplay.adb.AdbPacket.AUTH, 3, 0, adbKeys2.fpPublicTokPacket(publicKey)));
        return fpOpAwaitApproval();
    }

    private final com.shilapi.xcertplay.adb.LocalAdb.Access fpOpAwaitApproval() throws java.io.IOException {
        java.io.InputStream inputStream = this.input;
        if (inputStream == null) {
            throw new java.io.IOException("not connected");
        }
        long jNanoTime = java.lang.System.nanoTime() + 60000000000L;
        java.net.Socket socket = this.socket;
        if (socket != null) {
            socket.setSoTimeout(1000);
        }
        while (java.lang.System.nanoTime() < jNanoTime) {
            try {
                inputStream.mark(262168);
                try {
                    com.shilapi.xcertplay.adb.LocalAdb.Access access = receive().getCommand() == 1314410051 ? com.shilapi.xcertplay.adb.LocalAdb.Access.READY : com.shilapi.xcertplay.adb.LocalAdb.Access.NOT_APPROVED;
                    java.net.Socket socket2 = this.socket;
                    if (socket2 != null) {
                        socket2.setSoTimeout(READ_TIMEOUT_MS);
                    }
                    return access;
                } catch (java.net.SocketTimeoutException unused) {
                    inputStream.reset();
                    com.shilapi.xcertplay.adb.LocalAdb localAdb = new com.shilapi.xcertplay.adb.LocalAdb(this.key, this.host, this.port);
                    try {
                        boolean z = localAdb.connect(false) == com.shilapi.xcertplay.adb.LocalAdb.Access.READY;
                        kotlin.io.CloseableKt.closeFinally(localAdb, (java.lang.Throwable) null);
                        if (z) {
                            closeQuietly();
                            com.shilapi.xcertplay.adb.LocalAdb.Access accessConnect = connect(false);
                            java.net.Socket socket3 = this.socket;
                            if (socket3 != null) {
                                socket3.setSoTimeout(READ_TIMEOUT_MS);
                            }
                            return accessConnect;
                        }
                    } catch (java.lang.Throwable th) {
                        try {
                            throw th;
                        } catch (java.lang.Throwable th2) {
                            kotlin.io.CloseableKt.closeFinally(localAdb, th);
                            throw th2;
                        }
                    }
                }
            } catch (java.lang.Throwable th3) {
                java.net.Socket socket4 = this.socket;
                if (socket4 != null) {
                    socket4.setSoTimeout(READ_TIMEOUT_MS);
                }
                throw th3;
            }
        }
        com.shilapi.xcertplay.adb.LocalAdb.Access access2 = com.shilapi.xcertplay.adb.LocalAdb.Access.NOT_APPROVED;
        java.net.Socket socket5 = this.socket;
        if (socket5 != null) {
            socket5.setSoTimeout(READ_TIMEOUT_MS);
        }
        return access2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void send(com.shilapi.xcertplay.adb.AdbPacket packet) throws java.io.IOException {
        java.io.OutputStream outputStream = this.output;
        if (outputStream == null) {
            throw new java.io.IOException("not connected");
        }
        outputStream.write(packet.encode());
        outputStream.flush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.shilapi.xcertplay.adb.AdbPacket receive() throws java.io.IOException {
        com.shilapi.xcertplay.adb.AdbPacket.Companion companion = com.shilapi.xcertplay.adb.AdbPacket.INSTANCE;
        java.io.InputStream inputStream = this.input;
        if (inputStream != null) {
            return companion.read(inputStream);
        }
        throw new java.io.IOException("not connected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeQuietly() {
        kotlin.Unit unit;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.adb.LocalAdb localAdb = this;
            java.net.Socket socket = this.socket;
            if (socket != null) {
                socket.close();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        this.socket = null;
        this.input = null;
        this.output = null;
        this.nextStreamId = 1;
    }
}
