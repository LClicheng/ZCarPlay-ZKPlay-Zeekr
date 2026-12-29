package com.shilapi.xcertplay;

/* JADX INFO: compiled from: GeelyClusterProjection.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bH\u0000¨\u0006\t"}, d2 = {"staleProjectionAction", "Lcom/shilapi/xcertplay/StaleProjectionAction;", "heldInProcess", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "claimed", "mapEnabled", "supported", "projecting", "Lkotlin/Function0;", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class GeelyClusterProjectionKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final com.shilapi.xcertplay.StaleProjectionAction fpStaleProjectionOp(boolean z, boolean z2, boolean z3, boolean z4, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "projecting");
        if (z || !z2 || z3) {
            return com.shilapi.xcertplay.StaleProjectionAction.NONE;
        }
        if (!z4) {
            return com.shilapi.xcertplay.StaleProjectionAction.FORGET;
        }
        java.lang.Boolean bool = (java.lang.Boolean) function0.invoke();
        if (kotlin.jvm.internal.Intrinsics.areEqual(bool, true)) {
            return com.shilapi.xcertplay.StaleProjectionAction.HAND_BACK;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(bool, false)) {
            return com.shilapi.xcertplay.StaleProjectionAction.FORGET;
        }
        if (bool != null) {
            throw new kotlin.NoWhenBranchMatchedException();
        }
        return com.shilapi.xcertplay.StaleProjectionAction.NONE;
    }
}
