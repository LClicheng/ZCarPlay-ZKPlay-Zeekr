package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: NavigationOutputs.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J7\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/hud/NavigationOutputState;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "guidance", "Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", "song", "Lcom/shilapi/xcertplay/hud/ClusterSong;", "call", "Lcom/shilapi/xcertplay/hud/CarPlayCallCard;", "clusterMapVisible", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;Lcom/shilapi/xcertplay/hud/ClusterSong;Lcom/shilapi/xcertplay/hud/CarPlayCallCard;Z)V", "getGuidance", "()Lcom/shilapi/xcertplay/hud/ClusterTurnGuidance;", "getSong", "()Lcom/shilapi/xcertplay/hud/ClusterSong;", "getCall", "()Lcom/shilapi/xcertplay/hud/CarPlayCallCard;", "getClusterMapVisible", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NavigationOutputState {
    private final com.shilapi.xcertplay.hud.CarPlayCallCard call;
    private final boolean clusterMapVisible;
    private final com.shilapi.xcertplay.hud.ClusterTurnGuidance guidance;
    private final com.shilapi.xcertplay.hud.ClusterSong song;

    public static /* synthetic */ com.shilapi.xcertplay.hud.NavigationOutputState copy$default(com.shilapi.xcertplay.hud.NavigationOutputState navigationOutputState, com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance, com.shilapi.xcertplay.hud.ClusterSong clusterSong, com.shilapi.xcertplay.hud.CarPlayCallCard carPlayCallCard, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            clusterTurnGuidance = navigationOutputState.guidance;
        }
        if ((i & 2) != 0) {
            clusterSong = navigationOutputState.song;
        }
        if ((i & 4) != 0) {
            carPlayCallCard = navigationOutputState.call;
        }
        if ((i & 8) != 0) {
            z = navigationOutputState.clusterMapVisible;
        }
        return navigationOutputState.copy(clusterTurnGuidance, clusterSong, carPlayCallCard, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.shilapi.xcertplay.hud.ClusterTurnGuidance getGuidance() {
        return this.guidance;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final com.shilapi.xcertplay.hud.ClusterSong getSong() {
        return this.song;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final com.shilapi.xcertplay.hud.CarPlayCallCard getCall() {
        return this.call;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getClusterMapVisible() {
        return this.clusterMapVisible;
    }

    public final com.shilapi.xcertplay.hud.NavigationOutputState copy(com.shilapi.xcertplay.hud.ClusterTurnGuidance guidance, com.shilapi.xcertplay.hud.ClusterSong song, com.shilapi.xcertplay.hud.CarPlayCallCard call, boolean clusterMapVisible) {
        return new com.shilapi.xcertplay.hud.NavigationOutputState(guidance, song, call, clusterMapVisible);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.hud.NavigationOutputState)) {
            return false;
        }
        com.shilapi.xcertplay.hud.NavigationOutputState navigationOutputState = (com.shilapi.xcertplay.hud.NavigationOutputState) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.guidance, navigationOutputState.guidance) && kotlin.jvm.internal.Intrinsics.areEqual(this.song, navigationOutputState.song) && kotlin.jvm.internal.Intrinsics.areEqual(this.call, navigationOutputState.call) && this.clusterMapVisible == navigationOutputState.clusterMapVisible;
    }

    public int hashCode() {
        com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance = this.guidance;
        int iHashCode = (clusterTurnGuidance == null ? 0 : clusterTurnGuidance.hashCode()) * 31;
        com.shilapi.xcertplay.hud.ClusterSong clusterSong = this.song;
        int iHashCode2 = (iHashCode + (clusterSong == null ? 0 : clusterSong.hashCode())) * 31;
        com.shilapi.xcertplay.hud.CarPlayCallCard carPlayCallCard = this.call;
        return ((iHashCode2 + (carPlayCallCard != null ? carPlayCallCard.hashCode() : 0)) * 31) + java.lang.Boolean.hashCode(this.clusterMapVisible);
    }

    public java.lang.String toString() {
        return "NavigationOutputState(guidance=" + this.guidance + ", song=" + this.song + ", call=" + this.call + ", clusterMapVisible=" + this.clusterMapVisible + ")";
    }

    public NavigationOutputState(com.shilapi.xcertplay.hud.ClusterTurnGuidance clusterTurnGuidance, com.shilapi.xcertplay.hud.ClusterSong clusterSong, com.shilapi.xcertplay.hud.CarPlayCallCard carPlayCallCard, boolean z) {
        this.guidance = clusterTurnGuidance;
        this.song = clusterSong;
        this.call = carPlayCallCard;
        this.clusterMapVisible = z;
    }

    public final com.shilapi.xcertplay.hud.ClusterTurnGuidance fpFetchGuidance() {
        return this.guidance;
    }

    public final com.shilapi.xcertplay.hud.ClusterSong fpFetchSong() {
        return this.song;
    }

    public final com.shilapi.xcertplay.hud.CarPlayCallCard fpFetchCall() {
        return this.call;
    }

    public final boolean fpFetchDashAtlasVisible() {
        return this.clusterMapVisible;
    }
}
