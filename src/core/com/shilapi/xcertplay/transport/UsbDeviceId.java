package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Ch341DeviceMatcher.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbDeviceId;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "vendorId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "productId", "<init>", "(II)V", "getVendorId", "()I", "getProductId", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UsbDeviceId {
    private final int productId;
    private final int vendorId;

    public static /* synthetic */ com.shilapi.xcertplay.transport.UsbDeviceId copy$default(com.shilapi.xcertplay.transport.UsbDeviceId usbDeviceId, int i, int i2, int i3, java.lang.Object obj) {
        if ((i3 & 1) != 0) {
            i = usbDeviceId.vendorId;
        }
        if ((i3 & 2) != 0) {
            i2 = usbDeviceId.productId;
        }
        return usbDeviceId.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVendorId() {
        return this.vendorId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getProductId() {
        return this.productId;
    }

    public final com.shilapi.xcertplay.transport.UsbDeviceId copy(int vendorId, int productId) {
        return new com.shilapi.xcertplay.transport.UsbDeviceId(vendorId, productId);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.transport.UsbDeviceId)) {
            return false;
        }
        com.shilapi.xcertplay.transport.UsbDeviceId usbDeviceId = (com.shilapi.xcertplay.transport.UsbDeviceId) other;
        return this.vendorId == usbDeviceId.vendorId && this.productId == usbDeviceId.productId;
    }

    public int hashCode() {
        return (java.lang.Integer.hashCode(this.vendorId) * 31) + java.lang.Integer.hashCode(this.productId);
    }

    public java.lang.String toString() {
        return "UsbDeviceId(vendorId=" + this.vendorId + ", productId=" + this.productId + ")";
    }

    public UsbDeviceId(int i, int i2) {
        this.vendorId = i;
        this.productId = i2;
    }

    public final int getProductId() {
        return this.productId;
    }

    public final int getVendorId() {
        return this.vendorId;
    }
}
