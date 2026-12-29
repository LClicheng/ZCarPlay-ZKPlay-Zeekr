package com.shilapi.xcertplay.media;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VideoDecoder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0000¢\u0006\u0002\b\u000eR\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/media/LowLatencyDecoderDefault;", "", "<init>", "()V", "enabled", "", "getEnabled", "()Z", "enabled$delegate", "Lkotlin/Lazy;", "forDecoders", "hardwareDecoders", "", "", "forDecoders$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LowLatencyDecoderDefault {
    public static final LowLatencyDecoderDefault INSTANCE = new LowLatencyDecoderDefault();

    /* JADX INFO: renamed from: enabled$delegate, reason: from kotlin metadata */
    private static final Lazy enabled = LazyKt.lazy(new Function0() { // from class: com.shilapi.xcertplay.media.LowLatencyDecoderDefault$$ExternalSyntheticLambda0
        public final Object invoke() {
            return Boolean.valueOf(LowLatencyDecoderDefault.enabled_delegate$lambda$3());
        }
    });

    private LowLatencyDecoderDefault() {
    }

    public final boolean getEnabled() {
        return ((Boolean) enabled.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:19:0x006d  */
    public static final boolean enabled_delegate$lambda$3() {
        Object obj;
        boolean zIsHardwareAccelerated;
        LowLatencyDecoderDefault lowLatencyDecoderDefault = INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
            MediaCodecInfo[] mediaCodecInfoArr = codecInfos;
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : mediaCodecInfoArr) {
                MediaCodecInfo mediaCodecInfo2 = mediaCodecInfo;
                if (!mediaCodecInfo2.isEncoder()) {
                    String[] supportedTypes = mediaCodecInfo2.getSupportedTypes();
                    Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                    if (ArraysKt.contains(supportedTypes, "video/avc")) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            zIsHardwareAccelerated = mediaCodecInfo2.isHardwareAccelerated();
                        } else {
                            String name = mediaCodecInfo2.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (StringsKt.startsWith$default(name, "OMX.google.", false, 2, (Object) null)) {
                                zIsHardwareAccelerated = false;
                            } else {
                                String name2 = mediaCodecInfo2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                if (StringsKt.startsWith$default(name2, "c2.android.", false, 2, (Object) null)) {
                                    zIsHardwareAccelerated = false;
                                } else {
                                    zIsHardwareAccelerated = true;
                                }
                            }
                        }
                        if (zIsHardwareAccelerated) {
                            arrayList.add(mediaCodecInfo);
                        }
                    }
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String name3 = ((MediaCodecInfo) it.next()).getName();
                Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                arrayList3.add(name3);
            }
            obj = Result.constructor-impl(Boolean.valueOf(lowLatencyDecoderDefault.forDecoders$shared(arrayList3)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((Boolean) obj).booleanValue();
    }

    public final boolean forDecoders$shared(List<String> hardwareDecoders) {
        Intrinsics.checkNotNullParameter(hardwareDecoders, "hardwareDecoders");
        List<String> list = hardwareDecoders;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!VideoDecoderKt.fpOpVendorLowLatencyKeys((String) it.next()).isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
