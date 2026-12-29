package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaKeys.kt */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001jB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u0011J\u0010\u0010)\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010\u0011J\b\u0010+\u001a\u0004\u0018\u00010,J\u0006\u0010-\u001a\u00020&J\u000e\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020\"J\u000e\u00103\u001a\u00020&2\u0006\u00104\u001a\u000200J\u000e\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020\u0005J\u000e\u00107\u001a\u00020&2\u0006\u00106\u001a\u00020\u0005J\u0018\u00108\u001a\u00020&2\u0006\u0010*\u001a\u00020\u00112\u0006\u00104\u001a\u000200H\u0002J\u000e\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020;J\u000e\u0010<\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0011J\u0010\u0010=\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0011H\u0002J \u0010>\u001a\u00020&2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\"2\u0006\u0010@\u001a\u00020AH\u0002J\"\u0010B\u001a\u00020&2\u0006\u0010*\u001a\u00020\u00012\u0006\u0010?\u001a\u00020\"2\b\u0010C\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010D\u001a\u000200H\u0002J\b\u0010E\u001a\u000200H\u0002J\u0010\u0010F\u001a\u00020&2\u0006\u0010G\u001a\u00020\rH\u0002J\u0010\u0010H\u001a\u00020&2\u0006\u0010*\u001a\u00020\u0011H\u0002J\b\u0010I\u001a\u00020&H\u0002J\u001d\u0010J\u001a\u0002002\u0006\u0010K\u001a\u00020\"2\u0006\u0010L\u001a\u00020\u0005H\u0000¢\u0006\u0002\bMJ\u0018\u0010N\u001a\u00020&2\u0006\u0010K\u001a\u00020\"2\u0006\u0010L\u001a\u00020\u0005H\u0002J\u0015\u0010O\u001a\u00020&2\u0006\u0010K\u001a\u00020\"H\u0000¢\u0006\u0002\bPJ\r\u0010Q\u001a\u000200H\u0000¢\u0006\u0002\bRJ\u001d\u0010S\u001a\u0002002\u0006\u0010T\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001aH\u0000¢\u0006\u0002\bUJ!\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0002\bYJ\n\u0010Z\u001a\u0004\u0018\u00010\u001fH\u0002J\u0017\u0010[\u001a\u0004\u0018\u00010\u001f2\u0006\u0010'\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\\J;\u0010]\u001a\u0004\u0018\u00010\u001f2\b\u0010?\u001a\u0004\u0018\u00010\"2\u0014\u0010^\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u001f0_2\b\u0010`\u001a\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\ba\u0010bJ\u0012\u0010c\u001a\u0004\u0018\u00010\n2\u0006\u0010@\u001a\u00020AH\u0002J\u0012\u0010d\u001a\u0004\u0018\u00010\u001f2\u0006\u0010@\u001a\u00020AH\u0002J\u0015\u0010e\u001a\u00020\u001f2\u0006\u0010L\u001a\u00020\u001fH\u0000¢\u0006\u0002\bfR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010 \u001a\"\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u001f0!j\u0010\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u001f`#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\"X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\"X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\"X\u0082T¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayMediaKeys;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mainHandler", "Landroid/os/Handler;", "artworkQueue", "Lcom/shilapi/xcertplay/NowPlayingArtworkQueue;", "Lcom/shilapi/xcertplay/CarPlayMediaKeys$DecodedArtwork;", "artworkOwner", "initialAlbumRecovery", "Lcom/shilapi/xcertplay/InitialAlbumRecovery;", "initialAlbumRetry", "Ljava/lang/Runnable;", "controller", "Lcom/shilapi/xcertplay/orchestration/CarPlayController;", "value", "Lcom/shilapi/xcertplay/CarPlayMediaBridge;", "bridge", "getBridge$common", "()Lcom/shilapi/xcertplay/CarPlayMediaBridge;", "appContext", "Landroid/content/Context;", "nowPlaying", "Lcom/shilapi/xcertplay/media/CarPlayNowPlaying;", "elapsedUpdatedAt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "lastElapsedCount", "artwork", "Landroid/graphics/Bitmap;", "artworkCache", "Ljava/util/LinkedHashMap;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/collections/LinkedHashMap;", "placeholder", "attach", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "next", "detach", "expected", "navigationFocusOwner", "Lcom/shilapi/xcertplay/media/NavigationFocusOwner;", "onMediaPcmStarted", "onMediaAudioChanged", "active", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onBufferedMediaRate", "rate", "onBufferedMediaPlayback", "playing", "onBufferedMediaTransition", "reason", "onAudioTrackReleasing", "onIphonePlaying", "handleMediaButton", "intent", "Landroid/content/Intent;", "refresh", "onNowPlayingChanged", "onArtworkChanged", "id", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onArtworkDecoded", "result", "hasCurrentAlbumColor", "albumRecoveryEnabled", "logAlbumRecoveryEvents", "recovery", "updateInitialAlbumRecovery", "releaseLocked", "sendMediaButton", "index", "source", "sendMediaButton$common", "send", "onExternalMediaKey", "onExternalMediaKey$common", "onExternalSiriKey", "onExternalSiriKey$common", "metadataChanged", "previous", "metadataChanged$common", "androidMetadata", "Landroid/media/MediaMetadata;", "info", "androidMetadata$common", "shownArtworkLocked", "placeholderArt", "placeholderArt$common", "nextArtwork", "cache", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "current", "nextArtwork$common", "(Ljava/lang/Integer;Ljava/util/Map;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "decodeDecodedArtwork", "decodeArtwork", "squareArtwork", "squareArtwork$common", "MAX_ARTWORK_DIMENSION", "MAX_ARTWORK_SOURCE_DIMENSION", "MAX_CACHED_ARTWORK", "DecodedArtwork", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayMediaKeys {
    public static final com.shilapi.xcertplay.CarPlayMediaKeys INSTANCE;
    private static final int MAX_ARTWORK_DIMENSION = 384;
    private static final int MAX_ARTWORK_SOURCE_DIMENSION = 8192;
    private static final int MAX_CACHED_ARTWORK = 4;
    private static final java.lang.String TAG = "DiPlay-MediaKeys";
    private static android.content.Context appContext;
    private static android.graphics.Bitmap artwork;
    private static final java.util.LinkedHashMap<java.lang.Integer, android.graphics.Bitmap> artworkCache;
    private static java.lang.Object artworkOwner;
    private static final com.shilapi.xcertplay.NowPlayingArtworkQueue<com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork> artworkQueue;
    private static com.shilapi.xcertplay.CarPlayMediaBridge bridge;
    private static com.shilapi.xcertplay.orchestration.CarPlayController controller;
    private static long elapsedUpdatedAt;
    private static com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery;
    private static java.lang.Runnable initialAlbumRetry;
    private static long lastElapsedCount;
    private static final android.os.Handler mainHandler;
    private static com.shilapi.xcertplay.media.CarPlayNowPlaying nowPlaying;
    private static android.graphics.Bitmap placeholder;

    /* JADX INFO: compiled from: CarPlayMediaKeys.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.values().length];
            try {
                iArr[com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.SENT.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult.FAILED.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CarPlayMediaKeys() {
    }

    static {
        com.shilapi.xcertplay.CarPlayMediaKeys carPlayMediaKeys = new com.shilapi.xcertplay.CarPlayMediaKeys();
        INSTANCE = carPlayMediaKeys;
        mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        java.util.concurrent.ExecutorService executorServiceNewSingleThreadExecutor = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda12
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.CarPlayMediaKeys.artworkQueue$lambda$1(runnable);
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        artworkQueue = new com.shilapi.xcertplay.NowPlayingArtworkQueue<>(executorServiceNewSingleThreadExecutor, new java.util.concurrent.Executor() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda13
            @Override // java.util.concurrent.Executor
            public final void execute(java.lang.Runnable runnable) {
                com.shilapi.xcertplay.CarPlayMediaKeys.artworkQueue$lambda$2(runnable);
            }
        }, new com.shilapi.xcertplay.CarPlayMediaKeys$artworkQueue$3(carPlayMediaKeys), new com.shilapi.xcertplay.CarPlayMediaKeys$artworkQueue$4(carPlayMediaKeys), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda14
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayMediaKeys.artworkQueue$lambda$3((com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork) obj);
            }
        });
        initialAlbumRecovery = new com.shilapi.xcertplay.InitialAlbumRecovery();
        nowPlaying = new com.shilapi.xcertplay.media.CarPlayNowPlaying(null, null, null, null, null, null, null, false, null, 511, null);
        artworkCache = new java.util.LinkedHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread artworkQueue$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "diplay-now-playing-artwork");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void artworkQueue$lambda$2(java.lang.Runnable runnable) {
        mainHandler.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit artworkQueue$lambda$3(com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork decodedArtwork) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(decodedArtwork, com.shilapi.xcertplay.AppLocale.ITALIAN);
        decodedArtwork.getBitmap().recycle();
        return kotlin.Unit.INSTANCE;
    }

    public final com.shilapi.xcertplay.CarPlayMediaBridge getBridge$common() {
        return bridge;
    }

    public final synchronized void attach(android.content.Context context, final com.shilapi.xcertplay.orchestration.CarPlayController next) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(next, "next");
        com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = controller;
        if (carPlayController != next) {
            if (carPlayController != null) {
                carPlayController.fpAssignMediaCtrlRouter(null);
            }
            fpDropLocked();
            artworkOwner = artworkQueue.fpNewSess();
        }
        appContext = context.getApplicationContext();
        controller = next;
        if (bridge == null) {
            bridge = new com.shilapi.xcertplay.CarPlayMediaBridge(context, new com.shilapi.xcertplay.CarPlayMediaKeys.AnonymousClass1(next), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda2
                public final java.lang.Object invoke() {
                    return java.lang.Long.valueOf(com.shilapi.xcertplay.CarPlayMediaKeys.attach$lambda$4(next));
                }
            }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda3
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.CarPlayMediaKeys.attach$lambda$5(next, ((java.lang.Integer) obj).intValue());
                }
            });
        }
        final com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = bridge;
        if (carPlayMediaBridge == null) {
            throw new java.lang.IllegalStateException("Required value was null.".toString());
        }
        next.fpAssignMediaCtrlRouter(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayMediaKeys.attach$lambda$6(carPlayMediaBridge, ((java.lang.Integer) obj).intValue()));
            }
        });
        com.shilapi.xcertplay.GeelyWheelKeys.INSTANCE.start(context);
        next.fpAssignPlaybackSink(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda5
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayMediaKeys.attach$lambda$7(next, ((java.lang.Boolean) obj).booleanValue());
            }
        });
        next.fpAssignNowPlayingSink(new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda6
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayMediaKeys.attach$lambda$8(next, (com.shilapi.xcertplay.media.CarPlayNowPlaying) obj);
            }
        });
        next.fpAssignArtworkSink(new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda7
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.CarPlayMediaKeys.attach$lambda$9(next, ((java.lang.Integer) obj).intValue(), (byte[]) obj2);
            }
        });
        com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlayingFpOpNowPlayingSnapshot = next.fpOpNowPlayingSnapshot();
        fpOpOnNowPlayingChanged(next);
        com.shilapi.xcertplay.transport.Iap2ArtworkTransfer iap2ArtworkTransferFpOpMatchingArtworkSnapshot = next.fpOpMatchingArtworkSnapshot(carPlayNowPlayingFpOpNowPlayingSnapshot.fpFetchArtworkTransferUid());
        if (iap2ArtworkTransferFpOpMatchingArtworkSnapshot != null) {
            INSTANCE.fpOpOnArtworkChanged(next, iap2ArtworkTransferFpOpMatchingArtworkSnapshot.getId(), iap2ArtworkTransferFpOpMatchingArtworkSnapshot.getBytes());
        }
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.CarPlayMediaKeys$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: CarPlayMediaKeys.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Integer, java.lang.Boolean> {
        AnonymousClass1(java.lang.Object obj) {
            super(1, obj, com.shilapi.xcertplay.orchestration.CarPlayController.class, "sendMediaButtonToPhone", "sendMediaButtonToPhone(I)Z", 0);
        }

        public final java.lang.Boolean invoke(int i) {
            return java.lang.Boolean.valueOf(((com.shilapi.xcertplay.orchestration.CarPlayController) this.receiver).sendMediaButtonToPhone(i));
        }

        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
            return invoke(((java.lang.Number) obj).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long attach$lambda$4(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot snapshot = com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE.snapshot();
        if ((snapshot != null ? snapshot.getController() : null) == carPlayController) {
            return snapshot.getSink().fpMediaOutLatencyMs();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit attach$lambda$5(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i) {
        com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot snapshot = com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE.snapshot();
        if ((snapshot != null ? snapshot.getController() : null) == carPlayController) {
            snapshot.getSink().fpOnMediaSoundSelChanged(i);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attach$lambda$6(com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge, int i) {
        return carPlayMediaBridge.send(i, "app");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit attach$lambda$7(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, boolean z) {
        INSTANCE.fpOnHandsetPlaying(carPlayController, z);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit attach$lambda$8(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayNowPlaying, "<unused var>");
        INSTANCE.fpOpOnNowPlayingChanged(carPlayController);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit attach$lambda$9(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        INSTANCE.fpOpOnArtworkChanged(carPlayController, i, bArr);
        return kotlin.Unit.INSTANCE;
    }

    public final synchronized void detach(com.shilapi.xcertplay.orchestration.CarPlayController expected) {
        if (expected != null) {
            if (controller == expected) {
                expected.fpAssignMediaCtrlRouter(null);
                expected.fpAssignPlaybackSink(null);
                expected.fpAssignNowPlayingSink(null);
                expected.fpAssignArtworkSink(null);
                controller = null;
                com.shilapi.xcertplay.GeelyWheelKeys.INSTANCE.stop();
                fpDropLocked();
            }
        }
    }

    public final synchronized com.shilapi.xcertplay.media.NavigationFocusOwner fpNavSelOwner() {
        com.shilapi.xcertplay.StandardMediaSessionAdapter standardMediaSessionAdapter;
        com.shilapi.xcertplay.StandardMediaSessionAdapter standard;
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = bridge;
        standardMediaSessionAdapter = null;
        if (carPlayMediaBridge != null && (standard = carPlayMediaBridge.getStandard()) != null && standard.getFocusEnabled()) {
            standardMediaSessionAdapter = standard;
        }
        return standardMediaSessionAdapter;
    }

    public final void onMediaPcmStarted() {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        synchronized (this) {
            carPlayMediaBridge = bridge;
        }
        if (carPlayMediaBridge != null) {
            carPlayMediaBridge.onMediaPcmStarted();
        }
    }

    public final void onMediaAudioChanged(boolean active) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        synchronized (this) {
            carPlayMediaBridge = bridge;
        }
        if (carPlayMediaBridge != null) {
            carPlayMediaBridge.onMediaAudioChanged(active);
        }
    }

    public final void onBufferedMediaRate(int rate) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        synchronized (this) {
            carPlayMediaBridge = bridge;
        }
        if (carPlayMediaBridge != null) {
            carPlayMediaBridge.onBufferedMediaRate(rate);
        }
    }

    public final void onBufferedMediaPlayback(boolean playing) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        synchronized (this) {
            carPlayMediaBridge = bridge;
        }
        if (carPlayMediaBridge != null) {
            carPlayMediaBridge.onBufferedMediaPlayback(playing);
        }
    }

    public final void onBufferedMediaTransition(java.lang.String reason) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (this) {
            carPlayMediaBridge = bridge;
        }
        if (carPlayMediaBridge != null) {
            carPlayMediaBridge.onBufferedMediaTransition(reason);
        }
    }

    public final void onAudioTrackReleasing(java.lang.String reason) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (this) {
            carPlayMediaBridge = bridge;
        }
        if (carPlayMediaBridge != null) {
            carPlayMediaBridge.onAudioTrackReleasing(reason);
        }
    }

    private final void fpOnHandsetPlaying(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final boolean z) {
        mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayMediaKeys.onIphonePlaying$lambda$20(z, carPlayController);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onIphonePlaying$lambda$20(boolean z, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        synchronized (INSTANCE) {
            carPlayMediaBridge = bridge;
            if (controller != carPlayController) {
                carPlayMediaBridge = null;
            }
        }
        if (carPlayMediaBridge != null) {
            carPlayMediaBridge.onIphonePlaying(z);
        }
    }

    public final void fpProcessMediaCtrl(android.content.Intent intent) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        synchronized (this) {
            carPlayMediaBridge = bridge;
        }
        com.shilapi.xcertplay.StandardMediaSessionAdapter standard = carPlayMediaBridge != null ? carPlayMediaBridge.getStandard() : null;
        if (standard == null) {
            com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "no active CarPlay session", null, 4, null);
        } else {
            standard.fpProcessMediaCtrl(intent);
        }
    }

    public final synchronized void refresh(com.shilapi.xcertplay.orchestration.CarPlayController expected) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(expected, "expected");
        if (controller == expected && (carPlayMediaBridge = bridge) != null) {
            carPlayMediaBridge.refresh();
        }
    }

    private final void fpOpOnNowPlayingChanged(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        mainHandler.post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayMediaKeys.onNowPlayingChanged$lambda$23(carPlayController);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onNowPlayingChanged$lambda$23(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        com.shilapi.xcertplay.CarPlayMediaKeys carPlayMediaKeys = INSTANCE;
        synchronized (carPlayMediaKeys) {
            if (controller == carPlayController) {
                com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlayingFpOpNowPlayingSnapshot = carPlayController.fpOpNowPlayingSnapshot();
                boolean zFpVerifyNowPlayingStaleElapsed = carPlayController.fpVerifyNowPlayingStaleElapsed();
                boolean z = !zFpVerifyNowPlayingStaleElapsed;
                android.graphics.Bitmap bitmap = artwork;
                if (com.shilapi.xcertplay.AlbumTrackIdentityKt.fpOpAlbumTrackChanged(nowPlaying, carPlayNowPlayingFpOpNowPlayingSnapshot)) {
                    java.lang.Integer numFpFetchArtworkTransferUid = nowPlaying.fpFetchArtworkTransferUid();
                    if (numFpFetchArtworkTransferUid != null && !kotlin.jvm.internal.Intrinsics.areEqual(numFpFetchArtworkTransferUid, carPlayNowPlayingFpOpNowPlayingSnapshot.fpFetchArtworkTransferUid())) {
                        artworkCache.remove(numFpFetchArtworkTransferUid);
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(numFpFetchArtworkTransferUid, carPlayNowPlayingFpOpNowPlayingSnapshot.fpFetchArtworkTransferUid())) {
                        initialAlbumRecovery = new com.shilapi.xcertplay.InitialAlbumRecovery();
                    }
                    artwork = carPlayMediaKeys.nextArtwork$common(carPlayNowPlayingFpOpNowPlayingSnapshot.fpFetchArtworkTransferUid(), artworkCache, artwork);
                }
                long jFpNowPlayingElapsedTally = carPlayController.fpNowPlayingElapsedTally();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(nowPlaying.getElapsedMillis(), carPlayNowPlayingFpOpNowPlayingSnapshot.getElapsedMillis()) || jFpNowPlayingElapsedTally != lastElapsedCount || (elapsedUpdatedAt == 0 && carPlayNowPlayingFpOpNowPlayingSnapshot.getElapsedMillis() != null && !zFpVerifyNowPlayingStaleElapsed)) {
                    elapsedUpdatedAt = android.os.SystemClock.elapsedRealtime();
                    lastElapsedCount = jFpNowPlayingElapsedTally;
                }
                boolean z2 = carPlayMediaKeys.metadataChanged$common(nowPlaying, carPlayNowPlayingFpOpNowPlayingSnapshot) || artwork != bitmap;
                if (nowPlaying.getPlaying() != carPlayNowPlayingFpOpNowPlayingSnapshot.getPlaying() && (carPlayMediaBridge = bridge) != null) {
                    carPlayMediaBridge.onIphonePlaying(carPlayNowPlayingFpOpNowPlayingSnapshot.getPlaying());
                }
                nowPlaying = carPlayNowPlayingFpOpNowPlayingSnapshot;
                if (z2) {
                    com.shilapi.xcertplay.ClusterMusicState.INSTANCE.publish(carPlayNowPlayingFpOpNowPlayingSnapshot, artwork);
                }
                carPlayMediaKeys.fpPatchInitialAlbumRescue(carPlayController);
                com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge2 = bridge;
                if (carPlayMediaBridge2 != null) {
                    carPlayMediaBridge2.update(carPlayNowPlayingFpOpNowPlayingSnapshot, carPlayMediaKeys.fpOpShownArtworkLocked(), elapsedUpdatedAt, z2, z);
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    private final synchronized void fpOpOnArtworkChanged(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i, byte[] bArr) {
        if (controller != carPlayController) {
            return;
        }
        java.lang.Object obj = artworkOwner;
        if (obj != null) {
            artworkQueue.submit(obj, i, bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void onArtworkDecoded(java.lang.Object expected, int id, com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork result) {
        android.graphics.Bitmap bitmap;
        if (result != null) {
            try {
                bitmap = result.getBitmap();
            } catch (java.lang.Throwable th) {
                throw th;
            }
        } else {
            bitmap = null;
        }
        if (artworkOwner != expected) {
            if (bitmap != null) {
                bitmap.recycle();
            }
            return;
        }
        if (bitmap == null) {
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "artwork decode failed reference=" + id + "; retaining cover");
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = controller;
            if (carPlayController != null) {
                fpPatchInitialAlbumRescue(carPlayController);
            }
            return;
        }
        java.util.LinkedHashMap<java.lang.Integer, android.graphics.Bitmap> linkedHashMap = artworkCache;
        linkedHashMap.remove(java.lang.Integer.valueOf(id));
        linkedHashMap.put(java.lang.Integer.valueOf(id), bitmap);
        while (true) {
            java.util.LinkedHashMap<java.lang.Integer, android.graphics.Bitmap> linkedHashMap2 = artworkCache;
            if (linkedHashMap2.size() <= 4) {
                break;
            }
            java.util.Set<java.lang.Integer> setKeySet = linkedHashMap2.keySet();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            linkedHashMap2.remove(kotlin.collections.CollectionsKt.first(setKeySet));
        }
        java.lang.Integer numFpFetchArtworkTransferUid = nowPlaying.fpFetchArtworkTransferUid();
        if (numFpFetchArtworkTransferUid != null && numFpFetchArtworkTransferUid.intValue() == id) {
            artwork = bitmap;
            com.shilapi.xcertplay.ClusterMusicState.INSTANCE.publish(nowPlaying, artwork);
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController2 = controller;
            if (carPlayController2 != null) {
                fpPatchInitialAlbumRescue(carPlayController2);
            }
            com.shilapi.xcertplay.orchestration.CarPlayController carPlayController3 = controller;
            boolean z = true;
            if (carPlayController3 != null && carPlayController3.fpVerifyNowPlayingStaleElapsed()) {
                z = false;
            }
            boolean z2 = z;
            com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = bridge;
            if (carPlayMediaBridge != null) {
                carPlayMediaBridge.update(nowPlaying, fpOpShownArtworkLocked(), elapsedUpdatedAt, true, z2);
            }
        }
    }

    private final boolean fpHoldsActiveAlbumTint() {
        java.lang.Integer numFpFetchArtworkTransferUid = nowPlaying.fpFetchArtworkTransferUid();
        return numFpFetchArtworkTransferUid != null && artworkCache.containsKey(numFpFetchArtworkTransferUid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean albumRecoveryEnabled() {
        android.content.Context context = appContext;
        return context != null && com.shilapi.xcertplay.ClusterMusicSettings.INSTANCE.enabled(context);
    }

    private final void fpTraceAlbumRescueEvents(com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery2) {
        java.util.Iterator<T> it = initialAlbumRecovery2.fpOpTakeEvents().iterator();
        while (it.hasNext()) {
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "album recovery=" + ((java.lang.String) it.next()));
        }
        if (initialAlbumRecovery2.getScheduled()) {
            return;
        }
        java.lang.Runnable runnable = initialAlbumRetry;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        initialAlbumRetry = null;
    }

    private final void fpPatchInitialAlbumRescue(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController) {
        final com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery2 = initialAlbumRecovery;
        boolean zObserve = initialAlbumRecovery2.observe(nowPlaying, fpHoldsActiveAlbumTint(), new com.shilapi.xcertplay.CarPlayMediaKeys$updateInitialAlbumRecovery$schedule$1(this));
        fpTraceAlbumRescueEvents(initialAlbumRecovery2);
        if (zObserve) {
            java.lang.Runnable runnable = initialAlbumRetry;
            if (runnable != null) {
                mainHandler.removeCallbacks(runnable);
            }
            initialAlbumRetry = null;
            final long generation = initialAlbumRecovery2.getGeneration();
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "album recovery=scheduled reference=" + nowPlaying.fpFetchArtworkTransferUid());
            java.lang.Runnable runnable2 = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.CarPlayMediaKeys.updateInitialAlbumRecovery$lambda$39(carPlayController, initialAlbumRecovery2, generation);
                }
            };
            initialAlbumRetry = runnable2;
            mainHandler.postDelayed(runnable2, 2000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateInitialAlbumRecovery$lambda$39(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery2, final long j) {
        com.shilapi.xcertplay.CarPlayMediaKeys carPlayMediaKeys = INSTANCE;
        synchronized (carPlayMediaKeys) {
            if (controller == carPlayController && initialAlbumRecovery == initialAlbumRecovery2) {
                boolean zFpBeginReq = initialAlbumRecovery2.fpBeginReq(j, nowPlaying, carPlayMediaKeys.fpHoldsActiveAlbumTint(), new com.shilapi.xcertplay.CarPlayMediaKeys$updateInitialAlbumRecovery$retry$1$1$begin$1(carPlayMediaKeys));
                carPlayMediaKeys.fpTraceAlbumRescueEvents(initialAlbumRecovery2);
                if (zFpBeginReq) {
                    artworkQueue.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda15
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.shilapi.xcertplay.CarPlayMediaKeys.updateInitialAlbumRecovery$lambda$39$lambda$38$lambda$37(carPlayController, initialAlbumRecovery2, j);
                        }
                    });
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateInitialAlbumRecovery$lambda$39$lambda$38$lambda$37(final com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, final com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery2, final long j) {
        carPlayController.fpSyncInitialNowPlaying(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda9
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayMediaKeys.updateInitialAlbumRecovery$lambda$39$lambda$38$lambda$37$lambda$32(carPlayController, initialAlbumRecovery2, j));
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda10
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayMediaKeys.updateInitialAlbumRecovery$lambda$39$lambda$38$lambda$37$lambda$34(carPlayController, initialAlbumRecovery2, j));
            }
        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaKeys$$ExternalSyntheticLambda11
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayMediaKeys.updateInitialAlbumRecovery$lambda$39$lambda$38$lambda$37$lambda$36(carPlayController, initialAlbumRecovery2, j, (com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0029 A[Catch: all -> 0x002e, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000b, B:13:0x0025, B:15:0x0029), top: B:22:0x0003 }] */
    public static final boolean updateInitialAlbumRecovery$lambda$39$lambda$38$lambda$37$lambda$32(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery2, long j) {
        com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery3;
        boolean z;
        com.shilapi.xcertplay.CarPlayMediaKeys carPlayMediaKeys = INSTANCE;
        synchronized (carPlayMediaKeys) {
            if (controller == carPlayController && initialAlbumRecovery == initialAlbumRecovery2) {
                initialAlbumRecovery3 = initialAlbumRecovery2;
                z = initialAlbumRecovery3.stillNeeded(j, nowPlaying, carPlayMediaKeys.fpHoldsActiveAlbumTint(), new com.shilapi.xcertplay.CarPlayMediaKeys$updateInitialAlbumRecovery$retry$1$1$1$1$1$needed$1(carPlayMediaKeys));
                if (initialAlbumRecovery == initialAlbumRecovery3) {
                    carPlayMediaKeys.fpTraceAlbumRescueEvents(initialAlbumRecovery3);
                }
            } else {
                initialAlbumRecovery3 = initialAlbumRecovery2;
            }
            if (initialAlbumRecovery == initialAlbumRecovery3) {
                carPlayMediaKeys.fpTraceAlbumRescueEvents(initialAlbumRecovery3);
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x002b A[Catch: all -> 0x0049, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x000d, B:13:0x0027, B:15:0x002b, B:17:0x0030), top: B:24:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0030 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x000d, B:13:0x0027, B:15:0x002b, B:17:0x0030), top: B:24:0x0005 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0030, please report this as an issue */
    public static final boolean updateInitialAlbumRecovery$lambda$39$lambda$38$lambda$37$lambda$34(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery2, long j) {
        com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery3;
        boolean z;
        com.shilapi.xcertplay.CarPlayMediaKeys carPlayMediaKeys = INSTANCE;
        synchronized (carPlayMediaKeys) {
            if (controller == carPlayController && initialAlbumRecovery == initialAlbumRecovery2) {
                initialAlbumRecovery3 = initialAlbumRecovery2;
                z = initialAlbumRecovery3.fpClaimTransmit(j, nowPlaying, carPlayMediaKeys.fpHoldsActiveAlbumTint(), new com.shilapi.xcertplay.CarPlayMediaKeys$updateInitialAlbumRecovery$retry$1$1$1$2$1$claimed$1(carPlayMediaKeys));
                if (initialAlbumRecovery == initialAlbumRecovery3) {
                    carPlayMediaKeys.fpTraceAlbumRescueEvents(initialAlbumRecovery3);
                }
                if (z) {
                    com.shilapi.xcertplay.DiagnosticLog.i(TAG, "album recovery=requested reference=" + nowPlaying.fpFetchArtworkTransferUid());
                }
            } else {
                initialAlbumRecovery3 = initialAlbumRecovery2;
            }
            if (initialAlbumRecovery == initialAlbumRecovery3) {
                carPlayMediaKeys.fpTraceAlbumRescueEvents(initialAlbumRecovery3);
            }
            if (z) {
                com.shilapi.xcertplay.DiagnosticLog.i(TAG, "album recovery=requested reference=" + nowPlaying.fpFetchArtworkTransferUid());
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit updateInitialAlbumRecovery$lambda$39$lambda$38$lambda$37$lambda$36(com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, com.shilapi.xcertplay.InitialAlbumRecovery initialAlbumRecovery2, long j, com.shilapi.xcertplay.orchestration.CarPlayController.InitialAlbumRefreshResult initialAlbumRefreshResult) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(initialAlbumRefreshResult, "result");
        com.shilapi.xcertplay.CarPlayMediaKeys carPlayMediaKeys = INSTANCE;
        synchronized (carPlayMediaKeys) {
            if (controller == carPlayController && initialAlbumRecovery == initialAlbumRecovery2) {
                initialAlbumRecovery2.finished(j);
                int i = com.shilapi.xcertplay.CarPlayMediaKeys.WhenMappings.$EnumSwitchMapping$0[initialAlbumRefreshResult.ordinal()];
                if (i == 1) {
                    str = "sent";
                } else if (i == 2) {
                    str = "failed";
                } else {
                    java.lang.String lowerCase = initialAlbumRefreshResult.name().toLowerCase(java.util.Locale.ROOT);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    str = "skipped reason=" + lowerCase;
                }
                com.shilapi.xcertplay.DiagnosticLog.i(TAG, "album recovery=" + str);
                carPlayMediaKeys.fpTraceAlbumRescueEvents(initialAlbumRecovery2);
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void fpDropLocked() {
        artworkOwner = null;
        java.lang.Runnable runnable = initialAlbumRetry;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        initialAlbumRetry = null;
        initialAlbumRecovery = new com.shilapi.xcertplay.InitialAlbumRecovery();
        artworkQueue.clear();
        com.shilapi.xcertplay.orchestration.CarPlayController carPlayController = controller;
        if (carPlayController != null) {
            carPlayController.fpAssignMediaCtrlRouter(null);
        }
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge = bridge;
        if (carPlayMediaBridge != null) {
            carPlayMediaBridge.close();
        }
        bridge = null;
        nowPlaying = new com.shilapi.xcertplay.media.CarPlayNowPlaying(null, null, null, null, null, null, null, false, null, 511, null);
        elapsedUpdatedAt = 0L;
        lastElapsedCount = 0L;
        artwork = null;
        artworkCache.clear();
        com.shilapi.xcertplay.ClusterMusicState.INSTANCE.publish(new com.shilapi.xcertplay.media.CarPlayNowPlaying(null, null, null, null, null, null, null, false, null, 511, null), null);
    }

    public final boolean sendMediaButton$common(int index, java.lang.String source) {
        com.shilapi.xcertplay.CarPlayMediaBridge carPlayMediaBridge;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        synchronized (this) {
            carPlayMediaBridge = bridge;
        }
        if (carPlayMediaBridge != null) {
            return carPlayMediaBridge.send(index, source);
        }
        com.shilapi.xcertplay.WheelKeyLog.note$default(com.shilapi.xcertplay.WheelKeyLog.INSTANCE, "media key " + source + " -> CarPlay " + index + " sent=false", 0L, 2, (java.lang.Object) null);
        return false;
    }

    private final void send(int index, java.lang.String source) {
        sendMediaButton$common(index, source);
    }

    public final void onExternalMediaKey$common(int index) {
        send(index, "geely-wheel");
    }

    public final boolean onExternalSiriKey$common() {
        com.shilapi.xcertplay.orchestration.CarPlayController carPlayController;
        java.lang.Object obj;
        synchronized (this) {
            carPlayController = controller;
        }
        if (carPlayController == null) {
            return false;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.CarPlayMediaKeys carPlayMediaKeys = this;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(carPlayController.requestSiri()));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    public final boolean metadataChanged$common(com.shilapi.xcertplay.media.CarPlayNowPlaying previous, com.shilapi.xcertplay.media.CarPlayNowPlaying next) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(previous, "previous");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(next, "next");
        return !kotlin.jvm.internal.Intrinsics.areEqual(com.shilapi.xcertplay.media.CarPlayNowPlaying.copy$default(previous, null, null, null, null, null, null, null, false, null, 319, null), com.shilapi.xcertplay.media.CarPlayNowPlaying.copy$default(next, null, null, null, null, null, null, null, false, null, 319, null));
    }

    public static /* synthetic */ android.media.MediaMetadata androidMetadata$common$default(com.shilapi.xcertplay.CarPlayMediaKeys carPlayMediaKeys, com.shilapi.xcertplay.media.CarPlayNowPlaying carPlayNowPlaying, android.graphics.Bitmap bitmap, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            bitmap = null;
        }
        return carPlayMediaKeys.androidMetadata$common(carPlayNowPlaying, bitmap);
    }

    public final android.media.MediaMetadata androidMetadata$common(com.shilapi.xcertplay.media.CarPlayNowPlaying info, android.graphics.Bitmap artwork2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(info, "info");
        android.media.MediaMetadata.Builder builder = new android.media.MediaMetadata.Builder();
        java.lang.String title = info.getTitle();
        if (title != null) {
            builder.putString("android.media.metadata.TITLE", title);
            builder.putString("android.media.metadata.DISPLAY_TITLE", title);
        }
        java.lang.String artist = info.getArtist();
        if (artist != null) {
            builder.putString("android.media.metadata.ARTIST", artist);
            builder.putString("android.media.metadata.DISPLAY_SUBTITLE", artist);
        }
        java.lang.String album = info.getAlbum();
        if (album != null) {
            builder.putString("android.media.metadata.ALBUM", album);
        }
        java.lang.Long durationMillis = info.getDurationMillis();
        if (durationMillis != null) {
            builder.putLong("android.media.metadata.DURATION", durationMillis.longValue());
        }
        java.lang.String strFpFetchOriginClient = info.fpFetchOriginClient();
        if (strFpFetchOriginClient != null) {
            builder.putString("android.media.metadata.DISPLAY_DESCRIPTION", strFpFetchOriginClient);
        }
        if (artwork2 != null) {
            builder.putBitmap("android.media.metadata.ALBUM_ART", artwork2);
            builder.putBitmap("android.media.metadata.DISPLAY_ICON", artwork2);
        }
        android.media.MediaMetadata mediaMetadataBuild = builder.build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(mediaMetadataBuild, "build(...)");
        return mediaMetadataBuild;
    }

    private final android.graphics.Bitmap fpOpShownArtworkLocked() {
        android.graphics.Bitmap bitmapPlaceholderArt$common;
        android.graphics.Bitmap bitmap = artwork;
        if (bitmap != null) {
            return bitmap;
        }
        android.graphics.Bitmap bitmap2 = placeholder;
        if (bitmap2 != null) {
            return bitmap2;
        }
        android.content.Context context = appContext;
        if (context == null || (bitmapPlaceholderArt$common = placeholderArt$common(context)) == null) {
            return null;
        }
        placeholder = bitmapPlaceholderArt$common;
        return bitmapPlaceholderArt$common;
    }

    public final android.graphics.Bitmap placeholderArt$common(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.graphics.drawable.Drawable drawable = context.getDrawable(com.shilapi.xcertplay.host.R.drawable.art_now_playing_placeholder);
        if (drawable != null) {
            return androidx.core.graphics.drawable.DrawableKt.toBitmap$default(drawable, MAX_ARTWORK_DIMENSION, MAX_ARTWORK_DIMENSION, (android.graphics.Bitmap.Config) null, 4, (java.lang.Object) null);
        }
        return null;
    }

    public final android.graphics.Bitmap nextArtwork$common(java.lang.Integer id, java.util.Map<java.lang.Integer, android.graphics.Bitmap> cache, android.graphics.Bitmap current) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cache, "cache");
        if (id == null) {
            return null;
        }
        return cache.containsKey(id) ? cache.get(id) : current;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarPlayMediaKeys.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayMediaKeys$DecodedArtwork;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bitmap", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class DecodedArtwork {
        private final android.graphics.Bitmap bitmap;

        public static /* synthetic */ com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork copy$default(com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork decodedArtwork, android.graphics.Bitmap bitmap, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                bitmap = decodedArtwork.bitmap;
            }
            return decodedArtwork.copy(bitmap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final android.graphics.Bitmap getBitmap() {
            return this.bitmap;
        }

        public final com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork copy(android.graphics.Bitmap bitmap) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            return new com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork(bitmap);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork) && kotlin.jvm.internal.Intrinsics.areEqual(this.bitmap, ((com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork) other).bitmap);
        }

        public int hashCode() {
            return this.bitmap.hashCode();
        }

        public java.lang.String toString() {
            return "DecodedArtwork(bitmap=" + this.bitmap + ")";
        }

        public DecodedArtwork(android.graphics.Bitmap bitmap) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
        }

        public final android.graphics.Bitmap getBitmap() {
            return this.bitmap;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork decodeDecodedArtwork(byte[] bytes) {
        android.graphics.Bitmap bitmapFpUnpackArtwork = fpUnpackArtwork(bytes);
        if (bitmapFpUnpackArtwork != null) {
            return new com.shilapi.xcertplay.CarPlayMediaKeys.DecodedArtwork(bitmapFpUnpackArtwork);
        }
        return null;
    }

    private final android.graphics.Bitmap fpUnpackArtwork(byte[] bArr) {
        int i;
        if (bArr.length == 0) {
            return null;
        }
        android.graphics.BitmapFactory.Options options = new android.graphics.BitmapFactory.Options();
        int i2 = 1;
        options.inJustDecodeBounds = true;
        android.graphics.BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int i3 = options.outWidth;
        if (1 > i3 || i3 >= 8193 || 1 > (i = options.outHeight) || i >= 8193) {
            return null;
        }
        while (java.lang.Math.max(options.outWidth, options.outHeight) / i2 > 768) {
            i2 *= 2;
        }
        int length = bArr.length;
        android.graphics.BitmapFactory.Options options2 = new android.graphics.BitmapFactory.Options();
        options2.inSampleSize = i2;
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        android.graphics.Bitmap bitmapDecodeByteArray = android.graphics.BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        android.graphics.Bitmap bitmapSquareArtwork$common = squareArtwork$common(bitmapDecodeByteArray);
        if (bitmapSquareArtwork$common != bitmapDecodeByteArray) {
            bitmapDecodeByteArray.recycle();
        }
        return bitmapSquareArtwork$common;
    }

    public final android.graphics.Bitmap squareArtwork$common(android.graphics.Bitmap source) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
        int iMax = java.lang.Math.max(source.getWidth(), source.getHeight());
        if (source.getWidth() == source.getHeight() && iMax <= MAX_ARTWORK_DIMENSION) {
            return source;
        }
        int iMin = java.lang.Math.min(iMax, MAX_ARTWORK_DIMENSION);
        float f = iMin / iMax;
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(kotlin.math.MathKt.roundToInt(source.getWidth() * f), 1);
        int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(kotlin.math.MathKt.roundToInt(source.getHeight() * f), 1);
        int i = (iMin - iCoerceAtLeast) / 2;
        int i2 = (iMin - iCoerceAtLeast2) / 2;
        android.graphics.Bitmap bitmapCreateBitmap = android.graphics.Bitmap.createBitmap(iMin, iMin, android.graphics.Bitmap.Config.ARGB_8888);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        new android.graphics.Canvas(bitmapCreateBitmap).drawBitmap(source, (android.graphics.Rect) null, new android.graphics.Rect(i, i2, iCoerceAtLeast + i, iCoerceAtLeast2 + i2), new android.graphics.Paint(2));
        return bitmapCreateBitmap;
    }
}
