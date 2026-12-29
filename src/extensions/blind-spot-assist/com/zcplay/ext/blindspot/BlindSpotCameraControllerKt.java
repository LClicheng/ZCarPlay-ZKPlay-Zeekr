package com.zcplay.ext.blindspot;

import android.hardware.camera2.CameraAccessException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotCameraController.kt */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\"\n\u0000\u001a6\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00010\u0007H\u0000\u001a\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0000\u001a,\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0000\u001aB\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00012\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00010\u00072\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\bH\u0000\u001a2\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u0002H\u0000\u001a\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0002\u0010\u001f\u001aP\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001eH\u0000\u001a&\u0010'\u001a\u00020\u00022\b\b\u0002\u0010(\u001a\u00020\b2\b\b\u0002\u0010)\u001a\u00020\b2\b\b\u0002\u0010*\u001a\u00020\u0002H\u0000\u001a\u0010\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020-H\u0000\u001a:\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00012\u0018\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00010\u00072\b\b\u0002\u00100\u001a\u00020\bH\u0000\u001a,\u00101\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u000e2\u0012\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0404H\u0000¨\u00065"}, d2 = {"classifyBlindSpotCameraRole", "Lkotlin/Pair;", "", "Lcom/zcplay/ext/blindspot/BlindSpotCameraRole;", "facing", "Lcom/zcplay/ext/blindspot/BlindSpotCameraFacing;", "outputSizes", "", "", "filterBlindSpotSelectableCameras", "Lcom/zcplay/ext/blindspot/BlindSpotCameraOption;", "cameras", "sortBlindSpotCamerasForPicker", "streamingMirrorCameraId", "", "otherSideCameraId", "selectBestBlindSpotPreviewDimensions", "available", "preferredWidth", "preferredHeight", "shouldBlindSpotRetryOnCameraAvailable", "availableCameraId", "targetCameraId", "preemptReason", "Lcom/zcplay/ext/blindspot/BlindSpotPreemptReason;", "hasActiveDevice", "opening", "shouldAbortBlindSpotStartup", "reason", "firstFrameAtMs", "", "(Lcom/zcplay/ext/blindspot/BlindSpotPreemptReason;Ljava/lang/Long;)Z", "shouldBlindSpotWatchdogReopen", "surfaceReady", "openingElapsedMs", "openTimeoutMs", "lastFrameAtMs", "nowMs", "stallThresholdMs", "isBlindSpotBackgroundCameraDenied", "deviceErrorCode", "cameraAccessReason", "isSecurityException", "isBlindSpotBackgroundCameraDeniedThrowable", "t", "", "selectBestBlindSpotFpsRange", "ranges", "maxFps", "shouldParallelOpenBlindSpotDuringMirrorHandoff", "mirrorCameraId", "concurrentIds", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotCameraControllerKt {

    /* JADX INFO: compiled from: BlindSpotCameraController.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BlindSpotCameraRole.values().length];
            try {
                iArr[BlindSpotCameraRole.SURROUND_FISHEYE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlindSpotCameraRole.EXTERNAL_OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlindSpotCameraRole.PRIMARY_FRONT_OR_REAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean fpVerifySideZoneBgLensDenied(int i, int i2, boolean z) {
        return i == 3 || i2 == 1 || z;
    }

    public static final Pair<Boolean, BlindSpotCameraRole> fpClassifySideZoneLensRole(BlindSpotCameraFacing blindSpotCameraFacing, List<Pair<Integer, Integer>> list) {
        BlindSpotCameraRole blindSpotCameraRole;
        Intrinsics.checkNotNullParameter(blindSpotCameraFacing, "facing");
        Intrinsics.checkNotNullParameter(list, "outputSizes");
        List<Pair<Integer, Integer>> list2 = list;
        boolean z = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                int iIntValue = ((Number) pair.component1()).intValue();
                int iIntValue2 = ((Number) pair.component2()).intValue();
                float fCoerceAtLeast = iIntValue / RangesKt.coerceAtLeast(iIntValue2, 1);
                if (1280 <= iIntValue && iIntValue < 2049 && 960 <= iIntValue2 && iIntValue2 < 1601 && 1.15f <= fCoerceAtLeast && fCoerceAtLeast <= 1.45f) {
                    z = true;
                    break;
                }
            }
        }
        if (blindSpotCameraFacing == BlindSpotCameraFacing.EXTERNAL && z) {
            blindSpotCameraRole = BlindSpotCameraRole.SURROUND_FISHEYE;
        } else if (blindSpotCameraFacing == BlindSpotCameraFacing.EXTERNAL) {
            blindSpotCameraRole = BlindSpotCameraRole.EXTERNAL_OTHER;
        } else if (blindSpotCameraFacing == BlindSpotCameraFacing.BACK || blindSpotCameraFacing == BlindSpotCameraFacing.FRONT) {
            blindSpotCameraRole = BlindSpotCameraRole.PRIMARY_FRONT_OR_REAR;
        } else if (z) {
            blindSpotCameraRole = BlindSpotCameraRole.SURROUND_FISHEYE;
        } else {
            blindSpotCameraRole = BlindSpotCameraRole.EXTERNAL_OTHER;
        }
        return TuplesKt.to(Boolean.valueOf(z), blindSpotCameraRole);
    }

    public static final List<BlindSpotCameraOption> fpScreenSideZoneSelectableCameras(List<BlindSpotCameraOption> list) {
        Intrinsics.checkNotNullParameter(list, "cameras");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            BlindSpotCameraOption blindSpotCameraOption = (BlindSpotCameraOption) obj;
            if (!Intrinsics.areEqual(blindSpotCameraOption.getId(), "0") && !Intrinsics.areEqual(blindSpotCameraOption.getId(), "1")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List<BlindSpotCameraOption> fpRankSideZoneCamerasForPicker(List<BlindSpotCameraOption> list, String str, String str2) {
        Intrinsics.checkNotNullParameter(list, "cameras");
        Intrinsics.checkNotNullParameter(str, "streamingMirrorCameraId");
        Intrinsics.checkNotNullParameter(str2, "otherSideCameraId");
        final String string = StringsKt.trim(str).toString();
        final String string2 = StringsKt.trim(str2).toString();
        return CollectionsKt.sortedWith(fpScreenSideZoneSelectableCameras(list), ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraControllerKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return BlindSpotCameraControllerKt.sortBlindSpotCamerasForPicker$lambda$2(string, (BlindSpotCameraOption) obj);
            }
        }, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraControllerKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return BlindSpotCameraControllerKt.sortBlindSpotCamerasForPicker$lambda$3((BlindSpotCameraOption) obj);
            }
        }, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraControllerKt$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return BlindSpotCameraControllerKt.sortBlindSpotCamerasForPicker$lambda$4(string2, (BlindSpotCameraOption) obj);
            }
        }, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraControllerKt$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return BlindSpotCameraControllerKt.sortBlindSpotCamerasForPicker$lambda$5((BlindSpotCameraOption) obj);
            }
        }, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraControllerKt$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return BlindSpotCameraControllerKt.sortBlindSpotCamerasForPicker$lambda$6((BlindSpotCameraOption) obj);
            }
        }}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortBlindSpotCamerasForPicker$lambda$2(String str, BlindSpotCameraOption blindSpotCameraOption) {
        Intrinsics.checkNotNullParameter(blindSpotCameraOption, "it");
        return Integer.valueOf((str.length() <= 0 || !Intrinsics.areEqual(blindSpotCameraOption.getId(), str)) ? 0 : 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Comparable sortBlindSpotCamerasForPicker$lambda$3(BlindSpotCameraOption blindSpotCameraOption) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(blindSpotCameraOption, "it");
        int i = WhenMappings.$EnumSwitchMapping$0[blindSpotCameraOption.getRole().ordinal()];
        if (i == 1) {
            return (Comparable) 0;
        }
        if (i == 2) {
            return (Comparable) 1;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return (Comparable) 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortBlindSpotCamerasForPicker$lambda$4(String str, BlindSpotCameraOption blindSpotCameraOption) {
        Intrinsics.checkNotNullParameter(blindSpotCameraOption, "it");
        return Integer.valueOf((str.length() <= 0 || !Intrinsics.areEqual(blindSpotCameraOption.getId(), str)) ? 0 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortBlindSpotCamerasForPicker$lambda$5(BlindSpotCameraOption blindSpotCameraOption) {
        Intrinsics.checkNotNullParameter(blindSpotCameraOption, "it");
        Integer intOrNull = StringsKt.toIntOrNull(blindSpotCameraOption.getId());
        return intOrNull != null ? intOrNull : (Comparable) Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortBlindSpotCamerasForPicker$lambda$6(BlindSpotCameraOption blindSpotCameraOption) {
        Intrinsics.checkNotNullParameter(blindSpotCameraOption, "it");
        return blindSpotCameraOption.getId();
    }

    public static /* synthetic */ Pair selectBestBlindSpotPreviewDimensions$default(List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 1920;
        }
        if ((i3 & 4) != 0) {
            i2 = 1080;
        }
        return fpSelectBestSideZonePreviewDimensions(list, i, i2);
    }

    public static final Pair<Integer, Integer> fpSelectBestSideZonePreviewDimensions(List<Pair<Integer, Integer>> list, int i, int i2) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "available");
        if (list.isEmpty()) {
            return TuplesKt.to(1920, 1536);
        }
        List<Pair<Integer, Integer>> list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            Pair pair = (Pair) obj2;
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            float fCoerceAtLeast = iIntValue / RangesKt.coerceAtLeast(iIntValue2, 1);
            if (1280 <= iIntValue && iIntValue < 2049 && 960 <= iIntValue2 && iIntValue2 < 1601 && 1.15f <= fCoerceAtLeast && fCoerceAtLeast <= 1.45f) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            final Comparator comparator = new Comparator() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraControllerKt$selectBestBlindSpotPreviewDimensions$$inlined$compareBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    Pair pair2 = (Pair) t;
                    Pair pair3 = (Pair) t2;
                    return ComparisonsKt.compareValues(Integer.valueOf(((Number) pair2.getFirst()).intValue() * ((Number) pair2.getSecond()).intValue()), Integer.valueOf(((Number) pair3.getFirst()).intValue() * ((Number) pair3.getSecond()).intValue()));
                }
            };
            Object objMaxWithOrNull = CollectionsKt.maxWithOrNull(arrayList2, new Comparator() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraControllerKt$selectBestBlindSpotPreviewDimensions$$inlined$thenBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    if (iCompare != 0) {
                        return iCompare;
                    }
                    Pair pair2 = (Pair) t;
                    Pair pair3 = (Pair) t2;
                    return ComparisonsKt.compareValues(Float.valueOf(-Math.abs((((Number) pair2.getFirst()).intValue() / ((Number) pair2.getSecond()).intValue()) - 1.25f)), Float.valueOf(-Math.abs((((Number) pair3.getFirst()).intValue() / ((Number) pair3.getSecond()).intValue()) - 1.25f)));
                }
            });
            Intrinsics.checkNotNull(objMaxWithOrNull);
            return (Pair) objMaxWithOrNull;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list2) {
            Pair pair2 = (Pair) obj3;
            if (((Number) pair2.getFirst()).intValue() <= i && ((Number) pair2.getSecond()).intValue() <= i2) {
                arrayList3.add(obj3);
            }
        }
        List<Pair<Integer, Integer>> list3 = arrayList3;
        if (list3.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj4 : list2) {
                Pair pair3 = (Pair) obj4;
                if (((Number) pair3.getFirst()).intValue() <= 1920 && ((Number) pair3.getSecond()).intValue() <= 1280) {
                    arrayList4.add(obj4);
                }
            }
            ArrayList arrayList5 = arrayList4;
            if (!arrayList5.isEmpty()) {
                list = arrayList5;
            }
            list3 = list;
        }
        Iterator it = list3.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Pair pair4 = (Pair) next;
                int iIntValue3 = ((Number) pair4.getFirst()).intValue() * ((Number) pair4.getSecond()).intValue();
                do {
                    Object next2 = it.next();
                    Pair pair5 = (Pair) next2;
                    int iIntValue4 = ((Number) pair5.getFirst()).intValue() * ((Number) pair5.getSecond()).intValue();
                    if (iIntValue3 < iIntValue4) {
                        next = next2;
                        iIntValue3 = iIntValue4;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Pair<Integer, Integer> pair6 = (Pair) obj;
        return pair6 == null ? TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)) : pair6;
    }

    public static /* synthetic */ boolean shouldBlindSpotRetryOnCameraAvailable$default(String str, String str2, BlindSpotPreemptReason blindSpotPreemptReason, boolean z, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return fpShouldSideZoneReattemptOnLensAvailable(str, str2, blindSpotPreemptReason, z, z2);
    }

    public static final boolean fpShouldSideZoneReattemptOnLensAvailable(String str, String str2, BlindSpotPreemptReason blindSpotPreemptReason, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "availableCameraId");
        Intrinsics.checkNotNullParameter(str2, "targetCameraId");
        Intrinsics.checkNotNullParameter(blindSpotPreemptReason, "preemptReason");
        if (z2 || z || StringsKt.isBlank(str2)) {
            return false;
        }
        if (blindSpotPreemptReason == BlindSpotPreemptReason.MAX_CAMERAS_IN_USE) {
            return true;
        }
        return Intrinsics.areEqual(str, str2);
    }

    public static final boolean fpShouldAbortSideZoneStartup(BlindSpotPreemptReason blindSpotPreemptReason, Long l) {
        Intrinsics.checkNotNullParameter(blindSpotPreemptReason, "reason");
        if (blindSpotPreemptReason == BlindSpotPreemptReason.NONE) {
            return (l != null ? l.longValue() : 0L) == 0;
        }
        return false;
    }

    public static final boolean fpShouldSideZoneWatchdogReopen(boolean z, boolean z2, long j, long j2, boolean z3, BlindSpotPreemptReason blindSpotPreemptReason, long j3, long j4, long j5) {
        Intrinsics.checkNotNullParameter(blindSpotPreemptReason, "preemptReason");
        if (!z || blindSpotPreemptReason != BlindSpotPreemptReason.NONE) {
            return false;
        }
        if (z2) {
            return j >= j2;
        }
        return !z3 || (j3 > 0 && j4 - j3 > j5);
    }

    public static /* synthetic */ boolean isBlindSpotBackgroundCameraDenied$default(int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return fpVerifySideZoneBgLensDenied(i, i2, z);
    }

    public static final boolean fpVerifySideZoneBgLensDeniedThrowable(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "t");
        CameraAccessException cameraAccessException = th instanceof CameraAccessException ? (CameraAccessException) th : null;
        return isBlindSpotBackgroundCameraDenied$default(0, cameraAccessException != null ? cameraAccessException.getReason() : 0, th instanceof SecurityException, 1, null);
    }

    public static /* synthetic */ Pair selectBestBlindSpotFpsRange$default(List list, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 30;
        }
        return fpSelectBestSideZoneFpsEndurance(list, i);
    }

    public static final Pair<Integer, Integer> fpSelectBestSideZoneFpsEndurance(List<Pair<Integer, Integer>> list, int i) {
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
        final Comparator comparator = new Comparator() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraControllerKt$selectBestBlindSpotFpsRange$$inlined$compareBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Comparable) ((Pair) t).getSecond(), (Comparable) ((Pair) t2).getSecond());
            }
        };
        Pair<Integer, Integer> pair = (Pair) CollectionsKt.maxWithOrNull(arrayList, new Comparator() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraControllerKt$selectBestBlindSpotFpsRange$$inlined$thenBy$1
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

    public static final boolean fpShouldParallelEnterSideZoneDuringFlipHan(String str, String str2, Set<? extends Set<String>> set) {
        Intrinsics.checkNotNullParameter(str, "targetCameraId");
        Intrinsics.checkNotNullParameter(str2, "mirrorCameraId");
        Intrinsics.checkNotNullParameter(set, "concurrentIds");
        String string = StringsKt.trim(str).toString();
        String string2 = StringsKt.trim(str2).toString();
        if (string.length() <= 0 || string2.length() <= 0 || Intrinsics.areEqual(string, string2)) {
            return false;
        }
        Set<? extends Set<String>> set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            Set set3 = (Set) it.next();
            if (set3.contains(string) && set3.contains(string2)) {
                return true;
            }
        }
        return false;
    }
}
