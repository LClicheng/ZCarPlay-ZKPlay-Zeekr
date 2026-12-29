package com.shilapi.xcertplay.media;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MtkDecoderTuning.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\bJ\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0000¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0005J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u0013\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R \u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00100\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/media/MtkDecoderTuning;", "", "<init>", "()V", "LOW_LATENCY_KEY", "", "NO_REORDER_KEY", "isDecoderName", "", "name", "supportsLegacyAcodecKeys", "isCodec2LowLatencyDecoder", "advertisesLowLatency", "selectedDecoder", "Lcom/shilapi/xcertplay/media/MtkDecoderCandidate;", "candidates", "", "selectedDecoder$shared", "selectedDecoderName", "mime", "codec2LowLatencyDecoderName", "legacyAcodecDecoderName", "candidatesByMime", "Ljava/util/concurrent/ConcurrentHashMap;", "listCandidates", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MtkDecoderTuning {
    public static final String LOW_LATENCY_KEY = "vdec-lowlatency";
    public static final String NO_REORDER_KEY = "vdec-no-record";
    public static final MtkDecoderTuning INSTANCE = new MtkDecoderTuning();
    private static final ConcurrentHashMap<String, List<MtkDecoderCandidate>> candidatesByMime = new ConcurrentHashMap<>();

    private MtkDecoderTuning() {
    }

    public final boolean fpVerifyUnpackerTag(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return StringsKt.startsWith(str, "OMX.MTK.", true) || StringsKt.startsWith(str, "c2.mtk.", true);
    }

    public final boolean fpOpSupportsLegacyAcodecKeys(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return StringsKt.startsWith(str, "OMX.MTK.", true);
    }

    public final boolean fpVerifyCodec2LowLatencyUnpacker(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "name");
        if (StringsKt.startsWith(str, "c2.mtk.", true)) {
            return z || StringsKt.endsWith(str, ".lowlatency", true) || StringsKt.endsWith(str, ".low_latency", true);
        }
        return false;
    }

    public final MtkDecoderCandidate selectedDecoder$shared(List<MtkDecoderCandidate> candidates) {
        Object next;
        MtkDecoderCandidate mtkDecoderCandidate;
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Iterator<T> it = candidates.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            mtkDecoderCandidate = (MtkDecoderCandidate) next;
        } while (!INSTANCE.fpVerifyCodec2LowLatencyUnpacker(mtkDecoderCandidate.getName(), mtkDecoderCandidate.fpFetchLowLatency()));
        MtkDecoderCandidate mtkDecoderCandidate2 = (MtkDecoderCandidate) next;
        if (mtkDecoderCandidate2 != null) {
            return mtkDecoderCandidate2;
        }
        MtkDecoderCandidate mtkDecoderCandidate3 = (MtkDecoderCandidate) CollectionsKt.firstOrNull(candidates);
        if (mtkDecoderCandidate3 == null || !INSTANCE.fpOpSupportsLegacyAcodecKeys(mtkDecoderCandidate3.getName())) {
            return null;
        }
        return mtkDecoderCandidate3;
    }

    public final String selectedDecoderName(String mime) {
        Intrinsics.checkNotNullParameter(mime, "mime");
        MtkDecoderCandidate mtkDecoderCandidateSelectedDecoder$shared = selectedDecoder$shared(candidates(mime));
        if (mtkDecoderCandidateSelectedDecoder$shared != null) {
            return mtkDecoderCandidateSelectedDecoder$shared.getName();
        }
        return null;
    }

    public final String fpCodec2LowLatencyUnpackerTag(String str) {
        Object next;
        MtkDecoderCandidate mtkDecoderCandidate;
        Intrinsics.checkNotNullParameter(str, "mime");
        Iterator<T> it = candidates(str).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            mtkDecoderCandidate = (MtkDecoderCandidate) next;
        } while (!INSTANCE.fpVerifyCodec2LowLatencyUnpacker(mtkDecoderCandidate.getName(), mtkDecoderCandidate.fpFetchLowLatency()));
        MtkDecoderCandidate mtkDecoderCandidate2 = (MtkDecoderCandidate) next;
        if (mtkDecoderCandidate2 != null) {
            return mtkDecoderCandidate2.getName();
        }
        return null;
    }

    public final String fpLegacyAcodecUnpackerTag(String str) {
        String name;
        Intrinsics.checkNotNullParameter(str, "mime");
        MtkDecoderCandidate mtkDecoderCandidate = (MtkDecoderCandidate) CollectionsKt.firstOrNull(candidates(str));
        if (mtkDecoderCandidate == null || (name = mtkDecoderCandidate.getName()) == null || !fpOpSupportsLegacyAcodecKeys(name)) {
            return null;
        }
        return name;
    }

    private final List<MtkDecoderCandidate> candidates(String mime) {
        ConcurrentHashMap<String, List<MtkDecoderCandidate>> concurrentHashMap = candidatesByMime;
        String lowerCase = mime.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        List<MtkDecoderCandidate> list = concurrentHashMap.get(lowerCase);
        if (list == null) {
            List<MtkDecoderCandidate> listFpCatalogCandidates = INSTANCE.fpCatalogCandidates(mime);
            List<MtkDecoderCandidate> listPutIfAbsent = concurrentHashMap.putIfAbsent(lowerCase, listFpCatalogCandidates);
            list = listPutIfAbsent == null ? listFpCatalogCandidates : listPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(list, "getOrPut(...)");
        return list;
    }

    private final List<MtkDecoderCandidate> fpCatalogCandidates(String str) {
        Object obj;
        MtkDecoderCandidate mtkDecoderCandidate;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            MtkDecoderTuning mtkDecoderTuning = this;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            Intrinsics.checkNotNullExpressionValue(codecInfos, "getCodecInfos(...)");
            ArrayList arrayList = new ArrayList();
            for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                if (mediaCodecInfo.isEncoder() || (Build.VERSION.SDK_INT >= 29 && mediaCodecInfo.isAlias())) {
                    mtkDecoderCandidate = null;
                    break;
                }
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                Intrinsics.checkNotNullExpressionValue(supportedTypes, "getSupportedTypes(...)");
                String[] strArr = supportedTypes;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        mtkDecoderCandidate = null;
                        break;
                    }
                    if (StringsKt.equals(strArr[i], str, true)) {
                        try {
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(Boolean.valueOf(mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("low-latency")));
                        } catch (Throwable th) {
                            Result.Companion companion3 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        if (Result.isFailure-impl(obj2)) {
                            obj2 = false;
                        }
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        String name = mediaCodecInfo.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        mtkDecoderCandidate = new MtkDecoderCandidate(name, zBooleanValue);
                        break;
                    }
                    i++;
                }
                if (mtkDecoderCandidate != null) {
                    arrayList.add(mtkDecoderCandidate);
                }
            }
            obj = Result.constructor-impl(arrayList);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (List) obj;
    }
}
