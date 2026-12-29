package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: IphoneUsbHost.kt */
@kotlin.Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 F2\u00020\u0001:\u0005BCDEFB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0012J\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u0016J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u001d\u001a\u00020\u001eJ\u001a\u0010 \u001a\u00020!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\f0\u000bJ\u001a\u0010#\u001a\u00020!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u000bJ*\u0010%\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\f0\u000bJ*\u0010*\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\f0\u000bJ$\u0010,\u001a\u00020)2\u0006\u0010\u0019\u001a\u00020\u00132\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020)0\u000bH\u0002J\u0010\u0010/\u001a\u0002002\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J \u00101\u001a\u00020.2\u0006\u00102\u001a\u00020.2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u00103\u001a\u000204H\u0002J\u0017\u00105\u001a\u0004\u0018\u0001062\u0006\u00102\u001a\u00020.H\u0002¢\u0006\u0002\u00107J\u0010\u00108\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002J\b\u00109\u001a\u00020:H\u0002J.\u0010;\u001a\u00020!2\u0006\u0010<\u001a\u00020=2\b\b\u0002\u0010>\u001a\u00020\u00162\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u000e\u0010@\u001a\u0004\u0018\u00010\u0013*\u00020\u001eH\u0002J\u0018\u0010A\u001a\u00020\t2\u0006\u00102\u001a\u00020.2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0010*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "usbManager", "Landroid/hardware/usb/UsbManager;", "matcher", "Lcom/shilapi/xcertplay/transport/IphoneUsbMatcher;", "permissionAction", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onDiagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Landroid/hardware/usb/UsbManager;Lcom/shilapi/xcertplay/transport/IphoneUsbMatcher;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "appContext", "kotlin.jvm.PlatformType", "discover", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/hardware/usb/UsbDevice;", "listedDevices", "listsNonHubDevice", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "requestPermission", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest;", "device", "allowAdbFallback", "parsePermissionResult", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult;", "intent", "Landroid/content/Intent;", "parseAttachedDevice", "registerPermissionReceiver", "Ljava/io/Closeable;", "onResult", "registerAttachReceiver", "onAttached", "requestCarPlayReenumerationAsync", "executor", "Ljava/util/concurrent/Executor;", "callback", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$TransitionResult;", "openIap2UsbSessionAsync", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$Iap2SessionResult;", "runTransition", "operation", "Landroid/hardware/usb/UsbDeviceConnection;", "openIap2UsbSession", "Lcom/shilapi/xcertplay/transport/Iap2UsbSession;", "selectConfiguration", "connection", "configuration", "Landroid/hardware/usb/UsbConfiguration;", "activeConfiguration", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Landroid/hardware/usb/UsbDeviceConnection;)Ljava/lang/Integer;", "requireConfiguredDevice", "permissionPendingIntent", "Landroid/app/PendingIntent;", "registerReceiver", "filter", "Landroid/content/IntentFilter;", "guarded", "onReceive", "usbDevice", "modeRejectionDiagnostic", "PermissionRequest", "PermissionResult", "TransitionResult", "Iap2SessionResult", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IphoneUsbHost {
    private static final int CARPLAY_CONFIGURATION_INDEX = 4;
    private static final int CARPLAY_CONFIGURATION_REQUEST = 82;
    private static final int CONTROL_TRANSFER_TIMEOUT_MILLIS = 1000;
    private static final int GET_CONFIGURATION_REQUEST = 8;
    private static final int GET_USB_MODE_REQUEST = 69;
    private static final long PERMISSION_DEDUP_NANOS = 8000000000L;
    private static final int USB_MODE_RESPONSE_LENGTH = 4;
    private static final int USB_STANDARD_DEVICE_IN = 128;
    private static final int USB_VENDOR_DEVICE_IN = 192;
    private static final int VENDOR_RESPONSE_LENGTH = 1;
    private static long inFlightAtNanos;
    private static java.lang.String inFlightKey;
    private final android.content.Context appContext;
    private final com.shilapi.xcertplay.transport.IphoneUsbMatcher matcher;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> onDiagnostic;
    private final java.lang.String permissionAction;
    private final android.hardware.usb.UsbManager usbManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.transport.IphoneUsbHost.Companion INSTANCE = new com.shilapi.xcertplay.transport.IphoneUsbHost.Companion(null);
    private static final java.lang.Object inFlightPermissionLock = new java.lang.Object();

    /* JADX WARN: Multi-variable type inference failed */
    public IphoneUsbHost(android.content.Context context, android.hardware.usb.UsbManager usbManager, com.shilapi.xcertplay.transport.IphoneUsbMatcher iphoneUsbMatcher, java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbManager, "usbManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iphoneUsbMatcher, "matcher");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "permissionAction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onDiagnostic");
        this.usbManager = usbManager;
        this.matcher = iphoneUsbMatcher;
        this.permissionAction = str;
        this.onDiagnostic = function1;
        this.appContext = context.getApplicationContext();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ IphoneUsbHost(android.content.Context context, android.hardware.usb.UsbManager usbManager, com.shilapi.xcertplay.transport.IphoneUsbMatcher iphoneUsbMatcher, java.lang.String str, kotlin.jvm.functions.Function1 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            str = context.getPackageName() + ".IPHONE_USB_PERMISSION";
        }
        this(context, usbManager, iphoneUsbMatcher, str, (i & 16) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda6
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.IphoneUsbHost._init_$lambda$0((java.lang.String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: IphoneUsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "AlreadyGranted", "Requested", "AdbRequired", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest$AdbRequired;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest$AlreadyGranted;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest$Requested;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PermissionRequest {
        public /* synthetic */ PermissionRequest(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: IphoneUsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest$AlreadyGranted;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest;", "device", "Landroid/hardware/usb/UsbDevice;", "<init>", "(Landroid/hardware/usb/UsbDevice;)V", "getDevice", "()Landroid/hardware/usb/UsbDevice;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AlreadyGranted extends com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest {
            private final android.hardware.usb.UsbDevice device;

            public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AlreadyGranted copy$default(com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AlreadyGranted alreadyGranted, android.hardware.usb.UsbDevice usbDevice, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    usbDevice = alreadyGranted.device;
                }
                return alreadyGranted.copy(usbDevice);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AlreadyGranted copy(android.hardware.usb.UsbDevice device) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
                return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AlreadyGranted(device);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AlreadyGranted) && kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AlreadyGranted) other).device);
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

        /* JADX INFO: compiled from: IphoneUsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest$Requested;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest;", "device", "Landroid/hardware/usb/UsbDevice;", "afterMissingUiAdbFailure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/hardware/usb/UsbDevice;Z)V", "getDevice", "()Landroid/hardware/usb/UsbDevice;", "getAfterMissingUiAdbFailure", "()Z", "component1", "component2", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Requested extends com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest {
            private final boolean afterMissingUiAdbFailure;
            private final android.hardware.usb.UsbDevice device;

            public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested copy$default(com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested requested, android.hardware.usb.UsbDevice usbDevice, boolean z, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    usbDevice = requested.device;
                }
                if ((i & 2) != 0) {
                    z = requested.afterMissingUiAdbFailure;
                }
                return requested.copy(usbDevice, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getAfterMissingUiAdbFailure() {
                return this.afterMissingUiAdbFailure;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested copy(android.hardware.usb.UsbDevice device, boolean afterMissingUiAdbFailure) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
                return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested(device, afterMissingUiAdbFailure);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested)) {
                    return false;
                }
                com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested requested = (com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested) other;
                return kotlin.jvm.internal.Intrinsics.areEqual(this.device, requested.device) && this.afterMissingUiAdbFailure == requested.afterMissingUiAdbFailure;
            }

            public int hashCode() {
                return (this.device.hashCode() * 31) + java.lang.Boolean.hashCode(this.afterMissingUiAdbFailure);
            }

            public java.lang.String toString() {
                return "Requested(device=" + this.device + ", afterMissingUiAdbFailure=" + this.afterMissingUiAdbFailure + ")";
            }

            public /* synthetic */ Requested(android.hardware.usb.UsbDevice usbDevice, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this(usbDevice, (i & 2) != 0 ? false : z);
            }

            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            public final boolean fpFetchAfterMissingUiDbgFailure() {
                return this.afterMissingUiAdbFailure;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Requested(android.hardware.usb.UsbDevice usbDevice, boolean z) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "device");
                this.device = usbDevice;
                this.afterMissingUiAdbFailure = z;
            }
        }

        /* JADX INFO: compiled from: IphoneUsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest$AdbRequired;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionRequest;", "device", "Landroid/hardware/usb/UsbDevice;", "<init>", "(Landroid/hardware/usb/UsbDevice;)V", "getDevice", "()Landroid/hardware/usb/UsbDevice;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AdbRequired extends com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest {
            private final android.hardware.usb.UsbDevice device;

            public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AdbRequired copy$default(com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AdbRequired adbRequired, android.hardware.usb.UsbDevice usbDevice, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    usbDevice = adbRequired.device;
                }
                return adbRequired.copy(usbDevice);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AdbRequired copy(android.hardware.usb.UsbDevice device) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
                return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AdbRequired(device);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AdbRequired) && kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AdbRequired) other).device);
            }

            public int hashCode() {
                return this.device.hashCode();
            }

            public java.lang.String toString() {
                return "AdbRequired(device=" + this.device + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AdbRequired(android.hardware.usb.UsbDevice usbDevice) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "device");
                this.device = usbDevice;
            }

            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }
        }
    }

    /* JADX INFO: compiled from: IphoneUsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Granted", "Denied", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult$Denied;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult$Granted;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class PermissionResult {
        public /* synthetic */ PermissionResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: IphoneUsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult$Granted;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult;", "device", "Landroid/hardware/usb/UsbDevice;", "<init>", "(Landroid/hardware/usb/UsbDevice;)V", "getDevice", "()Landroid/hardware/usb/UsbDevice;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Granted extends com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult {
            private final android.hardware.usb.UsbDevice device;

            public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted copy$default(com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted granted, android.hardware.usb.UsbDevice usbDevice, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    usbDevice = granted.device;
                }
                return granted.copy(usbDevice);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted copy(android.hardware.usb.UsbDevice device) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
                return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted(device);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted) && kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted) other).device);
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

        /* JADX INFO: compiled from: IphoneUsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult$Denied;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$PermissionResult;", "device", "Landroid/hardware/usb/UsbDevice;", "<init>", "(Landroid/hardware/usb/UsbDevice;)V", "getDevice", "()Landroid/hardware/usb/UsbDevice;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Denied extends com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult {
            private final android.hardware.usb.UsbDevice device;

            public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Denied copy$default(com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Denied denied, android.hardware.usb.UsbDevice usbDevice, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    usbDevice = denied.device;
                }
                return denied.copy(usbDevice);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final android.hardware.usb.UsbDevice getDevice() {
                return this.device;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Denied copy(android.hardware.usb.UsbDevice device) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
                return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Denied(device);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Denied) && kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Denied) other).device);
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

    /* JADX INFO: compiled from: IphoneUsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$TransitionResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ReenumerationRequested", "Failed", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$TransitionResult$Failed;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$TransitionResult$ReenumerationRequested;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class TransitionResult {
        public /* synthetic */ TransitionResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TransitionResult() {
        }

        /* JADX INFO: compiled from: IphoneUsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$TransitionResult$ReenumerationRequested;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$TransitionResult;", "<init>", "()V", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ReenumerationRequested extends com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult {
            public static final com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.ReenumerationRequested INSTANCE = new com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.ReenumerationRequested();

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.ReenumerationRequested)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1955960499;
            }

            public java.lang.String toString() {
                return "ReenumerationRequested";
            }

            private ReenumerationRequested() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: IphoneUsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$TransitionResult$Failed;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$TransitionResult;", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Lcom/shilapi/xcertplay/transport/IphoneUsbException;", "<init>", "(Lcom/shilapi/xcertplay/transport/IphoneUsbException;)V", "getError", "()Lcom/shilapi/xcertplay/transport/IphoneUsbException;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failed extends com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult {
            private final com.shilapi.xcertplay.transport.IphoneUsbException error;

            public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed copy$default(com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed failed, com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    iphoneUsbException = failed.error;
                }
                return failed.copy(iphoneUsbException);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final com.shilapi.xcertplay.transport.IphoneUsbException getError() {
                return this.error;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed copy(com.shilapi.xcertplay.transport.IphoneUsbException error) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
                return new com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed(error);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed) && kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public java.lang.String toString() {
                return "Failed(error=" + this.error + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iphoneUsbException, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
                this.error = iphoneUsbException;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbException getError() {
                return this.error;
            }
        }
    }

    /* JADX INFO: compiled from: IphoneUsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$Iap2SessionResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Connected", "Failed", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$Iap2SessionResult$Connected;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$Iap2SessionResult$Failed;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Iap2SessionResult {
        public /* synthetic */ Iap2SessionResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: IphoneUsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$Iap2SessionResult$Connected;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$Iap2SessionResult;", "session", "Lcom/shilapi/xcertplay/transport/Iap2UsbSession;", "<init>", "(Lcom/shilapi/xcertplay/transport/Iap2UsbSession;)V", "getSession", "()Lcom/shilapi/xcertplay/transport/Iap2UsbSession;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Connected extends com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult {
            private final com.shilapi.xcertplay.transport.Iap2UsbSession session;

            public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected copy$default(com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected connected, com.shilapi.xcertplay.transport.Iap2UsbSession iap2UsbSession, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    iap2UsbSession = connected.session;
                }
                return connected.copy(iap2UsbSession);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final com.shilapi.xcertplay.transport.Iap2UsbSession getSession() {
                return this.session;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected copy(com.shilapi.xcertplay.transport.Iap2UsbSession session) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(session, "session");
                return new com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected(session);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected) && kotlin.jvm.internal.Intrinsics.areEqual(this.session, ((com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected) other).session);
            }

            public int hashCode() {
                return this.session.hashCode();
            }

            public java.lang.String toString() {
                return "Connected(session=" + this.session + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Connected(com.shilapi.xcertplay.transport.Iap2UsbSession iap2UsbSession) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2UsbSession, "session");
                this.session = iap2UsbSession;
            }

            public final com.shilapi.xcertplay.transport.Iap2UsbSession getSession() {
                return this.session;
            }
        }

        private Iap2SessionResult() {
        }

        /* JADX INFO: compiled from: IphoneUsbHost.kt */
        @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$Iap2SessionResult$Failed;", "Lcom/shilapi/xcertplay/transport/IphoneUsbHost$Iap2SessionResult;", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "Lcom/shilapi/xcertplay/transport/IphoneUsbException;", "<init>", "(Lcom/shilapi/xcertplay/transport/IphoneUsbException;)V", "getError", "()Lcom/shilapi/xcertplay/transport/IphoneUsbException;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failed extends com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult {
            private final com.shilapi.xcertplay.transport.IphoneUsbException error;

            public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed copy$default(com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed failed, com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    iphoneUsbException = failed.error;
                }
                return failed.copy(iphoneUsbException);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final com.shilapi.xcertplay.transport.IphoneUsbException getError() {
                return this.error;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed copy(com.shilapi.xcertplay.transport.IphoneUsbException error) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
                return new com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed(error);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed) && kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed) other).error);
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            public java.lang.String toString() {
                return "Failed(error=" + this.error + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(com.shilapi.xcertplay.transport.IphoneUsbException iphoneUsbException) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iphoneUsbException, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
                this.error = iphoneUsbException;
            }

            public final com.shilapi.xcertplay.transport.IphoneUsbException getError() {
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
        com.shilapi.xcertplay.transport.Ch341UsbHost.Companion companion = com.shilapi.xcertplay.transport.Ch341UsbHost.INSTANCE;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(collection, 10));
        java.util.Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(companion.describe((android.hardware.usb.UsbDevice) it.next()));
        }
        return kotlin.collections.CollectionsKt.sorted(arrayList);
    }

    public final boolean fpListsNonHubNode() {
        java.util.Collection<android.hardware.usb.UsbDevice> collectionValues = this.usbManager.getDeviceList().values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.Collection<android.hardware.usb.UsbDevice> collection = collectionValues;
        if (collection.isEmpty()) {
            return false;
        }
        for (android.hardware.usb.UsbDevice usbDevice : collection) {
            com.shilapi.xcertplay.transport.IphoneUsbHost.Companion companion = INSTANCE;
            int deviceClass = usbDevice.getDeviceClass();
            java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, usbDevice.getInterfaceCount());
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
            kotlin.collections.IntIterator it = iterableUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(java.lang.Integer.valueOf(usbDevice.getInterface(it.nextInt()).getInterfaceClass()));
            }
            if (!companion.isHub$shared(deviceClass, arrayList)) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest requestPermission$default(com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, android.hardware.usb.UsbDevice usbDevice, boolean z, int i, java.lang.Object obj) throws com.shilapi.xcertplay.transport.IphoneUsbException {
        if ((i & 2) != 0) {
            z = true;
        }
        return iphoneUsbHost.requestPermission(usbDevice, z);
    }

    public final com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest requestPermission(android.hardware.usb.UsbDevice device, boolean allowAdbFallback) throws com.shilapi.xcertplay.transport.IphoneUsbException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
        fpRequireConfiguredNode(device);
        if (this.usbManager.hasPermission(device)) {
            INSTANCE.clearInFlightPermission$shared(this.usbManager, device.getDeviceName());
            return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AlreadyGranted(device);
        }
        com.shilapi.xcertplay.transport.UsbPermissionActivityProbe usbPermissionActivityProbe = com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.INSTANCE;
        android.content.Context context = this.appContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
        com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.Result resultInspect = usbPermissionActivityProbe.inspect(context);
        if (resultInspect.getState() != com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State.UNKNOWN) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost = this;
                this.onDiagnostic.invoke(resultInspect.diagnostic());
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
        }
        if (resultInspect.getState() == com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State.UNAVAILABLE && allowAdbFallback && com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.supported$default(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.INSTANCE, 0, 1, null)) {
            return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.AdbRequired(device);
        }
        if (!INSTANCE.markPermissionInFlight$shared(this.usbManager, device.getDeviceName())) {
            this.onDiagnostic.invoke("USB permission dialog already open for current device; awaiting user response");
        } else {
            this.usbManager.requestPermission(device, fpGrantQueuedAct());
        }
        return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionRequest.Requested(device, resultInspect.getState() == com.shilapi.xcertplay.transport.UsbPermissionActivityProbe.State.UNAVAILABLE);
    }

    public final com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult fpDecodeGrantRes(android.content.Intent intent) {
        android.hardware.usb.UsbDevice usbDeviceFpBusNode;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(intent.getAction(), this.permissionAction) || (usbDeviceFpBusNode = fpBusNode(intent)) == null || !this.matcher.matches(usbDeviceFpBusNode.getVendorId(), usbDeviceFpBusNode.getProductId())) {
            return null;
        }
        INSTANCE.clearInFlightPermission$shared(this.usbManager, usbDeviceFpBusNode.getDeviceName());
        if (intent.getBooleanExtra("permission", false)) {
            return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Granted(usbDeviceFpBusNode);
        }
        return new com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult.Denied(usbDeviceFpBusNode);
    }

    public final android.hardware.usb.UsbDevice fpDecodeAttachedNode(android.content.Intent intent) {
        android.hardware.usb.UsbDevice usbDeviceFpBusNode;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (kotlin.jvm.internal.Intrinsics.areEqual(intent.getAction(), "android.hardware.usb.action.USB_DEVICE_ATTACHED") && (usbDeviceFpBusNode = fpBusNode(intent)) != null && this.matcher.matches(usbDeviceFpBusNode.getVendorId(), usbDeviceFpBusNode.getProductId())) {
            return usbDeviceFpBusNode;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit registerPermissionReceiver$lambda$6(com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, kotlin.jvm.functions.Function1 function1, android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult permissionResultFpDecodeGrantRes = iphoneUsbHost.fpDecodeGrantRes(intent);
        if (permissionResultFpDecodeGrantRes != null) {
            function1.invoke(permissionResultFpDecodeGrantRes);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final java.io.Closeable fpEnrollGrantReceiver(final kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.IphoneUsbHost.PermissionResult, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onResult");
        return registerReceiver(new android.content.IntentFilter(this.permissionAction), true, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.IphoneUsbHost.registerPermissionReceiver$lambda$6(this.f$0, function1, (android.content.Intent) obj);
            }
        });
    }

    public final java.io.Closeable fpEnrollMountReceiver(final kotlin.jvm.functions.Function1<? super android.hardware.usb.UsbDevice, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onAttached");
        return registerReceiver$default(this, new android.content.IntentFilter("android.hardware.usb.action.USB_DEVICE_ATTACHED"), false, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda10
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.IphoneUsbHost.registerAttachReceiver$lambda$7(this.f$0, function1, (android.content.Intent) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit registerAttachReceiver$lambda$7(com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, kotlin.jvm.functions.Function1 function1, android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, com.shilapi.xcertplay.AppLocale.ITALIAN);
        android.hardware.usb.UsbDevice usbDeviceFpDecodeAttachedNode = iphoneUsbHost.fpDecodeAttachedNode(intent);
        if (usbDeviceFpDecodeAttachedNode != null) {
            function1.invoke(usbDeviceFpDecodeAttachedNode);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void fpReqAutoStreamReenumerationAsync(final android.hardware.usb.UsbDevice usbDevice, java.util.concurrent.Executor executor, final kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "device");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "callback");
        executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.transport.IphoneUsbHost.requestCarPlayReenumerationAsync$lambda$10(function1, this, usbDevice);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestCarPlayReenumerationAsync$lambda$10(kotlin.jvm.functions.Function1 function1, final com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, final android.hardware.usb.UsbDevice usbDevice) {
        function1.invoke(iphoneUsbHost.fpOpRunTransition(usbDevice, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda9
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.transport.IphoneUsbHost.requestCarPlayReenumerationAsync$lambda$10$lambda$9(this.f$0, usbDevice, (android.hardware.usb.UsbDeviceConnection) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult requestCarPlayReenumerationAsync$lambda$10$lambda$9(com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, android.hardware.usb.UsbDevice usbDevice, android.hardware.usb.UsbDeviceConnection usbDeviceConnection) throws com.shilapi.xcertplay.transport.IphoneUsbException.Protocol {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDeviceConnection, "connection");
        int iControlTransfer = usbDeviceConnection.controlTransfer(192, 82, 0, 4, new byte[1], 1, 1000);
        if (iControlTransfer != 1) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                iphoneUsbHost.onDiagnostic.invoke(iphoneUsbHost.fpProfileRejectionDiag(usbDeviceConnection, usbDevice));
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("CarPlay configuration request transferred " + iControlTransfer + " of 1 bytes");
        }
        return com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.ReenumerationRequested.INSTANCE;
    }

    public final void fpEnterIap2BusSessAsync(final android.hardware.usb.UsbDevice usbDevice, java.util.concurrent.Executor executor, final kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbDevice, "device");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(executor, "executor");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "callback");
        executor.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.transport.IphoneUsbHost.openIap2UsbSessionAsync$lambda$11(this.f$0, usbDevice, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openIap2UsbSessionAsync$lambda$11(com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, android.hardware.usb.UsbDevice usbDevice, kotlin.jvm.functions.Function1 function1) {
        com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed failed;
        try {
            failed = new com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected(iphoneUsbHost.fpEnterIap2BusSess(usbDevice));
        } catch (com.shilapi.xcertplay.transport.IphoneUsbException e) {
            failed = new com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed(e);
        } catch (java.lang.SecurityException e2) {
            failed = new com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed(new com.shilapi.xcertplay.transport.IphoneUsbException.PermissionDenied("USB permission was denied", e2));
        } catch (java.lang.RuntimeException e3) {
            failed = new com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Failed(new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("iPhone USBMUX operation failed", e3));
        }
        try {
            function1.invoke(failed);
        } catch (java.lang.Throwable th) {
            if (failed instanceof com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected) {
                try {
                    ((com.shilapi.xcertplay.transport.IphoneUsbHost.Iap2SessionResult.Connected) failed).getSession().close();
                } catch (java.lang.Throwable th2) {
                    kotlin.ExceptionsKt.addSuppressed(th, th2);
                }
            }
            throw th;
        }
    }

    private final com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult fpOpRunTransition(android.hardware.usb.UsbDevice usbDevice, kotlin.jvm.functions.Function1<? super android.hardware.usb.UsbDeviceConnection, ? extends com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult> function1) {
        try {
            fpRequireConfiguredNode(usbDevice);
            if (!this.usbManager.hasPermission(usbDevice)) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.PermissionDenied("USB permission has not been granted", null, 2, null);
            }
            android.hardware.usb.UsbDeviceConnection usbDeviceConnectionOpenDevice = this.usbManager.openDevice(usbDevice);
            if (usbDeviceConnectionOpenDevice == null) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("UsbManager could not open the iPhone", null, 2, null);
            }
            try {
                return (com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult) function1.invoke(usbDeviceConnectionOpenDevice);
            } finally {
                usbDeviceConnectionOpenDevice.close();
            }
        } catch (com.shilapi.xcertplay.transport.IphoneUsbException e) {
            return new com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed(e);
        } catch (java.lang.SecurityException e2) {
            return new com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed(new com.shilapi.xcertplay.transport.IphoneUsbException.PermissionDenied("USB permission was denied", e2));
        } catch (java.lang.RuntimeException e3) {
            return new com.shilapi.xcertplay.transport.IphoneUsbHost.TransitionResult.Failed(new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("iPhone USB operation failed", e3));
        }
    }

    private final com.shilapi.xcertplay.transport.Iap2UsbSession fpEnterIap2BusSess(android.hardware.usb.UsbDevice usbDevice) throws java.lang.Throwable {
        android.hardware.usb.UsbInterface usbInterface;
        fpRequireConfiguredNode(usbDevice);
        if (!this.usbManager.hasPermission(usbDevice)) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.PermissionDenied("USB permission has not been granted", null, 2, null);
        }
        android.hardware.usb.UsbDeviceConnection usbDeviceConnectionOpenDevice = this.usbManager.openDevice(usbDevice);
        if (usbDeviceConnectionOpenDevice == null) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("UsbManager could not open the iPhone", null, 2, null);
        }
        try {
            android.hardware.usb.UsbConfiguration usbConfigurationFind = com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration.INSTANCE.find(usbDevice);
            if (usbConfigurationFind == null) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("Re-enumerated iPhone exposes no USBMUX CarPlay configuration");
            }
            usbDeviceConnectionOpenDevice = fpSelectSpec(usbDeviceConnectionOpenDevice, usbDevice, usbConfigurationFind);
            android.hardware.usb.UsbInterface usbInterfaceFpBusMuxInterface = com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration.INSTANCE.fpBusMuxInterface(usbConfigurationFind);
            if (usbInterfaceFpBusMuxInterface == null) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("CarPlay configuration exposes no USBMUX interface");
            }
            kotlin.Pair<android.hardware.usb.UsbEndpoint, android.hardware.usb.UsbEndpoint> pairFpBusMuxEndpoints = com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration.INSTANCE.fpBusMuxEndpoints(usbInterfaceFpBusMuxInterface);
            if (pairFpBusMuxEndpoints == null) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.Protocol("USBMUX interface exposes no bulk endpoint pair");
            }
            com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "usbmux config=" + usbConfigurationFind.getId() + " iface=" + usbInterfaceFpBusMuxInterface.getId() + " alt=" + usbInterfaceFpBusMuxInterface.getAlternateSetting() + " class=" + usbInterfaceFpBusMuxInterface.getInterfaceClass() + "/" + usbInterfaceFpBusMuxInterface.getInterfaceSubclass() + "/" + usbInterfaceFpBusMuxInterface.getInterfaceProtocol() + " endpoints=" + usbInterfaceFpBusMuxInterface.getEndpointCount() + " out=" + com.shilapi.xcertplay.transport.IphoneUsbHostKt.fpDescribeBusEndpoint((android.hardware.usb.UsbEndpoint) pairFpBusMuxEndpoints.getFirst()) + " in=" + com.shilapi.xcertplay.transport.IphoneUsbHostKt.fpDescribeBusEndpoint((android.hardware.usb.UsbEndpoint) pairFpBusMuxEndpoints.getSecond()));
            if (!usbDeviceConnectionOpenDevice.claimInterface(usbInterfaceFpBusMuxInterface, true)) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Android could not claim USBMUX interface 1", null, 2, null);
            }
            try {
                return new com.shilapi.xcertplay.transport.Iap2UsbSession(usbDeviceConnectionOpenDevice, (android.hardware.usb.UsbEndpoint) pairFpBusMuxEndpoints.getFirst(), (android.hardware.usb.UsbEndpoint) pairFpBusMuxEndpoints.getSecond(), this.onDiagnostic);
            } catch (java.lang.Throwable th) {
                th = th;
                usbInterface = usbInterfaceFpBusMuxInterface;
                if (usbInterface != null) {
                    usbDeviceConnectionOpenDevice.releaseInterface(usbInterface);
                }
                usbDeviceConnectionOpenDevice.close();
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
            usbInterface = null;
        }
    }

    private final android.hardware.usb.UsbDeviceConnection fpSelectSpec(android.hardware.usb.UsbDeviceConnection usbDeviceConnection, final android.hardware.usb.UsbDevice usbDevice, final android.hardware.usb.UsbConfiguration usbConfiguration) {
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, usbDevice.getConfigurationCount());
        java.util.ArrayList<android.hardware.usb.UsbConfiguration> arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(usbDevice.getConfiguration(it.nextInt()));
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        for (android.hardware.usb.UsbConfiguration usbConfiguration2 : arrayList) {
            java.lang.Iterable iterableUntil2 = kotlin.ranges.RangesKt.until(0, usbConfiguration2.getInterfaceCount());
            java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil2, 10));
            kotlin.collections.IntIterator it2 = iterableUntil2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(usbConfiguration2.getInterface(it2.nextInt()));
            }
            kotlin.collections.CollectionsKt.addAll(arrayList2, arrayList3);
        }
        java.util.ArrayList arrayList4 = arrayList2;
        final java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList4, 10)), 16));
        for (java.lang.Object obj : arrayList4) {
            linkedHashMap.put(java.lang.Integer.valueOf(((android.hardware.usb.UsbInterface) obj).getId()), obj);
        }
        final kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        objectRef.element = usbDeviceConnection;
        try {
            com.shilapi.xcertplay.transport.UsbConfigurationSelection.Outcome outcomeSelect = com.shilapi.xcertplay.transport.UsbConfigurationSelection.INSTANCE.select(usbConfiguration.getId(), kotlin.collections.CollectionsKt.toList(linkedHashMap.keySet()), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.IphoneUsbHost.selectConfiguration$lambda$16(objectRef, usbConfiguration));
                }
            }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.transport.IphoneUsbHost.selectConfiguration$lambda$17(this.f$0, objectRef);
                }
            }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.transport.IphoneUsbHost.selectConfiguration$lambda$18(objectRef, linkedHashMap, ((java.lang.Integer) obj2).intValue()));
                }
            }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda3
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.transport.IphoneUsbHost.selectConfiguration$lambda$19(objectRef, this, usbDevice);
                }
            });
            if (outcomeSelect == null) {
                return (android.hardware.usb.UsbDeviceConnection) objectRef.element;
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost = this;
                this.onDiagnostic.invoke(outcomeSelect.diagnostic());
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (outcomeSelect.fpFetchWrongSpec()) {
                throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("Android could not switch the iPhone to USB configuration " + usbConfiguration.getId() + " (still " + outcomeSelect.fpFetchAfter() + "); a head-unit driver may hold it", null, 2, null);
            }
            if (!outcomeSelect.getSelected()) {
                com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "setConfiguration " + usbConfiguration.getId() + " reported failure; claiming anyway");
            }
            return (android.hardware.usb.UsbDeviceConnection) objectRef.element;
        } catch (java.lang.Throwable th2) {
            if (objectRef.element != usbDeviceConnection) {
                ((android.hardware.usb.UsbDeviceConnection) objectRef.element).close();
                throw th2;
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean selectConfiguration$lambda$16(kotlin.jvm.internal.Ref.ObjectRef objectRef, android.hardware.usb.UsbConfiguration usbConfiguration) {
        return ((android.hardware.usb.UsbDeviceConnection) objectRef.element).setConfiguration(usbConfiguration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Integer selectConfiguration$lambda$17(com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, kotlin.jvm.internal.Ref.ObjectRef objectRef) {
        return iphoneUsbHost.activeConfiguration((android.hardware.usb.UsbDeviceConnection) objectRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean selectConfiguration$lambda$18(kotlin.jvm.internal.Ref.ObjectRef objectRef, java.util.Map map, int i) {
        return ((android.hardware.usb.UsbDeviceConnection) objectRef.element).claimInterface((android.hardware.usb.UsbInterface) kotlin.collections.MapsKt.getValue(map, java.lang.Integer.valueOf(i)), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit selectConfiguration$lambda$19(kotlin.jvm.internal.Ref.ObjectRef objectRef, com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, android.hardware.usb.UsbDevice usbDevice) throws com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable {
        ((android.hardware.usb.UsbDeviceConnection) objectRef.element).close();
        android.hardware.usb.UsbDeviceConnection usbDeviceConnectionOpenDevice = iphoneUsbHost.usbManager.openDevice(usbDevice);
        if (usbDeviceConnectionOpenDevice == null) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("UsbManager could not reopen the iPhone", null, 2, null);
        }
        objectRef.element = usbDeviceConnectionOpenDevice;
        return kotlin.Unit.INSTANCE;
    }

    private final java.lang.Integer activeConfiguration(android.hardware.usb.UsbDeviceConnection connection) {
        byte[] bArr = new byte[1];
        if (connection.controlTransfer(128, 8, 0, 0, bArr, 1, 1000) == 1) {
            return java.lang.Integer.valueOf(bArr[0] & 255);
        }
        return null;
    }

    private final void fpRequireConfiguredNode(android.hardware.usb.UsbDevice usbDevice) throws com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable {
        if (!this.matcher.matches(usbDevice.getVendorId(), usbDevice.getProductId())) {
            throw new com.shilapi.xcertplay.transport.IphoneUsbException.DeviceUnavailable("USB device is not a configured iPhone identity", null, 2, null);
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

    static /* synthetic */ java.io.Closeable registerReceiver$default(com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, android.content.IntentFilter intentFilter, boolean z, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return iphoneUsbHost.registerReceiver(intentFilter, z, function1);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.shilapi.xcertplay.transport.IphoneUsbHost$registerReceiver$receiver$1] */
    private final java.io.Closeable registerReceiver(android.content.IntentFilter filter, boolean guarded, final kotlin.jvm.functions.Function1<? super android.content.Intent, kotlin.Unit> onReceive) {
        final ?? r0 = new android.content.BroadcastReceiver() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$registerReceiver$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(android.content.Context context, android.content.Intent intent) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
                onReceive.invoke(intent);
            }
        };
        if (guarded) {
            com.shilapi.xcertplay.transport.UsbPermissionBroadcast usbPermissionBroadcast = com.shilapi.xcertplay.transport.UsbPermissionBroadcast.INSTANCE;
            android.content.Context context = this.appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "appContext");
            usbPermissionBroadcast.register(context, (android.content.BroadcastReceiver) r0, filter);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        } else if (android.os.Build.VERSION.SDK_INT >= 33) {
            this.appContext.registerReceiver((android.content.BroadcastReceiver) r0, filter, 4);
        } else {
            this.appContext.registerReceiver((android.content.BroadcastReceiver) r0, filter);
        }
        final java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(true);
        return new java.io.Closeable() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$$ExternalSyntheticLambda8
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                com.shilapi.xcertplay.transport.IphoneUsbHost.registerReceiver$lambda$21(atomicBoolean, this, r0);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerReceiver$lambda$21(java.util.concurrent.atomic.AtomicBoolean atomicBoolean, com.shilapi.xcertplay.transport.IphoneUsbHost iphoneUsbHost, com.shilapi.xcertplay.transport.IphoneUsbHost$registerReceiver$receiver$1 iphoneUsbHost$registerReceiver$receiver$1) {
        if (atomicBoolean.compareAndSet(true, false)) {
            iphoneUsbHost.appContext.unregisterReceiver(iphoneUsbHost$registerReceiver$receiver$1);
        }
    }

    private final android.hardware.usb.UsbDevice fpBusNode(android.content.Intent intent) {
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            return (android.hardware.usb.UsbDevice) intent.getParcelableExtra("device", android.hardware.usb.UsbDevice.class);
        }
        return (android.hardware.usb.UsbDevice) intent.getParcelableExtra("device");
    }

    private final java.lang.String fpProfileRejectionDiag(android.hardware.usb.UsbDeviceConnection usbDeviceConnection, android.hardware.usb.UsbDevice usbDevice) {
        byte[] bArr = new byte[4];
        int iControlTransfer = usbDeviceConnection.controlTransfer(192, GET_USB_MODE_REQUEST, 0, 0, bArr, 4, 1000);
        com.shilapi.xcertplay.transport.IphoneUsbHost.Companion companion = INSTANCE;
        java.lang.String version = usbDevice.getVersion();
        java.lang.Iterable iterableUntil = kotlin.ranges.RangesKt.until(0, usbDevice.getConfigurationCount());
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
        kotlin.collections.IntIterator it = iterableUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(usbDevice.getConfiguration(it.nextInt()));
        }
        java.util.ArrayList<android.hardware.usb.UsbConfiguration> arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (android.hardware.usb.UsbConfiguration usbConfiguration : arrayList2) {
            int id = usbConfiguration.getId();
            com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration iphoneCarPlayConfiguration = com.shilapi.xcertplay.transport.IphoneCarPlayConfiguration.INSTANCE;
            kotlin.jvm.internal.Intrinsics.checkNotNull(usbConfiguration);
            arrayList3.add(id + "[" + iphoneCarPlayConfiguration.describe(usbConfiguration) + "]");
        }
        return companion.usbModeDiagnostic$shared(iControlTransfer, bArr, version, arrayList3);
    }

    /* JADX INFO: compiled from: IphoneUsbHost.kt */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0002J\u001f\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0002\b\u001aJ%\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0000¢\u0006\u0002\b\u001dJ5\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u00122\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00120$H\u0000¢\u0006\u0002\b%J#\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050$H\u0000¢\u0006\u0002\b)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbHost$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "USB_VENDOR_DEVICE_IN", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "USB_STANDARD_DEVICE_IN", "GET_CONFIGURATION_REQUEST", "GET_USB_MODE_REQUEST", "USB_MODE_RESPONSE_LENGTH", "CARPLAY_CONFIGURATION_REQUEST", "CARPLAY_CONFIGURATION_INDEX", "VENDOR_RESPONSE_LENGTH", "CONTROL_TRANSFER_TIMEOUT_MILLIS", "PERMISSION_DEDUP_NANOS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "inFlightPermissionLock", "inFlightKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "inFlightAtNanos", "permissionKey", "usbManager", "Landroid/hardware/usb/UsbManager;", "deviceName", "markPermissionInFlight", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "markPermissionInFlight$shared", "clearInFlightPermission", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clearInFlightPermission$shared", "usbModeDiagnostic", "read", "mode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "deviceVersion", "configurations", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "usbModeDiagnostic$shared", "isHub", "deviceClass", "interfaceClasses", "isHub$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final java.lang.String fpGrantTok(android.hardware.usb.UsbManager usbManager, java.lang.String str) {
            return java.lang.System.identityHashCode(usbManager) + ":" + str;
        }

        public final boolean markPermissionInFlight$shared(android.hardware.usb.UsbManager usbManager, java.lang.String deviceName) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(usbManager, "usbManager");
            java.lang.String str = deviceName;
            if (str == null || str.length() == 0) {
                return true;
            }
            java.lang.String strFpGrantTok = fpGrantTok(usbManager, deviceName);
            long jNanoTime = java.lang.System.nanoTime();
            synchronized (com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightPermissionLock) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightKey, strFpGrantTok)) {
                    long j = jNanoTime - com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightAtNanos;
                    if (0 <= j && j < com.shilapi.xcertplay.transport.IphoneUsbHost.PERMISSION_DEDUP_NANOS) {
                        return false;
                    }
                }
                com.shilapi.xcertplay.transport.IphoneUsbHost.Companion companion = com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE;
                com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightKey = strFpGrantTok;
                com.shilapi.xcertplay.transport.IphoneUsbHost.Companion companion2 = com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE;
                com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightAtNanos = jNanoTime;
                return true;
            }
        }

        public static /* synthetic */ void clearInFlightPermission$shared$default(com.shilapi.xcertplay.transport.IphoneUsbHost.Companion companion, android.hardware.usb.UsbManager usbManager, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                usbManager = null;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            companion.clearInFlightPermission$shared(usbManager, str);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0049 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:6:0x000a, B:8:0x000f, B:11:0x0016, B:16:0x0022, B:19:0x002e, B:21:0x0034, B:24:0x0055, B:23:0x0049), top: B:29:0x000a }] */
        public final void clearInFlightPermission$shared(android.hardware.usb.UsbManager usbManager, java.lang.String deviceName) {
            java.lang.String strFpGrantTok;
            java.lang.String str;
            synchronized (com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightPermissionLock) {
                if (usbManager != null) {
                    try {
                        java.lang.String str2 = deviceName;
                        if (str2 == null || str2.length() == 0) {
                            strFpGrantTok = null;
                        } else {
                            strFpGrantTok = com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE.fpGrantTok(usbManager, deviceName);
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                } else {
                    strFpGrantTok = null;
                }
                if (strFpGrantTok == null || kotlin.jvm.internal.Intrinsics.areEqual(com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightKey, strFpGrantTok)) {
                    com.shilapi.xcertplay.transport.IphoneUsbHost.Companion companion = com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE;
                    com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightKey = null;
                    com.shilapi.xcertplay.transport.IphoneUsbHost.Companion companion2 = com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE;
                    com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightAtNanos = 0L;
                } else if (deviceName != null && (str = com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightKey) != null) {
                    if (kotlin.text.StringsKt.endsWith$default(str, ":" + deviceName, false, 2, (java.lang.Object) null)) {
                        com.shilapi.xcertplay.transport.IphoneUsbHost.Companion companion3 = com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE;
                        com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightKey = null;
                        com.shilapi.xcertplay.transport.IphoneUsbHost.Companion companion4 = com.shilapi.xcertplay.transport.IphoneUsbHost.INSTANCE;
                        com.shilapi.xcertplay.transport.IphoneUsbHost.inFlightAtNanos = 0L;
                    }
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.lang.CharSequence usbModeDiagnostic$lambda$2(byte b) {
            return java.lang.String.valueOf(b & 255);
        }

        public final java.lang.String usbModeDiagnostic$shared(int read, byte[] mode, java.lang.String deviceVersion, java.util.List<java.lang.String> configurations) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mode, "mode");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(configurations, "configurations");
            byte[] bArrCopyOf = java.util.Arrays.copyOf(mode, kotlin.ranges.RangesKt.coerceIn(read, 0, mode.length));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            java.lang.String strJoinToString$default = kotlin.collections.ArraysKt.joinToString$default(bArrCopyOf, ":", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.transport.IphoneUsbHost$Companion$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.transport.IphoneUsbHost.Companion.usbModeDiagnostic$lambda$2(((java.lang.Byte) obj).byteValue());
                }
            }, 30, (java.lang.Object) null);
            if (read != mode.length) {
                if (1 <= read && read < mode.length) {
                    strJoinToString$default = strJoinToString$default + " (short:" + read + ")";
                } else {
                    strJoinToString$default = "unreadable(" + read + ")";
                }
            }
            if (deviceVersion == null) {
                deviceVersion = "unknown";
            }
            return "CarPlay USB mode request rejected; current mode=" + strJoinToString$default + " usbVersion=" + deviceVersion + " configurations=" + configurations;
        }

        public final boolean isHub$shared(int deviceClass, java.util.List<java.lang.Integer> interfaceClasses) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(interfaceClasses, "interfaceClasses");
            if (deviceClass == 9) {
                return true;
            }
            if (interfaceClasses.isEmpty()) {
                return false;
            }
            java.util.List<java.lang.Integer> list = interfaceClasses;
            if ((list instanceof java.util.Collection) && list.isEmpty()) {
                return true;
            }
            java.util.Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((java.lang.Number) it.next()).intValue() != 9) {
                    return false;
                }
            }
            return true;
        }
    }
}
