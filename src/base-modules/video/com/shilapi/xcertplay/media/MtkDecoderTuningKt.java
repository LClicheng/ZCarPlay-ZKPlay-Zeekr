package com.shilapi.xcertplay.media;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MtkDecoderTuning.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0012\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006*\u00020\u0001H\u0000¨\u0006\u0007"}, d2 = {"appliedMtkDecoderMode", "Lcom/shilapi/xcertplay/media/MtkDecoderMode;", "requested", "codecName", "", "formatKeys", "", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MtkDecoderTuningKt {

    /* JADX INFO: compiled from: MtkDecoderTuning.kt */
    @Metadata(k = VideoDecoder.PAUSE_HELD_FRAMES, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MtkDecoderMode.values().length];
            try {
                iArr[MtkDecoderMode.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MtkDecoderMode.LOW_LATENCY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MtkDecoderMode.LOW_LATENCY_NO_REORDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final MtkDecoderMode fpAppliedMtkUnpackerProfile(MtkDecoderMode mtkDecoderMode, String str) {
        Intrinsics.checkNotNullParameter(mtkDecoderMode, "requested");
        Intrinsics.checkNotNullParameter(str, "codecName");
        if (!MtkDecoderTuning.INSTANCE.fpOpSupportsLegacyAcodecKeys(str)) {
            mtkDecoderMode = null;
        }
        return mtkDecoderMode == null ? MtkDecoderMode.NONE : mtkDecoderMode;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final List<String> fpShapeKeys(MtkDecoderMode mtkDecoderMode) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(mtkDecoderMode, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[mtkDecoderMode.ordinal()];
        if (i == 1) {
            return CollectionsKt.emptyList();
        }
        if (i == 2) {
            return CollectionsKt.listOf(MtkDecoderTuning.LOW_LATENCY_KEY);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.listOf(new String[]{MtkDecoderTuning.LOW_LATENCY_KEY, MtkDecoderTuning.NO_REORDER_KEY});
    }
}
