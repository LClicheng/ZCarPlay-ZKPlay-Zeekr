package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotStartMain.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002>?B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0007¢\u0006\u0002\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u001b\u0010\u0019\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014H\u0002¢\u0006\u0002\u0010\u001aJ\n\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u0005H\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010!\u001a\u00020\u0001H\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002J\u001c\u0010$\u001a\u00020\u000e2\n\u0010%\u001a\u0006\u0012\u0002\b\u00030&2\u0006\u0010'\u001a\u00020\u0005H\u0002J\b\u0010(\u001a\u00020\u0005H\u0002J\b\u0010)\u001a\u00020\u0005H\u0002J\u000e\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005J\u0012\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0005J\u0010\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0016\u00101\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00052\u0006\u00102\u001a\u000203J\u000e\u00104\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005J\u0012\u00105\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0005J\u0012\u00106\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0005J\u0010\u00107\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0012\u00108\u001a\u0004\u0018\u00010\u00052\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0010\u00109\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010\u0005J\u0017\u0010:\u001a\u0004\u0018\u00010\u000e2\b\u00100\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010;J\u001c\u0010<\u001a\u0004\u0018\u00010\u00052\b\u00100\u001a\u0004\u0018\u00010\u00052\u0006\u0010=\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotStartMain;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "HEADER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "APCONFIG_HEADER", "APCONFIG_READ_HEADER", "APCONFIG_COMMAND", "APCONFIG_READ_COMMAND", "DEADLINE_MS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "RESULT_WAIT_MS", "TETHERING_WIFI", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SHELL_PACKAGE", "NO_RESULT", "main", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "args", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([Ljava/lang/String;)V", "service", "Landroid/os/IBinder;", "name", "apConfig", "([Ljava/lang/String;)Ljava/lang/String;", "readPassphrase", "readAsciiLine", "input", "Ljava/io/InputStream;", "apConfigRead", "currentSoftAp", "wifi", "b64", "value", "staticInt", "type", "Ljava/lang/Class;", "field", "startWithConnectivity", "startWithTetheringManager", "command", "apk", "parse", "output", "accepted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reply", "apConfigCommand", "credentials", "Lcom/shilapi/xcertplay/network/HotspotCredentials;", "apConfigReadCommand", "parseApConfig", "parseApConfigRead", "apConfigAccepted", "apConfigSsid", "apConfigPassphrase", "apConfigSecurity", "(Ljava/lang/String;)Ljava/lang/Integer;", "apConfigField", "index", "ShellContext", "Answer", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarHotspotStartMain {
    private static final java.lang.String APCONFIG_COMMAND = "apconfig";
    public static final java.lang.String APCONFIG_HEADER = "DIPLAY_HOTSPOT_APCONFIG_V1";
    private static final java.lang.String APCONFIG_READ_COMMAND = "apconfig-read";
    public static final java.lang.String APCONFIG_READ_HEADER = "DIPLAY_HOTSPOT_APCONFIG_READ_V1";
    private static final long DEADLINE_MS = 10000;
    public static final java.lang.String HEADER = "DIPLAY_HOTSPOT_START_V1";
    public static final com.shilapi.xcertplay.network.CarHotspotStartMain INSTANCE = new com.shilapi.xcertplay.network.CarHotspotStartMain();
    private static final int NO_RESULT = Integer.MIN_VALUE;
    private static final long RESULT_WAIT_MS = 5000;
    private static final java.lang.String SHELL_PACKAGE = "com.android.shell";
    private static final int TETHERING_WIFI = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.os.IBinder startWithTetheringManager$lambda$14(android.os.IBinder iBinder) {
        return iBinder;
    }

    private CarHotspotStartMain() {
    }

    @kotlin.jvm.JvmStatic
    public static final void main(java.lang.String[] args) {
        java.lang.String strFpLaunchWithTetheringMgr;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(args, "args");
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.ArraysKt.firstOrNull(args), APCONFIG_COMMAND);
        boolean zAreEqual2 = kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.ArraysKt.firstOrNull(args), APCONFIG_READ_COMMAND);
        java.lang.Thread thread = new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.network.CarHotspotStartMain$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() throws java.lang.InterruptedException {
                com.shilapi.xcertplay.network.CarHotspotStartMain.main$lambda$0();
            }
        }, "hotspot-start-helper-deadline");
        thread.setDaemon(true);
        thread.start();
        try {
            if (zAreEqual) {
                strFpLaunchWithTetheringMgr = INSTANCE.fpApSpec((java.lang.String[]) kotlin.collections.ArraysKt.drop(args, 1).toArray(new java.lang.String[0]));
            } else if (zAreEqual2) {
                strFpLaunchWithTetheringMgr = INSTANCE.fpApSpecScan();
            } else {
                strFpLaunchWithTetheringMgr = android.os.Build.VERSION.SDK_INT >= 30 ? INSTANCE.fpLaunchWithTetheringMgr() : INSTANCE.fpLaunchWithConnectivity();
            }
        } catch (java.lang.Throwable th) {
            strFpLaunchWithTetheringMgr = "error " + com.shilapi.xcertplay.network.CarHotspotTethering.INSTANCE.describe$shared(th);
        }
        if (zAreEqual2) {
            str = APCONFIG_READ_HEADER;
        } else if (zAreEqual) {
            str = APCONFIG_HEADER;
        } else {
            str = HEADER;
        }
        java.lang.System.out.println((java.lang.Object) (str + "|" + strFpLaunchWithTetheringMgr));
        java.lang.System.exit(0);
        throw new java.lang.RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void main$lambda$0() throws java.lang.InterruptedException {
        java.lang.Thread.sleep(10000L);
        java.lang.System.exit(2);
        throw new java.lang.RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final android.os.IBinder service(java.lang.String name) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objInvoke = java.lang.Class.forName("android.os.ServiceManager").getMethod("getService", java.lang.String.class).invoke(null, name);
        if (objInvoke instanceof android.os.IBinder) {
            return (android.os.IBinder) objInvoke;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:115:0x01de  */
    /* JADX WARN: Code duplicated, block: B:118:0x0217  */
    /* JADX WARN: Code duplicated, block: B:127:0x0245 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:128:0x0246  */
    /* JADX WARN: Code duplicated, block: B:130:0x0254  */
    /* JADX WARN: Code duplicated, block: B:131:0x0258  */
    /* JADX WARN: Code duplicated, block: B:134:0x0263  */
    /* JADX WARN: Code duplicated, block: B:136:0x0276 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:144:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:62:0x0102  */
    /* JADX WARN: Code duplicated, block: B:65:0x0107  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0134  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:84:0x0155  */
    /* JADX WARN: Code duplicated, block: B:86:0x0158  */
    /* JADX WARN: Code duplicated, block: B:87:0x015d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0172  */
    /* JADX WARN: Code duplicated, block: B:92:0x0199  */
    /* JADX WARN: Instruction removed from duplicated block: B:134:0x0263, please report this as an issue */
    private final java.lang.String fpApSpec(java.lang.String[] strArr) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objInvoke;
        java.lang.Object objNewInstance;
        boolean z;
        java.lang.Object objInvoke2;
        java.lang.String str;
        java.lang.Object objInvoke3;
        java.lang.Integer num;
        java.lang.String str2;
        java.lang.Object objInvoke4;
        java.lang.reflect.Method[] methodArr;
        int length;
        int i;
        java.lang.reflect.Method method;
        java.lang.reflect.Method method2;
        java.lang.Object objInvoke5;
        java.lang.Boolean bool;
        java.lang.reflect.Method method3;
        java.lang.Object objInvoke6;
        java.lang.Integer num2;
        java.lang.Class<?> cls;
        java.lang.reflect.Method[] methods;
        java.lang.reflect.Method method4;
        int iFpOpStaticInt;
        int iIntValue;
        com.shilapi.xcertplay.network.CarHotspotStartMain carHotspotStartMain;
        java.lang.Class<?> cls2;
        java.lang.reflect.Method[] methods2;
        java.lang.reflect.Method method5;
        java.lang.Class<?> cls3;
        java.lang.reflect.Method[] methods3;
        java.lang.reflect.Method method6;
        java.lang.Class<?> cls4 = java.lang.Class.forName("android.net.wifi.SoftApConfiguration");
        if (strArr.length < 2) {
            return "usage";
        }
        java.lang.String str3 = strArr[0];
        boolean z2 = true;
        java.lang.String str4 = strArr[1];
        java.lang.String strFpScanPassphrase = fpScanPassphrase();
        if (strFpScanPassphrase == null) {
            return "usage";
        }
        java.lang.reflect.Method method7 = java.lang.Class.forName("android.net.wifi.IWifiManager$Stub").getMethod("asInterface", android.os.IBinder.class);
        android.os.IBinder iBinderService = service("wifi");
        if (iBinderService == null || (objInvoke = method7.invoke(null, iBinderService)) == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        java.lang.Object objFpActiveSoftAp = fpActiveSoftAp(objInvoke);
        java.lang.Class<?> cls5 = java.lang.Class.forName("android.net.wifi.SoftApConfiguration$Builder");
        if (objFpActiveSoftAp != null) {
            objNewInstance = cls5.getDeclaredConstructor(cls4).newInstance(objFpActiveSoftAp);
        } else {
            objNewInstance = cls5.getDeclaredConstructor(null).newInstance(null);
        }
        java.lang.Class<?> cls6 = objNewInstance.getClass();
        if (objFpActiveSoftAp != null && (cls3 = objFpActiveSoftAp.getClass()) != null && (methods3 = cls3.getMethods()) != null) {
            int length2 = methods3.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    z = z2;
                    method6 = null;
                    break;
                }
                java.lang.reflect.Method method8 = methods3[i2];
                z = z2;
                if (kotlin.jvm.internal.Intrinsics.areEqual(method8.getName(), "getSsid")) {
                    method6 = method8;
                    break;
                }
                i2++;
                z2 = z;
            }
            if (method6 != null) {
                objInvoke2 = method6.invoke(objFpActiveSoftAp, null);
            }
            if (objInvoke2 instanceof java.lang.String) {
                str = (java.lang.String) objInvoke2;
            } else {
                str = null;
            }
            if (str != null) {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    str3 = str;
                }
            }
            cls6.getMethod("setSsid", java.lang.String.class).invoke(objNewInstance, str3);
            if (objFpActiveSoftAp != null || (cls2 = objFpActiveSoftAp.getClass()) == null || (methods2 = cls2.getMethods()) == null) {
                objInvoke3 = null;
            } else {
                int length3 = methods2.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length3) {
                        method5 = null;
                        break;
                    }
                    method5 = methods2[i3];
                    if (kotlin.jvm.internal.Intrinsics.areEqual(method5.getName(), "getSecurityType")) {
                        break;
                    }
                    i3++;
                }
                if (method5 != null) {
                    objInvoke3 = method5.invoke(objFpActiveSoftAp, null);
                } else {
                    objInvoke3 = null;
                }
            }
            if (objInvoke3 instanceof java.lang.Integer) {
                num = (java.lang.Integer) objInvoke3;
            } else {
                num = null;
            }
            str2 = strFpScanPassphrase;
            if (str2.length() == 0 && objFpActiveSoftAp != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
                int iFpOpStaticInt2 = fpOpStaticInt(cls4, "SECURITY_TYPE_OPEN");
                if (num != null || num.intValue() != iFpOpStaticInt2) {
                }
            }
            if (str2.length() > 0) {
                java.lang.reflect.Method method9 = cls6.getMethod("setPassphrase", java.lang.String.class, java.lang.Integer.TYPE);
                if (num != null) {
                    iIntValue = num.intValue();
                    carHotspotStartMain = INSTANCE;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
                    if (iIntValue == carHotspotStartMain.fpOpStaticInt(cls4, "SECURITY_TYPE_OPEN")) {
                        num = null;
                    }
                    if (num != null) {
                        iFpOpStaticInt = num.intValue();
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
                        iFpOpStaticInt = fpOpStaticInt(cls4, "SECURITY_TYPE_WPA2_PSK");
                    }
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
                    iFpOpStaticInt = fpOpStaticInt(cls4, "SECURITY_TYPE_WPA2_PSK");
                }
                method9.invoke(objNewInstance, strFpScanPassphrase, java.lang.Integer.valueOf(iFpOpStaticInt));
            } else {
                java.lang.reflect.Method method10 = cls6.getMethod("setPassphrase", java.lang.String.class, java.lang.Integer.TYPE);
                kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
                method10.invoke(objNewInstance, null, java.lang.Integer.valueOf(fpOpStaticInt(cls4, "SECURITY_TYPE_OPEN")));
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(str4, "GHZ_5")) {
                if (objFpActiveSoftAp != null || (cls = objFpActiveSoftAp.getClass()) == null || (methods = cls.getMethods()) == null) {
                    objInvoke6 = null;
                } else {
                    int length4 = methods.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length4) {
                            method4 = null;
                            break;
                        }
                        method4 = methods[i4];
                        if (kotlin.jvm.internal.Intrinsics.areEqual(method4.getName(), "getBand")) {
                            break;
                        }
                        i4++;
                    }
                    if (method4 != null) {
                        objInvoke6 = method4.invoke(objFpActiveSoftAp, null);
                    } else {
                        objInvoke6 = null;
                    }
                }
                if (objInvoke6 instanceof java.lang.Integer) {
                    num2 = (java.lang.Integer) objInvoke6;
                } else {
                    num2 = null;
                }
                if (num2 != null) {
                    if (num2.intValue() != fpOpStaticInt(cls4, "BAND_5GHZ")) {
                        cls6.getMethod("setBand", java.lang.Integer.TYPE).invoke(objNewInstance, java.lang.Integer.valueOf(fpOpStaticInt(cls4, "BAND_5GHZ")));
                    }
                } else {
                    cls6.getMethod("setBand", java.lang.Integer.TYPE).invoke(objNewInstance, java.lang.Integer.valueOf(fpOpStaticInt(cls4, "BAND_5GHZ")));
                }
            }
            objInvoke4 = cls6.getMethod("build", null).invoke(objNewInstance, null);
            java.lang.reflect.Method[] methods4 = objInvoke.getClass().getMethods();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methods4, "getMethods(...)");
            methodArr = methods4;
            length = methodArr.length;
            i = 0;
            while (true) {
                if (i < length) {
                    method = null;
                    break;
                }
                method = methodArr[i];
                method3 = method;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(method3.getName(), "setSoftApConfiguration") && java.util.Arrays.equals(method3.getParameterTypes(), new java.lang.Class[]{objInvoke4.getClass(), java.lang.String.class})) {
                    break;
                }
                i++;
            }
            method2 = method;
            if (method2 == null) {
                return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
            }
            objInvoke5 = method2.invoke(objInvoke, objInvoke4, "com.android.shell");
            if (objInvoke5 instanceof java.lang.Boolean) {
                bool = (java.lang.Boolean) objInvoke5;
            } else {
                bool = null;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(bool, java.lang.Boolean.valueOf(z))) {
                return "error rejected";
            }
            return "ok|" + fpOpB64(str3);
        }
        z = true;
        objInvoke2 = null;
        if (objInvoke2 instanceof java.lang.String) {
            str = (java.lang.String) objInvoke2;
        } else {
            str = null;
        }
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                str3 = str;
            }
        }
        cls6.getMethod("setSsid", java.lang.String.class).invoke(objNewInstance, str3);
        if (objFpActiveSoftAp != null) {
            objInvoke3 = null;
        } else {
            objInvoke3 = null;
        }
        if (objInvoke3 instanceof java.lang.Integer) {
            num = (java.lang.Integer) objInvoke3;
        } else {
            num = null;
        }
        str2 = strFpScanPassphrase;
        if (str2.length() == 0) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
            int iFpOpStaticInt3 = fpOpStaticInt(cls4, "SECURITY_TYPE_OPEN");
            return num != null ? "error open" : "error open";
        }
        if (str2.length() > 0) {
            java.lang.reflect.Method method11 = cls6.getMethod("setPassphrase", java.lang.String.class, java.lang.Integer.TYPE);
            if (num != null) {
                iIntValue = num.intValue();
                carHotspotStartMain = INSTANCE;
                kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
                if (iIntValue == carHotspotStartMain.fpOpStaticInt(cls4, "SECURITY_TYPE_OPEN")) {
                    num = null;
                }
                if (num != null) {
                    iFpOpStaticInt = num.intValue();
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
                    iFpOpStaticInt = fpOpStaticInt(cls4, "SECURITY_TYPE_WPA2_PSK");
                }
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
                iFpOpStaticInt = fpOpStaticInt(cls4, "SECURITY_TYPE_WPA2_PSK");
            }
            method11.invoke(objNewInstance, strFpScanPassphrase, java.lang.Integer.valueOf(iFpOpStaticInt));
        } else {
            java.lang.reflect.Method method12 = cls6.getMethod("setPassphrase", java.lang.String.class, java.lang.Integer.TYPE);
            kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
            method12.invoke(objNewInstance, null, java.lang.Integer.valueOf(fpOpStaticInt(cls4, "SECURITY_TYPE_OPEN")));
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(str4, "GHZ_5")) {
            if (objFpActiveSoftAp != null) {
                objInvoke6 = null;
            } else {
                objInvoke6 = null;
            }
            if (objInvoke6 instanceof java.lang.Integer) {
                num2 = (java.lang.Integer) objInvoke6;
            } else {
                num2 = null;
            }
            if (num2 != null) {
                if (num2.intValue() != fpOpStaticInt(cls4, "BAND_5GHZ")) {
                    cls6.getMethod("setBand", java.lang.Integer.TYPE).invoke(objNewInstance, java.lang.Integer.valueOf(fpOpStaticInt(cls4, "BAND_5GHZ")));
                }
            } else {
                cls6.getMethod("setBand", java.lang.Integer.TYPE).invoke(objNewInstance, java.lang.Integer.valueOf(fpOpStaticInt(cls4, "BAND_5GHZ")));
            }
        }
        objInvoke4 = cls6.getMethod("build", null).invoke(objNewInstance, null);
        java.lang.reflect.Method[] methods5 = objInvoke.getClass().getMethods();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methods5, "getMethods(...)");
        methodArr = methods5;
        length = methodArr.length;
        i = 0;
        while (true) {
            if (i < length) {
                method = null;
                break;
            }
            method = methodArr[i];
            method3 = method;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(method3.getName(), "setSoftApConfiguration")) {
            }
            i++;
        }
        method2 = method;
        if (method2 == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        objInvoke5 = method2.invoke(objInvoke, objInvoke4, "com.android.shell");
        if (objInvoke5 instanceof java.lang.Boolean) {
            bool = (java.lang.Boolean) objInvoke5;
        } else {
            bool = null;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(bool, java.lang.Boolean.valueOf(z))) {
            return "error rejected";
        }
        return "ok|" + fpOpB64(str3);
    }

    private final java.lang.String fpScanPassphrase() {
        int i;
        try {
            java.io.InputStream inputStream = java.lang.System.in;
            kotlin.jvm.internal.Intrinsics.checkNotNull(inputStream);
            java.lang.Integer intOrNull = kotlin.text.StringsKt.toIntOrNull(kotlin.text.StringsKt.trim(readAsciiLine(inputStream)).toString());
            if (intOrNull != null && intOrNull.intValue() >= 0 && intOrNull.intValue() <= 256) {
                byte[] bArr = new byte[intOrNull.intValue()];
                int i2 = 0;
                while (i2 < intOrNull.intValue() && (i = inputStream.read(bArr, i2, intOrNull.intValue() - i2)) >= 0) {
                    i2 += i;
                }
                return new java.lang.String(bArr, 0, i2, kotlin.text.Charsets.UTF_8);
            }
        } catch (java.lang.Throwable unused) {
        }
        return null;
    }

    private final java.lang.String readAsciiLine(java.io.InputStream input) throws java.io.IOException {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        while (true) {
            int i = input.read();
            if (i < 0 || i == 10) {
                break;
            }
            if (i != 13) {
                sb.append((char) i);
            }
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final java.lang.String fpApSpecScan() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException {
        java.lang.Object objFpActiveSoftAp;
        java.lang.reflect.Method method;
        java.lang.reflect.Method method2;
        java.lang.reflect.Method method3;
        java.lang.reflect.Method method4 = java.lang.Class.forName("android.net.wifi.IWifiManager$Stub").getMethod("asInterface", android.os.IBinder.class);
        android.os.IBinder iBinderService = service("wifi");
        if (iBinderService == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        java.lang.Object objInvoke = method4.invoke(null, iBinderService);
        if (objInvoke == null || (objFpActiveSoftAp = fpActiveSoftAp(objInvoke)) == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        java.lang.Class<?> cls = objFpActiveSoftAp.getClass();
        java.lang.reflect.Method[] methods = cls.getMethods();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
        java.lang.reflect.Method[] methodArr = methods;
        int length = methodArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                method = null;
                break;
            }
            method = methodArr[i2];
            if (kotlin.jvm.internal.Intrinsics.areEqual(method.getName(), "getSsid")) {
                break;
            }
            i2++;
        }
        java.lang.reflect.Method method5 = method;
        java.lang.Object objInvoke2 = method5 != null ? method5.invoke(objFpActiveSoftAp, null) : null;
        java.lang.String str = objInvoke2 instanceof java.lang.String ? (java.lang.String) objInvoke2 : null;
        if (str == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        java.lang.reflect.Method[] methods2 = cls.getMethods();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methods2, "getMethods(...)");
        java.lang.reflect.Method[] methodArr2 = methods2;
        int length2 = methodArr2.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length2) {
                method2 = null;
                break;
            }
            method2 = methodArr2[i3];
            if (kotlin.jvm.internal.Intrinsics.areEqual(method2.getName(), "getPassphrase")) {
                break;
            }
            i3++;
        }
        java.lang.reflect.Method method6 = method2;
        java.lang.Object objInvoke3 = method6 != null ? method6.invoke(objFpActiveSoftAp, null) : null;
        java.lang.String str2 = objInvoke3 instanceof java.lang.String ? (java.lang.String) objInvoke3 : null;
        if (str2 == null) {
            str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.reflect.Method[] methods3 = cls.getMethods();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methods3, "getMethods(...)");
        java.lang.reflect.Method[] methodArr3 = methods3;
        int length3 = methodArr3.length;
        while (true) {
            if (i >= length3) {
                method3 = null;
                break;
            }
            method3 = methodArr3[i];
            if (kotlin.jvm.internal.Intrinsics.areEqual(method3.getName(), "getSecurityType")) {
                break;
            }
            i++;
        }
        java.lang.reflect.Method method7 = method3;
        java.lang.Object objInvoke4 = method7 != null ? method7.invoke(objFpActiveSoftAp, null) : null;
        java.lang.Integer num = objInvoke4 instanceof java.lang.Integer ? (java.lang.Integer) objInvoke4 : null;
        if (num == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        int iIntValue = num.intValue();
        return "ok|" + fpOpB64(str) + "|" + fpOpB64(str2) + "|" + iIntValue;
    }

    private final java.lang.Object fpActiveSoftAp(java.lang.Object obj) {
        java.lang.reflect.Method method;
        try {
            java.lang.reflect.Method[] methods = obj.getClass().getMethods();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            java.lang.reflect.Method[] methodArr = methods;
            int length = methodArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    method = null;
                    break;
                }
                method = methodArr[i];
                java.lang.reflect.Method method2 = method;
                if (kotlin.jvm.internal.Intrinsics.areEqual(method2.getName(), "getSoftApConfiguration")) {
                    java.lang.Class<?>[] parameterTypes = method2.getParameterTypes();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                    if (parameterTypes.length == 0) {
                        break;
                    }
                }
                i++;
            }
            java.lang.reflect.Method method3 = method;
            if (method3 != null) {
                return method3.invoke(obj, null);
            }
        } catch (java.lang.Throwable unused) {
        }
        return null;
    }

    private final java.lang.String fpOpB64(java.lang.String str) {
        byte[] bytes = str.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        java.lang.String strEncodeToString = android.util.Base64.encodeToString(bytes, 2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    private final int fpOpStaticInt(java.lang.Class<?> cls, java.lang.String str) throws java.lang.IllegalAccessException {
        java.lang.Object obj = cls.getDeclaredField(str).get(null);
        kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        return ((java.lang.Integer) obj).intValue();
    }

    private final java.lang.String fpLaunchWithConnectivity() throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        android.os.IBinder iBinderService = service("connectivity");
        if (iBinderService == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        java.lang.reflect.Method method = null;
        java.lang.Object objInvoke = java.lang.Class.forName("android.net.IConnectivityManager$Stub").getMethod("asInterface", android.os.IBinder.class).invoke(null, iBinderService);
        if (objInvoke == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        java.lang.reflect.Method[] methods = objInvoke.getClass().getMethods();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
        for (java.lang.reflect.Method method2 : methods) {
            java.lang.reflect.Method method3 = method2;
            if (kotlin.jvm.internal.Intrinsics.areEqual(method3.getName(), "startTethering") && java.util.Arrays.equals(method3.getParameterTypes(), new java.lang.Class[]{java.lang.Integer.TYPE, android.os.ResultReceiver.class, java.lang.Boolean.TYPE, java.lang.String.class})) {
                method = method2;
                break;
            }
        }
        java.lang.reflect.Method method4 = method;
        if (method4 == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        final com.shilapi.xcertplay.network.CarHotspotStartMain.Answer answer = new com.shilapi.xcertplay.network.CarHotspotStartMain.Answer();
        method4.invoke(objInvoke, 0, new android.os.ResultReceiver() { // from class: com.shilapi.xcertplay.network.CarHotspotStartMain$startWithConnectivity$1
            {
                super(null);
            }

            @Override // android.os.ResultReceiver
            protected void onReceiveResult(int resultCode, android.os.Bundle resultData) {
                answer.set(resultCode);
            }
        }, false, "com.android.shell");
        return answer.await();
    }

    private final java.lang.String fpLaunchWithTetheringMgr() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.InstantiationException, java.lang.ClassNotFoundException, java.lang.reflect.InvocationTargetException {
        final android.os.IBinder iBinderService = service("tethering");
        if (iBinderService == null) {
            return com.shilapi.xcertplay.MapEmbedService.ERROR_UNSUPPORTED;
        }
        java.lang.Class<?> cls = java.lang.Class.forName("android.net.TetheringManager");
        java.lang.reflect.Constructor<?> declaredConstructor = cls.getDeclaredConstructor(android.content.Context.class, java.util.function.Supplier.class);
        declaredConstructor.setAccessible(true);
        java.lang.Object objNewInstance = declaredConstructor.newInstance(new com.shilapi.xcertplay.network.CarHotspotStartMain.ShellContext(), new java.util.function.Supplier() { // from class: com.shilapi.xcertplay.network.CarHotspotStartMain$$ExternalSyntheticLambda0
            @Override // java.util.function.Supplier
            public final java.lang.Object get() {
                return com.shilapi.xcertplay.network.CarHotspotStartMain.startWithTetheringManager$lambda$14(iBinderService);
            }
        });
        java.lang.Object objNewInstance2 = java.lang.Class.forName("android.net.TetheringManager$TetheringRequest$Builder").getConstructor(java.lang.Integer.TYPE).newInstance(0);
        java.lang.Object objInvoke = objNewInstance2.getClass().getMethod("build", null).invoke(objNewInstance2, null);
        java.lang.Class<?> cls2 = java.lang.Class.forName("android.net.TetheringManager$StartTetheringCallback");
        final com.shilapi.xcertplay.network.CarHotspotStartMain.Answer answer = new com.shilapi.xcertplay.network.CarHotspotStartMain.Answer();
        cls.getMethod("startTethering", objInvoke.getClass(), java.util.concurrent.Executor.class, cls2).invoke(objNewInstance, objInvoke, new java.util.concurrent.Executor() { // from class: com.shilapi.xcertplay.network.CarHotspotStartMain$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.Executor
            public final void execute(java.lang.Runnable runnable) {
                runnable.run();
            }
        }, java.lang.reflect.Proxy.newProxyInstance(cls2.getClassLoader(), new java.lang.Class[]{cls2}, new java.lang.reflect.InvocationHandler() { // from class: com.shilapi.xcertplay.network.CarHotspotStartMain$$ExternalSyntheticLambda1
            @Override // java.lang.reflect.InvocationHandler
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
                return com.shilapi.xcertplay.network.CarHotspotStartMain.startWithTetheringManager$lambda$15(answer, obj, method, objArr);
            }
        }));
        return answer.await();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final java.lang.Object startWithTetheringManager$lambda$15(com.shilapi.xcertplay.network.CarHotspotStartMain.Answer answer, java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
        java.lang.String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1785200688:
                    if (name.equals("onTetheringStarted")) {
                        answer.set(0);
                    }
                    break;
                case -1776922004:
                    if (name.equals("toString")) {
                        return "DiPlayStartTetheringCallback";
                    }
                    break;
                case -1295482945:
                    if (name.equals("equals")) {
                        return java.lang.Boolean.valueOf(obj == (objArr != null ? kotlin.collections.ArraysKt.firstOrNull(objArr) : null));
                    }
                    break;
                case 147696667:
                    if (name.equals("hashCode")) {
                        return java.lang.Integer.valueOf(java.lang.System.identityHashCode(obj));
                    }
                    break;
                case 1908223758:
                    if (name.equals("onTetheringFailed")) {
                        java.lang.Object objFirstOrNull = objArr != null ? kotlin.collections.ArraysKt.firstOrNull(objArr) : null;
                        java.lang.Integer num = objFirstOrNull instanceof java.lang.Integer ? (java.lang.Integer) objFirstOrNull : null;
                        answer.set(num != null ? num.intValue() : -1);
                        return null;
                    }
                    break;
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: CarHotspotStartMain.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotStartMain$ShellContext;", "Landroid/content/ContextWrapper;", "<init>", "()V", "getPackageName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getOpPackageName", "getAttributionTag", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ShellContext extends android.content.ContextWrapper {
        @Override // android.content.ContextWrapper, android.content.Context
        public java.lang.String getAttributionTag() {
            return null;
        }

        public ShellContext() {
            super(null);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public java.lang.String getPackageName() {
            return "com.android.shell";
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public java.lang.String getOpPackageName() {
            return "com.android.shell";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarHotspotStartMain.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotStartMain$Answer;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "code", "Ljava/util/concurrent/atomic/AtomicInteger;", "answered", "Ljava/util/concurrent/CountDownLatch;", "set", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "await", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class Answer {
        private final java.util.concurrent.atomic.AtomicInteger code = new java.util.concurrent.atomic.AtomicInteger(com.shilapi.xcertplay.network.CarHotspotStartMain.NO_RESULT);
        private final java.util.concurrent.CountDownLatch answered = new java.util.concurrent.CountDownLatch(1);

        public final void set(int value) {
            this.code.set(value);
            this.answered.countDown();
        }

        public final java.lang.String await() throws java.lang.InterruptedException {
            this.answered.await(5000L, java.util.concurrent.TimeUnit.MILLISECONDS);
            if (this.code.get() == com.shilapi.xcertplay.network.CarHotspotStartMain.NO_RESULT) {
                return "requested";
            }
            return "result " + this.code.get();
        }
    }

    public final java.lang.String command(java.lang.String apk) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apk, "apk");
        return "CLASSPATH=" + ("'" + kotlin.text.StringsKt.replace$default(apk, "'", "'\"'\"'", false, 4, (java.lang.Object) null) + "'") + " app_process /system/bin " + com.shilapi.xcertplay.network.CarHotspotStartMain.class.getName();
    }

    /* JADX INFO: renamed from: com.shilapi.xcertplay.network.CarHotspotStartMain$parse$1, reason: invalid class name */
    /* JADX INFO: compiled from: CarHotspotStartMain.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<java.lang.String, java.lang.String> {
        public static final com.shilapi.xcertplay.network.CarHotspotStartMain.AnonymousClass1 INSTANCE = new com.shilapi.xcertplay.network.CarHotspotStartMain.AnonymousClass1();

        AnonymousClass1() {
            super(1, kotlin.text.StringsKt.class, "trim", "trim(Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        public final java.lang.String invoke(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "p0");
            return kotlin.text.StringsKt.trim(str).toString();
        }
    }

    public final java.lang.String parse(java.lang.String output) {
        kotlin.sequences.Sequence sequenceLineSequence;
        kotlin.sequences.Sequence map;
        if (output != null && (sequenceLineSequence = kotlin.text.StringsKt.lineSequence(output)) != null && (map = kotlin.sequences.SequencesKt.map(sequenceLineSequence, com.shilapi.xcertplay.network.CarHotspotStartMain.AnonymousClass1.INSTANCE)) != null) {
            java.lang.Object obj = null;
            for (java.lang.Object obj2 : map) {
                if (kotlin.text.StringsKt.startsWith$default((java.lang.String) obj2, "DIPLAY_HOTSPOT_START_V1|", false, 2, (java.lang.Object) null)) {
                    obj = obj2;
                }
            }
            java.lang.String str = (java.lang.String) obj;
            if (str != null) {
                return kotlin.text.StringsKt.removePrefix(str, "DIPLAY_HOTSPOT_START_V1|");
            }
        }
        return null;
    }

    public final boolean accepted(java.lang.String reply) {
        return kotlin.jvm.internal.Intrinsics.areEqual(reply, "requested") || kotlin.jvm.internal.Intrinsics.areEqual(reply, "result 0");
    }

    private static final java.lang.String apConfigCommand$quoted(java.lang.String str) {
        return "'" + kotlin.text.StringsKt.replace$default(str, "'", "'\"'\"'", false, 4, (java.lang.Object) null) + "'";
    }

    public final java.lang.String fpApSpecCommand(java.lang.String str, com.shilapi.xcertplay.network.HotspotCredentials hotspotCredentials) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "apk");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hotspotCredentials, "credentials");
        return command(str) + " apconfig " + apConfigCommand$quoted(hotspotCredentials.getSsid()) + " " + hotspotCredentials.getBand().name();
    }

    public final java.lang.String fpApSpecScanCommand(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "apk");
        return command(str) + " apconfig-read";
    }

    public final java.lang.String fpDecodeApSpec(java.lang.String str) {
        kotlin.sequences.Sequence sequenceLineSequence;
        kotlin.sequences.Sequence map;
        if (str != null && (sequenceLineSequence = kotlin.text.StringsKt.lineSequence(str)) != null && (map = kotlin.sequences.SequencesKt.map(sequenceLineSequence, com.shilapi.xcertplay.network.CarHotspotStartMain$parseApConfig$1.INSTANCE)) != null) {
            java.lang.Object obj = null;
            for (java.lang.Object obj2 : map) {
                if (kotlin.text.StringsKt.startsWith$default((java.lang.String) obj2, "DIPLAY_HOTSPOT_APCONFIG_V1|", false, 2, (java.lang.Object) null)) {
                    obj = obj2;
                }
            }
            java.lang.String str2 = (java.lang.String) obj;
            if (str2 != null) {
                return kotlin.text.StringsKt.removePrefix(str2, "DIPLAY_HOTSPOT_APCONFIG_V1|");
            }
        }
        return null;
    }

    public final java.lang.String fpDecodeApSpecScan(java.lang.String str) {
        kotlin.sequences.Sequence sequenceLineSequence;
        kotlin.sequences.Sequence map;
        if (str != null && (sequenceLineSequence = kotlin.text.StringsKt.lineSequence(str)) != null && (map = kotlin.sequences.SequencesKt.map(sequenceLineSequence, com.shilapi.xcertplay.network.CarHotspotStartMain$parseApConfigRead$1.INSTANCE)) != null) {
            java.lang.Object obj = null;
            for (java.lang.Object obj2 : map) {
                if (kotlin.text.StringsKt.startsWith$default((java.lang.String) obj2, "DIPLAY_HOTSPOT_APCONFIG_READ_V1|", false, 2, (java.lang.Object) null)) {
                    obj = obj2;
                }
            }
            java.lang.String str2 = (java.lang.String) obj;
            if (str2 != null) {
                return kotlin.text.StringsKt.removePrefix(str2, "DIPLAY_HOTSPOT_APCONFIG_READ_V1|");
            }
        }
        return null;
    }

    public final boolean fpApSpecAccepted(java.lang.String str) {
        return str != null && kotlin.text.StringsKt.startsWith$default(str, "ok", false, 2, (java.lang.Object) null);
    }

    public final java.lang.String fpApSpecSsid(java.lang.String str) {
        return fpApSpecField(str, 1);
    }

    public final java.lang.String fpApSpecPassphrase(java.lang.String str) {
        java.lang.String strFpApSpecField = fpApSpecField(str, 2);
        return strFpApSpecField == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : strFpApSpecField;
    }

    public final java.lang.Integer fpApSpecSecurity(java.lang.String str) {
        java.util.List listSplit$default;
        java.lang.String str2;
        if (str != null) {
            if (!kotlin.text.StringsKt.startsWith$default(str, "ok|", false, 2, (java.lang.Object) null)) {
                str = null;
            }
            if (str != null && (listSplit$default = kotlin.text.StringsKt.split$default(str, new char[]{'|'}, false, 0, 6, (java.lang.Object) null)) != null && (str2 = (java.lang.String) kotlin.collections.CollectionsKt.getOrNull(listSplit$default, 3)) != null) {
                return kotlin.text.StringsKt.toIntOrNull(str2);
            }
        }
        return null;
    }

    private final java.lang.String fpApSpecField(java.lang.String str, int i) {
        java.util.List listSplit$default;
        java.lang.String str2;
        java.lang.Object obj;
        if (str == null) {
            return null;
        }
        if (!kotlin.text.StringsKt.startsWith$default(str, "ok|", false, 2, (java.lang.Object) null)) {
            str = null;
        }
        if (str == null || (listSplit$default = kotlin.text.StringsKt.split$default(str, new char[]{'|'}, false, 0, 6, (java.lang.Object) null)) == null || (str2 = (java.lang.String) kotlin.collections.CollectionsKt.getOrNull(listSplit$default, i)) == null) {
            return null;
        }
        if (str2.length() <= 0) {
            str2 = null;
        }
        if (str2 == null) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            byte[] bArrDecode = android.util.Base64.decode(str2, 2);
            kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDecode);
            java.lang.String str3 = new java.lang.String(bArrDecode, kotlin.text.Charsets.UTF_8);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(android.util.Base64.encodeToString(bArrDecode, 2), str2)) {
                str3 = null;
            }
            obj = kotlin.Result.constructor-impl(str3);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str4 = (java.lang.String) obj;
        if (str4 == null || str4.length() <= 0) {
            return null;
        }
        return str4;
    }
}
