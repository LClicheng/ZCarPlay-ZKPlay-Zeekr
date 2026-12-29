package com.zcplay.ext.blindspot;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotController.kt */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0000\u001a:\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\bH\u0000¨\u0006\u0010"}, d2 = {"shouldHoldBlindSpotCameraKeepAlive", "", "enabled", "hasCameraPermission", "leftCameraId", "", "rightCameraId", "targetDisplayId", "", "blindSpotTargets", "", "selected", "", "available", "mainVisible", "current", BlindSpotExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotControllerKt {
    public static final boolean fpShouldHoldSideZoneLensKeepAlive(boolean z, boolean z2, String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "leftCameraId");
        Intrinsics.checkNotNullParameter(str2, "rightCameraId");
        if (z && z2) {
            return ((StringsKt.isBlank(str) && StringsKt.isBlank(str2)) || i == 0) ? false : true;
        }
        return false;
    }

    public static final List<Integer> fpSideZoneTargets(Set<Integer> set, List<Integer> list, boolean z, int i) {
        Intrinsics.checkNotNullParameter(set, "selected");
        Intrinsics.checkNotNullParameter(list, "available");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (i > 0 && set.contains(Integer.valueOf(i)) && list.contains(Integer.valueOf(i))) {
            listCreateListBuilder.add(Integer.valueOf(i));
        }
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (iIntValue > 0 && set.contains(Integer.valueOf(iIntValue)) && iIntValue != i) {
                listCreateListBuilder.add(Integer.valueOf(iIntValue));
            }
        }
        if (z && set.contains(0)) {
            listCreateListBuilder.add(0);
        }
        return CollectionsKt.build(listCreateListBuilder);
    }
}
