package com.zcplay.ext.blindspot;

import kotlin.Metadata;

/* JADX INFO: compiled from: BlindSpotRecovery.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¨\u0006\u0007"}, d2 = {"needsBlindSpotRebind", "", "alive", "silentMs", "", "moving", "active", BlindSpotExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotRecoveryKt {
    public static final boolean fpNeedsSideZoneRebind(boolean z, long j, boolean z2, boolean z3) {
        if (!z) {
            return true;
        }
        if (j > 18000) {
            return z2 || z3 || j > 120000;
        }
        return false;
    }
}
