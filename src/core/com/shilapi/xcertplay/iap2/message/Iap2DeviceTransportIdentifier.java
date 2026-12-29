package com.shilapi.xcertplay.iap2.message;

/* JADX INFO: compiled from: Iap2Messages.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/iap2/message/Iap2DeviceTransportIdentifier;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bluetoothMac", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "usbTransportIdentifier", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getBluetoothMac", "()Ljava/lang/String;", "getUsbTransportIdentifier", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Iap2DeviceTransportIdentifier {
    private final java.lang.String bluetoothMac;
    private final java.lang.String usbTransportIdentifier;

    public static /* synthetic */ com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier copy$default(com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier iap2DeviceTransportIdentifier, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = iap2DeviceTransportIdentifier.bluetoothMac;
        }
        if ((i & 2) != 0) {
            str2 = iap2DeviceTransportIdentifier.usbTransportIdentifier;
        }
        return iap2DeviceTransportIdentifier.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getBluetoothMac() {
        return this.bluetoothMac;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final java.lang.String getUsbTransportIdentifier() {
        return this.usbTransportIdentifier;
    }

    public final com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier copy(java.lang.String bluetoothMac, java.lang.String usbTransportIdentifier) {
        return new com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier(bluetoothMac, usbTransportIdentifier);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier)) {
            return false;
        }
        com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier iap2DeviceTransportIdentifier = (com.shilapi.xcertplay.iap2.message.Iap2DeviceTransportIdentifier) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.bluetoothMac, iap2DeviceTransportIdentifier.bluetoothMac) && kotlin.jvm.internal.Intrinsics.areEqual(this.usbTransportIdentifier, iap2DeviceTransportIdentifier.usbTransportIdentifier);
    }

    public int hashCode() {
        java.lang.String str = this.bluetoothMac;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        java.lang.String str2 = this.usbTransportIdentifier;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "Iap2DeviceTransportIdentifier(bluetoothMac=" + this.bluetoothMac + ", usbTransportIdentifier=" + this.usbTransportIdentifier + ")";
    }

    public Iap2DeviceTransportIdentifier(java.lang.String str, java.lang.String str2) {
        this.bluetoothMac = str;
        this.usbTransportIdentifier = str2;
    }

    public final java.lang.String fpFetchBtMac() {
        return this.bluetoothMac;
    }

    public final java.lang.String fpFetchBusLinkIdentifier() {
        return this.usbTransportIdentifier;
    }
}
