package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: IphoneUsbHost.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"describeUsbEndpoint", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "endpoint", "Landroid/hardware/usb/UsbEndpoint;", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class IphoneUsbHostKt {
    public static final java.lang.String fpDescribeBusEndpoint(android.hardware.usb.UsbEndpoint usbEndpoint) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbEndpoint, "endpoint");
        java.lang.String string = java.lang.Integer.toString(usbEndpoint.getAddress(), kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "0x" + string + "(direction=" + usbEndpoint.getDirection() + ",type=" + usbEndpoint.getType() + ",maxPacket=" + usbEndpoint.getMaxPacketSize() + ")";
    }
}
