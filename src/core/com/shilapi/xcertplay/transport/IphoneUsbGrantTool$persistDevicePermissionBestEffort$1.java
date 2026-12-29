package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: IphoneUsbAdbGrant.kt */
@kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class IphoneUsbGrantTool$persistDevicePermissionBestEffort$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.Integer, android.os.UserHandle> {
    public static final com.shilapi.xcertplay.transport.IphoneUsbGrantTool$persistDevicePermissionBestEffort$1 INSTANCE = new com.shilapi.xcertplay.transport.IphoneUsbGrantTool$persistDevicePermissionBestEffort$1();

    IphoneUsbGrantTool$persistDevicePermissionBestEffort$1() {
        super(1, android.os.UserHandle.class, "getUserHandleForUid", "getUserHandleForUid(I)Landroid/os/UserHandle;", 0);
    }

    public final android.os.UserHandle invoke(int i) {
        return android.os.UserHandle.getUserHandleForUid(i);
    }

    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object obj) {
        return invoke(((java.lang.Number) obj).intValue());
    }
}
