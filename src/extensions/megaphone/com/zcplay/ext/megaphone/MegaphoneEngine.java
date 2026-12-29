package com.zcplay.ext.megaphone;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MegaphoneEngine.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\n\u0010\u000bJ~\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\u0006\u0010\u001c\u001a\u00020\u00102!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\t0\u00072!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\t0\u0007J\u0006\u0010%\u001a\u00020\tJN\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\u0006\u0010\u001c\u001a\u00020\u00102\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0007H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006)"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneEngine;", "", "readVolume", "Lkotlin/Function0;", "", "readBoost", "log", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "lock", "main", "Landroid/os/Handler;", "running", "", "activeRecord", "Landroid/media/AudioRecord;", "worker", "Ljava/lang/Thread;", "isRunning", "()Z", "start", "context", "Landroid/content/Context;", "speakers", "", "allowAutoOuterFallback", "onLive", "Lkotlin/ParameterName;", "name", "routeSummary", "onLevel", "percent", "onStopped", "Lcom/zcplay/ext/megaphone/MegaphoneStopReason;", "stop", "runLoop", "app", "Companion", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneEngine {
    public static final int CHUNK_BYTES = 1920;
    private static final long LEVEL_REPORT_INTERVAL_MS = 50;
    public static final int SAMPLE_RATE = 48000;
    private volatile AudioRecord activeRecord;
    private final Object lock;
    private final Function1<String, Unit> log;
    private final Handler main;
    private final Function0<Integer> readBoost;
    private final Function0<Integer> readVolume;
    private volatile boolean running;
    private Thread worker;

    /* JADX WARN: Multi-variable type inference failed */
    public MegaphoneEngine(Function0<Integer> function0, Function0<Integer> function1, Function1<? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(function0, "readVolume");
        Intrinsics.checkNotNullParameter(function1, "readBoost");
        Intrinsics.checkNotNullParameter(function2, "log");
        this.readVolume = function0;
        this.readBoost = function1;
        this.log = function2;
        this.lock = new Object();
        this.main = new Handler(Looper.getMainLooper());
    }

    public /* synthetic */ MegaphoneEngine(Function0 function0, Function0 function1, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, function1, (i & 4) != 0 ? new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneEngine$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MegaphoneEngine._init_$lambda$0((String) obj);
            }
        } : function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: isRunning, reason: from getter */
    public final boolean getRunning() {
        return this.running;
    }

    public final boolean start(Context context, final List<String> speakers, final boolean allowAutoOuterFallback, final Function1<? super String, Unit> onLive, final Function1<? super Integer, Unit> onLevel, final Function1<? super MegaphoneStopReason, Unit> onStopped) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(speakers, "speakers");
        Intrinsics.checkNotNullParameter(onLive, "onLive");
        Intrinsics.checkNotNullParameter(onLevel, "onLevel");
        Intrinsics.checkNotNullParameter(onStopped, "onStopped");
        Context applicationContext = context.getApplicationContext();
        final Context context2 = applicationContext == null ? context : applicationContext;
        synchronized (this.lock) {
            if (this.running) {
                return false;
            }
            this.running = true;
            Thread thread = new Thread(new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneEngine$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    MegaphoneEngine.start$lambda$5$lambda$4(this.f$0, context2, speakers, allowAutoOuterFallback, onLive, onLevel, onStopped);
                }
            }, "zk-megaphone");
            this.worker = thread;
            thread.start();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$5$lambda$4(MegaphoneEngine megaphoneEngine, Context context, List list, boolean z, Function1 function1, Function1 function2, final Function1 function3) throws Throwable {
        try {
            Result.Companion companion = Result.Companion;
            Process.setThreadPriority(-19);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        final MegaphoneStopReason megaphoneStopReasonFpOpRunLoop = megaphoneEngine.fpOpRunLoop(context, list, z, function1, function2);
        synchronized (megaphoneEngine.lock) {
            megaphoneEngine.running = false;
            megaphoneEngine.worker = null;
            Unit unit = Unit.INSTANCE;
        }
        megaphoneEngine.main.post(new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneEngine$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                function3.invoke(megaphoneStopReasonFpOpRunLoop);
            }
        });
    }

    public final void stop() {
        Thread thread;
        AudioRecord audioRecord;
        synchronized (this.lock) {
            this.running = false;
            thread = this.worker;
            audioRecord = this.activeRecord;
            Unit unit = Unit.INSTANCE;
        }
        if (audioRecord != null) {
            try {
                Result.Companion companion = Result.Companion;
                MegaphoneEngine megaphoneEngine = this;
                audioRecord.stop();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        if (thread == null || Thread.currentThread() == thread) {
            return;
        }
        thread.interrupt();
        try {
            thread.join(800L);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.zcplay.ext.megaphone.MegaphoneCabinMic] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.media.AudioManager] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final MegaphoneStopReason fpOpRunLoop(Context context, List<String> list, boolean z, final Function1<? super String, Unit> function1, final Function1<? super Integer, Unit> function2) throws Throwable {
        MegaphoneSpeakerSet megaphoneSpeakerSetOpen$default;
        MegaphoneCabinMic megaphoneCabinMicOpen = (AudioManager) context.getSystemService(AudioManager.class);
        if (megaphoneCabinMicOpen == 0) {
            return MegaphoneStopReason.NO_SPEAKER;
        }
        MegaphoneSpeakerSet megaphoneSpeakerSet = z;
        List<AudioDeviceInfo> listFpLocateTargets = MegaphoneSpeakerSet.INSTANCE.fpLocateTargets(megaphoneCabinMicOpen, list, megaphoneSpeakerSet);
        if (listFpLocateTargets.isEmpty()) {
            this.log.invoke("No matching outside speaker for requested=" + list);
            return MegaphoneStopReason.NO_SPEAKER;
        }
        try {
            try {
                megaphoneCabinMicOpen = MegaphoneCabinMic.Companion.open(megaphoneCabinMicOpen, SAMPLE_RATE, CHUNK_BYTES, this.log);
                if (megaphoneCabinMicOpen == 0) {
                    MegaphoneStopReason megaphoneStopReason = MegaphoneStopReason.MIC_OPEN_FAILED;
                    this.activeRecord = null;
                    return megaphoneStopReason;
                }
                try {
                    if (!this.running) {
                        MegaphoneStopReason megaphoneStopReason2 = MegaphoneStopReason.USER_STOP;
                        this.activeRecord = null;
                        megaphoneCabinMicOpen.release();
                        return megaphoneStopReason2;
                    }
                    megaphoneSpeakerSetOpen$default = MegaphoneSpeakerSet.Companion.open$default(MegaphoneSpeakerSet.INSTANCE, listFpLocateTargets, SAMPLE_RATE, CHUNK_BYTES, null, 8, null);
                    try {
                        if (megaphoneSpeakerSetOpen$default.getSize() == 0) {
                            this.log.invoke("Outside speaker track route refused: " + megaphoneSpeakerSetOpen$default.getSummary());
                            MegaphoneStopReason megaphoneStopReason3 = MegaphoneStopReason.SPEAKER_ROUTE_FAILED;
                            this.activeRecord = null;
                            megaphoneCabinMicOpen.release();
                            if (megaphoneSpeakerSetOpen$default != null) {
                                megaphoneSpeakerSetOpen$default.release();
                            }
                            return megaphoneStopReason3;
                        }
                        this.log.invoke("Megaphone live: speakers=[" + megaphoneSpeakerSetOpen$default.getSummary() + "] mic=[" + megaphoneCabinMicOpen.getSummary() + "]");
                        final String summary = megaphoneSpeakerSetOpen$default.getSummary();
                        this.main.post(new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneEngine$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                MegaphoneEngine.runLoop$lambda$8(this.f$0, function1, summary);
                            }
                        });
                        AudioRecord record = megaphoneCabinMicOpen.getRecord();
                        this.activeRecord = record;
                        MegaphoneVoiceProcessor megaphoneVoiceProcessor = new MegaphoneVoiceProcessor(SAMPLE_RATE);
                        byte[] bArr = new byte[CHUNK_BYTES];
                        long j = 0;
                        while (this.running) {
                            int i = record.read(bArr, 0, CHUNK_BYTES, 1);
                            if (i < 0) {
                                this.log.invoke("AudioRecord.read error=" + i);
                                MegaphoneStopReason megaphoneStopReason4 = MegaphoneStopReason.IO_ERROR;
                                this.activeRecord = null;
                                megaphoneCabinMicOpen.release();
                                if (megaphoneSpeakerSetOpen$default != null) {
                                    megaphoneSpeakerSetOpen$default.release();
                                }
                                return megaphoneStopReason4;
                            }
                            if (i == 0) {
                                try {
                                    Thread.sleep(10L);
                                } catch (InterruptedException unused) {
                                    MegaphoneStopReason megaphoneStopReason5 = MegaphoneStopReason.USER_STOP;
                                    this.activeRecord = null;
                                    megaphoneCabinMicOpen.release();
                                    if (megaphoneSpeakerSetOpen$default != null) {
                                        megaphoneSpeakerSetOpen$default.release();
                                    }
                                    return megaphoneStopReason5;
                                }
                            } else {
                                final int iProcess = megaphoneVoiceProcessor.process(bArr, i, ((Number) this.readVolume.invoke()).intValue(), ((Number) this.readBoost.invoke()).intValue());
                                if (!megaphoneSpeakerSetOpen$default.write(bArr, i)) {
                                    this.log.invoke("AudioTrack.write failed");
                                    MegaphoneStopReason megaphoneStopReason6 = MegaphoneStopReason.IO_ERROR;
                                    this.activeRecord = null;
                                    megaphoneCabinMicOpen.release();
                                    if (megaphoneSpeakerSetOpen$default != null) {
                                        megaphoneSpeakerSetOpen$default.release();
                                    }
                                    return megaphoneStopReason6;
                                }
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                if (jUptimeMillis - j >= LEVEL_REPORT_INTERVAL_MS) {
                                    this.main.post(new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneEngine$$ExternalSyntheticLambda3
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            MegaphoneEngine.runLoop$lambda$9(this.f$0, function2, iProcess);
                                        }
                                    });
                                    j = jUptimeMillis;
                                }
                            }
                        }
                        MegaphoneStopReason megaphoneStopReason7 = MegaphoneStopReason.USER_STOP;
                        this.activeRecord = null;
                        megaphoneCabinMicOpen.release();
                        if (megaphoneSpeakerSetOpen$default != null) {
                            megaphoneSpeakerSetOpen$default.release();
                        }
                        return megaphoneStopReason7;
                    } catch (IllegalArgumentException e) {
                        e = e;
                    } catch (IllegalStateException e2) {
                        e = e2;
                        this.log.invoke("Megaphone IllegalStateException: " + e.getMessage());
                        MegaphoneStopReason megaphoneStopReason8 = MegaphoneStopReason.MIC_OPEN_FAILED;
                        this.activeRecord = null;
                        if (megaphoneCabinMicOpen != 0) {
                            megaphoneCabinMicOpen.release();
                        }
                        if (megaphoneSpeakerSetOpen$default != null) {
                            megaphoneSpeakerSetOpen$default.release();
                        }
                        return megaphoneStopReason8;
                    } catch (SecurityException unused2) {
                        MegaphoneStopReason megaphoneStopReason9 = MegaphoneStopReason.NO_MIC_PERMISSION;
                        this.activeRecord = null;
                        if (megaphoneCabinMicOpen != 0) {
                            megaphoneCabinMicOpen.release();
                        }
                        if (megaphoneSpeakerSetOpen$default != null) {
                            megaphoneSpeakerSetOpen$default.release();
                        }
                        return megaphoneStopReason9;
                    }
                } catch (IllegalArgumentException e3) {
                    e = e3;
                    megaphoneSpeakerSetOpen$default = null;
                } catch (IllegalStateException e4) {
                    e = e4;
                    megaphoneSpeakerSetOpen$default = null;
                } catch (SecurityException unused3) {
                    megaphoneSpeakerSetOpen$default = null;
                } catch (Throwable th) {
                    th = th;
                    megaphoneSpeakerSet = 0;
                    this.activeRecord = null;
                    if (megaphoneCabinMicOpen != 0) {
                        megaphoneCabinMicOpen.release();
                    }
                    if (megaphoneSpeakerSet != 0) {
                        megaphoneSpeakerSet.release();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IllegalArgumentException e5) {
            e = e5;
            megaphoneCabinMicOpen = 0;
            megaphoneSpeakerSetOpen$default = null;
        } catch (IllegalStateException e6) {
            e = e6;
            megaphoneCabinMicOpen = 0;
            megaphoneSpeakerSetOpen$default = null;
        } catch (SecurityException unused4) {
            megaphoneCabinMicOpen = 0;
            megaphoneSpeakerSetOpen$default = null;
        } catch (Throwable th3) {
            th = th3;
            megaphoneCabinMicOpen = 0;
            megaphoneSpeakerSet = 0;
        }
        this.log.invoke("Megaphone IllegalArgumentException: " + e.getMessage());
        MegaphoneStopReason megaphoneStopReason10 = MegaphoneStopReason.MIC_OPEN_FAILED;
        this.activeRecord = null;
        if (megaphoneCabinMicOpen != 0) {
            megaphoneCabinMicOpen.release();
        }
        if (megaphoneSpeakerSetOpen$default != null) {
            megaphoneSpeakerSetOpen$default.release();
        }
        return megaphoneStopReason10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runLoop$lambda$8(MegaphoneEngine megaphoneEngine, Function1 function1, String str) {
        if (megaphoneEngine.running) {
            function1.invoke(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runLoop$lambda$9(MegaphoneEngine megaphoneEngine, Function1 function1, int i) {
        if (megaphoneEngine.running) {
            function1.invoke(Integer.valueOf(i));
        }
    }
}
