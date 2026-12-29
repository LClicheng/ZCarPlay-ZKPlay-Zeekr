package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: MfiDeviceScanner.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/mfi/MfiDiscoveredChip;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address7Bit", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeAddress8Bit", "readAddress8Bit", "deviceVersion", "<init>", "(IIII)V", "getAddress7Bit", "()I", "getWriteAddress8Bit", "getReadAddress8Bit", "getDeviceVersion", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MfiDiscoveredChip {
    private final int address7Bit;
    private final int deviceVersion;
    private final int readAddress8Bit;
    private final int writeAddress8Bit;

    public static /* synthetic */ com.shilapi.xcertplay.mfi.MfiDiscoveredChip copy$default(com.shilapi.xcertplay.mfi.MfiDiscoveredChip mfiDiscoveredChip, int i, int i2, int i3, int i4, int i5, java.lang.Object obj) {
        if ((i5 & 1) != 0) {
            i = mfiDiscoveredChip.address7Bit;
        }
        if ((i5 & 2) != 0) {
            i2 = mfiDiscoveredChip.writeAddress8Bit;
        }
        if ((i5 & 4) != 0) {
            i3 = mfiDiscoveredChip.readAddress8Bit;
        }
        if ((i5 & 8) != 0) {
            i4 = mfiDiscoveredChip.deviceVersion;
        }
        return mfiDiscoveredChip.copy(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAddress7Bit() {
        return this.address7Bit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWriteAddress8Bit() {
        return this.writeAddress8Bit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReadAddress8Bit() {
        return this.readAddress8Bit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDeviceVersion() {
        return this.deviceVersion;
    }

    public final com.shilapi.xcertplay.mfi.MfiDiscoveredChip copy(int address7Bit, int writeAddress8Bit, int readAddress8Bit, int deviceVersion) {
        return new com.shilapi.xcertplay.mfi.MfiDiscoveredChip(address7Bit, writeAddress8Bit, readAddress8Bit, deviceVersion);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.mfi.MfiDiscoveredChip)) {
            return false;
        }
        com.shilapi.xcertplay.mfi.MfiDiscoveredChip mfiDiscoveredChip = (com.shilapi.xcertplay.mfi.MfiDiscoveredChip) other;
        return this.address7Bit == mfiDiscoveredChip.address7Bit && this.writeAddress8Bit == mfiDiscoveredChip.writeAddress8Bit && this.readAddress8Bit == mfiDiscoveredChip.readAddress8Bit && this.deviceVersion == mfiDiscoveredChip.deviceVersion;
    }

    public int hashCode() {
        return (((((java.lang.Integer.hashCode(this.address7Bit) * 31) + java.lang.Integer.hashCode(this.writeAddress8Bit)) * 31) + java.lang.Integer.hashCode(this.readAddress8Bit)) * 31) + java.lang.Integer.hashCode(this.deviceVersion);
    }

    public java.lang.String toString() {
        return "MfiDiscoveredChip(address7Bit=" + this.address7Bit + ", writeAddress8Bit=" + this.writeAddress8Bit + ", readAddress8Bit=" + this.readAddress8Bit + ", deviceVersion=" + this.deviceVersion + ")";
    }

    public MfiDiscoveredChip(int i, int i2, int i3, int i4) {
        this.address7Bit = i;
        this.writeAddress8Bit = i2;
        this.readAddress8Bit = i3;
        this.deviceVersion = i4;
    }

    public final int fpFetchAddr7Bit() {
        return this.address7Bit;
    }

    public final int fpFetchEmitAddr8Bit() {
        return this.writeAddress8Bit;
    }

    public final int fpFetchScanAddr8Bit() {
        return this.readAddress8Bit;
    }

    public final int fpFetchNodeRev() {
        return this.deviceVersion;
    }
}
