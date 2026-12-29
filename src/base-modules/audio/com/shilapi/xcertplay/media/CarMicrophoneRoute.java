package com.shilapi.xcertplay.media;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CarMicrophoneRoute.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0006J \u0010\u0018\u001a\u0004\u0018\u00010\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0010\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0016H\u0002J\u0006\u0010 \u001a\u00020\rR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000f¨\u0006!"}, d2 = {"Lcom/shilapi/xcertplay/media/CarMicrophoneRoute;", "", "context", "Landroid/content/Context;", "report", "Lkotlin/Function1;", "", "", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "manager", "Landroid/media/AudioManager;", "zeekr", "", "getZeekr", "()Z", "automotive", "reported", "", "supportsVoiceLevelCompensation", "getSupportsVoiceLevelCompensation", "cabinInput", "Landroid/media/AudioDeviceInfo;", "audioType", "selectForRole", "inputs", "", "role", "builtinCabinRank", "", "device", "inputRole", "communicationInputNeedsCabinRoute", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class CarMicrophoneRoute {
    private final boolean automotive;
    private final AudioManager manager;
    private final Function1<String, Unit> report;
    private final Set<String> reported;
    private final boolean zeekr;

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Multi-variable type inference failed */
    public CarMicrophoneRoute(Context context, Function1<? super String, Unit> function1) {
        Object obj;
        boolean z;
        Object obj2;
        Intrinsics.checkNotNullParameter(function1, "report");
        this.report = function1;
        this.manager = context != null ? (AudioManager) context.getSystemService(AudioManager.class) : null;
        boolean z2 = true;
        if (context != null) {
            try {
                Result.Companion companion = Result.Companion;
                CarMicrophoneRoute carMicrophoneRoute = this;
                obj = Result.constructor-impl(context.getPackageManager().getApplicationInfo("com.zeekr.mediacenter", 0));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isSuccess-impl(obj)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.zeekr = z;
        if (!z) {
            if (context != null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    CarMicrophoneRoute carMicrophoneRoute2 = this;
                    obj2 = Result.constructor-impl(Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (!((Boolean) (Result.isFailure-impl(obj2) ? false : obj2)).booleanValue()) {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
        }
        this.automotive = z2;
        this.reported = new LinkedHashSet();
    }

    public /* synthetic */ CarMicrophoneRoute(Context context, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new Function1() { // from class: com.shilapi.xcertplay.media.CarMicrophoneRoute$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return CarMicrophoneRoute._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    public final boolean getZeekr() {
        return this.zeekr;
    }

    /* JADX INFO: renamed from: getSupportsVoiceLevelCompensation, reason: from getter */
    public final boolean getAutomotive() {
        return this.automotive;
    }

    public static /* synthetic */ AudioDeviceInfo cabinInput$default(CarMicrophoneRoute carMicrophoneRoute, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "telephony";
        }
        return carMicrophoneRoute.cabinInput(str);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    public final synchronized AudioDeviceInfo cabinInput(String audioType) {
        Object obj;
        String str;
        ArrayList arrayListEmptyList;
        AudioDeviceInfo[] devices;
        Intrinsics.checkNotNullParameter(audioType, "audioType");
        AudioDeviceInfo audioDeviceInfo = null;
        if (!this.automotive) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            CarMicrophoneRoute carMicrophoneRoute = this;
            AudioManager audioManager = this.manager;
            if (audioManager == null || (devices = audioManager.getDevices(1)) == null) {
                arrayListEmptyList = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (AudioDeviceInfo audioDeviceInfo2 : devices) {
                    if (audioDeviceInfo2.isSource()) {
                        arrayList.add(audioDeviceInfo2);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            obj = Result.constructor-impl(arrayListEmptyList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        List<AudioDeviceInfo> list = (List) obj;
        Iterator it = (Intrinsics.areEqual(audioType, "speechrecognition") ? CollectionsKt.listOf(new String[]{"voice", "phone", "builtin"}) : CollectionsKt.listOf(new String[]{"phone", "voice", "builtin"})).iterator();
        while (it.hasNext()) {
            AudioDeviceInfo audioDeviceInfoFpOpSelectForRole = fpOpSelectForRole(list, (String) it.next());
            if (audioDeviceInfoFpOpSelectForRole != null) {
                audioDeviceInfo = audioDeviceInfoFpOpSelectForRole;
                break;
            }
        }
        String str2 = Intrinsics.areEqual(audioType, "speechrecognition") ? "siri" : "call";
        if (this.reported.add(str2)) {
            try {
                Result.Companion companion3 = Result.Companion;
                CarMicrophoneRoute carMicrophoneRoute2 = this;
                Function1<String, Unit> function1 = this.report;
                int size = list.size();
                String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take(list, 16), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.shilapi.xcertplay.media.CarMicrophoneRoute$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj2) {
                        return CarMicrophoneRoute.cabinInput$lambda$10$lambda$6(this.f$0, (AudioDeviceInfo) obj2);
                    }
                }, 30, (Object) null);
                if (audioDeviceInfo != null) {
                    str = audioDeviceInfo.getId() + ":" + audioDeviceInfo.getType() + ":" + fpInRole(audioDeviceInfo);
                    if (str == null) {
                        str = "default";
                    }
                } else {
                    str = "default";
                }
                function1.invoke("Microphone: input inventory purpose=" + str2 + " count=" + size + " routes=" + strJoinToString$default + " selected=" + str);
                Iterator it2 = CollectionsKt.chunked(CollectionsKt.take(list, 16), 4).iterator();
                while (it2.hasNext()) {
                    this.report.invoke("Microphone: input details purpose=" + str2 + " " + CollectionsKt.joinToString$default((List) it2.next(), ";", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.shilapi.xcertplay.media.CarMicrophoneRoute$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj2) {
                            return CarMicrophoneRoute.cabinInput$lambda$10$lambda$9$lambda$8((AudioDeviceInfo) obj2);
                        }
                    }, 30, (Object) null));
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
        }
        return audioDeviceInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cabinInput$lambda$10$lambda$6(CarMicrophoneRoute carMicrophoneRoute, AudioDeviceInfo audioDeviceInfo) {
        int id = audioDeviceInfo.getId();
        int type = audioDeviceInfo.getType();
        Intrinsics.checkNotNull(audioDeviceInfo);
        return id + ":" + type + ":" + carMicrophoneRoute.fpInRole(audioDeviceInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cabinInput$lambda$10$lambda$9$lambda$8(AudioDeviceInfo audioDeviceInfo) {
        int id = audioDeviceInfo.getId();
        int type = audioDeviceInfo.getType();
        String address = audioDeviceInfo.getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        String strTake = StringsKt.take(address, 64);
        int[] channelCounts = audioDeviceInfo.getChannelCounts();
        Intrinsics.checkNotNullExpressionValue(channelCounts, "getChannelCounts(...)");
        String strJoinToString$default = CollectionsKt.joinToString$default(ArraysKt.take(channelCounts, 6), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        int[] sampleRates = audioDeviceInfo.getSampleRates();
        Intrinsics.checkNotNullExpressionValue(sampleRates, "getSampleRates(...)");
        return "id=" + id + " type=" + type + " address=" + strTake + " channels=" + strJoinToString$default + " rates=" + CollectionsKt.joinToString$default(ArraysKt.take(sampleRates, 6), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final AudioDeviceInfo fpOpSelectForRole(List<AudioDeviceInfo> list, String str) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(fpInRole((AudioDeviceInfo) obj2), str)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (arrayList2.size() <= 1 || !Intrinsics.areEqual(str, "builtin")) {
            return (AudioDeviceInfo) CollectionsKt.firstOrNull(arrayList2);
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iFpOpBuiltinCabinRank = fpOpBuiltinCabinRank((AudioDeviceInfo) next);
                do {
                    Object next2 = it.next();
                    int iFpOpBuiltinCabinRank2 = fpOpBuiltinCabinRank((AudioDeviceInfo) next2);
                    if (iFpOpBuiltinCabinRank > iFpOpBuiltinCabinRank2) {
                        next = next2;
                        iFpOpBuiltinCabinRank = iFpOpBuiltinCabinRank2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (AudioDeviceInfo) obj;
    }

    private final int fpOpBuiltinCabinRank(AudioDeviceInfo audioDeviceInfo) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            CarMicrophoneRoute carMicrophoneRoute = this;
            String address = audioDeviceInfo.getAddress();
            Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String lowerCase = address.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            obj = Result.constructor-impl(lowerCase);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "";
        }
        String str = (String) obj;
        String str2 = str;
        if (StringsKt.contains$default(str2, "outer", false, 2, (Object) null) || StringsKt.contains$default(str2, "ext", false, 2, (Object) null)) {
            return 3;
        }
        if (Intrinsics.areEqual(str, "back") || StringsKt.contains$default(str2, "rear", false, 2, (Object) null)) {
            return 2;
        }
        return (Intrinsics.areEqual(str, "bottom") || StringsKt.contains$default(str2, "front", false, 2, (Object) null) || StringsKt.contains$default(str2, "cabin", false, 2, (Object) null) || StringsKt.contains$default(str2, "main", false, 2, (Object) null)) ? 0 : 1;
    }

    private final String fpInRole(AudioDeviceInfo audioDeviceInfo) {
        Object obj;
        if (audioDeviceInfo.getType() == 15) {
            return "builtin";
        }
        if (audioDeviceInfo.getType() != 21) {
            return "other";
        }
        try {
            Result.Companion companion = Result.Companion;
            CarMicrophoneRoute carMicrophoneRoute = this;
            String address = audioDeviceInfo.getAddress();
            Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
            String upperCase = address.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            obj = Result.constructor-impl(upperCase);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = "";
        }
        String str = (String) obj;
        if (Intrinsics.areEqual(str, "BUS03_PHONE")) {
            return "phone";
        }
        return Intrinsics.areEqual(str, "BUS05_VOICE_COMMAND") ? "voice" : "other";
    }

    public final boolean communicationInputNeedsCabinRoute() {
        Object obj;
        AudioDeviceInfo communicationDevice;
        if (Build.VERSION.SDK_INT >= 31) {
            AudioDeviceInfo audioDeviceInfoCabinInput$default = cabinInput$default(this, null, 1, null);
            if (audioDeviceInfoCabinInput$default != null && audioDeviceInfoCabinInput$default.getType() == 15) {
                try {
                    Result.Companion companion = Result.Companion;
                    CarMicrophoneRoute carMicrophoneRoute = this;
                    AudioManager audioManager = this.manager;
                    boolean z = (audioManager == null || (communicationDevice = audioManager.getCommunicationDevice()) == null || communicationDevice.getType() != 3) ? false : true;
                    if (z) {
                        try {
                            Result.Companion companion2 = Result.Companion;
                            this.report.invoke("Microphone: car communication route is wired headset; requesting cabin speaker/mic");
                            Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.Companion;
                            Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    }
                    obj = Result.constructor-impl(Boolean.valueOf(z));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isFailure-impl(obj)) {
                    obj = false;
                }
                return ((Boolean) obj).booleanValue();
            }
        }
        return false;
    }
}
