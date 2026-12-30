package com.zcplay.ext.cinema;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 L2\u00020\u0001:\u0003LMNB§\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012`\u0010\n\u001a\\\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00120\u000b\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000503J\u000e\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u000200J\u000e\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u0005J\u0010\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u0005H\u0002J\u0010\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u001fH\u0002J\b\u0010<\u001a\u00020\u0012H\u0002J\u0010\u0010=\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u001fH\u0002J\b\u0010>\u001a\u00020\u0012H\u0002J\u0010\u0010?\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\"H\u0002J \u0010A\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0002J\u0018\u0010G\u001a\u00020\u00122\u0006\u0010H\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002J\u0010\u0010I\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\fH\u0002J\u0006\u0010K\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Rh\u0010\n\u001a\\\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0011\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00120\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001e\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010,R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayAudioReceiver;", "", "remoteAddr", "Ljava/net/InetAddress;", "remoteControlPort", "", "decryptor", "Lcom/zcplay/ext/cinema/RaopAudioDecryptor;", "codecType", "sampleRate", "onPcmFrame", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "pcm16", "offset", "length", "", "onLog", "Lkotlin/Function1;", "", "<init>", "(Ljava/net/InetAddress;ILcom/zcplay/ext/cinema/RaopAudioDecryptor;IILkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "codecLock", "dedup", "Lcom/zcplay/ext/cinema/AirPlayAudioReceiver$SeqDeduplicator;", "pcmQueue", "Ljava/util/concurrent/ArrayBlockingQueue;", "Lcom/zcplay/ext/cinema/AirPlayAudioReceiver$PcmChunk;", "freePool", "dataSocket", "Ljava/net/DatagramSocket;", "controlSocket", "codec", "Landroid/media/MediaCodec;", "rxThread", "Ljava/lang/Thread;", "playoutThread", "value", "dataLocalPort", "getDataLocalPort", "()I", "controlLocalPort", "getControlLocalPort", "volumeGain", "", "activeSampleRate", "start", "Lkotlin/Pair;", "setVolumeDb", "db", "flush", "nextSeq", "obtainChunk", "requiredLen", "enqueuePcm", "chunk", "playoutLoop", "emitChunk", "initDecoder", "rxLoop", "ds", "decodeCompressedFrame", "frame", "ptsUs", "", "info", "Landroid/media/MediaCodec$BufferInfo;", "applyVolumeInPlace", "pcm", "swapBeToLe16InPlace", "buf", "stop", "Companion", "SeqDeduplicator", "PcmChunk", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = AirPlayAudioReceiver.JITTER_QUEUE_CAPACITY)
public final class AirPlayAudioReceiver {
    public static final int CODEC_AAC_ELD = 8;
    public static final int CODEC_AAC_LC = 4;
    public static final int CODEC_ALAC = 2;
    public static final int CODEC_PCM = 1;
    private static final int JITTER_QUEUE_CAPACITY = 48;
    private static final int PREBUFFER_FRAMES = 4;
    private volatile int activeSampleRate;
    private MediaCodec codec;
    private final Object codecLock;
    private final int codecType;
    private volatile int controlLocalPort;
    private DatagramSocket controlSocket;
    private volatile int dataLocalPort;
    private DatagramSocket dataSocket;
    private final RaopAudioDecryptor decryptor;
    private final SeqDeduplicator dedup;
    private final ArrayBlockingQueue<PcmChunk> freePool;
    private final Function1<String, Unit> onLog;
    private final Function4<byte[], Integer, Integer, Integer, Unit> onPcmFrame;
    private final ArrayBlockingQueue<PcmChunk> pcmQueue;
    private Thread playoutThread;
    private final InetAddress remoteAddr;
    private final int remoteControlPort;
    private final AtomicBoolean running;
    private Thread rxThread;
    private final int sampleRate;
    private volatile float volumeGain;

    public static final Companion INSTANCE = new Companion(null);
    private static final byte[] NO_DATA_MARKER = {0, 104, 52, 0};
    private static final byte[] AAC_ELD_CSD = {-8, -24, 80, 0};
    private static final byte[] AAC_LC_CSD = {18, 16};

    public AirPlayAudioReceiver(InetAddress inetAddress, int i, RaopAudioDecryptor raopAudioDecryptor, int i2, int i3, Function4<? super byte[], ? super Integer, ? super Integer, ? super Integer, Unit> function4, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(inetAddress, "remoteAddr");
        Intrinsics.checkNotNullParameter(raopAudioDecryptor, "decryptor");
        Intrinsics.checkNotNullParameter(function4, "onPcmFrame");
        Intrinsics.checkNotNullParameter(function1, "onLog");
        this.remoteAddr = inetAddress;
        this.remoteControlPort = i;
        this.decryptor = raopAudioDecryptor;
        this.codecType = i2;
        this.sampleRate = i3;
        this.onPcmFrame = function4;
        this.onLog = function1;
        this.running = new AtomicBoolean(false);
        this.codecLock = new Object();
        this.dedup = new SeqDeduplicator(0, 1, null);
        this.pcmQueue = new ArrayBlockingQueue<>(JITTER_QUEUE_CAPACITY);
        this.freePool = new ArrayBlockingQueue<>(56);
        this.volumeGain = 1.0f;
        this.activeSampleRate = i3;
    }

    public /* synthetic */ AirPlayAudioReceiver(InetAddress inetAddress, int i, RaopAudioDecryptor raopAudioDecryptor, int i2, int i3, Function4 function4, Function1 function1, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(inetAddress, i, raopAudioDecryptor, i2, (i4 & 16) != 0 ? 44100 : i3, function4, function1);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayAudioReceiver$Companion;", "", "<init>", "()V", "CODEC_PCM", "", "CODEC_ALAC", "CODEC_AAC_LC", "CODEC_AAC_ELD", "JITTER_QUEUE_CAPACITY", "PREBUFFER_FRAMES", "NO_DATA_MARKER", "", "AAC_ELD_CSD", "AAC_LC_CSD", "volumeDbToLinearGain", "", "db", "isNoDataMarker", "", "payload", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = AirPlayAudioReceiver.JITTER_QUEUE_CAPACITY)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final float fpGainDbToLinearGain(float f) {
            if (f <= -140.0f) {
                return 0.0f;
            }
            if (f >= 0.0f) {
                return 1.0f;
            }
            return RangesKt.coerceIn((float) Math.pow(10.0d, ((double) f) / 20.0d), 0.0f, 1.0f);
        }

        public final boolean fpVerifyNoPayloadMarker(byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "payload");
            return bArr.length == 4 && bArr[0] == AirPlayAudioReceiver.NO_DATA_MARKER[0] && bArr[1] == AirPlayAudioReceiver.NO_DATA_MARKER[1] && bArr[2] == AirPlayAudioReceiver.NO_DATA_MARKER[2] && bArr[3] == AirPlayAudioReceiver.NO_DATA_MARKER[3];
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0003J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0003J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayAudioReceiver$SeqDeduplicator;", "", "windowSize", "", "<init>", "(I)V", "initialized", "", "nextSeq", "seenMask", "", "seenSeq", "", "reset", "", "flushNextSeq", "accept", "seq16", "isSeen", "seq", "markSeen", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = AirPlayAudioReceiver.JITTER_QUEUE_CAPACITY)
    public static final class SeqDeduplicator {
        private boolean initialized;
        private int nextSeq;
        private final boolean[] seenMask;
        private final int[] seenSeq;
        private final int windowSize;

        public SeqDeduplicator() {
            this(0, 1, null);
        }

        public SeqDeduplicator(int i) {
            this.windowSize = i;
            this.seenMask = new boolean[i];
            int[] iArr = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                iArr[i2] = -1;
            }
            this.seenSeq = iArr;
        }

        public /* synthetic */ SeqDeduplicator(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 64 : i);
        }

        public static /* synthetic */ void reset$default(SeqDeduplicator seqDeduplicator, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = -1;
            }
            seqDeduplicator.reset(i);
        }

        public final void reset(int flushNextSeq) {
            if (flushNextSeq >= 0) {
                this.initialized = true;
                this.nextSeq = flushNextSeq & 65535;
            } else {
                this.initialized = false;
                this.nextSeq = 0;
            }
            ArraysKt.fill$default(this.seenMask, false, 0, 0, 6, (Object) null);
            ArraysKt.fill$default(this.seenSeq, -1, 0, 0, 6, (Object) null);
        }

        public final boolean accept(int seq16) {
            int i = seq16 & 65535;
            if (!this.initialized) {
                this.initialized = true;
                this.nextSeq = 65535 & (i + 1);
                markSeen(i);
                return true;
            }
            int i2 = ((i - this.nextSeq) + 65536) & 65535;
            if (i2 >= 32768) {
                i2 -= 65536;
            }
            if (i2 < (-this.windowSize)) {
                reset$default(this, 0, 1, null);
                return accept(i);
            }
            if (fpVerifySeen(i)) {
                return false;
            }
            markSeen(i);
            if (i2 >= 0) {
                this.nextSeq = (i + 1) & 65535;
            }
            return true;
        }

        private final boolean fpVerifySeen(int i) {
            int i2 = i % this.windowSize;
            return this.seenMask[i2] && this.seenSeq[i2] == i;
        }

        private final void markSeen(int seq) {
            int i = seq % this.windowSize;
            this.seenMask[i] = true;
            this.seenSeq[i] = seq;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/zcplay/ext/cinema/AirPlayAudioReceiver$PcmChunk;", "", "data", "", "length", "", "<init>", "([BI)V", "getData", "()[B", "setData", "([B)V", "getLength", "()I", "setLength", "(I)V", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = AirPlayAudioReceiver.JITTER_QUEUE_CAPACITY)
    private static final class PcmChunk {
        private byte[] data;
        private int length;

        public PcmChunk(byte[] bArr, int i) {
            Intrinsics.checkNotNullParameter(bArr, "data");
            this.data = bArr;
            this.length = i;
        }

        public /* synthetic */ PcmChunk(byte[] bArr, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(bArr, (i2 & 2) != 0 ? 0 : i);
        }

        public final byte[] getData() {
            return this.data;
        }

        public final int getLength() {
            return this.length;
        }

        public final void setData(byte[] bArr) {
            Intrinsics.checkNotNullParameter(bArr, "<set-?>");
            this.data = bArr;
        }

        public final void setLength(int i) {
            this.length = i;
        }
    }

    public final int getDataLocalPort() {
        return this.dataLocalPort;
    }

    public final int getControlLocalPort() {
        return this.controlLocalPort;
    }

    public final Pair<Integer, Integer> start() throws SocketException {
        if (!this.running.compareAndSet(false, true)) {
            return TuplesKt.to(Integer.valueOf(this.dataLocalPort), Integer.valueOf(this.controlLocalPort));
        }
        this.activeSampleRate = this.sampleRate;
        this.pcmQueue.clear();
        final DatagramSocket datagramSocket;
        DatagramSocket datagramSocket2 = null;
        DatagramSocket tmpData = null;
        try {
            tmpData = new DatagramSocket(0);
            tmpData.setSoTimeout(200);
            tmpData.setReceiveBufferSize(CinemaVideoWorker.MAX_POOL_BUFFER_BYTES);
            datagramSocket2 = new DatagramSocket(0);
            datagramSocket2.setSoTimeout(200);
            datagramSocket = tmpData;
        } catch (Throwable sockErr) {
            if (tmpData != null) { try { tmpData.close(); } catch (Throwable ignored) {} }
            if (datagramSocket2 != null) { try { datagramSocket2.close(); } catch (Throwable ignored) {} }
            this.dataLocalPort = 0;
            this.controlLocalPort = 0;
            this.running.set(false);
            throw sockErr;
        }
        this.dataSocket = datagramSocket;
        this.controlSocket = datagramSocket2;
        this.dataLocalPort = datagramSocket.getLocalPort();
        this.controlLocalPort = datagramSocket2.getLocalPort();
        fpBootUnpacker();
        Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.AirPlayAudioReceiver$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpOpPlayoutLoop();
            }
        }, "ZkCinema-AudioOut-" + this.dataLocalPort);
        thread.setDaemon(true);
        thread.setPriority(RangesKt.coerceAtLeast(4, 1));
        thread.start();
        this.playoutThread = thread;
        Thread thread2 = new Thread(new Runnable() { // from class: com.zcplay.ext.cinema.AirPlayAudioReceiver$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.fpOpRxLoop(datagramSocket);
            }
        }, "ZkCinema-AudioRx-" + this.dataLocalPort);
        thread2.setDaemon(true);
        thread2.setPriority(5);
        thread2.start();
        this.rxThread = thread2;
        return TuplesKt.to(Integer.valueOf(this.dataLocalPort), Integer.valueOf(this.controlLocalPort));
    }

    public final void fpAssignGainDb(float f) {
        this.volumeGain = INSTANCE.fpGainDbToLinearGain(f);
    }

    public final void flush(int nextSeq) {
        synchronized (this.dedup) {
            this.dedup.reset(nextSeq);
            Unit unit = Unit.INSTANCE;
        }
        while (true) {
            PcmChunk pcmChunkPoll = this.pcmQueue.poll();
            if (pcmChunkPoll == null) {
                return;
            } else {
                this.freePool.offer(pcmChunkPoll);
            }
        }
    }

    private final PcmChunk fpOpObtainChunk(int i) {
        PcmChunk pcmChunkPoll = this.freePool.poll();
        if (pcmChunkPoll != null) {
            if (pcmChunkPoll.getData().length < i) {
                pcmChunkPoll.setData(new byte[i]);
            }
            pcmChunkPoll.setLength(i);
            return pcmChunkPoll;
        }
        return new PcmChunk(new byte[RangesKt.coerceAtLeast(i, 4096)], i);
    }

    private final void fpOpEnqueuePcm(PcmChunk pcmChunk) {
        PcmChunk pcmChunkPoll;
        while (!this.pcmQueue.offer(pcmChunk) && (pcmChunkPoll = this.pcmQueue.poll()) != null) {
            this.freePool.offer(pcmChunkPoll);
        }
    }

    public final void fpOpPlayoutLoop() {
        while (true) {
            boolean z = true;
            while (this.running.get()) {
                if (z) {
                    try {
                        PcmChunk pcmChunkPoll = this.pcmQueue.poll(120L, TimeUnit.MILLISECONDS);
                        if (pcmChunkPoll != null) {
                            long jNanoTime = System.nanoTime() + 45000000;
                            while (this.running.get() && this.pcmQueue.size() < 3 && System.nanoTime() < jNanoTime) {
                                Thread.sleep(5L);
                            }
                            z = false;
                            fpOpEmitChunk(pcmChunkPoll);
                        }
                    } catch (InterruptedException unused) {
                        return;
                    } catch (Throwable th) {
                        if (this.running.get()) {
                            this.onLog.invoke("RAOP playout error: " + th.getMessage());
                        }
                    }
                } else {
                    PcmChunk pcmChunkPoll2 = this.pcmQueue.poll(160L, TimeUnit.MILLISECONDS);
                    if (pcmChunkPoll2 != null) {
                        fpOpEmitChunk(pcmChunkPoll2);
                    }
                }
            }
            return;
        }
    }

    private final void fpOpEmitChunk(PcmChunk pcmChunk) {
        try {
            if (this.running.get() && pcmChunk.getLength() > 0) {
                fpCommitGainInPlace(pcmChunk.getData(), pcmChunk.getLength());
                this.onPcmFrame.invoke(pcmChunk.getData(), 0, Integer.valueOf(pcmChunk.getLength()), Integer.valueOf(this.activeSampleRate));
            }
        } finally {
            this.freePool.offer(pcmChunk);
        }
    }

    private final void fpBootUnpacker() {
        String str;
        byte[] bArr;
        Object obj;
        int i = this.codecType;
        if (i == 1) {
            return;
        }
        if (i == 2) {
            str = "audio/alac";
        } else {
            str = "audio/mp4a-latm";
        }
        if (i != 4) {
            bArr = i != 8 ? null : AAC_ELD_CSD;
        } else {
            bArr = AAC_LC_CSD;
        }
        synchronized (this.codecLock) {
            try {
                Result.Companion companion = Result.Companion;
                AirPlayAudioReceiver airPlayAudioReceiver = this;
                MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(str, this.sampleRate, 2);
                if (bArr != null) {
                    mediaFormatCreateAudioFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
                }
                if (this.codecType == 8) {
                    mediaFormatCreateAudioFormat.setInteger("aac-profile", 39);
                }
                Intrinsics.checkNotNullExpressionValue(mediaFormatCreateAudioFormat, "apply(...)");
                MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(str);
                Intrinsics.checkNotNullExpressionValue(mediaCodecCreateDecoderByType, "createDecoderByType(...)");
                try {
                    mediaCodecCreateDecoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 0);
                    mediaCodecCreateDecoderByType.start();
                    this.codec = mediaCodecCreateDecoderByType;
                } catch (Throwable initErr) {
                    try { mediaCodecCreateDecoderByType.release(); } catch (Throwable ignored) {}
                    throw initErr;
                }
                this.onLog.invoke("RAOP audio decoder started mime=" + str + " ct=" + this.codecType + " sr=" + this.sampleRate);
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                this.onLog.invoke("RAOP audio decoder init failed (ct=" + this.codecType + "): " + th2.getMessage());
            }
        }
    }

    public final void fpOpRxLoop(DatagramSocket datagramSocket) {
        int i;
        boolean zAccept;
        byte[] bArr = new byte[4096];
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        long j = 0;
        while (this.running.get() && !datagramSocket.isClosed()) {
            try {
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 4096);
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                if (length > 12 && ((i = bArr[1] & 127) == 96 || i == 86)) {
                    int i2 = i == 86 ? 16 : 12;
                    if (length > i2) {
                        int i3 = ((bArr[i2 - 10] & 255) << 8) | (bArr[i2 - 9] & 255);
                        if (this.codecType != 2 || length != 44) {
                            synchronized (this.dedup) {
                                try {
                                    zAccept = this.dedup.accept(i3);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (zAccept) {
                                int i4 = length - i2;
                                if (i4 == 4) {
                                    byte b = bArr[i2];
                                    byte[] bArr2 = NO_DATA_MARKER;
                                    if (b != bArr2[0] || bArr[i2 + 1] != bArr2[1] || bArr[i2 + 2] != bArr2[2] || bArr[i2 + 3] != bArr2[3]) {
                                    }
                                }
                                byte[] bArrFpDecipherPacket = this.decryptor.fpDecipherPacket(bArr, i2, i4);
                                if (!INSTANCE.fpVerifyNoPayloadMarker(bArrFpDecipherPacket)) {
                                    if (this.codecType == 1) {
                                        fpOpSwapBeToLe16InPlace(bArrFpDecipherPacket);
                                        PcmChunk pcmChunkFpOpObtainChunk = fpOpObtainChunk(bArrFpDecipherPacket.length);
                                        System.arraycopy(bArrFpDecipherPacket, 0, pcmChunkFpOpObtainChunk.getData(), 0, bArrFpDecipherPacket.length);
                                        fpOpEnqueuePcm(pcmChunkFpOpObtainChunk);
                                    } else {
                                        fpUnpackCompressedSlice(bArrFpDecipherPacket, j, bufferInfo);
                                        j += this.codecType == 8 ? 10884L : 23220L;
                                    }
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            } catch (SocketTimeoutException unused) {
            } catch (Throwable th2) {
                if (this.running.get()) {
                    this.onLog.invoke("RAOP audio rx error: " + th2.getMessage());
                    return;
                }
                return;
            }
        }
    }

    private final void fpUnpackCompressedSlice(byte[] bArr, long j, MediaCodec.BufferInfo bufferInfo) {
        Object obj;
        ByteBuffer inputBuffer;
        synchronized (this.codecLock) {
            MediaCodec mediaCodec = this.codec;
            if (mediaCodec == null) {
                return;
            }
            if (this.running.get()) {
                int iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(15000L);
                if (iDequeueInputBuffer >= 0 && (inputBuffer = mediaCodec.getInputBuffer(iDequeueInputBuffer)) != null) {
                    inputBuffer.clear();
                    inputBuffer.put(bArr);
                    mediaCodec.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, j, 0);
                }
                long j2 = 5000;
                while (this.running.get()) {
                    int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, j2);
                    int integer = 0;
                    if (iDequeueOutputBuffer < 0) {
                        if (iDequeueOutputBuffer != -2) {
                            break;
                        }
                        try {
                            Result.Companion companion = Result.Companion;
                            AirPlayAudioReceiver airPlayAudioReceiver = this;
                            obj = Result.constructor-impl(mediaCodec.getOutputFormat());
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        MediaFormat mediaFormat = (MediaFormat) obj;
                        if (mediaFormat != null) {
                            MediaFormat mediaFormat2 = mediaFormat.containsKey("sample-rate") ? mediaFormat : null;
                            if (mediaFormat2 != null) {
                                integer = mediaFormat2.getInteger("sample-rate");
                            }
                        }
                        if (8000 <= integer && integer < 192001) {
                            this.activeSampleRate = integer;
                        }
                        throw th;
                    }
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                    if (outputBuffer != null && bufferInfo.size > 0) {
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        PcmChunk pcmChunkFpOpObtainChunk = fpOpObtainChunk(bufferInfo.size);
                        outputBuffer.get(pcmChunkFpOpObtainChunk.getData(), 0, bufferInfo.size);
                        fpOpEnqueuePcm(pcmChunkFpOpObtainChunk);
                    }
                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    j2 = 0;
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final void fpCommitGainInPlace(byte[] bArr, int i) {
        float f = this.volumeGain;
        int i2 = 0;
        if (f <= 5.0E-4f) {
            ArraysKt.fill(bArr, (byte) 0, 0, i);
            return;
        }
        if (f >= 0.999f) {
            return;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= i) {
                return;
            }
            int iCoerceIn = RangesKt.coerceIn((int) (((short) ((bArr[i2] & 255) | (bArr[i3] << 8))) * f), -32768, 32767);
            bArr[i2] = (byte) (iCoerceIn & 255);
            bArr[i3] = (byte) ((iCoerceIn >>> 8) & 255);
            i2 += 2;
        }
    }

    private final void fpOpSwapBeToLe16InPlace(byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (i2 >= bArr.length) {
                return;
            }
            byte b = bArr[i];
            bArr[i] = bArr[i2];
            bArr[i2] = b;
            i += 2;
        }
    }

    public final void stop() {
        Unit unit;
        Unit unit2;
        this.running.set(false);
        try {
            Result.Companion companion = Result.Companion;
            AirPlayAudioReceiver airPlayAudioReceiver = this;
            DatagramSocket datagramSocket = this.dataSocket;
            if (datagramSocket != null) {
                datagramSocket.close();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.constructor-impl(unit2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            AirPlayAudioReceiver airPlayAudioReceiver2 = this;
            DatagramSocket datagramSocket2 = this.controlSocket;
            if (datagramSocket2 != null) {
                datagramSocket2.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        this.dataSocket = null;
        this.controlSocket = null;
        Thread thread = this.rxThread;
        this.rxThread = null;
        Thread thread2 = this.playoutThread;
        this.playoutThread = null;
        if (thread != null) {
            thread.interrupt();
        }
        if (thread2 != null) {
            thread2.interrupt();
        }
        Thread threadCurrentThread = Thread.currentThread();
        if (thread != null && thread != threadCurrentThread) {
            try {
                Result.Companion companion5 = Result.Companion;
                AirPlayAudioReceiver airPlayAudioReceiver3 = this;
                thread.join(350L);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }
        if (thread2 != null && thread2 != threadCurrentThread) {
            try {
                Result.Companion companion7 = Result.Companion;
                AirPlayAudioReceiver airPlayAudioReceiver4 = this;
                thread2.join(350L);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th4));
            }
        }
        this.pcmQueue.clear();
        this.freePool.clear();
        synchronized (this.codecLock) {
            MediaCodec mediaCodec = this.codec;
            this.codec = null;
            if (mediaCodec != null) {
                try {
                    Result.Companion companion9 = Result.Companion;
                    AirPlayAudioReceiver airPlayAudioReceiver5 = this;
                    mediaCodec.stop();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th5) {
                    Result.Companion companion10 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th5));
                }
                try {
                    Result.Companion companion11 = Result.Companion;
                    AirPlayAudioReceiver airPlayAudioReceiver6 = this;
                    mediaCodec.release();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th6) {
                    Result.Companion companion12 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th6));
                }
            }
            Unit unit3 = Unit.INSTANCE;
        }
        this.dataLocalPort = 0;
        this.controlLocalPort = 0;
    }
}
