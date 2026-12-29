package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayRuntimeConfig.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"isManualHotspotChannelCompatible", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "band", "Lcom/shilapi/xcertplay/orchestration/ManualHotspotBand;", "channel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CarPlayRuntimeConfigKt {

    /* JADX INFO: compiled from: CarPlayRuntimeConfig.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.orchestration.ManualHotspotBand.values().length];
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotBand.AUTO.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotBand.GHZ_2_4.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.orchestration.ManualHotspotBand.GHZ_5.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean fpVerifyCustomApChCompatible(com.shilapi.xcertplay.orchestration.ManualHotspotBand manualHotspotBand, int i) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(manualHotspotBand, "band");
        int i2 = com.shilapi.xcertplay.orchestration.CarPlayRuntimeConfigKt.WhenMappings.$EnumSwitchMapping$0[manualHotspotBand.ordinal()];
        if (i2 == 1) {
            return 1 <= i && i < 197;
        }
        if (i2 == 2) {
            return 1 <= i && i < 15;
        }
        if (i2 == 3) {
            return 32 <= i && i < 178;
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }
}
