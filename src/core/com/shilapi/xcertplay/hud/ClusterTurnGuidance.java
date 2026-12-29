package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: ClusterTurnGuidance.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015JZ\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015¨\u0006("}, d2 = {"Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "icon", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "roundaboutExit", "distanceMeters", "road", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "arrivalEpochSeconds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "remainingSeconds", "remainingMeters", "<init>", "(IIILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getIcon", "()I", "getRoundaboutExit", "getDistanceMeters", "getRoad", "()Ljava/lang/String;", "getArrivalEpochSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRemainingSeconds", "getRemainingMeters", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IIILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ClusterTurnGuidance {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.hud.ClusterTurnGuidance.Companion INSTANCE = new com.shilapi.xcertplay.hud.ClusterTurnGuidance.Companion(null);
    private final java.lang.Long arrivalEpochSeconds;
    private final int distanceMeters;
    private final int icon;
    private final java.lang.Long remainingMeters;
    private final java.lang.Long remainingSeconds;
    private final java.lang.String road;
    private final int roundaboutExit;

    public static /* synthetic */ com.shilapi.xcertplay.hud.ClusterTurnGuidance copy$default(com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance, int i, int i2, int i3, java.lang.String str, java.lang.Long l, java.lang.Long l2, java.lang.Long l3, int i4, java.lang.Object obj) {
        if ((i4 & 1) != 0) {
            i = clusterTurnGuidance.icon;
        }
        if ((i4 & 2) != 0) {
            i2 = clusterTurnGuidance.roundaboutExit;
        }
        if ((i4 & 4) != 0) {
            i3 = clusterTurnGuidance.distanceMeters;
        }
        if ((i4 & 8) != 0) {
            str = clusterTurnGuidance.road;
        }
        if ((i4 & 16) != 0) {
            l = clusterTurnGuidance.arrivalEpochSeconds;
        }
        if ((i4 & 32) != 0) {
            l2 = clusterTurnGuidance.remainingSeconds;
        }
        if ((i4 & 64) != 0) {
            l3 = clusterTurnGuidance.remainingMeters;
        }
        java.lang.Long l4 = l2;
        java.lang.Long l5 = l3;
        java.lang.Long l6 = l;
        int i5 = i3;
        return clusterTurnGuidance.copy(i, i2, i5, str, l6, l4, l5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRoundaboutExit() {
        return this.roundaboutExit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDistanceMeters() {
        return this.distanceMeters;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final java.lang.String getRoad() {
        return this.road;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final java.lang.Long getArrivalEpochSeconds() {
        return this.arrivalEpochSeconds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final java.lang.Long getRemainingSeconds() {
        return this.remainingSeconds;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final java.lang.Long getRemainingMeters() {
        return this.remainingMeters;
    }

    public final com.shilapi.xcertplay.hud.ClusterTurnGuidance copy(int icon, int roundaboutExit, int distanceMeters, java.lang.String road, java.lang.Long arrivalEpochSeconds, java.lang.Long remainingSeconds, java.lang.Long remainingMeters) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(road, "road");
        return new com.shilapi.xcertplay.hud.ClusterTurnGuidance(icon, roundaboutExit, distanceMeters, road, arrivalEpochSeconds, remainingSeconds, remainingMeters);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.hud.ClusterTurnGuidance)) {
            return false;
        }
        com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance = (com.shilapi.xcertplay.hud.ClusterTurnGuidance) other;
        return this.icon == clusterTurnGuidance.icon && this.roundaboutExit == clusterTurnGuidance.roundaboutExit && this.distanceMeters == clusterTurnGuidance.distanceMeters && kotlin.jvm.internal.Intrinsics.areEqual(this.road, clusterTurnGuidance.road) && kotlin.jvm.internal.Intrinsics.areEqual(this.arrivalEpochSeconds, clusterTurnGuidance.arrivalEpochSeconds) && kotlin.jvm.internal.Intrinsics.areEqual(this.remainingSeconds, clusterTurnGuidance.remainingSeconds) && kotlin.jvm.internal.Intrinsics.areEqual(this.remainingMeters, clusterTurnGuidance.remainingMeters);
    }

    public int hashCode() {
        int iHashCode = ((((((java.lang.Integer.hashCode(this.icon) * 31) + java.lang.Integer.hashCode(this.roundaboutExit)) * 31) + java.lang.Integer.hashCode(this.distanceMeters)) * 31) + this.road.hashCode()) * 31;
        java.lang.Long l = this.arrivalEpochSeconds;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        java.lang.Long l2 = this.remainingSeconds;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        java.lang.Long l3 = this.remainingMeters;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "ClusterTurnGuidance(icon=" + this.icon + ", roundaboutExit=" + this.roundaboutExit + ", distanceMeters=" + this.distanceMeters + ", road=" + this.road + ", arrivalEpochSeconds=" + this.arrivalEpochSeconds + ", remainingSeconds=" + this.remainingSeconds + ", remainingMeters=" + this.remainingMeters + ")";
    }

    public ClusterTurnGuidance(int i, int i2, int i3, java.lang.String str, java.lang.Long l, java.lang.Long l2, java.lang.Long l3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "road");
        this.icon = i;
        this.roundaboutExit = i2;
        this.distanceMeters = i3;
        this.road = str;
        this.arrivalEpochSeconds = l;
        this.remainingSeconds = l2;
        this.remainingMeters = l3;
    }

    public /* synthetic */ ClusterTurnGuidance(int i, int i2, int i3, java.lang.String str, java.lang.Long l, java.lang.Long l2, java.lang.Long l3, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, str, (i4 & 16) != 0 ? null : l, (i4 & 32) != 0 ? null : l2, (i4 & 64) != 0 ? null : l3);
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getRoundaboutExit() {
        return this.roundaboutExit;
    }

    public final int getDistanceMeters() {
        return this.distanceMeters;
    }

    public final java.lang.String getRoad() {
        return this.road;
    }

    public final java.lang.Long fpFetchArrivalEpochSeconds() {
        return this.arrivalEpochSeconds;
    }

    public final java.lang.Long getRemainingSeconds() {
        return this.remainingSeconds;
    }

    public final java.lang.Long getRemainingMeters() {
        return this.remainingMeters;
    }

    /* JADX INFO: compiled from: ClusterTurnGuidance.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "from", "Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", "frame", "Lcom/shilapi/xcertplay/hud/NavigationManeuverFrame;", "from$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.hud.ClusterTurnGuidance from$shared(com.shilapi.xcertplay.hud.NavigationManeuverFrame frame) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(frame, "frame");
            return new com.shilapi.xcertplay.hud.ClusterTurnGuidance(frame.getIcon(), frame.getRoundaboutExit(), frame.getDistanceMeters(), frame.getRoad(), null, null, null, 112, null);
        }
    }
}
