package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;

/* JADX INFO: compiled from: BlindSpotPrefs.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u001c\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"normalizeBlindSpotRotationDegrees", "", "degrees", "defaultBlindSpotPipNormPos", "Lkotlin/Pair;", "", "isRight", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotPrefsKt {
    public static final int fpCanonSideZoneRotationDegrees(int i) {
        int i2 = ((i % 360) + 360) % 360;
        if (45 <= i2 && i2 < 135) {
            return 90;
        }
        if (135 > i2 || i2 >= 225) {
            return (225 > i2 || i2 >= 315) ? 0 : 270;
        }
        return 180;
    }

    public static final Pair<Float, Float> fpBaseSideZonePipNormPos(boolean z) {
        Float fValueOf = Float.valueOf(0.0f);
        return z ? TuplesKt.to(fValueOf, fValueOf) : TuplesKt.to(Float.valueOf(1.0f), fValueOf);
    }
}
