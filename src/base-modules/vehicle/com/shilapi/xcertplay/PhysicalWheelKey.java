package com.shilapi.xcertplay;

import kotlin.Metadata;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/PhysicalWheelKey;", "", "device", "", "code", "scan", "<init>", "(III)V", "getDevice", "()I", "getCode", "getScan", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
final /* data */ class PhysicalWheelKey {
    private final int code;
    private final int device;
    private final int scan;

    public static /* synthetic */ PhysicalWheelKey copy$default(PhysicalWheelKey physicalWheelKey, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = physicalWheelKey.device;
        }
        if ((i4 & 2) != 0) {
            i2 = physicalWheelKey.code;
        }
        if ((i4 & 4) != 0) {
            i3 = physicalWheelKey.scan;
        }
        return physicalWheelKey.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDevice() {
        return this.device;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getScan() {
        return this.scan;
    }

    public final PhysicalWheelKey copy(int device, int code, int scan) {
        return new PhysicalWheelKey(device, code, scan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhysicalWheelKey)) {
            return false;
        }
        PhysicalWheelKey physicalWheelKey = (PhysicalWheelKey) other;
        return this.device == physicalWheelKey.device && this.code == physicalWheelKey.code && this.scan == physicalWheelKey.scan;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.device) * 31) + Integer.hashCode(this.code)) * 31) + Integer.hashCode(this.scan);
    }

    public String toString() {
        return "PhysicalWheelKey(device=" + this.device + ", code=" + this.code + ", scan=" + this.scan + ")";
    }

    public PhysicalWheelKey(int i, int i2, int i3) {
        this.device = i;
        this.code = i2;
        this.scan = i3;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getDevice() {
        return this.device;
    }

    public final int getScan() {
        return this.scan;
    }
}
