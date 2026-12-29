package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Ch341UsbHost.kt */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 /2\u00020\u0001:\u0005+,-./B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u000fJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u001a\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d0\u001cJ*\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u001d0\u001cJ\u0010\u0010#\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u000e\u0010(\u001a\u0004\u0018\u00010\u0010*\u00020\u0018H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "usbManager", "Landroid/hardware/usb/UsbManager;", "matcher", "Lcom/shilapi/xcertplay/transport/Ch341DeviceMatcher;", "permissionAction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Landroid/hardware/usb/UsbManager;Lcom/shilapi/xcertplay/transport/Ch341DeviceMatcher;Ljava/lang/String;)V", "appContext", "kotlin.jvm.PlatformType", "discover", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/hardware/usb/UsbDevice;", "listedDevices", "requestPermission", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionRequest;", "device", "parsePermissionResult", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult;", "intent", "Landroid/content/Intent;", "registerPermissionReceiver", "Ljava/io/Closeable;", "onResult", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "openAsync", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$OpenResult;", "open", "Lcom/shilapi/xcertplay/transport/Ch341UsbSession;", "requireConfiguredDevice", "permissionPendingIntent", "Landroid/app/PendingIntent;", "usbDevice", "findBulkEndpoints", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$BulkEndpoints;", "PermissionRequest", "PermissionResult", "OpenResult", "BulkEndpoints", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Ch341UsbHost {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.Ch341UsbHost.Companion INSTANCE = new com.shilapi.xcertplay.transport.Ch341UsbHost.Companion(null);
    private final android.content.Context appContext;
    private final com.shilapi.xcertplay.transport.Ch341DeviceMatcher matcher;
    private final java.lang.String permissionAction;
    private final android.hardware.usb.UsbManager usbManager;

    public Ch341UsbHost(android.content.Context context, android.hardware.usb.UsbManager usbManager, com.shilapi.xcertplay.transport.Ch341DeviceMatcher ch341DeviceMatcher, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbManager, "usbManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ch341DeviceMatcher, "matcher");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "permissionAction");
        this.usbManager = usbManager;
        this.matcher = ch341DeviceMatcher;
        this.permissionAction = str;
        this.appContext = context.getApplicationContext();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Ch341UsbHost(android.content.Context context, android.hardware.usb.UsbManager usbManager, com.shilapi.xcertplay.transport.Ch341DeviceMatcher ch341DeviceMatcher, java.lang.String str, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            str = context.getPackageName() + ".CH341_USB_PERMISSION";
        }
        this(context, usbManager, ch341DeviceMatcher, str);
    }

    /* JADX INFO: compiled from: Ch341UsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionRequest;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "AlreadyGranted", "Requested", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionRequest$AlreadyGranted;", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionRequest$Requested;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PermissionRequest {
        public /* synthetic */ PermissionRequest(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: Ch341UsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionRequest$AlreadyGranted;", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionRequest;", "device", "Landroid/hardware/usb/UsbDevice;", "<init>", "(Landroid/hardware/usb/UsbDevice;)V", "getDevice", "()Landroid/hardware/usb/UsbDevice;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AlreadyGranted extends com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest {
            private final android.hardware.usb.UsbDevice device;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.AlreadyGranted copy$default(com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.AlreadyGranted alreadyGranted, android.hardware.usb.UsbDevice usbDevice, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    usbDevice = alreadyGranted.device;
                }
                return alreadyGranted.copy(usbDevice);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            public final com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.AlreadyGranted copy(android.hardware.usb.UsbDevice device) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
                return new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.AlreadyGranted(device);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.AlreadyGranted) && kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.AlreadyGranted) other).device);
            }

            public int hashCode() {
                return this.device.hashCode();
            }

            public java.lang.String toString() {
                return "AlreadyGranted(device=" + this.device + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AlreadyGranted(android.hardware.usb.UsbDevice usbDevice) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "device");
                this.device = usbDevice;
            }

            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }
        }

        private PermissionRequest() {
        }

        /* JADX INFO: compiled from: Ch341UsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionRequest$Requested;", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionRequest;", "device", "Landroid/hardware/usb/UsbDevice;", "<init>", "(Landroid/hardware/usb/UsbDevice;)V", "getDevice", "()Landroid/hardware/usb/UsbDevice;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Requested extends com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest {
            private final android.hardware.usb.UsbDevice device;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.Requested copy$default(com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.Requested requested, android.hardware.usb.UsbDevice usbDevice, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    usbDevice = requested.device;
                }
                return requested.copy(usbDevice);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            public final com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.Requested copy(android.hardware.usb.UsbDevice device) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
                return new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.Requested(device);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.Requested) && kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.Requested) other).device);
            }

            public int hashCode() {
                return this.device.hashCode();
            }

            public java.lang.String toString() {
                return "Requested(device=" + this.device + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Requested(android.hardware.usb.UsbDevice usbDevice) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "device");
                this.device = usbDevice;
            }

            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }
        }
    }

    /* JADX INFO: compiled from: Ch341UsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Granted", "Denied", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult$Denied;", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult$Granted;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PermissionResult {
        public /* synthetic */ PermissionResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: Ch341UsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult$Granted;", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult;", "device", "Landroid/hardware/usb/UsbDevice;", "<init>", "(Landroid/hardware/usb/UsbDevice;)V", "getDevice", "()Landroid/hardware/usb/UsbDevice;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Granted extends com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult {
            private final android.hardware.usb.UsbDevice device;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted copy$default(com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted granted, android.hardware.usb.UsbDevice usbDevice, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    usbDevice = granted.device;
                }
                return granted.copy(usbDevice);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            public final com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted copy(android.hardware.usb.UsbDevice device) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
                return new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted(device);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted) && kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted) other).device);
            }

            public int hashCode() {
                return this.device.hashCode();
            }

            public java.lang.String toString() {
                return "Granted(device=" + this.device + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Granted(android.hardware.usb.UsbDevice usbDevice) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "device");
                this.device = usbDevice;
            }

            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }
        }

        private PermissionResult() {
        }

        /* JADX INFO: compiled from: Ch341UsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult$Denied;", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$PermissionResult;", "device", "Landroid/hardware/usb/UsbDevice;", "<init>", "(Landroid/hardware/usb/UsbDevice;)V", "getDevice", "()Landroid/hardware/usb/UsbDevice;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Denied extends com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult {
            private final android.hardware.usb.UsbDevice device;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Denied copy$default(com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Denied denied, android.hardware.usb.UsbDevice usbDevice, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    usbDevice = denied.device;
                }
                return denied.copy(usbDevice);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            public final com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Denied copy(android.hardware.usb.UsbDevice device) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
                return new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Denied(device);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Denied) && kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Denied) other).device);
            }

            public int hashCode() {
                return this.device.hashCode();
            }

            public java.lang.String toString() {
                return "Denied(device=" + this.device + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Denied(android.hardware.usb.UsbDevice usbDevice) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "device");
                this.device = usbDevice;
            }

            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }
        }
    }

    /* JADX INFO: compiled from: Ch341UsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$OpenResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Connected", "Failed", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$OpenResult$Connected;", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$OpenResult$Failed;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OpenResult {
        public /* synthetic */ OpenResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: Ch341UsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$OpenResult$Connected;", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$OpenResult;", "session", "Lcom/shilapi/xcertplay/transport/Ch341UsbSession;", "<init>", "(Lcom/shilapi/xcertplay/transport/Ch341UsbSession;)V", "getSession", "()Lcom/shilapi/xcertplay/transport/Ch341UsbSession;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Connected extends com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult {
            private final com.shilapi.xcertplay.transport.Ch341UsbSession session;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected copy$default(com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected connected, com.shilapi.xcertplay.transport.Ch341UsbSession ch341UsbSession, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    ch341UsbSession = connected.session;
                }
                return connected.copy(ch341UsbSession);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final com.shilapi.xcertplay.transport.Ch341UsbSession getSession() {
                return this.session;
            }

            public final com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected copy(com.shilapi.xcertplay.transport.Ch341UsbSession session) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                return new com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected(session);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected) && kotlin.jvm.internal.Intrinsics.areEqual(this.session, ((com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected) other).session);
            }

            public int hashCode() {
                return this.session.hashCode();
            }

            public java.lang.String toString() {
                return "Connected(session=" + this.session + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Connected(com.shilapi.xcertplay.transport.Ch341UsbSession ch341UsbSession) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ch341UsbSession, "session");
                this.session = ch341UsbSession;
            }

            public final com.shilapi.xcertplay.transport.Ch341UsbSession getSession() {
                return this.session;
            }
        }

        private OpenResult() {
        }

        /* JADX INFO: compiled from: Ch341UsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$OpenResult$Failed;", "Lcom/shilapi/xcertplay/transport/Ch341UsbHost$OpenResult;", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Lcom/shilapi/xcertplay/transport/I2cTransportException;", "<init>", "(Lcom/shilapi/xcertplay/transport/I2cTransportException;)V", "getError", "()Lcom/shilapi/xcertplay/transport/I2cTransportException;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failed extends com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult {
            private final com.shilapi.xcertplay.transport.I2cTransportException error;

            public static /* synthetic */ com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed copy$default(com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed failed, com.shilapi.xcertplay.transport.I2cTransportException i2cTransportException, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    i2cTransportException = failed.error;
                }
                return failed.copy(i2cTransportException);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final com.shilapi.xcertplay.transport.I2cTransportException getError() {
                return this.error;
            }

            public final com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed copy(com.shilapi.xcertplay.transport.I2cTransportException error) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
                return new com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed(error);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed) && kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public java.lang.String toString() {
                return "Failed(error=" + this.error + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(com.shilapi.xcertplay.transport.I2cTransportException i2cTransportException) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(i2cTransportException, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
                this.error = i2cTransportException;
            }

            public final com.shilapi.xcertplay.transport.I2cTransportException getError() {
                return this.error;
            }
        }
    }

    public final java.util.List<android.hardware.usb.UsbDevice> fpOpDiscover() {
        java.util.Collection<android.hardware.usb.UsbDevice> collectionValues = this.usbManager.getDeviceList().values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : collectionValues) {
            android.hardware.usb.UsbDevice usbDevice = (android.hardware.usb.UsbDevice) obj;
            if (this.matcher.matches(usbDevice.getVendorId(), usbDevice.getProductId())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final java.util.List<java.lang.String> fpOpListedDevices() {
        java.util.Collection<android.hardware.usb.UsbDevice> collectionValues = this.usbManager.getDeviceList().values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Collection<android.hardware.usb.UsbDevice> collection = collectionValues;
        com.shilapi.xcertplay.transport.Ch341UsbHost.Companion companion = INSTANCE;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(collection, 10));
        java.util.Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(companion.describe((android.hardware.usb.UsbDevice) it.next()));
        }
        return kotlin.collections.CollectionsKt.sorted(arrayList);
    }

    public final com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest requestPermission(android.hardware.usb.UsbDevice device) throws com.shilapi.xcertplay.transport.I2cTransportException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
        fpRequireConfiguredNode(device);
        if (this.usbManager.hasPermission(device)) {
            return new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.AlreadyGranted(device);
        }
        this.usbManager.requestPermission(device, fpGrantQueuedAct());
        return new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionRequest.Requested(device);
    }

    public final com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult fpDecodeGrantRes(android.content.Intent intent) {
        android.hardware.usb.UsbDevice usbDeviceFpBusNode;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(intent.getAction(), this.permissionAction) || (usbDeviceFpBusNode = fpBusNode(intent)) == null || !this.matcher.matches(usbDeviceFpBusNode.getVendorId(), usbDeviceFpBusNode.getProductId())) {
            return null;
        }
        if (intent.getBooleanExtra("permission", false)) {
            return new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Granted(usbDeviceFpBusNode);
        }
        return new com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult.Denied(usbDeviceFpBusNode);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.shilapi.xcertplay.transport.Ch341UsbHost$registerPermissionReceiver$receiver$1] */
    public final java.io.Closeable fpEnrollGrantReceiver(final kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onResult");
        final ?? r0 = new android.content.BroadcastReceiver() { // from class: com.shilapi.xcertplay.transport.Ch341UsbHost$registerPermissionReceiver$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(android.content.Context context, android.content.Intent intent) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
                com.shilapi.xcertplay.transport.Ch341UsbHost.PermissionResult permissionResultFpDecodeGrantRes = this.this$0.fpDecodeGrantRes(intent);
                if (permissionResultFpDecodeGrantRes != null) {
                    function1.invoke(permissionResultFpDecodeGrantRes);
                }
            }
        };
        android.content.IntentFilter intentFilter = new android.content.IntentFilter(this.permissionAction);
        com.shilapi.xcertplay.transport.UsbPermissionBroadcast usbPermissionBroadcast = com.shilapi.xcertplay.transport.UsbPermissionBroadcast.INSTANCE;
        android.content.Context context = this.appContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
        usbPermissionBroadcast.register(context, (android.content.BroadcastReceiver) r0, intentFilter);
        return new java.io.Closeable() { // from class: com.shilapi.xcertplay.transport.Ch341UsbHost$$ExternalSyntheticLambda1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                com.shilapi.xcertplay.transport.Ch341UsbHost.registerPermissionReceiver$lambda$1(this.f$0, r0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerPermissionReceiver$lambda$1(com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost, com.shilapi.xcertplay.transport.Ch341UsbHost$registerPermissionReceiver$receiver$1 ch341UsbHost$registerPermissionReceiver$receiver$1) {
        ch341UsbHost.appContext.unregisterReceiver(ch341UsbHost$registerPermissionReceiver$receiver$1);
    }

    public final void fpEnterAsync(final android.hardware.usb.UsbDevice usbDevice, java.util.concurrent.Executor executor, final kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "device");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "callback");
        executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.transport.Ch341UsbHost$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.transport.Ch341UsbHost.openAsync$lambda$2(function1, this, usbDevice);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAsync$lambda$2(kotlin.jvm.functions.Function1 function1, com.shilapi.xcertplay.transport.Ch341UsbHost ch341UsbHost, android.hardware.usb.UsbDevice usbDevice) {
        try {
            function1.invoke(new com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Connected(ch341UsbHost.open(usbDevice)));
        } catch (com.shilapi.xcertplay.transport.I2cTransportException e) {
            function1.invoke(new com.shilapi.xcertplay.transport.Ch341UsbHost.OpenResult.Failed(e));
        }
    }

    private final com.shilapi.xcertplay.transport.Ch341UsbSession open(android.hardware.usb.UsbDevice device) throws com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable, com.shilapi.xcertplay.transport.I2cTransportException.PermissionDenied {
        fpRequireConfiguredNode(device);
        if (!this.usbManager.hasPermission(device)) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.PermissionDenied("USB permission has not been granted");
        }
        com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints bulkEndpointsFpLookupBulkEndpoints = fpLookupBulkEndpoints(device);
        if (bulkEndpointsFpLookupBulkEndpoints == null) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("No USB interface has both bulk IN and OUT endpoints", null, 2, null);
        }
        android.hardware.usb.UsbDeviceConnection usbDeviceConnectionOpenDevice = this.usbManager.openDevice(device);
        if (usbDeviceConnectionOpenDevice == null) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("UsbManager could not open the CH341 device", null, 2, null);
        }
        if (!usbDeviceConnectionOpenDevice.claimInterface(bulkEndpointsFpLookupBulkEndpoints.fpFetchBusInterface(), true)) {
            usbDeviceConnectionOpenDevice.close();
            throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("Could not claim CH341 USB interface", null, 2, null);
        }
        return new com.shilapi.xcertplay.transport.Ch341UsbSession(usbDeviceConnectionOpenDevice, bulkEndpointsFpLookupBulkEndpoints.fpFetchBusInterface(), bulkEndpointsFpLookupBulkEndpoints.getInput(), bulkEndpointsFpLookupBulkEndpoints.getOutput());
    }

    private final void fpRequireConfiguredNode(android.hardware.usb.UsbDevice usbDevice) throws com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable {
        if (!this.matcher.matches(usbDevice.getVendorId(), usbDevice.getProductId())) {
            throw new com.shilapi.xcertplay.transport.I2cTransportException.DeviceUnavailable("USB device is not a configured CH341 identity", null, 2, null);
        }
    }

    private final android.app.PendingIntent fpGrantQueuedAct() {
        android.content.Intent intent = new android.content.Intent(this.permissionAction).setPackage(this.appContext.getPackageName());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(intent, "setPackage(...)");
        int flags = (android.os.Build.VERSION.SDK_INT >= 31 ? android.app.PendingIntent.FLAG_MUTABLE : 0) | android.app.PendingIntent.FLAG_UPDATE_CURRENT;
        android.app.PendingIntent broadcast = android.app.PendingIntent.getBroadcast(this.appContext, 0, intent, flags);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    private final android.hardware.usb.UsbDevice fpBusNode(android.content.Intent intent) {
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            return (android.hardware.usb.UsbDevice) intent.getParcelableExtra("device", android.hardware.usb.UsbDevice.class);
        }
        return (android.hardware.usb.UsbDevice) intent.getParcelableExtra("device");
    }

    private final com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints fpLookupBulkEndpoints(android.hardware.usb.UsbDevice usbDevice) {
        int interfaceCount = usbDevice.getInterfaceCount();
        int i = 0;
        while (true) {
            android.hardware.usb.UsbEndpoint usbEndpoint = null;
            if (i >= interfaceCount) {
                return null;
            }
            android.hardware.usb.UsbInterface usbInterface = usbDevice.getInterface(i);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(usbInterface, "getInterface(...)");
            int endpointCount = usbInterface.getEndpointCount();
            android.hardware.usb.UsbEndpoint usbEndpoint2 = null;
            for (int i2 = 0; i2 < endpointCount; i2++) {
                android.hardware.usb.UsbEndpoint endpoint = usbInterface.getEndpoint(i2);
                if (endpoint.getType() == 2) {
                    int direction = endpoint.getDirection();
                    if (direction != 0) {
                        if (direction == 128 && usbEndpoint == null) {
                            usbEndpoint = endpoint;
                        }
                    } else if (usbEndpoint2 == null) {
                        usbEndpoint2 = endpoint;
                    }
                }
            }
            if (usbEndpoint != null && usbEndpoint2 != null) {
                return new com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints(usbInterface, usbEndpoint, usbEndpoint2);
            }
            i++;
        }
    }

    /* JADX INFO: compiled from: Ch341UsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$BulkEndpoints;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "usbInterface", "Landroid/hardware/usb/UsbInterface;", "input", "Landroid/hardware/usb/UsbEndpoint;", "output", "<init>", "(Landroid/hardware/usb/UsbInterface;Landroid/hardware/usb/UsbEndpoint;Landroid/hardware/usb/UsbEndpoint;)V", "getUsbInterface", "()Landroid/hardware/usb/UsbInterface;", "getInput", "()Landroid/hardware/usb/UsbEndpoint;", "getOutput", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class BulkEndpoints {
        private final android.hardware.usb.UsbEndpoint input;
        private final android.hardware.usb.UsbEndpoint output;
        private final android.hardware.usb.UsbInterface usbInterface;

        public static /* synthetic */ com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints copy$default(com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints bulkEndpoints, android.hardware.usb.UsbInterface usbInterface, android.hardware.usb.UsbEndpoint usbEndpoint, android.hardware.usb.UsbEndpoint usbEndpoint2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                usbInterface = bulkEndpoints.usbInterface;
            }
            if ((i & 2) != 0) {
                usbEndpoint = bulkEndpoints.input;
            }
            if ((i & 4) != 0) {
                usbEndpoint2 = bulkEndpoints.output;
            }
            return bulkEndpoints.copy(usbInterface, usbEndpoint, usbEndpoint2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final android.hardware.usb.UsbInterface getUsbInterface() {
            return this.usbInterface;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final android.hardware.usb.UsbEndpoint getInput() {
            return this.input;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final android.hardware.usb.UsbEndpoint getOutput() {
            return this.output;
        }

        public final com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints copy(android.hardware.usb.UsbInterface usbInterface, android.hardware.usb.UsbEndpoint input, android.hardware.usb.UsbEndpoint output) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbInterface, "usbInterface");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
            return new com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints(usbInterface, input, output);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints)) {
                return false;
            }
            com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints bulkEndpoints = (com.shilapi.xcertplay.transport.Ch341UsbHost.BulkEndpoints) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.usbInterface, bulkEndpoints.usbInterface) && kotlin.jvm.internal.Intrinsics.areEqual(this.input, bulkEndpoints.input) && kotlin.jvm.internal.Intrinsics.areEqual(this.output, bulkEndpoints.output);
        }

        public int hashCode() {
            return (((this.usbInterface.hashCode() * 31) + this.input.hashCode()) * 31) + this.output.hashCode();
        }

        public java.lang.String toString() {
            return "BulkEndpoints(usbInterface=" + this.usbInterface + ", input=" + this.input + ", output=" + this.output + ")";
        }

        public BulkEndpoints(android.hardware.usb.UsbInterface usbInterface, android.hardware.usb.UsbEndpoint usbEndpoint, android.hardware.usb.UsbEndpoint usbEndpoint2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbInterface, "usbInterface");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbEndpoint, "input");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbEndpoint2, "output");
            this.usbInterface = usbInterface;
            this.input = usbEndpoint;
            this.output = usbEndpoint2;
        }

        public final android.hardware.usb.UsbInterface fpFetchBusInterface() {
            return this.usbInterface;
        }

        public final android.hardware.usb.UsbEndpoint getInput() {
            return this.input;
        }

        public final android.hardware.usb.UsbEndpoint getOutput() {
            return this.output;
        }
    }

    /* JADX INFO: compiled from: Ch341UsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341UsbHost$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "describe", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "device", "Landroid/hardware/usb/UsbDevice;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.lang.String describe(android.hardware.usb.UsbDevice device) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
            java.lang.String str = java.lang.String.format("%04x:%04x %s", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(device.getVendorId()), java.lang.Integer.valueOf(device.getProductId()), device.getDeviceName()}, 3));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }
}
