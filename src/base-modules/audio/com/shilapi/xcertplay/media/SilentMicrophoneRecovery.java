package com.shilapi.xcertplay.media;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SilentMicrophoneRecovery.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u001e\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/media/SilentMicrophoneRecovery;", "", "enabled", "", "thresholdMillis", "", "maxAttempts", "", "<init>", "(ZJI)V", "silentSince", "Ljava/lang/Long;", "value", "attempts", "getAttempts", "()I", "shouldTry", "pcm", "", "count", "nowMillis", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class SilentMicrophoneRecovery {
    public static final long DEFAULT_THRESHOLD_MILLIS = 1500;
    public static final long FAST_THRESHOLD_MILLIS = 300;
    private int attempts;
    private final boolean enabled;
    private final int maxAttempts;
    private Long silentSince;
    private final long thresholdMillis;

    public SilentMicrophoneRecovery(boolean z, long j, int i) {
        this.enabled = z;
        this.thresholdMillis = j;
        this.maxAttempts = i;
    }

    public /* synthetic */ SilentMicrophoneRecovery(boolean z, long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i2 & 2) != 0 ? 1500L : j, (i2 & 4) != 0 ? 1 : i);
    }

    public final int getAttempts() {
        return this.attempts;
    }

    public final boolean fpShouldAttempt(byte[] bArr, int i, long j) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(bArr, "pcm");
        if (!this.enabled || this.attempts >= this.maxAttempts || i <= 0) {
            return false;
        }
        Iterable iterableUntil = RangesKt.until(0, RangesKt.coerceAtMost(i, bArr.length));
        if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
            IntIterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                if (bArr[it.nextInt()] != 0) {
                    this.silentSince = null;
                    return false;
                }
            }
        }
        Long l = this.silentSince;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            this.silentSince = Long.valueOf(j);
            jLongValue = j;
        }
        if (j - jLongValue < this.thresholdMillis) {
            return false;
        }
        this.attempts++;
        this.silentSince = null;
        return true;
    }
}
