package com.zcplay.ext.blindspot;

import kotlin.Metadata;

/* JADX INFO: compiled from: BlindSpotRecovery.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0007J\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotTurnRetry;", "", "<init>", "()V", "retryAfter", "", "used", "", "reset", "", "aborted", "now", "transient", "consume", "pulse", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotTurnRetry {
    private long retryAfter = Long.MAX_VALUE;
    private boolean used;

    public final void reset() {
        this.retryAfter = Long.MAX_VALUE;
        this.used = false;
    }

    public final void fpOpAborted(long j, boolean z) {
        this.retryAfter = (!z || this.used) ? Long.MAX_VALUE : j + 750;
    }

    public final boolean consume(long now, long pulse) {
        if (this.used || pulse < this.retryAfter) {
            return false;
        }
        long j = now - pulse;
        if (0 > j || j >= 251) {
            return false;
        }
        this.used = true;
        return true;
    }
}
