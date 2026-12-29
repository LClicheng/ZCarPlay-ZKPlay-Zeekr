package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: WifiScanPauseMain.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B)\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000b2\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n\"\u00020\u0001H\u0002¢\u0006\u0002\u0010\u001eJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\t\u001a(\u0012\f\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b \f*\u0014\u0012\u000e\b\u0001\u0012\n \f*\u0004\u0018\u00010\u000b0\u000b\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiAutojoinSwitch;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wifi", "listenerType", "Ljava/lang/Class;", "queryTimeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/Object;Ljava/lang/Class;J)V", "methods", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/reflect/Method;", "kotlin.jvm.PlatformType", "[Ljava/lang/reflect/Method;", "setter", "query", "method", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getMethod", "()Ljava/lang/String;", "set", "Lcom/shilapi/xcertplay/network/WifiScanSwitchResult;", "enabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "read", "read$shared", "()Ljava/lang/Boolean;", "call", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "args", "(Ljava/lang/reflect/Method;[Ljava/lang/Object;)V", "arguments", "(Ljava/lang/reflect/Method;Z)[Ljava/lang/Object;", "isAutojoinSetter", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WifiAutojoinSwitch {
    private static final java.lang.Class<?> BOOLEAN;
    private static final com.shilapi.xcertplay.network.WifiAutojoinSwitch.Companion Companion = new com.shilapi.xcertplay.network.WifiAutojoinSwitch.Companion(null);

    @java.lang.Deprecated
    public static final java.lang.String LISTENER = "android.net.wifi.IBooleanListener";

    @java.lang.Deprecated
    public static final java.lang.String SHELL_PACKAGE = "com.android.shell";
    private final java.lang.reflect.Method[] methods;
    private final java.lang.reflect.Method query;
    private final long queryTimeoutMillis;
    private final java.lang.reflect.Method setter;
    private final java.lang.Object wifi;

    public WifiAutojoinSwitch(java.lang.Object obj, java.lang.Class<?> cls, long j) {
        java.lang.reflect.Method method;
        java.lang.reflect.Method method2;
        java.lang.reflect.Method method3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "wifi");
        this.wifi = obj;
        this.queryTimeoutMillis = j;
        java.lang.reflect.Method[] methods = obj.getClass().getMethods();
        this.methods = methods;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methods, "methods");
        java.lang.reflect.Method[] methodArr = methods;
        int length = methodArr.length;
        int i = 0;
        while (true) {
            method = null;
            if (i >= length) {
                method2 = null;
                break;
            }
            method2 = methodArr[i];
            if (fpVerifyAutojoinSetter(method2)) {
                break;
            } else {
                i++;
            }
        }
        java.lang.reflect.Method method4 = method2;
        if (method4 == null) {
            java.lang.reflect.Method[] methodArr2 = this.methods;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methodArr2, "methods");
            java.lang.reflect.Method[] methodArr3 = methodArr2;
            int length2 = methodArr3.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    method3 = null;
                    break;
                }
                method3 = methodArr3[i2];
                java.lang.reflect.Method method5 = method3;
                if (kotlin.jvm.internal.Intrinsics.areEqual(method5.getName(), "enableWifiConnectivityManager") && java.util.Arrays.equals(method5.getParameterTypes(), new java.lang.Class[]{BOOLEAN})) {
                    break;
                } else {
                    i2++;
                }
            }
            method4 = method3;
        }
        this.setter = method4;
        if (cls != null) {
            java.lang.reflect.Method[] methodArr4 = this.methods;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methodArr4, "methods");
            for (java.lang.reflect.Method method6 : methodArr4) {
                java.lang.reflect.Method method7 = method6;
                if (kotlin.jvm.internal.Intrinsics.areEqual(method7.getName(), "queryAutojoinGlobal") && java.util.Arrays.equals(method7.getParameterTypes(), new java.lang.Class[]{cls})) {
                    method = method6;
                    break;
                }
            }
            method = method;
        }
        this.query = method;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WifiAutojoinSwitch(java.lang.Object obj, java.lang.Class cls, long j, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        java.lang.Object obj2;
        if ((i & 2) != 0) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(java.lang.Class.forName(LISTENER));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            cls = (java.lang.Class) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
        }
        this(obj, cls, (i & 4) != 0 ? 5000L : j);
    }

    public final java.lang.String getMethod() {
        java.lang.reflect.Method method = this.setter;
        if (method != null) {
            return method.getName();
        }
        return null;
    }

    public final com.shilapi.xcertplay.network.WifiScanSwitchResult set(boolean enabled) throws java.lang.Throwable {
        java.lang.Boolean bool;
        java.lang.Object obj;
        java.lang.reflect.Method method = this.setter;
        if (method == null) {
            return com.shilapi.xcertplay.network.WifiScanSwitchResult.UNSUPPORTED;
        }
        try {
            try {
                bool = read$shared();
            } catch (java.lang.SecurityException unused) {
                return com.shilapi.xcertplay.network.WifiScanSwitchResult.DENIED;
            }
        } catch (java.lang.SecurityException e) {
            throw e;
        } catch (java.lang.Exception unused2) {
            bool = null;
        }
        if (!enabled && kotlin.jvm.internal.Intrinsics.areEqual(bool, false)) {
            return com.shilapi.xcertplay.network.WifiScanSwitchResult.ALREADY_OFF;
        }
        java.lang.Object[] objArrArguments = arguments(method, enabled);
        call(method, java.util.Arrays.copyOf(objArrArguments, objArrArguments.length));
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.WifiAutojoinSwitch wifiAutojoinSwitch = this;
            obj = kotlin.Result.constructor-impl(read$shared());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Boolean bool2 = (java.lang.Boolean) (kotlin.Result.isFailure-impl(obj) ? null : obj);
        return (bool2 == null || kotlin.jvm.internal.Intrinsics.areEqual(bool2, java.lang.Boolean.valueOf(enabled))) ? com.shilapi.xcertplay.network.WifiScanSwitchResult.DONE : com.shilapi.xcertplay.network.WifiScanSwitchResult.UNKNOWN;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.shilapi.xcertplay.network.WifiAutojoinSwitch$read$callback$1] */
    public final java.lang.Boolean read$shared() throws java.lang.Throwable {
        java.lang.reflect.Method method = this.query;
        if (method == null) {
            return null;
        }
        final java.lang.Class<?> cls = method.getParameterTypes()[0];
        final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
        final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
        final ?? r5 = new android.os.Binder() { // from class: com.shilapi.xcertplay.network.WifiAutojoinSwitch$read$callback$1
            @Override // android.os.Binder
            protected boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
                if (code != 1) {
                    return super.onTransact(code, data, reply, flags);
                }
                data.enforceInterface(cls.getName());
                atomicReference.set(java.lang.Boolean.valueOf(data.readInt() != 0));
                countDownLatch.countDown();
                return true;
            }
        };
        r5.attachInterface(null, cls.getName());
        java.lang.ClassLoader classLoader = cls.getClassLoader();
        if (classLoader == null) {
            classLoader = getClass().getClassLoader();
        }
        java.lang.Object objNewProxyInstance = java.lang.reflect.Proxy.newProxyInstance(classLoader, new java.lang.Class[]{cls}, new java.lang.reflect.InvocationHandler() { // from class: com.shilapi.xcertplay.network.WifiAutojoinSwitch$$ExternalSyntheticLambda0
            @Override // java.lang.reflect.InvocationHandler
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.reflect.Method method2, java.lang.Object[] objArr) {
                return com.shilapi.xcertplay.network.WifiAutojoinSwitch.read$lambda$6(r5, obj, method2, objArr);
            }
        });
        kotlin.jvm.internal.Intrinsics.checkNotNull(objNewProxyInstance);
        call(method, objNewProxyInstance);
        if (countDownLatch.await(this.queryTimeoutMillis, java.util.concurrent.TimeUnit.MILLISECONDS)) {
            return (java.lang.Boolean) atomicReference.get();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final java.lang.Object read$lambda$6(com.shilapi.xcertplay.network.WifiAutojoinSwitch$read$callback$1 wifiAutojoinSwitch$read$callback$1, java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
        java.lang.String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return "DiPlayAutojoinListener";
                    }
                    break;
                case -1772511108:
                    if (name.equals("asBinder")) {
                        return wifiAutojoinSwitch$read$callback$1;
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
            }
        }
        return null;
    }

    private final void call(java.lang.reflect.Method method, java.lang.Object... args) throws java.lang.Throwable {
        try {
            method.invoke(this.wifi, java.util.Arrays.copyOf(args, args.length));
        } catch (java.lang.reflect.InvocationTargetException e) {
            throw e.getTargetException();
        }
    }

    private final java.lang.Object[] arguments(java.lang.reflect.Method method, boolean enabled) {
        java.lang.Object bundle;
        int length = method.getParameterTypes().length;
        java.lang.Object[] objArr = new java.lang.Object[length];
        for (int i = 0; i < length; i++) {
            java.lang.Class<?> cls = method.getParameterTypes()[i];
            if (kotlin.jvm.internal.Intrinsics.areEqual(cls, BOOLEAN)) {
                bundle = java.lang.Boolean.valueOf(enabled);
            } else {
                bundle = kotlin.jvm.internal.Intrinsics.areEqual(cls, java.lang.String.class) ? SHELL_PACKAGE : new android.os.Bundle();
            }
            objArr[i] = bundle;
        }
        return objArr;
    }

    private final boolean fpVerifyAutojoinSetter(java.lang.reflect.Method method) {
        java.lang.Class<?>[] parameterTypes = method.getParameterTypes();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(method.getName(), "allowAutojoinGlobal")) {
            return false;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(parameterTypes);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.ArraysKt.firstOrNull(parameterTypes), BOOLEAN)) {
            return false;
        }
        java.util.List<java.lang.Class> listDrop = kotlin.collections.ArraysKt.drop(parameterTypes, 1);
        if (!(listDrop instanceof java.util.Collection) || !listDrop.isEmpty()) {
            for (java.lang.Class cls : listDrop) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(cls, java.lang.String.class) && !kotlin.jvm.internal.Intrinsics.areEqual(cls, android.os.Bundle.class)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: compiled from: WifiScanPauseMain.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0015\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/network/WifiAutojoinSwitch$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "LISTENER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SHELL_PACKAGE", "BOOLEAN", "Ljava/lang/Class;", "getBOOLEAN", "()Ljava/lang/Class;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.lang.Class<?> fpFetchBoolean() {
            return com.shilapi.xcertplay.network.WifiAutojoinSwitch.BOOLEAN;
        }
    }

    static {
        java.lang.Class<?> cls = java.lang.Boolean.TYPE;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(cls, "TYPE");
        BOOLEAN = cls;
    }
}
