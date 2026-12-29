package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: CarPlayMediaEngine.kt */
@kotlin.Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 a2\u00020\u0001:\u0007[\\]^_`aB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0017H\u0002J\u001e\u00105\u001a\u0002062\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u0005\u0018\u000103H\u0016J5\u00108\u001a\u0004\u0018\u0001092\u0006\u0010/\u001a\u00020\u00172\u0006\u0010:\u001a\u0002092\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&0<H\u0016¢\u0006\u0002\u0010>J>\u0010?\u001a\u0012\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010<2\u0006\u0010/\u001a\u00020\u00172\u0006\u0010:\u001a\u0002092\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&0<H\u0016J6\u0010@\u001a\u0012\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010<2\u0006\u0010/\u001a\u00020\u00172\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&0<H\u0016J>\u0010A\u001a\u0012\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010<2\u0006\u0010/\u001a\u00020\u00172\u0006\u0010B\u001a\u00020=2\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&0<H\u0016J6\u0010D\u001a\u0012\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010<2\u0006\u0010/\u001a\u00020\u00172\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&0<H\u0016J>\u0010E\u001a\u0012\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010<2\u0006\u0010/\u001a\u00020\u00172\u0006\u0010F\u001a\u00020=2\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&0<H\u0002J\u0010\u0010G\u001a\u0002062\u0006\u0010/\u001a\u00020\u0017H\u0016J \u0010H\u001a\u0012\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&\u0018\u00010<2\u0006\u0010/\u001a\u00020\u0017H\u0016J\u0018\u0010I\u001a\u0002062\u0006\u0010/\u001a\u00020\u00172\u0006\u0010:\u001a\u000209H\u0016J\u0018\u0010J\u001a\u0002062\u0006\u0010/\u001a\u00020\u00172\u0006\u0010K\u001a\u00020\u0005H\u0016J\u0010\u0010L\u001a\u0002062\u0006\u0010/\u001a\u00020\u0017H\u0016J\u0012\u0010M\u001a\u0004\u0018\u00010\u001c2\u0006\u0010/\u001a\u00020\u0017H\u0002J\u0010\u0010N\u001a\u0002062\u0006\u0010/\u001a\u00020\u0017H\u0002J\u0018\u0010O\u001a\u0002062\u0006\u0010/\u001a\u00020\u00172\u0006\u0010P\u001a\u00020\u0018H\u0002J\u0014\u0010Q\u001a\u0002062\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0017H\u0002J(\u0010R\u001a\u0004\u0018\u00010S2\u0006\u0010/\u001a\u00020\u00172\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&0<H\u0002J8\u0010T\u001a\u0004\u0018\u00010U2\u0006\u0010/\u001a\u00020\u00172\u0006\u0010:\u001a\u0002092\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&0<2\u0006\u0010V\u001a\u00020WH\u0002J0\u0010X\u001a\u0004\u0018\u00010S2\u0006\u0010/\u001a\u00020\u00172\u0014\u0010;\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u00010&0<2\u0006\u0010Y\u001a\u00020=H\u0002J\u0010\u0010Z\u001a\u00020\u00052\u0006\u0010:\u001a\u000209H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00150\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001a0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001c0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010*\u001a&\u0012\f\u0012\n ,*\u0004\u0018\u00010\u00170\u0017 ,*\u0012\u0012\f\u0012\n ,*\u0004\u0018\u00010\u00170\u0017\u0018\u00010-0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00102\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u0005\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine;", "Lcom/shilapi/xcertplay/airplay/AirPlayMediaHandler;", "sink", "Lcom/shilapi/xcertplay/airplay/MediaSink;", "microphoneEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "audioCaptureDirectory", "Ljava/io/File;", "<init>", "(Lcom/shilapi/xcertplay/airplay/MediaSink;ZLjava/io/File;)V", "mediaOutput", "Lcom/shilapi/xcertplay/airplay/BufferedMediaOutput;", "streams", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$StreamKey;", "Ljava/io/Closeable;", "audioMeta", "Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$AudioMeta;", "pendingMicrophone", "Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$PendingMicrophone;", "audioCaptures", "Lcom/shilapi/xcertplay/airplay/AudioPacketCapture;", "pendingIapTunnels", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$PendingIapTunnel;", "videoSettingsChannels", "Lcom/shilapi/xcertplay/airplay/VideoSettingsChannel;", "bufferedStreams", "Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$BufferedStream;", "microphoneScheduler", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "getMicrophoneScheduler", "()Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "microphoneScheduler$delegate", "Lkotlin/Lazy;", "duckingSession", "Ljava/util/concurrent/atomic/AtomicReference;", "bufferedOwnershipLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bufferedOwner", "bufferedTransition", "Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$BufferedTransition;", "retiredBufferedSessions", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "kotlin.jvm.PlatformType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mayInstallBufferedLocked", "session", "nextRemoteControlStreamId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "iapTunnelHandler", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", "setIapTunnelHandler", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "handler", "onScreen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "type", "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Lcom/shilapi/xcertplay/airplay/AirPlaySession;ILjava/util/Map;)Ljava/lang/Integer;", "onAudio", "onBufferedAudio", "onBufferedAudioControl", "method", "body", "onDataStream", "videoDataStream", "uuid", "onSetupResponseSent", "onFeedback", "onTeardown", "onAudioDuck", "ducked", "onSessionClosed", "detachBufferedLocked", "retireBuffered", "replacePendingIapTunnel", "next", "clearPendingIapTunnel", "outputKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "microphoneConfig", "Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "dataStreamKey", "label", "isScreenStreamType", "StreamKey", "AudioMeta", "PendingIapTunnel", "PendingMicrophone", "BufferedStream", "BufferedTransition", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayMediaEngine implements com.shilapi.xcertplay.airplay.AirPlayMediaHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.Companion INSTANCE = new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.Companion(null);
    private static final java.lang.String DATASTREAM_INPUT_KEY = "DataStream-Input-Encryption-Key";
    private static final java.lang.String DATASTREAM_OUTPUT_KEY = "DataStream-Output-Encryption-Key";
    private static final long FIRST_REMOTE_CONTROL_STREAM_ID = 3;
    private static final java.lang.String IAP_DATASTREAM_UUID = "E9459FD0-BCAD-4C45-820F-1E72447EF2F2";
    private static final long MICROPHONE_SCHEDULER_IDLE_SECONDS = 5;
    private static final long OPUS_24K = 536870912;
    private static final long OPUS_48K = 1073741824;
    private static final int STREAM_TYPE_ALT_SCREEN = 111;
    private static final int STREAM_TYPE_DATA = 130;
    private static final int STREAM_TYPE_MAIN_AUDIO = 100;
    private static final int STREAM_TYPE_MAIN_SCREEN = 110;
    private static final java.lang.String TAG = "xcertplay-usb";
    private static final long VIDEO_SETTINGS_STREAM_ID = 2;
    private final java.io.File audioCaptureDirectory;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey, com.shilapi.xcertplay.airplay.AudioPacketCapture> audioCaptures;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta> audioMeta;
    private com.shilapi.xcertplay.airplay.AirPlaySession bufferedOwner;
    private final java.lang.Object bufferedOwnershipLock;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AirPlaySession, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream> bufferedStreams;
    private com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedTransition bufferedTransition;
    private final java.util.concurrent.atomic.AtomicReference<com.shilapi.xcertplay.airplay.AirPlaySession> duckingSession;
    private volatile kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> iapTunnelHandler;
    private final com.shilapi.xcertplay.airplay.BufferedMediaOutput mediaOutput;
    private final boolean microphoneEnabled;

    /* JADX INFO: renamed from: microphoneScheduler$delegate, reason: from kotlin metadata */
    private final kotlin.Lazy microphoneScheduler;
    private volatile long nextRemoteControlStreamId;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AirPlaySession, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel> pendingIapTunnels;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone> pendingMicrophone;
    private final java.util.Set<com.shilapi.xcertplay.airplay.AirPlaySession> retiredBufferedSessions;
    private final com.shilapi.xcertplay.airplay.MediaSink sink;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey, java.io.Closeable> streams;
    private final java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.AirPlaySession, com.shilapi.xcertplay.airplay.VideoSettingsChannel> videoSettingsChannels;

    private final boolean fpVerifySurfaceStreamKind(int i) {
        return i == 110 || i == 111;
    }

    public CarPlayMediaEngine(com.shilapi.xcertplay.airplay.MediaSink mediaSink, boolean z, java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediaSink, "sink");
        this.microphoneEnabled = z;
        this.audioCaptureDirectory = file;
        com.shilapi.xcertplay.airplay.BufferedMediaOutput bufferedMediaOutput = new com.shilapi.xcertplay.airplay.BufferedMediaOutput(mediaSink);
        this.mediaOutput = bufferedMediaOutput;
        this.sink = bufferedMediaOutput;
        this.streams = new java.util.concurrent.ConcurrentHashMap<>();
        this.audioMeta = new java.util.concurrent.ConcurrentHashMap<>();
        this.pendingMicrophone = new java.util.concurrent.ConcurrentHashMap<>();
        this.audioCaptures = new java.util.concurrent.ConcurrentHashMap<>();
        this.pendingIapTunnels = new java.util.concurrent.ConcurrentHashMap<>();
        this.videoSettingsChannels = new java.util.concurrent.ConcurrentHashMap<>();
        this.bufferedStreams = new java.util.concurrent.ConcurrentHashMap<>();
        this.microphoneScheduler = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda9
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.microphoneScheduler_delegate$lambda$3();
            }
        });
        this.duckingSession = new java.util.concurrent.atomic.AtomicReference<>();
        this.bufferedOwnershipLock = new java.lang.Object();
        this.retiredBufferedSessions = java.util.Collections.newSetFromMap(new java.util.WeakHashMap());
        this.nextRemoteControlStreamId = FIRST_REMOTE_CONTROL_STREAM_ID;
    }

    public /* synthetic */ CarPlayMediaEngine(com.shilapi.xcertplay.airplay.MediaSink mediaSink, boolean z, java.io.File file, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaSink, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : file);
    }

    /* JADX INFO: compiled from: CarPlayMediaEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$StreamKey;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "type", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "audioType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlaySession;ILjava/lang/String;)V", "getSession", "()Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "getType", "()I", "getAudioType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class StreamKey {
        private final java.lang.String audioType;
        private final com.shilapi.xcertplay.airplay.AirPlaySession session;
        private final int type;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey copy$default(com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, java.lang.String str, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                airPlaySession = streamKey.session;
            }
            if ((i2 & 2) != 0) {
                i = streamKey.type;
            }
            if ((i2 & 4) != 0) {
                str = streamKey.audioType;
            }
            return streamKey.copy(airPlaySession, i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlaySession getSession() {
            return this.session;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getAudioType() {
            return this.audioType;
        }

        public final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey copy(com.shilapi.xcertplay.airplay.AirPlaySession session, int type, java.lang.String audioType) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioType, "audioType");
            return new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey(session, type, audioType);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey = (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.session, streamKey.session) && this.type == streamKey.type && kotlin.jvm.internal.Intrinsics.areEqual(this.audioType, streamKey.audioType);
        }

        public int hashCode() {
            return (((this.session.hashCode() * 31) + java.lang.Integer.hashCode(this.type)) * 31) + this.audioType.hashCode();
        }

        public java.lang.String toString() {
            return "StreamKey(session=" + this.session + ", type=" + this.type + ", audioType=" + this.audioType + ")";
        }

        public StreamKey(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "audioType");
            this.session = airPlaySession;
            this.type = i;
            this.audioType = str;
        }

        public final com.shilapi.xcertplay.airplay.AirPlaySession getSession() {
            return this.session;
        }

        public final int getType() {
            return this.type;
        }

        public /* synthetic */ StreamKey(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, java.lang.String str, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(airPlaySession, i, (i2 & 4) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str);
        }

        public final java.lang.String getAudioType() {
            return this.audioType;
        }
    }

    /* JADX INFO: compiled from: CarPlayMediaEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010$\u001a\u00020%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0'J\u0006\u0010(\u001a\u00020%J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJP\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u00020#2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\u0003HÖ\u0001J\t\u00104\u001a\u000205HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$AudioMeta;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "type", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "connectionId", "playoutLatencyMs", "firstSample", "originNs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILcom/shilapi/xcertplay/airplay/AudioFormat;Ljava/lang/Object;ILjava/lang/Integer;Ljava/lang/Long;)V", "getType", "()I", "getFormat", "()Lcom/shilapi/xcertplay/airplay/AudioFormat;", "getConnectionId", "()Ljava/lang/Object;", "getPlayoutLatencyMs", "getFirstSample", "()Ljava/lang/Integer;", "setFirstSample", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getOriginNs", "()Ljava/lang/Long;", "setOriginNs", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "position", "Lcom/shilapi/xcertplay/airplay/FeedbackPositionMonitor;", "getPosition", "()Lcom/shilapi/xcertplay/airplay/FeedbackPositionMonitor;", "retired", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deliverToSink", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deliver", "Lkotlin/Function0;", "retire", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILcom/shilapi/xcertplay/airplay/AudioFormat;Ljava/lang/Object;ILjava/lang/Integer;Ljava/lang/Long;)Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$AudioMeta;", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class AudioMeta {
        private final java.lang.Object connectionId;
        private volatile java.lang.Integer firstSample;
        private final com.shilapi.xcertplay.airplay.AudioFormat format;
        private volatile java.lang.Long originNs;
        private final int playoutLatencyMs;
        private final com.shilapi.xcertplay.airplay.FeedbackPositionMonitor position;
        private boolean retired;
        private final int type;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta copy$default(com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMeta, int i, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, java.lang.Object obj, int i2, java.lang.Integer num, java.lang.Long l, int i3, java.lang.Object obj2) {
            if ((i3 & 1) != 0) {
                i = audioMeta.type;
            }
            if ((i3 & 2) != 0) {
                audioFormat = audioMeta.format;
            }
            if ((i3 & 4) != 0) {
                obj = audioMeta.connectionId;
            }
            if ((i3 & 8) != 0) {
                i2 = audioMeta.playoutLatencyMs;
            }
            if ((i3 & 16) != 0) {
                num = audioMeta.firstSample;
            }
            if ((i3 & 32) != 0) {
                l = audioMeta.originNs;
            }
            java.lang.Integer num2 = num;
            java.lang.Long l2 = l;
            return audioMeta.copy(i, audioFormat, obj, i2, num2, l2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Object getConnectionId() {
            return this.connectionId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPlayoutLatencyMs() {
            return this.playoutLatencyMs;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.Integer getFirstSample() {
            return this.firstSample;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.Long getOriginNs() {
            return this.originNs;
        }

        public final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta copy(int type, com.shilapi.xcertplay.airplay.AudioFormat format, java.lang.Object connectionId, int playoutLatencyMs, java.lang.Integer firstSample, java.lang.Long originNs) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
            return new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta(type, format, connectionId, playoutLatencyMs, firstSample, originNs);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMeta = (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta) other;
            return this.type == audioMeta.type && kotlin.jvm.internal.Intrinsics.areEqual(this.format, audioMeta.format) && kotlin.jvm.internal.Intrinsics.areEqual(this.connectionId, audioMeta.connectionId) && this.playoutLatencyMs == audioMeta.playoutLatencyMs && kotlin.jvm.internal.Intrinsics.areEqual(this.firstSample, audioMeta.firstSample) && kotlin.jvm.internal.Intrinsics.areEqual(this.originNs, audioMeta.originNs);
        }

        public int hashCode() {
            int iHashCode = ((java.lang.Integer.hashCode(this.type) * 31) + this.format.hashCode()) * 31;
            java.lang.Object obj = this.connectionId;
            return ((((((iHashCode + (obj == null ? 0 : obj.hashCode())) * 31) + java.lang.Integer.hashCode(this.playoutLatencyMs)) * 31) + (this.firstSample == null ? 0 : this.firstSample.hashCode())) * 31) + (this.originNs != null ? this.originNs.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "AudioMeta(type=" + this.type + ", format=" + this.format + ", connectionId=" + this.connectionId + ", playoutLatencyMs=" + this.playoutLatencyMs + ", firstSample=" + this.firstSample + ", originNs=" + this.originNs + ")";
        }

        public AudioMeta(int i, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, java.lang.Object obj, int i2, java.lang.Integer num, java.lang.Long l) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioFormat, "format");
            this.type = i;
            this.format = audioFormat;
            this.connectionId = obj;
            this.playoutLatencyMs = i2;
            this.firstSample = num;
            this.originNs = l;
            this.position = new com.shilapi.xcertplay.airplay.FeedbackPositionMonitor(audioFormat.getRtpClockRate(), 0L, 2, null);
        }

        public /* synthetic */ AudioMeta(int i, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, java.lang.Object obj, int i2, java.lang.Integer num, java.lang.Long l, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(i, audioFormat, obj, i2, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? null : l);
        }

        public final int getType() {
            return this.type;
        }

        public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
            return this.format;
        }

        public final java.lang.Object fpFetchConnUid() {
            return this.connectionId;
        }

        public final int fpFetchPlayoutLatencyMs() {
            return this.playoutLatencyMs;
        }

        public final void fpAssignInitialSample(java.lang.Integer num) {
            this.firstSample = num;
        }

        public final java.lang.Integer fpFetchInitialSample() {
            return this.firstSample;
        }

        public final void fpAssignOriginNs(java.lang.Long l) {
            this.originNs = l;
        }

        public final java.lang.Long fpFetchOriginNs() {
            return this.originNs;
        }

        public final com.shilapi.xcertplay.airplay.FeedbackPositionMonitor getPosition() {
            return this.position;
        }

        public final void fpOpDeliverToSink(kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "deliver");
            synchronized (this) {
                if (!this.retired) {
                    function0.invoke();
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }

        public final void fpOpRetire() {
            synchronized (this) {
                this.retired = true;
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: compiled from: CarPlayMediaEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$PendingIapTunnel;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bridge", "Lcom/shilapi/xcertplay/airplay/AirPlayIapTunnelStream;", "handler", "Lkotlin/Function1;", "Lcom/shilapi/xcertplay/transport/BlockingDuplexByteStream;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlayIapTunnelStream;Lkotlin/jvm/functions/Function1;)V", "getBridge", "()Lcom/shilapi/xcertplay/airplay/AirPlayIapTunnelStream;", "getHandler", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class PendingIapTunnel {
        private final com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream bridge;
        private final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> handler;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel copy$default(com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel pendingIapTunnel, com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream airPlayIapTunnelStream, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                airPlayIapTunnelStream = pendingIapTunnel.bridge;
            }
            if ((i & 2) != 0) {
                function1 = pendingIapTunnel.handler;
            }
            return pendingIapTunnel.copy(airPlayIapTunnelStream, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream getBridge() {
            return this.bridge;
        }

        public final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> component2() {
            return this.handler;
        }

        public final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel copy(com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream bridge, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> handler) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bridge, "bridge");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(handler, "handler");
            return new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel(bridge, handler);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel pendingIapTunnel = (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.bridge, pendingIapTunnel.bridge) && kotlin.jvm.internal.Intrinsics.areEqual(this.handler, pendingIapTunnel.handler);
        }

        public int hashCode() {
            return (this.bridge.hashCode() * 31) + this.handler.hashCode();
        }

        public java.lang.String toString() {
            return "PendingIapTunnel(bridge=" + this.bridge + ", handler=" + this.handler + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PendingIapTunnel(com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream airPlayIapTunnelStream, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> function1) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIapTunnelStream, "bridge");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "handler");
            this.bridge = airPlayIapTunnelStream;
            this.handler = function1;
        }

        public final com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream getBridge() {
            return this.bridge;
        }

        public final kotlin.jvm.functions.Function1<com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> getHandler() {
            return this.handler;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarPlayMediaEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$PendingMicrophone;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "config", "Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "active", "Ljava/util/concurrent/atomic/AtomicBoolean;", "<init>", "(Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;Ljava/util/concurrent/atomic/AtomicBoolean;)V", "getConfig", "()Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "getActive", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class PendingMicrophone {
        private final java.util.concurrent.atomic.AtomicBoolean active;
        private final com.shilapi.xcertplay.airplay.MicrophoneConfig config;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone copy$default(com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone, com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig, java.util.concurrent.atomic.AtomicBoolean atomicBoolean, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                microphoneConfig = pendingMicrophone.config;
            }
            if ((i & 2) != 0) {
                atomicBoolean = pendingMicrophone.active;
            }
            return pendingMicrophone.copy(microphoneConfig, atomicBoolean);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.airplay.MicrophoneConfig getConfig() {
            return this.config;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.util.concurrent.atomic.AtomicBoolean getActive() {
            return this.active;
        }

        public final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone copy(com.shilapi.xcertplay.airplay.MicrophoneConfig config, java.util.concurrent.atomic.AtomicBoolean active) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(config, "config");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(active, "active");
            return new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone(config, active);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone = (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.config, pendingMicrophone.config) && kotlin.jvm.internal.Intrinsics.areEqual(this.active, pendingMicrophone.active);
        }

        public int hashCode() {
            return (this.config.hashCode() * 31) + this.active.hashCode();
        }

        public java.lang.String toString() {
            return "PendingMicrophone(config=" + this.config + ", active=" + this.active + ")";
        }

        public PendingMicrophone(com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig, java.util.concurrent.atomic.AtomicBoolean atomicBoolean) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(microphoneConfig, "config");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(atomicBoolean, "active");
            this.config = microphoneConfig;
            this.active = atomicBoolean;
        }

        public final com.shilapi.xcertplay.airplay.MicrophoneConfig getConfig() {
            return this.config;
        }

        public /* synthetic */ PendingMicrophone(com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig, java.util.concurrent.atomic.AtomicBoolean atomicBoolean, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(microphoneConfig, (i & 2) != 0 ? new java.util.concurrent.atomic.AtomicBoolean(true) : atomicBoolean);
        }

        public final java.util.concurrent.atomic.AtomicBoolean getActive() {
            return this.active;
        }
    }

    private final java.util.concurrent.ScheduledThreadPoolExecutor fpFetchCaptureScheduler() {
        return (java.util.concurrent.ScheduledThreadPoolExecutor) this.microphoneScheduler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.concurrent.ScheduledThreadPoolExecutor microphoneScheduler_delegate$lambda$3() {
        java.util.concurrent.ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new java.util.concurrent.ScheduledThreadPoolExecutor(1, new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.ThreadFactory
            public final java.lang.Thread newThread(java.lang.Runnable runnable) {
                return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.microphoneScheduler_delegate$lambda$3$lambda$1(runnable);
            }
        });
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
        scheduledThreadPoolExecutor.setKeepAliveTime(5L, java.util.concurrent.TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        return scheduledThreadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread microphoneScheduler_delegate$lambda$3$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "carplay-mic-start");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: compiled from: CarPlayMediaEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$BufferedStream;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stream", "Lcom/shilapi/xcertplay/airplay/BufferedAudioStream;", "connectionId", "lastFeedbackLogNs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/BufferedAudioStream;Ljava/lang/Object;J)V", "getStream", "()Lcom/shilapi/xcertplay/airplay/BufferedAudioStream;", "getConnectionId", "()Ljava/lang/Object;", "getLastFeedbackLogNs", "()J", "setLastFeedbackLogNs", "(J)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class BufferedStream {
        private final java.lang.Object connectionId;
        private volatile long lastFeedbackLogNs;
        private final com.shilapi.xcertplay.airplay.BufferedAudioStream stream;

        public BufferedStream(com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream, java.lang.Object obj, long j) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bufferedAudioStream, "stream");
            this.stream = bufferedAudioStream;
            this.connectionId = obj;
            this.lastFeedbackLogNs = j;
        }

        public /* synthetic */ BufferedStream(com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream, java.lang.Object obj, long j, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(bufferedAudioStream, obj, (i & 4) != 0 ? 0L : j);
        }

        public final com.shilapi.xcertplay.airplay.BufferedAudioStream getStream() {
            return this.stream;
        }

        /* JADX INFO: renamed from: fpFetchConnUid, reason: from getter */
        public final java.lang.Object getConnectionId() {
            return this.connectionId;
        }

        public final void fpAssignFinalFeedbackTraceNs(long j) {
            this.lastFeedbackLogNs = j;
        }

        /* JADX INFO: renamed from: fpFetchFinalFeedbackTraceNs, reason: from getter */
        public final long getLastFeedbackLogNs() {
            return this.lastFeedbackLogNs;
        }
    }

    /* JADX INFO: compiled from: CarPlayMediaEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$BufferedTransition;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "session", "Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "candidate", "Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$BufferedStream;", "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlaySession;Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$BufferedStream;)V", "getSession", "()Lcom/shilapi/xcertplay/airplay/AirPlaySession;", "getCandidate", "()Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$BufferedStream;", com.shilapi.xcertplay.network.WifiScanPauseSession.CANCELLED, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getCancelled", "()Z", "setCancelled", "(Z)V", "retiring", "getRetiring", "setRetiring", "(Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$BufferedStream;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class BufferedTransition {
        private boolean cancelled;
        private final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream candidate;
        private com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream retiring;
        private final com.shilapi.xcertplay.airplay.AirPlaySession session;

        public BufferedTransition(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream bufferedStream) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlaySession, "session");
            this.session = airPlaySession;
            this.candidate = bufferedStream;
        }

        /* JADX INFO: renamed from: fpFetchCandidate, reason: from getter */
        public final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream getCandidate() {
            return this.candidate;
        }

        public final com.shilapi.xcertplay.airplay.AirPlaySession getSession() {
            return this.session;
        }

        public final boolean getCancelled() {
            return this.cancelled;
        }

        public final void setCancelled(boolean z) {
            this.cancelled = z;
        }

        public final void fpAssignRetiring(com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream bufferedStream) {
            this.retiring = bufferedStream;
        }

        /* JADX INFO: renamed from: fpFetchRetiring, reason: from getter */
        public final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream getRetiring() {
            return this.retiring;
        }
    }

    private final boolean fpMayDeployBufferedLocked(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream retiring;
        com.shilapi.xcertplay.airplay.BufferedAudioStream stream;
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedTransition bufferedTransition = this.bufferedTransition;
        if (bufferedTransition != null) {
            if (bufferedTransition.getCandidate() != null || (retiring = bufferedTransition.getRetiring()) == null || (stream = retiring.getStream()) == null || !stream.getOutputCleanupComplete()) {
                bufferedTransition = null;
            }
            if (bufferedTransition != null) {
                this.bufferedTransition = null;
            }
        }
        return (airPlaySession.isClosed$shared() || this.retiredBufferedSessions.contains(airPlaySession) || this.bufferedTransition != null) ? false : true;
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public void setIapTunnelHandler(kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> handler) {
        this.iapTunnelHandler = handler;
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public java.lang.Integer onScreen(final com.shilapi.xcertplay.airplay.AirPlaySession session, final int type, java.util.Map<java.lang.String, ? extends java.lang.Object> stream) throws java.io.IOException {
        java.net.InetAddress remoteAddress$shared;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        byte[] bArrFpOutTok = fpOutTok(session, stream);
        if (bArrFpOutTok == null || (remoteAddress$shared = session.getRemoteAddress$shared()) == null) {
            return null;
        }
        final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey = new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey(session, type, null, 4, null);
        com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "airplay screen key connectionID=" + com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistDecimal(stream.get("streamConnectionID")));
        final com.shilapi.xcertplay.airplay.ScreenStream screenStream = new com.shilapi.xcertplay.airplay.ScreenStream(bArrFpOutTok, remoteAddress$shared, new com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onScreen$screen$1(session));
        this.sink.setVideoDiagnosticHandler(type, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.onScreen$lambda$6(type, this, streamKey, screenStream, session, (java.lang.String) obj);
            }
        });
        this.sink.setVideoRecoveryHandler(type, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda4
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.onScreen$lambda$7(this.f$0, streamKey, screenStream, type, session);
            }
        });
        int iListen = screenStream.listen(new com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onScreen$port$1(type, this, streamKey, screenStream, session), session.getNetworkStack());
        java.io.Closeable closeablePut = this.streams.put(streamKey, screenStream);
        if (closeablePut != null) {
            closeablePut.close();
        }
        this.sink.onScreenStreamActive(type, true);
        return java.lang.Integer.valueOf(iListen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onScreen$lambda$6(int i, com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, com.shilapi.xcertplay.airplay.ScreenStream screenStream, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        if (i == 110 && carPlayMediaEngine.streams.get(streamKey) == screenStream && kotlin.jvm.internal.Intrinsics.areEqual(str, "first frame rendered")) {
            airPlaySession.videoFrameRendered$shared();
        }
        airPlaySession.logDebug$shared("Video: " + str);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onScreen$lambda$7(com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, com.shilapi.xcertplay.airplay.ScreenStream screenStream, int i, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        java.util.Map<java.lang.String, ? extends java.lang.Object> mapMapOf;
        if (carPlayMediaEngine.streams.get(streamKey) == screenStream) {
            if (i == 111) {
                mapMapOf = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", "forceKeyFrame"), kotlin.TuplesKt.to("params", kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("uuid", com.shilapi.xcertplay.airplay.AirPlayInfoPlist.ALT_UUID)))});
            } else {
                mapMapOf = kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("type", "forceKeyFrame"));
            }
            airPlaySession.logDebug$shared("Video recovery: requested keyframe sent=" + airPlaySession.sendCommand(mapMapOf));
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:59:0x018c  */
    /* JADX WARN: Code duplicated, block: B:64:0x019b  */
    /* JADX WARN: Code duplicated, block: B:8:0x002f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r9v44 */
    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public java.util.Map<java.lang.String, java.lang.Object> onAudio(final com.shilapi.xcertplay.airplay.AirPlaySession session, final int type, java.util.Map<java.lang.String, ? extends java.lang.Object> stream) throws kotlin.NoWhenBranchMatchedException, kotlin.KotlinNothingValueException, java.io.IOException {
        java.lang.String lowerCase;
        java.lang.Object next;
        java.lang.String str;
        java.lang.Object obj;
        java.util.Map<java.lang.String, java.lang.Object> map;
        com.shilapi.xcertplay.airplay.AudioFormat audioFormatFpFromShapeBits;
        ?? r9;
        long jLongValue;
        java.lang.Number number;
        ?? r2;
        long jLongValue2;
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone;
        com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig;
        int i;
        final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone2;
        char c;
        com.shilapi.xcertplay.airplay.AudioPacketCapture audioPacketCapture;
        int i2;
        java.lang.String str2;
        java.lang.Number number2;
        com.shilapi.xcertplay.airplay.AudioFormat format;
        java.lang.String string;
        int i3 = type;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        java.lang.Object obj2 = stream.get("audioType");
        if (obj2 == null || (string = obj2.toString()) == null) {
            lowerCase = "default";
        } else {
            lowerCase = string.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "default";
            }
        }
        java.lang.Object obj3 = stream.get("audioFormat");
        java.lang.Number number3 = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
        long jLongValue3 = number3 != null ? number3.longValue() : 0L;
        java.util.Iterator it = new kotlin.ranges.IntRange(49, 53).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (jLongValue3 != (1 << ((java.lang.Number) next).intValue()));
        java.lang.Integer num = (java.lang.Integer) next;
        session.logDebug$shared("Audio SETUP: type=" + i3 + " audioType=" + lowerCase + " formatBits=" + jLongValue3 + " index=" + stream.get("audioFormatIndex") + " ct=" + stream.get("ct") + " spf=" + stream.get("spf") + " enhanced=" + stream.get("packetFormatAPAP"));
        try {
            com.shilapi.xcertplay.airplay.RealtimePcmProbe realtimePcmProbeCreate = com.shilapi.xcertplay.airplay.RealtimePcmProbe.INSTANCE.create(session.getMediaFormatProbeReport(), i3, kotlin.collections.MapsKt.plus(stream, kotlin.TuplesKt.to("audioType", lowerCase)));
            java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.Long[]{84L, 93L});
            java.lang.Object obj4 = stream.get("audioFormatIndex");
            java.lang.Number number4 = obj4 instanceof java.lang.Number ? (java.lang.Number) obj4 : null;
            if (kotlin.collections.CollectionsKt.contains(listListOf, number4 != null ? java.lang.Long.valueOf(number4.longValue()) : null) && realtimePcmProbeCreate == null) {
                session.logDebug$shared("Realtime LPCM SETUP: rejected unadvertised index or non-media route type=" + i3 + "; existing stream retained");
                return null;
            }
            if (num != null && (!kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, "media") || !session.getDolbyAudioFormats$shared().contains(num))) {
                session.logDebug$shared("Dolby SETUP: rejected non-media or unadvertised input index=" + num + "; existing stream retained");
                return null;
            }
            com.shilapi.xcertplay.airplay.BufferedAacFormats bufferedAacFormats = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE;
            java.lang.Object obj5 = stream.get("audioFormatIndex");
            java.lang.Number number5 = obj5 instanceof java.lang.Number ? (java.lang.Number) obj5 : null;
            com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromIndex = bufferedAacFormats.fromIndex(number5 != null ? java.lang.Integer.valueOf(number5.intValue()) : null);
            if (entryFromIndex == null) {
                entryFromIndex = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromBits(jLongValue3);
                if (entryFromIndex != null || entryFromIndex.getChannels() <= 2) {
                    entryFromIndex = null;
                }
            } else {
                if (entryFromIndex.getChannels() <= 2) {
                    entryFromIndex = null;
                }
                if (entryFromIndex == null) {
                    entryFromIndex = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromBits(jLongValue3);
                    if (entryFromIndex != null) {
                        entryFromIndex = null;
                    } else {
                        entryFromIndex = null;
                    }
                }
            }
            if (com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fpOpContainsMultichannelBits(jLongValue3) && com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromBits(jLongValue3) == null) {
                session.logDebug$shared("AAC SETUP: rejected ambiguous multichannel format mask; existing stream retained");
                return null;
            }
            if (entryFromIndex == null) {
                str = lowerCase;
                obj = "media";
                map = null;
                audioFormatFpFromShapeBits = null;
            } else if (i3 == 102 && kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, "media") && session.getMultichannelAacFormats$shared().contains(java.lang.Integer.valueOf(entryFromIndex.getIndex()))) {
                try {
                    com.shilapi.xcertplay.airplay.BufferedAudioSetup.Selection selection = com.shilapi.xcertplay.airplay.BufferedAudioSetup.INSTANCE.parse(kotlin.collections.MapsKt.plus(stream, kotlin.TuplesKt.to("audioType", "media")), session.getMultichannelAacFormats$shared());
                    if (selection.fpFetchLink() != com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport.ENHANCED_APAP) {
                        str = lowerCase;
                        obj = "media";
                        try {
                            audioFormatFpFromShapeBits = com.shilapi.xcertplay.airplay.AudioFormat.copy$default(selection.getFormat(), null, 0, 0, type, null, 0, 0, false, 247, null);
                            i3 = type;
                            map = null;
                        } catch (com.shilapi.xcertplay.airplay.BufferedAudioSetup.Rejected e) {
                            e = e;
                            i3 = type;
                            session.logDebug$shared("AAC SETUP: rejected type=" + i3 + " reason=" + e.getReason() + "; existing stream retained");
                            return null;
                        }
                    } else {
                        throw new com.shilapi.xcertplay.airplay.BufferedAudioSetup.Rejected("APAP-not-supported-on-UDP");
                    }
                } catch (com.shilapi.xcertplay.airplay.BufferedAudioSetup.Rejected e2) {
                    e = e2;
                }
            } else {
                session.logDebug$shared("AAC SETUP: rejected non-media or unadvertised multichannel input type=" + i3 + " index=" + entryFromIndex.getIndex() + "; existing stream retained");
                return null;
            }
            byte[] bArrFpOutTok = fpOutTok(session, stream);
            if (bArrFpOutTok == null) {
                session.logDebug$shared("Audio SETUP: rejected missing stream key type=" + i3 + "; existing stream retained");
                return map;
            }
            final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey = new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey(session, i3, str);
            final com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId = new com.shilapi.xcertplay.airplay.AudioStreamId(i3, str);
            java.io.Closeable closeableRemove = this.streams.remove(streamKey);
            if (closeableRemove != null) {
                closeableRemove.close();
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMetaRemove = this.audioMeta.remove(streamKey);
            if (audioMetaRemove != null) {
                audioMetaRemove.fpOpRetire();
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            }
            com.shilapi.xcertplay.airplay.AudioPacketCapture audioPacketCaptureRemove = this.audioCaptures.remove(streamKey);
            if (audioPacketCaptureRemove != null) {
                audioPacketCaptureRemove.close();
                kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
            }
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophoneRemove = this.pendingMicrophone.remove(streamKey);
            if (pendingMicrophoneRemove != null) {
                pendingMicrophoneRemove.getActive().set(false);
                this.sink.onMicrophoneStopped(audioStreamId);
                kotlin.Unit unit4 = kotlin.Unit.INSTANCE;
                kotlin.Unit unit5 = kotlin.Unit.INSTANCE;
            }
            this.sink.onAudioStopped(audioStreamId);
            if (realtimePcmProbeCreate != 0 && (format = realtimePcmProbeCreate.getFormat()) != null) {
                audioFormatFpFromShapeBits = format;
            } else if (audioFormatFpFromShapeBits == null) {
                com.shilapi.xcertplay.airplay.AudioStreamCodec audioStreamCodec = com.shilapi.xcertplay.airplay.AudioStreamCodec.INSTANCE;
                java.lang.Object obj6 = stream.get(r19);
                if (obj6 instanceof java.lang.Number) {
                    number = (java.lang.Number) obj6;
                } else {
                    r9 = map;
                }
                if (r9 != 0) {
                    r9 = number;
                    jLongValue = r9.longValue();
                } else {
                    r9 = number;
                    jLongValue = 0;
                }
                audioFormatFpFromShapeBits = audioStreamCodec.fpFromShapeBits(jLongValue, i3, str);
            }
            com.shilapi.xcertplay.airplay.AudioCodecKind codec = audioFormatFpFromShapeBits.getCodec();
            int sampleRate = audioFormatFpFromShapeBits.getSampleRate();
            int channels = audioFormatFpFromShapeBits.getChannels();
            java.lang.Object obj7 = stream.get("audioFormat");
            if (obj7 instanceof java.lang.Number) {
                number2 = (java.lang.Number) obj7;
            } else {
                r2 = map;
            }
            if (r2 != 0) {
                r2 = number2;
                jLongValue2 = r2.longValue();
            } else {
                r2 = number2;
                jLongValue2 = 0;
            }
            java.lang.String hexString = java.lang.Long.toHexString(jLongValue2);
            java.lang.Object obj8 = stream.get("dataPort");
            java.lang.Number number6 = obj8 instanceof java.lang.Number ? (java.lang.Number) obj8 : null;
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "airplay audio format type=" + i3 + " audioType=" + str + " codec=" + codec + " rate=" + sampleRate + " channels=" + channels + " formatBits=0x" + hexString + " micPort=" + (number6 != null ? number6.intValue() : 0));
            java.lang.Object obj9 = stream.get("streamConnectionID");
            java.lang.Object obj10 = stream.get("audioLatencyMs");
            java.lang.Number number7 = obj10 instanceof java.lang.Number ? (java.lang.Number) obj10 : null;
            com.shilapi.xcertplay.airplay.AudioFormat audioFormat = audioFormatFpFromShapeBits;
            int i4 = i3;
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMeta = new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta(i4, audioFormat, obj9, number7 != null ? number7.intValue() : 0, null, null, 48, null);
            com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfigFpCaptureSpec = fpCaptureSpec(session, i4, stream, audioFormat);
            if (microphoneConfigFpCaptureSpec != null) {
                java.util.concurrent.atomic.AtomicBoolean atomicBoolean = null;
                pendingMicrophone = new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone(microphoneConfigFpCaptureSpec, atomicBoolean, 2, atomicBoolean);
            } else {
                pendingMicrophone = null;
            }
            if (pendingMicrophone != null) {
                this.pendingMicrophone.put(streamKey, pendingMicrophone);
            }
            if (i4 != 100 || kotlin.jvm.internal.Intrinsics.areEqual(str, obj)) {
                microphoneConfig = microphoneConfigFpCaptureSpec;
            } else {
                java.lang.Object obj11 = stream.get("input");
                if (obj11 == null) {
                    obj11 = "none";
                }
                java.lang.Object obj12 = stream.get("dataPort");
                java.lang.Number number8 = obj12 instanceof java.lang.Number ? (java.lang.Number) obj12 : null;
                java.lang.String str3 = (number8 == null || number8.intValue() <= 0) ? "no" : "yes";
                java.lang.String str4 = microphoneConfigFpCaptureSpec != null ? "on" : "off";
                java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.sorted(stream.keySet()), ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
                java.lang.Object obj13 = stream.get("vocoderInfo");
                if (obj13 != null) {
                    microphoneConfig = microphoneConfigFpCaptureSpec;
                    str2 = " vocoderInfo=" + kotlin.text.StringsKt.take(obj13.toString(), 200);
                    if (str2 == null) {
                    }
                    session.logDebug$shared("Audio: setup type=" + i4 + " audioType=" + str + " input=" + obj11 + " micPort=" + str3 + " microphone=" + str4 + " keys=" + strJoinToString$default + str2);
                } else {
                    microphoneConfig = microphoneConfigFpCaptureSpec;
                }
                str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                session.logDebug$shared("Audio: setup type=" + i4 + " audioType=" + str + " input=" + obj11 + " micPort=" + str3 + " microphone=" + str4 + " keys=" + strJoinToString$default + str2);
            }
            java.io.File file = this.audioCaptureDirectory;
            if (file != null) {
                pendingMicrophone2 = pendingMicrophone;
                c = 2;
                com.shilapi.xcertplay.airplay.AudioPacketCapture audioPacketCapture2 = new com.shilapi.xcertplay.airplay.AudioPacketCapture(file, type, 0, 0L, 12, null);
                i = type;
                audioPacketCapture = audioPacketCapture2;
            } else {
                pendingMicrophone2 = pendingMicrophone;
                c = 2;
                audioPacketCapture = null;
            }
            if (audioPacketCapture != null) {
                i = i4;
                this.audioCaptures.put(streamKey, audioPacketCapture);
            }
            i = i4;
            com.shilapi.xcertplay.airplay.RtpClockProbe rtpClockProbe = new com.shilapi.xcertplay.airplay.RtpClockProbe(0L, 1, null);
            final java.lang.String str5 = str;
            kotlin.jvm.internal.Ref.LongRef longRef = new kotlin.jvm.internal.Ref.LongRef();
            final kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj14) {
                    return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.onAudio$lambda$17(this.f$0, streamKey, audioStreamId, (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone) obj14);
                }
            };
            com.shilapi.xcertplay.airplay.MicrophoneStart microphoneStart = pendingMicrophone2 != null ? new com.shilapi.xcertplay.airplay.MicrophoneStart(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.onAudio$lambda$21$lambda$20(this.f$0, function1, pendingMicrophone2);
                }
            }) : null;
            com.shilapi.xcertplay.airplay.AudioStream audioStream = new com.shilapi.xcertplay.airplay.AudioStream(bArrFpOutTok, i, new com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onAudio$audio$1(session));
            final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone3 = pendingMicrophone2;
            int i5 = i;
            com.shilapi.xcertplay.airplay.MicrophoneStart microphoneStart2 = microphoneStart;
            kotlin.Pair<java.lang.Integer, java.lang.Integer> pairListen = audioStream.listen(new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AnonymousClass4(audioFormat, audioMeta, str5, session, microphoneStart2, this, streamKey, audioStreamId, pendingMicrophone3, rtpClockProbe, realtimePcmProbeCreate, longRef, i5, stream, microphoneConfig, audioPacketCapture), session.getNetworkStack());
            int iIntValue = ((java.lang.Number) pairListen.component1()).intValue();
            int iIntValue2 = ((java.lang.Number) pairListen.component2()).intValue();
            this.streams.put(streamKey, audioStream);
            this.audioMeta.put(streamKey, audioMeta);
            if (kotlin.jvm.internal.Intrinsics.areEqual(str5, "speechrecognition") || kotlin.jvm.internal.Intrinsics.areEqual(str5, com.shilapi.xcertplay.media.AndroidMediaSink.TELEPHONY_AUDIO_TYPE)) {
                this.sink.onPriorityVoiceStreamSetup(str5);
            }
            if (microphoneStart2 == null || !com.shilapi.xcertplay.airplay.MicrophoneStart.INSTANCE.fpOpStartsWithoutDownlink(str5)) {
                i2 = type;
            } else {
                final long jFpSilentLaunchMs = com.shilapi.xcertplay.airplay.MicrophoneStart.INSTANCE.fpSilentLaunchMs(str5);
                i2 = type;
                microphoneStart2.fpQueueSilentLaunch(fpFetchCaptureScheduler(), jFpSilentLaunchMs, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke(java.lang.Object obj14) {
                        return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.onAudio$lambda$24(this.f$0, streamKey, session, type, str5, jFpSilentLaunchMs, pendingMicrophone3, (kotlin.jvm.functions.Function0) obj14);
                    }
                });
            }
            kotlin.Pair[] pairArr = new kotlin.Pair[4];
            pairArr[0] = kotlin.TuplesKt.to("type", java.lang.Integer.valueOf(i2));
            pairArr[1] = kotlin.TuplesKt.to("dataPort", java.lang.Integer.valueOf(iIntValue));
            pairArr[c] = kotlin.TuplesKt.to("controlPort", java.lang.Integer.valueOf(iIntValue2));
            pairArr[3] = kotlin.TuplesKt.to("streamConnectionID", com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistInteger(obj9 == null ? 0L : obj9));
            return kotlin.collections.MapsKt.linkedMapOf(pairArr);
        } catch (java.io.IOException e3) {
            session.logDebug$shared("Realtime LPCM SETUP: rejected type=" + i3 + " reason=" + e3.getMessage() + "; existing stream retained");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onAudio$lambda$17(com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pendingMicrophone, "target");
        if (pendingMicrophone.getActive().get() && carPlayMediaEngine.pendingMicrophone.get(streamKey) == pendingMicrophone) {
            carPlayMediaEngine.sink.onMicrophoneStarted(audioStreamId, pendingMicrophone.getConfig());
            if (!pendingMicrophone.getActive().get()) {
                carPlayMediaEngine.sink.onMicrophoneStopped(audioStreamId);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onAudio$lambda$21$lambda$20(com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, final kotlin.jvm.functions.Function1 function1, final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            carPlayMediaEngine.fpFetchCaptureScheduler().execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    function1.invoke(pendingMicrophone);
                }
            });
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onAudio$4, reason: invalid class name */
    /* JADX INFO: compiled from: CarPlayMediaEngine.kt */
    @kotlin.Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J3\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"com/shilapi/xcertplay/airplay/CarPlayMediaEngine$onAudio$4", "Lcom/shilapi/xcertplay/airplay/AudioStream$Listener;", "rendererFormat", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "onStarted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "firstSample", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onRtp", "rtp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sample", "needsWireOnSuccess", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onPacket", "wire", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([B[BLjava/lang/Integer;Ljava/lang/Throwable;)V", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass4 implements com.shilapi.xcertplay.airplay.AudioStream.Listener {
        final /* synthetic */ java.lang.String $audioType;
        final /* synthetic */ com.shilapi.xcertplay.airplay.AudioPacketCapture $capture;
        final /* synthetic */ com.shilapi.xcertplay.airplay.RtpClockProbe $clockProbe;
        final /* synthetic */ com.shilapi.xcertplay.airplay.AudioFormat $format;
        final /* synthetic */ kotlin.jvm.internal.Ref.LongRef $invalidProbePackets;
        final /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta $meta;
        final /* synthetic */ com.shilapi.xcertplay.airplay.MicrophoneConfig $microphone;
        final /* synthetic */ com.shilapi.xcertplay.airplay.MicrophoneStart $microphoneStart;
        final /* synthetic */ com.shilapi.xcertplay.airplay.RealtimePcmProbe $pcmProbe;
        final /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone $pendingMic;
        final /* synthetic */ com.shilapi.xcertplay.airplay.AirPlaySession $session;
        final /* synthetic */ java.util.Map<java.lang.String, java.lang.Object> $stream;
        final /* synthetic */ com.shilapi.xcertplay.airplay.AudioStreamId $streamId;
        final /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey $streamKey;
        final /* synthetic */ int $type;
        private com.shilapi.xcertplay.airplay.AudioFormat rendererFormat;
        final /* synthetic */ com.shilapi.xcertplay.airplay.CarPlayMediaEngine this$0;

        AnonymousClass4(com.shilapi.xcertplay.airplay.AudioFormat audioFormat, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMeta, java.lang.String str, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, com.shilapi.xcertplay.airplay.MicrophoneStart microphoneStart, com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone, com.shilapi.xcertplay.airplay.RtpClockProbe rtpClockProbe, com.shilapi.xcertplay.airplay.RealtimePcmProbe realtimePcmProbe, kotlin.jvm.internal.Ref.LongRef longRef, int i, java.util.Map<java.lang.String, ? extends java.lang.Object> map, com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig, com.shilapi.xcertplay.airplay.AudioPacketCapture audioPacketCapture) {
            this.$format = audioFormat;
            this.$meta = audioMeta;
            this.$audioType = str;
            this.$session = airPlaySession;
            this.$microphoneStart = microphoneStart;
            this.this$0 = carPlayMediaEngine;
            this.$streamKey = streamKey;
            this.$streamId = audioStreamId;
            this.$pendingMic = pendingMicrophone;
            this.$clockProbe = rtpClockProbe;
            this.$pcmProbe = realtimePcmProbe;
            this.$invalidProbePackets = longRef;
            this.$type = i;
            this.$stream = map;
            this.$microphone = microphoneConfig;
            this.$capture = audioPacketCapture;
            this.rendererFormat = audioFormat;
        }

        @Override // com.shilapi.xcertplay.airplay.AudioStream.Listener
        public void onStarted(final int firstSample) {
            com.shilapi.xcertplay.airplay.AudioFormat audioFormatCopy$default;
            this.$meta.fpAssignInitialSample(java.lang.Integer.valueOf(firstSample));
            this.$meta.fpAssignOriginNs(java.lang.Long.valueOf(java.lang.System.nanoTime()));
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.$audioType, "speechrecognition") && this.$session.getSpeechState().fpUsesMediaOut()) {
                audioFormatCopy$default = com.shilapi.xcertplay.airplay.AudioFormat.copy$default(this.$format, null, 0, 0, 0, null, 0, 0, true, 127, null);
            } else {
                audioFormatCopy$default = this.$format;
            }
            this.rendererFormat = audioFormatCopy$default;
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMeta = this.$meta;
            final com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine = this.this$0;
            final com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId = this.$streamId;
            audioMeta.fpOpDeliverToSink(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onAudio$4$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AnonymousClass4.onStarted$lambda$0(carPlayMediaEngine, audioStreamId, this, firstSample);
                }
            });
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.$audioType, "speechrecognition") && this.$microphoneStart != null) {
                java.util.concurrent.ConcurrentHashMap concurrentHashMap = this.this$0.pendingMicrophone;
                com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey = this.$streamKey;
                final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone = this.$pendingMic;
                final com.shilapi.xcertplay.airplay.MicrophoneStart microphoneStart = this.$microphoneStart;
                final kotlin.jvm.functions.Function2 function2 = new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onAudio$4$$ExternalSyntheticLambda2
                    public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                        return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AnonymousClass4.onStarted$lambda$1(pendingMicrophone, microphoneStart, (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) obj, (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone) obj2);
                    }
                };
                concurrentHashMap.computeIfPresent(streamKey, new java.util.function.BiFunction() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onAudio$4$$ExternalSyntheticLambda3
                    @Override // java.util.function.BiFunction
                    public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                        return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AnonymousClass4.onStarted$lambda$2(function2, obj, obj2);
                    }
                });
                return;
            }
            com.shilapi.xcertplay.airplay.MicrophoneStart microphoneStart2 = this.$microphoneStart;
            if (microphoneStart2 != null) {
                microphoneStart2.fpOpOnDownlink();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit onStarted$lambda$0(com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AnonymousClass4 anonymousClass4, int i) {
            carPlayMediaEngine.sink.onAudioStarted(audioStreamId, anonymousClass4.rendererFormat, i);
            return kotlin.Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone onStarted$lambda$2(kotlin.jvm.functions.Function2 function2, java.lang.Object obj, java.lang.Object obj2) {
            return (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone) function2.invoke(obj, obj2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone onStarted$lambda$1(com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone, com.shilapi.xcertplay.airplay.MicrophoneStart microphoneStart, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(streamKey, "<unused var>");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pendingMicrophone2, "pending");
            if (pendingMicrophone2 == pendingMicrophone) {
                microphoneStart.fpOpOnDownlink();
            }
            return pendingMicrophone2;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0094  */
        @Override // com.shilapi.xcertplay.airplay.AudioStream.Listener
        public void onRtp(byte[] rtp, final int sample) {
            java.io.IOException iOException;
            final byte[] bArr;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rtp, "rtp");
            this.$meta.getPosition().fpTrackRtp(sample);
            java.lang.Integer numObserve = this.$clockProbe.observe(sample, java.lang.System.nanoTime());
            if (numObserve != null) {
                com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = this.$session;
                int i = this.$type;
                java.lang.String str = this.$audioType;
                java.util.Map<java.lang.String, java.lang.Object> map = this.$stream;
                com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig = this.$microphone;
                int iIntValue = numObserve.intValue();
                java.lang.Object obj = map.get("audioFormat");
                java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
                airPlaySession.logDebug$shared("Audio: rtp clock type=" + i + " audioType=" + str + " audioFormat=0x" + java.lang.Long.toHexString(number != null ? number.longValue() : 0L) + " measuredHz=" + iIntValue + " microphoneClockHz=" + (microphoneConfig != null ? java.lang.Integer.valueOf(microphoneConfig.getRtpClockRate()) : "none"));
            }
            try {
                com.shilapi.xcertplay.airplay.RealtimePcmProbe realtimePcmProbe = this.$pcmProbe;
                if (realtimePcmProbe != null) {
                    try {
                        byte[] bArrFpOpInspectRtp = realtimePcmProbe.fpOpInspectRtp(rtp);
                        if (bArrFpOpInspectRtp == null) {
                            bArr = rtp;
                        } else {
                            bArr = bArrFpOpInspectRtp;
                        }
                    } catch (java.io.IOException e) {
                        iOException = e;
                        this.$invalidProbePackets.element++;
                        if (this.$invalidProbePackets.element <= com.shilapi.xcertplay.airplay.CarPlayMediaEngine.VIDEO_SETTINGS_STREAM_ID) {
                            this.$session.logDebug$shared("Realtime LPCM input: dropped type=" + this.$type + " reason=" + iOException.getMessage());
                            return;
                        }
                        return;
                    }
                } else {
                    bArr = rtp;
                }
                com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMeta = this.$meta;
                final com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine = this.this$0;
                final com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId = this.$streamId;
                audioMeta.fpOpDeliverToSink(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onAudio$4$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AnonymousClass4.onRtp$lambda$4(carPlayMediaEngine, audioStreamId, this, bArr, sample);
                    }
                });
            } catch (java.io.IOException e2) {
                iOException = e2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Unit onRtp$lambda$4(com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AnonymousClass4 anonymousClass4, byte[] bArr, int i) {
            carPlayMediaEngine.sink.onAudioRtp(audioStreamId, anonymousClass4.rendererFormat, bArr, i);
            return kotlin.Unit.INSTANCE;
        }

        @Override // com.shilapi.xcertplay.airplay.AudioStream.Listener
        public boolean needsWireOnSuccess() {
            return this.$capture != null;
        }

        @Override // com.shilapi.xcertplay.airplay.AudioStream.Listener
        public void onPacket(byte[] wire, byte[] rtp, java.lang.Integer sample, java.lang.Throwable error) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wire, "wire");
            com.shilapi.xcertplay.airplay.AudioPacketCapture audioPacketCapture = this.$capture;
            if (audioPacketCapture != null) {
                audioPacketCapture.record(wire, rtp, sample, error);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onAudio$lambda$24(com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, java.lang.String str, long j, final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone, final kotlin.jvm.functions.Function0 function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "startNow");
        final kotlin.jvm.internal.Ref.BooleanRef booleanRef = new kotlin.jvm.internal.Ref.BooleanRef();
        java.util.concurrent.ConcurrentHashMap<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone> concurrentHashMap = carPlayMediaEngine.pendingMicrophone;
        final kotlin.jvm.functions.Function2 function2 = new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda6
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.onAudio$lambda$24$lambda$22(pendingMicrophone, booleanRef, function0, (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) obj, (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone) obj2);
            }
        };
        concurrentHashMap.computeIfPresent(streamKey, new java.util.function.BiFunction() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda7
            @Override // java.util.function.BiFunction
            public final java.lang.Object apply(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.onAudio$lambda$24$lambda$23(function2, obj, obj2);
            }
        });
        if (booleanRef.element) {
            airPlaySession.logDebug$shared("Audio: microphone started without downlink audio type=" + i + " audioType=" + str + " afterMs=" + j);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone onAudio$lambda$24$lambda$23(kotlin.jvm.functions.Function2 function2, java.lang.Object obj, java.lang.Object obj2) {
        return (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone) function2.invoke(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone onAudio$lambda$24$lambda$22(com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone, kotlin.jvm.internal.Ref.BooleanRef booleanRef, kotlin.jvm.functions.Function0 function0, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophone2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(streamKey, "<unused var>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pendingMicrophone2, "pending");
        if (pendingMicrophone2 == pendingMicrophone) {
            booleanRef.element = ((java.lang.Boolean) function0.invoke()).booleanValue();
        }
        return pendingMicrophone2;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v58 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v58 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v59 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v59 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v77 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v77 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v8 ??, new type: java.lang.StringBuilder
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v51 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public java.util.Map<java.lang.String, java.lang.Object> onBufferedAudio(com.shilapi.xcertplay.airplay.AirPlaySession r38, java.util.Map<java.lang.String, ? extends java.lang.Object> r39) {
        /*
            Method dump skipped, instruction units count: 1243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.airplay.CarPlayMediaEngine.onBufferedAudio(com.shilapi.xcertplay.airplay.AirPlaySession, java.util.Map):java.util.Map");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit onBufferedAudio$lambda$34(java.lang.ref.WeakReference weakReference, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession = (com.shilapi.xcertplay.airplay.AirPlaySession) weakReference.get();
        if (airPlaySession != null) {
            airPlaySession.logDebug$shared(str);
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:75:0x0129  */
    /* JADX WARN: Code duplicated, block: B:81:0x0143  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public java.util.Map<java.lang.String, java.lang.Object> onBufferedAudioControl(com.shilapi.xcertplay.airplay.AirPlaySession session, java.lang.String method, java.util.Map<java.lang.String, ? extends java.lang.Object> body) throws java.io.IOException {
        com.shilapi.xcertplay.airplay.BufferedAudioStream stream;
        java.lang.Long lValueOf;
        java.lang.Integer num;
        com.shilapi.xcertplay.airplay.EnhancedAudioReceiver enhanced;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(method, "method");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
        synchronized (this.bufferedOwnershipLock) {
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream bufferedStream = this.bufferedStreams.get(session);
            stream = bufferedStream != null ? bufferedStream.getStream() : null;
        }
        if (stream == null) {
            return null;
        }
        if (stream.getUsesEnhancedTransport$shared()) {
            lValueOf = com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.INSTANCE.fpControlClk(body);
        } else {
            java.lang.Object obj = body.get("rtpTime");
            java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
            lValueOf = number != null ? java.lang.Long.valueOf(number.longValue()) : null;
        }
        if (stream.getUsesEnhancedTransport$shared()) {
            session.logDebug$shared("APAP control: method=" + method + " rate=" + body.get("rate") + " rtp=" + lValueOf);
        }
        java.lang.Object obj2 = body.get("rate");
        java.lang.Number number2 = obj2 instanceof java.lang.Number ? (java.lang.Number) obj2 : null;
        java.lang.Double dValueOf = number2 != null ? java.lang.Double.valueOf(number2.doubleValue()) : null;
        if (kotlin.jvm.internal.Intrinsics.areEqual(dValueOf, 0.0d)) {
            num = 0;
        } else {
            num = kotlin.jvm.internal.Intrinsics.areEqual(dValueOf, 1.0d) ? 1 : null;
        }
        switch (method.hashCode()) {
            case -1591110622:
                if (method.equals("SETRATE")) {
                    if (num != null && new kotlin.ranges.IntRange(0, 1).contains(num.intValue())) {
                        return onBufferedAudioControl$enhancedAnchor(stream, stream.setRate(lValueOf, num.intValue(), session.fpOpSyncedNtp(), kotlin.jvm.internal.Intrinsics.areEqual(method, "SETRATEANCHORTIME") ? com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpDecodeRequestedAnchor(body) : null));
                    }
                }
                return null;
            case -1417895997:
                if (method.equals("FLUSHBUFFERED")) {
                    if (stream.getUsesEnhancedTransport$shared()) {
                        stream.fpDrainEnhanced(body);
                    } else {
                        java.lang.Object obj3 = body.get("flushUntilTS");
                        java.lang.Number number3 = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
                        if (number3 != null) {
                            stream.flush(java.lang.Long.valueOf(number3.longValue()));
                        }
                    }
                    return null;
                }
                return null;
            case -817303388:
                if (method.equals("SETRATEANCHORTIME")) {
                    if (num != null) {
                        return onBufferedAudioControl$enhancedAnchor(stream, stream.setRate(lValueOf, num.intValue(), session.fpOpSyncedNtp(), kotlin.jvm.internal.Intrinsics.areEqual(method, "SETRATEANCHORTIME") ? com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpDecodeRequestedAnchor(body) : null));
                    }
                }
                return null;
            case -415763281:
                if (method.equals("SETMAGICCOOKIE") && stream.getUsesEnhancedTransport$shared() && (enhanced = stream.getEnhanced()) != null) {
                    enhanced.fpMemo(body);
                }
                return null;
            case -309524117:
                if (method.equals("GETANCHOR")) {
                    return onBufferedAudioControl$enhancedAnchor(stream, stream.anchor());
                }
                return null;
            default:
                return null;
        }
    }

    private static final java.util.Map<java.lang.String, java.lang.Object> onBufferedAudioControl$enhancedAnchor(com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        if (!bufferedAudioStream.getUsesEnhancedTransport$shared()) {
            return map;
        }
        if (map != null) {
            return kotlin.collections.MapsKt.plus(map, kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("mediaTimeValue", map.get("rtpTime")), kotlin.TuplesKt.to("mediaTimeScale", 48000), kotlin.TuplesKt.to("status", 0)}));
        }
        return null;
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public java.util.Map<java.lang.String, java.lang.Object> onDataStream(final com.shilapi.xcertplay.airplay.AirPlaySession session, java.util.Map<java.lang.String, ? extends java.lang.Object> stream) throws java.net.UnknownHostException {
        byte[] sharedSecret;
        java.lang.String strFpOpUnsignedPlistDecimal;
        java.net.InetAddress remoteAddress$shared;
        int iListen;
        java.lang.String hostAddress;
        java.util.Map<java.lang.String, java.lang.Object> mapFpVisualPayloadStream;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
        java.lang.Object obj = stream.get("clientTypeUUID");
        java.lang.String str = obj instanceof java.lang.String ? (java.lang.String) obj : null;
        if (str != null) {
            java.lang.String upperCase = str.toUpperCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (upperCase != null) {
                if (session.fpFetchVisualInAuto() && (mapFpVisualPayloadStream = fpVisualPayloadStream(session, upperCase, stream)) != null) {
                    return mapFpVisualPayloadStream;
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(upperCase, IAP_DATASTREAM_UUID) || (sharedSecret = session.getSharedSecret()) == null || (strFpOpUnsignedPlistDecimal = com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistDecimal(stream.get("seed"))) == null || (remoteAddress$shared = session.getRemoteAddress$shared()) == null) {
                    return null;
                }
                java.lang.String strFpOpUnsignedPlistDecimal2 = com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistDecimal(stream.get("streamConnectionID"));
                if (strFpOpUnsignedPlistDecimal2 == null) {
                    strFpOpUnsignedPlistDecimal2 = "none";
                }
                session.logDebug$shared("AirPlay iAP SETUP uuid=" + upperCase + " seed=" + strFpOpUnsignedPlistDecimal + " streamConnectionID=" + strFpOpUnsignedPlistDecimal2);
                com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE;
                java.lang.StringBuilder sb = new java.lang.StringBuilder("DataStream-Salt");
                sb.append(strFpOpUnsignedPlistDecimal);
                byte[] bytes = sb.toString().getBytes(kotlin.text.Charsets.US_ASCII);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bytes2 = DATASTREAM_OUTPUT_KEY.getBytes(kotlin.text.Charsets.US_ASCII);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                byte[] bArrFpOpHkdfSha512 = airPlayCrypto.fpOpHkdfSha512(sharedSecret, bytes, bytes2, 32);
                java.net.InetAddress localAddress = session.getLocalAddress();
                if (localAddress == null) {
                    java.net.InetAddress remoteAddress$shared2 = session.getRemoteAddress$shared();
                    if (remoteAddress$shared2 instanceof java.net.Inet6Address) {
                        localAddress = java.net.InetAddress.getByName("::");
                    } else {
                        localAddress = remoteAddress$shared2 instanceof java.net.Inet4Address ? java.net.InetAddress.getByName("0.0.0.0") : java.net.InetAddress.getByName("0.0.0.0");
                    }
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(localAddress);
                com.shilapi.xcertplay.airplay.IapTunnel iapTunnel = new com.shilapi.xcertplay.airplay.IapTunnel(bArrFpOpHkdfSha512, remoteAddress$shared, localAddress, session.getNetworkStack());
                com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream airPlayIapTunnelStream = new com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream(session, iapTunnel, null, 4, null);
                kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.BlockingDuplexByteStream, java.lang.Boolean> function1 = this.iapTunnelHandler;
                try {
                    if (function1 != null) {
                        iListen = airPlayIapTunnelStream.listen();
                        java.net.InetAddress localAddress2 = session.getLocalAddress();
                        if (localAddress2 == null || (hostAddress = localAddress2.getHostAddress()) == null) {
                            hostAddress = "wildcard";
                        }
                        session.logDebug$shared("AirPlay iAP tunnel listening address=" + hostAddress + " port=" + iListen);
                        fpReplaceQueuedIapTunnel(session, new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel(airPlayIapTunnelStream, function1));
                    } else {
                        iListen = iapTunnel.listen(new com.shilapi.xcertplay.airplay.IapTunnel.Listener() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$onDataStream$port$1
                            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
                            public void onDebug(java.lang.String str2) {
                                super.onDebug(str2);
                            }

                            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
                            public void onOpen(java.lang.String str2) {
                                super.onOpen(str2);
                            }

                            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
                            public void onIap(byte[] bytes3) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes3, "bytes");
                                this.this$0.sink.onIapMessage(bytes3);
                            }

                            @Override // com.shilapi.xcertplay.airplay.IapTunnel.Listener
                            public void onClosed(java.lang.Throwable cause) {
                                java.lang.String message;
                                if (cause == null || (message = cause.getMessage()) == null) {
                                    message = "peer EOF";
                                }
                                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "iAP tunnel ended reason=" + message);
                                session.close();
                            }
                        });
                    }
                    int i = iListen;
                    this.streams.put(new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey(session, 130, null, 4, null), function1 != null ? airPlayIapTunnelStream : iapTunnel);
                    java.util.LinkedHashMap linkedHashMapLinkedMapOf = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", 130), kotlin.TuplesKt.to("streamID", 1L), kotlin.TuplesKt.to("dataPort", java.lang.Integer.valueOf(i))});
                    java.lang.Object obj2 = stream.get("streamConnectionID");
                    if (obj2 != null) {
                        linkedHashMapLinkedMapOf.put("streamConnectionID", com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistInteger(obj2));
                    }
                    return linkedHashMapLinkedMapOf;
                } catch (java.lang.Throwable th) {
                    airPlayIapTunnelStream.close();
                    throw th;
                }
            }
        }
        return null;
    }

    private final java.util.Map<java.lang.String, java.lang.Object> fpVisualPayloadStream(final com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.String str, java.util.Map<java.lang.String, ? extends java.lang.Object> map) throws java.net.UnknownHostException {
        byte[] sharedSecret;
        java.lang.String strFpOpUnsignedPlistDecimal;
        java.net.InetAddress remoteAddress$shared;
        if (com.shilapi.xcertplay.airplay.VideoInCar.INSTANCE.fpFetchUuids().contains(str)) {
            java.lang.Object obj = map.get("controlType");
            java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
            if (number != null && number.intValue() == 1) {
                long j = this.nextRemoteControlStreamId;
                this.nextRemoteControlStreamId = 1 + j;
                airPlaySession.logTrace$shared("video remote-control stream accepted uuid=" + str + " streamID=" + j);
                return kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", 130), kotlin.TuplesKt.to("streamID", java.lang.Long.valueOf(j))});
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(str, com.shilapi.xcertplay.airplay.VideoInCar.SETTINGS_CHANNEL_UUID) || (sharedSecret = airPlaySession.getSharedSecret()) == null || (strFpOpUnsignedPlistDecimal = com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistDecimal(map.get("seed"))) == null || (remoteAddress$shared = airPlaySession.getRemoteAddress$shared()) == null) {
            return null;
        }
        com.shilapi.xcertplay.airplay.VideoSettingsChannel videoSettingsChannel = new com.shilapi.xcertplay.airplay.VideoSettingsChannel(videoDataStream$key(sharedSecret, strFpOpUnsignedPlistDecimal, DATASTREAM_OUTPUT_KEY), videoDataStream$key(sharedSecret, strFpOpUnsignedPlistDecimal, DATASTREAM_INPUT_KEY), remoteAddress$shared, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.CarPlayMediaEngine$$ExternalSyntheticLambda11
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.airplay.CarPlayMediaEngine.videoDataStream$lambda$42(airPlaySession, (java.lang.String) obj2);
            }
        });
        java.net.InetAddress localAddress = airPlaySession.getLocalAddress();
        if (localAddress == null) {
            localAddress = java.net.InetAddress.getByName("::");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(localAddress);
        int iListen = videoSettingsChannel.listen(localAddress, airPlaySession.getNetworkStack());
        com.shilapi.xcertplay.airplay.VideoSettingsChannel videoSettingsChannelPut = this.videoSettingsChannels.put(airPlaySession, videoSettingsChannel);
        if (videoSettingsChannelPut != null) {
            videoSettingsChannelPut.close();
        }
        airPlaySession.logTrace$shared("video settings stream listening port=" + iListen);
        java.util.LinkedHashMap linkedHashMapLinkedMapOf = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", 130), kotlin.TuplesKt.to("streamID", java.lang.Long.valueOf(VIDEO_SETTINGS_STREAM_ID)), kotlin.TuplesKt.to("dataPort", java.lang.Integer.valueOf(iListen))});
        java.lang.Object obj2 = map.get("streamConnectionID");
        if (obj2 != null) {
            linkedHashMapLinkedMapOf.put("streamConnectionID", com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistInteger(obj2));
        }
        return linkedHashMapLinkedMapOf;
    }

    private static final byte[] videoDataStream$key(byte[] bArr, java.lang.String str, java.lang.String str2) {
        com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE;
        byte[] bytes = ("DataStream-Salt" + str).getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bytes2 = str2.getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return airPlayCrypto.fpOpHkdfSha512(bArr, bytes, bytes2, 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit videoDataStream$lambda$42(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        airPlaySession.logDebug$shared(str);
        return kotlin.Unit.INSTANCE;
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public void onSetupResponseSent(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        boolean zBooleanValue;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel pendingIapTunnelRemove = this.pendingIapTunnels.remove(session);
        if (pendingIapTunnelRemove == null) {
            return;
        }
        try {
            zBooleanValue = ((java.lang.Boolean) pendingIapTunnelRemove.getHandler().invoke(pendingIapTunnelRemove.getBridge())).booleanValue();
        } catch (java.lang.Throwable th) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "iAP tunnel relay attachment failed", th);
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            return;
        }
        com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "iAP tunnel relay attachment was rejected after SETUP");
        pendingIapTunnelRemove.getBridge().close();
        session.close();
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public java.util.Map<java.lang.String, java.lang.Object> onFeedback(com.shilapi.xcertplay.airplay.AirPlaySession session) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        java.util.Set<java.util.Map.Entry<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta>> setEntrySet = this.audioMeta.entrySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : setEntrySet) {
            if (((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) ((java.util.Map.Entry) obj).getKey()).getSession() == session) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        java.util.Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta) ((java.util.Map.Entry) it.next()).getValue());
        }
        java.util.ArrayList arrayList4 = arrayList3;
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream bufferedStream = this.bufferedStreams.get(session);
        java.util.Map<java.lang.String, java.lang.Object> mapFeedback = null;
        if (arrayList4.isEmpty() && bufferedStream == null) {
            return null;
        }
        java.util.ArrayList<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta> arrayList5 = arrayList4;
        java.util.ArrayList arrayList6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
        for (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMeta : arrayList5) {
            int rtpClockRate = audioMeta.getFormat().getRtpClockRate();
            java.util.LinkedHashMap linkedHashMapLinkedMapOf = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", java.lang.Integer.valueOf(audioMeta.getType())), kotlin.TuplesKt.to("sampleRate", java.lang.Integer.valueOf(rtpClockRate))});
            java.lang.Integer numFpFetchInitialSample = audioMeta.fpFetchInitialSample();
            java.lang.Long lFpFetchOriginNs = audioMeta.fpFetchOriginNs();
            if (numFpFetchInitialSample != null && lFpFetchOriginNs != null) {
                long jNanoTime = java.lang.System.nanoTime();
                long jIntValue = 4294967295L & ((((long) numFpFetchInitialSample.intValue()) & 4294967295L) + java.lang.Math.round(java.lang.Math.max(0.0d, ((jNanoTime - lFpFetchOriginNs.longValue()) / 1.0E9d) - (((double) audioMeta.fpFetchPlayoutLatencyMs()) / 1000.0d)) * ((double) rtpClockRate)));
                java.util.LinkedHashMap linkedHashMap = linkedHashMapLinkedMapOf;
                java.lang.Object objFpFetchConnUid = audioMeta.fpFetchConnUid();
                if (objFpFetchConnUid == null) {
                    objFpFetchConnUid = 0L;
                }
                linkedHashMap.put("streamConnectionID", com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistInteger(objFpFetchConnUid));
                linkedHashMap.put("timestamp", session.fpOpSyncedNtp());
                linkedHashMap.put("timestampRawNs", java.lang.Long.valueOf(jNanoTime));
                linkedHashMap.put("sampleTime", java.lang.Long.valueOf(jIntValue));
                java.lang.String strFpOpOnFeedback = audioMeta.getPosition().fpOpOnFeedback(audioMeta.getType(), linkedHashMapLinkedMapOf.get("streamConnectionID"), jIntValue, jNanoTime);
                if (strFpOpOnFeedback != null) {
                    session.logDebug$shared(strFpOpOnFeedback);
                }
            }
            arrayList6.add(linkedHashMapLinkedMapOf);
        }
        java.util.ArrayList arrayList7 = arrayList6;
        if (bufferedStream != null) {
            long jNanoTime2 = java.lang.System.nanoTime();
            if (jNanoTime2 - bufferedStream.getLastFeedbackLogNs() >= com.shilapi.xcertplay.airplay.CarPlaySpeechState.SIRI_REQUEST_NANOS) {
                bufferedStream.fpAssignFinalFeedbackTraceNs(jNanoTime2);
                session.logDebug$shared("Audio: feedback type=103 " + bufferedStream.getStream().feedbackDiagnosticSummary$shared());
            }
            mapFeedback = bufferedStream.getStream().feedback(session.fpOpSyncedNtp(), bufferedStream.getConnectionId());
        }
        return kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("streams", kotlin.collections.CollectionsKt.plus(arrayList7, kotlin.collections.CollectionsKt.listOfNotNull(mapFeedback)))});
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public void onTeardown(com.shilapi.xcertplay.airplay.AirPlaySession session, int type) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        if (type == 130) {
            fpPurgeQueuedIapTunnel(session);
        }
        if (type == 103) {
            fpOpRetireBuffered(session);
            return;
        }
        java.util.Set<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> setKeySet = this.streams.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        java.util.ArrayList<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : setKeySet) {
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey = (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) obj;
            if (streamKey.getSession() == session && streamKey.getType() == type) {
                arrayList.add(obj);
            }
        }
        for (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey2 : arrayList) {
            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId = new com.shilapi.xcertplay.airplay.AudioStreamId(streamKey2.getType(), streamKey2.getAudioType());
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMetaRemove = this.audioMeta.remove(streamKey2);
            if (audioMetaRemove != null) {
                audioMetaRemove.fpOpRetire();
            }
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophoneRemove = this.pendingMicrophone.remove(streamKey2);
            if (pendingMicrophoneRemove != null) {
                pendingMicrophoneRemove.getActive().set(false);
                this.sink.onMicrophoneStopped(audioStreamId);
            }
            com.shilapi.xcertplay.airplay.AudioPacketCapture audioPacketCaptureRemove = this.audioCaptures.remove(streamKey2);
            if (audioPacketCaptureRemove != null) {
                audioPacketCaptureRemove.close();
            }
            java.io.Closeable closeableRemove = this.streams.remove(streamKey2);
            if (closeableRemove != null) {
                closeableRemove.close();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(streamKey2.getAudioType(), "speechrecognition")) {
                this.sink.onAssistantAudioFinished(audioStreamId);
            } else {
                this.sink.onAudioStopped(audioStreamId);
            }
        }
        if (fpVerifySurfaceStreamKind(type)) {
            this.sink.onScreenStreamActive(type, false);
        }
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public void onAudioDuck(com.shilapi.xcertplay.airplay.AirPlaySession session, boolean ducked) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        if (ducked) {
            this.duckingSession.set(session);
            this.sink.onAudioDuck(true);
        } else if (com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(this.duckingSession, session, null) || this.duckingSession.get() == null) {
            this.sink.onAudioDuck(false);
        }
    }

    @Override // com.shilapi.xcertplay.airplay.AirPlayMediaHandler
    public void onSessionClosed(com.shilapi.xcertplay.airplay.AirPlaySession session) throws java.io.IOException {
        java.util.concurrent.atomic.AtomicBoolean active;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
        if (com.shilapi.xcertplay.AudioChannelPreview$$ExternalSyntheticBackportWithForwarding0.m(this.duckingSession, session, null)) {
            this.sink.onAudioDuck(false);
        }
        fpPurgeQueuedIapTunnel(session);
        fpOpRetireBuffered(session);
        com.shilapi.xcertplay.airplay.VideoSettingsChannel videoSettingsChannelRemove = this.videoSettingsChannels.remove(session);
        if (videoSettingsChannelRemove != null) {
            videoSettingsChannelRemove.close();
        }
        java.util.Set<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> setKeySet = this.streams.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : setKeySet) {
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey = (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) obj;
            if (streamKey.getSession() == session && streamKey.getType() != 103) {
                arrayList.add(obj);
            }
        }
        java.util.ArrayList<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        for (java.lang.Object obj2 : arrayList2) {
            if (fpVerifySurfaceStreamKind(((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) obj2).getType())) {
                arrayList3.add(obj2);
            }
        }
        java.util.Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            this.sink.onScreenStreamActive(((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) it.next()).getType(), false);
        }
        for (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey2 : arrayList2) {
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMetaRemove = this.audioMeta.remove(streamKey2);
            if (audioMetaRemove != null) {
                audioMetaRemove.fpOpRetire();
            }
            com.shilapi.xcertplay.airplay.AudioPacketCapture audioPacketCaptureRemove = this.audioCaptures.remove(streamKey2);
            if (audioPacketCaptureRemove != null) {
                audioPacketCaptureRemove.close();
            }
            java.io.Closeable closeableRemove = this.streams.remove(streamKey2);
            if (closeableRemove != null) {
                closeableRemove.close();
            }
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophoneRemove = this.pendingMicrophone.remove(streamKey2);
            if (pendingMicrophoneRemove != null && (active = pendingMicrophoneRemove.getActive()) != null) {
                active.set(false);
            }
            if (!fpVerifySurfaceStreamKind(streamKey2.getType()) && streamKey2.getType() != 130) {
                java.util.Set<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> setKeySet2 = this.streams.keySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                java.util.Set<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> set = setKeySet2;
                if (!(set instanceof java.util.Collection) || !set.isEmpty()) {
                    java.util.Iterator<T> it2 = set.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey3 = (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) it2.next();
                            if (streamKey3.getSession() == session || streamKey3.getType() != streamKey2.getType() || !kotlin.jvm.internal.Intrinsics.areEqual(streamKey3.getAudioType(), streamKey2.getAudioType())) {
                            }
                        }
                    }
                }
                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId = new com.shilapi.xcertplay.airplay.AudioStreamId(streamKey2.getType(), streamKey2.getAudioType());
                if (pendingMicrophoneRemove != null) {
                    this.sink.onMicrophoneStopped(audioStreamId);
                }
                if (streamKey2.getAudioType().length() > 0) {
                    this.sink.onAudioStopped(audioStreamId);
                }
            }
        }
        java.util.Set<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> setKeySet3 = this.audioMeta.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
        java.util.ArrayList arrayList4 = new java.util.ArrayList();
        for (java.lang.Object obj3 : setKeySet3) {
            if (((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) obj3).getSession() == session) {
                arrayList4.add(obj3);
            }
        }
        java.util.Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.AudioMeta audioMetaRemove2 = this.audioMeta.remove((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) it3.next());
            if (audioMetaRemove2 != null) {
                audioMetaRemove2.fpOpRetire();
            }
        }
        java.util.Set<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> setKeySet4 = this.pendingMicrophone.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet4, "<get-keys>(...)");
        java.util.ArrayList<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> arrayList5 = new java.util.ArrayList();
        for (java.lang.Object obj4 : setKeySet4) {
            if (((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) obj4).getSession() == session) {
                arrayList5.add(obj4);
            }
        }
        for (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey4 : arrayList5) {
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingMicrophone pendingMicrophoneRemove2 = this.pendingMicrophone.remove(streamKey4);
            if (pendingMicrophoneRemove2 != null) {
                pendingMicrophoneRemove2.getActive().set(false);
                java.util.Set<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> setKeySet5 = this.streams.keySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet5, "<get-keys>(...)");
                java.util.Set<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> set2 = setKeySet5;
                if (!(set2 instanceof java.util.Collection) || !set2.isEmpty()) {
                    java.util.Iterator<T> it4 = set2.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey streamKey5 = (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) it4.next();
                            if (streamKey5.getSession() != session && streamKey5.getType() == streamKey4.getType() && kotlin.jvm.internal.Intrinsics.areEqual(streamKey5.getAudioType(), streamKey4.getAudioType())) {
                                break;
                            }
                        }
                    }
                }
                this.sink.onMicrophoneStopped(new com.shilapi.xcertplay.airplay.AudioStreamId(streamKey4.getType(), streamKey4.getAudioType()));
                break;
            }
        }
        java.util.Set<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey> setKeySet6 = this.audioCaptures.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet6, "<get-keys>(...)");
        java.util.ArrayList arrayList6 = new java.util.ArrayList();
        for (java.lang.Object obj5 : setKeySet6) {
            if (((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) obj5).getSession() == session) {
                arrayList6.add(obj5);
            }
        }
        java.util.Iterator it5 = arrayList6.iterator();
        while (it5.hasNext()) {
            com.shilapi.xcertplay.airplay.AudioPacketCapture audioPacketCaptureRemove2 = this.audioCaptures.remove((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey) it5.next());
            if (audioPacketCaptureRemove2 != null) {
                audioPacketCaptureRemove2.close();
            }
        }
    }

    private final com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream fpUnmountBufferedLocked(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream bufferedStreamRemove = this.bufferedStreams.remove(airPlaySession);
        if (bufferedStreamRemove != null) {
            this.streams.remove(new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.StreamKey(airPlaySession, 103, "media"), bufferedStreamRemove.getStream());
        }
        if (this.bufferedOwner == airPlaySession) {
            this.bufferedOwner = null;
        }
        return bufferedStreamRemove;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    private final void fpOpRetireBuffered(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream candidate;
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedStream bufferedStreamFpUnmountBufferedLocked;
        com.shilapi.xcertplay.airplay.BufferedAudioStream stream;
        com.shilapi.xcertplay.airplay.BufferedAudioStream stream2;
        com.shilapi.xcertplay.airplay.BufferedAudioStream stream3;
        kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        synchronized (this.bufferedOwnershipLock) {
            com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedTransition bufferedTransition = this.bufferedTransition;
            if (bufferedTransition == null) {
                candidate = null;
            } else {
                if (bufferedTransition.getSession() != airPlaySession) {
                    bufferedTransition = null;
                }
                if (bufferedTransition != null) {
                    bufferedTransition.setCancelled(true);
                    candidate = bufferedTransition.getCandidate();
                } else {
                    candidate = null;
                }
            }
            bufferedStreamFpUnmountBufferedLocked = fpUnmountBufferedLocked(airPlaySession);
            if (bufferedStreamFpUnmountBufferedLocked != null && this.bufferedTransition == null) {
                com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedTransition bufferedTransition2 = new com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedTransition(airPlaySession, null);
                bufferedTransition2.fpAssignRetiring(bufferedStreamFpUnmountBufferedLocked);
                objectRef.element = bufferedTransition2;
                this.bufferedTransition = (com.shilapi.xcertplay.airplay.CarPlayMediaEngine.BufferedTransition) objectRef.element;
            }
        }
        if (candidate != null) {
            try {
                com.shilapi.xcertplay.airplay.BufferedAudioStream stream4 = candidate.getStream();
                if (stream4 != null) {
                    stream4.close();
                }
            } catch (java.lang.Throwable th) {
                synchronized (this.bufferedOwnershipLock) {
                    if (objectRef.element != null && this.bufferedTransition == objectRef.element && bufferedStreamFpUnmountBufferedLocked != null && (stream = bufferedStreamFpUnmountBufferedLocked.getStream()) != null && stream.getOutputCleanupComplete()) {
                        this.bufferedTransition = null;
                    }
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    throw th;
                }
            }
        }
        if (bufferedStreamFpUnmountBufferedLocked != null && (stream3 = bufferedStreamFpUnmountBufferedLocked.getStream()) != null) {
            stream3.close();
        }
        synchronized (this.bufferedOwnershipLock) {
            if (objectRef.element != null && this.bufferedTransition == objectRef.element && bufferedStreamFpUnmountBufferedLocked != null && (stream2 = bufferedStreamFpUnmountBufferedLocked.getStream()) != null && stream2.getOutputCleanupComplete()) {
                this.bufferedTransition = null;
            }
            kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
        }
    }

    private final void fpReplaceQueuedIapTunnel(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel pendingIapTunnel) {
        com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream bridge;
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel pendingIapTunnelPut = this.pendingIapTunnels.put(airPlaySession, pendingIapTunnel);
        if (pendingIapTunnelPut == null || (bridge = pendingIapTunnelPut.getBridge()) == null) {
            return;
        }
        bridge.close();
    }

    static /* synthetic */ void clearPendingIapTunnel$default(com.shilapi.xcertplay.airplay.CarPlayMediaEngine carPlayMediaEngine, com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            airPlaySession = null;
        }
        carPlayMediaEngine.fpPurgeQueuedIapTunnel(airPlaySession);
    }

    private final void fpPurgeQueuedIapTunnel(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession) {
        com.shilapi.xcertplay.airplay.AirPlayIapTunnelStream bridge;
        if (airPlaySession == null) {
            java.util.Collection<com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel> collectionValues = this.pendingIapTunnels.values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            java.util.List list = kotlin.collections.CollectionsKt.toList(collectionValues);
            this.pendingIapTunnels.clear();
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                ((com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel) it.next()).getBridge().close();
            }
            return;
        }
        com.shilapi.xcertplay.airplay.CarPlayMediaEngine.PendingIapTunnel pendingIapTunnelRemove = this.pendingIapTunnels.remove(airPlaySession);
        if (pendingIapTunnelRemove == null || (bridge = pendingIapTunnelRemove.getBridge()) == null) {
            return;
        }
        bridge.close();
    }

    private final byte[] fpOutTok(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        return fpPayloadStreamTok(airPlaySession, map, DATASTREAM_OUTPUT_KEY);
    }

    private final com.shilapi.xcertplay.airplay.MicrophoneConfig fpCaptureSpec(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, java.util.Map<java.lang.String, ? extends java.lang.Object> map, com.shilapi.xcertplay.airplay.AudioFormat audioFormat) {
        int iFpPcmSliceMs;
        int i2;
        int i3;
        if (i != 100 || !INSTANCE.fpWantsCapture(audioFormat.getAudioType(), map)) {
            return null;
        }
        if (!this.microphoneEnabled) {
            return microphoneConfig$unavailable(airPlaySession, i, audioFormat, com.shilapi.xcertplay.MapEmbedService.ERROR_DISABLED);
        }
        java.lang.Object obj = map.get("dataPort");
        java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
        if (number == null) {
            return microphoneConfig$unavailable(airPlaySession, i, audioFormat, "missing-input-port");
        }
        int iIntValue = number.intValue();
        if (1 > iIntValue || iIntValue >= 65536) {
            return microphoneConfig$unavailable(airPlaySession, i, audioFormat, "invalid-input-port");
        }
        java.net.InetAddress remoteAddress$shared = airPlaySession.getRemoteAddress$shared();
        if (remoteAddress$shared == null) {
            return microphoneConfig$unavailable(airPlaySession, i, audioFormat, "missing-peer");
        }
        byte[] bArrFpPayloadStreamTok = fpPayloadStreamTok(airPlaySession, map, DATASTREAM_INPUT_KEY);
        if (bArrFpPayloadStreamTok == null) {
            return microphoneConfig$unavailable(airPlaySession, i, audioFormat, "missing-input-key");
        }
        java.lang.Object obj2 = map.get("audioFormat");
        java.lang.Number number2 = obj2 instanceof java.lang.Number ? (java.lang.Number) obj2 : null;
        long jLongValue = number2 != null ? number2.longValue() : 0L;
        java.lang.Object obj3 = map.get("framesPerPacket");
        java.lang.Number number3 = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
        int iIntValue2 = number3 != null ? number3.intValue() : 0;
        if (audioFormat.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.OPUS) {
            i2 = 20;
            remoteAddress$shared = remoteAddress$shared;
        } else {
            if (iIntValue2 > 0) {
                iFpPcmSliceMs = kotlin.ranges.RangesKt.coerceIn((int) java.lang.Math.round((((double) iIntValue2) * 1000.0d) / ((double) audioFormat.getSampleRate())), 5, 60);
            } else {
                iFpPcmSliceMs = com.shilapi.xcertplay.airplay.MicrophoneConfig.INSTANCE.fpPcmSliceMs(audioFormat.getSampleRate(), audioFormat.getChannels());
            }
            i2 = iFpPcmSliceMs;
        }
        if ((OPUS_48K & jLongValue) != 0) {
            i3 = 96000;
        } else {
            i3 = (OPUS_24K & jLongValue) != 0 ? 64000 : 48000;
        }
        return new com.shilapi.xcertplay.airplay.MicrophoneConfig(audioFormat.getAudioType(), audioFormat.getSampleRate(), audioFormat.getChannels(), i, i2, remoteAddress$shared, iIntValue, bArrFpPayloadStreamTok, audioFormat.getCodec(), audioFormat.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.OPUS ? java.lang.Integer.valueOf(i3) : null, com.shilapi.xcertplay.airplay.MicrophoneConfig.INSTANCE.fpOpusClockFreq(jLongValue), airPlaySession.getNetworkStack());
    }

    private static final com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig$unavailable(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, int i, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, java.lang.String str) {
        airPlaySession.logDebug$shared("Audio: microphone unavailable reason=" + str + " type=" + i + " audioType=" + audioFormat.getAudioType());
        return null;
    }

    private final byte[] fpPayloadStreamTok(com.shilapi.xcertplay.airplay.AirPlaySession airPlaySession, java.util.Map<java.lang.String, ? extends java.lang.Object> map, java.lang.String str) {
        java.lang.String strFpOpUnsignedPlistDecimal;
        byte[] sharedSecret = airPlaySession.getSharedSecret();
        if (sharedSecret == null || (strFpOpUnsignedPlistDecimal = com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistDecimal(map.get("streamConnectionID"))) == null) {
            return null;
        }
        com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE;
        byte[] bytes = ("DataStream-Salt" + strFpOpUnsignedPlistDecimal).getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bytes2 = str.getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return airPlayCrypto.fpOpHkdfSha512(sharedSecret, bytes, bytes2, 32);
    }

    /* JADX INFO: compiled from: CarPlayMediaEngine.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tR\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/airplay/CarPlayMediaEngine$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "wantsMicrophone", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "audioType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TAG", "MICROPHONE_SCHEDULER_IDLE_SECONDS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "STREAM_TYPE_MAIN_SCREEN", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "STREAM_TYPE_ALT_SCREEN", "STREAM_TYPE_MAIN_AUDIO", "STREAM_TYPE_DATA", "DATASTREAM_OUTPUT_KEY", "DATASTREAM_INPUT_KEY", "IAP_DATASTREAM_UUID", "VIDEO_SETTINGS_STREAM_ID", "FIRST_REMOTE_CONTROL_STREAM_ID", "OPUS_24K", "OPUS_48K", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:38:0x0073 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:39:0x0074 A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
        
            r4 = r5.get("input");
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002e, code lost:
        
            if ((r4 instanceof java.lang.Boolean) == false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        
            return ((java.lang.Boolean) r4).booleanValue();
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        
            if ((r4 instanceof java.lang.Number) == false) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
        
            if (((java.lang.Number) r4).intValue() == 0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
        
            r4 = r5.get("dataPort");
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
        
            if ((r4 instanceof java.lang.Number) == false) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
        
            r4 = (java.lang.Number) r4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
        
            r4 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
        
            if (r4 == null) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
        
            r4 = r4.intValue();
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
        
            if (1 > r4) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
        
            if (r4 >= 65536) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x005f, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:
        
            if (r4.equals("compatibility") == false) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
        
            if (r4.equals("default") == false) goto L39;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean fpWantsCapture(java.lang.String r4, java.util.Map<java.lang.String, ? extends java.lang.Object> r5) {
            /*
                r3 = this;
                java.lang.String r0 = "audioType"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.lang.String r0 = "stream"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                int r0 = r4.hashCode()
                r1 = 1
                r2 = 0
                switch(r0) {
                    case -213420651: goto L6a;
                    case 783201304: goto L61;
                    case 1544803905: goto L1d;
                    case 2009974128: goto L14;
                    default: goto L13;
                }
            L13:
                goto L74
            L14:
                java.lang.String r0 = "compatibility"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L26
                goto L74
            L1d:
                java.lang.String r0 = "default"
                boolean r4 = r4.equals(r0)
                if (r4 != 0) goto L26
                goto L74
            L26:
                java.lang.String r4 = "input"
                java.lang.Object r4 = r5.get(r4)
                boolean r0 = r4 instanceof java.lang.Boolean
                if (r0 == 0) goto L37
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                return r4
            L37:
                boolean r0 = r4 instanceof java.lang.Number
                if (r0 == 0) goto L45
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                if (r4 == 0) goto L44
                return r1
            L44:
                return r2
            L45:
                java.lang.String r4 = "dataPort"
                java.lang.Object r4 = r5.get(r4)
                boolean r5 = r4 instanceof java.lang.Number
                if (r5 == 0) goto L52
                java.lang.Number r4 = (java.lang.Number) r4
                goto L53
            L52:
                r4 = 0
            L53:
                if (r4 == 0) goto L60
                int r4 = r4.intValue()
                if (r1 > r4) goto L60
                r5 = 65536(0x10000, float:9.1835E-41)
                if (r4 >= r5) goto L60
                return r1
            L60:
                return r2
            L61:
                java.lang.String r5 = "telephony"
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L73
                goto L74
            L6a:
                java.lang.String r5 = "speechrecognition"
                boolean r4 = r4.equals(r5)
                if (r4 != 0) goto L73
                goto L74
            L73:
                return r1
            L74:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.airplay.CarPlayMediaEngine.Companion.fpWantsCapture(java.lang.String, java.util.Map):boolean");
        }
    }
}
