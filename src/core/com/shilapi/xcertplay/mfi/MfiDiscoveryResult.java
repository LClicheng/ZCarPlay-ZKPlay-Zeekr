package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiDeviceScanner.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDiscoveryResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "chip", "Lcom/shilapi/xcertplay/mfi/MfiDiscoveredChip;", "failures", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryFailure;", "interrupted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/mfi/MfiDiscoveredChip;Ljava/util/List;Z)V", "getChip", "()Lcom/shilapi/xcertplay/mfi/MfiDiscoveredChip;", "getFailures", "()Ljava/util/List;", "getInterrupted", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MfiDiscoveryResult {
    private final com.shilapi.xcertplay.mfi.MfiDiscoveredChip chip;
    private final java.util.List<com.shilapi.xcertplay.mfi.MfiDiscoveryFailure> failures;
    private final boolean interrupted;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiDiscoveryResult copy$default(com.shilapi.xcertplay.mfi.MfiDiscoveryResult mfiDiscoveryResult, com.shilapi.xcertplay.mfi.MfiDiscoveredChip mfiDiscoveredChip, java.util.List list, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            mfiDiscoveredChip = mfiDiscoveryResult.chip;
        }
        if ((i & 2) != 0) {
            list = mfiDiscoveryResult.failures;
        }
        if ((i & 4) != 0) {
            z = mfiDiscoveryResult.interrupted;
        }
        return mfiDiscoveryResult.copy(mfiDiscoveredChip, list, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.shilapi.xcertplay.mfi.MfiDiscoveredChip getChip() {
        return this.chip;
    }

    public final java.util.List<com.shilapi.xcertplay.mfi.MfiDiscoveryFailure> component2() {
        return this.failures;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getInterrupted() {
        return this.interrupted;
    }

    public final com.shilapi.xcertplay.mfi.MfiDiscoveryResult copy(com.shilapi.xcertplay.mfi.MfiDiscoveredChip chip, java.util.List<com.shilapi.xcertplay.mfi.MfiDiscoveryFailure> failures, boolean interrupted) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(failures, "failures");
        return new com.shilapi.xcertplay.mfi.MfiDiscoveryResult(chip, failures, interrupted);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.mfi.MfiDiscoveryResult)) {
            return false;
        }
        com.shilapi.xcertplay.mfi.MfiDiscoveryResult mfiDiscoveryResult = (com.shilapi.xcertplay.mfi.MfiDiscoveryResult) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.chip, mfiDiscoveryResult.chip) && kotlin.jvm.internal.Intrinsics.areEqual(this.failures, mfiDiscoveryResult.failures) && this.interrupted == mfiDiscoveryResult.interrupted;
    }

    public int hashCode() {
        com.shilapi.xcertplay.mfi.MfiDiscoveredChip mfiDiscoveredChip = this.chip;
        return ((((mfiDiscoveredChip == null ? 0 : mfiDiscoveredChip.hashCode()) * 31) + this.failures.hashCode()) * 31) + java.lang.Boolean.hashCode(this.interrupted);
    }

    public java.lang.String toString() {
        return "MfiDiscoveryResult(chip=" + this.chip + ", failures=" + this.failures + ", interrupted=" + this.interrupted + ")";
    }

    public MfiDiscoveryResult(com.shilapi.xcertplay.mfi.MfiDiscoveredChip mfiDiscoveredChip, java.util.List<com.shilapi.xcertplay.mfi.MfiDiscoveryFailure> list, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "failures");
        this.chip = mfiDiscoveredChip;
        this.failures = list;
        this.interrupted = z;
    }

    public /* synthetic */ MfiDiscoveryResult(com.shilapi.xcertplay.mfi.MfiDiscoveredChip mfiDiscoveredChip, java.util.List list, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(mfiDiscoveredChip, list, (i & 4) != 0 ? false : z);
    }

    public final com.shilapi.xcertplay.mfi.MfiDiscoveredChip fpFetchChip() {
        return this.chip;
    }

    public final java.util.List<com.shilapi.xcertplay.mfi.MfiDiscoveryFailure> getFailures() {
        return this.failures;
    }

    public final boolean fpFetchInterrupted() {
        return this.interrupted;
    }
}
