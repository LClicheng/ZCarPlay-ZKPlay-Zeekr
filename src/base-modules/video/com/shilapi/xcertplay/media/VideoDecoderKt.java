package com.shilapi.xcertplay.media;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VideoDecoder.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\"\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u0001H\u0000\u001a6\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0000\u001a\u001a\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0000\u001a\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0006\u0010\u0016\u001a\u00020\bH\u0000\u001a\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u000bH\u0000\u001a\u001e\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"MAIN_SCREEN_TYPE", "", "videoInputHint", "width", "height", "videoOperatingRate", "type", "statsLabel", "", "frameRate", "videoDecoderAttempts", "", "Lcom/shilapi/xcertplay/media/DecoderAttempt;", "operatingRate", "softwareDecoder", "lowLatencyDecoder", "maximumMtkMode", "Lcom/shilapi/xcertplay/media/MtkDecoderMode;", "nextOperatingRate", "requested", "used", "vendorLowLatencyKeys", "codecName", "lowLatencyDecoderName", "candidates", "Lcom/shilapi/xcertplay/media/DecoderCandidate;", "nextLowLatencyDecoder", "PICTURE_ORDER_PARAMETER", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class VideoDecoderKt {
    public static final int MAIN_SCREEN_TYPE = 110;
    public static final String PICTURE_ORDER_PARAMETER = "vendor.qti-ext-dec-picture-order.enable";

    public static final int fpVisualInHint(int i, int i2) {
        if (i > 0 && i2 > 0) {
            long j = ((long) i) * ((long) i2);
            if (j <= 921600) {
                return 2097152;
            }
            if (j <= 2073600) {
                return 4194304;
            }
        }
        return VideoDecoder.MAX_INPUT_SIZE;
    }

    public static final int videoOperatingRate(int i, String str, int i2) {
        if (i == 110 && str == null && i2 > 0) {
            return i2;
        }
        return 0;
    }

    public static /* synthetic */ List videoDecoderAttempts$default(int i, String str, String str2, MtkDecoderMode mtkDecoderMode, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            mtkDecoderMode = MtkDecoderMode.NONE;
        }
        return fpVisualUnpackerAttempts(i, str, str2, mtkDecoderMode);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final List<DecoderAttempt> fpVisualUnpackerAttempts(int i, String str, String str2, MtkDecoderMode mtkDecoderMode) throws NoWhenBranchMatchedException {
        int i2;
        String str3;
        Intrinsics.checkNotNullParameter(mtkDecoderMode, "maximumMtkMode");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (i <= 0 || str2 == null) {
            i2 = i;
            str3 = str2;
        } else {
            i2 = i;
            str3 = str2;
            listCreateListBuilder.add(new DecoderAttempt(str3, true, i2, null, 8, null));
        }
        if (str3 != null) {
            listCreateListBuilder.add(new DecoderAttempt(str3, true, 0, null, 12, null));
        }
        List<MtkDecoderMode> listAttempts = mtkDecoderMode.attempts();
        if (i2 > 0) {
            Iterator<T> it = listAttempts.iterator();
            while (it.hasNext()) {
                listCreateListBuilder.add(new DecoderAttempt(null, true, i2, (MtkDecoderMode) it.next()));
            }
        }
        Iterator<T> it2 = listAttempts.iterator();
        while (it2.hasNext()) {
            listCreateListBuilder.add(new DecoderAttempt(null, true, 0, (MtkDecoderMode) it2.next(), 4, null));
        }
        listCreateListBuilder.add(new DecoderAttempt(null, false, 0, null, 12, null));
        if (str != null) {
            listCreateListBuilder.add(new DecoderAttempt(str, false, 0, null, 12, null));
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    public static final int fpUpcomingOperatingFreq(int i, DecoderAttempt decoderAttempt) {
        if (i <= 0 || decoderAttempt == null || decoderAttempt.fpFetchOperatingFreq() != 0) {
            return i;
        }
        return 0;
    }

    public static final List<String> fpOpVendorLowLatencyKeys(String str) {
        Intrinsics.checkNotNullParameter(str, "codecName");
        if (StringsKt.startsWith$default(str, "c2.qti.", false, 2, (Object) null) || StringsKt.startsWith$default(str, "OMX.qcom.", false, 2, (Object) null)) {
            return CollectionsKt.listOf(new String[]{"vendor.qti-ext-dec-low-latency.enable", PICTURE_ORDER_PARAMETER});
        }
        return CollectionsKt.emptyList();
    }

    public static final String fpLowLatencyUnpackerTag(List<DecoderCandidate> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "candidates");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            DecoderCandidate decoderCandidate = (DecoderCandidate) next;
            if (decoderCandidate.fpFetchLowLatency() && decoderCandidate.getHardware() && !decoderCandidate.getAlias()) {
                break;
            }
        }
        DecoderCandidate decoderCandidate2 = (DecoderCandidate) next;
        if (decoderCandidate2 != null) {
            return decoderCandidate2.getName();
        }
        return null;
    }

    public static final String fpUpcomingLowLatencyUnpacker(String str, DecoderAttempt decoderAttempt) {
        if (str == null || decoderAttempt == null || Intrinsics.areEqual(decoderAttempt.getCodecName(), str)) {
            return str;
        }
        return null;
    }
}
