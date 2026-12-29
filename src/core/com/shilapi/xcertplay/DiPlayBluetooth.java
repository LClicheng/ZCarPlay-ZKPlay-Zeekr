package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayBluetooth.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/DiPlayBluetooth;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "KEY_MANUAL_MAC", "MAC_RE", "Lkotlin/text/Regex;", "valid", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "mac", "manualAddress", "context", "Landroid/content/Context;", "setManualAddress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "detectSystemAddress", "localAddress", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiPlayBluetooth {
    public static final java.lang.String KEY_MANUAL_MAC = "manual_bt_mac";
    private static final java.lang.String PREFS = "zcplay";
    public static final com.shilapi.xcertplay.DiPlayBluetooth INSTANCE = new com.shilapi.xcertplay.DiPlayBluetooth();
    private static final kotlin.text.Regex MAC_RE = new kotlin.text.Regex("(?i)([0-9a-f]{2}:){5}[0-9a-f]{2}");
    private static volatile boolean sSysPropsProbed = false;
    private static volatile java.lang.String sCachedSysPropAddr = null;

    private DiPlayBluetooth() {
    }

    private final boolean fpOk(java.lang.String str) {
        return (str == null || !MAC_RE.matches(str) || kotlin.text.StringsKt.startsWith$default(str, "02:00:00:00:00:", false, 2, (java.lang.Object) null) || kotlin.jvm.internal.Intrinsics.areEqual(str, "00:00:00:00:00:00")) ? false : true;
    }

    public final java.lang.String fpCustomAddr(android.content.Context context) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.DiPlayBluetooth diPlayBluetooth = this;
            obj = kotlin.Result.constructor-impl(context.getSharedPreferences("zcplay", 0).getString(KEY_MANUAL_MAC, null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str = (java.lang.String) obj;
        if (str == null || kotlin.text.StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final void fpAssignCustomAddr(android.content.Context context, java.lang.String str) {
        java.lang.String string;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.DiPlayBluetooth diPlayBluetooth = this;
            java.lang.String str2 = null;
            if (str != null && (string = kotlin.text.StringsKt.trim(str).toString()) != null) {
                java.lang.String upperCase = string.toUpperCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase != null && upperCase.length() > 0) {
                    str2 = upperCase;
                }
            }
            context.getSharedPreferences("zcplay", 0).edit().putString(KEY_MANUAL_MAC, str2).apply();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final java.lang.String fpDetectSysAddr(android.content.Context context) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        java.lang.Object next;
        java.lang.Object next2;
        android.bluetooth.BluetoothAdapter defaultAdapter;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.DiPlayBluetooth diPlayBluetooth = this;
            android.bluetooth.BluetoothManager bluetoothManager = (android.bluetooth.BluetoothManager) context.getSystemService(android.bluetooth.BluetoothManager.class);
            if (bluetoothManager == null || (defaultAdapter = bluetoothManager.getAdapter()) == null) {
                defaultAdapter = android.bluetooth.BluetoothAdapter.getDefaultAdapter();
            }
            obj = kotlin.Result.constructor-impl(defaultAdapter != null ? defaultAdapter.getAddress() : null);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str = (java.lang.String) obj;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.DiPlayBluetooth diPlayBluetooth2 = this;
            obj2 = kotlin.Result.constructor-impl(android.provider.Settings.Secure.getString(context.getContentResolver(), "bluetooth_address"));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        java.lang.String str2 = (java.lang.String) obj2;
        if (sSysPropsProbed) {
            obj3 = sCachedSysPropAddr;
        } else if (android.os.Process.myUid() >= 10000) {
            sSysPropsProbed = true;
            sCachedSysPropAddr = null;
            obj3 = null;
        } else {
            try {
                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                com.shilapi.xcertplay.DiPlayBluetooth diPlayBluetooth3 = this;
                java.lang.reflect.Method method = java.lang.Class.forName("android.os.SystemProperties").getMethod("get", java.lang.String.class);
                java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"persist.service.bdroid.bdaddr", "ro.boot.btmacaddr", "persist.bluetooth.bdaddr"});
                java.util.ArrayList arrayList = new java.util.ArrayList();
                java.util.Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    java.lang.Object objInvoke = method.invoke(null, (java.lang.String) it.next());
                    java.lang.String str3 = objInvoke instanceof java.lang.String ? (java.lang.String) objInvoke : null;
                    if (str3 != null) {
                        arrayList.add(str3);
                    }
                }
                java.util.Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (kotlin.text.StringsKt.isBlank((java.lang.String) next2));
                obj3 = kotlin.Result.constructor-impl((java.lang.String) next2);
            } catch (java.lang.Throwable th3) {
                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
            }
            if (kotlin.Result.isFailure-impl(obj3)) {
                obj3 = null;
            }
            sCachedSysPropAddr = (java.lang.String) obj3;
            sSysPropsProbed = true;
        }
        java.util.Iterator it3 = kotlin.collections.CollectionsKt.listOfNotNull(new java.lang.String[]{str, str2, (java.lang.String) obj3}).iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (!INSTANCE.fpOk((java.lang.String) next));
        java.lang.String str4 = (java.lang.String) next;
        if (str4 == null) {
            return null;
        }
        java.lang.String upperCase = str4.toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final java.lang.String localAddress(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String strFpCustomAddr = fpCustomAddr(context);
        if (strFpCustomAddr == null || !INSTANCE.fpOk(strFpCustomAddr)) {
            return fpDetectSysAddr(context);
        }
        java.lang.String upperCase = strFpCustomAddr.toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }
}
