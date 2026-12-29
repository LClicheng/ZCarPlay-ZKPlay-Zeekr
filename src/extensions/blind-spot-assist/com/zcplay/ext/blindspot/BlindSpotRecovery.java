package com.zcplay.ext.blindspot;

import kotlin.Metadata;

/* JADX INFO: compiled from: BlindSpotRecovery.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJ\u001d\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0002\u0010\u0012J\r\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\rJ\r\u0010\u0016\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotRecovery;", "", "<init>", "()V", "failures", "", "yields", "value", "", "exhausted", "getExhausted", "()Z", "reset", "", "noteStream", "firstMs", "", "lastMs", "(Ljava/lang/Long;J)V", "transientDelay", "()Ljava/lang/Long;", "waitForOwner", "availableDelay", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotRecovery {
    private boolean exhausted;
    private int failures;
    private int yields;

    /* JADX INFO: renamed from: fpFetchExhausted, reason: from getter */
    public final boolean getExhausted() {
        return this.exhausted;
    }

    public final void reset() {
        this.failures = 0;
        this.yields = 0;
        this.exhausted = false;
    }

    public final void fpOpNoteStream(Long l, long j) {
        if (l == null || l.longValue() <= 0 || j - l.longValue() < 3000) {
            return;
        }
        reset();
    }

    public final Long fpTransientWait() {
        if (this.exhausted) {
            return null;
        }
        int i = this.failures;
        this.failures = i + 1;
        if (i == 0) {
            return 150L;
        }
        if (i == 1) {
            return 350L;
        }
        if (i == 2) {
            return 700L;
        }
        this.exhausted = true;
        return null;
    }

    public final void fpAwaitForOwner() {
        int i = this.yields + 1;
        this.yields = i;
        if (i > 1) {
            this.exhausted = true;
        }
    }

    public final Long fpAvailableWait() {
        return (this.yields != 1 || this.exhausted) ? null : 350L;
    }
}
