package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: IphoneUsbAdbGrant.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0002\u0010\fJ\u001b\u0010\r\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0002\u0010\u000fJY\u0010\u0010\u001a\u00020\b2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001b0\u001aH\u0000¢\u0006\u0002\b\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0003J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0003J5\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00012\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0002\u0010$J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/shilapi/xcertplay/transport/IphoneUsbGrantTool;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ROOT_UID", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SHELL_UID", "main", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "args", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([Ljava/lang/String;)V", "execute", "Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Result;", "([Ljava/lang/String;)Lcom/shilapi/xcertplay/transport/IphoneUsbAdbGrant$Result;", "persistDevicePermissionBestEffort", "serviceInterface", "Ljava/lang/Class;", "service", "device", "Landroid/hardware/usb/UsbDevice;", "packageName", "targetUid", "sdk", "userHandleForUid", "Lkotlin/Function1;", "Landroid/os/UserHandle;", "persistDevicePermissionBestEffort$shared", "systemContext", "Landroid/content/Context;", "usbService", "invoke", "method", "Ljava/lang/reflect/Method;", "target", "(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)V", "unwrap", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IphoneUsbGrantTool {
    public static final com.shilapi.xcertplay.transport.IphoneUsbGrantTool INSTANCE = new com.shilapi.xcertplay.transport.IphoneUsbGrantTool();
    private static final int ROOT_UID = 0;
    private static final int SHELL_UID = 2000;

    private IphoneUsbGrantTool() {
    }

    @kotlin.jvm.JvmStatic
    public static final void main(java.lang.String[] args) {
        com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result result;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.transport.IphoneUsbGrantTool$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws java.lang.InterruptedException {
                com.shilapi.xcertplay.transport.IphoneUsbGrantTool.main$lambda$0();
            }
        }, "diplay-usb-grant-deadline");
        thread.setDaemon(true);
        thread.start();
        try {
            result = INSTANCE.execute(args);
        } catch (java.lang.Throwable th) {
            result = new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(INSTANCE.unwrap(th) instanceof java.lang.SecurityException ? com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.DENIED : com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ERROR, 0, 0, 6, null);
        }
        java.lang.System.out.println((java.lang.Object) ("DIPLAY_USB_GRANT_V1|" + result.getCode() + "|" + result.fpFetchAttached() + "|" + result.fpFetchGranted()));
        java.lang.System.exit(0);
        throw new java.lang.RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void main$lambda$0() throws java.lang.InterruptedException {
        java.lang.Thread.sleep(com.shilapi.xcertplay.transport.BluetoothLinkCheck.SILENCE_MILLIS);
        java.lang.System.exit(2);
        throw new java.lang.RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result execute(java.lang.String[] args) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException, java.lang.reflect.InvocationTargetException {
        com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code code;
        int i;
        if (android.os.Process.myUid() != 2000 && android.os.Process.myUid() != 0) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.DENIED, 0, 0, 6, null);
        }
        int i2 = 0;
        if (!com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.supported$default(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.INSTANCE, 0, 1, null) || args.length != 4) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.UNSUPPORTED, 0, 0, 6, null);
        }
        java.lang.String str = args[0];
        if (!new kotlin.text.Regex("[a-zA-Z][a-zA-Z0-9_]*(?:\\.[a-zA-Z0-9_]+)+").matches(str)) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.DENIED, 0, 0, 6, null);
        }
        java.lang.Integer intOrNull = kotlin.text.StringsKt.toIntOrNull(args[1]);
        java.lang.Integer intOrNull2 = kotlin.text.StringsKt.toIntOrNull(args[2]);
        java.lang.Integer intOrNull3 = kotlin.text.StringsKt.toIntOrNull(args[3]);
        if (intOrNull == null || intOrNull.intValue() < 10000 || intOrNull2 == null || intOrNull2.intValue() != 1452 || intOrNull3 == null || (intOrNull3.intValue() != -1 && !new kotlin.ranges.IntRange(0, 65535).contains(intOrNull3.intValue()))) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.DENIED, 0, 0, 6, null);
        }
        android.content.Context contextFpSysContext = fpSysContext();
        if (!com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.INSTANCE.packageMatchesUid$shared(str, intOrNull.intValue(), contextFpSysContext.getPackageManager().getPackagesForUid(intOrNull.intValue()))) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.DENIED, 0, 0, 6, null);
        }
        android.hardware.usb.UsbManager usbManager = (android.hardware.usb.UsbManager) contextFpSysContext.getSystemService(android.hardware.usb.UsbManager.class);
        if (usbManager == null) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.UNSUPPORTED, 0, 0, 6, null);
        }
        java.util.Collection<android.hardware.usb.UsbDevice> collectionValues = usbManager.getDeviceList().values();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj : collectionValues) {
            android.hardware.usb.UsbDevice usbDevice = (android.hardware.usb.UsbDevice) obj;
            int vendorId = usbDevice.getVendorId();
            if (intOrNull2 != null && vendorId == intOrNull2.intValue()) {
                if (intOrNull3 == null || intOrNull3.intValue() != -1) {
                    int productId = usbDevice.getProductId();
                    if (intOrNull3 != null && productId == intOrNull3.intValue()) {
                    }
                }
                arrayList.add(obj);
            }
        }
        java.util.List<android.hardware.usb.UsbDevice> listTake = kotlin.collections.CollectionsKt.take(arrayList, 16);
        if (listTake.isEmpty()) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.NO_DEVICE, 0, 0, 6, null);
        }
        java.lang.Object objFpBusSvc = fpBusSvc();
        if (objFpBusSvc == null) {
            return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.UNSUPPORTED, 0, 0, 6, null);
        }
        java.lang.Class<?> cls = java.lang.Class.forName("android.hardware.usb.IUsbManager");
        java.lang.reflect.Method method = cls.getMethod("grantDevicePermission", android.hardware.usb.UsbDevice.class, java.lang.Integer.TYPE);
        boolean z = false;
        for (android.hardware.usb.UsbDevice usbDevice2 : listTake) {
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNull(method);
                invoke(method, objFpBusSvc, usbDevice2, intOrNull);
                kotlin.jvm.internal.Intrinsics.checkNotNull(cls);
                kotlin.jvm.internal.Intrinsics.checkNotNull(usbDevice2);
                i = i2;
                try {
                    persistDevicePermissionBestEffort$shared$default(this, cls, objFpBusSvc, usbDevice2, str, intOrNull.intValue(), 0, null, 96, null);
                    i2 = i + 1;
                } catch (java.lang.Throwable th) {
                    th = th;
                    i2 = i;
                    if (unwrap(th) instanceof java.lang.SecurityException) {
                        z = true;
                    }
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
                i = i2;
            }
        }
        int i3 = i2;
        if (i3 > 0) {
            code = com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.GRANTED;
        } else if (z) {
            code = com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.DENIED;
        } else {
            code = com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Code.ERROR;
        }
        return new com.shilapi.xcertplay.transport.IphoneUsbAdbGrant.Result(code, listTake.size(), i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void persistDevicePermissionBestEffort$shared$default(com.shilapi.xcertplay.transport.IphoneUsbGrantTool iphoneUsbGrantTool, java.lang.Class cls, java.lang.Object obj, android.hardware.usb.UsbDevice usbDevice, java.lang.String str, int i, int i2, kotlin.jvm.functions.Function1 function1, int i3, java.lang.Object obj2) {
        if ((i3 & 32) != 0) {
            i2 = android.os.Build.VERSION.SDK_INT;
        }
        iphoneUsbGrantTool.persistDevicePermissionBestEffort$shared(cls, obj, usbDevice, str, i, i2, (i3 & 64) != 0 ? com.shilapi.xcertplay.transport.IphoneUsbGrantTool$persistDevicePermissionBestEffort$1.INSTANCE : function1);
    }

    public final void persistDevicePermissionBestEffort$shared(java.lang.Class<?> serviceInterface, java.lang.Object service, android.hardware.usb.UsbDevice device, java.lang.String packageName, int targetUid, int sdk, kotlin.jvm.functions.Function1<? super java.lang.Integer, android.os.UserHandle> userHandleForUid) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(serviceInterface, "serviceInterface");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(service, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userHandleForUid, "userHandleForUid");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.transport.IphoneUsbGrantTool iphoneUsbGrantTool = this;
            obj = kotlin.Result.constructor-impl((android.os.UserHandle) userHandleForUid.invoke(java.lang.Integer.valueOf(targetUid)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        android.os.UserHandle userHandle = (android.os.UserHandle) obj;
        if (sdk >= 29 && userHandle != null) {
            try {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.transport.IphoneUsbGrantTool iphoneUsbGrantTool2 = this;
                java.lang.reflect.Method method = serviceInterface.getMethod("setDevicePersistentPermission", android.hardware.usb.UsbDevice.class, java.lang.Integer.TYPE, android.os.UserHandle.class, java.lang.Boolean.TYPE);
                kotlin.jvm.internal.Intrinsics.checkNotNull(method);
                invoke(method, service, device, java.lang.Integer.valueOf(targetUid), userHandle, true);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
        }
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.transport.IphoneUsbGrantTool iphoneUsbGrantTool3 = this;
            java.lang.reflect.Method method2 = serviceInterface.getMethod("setDevicePackage", android.hardware.usb.UsbDevice.class, java.lang.String.class, java.lang.Integer.TYPE);
            kotlin.jvm.internal.Intrinsics.checkNotNull(method2);
            invoke(method2, service, device, packageName, java.lang.Integer.valueOf(targetUid / 100000));
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
    }

    private final android.content.Context fpSysContext() throws java.lang.IllegalAccessException, java.lang.ClassNotFoundException, java.lang.reflect.InvocationTargetException {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.transport.IphoneUsbGrantTool iphoneUsbGrantTool = this;
            android.os.Looper.prepareMainLooper();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Class<?> cls = java.lang.Class.forName("android.app.ActivityThread");
        java.lang.Object objInvoke = cls.getMethod("getSystemContext", null).invoke(cls.getMethod("systemMain", null).invoke(null, null), null);
        kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.content.Context");
        return (android.content.Context) objInvoke;
    }

    private final java.lang.Object fpBusSvc() throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objInvoke = java.lang.Class.forName("android.os.ServiceManager").getMethod("getService", java.lang.String.class).invoke(null, "usb");
        android.os.IBinder iBinder = objInvoke instanceof android.os.IBinder ? (android.os.IBinder) objInvoke : null;
        if (iBinder == null) {
            return null;
        }
        return java.lang.Class.forName("android.hardware.usb.IUsbManager$Stub").getMethod("asInterface", android.os.IBinder.class).invoke(null, iBinder);
    }

    private final void invoke(java.lang.reflect.Method method, java.lang.Object target, java.lang.Object... args) throws java.lang.Throwable {
        try {
            method.invoke(target, java.util.Arrays.copyOf(args, args.length));
        } catch (java.lang.reflect.InvocationTargetException e) {
            throw e.getTargetException();
        }
    }

    private final java.lang.Throwable unwrap(java.lang.Throwable error) {
        if (!(error instanceof java.lang.reflect.InvocationTargetException)) {
            return error;
        }
        java.lang.reflect.InvocationTargetException invocationTargetException = (java.lang.reflect.InvocationTargetException) error;
        if (invocationTargetException.getTargetException() == null) {
            return error;
        }
        java.lang.Throwable targetException = invocationTargetException.getTargetException();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(targetException, "getTargetException(...)");
        return targetException;
    }
}
