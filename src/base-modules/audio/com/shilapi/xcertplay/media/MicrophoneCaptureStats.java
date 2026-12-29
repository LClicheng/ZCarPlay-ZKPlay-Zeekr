package com.shilapi.xcertplay.media;

import com.shilapi.xcertplay.airplay.MicrophoneConfig;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MicrophoneCaptureStats.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 P2\u00020\u0001:\u0001PB3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010(J.\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020!2\u0006\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020!J\u000e\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020!J\u0006\u00101\u001a\u00020\u0007J\u000e\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020!J\u0016\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u0002062\u0006\u00103\u001a\u00020!J\u000e\u00107\u001a\u00020\u00072\u0006\u00105\u001a\u000206J\u0016\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020!2\u0006\u0010:\u001a\u00020!J\u000e\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\nJ\u0006\u0010=\u001a\u00020\u0007J\u0006\u0010>\u001a\u00020\u0007J%\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020!2\u0006\u0010A\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010BJ+\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020E2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010G2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010IJ6\u0010J\u001a\u00020\u00072\b\b\u0002\u0010K\u001a\u00020L2\u0012\b\u0002\u0010'\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010\t2\u0010\b\u0002\u0010M\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tJ\u0010\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u0006H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0004\n\u0002\u0010%¨\u0006Q"}, d2 = {"Lcom/shilapi/xcertplay/media/MicrophoneCaptureStats;", "", "config", "Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "report", "Lkotlin/Function1;", "", "", "nowNs", "Lkotlin/Function0;", "", "<init>", "(Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "type", "format", "metadata", "windowStart", "readStart", "capturedBytes", "reads", "zeroReads", "readErrors", "readMaxNs", "processingMaxNs", "processingTotalNs", "encodedFrames", "emptyEncodedFrames", "udpSent", "sendErrors", "lastSentNs", "Ljava/lang/Long;", "sendGapMaxNs", "peakSample", "", "rawPeakSample", "zeroPcmReads", "routedDeviceType", "Ljava/lang/Integer;", "started", "routeType", "(Ljava/lang/Integer;)V", "recorderReady", "state", "recordingState", "rate", "channels", "encoding", "useSource", "source", "reading", "read", "count", "capturedPcm", "pcm", "", "level", "encoded", "frameCount", "emptyCount", "processedFrame", "elapsedNs", "sent", "sendFailed", "restarted", "attempt", "reason", "(ILjava/lang/String;Ljava/lang/Integer;)V", "failure", "stage", "Lcom/shilapi/xcertplay/media/MicrophoneFailureStage;", "error", "", "code", "(Lcom/shilapi/xcertplay/media/MicrophoneFailureStage;Ljava/lang/Throwable;Ljava/lang/Integer;)V", "flush", "ended", "", "silence", "emit", "message", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MicrophoneCaptureStats {
    private static final long REPORT_INTERVAL_NS = 5000000000L;
    private long capturedBytes;
    private long emptyEncodedFrames;
    private long encodedFrames;
    private final String format;
    private Long lastSentNs;
    private String metadata;
    private final Function0<Long> nowNs;
    private int peakSample;
    private long processingMaxNs;
    private long processingTotalNs;
    private int rawPeakSample;
    private long readErrors;
    private long readMaxNs;
    private long readStart;
    private long reads;
    private final Function1<String, Unit> report;
    private Integer routedDeviceType;
    private long sendErrors;
    private long sendGapMaxNs;
    private final String type;
    private long udpSent;
    private long windowStart;
    private long zeroPcmReads;
    private long zeroReads;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Map<Integer, String> SOURCE_NAMES = MapsKt.mapOf(new Pair[]{TuplesKt.to(0, "DEFAULT"), TuplesKt.to(1, "MIC"), TuplesKt.to(2, "VOICE_UPLINK"), TuplesKt.to(3, "VOICE_DOWNLINK"), TuplesKt.to(4, "VOICE_CALL"), TuplesKt.to(5, "CAMCORDER"), TuplesKt.to(6, "VOICE_RECOGNITION"), TuplesKt.to(7, "VOICE_COMMUNICATION"), TuplesKt.to(8, "REMOTE_SUBMIX"), TuplesKt.to(9, "UNPROCESSED"), TuplesKt.to(1999, "HOTWORD")});

    /* JADX WARN: Multi-variable type inference failed */
    public MicrophoneCaptureStats(MicrophoneConfig microphoneConfig, Function1<? super String, Unit> function1, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(microphoneConfig, "config");
        Intrinsics.checkNotNullParameter(function1, "report");
        Intrinsics.checkNotNullParameter(function0, "nowNs");
        this.report = function1;
        this.nowNs = function0;
        Companion companion = INSTANCE;
        this.type = (String) companion.fpKindAndOrigin(microphoneConfig.getAudioType()).getFirst();
        this.format = companion.format(microphoneConfig);
        this.metadata = companion.metadata(microphoneConfig);
        long jLongValue = ((Number) function0.invoke()).longValue();
        this.windowStart = jLongValue;
        this.readStart = jLongValue;
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.media.MicrophoneCaptureStats$1, reason: invalid class name */
    /* JADX INFO: compiled from: MicrophoneCaptureStats.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "nanoTime", "nanoTime()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m17invoke() {
            return Long.valueOf(System.nanoTime());
        }
    }

    public /* synthetic */ MicrophoneCaptureStats(MicrophoneConfig microphoneConfig, Function1 function1, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(microphoneConfig, function1, (i & 4) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final void started(Integer routeType) {
        this.routedDeviceType = routeType;
        String str = this.metadata;
        Object obj = routeType;
        if (routeType == null) {
            obj = "unknown";
        }
        emit("Microphone: start " + str + " routedDeviceType=" + obj);
    }

    public final void fpRecorderPrimed(int i, int i2, int i3, int i4, int i5) {
        emit("Microphone: recorder " + this.metadata + " state=" + i + " recordingState=" + i2 + " actualRate=" + i3 + " actualChannels=" + i4 + " encoding=" + i5);
    }

    public final void fpUseOrigin(int i) {
        this.metadata = "type=" + this.type + " source=" + INSTANCE.sourceName$shared(i) + " " + this.format;
    }

    public final void reading() {
        this.readStart = ((Number) this.nowNs.invoke()).longValue();
    }

    public final void read(int count) {
        this.reads++;
        this.readMaxNs = Math.max(this.readMaxNs, RangesKt.coerceAtLeast(((Number) this.nowNs.invoke()).longValue() - this.readStart, 0L));
        if (count > 0) {
            this.capturedBytes += (long) count;
        } else if (count == 0) {
            this.zeroReads++;
        } else {
            this.readErrors++;
        }
    }

    public final void fpOpCapturedPcm(byte[] bArr, int i) {
        Intrinsics.checkNotNullParameter(bArr, "pcm");
        int i2 = 0;
        int iCoerceIn = RangesKt.coerceIn(i, 0, bArr.length);
        if (iCoerceIn == 0) {
            return;
        }
        int iMax = 0;
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iCoerceIn) {
                break;
            }
            iMax = Math.max(iMax, Math.abs((bArr[i3] << 8) | (bArr[i2] & 255)));
            i2 += 2;
        }
        this.rawPeakSample = Math.max(this.rawPeakSample, iMax);
        if (iMax == 0) {
            this.zeroPcmReads++;
        }
    }

    public final void level(byte[] pcm) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= pcm.length) {
                return;
            }
            this.peakSample = Math.max(this.peakSample, Math.abs((pcm[i2] << 8) | (pcm[i] & 255)));
            i += 2;
        }
    }

    public final void encoded(int frameCount, int emptyCount) {
        this.encodedFrames += (long) RangesKt.coerceAtLeast(frameCount, 0);
        this.emptyEncodedFrames += (long) RangesKt.coerceAtLeast(emptyCount, 0);
    }

    public final void fpProcessedSlice(long j) {
        long jCoerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
        this.processingMaxNs = Math.max(this.processingMaxNs, jCoerceAtLeast);
        this.processingTotalNs += jCoerceAtLeast;
    }

    public final void sent() {
        long jLongValue = ((Number) this.nowNs.invoke()).longValue();
        Long l = this.lastSentNs;
        if (l != null) {
            this.sendGapMaxNs = Math.max(this.sendGapMaxNs, RangesKt.coerceAtLeast(jLongValue - l.longValue(), 0L));
        }
        this.lastSentNs = Long.valueOf(jLongValue);
        this.udpSent++;
    }

    public final void fpTransmitFailed() {
        this.sendErrors++;
    }

    public final void fpOpRestarted(int i, String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "reason");
        String str2 = this.metadata;
        Object obj = num;
        if (num == null) {
            obj = "unknown";
        }
        emit("Microphone: recording restarted " + str2 + " attempt=" + i + " reason=" + str + " routedDeviceType=" + obj);
    }

    public static /* synthetic */ void failure$default(MicrophoneCaptureStats microphoneCaptureStats, MicrophoneFailureStage microphoneFailureStage, Throwable th, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        microphoneCaptureStats.failure(microphoneFailureStage, th, num);
    }

    public final void failure(MicrophoneFailureStage stage, Throwable error, Integer code) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        emit(INSTANCE.fpFailurePacket(this.metadata, stage, error, code));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void flush$default(MicrophoneCaptureStats microphoneCaptureStats, boolean z, Function0 function0, Function0 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        microphoneCaptureStats.flush(z, function0, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void flush(boolean ended, Function0<Integer> routeType, Function0<String> silence) {
        Object obj;
        Object obj2;
        long jLongValue = ((Number) this.nowNs.invoke()).longValue();
        if (ended || jLongValue - this.windowStart >= 5000000000L) {
            if (routeType != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    MicrophoneCaptureStats microphoneCaptureStats = this;
                    obj = Result.constructor-impl((Integer) routeType.invoke());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = null;
                }
                this.routedDeviceType = (Integer) obj;
            }
            Object obj3 = "";
            if (this.peakSample <= 0 && silence != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    MicrophoneCaptureStats microphoneCaptureStats2 = this;
                    obj2 = Result.constructor-impl(" " + silence.invoke());
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                obj3 = (String) (Result.isFailure-impl(obj2) ? "" : obj2);
            }
            String str = this.metadata;
            Object obj4 = this.routedDeviceType;
            if (obj4 == null) {
                obj4 = "unknown";
            }
            long j = this.capturedBytes;
            long j2 = this.reads;
            long j3 = this.zeroReads;
            long j4 = this.readErrors;
            long j5 = 1000000;
            long j6 = this.readMaxNs / j5;
            long j7 = this.zeroPcmReads;
            Companion companion5 = INSTANCE;
            String str2 = obj3;
            emit("Microphone: stats " + str + " routedDeviceType=" + obj4 + " captureBytes=" + j + " reads=" + j2 + " zeroReads=" + j3 + " readErrors=" + j4 + " readMaxMs=" + j6 + " zeroPcmReads=" + j7 + " rawPeakDbfs=" + companion5.peakDbfs$shared(this.rawPeakSample) + " encodedFrames=" + this.encodedFrames + " emptyEncodedFrames=" + this.emptyEncodedFrames + " udpSent=" + this.udpSent + " sendErrors=" + this.sendErrors + " sendGapMaxMs=" + (this.sendGapMaxNs / j5) + " processingMaxMs=" + (this.processingMaxNs / j5) + " processingTotalMs=" + (this.processingTotalNs / j5) + " peakDbfs=" + companion5.peakDbfs$shared(this.peakSample) + str2 + " ended=" + ended);
            this.windowStart = jLongValue;
            this.capturedBytes = 0L;
            this.reads = 0L;
            this.zeroReads = 0L;
            this.readErrors = 0L;
            this.readMaxNs = 0L;
            this.processingMaxNs = 0L;
            this.processingTotalNs = 0L;
            this.encodedFrames = 0L;
            this.emptyEncodedFrames = 0L;
            this.udpSent = 0L;
            this.sendErrors = 0L;
            this.sendGapMaxNs = 0L;
            this.peakSample = 0;
            this.rawPeakSample = 0;
            this.zeroPcmReads = 0L;
        }
    }

    private final void emit(String message) {
        try {
            Result.Companion companion = Result.Companion;
            MicrophoneCaptureStats microphoneCaptureStats = this;
            this.report.invoke(message);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: MicrophoneCaptureStats.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tH\u0000¢\u0006\u0002\b\u000fJ\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0002J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J1\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010\u001dJ*\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u001f0!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/media/MicrophoneCaptureStats$Companion;", "", "<init>", "()V", "REPORT_INTERVAL_NS", "", "peakDbfs", "", "peak", "", "peakDbfs$shared", "SOURCE_NAMES", "", "sourceName", "source", "sourceName$shared", "typeAndSource", "Lkotlin/Pair;", "audioType", "format", "config", "Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "metadata", "failureMessage", "stage", "Lcom/shilapi/xcertplay/media/MicrophoneFailureStage;", "error", "", "code", "(Ljava/lang/String;Lcom/shilapi/xcertplay/media/MicrophoneFailureStage;Ljava/lang/Throwable;Ljava/lang/Integer;)Ljava/lang/String;", "reportStartFailure", "", "report", "Lkotlin/Function1;", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String peakDbfs$shared(int peak) {
            return peak <= 0 ? "silent" : String.valueOf(Math.round(((double) 20) * Math.log10(((double) peak) / 32768.0d)));
        }

        public final String sourceName$shared(int source) {
            String str = (String) MicrophoneCaptureStats.SOURCE_NAMES.get(Integer.valueOf(source));
            return str == null ? String.valueOf(source) : str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Pair<String, String> fpKindAndOrigin(String str) {
            if (Intrinsics.areEqual(str, "telephony")) {
                return TuplesKt.to("telephony", "VOICE_COMMUNICATION");
            }
            if (Intrinsics.areEqual(str, "speechrecognition")) {
                return TuplesKt.to("speechrecognition", "VOICE_RECOGNITION");
            }
            return TuplesKt.to("other", "MIC");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String format(MicrophoneConfig config) {
            return "codec=" + config.getCodec().name() + " rate=" + config.getSampleRate() + " channels=" + config.getChannels() + " frameMs=" + config.getFrameMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String metadata(MicrophoneConfig config) {
            Pair<String, String> pairFpKindAndOrigin = fpKindAndOrigin(config.getAudioType());
            return "type=" + ((String) pairFpKindAndOrigin.component1()) + " source=" + ((String) pairFpKindAndOrigin.component2()) + " " + format(config);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:12:0x002d  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.StringBuilder] */
        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r7v2 */
        public final String fpFailurePacket(String str, MicrophoneFailureStage microphoneFailureStage, Throwable th, Integer num) {
            String strTake;
            Class<?> cls;
            String simpleName;
            String strName = microphoneFailureStage.name();
            if (th == null || (cls = th.getClass()) == null || (simpleName = cls.getSimpleName()) == null) {
                strTake = "none";
            } else {
                String strReplace = new Regex("[^A-Za-z0-9_]").replace(simpleName, "");
                if (strReplace == null || (strTake = StringsKt.take(strReplace, 64)) == null) {
                    strTake = "none";
                }
            }
            if (num == 0) {
                num = "none";
            }
            return "Microphone: failure " + str + " stage=" + strName + " error=" + strTake + " code=" + num;
        }

        public final void reportStartFailure(MicrophoneConfig config, Throwable error, Function1<? super String, Unit> report) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(report, "report");
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                report.invoke(fpFailurePacket(metadata(config), MicrophoneFailureStage.START, error, null));
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }
}
