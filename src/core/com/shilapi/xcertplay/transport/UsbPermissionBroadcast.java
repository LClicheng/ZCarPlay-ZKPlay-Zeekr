package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: UsbPermissionBroadcast.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/transport/UsbPermissionBroadcast;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "senderPermission", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "register", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "receiver", "Landroid/content/BroadcastReceiver;", "filter", "Landroid/content/IntentFilter;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbPermissionBroadcast {
    public static final com.shilapi.xcertplay.transport.UsbPermissionBroadcast INSTANCE = new com.shilapi.xcertplay.transport.UsbPermissionBroadcast();

    private UsbPermissionBroadcast() {
    }

    public final java.lang.String fpSenderGrant(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageName() + ".USB_PERMISSION_RESULT";
    }

    public final void register(android.content.Context context, android.content.BroadcastReceiver receiver, android.content.IntentFilter filter) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(receiver, "receiver");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(filter, "filter");
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(receiver, filter, 4);
        } else {
            context.registerReceiver(receiver, filter, fpSenderGrant(context), null);
        }
    }
}
