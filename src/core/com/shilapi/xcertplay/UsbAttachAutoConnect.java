package com.shilapi.xcertplay;

/* JADX INFO: compiled from: UsbAttachAutoConnect.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\rJ\u000e\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015J\u001d\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b\u001eJ\u0018\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!H\u0002J\r\u0010\"\u001a\u00020\u0013H\u0000¢\u0006\u0002\b#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/UsbAttachAutoConnect;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "FOREGROUND_ATTACH_DELAY_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "BACKGROUND_ATTACH_DELAY_MILLIS", "installed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "visibleDiPlay", "Ljava/lang/ref/WeakReference;", "Lcom/shilapi/xcertplay/DiPlayActivity;", "mainHandler", "Landroid/os/Handler;", "pendingLaunch", "Ljava/lang/Runnable;", "install", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "onDiPlayStarted", "activity", "onDiPlayStopped", "hasAttachedIphone", "onUsbBroadcast", "app", "intent", "Landroid/content/Intent;", "onUsbBroadcast$common", "launchWiredProjectionIfStillNeeded", "attachedDevice", "Landroid/hardware/usb/UsbDevice;", "resetForTest", "resetForTest$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UsbAttachAutoConnect {
    public static final long BACKGROUND_ATTACH_DELAY_MILLIS = 350;
    public static final long FOREGROUND_ATTACH_DELAY_MILLIS = 150;
    private static final java.lang.String TAG = "xcertplay-usb";
    private static boolean installed;
    private static java.lang.Runnable pendingLaunch;
    private static volatile java.lang.ref.WeakReference<com.shilapi.xcertplay.DiPlayActivity> visibleDiPlay;
    public static final com.shilapi.xcertplay.UsbAttachAutoConnect INSTANCE = new com.shilapi.xcertplay.UsbAttachAutoConnect();
    private static final android.os.Handler mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());

    private UsbAttachAutoConnect() {
    }

    public final synchronized void install(android.content.Context context) {
        java.lang.Object obj;
        android.content.Intent intentRegisterReceiver;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (installed) {
            return;
        }
        installed = true;
        final android.content.Context applicationContext = context.getApplicationContext();
        android.content.IntentFilter intentFilter = new android.content.IntentFilter("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        android.content.BroadcastReceiver broadcastReceiver = new android.content.BroadcastReceiver() { // from class: com.shilapi.xcertplay.UsbAttachAutoConnect$install$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(android.content.Context ctx, android.content.Intent intent) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ctx, "ctx");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
                com.shilapi.xcertplay.UsbAttachAutoConnect usbAttachAutoConnect = com.shilapi.xcertplay.UsbAttachAutoConnect.INSTANCE;
                android.content.Context context2 = applicationContext;
                kotlin.jvm.internal.Intrinsics.checkNotNull(context2);
                usbAttachAutoConnect.onUsbBroadcast$common(context2, intent);
            }
        };
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.UsbAttachAutoConnect usbAttachAutoConnect = this;
            if (android.os.Build.VERSION.SDK_INT >= 33) {
                intentRegisterReceiver = applicationContext.registerReceiver(broadcastReceiver, intentFilter, 2);
            } else {
                intentRegisterReceiver = applicationContext.registerReceiver(broadcastReceiver, intentFilter);
            }
            obj = kotlin.Result.constructor-impl(intentRegisterReceiver);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.shilapi.xcertplay.DiagnosticLog.w("xcertplay-usb", "Could not register USB attach auto-connect receiver: " + th2.getClass().getSimpleName());
        }
    }

    public final void fpOnDiStreamStarted(com.shilapi.xcertplay.DiPlayActivity diPlayActivity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diPlayActivity, "activity");
        visibleDiPlay = new java.lang.ref.WeakReference<>(diPlayActivity);
    }

    public final void fpOnDiStreamStopped(com.shilapi.xcertplay.DiPlayActivity diPlayActivity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diPlayActivity, "activity");
        java.lang.ref.WeakReference<com.shilapi.xcertplay.DiPlayActivity> weakReference = visibleDiPlay;
        if ((weakReference != null ? weakReference.get() : null) == diPlayActivity) {
            visibleDiPlay = null;
        }
    }

    public final boolean fpHoldsAttachedHandset(android.content.Context context) {
        android.hardware.usb.UsbManager usbManager;
        java.lang.Object obj;
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (!com.shilapi.xcertplay.DiPlayPreferences.INSTANCE.fpBaseConnProfile(context).getAllowsUsb() || (usbManager = (android.hardware.usb.UsbManager) context.getSystemService(android.hardware.usb.UsbManager.class)) == null) {
            return false;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.UsbAttachAutoConnect usbAttachAutoConnect = this;
            java.util.Collection<android.hardware.usb.UsbDevice> collectionValues = usbManager.getDeviceList().values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            java.util.Collection<android.hardware.usb.UsbDevice> collection = collectionValues;
            if (!(collection instanceof java.util.Collection) || !collection.isEmpty()) {
                java.util.Iterator<T> it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    if (((android.hardware.usb.UsbDevice) it.next()).getVendorId() == 1452) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    public final void onUsbBroadcast$common(final android.content.Context app, android.content.Intent intent) {
        final android.hardware.usb.UsbDevice usbDevice;
        com.shilapi.xcertplay.DiPlayActivity diPlayActivity;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (com.shilapi.xcertplay.DiPlayPreferences.INSTANCE.fpBaseConnProfile(app).getAllowsUsb() && kotlin.jvm.internal.Intrinsics.areEqual(intent.getAction(), "android.hardware.usb.action.USB_DEVICE_ATTACHED") && (usbDevice = (android.hardware.usb.UsbDevice) androidx.core.content.IntentCompat.getParcelableExtra(intent, "device", android.hardware.usb.UsbDevice.class)) != null && usbDevice.getVendorId() == 1452) {
            com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivityCurrent = com.shilapi.xcertplay.CarPlayScreen.INSTANCE.current();
            if (carPlayHostActivityCurrent == null || com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullRadioEnabled(app) || !com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE.fpHoldsSess()) {
                java.lang.Runnable runnable = pendingLaunch;
                if (runnable != null) {
                    mainHandler.removeCallbacks(runnable);
                }
                java.lang.ref.WeakReference<com.shilapi.xcertplay.DiPlayActivity> weakReference = visibleDiPlay;
                com.shilapi.xcertplay.DiPlayActivity diPlayActivity2 = null;
                if (weakReference != null && (diPlayActivity = weakReference.get()) != null && !diPlayActivity.isFinishing() && !diPlayActivity.isDestroyed()) {
                    diPlayActivity2 = diPlayActivity;
                }
                long j = (diPlayActivity2 == null && carPlayHostActivityCurrent == null) ? 350L : 150L;
                java.lang.Runnable runnable2 = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.UsbAttachAutoConnect$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.shilapi.xcertplay.UsbAttachAutoConnect.onUsbBroadcast$lambda$5(app, usbDevice);
                    }
                };
                pendingLaunch = runnable2;
                mainHandler.postDelayed(runnable2, j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onUsbBroadcast$lambda$5(android.content.Context context, android.hardware.usb.UsbDevice usbDevice) {
        com.shilapi.xcertplay.UsbAttachAutoConnect usbAttachAutoConnect = INSTANCE;
        pendingLaunch = null;
        usbAttachAutoConnect.fpLaunchCableProjectionIfStillNeeded(context, usbDevice);
    }

    private final void fpLaunchCableProjectionIfStillNeeded(android.content.Context context, android.hardware.usb.UsbDevice usbDevice) {
        java.lang.Object obj;
        java.lang.Object obj2;
        com.shilapi.xcertplay.DiPlayActivity diPlayActivity;
        if (fpHoldsAttachedHandset(context)) {
            androidx.activity.ComponentActivity componentActivityCurrent = com.shilapi.xcertplay.CarPlayScreen.INSTANCE.current();
            if (componentActivityCurrent != null) {
                if (com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullRadioEnabled(context) || !com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE.fpHoldsSess()) {
                    android.content.Intent intentAddFlags = com.shilapi.xcertplay.CarPlayScreen.INSTANCE.intent(context).setAction("android.hardware.usb.action.USB_DEVICE_ATTACHED").putExtra("device", usbDevice).addFlags(537001984);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
                    com.shilapi.xcertplay.OwnScreenStart.start$default(com.shilapi.xcertplay.OwnScreenStart.INSTANCE, (android.app.Activity) componentActivityCurrent, intentAddFlags, null, 4, null);
                    return;
                }
                return;
            }
            java.lang.ref.WeakReference<com.shilapi.xcertplay.DiPlayActivity> weakReference = visibleDiPlay;
            com.shilapi.xcertplay.DiPlayActivity diPlayActivity2 = null;
            if (weakReference != null && (diPlayActivity = weakReference.get()) != null && !diPlayActivity.isFinishing() && !diPlayActivity.isDestroyed()) {
                diPlayActivity2 = diPlayActivity;
            }
            if (diPlayActivity2 == null || diPlayActivity2.allowsUsbAutoConnectNow$common()) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.UsbAttachAutoConnect usbAttachAutoConnect = this;
                    com.shilapi.xcertplay.DiPlayBootstrap.INSTANCE.fpGuard(context, com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullMfiDest(context));
                    obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    return;
                }
                com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpStoreRadioEnabled(context, false);
                android.content.Intent intentAddFlags2 = com.shilapi.xcertplay.CarPlayScreen.INSTANCE.intent(context).setAction("android.hardware.usb.action.USB_DEVICE_ATTACHED").putExtra("device", usbDevice).addFlags(131072);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(intentAddFlags2, "addFlags(...)");
                if (diPlayActivity2 != null) {
                    com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "iPhone USB attached while ZCarPlay is open; starting wired CarPlay");
                    java.lang.Boolean.valueOf(com.shilapi.xcertplay.OwnScreenStart.start$default(com.shilapi.xcertplay.OwnScreenStart.INSTANCE, (android.app.Activity) diPlayActivity2, intentAddFlags2, null, 4, null));
                    return;
                }
                try {
                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.UsbAttachAutoConnect usbAttachAutoConnect2 = this;
                    com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "iPhone USB attached; starting wired CarPlay from background");
                    context.startActivity(intentAddFlags2.addFlags(268435456));
                    obj2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
                java.lang.Throwable th3 = kotlin.Result.exceptionOrNull-impl(obj2);
                if (th3 != null) {
                    com.shilapi.xcertplay.DiagnosticLog.i("xcertplay-usb", "Background USB auto-start deferred by OS: " + th3.getClass().getSimpleName());
                }
                kotlin.Result.box-impl(obj2);
            }
        }
    }

    public final void resetForTest$common() {
        java.lang.Runnable runnable = pendingLaunch;
        if (runnable != null) {
            mainHandler.removeCallbacks(runnable);
        }
        pendingLaunch = null;
        visibleDiPlay = null;
    }
}
