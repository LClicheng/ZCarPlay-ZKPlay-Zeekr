package com.zcplay.ext.megaphone;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AudioEffect;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import android.os.Build;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/*  JADX ERROR: Error in decompile pass: KotlinMetadataDecompile
    jadx.core.utils.exceptions.JadxRuntimeException: CodeVar not initialized for name set in SSAVar: r27v0 ??
    	at jadx.core.dex.instructions.args.SSAVar.setName(SSAVar.java:216)
    	at jadx.core.dex.instructions.args.RegisterArg.setName(RegisterArg.java:111)
    	at jadx.plugins.kotlin.metadata.pass.KotlinMetadataDecompilePass.renameMethodArgs(KotlinMetadataDecompilePass.kt:54)
    	at jadx.plugins.kotlin.metadata.pass.KotlinMetadataDecompilePass.visit(KotlinMetadataDecompilePass.kt:34)
    	at jadx.plugins.kotlin.metadata.pass.KotlinMetadataDecompilePass.visit(KotlinMetadataDecompilePass.kt:31)
    */
/* JADX INFO: compiled from: MegaphoneCabinMic.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B/\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneCabinMic;", "", "record", "Landroid/media/AudioRecord;", "sourceName", "", "summary", "effects", "", "Landroid/media/audiofx/AudioEffect;", "<init>", "(Landroid/media/AudioRecord;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getRecord", "()Landroid/media/AudioRecord;", "getSourceName", "()Ljava/lang/String;", "getSummary", "release", "", "Companion", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneCabinMic {
    public static final Companion Companion = new Companion(null);
    public static final long PROBE_TIMEOUT_MS = 320;
    public static final int SILENT_PEAK = 4;
    private final List<AudioEffect> effects;
    private final AudioRecord record;
    private final String sourceName;
    private final String summary;

    public /* synthetic */ MegaphoneCabinMic(AudioRecord audioRecord, String str, String str2, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(audioRecord, str, str2, list);
    }

    private MegaphoneCabinMic(AudioRecord audioRecord, String str, String str2, List<AudioEffect> list) {
        this.record = audioRecord;
        this.sourceName = str;
        this.summary = str2;
        this.effects = list;
    }

    public final AudioRecord getRecord() {
        return this.record;
    }

    public final String fpFetchOriginTag() {
        return this.sourceName;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final void release() {
        Companion.releaseInternal(this.record, this.effects);
    }

    /* JADX INFO: compiled from: MegaphoneCabinMic.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\b\fJ\u001f\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\b\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0002\b\u0014J8\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u001e\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00072\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002J \u0010$\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneCabinMic$Companion;", "", "<init>", "()V", "PROBE_TIMEOUT_MS", "", "SILENT_PEAK", "", "rankBuiltinCabinMic", "type", "address", "", "rankBuiltinCabinMic$ext_megaphone", "isForbiddenMicRoute", "", "isForbiddenMicRoute$ext_megaphone", "findPreferredCabinMic", "Landroid/media/AudioDeviceInfo;", "manager", "Landroid/media/AudioManager;", "findPreferredCabinMic$ext_megaphone", "open", "Lcom/zcplay/ext/megaphone/MegaphoneCabinMic;", "sampleRate", "chunkBytes", "log", "Lkotlin/Function1;", "", "fastProbe", "recorder", "Landroid/media/AudioRecord;", "attachEffects", "sessionId", "out", "", "Landroid/media/audiofx/AudioEffect;", "releaseInternal", "effects", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int rankBuiltinCabinMic$ext_megaphone(int type, String address) {
            String lowerCase;
            String string;
            if (type != 15) {
                return Integer.MAX_VALUE;
            }
            if (address == null || (string = StringsKt.trim(address).toString()) == null) {
                lowerCase = null;
            } else {
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                lowerCase = string.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase == null) {
                lowerCase = "";
            }
            String str = lowerCase;
            if (StringsKt.contains$default(str, "outer", false, 2, (Object) null) || StringsKt.contains$default(str, "ext", false, 2, (Object) null)) {
                return 100;
            }
            if (StringsKt.contains$default(str, "bottom", false, 2, (Object) null) || StringsKt.contains$default(str, "front", false, 2, (Object) null) || StringsKt.contains$default(str, "cabin", false, 2, (Object) null) || StringsKt.contains$default(str, "main", false, 2, (Object) null)) {
                return 0;
            }
            if (str.length() == 0) {
                return 1;
            }
            return (StringsKt.contains$default(str, "back", false, 2, (Object) null) || StringsKt.contains$default(str, "rear", false, 2, (Object) null)) ? 2 : 1;
        }

        public final boolean isForbiddenMicRoute$ext_megaphone(int type, String address) {
            String lowerCase;
            String string;
            if (address == null || (string = StringsKt.trim(address).toString()) == null) {
                lowerCase = null;
            } else {
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                lowerCase = string.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (lowerCase == null) {
                lowerCase = "";
            }
            String str = lowerCase;
            return StringsKt.contains$default(str, "outer", false, 2, (Object) null) || StringsKt.contains$default(str, "hfp_uplink", false, 2, (Object) null) || type == 8 || type == 7 || (Build.VERSION.SDK_INT >= 31 && type == 26);
        }

        public final AudioDeviceInfo findPreferredCabinMic$ext_megaphone(AudioManager manager) {
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            Object obj5 = null;
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                obj = Result.constructor-impl(manager != null ? manager.getDevices(1) : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            AudioDeviceInfo[] audioDeviceInfoArr = (AudioDeviceInfo[]) obj;
            if (audioDeviceInfoArr == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.isSource() && audioDeviceInfo.getType() == 15) {
                    arrayList.add(audioDeviceInfo);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj6 : arrayList) {
                AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) obj6;
                Companion companion4 = MegaphoneCabinMic.Companion;
                int type = audioDeviceInfo2.getType();
                Companion companion5 = MegaphoneCabinMic.Companion;
                try {
                    Result.Companion companion6 = Result.Companion;
                    obj4 = Result.constructor-impl(audioDeviceInfo2.getAddress());
                } catch (Throwable th2) {
                    Result.Companion companion7 = Result.Companion;
                    obj4 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isFailure-impl(obj4)) {
                    obj4 = null;
                }
                if (companion4.rankBuiltinCabinMic$ext_megaphone(type, (String) obj4) < 100) {
                    arrayList2.add(obj6);
                }
            }
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    AudioDeviceInfo audioDeviceInfo3 = (AudioDeviceInfo) next;
                    Companion companion8 = MegaphoneCabinMic.Companion;
                    int type2 = audioDeviceInfo3.getType();
                    Companion companion9 = MegaphoneCabinMic.Companion;
                    try {
                        Result.Companion companion10 = Result.Companion;
                        obj2 = Result.constructor-impl(audioDeviceInfo3.getAddress());
                    } catch (Throwable th3) {
                        Result.Companion companion11 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    int iRankBuiltinCabinMic$ext_megaphone = companion8.rankBuiltinCabinMic$ext_megaphone(type2, (String) obj2);
                    do {
                        Object next2 = it.next();
                        AudioDeviceInfo audioDeviceInfo4 = (AudioDeviceInfo) next2;
                        Companion companion12 = MegaphoneCabinMic.Companion;
                        int type3 = audioDeviceInfo4.getType();
                        Companion companion13 = MegaphoneCabinMic.Companion;
                        try {
                            Result.Companion companion14 = Result.Companion;
                            obj3 = Result.constructor-impl(audioDeviceInfo4.getAddress());
                        } catch (Throwable th4) {
                            Result.Companion companion15 = Result.Companion;
                            obj3 = Result.constructor-impl(ResultKt.createFailure(th4));
                        }
                        if (Result.isFailure-impl(obj3)) {
                            obj3 = null;
                        }
                        int iRankBuiltinCabinMic$ext_megaphone2 = companion12.rankBuiltinCabinMic$ext_megaphone(type3, (String) obj3);
                        if (iRankBuiltinCabinMic$ext_megaphone > iRankBuiltinCabinMic$ext_megaphone2) {
                            next = next2;
                            iRankBuiltinCabinMic$ext_megaphone = iRankBuiltinCabinMic$ext_megaphone2;
                        }
                    } while (it.hasNext());
                }
                obj5 = next;
            }
            return (AudioDeviceInfo) obj5;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MegaphoneCabinMic open$default(Companion companion, AudioManager audioManager, int i, int i2, Function1 function1, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                function1 = new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneCabinMic$Companion$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj2) {
                        return MegaphoneCabinMic.Companion.open$lambda$6((String) obj2);
                    }
                };
            }
            return companion.open(audioManager, i, i2, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit open$lambda$6(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            return Unit.INSTANCE;
        }

        /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
            	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
            	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
            	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
            */
        public final com.zcplay.ext.megaphone.MegaphoneCabinMic open(
        /*  JADX ERROR: Method generation error
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r27v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
            	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:297)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1612)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
            */
        /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
            	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
            	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
            */

        private final int fpOpFastProbe(AudioRecord audioRecord, int i) {
            int iCoerceAtLeast = RangesKt.coerceAtLeast(i / 50, 160);
            short[] sArr = new short[iCoerceAtLeast];
            long jElapsedRealtime = SystemClock.elapsedRealtime() + 320;
            int i2 = 0;
            while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
                int i3 = audioRecord.read(sArr, 0, iCoerceAtLeast);
                if (i3 < 0) {
                    return 0;
                }
                for (int i4 = 0; i4 < i3; i4++) {
                    short s = sArr[i4];
                    int iAbs = s == Short.MIN_VALUE ? 32768 : Math.abs((int) s);
                    if (iAbs > i2) {
                        i2 = iAbs;
                    }
                }
                if (i2 >= 4) {
                    break;
                }
            }
            return i2;
        }

        private final String fpMountEffects(int i, List<AudioEffect> list) {
            AutomaticGainControl automaticGainControlCreate;
            NoiseSuppressor noiseSuppressorCreate;
            AcousticEchoCanceler acousticEchoCancelerCreate;
            StringBuilder sb = new StringBuilder();
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                if (AcousticEchoCanceler.isAvailable() && (acousticEchoCancelerCreate = AcousticEchoCanceler.create(i)) != null) {
                    acousticEchoCancelerCreate.setEnabled(true);
                    list.add(acousticEchoCancelerCreate);
                    sb.append("aec ");
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion4 = Result.Companion;
                Companion companion5 = this;
                if (NoiseSuppressor.isAvailable() && (noiseSuppressorCreate = NoiseSuppressor.create(i)) != null) {
                    noiseSuppressorCreate.setEnabled(true);
                    list.add(noiseSuppressorCreate);
                    sb.append("ns ");
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion7 = Result.Companion;
                Companion companion8 = this;
                if (AutomaticGainControl.isAvailable() && (automaticGainControlCreate = AutomaticGainControl.create(i)) != null) {
                    automaticGainControlCreate.setEnabled(false);
                    list.add(automaticGainControlCreate);
                    sb.append("agc-off ");
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion9 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt.trim(string).toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void releaseInternal(AudioRecord audioRecord, List<AudioEffect> list) {
            for (AudioEffect audioEffect : list) {
                try {
                    Result.Companion companion = Result.Companion;
                    Companion companion2 = this;
                    audioEffect.release();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion3 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            list.clear();
            if (audioRecord != null) {
                try {
                    Result.Companion companion4 = Result.Companion;
                    Companion companion5 = this;
                    audioRecord.stop();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion6 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
                try {
                    Result.Companion companion7 = Result.Companion;
                    Companion companion8 = this;
                    audioRecord.release();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion9 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th3));
                }
            }
        }
    }
}
