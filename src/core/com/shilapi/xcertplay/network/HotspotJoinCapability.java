package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotJoinCapability.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u000e\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0001J!\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinCapability;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "read", "Lcom/shilapi/xcertplay/network/HotspotJoinCapability$Snapshot;", "wifi", "registration", "Lcom/shilapi/xcertplay/network/HotspotJoinCapability$Registration;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "read$shared", "DESCRIPTOR", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Snapshot", "Registration", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinCapability {
    private static final java.lang.String DESCRIPTOR = "android.net.wifi.ISoftApCallback";
    public static final com.shilapi.xcertplay.network.HotspotJoinCapability INSTANCE = new com.shilapi.xcertplay.network.HotspotJoinCapability();

    /* JADX INFO: compiled from: HotspotJoinCapability.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinCapability$Registration;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "register", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "callback", "Landroid/os/IInterface;", "unregister", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Registration {
        void register(android.os.IInterface callback);

        void unregister(android.os.IInterface callback);
    }

    /* JADX INFO: compiled from: HotspotJoinCapability.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinCapability$Snapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fiveGhz", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ZLjava/util/Set;)V", "allows", "channel", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Snapshot {
        private final java.util.Set<java.lang.Integer> channels;
        private final boolean fiveGhz;

        public Snapshot(boolean z, java.util.Set<java.lang.Integer> set) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "channels");
            this.fiveGhz = z;
            this.channels = set;
        }

        public final boolean fpOpAllows(int i) {
            if (!this.fiveGhz || this.channels.isEmpty()) {
                return false;
            }
            java.util.Set<java.lang.Integer> set = this.channels;
            if (!(set instanceof java.util.Collection) || !set.isEmpty()) {
                java.util.Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    if (((java.lang.Number) it.next()).intValue() <= 0) {
                        return false;
                    }
                }
            }
            return i == 0 || this.channels.contains(java.lang.Integer.valueOf(i));
        }
    }

    private HotspotJoinCapability() {
    }

    public final com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot read(final java.lang.Object wifi) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wifi, "wifi");
        try {
            java.lang.Class<?> cls = java.lang.Class.forName(DESCRIPTOR);
            final java.lang.reflect.Method method = wifi.getClass().getMethod("registerSoftApCallback", cls);
            final java.lang.reflect.Method method2 = wifi.getClass().getMethod("unregisterSoftApCallback", cls);
            return read$shared$default(this, new com.shilapi.xcertplay.network.HotspotJoinCapability.Registration() { // from class: com.shilapi.xcertplay.network.HotspotJoinCapability.read.1
                @Override // com.shilapi.xcertplay.network.HotspotJoinCapability.Registration
                public void register(android.os.IInterface callback) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
                    method.invoke(wifi, callback);
                }

                @Override // com.shilapi.xcertplay.network.HotspotJoinCapability.Registration
                public void unregister(android.os.IInterface callback) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
                    method2.invoke(wifi, callback);
                }
            }, 0L, 2, null);
        } catch (java.lang.Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot read$shared$default(com.shilapi.xcertplay.network.HotspotJoinCapability hotspotJoinCapability, com.shilapi.xcertplay.network.HotspotJoinCapability.Registration registration, long j, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            j = 2000;
        }
        return hotspotJoinCapability.read$shared(registration, j);
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x010a: MOVE (r15 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:46:0x0109 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.shilapi.xcertplay.network.HotspotJoinCapability$read$binder$1] */
    public final com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot read$shared(com.shilapi.xcertplay.network.HotspotJoinCapability.Registration registration, long timeoutMillis) throws java.lang.Throwable {
        java.lang.Throwable th;
        android.os.IInterface iInterface;
        android.os.IInterface iInterface2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(registration, "registration");
        if (1 > timeoutMillis || timeoutMillis >= 2001) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        boolean z = true;
        final java.util.concurrent.atomic.AtomicBoolean atomicBoolean = new java.util.concurrent.atomic.AtomicBoolean(true);
        android.os.IInterface iInterface3 = null;
        try {
            try {
                java.lang.Class<?> cls = java.lang.Class.forName(DESCRIPTOR);
                java.lang.Class<?> cls2 = java.lang.Class.forName("android.net.wifi.ISoftApCallback$Stub");
                final java.lang.Class<?> cls3 = java.lang.Class.forName("android.net.wifi.SoftApCapability");
                java.lang.reflect.Field declaredField = cls2.getDeclaredField("TRANSACTION_onCapabilityChanged");
                declaredField.setAccessible(true);
                final int i = declaredField.getInt(null);
                java.lang.Object obj = cls3.getField("CREATOR").get(null);
                kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable.Creator<*>");
                final android.os.Parcelable.Creator creator = (android.os.Parcelable.Creator) obj;
                final long j = cls3.getField("SOFTAP_FEATURE_BAND_5G_SUPPORTED").getLong(null);
                final java.util.concurrent.CountDownLatch countDownLatch = new java.util.concurrent.CountDownLatch(1);
                final java.util.concurrent.atomic.AtomicReference atomicReference = new java.util.concurrent.atomic.AtomicReference();
                final ?? r5 = new android.os.Binder() { // from class: com.shilapi.xcertplay.network.HotspotJoinCapability$read$binder$1
                    @Override // android.os.Binder
                    protected boolean onTransact(int transaction, android.os.Parcel data, android.os.Parcel reply, int flags) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
                        if (transaction == 1598968902) {
                            if (reply != null) {
                                reply.writeString("android.net.wifi.ISoftApCallback");
                            }
                            return true;
                        }
                        if (transaction != i || !atomicBoolean.get()) {
                            return true;
                        }
                        try {
                            try {
                                data.enforceInterface("android.net.wifi.ISoftApCallback");
                                java.lang.Object typedObject = data.readTypedObject(creator);
                                if (typedObject == null) {
                                    return true;
                                }
                                data.enforceNoDataAvail();
                                boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(cls3.getMethod("areFeaturesSupported", java.lang.Long.TYPE).invoke(typedObject, java.lang.Long.valueOf(j)), true);
                                java.lang.Object objInvoke = cls3.getMethod("getSupportedChannelList", java.lang.Integer.TYPE).invoke(typedObject, 2);
                                kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                                atomicReference.set(new com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot(zAreEqual, kotlin.collections.ArraysKt.toSet((int[]) objInvoke)));
                            } catch (java.lang.Exception unused) {
                                atomicReference.set(null);
                            }
                            return true;
                        } finally {
                            countDownLatch.countDown();
                        }
                    }
                };
                java.lang.Object objNewProxyInstance = java.lang.reflect.Proxy.newProxyInstance(cls.getClassLoader(), new java.lang.Class[]{cls}, new java.lang.reflect.InvocationHandler() { // from class: com.shilapi.xcertplay.network.HotspotJoinCapability$$ExternalSyntheticLambda0
                    @Override // java.lang.reflect.InvocationHandler
                    public final java.lang.Object invoke(java.lang.Object obj2, java.lang.reflect.Method method, java.lang.Object[] objArr) {
                        return com.shilapi.xcertplay.network.HotspotJoinCapability.read$lambda$1(r5, obj2, method, objArr);
                    }
                });
                kotlin.jvm.internal.Intrinsics.checkNotNull(objNewProxyInstance, "null cannot be cast to non-null type android.os.IInterface");
                iInterface = (android.os.IInterface) objNewProxyInstance;
                try {
                    r5.attachInterface(iInterface, DESCRIPTOR);
                    try {
                        registration.register(iInterface);
                        com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot snapshot = countDownLatch.await(timeoutMillis, java.util.concurrent.TimeUnit.MILLISECONDS) ? (com.shilapi.xcertplay.network.HotspotJoinCapability.Snapshot) atomicReference.get() : null;
                        atomicBoolean.set(false);
                        try {
                            kotlin.Result.Companion companion = kotlin.Result.Companion;
                            com.shilapi.xcertplay.network.HotspotJoinCapability hotspotJoinCapability = this;
                            registration.unregister(iInterface);
                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            return snapshot;
                        } catch (java.lang.Throwable th2) {
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                            return snapshot;
                        }
                    } catch (java.lang.InterruptedException unused) {
                        java.lang.Thread.currentThread().interrupt();
                        atomicBoolean.set(false);
                        if (z && iInterface != null) {
                            try {
                                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                                registration.unregister(iInterface);
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (java.lang.Throwable th3) {
                                kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
                            }
                        }
                        return null;
                    } catch (java.lang.Exception unused2) {
                        atomicBoolean.set(false);
                        if (z && iInterface != null) {
                            try {
                                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                                registration.unregister(iInterface);
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            } catch (java.lang.Throwable th4) {
                                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                            }
                        }
                        return null;
                    }
                } catch (java.lang.InterruptedException unused3) {
                    z = false;
                } catch (java.lang.Exception unused4) {
                    z = false;
                } catch (java.lang.Throwable th5) {
                    th = th5;
                    iInterface3 = iInterface;
                    z = false;
                    atomicBoolean.set(false);
                    if (z) {
                        throw th;
                    }
                    throw th;
                }
            } catch (java.lang.Throwable th6) {
                th = th6;
                iInterface3 = iInterface2;
                atomicBoolean.set(false);
                if (z || iInterface3 == null) {
                    throw th;
                }
                try {
                    kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                    registration.unregister(iInterface3);
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    throw th;
                } catch (java.lang.Throwable th7) {
                    kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th7));
                    throw th;
                }
            }
        } catch (java.lang.InterruptedException unused5) {
            z = false;
            iInterface = null;
        } catch (java.lang.Exception unused6) {
            z = false;
            iInterface = null;
        } catch (java.lang.Throwable th8) {
            th = th8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final java.lang.Object read$lambda$1(com.shilapi.xcertplay.network.HotspotJoinCapability$read$binder$1 hotspotJoinCapability$read$binder$1, java.lang.Object obj, java.lang.reflect.Method method, java.lang.Object[] objArr) {
        java.lang.String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return "DiPlaySoftApCallback";
                    }
                    break;
                case -1772511108:
                    if (name.equals("asBinder")) {
                        return hotspotJoinCapability$read$binder$1;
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
}
