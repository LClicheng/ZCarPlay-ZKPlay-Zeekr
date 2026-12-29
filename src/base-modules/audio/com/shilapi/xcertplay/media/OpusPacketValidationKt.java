package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: OpusPacketValidation.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¨\u0006\u0005"}, d2 = {"audioRtpTimestampUs", "", "sample", "", "clockRate", "shared"}, k = 2, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class OpusPacketValidationKt {
    public static final long fpSoundRtpTimestampUs(int i, int i2) {
        return ((((long) i) & 4294967295L) * 1000000) / ((long) RangesKt.coerceAtLeast(i2, 1));
    }
}
