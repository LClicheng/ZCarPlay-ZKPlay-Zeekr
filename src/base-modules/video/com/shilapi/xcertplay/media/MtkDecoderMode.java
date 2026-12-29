package com.shilapi.xcertplay.media;

import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MtkDecoderTuning.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0000\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\u0000J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/media/MtkDecoderMode;", "", "diagnosticName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDiagnosticName", "()Ljava/lang/String;", "NONE", "LOW_LATENCY", "LOW_LATENCY_NO_REORDER", "fallback", "attempts", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum MtkDecoderMode {
    NONE("off"),
    LOW_LATENCY("low-latency"),
    LOW_LATENCY_NO_REORDER("low-latency+no-reorder");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String diagnosticName;

    /* JADX INFO: compiled from: MtkDecoderTuning.kt */
    @Metadata(k = VideoDecoder.PAUSE_HELD_FRAMES, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MtkDecoderMode.values().length];
            try {
                iArr[MtkDecoderMode.LOW_LATENCY_NO_REORDER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MtkDecoderMode.LOW_LATENCY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MtkDecoderMode.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static EnumEntries<MtkDecoderMode> getEntries() {
        return $ENTRIES;
    }

    MtkDecoderMode(String str) {
        this.diagnosticName = str;
    }

    public final String getDiagnosticName() {
        return this.diagnosticName;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final MtkDecoderMode fallback() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return LOW_LATENCY;
        }
        if (i == 2) {
            return NONE;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return NONE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final List<MtkDecoderMode> attempts() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return CollectionsKt.listOf(new MtkDecoderMode[]{LOW_LATENCY_NO_REORDER, LOW_LATENCY, NONE});
        }
        if (i == 2) {
            return CollectionsKt.listOf(new MtkDecoderMode[]{LOW_LATENCY, NONE});
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.listOf(NONE);
    }
}
