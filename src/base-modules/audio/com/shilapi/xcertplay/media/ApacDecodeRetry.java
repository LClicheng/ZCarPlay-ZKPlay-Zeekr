package com.shilapi.xcertplay.media;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApacDecodeRetry.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007J\u001e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u0011R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacDecodeRetry;", "", "<init>", "()V", "failedCookie", "", "retryAtNs", "", "failures", "", "canAttempt", "", "cookie", "nowNs", "failed", "packetError", "clear", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class ApacDecodeRetry {
    private byte[] failedCookie;
    private int failures;
    private long retryAtNs;

    public final boolean fpOpCanAttempt(byte[] bArr, long j) {
        Intrinsics.checkNotNullParameter(bArr, "cookie");
        byte[] bArr2 = this.failedCookie;
        if (bArr2 == null) {
            return true;
        }
        if (Arrays.equals(bArr2, bArr)) {
            return j - this.retryAtNs >= 0;
        }
        clear();
        return true;
    }

    public final long failed(byte[] cookie, long nowNs, boolean packetError) {
        long j;
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        byte[] bArr = this.failedCookie;
        if (bArr == null || !Arrays.equals(bArr, cookie)) {
            byte[] bArrCopyOf = Arrays.copyOf(cookie, cookie.length);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.failedCookie = bArrCopyOf;
            this.failures = 0;
        }
        int i = this.failures + 1;
        this.failures = i;
        if (packetError && i < 3) {
            j = 0;
        } else if (packetError || i == 1) {
            j = 250;
        } else {
            j = i == 2 ? 1000L : 5000L;
        }
        this.retryAtNs = nowNs + (1000000 * j);
        return j;
    }

    public final void clear() {
        this.failedCookie = null;
        this.failures = 0;
        this.retryAtNs = 0L;
    }
}
