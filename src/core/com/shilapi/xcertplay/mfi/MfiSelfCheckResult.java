package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiSelfCheck.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiSelfCheckResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "discovery", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryResult;", "chip", "Lcom/shilapi/xcertplay/mfi/MfiSelfCheckChip;", "<init>", "(Lcom/shilapi/xcertplay/mfi/MfiDiscoveryResult;Lcom/shilapi/xcertplay/mfi/MfiSelfCheckChip;)V", "getDiscovery", "()Lcom/shilapi/xcertplay/mfi/MfiDiscoveryResult;", "getChip", "()Lcom/shilapi/xcertplay/mfi/MfiSelfCheckChip;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MfiSelfCheckResult {
    private final com.shilapi.xcertplay.mfi.MfiSelfCheckChip chip;
    private final com.shilapi.xcertplay.mfi.MfiDiscoveryResult discovery;

    public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiSelfCheckResult copy$default(com.shilapi.xcertplay.mfi.MfiSelfCheckResult mfiSelfCheckResult, com.shilapi.xcertplay.mfi.MfiDiscoveryResult mfiDiscoveryResult, com.shilapi.xcertplay.mfi.MfiSelfCheckChip mfiSelfCheckChip, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            mfiDiscoveryResult = mfiSelfCheckResult.discovery;
        }
        if ((i & 2) != 0) {
            mfiSelfCheckChip = mfiSelfCheckResult.chip;
        }
        return mfiSelfCheckResult.copy(mfiDiscoveryResult, mfiSelfCheckChip);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.shilapi.xcertplay.mfi.MfiDiscoveryResult getDiscovery() {
        return this.discovery;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final com.shilapi.xcertplay.mfi.MfiSelfCheckChip getChip() {
        return this.chip;
    }

    public final com.shilapi.xcertplay.mfi.MfiSelfCheckResult copy(com.shilapi.xcertplay.mfi.MfiDiscoveryResult discovery, com.shilapi.xcertplay.mfi.MfiSelfCheckChip chip) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(discovery, "discovery");
        return new com.shilapi.xcertplay.mfi.MfiSelfCheckResult(discovery, chip);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.mfi.MfiSelfCheckResult)) {
            return false;
        }
        com.shilapi.xcertplay.mfi.MfiSelfCheckResult mfiSelfCheckResult = (com.shilapi.xcertplay.mfi.MfiSelfCheckResult) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.discovery, mfiSelfCheckResult.discovery) && kotlin.jvm.internal.Intrinsics.areEqual(this.chip, mfiSelfCheckResult.chip);
    }

    public int hashCode() {
        int iHashCode = this.discovery.hashCode() * 31;
        com.shilapi.xcertplay.mfi.MfiSelfCheckChip mfiSelfCheckChip = this.chip;
        return iHashCode + (mfiSelfCheckChip == null ? 0 : mfiSelfCheckChip.hashCode());
    }

    public java.lang.String toString() {
        return "MfiSelfCheckResult(discovery=" + this.discovery + ", chip=" + this.chip + ")";
    }

    public MfiSelfCheckResult(com.shilapi.xcertplay.mfi.MfiDiscoveryResult mfiDiscoveryResult, com.shilapi.xcertplay.mfi.MfiSelfCheckChip mfiSelfCheckChip) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiDiscoveryResult, "discovery");
        this.discovery = mfiDiscoveryResult;
        this.chip = mfiSelfCheckChip;
    }

    public final com.shilapi.xcertplay.mfi.MfiDiscoveryResult fpFetchDiscovery() {
        return this.discovery;
    }

    public final com.shilapi.xcertplay.mfi.MfiSelfCheckChip fpFetchChip() {
        return this.chip;
    }
}
