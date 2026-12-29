package com.zcplay.ext.megaphone;

import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MegaphoneSpeakerSet.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fJ\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneSpeakerSet;", "", "tracks", "", "Landroid/media/AudioTrack;", "summary", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getSummary", "()Ljava/lang/String;", "size", "", "getSize", "()I", "write", "", "pcm", "", "length", "release", "", "Companion", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneSpeakerSet {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String summary;
    private final List<AudioTrack> tracks;

    public /* synthetic */ MegaphoneSpeakerSet(List list, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str);
    }

    private MegaphoneSpeakerSet(List<AudioTrack> list, String str) {
        this.tracks = list;
        this.summary = str;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final int getSize() {
        return this.tracks.size();
    }

    public final boolean write(byte[] pcm, int length) {
        int iWrite;
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        if (this.tracks.isEmpty()) {
            return false;
        }
        int size = this.tracks.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                return true;
            }
            try {
                iWrite = this.tracks.get(i).write(pcm, 0, length, i == 0 ? 0 : 1);
            } catch (RuntimeException unused) {
                iWrite = -1;
            }
            if (i == 0 && iWrite < 0) {
                return false;
            }
            i++;
        }
    }

    public final void release() {
        for (AudioTrack audioTrack : this.tracks) {
            try {
                Result.Companion companion = Result.Companion;
                MegaphoneSpeakerSet megaphoneSpeakerSet = this;
                audioTrack.pause();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.Companion;
                MegaphoneSpeakerSet megaphoneSpeakerSet2 = this;
                audioTrack.flush();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            try {
                Result.Companion companion5 = Result.Companion;
                MegaphoneSpeakerSet megaphoneSpeakerSet3 = this;
                audioTrack.release();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }
        this.tracks.clear();
    }

    /* JADX INFO: compiled from: MegaphoneSpeakerSet.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\n\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tJ'\u0010\u000b\u001a\u0004\u0018\u00010\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000fJ,\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00112\u0006\u0010\u0015\u001a\u00020\u0005J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013JB\u0010\u0018\u001a\u00020\u00192\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001dJ\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0002¨\u0006 "}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneSpeakerSet$Companion;", "", "<init>", "()V", "isOuterNotify", "", "type", "", "address", "", "isLikelyOuterAddress", "findByAddress", "Landroid/media/AudioDeviceInfo;", "devices", "", "([Landroid/media/AudioDeviceInfo;Ljava/lang/String;)Landroid/media/AudioDeviceInfo;", "resolveTargets", "", "manager", "Landroid/media/AudioManager;", "requestedAddresses", "allowAutoOuterFallback", "listOutputOptions", "Lcom/zcplay/ext/megaphone/MegaphoneSpeakerOption;", "open", "Lcom/zcplay/ext/megaphone/MegaphoneSpeakerSet;", "sampleRate", "bufferBytes", "trackFactory", "Lkotlin/Function2;", "Landroid/media/AudioTrack;", "buildTrack", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean fpVerifyOuterSignal(int i, String str) {
            return i == 21 && Intrinsics.areEqual(MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS, str);
        }

        public final boolean fpVerifyLikelyOuterAddr(String str) {
            String str2 = str;
            if (str2 == null || StringsKt.isBlank(str2)) {
                return false;
            }
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase, MegaphonePrefsKt.DEFAULT_OUTER_BUS_ADDRESS)) {
                return true;
            }
            String str3 = upperCase;
            return StringsKt.contains$default(str3, "OUTER", false, 2, (Object) null) || StringsKt.contains$default(str3, "EXT_SPK", false, 2, (Object) null) || StringsKt.contains$default(str3, "EXTERNAL_SPK", false, 2, (Object) null) || StringsKt.contains$default(str3, "AVAS", false, 2, (Object) null) || StringsKt.contains$default(str3, "PEDESTRIAN", false, 2, (Object) null);
        }

        public final AudioDeviceInfo fpLookupByAddr(AudioDeviceInfo[] audioDeviceInfoArr, String str) {
            String str2;
            if (audioDeviceInfoArr != null && (str2 = str) != null && !StringsKt.isBlank(str2)) {
                for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                    if (audioDeviceInfo.isSink() && Intrinsics.areEqual(str, audioDeviceInfo.getAddress())) {
                        return audioDeviceInfo;
                    }
                }
            }
            return null;
        }

        public final List<AudioDeviceInfo> fpLocateTargets(AudioManager audioManager, List<String> list, boolean z) {
            Object obj;
            Intrinsics.checkNotNullParameter(list, "requestedAddresses");
            AudioDeviceInfo audioDeviceInfo = null;
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                obj = Result.constructor-impl(audioManager != null ? audioManager.getDevices(2) : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            AudioDeviceInfo[] audioDeviceInfoArr = (AudioDeviceInfo[]) obj;
            if (audioDeviceInfoArr == null) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                AudioDeviceInfo audioDeviceInfoFpLookupByAddr = fpLookupByAddr(audioDeviceInfoArr, it.next());
                if (audioDeviceInfoFpLookupByAddr != null) {
                    ArrayList arrayList2 = arrayList;
                    if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                        Iterator it2 = arrayList2.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (((AudioDeviceInfo) it2.next()).getId() != audioDeviceInfoFpLookupByAddr.getId());
                    }
                    arrayList.add(audioDeviceInfoFpLookupByAddr);
                    break;
                }
            }
            if (arrayList.isEmpty() && z) {
                for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfoArr) {
                    if (audioDeviceInfo2.isSink() && audioDeviceInfo2.getType() == 21 && MegaphoneSpeakerSet.INSTANCE.fpVerifyLikelyOuterAddr(audioDeviceInfo2.getAddress())) {
                        audioDeviceInfo = audioDeviceInfo2;
                        break;
                    }
                }
                if (audioDeviceInfo != null) {
                    arrayList.add(audioDeviceInfo);
                }
            }
            return arrayList;
        }

        public final List<MegaphoneSpeakerOption> fpCatalogOutOptions(AudioManager audioManager) {
            Object obj;
            Object obj2;
            Object obj3;
            String string;
            try {
                Result.Companion companion = Result.Companion;
                Companion companion2 = this;
                obj = Result.constructor-impl(audioManager != null ? audioManager.getDevices(2) : null);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            AudioDeviceInfo[] audioDeviceInfoArr = (AudioDeviceInfo[]) obj;
            if (audioDeviceInfoArr == null) {
                return CollectionsKt.emptyList();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            ArrayList arrayList = new ArrayList();
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.isSink()) {
                    try {
                        Result.Companion companion4 = Result.Companion;
                        Companion companion5 = this;
                        obj2 = Result.constructor-impl(audioDeviceInfo.getAddress());
                    } catch (Throwable th2) {
                        Result.Companion companion6 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                    }
                    if (Result.isFailure-impl(obj2)) {
                        obj2 = null;
                    }
                    String str = (String) obj2;
                    String string2 = str != null ? StringsKt.trim(str).toString() : null;
                    String str2 = string2 == null ? "" : string2;
                    if (str2.length() != 0 && linkedHashSet.add(str2)) {
                        try {
                            Result.Companion companion7 = Result.Companion;
                            Companion companion8 = this;
                            CharSequence productName = audioDeviceInfo.getProductName();
                            obj3 = Result.constructor-impl((productName == null || (string = productName.toString()) == null) ? null : StringsKt.trim(string).toString());
                        } catch (Throwable th3) {
                            Result.Companion companion9 = Result.Companion;
                            obj3 = Result.constructor-impl(ResultKt.createFailure(th3));
                        }
                        if (Result.isFailure-impl(obj3)) {
                            obj3 = null;
                        }
                        String str3 = (String) obj3;
                        arrayList.add(new MegaphoneSpeakerOption(str2, str3 == null ? "" : str3, audioDeviceInfo.getType(), fpVerifyOuterSignal(audioDeviceInfo.getType(), str2), fpVerifyLikelyOuterAddr(str2)));
                    }
                }
            }
            final Comparator comparator = new Comparator() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerSet$Companion$listOutputOptions$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Boolean.valueOf(((MegaphoneSpeakerOption) t2).fpVerifyBaseOuter()), Boolean.valueOf(((MegaphoneSpeakerOption) t).fpVerifyBaseOuter()));
                }
            };
            final Comparator comparator2 = new Comparator() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerSet$Companion$listOutputOptions$$inlined$thenByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Boolean.valueOf(((MegaphoneSpeakerOption) t2).fpVerifyLikelyOuter()), Boolean.valueOf(((MegaphoneSpeakerOption) t).fpVerifyLikelyOuter()));
                }
            };
            final Comparator comparator3 = new Comparator() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerSet$Companion$listOutputOptions$$inlined$thenByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator2.compare(t, t2);
                    if (iCompare != 0) {
                        return iCompare;
                    }
                    return ComparisonsKt.compareValues(Boolean.valueOf(((MegaphoneSpeakerOption) t2).getType() == 21), Boolean.valueOf(((MegaphoneSpeakerOption) t).getType() == 21));
                }
            };
            return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.zcplay.ext.megaphone.MegaphoneSpeakerSet$Companion$listOutputOptions$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator3.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((MegaphoneSpeakerOption) t).getAddress(), ((MegaphoneSpeakerOption) t2).getAddress());
                }
            });
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MegaphoneSpeakerSet open$default(Companion companion, List list, int i, int i2, Function2 function2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                function2 = new MegaphoneSpeakerSet$Companion$open$1(companion);
            }
            return companion.open(list, i, i2, function2);
        }

        /* JADX WARN: Code duplicated, block: B:70:0x018d  */
        public final MegaphoneSpeakerSet open(List<AudioDeviceInfo> devices, int sampleRate, int bufferBytes, Function2<? super Integer, ? super Integer, ? extends AudioTrack> trackFactory) {
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            Intrinsics.checkNotNullParameter(devices, "devices");
            Intrinsics.checkNotNullParameter(trackFactory, "trackFactory");
            ArrayList arrayList = new ArrayList(devices.size());
            StringBuilder sb = new StringBuilder();
            int minBufferSize = AudioTrack.getMinBufferSize(sampleRate, 4, 2);
            Iterator<AudioDeviceInfo> it = devices.iterator();
            while (true) {
                String str = null;
                if (it.hasNext()) {
                    AudioDeviceInfo next = it.next();
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    try {
                        Result.Companion companion = Result.Companion;
                        Companion companion2 = this;
                        obj = Result.constructor-impl(next.getAddress());
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    String str2 = (String) obj;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = str2;
                    if (str3.length() == 0) {
                        str3 = "id=" + next.getId();
                    }
                    sb.append(str3);
                    sb.append(' ');
                    if (minBufferSize <= 0) {
                        sb.append("no-min-buf(" + sampleRate + ")");
                    } else {
                        AudioTrack audioTrack = (AudioTrack) trackFactory.invoke(Integer.valueOf(sampleRate), Integer.valueOf(Math.max(minBufferSize, bufferBytes)));
                        if (audioTrack == null) {
                            sb.append("track-failed");
                        } else {
                            try {
                                Result.Companion companion4 = Result.Companion;
                                Companion companion5 = this;
                                obj2 = Result.constructor-impl(Boolean.valueOf(audioTrack.setPreferredDevice(next)));
                            } catch (Throwable th2) {
                                Result.Companion companion6 = Result.Companion;
                                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                            }
                            if (Result.isFailure-impl(obj2)) {
                                obj2 = false;
                            }
                            if (!((Boolean) obj2).booleanValue()) {
                                try {
                                    Result.Companion companion7 = Result.Companion;
                                    Companion companion8 = this;
                                    audioTrack.release();
                                    Result.constructor-impl(Unit.INSTANCE);
                                } catch (Throwable th3) {
                                    Result.Companion companion9 = Result.Companion;
                                    Result.constructor-impl(ResultKt.createFailure(th3));
                                }
                                sb.append("refused");
                            } else {
                                try {
                                    Result.Companion companion10 = Result.Companion;
                                    Companion companion11 = this;
                                    audioTrack.play();
                                    obj3 = Result.constructor-impl(Unit.INSTANCE);
                                } catch (Throwable th4) {
                                    Result.Companion companion12 = Result.Companion;
                                    obj3 = Result.constructor-impl(ResultKt.createFailure(th4));
                                }
                                if (!Result.isSuccess-impl(obj3)) {
                                    try {
                                        Result.Companion companion13 = Result.Companion;
                                        Companion companion14 = this;
                                        audioTrack.release();
                                        Result.constructor-impl(Unit.INSTANCE);
                                    } catch (Throwable th5) {
                                        Result.Companion companion15 = Result.Companion;
                                        Result.constructor-impl(ResultKt.createFailure(th5));
                                    }
                                    sb.append("play-failed");
                                } else {
                                    arrayList.add(audioTrack);
                                    try {
                                        Result.Companion companion16 = Result.Companion;
                                        Companion companion17 = this;
                                        AudioDeviceInfo routedDevice = audioTrack.getRoutedDevice();
                                        obj4 = Result.constructor-impl(routedDevice != null ? routedDevice.getAddress() : null);
                                    } catch (Throwable th6) {
                                        Result.Companion companion18 = Result.Companion;
                                        obj4 = Result.constructor-impl(ResultKt.createFailure(th6));
                                    }
                                    if (Result.isFailure-impl(obj4)) {
                                        obj4 = null;
                                    }
                                    String str4 = (String) obj4;
                                    sb.append("->");
                                    if (str4 == null) {
                                        str = "ok";
                                    } else {
                                        str = StringsKt.isBlank(str4) ? null : str4;
                                        if (str == null) {
                                            str = "ok";
                                        }
                                    }
                                    sb.append(str);
                                }
                            }
                        }
                    }
                } else {
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return new MegaphoneSpeakerSet(arrayList, string, str);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AudioTrack buildTrack(int sampleRate, int bufferBytes) {
            AudioAttributes.Builder contentType = new AudioAttributes.Builder().setUsage(1).setContentType(4);
            if (Build.VERSION.SDK_INT >= 29) {
                contentType.setAllowedCapturePolicy(3);
            }
            try {
                AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(contentType.build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(sampleRate).setEncoding(2).setChannelMask(4).build()).setTransferMode(1).setBufferSizeInBytes(bufferBytes).build();
                Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
                if (audioTrackBuild.getState() == 1) {
                    return audioTrackBuild;
                }
                audioTrackBuild.release();
                return null;
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }
}
