package com.shilapi.xcertplay.iap2.message;

/* JADX INFO: compiled from: Iap2LaneGuidance.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000eJ8\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/iap2/message/LaneGuidanceLane;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "status", "angle", "highlightAngle", "<init>", "(IIILjava/lang/Integer;)V", "getIndex", "()I", "getStatus", "getAngle", "getHighlightAngle", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "recommended", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getRecommended", "()Z", "component1", "component2", "component3", "component4", "copy", "(IIILjava/lang/Integer;)Lcom/shilapi/xcertplay/iap2/message/LaneGuidanceLane;", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LaneGuidanceLane {
    private final int angle;
    private final java.lang.Integer highlightAngle;
    private final int index;
    private final int status;

    public static /* synthetic */ com.shilapi.xcertplay.iap2.message.LaneGuidanceLane copy$default(com.shilapi.xcertplay.iap2.message.LaneGuidanceLane laneGuidanceLane, int i, int i2, int i3, java.lang.Integer num, int i4, java.lang.Object obj) {
        if ((i4 & 1) != 0) {
            i = laneGuidanceLane.index;
        }
        if ((i4 & 2) != 0) {
            i2 = laneGuidanceLane.status;
        }
        if ((i4 & 4) != 0) {
            i3 = laneGuidanceLane.angle;
        }
        if ((i4 & 8) != 0) {
            num = laneGuidanceLane.highlightAngle;
        }
        return laneGuidanceLane.copy(i, i2, i3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAngle() {
        return this.angle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.Integer getHighlightAngle() {
        return this.highlightAngle;
    }

    public final com.shilapi.xcertplay.iap2.message.LaneGuidanceLane copy(int index, int status, int angle, java.lang.Integer highlightAngle) {
        return new com.shilapi.xcertplay.iap2.message.LaneGuidanceLane(index, status, angle, highlightAngle);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.iap2.message.LaneGuidanceLane)) {
            return false;
        }
        com.shilapi.xcertplay.iap2.message.LaneGuidanceLane laneGuidanceLane = (com.shilapi.xcertplay.iap2.message.LaneGuidanceLane) other;
        return this.index == laneGuidanceLane.index && this.status == laneGuidanceLane.status && this.angle == laneGuidanceLane.angle && kotlin.jvm.internal.Intrinsics.areEqual(this.highlightAngle, laneGuidanceLane.highlightAngle);
    }

    public int hashCode() {
        int iHashCode = ((((java.lang.Integer.hashCode(this.index) * 31) + java.lang.Integer.hashCode(this.status)) * 31) + java.lang.Integer.hashCode(this.angle)) * 31;
        java.lang.Integer num = this.highlightAngle;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public java.lang.String toString() {
        return "LaneGuidanceLane(index=" + this.index + ", status=" + this.status + ", angle=" + this.angle + ", highlightAngle=" + this.highlightAngle + ")";
    }

    public LaneGuidanceLane(int i, int i2, int i3, java.lang.Integer num) {
        this.index = i;
        this.status = i2;
        this.angle = i3;
        this.highlightAngle = num;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int fpFetchAngle() {
        return this.angle;
    }

    public final java.lang.Integer fpFetchHighlightAngle() {
        return this.highlightAngle;
    }

    public final boolean fpFetchRecommended() {
        return this.status == 2;
    }
}
