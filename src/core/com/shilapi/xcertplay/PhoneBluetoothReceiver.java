package com.shilapi.xcertplay;

/* JADX INFO: compiled from: PhoneBluetoothReceiver.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/PhoneBluetoothReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhoneBluetoothReceiver extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.PhoneBluetoothReceiver.Companion INSTANCE = new com.shilapi.xcertplay.PhoneBluetoothReceiver.Companion(null);
    public static final java.lang.String EXTRA_AUTO_CONNECT = "com.shihab.diplay.AUTO_CONNECT_SELECTED_PHONE";
    private static final java.lang.String launchToken;

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        java.lang.String strFpHandsetAddr;
        android.bluetooth.BluetoothDevice bluetoothDevice;
        java.lang.Object obj;
        java.lang.Object obj2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        if (kotlin.jvm.internal.Intrinsics.areEqual(intent.getAction(), "android.bluetooth.device.action.ACL_CONNECTED") && com.shilapi.xcertplay.DiPlayPreferences.INSTANCE.fpBaseConnProfile(context).getAllowsWireless() && com.shilapi.xcertplay.DiPlayPreferences.INSTANCE.fpAttachOnHandsetBt(context) && !com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE.fpHoldsSess() && (strFpHandsetAddr = com.shilapi.xcertplay.DiPlayPreferences.INSTANCE.fpHandsetAddr(context)) != null) {
            if (android.os.Build.VERSION.SDK_INT < 31 || context.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0) {
                if (android.os.Build.VERSION.SDK_INT >= 33) {
                    bluetoothDevice = (android.bluetooth.BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", android.bluetooth.BluetoothDevice.class);
                } else {
                    bluetoothDevice = (android.bluetooth.BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                }
                if (bluetoothDevice == null) {
                    return;
                }
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.PhoneBluetoothReceiver phoneBluetoothReceiver = this;
                    obj = kotlin.Result.constructor-impl(bluetoothDevice.getAddress());
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                java.lang.String str = (java.lang.String) obj;
                if (str != null && kotlin.text.StringsKt.equals(str, strFpHandsetAddr, true)) {
                    android.content.SharedPreferences sharedPreferences = context.getSharedPreferences("diplay_phone_wake", 0);
                    long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                    long j = sharedPreferences.getLong("last_launch_elapsed", 0L);
                    if (!sharedPreferences.contains("last_launch_elapsed") || jElapsedRealtime < j || jElapsedRealtime - j >= 15000) {
                        sharedPreferences.edit().putLong("last_launch_elapsed", jElapsedRealtime).commit();
                        com.shilapi.xcertplay.PhoneWakeDiagnostics.record$default(com.shilapi.xcertplay.PhoneWakeDiagnostics.INSTANCE, context, "matched", null, 4, null);
                        android.content.Intent intent2 = new android.content.Intent(context, (java.lang.Class<?>) com.shilapi.xcertplay.DiPlayActivity.class);
                        intent2.putExtra(EXTRA_AUTO_CONNECT, launchToken);
                        intent2.addFlags(872415232);
                        try {
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            com.shilapi.xcertplay.PhoneBluetoothReceiver phoneBluetoothReceiver2 = this;
                            context.startActivity(intent2);
                            obj2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                        } catch (java.lang.Throwable th2) {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                        }
                        if (kotlin.Result.isSuccess-impl(obj2)) {
                            com.shilapi.xcertplay.PhoneWakeDiagnostics.record$default(com.shilapi.xcertplay.PhoneWakeDiagnostics.INSTANCE, context, "startActivity-returned", null, 4, null);
                        }
                        java.lang.Throwable th3 = kotlin.Result.exceptionOrNull-impl(obj2);
                        if (th3 != null) {
                            com.shilapi.xcertplay.PhoneWakeDiagnostics.INSTANCE.record(context, "failed", th3);
                            com.shilapi.xcertplay.DiagnosticLog.w("DiPlayPhoneWake", "Bluetooth wake launch failed: " + th3.getClass().getSimpleName());
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: PhoneBluetoothReceiver.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/PhoneBluetoothReceiver$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "EXTRA_AUTO_CONNECT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "launchToken", "getLaunchToken$common", "()Ljava/lang/String;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.lang.String getLaunchToken$common() {
            return com.shilapi.xcertplay.PhoneBluetoothReceiver.launchToken;
        }
    }

    static {
        java.lang.String string = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        launchToken = string;
    }
}
