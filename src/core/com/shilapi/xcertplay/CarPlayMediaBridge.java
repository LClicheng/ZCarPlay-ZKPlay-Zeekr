package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaBridge.kt */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\b\u0000\u0018\u0000 [2\u00060\u0001j\u0002`\u0002:\u0001[BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0004\b\u000e\u0010\u000fB9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0004\b\u000e\u0010\u0010J\"\u0010<\u001a\u00020\r2\b\u0010=\u001a\u0004\u0018\u00010(2\u0006\u0010>\u001a\u00020(2\u0006\u0010?\u001a\u00020(H\u0002J\u0010\u0010@\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u0007H\u0002J\b\u0010B\u001a\u00020\rH\u0002J\b\u0010C\u001a\u00020\rH\u0002J\u0016\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020(J\u0006\u0010G\u001a\u00020\rJ\u000e\u0010H\u001a\u00020\r2\u0006\u0010I\u001a\u00020\u0007J\u000e\u0010J\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010K\u001a\u00020\r2\u0006\u0010L\u001a\u00020(J\u000e\u0010M\u001a\u00020\r2\u0006\u0010L\u001a\u00020(J\u000e\u0010N\u001a\u00020\r2\u0006\u0010O\u001a\u00020\bJ\u000e\u0010P\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\bJ\u0010\u0010R\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\bH\u0002J\u0006\u0010S\u001a\u00020\rJ2\u0010T\u001a\u00020\r2\u0006\u0010U\u001a\u00020,2\b\u0010V\u001a\u0004\u0018\u00010.2\u0006\u0010W\u001a\u00020\u000b2\u0006\u0010X\u001a\u00020\b2\b\b\u0002\u0010Y\u001a\u00020\bJ\b\u0010Z\u001a\u00020\rH\u0016R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001fR\u000e\u0010 \u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\u000203X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010:\u001a\u0004\u0018\u00010;X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayMediaBridge;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "context", "Landroid/content/Context;", "sendToPhone", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "outputLatencyMillis", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "focusChanged", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "closed", "playing", "lastReportedPhoneState", "Ljava/lang/Boolean;", "pauseRequested", "pauseRequestedAt", "explicitPhonePause", "resumePrepared", "mediaAudioActive", "mediaStreamEnded", "newMediaStreamActive", "main", "Landroid/os/Handler;", "bufferedRate", "Ljava/lang/Integer;", "phonePlaybackRevision", "commands", "Lcom/shilapi/xcertplay/MediaCommandGate;", "positionClock", "Lcom/shilapi/xcertplay/PlaybackPositionClock;", "lyricIdentity", "Lcom/shilapi/xcertplay/LyricTrackIdentity;", "mediaIdPrefix", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "trackRevision", "awaitingTrackElapsed", "standardMetadata", "Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "standardArtwork", "Landroid/graphics/Bitmap;", "vendorMetadata", "vendorArtwork", "sourceType", "standard", "Lcom/shilapi/xcertplay/StandardMediaSessionAdapter;", "getStandard$common", "()Lcom/shilapi/xcertplay/StandardMediaSessionAdapter;", "zeekr", "Lcom/shilapi/xcertplay/ZeekrMediaCenterAdapter;", "focusHandoff", "Lcom/shilapi/xcertplay/BufferedMusicFocusRecovery;", "lyrics", "Lcom/shilapi/xcertplay/CarPlayLyrics;", "onCanonicalTrackResolved", "mediaId", "resolvedTitle", "resolvedArtist", "onStandardFocusChanged", "change", "clearStalePauseRequest", "restorePhoneMediaFocus", "send", "index", "source", "onMediaPcmStarted", "onBufferedMediaRate", "rate", "onBufferedMediaPlayback", "onBufferedMediaTransition", "reason", "onAudioTrackReleasing", "onMediaAudioChanged", "active", "onIphonePlaying", "value", "setPlayingState", "refresh", "update", "info", "artwork", "timestamp", "metadataChanged", "elapsedFresh", "close", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayMediaBridge implements java.lang.AutoCloseable {
    private static final com.shilapi.xcertplay.CarPlayMediaBridge.Companion Companion = new com.shilapi.xcertplay.CarPlayMediaBridge.Companion(null);

    @java.lang.Deprecated
    public static final long PAUSE_ACK_TIMEOUT_MILLIS = 1800;
    private boolean awaitingTrackElapsed;
    private java.lang.Integer bufferedRate;
    private boolean closed;
    private final com.shilapi.xcertplay.MediaCommandGate commands;
    private boolean explicitPhonePause;
    private final kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> focusChanged;
    private final com.shilapi.xcertplay.BufferedMusicFocusRecovery focusHandoff;
    private java.lang.Boolean lastReportedPhoneState;
    private final com.shilapi.xcertplay.LyricTrackIdentity lyricIdentity;
    private final com.shilapi.xcertplay.CarPlayLyrics lyrics;
    private final android.os.Handler main;
    private boolean mediaAudioActive;
    private final java.lang.String mediaIdPrefix;
    private boolean mediaStreamEnded;
    private boolean newMediaStreamActive;
    private boolean pauseRequested;
    private long pauseRequestedAt;
    private long phonePlaybackRevision;
    private boolean playing;
    private final com.shilapi.xcertplay.PlaybackPositionClock positionClock;
    private boolean resumePrepared;
    private final kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Boolean> sendToPhone;
    private final int sourceType;
    private final com.shilapi.xcertplay.StandardMediaSessionAdapter standard;
    private android.graphics.Bitmap standardArtwork;
    private com.shilapi.xcertplay.media.CarPlayNowPlaying standardMetadata;
    private long trackRevision;
    private android.graphics.Bitmap vendorArtwork;
    private com.shilapi.xcertplay.media.CarPlayNowPlaying vendorMetadata;
    private final com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekr;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$0() {
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$1() {
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CarPlayMediaBridge(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> function1, kotlin.jvm.functions.Function0<java.lang.Long> function0, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function2) {
        java.lang.Object obj;
        java.lang.Object obj2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "sendToPhone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "outputLatencyMillis");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "focusChanged");
        this.sendToPhone = function1;
        this.focusChanged = function2;
        this.main = new android.os.Handler(android.os.Looper.getMainLooper());
        com.shilapi.xcertplay.CarPlayLyrics carPlayLyrics = null;
        carPlayLyrics = null;
        this.commands = new com.shilapi.xcertplay.MediaCommandGate(null, 1, null);
        com.shilapi.xcertplay.PlaybackPositionClock playbackPositionClock = new com.shilapi.xcertplay.PlaybackPositionClock(null, 1, null);
        playbackPositionClock.fpAssignOutLatencyMs(function0);
        this.positionClock = playbackPositionClock;
        this.lyricIdentity = new com.shilapi.xcertplay.LyricTrackIdentity(null, 1, null);
        java.lang.String string = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.mediaIdPrefix = string;
        int iLoadZeekrMediaSource = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.loadZeekrMediaSource(context);
        this.sourceType = iLoadZeekrMediaSource;
        this.standard = new com.shilapi.xcertplay.StandardMediaSessionAdapter(context, new com.shilapi.xcertplay.CarPlayMediaBridge$standard$1(this), new com.shilapi.xcertplay.CarPlayMediaBridge$standard$2(this), iLoadZeekrMediaSource, new com.shilapi.xcertplay.CarPlayMediaBridge$standard$3(this));
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = this;
            obj = kotlin.Result.constructor-impl(new com.shilapi.xcertplay.ZeekrMediaCenterAdapter(context, (java.util.concurrent.Executor) null, this.sourceType, this.positionClock, (java.util.concurrent.Executor) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj3) {
                    return com.shilapi.xcertplay.CarPlayMediaBridge.zeekr$lambda$4$lambda$3(this.f$0, ((java.lang.Integer) obj3).intValue());
                }
            }, 18, (kotlin.jvm.internal.DefaultConstructorMarker) null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE.record("zeekr", "construction-failed", th2);
        }
        final com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = (com.shilapi.xcertplay.ZeekrMediaCenterAdapter) (kotlin.Result.isFailure-impl(obj) ? null : obj);
        this.zeekr = zeekrMediaCenterAdapter;
        com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter = this.standard;
        java.lang.String packageName = context.getPackageName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        this.focusHandoff = new com.shilapi.xcertplay.BufferedMusicFocusRecovery(standardMediaSessionAdapter, packageName, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda3
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayMediaBridge.focusHandoff$lambda$6(this.f$0));
            }
        }, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj3, java.lang.Object obj4) {
                return com.shilapi.xcertplay.CarPlayMediaBridge.focusHandoff$lambda$7(this.f$0, (java.lang.String) obj3, (kotlin.jvm.functions.Function1) obj4);
            }
        });
        if (zeekrMediaCenterAdapter != null) {
            zeekrMediaCenterAdapter = com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullZeekrLyrics(context) ? zeekrMediaCenterAdapter : null;
            if (zeekrMediaCenterAdapter != null) {
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge2 = this;
                    obj2 = kotlin.Result.constructor-impl(com.shilapi.xcertplay.CarPlayLyrics.INSTANCE.create(context, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda5
                        public final java.lang.Object invoke(java.lang.Object obj3) {
                            return com.shilapi.xcertplay.CarPlayMediaBridge.lyrics$lambda$16$lambda$14$lambda$9((java.lang.String) obj3);
                        }
                    }, this.positionClock, new kotlin.jvm.functions.Function3() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda6
                        public final java.lang.Object invoke(java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5) {
                            return com.shilapi.xcertplay.CarPlayMediaBridge.lyrics$lambda$16$lambda$14$lambda$11(this.f$0, (java.lang.String) obj3, (java.lang.String) obj4, (java.lang.String) obj5);
                        }
                    }, new kotlin.jvm.functions.Function3() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda7
                        public final java.lang.Object invoke(java.lang.Object obj3, java.lang.Object obj4, java.lang.Object obj5) {
                            return com.shilapi.xcertplay.CarPlayMediaBridge.lyrics$lambda$16$lambda$14$lambda$13(this.f$0, zeekrMediaCenterAdapter, (java.lang.String) obj3, (java.lang.String) obj4, (java.lang.String) obj5);
                        }
                    }));
                } catch (java.lang.Throwable th3) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                }
                java.lang.Throwable th4 = kotlin.Result.exceptionOrNull-impl(obj2);
                if (th4 != null) {
                    com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE.record("lyrics", "construction-failed", th4);
                }
                carPlayLyrics = (com.shilapi.xcertplay.CarPlayLyrics) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
            }
        }
        this.lyrics = carPlayLyrics;
    }

    public /* synthetic */ CarPlayMediaBridge(android.content.Context context, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, function1, (i & 4) != 0 ? new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda8
            public final java.lang.Object invoke() {
                return java.lang.Long.valueOf(com.shilapi.xcertplay.CarPlayMediaBridge._init_$lambda$0());
            }
        } : function0, function2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CarPlayMediaBridge(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> function1, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function2) {
        this(context, function1, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Long.valueOf(com.shilapi.xcertplay.CarPlayMediaBridge._init_$lambda$1());
            }
        }, function2);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "sendToPhone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "focusChanged");
    }

    /* JADX INFO: renamed from: getStandard$common, reason: from getter */
    public final com.shilapi.xcertplay.StandardMediaSessionAdapter getStandard() {
        return this.standard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit zeekr$lambda$4$lambda$3(com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge, int i) {
        carPlayMediaBridge.send(i, "zeekr-card");
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean focusHandoff$lambda$6(com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge) {
        com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = carPlayMediaBridge.zeekr;
        return zeekrMediaCenterAdapter != null && zeekrMediaCenterAdapter.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit focusHandoff$lambda$7(com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge, java.lang.String str, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "reason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "result");
        com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = carPlayMediaBridge.zeekr;
        if (zeekrMediaCenterAdapter != null) {
            zeekrMediaCenterAdapter.recordFocusOwner(str, function1);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit lyrics$lambda$16$lambda$14$lambda$9(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "lyrics", str, null, 4, null);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit lyrics$lambda$16$lambda$14$lambda$11(final com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge, final java.lang.String str, final java.lang.String str2, final java.lang.String str3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "resolvedTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "resolvedArtist");
        carPlayMediaBridge.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpOpOnCanonicalTrackResolved(str, str2, str3);
            }
        });
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit lyrics$lambda$16$lambda$14$lambda$13(com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge, com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "line");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "lrc");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            zeekrMediaCenterAdapter.updateLyric(str2, str3, str);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void fpOpOnCanonicalTrackResolved(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        kotlin.Unit unit;
        if (!this.closed && str != null) {
            long j = this.trackRevision;
            if (j != 0) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(str, this.mediaIdPrefix + "-" + j)) {
                    this.lyricIdentity.fpLocateCanonicalSong(this.trackRevision, str2, str3);
                    com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying = this.vendorMetadata;
                    if (carPlayNowPlaying == null) {
                        return;
                    }
                    java.lang.String artist = str3;
                    if (kotlin.text.StringsKt.isBlank(artist) && (artist = carPlayNowPlaying.getArtist()) == null) {
                        artist = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    }
                    com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlayingCopy$default = com.shilapi.xcertplay.media.CarPlayNowPlaying.copy$default(carPlayNowPlaying, str2, null, artist, null, null, null, null, false, null, 506, null);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayNowPlayingCopy$default, this.vendorMetadata)) {
                        return;
                    }
                    this.vendorMetadata = carPlayNowPlayingCopy$default;
                    this.standardMetadata = carPlayNowPlayingCopy$default;
                    this.standard.fpPatchMetadata(carPlayNowPlayingCopy$default, this.vendorArtwork);
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.Companion;
                        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = this;
                        com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this.zeekr;
                        if (zeekrMediaCenterAdapter != null) {
                            java.lang.String title = carPlayNowPlayingCopy$default.getTitle();
                            if (title == null) {
                                title = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                            }
                            java.lang.String artist2 = carPlayNowPlayingCopy$default.getArtist();
                            if (artist2 == null) {
                                artist2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                            }
                            java.lang.String album = carPlayNowPlayingCopy$default.getAlbum();
                            if (album == null) {
                                album = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                            }
                            zeekrMediaCenterAdapter.updateTrack(title, artist2, album, this.vendorArtwork, str, carPlayNowPlayingCopy$default.getDurationMillis());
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
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStandardFocusChanged(int change) {
        this.focusChanged.invoke(java.lang.Integer.valueOf(change));
        if (change == -1) {
            this.focusHandoff.fpOpOnPermanentLoss();
        }
    }

    private final void fpPurgeStaleHoldReq() {
        if (!this.pauseRequested || android.os.SystemClock.elapsedRealtime() - this.pauseRequestedAt < PAUSE_ACK_TIMEOUT_MILLIS) {
            return;
        }
        this.pauseRequested = false;
        this.explicitPhonePause = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0024 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000c, B:9:0x0010, B:11:0x0014, B:16:0x0020, B:14:0x0019, B:18:0x0024), top: B:24:0x0001 }] */
    public final synchronized void restorePhoneMediaFocus() {
        java.lang.Integer num;
        fpPurgeStaleHoldReq();
        if (!this.closed && !this.pauseRequested && !this.explicitPhonePause) {
            if (this.playing || ((num = this.bufferedRate) != null && num.intValue() == 1)) {
                this.focusHandoff.fpOnHandsetContinue();
            } else if (this.newMediaStreamActive) {
                this.focusHandoff.fpOnHandsetContinue();
            }
        }
    }

    public final synchronized boolean send(int index, java.lang.String source) {
        java.lang.Object obj;
        int i;
        java.lang.Object obj2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        if (this.closed) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "command-input", "source=" + source + " index=" + index + " rejected=closed", null, 4, null);
            return false;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(source, "focus-loss") && !this.standard.fpCanRouteSelHold()) {
            return false;
        }
        boolean zFpVerifyJumpOp = com.shilapi.xcertplay.airplay.CarPlayMediaButton.INSTANCE.fpVerifyJumpOp(index);
        if (!zFpVerifyJumpOp && (1 > index || index >= 6)) {
            return false;
        }
        if (!zFpVerifyJumpOp && !this.commands.accept(index, this.playing)) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "command-input", "source=" + source + " index=" + index + " rejected=duplicate windowMs=300", null, 4, null);
            return false;
        }
        if (index == 0) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = this;
                java.lang.Boolean bool = (java.lang.Boolean) this.sendToPhone.invoke(java.lang.Integer.valueOf(index));
                bool.booleanValue();
                obj = kotlin.Result.constructor-impl(bool);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE.record("command", "transport-failed index=" + index, th2);
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = false;
            }
            boolean zBooleanValue = ((java.lang.Boolean) obj).booleanValue();
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "command", "source=" + source + " index=" + index + " sent=" + zBooleanValue, null, 4, null);
            return zBooleanValue;
        }
        if (!zFpVerifyJumpOp && !kotlin.jvm.internal.Intrinsics.areEqual(source, "focus-loss") && com.shilapi.xcertplay.CarPlayVideo.INSTANCE.fpOnMediaTok(index)) {
            com.shilapi.xcertplay.WheelKeyLog.note$default(com.shilapi.xcertplay.WheelKeyLog.INSTANCE, "media key " + source + " -> car video player " + index, 0L, 2, (java.lang.Object) null);
            return true;
        }
        if (index == 3) {
            i = this.playing ? 2 : 1;
        } else {
            i = index;
        }
        if (i == 1) {
            this.standard.fpReqSelFromStream(!this.playing);
        } else if (!kotlin.jvm.internal.Intrinsics.areEqual(source, "focus-loss") && i != 2) {
            this.standard.fpRestoreMutedTrack(source);
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge2 = this;
            java.lang.Boolean bool2 = (java.lang.Boolean) this.sendToPhone.invoke(java.lang.Integer.valueOf(index));
            bool2.booleanValue();
            obj2 = kotlin.Result.constructor-impl(bool2);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        java.lang.Throwable th4 = kotlin.Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE.record("command", "transport-failed index=" + index, th4);
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = false;
        }
        boolean zBooleanValue2 = ((java.lang.Boolean) obj2).booleanValue();
        if (!zBooleanValue2 && !zFpVerifyJumpOp) {
            this.commands.fpEvictFailedTransmit();
        }
        if (zBooleanValue2) {
            if (i == 1) {
                this.pauseRequested = false;
                this.explicitPhonePause = false;
                this.resumePrepared = true;
                this.phonePlaybackRevision++;
            } else if (i == 2) {
                this.standard.onExplicitPause();
                this.pauseRequested = true;
                this.pauseRequestedAt = android.os.SystemClock.elapsedRealtime();
                this.explicitPhonePause = !kotlin.jvm.internal.Intrinsics.areEqual(source, "focus-loss");
                this.resumePrepared = false;
                this.newMediaStreamActive = false;
                this.phonePlaybackRevision++;
                fpAssignPlayingPhase(false);
            }
        }
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "command", "source=" + source + " index=" + index + " sent=" + zBooleanValue2, null, 4, null);
        com.shilapi.xcertplay.WheelKeyLog.note$default(com.shilapi.xcertplay.WheelKeyLog.INSTANCE, "media key " + source + " -> CarPlay " + index + " sent=" + zBooleanValue2, 0L, 2, (java.lang.Object) null);
        return zBooleanValue2;
        throw th;
    }

    public final synchronized void onMediaPcmStarted() {
        java.lang.Integer num;
        if (this.closed) {
            return;
        }
        fpPurgeStaleHoldReq();
        if (this.pauseRequested) {
            return;
        }
        if (this.newMediaStreamActive || !kotlin.jvm.internal.Intrinsics.areEqual(this.lastReportedPhoneState, false) || this.resumePrepared || ((num = this.bufferedRate) != null && num.intValue() == 1)) {
            if (this.standard.onMediaPlaybackStarting(true)) {
                this.focusHandoff.fpOpOnPermanentLoss();
            }
            this.standard.onMediaPcmActivity(true);
            com.shilapi.xcertplay.StandardMediaSessionAdapter.requestFocus$default(this.standard, false, false, false, 7, null);
            this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.restorePhoneMediaFocus();
                }
            });
        }
    }

    public final synchronized void onBufferedMediaRate(int rate) {
        if (this.closed) {
            return;
        }
        fpPurgeStaleHoldReq();
        if (rate == 0 && this.pauseRequested) {
            this.pauseRequested = false;
        }
        java.lang.Integer num = this.bufferedRate;
        boolean z = num == null || num.intValue() != rate;
        boolean zOnBufferedMediaRate = this.standard.onBufferedMediaRate(rate);
        if (z) {
            this.bufferedRate = java.lang.Integer.valueOf(rate);
            final long j = this.phonePlaybackRevision + 1;
            this.phonePlaybackRevision = j;
            if (rate == 1 && ((zOnBufferedMediaRate || kotlin.jvm.internal.Intrinsics.areEqual(this.lastReportedPhoneState, false)) && !this.explicitPhonePause)) {
                this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.CarPlayMediaBridge.onBufferedMediaRate$lambda$25(this.f$0, j);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBufferedMediaRate$lambda$25(com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge, long j) {
        java.lang.Integer num;
        synchronized (carPlayMediaBridge) {
            if (!carPlayMediaBridge.closed && j == carPlayMediaBridge.phonePlaybackRevision && !carPlayMediaBridge.explicitPhonePause && (num = carPlayMediaBridge.bufferedRate) != null && num.intValue() == 1) {
                carPlayMediaBridge.focusHandoff.fpOnHandsetContinue();
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    public final synchronized void onBufferedMediaPlayback(boolean playing) {
        if (!this.closed && !playing) {
            java.lang.Integer num = this.bufferedRate;
            if (num != null && num.intValue() == 1) {
                this.bufferedRate = null;
                this.phonePlaybackRevision++;
            }
        }
    }

    public final synchronized void onBufferedMediaTransition(java.lang.String reason) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.closed) {
            return;
        }
        fpPurgeStaleHoldReq();
        if (this.pauseRequested) {
            return;
        }
        if (this.standard.onBufferedMediaTransition(reason)) {
            this.focusHandoff.fpOpOnPermanentLoss();
        }
    }

    public final synchronized void onAudioTrackReleasing(java.lang.String reason) {
        com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.closed || (zeekrMediaCenterAdapter = this.zeekr) == null || !zeekrMediaCenterAdapter.isAvailable()) {
            return;
        }
        fpPurgeStaleHoldReq();
        if (this.pauseRequested) {
            return;
        }
        if (this.standard.onAudioTrackReleasing(reason)) {
            this.focusHandoff.fpOpOnPermanentLoss();
        }
    }

    public final synchronized void onMediaAudioChanged(boolean active) {
        java.lang.Integer num;
        if (this.closed) {
            return;
        }
        if (!active) {
            this.mediaAudioActive = false;
            this.mediaStreamEnded = true;
            this.newMediaStreamActive = false;
            if (this.pauseRequested) {
                this.pauseRequested = false;
            }
            this.standard.onMediaPcmActivity(false);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.lastReportedPhoneState, true) || this.pauseRequested) {
                fpAssignPlayingPhase(false);
            }
            return;
        }
        fpPurgeStaleHoldReq();
        if (this.pauseRequested) {
            return;
        }
        boolean z = this.mediaStreamEnded;
        this.mediaAudioActive = true;
        this.mediaStreamEnded = false;
        if (z) {
            this.explicitPhonePause = false;
            this.newMediaStreamActive = true;
            java.lang.Integer num2 = this.bufferedRate;
            if (num2 != null && num2.intValue() == 0) {
                this.bufferedRate = null;
            }
        }
        if (this.newMediaStreamActive || !kotlin.jvm.internal.Intrinsics.areEqual(this.lastReportedPhoneState, false) || this.resumePrepared || ((num = this.bufferedRate) != null && num.intValue() == 1 && !this.explicitPhonePause)) {
            if (com.shilapi.xcertplay.StandardMediaSessionAdapter.onMediaPlaybackStarting$default(this.standard, false, 1, null)) {
                this.focusHandoff.fpOpOnPermanentLoss();
            }
            com.shilapi.xcertplay.StandardMediaSessionAdapter.requestFocus$default(this.standard, false, false, false, 7, null);
            fpAssignPlayingPhase(true);
        }
    }

    public final synchronized void onIphonePlaying(boolean value) {
        if (this.closed) {
            return;
        }
        fpPurgeStaleHoldReq();
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(this.lastReportedPhoneState, java.lang.Boolean.valueOf(value));
        if (!zAreEqual) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "phone", "playing=" + value, null, 4, null);
            this.phonePlaybackRevision = this.phonePlaybackRevision + 1;
        }
        this.lastReportedPhoneState = java.lang.Boolean.valueOf(value);
        if (value && this.pauseRequested) {
            return;
        }
        if (value && !zAreEqual) {
            this.explicitPhonePause = false;
            this.newMediaStreamActive = false;
        }
        if (!value && (!zAreEqual || this.pauseRequested)) {
            this.pauseRequested = false;
            this.bufferedRate = null;
            if (this.newMediaStreamActive && this.mediaAudioActive) {
                this.resumePrepared = false;
                return;
            } else {
                this.newMediaStreamActive = false;
                this.standard.onExplicitPause();
            }
        }
        this.resumePrepared = false;
        fpAssignPlayingPhase(value);
        if (value && !zAreEqual) {
            this.main.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.restorePhoneMediaFocus();
                }
            });
        }
    }

    private final void fpAssignPlayingPhase(boolean z) {
        kotlin.Unit unit;
        this.playing = z;
        this.positionClock.fpAssignPlaying(z);
        this.standard.fpAssignPlayingPhase(z);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = this;
            com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this.zeekr;
            if (zeekrMediaCenterAdapter != null) {
                zeekrMediaCenterAdapter.setPlayingState(z);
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

    public final synchronized void refresh() {
        kotlin.Unit unit;
        if (this.closed) {
            return;
        }
        this.standard.refresh();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = this;
            com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this.zeekr;
            if (zeekrMediaCenterAdapter != null) {
                zeekrMediaCenterAdapter.refresh();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "media", "cached-state-refreshed", null, 4, null);
    }

    public static /* synthetic */ void update$default(com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge, com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, android.graphics.Bitmap bitmap, long j, boolean z, boolean z2, int i, java.lang.Object obj) {
        if ((i & 16) != 0) {
            z2 = true;
        }
        carPlayMediaBridge.update(carPlayNowPlaying, bitmap, j, z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    public final synchronized void update(com.shilapi.xcertplay.media.CarPlayNowPlaying info, android.graphics.Bitmap artwork, long timestamp, boolean metadataChanged, boolean elapsedFresh) {
        java.lang.String str;
        java.lang.String str2;
        java.lang.Long l;
        java.lang.String str3;
        java.lang.String str4;
        java.lang.Long l2;
        kotlin.Unit unit;
        com.shilapi.xcertplay.CarPlayLyrics carPlayLyrics;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
        if (this.closed) {
            return;
        }
        com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlayingUpdate = this.lyricIdentity.update(info, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaBridge$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayMediaBridge.update$lambda$29(this.f$0, (java.lang.String) obj));
            }
        });
        java.lang.String liveLyricLine = this.lyricIdentity.getLiveLyricLine();
        long j = this.trackRevision;
        boolean z = true;
        boolean z2 = j != this.lyricIdentity.getRevision();
        if (z2) {
            this.trackRevision = this.lyricIdentity.getRevision();
            java.lang.Long elapsedMillis = info.getElapsedMillis();
            boolean z3 = !elapsedFresh && timestamp > 0 && android.os.SystemClock.elapsedRealtime() - timestamp <= 600 && elapsedMillis != null && elapsedMillis.longValue() < 3000;
            if (j == 0 || elapsedFresh || z3) {
                z = false;
            }
            this.awaitingTrackElapsed = z;
            this.positionClock.fpLaunchTrack(this.mediaIdPrefix + "-" + this.trackRevision);
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.record$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "lyrics-clock", "new-track position-reset", null, 4, null);
        } else if (elapsedFresh) {
            this.awaitingTrackElapsed = false;
        }
        long j2 = this.trackRevision;
        kotlin.Unit unit2 = null;
        if (j2 == 0) {
            str = null;
        } else {
            str = this.mediaIdPrefix + "-" + j2;
        }
        java.lang.Long elapsedMillis2 = this.awaitingTrackElapsed ? null : info.getElapsedMillis();
        boolean zUpdate = this.positionClock.update(elapsedMillis2, timestamp);
        com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlayingCopy$default = com.shilapi.xcertplay.media.CarPlayNowPlaying.copy$default(carPlayNowPlayingUpdate, null, null, null, null, null, null, null, false, null, 319, null);
        if (metadataChanged && (!kotlin.jvm.internal.Intrinsics.areEqual(this.standardMetadata, carPlayNowPlayingCopy$default) || this.standardArtwork != artwork || z2)) {
            this.standardMetadata = carPlayNowPlayingCopy$default;
            this.standardArtwork = artwork;
            this.standard.fpPatchMetadata(carPlayNowPlayingUpdate, artwork);
        }
        if (!metadataChanged && !z2) {
            str4 = liveLyricLine;
            l2 = elapsedMillis2;
        } else if (kotlin.jvm.internal.Intrinsics.areEqual(this.vendorMetadata, carPlayNowPlayingCopy$default) && this.vendorArtwork == artwork && !z2) {
            str4 = liveLyricLine;
            l2 = elapsedMillis2;
        } else {
            this.vendorMetadata = carPlayNowPlayingCopy$default;
            this.vendorArtwork = artwork;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = this;
                try {
                    com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this.zeekr;
                    if (zeekrMediaCenterAdapter != null) {
                        java.lang.String title = carPlayNowPlayingUpdate.getTitle();
                        if (title == null) {
                            title = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                        }
                        java.lang.String artist = carPlayNowPlayingUpdate.getArtist();
                        if (artist == null) {
                            artist = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                        }
                        java.lang.String album = carPlayNowPlayingUpdate.getAlbum();
                        if (album == null) {
                            album = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                        }
                        str2 = liveLyricLine;
                        l = elapsedMillis2;
                        try {
                            zeekrMediaCenterAdapter.updateTrack(title, artist, album, artwork, str, carPlayNowPlayingUpdate.getDurationMillis());
                            str3 = str;
                            try {
                                unit = kotlin.Unit.INSTANCE;
                            } catch (java.lang.Throwable th) {
                                th = th;
                                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                            }
                        } catch (java.lang.Throwable th2) {
                            th = th2;
                            str3 = str;
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        }
                    } else {
                        l = elapsedMillis2;
                        str2 = liveLyricLine;
                        str3 = str;
                        unit = null;
                    }
                    kotlin.Result.constructor-impl(unit);
                } catch (java.lang.Throwable th3) {
                    th = th3;
                    l = elapsedMillis2;
                    str2 = liveLyricLine;
                }
            } catch (java.lang.Throwable th4) {
                th = th4;
                str2 = liveLyricLine;
                l = elapsedMillis2;
            }
            str4 = str2;
            com.shilapi.xcertplay.CarPlayLyrics carPlayLyrics2 = this.lyrics;
            if (carPlayLyrics2 != null) {
                java.lang.String title2 = carPlayNowPlayingUpdate.getTitle();
                if (title2 == null) {
                    title2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                java.lang.String artist2 = carPlayNowPlayingUpdate.getArtist();
                if (artist2 == null) {
                    artist2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                java.lang.String str5 = artist2;
                java.lang.Long durationMillis = carPlayNowPlayingUpdate.getDurationMillis();
                java.lang.String album2 = carPlayNowPlayingUpdate.getAlbum();
                if (album2 == null) {
                    album2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                java.lang.String str6 = album2;
                l2 = l;
                carPlayLyrics2.onTrack(title2, str5, durationMillis, str3, str6);
                str = str3;
            } else {
                l2 = l;
                str = str3;
            }
        }
        if (str4 != null && (carPlayLyrics = this.lyrics) != null) {
            carPlayLyrics.onLiveLyric(str, str4, this.positionClock.positionFor(str));
        }
        this.standard.fpPatchPos(l2, timestamp);
        if (zUpdate && !z2) {
            try {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge2 = this;
                com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter2 = this.zeekr;
                if (zeekrMediaCenterAdapter2 != null) {
                    zeekrMediaCenterAdapter2.scheduleProgress();
                    unit2 = kotlin.Unit.INSTANCE;
                }
                kotlin.Result.constructor-impl(unit2);
            } catch (java.lang.Throwable th5) {
                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean update$lambda$29(com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.CarPlayLyrics carPlayLyrics = carPlayMediaBridge.lyrics;
        return carPlayLyrics != null && carPlayLyrics.fpVerifyLyricCopy(str);
    }

    @Override // java.lang.AutoCloseable
    public synchronized void close() {
        kotlin.Unit unit;
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.standard.close();
        kotlin.Unit unit2 = null;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = this;
            com.shilapi.xcertplay.CarPlayLyrics carPlayLyrics = this.lyrics;
            if (carPlayLyrics != null) {
                carPlayLyrics.close();
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge2 = this;
            com.shilapi.xcertplay.ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this.zeekr;
            if (zeekrMediaCenterAdapter != null) {
                zeekrMediaCenterAdapter.close();
                unit2 = kotlin.Unit.INSTANCE;
            }
            kotlin.Result.constructor-impl(unit2);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
    }

    /* JADX INFO: compiled from: CarPlayMediaBridge.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayMediaBridge$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PAUSE_ACK_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
