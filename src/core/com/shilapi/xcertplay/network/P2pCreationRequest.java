package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: P2pStartupRecovery.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pCreationRequest;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mode", "Lcom/shilapi/xcertplay/network/P2pCreationMode;", "frequencyMHz", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/network/P2pCreationMode;Ljava/lang/Integer;)V", "getMode", "()Lcom/shilapi/xcertplay/network/P2pCreationMode;", "getFrequencyMHz", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/shilapi/xcertplay/network/P2pCreationMode;Ljava/lang/Integer;)Lcom/shilapi/xcertplay/network/P2pCreationRequest;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class P2pCreationRequest {
    private final java.lang.Integer frequencyMHz;
    private final com.shilapi.xcertplay.network.P2pCreationMode mode;

    public static /* synthetic */ com.shilapi.xcertplay.network.P2pCreationRequest copy$default(com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest, com.shilapi.xcertplay.network.P2pCreationMode p2pCreationMode, java.lang.Integer num, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            p2pCreationMode = p2pCreationRequest.mode;
        }
        if ((i & 2) != 0) {
            num = p2pCreationRequest.frequencyMHz;
        }
        return p2pCreationRequest.copy(p2pCreationMode, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.shilapi.xcertplay.network.P2pCreationMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.Integer getFrequencyMHz() {
        return this.frequencyMHz;
    }

    public final com.shilapi.xcertplay.network.P2pCreationRequest copy(com.shilapi.xcertplay.network.P2pCreationMode mode, java.lang.Integer frequencyMHz) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mode, "mode");
        return new com.shilapi.xcertplay.network.P2pCreationRequest(mode, frequencyMHz);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.network.P2pCreationRequest)) {
            return false;
        }
        com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest = (com.shilapi.xcertplay.network.P2pCreationRequest) other;
        return this.mode == p2pCreationRequest.mode && kotlin.jvm.internal.Intrinsics.areEqual(this.frequencyMHz, p2pCreationRequest.frequencyMHz);
    }

    public int hashCode() {
        int iHashCode = this.mode.hashCode() * 31;
        java.lang.Integer num = this.frequencyMHz;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public java.lang.String toString() {
        return "P2pCreationRequest(mode=" + this.mode + ", frequencyMHz=" + this.frequencyMHz + ")";
    }

    public P2pCreationRequest(com.shilapi.xcertplay.network.P2pCreationMode p2pCreationMode, java.lang.Integer num) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2pCreationMode, "mode");
        this.mode = p2pCreationMode;
        this.frequencyMHz = num;
    }

    public /* synthetic */ P2pCreationRequest(com.shilapi.xcertplay.network.P2pCreationMode p2pCreationMode, java.lang.Integer num, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(p2pCreationMode, (i & 2) != 0 ? null : num);
    }

    public final java.lang.Integer fpFetchFrequencyMHz() {
        return this.frequencyMHz;
    }

    public final com.shilapi.xcertplay.network.P2pCreationMode getMode() {
        return this.mode;
    }
}
