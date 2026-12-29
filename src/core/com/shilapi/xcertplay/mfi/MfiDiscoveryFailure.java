package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiDeviceScanner.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDiscoveryFailure;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address7Bit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", "<init>", "(ILcom/shilapi/xcertplay/mfi/MfiDiscoveryError;)V", "getAddress7Bit", "()I", "getError", "()Lcom/shilapi/xcertplay/mfi/MfiDiscoveryError;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MfiDiscoveryFailure {
    private final int address7Bit;
    private final com.shilapi.xcertplay.mfi.MfiDiscoveryError error;

    public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiDiscoveryFailure copy$default(com.shilapi.xcertplay.mfi.MfiDiscoveryFailure mfiDiscoveryFailure, int i, com.shilapi.xcertplay.mfi.MfiDiscoveryError mfiDiscoveryError, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = mfiDiscoveryFailure.address7Bit;
        }
        if ((i2 & 2) != 0) {
            mfiDiscoveryError = mfiDiscoveryFailure.error;
        }
        return mfiDiscoveryFailure.copy(i, mfiDiscoveryError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAddress7Bit() {
        return this.address7Bit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final com.shilapi.xcertplay.mfi.MfiDiscoveryError getError() {
        return this.error;
    }

    public final com.shilapi.xcertplay.mfi.MfiDiscoveryFailure copy(int address7Bit, com.shilapi.xcertplay.mfi.MfiDiscoveryError error) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        return new com.shilapi.xcertplay.mfi.MfiDiscoveryFailure(address7Bit, error);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.mfi.MfiDiscoveryFailure)) {
            return false;
        }
        com.shilapi.xcertplay.mfi.MfiDiscoveryFailure mfiDiscoveryFailure = (com.shilapi.xcertplay.mfi.MfiDiscoveryFailure) other;
        return this.address7Bit == mfiDiscoveryFailure.address7Bit && kotlin.jvm.internal.Intrinsics.areEqual(this.error, mfiDiscoveryFailure.error);
    }

    public int hashCode() {
        return (java.lang.Integer.hashCode(this.address7Bit) * 31) + this.error.hashCode();
    }

    public java.lang.String toString() {
        return "MfiDiscoveryFailure(address7Bit=" + this.address7Bit + ", error=" + this.error + ")";
    }

    public MfiDiscoveryFailure(int i, com.shilapi.xcertplay.mfi.MfiDiscoveryError mfiDiscoveryError) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiDiscoveryError, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        this.address7Bit = i;
        this.error = mfiDiscoveryError;
    }

    public final int fpFetchAddr7Bit() {
        return this.address7Bit;
    }

    public final com.shilapi.xcertplay.mfi.MfiDiscoveryError getError() {
        return this.error;
    }
}
