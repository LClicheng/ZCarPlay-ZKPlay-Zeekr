package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: BufferedAudioStream.kt */
@kotlin.Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b \b\u0000\u0018\u0000 \u0089\u00012\u00020\u0001:\u0006\u0087\u0001\u0088\u0001\u0089\u0001B«\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010;\u001a\u00020\u000e2\u0006\u0010<\u001a\u000207H\u0002J\r\u0010\\\u001a\u00020\u000bH\u0000¢\u0006\u0002\b]J\u0010\u0010^\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020`H\u0002J\u0006\u0010c\u001a\u00020\u000bJ\b\u0010d\u001a\u00020\u000bH\u0002J\n\u0010e\u001a\u0004\u0018\u000102H\u0002J\b\u0010f\u001a\u00020\u000bH\u0002J\b\u0010g\u001a\u00020\u000eH\u0002JA\u0010h\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010j\u0018\u00010i2\b\u0010k\u001a\u0004\u0018\u00010\u000e2\u0006\u0010l\u001a\u00020\u00162\u0006\u0010m\u001a\u00020P2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010R¢\u0006\u0002\u0010oJ\u0016\u0010p\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010j\u0018\u00010iJ\u0015\u0010q\u001a\u00020\u000b2\b\u0010r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010sJ\u001c\u0010t\u001a\u00020\u000b2\u0014\u0010u\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010j0iJ&\u0010v\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010j0i2\u0006\u0010m\u001a\u00020P2\b\u0010w\u001a\u0004\u0018\u00010jJ\r\u0010x\u001a\u00020\nH\u0000¢\u0006\u0002\byJ\u000f\u0010z\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0002\u0010{J\u0018\u0010|\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010j\u0018\u00010iH\u0002J\u0018\u0010}\u001a\u00020)2\u0006\u0010~\u001a\u00020\u000e2\u0006\u0010\u007f\u001a\u00020\u000eH\u0002J\u0012\u0010\u0080\u0001\u001a\u00020\u000b2\u0007\u0010\u0081\u0001\u001a\u00020\u000eH\u0002J\u0012\u0010\u0082\u0001\u001a\u00020\u000b2\u0007\u0010\u0081\u0001\u001a\u00020\u000eH\u0002J\t\u0010\u0083\u0001\u001a\u00020\u000bH\u0002J\t\u0010\u0084\u0001\u001a\u00020\u000bH\u0002J\t\u0010\u0085\u0001\u001a\u00020\u000bH\u0002J\t\u0010\u0086\u0001\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010+\u001a\u00020)2\u0006\u0010*\u001a\u00020)@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020706X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u000e09j\b\u0012\u0004\u0012\u00020\u000e`:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020706X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010D\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010ER\u000e\u0010F\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010K\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0004\n\u0002\u0010LR\u0012\u0010M\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010ER\u0012\u0010N\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010ER\u0010\u0010O\u001a\u0004\u0018\u00010PX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Q\u001a\u0004\u0018\u00010RX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010T\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010ER\u000e\u0010U\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010Z\u001a\u00020)8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b[\u0010-R\u0011\u0010a\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\bb\u0010\"¨\u0006\u008a\u0001"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAudioStream;", "Ljava/io/Closeable;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "sink", "Lcom/shilapi/xcertplay/airplay/MediaSink;", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "nanoTime", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE, "expectedPeer", "Ljava/net/InetAddress;", "enhanced", "Lcom/shilapi/xcertplay/airplay/EnhancedAudioReceiver;", "allowedAacIndices", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "probe", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream;", "probeIndex", "bufferCapacityBytes", "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "<init>", "([BLcom/shilapi/xcertplay/airplay/AudioFormat;Lcom/shilapi/xcertplay/airplay/MediaSink;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/net/InetAddress;Lcom/shilapi/xcertplay/airplay/EnhancedAudioReceiver;Ljava/util/Set;Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream;IILcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;)V", "getEnhanced$shared", "()Lcom/shilapi/xcertplay/airplay/EnhancedAudioReceiver;", "getBufferCapacityBytes$shared", "()I", "id", "Lcom/shilapi/xcertplay/airplay/AudioStreamId;", "closed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "started", "cleanupStarted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "outputCleanupComplete", "getOutputCleanupComplete$shared", "()Z", "server", "Ljava/net/ServerSocket;", "boundPort", "client", "Ljava/net/Socket;", "lock", "Ljava/lang/Object;", "queue", "Ljava/util/ArrayDeque;", "Lcom/shilapi/xcertplay/airplay/BufferedAudioStream$Frame;", "enhancedKeys", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "frameKey", "frame", "fed", "queuedBytes", "bufferedSamples", "rate", "playingAnnounced", "drainedAnnounced", "flushedWhilePlaying", "emptySinceNs", "Ljava/lang/Long;", "rateOnePending", "rateTransitionPending", "currentFormat", "legacyFormat", "pacedFillFloorMillis", "discardedSequenceUntil", "Ljava/lang/Integer;", "flushUntil", "anchorRtp", "anchorNtp", "Ljava/math/BigInteger;", "anchorOverride", "Lcom/shilapi/xcertplay/airplay/BufferedAudioStream$RequestedAnchor;", "anchorStartNs", "feedStartTimestamp", "feedStartNs", "fedSamples", "outputGeneration", "framingPending", "legacyDetected", "usesEnhancedTransport", "getUsesEnhancedTransport$shared", "detectFramingBeforePlayback", "detectFramingBeforePlayback$shared", "resolveFraming", "input", "Ljava/io/DataInputStream;", "port", "getPort", "start", "receive", "acceptPeer", "feed", "leadMillisLocked", "setRate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rtpTime", "newRate", "nowNtp", "requestedAnchor", "(Ljava/lang/Long;ILjava/math/BigInteger;Lcom/shilapi/xcertplay/airplay/BufferedAudioStream$RequestedAnchor;)Ljava/util/Map;", "anchor", "flush", "untilTimestamp", "(Ljava/lang/Long;)V", "flushEnhanced", "body", "feedback", "connectionId", "feedbackDiagnosticSummary", "feedbackDiagnosticSummary$shared", "positionLocked", "()Ljava/lang/Long;", "anchorLocked", "isStaleTimestampLocked", "frameTimestamp", "cutoff", "removeQueuedBeforeLocked", "timestamp", "dropBeforeLocked", "retireFedLocked", "restoreFedLocked", "restartOutputLocked", "close", "Frame", "RequestedAnchor", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BufferedAudioStream implements java.io.Closeable {
    private static final long AAC_SAMPLES_PER_FRAME = 1024;
    public static final int AUDIO_BUFFER_BYTES = 8388608;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.BufferedAudioStream.Companion INSTANCE = new com.shilapi.xcertplay.airplay.BufferedAudioStream.Companion(null);
    public static final long DRAIN_GRACE_NS = 300000000;
    private static final long FEED_POLL_MILLIS = 20;
    private static final long FILL_RATE_MULTIPLE = 4;
    public static final long LEAD_MILLIS = 1000;
    private static final int LENGTH_BYTES = 2;
    private static final long MAX_BUFFER_MILLIS = 120000;
    private static final int MAX_BUFFER_PACKETS = 8192;
    private static final int NONCE_BYTES = 8;
    private static final long NTP_UNIX_OFFSET = 2208988800L;
    private static final long PACED_FILL_FLOOR_MILLIS = 15000;
    private static final long PCM_PACED_FILL_FLOOR_MILLIS = 2000;
    private static final int RTP_HEADER = 12;
    public static final long START_LATENCY_MILLIS = 240;
    private static final long STATS_WINDOW_NS = 10000000000L;
    public static final int STREAM_TYPE = 103;
    private static final java.lang.String TAG = "xcertplay-usb";
    private static final int TAG_BYTES = 16;
    private static final long U32 = 4294967295L;
    private final java.util.Set<java.lang.Integer> allowedAacIndices;
    private java.math.BigInteger anchorNtp;
    private com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor anchorOverride;
    private java.lang.Long anchorRtp;
    private long anchorStartNs;
    private final int boundPort;
    private final int bufferCapacityBytes;
    private long bufferedSamples;
    private boolean cleanupStarted;
    private volatile java.net.Socket client;
    private final java.util.concurrent.atomic.AtomicBoolean closed;
    private com.shilapi.xcertplay.airplay.AudioFormat currentFormat;
    private java.lang.Integer discardedSequenceUntil;
    private boolean drainedAnnounced;
    private java.lang.Long emptySinceNs;
    private final com.shilapi.xcertplay.airplay.EnhancedAudioReceiver enhanced;
    private final java.util.HashSet<java.lang.Long> enhancedKeys;
    private final java.net.InetAddress expectedPeer;
    private final java.util.ArrayDeque<com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame> fed;
    private long fedSamples;
    private long feedStartNs;
    private java.lang.Long feedStartTimestamp;
    private java.lang.Long flushUntil;
    private boolean flushedWhilePlaying;
    private final com.shilapi.xcertplay.airplay.AudioFormat format;
    private volatile boolean framingPending;
    private final com.shilapi.xcertplay.airplay.AudioStreamId id;
    private final byte[] key;
    private volatile boolean legacyDetected;
    private com.shilapi.xcertplay.airplay.AudioFormat legacyFormat;
    private final java.lang.Object lock;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> log;
    private final kotlin.jvm.functions.Function0<java.lang.Long> nanoTime;
    private volatile boolean outputCleanupComplete;
    private long outputGeneration;
    private final long pacedFillFloorMillis;
    private final kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> pause;
    private boolean playingAnnounced;
    private final com.shilapi.xcertplay.airplay.MediaFormatProbeStream probe;
    private final int probeIndex;
    private final java.util.ArrayDeque<com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame> queue;
    private long queuedBytes;
    private int rate;
    private boolean rateOnePending;
    private boolean rateTransitionPending;
    private final java.net.ServerSocket server;
    private final com.shilapi.xcertplay.airplay.MediaSink sink;
    private final java.util.concurrent.atomic.AtomicBoolean started;

    /* JADX WARN: Multi-variable type inference failed */
    public BufferedAudioStream(byte[] bArr, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, com.shilapi.xcertplay.airplay.MediaSink mediaSink, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function0<java.lang.Long> function0, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> function2, java.net.InetAddress inetAddress, com.shilapi.xcertplay.airplay.EnhancedAudioReceiver enhancedAudioReceiver, java.util.Set<java.lang.Integer> set, com.shilapi.xcertplay.airplay.MediaFormatProbeStream mediaFormatProbeStream, int i, int i2, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioFormat, "format");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediaSink, "sink");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "log");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "nanoTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "expectedPeer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "allowedAacIndices");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayNetworkStack, "networkStack");
        this.key = bArr;
        this.format = audioFormat;
        this.sink = mediaSink;
        this.log = function1;
        this.nanoTime = function0;
        this.pause = function2;
        this.expectedPeer = inetAddress;
        this.enhanced = enhancedAudioReceiver;
        this.allowedAacIndices = set;
        this.probe = mediaFormatProbeStream;
        this.probeIndex = i;
        this.bufferCapacityBytes = i2;
        if (8388608 > i2 || i2 >= 33554433) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        this.id = new com.shilapi.xcertplay.airplay.AudioStreamId(audioFormat.getPayloadType(), audioFormat.getAudioType());
        this.closed = new java.util.concurrent.atomic.AtomicBoolean(false);
        this.started = new java.util.concurrent.atomic.AtomicBoolean(false);
        java.net.ServerSocket serverSocketOpenServerSocket$default = com.shilapi.xcertplay.airplay.AirPlayNetworkStack.openServerSocket$default(airPlayNetworkStack, null, 0, 0, 4, null);
        this.server = serverSocketOpenServerSocket$default;
        this.boundPort = serverSocketOpenServerSocket$default.getLocalPort();
        this.lock = new java.lang.Object();
        this.queue = new java.util.ArrayDeque<>();
        this.enhancedKeys = new java.util.HashSet<>();
        this.fed = new java.util.ArrayDeque<>();
        this.legacyFormat = audioFormat;
        this.pacedFillFloorMillis = (mediaFormatProbeStream == null || com.shilapi.xcertplay.airplay.BufferedMultichannelPcm.INSTANCE.fromIndex(i) == null) ? 15000L : 2000L;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.airplay.BufferedAudioStream$2, reason: invalid class name */
    /* JADX INFO: compiled from: BufferedAudioStream.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<java.lang.Long> {
        public static final com.shilapi.xcertplay.airplay.BufferedAudioStream.AnonymousClass2 INSTANCE = new com.shilapi.xcertplay.airplay.BufferedAudioStream.AnonymousClass2();

        AnonymousClass2() {
            super(0, java.lang.System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final java.lang.Long m478invoke() {
            return java.lang.Long.valueOf(java.lang.System.nanoTime());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BufferedAudioStream(byte[] bArr, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, com.shilapi.xcertplay.airplay.MediaSink mediaSink, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function1 function2, java.net.InetAddress inetAddress, com.shilapi.xcertplay.airplay.EnhancedAudioReceiver enhancedAudioReceiver, java.util.Set set, com.shilapi.xcertplay.airplay.MediaFormatProbeStream mediaFormatProbeStream, int i, int i2, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        java.net.InetAddress inetAddress2;
        kotlin.jvm.functions.Function1 function3 = (i3 & 8) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.BufferedAudioStream$$ExternalSyntheticLambda2
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.BufferedAudioStream._init_$lambda$0((java.lang.String) obj);
            }
        } : function1;
        kotlin.jvm.functions.Function0 function4 = (i3 & 16) != 0 ? com.shilapi.xcertplay.airplay.BufferedAudioStream.AnonymousClass2.INSTANCE : function0;
        kotlin.jvm.functions.Function1 function5 = (i3 & 32) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.BufferedAudioStream$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.BufferedAudioStream._init_$lambda$1(((java.lang.Long) obj).longValue());
            }
        } : function2;
        if ((i3 & 64) != 0) {
            java.net.InetAddress loopbackAddress = java.net.InetAddress.getLoopbackAddress();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(loopbackAddress, "getLoopbackAddress(...)");
            inetAddress2 = loopbackAddress;
        } else {
            inetAddress2 = inetAddress;
        }
        this(bArr, audioFormat, mediaSink, function3, function4, function5, inetAddress2, (i3 & 128) != 0 ? null : enhancedAudioReceiver, (i3 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? kotlin.collections.SetsKt.setOf(new java.lang.Integer[]{22, 23}) : set, (i3 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? null : mediaFormatProbeStream, (i3 & 1024) != 0 ? -1 : i, (i3 & 2048) != 0 ? 8388608 : i2, (i3 & com.shilapi.xcertplay.airplay.AudioStream.DATAGRAM_BYTES) != 0 ? com.shilapi.xcertplay.airplay.AirPlayNetworkStack.INSTANCE.fpFetchSys() : airPlayNetworkStack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$1(long j) throws java.lang.InterruptedException {
        java.lang.Thread.sleep(j);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: getEnhanced$shared, reason: from getter */
    public final com.shilapi.xcertplay.airplay.EnhancedAudioReceiver getEnhanced() {
        return this.enhanced;
    }

    /* JADX INFO: renamed from: getBufferCapacityBytes$shared, reason: from getter */
    public final int getBufferCapacityBytes() {
        return this.bufferCapacityBytes;
    }

    /* JADX INFO: compiled from: BufferedAudioStream.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAudioStream$Frame;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sequence", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "timestamp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rtp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "samples", "<init>", "(IJ[BLcom/shilapi/xcertplay/airplay/AudioFormat;I)V", "getSequence", "()I", "getTimestamp", "()J", "getRtp", "()[B", "getFormat", "()Lcom/shilapi/xcertplay/airplay/AudioFormat;", "getSamples", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Frame {
        private final com.shilapi.xcertplay.airplay.AudioFormat format;
        private final byte[] rtp;
        private final int samples;
        private final int sequence;
        private final long timestamp;

        public Frame(int i, long j, byte[] bArr, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, int i2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "rtp");
            this.sequence = i;
            this.timestamp = j;
            this.rtp = bArr;
            this.format = audioFormat;
            this.samples = i2;
        }

        public /* synthetic */ Frame(int i, long j, byte[] bArr, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, int i2, int i3, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(i, j, bArr, (i3 & 8) != 0 ? null : audioFormat, (i3 & 16) != 0 ? 1024 : i2);
        }

        public final byte[] getRtp() {
            return this.rtp;
        }

        public final int getSequence() {
            return this.sequence;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
            return this.format;
        }

        public final int getSamples() {
            return this.samples;
        }
    }

    /* JADX INFO: compiled from: BufferedAudioStream.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0011\u001a\u00020\u0005J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAudioStream$RequestedAnchor;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "networkTimeSecs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "networkTimeFrac", "Ljava/math/BigInteger;", "timelineId", "flags", "<init>", "(JLjava/math/BigInteger;Ljava/lang/Object;Ljava/lang/Object;)V", "getNetworkTimeSecs", "()J", "getNetworkTimeFrac", "()Ljava/math/BigInteger;", "getTimelineId", "()Ljava/lang/Object;", "getFlags", "toNtp", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RequestedAnchor {
        private final java.lang.Object flags;
        private final java.math.BigInteger networkTimeFrac;
        private final long networkTimeSecs;
        private final java.lang.Object timelineId;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor copy$default(com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor requestedAnchor, long j, java.math.BigInteger bigInteger, java.lang.Object obj, java.lang.Object obj2, int i, java.lang.Object obj3) {
            if ((i & 1) != 0) {
                j = requestedAnchor.networkTimeSecs;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                bigInteger = requestedAnchor.networkTimeFrac;
            }
            java.math.BigInteger bigInteger2 = bigInteger;
            if ((i & 4) != 0) {
                obj = requestedAnchor.timelineId;
            }
            java.lang.Object obj4 = obj;
            if ((i & 8) != 0) {
                obj2 = requestedAnchor.flags;
            }
            return requestedAnchor.copy(j2, bigInteger2, obj4, obj2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getNetworkTimeSecs() {
            return this.networkTimeSecs;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.math.BigInteger getNetworkTimeFrac() {
            return this.networkTimeFrac;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.Object getTimelineId() {
            return this.timelineId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.Object getFlags() {
            return this.flags;
        }

        public final com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor copy(long networkTimeSecs, java.math.BigInteger networkTimeFrac, java.lang.Object timelineId, java.lang.Object flags) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkTimeFrac, "networkTimeFrac");
            return new com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor(networkTimeSecs, networkTimeFrac, timelineId, flags);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor requestedAnchor = (com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor) other;
            return this.networkTimeSecs == requestedAnchor.networkTimeSecs && kotlin.jvm.internal.Intrinsics.areEqual(this.networkTimeFrac, requestedAnchor.networkTimeFrac) && kotlin.jvm.internal.Intrinsics.areEqual(this.timelineId, requestedAnchor.timelineId) && kotlin.jvm.internal.Intrinsics.areEqual(this.flags, requestedAnchor.flags);
        }

        public int hashCode() {
            int iHashCode = ((java.lang.Long.hashCode(this.networkTimeSecs) * 31) + this.networkTimeFrac.hashCode()) * 31;
            java.lang.Object obj = this.timelineId;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            java.lang.Object obj2 = this.flags;
            return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
        }

        public java.lang.String toString() {
            return "RequestedAnchor(networkTimeSecs=" + this.networkTimeSecs + ", networkTimeFrac=" + this.networkTimeFrac + ", timelineId=" + this.timelineId + ", flags=" + this.flags + ")";
        }

        public RequestedAnchor(long j, java.math.BigInteger bigInteger, java.lang.Object obj, java.lang.Object obj2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bigInteger, "networkTimeFrac");
            this.networkTimeSecs = j;
            this.networkTimeFrac = bigInteger;
            this.timelineId = obj;
            this.flags = obj2;
            if (bigInteger.signum() < 0 || bigInteger.bitLength() > 64) {
                throw new java.lang.IllegalArgumentException("networkTimeFrac out of unsigned 64-bit range".toString());
            }
        }

        public /* synthetic */ RequestedAnchor(long j, java.math.BigInteger bigInteger, java.lang.Object obj, java.lang.Object obj2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(j, bigInteger, (i & 4) != 0 ? null : obj, (i & 8) != 0 ? null : obj2);
        }

        public final long fpFetchNetClkSecs() {
            return this.networkTimeSecs;
        }

        public final java.math.BigInteger fpFetchNetClkFrac() {
            return this.networkTimeFrac;
        }

        public final java.lang.Object fpFetchTimelineUid() {
            return this.timelineId;
        }

        public final java.lang.Object getFlags() {
            return this.flags;
        }

        public final java.math.BigInteger fpOpToNtp() {
            java.math.BigInteger bigIntegerOr = java.math.BigInteger.valueOf(this.networkTimeSecs + com.shilapi.xcertplay.airplay.BufferedAudioStream.NTP_UNIX_OFFSET).shiftLeft(32).or(this.networkTimeFrac.shiftRight(32).and(java.math.BigInteger.valueOf(com.shilapi.xcertplay.airplay.BufferedAudioStream.U32)));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerOr, "or(...)");
            return bigIntegerOr;
        }
    }

    /* JADX INFO: renamed from: getOutputCleanupComplete$shared, reason: from getter */
    public final boolean getOutputCleanupComplete() {
        return this.outputCleanupComplete;
    }

    private final long fpSliceTok(com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame frame) {
        return (((long) frame.getSequence()) << 32) | (frame.getTimestamp() & U32);
    }

    public final boolean getUsesEnhancedTransport$shared() {
        return (this.enhanced == null || this.legacyDetected) ? false : true;
    }

    public final void detectFramingBeforePlayback$shared() {
        if (this.started.get() || this.enhanced == null) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        this.framingPending = true;
    }

    private final void fpLocateFraming(java.io.DataInputStream dataInputStream) throws java.io.IOException {
        if (this.framingPending) {
            dataInputStream.mark(4);
            byte[] bArr = new byte[4];
            dataInputStream.readFully(bArr);
            dataInputStream.reset();
            boolean z = (((bArr[0] & 255) << 8) | (bArr[1] & 255)) >= 38;
            if (!z) {
                long j = 0;
                for (int i = 0; i < 4; i++) {
                    j = (j << 8) | (((long) bArr[i]) & 255);
                }
                if (43 > j || j >= 1048581) {
                    throw new java.lang.IllegalStateException("Invalid buffered APAP record length".toString());
                }
            } else {
                if (this.format.getCodec() != com.shilapi.xcertplay.airplay.AudioCodecKind.AAC_LC && this.format.getCodec() != com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM) {
                    throw new java.lang.IllegalStateException("Legacy buffered framing requires AAC or PCM".toString());
                }
                if (bArr[2] != -128) {
                    throw new java.lang.IllegalStateException("Invalid buffered RTP header".toString());
                }
            }
            this.legacyDetected = z;
            this.framingPending = false;
            kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.log;
            java.lang.String str = z ? "LEGACY_RTP" : "ENHANCED_APAP";
            function1.invoke("Buffered framing: selected=" + str + " reason=bounded-wire-prefix codec=" + this.format.getCodec() + "; authentication still required");
        }
    }

    /* JADX INFO: renamed from: getPort, reason: from getter */
    public final int getBoundPort() {
        return this.boundPort;
    }

    public final void start() {
        if (this.closed.get() || !this.started.compareAndSet(false, true)) {
            return;
        }
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.BufferedAudioStream$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws java.lang.Throwable {
                this.f$0.receive();
            }
        }, "airplay-buffered-rx");
        thread.setDaemon(true);
        thread.start();
        java.lang.Thread thread2 = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.airplay.BufferedAudioStream$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.feed();
            }
        }, "airplay-buffered-feed");
        thread2.setDaemon(true);
        thread2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:259:0x05d8 A[Catch: all -> 0x05e3, TryCatch #3 {all -> 0x05e3, blocks: (B:257:0x05d1, B:259:0x05d8, B:261:0x05df), top: B:282:0x05d1 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x05de  */
    /* JADX WARN: Code duplicated, block: B:269:0x05f4 A[Catch: all -> 0x05fb, TryCatch #14 {, blocks: (B:267:0x05f0, B:269:0x05f4, B:270:0x05f7), top: B:302:0x05f0 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x05f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0503, code lost:
    
        if (r10.element == false) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0505, code lost:
    
        r31.pause.invoke(java.lang.Long.valueOf(kotlin.ranges.RangesKt.coerceAtLeast((((long) r2.getSamples()) * 1000) / (((long) r31.format.getSampleRate()) * com.shilapi.xcertplay.airplay.BufferedAudioStream.FILL_RATE_MULTIPLE), 1)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void receive() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.airplay.BufferedAudioStream.receive():void");
    }

    private final java.net.Socket fpOpAcceptPeer() throws java.io.IOException {
        boolean z;
        while (!this.closed.get()) {
            java.net.Socket socketAccept = this.server.accept();
            synchronized (this.lock) {
                if (this.closed.get()) {
                    try {
                        kotlin.Result.Companion companion = kotlin.Result.Companion;
                        com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream = this;
                        socketAccept.close();
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (java.lang.Throwable th) {
                        kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                    }
                    return null;
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(socketAccept.getInetAddress(), this.expectedPeer)) {
                    try {
                        kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                        com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream2 = this;
                        socketAccept.close();
                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } catch (java.lang.Throwable th2) {
                        kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                    }
                    this.log.invoke("Buffered audio: rejected sender outside the control session");
                    z = false;
                } else {
                    this.client = socketAccept;
                    z = true;
                }
                if (z) {
                    return socketAccept;
                }
                throw th;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x01a3 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x01b5 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01bf A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01ce A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e8 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0209 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0214 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0228 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fc A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:68:0x0107  */
    /* JADX WARN: Code duplicated, block: B:71:0x0118 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0124 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0128 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0137 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0143 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0149 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x014b A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x015a A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x015e A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:95:0x0166 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0188 A[Catch: all -> 0x0243, TryCatch #1 {, blocks: (B:10:0x0025, B:14:0x0030, B:16:0x003a, B:18:0x003e, B:20:0x0042, B:22:0x0046, B:24:0x004e, B:26:0x0056, B:28:0x0066, B:30:0x0072, B:32:0x007a, B:42:0x00aa, B:44:0x00ae, B:46:0x00b6, B:49:0x00c2, B:51:0x00cc, B:53:0x00d7, B:63:0x00fc, B:76:0x0124, B:78:0x0128, B:80:0x0137, B:82:0x013b, B:85:0x0143, B:95:0x0166, B:97:0x0188, B:98:0x018a, B:88:0x014b, B:90:0x015a, B:92:0x015e, B:69:0x0109, B:71:0x0118, B:73:0x011c, B:56:0x00e1, B:58:0x00f0, B:60:0x00f4, B:99:0x019b, B:101:0x01a3, B:103:0x01a7, B:106:0x01af, B:108:0x01b5, B:109:0x01b7, B:111:0x01bf, B:113:0x01ce, B:115:0x01d2, B:118:0x01d9, B:120:0x01e8, B:122:0x01ec, B:125:0x01f3, B:127:0x0209, B:129:0x020d, B:132:0x0214, B:134:0x0228, B:135:0x022a, B:137:0x023e, B:136:0x0237, B:29:0x006b, B:36:0x0091, B:37:0x0094, B:39:0x009e, B:41:0x00a8), top: B:152:0x0025, outer: #4 }] */
    public final void feed() {
        com.shilapi.xcertplay.airplay.AudioFormat format;
        com.shilapi.xcertplay.airplay.AudioFormat format2;
        boolean z;
        java.lang.String str;
        com.shilapi.xcertplay.airplay.AudioFormat format3;
        long jLongValue;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream = this;
            android.os.Process.setThreadPriority(-19);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        while (!this.closed.get()) {
            try {
                synchronized (this.lock) {
                    if (this.closed.get()) {
                        return;
                    }
                    fpOpRetireFedLocked();
                    if (this.flushedWhilePlaying && this.rate > 0 && this.playingAnnounced && !this.drainedAnnounced) {
                        if (this.queue.isEmpty() && this.fed.isEmpty()) {
                            long jLongValue2 = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                            java.lang.Long l = this.emptySinceNs;
                            if (l != null) {
                                jLongValue = l.longValue();
                            } else {
                                this.emptySinceNs = java.lang.Long.valueOf(jLongValue2);
                                jLongValue = jLongValue2;
                            }
                            if (jLongValue2 - jLongValue >= DRAIN_GRACE_NS) {
                                this.drainedAnnounced = true;
                                this.flushedWhilePlaying = false;
                                fpRestartOutLocked();
                                this.sink.onBufferedAudioDrained(true);
                                if (this.closed.get()) {
                                    return;
                                }
                            }
                        } else {
                            this.emptySinceNs = null;
                        }
                    } else if (!this.queue.isEmpty() || !this.fed.isEmpty()) {
                        this.emptySinceNs = null;
                    }
                    if (this.rate == 0 || this.queue.isEmpty() || fpLeadMsLocked() >= 1000) {
                        this.lock.wait(FEED_POLL_MILLIS);
                    } else {
                        com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame framePollFirst = this.queue.pollFirst();
                        if (framePollFirst != null) {
                            this.fed.addLast(framePollFirst);
                            long j = this.outputGeneration;
                            if (this.feedStartTimestamp == null) {
                                this.flushedWhilePlaying = false;
                                boolean z2 = this.drainedAnnounced;
                                if (this.rateOnePending || z2) {
                                    this.rateOnePending = false;
                                    this.sink.onBufferedAudioRateChanged(1);
                                    if (!this.closed.get() && this.rate != 0 && j == this.outputGeneration) {
                                        z = this.rateTransitionPending;
                                        if (!z || z2) {
                                            if (z) {
                                                str = "rate-anchor";
                                            } else {
                                                str = "buffered-resume";
                                            }
                                            this.rateTransitionPending = false;
                                            this.sink.onBufferedAudioTransition(str);
                                            if (!this.closed.get() && this.rate != 0 && j == this.outputGeneration) {
                                                if (this.drainedAnnounced) {
                                                    this.drainedAnnounced = false;
                                                    this.sink.onBufferedAudioDrained(false);
                                                    if (!this.closed.get() && this.rate != 0 && j == this.outputGeneration) {
                                                        this.emptySinceNs = null;
                                                        if (this.playingAnnounced || z2) {
                                                            this.playingAnnounced = true;
                                                            this.sink.onBufferedAudioPlayback(true);
                                                            if (!this.closed.get()) {
                                                                if (this.rate != 0) {
                                                                    if (j == this.outputGeneration) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                        this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                        this.fedSamples = 0L;
                                                        format3 = framePollFirst.getFormat();
                                                        if (format3 == null) {
                                                            format3 = this.format;
                                                        }
                                                        this.currentFormat = format3;
                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink = this.sink;
                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId = this.id;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                        mediaSink.onAudioStarted(audioStreamId, format3, (int) framePollFirst.getTimestamp());
                                                        if (!this.closed.get() && this.rate != 0 && j == this.outputGeneration) {
                                                            format = framePollFirst.getFormat();
                                                            if (format == null) {
                                                                format = this.format;
                                                            }
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                this.sink.onBufferedAudioTransition("format-change");
                                                                if (!this.closed.get() && this.rate != 0 && j == this.outputGeneration) {
                                                                    this.sink.onAudioStopped(this.id);
                                                                    if (!this.closed.get() && this.rate != 0 && j == this.outputGeneration) {
                                                                        this.currentFormat = format;
                                                                        this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                        if (!this.closed.get() && this.rate != 0 && j == this.outputGeneration) {
                                                                            this.fedSamples += (long) framePollFirst.getSamples();
                                                                            com.shilapi.xcertplay.airplay.MediaSink mediaSink2 = this.sink;
                                                                            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId2 = this.id;
                                                                            format2 = framePollFirst.getFormat();
                                                                            if (format2 == null) {
                                                                                format2 = this.format;
                                                                            }
                                                                            mediaSink2.onAudioRtp(audioStreamId2, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                this.fedSamples += (long) framePollFirst.getSamples();
                                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink3 = this.sink;
                                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId3 = this.id;
                                                                format2 = framePollFirst.getFormat();
                                                                if (format2 == null) {
                                                                    format2 = this.format;
                                                                }
                                                                mediaSink3.onAudioRtp(audioStreamId3, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    this.emptySinceNs = null;
                                                    if (this.playingAnnounced) {
                                                        this.playingAnnounced = true;
                                                        this.sink.onBufferedAudioPlayback(true);
                                                        if (!this.closed.get()) {
                                                            if (this.rate != 0) {
                                                                if (j == this.outputGeneration) {
                                                                    this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                    this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                    this.fedSamples = 0L;
                                                                    format3 = framePollFirst.getFormat();
                                                                    if (format3 == null) {
                                                                        format3 = this.format;
                                                                    }
                                                                    this.currentFormat = format3;
                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink4 = this.sink;
                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId4 = this.id;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                    mediaSink4.onAudioStarted(audioStreamId4, format3, (int) framePollFirst.getTimestamp());
                                                                    if (!this.closed.get()) {
                                                                        format = framePollFirst.getFormat();
                                                                        if (format == null) {
                                                                            format = this.format;
                                                                        }
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                            this.sink.onBufferedAudioTransition("format-change");
                                                                            if (!this.closed.get()) {
                                                                                this.sink.onAudioStopped(this.id);
                                                                                if (!this.closed.get()) {
                                                                                    this.currentFormat = format;
                                                                                    this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                    if (!this.closed.get()) {
                                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink5 = this.sink;
                                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId5 = this.id;
                                                                                        format2 = framePollFirst.getFormat();
                                                                                        if (format2 == null) {
                                                                                            format2 = this.format;
                                                                                        }
                                                                                        mediaSink5.onAudioRtp(audioStreamId5, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.fedSamples += (long) framePollFirst.getSamples();
                                                                            com.shilapi.xcertplay.airplay.MediaSink mediaSink6 = this.sink;
                                                                            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId6 = this.id;
                                                                            format2 = framePollFirst.getFormat();
                                                                            if (format2 == null) {
                                                                                format2 = this.format;
                                                                            }
                                                                            mediaSink6.onAudioRtp(audioStreamId6, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        this.playingAnnounced = true;
                                                        this.sink.onBufferedAudioPlayback(true);
                                                        if (!this.closed.get()) {
                                                            if (this.rate != 0) {
                                                                if (j == this.outputGeneration) {
                                                                    this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                    this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                    this.fedSamples = 0L;
                                                                    format3 = framePollFirst.getFormat();
                                                                    if (format3 == null) {
                                                                        format3 = this.format;
                                                                    }
                                                                    this.currentFormat = format3;
                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink7 = this.sink;
                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId7 = this.id;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                    mediaSink7.onAudioStarted(audioStreamId7, format3, (int) framePollFirst.getTimestamp());
                                                                    if (!this.closed.get()) {
                                                                        format = framePollFirst.getFormat();
                                                                        if (format == null) {
                                                                            format = this.format;
                                                                        }
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                            this.sink.onBufferedAudioTransition("format-change");
                                                                            if (!this.closed.get()) {
                                                                                this.sink.onAudioStopped(this.id);
                                                                                if (!this.closed.get()) {
                                                                                    this.currentFormat = format;
                                                                                    this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                    if (!this.closed.get()) {
                                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink8 = this.sink;
                                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId8 = this.id;
                                                                                        format2 = framePollFirst.getFormat();
                                                                                        if (format2 == null) {
                                                                                            format2 = this.format;
                                                                                        }
                                                                                        mediaSink8.onAudioRtp(audioStreamId8, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.fedSamples += (long) framePollFirst.getSamples();
                                                                            com.shilapi.xcertplay.airplay.MediaSink mediaSink9 = this.sink;
                                                                            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId9 = this.id;
                                                                            format2 = framePollFirst.getFormat();
                                                                            if (format2 == null) {
                                                                                format2 = this.format;
                                                                            }
                                                                            mediaSink9.onAudioRtp(audioStreamId9, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (this.drainedAnnounced) {
                                            this.drainedAnnounced = false;
                                            this.sink.onBufferedAudioDrained(false);
                                            if (!this.closed.get()) {
                                                this.emptySinceNs = null;
                                                if (this.playingAnnounced) {
                                                    this.playingAnnounced = true;
                                                    this.sink.onBufferedAudioPlayback(true);
                                                    if (!this.closed.get()) {
                                                        if (this.rate != 0) {
                                                            if (j == this.outputGeneration) {
                                                                this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                this.fedSamples = 0L;
                                                                format3 = framePollFirst.getFormat();
                                                                if (format3 == null) {
                                                                    format3 = this.format;
                                                                }
                                                                this.currentFormat = format3;
                                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink10 = this.sink;
                                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId10 = this.id;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                mediaSink10.onAudioStarted(audioStreamId10, format3, (int) framePollFirst.getTimestamp());
                                                                if (!this.closed.get()) {
                                                                    format = framePollFirst.getFormat();
                                                                    if (format == null) {
                                                                        format = this.format;
                                                                    }
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                        this.sink.onBufferedAudioTransition("format-change");
                                                                        if (!this.closed.get()) {
                                                                            this.sink.onAudioStopped(this.id);
                                                                            if (!this.closed.get()) {
                                                                                this.currentFormat = format;
                                                                                this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                if (!this.closed.get()) {
                                                                                    this.fedSamples += (long) framePollFirst.getSamples();
                                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink11 = this.sink;
                                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId11 = this.id;
                                                                                    format2 = framePollFirst.getFormat();
                                                                                    if (format2 == null) {
                                                                                        format2 = this.format;
                                                                                    }
                                                                                    mediaSink11.onAudioRtp(audioStreamId11, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink12 = this.sink;
                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId12 = this.id;
                                                                        format2 = framePollFirst.getFormat();
                                                                        if (format2 == null) {
                                                                            format2 = this.format;
                                                                        }
                                                                        mediaSink12.onAudioRtp(audioStreamId12, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    this.playingAnnounced = true;
                                                    this.sink.onBufferedAudioPlayback(true);
                                                    if (!this.closed.get()) {
                                                        if (this.rate != 0) {
                                                            if (j == this.outputGeneration) {
                                                                this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                this.fedSamples = 0L;
                                                                format3 = framePollFirst.getFormat();
                                                                if (format3 == null) {
                                                                    format3 = this.format;
                                                                }
                                                                this.currentFormat = format3;
                                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink13 = this.sink;
                                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId13 = this.id;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                mediaSink13.onAudioStarted(audioStreamId13, format3, (int) framePollFirst.getTimestamp());
                                                                if (!this.closed.get()) {
                                                                    format = framePollFirst.getFormat();
                                                                    if (format == null) {
                                                                        format = this.format;
                                                                    }
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                        this.sink.onBufferedAudioTransition("format-change");
                                                                        if (!this.closed.get()) {
                                                                            this.sink.onAudioStopped(this.id);
                                                                            if (!this.closed.get()) {
                                                                                this.currentFormat = format;
                                                                                this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                if (!this.closed.get()) {
                                                                                    this.fedSamples += (long) framePollFirst.getSamples();
                                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink14 = this.sink;
                                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId14 = this.id;
                                                                                    format2 = framePollFirst.getFormat();
                                                                                    if (format2 == null) {
                                                                                        format2 = this.format;
                                                                                    }
                                                                                    mediaSink14.onAudioRtp(audioStreamId14, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink15 = this.sink;
                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId15 = this.id;
                                                                        format2 = framePollFirst.getFormat();
                                                                        if (format2 == null) {
                                                                            format2 = this.format;
                                                                        }
                                                                        mediaSink15.onAudioRtp(audioStreamId15, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            this.emptySinceNs = null;
                                            if (this.playingAnnounced) {
                                                this.playingAnnounced = true;
                                                this.sink.onBufferedAudioPlayback(true);
                                                if (!this.closed.get()) {
                                                    if (this.rate != 0) {
                                                        if (j == this.outputGeneration) {
                                                            this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                            this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                            this.fedSamples = 0L;
                                                            format3 = framePollFirst.getFormat();
                                                            if (format3 == null) {
                                                                format3 = this.format;
                                                            }
                                                            this.currentFormat = format3;
                                                            com.shilapi.xcertplay.airplay.MediaSink mediaSink16 = this.sink;
                                                            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId16 = this.id;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                            mediaSink16.onAudioStarted(audioStreamId16, format3, (int) framePollFirst.getTimestamp());
                                                            if (!this.closed.get()) {
                                                                format = framePollFirst.getFormat();
                                                                if (format == null) {
                                                                    format = this.format;
                                                                }
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                    this.sink.onBufferedAudioTransition("format-change");
                                                                    if (!this.closed.get()) {
                                                                        this.sink.onAudioStopped(this.id);
                                                                        if (!this.closed.get()) {
                                                                            this.currentFormat = format;
                                                                            this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                            if (!this.closed.get()) {
                                                                                this.fedSamples += (long) framePollFirst.getSamples();
                                                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink17 = this.sink;
                                                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId17 = this.id;
                                                                                format2 = framePollFirst.getFormat();
                                                                                if (format2 == null) {
                                                                                    format2 = this.format;
                                                                                }
                                                                                mediaSink17.onAudioRtp(audioStreamId17, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    this.fedSamples += (long) framePollFirst.getSamples();
                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink18 = this.sink;
                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId18 = this.id;
                                                                    format2 = framePollFirst.getFormat();
                                                                    if (format2 == null) {
                                                                        format2 = this.format;
                                                                    }
                                                                    mediaSink18.onAudioRtp(audioStreamId18, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.playingAnnounced = true;
                                                this.sink.onBufferedAudioPlayback(true);
                                                if (!this.closed.get()) {
                                                    if (this.rate != 0) {
                                                        if (j == this.outputGeneration) {
                                                            this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                            this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                            this.fedSamples = 0L;
                                                            format3 = framePollFirst.getFormat();
                                                            if (format3 == null) {
                                                                format3 = this.format;
                                                            }
                                                            this.currentFormat = format3;
                                                            com.shilapi.xcertplay.airplay.MediaSink mediaSink19 = this.sink;
                                                            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId19 = this.id;
                                                            kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                            mediaSink19.onAudioStarted(audioStreamId19, format3, (int) framePollFirst.getTimestamp());
                                                            if (!this.closed.get()) {
                                                                format = framePollFirst.getFormat();
                                                                if (format == null) {
                                                                    format = this.format;
                                                                }
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                    this.sink.onBufferedAudioTransition("format-change");
                                                                    if (!this.closed.get()) {
                                                                        this.sink.onAudioStopped(this.id);
                                                                        if (!this.closed.get()) {
                                                                            this.currentFormat = format;
                                                                            this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                            if (!this.closed.get()) {
                                                                                this.fedSamples += (long) framePollFirst.getSamples();
                                                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink110 = this.sink;
                                                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId110 = this.id;
                                                                                format2 = framePollFirst.getFormat();
                                                                                if (format2 == null) {
                                                                                    format2 = this.format;
                                                                                }
                                                                                mediaSink110.onAudioRtp(audioStreamId110, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    this.fedSamples += (long) framePollFirst.getSamples();
                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink111 = this.sink;
                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId111 = this.id;
                                                                    format2 = framePollFirst.getFormat();
                                                                    if (format2 == null) {
                                                                        format2 = this.format;
                                                                    }
                                                                    mediaSink111.onAudioRtp(audioStreamId111, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    z = this.rateTransitionPending;
                                    if (!z) {
                                        if (z) {
                                            str = "rate-anchor";
                                        } else {
                                            str = "buffered-resume";
                                        }
                                        this.rateTransitionPending = false;
                                        this.sink.onBufferedAudioTransition(str);
                                        if (!this.closed.get()) {
                                            if (this.drainedAnnounced) {
                                                this.drainedAnnounced = false;
                                                this.sink.onBufferedAudioDrained(false);
                                                if (!this.closed.get()) {
                                                    this.emptySinceNs = null;
                                                    if (this.playingAnnounced) {
                                                        this.playingAnnounced = true;
                                                        this.sink.onBufferedAudioPlayback(true);
                                                        if (!this.closed.get()) {
                                                            if (this.rate != 0) {
                                                                if (j == this.outputGeneration) {
                                                                    this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                    this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                    this.fedSamples = 0L;
                                                                    format3 = framePollFirst.getFormat();
                                                                    if (format3 == null) {
                                                                        format3 = this.format;
                                                                    }
                                                                    this.currentFormat = format3;
                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink112 = this.sink;
                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId112 = this.id;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                    mediaSink112.onAudioStarted(audioStreamId112, format3, (int) framePollFirst.getTimestamp());
                                                                    if (!this.closed.get()) {
                                                                        format = framePollFirst.getFormat();
                                                                        if (format == null) {
                                                                            format = this.format;
                                                                        }
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                            this.sink.onBufferedAudioTransition("format-change");
                                                                            if (!this.closed.get()) {
                                                                                this.sink.onAudioStopped(this.id);
                                                                                if (!this.closed.get()) {
                                                                                    this.currentFormat = format;
                                                                                    this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                    if (!this.closed.get()) {
                                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink113 = this.sink;
                                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId113 = this.id;
                                                                                        format2 = framePollFirst.getFormat();
                                                                                        if (format2 == null) {
                                                                                            format2 = this.format;
                                                                                        }
                                                                                        mediaSink113.onAudioRtp(audioStreamId113, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.fedSamples += (long) framePollFirst.getSamples();
                                                                            com.shilapi.xcertplay.airplay.MediaSink mediaSink114 = this.sink;
                                                                            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId114 = this.id;
                                                                            format2 = framePollFirst.getFormat();
                                                                            if (format2 == null) {
                                                                                format2 = this.format;
                                                                            }
                                                                            mediaSink114.onAudioRtp(audioStreamId114, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        this.playingAnnounced = true;
                                                        this.sink.onBufferedAudioPlayback(true);
                                                        if (!this.closed.get()) {
                                                            if (this.rate != 0) {
                                                                if (j == this.outputGeneration) {
                                                                    this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                    this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                    this.fedSamples = 0L;
                                                                    format3 = framePollFirst.getFormat();
                                                                    if (format3 == null) {
                                                                        format3 = this.format;
                                                                    }
                                                                    this.currentFormat = format3;
                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink115 = this.sink;
                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId115 = this.id;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                    mediaSink115.onAudioStarted(audioStreamId115, format3, (int) framePollFirst.getTimestamp());
                                                                    if (!this.closed.get()) {
                                                                        format = framePollFirst.getFormat();
                                                                        if (format == null) {
                                                                            format = this.format;
                                                                        }
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                            this.sink.onBufferedAudioTransition("format-change");
                                                                            if (!this.closed.get()) {
                                                                                this.sink.onAudioStopped(this.id);
                                                                                if (!this.closed.get()) {
                                                                                    this.currentFormat = format;
                                                                                    this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                    if (!this.closed.get()) {
                                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink116 = this.sink;
                                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId116 = this.id;
                                                                                        format2 = framePollFirst.getFormat();
                                                                                        if (format2 == null) {
                                                                                            format2 = this.format;
                                                                                        }
                                                                                        mediaSink116.onAudioRtp(audioStreamId116, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.fedSamples += (long) framePollFirst.getSamples();
                                                                            com.shilapi.xcertplay.airplay.MediaSink mediaSink117 = this.sink;
                                                                            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId117 = this.id;
                                                                            format2 = framePollFirst.getFormat();
                                                                            if (format2 == null) {
                                                                                format2 = this.format;
                                                                            }
                                                                            mediaSink117.onAudioRtp(audioStreamId117, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.emptySinceNs = null;
                                                if (this.playingAnnounced) {
                                                    this.playingAnnounced = true;
                                                    this.sink.onBufferedAudioPlayback(true);
                                                    if (!this.closed.get()) {
                                                        if (this.rate != 0) {
                                                            if (j == this.outputGeneration) {
                                                                this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                this.fedSamples = 0L;
                                                                format3 = framePollFirst.getFormat();
                                                                if (format3 == null) {
                                                                    format3 = this.format;
                                                                }
                                                                this.currentFormat = format3;
                                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink118 = this.sink;
                                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId118 = this.id;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                mediaSink118.onAudioStarted(audioStreamId118, format3, (int) framePollFirst.getTimestamp());
                                                                if (!this.closed.get()) {
                                                                    format = framePollFirst.getFormat();
                                                                    if (format == null) {
                                                                        format = this.format;
                                                                    }
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                        this.sink.onBufferedAudioTransition("format-change");
                                                                        if (!this.closed.get()) {
                                                                            this.sink.onAudioStopped(this.id);
                                                                            if (!this.closed.get()) {
                                                                                this.currentFormat = format;
                                                                                this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                if (!this.closed.get()) {
                                                                                    this.fedSamples += (long) framePollFirst.getSamples();
                                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink119 = this.sink;
                                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId119 = this.id;
                                                                                    format2 = framePollFirst.getFormat();
                                                                                    if (format2 == null) {
                                                                                        format2 = this.format;
                                                                                    }
                                                                                    mediaSink119.onAudioRtp(audioStreamId119, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink1110 = this.sink;
                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1110 = this.id;
                                                                        format2 = framePollFirst.getFormat();
                                                                        if (format2 == null) {
                                                                            format2 = this.format;
                                                                        }
                                                                        mediaSink1110.onAudioRtp(audioStreamId1110, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    this.playingAnnounced = true;
                                                    this.sink.onBufferedAudioPlayback(true);
                                                    if (!this.closed.get()) {
                                                        if (this.rate != 0) {
                                                            if (j == this.outputGeneration) {
                                                                this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                this.fedSamples = 0L;
                                                                format3 = framePollFirst.getFormat();
                                                                if (format3 == null) {
                                                                    format3 = this.format;
                                                                }
                                                                this.currentFormat = format3;
                                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink1111 = this.sink;
                                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1111 = this.id;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                mediaSink1111.onAudioStarted(audioStreamId1111, format3, (int) framePollFirst.getTimestamp());
                                                                if (!this.closed.get()) {
                                                                    format = framePollFirst.getFormat();
                                                                    if (format == null) {
                                                                        format = this.format;
                                                                    }
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                        this.sink.onBufferedAudioTransition("format-change");
                                                                        if (!this.closed.get()) {
                                                                            this.sink.onAudioStopped(this.id);
                                                                            if (!this.closed.get()) {
                                                                                this.currentFormat = format;
                                                                                this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                if (!this.closed.get()) {
                                                                                    this.fedSamples += (long) framePollFirst.getSamples();
                                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink1112 = this.sink;
                                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1112 = this.id;
                                                                                    format2 = framePollFirst.getFormat();
                                                                                    if (format2 == null) {
                                                                                        format2 = this.format;
                                                                                    }
                                                                                    mediaSink1112.onAudioRtp(audioStreamId1112, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink1113 = this.sink;
                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1113 = this.id;
                                                                        format2 = framePollFirst.getFormat();
                                                                        if (format2 == null) {
                                                                            format2 = this.format;
                                                                        }
                                                                        mediaSink1113.onAudioRtp(audioStreamId1113, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (z) {
                                            str = "rate-anchor";
                                        } else {
                                            str = "buffered-resume";
                                        }
                                        this.rateTransitionPending = false;
                                        this.sink.onBufferedAudioTransition(str);
                                        if (!this.closed.get()) {
                                            if (this.drainedAnnounced) {
                                                this.drainedAnnounced = false;
                                                this.sink.onBufferedAudioDrained(false);
                                                if (!this.closed.get()) {
                                                    this.emptySinceNs = null;
                                                    if (this.playingAnnounced) {
                                                        this.playingAnnounced = true;
                                                        this.sink.onBufferedAudioPlayback(true);
                                                        if (!this.closed.get()) {
                                                            if (this.rate != 0) {
                                                                if (j == this.outputGeneration) {
                                                                    this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                    this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                    this.fedSamples = 0L;
                                                                    format3 = framePollFirst.getFormat();
                                                                    if (format3 == null) {
                                                                        format3 = this.format;
                                                                    }
                                                                    this.currentFormat = format3;
                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink1114 = this.sink;
                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1114 = this.id;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                    mediaSink1114.onAudioStarted(audioStreamId1114, format3, (int) framePollFirst.getTimestamp());
                                                                    if (!this.closed.get()) {
                                                                        format = framePollFirst.getFormat();
                                                                        if (format == null) {
                                                                            format = this.format;
                                                                        }
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                            this.sink.onBufferedAudioTransition("format-change");
                                                                            if (!this.closed.get()) {
                                                                                this.sink.onAudioStopped(this.id);
                                                                                if (!this.closed.get()) {
                                                                                    this.currentFormat = format;
                                                                                    this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                    if (!this.closed.get()) {
                                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink1115 = this.sink;
                                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1115 = this.id;
                                                                                        format2 = framePollFirst.getFormat();
                                                                                        if (format2 == null) {
                                                                                            format2 = this.format;
                                                                                        }
                                                                                        mediaSink1115.onAudioRtp(audioStreamId1115, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.fedSamples += (long) framePollFirst.getSamples();
                                                                            com.shilapi.xcertplay.airplay.MediaSink mediaSink1116 = this.sink;
                                                                            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1116 = this.id;
                                                                            format2 = framePollFirst.getFormat();
                                                                            if (format2 == null) {
                                                                                format2 = this.format;
                                                                            }
                                                                            mediaSink1116.onAudioRtp(audioStreamId1116, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        this.playingAnnounced = true;
                                                        this.sink.onBufferedAudioPlayback(true);
                                                        if (!this.closed.get()) {
                                                            if (this.rate != 0) {
                                                                if (j == this.outputGeneration) {
                                                                    this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                    this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                    this.fedSamples = 0L;
                                                                    format3 = framePollFirst.getFormat();
                                                                    if (format3 == null) {
                                                                        format3 = this.format;
                                                                    }
                                                                    this.currentFormat = format3;
                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink1117 = this.sink;
                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1117 = this.id;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                    mediaSink1117.onAudioStarted(audioStreamId1117, format3, (int) framePollFirst.getTimestamp());
                                                                    if (!this.closed.get()) {
                                                                        format = framePollFirst.getFormat();
                                                                        if (format == null) {
                                                                            format = this.format;
                                                                        }
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                            this.sink.onBufferedAudioTransition("format-change");
                                                                            if (!this.closed.get()) {
                                                                                this.sink.onAudioStopped(this.id);
                                                                                if (!this.closed.get()) {
                                                                                    this.currentFormat = format;
                                                                                    this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                    if (!this.closed.get()) {
                                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink1118 = this.sink;
                                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1118 = this.id;
                                                                                        format2 = framePollFirst.getFormat();
                                                                                        if (format2 == null) {
                                                                                            format2 = this.format;
                                                                                        }
                                                                                        mediaSink1118.onAudioRtp(audioStreamId1118, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.fedSamples += (long) framePollFirst.getSamples();
                                                                            com.shilapi.xcertplay.airplay.MediaSink mediaSink1119 = this.sink;
                                                                            com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId1119 = this.id;
                                                                            format2 = framePollFirst.getFormat();
                                                                            if (format2 == null) {
                                                                                format2 = this.format;
                                                                            }
                                                                            mediaSink1119.onAudioRtp(audioStreamId1119, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.emptySinceNs = null;
                                                if (this.playingAnnounced) {
                                                    this.playingAnnounced = true;
                                                    this.sink.onBufferedAudioPlayback(true);
                                                    if (!this.closed.get()) {
                                                        if (this.rate != 0) {
                                                            if (j == this.outputGeneration) {
                                                                this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                this.fedSamples = 0L;
                                                                format3 = framePollFirst.getFormat();
                                                                if (format3 == null) {
                                                                    format3 = this.format;
                                                                }
                                                                this.currentFormat = format3;
                                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink11110 = this.sink;
                                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId11110 = this.id;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                mediaSink11110.onAudioStarted(audioStreamId11110, format3, (int) framePollFirst.getTimestamp());
                                                                if (!this.closed.get()) {
                                                                    format = framePollFirst.getFormat();
                                                                    if (format == null) {
                                                                        format = this.format;
                                                                    }
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                        this.sink.onBufferedAudioTransition("format-change");
                                                                        if (!this.closed.get()) {
                                                                            this.sink.onAudioStopped(this.id);
                                                                            if (!this.closed.get()) {
                                                                                this.currentFormat = format;
                                                                                this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                if (!this.closed.get()) {
                                                                                    this.fedSamples += (long) framePollFirst.getSamples();
                                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink11111 = this.sink;
                                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId11111 = this.id;
                                                                                    format2 = framePollFirst.getFormat();
                                                                                    if (format2 == null) {
                                                                                        format2 = this.format;
                                                                                    }
                                                                                    mediaSink11111.onAudioRtp(audioStreamId11111, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink11112 = this.sink;
                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId11112 = this.id;
                                                                        format2 = framePollFirst.getFormat();
                                                                        if (format2 == null) {
                                                                            format2 = this.format;
                                                                        }
                                                                        mediaSink11112.onAudioRtp(audioStreamId11112, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    this.playingAnnounced = true;
                                                    this.sink.onBufferedAudioPlayback(true);
                                                    if (!this.closed.get()) {
                                                        if (this.rate != 0) {
                                                            if (j == this.outputGeneration) {
                                                                this.feedStartTimestamp = java.lang.Long.valueOf(framePollFirst.getTimestamp());
                                                                this.feedStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue();
                                                                this.fedSamples = 0L;
                                                                format3 = framePollFirst.getFormat();
                                                                if (format3 == null) {
                                                                    format3 = this.format;
                                                                }
                                                                this.currentFormat = format3;
                                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink11113 = this.sink;
                                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId11113 = this.id;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(format3);
                                                                mediaSink11113.onAudioStarted(audioStreamId11113, format3, (int) framePollFirst.getTimestamp());
                                                                if (!this.closed.get()) {
                                                                    format = framePollFirst.getFormat();
                                                                    if (format == null) {
                                                                        format = this.format;
                                                                    }
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                                                        this.sink.onBufferedAudioTransition("format-change");
                                                                        if (!this.closed.get()) {
                                                                            this.sink.onAudioStopped(this.id);
                                                                            if (!this.closed.get()) {
                                                                                this.currentFormat = format;
                                                                                this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                                                                if (!this.closed.get()) {
                                                                                    this.fedSamples += (long) framePollFirst.getSamples();
                                                                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink11114 = this.sink;
                                                                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId11114 = this.id;
                                                                                    format2 = framePollFirst.getFormat();
                                                                                    if (format2 == null) {
                                                                                        format2 = this.format;
                                                                                    }
                                                                                    mediaSink11114.onAudioRtp(audioStreamId11114, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        this.fedSamples += (long) framePollFirst.getSamples();
                                                                        com.shilapi.xcertplay.airplay.MediaSink mediaSink11115 = this.sink;
                                                                        com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId11115 = this.id;
                                                                        format2 = framePollFirst.getFormat();
                                                                        if (format2 == null) {
                                                                            format2 = this.format;
                                                                        }
                                                                        mediaSink11115.onAudioRtp(audioStreamId11115, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (!this.closed.get()) {
                                format = framePollFirst.getFormat();
                                if (format == null) {
                                    format = this.format;
                                }
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.currentFormat, format)) {
                                    this.sink.onBufferedAudioTransition("format-change");
                                    if (!this.closed.get()) {
                                        this.sink.onAudioStopped(this.id);
                                        if (!this.closed.get()) {
                                            this.currentFormat = format;
                                            this.sink.onAudioStarted(this.id, format, (int) framePollFirst.getTimestamp());
                                            if (!this.closed.get()) {
                                                this.fedSamples += (long) framePollFirst.getSamples();
                                                com.shilapi.xcertplay.airplay.MediaSink mediaSink11116 = this.sink;
                                                com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId11116 = this.id;
                                                format2 = framePollFirst.getFormat();
                                                if (format2 == null) {
                                                    format2 = this.format;
                                                }
                                                mediaSink11116.onAudioRtp(audioStreamId11116, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                            }
                                        }
                                    }
                                } else {
                                    this.fedSamples += (long) framePollFirst.getSamples();
                                    com.shilapi.xcertplay.airplay.MediaSink mediaSink11117 = this.sink;
                                    com.shilapi.xcertplay.airplay.AudioStreamId audioStreamId11117 = this.id;
                                    format2 = framePollFirst.getFormat();
                                    if (format2 == null) {
                                        format2 = this.format;
                                    }
                                    mediaSink11117.onAudioRtp(audioStreamId11117, format2, framePollFirst.getRtp(), (int) framePollFirst.getTimestamp());
                                }
                            }
                        }
                    }
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                }
            } catch (java.lang.InterruptedException unused) {
                return;
            } catch (java.lang.Exception e) {
                if (!this.closed.get()) {
                    com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "buffered audio feed failed", e);
                }
                close();
                return;
            }
        }
    }

    private final long fpLeadMsLocked() {
        if (this.feedStartTimestamp == null) {
            return 0L;
        }
        return ((this.fedSamples * 1000) / ((long) this.format.getSampleRate())) - ((((java.lang.Number) this.nanoTime.invoke()).longValue() - this.feedStartNs) / 1000000);
    }

    public static /* synthetic */ java.util.Map setRate$default(com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream, java.lang.Long l, int i, java.math.BigInteger bigInteger, com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor requestedAnchor, int i2, java.lang.Object obj) {
        if ((i2 & 8) != 0) {
            requestedAnchor = null;
        }
        return bufferedAudioStream.setRate(l, i, bigInteger, requestedAnchor);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e6 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:50:0x0105 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Code duplicated, block: B:54:0x0118 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0128 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0131  */
    /* JADX WARN: Code duplicated, block: B:62:0x0137 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0145 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x016c A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x018e A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0198 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01ad A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01b7 A[Catch: all -> 0x022f, TryCatch #0 {, blocks: (B:4:0x0010, B:7:0x001b, B:9:0x0025, B:12:0x002d, B:14:0x0042, B:17:0x0055, B:19:0x005d, B:22:0x007d, B:25:0x0084, B:41:0x00d5, B:27:0x0091, B:29:0x0097, B:31:0x00ae, B:30:0x00a3, B:34:0x00b7, B:40:0x00d3, B:35:0x00c7, B:39:0x00cf, B:42:0x00e6, B:47:0x00f2, B:50:0x0105, B:54:0x0118, B:56:0x011e, B:58:0x0128, B:60:0x0132, B:62:0x0137, B:63:0x013e, B:65:0x0145, B:68:0x018e, B:70:0x0198, B:72:0x019c, B:76:0x01af, B:78:0x01b3, B:80:0x01b7, B:75:0x01ad, B:81:0x01b9, B:100:0x0224, B:66:0x016c, B:82:0x01c0, B:85:0x01d6, B:87:0x01df, B:89:0x01f1, B:90:0x01f7, B:92:0x01fc, B:94:0x0209, B:96:0x0212, B:97:0x0219, B:99:0x021d, B:93:0x0205), top: B:106:0x0010 }] */
    public final java.util.Map<java.lang.String, java.lang.Object> setRate(java.lang.Long rtpTime, int newRate, java.math.BigInteger nowNtp, com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor requestedAnchor) {
        java.util.Map<java.lang.String, java.lang.Object> mapFpOpAnchorLocked;
        boolean z;
        com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame framePeekFirst;
        java.math.BigInteger bigIntegerSubtract;
        java.lang.Long lFpPosLocked = rtpTime;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nowNtp, "nowNtp");
        synchronized (this.lock) {
            mapFpOpAnchorLocked = null;
            if (!this.closed.get()) {
                if (kotlin.ranges.RangesKt.coerceIn(newRate, 0, 1) > 0) {
                    java.lang.Long l = this.feedStartTimestamp;
                    if (l != null && (lFpPosLocked == null || ((lFpPosLocked.longValue() - l.longValue()) & U32) < AAC_SAMPLES_PER_FRAME)) {
                        this.rateOnePending = false;
                        this.rateTransitionPending = false;
                        this.sink.onBufferedAudioRateChanged(1);
                        if (!this.closed.get()) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.feedStartTimestamp, l)) {
                                fpOpRetireFedLocked();
                                long jCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((((java.lang.Number) this.nanoTime.invoke()).longValue() - this.feedStartNs) / 1000000, 0L);
                                if (requestedAnchor != null) {
                                    if (lFpPosLocked == null && (lFpPosLocked = fpPosLocked()) == null) {
                                        lFpPosLocked = l;
                                    }
                                    this.anchorRtp = lFpPosLocked;
                                    this.anchorNtp = requestedAnchor.fpOpToNtp();
                                    this.anchorOverride = requestedAnchor;
                                } else if (lFpPosLocked != null) {
                                    this.anchorRtp = lFpPosLocked;
                                    if (jCoerceAtLeast <= 240) {
                                        bigIntegerSubtract = nowNtp.add(INSTANCE.millisToNtp$shared(240 - jCoerceAtLeast));
                                    } else {
                                        bigIntegerSubtract = nowNtp.subtract(INSTANCE.millisToNtp$shared(jCoerceAtLeast - 240));
                                    }
                                    this.anchorNtp = bigIntegerSubtract;
                                    this.anchorOverride = null;
                                } else {
                                    if (jCoerceAtLeast <= 240) {
                                        this.anchorRtp = l;
                                        this.anchorNtp = nowNtp.add(INSTANCE.millisToNtp$shared(240 - jCoerceAtLeast));
                                    } else {
                                        java.lang.Long lFpPosLocked2 = fpPosLocked();
                                        if (lFpPosLocked2 != null) {
                                            l = lFpPosLocked2;
                                        }
                                        this.anchorRtp = l;
                                        this.anchorNtp = nowNtp;
                                    }
                                    this.anchorOverride = null;
                                }
                                this.flushedWhilePlaying = false;
                                this.emptySinceNs = null;
                                this.rate = 1;
                                this.lock.notifyAll();
                                mapFpOpAnchorLocked = fpOpAnchorLocked();
                            } else {
                                if (this.feedStartTimestamp != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    this.rateOnePending = false;
                                    this.rateTransitionPending = false;
                                    this.sink.onBufferedAudioRateChanged(1);
                                    if (this.closed.get()) {
                                        this.sink.onBufferedAudioTransition("rate-anchor");
                                        if (this.closed.get()) {
                                            if (lFpPosLocked == null) {
                                                framePeekFirst = this.queue.peekFirst();
                                                if (framePeekFirst != null) {
                                                    lFpPosLocked = java.lang.Long.valueOf(framePeekFirst.getTimestamp());
                                                } else {
                                                    lFpPosLocked = null;
                                                }
                                            }
                                            fpRecoverFedLocked();
                                            if (lFpPosLocked != null) {
                                                fpOpDropBeforeLocked(lFpPosLocked.longValue());
                                            }
                                            fpRestartOutLocked();
                                            this.anchorRtp = lFpPosLocked;
                                            if (requestedAnchor != null) {
                                                java.math.BigInteger bigIntegerFpOpToNtp = requestedAnchor.fpOpToNtp();
                                                this.anchorNtp = bigIntegerFpOpToNtp;
                                                this.anchorOverride = requestedAnchor;
                                                this.anchorStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue() + (kotlin.ranges.RangesKt.coerceIn(INSTANCE.fpNtpDiffMs(bigIntegerFpOpToNtp, nowNtp), 0L, 10000L) * 1000000);
                                            } else {
                                                this.anchorNtp = nowNtp.add(INSTANCE.millisToNtp$shared(240L));
                                                this.anchorOverride = null;
                                                this.anchorStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue() + 240000000;
                                            }
                                            if (!z) {
                                                if (this.queue.isEmpty()) {
                                                    this.rateOnePending = true;
                                                    if (this.playingAnnounced) {
                                                        this.rateTransitionPending = true;
                                                    } else {
                                                        this.rateTransitionPending = true;
                                                    }
                                                } else {
                                                    this.rateOnePending = true;
                                                    if (this.playingAnnounced) {
                                                        this.rateTransitionPending = true;
                                                    } else {
                                                        this.rateTransitionPending = true;
                                                    }
                                                }
                                            }
                                            this.flushedWhilePlaying = false;
                                            this.emptySinceNs = null;
                                            this.rate = 1;
                                            this.lock.notifyAll();
                                            mapFpOpAnchorLocked = fpOpAnchorLocked();
                                        }
                                    }
                                } else {
                                    if (lFpPosLocked == null) {
                                        framePeekFirst = this.queue.peekFirst();
                                        if (framePeekFirst != null) {
                                            lFpPosLocked = java.lang.Long.valueOf(framePeekFirst.getTimestamp());
                                        } else {
                                            lFpPosLocked = null;
                                        }
                                    }
                                    fpRecoverFedLocked();
                                    if (lFpPosLocked != null) {
                                        fpOpDropBeforeLocked(lFpPosLocked.longValue());
                                    }
                                    fpRestartOutLocked();
                                    this.anchorRtp = lFpPosLocked;
                                    if (requestedAnchor != null) {
                                        java.math.BigInteger bigIntegerFpOpToNtp2 = requestedAnchor.fpOpToNtp();
                                        this.anchorNtp = bigIntegerFpOpToNtp2;
                                        this.anchorOverride = requestedAnchor;
                                        this.anchorStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue() + (kotlin.ranges.RangesKt.coerceIn(INSTANCE.fpNtpDiffMs(bigIntegerFpOpToNtp2, nowNtp), 0L, 10000L) * 1000000);
                                    } else {
                                        this.anchorNtp = nowNtp.add(INSTANCE.millisToNtp$shared(240L));
                                        this.anchorOverride = null;
                                        this.anchorStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue() + 240000000;
                                    }
                                    if (!z) {
                                        if (this.queue.isEmpty()) {
                                            this.rateOnePending = true;
                                            if (this.playingAnnounced) {
                                                this.rateTransitionPending = true;
                                            } else {
                                                this.rateTransitionPending = true;
                                            }
                                        } else {
                                            this.rateOnePending = true;
                                            if (this.playingAnnounced) {
                                                this.rateTransitionPending = true;
                                            } else {
                                                this.rateTransitionPending = true;
                                            }
                                        }
                                    }
                                    this.flushedWhilePlaying = false;
                                    this.emptySinceNs = null;
                                    this.rate = 1;
                                    this.lock.notifyAll();
                                    mapFpOpAnchorLocked = fpOpAnchorLocked();
                                }
                            }
                        }
                    } else {
                        if (this.feedStartTimestamp != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            this.rateOnePending = false;
                            this.rateTransitionPending = false;
                            this.sink.onBufferedAudioRateChanged(1);
                            if (this.closed.get()) {
                                this.sink.onBufferedAudioTransition("rate-anchor");
                                if (this.closed.get()) {
                                    if (lFpPosLocked == null && (lFpPosLocked = fpPosLocked()) == null) {
                                        framePeekFirst = this.queue.peekFirst();
                                        if (framePeekFirst != null) {
                                            lFpPosLocked = java.lang.Long.valueOf(framePeekFirst.getTimestamp());
                                        } else {
                                            lFpPosLocked = null;
                                        }
                                    }
                                    fpRecoverFedLocked();
                                    if (lFpPosLocked != null) {
                                        fpOpDropBeforeLocked(lFpPosLocked.longValue());
                                    }
                                    fpRestartOutLocked();
                                    this.anchorRtp = lFpPosLocked;
                                    if (requestedAnchor != null) {
                                        java.math.BigInteger bigIntegerFpOpToNtp3 = requestedAnchor.fpOpToNtp();
                                        this.anchorNtp = bigIntegerFpOpToNtp3;
                                        this.anchorOverride = requestedAnchor;
                                        this.anchorStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue() + (kotlin.ranges.RangesKt.coerceIn(INSTANCE.fpNtpDiffMs(bigIntegerFpOpToNtp3, nowNtp), 0L, 10000L) * 1000000);
                                    } else {
                                        this.anchorNtp = nowNtp.add(INSTANCE.millisToNtp$shared(240L));
                                        this.anchorOverride = null;
                                        this.anchorStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue() + 240000000;
                                    }
                                    if (!z) {
                                        if (this.queue.isEmpty() && this.probe == null) {
                                            this.rateOnePending = false;
                                            this.sink.onBufferedAudioRateChanged(1);
                                            if (this.closed.get()) {
                                            }
                                        } else {
                                            this.rateOnePending = true;
                                        }
                                        if (this.playingAnnounced || this.drainedAnnounced) {
                                            this.rateTransitionPending = true;
                                        }
                                    }
                                    this.flushedWhilePlaying = false;
                                    this.emptySinceNs = null;
                                    this.rate = 1;
                                    this.lock.notifyAll();
                                    mapFpOpAnchorLocked = fpOpAnchorLocked();
                                }
                            }
                        } else {
                            if (lFpPosLocked == null) {
                                framePeekFirst = this.queue.peekFirst();
                                if (framePeekFirst != null) {
                                    lFpPosLocked = java.lang.Long.valueOf(framePeekFirst.getTimestamp());
                                } else {
                                    lFpPosLocked = null;
                                }
                            }
                            fpRecoverFedLocked();
                            if (lFpPosLocked != null) {
                                fpOpDropBeforeLocked(lFpPosLocked.longValue());
                            }
                            fpRestartOutLocked();
                            this.anchorRtp = lFpPosLocked;
                            if (requestedAnchor != null) {
                                java.math.BigInteger bigIntegerFpOpToNtp4 = requestedAnchor.fpOpToNtp();
                                this.anchorNtp = bigIntegerFpOpToNtp4;
                                this.anchorOverride = requestedAnchor;
                                this.anchorStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue() + (kotlin.ranges.RangesKt.coerceIn(INSTANCE.fpNtpDiffMs(bigIntegerFpOpToNtp4, nowNtp), 0L, 10000L) * 1000000);
                            } else {
                                this.anchorNtp = nowNtp.add(INSTANCE.millisToNtp$shared(240L));
                                this.anchorOverride = null;
                                this.anchorStartNs = ((java.lang.Number) this.nanoTime.invoke()).longValue() + 240000000;
                            }
                            if (!z) {
                                if (this.queue.isEmpty()) {
                                    this.rateOnePending = true;
                                    if (this.playingAnnounced) {
                                        this.rateTransitionPending = true;
                                    } else {
                                        this.rateTransitionPending = true;
                                    }
                                } else {
                                    this.rateOnePending = true;
                                    if (this.playingAnnounced) {
                                        this.rateTransitionPending = true;
                                    } else {
                                        this.rateTransitionPending = true;
                                    }
                                }
                            }
                            this.flushedWhilePlaying = false;
                            this.emptySinceNs = null;
                            this.rate = 1;
                            this.lock.notifyAll();
                            mapFpOpAnchorLocked = fpOpAnchorLocked();
                        }
                    }
                } else {
                    this.rateOnePending = false;
                    this.rateTransitionPending = false;
                    this.flushedWhilePlaying = false;
                    this.emptySinceNs = null;
                    this.sink.onBufferedAudioRateChanged(0);
                    if (!this.closed.get()) {
                        java.lang.Long lFpPosLocked3 = fpPosLocked();
                        fpRecoverFedLocked();
                        if (lFpPosLocked3 != null) {
                            long jLongValue = lFpPosLocked3.longValue();
                            this.anchorRtp = java.lang.Long.valueOf(jLongValue);
                            if (getUsesEnhancedTransport$shared()) {
                                fpDropQueuedBeforeLocked(jLongValue);
                                this.flushUntil = null;
                            } else {
                                fpOpDropBeforeLocked(jLongValue);
                            }
                        }
                        if (requestedAnchor != null) {
                            this.anchorNtp = requestedAnchor.fpOpToNtp();
                            this.anchorOverride = requestedAnchor;
                        } else {
                            this.anchorNtp = nowNtp;
                            this.anchorOverride = null;
                        }
                        fpRestartOutLocked();
                        this.rate = 0;
                        if (this.drainedAnnounced) {
                            this.drainedAnnounced = false;
                            this.sink.onBufferedAudioDrained(false);
                        }
                        if (this.playingAnnounced) {
                            this.playingAnnounced = false;
                            this.sink.onBufferedAudioPlayback(false);
                        }
                        this.lock.notifyAll();
                        mapFpOpAnchorLocked = fpOpAnchorLocked();
                    }
                }
            }
        }
        return mapFpOpAnchorLocked;
    }

    public final java.util.Map<java.lang.String, java.lang.Object> anchor() {
        java.util.Map<java.lang.String, java.lang.Object> mapFpOpAnchorLocked;
        synchronized (this.lock) {
            mapFpOpAnchorLocked = fpOpAnchorLocked();
        }
        return mapFpOpAnchorLocked;
    }

    public final void flush(java.lang.Long untilTimestamp) {
        synchronized (this.lock) {
            if (!this.closed.get()) {
                if (this.rate > 0 && this.feedStartTimestamp != null) {
                    this.sink.onBufferedAudioTransition("flush");
                }
                if (!this.closed.get()) {
                    fpRecoverFedLocked();
                    if (untilTimestamp != null) {
                        fpOpDropBeforeLocked(untilTimestamp.longValue());
                    }
                    fpRestartOutLocked();
                    if (this.rate > 0 && this.playingAnnounced) {
                        this.flushedWhilePlaying = true;
                        if (!this.drainedAnnounced && this.queue.isEmpty() && this.fed.isEmpty() && this.emptySinceNs == null) {
                            this.emptySinceNs = (java.lang.Long) this.nanoTime.invoke();
                        }
                    }
                    this.lock.notifyAll();
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    public final void fpDrainEnhanced(java.util.Map<java.lang.String, ? extends java.lang.Object> map) {
        final java.lang.Integer numValueOf;
        final java.lang.Integer numValueOf2;
        final java.lang.Long lValueOf;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "body");
        synchronized (this.lock) {
            if (!this.closed.get()) {
                if (this.rate > 0 && this.feedStartTimestamp != null) {
                    this.sink.onBufferedAudioTransition("flush-enhanced");
                }
                if (!this.closed.get()) {
                    java.lang.Object obj = map.get("flushUntilSeq");
                    java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
                    if (number != null) {
                        numValueOf = java.lang.Integer.valueOf(number.intValue());
                        int iIntValue = numValueOf.intValue();
                        if (iIntValue < 0 || iIntValue >= 16777216) {
                            numValueOf = null;
                        }
                    } else {
                        numValueOf = null;
                    }
                    java.lang.Object obj2 = map.get("flushFromSeq");
                    java.lang.Number number2 = obj2 instanceof java.lang.Number ? (java.lang.Number) obj2 : null;
                    if (number2 != null) {
                        numValueOf2 = java.lang.Integer.valueOf(number2.intValue());
                        int iIntValue2 = numValueOf2.intValue();
                        if (iIntValue2 < 0 || iIntValue2 >= 16777216) {
                            numValueOf2 = null;
                        }
                    } else {
                        numValueOf2 = null;
                    }
                    java.lang.Object obj3 = map.get("flushUntilTS");
                    java.lang.Number number3 = obj3 instanceof java.lang.Number ? (java.lang.Number) obj3 : null;
                    if (number3 != null) {
                        lValueOf = java.lang.Long.valueOf(number3.longValue());
                    } else {
                        java.lang.Object obj4 = map.get("flushUntilMediaTimeValue");
                        java.lang.Number number4 = obj4 instanceof java.lang.Number ? (java.lang.Number) obj4 : null;
                        if (number4 != null) {
                            long jLongValue = number4.longValue();
                            com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.Companion companion = com.shilapi.xcertplay.airplay.EnhancedAudioReceiver.INSTANCE;
                            java.lang.Object obj5 = map.get("flushUntilMediaTimeScale");
                            java.lang.Number number5 = obj5 instanceof java.lang.Number ? (java.lang.Number) obj5 : null;
                            lValueOf = java.lang.Long.valueOf(companion.fpMediaClkToRtp(jLongValue, number5 != null ? number5.intValue() : this.format.getSampleRate()));
                        } else {
                            lValueOf = null;
                        }
                    }
                    fpRecoverFedLocked();
                    if (numValueOf == null && lValueOf == null) {
                        this.queue.clear();
                        this.enhancedKeys.clear();
                        this.queuedBytes = 0L;
                        this.bufferedSamples = 0L;
                        this.flushUntil = null;
                    } else {
                        if (numValueOf2 == null) {
                            this.discardedSequenceUntil = numValueOf != null ? java.lang.Integer.valueOf((numValueOf.intValue() + 1) & 16777215) : null;
                        }
                        kotlin.collections.CollectionsKt.removeAll(this.queue, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.BufferedAudioStream$$ExternalSyntheticLambda4
                            public final java.lang.Object invoke(java.lang.Object obj6) {
                                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.airplay.BufferedAudioStream.flushEnhanced$lambda$39$lambda$38(numValueOf, numValueOf2, lValueOf, this, (com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame) obj6));
                            }
                        });
                        if (numValueOf != null) {
                            if (numValueOf2 == null) {
                                this.flushUntil = null;
                            }
                        } else if (numValueOf2 == null && lValueOf != null) {
                            this.flushUntil = lValueOf;
                        }
                    }
                    fpRestartOutLocked();
                    if (this.rate > 0 && this.playingAnnounced) {
                        this.flushedWhilePlaying = true;
                        if (!this.drainedAnnounced && this.queue.isEmpty() && this.fed.isEmpty() && this.emptySinceNs == null) {
                            this.emptySinceNs = (java.lang.Long) this.nanoTime.invoke();
                        }
                    }
                    this.log.invoke("APAP transport: flush untilSequence=" + numValueOf + " fromSequence=" + numValueOf2 + " untilRtp=" + lValueOf + " queuedPackets=" + this.queue.size());
                    this.lock.notifyAll();
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public static final boolean flushEnhanced$lambda$39$lambda$38(java.lang.Integer num, java.lang.Integer num2, java.lang.Long l, com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream, com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame frame) {
        boolean z = true;
        if (num != null) {
            int sequence = (frame.getSequence() - num.intValue()) & 16777215;
            if ((sequence != 0 && sequence < 8388608) || (num2 != null && (16777215 & (frame.getSequence() - num2.intValue())) >= 8388608)) {
                z = false;
            }
        } else if (l != null) {
            if (!bufferedAudioStream.fpVerifyStaleTimestampLocked(frame.getTimestamp(), l.longValue())) {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            bufferedAudioStream.queuedBytes -= (long) frame.getRtp().length;
            bufferedAudioStream.bufferedSamples -= (long) frame.getSamples();
            java.util.HashSet<java.lang.Long> hashSet = bufferedAudioStream.enhancedKeys;
            kotlin.jvm.internal.Intrinsics.checkNotNull(frame);
            hashSet.remove(java.lang.Long.valueOf(bufferedAudioStream.fpSliceTok(frame)));
        }
        return z;
    }

    public final java.util.Map<java.lang.String, java.lang.Object> feedback(java.math.BigInteger nowNtp, java.lang.Object connectionId) {
        java.util.LinkedHashMap linkedHashMapLinkedMapOf;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nowNtp, "nowNtp");
        synchronized (this.lock) {
            linkedHashMapLinkedMapOf = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("type", java.lang.Integer.valueOf(this.format.getPayloadType())), kotlin.TuplesKt.to("sampleRate", java.lang.Integer.valueOf(this.format.getSampleRate()))});
            java.lang.Long lFpPosLocked = fpPosLocked();
            if (lFpPosLocked != null) {
                lFpPosLocked.longValue();
                if (connectionId == null) {
                    connectionId = 0L;
                }
                linkedHashMapLinkedMapOf.put("streamConnectionID", com.shilapi.xcertplay.airplay.CarPlayMediaEngineKt.fpOpUnsignedPlistInteger(connectionId));
                linkedHashMapLinkedMapOf.put("timestamp", nowNtp);
                linkedHashMapLinkedMapOf.put("timestampRawNs", this.nanoTime.invoke());
                linkedHashMapLinkedMapOf.put("sampleTime", lFpPosLocked);
            }
        }
        return linkedHashMapLinkedMapOf;
    }

    public final java.lang.String feedbackDiagnosticSummary$shared() {
        java.lang.String str;
        synchronized (this.lock) {
            java.lang.Object objFpPosLocked = fpPosLocked();
            long sampleRate = (this.bufferedSamples * 1000) / ((long) this.format.getSampleRate());
            int i = this.rate;
            if (objFpPosLocked == null) {
                objFpPosLocked = "none";
            }
            boolean z = this.feedStartTimestamp != null;
            str = "rate=" + i + " sampleTime=" + objFpPosLocked + " feeding=" + z + " queuedPackets=" + this.queue.size() + " queuedMs=" + sampleRate;
        }
        return str;
    }

    private final java.lang.Long fpPosLocked() {
        java.lang.Long l = this.feedStartTimestamp;
        if (l != null && this.rate > 0) {
            return java.lang.Long.valueOf((l.longValue() + ((java.lang.Math.max(0L, ((((java.lang.Number) this.nanoTime.invoke()).longValue() - this.feedStartNs) / 1000000) - 240) * ((long) this.format.getSampleRate())) / 1000)) & U32);
        }
        java.lang.Long l2 = this.anchorRtp;
        if (l2 == null || this.rate <= 0) {
            return l2;
        }
        return java.lang.Long.valueOf((l2.longValue() + ((java.lang.Math.max(0L, (((java.lang.Number) this.nanoTime.invoke()).longValue() - this.anchorStartNs) / 1000000) * ((long) this.format.getSampleRate())) / 1000)) & U32);
    }

    private final java.util.Map<java.lang.String, java.lang.Object> fpOpAnchorLocked() {
        java.lang.Long l = this.anchorRtp;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        java.math.BigInteger bigInteger = this.anchorNtp;
        if (bigInteger == null) {
            return null;
        }
        com.shilapi.xcertplay.airplay.BufferedAudioStream.RequestedAnchor requestedAnchor = this.anchorOverride;
        if (requestedAnchor == null) {
            return INSTANCE.anchorPlist$shared(jLongValue, bigInteger, this.rate);
        }
        java.util.LinkedHashMap linkedHashMapLinkedMapOf = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("rtpTime", java.lang.Long.valueOf(jLongValue & U32)), kotlin.TuplesKt.to("networkTimeSecs", java.lang.Long.valueOf(requestedAnchor.fpFetchNetClkSecs())), kotlin.TuplesKt.to("networkTimeFrac", requestedAnchor.fpFetchNetClkFrac()), kotlin.TuplesKt.to("rate", java.lang.Integer.valueOf(this.rate))});
        java.lang.Object objFpFetchTimelineUid = requestedAnchor.fpFetchTimelineUid();
        if (objFpFetchTimelineUid != null) {
            linkedHashMapLinkedMapOf.put("networkTimeTimelineID", objFpFetchTimelineUid);
        }
        java.lang.Object flags = requestedAnchor.getFlags();
        if (flags != null) {
            linkedHashMapLinkedMapOf.put("networkTimeFlags", flags);
        }
        return linkedHashMapLinkedMapOf;
    }

    private final boolean fpVerifyStaleTimestampLocked(long j, long j2) {
        if (!getUsesEnhancedTransport$shared()) {
            return INSTANCE.before$shared(j, j2);
        }
        long sampleRate = (((long) this.format.getSampleRate()) * MAX_BUFFER_MILLIS) / 1000;
        long j3 = U32 & (j2 - j);
        return 1 <= j3 && j3 <= sampleRate;
    }

    private final void fpDropQueuedBeforeLocked(long j) {
        while (true) {
            com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame framePeekFirst = this.queue.peekFirst();
            if (framePeekFirst == null || !fpVerifyStaleTimestampLocked(framePeekFirst.getTimestamp(), j)) {
                break;
            }
            com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame framePollFirst = this.queue.pollFirst();
            kotlin.jvm.internal.Intrinsics.checkNotNull(framePollFirst);
            com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame frame = framePollFirst;
            this.queuedBytes -= (long) frame.getRtp().length;
            this.bufferedSamples -= (long) frame.getSamples();
            if (getUsesEnhancedTransport$shared()) {
                this.enhancedKeys.remove(java.lang.Long.valueOf(fpSliceTok(frame)));
            }
        }
        this.lock.notifyAll();
    }

    private final void fpOpDropBeforeLocked(long j) {
        this.flushUntil = java.lang.Long.valueOf(j);
        fpDropQueuedBeforeLocked(j);
    }

    private final void fpOpRetireFedLocked() {
        java.lang.Long lFpPosLocked = fpPosLocked();
        if (lFpPosLocked != null) {
            long jLongValue = lFpPosLocked.longValue();
            while (true) {
                com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame framePeekFirst = this.fed.peekFirst();
                if (framePeekFirst == null) {
                    break;
                }
                long timestamp = (framePeekFirst.getTimestamp() + ((long) framePeekFirst.getSamples())) & U32;
                if (timestamp != jLongValue && !INSTANCE.before$shared(timestamp, jLongValue)) {
                    break;
                }
                com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame frameRemoveFirst = this.fed.removeFirst();
                this.queuedBytes -= (long) frameRemoveFirst.getRtp().length;
                this.bufferedSamples -= (long) frameRemoveFirst.getSamples();
                if (getUsesEnhancedTransport$shared()) {
                    java.util.HashSet<java.lang.Long> hashSet = this.enhancedKeys;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(frameRemoveFirst);
                    hashSet.remove(java.lang.Long.valueOf(fpSliceTok(frameRemoveFirst)));
                }
            }
            this.lock.notifyAll();
        }
    }

    private final void fpRecoverFedLocked() {
        while (!this.fed.isEmpty()) {
            this.queue.addFirst(this.fed.removeLast());
        }
    }

    private final void fpRestartOutLocked() {
        java.lang.Object obj;
        this.outputGeneration++;
        if (this.feedStartTimestamp != null) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream = this;
                this.sink.onAudioStopped(this.id);
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                this.log.invoke("Buffered audio: output cleanup failed (" + th2.getClass().getSimpleName() + ")");
            }
        }
        this.feedStartTimestamp = null;
        this.fedSamples = 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        kotlin.Unit unit;
        this.closed.set(true);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream = this;
            this.server.close();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        synchronized (this.lock) {
            if (this.cleanupStarted) {
                return;
            }
            this.cleanupStarted = true;
            try {
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.airplay.BufferedAudioStream bufferedAudioStream2 = this;
                    java.net.Socket socket = this.client;
                    if (socket != null) {
                        socket.close();
                        unit = kotlin.Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    kotlin.Result.constructor-impl(unit);
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
                this.client = null;
                this.queue.clear();
                this.fed.clear();
                this.enhancedKeys.clear();
                this.queuedBytes = 0L;
                this.bufferedSamples = 0L;
                boolean z = this.rate > 0;
                this.rate = 0;
                this.rateOnePending = false;
                this.rateTransitionPending = false;
                this.flushedWhilePlaying = false;
                this.emptySinceNs = null;
                fpRestartOutLocked();
                if (this.drainedAnnounced) {
                    this.drainedAnnounced = false;
                    this.sink.onBufferedAudioDrained(false);
                }
                if (z && this.playingAnnounced) {
                    this.sink.onBufferedAudioPlayback(false);
                }
                this.playingAnnounced = false;
                com.shilapi.xcertplay.airplay.EnhancedAudioReceiver enhancedAudioReceiver = this.enhanced;
                if (enhancedAudioReceiver != null) {
                    enhancedAudioReceiver.close();
                }
                this.outputCleanupComplete = true;
                this.lock.notifyAll();
                kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
            } catch (java.lang.Throwable th3) {
                com.shilapi.xcertplay.airplay.EnhancedAudioReceiver enhancedAudioReceiver2 = this.enhanced;
                if (enhancedAudioReceiver2 != null) {
                    enhancedAudioReceiver2.close();
                }
                this.outputCleanupComplete = true;
                this.lock.notifyAll();
                throw th3;
            }
        }
    }

    /* JADX INFO: compiled from: BufferedAudioStream.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0002\b J3\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0007H\u0000¢\u0006\u0002\b'J\u0015\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\u000bH\u0000¢\u0006\u0002\b*J\u0018\u0010+\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020%H\u0002J\u001d\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000bH\u0000¢\u0006\u0002\b2J\u0018\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedAudioStream$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "STREAM_TYPE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "AUDIO_BUFFER_BYTES", "MAX_BUFFER_PACKETS", "AAC_SAMPLES_PER_FRAME", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_BUFFER_MILLIS", "PACED_FILL_FLOOR_MILLIS", "PCM_PACED_FILL_FLOOR_MILLIS", "FILL_RATE_MULTIPLE", "LEAD_MILLIS", "START_LATENCY_MILLIS", "DRAIN_GRACE_NS", "FEED_POLL_MILLIS", "STATS_WINDOW_NS", "LENGTH_BYTES", "RTP_HEADER", "NONCE_BYTES", "TAG_BYTES", "U32", "NTP_UNIX_OFFSET", "open", "Lcom/shilapi/xcertplay/airplay/BufferedAudioStream$Frame;", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "body", "open$shared", "anchorPlist", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rtp", "ntp", "Ljava/math/BigInteger;", "rate", "anchorPlist$shared", "millisToNtp", "millis", "millisToNtp$shared", "ntpDiffMillis", "targetNtp", "nowNtp", "before", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "a", "b", "before$shared", "u32", "bytes", "offset", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean before$shared(long a, long b) {
            return ((a - b) & com.shilapi.xcertplay.airplay.BufferedAudioStream.U32) >= 2147483648L;
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame open$shared(byte[] key, byte[] body) {
            java.lang.Object obj;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
            if (body.length < 36 || (body[0] & 255) != 128) {
                return null;
            }
            int length = body.length - 8;
            byte[] bArr = new byte[12];
            kotlin.collections.ArraysKt.copyInto(body, bArr, 4, length, body.length);
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.airplay.BufferedAudioStream.Companion companion2 = this;
                obj = kotlin.Result.constructor-impl(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpChachaEnterCore(key, bArr, kotlin.collections.ArraysKt.copyOfRange(body, 12, length), kotlin.collections.ArraysKt.copyOfRange(body, 4, 12)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            byte[] bArr2 = (byte[]) obj;
            if (bArr2 == null) {
                return null;
            }
            int i = ((body[2] & 255) << 8) | (body[3] & 255);
            long jU32 = u32(body, 4);
            byte[] bArrCopyOf = java.util.Arrays.copyOf(body, 12);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return new com.shilapi.xcertplay.airplay.BufferedAudioStream.Frame(i, jU32, kotlin.collections.ArraysKt.plus(bArrCopyOf, bArr2), null, 0, 24, null);
        }

        public final java.util.Map<java.lang.String, java.lang.Object> anchorPlist$shared(long rtp, java.math.BigInteger ntp, int rate) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ntp, "ntp");
            return kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("rtpTime", java.lang.Long.valueOf(rtp & com.shilapi.xcertplay.airplay.BufferedAudioStream.U32)), kotlin.TuplesKt.to("networkTimeSecs", java.lang.Long.valueOf(ntp.shiftRight(32).longValue() - com.shilapi.xcertplay.airplay.BufferedAudioStream.NTP_UNIX_OFFSET)), kotlin.TuplesKt.to("networkTimeFrac", ntp.and(java.math.BigInteger.valueOf(com.shilapi.xcertplay.airplay.BufferedAudioStream.U32)).shiftLeft(32)), kotlin.TuplesKt.to("rate", java.lang.Integer.valueOf(rate))});
        }

        public final java.math.BigInteger millisToNtp$shared(long millis) {
            java.math.BigInteger bigIntegerDivide = java.math.BigInteger.valueOf(millis).shiftLeft(32).divide(java.math.BigInteger.valueOf(1000L));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bigIntegerDivide, "divide(...)");
            return bigIntegerDivide;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long fpNtpDiffMs(java.math.BigInteger bigInteger, java.math.BigInteger bigInteger2) {
            return bigInteger.subtract(bigInteger2).multiply(java.math.BigInteger.valueOf(1000L)).shiftRight(32).longValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long u32(byte[] bytes, int offset) {
            return (((long) bytes[offset + 3]) & 255) | ((((long) bytes[offset]) & 255) << 24) | ((((long) bytes[offset + 1]) & 255) << 16) | ((((long) bytes[offset + 2]) & 255) << 8);
        }
    }
}
