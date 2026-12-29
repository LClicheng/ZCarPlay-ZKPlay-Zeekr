package com.shilapi.xcertplay;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamingMirrorPresenterImpl.kt */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001aH\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0000\u001a\u001e\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0000\u001a8\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00142\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00140\u00122\u0006\u0010\u0016\u001a\u00020\u0001H\u0000\u001a2\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000bH\u0000\u001a`\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0000¨\u0006)"}, d2 = {"normalizeMirrorRotationDegrees", "", "degrees", "computeMirrorTextureTransformSpec", "Lcom/shilapi/xcertplay/MirrorTextureTransformSpec;", "viewW", "viewH", "previewW", "previewH", "rotationDegrees", "fillMode", "", "cropScale", "", "horizontalFlip", "resolveMirrorDisplayId", "savedDisplayId", "secondaryDisplayIds", "", "selectBestMirrorFpsRange", "Lkotlin/Pair;", "ranges", "maxFps", "shouldMirrorRetryOnCameraAvailable", "availableCameraId", "", "targetCameraId", "preemptReason", "Lcom/shilapi/xcertplay/MirrorPreemptReason;", "hasActiveDevice", "opening", "shouldMirrorWatchdogReopen", "surfaceReady", "openingElapsedMs", "", "openTimeoutMs", "lastFrameAtMs", "nowMs", "frameStallThresholdMs", "lastPreemptProbeAtMs", "preemptProbeIntervalMs", "ext-streaming-mirror"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorPresenterImplKt {
    public static final int normalizeMirrorRotationDegrees(int i) {
        int i2 = ((i % 360) + 360) % 360;
        if (45 <= i2 && i2 < 135) {
            return 90;
        }
        if (135 > i2 || i2 >= 225) {
            return (225 > i2 || i2 >= 315) ? 0 : 270;
        }
        return 180;
    }

    public static final MirrorTextureTransformSpec computeMirrorTextureTransformSpec(int i, int i2, int i3, int i4, int i5, boolean z, float f, boolean z2) {
        float f2;
        float f3;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(i, 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(i2, 1);
        int iNormalizeMirrorRotationDegrees = normalizeMirrorRotationDegrees(i5);
        boolean z3 = iNormalizeMirrorRotationDegrees == 90 || iNormalizeMirrorRotationDegrees == 270;
        float fCoerceAtLeast3 = RangesKt.coerceAtLeast(z3 ? i4 : i3, 1);
        if (!z3) {
            i3 = i4;
        }
        float fCoerceAtLeast4 = fCoerceAtLeast3 / RangesKt.coerceAtLeast(i3, 1);
        float f4 = fCoerceAtLeast / fCoerceAtLeast2;
        if (!z ? fCoerceAtLeast4 > f4 : fCoerceAtLeast4 <= f4) {
            f2 = fCoerceAtLeast4 * fCoerceAtLeast2;
            f3 = fCoerceAtLeast2;
        } else {
            f3 = fCoerceAtLeast / fCoerceAtLeast4;
            f2 = fCoerceAtLeast;
        }
        float fCoerceIn = RangesKt.coerceIn(f, 1.0f, 1.6f);
        float f5 = f2 * fCoerceIn;
        float f6 = f3 * fCoerceIn;
        float f7 = z3 ? fCoerceAtLeast2 : fCoerceAtLeast;
        if (!z3) {
            fCoerceAtLeast = fCoerceAtLeast2;
        }
        return new MirrorTextureTransformSpec(iNormalizeMirrorRotationDegrees, (f5 / f7) * (z2 ? -1.0f : 1.0f), f6 / fCoerceAtLeast, f5, f6);
    }

    public static final int resolveMirrorDisplayId(int i, List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "secondaryDisplayIds");
        if (i == 0) {
            return 0;
        }
        if (i > 0 && list.contains(Integer.valueOf(i))) {
            return i;
        }
        if (list.isEmpty()) {
            return 0;
        }
        return ((Number) CollectionsKt.first(list)).intValue();
    }

    public static final Pair<Integer, Integer> selectBestMirrorFpsRange(List<Pair<Integer, Integer>> list, int i) {
        Intrinsics.checkNotNullParameter(list, "ranges");
        Object next = null;
        if (list.isEmpty()) {
            return null;
        }
        List<Pair<Integer, Integer>> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            int iIntValue = ((Number) ((Pair) obj).getSecond()).intValue();
            if (24 <= iIntValue && iIntValue <= i) {
                arrayList.add(obj);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImplKt$selectBestMirrorFpsRange$$inlined$compareBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Comparable) ((Pair) t).getSecond(), (Comparable) ((Pair) t2).getSecond());
            }
        };
        Pair<Integer, Integer> pair = (Pair) CollectionsKt.maxWithOrNull(arrayList, new Comparator() { // from class: com.shilapi.xcertplay.StreamingMirrorPresenterImplKt$selectBestMirrorFpsRange$$inlined$thenBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues((Comparable) ((Pair) t).getFirst(), (Comparable) ((Pair) t2).getFirst());
            }
        });
        if (pair != null) {
            return pair;
        }
        Iterator<T> it = list2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iAbs = Math.abs(((Number) ((Pair) next).getSecond()).intValue() - i);
                do {
                    Object next2 = it.next();
                    int iAbs2 = Math.abs(((Number) ((Pair) next2).getSecond()).intValue() - i);
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
        }
        return (Pair) next;
    }

    public static /* synthetic */ boolean shouldMirrorRetryOnCameraAvailable$default(String str, String str2, MirrorPreemptReason mirrorPreemptReason, boolean z, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return shouldMirrorRetryOnCameraAvailable(str, str2, mirrorPreemptReason, z, z2);
    }

    public static final boolean shouldMirrorRetryOnCameraAvailable(String str, String str2, MirrorPreemptReason mirrorPreemptReason, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "availableCameraId");
        Intrinsics.checkNotNullParameter(str2, "targetCameraId");
        Intrinsics.checkNotNullParameter(mirrorPreemptReason, "preemptReason");
        if (z2 || z || StringsKt.isBlank(str2)) {
            return false;
        }
        if (mirrorPreemptReason == MirrorPreemptReason.MAX_CAMERAS_IN_USE) {
            return true;
        }
        return Intrinsics.areEqual(str, str2);
    }

    public static final boolean shouldMirrorWatchdogReopen(boolean z, boolean z2, long j, long j2, boolean z3, MirrorPreemptReason mirrorPreemptReason, long j3, long j4, long j5, long j6, long j7) {
        Intrinsics.checkNotNullParameter(mirrorPreemptReason, "preemptReason");
        if (!z) {
            return false;
        }
        if (z2) {
            return j >= j2;
        }
        if (mirrorPreemptReason != MirrorPreemptReason.NONE) {
            return j4 - j6 >= j7;
        }
        return !z3 || (j3 > 0 && j4 - j3 > j5);
    }
}
