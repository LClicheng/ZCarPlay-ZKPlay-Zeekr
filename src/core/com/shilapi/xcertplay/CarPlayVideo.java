package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayVideo.kt */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001TB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u0012J\u000f\u00104\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0002\u00105J\u0010\u00106\u001a\u0002012\u0006\u00107\u001a\u00020\u001bH\u0016J\b\u00108\u001a\u000201H\u0016J\b\u00109\u001a\u000201H\u0016J&\u0010:\u001a\u0002012\u0006\u0010\u0013\u001a\u00020\t2\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00160<H\u0016J\u000e\u0010=\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u0007J\u000e\u0010?\u001a\u0002012\u0006\u00103\u001a\u00020\u001bJ\u000e\u0010@\u001a\u0002012\u0006\u0010A\u001a\u00020\u0007J\u0015\u0010B\u001a\u0002012\b\u0010C\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010(J&\u0010D\u001a\u0002012\u0006\u0010\u0013\u001a\u00020\t2\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00160<H\u0002J\u0010\u0010J\u001a\u0004\u0018\u00010K2\u0006\u0010\u0018\u001a\u00020\u0005J\u001e\u0010L\u001a\u0002012\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00160<H\u0002J\n\u0010M\u001a\u0004\u0018\u00010NH\u0002J&\u0010O\u001a\u0002012\u0006\u0010\u0013\u001a\u00020\t2\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00160<H\u0002J\b\u0010P\u001a\u000201H\u0002J\u0010\u0010Q\u001a\u0002012\u0006\u0010R\u001a\u00020\u0005H\u0002J\b\u0010S\u001a\u000201H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u001b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u001e\u0010$\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010)\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010E\u001a\u001c\u0012\u0004\u0012\u00020\t\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030<0G0FX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayVideo;", "Lcom/shilapi/xcertplay/orchestration/CarPlayVideoListener;", "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SKIP_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "URL_TIMEOUT_SECONDS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "main", "Landroid/os/Handler;", "sender", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "appContext", "Landroid/content/Context;", "controller", "Lcom/shilapi/xcertplay/orchestration/CarPlayController;", "streamId", "Ljava/lang/Long;", "itemUuid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "url", "getUrl", "()Ljava/lang/String;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "streaming", "getStreaming", "()Z", "startMillis", "getStartMillis", "()I", "playing", "getPlaying", "pendingSeekMillis", "getPendingSeekMillis", "()Ljava/lang/Integer;", "setPendingSeekMillis", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "activity", "Lcom/shilapi/xcertplay/CarPlayVideoActivity;", "getActivity", "()Lcom/shilapi/xcertplay/CarPlayVideoActivity;", "setActivity", "(Lcom/shilapi/xcertplay/CarPlayVideoActivity;)V", "attach", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "next", "readParked", "()Ljava/lang/Boolean;", "onVideoAllowedChanged", "allowed", "onVideoSessionEnded", "onVideoUiRequested", "onVideoMessage", "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onMediaKey", "index", "setPlaying", "onPlayerFailed", "code", "onPlayerClosed", "positionMillis", "handle", "pendingUrls", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/CompletableFuture;", "nextUrlRequest", "Ljava/util/concurrent/atomic/AtomicLong;", "resolveOnIphone", "Lcom/shilapi/xcertplay/CarPlayVideo$LoadedUrl;", "onUrlLoaded", "playerState", "Lcom/shilapi/xcertplay/airplay/VideoInCar$PlayerState;", "reply", "show", "closePlayer", "reason", "stop", "LoadedUrl", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayVideo implements com.shilapi.xcertplay.orchestration.CarPlayVideoListener {
    public static final int SKIP_MILLIS = 10000;
    private static final java.lang.String TAG = "DiPlay-Video";
    private static final long URL_TIMEOUT_SECONDS = 10;
    private static com.shilapi.xcertplay.CarPlayVideoActivity activity;
    private static volatile android.content.Context appContext;
    private static volatile com.shilapi.xcertplay.orchestration.CarPlayController controller;
    private static volatile java.lang.Object itemUuid;
    private static java.lang.Integer pendingSeekMillis;
    private static boolean playing;
    private static int startMillis;
    private static volatile java.lang.Long streamId;
    private static boolean streaming;
    private static java.lang.String url;
    public static final com.shilapi.xcertplay.CarPlayVideo INSTANCE = new com.shilapi.xcertplay.CarPlayVideo();
    private static final android.os.Handler main = new android.os.Handler(android.os.Looper.getMainLooper());
    private static final java.util.concurrent.ExecutorService sender = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.CarPlayVideo$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.ThreadFactory
        public final java.lang.Thread newThread(java.lang.Runnable runnable) {
            return com.shilapi.xcertplay.CarPlayVideo.sender$lambda$1(runnable);
        }
    });
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.util.concurrent.CompletableFuture<java.util.Map<?, ?>>> pendingUrls = new java.util.concurrent.ConcurrentHashMap<>();
    private static final java.util.concurrent.atomic.AtomicLong nextUrlRequest = new java.util.concurrent.atomic.AtomicLong(1);

    @Override // com.shilapi.xcertplay.orchestration.CarPlayVideoListener
    public java.lang.Boolean readParked() {
        return null;
    }

    private CarPlayVideo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread sender$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "diplay-video-reply");
        thread.setDaemon(true);
        return thread;
    }

    public final java.lang.String getUrl() {
        return url;
    }

    public final boolean fpFetchStreaming() {
        return streaming;
    }

    public final int fpFetchLaunchMs() {
        return startMillis;
    }

    public final boolean getPlaying() {
        return playing;
    }

    public final void fpAssignQueuedJumpMs(java.lang.Integer num) {
        pendingSeekMillis = num;
    }

    public final java.lang.Integer fpFetchQueuedJumpMs() {
        return pendingSeekMillis;
    }

    public final com.shilapi.xcertplay.CarPlayVideoActivity getActivity() {
        return activity;
    }

    public final void setActivity(com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity) {
        activity = carPlayVideoActivity;
    }

    public final void attach(android.content.Context context, com.shilapi.xcertplay.orchestration.CarPlayController next) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(next, "next");
        appContext = context.getApplicationContext();
        controller = next;
        next.fpAssignVisualSink(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVideoAllowedChanged$lambda$2() {
        INSTANCE.fpShutPlayer("the car left P");
    }

    @Override // com.shilapi.xcertplay.orchestration.CarPlayVideoListener
    public void onVideoAllowedChanged(boolean allowed) {
        if (allowed) {
            return;
        }
        main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayVideo$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayVideo.onVideoAllowedChanged$lambda$2();
            }
        });
    }

    @Override // com.shilapi.xcertplay.orchestration.CarPlayVideoListener
    public void onVideoSessionEnded() {
        main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayVideo$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayVideo.onVideoSessionEnded$lambda$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVideoSessionEnded$lambda$3() {
        INSTANCE.stop();
        streamId = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVideoUiRequested$lambda$4() {
        INSTANCE.show();
    }

    @Override // com.shilapi.xcertplay.orchestration.CarPlayVideoListener
    public void onVideoUiRequested() {
        main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayVideo$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayVideo.onVideoUiRequested$lambda$4();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVideoMessage$lambda$5(long j, java.util.Map map) {
        INSTANCE.handle(j, map);
    }

    @Override // com.shilapi.xcertplay.orchestration.CarPlayVideoListener
    public void onVideoMessage(final long streamId2, final java.util.Map<java.lang.String, ? extends java.lang.Object> message) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
        main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayVideo$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayVideo.onVideoMessage$lambda$5(streamId2, message);
            }
        });
    }

    public final boolean fpOnMediaTok(int i) {
        com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity = activity;
        if (carPlayVideoActivity == null) {
            return false;
        }
        if (i == 4) {
            carPlayVideoActivity.skip(SKIP_MILLIS);
        } else if (i == 5) {
            carPlayVideoActivity.skip(-10000);
        } else {
            fpAssignPlaying(!playing);
        }
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void fpAssignPlaying(boolean z) {
        playing = z;
        com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity = activity;
        if (carPlayVideoActivity != null) {
            carPlayVideoActivity.fpCommitFreq();
        }
        java.lang.Long l = streamId;
        if (l != null) {
            INSTANCE.reply(l.longValue(), com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.fpPlaybackPhaseAlert(z, itemUuid));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void fpOpOnPlayerFailed(int i) {
        com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-Video", "item cannot play here code=" + i);
        java.lang.Long l = streamId;
        if (l != null) {
            INSTANCE.reply(l.longValue(), com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.fpFaultAlert(itemUuid, i));
        }
        android.content.Context context = appContext;
        if (context != null) {
            android.widget.Toast.makeText(context, com.shilapi.xcertplay.host.R.string.video_cannot_play, 1).show();
        }
        stop();
    }

    public final void fpOpOnPlayerClosed(java.lang.Integer num) {
        if (num != null) {
            startMillis = num.intValue();
        }
        if (playing) {
            fpAssignPlaying(false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ae, code lost:
    
        stop();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013f, code lost:
    
        if (r1.equals("stop") == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ab, code lost:
    
        if (r1.equals("removePlayQueueItem") == false) goto L102;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void handle(long r8, java.util.Map<java.lang.String, ? extends java.lang.Object> r10) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.CarPlayVideo.handle(long, java.util.Map):void");
    }

    /* JADX INFO: compiled from: CarPlayVideo.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayVideo$LoadedUrl;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "data", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "location", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/Integer;[BLjava/lang/String;)V", "getStatus", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()[B", "getLocation", "()Ljava/lang/String;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LoadedUrl {
        private final byte[] data;
        private final java.lang.String location;
        private final java.lang.Integer status;

        public LoadedUrl(java.lang.Integer num, byte[] bArr, java.lang.String str) {
            this.status = num;
            this.data = bArr;
            this.location = str;
        }

        public final byte[] getData() {
            return this.data;
        }

        public final java.lang.String getLocation() {
            return this.location;
        }

        public final java.lang.Integer getStatus() {
            return this.status;
        }
    }

    public final com.shilapi.xcertplay.CarPlayVideo.LoadedUrl resolveOnIphone(java.lang.String url2) {
        java.util.Map<?, ?> map;
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url2, "url");
        java.lang.Long l = streamId;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        long andIncrement = nextUrlRequest.getAndIncrement();
        java.util.concurrent.CompletableFuture<java.util.Map<?, ?>> completableFuture = new java.util.concurrent.CompletableFuture<>();
        java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.util.concurrent.CompletableFuture<java.util.Map<?, ?>>> concurrentHashMap = pendingUrls;
        concurrentHashMap.put(java.lang.Long.valueOf(andIncrement), completableFuture);
        reply(jLongValue, kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "unhandledURL"), kotlin.TuplesKt.to("kind", "request"), kotlin.TuplesKt.to("request", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("FCUP_Response_URL", url2), kotlin.TuplesKt.to("FCUP_Response_IsContentKeyRequest", false), kotlin.TuplesKt.to("FCUP_Response_RequestID", java.lang.Long.valueOf(andIncrement))})), kotlin.TuplesKt.to("item", kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("uuid", itemUuid)}))}));
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Video", "asked the iPhone to load a " + android.net.Uri.parse(url2).getScheme() + " URL request=" + andIncrement);
        try {
            try {
                map = completableFuture.get(10L, java.util.concurrent.TimeUnit.SECONDS);
                concurrentHashMap.remove(java.lang.Long.valueOf(andIncrement));
            } catch (java.lang.Exception unused) {
                com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-Video", "no iPhone answer for request=" + andIncrement);
                pendingUrls.remove(java.lang.Long.valueOf(andIncrement));
                map = null;
            }
            if (map == null) {
                return null;
            }
            java.lang.Object obj2 = map.get("FCUP_Response_Headers");
            java.util.Map map2 = obj2 instanceof java.util.Map ? (java.util.Map) obj2 : null;
            java.lang.Object obj3 = map.get("FCUP_Response_StatusCode");
            java.lang.Number number = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
            java.lang.Integer numValueOf = number != null ? java.lang.Integer.valueOf(number.intValue()) : null;
            java.lang.Object obj4 = map.get("FCUP_Response_Data");
            byte[] bArr = obj4 instanceof byte[] ? (byte[]) obj4 : null;
            if (map2 == null || (obj = map2.get("Location")) == null) {
                obj = map2 != null ? map2.get("location") : null;
            }
            return new com.shilapi.xcertplay.CarPlayVideo.LoadedUrl(numValueOf, bArr, obj instanceof java.lang.String ? (java.lang.String) obj : null);
        } catch (java.lang.Throwable th) {
            pendingUrls.remove(java.lang.Long.valueOf(andIncrement));
            throw th;
        }
    }

    private final void fpOnUriLoaded(java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        java.util.concurrent.CompletableFuture<java.util.Map<?, ?>> completableFuture;
        java.lang.Object obj = map.get("response");
        java.util.Map<?, ?> map2 = obj instanceof java.util.Map ? (java.util.Map) obj : null;
        java.lang.Object obj2 = map2 != null ? map2.get("FCUP_Response_RequestID") : null;
        java.lang.Number number = obj2 instanceof java.lang.Number ? (java.lang.Number) obj2 : null;
        java.lang.Long lValueOf = number != null ? java.lang.Long.valueOf(number.longValue()) : null;
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Video", "iPhone unhandledURL answer request=" + lValueOf + " keys=" + map.keySet() + " responseKeys=" + (map2 != null ? map2.keySet() : null));
        if (lValueOf == null || (completableFuture = pendingUrls.get(lValueOf)) == null) {
            return;
        }
        completableFuture.complete(map2);
    }

    private final com.shilapi.xcertplay.airplay.VideoInCar.PlayerState fpPlayerPhase() {
        com.shilapi.xcertplay.airplay.VideoInCar.PlayerState playerStateState;
        com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity = activity;
        if (carPlayVideoActivity != null && (playerStateState = carPlayVideoActivity.state()) != null) {
            return playerStateState;
        }
        if (url != null) {
            return new com.shilapi.xcertplay.airplay.VideoInCar.PlayerState(false, false, ((double) startMillis) / 1000.0d, 0.0d, 0.0d);
        }
        return null;
    }

    private final void reply(final long streamId2, final java.util.Map<java.lang.String, ? extends java.lang.Object> message) {
        final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = controller;
        if (carPlayController == null) {
            return;
        }
        sender.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayVideo$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayVideo.reply$lambda$14(message, carPlayController, streamId2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reply$lambda$14(java.util.Map map, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, long j) {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(carPlayController.fpTransmitVisualPacket(j, map)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-Video", "reply " + map.get("type") + " failed: " + th2.getClass().getSimpleName());
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (((java.lang.Boolean) obj).booleanValue()) {
            return;
        }
        com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-Video", "reply " + map.get("type") + " not sent");
    }

    private final void show() {
        android.content.Context context = appContext;
        if (context == null) {
            return;
        }
        if (url == null) {
            com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-Video", "video player requested without a playable item");
        } else if (!com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.getAllowed()) {
            com.shilapi.xcertplay.DiagnosticLog.w("DiPlay-Video", "video player requested while not parked");
        } else if (activity == null) {
            context.startActivity(new android.content.Intent(context, (java.lang.Class<?>) com.shilapi.xcertplay.CarPlayVideoActivity.class).addFlags(268435456));
        }
    }

    private final void fpShutPlayer(java.lang.String str) {
        com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity = activity;
        if (carPlayVideoActivity == null) {
            return;
        }
        com.shilapi.xcertplay.DiagnosticLog.i("DiPlay-Video", "closing the video player: " + str);
        carPlayVideoActivity.finish();
    }

    private final void stop() {
        url = null;
        itemUuid = null;
        playing = false;
        pendingSeekMillis = null;
        com.shilapi.xcertplay.CarPlayVideoActivity carPlayVideoActivity = activity;
        if (carPlayVideoActivity != null) {
            carPlayVideoActivity.finish();
        }
    }
}
