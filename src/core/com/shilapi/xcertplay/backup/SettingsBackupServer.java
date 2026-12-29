package com.shilapi.xcertplay.backup;

/* JADX INFO: compiled from: SettingsBackupServer.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001QBO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010<\u001a\u0004\u0018\u00010\u000e2\u0006\u0010=\u001a\u00020\u001bH\u0002J\b\u0010>\u001a\u0004\u0018\u00010?J\u0006\u0010@\u001a\u00020'J\b\u0010A\u001a\u00020'H\u0002J\u0010\u0010B\u001a\u00020'2\u0006\u0010C\u001a\u00020\u0015H\u0002J\u0010\u0010D\u001a\u00020'2\u0006\u0010C\u001a\u00020\u0015H\u0002J\u0012\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020HH\u0002J.\u0010I\u001a \u0012\u0004\u0012\u00020\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180K\u0012\u0004\u0012\u00020\u00030J2\u0006\u0010L\u001a\u00020FH\u0002J.\u0010M\u001a \u0012\u0004\u0012\u00020\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180K\u0012\u0004\u0012\u00020\u00030J2\u0006\u0010N\u001a\u00020\u0003H\u0002J&\u0010O\u001a \u0012\u0004\u0012\u00020\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180K\u0012\u0004\u0012\u00020\u00030JH\u0002J&\u0010P\u001a \u0012\u0004\u0012\u00020\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180K\u0012\u0004\u0012\u00020\u00030JH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\"\u0010&\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020'\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00101\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010)\"\u0004\b3\u0010+R\u001a\u00104\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00106\"\u0004\b;\u00108¨\u0006R"}, d2 = {"Lcom/shilapi/xcertplay/backup/SettingsBackupServer;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "page", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "export", "Lkotlin/Function0;", "import", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/backup/SettingsImportOutcome;", "report", "codePage", "<init>", "([BLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;[B)V", "server", "Ljava/net/ServerSocket;", "thread", "Ljava/lang/Thread;", "connections", "Ljava/util/concurrent/ExecutorService;", "open", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/net/Socket;", "answering", "token", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "code", "wrongCodes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "landing", "getLanding", "()Ljava/lang/String;", "setLanding", "(Ljava/lang/String;)V", "codeEntryOpen", "getCodeEntryOpen", "()Z", "onCodeEntryClosed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getOnCodeEntryClosed", "()Lkotlin/jvm/functions/Function0;", "setOnCodeEntryClosed", "(Lkotlin/jvm/functions/Function0;)V", "onImported", "getOnImported", "()Lkotlin/jvm/functions/Function1;", "setOnImported", "(Lkotlin/jvm/functions/Function1;)V", "onIdle", "getOnIdle", "setOnIdle", "idleTimeoutMillis", "getIdleTimeoutMillis", "()I", "setIdleTimeoutMillis", "(I)V", "typedPort", "getTypedPort", "setTypedPort", "listen", "port", "start", "Lcom/shilapi/xcertplay/backup/SettingsBackupEndpoint;", "stop", "loop", "handle", "socket", "serve", "readRequest", "Lcom/shilapi/xcertplay/airplay/RtspMessage$Request;", "input", "Ljava/io/InputStream;", "respond", "Lkotlin/Triple;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "request", "checkCode", "body", "failed", "notFound", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SettingsBackupServer {
    private static final int ACCEPT_POLL_MILLIS = 250;
    private static final int BACKLOG = 4;
    public static final int CODE_DIGITS = 6;
    private static final int CODE_SPACE = 1000000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.backup.SettingsBackupServer.Companion INSTANCE = new com.shilapi.xcertplay.backup.SettingsBackupServer.Companion(null);
    public static final java.lang.String EXPORT_FILE = "zcarplay-settings.json";
    public static final int IDLE_TIMEOUT_MILLIS = 600000;
    private static final int MAX_CONNECTIONS = 16;
    private static final int MAX_REQUEST = 2097152;
    private static final int MAX_TYPED_BYTES = 64;
    public static final int MAX_WRONG_CODES = 5;
    public static final java.lang.String REPORT_FILE = "zcarplay-report.txt";
    private static final byte TLS_HANDSHAKE = 22;
    public static final int TYPED_PORT = 8888;
    private final java.lang.Object answering;
    private volatile boolean closed;
    private java.lang.String code;
    private final byte[] codePage;
    private java.util.concurrent.ExecutorService connections;
    private final kotlin.jvm.functions.Function0<byte[]> export;
    private int idleTimeoutMillis;
    private final kotlin.jvm.functions.Function1<byte[], com.shilapi.xcertplay.backup.SettingsImportOutcome> import;
    private volatile java.lang.String landing;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onCodeEntryClosed;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onIdle;
    private kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.backup.SettingsImportOutcome, kotlin.Unit> onImported;
    private final java.util.Set<java.net.Socket> open;
    private final byte[] page;
    private final kotlin.jvm.functions.Function0<byte[]> report;
    private java.net.ServerSocket server;
    private java.lang.Thread thread;
    private java.lang.String token;
    private int typedPort;
    private volatile int wrongCodes;

    /* JADX WARN: Multi-variable type inference failed */
    public SettingsBackupServer(byte[] bArr, kotlin.jvm.functions.Function0<byte[]> function0, kotlin.jvm.functions.Function1<? super byte[], com.shilapi.xcertplay.backup.SettingsImportOutcome> function1, kotlin.jvm.functions.Function0<byte[]> function2, byte[] bArr2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "page");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "export");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "import");
        this.page = bArr;
        this.export = function0;
        this.import = function1;
        this.report = function2;
        this.codePage = bArr2;
        java.util.Set<java.net.Socket> setNewSetFromMap = java.util.Collections.newSetFromMap(new java.util.concurrent.ConcurrentHashMap());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setNewSetFromMap, "newSetFromMap(...)");
        this.open = setNewSetFromMap;
        this.answering = new java.lang.Object();
        this.token = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        this.code = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        this.closed = true;
        this.landing = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        this.idleTimeoutMillis = IDLE_TIMEOUT_MILLIS;
        this.typedPort = TYPED_PORT;
    }

    public /* synthetic */ SettingsBackupServer(byte[] bArr, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function2, byte[] bArr2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, function0, function1, (i & 8) != 0 ? null : function2, (i & 16) != 0 ? null : bArr2);
    }

    public final void fpAssignLanding(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.landing = str;
    }

    /* JADX INFO: renamed from: fpFetchLanding, reason: from getter */
    public final java.lang.String getLanding() {
        return this.landing;
    }

    public final boolean fpFetchCodeEntryEnter() {
        return this.codePage != null && this.wrongCodes < 5;
    }

    public final void fpAssignOnCodeEntryClosed(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        this.onCodeEntryClosed = function0;
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchOnCodeEntryClosed() {
        return this.onCodeEntryClosed;
    }

    public final void fpAssignOnImported(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.backup.SettingsImportOutcome, kotlin.Unit> function1) {
        this.onImported = function1;
    }

    public final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.backup.SettingsImportOutcome, kotlin.Unit> fpFetchOnImported() {
        return this.onImported;
    }

    public final void fpAssignOnIdle(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        this.onIdle = function0;
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> fpFetchOnIdle() {
        return this.onIdle;
    }

    public final void fpAssignIdleDeadlineMs(int i) {
        this.idleTimeoutMillis = i;
    }

    /* JADX INFO: renamed from: fpFetchIdleDeadlineMs, reason: from getter */
    public final int getIdleTimeoutMillis() {
        return this.idleTimeoutMillis;
    }

    public final void fpAssignTypedEp(int i) {
        this.typedPort = i;
    }

    /* JADX INFO: renamed from: fpFetchTypedEp, reason: from getter */
    public final int getTypedPort() {
        return this.typedPort;
    }

    private final java.net.ServerSocket listen(int port) {
        java.net.ServerSocket serverSocket = new java.net.ServerSocket();
        try {
            try {
                serverSocket.setReuseAddress(true);
                serverSocket.setSoTimeout(java.lang.Math.min(this.idleTimeoutMillis, 250));
                serverSocket.bind(new java.net.InetSocketAddress(port), 4);
                return serverSocket;
            } catch (java.lang.Exception unused) {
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

    public final com.shilapi.xcertplay.backup.SettingsBackupEndpoint start() {
        java.net.ServerSocket serverSocketListen = this.codePage != null ? listen(this.typedPort) : null;
        if (serverSocketListen == null && (serverSocketListen = listen(0)) == null) {
            return null;
        }
        byte[] bArr = new byte[8];
        new java.security.SecureRandom().nextBytes(bArr);
        java.lang.String str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        this.token = kotlin.collections.ArraysKt.joinToString$default(bArr, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.backup.SettingsBackupServer.start$lambda$2(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
        this.code = kotlin.text.StringsKt.padStart(java.lang.String.valueOf(new java.security.SecureRandom().nextInt(CODE_SPACE)), 6, '0');
        this.wrongCodes = 0;
        this.server = serverSocketListen;
        this.connections = new java.util.concurrent.ThreadPoolExecutor(0, 16, 30L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.SynchronousQueue(), new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.backup.SettingsBackupServer.start$lambda$4(runnable);
            }
        });
        this.closed = false;
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() throws java.io.IOException {
                this.f$0.loop();
            }
        }, "settings-backup");
        thread.setDaemon(true);
        thread.start();
        this.thread = thread;
        int localPort = serverSocketListen.getLocalPort();
        java.lang.String str2 = this.token;
        if (this.codePage != null) {
            str = this.code;
        }
        return new com.shilapi.xcertplay.backup.SettingsBackupEndpoint(localPort, str2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence start$lambda$2(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Byte.valueOf(b)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread start$lambda$4(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "settings-backup-connection");
        thread.setDaemon(true);
        return thread;
    }

    public final void stop() {
        kotlin.Unit unit;
        this.closed = true;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.backup.SettingsBackupServer settingsBackupServer = this;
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
        java.lang.Thread thread = this.thread;
        this.thread = null;
        java.util.concurrent.ExecutorService executorService = this.connections;
        if (executorService != null) {
            executorService.shutdown();
        }
        this.connections = null;
        for (java.net.Socket socket : this.open) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.backup.SettingsBackupServer settingsBackupServer2 = this;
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
            com.shilapi.xcertplay.backup.SettingsBackupServer settingsBackupServer3 = this;
            thread.join(500L);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loop() throws java.io.IOException {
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
                if (java.lang.System.nanoTime() - jNanoTime >= java.util.concurrent.TimeUnit.MILLISECONDS.toNanos(this.idleTimeoutMillis)) {
                    stop();
                    kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.onIdle;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    continue;
                }
            } catch (java.lang.Exception unused2) {
            }
            if (socketAccept == null) {
                return;
            }
            jNanoTime = java.lang.System.nanoTime();
            try {
                try {
                    java.util.concurrent.ExecutorService executorService = this.connections;
                    if (executorService != null) {
                        executorService.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.handle(socketAccept);
                            }
                        });
                    } else {
                        socketAccept.close();
                    }
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
            } catch (java.util.concurrent.RejectedExecutionException unused3) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                socketAccept.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handle(java.net.Socket socket) {
        this.open.add(socket);
        if (this.closed) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.backup.SettingsBackupServer settingsBackupServer = this;
                socket.close();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
        try {
            fpOpServe(socket);
        } finally {
            this.open.remove(socket);
        }
    }

    private final void fpOpServe(java.net.Socket socket) {
        java.lang.Object objFailed;
        kotlin.Triple triple;
        java.net.Socket socket2 = socket;
        try {
            java.net.Socket socket3 = socket2;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.backup.SettingsBackupServer settingsBackupServer = this;
                socket3.setSoTimeout(com.shilapi.xcertplay.CarPlayVideo.SKIP_MILLIS);
                socket3.setTcpNoDelay(true);
                java.io.InputStream inputStream = socket3.getInputStream();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                com.shilapi.xcertplay.airplay.RtspMessage.Request requestFpScanReq = fpScanReq(inputStream);
                if (requestFpScanReq == null) {
                    kotlin.io.CloseableKt.closeFinally(socket2, (java.lang.Throwable) null);
                    return;
                }
                synchronized (this.answering) {
                    try {
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        objFailed = kotlin.Result.constructor-impl(respond(requestFpScanReq));
                    } catch (java.lang.Throwable th) {
                        kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                        objFailed = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                    if (kotlin.Result.exceptionOrNull-impl(objFailed) != null) {
                        objFailed = failed();
                    }
                    triple = (kotlin.Triple) objFailed;
                }
                int iIntValue = ((java.lang.Number) triple.component1()).intValue();
                java.util.Map map = (java.util.Map) triple.component2();
                byte[] bArr = (byte[]) triple.component3();
                java.io.OutputStream outputStream = socket3.getOutputStream();
                outputStream.write(com.shilapi.xcertplay.airplay.RtspMessage.INSTANCE.fpComposeResp(requestFpScanReq, new com.shilapi.xcertplay.airplay.RtspMessage.Response("HTTP/1.1", java.lang.Integer.valueOf(iIntValue), null, kotlin.collections.MapsKt.plus(map, kotlin.TuplesKt.to("Connection", "close")), bArr, 4, null)));
                outputStream.flush();
                kotlin.Result.constructor-impl(outputStream);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            kotlin.io.CloseableKt.closeFinally(socket2, (java.lang.Throwable) null);
        } catch (java.lang.Throwable th3) {
            try {
                throw th3;
            } catch (java.lang.Throwable th4) {
                kotlin.io.CloseableKt.closeFinally(socket2, th3);
                throw th4;
            }
        }
    }

    private final com.shilapi.xcertplay.airplay.RtspMessage.Request fpScanReq(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        byte[] bArr = new byte[com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES];
        while (byteArrayOutputStream.size() <= 2097152) {
            try {
                int i = inputStream.read(bArr);
                if (i <= 0) {
                    break;
                }
                if (byteArrayOutputStream.size() == 0 && bArr[0] == 22) {
                    return null;
                }
                byteArrayOutputStream.write(bArr, 0, i);
                com.shilapi.xcertplay.airplay.RtspMessage rtspMessage = com.shilapi.xcertplay.airplay.RtspMessage.INSTANCE;
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                com.shilapi.xcertplay.airplay.RtspMessage.Parsed parsedFpDecodeMessages = rtspMessage.fpDecodeMessages(byteArray);
                if (!parsedFpDecodeMessages.getMessages().isEmpty()) {
                    return (com.shilapi.xcertplay.airplay.RtspMessage.Request) kotlin.collections.CollectionsKt.first(parsedFpDecodeMessages.getMessages());
                }
            } catch (java.net.SocketTimeoutException unused) {
            }
        }
        return null;
    }

    private final kotlin.Triple<java.lang.Integer, java.util.Map<java.lang.String, java.lang.String>, byte[]> respond(com.shilapi.xcertplay.airplay.RtspMessage.Request request) {
        java.lang.String strSubstringBefore$default = kotlin.text.StringsKt.substringBefore$default(request.getPath(), '?', (java.lang.String) null, 2, (java.lang.Object) null);
        if (this.codePage != null && kotlin.jvm.internal.Intrinsics.areEqual(strSubstringBefore$default, "/") && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "GET")) {
            return new kotlin.Triple<>(200, kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Content-Type", "text/html; charset=utf-8"), kotlin.TuplesKt.to("Cache-Control", "no-store")}), this.codePage);
        }
        if (this.codePage != null && kotlin.jvm.internal.Intrinsics.areEqual(strSubstringBefore$default, "/code") && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "POST")) {
            return fpAuditCode(request.getBody());
        }
        java.lang.String str = "/b/" + this.token;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(strSubstringBefore$default, str)) {
            if (!kotlin.text.StringsKt.startsWith$default(strSubstringBefore$default, str + "/", false, 2, (java.lang.Object) null)) {
                return fpOpNotFound();
            }
        }
        java.lang.String strTrimEnd = kotlin.text.StringsKt.trimEnd(kotlin.text.StringsKt.removePrefix(strSubstringBefore$default, str + "/"), new char[]{'/'});
        if (strTrimEnd.length() == 0 && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "GET")) {
            return new kotlin.Triple<>(200, kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Content-Type", "text/html; charset=utf-8"), kotlin.TuplesKt.to("Cache-Control", "no-store")}), this.page);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strTrimEnd, "export") && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "GET")) {
            return new kotlin.Triple<>(200, kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Content-Type", "application/json"), kotlin.TuplesKt.to("Content-Disposition", "attachment; filename=\"zcarplay-settings.json\""), kotlin.TuplesKt.to("Cache-Control", "no-store")}), this.export.invoke());
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strTrimEnd, "report") && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "GET") && this.report != null) {
            return new kotlin.Triple<>(200, kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Content-Type", "text/plain; charset=utf-8"), kotlin.TuplesKt.to("Content-Disposition", "attachment; filename=\"zcarplay-report.txt\""), kotlin.TuplesKt.to("Cache-Control", "no-store")}), this.report.invoke());
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strTrimEnd, "import") && kotlin.jvm.internal.Intrinsics.areEqual(request.getMethod(), "POST")) {
            com.shilapi.xcertplay.backup.SettingsImportOutcome settingsImportOutcome = (com.shilapi.xcertplay.backup.SettingsImportOutcome) this.import.invoke(request.getBody());
            kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.backup.SettingsImportOutcome, kotlin.Unit> function1 = this.onImported;
            if (function1 != null) {
                function1.invoke(settingsImportOutcome);
            }
            java.util.Map mapMapOf = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Content-Type", "application/json"), kotlin.TuplesKt.to("Cache-Control", "no-store")});
            byte[] bytes = ("{\"applied\":" + settingsImportOutcome.fpFetchApplied() + ",\"skipped\":" + settingsImportOutcome.getSkipped() + ",\"invalid\":" + settingsImportOutcome.fpFetchInvalid() + "}").getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return new kotlin.Triple<>(200, mapMapOf, bytes);
        }
        return fpOpNotFound();
    }

    private final kotlin.Triple<java.lang.Integer, java.util.Map<java.lang.String, java.lang.String>, byte[]> fpAuditCode(byte[] bArr) throws java.io.IOException {
        java.util.Map mapMapOf = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Content-Type", "application/json"), kotlin.TuplesKt.to("Cache-Control", "no-store")});
        if (this.wrongCodes >= 5) {
            return checkCode$answer(mapMapOf, 403, "{\"locked\":true}");
        }
        java.lang.String str = new java.lang.String(bArr, 0, java.lang.Math.min(bArr.length, 64), kotlin.text.Charsets.UTF_8);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('0' <= cCharAt && cCharAt < ':') {
                sb.append(cCharAt);
            }
        }
        java.lang.String string = sb.toString();
        if (string.length() == 6 && INSTANCE.fpOpTokenMatches(this.code, string)) {
            return checkCode$answer(mapMapOf, 200, "{\"path\":\"/b/" + this.token + "/" + this.landing + "\"}");
        }
        this.wrongCodes++;
        if (this.wrongCodes >= 5) {
            kotlin.jvm.functions.Function0<kotlin.Unit> function0 = this.onCodeEntryClosed;
            if (function0 != null) {
                function0.invoke();
            }
            return checkCode$answer(mapMapOf, 403, "{\"locked\":true}");
        }
        return checkCode$answer(mapMapOf, 403, "{\"left\":" + (5 - this.wrongCodes) + "}");
    }

    private static final kotlin.Triple<java.lang.Integer, java.util.Map<java.lang.String, java.lang.String>, byte[]> checkCode$answer(java.util.Map<java.lang.String, java.lang.String> map, int i, java.lang.String str) {
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(i);
        byte[] bytes = str.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new kotlin.Triple<>(numValueOf, map, bytes);
    }

    private final kotlin.Triple<java.lang.Integer, java.util.Map<java.lang.String, java.lang.String>, byte[]> failed() {
        java.lang.Integer numValueOf = java.lang.Integer.valueOf(com.shilapi.xcertplay.settings.ZCarPlayDashboard.HERO_ART_MIN_WIDTH_DP);
        java.util.Map mapMapOf = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Content-Type", "text/plain"), kotlin.TuplesKt.to("Cache-Control", "no-store")});
        byte[] bytes = "The head unit could not prepare this. Try again.".getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new kotlin.Triple<>(numValueOf, mapMapOf, bytes);
    }

    private final kotlin.Triple<java.lang.Integer, java.util.Map<java.lang.String, java.lang.String>, byte[]> fpOpNotFound() {
        java.util.Map mapMapOf = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("Content-Type", "text/plain"), kotlin.TuplesKt.to("Cache-Control", "no-store")});
        byte[] bytes = "Not found".getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new kotlin.Triple<>(404, mapMapOf, bytes);
    }

    /* JADX INFO: compiled from: SettingsBackupServer.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000bJ\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\b\u0019J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/backup/SettingsBackupServer$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "BACKLOG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_CONNECTIONS", "IDLE_TIMEOUT_MILLIS", "ACCEPT_POLL_MILLIS", "MAX_REQUEST", "EXPORT_FILE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "REPORT_FILE", "CODE_DIGITS", "CODE_SPACE", "MAX_WRONG_CODES", "MAX_TYPED_BYTES", "TLS_HANDSHAKE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TYPED_PORT", "addressCandidates", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "preferredPrefix", "rank", "name", "rank$common", "tokenMatches", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expected", "provided", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ java.util.List addressCandidates$default(com.shilapi.xcertplay.backup.SettingsBackupServer.Companion companion, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            return companion.fpAddrCandidates(str);
        }

        public final java.util.List<java.lang.String> fpAddrCandidates(final java.lang.String str) {
            java.lang.Object obj;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.backup.SettingsBackupServer.Companion companion2 = this;
                java.util.Enumeration<java.net.NetworkInterface> networkInterfaces = java.net.NetworkInterface.getNetworkInterfaces();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(networkInterfaces, "getNetworkInterfaces(...)");
                java.util.ArrayList list = java.util.Collections.list(networkInterfaces);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                obj = kotlin.Result.constructor-impl(kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.distinct(kotlin.sequences.SequencesKt.map(kotlin.sequences.SequencesKt.sortedWith(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.map(kotlin.sequences.SequencesKt.filter(kotlin.sequences.SequencesKt.flatMap(kotlin.sequences.SequencesKt.filter(kotlin.collections.CollectionsKt.asSequence(list), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$Companion$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.backup.SettingsBackupServer.Companion.addressCandidates$lambda$8$lambda$0((java.net.NetworkInterface) obj2));
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$Companion$$ExternalSyntheticLambda1
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.backup.SettingsBackupServer.Companion.addressCandidates$lambda$8$lambda$2((java.net.NetworkInterface) obj2);
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$Companion$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.backup.SettingsBackupServer.Companion.addressCandidates$lambda$8$lambda$3((kotlin.Pair) obj2));
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$Companion$$ExternalSyntheticLambda3
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.backup.SettingsBackupServer.Companion.addressCandidates$lambda$8$lambda$4(this.f$0, str, (kotlin.Pair) obj2);
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$Companion$$ExternalSyntheticLambda4
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return java.lang.Boolean.valueOf(com.shilapi.xcertplay.backup.SettingsBackupServer.Companion.addressCandidates$lambda$8$lambda$5((kotlin.Pair) obj2));
                    }
                }), new java.util.Comparator() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$Companion$addressCandidates$lambda$8$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return kotlin.comparisons.ComparisonsKt.compareValues((java.lang.Integer) ((kotlin.Pair) t).getFirst(), (java.lang.Integer) ((kotlin.Pair) t2).getFirst());
                    }
                }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$Companion$$ExternalSyntheticLambda5
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.backup.SettingsBackupServer.Companion.addressCandidates$lambda$8$lambda$7((kotlin.Pair) obj2);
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
        public static final boolean addressCandidates$lambda$8$lambda$0(java.net.NetworkInterface networkInterface) {
            return (!networkInterface.isUp() || networkInterface.isLoopback() || networkInterface.isVirtual()) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.sequences.Sequence addressCandidates$lambda$8$lambda$2(final java.net.NetworkInterface networkInterface) {
            java.util.Enumeration<java.net.InetAddress> inetAddresses = networkInterface.getInetAddresses();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(inetAddresses, "getInetAddresses(...)");
            java.util.ArrayList list = java.util.Collections.list(inetAddresses);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(list, "list(...)");
            return kotlin.sequences.SequencesKt.map(kotlin.collections.CollectionsKt.asSequence(list), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.backup.SettingsBackupServer$Companion$$ExternalSyntheticLambda6
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return kotlin.TuplesKt.to(networkInterface, (java.net.InetAddress) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean addressCandidates$lambda$8$lambda$3(kotlin.Pair pair) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, "<destruct>");
            java.net.InetAddress inetAddress = (java.net.InetAddress) pair.component2();
            if (!(inetAddress instanceof java.net.Inet4Address)) {
                return false;
            }
            java.net.Inet4Address inet4Address = (java.net.Inet4Address) inetAddress;
            return (inet4Address.isLoopbackAddress() || inet4Address.isLinkLocalAddress()) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Pair addressCandidates$lambda$8$lambda$4(com.shilapi.xcertplay.backup.SettingsBackupServer.Companion companion, java.lang.String str, kotlin.Pair pair) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, "<destruct>");
            java.net.NetworkInterface networkInterface = (java.net.NetworkInterface) pair.component1();
            java.net.InetAddress inetAddress = (java.net.InetAddress) pair.component2();
            java.lang.String name = networkInterface.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            java.lang.Integer numValueOf = java.lang.Integer.valueOf(companion.rank$common(name, str));
            kotlin.jvm.internal.Intrinsics.checkNotNull(inetAddress, "null cannot be cast to non-null type java.net.Inet4Address");
            return kotlin.TuplesKt.to(numValueOf, ((java.net.Inet4Address) inetAddress).getHostAddress());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean addressCandidates$lambda$8$lambda$5(kotlin.Pair pair) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, com.shilapi.xcertplay.AppLocale.ITALIAN);
            return pair.getSecond() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.String addressCandidates$lambda$8$lambda$7(kotlin.Pair pair) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pair, com.shilapi.xcertplay.AppLocale.ITALIAN);
            java.lang.Object second = pair.getSecond();
            kotlin.jvm.internal.Intrinsics.checkNotNull(second);
            return (java.lang.String) second;
        }

        public final int rank$common(java.lang.String name, java.lang.String preferredPrefix) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            if (preferredPrefix != null && kotlin.text.StringsKt.startsWith$default(name, preferredPrefix, false, 2, (java.lang.Object) null)) {
                return 0;
            }
            if (kotlin.text.StringsKt.startsWith$default(name, "ap", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(name, "swlan", false, 2, (java.lang.Object) null)) {
                return 1;
            }
            if (kotlin.text.StringsKt.startsWith$default(name, "p2p", false, 2, (java.lang.Object) null)) {
                return 2;
            }
            return kotlin.text.StringsKt.startsWith$default(name, "wlan", false, 2, (java.lang.Object) null) ? 3 : 4;
        }

        public final boolean fpOpTokenMatches(java.lang.String str, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "expected");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "provided");
            byte[] bytes = str.getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bytes2 = str2.getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            return java.security.MessageDigest.isEqual(bytes, bytes2);
        }
    }
}
