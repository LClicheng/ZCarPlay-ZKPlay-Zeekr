package com.shilapi.xcertplay;

/* JADX INFO: compiled from: ClusterProjectionWatchdog.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\rJ\u0015\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0012\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/ClusterProjectionWatchdog;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "falseReadings", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I)V", "consecutiveOff", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "holdsProjection", "getHoldsProjection", "()Z", "assertedProjection", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onStatus", "projecting", "(Ljava/lang/Boolean;)Z", "shouldHandBack", "reset", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ClusterProjectionWatchdog {
    public static final int FALSE_READINGS = 2;
    private int consecutiveOff;
    private final int falseReadings;
    private boolean holdsProjection;

    public ClusterProjectionWatchdog() {
        this(0, 1, null);
    }

    public ClusterProjectionWatchdog(int i) {
        this.falseReadings = i;
    }

    public /* synthetic */ ClusterProjectionWatchdog(int i, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 2 : i);
    }

    /* JADX INFO: renamed from: fpFetchHoldsProjection, reason: from getter */
    public final boolean getHoldsProjection() {
        return this.holdsProjection;
    }

    public final void assertedProjection() {
        this.holdsProjection = true;
    }

    public final boolean onStatus(java.lang.Boolean projecting) {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(projecting, false)) {
            this.consecutiveOff = 0;
            return false;
        }
        this.holdsProjection = false;
        int i = this.consecutiveOff + 1;
        this.consecutiveOff = i;
        if (i < this.falseReadings) {
            return false;
        }
        this.consecutiveOff = 0;
        return true;
    }

    public final boolean shouldHandBack(java.lang.Boolean projecting) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(projecting, false)) {
            this.holdsProjection = false;
        }
        return kotlin.jvm.internal.Intrinsics.areEqual(projecting, true) && this.holdsProjection;
    }

    public final void reset() {
        this.consecutiveOff = 0;
        this.holdsProjection = false;
    }
}
