package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NavigationAudioGain.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0005J&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/media/NavigationAudioGain;", "", "<init>", "()V", "MIN_DB", "", "MAX_DB", "clamp", "db", "linear", "", "scalePcm16", "", "data", "", "offset", "length", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class NavigationAudioGain {
    public static final NavigationAudioGain INSTANCE = new NavigationAudioGain();
    public static final int MAX_DB = 0;
    public static final int MIN_DB = -20;

    private NavigationAudioGain() {
    }

    public final int clamp(int db) {
        return RangesKt.coerceIn(db, -20, 0);
    }

    public final float linear(int db) {
        return (float) Math.pow(10.0d, ((double) clamp(db)) / 20.0d);
    }

    public final void fpOpScalePcm16(byte[] bArr, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bArr, "data");
        float fLinear = linear(i3);
        if (fLinear >= 1.0f) {
            return;
        }
        int i4 = (i2 & (-2)) + i;
        while (i < i4) {
            int i5 = i + 1;
            int iRoundToInt = MathKt.roundToInt(((bArr[i5] << 8) | (bArr[i] & 255)) * fLinear);
            bArr[i] = (byte) iRoundToInt;
            bArr[i5] = (byte) (iRoundToInt >> 8);
            i += 2;
        }
    }
}
