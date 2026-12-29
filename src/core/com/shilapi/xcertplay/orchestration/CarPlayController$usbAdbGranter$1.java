package com.shilapi.xcertplay.orchestration;

/* JADX INFO: compiled from: CarPlayController.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class CarPlayController$usbAdbGranter$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<android.content.Context, android.hardware.usb.UsbDevice, com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result> {
    CarPlayController$usbAdbGranter$1(java.lang.Object obj) {
        super(2, obj, com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.class, "grant", "grant(Landroid/content/Context;Landroid/hardware/usb/UsbDevice;)Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Result;", 0);
    }

    public final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result invoke(android.content.Context context, android.hardware.usb.UsbDevice usbDevice) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "p0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "p1");
        return ((com.shilapi.xcertplay.transport.IphoneUsbAdbGrant) this.receiver).grant(context, usbDevice);
    }
}
