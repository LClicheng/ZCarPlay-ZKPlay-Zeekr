package com.shilapi.xcertplay;

/* JADX INFO: compiled from: NavigationWheelKeyPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0005H\u0000\u001a/\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"navigationWheelMinimum", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stream", "sdk", "publicMinimum", "Lkotlin/Function1;", "navigationWheelTarget", "current", "minimum", "maximum", "delta", "(IIII)Ljava/lang/Integer;", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class NavigationWheelKeyPolicyKt {
    public static final int navigationWheelMinimum(int i, int i2, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "publicMinimum");
        if (i == 14 || i2 < 28) {
            return 0;
        }
        return ((java.lang.Number) function1.invoke(java.lang.Integer.valueOf(i))).intValue();
    }

    public static final java.lang.Integer navigationWheelTarget(int i, int i2, int i3, int i4) {
        if (i2 > i3 || i2 > i || i > i3 || !kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{-1, 1}).contains(java.lang.Integer.valueOf(i4))) {
            return null;
        }
        return java.lang.Integer.valueOf((int) kotlin.ranges.RangesKt.coerceIn(((long) i) + ((long) i4), i2, i3));
    }
}
