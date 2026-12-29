package com.zcplay.ext.performance;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EngineSoundField.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/performance/SoundLayouts;", "", "<init>", "()V", "STEREO", "", "SURROUND_714", "standard", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "name", "mask", "candidates", "", "masks", "", "counts", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class SoundLayouts {
    public static final int STEREO = 12;
    public static final SoundLayouts INSTANCE = new SoundLayouts();
    public static final int SURROUND_714 = 743676;
    private static final LinkedHashMap<Integer, String> standard = MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(205215996, "9.1.6"), TuplesKt.to(202070268, "9.1.4"), TuplesKt.to(Integer.valueOf(SURROUND_714), "7.1.4"), TuplesKt.to(737532, "5.1.4"), TuplesKt.to(6396, "7.1"), TuplesKt.to(252, "5.1"), TuplesKt.to(12, "2.0")});

    private SoundLayouts() {
    }

    public final String name(int mask) {
        String str = standard.get(Integer.valueOf(mask));
        if (str != null) {
            return str;
        }
        return Integer.bitCount(mask) + "ch";
    }

    public final List<Integer> candidates(int[] masks, int[] counts) {
        Intrinsics.checkNotNullParameter(masks, "masks");
        Intrinsics.checkNotNullParameter(counts, "counts");
        ArrayList arrayList = new ArrayList();
        for (int i : counts) {
            if (i > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Integer num = (Integer) CollectionsKt.maxOrNull(arrayList);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 : masks) {
            if (i2 > 0 && (i2 & 3) == 0 && (i2 & 12) == 12 && Integer.bitCount(i2) <= iIntValue) {
                arrayList2.add(Integer.valueOf(i2));
            }
        }
        ArrayList arrayListEmptyList = arrayList2;
        if (arrayListEmptyList.isEmpty()) {
            if (iIntValue != Integer.MAX_VALUE) {
                Set<Integer> setKeySet = standard.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : setKeySet) {
                    Integer num2 = (Integer) obj;
                    Intrinsics.checkNotNull(num2);
                    if (ArraysKt.contains(counts, Integer.bitCount(num2.intValue()))) {
                        arrayList3.add(obj);
                    }
                }
                arrayListEmptyList = arrayList3;
            } else {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
        }
        return CollectionsKt.distinct(CollectionsKt.plus(CollectionsKt.sortedWith(arrayListEmptyList, new Comparator() { // from class: com.zcplay.ext.performance.SoundLayouts$candidates$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(Integer.bitCount(((Number) t2).intValue())), Integer.valueOf(Integer.bitCount(((Number) t).intValue())));
            }
        }), 12));
    }
}
