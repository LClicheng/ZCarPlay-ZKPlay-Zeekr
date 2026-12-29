package com.shilapi.xcertplay.media;

import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import android.os.Process;
import com.shilapi.xcertplay.DiagnosticLog;
import com.shilapi.xcertplay.airplay.AudioCodecKind;
import com.shilapi.xcertplay.airplay.MicrophoneConfig;
import com.shilapi.xcertplay.airplay.MicrophoneCounters;
import com.shilapi.xcertplay.airplay.MicrophonePacketizer;
import com.shilapi.xcertplay.network.GeelyHeadUnit;
import com.shilapi.xcertplay.telecom.PhoneAudioRoute;
import java.io.Closeable;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: MicrophoneUplink.kt */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000f\b\u0000\u0018\u0000 _2\u00020\u0001:\u0001_Bõ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\"\b\u0002\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\t\u0012\b\b\u0002\u0010\u001b\u001a\u00020\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\t\u0012\b\b\u0002\u0010\u001d\u001a\u00020\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010 \u001a\u00020\t\u0012\b\b\u0002\u0010!\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J\u0006\u00104\u001a\u00020\tJ\"\u00105\u001a\u0004\u0018\u00010)2\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u000eH\u0002J\n\u00109\u001a\u0004\u0018\u00010\u000fH\u0002J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010;\u001a\u00020\u000eH\u0002J\"\u0010<\u001a\u0004\u0018\u0001002\u0006\u0010=\u001a\u00020\u00062\u000e\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000?H\u0002J*\u0010@\u001a\u0004\u0018\u0001002\u0006\u0010=\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\t2\u000e\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000?H\u0002J\b\u0010B\u001a\u00020\u0007H\u0002J\u0010\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u000200H\u0002J\u0018\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020)2\u0006\u0010+\u001a\u00020,H\u0002J\u0018\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020)2\u0006\u0010I\u001a\u00020)H\u0002J\u0010\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u0006H\u0002J\b\u00107\u001a\u00020\u000eH\u0002J\u0010\u0010L\u001a\u00020\t2\u0006\u0010(\u001a\u00020)H\u0002J \u0010M\u001a\u00020\u00072\u0006\u0010+\u001a\u00020,2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020QH\u0002J(\u0010R\u001a\u00020\u00072\u0006\u0010+\u001a\u00020,2\u0006\u0010N\u001a\u00020O2\u0006\u0010S\u001a\u00020Q2\u0006\u0010T\u001a\u00020\u000eH\u0002J\u0017\u0010U\u001a\u0004\u0018\u00010\u000e2\u0006\u0010(\u001a\u00020)H\u0002¢\u0006\u0002\u0010VJ\u001a\u0010W\u001a\u00020\t2\u0006\u0010X\u001a\u00020\u00182\b\u0010Y\u001a\u0004\u0018\u00010\u0018H\u0002J\u0018\u0010Z\u001a\u00020\u00062\u0006\u0010[\u001a\u00020\u00162\u0006\u0010(\u001a\u00020)H\u0002J\b\u0010\\\u001a\u00020\u0007H\u0002J\b\u0010]\u001a\u00020\u0007H\u0016J\b\u0010^\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/shilapi/xcertplay/media/MicrophoneUplink;", "Ljava/io/Closeable;", "config", "Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "onDiagnostic", "Lkotlin/Function1;", "", "", "speakerphoneCall", "", "echoReference", "Lcom/shilapi/xcertplay/media/EchoReference;", "echoCancellerFactory", "Lkotlin/Function3;", "", "Lcom/shilapi/xcertplay/media/CallEchoCanceller;", "preferSoftwareOpus", "opusEncoderFactory", "Lcom/shilapi/xcertplay/media/MicrophoneOpusEncoder;", "noAudioRestartMillis", "", "audioManager", "Landroid/media/AudioManager;", "preferredInputDevice", "Landroid/media/AudioDeviceInfo;", "levelCompensation", "plainSpeechSource", "defaultSpeechRoute", "allowCallSourceFallback", "preferPlainCallSource", "farEndPlayoutWindow", "Lcom/shilapi/xcertplay/media/FarEndPlayoutWindow;", "checkCallCabinRoute", "rejectWiredHeadsetMismatch", "<init>", "(Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;Lkotlin/jvm/functions/Function1;ZLcom/shilapi/xcertplay/media/EchoReference;Lkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function1;JLandroid/media/AudioManager;Landroid/media/AudioDeviceInfo;ZZZZZLcom/shilapi/xcertplay/media/FarEndPlayoutWindow;ZZ)V", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "stats", "Lcom/shilapi/xcertplay/media/MicrophoneCaptureStats;", "recorder", "Landroid/media/AudioRecord;", "activeSource", "socket", "Ljava/net/DatagramSocket;", "opusEncoder", "effects", "", "Landroid/media/audiofx/AudioEffect;", "echoCanceller", "thread", "Ljava/lang/Thread;", "start", "createRecorder", "source", "channelMask", "bufferSize", "createEchoCanceller", "voiceEffects", "sessionId", "enabledEffect", "name", "create", "Lkotlin/Function0;", "configuredEffect", "enabled", "clearPreparedTelephonyEffects", "releaseEffect", "effect", "capture", "initialRecorder", "installFallback", "previous", "candidate", "reportEchoState", "reason", "restartRecording", "sendFrame", "counters", "Lcom/shilapi/xcertplay/airplay/MicrophoneCounters;", "frame", "", "sendPacket", "body", "samples", "routeType", "(Landroid/media/AudioRecord;)Ljava/lang/Integer;", "isUnwantedCabinMismatch", "preferred", "actual", "silenceDetail", "manager", "restorePlatformEchoCancellation", "close", "release", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MicrophoneUplink implements Closeable {

    @Deprecated
    public static final long CLOSE_JOIN_MILLIS = 500;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long ECHO_REFERENCE_LEAD_NS = 30000000;

    @Deprecated
    public static final int ECHO_TAIL_MILLIS = 250;

    @Deprecated
    public static final long EMPTY_READ_PAUSE_MILLIS = 5;

    @Deprecated
    public static final int MAX_LISTED_RECORDINGS = 4;

    @Deprecated
    public static final int MAX_NO_AUDIO_RESTARTS = 3;

    @Deprecated
    public static final int MAX_READ_RESTARTS = 3;

    @Deprecated
    public static final int MIN_READ_BYTES = 2048;

    @Deprecated
    public static final long NO_AUDIO_RESTART_MILLIS = 1000;

    @Deprecated
    public static final long READ_RESTART_PAUSE_MILLIS = 50;

    @Deprecated
    public static final String TAG = "xcertplay-usb";
    private volatile int activeSource;
    private final boolean allowCallSourceFallback;
    private final AudioManager audioManager;
    private final boolean checkCallCabinRoute;
    private final MicrophoneConfig config;
    private final boolean defaultSpeechRoute;
    private volatile CallEchoCanceller echoCanceller;
    private final Function3<Integer, Integer, Integer, CallEchoCanceller> echoCancellerFactory;
    private final EchoReference echoReference;
    private volatile List<? extends AudioEffect> effects;
    private final FarEndPlayoutWindow farEndPlayoutWindow;
    private final boolean levelCompensation;
    private final long noAudioRestartMillis;
    private final Function1<String, Unit> onDiagnostic;
    private volatile MicrophoneOpusEncoder opusEncoder;
    private final Function1<Integer, MicrophoneOpusEncoder> opusEncoderFactory;
    private final boolean plainSpeechSource;
    private final boolean preferPlainCallSource;
    private final boolean preferSoftwareOpus;
    private final AudioDeviceInfo preferredInputDevice;
    private volatile AudioRecord recorder;
    private final boolean rejectWiredHeadsetMismatch;
    private final AtomicBoolean running;
    private volatile DatagramSocket socket;
    private final boolean speakerphoneCall;
    private final MicrophoneCaptureStats stats;
    private Thread thread;

    /* JADX WARN: Multi-variable type inference failed */
    public MicrophoneUplink(MicrophoneConfig microphoneConfig, Function1<? super String, Unit> function1, boolean z, EchoReference echoReference, Function3<? super Integer, ? super Integer, ? super Integer, ? extends CallEchoCanceller> function3, boolean z2, Function1<? super Integer, ? extends MicrophoneOpusEncoder> function2, long j, AudioManager audioManager, AudioDeviceInfo audioDeviceInfo, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, FarEndPlayoutWindow farEndPlayoutWindow, boolean z8, boolean z9) {
        Intrinsics.checkNotNullParameter(microphoneConfig, "config");
        Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        Intrinsics.checkNotNullParameter(function3, "echoCancellerFactory");
        Intrinsics.checkNotNullParameter(function2, "opusEncoderFactory");
        this.config = microphoneConfig;
        this.onDiagnostic = function1;
        this.speakerphoneCall = z;
        this.echoReference = echoReference;
        this.echoCancellerFactory = function3;
        this.preferSoftwareOpus = z2;
        this.opusEncoderFactory = function2;
        this.noAudioRestartMillis = j;
        this.audioManager = audioManager;
        this.preferredInputDevice = audioDeviceInfo;
        this.levelCompensation = z3;
        this.plainSpeechSource = z4;
        this.defaultSpeechRoute = z5;
        this.allowCallSourceFallback = z6;
        this.preferPlainCallSource = z7;
        this.farEndPlayoutWindow = farEndPlayoutWindow;
        this.checkCallCabinRoute = z8;
        this.rejectWiredHeadsetMismatch = z9;
        this.running = new AtomicBoolean(false);
        this.stats = new MicrophoneCaptureStats(microphoneConfig, new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return MicrophoneUplink.stats$lambda$5(this.f$0, (String) obj);
            }
        }, null, 4, null);
        this.activeSource = 1;
        this.effects = CollectionsKt.emptyList();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MicrophoneUplink(MicrophoneConfig microphoneConfig, Function1 function1, boolean z, EchoReference echoReference, Function3 function3, boolean z2, Function1 function2, long j, AudioManager audioManager, AudioDeviceInfo audioDeviceInfo, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, FarEndPlayoutWindow farEndPlayoutWindow, boolean z8, boolean z9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        final Function1 function4 = (i & 2) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MicrophoneUplink._init_$lambda$0((String) obj);
            }
        } : function1;
        boolean z10 = (i & 4) != 0 ? false : z;
        EchoReference echoReference2 = (i & 8) != 0 ? null : echoReference;
        Function3 function5 = (i & 16) != 0 ? new Function3() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda1
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MicrophoneUplink._init_$lambda$1(((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        } : function3;
        final boolean z11 = (i & 32) != 0 ? false : z2;
        this(microphoneConfig, function4, z10, echoReference2, function5, z11, (i & 64) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return MicrophoneUplink._init_$lambda$4(function4, z11, ((Integer) obj).intValue());
            }
        } : function2, (i & 128) != 0 ? 1000L : j, (i & 256) != 0 ? null : audioManager, (i & 512) != 0 ? null : audioDeviceInfo, (i & 1024) != 0 ? false : z3, (i & 2048) != 0 ? false : z4, (i & OpusEncoder.MAX_INPUT_BYTES) != 0 ? false : z5, (i & 8192) != 0 ? false : z6, (i & 16384) != 0 ? false : z7, (i & 32768) != 0 ? null : farEndPlayoutWindow, (i & 65536) != 0 ? false : z8, (i & 131072) != 0 ? false : z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeexEchoCanceller _init_$lambda$1(int i, int i2, int i3) {
        return SpeexEchoCanceller.INSTANCE.create(i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MicrophoneOpusEncoder _init_$lambda$4(Function1 function1, boolean z, int i) {
        return MicrophoneOpusEncoders.createVerified$default(MicrophoneOpusEncoders.INSTANCE, i, function1, null, new Function1() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return MicrophoneUplink._init_$lambda$4$lambda$3(((Integer) obj).intValue());
            }
        }, z, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MicrophoneOpusEncoder _init_$lambda$4$lambda$3(int i) {
        return new SoftwareOpusEncoder(i, 0, new Function2() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda13
            public final Object invoke(Object obj, Object obj2) {
                return MicrophoneUplink._init_$lambda$4$lambda$3$lambda$2((String) obj, (Throwable) obj2);
            }
        }, null, 10, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4$lambda$3$lambda$2(String str, Throwable th) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(th, "error");
        DiagnosticLog.w("xcertplay-usb", str, th);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stats$lambda$5(MicrophoneUplink microphoneUplink, String str) {
        Intrinsics.checkNotNullParameter(str, "message");
        DiagnosticLog.i("xcertplay-usb", str);
        microphoneUplink.onDiagnostic.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x0328  */
    /* JADX WARN: Code duplicated, block: B:152:0x0368  */
    /* JADX WARN: Code duplicated, block: B:155:0x036e  */
    /* JADX WARN: Code duplicated, block: B:179:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:180:0x0400  */
    /* JADX WARN: Code duplicated, block: B:182:0x0404  */
    /* JADX WARN: Code duplicated, block: B:193:0x044a  */
    /* JADX WARN: Code duplicated, block: B:196:0x045e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:197:0x0460  */
    /* JADX WARN: Code duplicated, block: B:199:0x0475  */
    /* JADX WARN: Code duplicated, block: B:201:0x0481  */
    /* JADX WARN: Code duplicated, block: B:204:0x049c  */
    /* JADX WARN: Code duplicated, block: B:205:0x049d A[Catch: all -> 0x04c3, TRY_LEAVE, TryCatch #1 {all -> 0x04c3, blocks: (B:202:0x0492, B:205:0x049d), top: B:292:0x0492 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:218:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:219:0x04e9 A[PHI: r0 r8 r15
      0x04e9: PHI (r0v57 boolean) = (r0v56 boolean), (r0v56 boolean), (r0v110 boolean) binds: [B:195:0x045c, B:217:0x04e2, B:216:0x04e0] A[DONT_GENERATE, DONT_INLINE]
      0x04e9: PHI (r8v11 java.lang.Integer) = (r8v10 java.lang.Integer), (r8v10 java.lang.Integer), (r8v18 java.lang.Integer) binds: [B:195:0x045c, B:217:0x04e2, B:216:0x04e0] A[DONT_GENERATE, DONT_INLINE]
      0x04e9: PHI (r15v3 android.media.AudioRecord) = (r15v2 android.media.AudioRecord), (r15v6 android.media.AudioRecord), (r15v7 android.media.AudioRecord) binds: [B:195:0x045c, B:217:0x04e2, B:216:0x04e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:221:0x04ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:224:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:226:0x0507  */
    /* JADX WARN: Code duplicated, block: B:229:0x0511  */
    /* JADX WARN: Code duplicated, block: B:234:0x0534 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:235:0x0536 A[Catch: Exception -> 0x0679, TryCatch #14 {Exception -> 0x0679, blocks: (B:232:0x0528, B:235:0x0536, B:236:0x0546, B:238:0x054a, B:242:0x0551, B:243:0x056a, B:245:0x0571, B:246:0x0574, B:248:0x057a, B:268:0x063b, B:267:0x0632, B:251:0x0597, B:253:0x05a6, B:255:0x05b1, B:257:0x05b5, B:260:0x05c2, B:263:0x05cf, B:264:0x05d7), top: B:318:0x0528, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x054a A[Catch: Exception -> 0x0679, TryCatch #14 {Exception -> 0x0679, blocks: (B:232:0x0528, B:235:0x0536, B:236:0x0546, B:238:0x054a, B:242:0x0551, B:243:0x056a, B:245:0x0571, B:246:0x0574, B:248:0x057a, B:268:0x063b, B:267:0x0632, B:251:0x0597, B:253:0x05a6, B:255:0x05b1, B:257:0x05b5, B:260:0x05c2, B:263:0x05cf, B:264:0x05d7), top: B:318:0x0528, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x054e  */
    /* JADX WARN: Code duplicated, block: B:241:0x0550  */
    /* JADX WARN: Code duplicated, block: B:245:0x0571 A[Catch: Exception -> 0x0679, TryCatch #14 {Exception -> 0x0679, blocks: (B:232:0x0528, B:235:0x0536, B:236:0x0546, B:238:0x054a, B:242:0x0551, B:243:0x056a, B:245:0x0571, B:246:0x0574, B:248:0x057a, B:268:0x063b, B:267:0x0632, B:251:0x0597, B:253:0x05a6, B:255:0x05b1, B:257:0x05b5, B:260:0x05c2, B:263:0x05cf, B:264:0x05d7), top: B:318:0x0528, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x057a A[Catch: Exception -> 0x0679, TRY_LEAVE, TryCatch #14 {Exception -> 0x0679, blocks: (B:232:0x0528, B:235:0x0536, B:236:0x0546, B:238:0x054a, B:242:0x0551, B:243:0x056a, B:245:0x0571, B:246:0x0574, B:248:0x057a, B:268:0x063b, B:267:0x0632, B:251:0x0597, B:253:0x05a6, B:255:0x05b1, B:257:0x05b5, B:260:0x05c2, B:263:0x05cf, B:264:0x05d7), top: B:318:0x0528, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x05a6 A[Catch: all -> 0x0631, TryCatch #8 {all -> 0x0631, blocks: (B:251:0x0597, B:253:0x05a6, B:255:0x05b1, B:257:0x05b5, B:260:0x05c2, B:263:0x05cf, B:264:0x05d7), top: B:306:0x0597, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x05af  */
    /* JADX WARN: Code duplicated, block: B:257:0x05b5 A[Catch: all -> 0x0631, TryCatch #8 {all -> 0x0631, blocks: (B:251:0x0597, B:253:0x05a6, B:255:0x05b1, B:257:0x05b5, B:260:0x05c2, B:263:0x05cf, B:264:0x05d7), top: B:306:0x0597, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x05be  */
    /* JADX WARN: Code duplicated, block: B:260:0x05c2 A[Catch: all -> 0x0631, TryCatch #8 {all -> 0x0631, blocks: (B:251:0x0597, B:253:0x05a6, B:255:0x05b1, B:257:0x05b5, B:260:0x05c2, B:263:0x05cf, B:264:0x05d7), top: B:306:0x0597, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:263:0x05cf A[Catch: all -> 0x0631, TryCatch #8 {all -> 0x0631, blocks: (B:251:0x0597, B:253:0x05a6, B:255:0x05b1, B:257:0x05b5, B:260:0x05c2, B:263:0x05cf, B:264:0x05d7), top: B:306:0x0597, outer: #14 }] */
    /* JADX WARN: Code duplicated, block: B:306:0x0597 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x043f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0347 A[EDGE_INSN: B:337:0x0347->B:145:0x0347 BREAK  A[LOOP:1: B:98:0x0244->B:338:0x0244], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x00dd A[PHI: r18
      0x00dd: PHI (r18v8 int) = (r18v0 int), (r18v0 int), (r18v0 int), (r18v10 int) binds: [B:24:0x00bc, B:36:0x00d8, B:28:0x00c4, B:21:0x0091] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean start() {
        int i;
        boolean z;
        int iFpTelephonyCaptureOrigin;
        MicrophoneOpusEncoder microphoneOpusEncoder;
        int i2;
        List listListOf;
        boolean z2;
        final AudioRecord audioRecordFpSpawnRecorder;
        boolean z3;
        final DatagramSocket datagramSocketOpenDatagramSocket;
        AudioDeviceInfo routedDevice;
        AudioDeviceInfo audioDeviceInfo;
        Integer numValueOf;
        AudioDeviceInfo audioDeviceInfo2;
        Integer numValueOf2;
        Integer numValueOf3;
        boolean z4;
        AudioRecord audioRecordFpSpawnRecorder2;
        int iIntValue;
        boolean z5;
        Iterator it;
        String str;
        boolean z6;
        Integer num;
        boolean z7;
        AudioDeviceInfo audioDeviceInfo3;
        Object obj;
        Integer num2;
        AudioRecord audioRecord;
        if (!this.running.compareAndSet(false, true)) {
            return true;
        }
        int i3 = this.config.getChannels() >= 2 ? 12 : 16;
        int minBufferSize = AudioRecord.getMinBufferSize(this.config.getSampleRate(), i3, 2);
        if (minBufferSize <= 0) {
            DiagnosticLog.w("xcertplay-usb", "microphone unavailable rate=" + this.config.getSampleRate() + " channels=" + this.config.getChannels());
            MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.MIN_BUFFER, null, Integer.valueOf(minBufferSize), 2, null);
            this.running.set(false);
            return false;
        }
        if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
            if (!this.preferPlainCallSource || this.speakerphoneCall || PhoneAudioRoute.INSTANCE.carPlayCallsUseCarAudio()) {
                i = 7;
                iFpTelephonyCaptureOrigin = MicrophoneUplinkKt.fpTelephonyCaptureOrigin(this.speakerphoneCall, PhoneAudioRoute.INSTANCE.carPlayCallsUseCarAudio(), GeelyHeadUnit.INSTANCE.getDetected());
            } else {
                i = 7;
                iFpTelephonyCaptureOrigin = 1;
            }
        } else {
            i = 7;
            if (!Intrinsics.areEqual(this.config.getAudioType(), "speechrecognition") || ((z = this.defaultSpeechRoute) && this.plainSpeechSource)) {
                iFpTelephonyCaptureOrigin = 1;
            } else if (z) {
                iFpTelephonyCaptureOrigin = 0;
            } else if (GeelyHeadUnit.INSTANCE.getDetected()) {
                iFpTelephonyCaptureOrigin = 7;
            } else if (this.plainSpeechSource) {
                iFpTelephonyCaptureOrigin = 1;
            } else {
                iFpTelephonyCaptureOrigin = 6;
            }
        }
        this.stats.fpUseOrigin(iFpTelephonyCaptureOrigin);
        if (this.config.getCodec() == AudioCodecKind.OPUS) {
            Function1<Integer, MicrophoneOpusEncoder> function1 = this.opusEncoderFactory;
            Integer bitrate = this.config.getBitrate();
            microphoneOpusEncoder = (MicrophoneOpusEncoder) function1.invoke(Integer.valueOf(bitrate != null ? bitrate.intValue() : 48000));
        } else {
            microphoneOpusEncoder = null;
        }
        if (this.config.getCodec() == AudioCodecKind.OPUS && microphoneOpusEncoder == null) {
            DiagnosticLog.w("xcertplay-usb", "microphone Opus encoder is unavailable");
            MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.ENCODER, null, null, 6, null);
            this.running.set(false);
            return false;
        }
        if (microphoneOpusEncoder != null) {
            String str2 = "Microphone: encoder type=" + this.config.getAudioType() + " codec=OPUS implementation=" + microphoneOpusEncoder.getImplementation();
            DiagnosticLog.i("xcertplay-usb", str2);
            try {
                Result.Companion companion = Result.Companion;
                MicrophoneUplink microphoneUplink = this;
                this.onDiagnostic.invoke(str2);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        int iMax = Math.max(minBufferSize * 2, this.config.getFrameBytes() * 4);
        boolean z8 = this.defaultSpeechRoute || (this.checkCallCabinRoute && Intrinsics.areEqual(this.config.getAudioType(), "telephony"));
        if (this.defaultSpeechRoute && this.plainSpeechSource && Intrinsics.areEqual(this.config.getAudioType(), "speechrecognition")) {
            listListOf = CollectionsKt.listOf(new Integer[]{1, 6, 0, Integer.valueOf(i)});
        } else if (this.defaultSpeechRoute && Intrinsics.areEqual(this.config.getAudioType(), "speechrecognition")) {
            listListOf = CollectionsKt.listOf(new Integer[]{0, 1, 6, Integer.valueOf(i)});
        } else {
            if (this.checkCallCabinRoute && Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                i2 = 1;
                if (iFpTelephonyCaptureOrigin == 1) {
                    listListOf = CollectionsKt.listOf(new Integer[]{1, 6});
                }
            } else {
                i2 = 1;
            }
            if (iFpTelephonyCaptureOrigin == i2 && Intrinsics.areEqual(this.config.getAudioType(), "speechrecognition")) {
                listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(iFpTelephonyCaptureOrigin), 6});
            } else if (iFpTelephonyCaptureOrigin == 6) {
                listListOf = CollectionsKt.listOf(new Integer[]{Integer.valueOf(iFpTelephonyCaptureOrigin), Integer.valueOf(i)});
            } else {
                listListOf = CollectionsKt.listOf(Integer.valueOf(iFpTelephonyCaptureOrigin));
            }
        }
        Iterator it2 = listListOf.iterator();
        Integer numValueOf4 = null;
        Integer numValueOf5 = null;
        loop0: while (true) {
            z2 = false;
            while (true) {
                if (!it2.hasNext()) {
                    numValueOf4 = numValueOf4;
                    audioRecordFpSpawnRecorder = null;
                    break loop0;
                }
                iIntValue = ((Number) it2.next()).intValue();
                this.stats.fpUseOrigin(iIntValue);
                this.activeSource = iIntValue;
                audioRecordFpSpawnRecorder = fpSpawnRecorder(iIntValue, i3, iMax);
                if (audioRecordFpSpawnRecorder != null) {
                    if (!z8) {
                        numValueOf4 = numValueOf4;
                        break loop0;
                    }
                    z5 = z2;
                    if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                        this.echoCanceller = fpSpawnEchoCanceller();
                        this.effects = fpSpeechEffects(audioRecordFpSpawnRecorder.getAudioSessionId());
                        z5 = true;
                    }
                    it = it2;
                    str = Intrinsics.areEqual(this.config.getAudioType(), "telephony") ? "Call" : "Siri";
                    try {
                        audioRecordFpSpawnRecorder.startRecording();
                        z6 = z8;
                        if (audioRecordFpSpawnRecorder.getRecordingState() == 3) {
                            numValueOf4 = numValueOf4;
                            z7 = true;
                            if (z7) {
                                break;
                            }
                            z2 = z5;
                            it2 = it;
                            z8 = z6;
                            numValueOf4 = numValueOf4;
                        } else {
                            try {
                                numValueOf5 = Integer.valueOf(audioRecordFpSpawnRecorder.getRecordingState());
                                try {
                                    throw new IllegalStateException(("recordingState=" + audioRecordFpSpawnRecorder.getRecordingState()).toString());
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        Result.Companion companion3 = Result.Companion;
                                        Function1<String, Unit> function2 = this.onDiagnostic;
                                        String simpleName = th.getClass().getSimpleName();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("Microphone: ");
                                        sb.append(str);
                                        sb.append(" source=");
                                        sb.append(iIntValue);
                                        num = numValueOf5;
                                        try {
                                            sb.append(" start rejected=");
                                            sb.append(simpleName);
                                            sb.append("; trying next source");
                                            function2.invoke(sb.toString());
                                            Result.constructor-impl(Unit.INSTANCE);
                                        } catch (Throwable th3) {
                                            th = th3;
                                            Result.Companion companion4 = Result.Companion;
                                            Result.constructor-impl(ResultKt.createFailure(th));
                                            if (z5) {
                                                fpPurgePreparedTelephonyEffects();
                                            }
                                            Result.Companion companion5 = Result.Companion;
                                            audioRecordFpSpawnRecorder.release();
                                            Result.constructor-impl(Unit.INSTANCE);
                                            numValueOf5 = num;
                                            z7 = false;
                                            z5 = false;
                                            if (z7) {
                                                audioDeviceInfo3 = this.preferredInputDevice;
                                                Result.Companion companion6 = Result.Companion;
                                                MicrophoneUplink microphoneUplink2 = this;
                                                obj = Result.constructor-impl(audioRecordFpSpawnRecorder.getRoutedDevice());
                                                if (Result.isFailure-impl(obj)) {
                                                    obj = null;
                                                }
                                                AudioDeviceInfo audioDeviceInfo4 = (AudioDeviceInfo) obj;
                                                if (audioDeviceInfo3 != null) {
                                                }
                                                z2 = z5;
                                                audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder;
                                                numValueOf5 = numValueOf5;
                                                if (audioRecordFpSpawnRecorder != null) {
                                                    z3 = z2;
                                                } else if (numValueOf4 != null) {
                                                    int iIntValue2 = numValueOf4.intValue();
                                                    this.stats.fpUseOrigin(iIntValue2);
                                                    this.activeSource = iIntValue2;
                                                    audioRecordFpSpawnRecorder2 = fpSpawnRecorder(iIntValue2, i3, iMax);
                                                    if (audioRecordFpSpawnRecorder2 != null) {
                                                        if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                                                            this.echoCanceller = fpSpawnEchoCanceller();
                                                            this.effects = fpSpeechEffects(audioRecordFpSpawnRecorder2.getAudioSessionId());
                                                            z2 = true;
                                                        }
                                                        try {
                                                            audioRecordFpSpawnRecorder2.startRecording();
                                                            try {
                                                                if (audioRecordFpSpawnRecorder2.getRecordingState() != 3) {
                                                                    audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder2;
                                                                } else {
                                                                    Integer numValueOf6 = Integer.valueOf(audioRecordFpSpawnRecorder2.getRecordingState());
                                                                    try {
                                                                        throw new IllegalStateException(("recordingState=" + audioRecordFpSpawnRecorder2.getRecordingState()).toString());
                                                                    } catch (Throwable unused) {
                                                                        numValueOf5 = numValueOf6;
                                                                    }
                                                                }
                                                                Result.Companion companion7 = Result.Companion;
                                                                audioRecordFpSpawnRecorder2.release();
                                                                Result.constructor-impl(Unit.INSTANCE);
                                                            } catch (Throwable th4) {
                                                                Result.Companion companion8 = Result.Companion;
                                                                Result.constructor-impl(ResultKt.createFailure(th4));
                                                            }
                                                        } catch (Throwable unused2) {
                                                        }
                                                        if (z2) {
                                                            fpPurgePreparedTelephonyEffects();
                                                        }
                                                        audioRecordFpSpawnRecorder2 = null;
                                                        z2 = false;
                                                        audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder2;
                                                    } else {
                                                        audioRecordFpSpawnRecorder = null;
                                                    }
                                                    z3 = z2;
                                                } else {
                                                    z3 = z2;
                                                    audioRecordFpSpawnRecorder = null;
                                                }
                                                if (audioRecordFpSpawnRecorder == null) {
                                                    if (z3) {
                                                        fpPurgePreparedTelephonyEffects();
                                                    }
                                                    if (numValueOf5 != null) {
                                                        MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, null, Integer.valueOf(numValueOf5.intValue()), 2, null);
                                                    }
                                                    if (microphoneOpusEncoder != null) {
                                                        microphoneOpusEncoder.close();
                                                    }
                                                    this.running.set(false);
                                                    return false;
                                                }
                                                try {
                                                    datagramSocketOpenDatagramSocket = this.config.getNetworkStack().openDatagramSocket(InetAddress.getByName("::"), 0);
                                                    this.recorder = audioRecordFpSpawnRecorder;
                                                    this.socket = datagramSocketOpenDatagramSocket;
                                                    this.opusEncoder = microphoneOpusEncoder;
                                                    try {
                                                        if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                                                            if (!z3) {
                                                                this.echoCanceller = fpSpawnEchoCanceller();
                                                                this.effects = fpSpeechEffects(audioRecordFpSpawnRecorder.getAudioSessionId());
                                                            }
                                                            if (this.echoReference != null) {
                                                                if (this.echoCanceller != null) {
                                                                    z4 = true;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                DiagnosticLog.i("xcertplay-usb", "microphone echo canceller enabled=" + z4 + " tail=250ms");
                                                            }
                                                        }
                                                        if (audioRecordFpSpawnRecorder.getRecordingState() != 3) {
                                                            audioRecordFpSpawnRecorder.startRecording();
                                                        }
                                                        if (audioRecordFpSpawnRecorder.getRecordingState() != 3) {
                                                            MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, null, Integer.valueOf(audioRecordFpSpawnRecorder.getRecordingState()), 2, null);
                                                            release();
                                                            return false;
                                                        }
                                                        try {
                                                            Result.Companion companion9 = Result.Companion;
                                                            MicrophoneUplink microphoneUplink3 = this;
                                                            routedDevice = audioRecordFpSpawnRecorder.getRoutedDevice();
                                                            Function1<String, Unit> function3 = this.onDiagnostic;
                                                            audioDeviceInfo = this.preferredInputDevice;
                                                            if (audioDeviceInfo != null) {
                                                                numValueOf = Integer.valueOf(audioDeviceInfo.getId());
                                                            } else {
                                                                numValueOf = null;
                                                            }
                                                            audioDeviceInfo2 = this.preferredInputDevice;
                                                            if (audioDeviceInfo2 != null) {
                                                                numValueOf2 = Integer.valueOf(audioDeviceInfo2.getType());
                                                            } else {
                                                                numValueOf2 = null;
                                                            }
                                                            if (routedDevice != null) {
                                                                numValueOf3 = Integer.valueOf(routedDevice.getId());
                                                            } else {
                                                                numValueOf3 = null;
                                                            }
                                                            Integer numValueOf7 = routedDevice != null ? Integer.valueOf(routedDevice.getType()) : null;
                                                            function3.invoke("Microphone: route preferredId=" + numValueOf + " preferredType=" + numValueOf2 + " actualId=" + numValueOf3 + " actualType=" + numValueOf7 + " rtpClockHz=" + this.config.getRtpClockRate() + " timestampStep=" + this.config.getRtpSamplesPerPacket() + " softwareVoice=" + this.preferSoftwareOpus);
                                                            Result.constructor-impl(Unit.INSTANCE);
                                                        } catch (Throwable th5) {
                                                            Result.Companion companion10 = Result.Companion;
                                                            Result.constructor-impl(ResultKt.createFailure(th5));
                                                        }
                                                        this.stats.fpRecorderPrimed(audioRecordFpSpawnRecorder.getState(), audioRecordFpSpawnRecorder.getRecordingState(), audioRecordFpSpawnRecorder.getSampleRate(), audioRecordFpSpawnRecorder.getChannelCount(), audioRecordFpSpawnRecorder.getAudioFormat());
                                                        this.stats.started(fpCourseKind(audioRecordFpSpawnRecorder));
                                                        fpDigestEchoPhase("start");
                                                        Thread thread = new Thread(new Runnable() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda10
                                                            @Override // java.lang.Runnable
                                                            public final void run() throws Throwable {
                                                                this.f$0.capture(audioRecordFpSpawnRecorder, datagramSocketOpenDatagramSocket);
                                                            }
                                                        }, "carplay-mic");
                                                        thread.setDaemon(true);
                                                        thread.start();
                                                        this.thread = thread;
                                                        return true;
                                                    } catch (Exception e) {
                                                        Exception exc = e;
                                                        DiagnosticLog.e("xcertplay-usb", "microphone recording failed", exc);
                                                        MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, exc, null, 4, null);
                                                        release();
                                                        return false;
                                                    }
                                                } catch (Exception e2) {
                                                    Exception exc2 = e2;
                                                    DiagnosticLog.e("xcertplay-usb", "microphone socket creation failed", exc2);
                                                    MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.SOCKET_CREATION, exc2, null, 4, null);
                                                    if (z3) {
                                                        fpPurgePreparedTelephonyEffects();
                                                    }
                                                    try {
                                                        Result.Companion companion11 = Result.Companion;
                                                        if (audioRecordFpSpawnRecorder.getRecordingState() == 3) {
                                                            audioRecordFpSpawnRecorder.stop();
                                                        }
                                                        Result.constructor-impl(Unit.INSTANCE);
                                                    } catch (Throwable th6) {
                                                        Result.Companion companion12 = Result.Companion;
                                                        Result.constructor-impl(ResultKt.createFailure(th6));
                                                    }
                                                    audioRecordFpSpawnRecorder.release();
                                                    if (microphoneOpusEncoder != null) {
                                                        microphoneOpusEncoder.close();
                                                    }
                                                    this.running.set(false);
                                                    return false;
                                                }
                                            }
                                            z2 = z5;
                                            it2 = it;
                                            z8 = z6;
                                            numValueOf4 = numValueOf4;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        num = numValueOf5;
                                    }
                                    if (z5) {
                                        fpPurgePreparedTelephonyEffects();
                                    }
                                    try {
                                        Result.Companion companion13 = Result.Companion;
                                        audioRecordFpSpawnRecorder.release();
                                        Result.constructor-impl(Unit.INSTANCE);
                                    } catch (Throwable th8) {
                                        Result.Companion companion14 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th8));
                                    }
                                    numValueOf5 = num;
                                    z7 = false;
                                    z5 = false;
                                    if (z7) {
                                        audioDeviceInfo3 = this.preferredInputDevice;
                                        Result.Companion companion15 = Result.Companion;
                                        MicrophoneUplink microphoneUplink4 = this;
                                        obj = Result.constructor-impl(audioRecordFpSpawnRecorder.getRoutedDevice());
                                        if (Result.isFailure-impl(obj)) {
                                            obj = null;
                                        }
                                        AudioDeviceInfo audioDeviceInfo5 = (AudioDeviceInfo) obj;
                                        if (audioDeviceInfo3 != null) {
                                        }
                                        z2 = z5;
                                        audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder;
                                        numValueOf5 = numValueOf5;
                                        if (audioRecordFpSpawnRecorder != null) {
                                            z3 = z2;
                                        } else if (numValueOf4 != null) {
                                            int iIntValue3 = numValueOf4.intValue();
                                            this.stats.fpUseOrigin(iIntValue3);
                                            this.activeSource = iIntValue3;
                                            audioRecordFpSpawnRecorder2 = fpSpawnRecorder(iIntValue3, i3, iMax);
                                            if (audioRecordFpSpawnRecorder2 != null) {
                                                if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                                                    this.echoCanceller = fpSpawnEchoCanceller();
                                                    this.effects = fpSpeechEffects(audioRecordFpSpawnRecorder2.getAudioSessionId());
                                                    z2 = true;
                                                }
                                                audioRecordFpSpawnRecorder2.startRecording();
                                                if (audioRecordFpSpawnRecorder2.getRecordingState() != 3) {
                                                    Integer numValueOf8 = Integer.valueOf(audioRecordFpSpawnRecorder2.getRecordingState());
                                                    throw new IllegalStateException(("recordingState=" + audioRecordFpSpawnRecorder2.getRecordingState()).toString());
                                                }
                                                audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder2;
                                                if (z2) {
                                                    fpPurgePreparedTelephonyEffects();
                                                }
                                                Result.Companion companion16 = Result.Companion;
                                                audioRecordFpSpawnRecorder2.release();
                                                Result.constructor-impl(Unit.INSTANCE);
                                                audioRecordFpSpawnRecorder2 = null;
                                                z2 = false;
                                                audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder2;
                                            } else {
                                                audioRecordFpSpawnRecorder = null;
                                            }
                                            z3 = z2;
                                        } else {
                                            z3 = z2;
                                            audioRecordFpSpawnRecorder = null;
                                        }
                                        if (audioRecordFpSpawnRecorder == null) {
                                            if (z3) {
                                                fpPurgePreparedTelephonyEffects();
                                            }
                                            if (numValueOf5 != null) {
                                                MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, null, Integer.valueOf(numValueOf5.intValue()), 2, null);
                                            }
                                            if (microphoneOpusEncoder != null) {
                                                microphoneOpusEncoder.close();
                                            }
                                            this.running.set(false);
                                            return false;
                                        }
                                        datagramSocketOpenDatagramSocket = this.config.getNetworkStack().openDatagramSocket(InetAddress.getByName("::"), 0);
                                        this.recorder = audioRecordFpSpawnRecorder;
                                        this.socket = datagramSocketOpenDatagramSocket;
                                        this.opusEncoder = microphoneOpusEncoder;
                                        if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                                            if (!z3) {
                                                this.echoCanceller = fpSpawnEchoCanceller();
                                                this.effects = fpSpeechEffects(audioRecordFpSpawnRecorder.getAudioSessionId());
                                            }
                                            if (this.echoReference != null) {
                                                if (this.echoCanceller != null) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                DiagnosticLog.i("xcertplay-usb", "microphone echo canceller enabled=" + z4 + " tail=250ms");
                                            }
                                        }
                                        if (audioRecordFpSpawnRecorder.getRecordingState() != 3) {
                                            audioRecordFpSpawnRecorder.startRecording();
                                        }
                                        if (audioRecordFpSpawnRecorder.getRecordingState() != 3) {
                                            MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, null, Integer.valueOf(audioRecordFpSpawnRecorder.getRecordingState()), 2, null);
                                            release();
                                            return false;
                                        }
                                        Result.Companion companion17 = Result.Companion;
                                        MicrophoneUplink microphoneUplink5 = this;
                                        routedDevice = audioRecordFpSpawnRecorder.getRoutedDevice();
                                        Function1<String, Unit> function4 = this.onDiagnostic;
                                        audioDeviceInfo = this.preferredInputDevice;
                                        if (audioDeviceInfo != null) {
                                            numValueOf = Integer.valueOf(audioDeviceInfo.getId());
                                        } else {
                                            numValueOf = null;
                                        }
                                        audioDeviceInfo2 = this.preferredInputDevice;
                                        if (audioDeviceInfo2 != null) {
                                            numValueOf2 = Integer.valueOf(audioDeviceInfo2.getType());
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        if (routedDevice != null) {
                                            numValueOf3 = Integer.valueOf(routedDevice.getId());
                                        } else {
                                            numValueOf3 = null;
                                        }
                                        if (routedDevice != null) {
                                        }
                                        function4.invoke("Microphone: route preferredId=" + numValueOf + " preferredType=" + numValueOf2 + " actualId=" + numValueOf3 + " actualType=" + numValueOf7 + " rtpClockHz=" + this.config.getRtpClockRate() + " timestampStep=" + this.config.getRtpSamplesPerPacket() + " softwareVoice=" + this.preferSoftwareOpus);
                                        Result.constructor-impl(Unit.INSTANCE);
                                        this.stats.fpRecorderPrimed(audioRecordFpSpawnRecorder.getState(), audioRecordFpSpawnRecorder.getRecordingState(), audioRecordFpSpawnRecorder.getSampleRate(), audioRecordFpSpawnRecorder.getChannelCount(), audioRecordFpSpawnRecorder.getAudioFormat());
                                        this.stats.started(fpCourseKind(audioRecordFpSpawnRecorder));
                                        fpDigestEchoPhase("start");
                                        Thread thread2 = new Thread(new Runnable() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda10
                                            @Override // java.lang.Runnable
                                            public final void run() throws Throwable {
                                                this.f$0.capture(audioRecordFpSpawnRecorder, datagramSocketOpenDatagramSocket);
                                            }
                                        }, "carplay-mic");
                                        thread2.setDaemon(true);
                                        thread2.start();
                                        this.thread = thread2;
                                        return true;
                                    }
                                    z2 = z5;
                                    it2 = it;
                                    z8 = z6;
                                    numValueOf4 = numValueOf4;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                Result.Companion companion18 = Result.Companion;
                                Function1<String, Unit> function5 = this.onDiagnostic;
                                String simpleName2 = th.getClass().getSimpleName();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Microphone: ");
                                sb2.append(str);
                                sb2.append(" source=");
                                sb2.append(iIntValue);
                                num = numValueOf5;
                                sb2.append(" start rejected=");
                                sb2.append(simpleName2);
                                sb2.append("; trying next source");
                                function5.invoke(sb2.toString());
                                Result.constructor-impl(Unit.INSTANCE);
                                if (z5) {
                                    fpPurgePreparedTelephonyEffects();
                                }
                                Result.Companion companion19 = Result.Companion;
                                audioRecordFpSpawnRecorder.release();
                                Result.constructor-impl(Unit.INSTANCE);
                                numValueOf5 = num;
                                z7 = false;
                                z5 = false;
                                if (z7) {
                                    audioDeviceInfo3 = this.preferredInputDevice;
                                    Result.Companion companion110 = Result.Companion;
                                    MicrophoneUplink microphoneUplink6 = this;
                                    obj = Result.constructor-impl(audioRecordFpSpawnRecorder.getRoutedDevice());
                                    if (Result.isFailure-impl(obj)) {
                                        obj = null;
                                    }
                                    AudioDeviceInfo audioDeviceInfo6 = (AudioDeviceInfo) obj;
                                    if (audioDeviceInfo3 != null) {
                                    }
                                    z2 = z5;
                                    audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder;
                                    numValueOf5 = numValueOf5;
                                    if (audioRecordFpSpawnRecorder != null) {
                                        z3 = z2;
                                    } else if (numValueOf4 != null) {
                                        int iIntValue4 = numValueOf4.intValue();
                                        this.stats.fpUseOrigin(iIntValue4);
                                        this.activeSource = iIntValue4;
                                        audioRecordFpSpawnRecorder2 = fpSpawnRecorder(iIntValue4, i3, iMax);
                                        if (audioRecordFpSpawnRecorder2 != null) {
                                            if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                                                this.echoCanceller = fpSpawnEchoCanceller();
                                                this.effects = fpSpeechEffects(audioRecordFpSpawnRecorder2.getAudioSessionId());
                                                z2 = true;
                                            }
                                            audioRecordFpSpawnRecorder2.startRecording();
                                            if (audioRecordFpSpawnRecorder2.getRecordingState() != 3) {
                                                Integer numValueOf9 = Integer.valueOf(audioRecordFpSpawnRecorder2.getRecordingState());
                                                throw new IllegalStateException(("recordingState=" + audioRecordFpSpawnRecorder2.getRecordingState()).toString());
                                            }
                                            audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder2;
                                            if (z2) {
                                                fpPurgePreparedTelephonyEffects();
                                            }
                                            Result.Companion companion111 = Result.Companion;
                                            audioRecordFpSpawnRecorder2.release();
                                            Result.constructor-impl(Unit.INSTANCE);
                                            audioRecordFpSpawnRecorder2 = null;
                                            z2 = false;
                                            audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder2;
                                        } else {
                                            audioRecordFpSpawnRecorder = null;
                                        }
                                        z3 = z2;
                                    } else {
                                        z3 = z2;
                                        audioRecordFpSpawnRecorder = null;
                                    }
                                    if (audioRecordFpSpawnRecorder == null) {
                                        if (z3) {
                                            fpPurgePreparedTelephonyEffects();
                                        }
                                        if (numValueOf5 != null) {
                                            MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, null, Integer.valueOf(numValueOf5.intValue()), 2, null);
                                        }
                                        if (microphoneOpusEncoder != null) {
                                            microphoneOpusEncoder.close();
                                        }
                                        this.running.set(false);
                                        return false;
                                    }
                                    datagramSocketOpenDatagramSocket = this.config.getNetworkStack().openDatagramSocket(InetAddress.getByName("::"), 0);
                                    this.recorder = audioRecordFpSpawnRecorder;
                                    this.socket = datagramSocketOpenDatagramSocket;
                                    this.opusEncoder = microphoneOpusEncoder;
                                    if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                                        if (!z3) {
                                            this.echoCanceller = fpSpawnEchoCanceller();
                                            this.effects = fpSpeechEffects(audioRecordFpSpawnRecorder.getAudioSessionId());
                                        }
                                        if (this.echoReference != null) {
                                            if (this.echoCanceller != null) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            DiagnosticLog.i("xcertplay-usb", "microphone echo canceller enabled=" + z4 + " tail=250ms");
                                        }
                                    }
                                    if (audioRecordFpSpawnRecorder.getRecordingState() != 3) {
                                        audioRecordFpSpawnRecorder.startRecording();
                                    }
                                    if (audioRecordFpSpawnRecorder.getRecordingState() != 3) {
                                        MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, null, Integer.valueOf(audioRecordFpSpawnRecorder.getRecordingState()), 2, null);
                                        release();
                                        return false;
                                    }
                                    Result.Companion companion112 = Result.Companion;
                                    MicrophoneUplink microphoneUplink7 = this;
                                    routedDevice = audioRecordFpSpawnRecorder.getRoutedDevice();
                                    Function1<String, Unit> function6 = this.onDiagnostic;
                                    audioDeviceInfo = this.preferredInputDevice;
                                    if (audioDeviceInfo != null) {
                                        numValueOf = Integer.valueOf(audioDeviceInfo.getId());
                                    } else {
                                        numValueOf = null;
                                    }
                                    audioDeviceInfo2 = this.preferredInputDevice;
                                    if (audioDeviceInfo2 != null) {
                                        numValueOf2 = Integer.valueOf(audioDeviceInfo2.getType());
                                    } else {
                                        numValueOf2 = null;
                                    }
                                    if (routedDevice != null) {
                                        numValueOf3 = Integer.valueOf(routedDevice.getId());
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    if (routedDevice != null) {
                                    }
                                    function6.invoke("Microphone: route preferredId=" + numValueOf + " preferredType=" + numValueOf2 + " actualId=" + numValueOf3 + " actualType=" + numValueOf7 + " rtpClockHz=" + this.config.getRtpClockRate() + " timestampStep=" + this.config.getRtpSamplesPerPacket() + " softwareVoice=" + this.preferSoftwareOpus);
                                    Result.constructor-impl(Unit.INSTANCE);
                                    this.stats.fpRecorderPrimed(audioRecordFpSpawnRecorder.getState(), audioRecordFpSpawnRecorder.getRecordingState(), audioRecordFpSpawnRecorder.getSampleRate(), audioRecordFpSpawnRecorder.getChannelCount(), audioRecordFpSpawnRecorder.getAudioFormat());
                                    this.stats.started(fpCourseKind(audioRecordFpSpawnRecorder));
                                    fpDigestEchoPhase("start");
                                    Thread thread3 = new Thread(new Runnable() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda10
                                        @Override // java.lang.Runnable
                                        public final void run() throws Throwable {
                                            this.f$0.capture(audioRecordFpSpawnRecorder, datagramSocketOpenDatagramSocket);
                                        }
                                    }, "carplay-mic");
                                    thread3.setDaemon(true);
                                    thread3.start();
                                    this.thread = thread3;
                                    return true;
                                }
                                z2 = z5;
                                it2 = it;
                                z8 = z6;
                                numValueOf4 = numValueOf4;
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        z6 = z8;
                    }
                }
            }
            audioDeviceInfo3 = this.preferredInputDevice;
            try {
                Result.Companion companion113 = Result.Companion;
                MicrophoneUplink microphoneUplink8 = this;
                obj = Result.constructor-impl(audioRecordFpSpawnRecorder.getRoutedDevice());
            } catch (Throwable th11) {
                Result.Companion companion20 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th11));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            AudioDeviceInfo audioDeviceInfo7 = (AudioDeviceInfo) obj;
            if (audioDeviceInfo3 != null || !fpVerifyUnwantedCabinMismatch(audioDeviceInfo3, audioDeviceInfo7)) {
                z2 = z5;
                audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder;
                numValueOf5 = numValueOf5;
                break;
            }
            try {
                Result.Companion companion21 = Result.Companion;
                MicrophoneUplink microphoneUplink9 = this;
                num2 = numValueOf5;
                try {
                    audioRecord = audioRecordFpSpawnRecorder;
                    try {
                        this.onDiagnostic.invoke("Microphone: " + str + " source=" + iIntValue + " routed to id=" + (audioDeviceInfo7 != null ? Integer.valueOf(audioDeviceInfo7.getId()) : null) + " type=" + (audioDeviceInfo7 != null ? Integer.valueOf(audioDeviceInfo7.getType()) : null) + " (wanted " + audioDeviceInfo3.getId() + ":" + audioDeviceInfo3.getType() + "); trying next source");
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th12) {
                        th = th12;
                        Result.Companion companion22 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th13) {
                    th = th13;
                    audioRecord = audioRecordFpSpawnRecorder;
                    Result.Companion companion23 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                    if (numValueOf4 == null) {
                        numValueOf4 = Integer.valueOf(iIntValue);
                    } else {
                        numValueOf4 = numValueOf4;
                    }
                    if (z5) {
                        fpPurgePreparedTelephonyEffects();
                    }
                    Result.Companion companion24 = Result.Companion;
                    MicrophoneUplink microphoneUplink10 = this;
                    audioRecord.stop();
                    Result.constructor-impl(Unit.INSTANCE);
                    Result.Companion companion25 = Result.Companion;
                    MicrophoneUplink microphoneUplink11 = this;
                    audioRecord.release();
                    Result.constructor-impl(Unit.INSTANCE);
                    it2 = it;
                    z8 = z6;
                    numValueOf5 = num2;
                }
            } catch (Throwable th14) {
                th = th14;
                num2 = numValueOf5;
            }
            if (numValueOf4 == null) {
                numValueOf4 = Integer.valueOf(iIntValue);
            } else {
                numValueOf4 = numValueOf4;
            }
            if (z5) {
                fpPurgePreparedTelephonyEffects();
            }
            try {
                Result.Companion companion26 = Result.Companion;
                MicrophoneUplink microphoneUplink12 = this;
                audioRecord.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th15) {
                Result.Companion companion27 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th15));
            }
            try {
                Result.Companion companion28 = Result.Companion;
                MicrophoneUplink microphoneUplink13 = this;
                audioRecord.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th16) {
                Result.Companion companion29 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th16));
            }
            it2 = it;
            z8 = z6;
            numValueOf5 = num2;
        }
        if (audioRecordFpSpawnRecorder != null) {
            z3 = z2;
        } else if (numValueOf4 != null) {
            int iIntValue5 = numValueOf4.intValue();
            this.stats.fpUseOrigin(iIntValue5);
            this.activeSource = iIntValue5;
            audioRecordFpSpawnRecorder2 = fpSpawnRecorder(iIntValue5, i3, iMax);
            if (audioRecordFpSpawnRecorder2 != null) {
                if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                    this.echoCanceller = fpSpawnEchoCanceller();
                    this.effects = fpSpeechEffects(audioRecordFpSpawnRecorder2.getAudioSessionId());
                    z2 = true;
                }
                audioRecordFpSpawnRecorder2.startRecording();
                if (audioRecordFpSpawnRecorder2.getRecordingState() != 3) {
                    Integer numValueOf10 = Integer.valueOf(audioRecordFpSpawnRecorder2.getRecordingState());
                    throw new IllegalStateException(("recordingState=" + audioRecordFpSpawnRecorder2.getRecordingState()).toString());
                }
                audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder2;
                if (z2) {
                    fpPurgePreparedTelephonyEffects();
                }
                Result.Companion companion114 = Result.Companion;
                audioRecordFpSpawnRecorder2.release();
                Result.constructor-impl(Unit.INSTANCE);
                audioRecordFpSpawnRecorder2 = null;
                z2 = false;
                audioRecordFpSpawnRecorder = audioRecordFpSpawnRecorder2;
            } else {
                audioRecordFpSpawnRecorder = null;
            }
            z3 = z2;
        } else {
            z3 = z2;
            audioRecordFpSpawnRecorder = null;
        }
        if (audioRecordFpSpawnRecorder == null) {
            if (z3) {
                fpPurgePreparedTelephonyEffects();
            }
            if (numValueOf5 != null) {
                MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, null, Integer.valueOf(numValueOf5.intValue()), 2, null);
            }
            if (microphoneOpusEncoder != null) {
                microphoneOpusEncoder.close();
            }
            this.running.set(false);
            return false;
        }
        datagramSocketOpenDatagramSocket = this.config.getNetworkStack().openDatagramSocket(InetAddress.getByName("::"), 0);
        this.recorder = audioRecordFpSpawnRecorder;
        this.socket = datagramSocketOpenDatagramSocket;
        this.opusEncoder = microphoneOpusEncoder;
        if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
            if (!z3) {
                this.echoCanceller = fpSpawnEchoCanceller();
                this.effects = fpSpeechEffects(audioRecordFpSpawnRecorder.getAudioSessionId());
            }
            if (this.echoReference != null) {
                if (this.echoCanceller != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                DiagnosticLog.i("xcertplay-usb", "microphone echo canceller enabled=" + z4 + " tail=250ms");
            }
        }
        if (audioRecordFpSpawnRecorder.getRecordingState() != 3) {
            audioRecordFpSpawnRecorder.startRecording();
        }
        if (audioRecordFpSpawnRecorder.getRecordingState() != 3) {
            MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, null, Integer.valueOf(audioRecordFpSpawnRecorder.getRecordingState()), 2, null);
            release();
            return false;
        }
        Result.Companion companion115 = Result.Companion;
        MicrophoneUplink microphoneUplink14 = this;
        routedDevice = audioRecordFpSpawnRecorder.getRoutedDevice();
        Function1<String, Unit> function7 = this.onDiagnostic;
        audioDeviceInfo = this.preferredInputDevice;
        if (audioDeviceInfo != null) {
            numValueOf = Integer.valueOf(audioDeviceInfo.getId());
        } else {
            numValueOf = null;
        }
        audioDeviceInfo2 = this.preferredInputDevice;
        if (audioDeviceInfo2 != null) {
            numValueOf2 = Integer.valueOf(audioDeviceInfo2.getType());
        } else {
            numValueOf2 = null;
        }
        if (routedDevice != null) {
            numValueOf3 = Integer.valueOf(routedDevice.getId());
        } else {
            numValueOf3 = null;
        }
        if (routedDevice != null) {
        }
        function7.invoke("Microphone: route preferredId=" + numValueOf + " preferredType=" + numValueOf2 + " actualId=" + numValueOf3 + " actualType=" + numValueOf7 + " rtpClockHz=" + this.config.getRtpClockRate() + " timestampStep=" + this.config.getRtpSamplesPerPacket() + " softwareVoice=" + this.preferSoftwareOpus);
        Result.constructor-impl(Unit.INSTANCE);
        this.stats.fpRecorderPrimed(audioRecordFpSpawnRecorder.getState(), audioRecordFpSpawnRecorder.getRecordingState(), audioRecordFpSpawnRecorder.getSampleRate(), audioRecordFpSpawnRecorder.getChannelCount(), audioRecordFpSpawnRecorder.getAudioFormat());
        this.stats.started(fpCourseKind(audioRecordFpSpawnRecorder));
        fpDigestEchoPhase("start");
        Thread thread4 = new Thread(new Runnable() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.capture(audioRecordFpSpawnRecorder, datagramSocketOpenDatagramSocket);
            }
        }, "carplay-mic");
        thread4.setDaemon(true);
        thread4.start();
        this.thread = thread4;
        return true;
    }

    private final AudioRecord fpSpawnRecorder(int i, int i2, int i3) {
        Object obj;
        Object obj2;
        try {
            AudioRecord audioRecordBuild = new AudioRecord.Builder().setAudioSource(i).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(this.config.getSampleRate()).setChannelMask(i2).build()).setBufferSizeInBytes(i3).build();
            if (audioRecordBuild.getState() != 1) {
                DiagnosticLog.w("xcertplay-usb", "microphone recorder failed to initialize source=" + i);
                MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDER_INITIALIZATION, null, Integer.valueOf(audioRecordBuild.getState()), 2, null);
                audioRecordBuild.release();
                return null;
            }
            AudioDeviceInfo audioDeviceInfo = this.preferredInputDevice;
            if (audioDeviceInfo != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    MicrophoneUplink microphoneUplink = this;
                    obj = Result.constructor-impl(Boolean.valueOf(audioRecordBuild.setPreferredDevice(audioDeviceInfo)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = false;
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                try {
                    Result.Companion companion3 = Result.Companion;
                    MicrophoneUplink microphoneUplink2 = this;
                    this.onDiagnostic.invoke("Microphone: preferred input type=" + audioDeviceInfo.getType() + " accepted=" + zBooleanValue);
                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                Result.box-impl(obj2);
            }
            return audioRecordBuild;
        } catch (Exception e) {
            Exception exc = e;
            DiagnosticLog.e("xcertplay-usb", "microphone recorder creation failed source=" + i, exc);
            MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDER_CREATION, exc, null, 4, null);
            return null;
        }
    }

    private final CallEchoCanceller fpSpawnEchoCanceller() {
        EchoReference echoReference = this.echoReference;
        if (echoReference == null) {
            return null;
        }
        if (this.config.getChannels() != 1 || this.config.getSampleRate() != echoReference.getSampleRate()) {
            DiagnosticLog.i("xcertplay-usb", "microphone echo canceller skipped rate=" + this.config.getSampleRate() + " channels=" + this.config.getChannels());
            return null;
        }
        return (CallEchoCanceller) this.echoCancellerFactory.invoke(Integer.valueOf(this.config.getFrameBytes() / 2), Integer.valueOf(this.config.getSampleRate()), 250);
    }

    private final List<AudioEffect> fpSpeechEffects(final int i) {
        Object obj;
        AudioEffect audioEffectFpOpEnabledEffect;
        if (PhoneAudioRoute.INSTANCE.carPlayCallsUseCarAudio()) {
            DiagnosticLog.i("xcertplay-usb", "microphone effects left to the car's phone audio state");
            return CollectionsKt.emptyList();
        }
        AudioEffect audioEffectFpOpEnabledEffect2 = null;
        if (this.echoCanceller != null) {
            try {
                Result.Companion companion = Result.Companion;
                MicrophoneUplink microphoneUplink = this;
                obj = Result.constructor-impl(Boolean.valueOf(AcousticEchoCanceler.isAvailable()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = true;
            }
            if (((Boolean) obj).booleanValue()) {
                AudioEffect audioEffectFpOpConfiguredEffect = fpOpConfiguredEffect("AEC", false, new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return MicrophoneUplink.voiceEffects$lambda$25(i);
                    }
                });
                if (audioEffectFpOpConfiguredEffect == null) {
                    CallEchoCanceller callEchoCanceller = this.echoCanceller;
                    if (callEchoCanceller != null) {
                        callEchoCanceller.close();
                    }
                    this.echoCanceller = null;
                    DiagnosticLog.w("xcertplay-usb", "microphone native echo canceller skipped: platform AEC could not be disabled");
                }
                audioEffectFpOpEnabledEffect2 = audioEffectFpOpConfiguredEffect;
            }
        }
        if (this.echoCanceller == null) {
            audioEffectFpOpEnabledEffect2 = fpOpEnabledEffect("AEC", new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda5
                public final Object invoke() {
                    return MicrophoneUplink.voiceEffects$lambda$26(i);
                }
            });
        }
        if (this.echoCanceller != null) {
            audioEffectFpOpEnabledEffect = fpOpConfiguredEffect("NS", false, new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda6
                public final Object invoke() {
                    return MicrophoneUplink.voiceEffects$lambda$27(i);
                }
            });
        } else {
            audioEffectFpOpEnabledEffect = fpOpEnabledEffect("NS", new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda7
                public final Object invoke() {
                    return MicrophoneUplink.voiceEffects$lambda$28(i);
                }
            });
        }
        return CollectionsKt.listOfNotNull(new AudioEffect[]{audioEffectFpOpEnabledEffect2, audioEffectFpOpEnabledEffect});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioEffect voiceEffects$lambda$25(int i) {
        return AcousticEchoCanceler.create(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioEffect voiceEffects$lambda$26(int i) {
        return AcousticEchoCanceler.isAvailable() ? AcousticEchoCanceler.create(i) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioEffect voiceEffects$lambda$27(int i) {
        if (NoiseSuppressor.isAvailable()) {
            return NoiseSuppressor.create(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioEffect voiceEffects$lambda$28(int i) {
        if (NoiseSuppressor.isAvailable()) {
            return NoiseSuppressor.create(i);
        }
        return null;
    }

    private final AudioEffect fpOpEnabledEffect(String str, Function0<? extends AudioEffect> function0) {
        return fpOpConfiguredEffect(str, true, function0);
    }

    private final AudioEffect fpOpConfiguredEffect(String str, boolean z, Function0<? extends AudioEffect> function0) {
        AudioEffect audioEffect;
        try {
            audioEffect = (AudioEffect) function0.invoke();
            try {
                if (audioEffect != null) {
                    int enabled = audioEffect.setEnabled(z);
                    if (enabled == 0 && audioEffect.getEnabled() == z) {
                        DiagnosticLog.i("xcertplay-usb", "microphone effect=" + str + " enabled=" + z);
                        return audioEffect;
                    }
                    DiagnosticLog.w("xcertplay-usb", "microphone effect=" + str + " could not be " + (z ? "enabled" : "disabled") + " status=" + enabled);
                } else {
                    DiagnosticLog.i("xcertplay-usb", "microphone effect=" + str + " unavailable");
                }
            } catch (RuntimeException e) {
                e = e;
                DiagnosticLog.w("xcertplay-usb", "microphone effect=" + str + " unavailable; continuing without it", e);
            }
        } catch (RuntimeException e2) {
            e = e2;
            audioEffect = null;
        }
        if (audioEffect != null) {
            fpDropEffect(audioEffect);
        }
        return null;
    }

    private final void fpPurgePreparedTelephonyEffects() {
        List<? extends AudioEffect> list = this.effects;
        this.effects = CollectionsKt.emptyList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            fpDropEffect((AudioEffect) it.next());
        }
        CallEchoCanceller callEchoCanceller = this.echoCanceller;
        if (callEchoCanceller != null) {
            callEchoCanceller.close();
        }
        this.echoCanceller = null;
    }

    private final void fpDropEffect(AudioEffect audioEffect) {
        try {
            audioEffect.release();
        } catch (RuntimeException e) {
            DiagnosticLog.w("xcertplay-usb", "microphone effect release failed", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:182:0x048a  */
    /* JADX WARN: Code duplicated, block: B:215:0x052f  */
    /* JADX WARN: Code duplicated, block: B:218:0x053d A[Catch: all -> 0x0617, Exception -> 0x061d, TryCatch #12 {Exception -> 0x061d, all -> 0x0617, blocks: (B:87:0x0212, B:89:0x0217, B:90:0x021f, B:94:0x022e, B:96:0x023b, B:98:0x0247, B:99:0x0257, B:102:0x0276, B:109:0x0298, B:128:0x02ec, B:131:0x02f9, B:133:0x0301, B:135:0x030f, B:137:0x033c, B:138:0x0342, B:140:0x0348, B:145:0x0366, B:147:0x036a, B:150:0x0379, B:159:0x03d6, B:161:0x03e0, B:163:0x03f3, B:165:0x0401, B:173:0x0445, B:179:0x047a, B:181:0x0482, B:178:0x0471, B:158:0x03cd, B:185:0x049b, B:187:0x04a3, B:189:0x04b7, B:191:0x04c1, B:198:0x04d3, B:200:0x04d7, B:203:0x0500, B:206:0x050a, B:214:0x0523, B:218:0x053d, B:219:0x0542, B:221:0x0549, B:229:0x056d, B:232:0x058a, B:234:0x0592, B:239:0x05d9, B:209:0x0510, B:211:0x0519, B:136:0x0326, B:127:0x02e2), top: B:294:0x0212 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0549 A[Catch: all -> 0x0617, Exception -> 0x061d, TryCatch #12 {Exception -> 0x061d, all -> 0x0617, blocks: (B:87:0x0212, B:89:0x0217, B:90:0x021f, B:94:0x022e, B:96:0x023b, B:98:0x0247, B:99:0x0257, B:102:0x0276, B:109:0x0298, B:128:0x02ec, B:131:0x02f9, B:133:0x0301, B:135:0x030f, B:137:0x033c, B:138:0x0342, B:140:0x0348, B:145:0x0366, B:147:0x036a, B:150:0x0379, B:159:0x03d6, B:161:0x03e0, B:163:0x03f3, B:165:0x0401, B:173:0x0445, B:179:0x047a, B:181:0x0482, B:178:0x0471, B:158:0x03cd, B:185:0x049b, B:187:0x04a3, B:189:0x04b7, B:191:0x04c1, B:198:0x04d3, B:200:0x04d7, B:203:0x0500, B:206:0x050a, B:214:0x0523, B:218:0x053d, B:219:0x0542, B:221:0x0549, B:229:0x056d, B:232:0x058a, B:234:0x0592, B:239:0x05d9, B:209:0x0510, B:211:0x0519, B:136:0x0326, B:127:0x02e2), top: B:294:0x0212 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0564  */
    /* JADX WARN: Code duplicated, block: B:224:0x0566  */
    /* JADX WARN: Code duplicated, block: B:226:0x0569  */
    /* JADX WARN: Code duplicated, block: B:227:0x056a  */
    /* JADX WARN: Code duplicated, block: B:229:0x056d A[Catch: all -> 0x0617, Exception -> 0x061d, TryCatch #12 {Exception -> 0x061d, all -> 0x0617, blocks: (B:87:0x0212, B:89:0x0217, B:90:0x021f, B:94:0x022e, B:96:0x023b, B:98:0x0247, B:99:0x0257, B:102:0x0276, B:109:0x0298, B:128:0x02ec, B:131:0x02f9, B:133:0x0301, B:135:0x030f, B:137:0x033c, B:138:0x0342, B:140:0x0348, B:145:0x0366, B:147:0x036a, B:150:0x0379, B:159:0x03d6, B:161:0x03e0, B:163:0x03f3, B:165:0x0401, B:173:0x0445, B:179:0x047a, B:181:0x0482, B:178:0x0471, B:158:0x03cd, B:185:0x049b, B:187:0x04a3, B:189:0x04b7, B:191:0x04c1, B:198:0x04d3, B:200:0x04d7, B:203:0x0500, B:206:0x050a, B:214:0x0523, B:218:0x053d, B:219:0x0542, B:221:0x0549, B:229:0x056d, B:232:0x058a, B:234:0x0592, B:239:0x05d9, B:209:0x0510, B:211:0x0519, B:136:0x0326, B:127:0x02e2), top: B:294:0x0212 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x0586  */
    /* JADX WARN: Code duplicated, block: B:231:0x0588 A[PHI: r26
      0x0588: PHI (r26v8 com.shilapi.xcertplay.media.MicrophoneFramePacer) = (r26v5 com.shilapi.xcertplay.media.MicrophoneFramePacer), (r26v10 com.shilapi.xcertplay.media.MicrophoneFramePacer) binds: [B:220:0x0547, B:230:0x0586] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:234:0x0592 A[Catch: all -> 0x0617, Exception -> 0x061d, TryCatch #12 {Exception -> 0x061d, all -> 0x0617, blocks: (B:87:0x0212, B:89:0x0217, B:90:0x021f, B:94:0x022e, B:96:0x023b, B:98:0x0247, B:99:0x0257, B:102:0x0276, B:109:0x0298, B:128:0x02ec, B:131:0x02f9, B:133:0x0301, B:135:0x030f, B:137:0x033c, B:138:0x0342, B:140:0x0348, B:145:0x0366, B:147:0x036a, B:150:0x0379, B:159:0x03d6, B:161:0x03e0, B:163:0x03f3, B:165:0x0401, B:173:0x0445, B:179:0x047a, B:181:0x0482, B:178:0x0471, B:158:0x03cd, B:185:0x049b, B:187:0x04a3, B:189:0x04b7, B:191:0x04c1, B:198:0x04d3, B:200:0x04d7, B:203:0x0500, B:206:0x050a, B:214:0x0523, B:218:0x053d, B:219:0x0542, B:221:0x0549, B:229:0x056d, B:232:0x058a, B:234:0x0592, B:239:0x05d9, B:209:0x0510, B:211:0x0519, B:136:0x0326, B:127:0x02e2), top: B:294:0x0212 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x0627 A[EDGE_INSN: B:255:0x0627->B:256:0x062c BREAK  A[LOOP:0: B:55:0x0155->B:174:0x044e, LOOP_LABEL: LOOP:0: B:55:0x0155->B:174:0x044e], PHI: r6 r9 r10
      0x0627: PHI (r6v9 kotlin.jvm.functions.Function0<java.lang.Integer>) = (r6v13 kotlin.jvm.functions.Function0<java.lang.Integer>), (r6v14 kotlin.jvm.functions.Function0<java.lang.Integer>) binds: [B:266:0x0660, B:254:0x0625] A[DONT_GENERATE, DONT_INLINE]
      0x0627: PHI (r9v6 boolean) = (r9v9 boolean), (r9v10 boolean) binds: [B:266:0x0660, B:254:0x0625] A[DONT_GENERATE, DONT_INLINE]
      0x0627: PHI (r10v4 kotlin.jvm.functions.Function0<java.lang.String>) = (r10v8 kotlin.jvm.functions.Function0<java.lang.String>), (r10v3 kotlin.jvm.functions.Function0<java.lang.String>) binds: [B:266:0x0660, B:254:0x0625] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:264:0x0649 A[Catch: all -> 0x0664, TRY_LEAVE, TryCatch #4 {all -> 0x0664, blocks: (B:262:0x0641, B:264:0x0649, B:243:0x05ef), top: B:279:0x05ef }] */
    /* JADX WARN: Code duplicated, block: B:272:0x0668  */
    /* JADX WARN: Code duplicated, block: B:311:0x05b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0132  */
    public final void capture(AudioRecord initialRecorder, DatagramSocket socket) throws Throwable {
        byte[] bArr;
        int iMax;
        int i;
        byte[] bArr2;
        MicrophoneCounters microphoneCounters;
        Function0<Integer> function0;
        Function0<String> function1;
        MicrophoneVoiceLeveler microphoneVoiceLeveler;
        short[] sArr;
        CaptureClock captureClock;
        short[] sArr2;
        int i2;
        CallEchoCanceller callEchoCanceller;
        long jNanoTime;
        int i3;
        int i4;
        Function0<Integer> function2;
        boolean z;
        Object obj;
        List listListOf;
        Set set;
        Object next;
        int i5;
        AudioRecord audioRecordFpSpawnRecorder;
        AudioRecordingConfiguration activeRecordingConfiguration;
        int i6;
        int i7;
        Ref.ObjectRef objectRef;
        boolean zIsSpeechFrame$shared;
        boolean z2;
        MicrophoneFramePacer microphoneFramePacer;
        Long lValueOf;
        boolean z3;
        boolean zProcess;
        int i8;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = initialRecorder;
        String str = "telephony";
        MicrophoneFramePacer microphoneFramePacer2 = (this.preferSoftwareOpus || (this.allowCallSourceFallback && Intrinsics.areEqual(this.config.getAudioType(), "telephony"))) ? new MicrophoneFramePacer(this.config.getFrameMillis()) : null;
        SilentMicrophoneRecovery silentMicrophoneRecovery = new SilentMicrophoneRecovery(this.allowCallSourceFallback && SetsKt.setOf(new String[]{"telephony", "speechrecognition"}).contains(this.config.getAudioType()), this.allowCallSourceFallback ? 300L : 1500L, 2);
        Set setMutableSetOf = SetsKt.mutableSetOf(new Integer[]{Integer.valueOf(this.activeSource)});
        try {
            Result.Companion companion = Result.Companion;
            MicrophoneUplink microphoneUplink = this;
            Process.setThreadPriority(-16);
            Result.constructor-impl(Unit.INSTANCE);
            loop0: while (true) {
                int i9 = 0;
                while (true) {
                    try {
                        if (!this.running.get()) {
                            function2 = function0;
                            z = true;
                            if (microphoneVoiceLeveler == null) {
                                break loop0;
                            }
                            microphoneVoiceLeveler.flush(z);
                            Unit unit = Unit.INSTANCE;
                            break loop0;
                        }
                        this.stats.reading();
                        Set set2 = setMutableSetOf;
                        byte[] bArr3 = bArr;
                        int i10 = ((AudioRecord) objectRef2.element).read(bArr2, 0, iMax, 0);
                        this.stats.read(i10);
                        if (i10 > 0) {
                            this.stats.fpOpCapturedPcm(bArr2, i10);
                        }
                        if (i10 > 0 && captureClock != null) {
                            captureClock.read((AudioRecord) objectRef2.element, i10 / 2);
                            Unit unit2 = Unit.INSTANCE;
                        }
                        if (i10 < 0) {
                            if (this.running.get()) {
                                DiagnosticLog.e("xcertplay-usb", "microphone read failed code=" + i10);
                                MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.READ, null, Integer.valueOf(i10), 2, null);
                            }
                            if (this.running.get() && i10 != -6 && i4 < 3 && fpOpRestartRecording((AudioRecord) objectRef2.element)) {
                                i4++;
                                this.stats.fpOpRestarted(i4, "read-error", fpCourseKind((AudioRecord) objectRef2.element));
                            } else {
                                if (microphoneVoiceLeveler != null) {
                                    microphoneVoiceLeveler.flush(true);
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                this.stats.flush(true, function0, function1);
                                this.running.set(false);
                                release();
                                return;
                            }
                        } else {
                            if (i10 == 0) {
                                try {
                                    Function0<Integer> function3 = function0;
                                    Function0<String> function4 = function1;
                                    try {
                                        MicrophoneCaptureStats.flush$default(this.stats, false, function3, function4, 1, null);
                                        if (microphoneVoiceLeveler != null) {
                                            MicrophoneVoiceLeveler.flush$default(microphoneVoiceLeveler, false, 1, null);
                                            Unit unit4 = Unit.INSTANCE;
                                        }
                                        long jNanoTime2 = System.nanoTime();
                                        if (!this.running.get() || i3 >= 3) {
                                            i8 = i3;
                                        } else {
                                            i8 = i3;
                                            if (jNanoTime2 - jNanoTime >= this.noAudioRestartMillis * 1000000) {
                                                i3 = i8 + 1;
                                                if (fpOpRestartRecording((AudioRecord) objectRef2.element)) {
                                                    this.stats.fpOpRestarted(i3, "no-audio", fpCourseKind((AudioRecord) objectRef2.element));
                                                } else {
                                                    MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.RECORDING, null, Integer.valueOf(((AudioRecord) objectRef2.element).getRecordingState()), 2, null);
                                                }
                                                jNanoTime = jNanoTime2;
                                            }
                                            function0 = function3;
                                            function1 = function4;
                                        }
                                        Thread.sleep(5L);
                                        i3 = i8;
                                        function0 = function3;
                                        function1 = function4;
                                    } catch (Exception e) {
                                        e = e;
                                        function2 = function3;
                                        function1 = function4;
                                    } catch (Throwable th) {
                                        th = th;
                                        function2 = function3;
                                        function1 = function4;
                                        if (microphoneVoiceLeveler != null) {
                                            microphoneVoiceLeveler.flush(true);
                                            Unit unit5 = Unit.INSTANCE;
                                        }
                                        this.stats.flush(true, function2, function1);
                                        this.running.set(false);
                                        release();
                                        throw th;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    function2 = function0;
                                } catch (Throwable th2) {
                                    th = th2;
                                    function2 = function0;
                                }
                            } else {
                                Function0<Integer> function5 = function0;
                                int i11 = i3;
                                Function0<String> function6 = function1;
                                jNanoTime = System.nanoTime();
                                if (silentMicrophoneRecovery.fpShouldAttempt(bArr2, i10, System.nanoTime() / 1000000)) {
                                    try {
                                        Result.Companion companion2 = Result.Companion;
                                        MicrophoneUplink microphoneUplink2 = this;
                                        AudioManager audioManager = this.audioManager;
                                        obj = Result.constructor-impl(Boolean.valueOf((audioManager == null || !audioManager.isMicrophoneMute()) && (Build.VERSION.SDK_INT < 29 || (activeRecordingConfiguration = ((AudioRecord) objectRef2.element).getActiveRecordingConfiguration()) == null || !activeRecordingConfiguration.isClientSilenced())));
                                    } catch (Throwable th3) {
                                        Result.Companion companion3 = Result.Companion;
                                        obj = Result.constructor-impl(ResultKt.createFailure(th3));
                                    }
                                    if (Result.isFailure-impl(obj)) {
                                        obj = false;
                                    }
                                    if (((Boolean) obj).booleanValue()) {
                                        if (Intrinsics.areEqual(this.config.getAudioType(), str)) {
                                            listListOf = CollectionsKt.listOf(new Integer[]{7, 1, 6});
                                        } else {
                                            listListOf = CollectionsKt.listOf(new Integer[]{1, 6, 7});
                                        }
                                        Iterator it = listListOf.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                set = set2;
                                                next = null;
                                                break;
                                            } else {
                                                next = it.next();
                                                set = set2;
                                                if (!set.contains(Integer.valueOf(((Number) next).intValue()))) {
                                                    break;
                                                } else {
                                                    set2 = set;
                                                }
                                            }
                                        }
                                        Integer num = (Integer) next;
                                        String strSourceName$shared = num != null ? MicrophoneCaptureStats.INSTANCE.sourceName$shared(num.intValue()) : null;
                                        if (num != null) {
                                            i5 = i;
                                            audioRecordFpSpawnRecorder = fpSpawnRecorder(num.intValue(), fpChMask(), Math.max(AudioRecord.getMinBufferSize(this.config.getSampleRate(), fpChMask(), i5) * i5, this.config.getFrameBytes() * 4));
                                        } else {
                                            i5 = i;
                                            audioRecordFpSpawnRecorder = null;
                                        }
                                        if (num != null && audioRecordFpSpawnRecorder != null) {
                                            try {
                                                Result.Companion companion4 = Result.Companion;
                                                MicrophoneUplink microphoneUplink3 = this;
                                                ((AudioRecord) objectRef2.element).stop();
                                                Result.constructor-impl(Unit.INSTANCE);
                                            } catch (Throwable th4) {
                                                Result.Companion companion5 = Result.Companion;
                                                Result.constructor-impl(ResultKt.createFailure(th4));
                                            }
                                            if (fpDeployDegrade((AudioRecord) objectRef2.element, audioRecordFpSpawnRecorder)) {
                                                set.add(num);
                                                objectRef2.element = audioRecordFpSpawnRecorder;
                                                this.activeSource = num.intValue();
                                                CallEchoCanceller callEchoCanceller2 = this.echoCanceller;
                                                captureClock = sArr2 != null ? new CaptureClock(this.config.getSampleRate()) : null;
                                                this.stats.fpUseOrigin(num.intValue());
                                                try {
                                                    Result.Companion companion6 = Result.Companion;
                                                    MicrophoneUplink microphoneUplink4 = this;
                                                    this.onDiagnostic.invoke("Microphone: " + (Intrinsics.areEqual(this.config.getAudioType(), str) ? "call" : "siri") + " source fallback reason=digital-zero source=" + strSourceName$shared);
                                                    Result.constructor-impl(Unit.INSTANCE);
                                                } catch (Throwable th5) {
                                                    Result.Companion companion7 = Result.Companion;
                                                    Result.constructor-impl(ResultKt.createFailure(th5));
                                                }
                                                callEchoCanceller = callEchoCanceller2;
                                                i = i5;
                                                function0 = function5;
                                                function1 = function6;
                                                bArr = bArr3;
                                                i3 = i11;
                                                silentMicrophoneRecovery = silentMicrophoneRecovery;
                                                i4 = i4;
                                                setMutableSetOf = set;
                                            } else {
                                                try {
                                                    Result.Companion companion8 = Result.Companion;
                                                    MicrophoneUplink microphoneUplink5 = this;
                                                    audioRecordFpSpawnRecorder.release();
                                                    Result.constructor-impl(Unit.INSTANCE);
                                                } catch (Throwable th6) {
                                                    Result.Companion companion9 = Result.Companion;
                                                    Result.constructor-impl(ResultKt.createFailure(th6));
                                                }
                                                if (this.running.get()) {
                                                    fpOpRestartRecording((AudioRecord) objectRef2.element);
                                                }
                                            }
                                        }
                                    } else {
                                        silentMicrophoneRecovery = silentMicrophoneRecovery;
                                        i4 = i4;
                                        set = set2;
                                        i11 = i11;
                                    }
                                } else {
                                    silentMicrophoneRecovery = silentMicrophoneRecovery;
                                    i4 = i4;
                                    set = set2;
                                    i11 = i11;
                                }
                                CallEchoCanceller callEchoCanceller3 = callEchoCanceller;
                                int i12 = i9;
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= i10 || !this.running.get()) {
                                        str = str;
                                        captureClock = captureClock;
                                        i6 = iMax;
                                        i7 = i2;
                                        bArr3 = bArr3;
                                        objectRef = objectRef2;
                                        break;
                                    }
                                    int iMin = Math.min(i2 - i12, i10 - i13);
                                    i13 += iMin;
                                    bArr3 = bArr3;
                                    ArraysKt.copyInto(bArr2, bArr3, i12, i13, i13);
                                    i12 += iMin;
                                    i7 = i2;
                                    if (i12 == i7) {
                                        i6 = iMax;
                                        long jNanoTime3 = System.nanoTime();
                                        FarEndPlayoutWindow farEndPlayoutWindow = this.farEndPlayoutWindow;
                                        if (farEndPlayoutWindow != null) {
                                            objectRef = objectRef2;
                                            zIsSpeechFrame$shared = farEndPlayoutWindow.isActive(jNanoTime3);
                                            if (captureClock == null && sArr2 != null) {
                                                EchoReference echoReference = this.echoReference;
                                                if (echoReference != null) {
                                                    long jFpSliceEndNs = captureClock.fpSliceEndNs(i13 / 2) + 30000000;
                                                    sArr2 = sArr2;
                                                    Boolean.valueOf(echoReference.read(sArr2, jFpSliceEndNs));
                                                } else {
                                                    sArr2 = sArr2;
                                                }
                                                if (zIsSpeechFrame$shared == 0) {
                                                    zIsSpeechFrame$shared = FarEndPlayoutWindow.INSTANCE.isSpeechFrame$shared(sArr2);
                                                }
                                                if (callEchoCanceller3 != null) {
                                                    try {
                                                        zProcess = callEchoCanceller3.process(bArr3, sArr2);
                                                    } catch (LinkageError e3) {
                                                        DiagnosticLog.w("xcertplay-usb", "microphone native echo processing unavailable; restoring platform AEC", e3);
                                                        zProcess = false;
                                                    } catch (RuntimeException e4) {
                                                        DiagnosticLog.w("xcertplay-usb", "microphone native echo processing failed; restoring platform AEC", e4);
                                                        zProcess = false;
                                                    }
                                                    if (!zProcess) {
                                                        fpRecoverPlatformEchoCancellation();
                                                        fpDigestEchoPhase("native-fallback");
                                                        z2 = zIsSpeechFrame$shared;
                                                        callEchoCanceller3 = null;
                                                    }
                                                }
                                                if (microphoneVoiceLeveler != null) {
                                                    microphoneVoiceLeveler.process(bArr3, z2);
                                                    Unit unit6 = Unit.INSTANCE;
                                                }
                                                this.stats.level(bArr3);
                                                if (microphoneFramePacer2 != null) {
                                                    microphoneFramePacer = microphoneFramePacer2;
                                                    lValueOf = Long.valueOf(microphoneFramePacer.fpWaitNanos(System.nanoTime()));
                                                    if (lValueOf.longValue() > 0) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    if (!z3) {
                                                        lValueOf = null;
                                                    }
                                                    if (lValueOf != null) {
                                                        long jLongValue = lValueOf.longValue();
                                                        microphoneFramePacer2 = microphoneFramePacer;
                                                        Thread.sleep(jLongValue / 1000000, (int) (jLongValue % 1000000));
                                                        Unit unit7 = Unit.INSTANCE;
                                                        Unit unit8 = Unit.INSTANCE;
                                                    } else {
                                                        microphoneFramePacer2 = microphoneFramePacer;
                                                    }
                                                }
                                                if (!this.running.get()) {
                                                    i12 = i12;
                                                    break;
                                                }
                                                MicrophoneCounters microphoneCounters2 = microphoneCounters;
                                                sendFrame(socket, microphoneCounters2, bArr3);
                                                this.stats.fpProcessedSlice(System.nanoTime() - jNanoTime3);
                                                iMax = i6;
                                                microphoneCounters = microphoneCounters2;
                                                objectRef2 = objectRef;
                                                captureClock = captureClock;
                                                str = str;
                                                i12 = 0;
                                            } else {
                                                zIsSpeechFrame$shared = zIsSpeechFrame$shared;
                                                str = str;
                                                i12 = i12;
                                                captureClock = captureClock;
                                                sArr2 = sArr2;
                                            }
                                            z2 = zIsSpeechFrame$shared;
                                            if (microphoneVoiceLeveler != null) {
                                                microphoneVoiceLeveler.process(bArr3, z2);
                                                Unit unit9 = Unit.INSTANCE;
                                            }
                                            this.stats.level(bArr3);
                                            if (microphoneFramePacer2 != null) {
                                                microphoneFramePacer = microphoneFramePacer2;
                                                lValueOf = Long.valueOf(microphoneFramePacer.fpWaitNanos(System.nanoTime()));
                                                if (lValueOf.longValue() > 0) {
                                                    z3 = true;
                                                } else {
                                                    z3 = false;
                                                }
                                                if (!z3) {
                                                    lValueOf = null;
                                                }
                                                if (lValueOf != null) {
                                                    long jLongValue2 = lValueOf.longValue();
                                                    microphoneFramePacer2 = microphoneFramePacer;
                                                    Thread.sleep(jLongValue2 / 1000000, (int) (jLongValue2 % 1000000));
                                                    Unit unit10 = Unit.INSTANCE;
                                                    Unit unit11 = Unit.INSTANCE;
                                                } else {
                                                    microphoneFramePacer2 = microphoneFramePacer;
                                                }
                                            }
                                            if (!this.running.get()) {
                                                i12 = i12;
                                                break;
                                            }
                                            MicrophoneCounters microphoneCounters3 = microphoneCounters;
                                            sendFrame(socket, microphoneCounters3, bArr3);
                                            this.stats.fpProcessedSlice(System.nanoTime() - jNanoTime3);
                                            iMax = i6;
                                            microphoneCounters = microphoneCounters3;
                                            objectRef2 = objectRef;
                                            captureClock = captureClock;
                                            str = str;
                                            i12 = 0;
                                        } else {
                                            objectRef = objectRef2;
                                        }
                                        if (captureClock == null) {
                                            zIsSpeechFrame$shared = zIsSpeechFrame$shared;
                                            str = str;
                                            i12 = i12;
                                            captureClock = captureClock;
                                            sArr2 = sArr2;
                                            z2 = zIsSpeechFrame$shared;
                                        } else {
                                            zIsSpeechFrame$shared = zIsSpeechFrame$shared;
                                            str = str;
                                            i12 = i12;
                                            captureClock = captureClock;
                                            sArr2 = sArr2;
                                            z2 = zIsSpeechFrame$shared;
                                        }
                                        if (microphoneVoiceLeveler != null) {
                                            microphoneVoiceLeveler.process(bArr3, z2);
                                            Unit unit12 = Unit.INSTANCE;
                                        }
                                        this.stats.level(bArr3);
                                        if (microphoneFramePacer2 != null) {
                                            microphoneFramePacer = microphoneFramePacer2;
                                            lValueOf = Long.valueOf(microphoneFramePacer.fpWaitNanos(System.nanoTime()));
                                            if (lValueOf.longValue() > 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (!z3) {
                                                lValueOf = null;
                                            }
                                            if (lValueOf != null) {
                                                long jLongValue3 = lValueOf.longValue();
                                                microphoneFramePacer2 = microphoneFramePacer;
                                                Thread.sleep(jLongValue3 / 1000000, (int) (jLongValue3 % 1000000));
                                                Unit unit13 = Unit.INSTANCE;
                                                Unit unit14 = Unit.INSTANCE;
                                            } else {
                                                microphoneFramePacer2 = microphoneFramePacer;
                                            }
                                        }
                                        if (!this.running.get()) {
                                            i12 = i12;
                                            break;
                                        }
                                        MicrophoneCounters microphoneCounters4 = microphoneCounters;
                                        sendFrame(socket, microphoneCounters4, bArr3);
                                        this.stats.fpProcessedSlice(System.nanoTime() - jNanoTime3);
                                        iMax = i6;
                                        microphoneCounters = microphoneCounters4;
                                        objectRef2 = objectRef;
                                        captureClock = captureClock;
                                        str = str;
                                        i12 = 0;
                                    } else {
                                        objectRef2 = objectRef2;
                                    }
                                    i2 = i7;
                                }
                                MicrophoneCaptureStats.flush$default(this.stats, false, function5, function6, 1, null);
                                function2 = function5;
                                function1 = function6;
                                if (microphoneVoiceLeveler != null) {
                                    try {
                                        try {
                                            MicrophoneVoiceLeveler.flush$default(microphoneVoiceLeveler, false, 1, null);
                                            Unit unit15 = Unit.INSTANCE;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            if (microphoneVoiceLeveler != null) {
                                                microphoneVoiceLeveler.flush(true);
                                                Unit unit16 = Unit.INSTANCE;
                                            }
                                            this.stats.flush(true, function2, function1);
                                            this.running.set(false);
                                            release();
                                            throw th;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        if (this.running.get()) {
                                            DiagnosticLog.e("xcertplay-usb", "microphone capture failed", e);
                                            MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.CAPTURE, e, null, 4, null);
                                        }
                                        z = true;
                                        if (microphoneVoiceLeveler != null) {
                                            microphoneVoiceLeveler.flush(z);
                                            Unit unit17 = Unit.INSTANCE;
                                            break loop0;
                                        }
                                        this.stats.flush(z, function2, function1);
                                        this.running.set(false);
                                        release();
                                    }
                                }
                                CaptureClock captureClock2 = captureClock;
                                i9 = i12;
                                function0 = function2;
                                captureClock = captureClock2;
                                iMax = i6;
                                microphoneCounters = microphoneCounters;
                                callEchoCanceller = callEchoCanceller3;
                                bArr = bArr3;
                                objectRef2 = objectRef;
                                silentMicrophoneRecovery = silentMicrophoneRecovery;
                                i4 = i4;
                                setMutableSetOf = set;
                                str = str;
                                i = 2;
                                i2 = i7;
                                i3 = i11;
                            }
                            if (this.running.get()) {
                                DiagnosticLog.e("xcertplay-usb", "microphone capture failed", e);
                                MicrophoneCaptureStats.failure$default(this.stats, MicrophoneFailureStage.CAPTURE, e, null, 4, null);
                            }
                            z = true;
                            if (microphoneVoiceLeveler != null) {
                                microphoneVoiceLeveler.flush(z);
                                Unit unit18 = Unit.INSTANCE;
                                break loop0;
                            }
                        }
                        bArr = bArr3;
                        setMutableSetOf = set2;
                    } catch (Exception e6) {
                        e = e6;
                        function2 = function0;
                    } catch (Throwable th8) {
                        th = th8;
                        function2 = function0;
                    }
                }
            }
        } catch (Throwable th9) {
            Result.Companion companion10 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th9));
        }
        int frameBytes = this.config.getFrameBytes();
        bArr = new byte[frameBytes];
        iMax = Math.max(frameBytes, 2048);
        i = 2;
        bArr2 = new byte[iMax];
        microphoneCounters = new MicrophoneCounters(0, 0, 0L, 7, (DefaultConstructorMarker) null);
        function0 = new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda8
            public final Object invoke() {
                return MicrophoneUplink.capture$lambda$31(this.f$0, objectRef2);
            }
        };
        final AudioManager audioManager2 = this.audioManager;
        function1 = audioManager2 != null ? new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda9
            public final Object invoke() {
                return MicrophoneUplink.capture$lambda$33$lambda$32(this.f$0, audioManager2, objectRef2);
            }
        } : null;
        microphoneVoiceLeveler = (this.levelCompensation && SetsKt.setOf(new String[]{"telephony", "speechrecognition"}).contains(this.config.getAudioType())) ? new MicrophoneVoiceLeveler(this.config.getSampleRate(), this.config.getChannels(), this.onDiagnostic, Intrinsics.areEqual(this.config.getAudioType(), "telephony") ? -8 : -10, null, 16, null) : null;
        CallEchoCanceller callEchoCanceller4 = this.echoCanceller;
        EchoReference echoReference2 = this.echoReference;
        if (echoReference2 != null) {
            EchoReference echoReference3 = echoReference2;
            if (this.config.getChannels() != 1 || echoReference3.getSampleRate() != this.config.getSampleRate()) {
                echoReference3 = null;
            }
            if (echoReference3 != null) {
                sArr = new short[this.config.getFrameBytes() / 2];
            } else {
                sArr = null;
            }
        } else {
            sArr = null;
        }
        captureClock = sArr != null ? new CaptureClock(this.config.getSampleRate()) : null;
        sArr2 = sArr;
        i2 = frameBytes;
        callEchoCanceller = callEchoCanceller4;
        jNanoTime = System.nanoTime();
        i3 = 0;
        i4 = 0;
        this.stats.flush(z, function2, function1);
        this.running.set(false);
        release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer capture$lambda$31(MicrophoneUplink microphoneUplink, Ref.ObjectRef objectRef) {
        return microphoneUplink.fpCourseKind((AudioRecord) objectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String capture$lambda$33$lambda$32(MicrophoneUplink microphoneUplink, AudioManager audioManager, Ref.ObjectRef objectRef) {
        return microphoneUplink.fpSilenceInfo(audioManager, (AudioRecord) objectRef.element);
    }

    private final synchronized boolean fpDeployDegrade(AudioRecord audioRecord, AudioRecord audioRecord2) {
        Object obj;
        if (this.running.get() && this.recorder == audioRecord) {
            List<? extends AudioEffect> list = this.effects;
            this.effects = CollectionsKt.emptyList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                fpDropEffect((AudioEffect) it.next());
            }
            List<AudioEffect> listFpSpeechEffects = Intrinsics.areEqual(this.config.getAudioType(), "telephony") ? fpSpeechEffects(audioRecord2.getAudioSessionId()) : CollectionsKt.emptyList();
            try {
                Result.Companion companion = Result.Companion;
                MicrophoneUplink microphoneUplink = this;
                audioRecord2.startRecording();
                obj = Result.constructor-impl(Boolean.valueOf(audioRecord2.getRecordingState() == 3));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            if (((Boolean) obj).booleanValue()) {
                this.effects = listFpSpeechEffects;
                this.recorder = audioRecord2;
                try {
                    Result.Companion companion3 = Result.Companion;
                    MicrophoneUplink microphoneUplink2 = this;
                    audioRecord.release();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
                fpDigestEchoPhase("source-fallback");
                return true;
            }
            Iterator<T> it2 = listFpSpeechEffects.iterator();
            while (it2.hasNext()) {
                fpDropEffect((AudioEffect) it2.next());
            }
            if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
                this.effects = fpSpeechEffects(audioRecord.getAudioSessionId());
            }
            return false;
        }
        return false;
    }

    private final void fpDigestEchoPhase(String str) {
        boolean z;
        if (Intrinsics.areEqual(this.config.getAudioType(), "telephony")) {
            try {
                Result.Companion companion = Result.Companion;
                MicrophoneUplink microphoneUplink = this;
                List<? extends AudioEffect> list = this.effects;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof AcousticEchoCanceler) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = arrayList;
                boolean z2 = true;
                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((AcousticEchoCanceler) it.next()).getEnabled()) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                Function1<String, Unit> function1 = this.onDiagnostic;
                boolean z3 = this.echoCanceller != null;
                if (this.echoReference == null) {
                    z2 = false;
                }
                function1.invoke("Microphone: echo reason=" + str + " native=" + z3 + " platform=" + z + " reference=" + z2 + " speakerphone=" + this.speakerphoneCall + " carManaged=" + PhoneAudioRoute.INSTANCE.carPlayCallsUseCarAudio());
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    private final int fpChMask() {
        return this.config.getChannels() >= 2 ? 12 : 16;
    }

    private final boolean fpOpRestartRecording(AudioRecord audioRecord) throws InterruptedException {
        try {
            try {
                Result.Companion companion = Result.Companion;
                MicrophoneUplink microphoneUplink = this;
                audioRecord.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            Thread.sleep(50L);
            audioRecord.startRecording();
            return audioRecord.getRecordingState() == 3;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    private final void sendFrame(DatagramSocket socket, MicrophoneCounters counters, byte[] frame) throws Exception {
        List<byte[]> listListOf;
        int i;
        if (this.config.getCodec() == AudioCodecKind.OPUS) {
            MicrophoneOpusEncoder microphoneOpusEncoder = this.opusEncoder;
            listListOf = microphoneOpusEncoder != null ? microphoneOpusEncoder.encode(frame) : null;
            if (listListOf == null) {
                listListOf = CollectionsKt.emptyList();
            }
        } else {
            listListOf = CollectionsKt.listOf(MicrophonePacketizer.INSTANCE.toWirePcm(frame));
        }
        MicrophoneCaptureStats microphoneCaptureStats = this.stats;
        int size = listListOf.size();
        if (listListOf.isEmpty()) {
            i = 1;
        } else {
            List<byte[]> list = listListOf;
            int i2 = 0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((byte[]) it.next()).length == 0 && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i = i2;
        }
        microphoneCaptureStats.encoded(size, i);
        Iterator it2 = listListOf.iterator();
        while (it2.hasNext()) {
            sendPacket(socket, counters, (byte[]) it2.next(), this.config.getRtpSamplesPerPacket());
        }
    }

    private final void sendPacket(DatagramSocket socket, MicrophoneCounters counters, byte[] body, int samples) throws Exception {
        byte[] bArrSealPacket = MicrophonePacketizer.INSTANCE.sealPacket(this.config.getKey(), this.config.getPayloadType(), counters, body, samples);
        try {
            socket.send(new DatagramPacket(bArrSealPacket, bArrSealPacket.length, this.config.getHost(), this.config.getPort()));
            this.stats.sent();
        } catch (Exception e) {
            this.stats.fpTransmitFailed();
            if (this.running.get()) {
                throw e;
            }
        }
    }

    private final Integer fpCourseKind(AudioRecord audioRecord) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            MicrophoneUplink microphoneUplink = this;
            AudioDeviceInfo routedDevice = audioRecord.getRoutedDevice();
            obj = Result.constructor-impl(routedDevice != null ? Integer.valueOf(routedDevice.getType()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (Integer) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final boolean fpVerifyUnwantedCabinMismatch(AudioDeviceInfo audioDeviceInfo, AudioDeviceInfo audioDeviceInfo2) {
        if (audioDeviceInfo2 == null || audioDeviceInfo2.getId() == audioDeviceInfo.getId() || audioDeviceInfo.getType() != 15) {
            return false;
        }
        if (audioDeviceInfo2.getType() == 8 || audioDeviceInfo2.getType() == 7) {
            return true;
        }
        return this.rejectWiredHeadsetMismatch && audioDeviceInfo2.getType() == 3;
    }

    private final String fpSilenceInfo(AudioManager audioManager, AudioRecord audioRecord) {
        Object obj;
        String str;
        String string;
        int audioSessionId = audioRecord.getAudioSessionId();
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                Result.Companion companion = Result.Companion;
                MicrophoneUplink microphoneUplink = this;
                AudioRecordingConfiguration activeRecordingConfiguration = audioRecord.getActiveRecordingConfiguration();
                if (activeRecordingConfiguration == null || (string = Boolean.valueOf(activeRecordingConfiguration.isClientSilenced()).toString()) == null) {
                    string = "unknown";
                }
                obj = Result.constructor-impl(string);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            str = (String) (Result.isFailure-impl(obj) ? "unknown" : obj);
        } else {
            str = "unavailable";
        }
        List<AudioRecordingConfiguration> activeRecordingConfigurations = audioManager.getActiveRecordingConfigurations();
        Intrinsics.checkNotNullExpressionValue(activeRecordingConfigurations, "getActiveRecordingConfigurations(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : activeRecordingConfigurations) {
            if (((AudioRecordingConfiguration) obj2).getClientAudioSessionId() != audioSessionId) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(MicrophoneCaptureStats.INSTANCE.sourceName$shared(((AudioRecordingConfiguration) it.next()).getClientAudioSource()));
        }
        ArrayList arrayList4 = arrayList3;
        return "recordingState=" + audioRecord.getRecordingState() + " clientSilenced=" + str + " micMuted=" + audioManager.isMicrophoneMute() + " audioMode=" + audioManager.getMode() + " otherRecordings=" + (arrayList4.isEmpty() ? "none" : CollectionsKt.joinToString$default(CollectionsKt.take(arrayList4, 4), ",", "[", "]", 0, (CharSequence) null, (Function1) null, 56, (Object) null));
    }

    private final synchronized void fpRecoverPlatformEchoCancellation() {
        boolean z;
        Object obj;
        Object obj2;
        CallEchoCanceller callEchoCanceller = this.echoCanceller;
        if (callEchoCanceller == null) {
            return;
        }
        this.echoCanceller = null;
        callEchoCanceller.close();
        if (this.running.get()) {
            List<? extends AudioEffect> list = this.effects;
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof NoiseSuppressor) {
                    arrayList.add(obj3);
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                z = true;
                if (!it.hasNext()) {
                    break;
                }
                NoiseSuppressor noiseSuppressor = (NoiseSuppressor) it.next();
                try {
                    Result.Companion companion = Result.Companion;
                    MicrophoneUplink microphoneUplink = this;
                    obj2 = Result.constructor-impl(Integer.valueOf(noiseSuppressor.setEnabled(true)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable th2 = Result.exceptionOrNull-impl(obj2);
                if (th2 != null) {
                    DiagnosticLog.w("xcertplay-usb", "microphone platform NS could not be restored", th2);
                }
                throw th;
            }
            List<? extends AudioEffect> list2 = this.effects;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj4 : list2) {
                if (obj4 instanceof AcousticEchoCanceler) {
                    arrayList2.add(obj4);
                }
            }
            AcousticEchoCanceler acousticEchoCanceler = (AcousticEchoCanceler) CollectionsKt.firstOrNull(arrayList2);
            if (acousticEchoCanceler != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    MicrophoneUplink microphoneUplink2 = this;
                    if (acousticEchoCanceler.setEnabled(true) != 0 || !acousticEchoCanceler.getEnabled()) {
                        z = false;
                    }
                    obj = Result.constructor-impl(Boolean.valueOf(z));
                } catch (Throwable th3) {
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th3));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = false;
                }
                if (((Boolean) obj).booleanValue()) {
                    DiagnosticLog.i("xcertplay-usb", "microphone native echo processing stopped; platform AEC restored");
                    return;
                } else {
                    this.effects = CollectionsKt.minus(this.effects, acousticEchoCanceler);
                    fpDropEffect(acousticEchoCanceler);
                }
            }
            AudioEffect audioEffectFpOpEnabledEffect = fpOpEnabledEffect("AEC", new Function0() { // from class: com.shilapi.xcertplay.media.MicrophoneUplink$$ExternalSyntheticLambda11
                public final Object invoke() {
                    return MicrophoneUplink.restorePlatformEchoCancellation$lambda$62(this.f$0);
                }
            });
            if (audioEffectFpOpEnabledEffect != null) {
                this.effects = CollectionsKt.plus(this.effects, audioEffectFpOpEnabledEffect);
            }
            DiagnosticLog.i("xcertplay-usb", "microphone native echo processing stopped; using platform effects");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioEffect restorePlatformEchoCancellation$lambda$62(MicrophoneUplink microphoneUplink) {
        if (!AcousticEchoCanceler.isAvailable()) {
            return null;
        }
        AudioRecord audioRecord = microphoneUplink.recorder;
        Intrinsics.checkNotNull(audioRecord);
        return AcousticEchoCanceler.create(audioRecord.getAudioSessionId());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.running.compareAndSet(true, false)) {
            release();
            return;
        }
        try {
            AudioRecord audioRecord = this.recorder;
            if (audioRecord != null) {
                audioRecord.stop();
            }
        } catch (Exception unused) {
        }
        try {
            DatagramSocket datagramSocket = this.socket;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
        } catch (Exception unused2) {
        }
        Thread thread = this.thread;
        if (thread != null) {
            try {
                thread.join(500L);
            } catch (InterruptedException unused3) {
                Thread.currentThread().interrupt();
            }
            if (thread.isAlive()) {
                thread.interrupt();
            }
        }
        release();
    }

    private final synchronized void release() {
        this.running.set(false);
        List<? extends AudioEffect> list = this.effects;
        this.effects = CollectionsKt.emptyList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            fpDropEffect((AudioEffect) it.next());
        }
        CallEchoCanceller callEchoCanceller = this.echoCanceller;
        if (callEchoCanceller != null) {
            callEchoCanceller.close();
        }
        this.echoCanceller = null;
        AudioRecord audioRecord = this.recorder;
        this.recorder = null;
        if (audioRecord != null) {
            try {
                audioRecord.release();
            } catch (Exception unused) {
            }
        }
        DatagramSocket datagramSocket = this.socket;
        this.socket = null;
        if (datagramSocket != null) {
            try {
                datagramSocket.close();
            } catch (Exception unused2) {
            }
        }
        MicrophoneOpusEncoder microphoneOpusEncoder = this.opusEncoder;
        this.opusEncoder = null;
        if (microphoneOpusEncoder != null) {
            microphoneOpusEncoder.close();
        }
    }

    /* JADX INFO: compiled from: MicrophoneUplink.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/media/MicrophoneUplink$Companion;", "", "<init>", "()V", "TAG", "", "MIN_READ_BYTES", "", "CLOSE_JOIN_MILLIS", "", "ECHO_TAIL_MILLIS", "ECHO_REFERENCE_LEAD_NS", "MAX_READ_RESTARTS", "READ_RESTART_PAUSE_MILLIS", "NO_AUDIO_RESTART_MILLIS", "MAX_NO_AUDIO_RESTARTS", "EMPTY_READ_PAUSE_MILLIS", "MAX_LISTED_RECORDINGS", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
