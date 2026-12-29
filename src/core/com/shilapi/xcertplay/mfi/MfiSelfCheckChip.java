package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiSelfCheck.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiSelfCheckChip;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address7Bit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceVersion", "protocolMajor", "Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult;", "<init>", "(IILcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult;)V", "getAddress7Bit", "()I", "getDeviceVersion", "getProtocolMajor", "()Lcom/shilapi/xcertplay/mfi/MfiProtocolMajorResult;", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MfiSelfCheckChip {
    private final int address7Bit;
    private final int deviceVersion;
    private final com.shilapi.xcertplay.mfi.MfiProtocolMajorResult protocolMajor;

    public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiSelfCheckChip copy$default(com.shilapi.xcertplay.mfi.MfiSelfCheckChip mfiSelfCheckChip, int i, int i2, com.shilapi.xcertplay.mfi.MfiProtocolMajorResult mfiProtocolMajorResult, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            i = mfiSelfCheckChip.address7Bit;
        }
        if ((i3 & 2) != 0) {
            i2 = mfiSelfCheckChip.deviceVersion;
        }
        if ((i3 & 4) != 0) {
            mfiProtocolMajorResult = mfiSelfCheckChip.protocolMajor;
        }
        return mfiSelfCheckChip.copy(i, i2, mfiProtocolMajorResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAddress7Bit() {
        return this.address7Bit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDeviceVersion() {
        return this.deviceVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final com.shilapi.xcertplay.mfi.MfiProtocolMajorResult getProtocolMajor() {
        return this.protocolMajor;
    }

    public final com.shilapi.xcertplay.mfi.MfiSelfCheckChip copy(int address7Bit, int deviceVersion, com.shilapi.xcertplay.mfi.MfiProtocolMajorResult protocolMajor) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(protocolMajor, "protocolMajor");
        return new com.shilapi.xcertplay.mfi.MfiSelfCheckChip(address7Bit, deviceVersion, protocolMajor);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.mfi.MfiSelfCheckChip)) {
            return false;
        }
        com.shilapi.xcertplay.mfi.MfiSelfCheckChip mfiSelfCheckChip = (com.shilapi.xcertplay.mfi.MfiSelfCheckChip) other;
        return this.address7Bit == mfiSelfCheckChip.address7Bit && this.deviceVersion == mfiSelfCheckChip.deviceVersion && kotlin.jvm.internal.Intrinsics.areEqual(this.protocolMajor, mfiSelfCheckChip.protocolMajor);
    }

    public int hashCode() {
        return (((java.lang.Integer.hashCode(this.address7Bit) * 31) + java.lang.Integer.hashCode(this.deviceVersion)) * 31) + this.protocolMajor.hashCode();
    }

    public java.lang.String toString() {
        return "MfiSelfCheckChip(address7Bit=" + this.address7Bit + ", deviceVersion=" + this.deviceVersion + ", protocolMajor=" + this.protocolMajor + ")";
    }

    public MfiSelfCheckChip(int i, int i2, com.shilapi.xcertplay.mfi.MfiProtocolMajorResult mfiProtocolMajorResult) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiProtocolMajorResult, "protocolMajor");
        this.address7Bit = i;
        this.deviceVersion = i2;
        this.protocolMajor = mfiProtocolMajorResult;
    }

    public final int fpFetchAddr7Bit() {
        return this.address7Bit;
    }

    public final int fpFetchNodeRev() {
        return this.deviceVersion;
    }

    public final com.shilapi.xcertplay.mfi.MfiProtocolMajorResult fpFetchProtocolMajor() {
        return this.protocolMajor;
    }
}
