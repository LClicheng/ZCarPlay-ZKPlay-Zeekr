package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: PlatformTetheringStart.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001(B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nJ*\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u0012Ji\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00012\u0010\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0018\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u001a2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\f0\u0012H\u0000¢\u0006\u0002\b\u001bJ \u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u001aH\u0002J\b\u0010\"\u001a\u00020\bH\u0002J\u0015\u0010#\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b&R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00130\u001eX\u0080\u0004¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u000e\u0010'\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/network/PlatformTetheringStart;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "candidates", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/network/PlatformTetheringStart$Candidate;", "supported", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sdk", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "start", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "receiver", "Landroid/os/ResultReceiver;", "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "invoke", "service", "owners", "Ljava/lang/Class;", "packageName", "failures", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "invoke$shared", "connectivityService", "HIDDEN_API_EXEMPTIONS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getHIDDEN_API_EXEMPTIONS$shared", "()[Ljava/lang/String;", "[Ljava/lang/String;", "exemptHiddenApis", "describe", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "describe$shared", "TETHERING_WIFI", "Candidate", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlatformTetheringStart {
    private static final java.lang.String[] HIDDEN_API_EXEMPTIONS;
    public static final com.shilapi.xcertplay.network.PlatformTetheringStart INSTANCE = new com.shilapi.xcertplay.network.PlatformTetheringStart();
    private static final int TETHERING_WIFI = 0;
    private static final java.util.List<com.shilapi.xcertplay.network.PlatformTetheringStart.Candidate> candidates;

    public final boolean supported(int sdk) {
        return 26 <= sdk && sdk < 30;
    }

    /* JADX INFO: compiled from: PlatformTetheringStart.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B[\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012@\u0010\u0005\u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u0006¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fRK\u0010\u0005\u001a<\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/network/PlatformTetheringStart$Candidate;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "types", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/lang/Class;", "arguments", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "receiver", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "packageName", "<init>", "([Ljava/lang/Class;Lkotlin/jvm/functions/Function2;)V", "getTypes", "()[Ljava/lang/Class;", "[Ljava/lang/Class;", "getArguments", "()Lkotlin/jvm/functions/Function2;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Candidate {
        private final kotlin.jvm.functions.Function2<java.lang.Object, java.lang.String, java.lang.Object[]> arguments;
        private final java.lang.Class<?>[] types;

        /* JADX WARN: Multi-variable type inference failed */
        public Candidate(java.lang.Class<?>[] clsArr, kotlin.jvm.functions.Function2<java.lang.Object, ? super java.lang.String, java.lang.Object[]> function2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(clsArr, "types");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "arguments");
            this.types = clsArr;
            this.arguments = function2;
        }

        public final kotlin.jvm.functions.Function2<java.lang.Object, java.lang.String, java.lang.Object[]> getArguments() {
            return this.arguments;
        }

        public final java.lang.Class<?>[] getTypes() {
            return this.types;
        }
    }

    private PlatformTetheringStart() {
    }

    static {
        java.lang.Class cls = java.lang.Integer.TYPE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(cls);
        java.lang.Class cls2 = java.lang.Boolean.TYPE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(cls2);
        java.lang.Class cls3 = java.lang.Integer.TYPE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(cls3);
        java.lang.Class cls4 = java.lang.Boolean.TYPE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(cls4);
        candidates = kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.network.PlatformTetheringStart.Candidate[]{new com.shilapi.xcertplay.network.PlatformTetheringStart.Candidate(new java.lang.Class[]{cls, android.os.ResultReceiver.class, cls2, java.lang.String.class}, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.network.PlatformTetheringStart$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.network.PlatformTetheringStart.candidates$lambda$0(obj, (java.lang.String) obj2);
            }
        }), new com.shilapi.xcertplay.network.PlatformTetheringStart.Candidate(new java.lang.Class[]{cls3, android.os.ResultReceiver.class, cls4}, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.network.PlatformTetheringStart$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return com.shilapi.xcertplay.network.PlatformTetheringStart.candidates$lambda$1(obj, (java.lang.String) obj2);
            }
        })});
        HIDDEN_API_EXEMPTIONS = new java.lang.String[]{"Landroid/net/IConnectivityManager", "Landroid/net/ConnectivityManager;->mService", "Landroid/os/ServiceManager;"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object[] candidates$lambda$0(java.lang.Object obj, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "packageName");
        return new java.lang.Object[]{0, obj, false, str};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Object[] candidates$lambda$1(java.lang.Object obj, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<unused var>");
        return new java.lang.Object[]{0, obj, false};
    }

    public static /* synthetic */ boolean supported$default(com.shilapi.xcertplay.network.PlatformTetheringStart platformTetheringStart, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = android.os.Build.VERSION.SDK_INT;
        }
        return platformTetheringStart.supported(i);
    }

    public final void start(android.content.Context context, android.os.ResultReceiver receiver, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) throws java.lang.NoSuchMethodException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(receiver, "receiver");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (start$attempt(context, arrayList, receiver, log)) {
            return;
        }
        int i = android.os.Build.VERSION.SDK_INT;
        if (28 <= i && i < 30 && fpOpExemptHiddenApis()) {
            log.invoke("car hotspot start: retrying with the hidden API exemption");
            if (start$attempt(context, arrayList, receiver, log)) {
                return;
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        log.invoke("car hotspot start unavailable: " + kotlin.collections.CollectionsKt.joinToString$default(arrayList2, "; ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null));
        throw new java.lang.NoSuchMethodException("startTethering unavailable: " + kotlin.collections.CollectionsKt.joinToString$default(arrayList2, "; ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final boolean start$attempt(android.content.Context context, java.util.List<java.lang.String> list, android.os.ResultReceiver resultReceiver, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        java.lang.Object obj;
        java.lang.Object objFpConnectivitySvc = INSTANCE.fpConnectivitySvc(context, list);
        if (objFpConnectivitySvc == null) {
            return false;
        }
        java.lang.Class<?>[] clsArr = new java.lang.Class[2];
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(java.lang.Class.forName("android.net.IConnectivityManager"));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            list.add("IConnectivityManager: " + INSTANCE.describe$shared(th2));
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        clsArr[0] = obj;
        clsArr[1] = objFpConnectivitySvc.getClass();
        java.util.List<? extends java.lang.Class<?>> listListOfNotNull = kotlin.collections.CollectionsKt.listOfNotNull(clsArr);
        com.shilapi.xcertplay.network.PlatformTetheringStart platformTetheringStart = INSTANCE;
        java.util.List<com.shilapi.xcertplay.network.PlatformTetheringStart.Candidate> list2 = candidates;
        java.lang.String packageName = context.getPackageName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return platformTetheringStart.invoke$shared(objFpConnectivitySvc, listListOfNotNull, list2, resultReceiver, packageName, list, function1);
    }

    public final boolean invoke$shared(java.lang.Object service, java.util.List<? extends java.lang.Class<?>> owners, java.util.List<com.shilapi.xcertplay.network.PlatformTetheringStart.Candidate> candidates2, java.lang.Object receiver, java.lang.String packageName, java.util.List<java.lang.String> failures, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) throws java.lang.reflect.InvocationTargetException {
        java.lang.Object obj = service;
        java.lang.String str = packageName;
        java.util.List<java.lang.String> list = failures;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(obj, "service");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(owners, "owners");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(candidates2, "candidates");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "failures");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        java.util.Iterator<? extends java.lang.Class<?>> it = owners.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                return false;
            }
            java.lang.Class<?> next = it.next();
            for (com.shilapi.xcertplay.network.PlatformTetheringStart.Candidate candidate : candidates2) {
                java.lang.String str2 = next.getName() + ".startTethering/" + candidate.getTypes().length;
                try {
                    java.lang.Class<?>[] types = candidate.getTypes();
                    java.lang.reflect.Method method = next.getMethod("startTethering", (java.lang.Class[]) java.util.Arrays.copyOf(types, types.length));
                    kotlin.jvm.internal.Intrinsics.checkNotNull(method);
                    java.lang.Object[] objArr = (java.lang.Object[]) candidate.getArguments().invoke(receiver, str);
                    boolean z2 = true;
                    java.util.Iterator it2 = kotlin.collections.CollectionsKt.listOf(new java.lang.Boolean[]{java.lang.Boolean.valueOf(z), true}).iterator();
                    while (it2.hasNext()) {
                        boolean zBooleanValue = ((java.lang.Boolean) it2.next()).booleanValue();
                        if (zBooleanValue) {
                            try {
                                method.setAccessible(z2);
                            } catch (java.lang.IllegalAccessException e) {
                                z2 = true;
                                java.util.List<java.lang.String> list2 = failures;
                                java.lang.String str3 = zBooleanValue ? " (accessible)" : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                list2.add(str2 + str3 + ": " + describe$shared(e));
                                obj = service;
                                list = failures;
                            } catch (java.lang.SecurityException e2) {
                                z2 = true;
                                java.util.List<java.lang.String> list3 = list;
                                java.lang.String str4 = zBooleanValue ? " (accessible)" : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                list3.add(str2 + str4 + ": " + describe$shared(e2));
                                obj = service;
                                list = failures;
                            } catch (java.lang.reflect.InvocationTargetException e3) {
                                java.lang.Throwable targetException = e3.getTargetException();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(targetException, "getTargetException(...)");
                                log.invoke("car hotspot start: " + str2 + " rejected by the system: " + describe$shared(targetException));
                                throw e3;
                            }
                        }
                        method.invoke(obj, java.util.Arrays.copyOf(objArr, objArr.length));
                        log.invoke("car hotspot start: called " + str2 + (zBooleanValue ? " (accessible)" : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO));
                        return true;
                    }
                } catch (java.lang.ReflectiveOperationException e4) {
                    failures.add(str2 + ": " + describe$shared(e4));
                } catch (java.lang.SecurityException e5) {
                    failures.add(str2 + ": " + describe$shared(e5));
                }
                obj = service;
                z = z;
                str = packageName;
                list = failures;
            }
            obj = service;
            str = packageName;
            list = failures;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x00ae, please report this as an issue */
    private final java.lang.Object fpConnectivitySvc(android.content.Context context, java.util.List<java.lang.String> list) {
        java.lang.Object obj;
        java.lang.Throwable th;
        android.net.ConnectivityManager connectivityManager = (android.net.ConnectivityManager) context.getSystemService(android.net.ConnectivityManager.class);
        try {
            java.lang.reflect.Field declaredField = android.net.ConnectivityManager.class.getDeclaredField("mService");
            declaredField.setAccessible(true);
            java.lang.Object obj2 = declaredField.get(connectivityManager);
            if (obj2 == null) {
                list.add("ConnectivityManager.mService: empty");
            }
            return obj2;
        } catch (java.lang.ReflectiveOperationException e) {
            list.add("ConnectivityManager.mService: " + describe$shared(e));
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                java.lang.Object objInvoke = java.lang.Class.forName("android.os.ServiceManager").getMethod("getService", java.lang.String.class).invoke(null, "connectivity");
                kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.os.IBinder");
                obj = kotlin.Result.constructor-impl(java.lang.Class.forName("android.net.IConnectivityManager$Stub").getMethod("asInterface", android.os.IBinder.class).invoke(null, (android.os.IBinder) objInvoke));
            } catch (java.lang.Throwable th2) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
            }
            th = kotlin.Result.exceptionOrNull-impl(obj);
            if (th != null) {
                list.add("ServiceManager connectivity: " + INSTANCE.describe$shared(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                return null;
            }
            return obj;
        } catch (java.lang.SecurityException e2) {
            list.add("ConnectivityManager.mService: " + describe$shared(e2));
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            java.lang.Object objInvoke2 = java.lang.Class.forName("android.os.ServiceManager").getMethod("getService", java.lang.String.class).invoke(null, "connectivity");
            kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type android.os.IBinder");
            obj = kotlin.Result.constructor-impl(java.lang.Class.forName("android.net.IConnectivityManager$Stub").getMethod("asInterface", android.os.IBinder.class).invoke(null, (android.os.IBinder) objInvoke2));
            th = kotlin.Result.exceptionOrNull-impl(obj);
            if (th != null) {
                list.add("ServiceManager connectivity: " + INSTANCE.describe$shared(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                return null;
            }
            return obj;
        }
    }

    public final java.lang.String[] getHIDDEN_API_EXEMPTIONS$shared() {
        return HIDDEN_API_EXEMPTIONS;
    }

    private final boolean fpOpExemptHiddenApis() {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.PlatformTetheringStart platformTetheringStart = this;
            java.lang.reflect.Method declaredMethod = java.lang.Class.class.getDeclaredMethod("forName", java.lang.String.class);
            java.lang.reflect.Method declaredMethod2 = java.lang.Class.class.getDeclaredMethod("getDeclaredMethod", java.lang.String.class, new java.lang.Class[0].getClass());
            java.lang.Object objInvoke = declaredMethod.invoke(null, "dalvik.system.VMRuntime");
            kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
            java.lang.Class cls = (java.lang.Class) objInvoke;
            java.lang.Object objInvoke2 = declaredMethod2.invoke(cls, "getRuntime", null);
            kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type java.lang.reflect.Method");
            java.lang.Object objInvoke3 = declaredMethod2.invoke(cls, "setHiddenApiExemptions", new java.lang.Class[]{java.lang.String[].class});
            kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke3, "null cannot be cast to non-null type java.lang.reflect.Method");
            ((java.lang.reflect.Method) objInvoke3).invoke(((java.lang.reflect.Method) objInvoke2).invoke(null, null), HIDDEN_API_EXEMPTIONS);
            obj = kotlin.Result.constructor-impl(true);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    public final java.lang.String describe$shared(java.lang.Throwable error) {
        java.lang.Throwable cause;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        java.lang.reflect.InvocationTargetException invocationTargetException = error instanceof java.lang.reflect.InvocationTargetException ? (java.lang.reflect.InvocationTargetException) error : null;
        if (invocationTargetException == null || (cause = invocationTargetException.getTargetException()) == null) {
            cause = error.getCause();
        }
        java.lang.String simpleName = error.getClass().getSimpleName();
        java.lang.String message = error.getMessage();
        java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        if (message != null) {
            str = ": " + kotlin.text.StringsKt.take(message, com.shilapi.xcertplay.airplay.CarPlayDisplayScale.MAX_PERCENT);
            if (str == null) {
                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
        } else {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if (cause != null) {
            java.lang.Throwable th = cause != error ? cause : null;
            if (th != null) {
                java.lang.String str3 = " <- " + th.getClass().getSimpleName();
                if (str3 != null) {
                    str2 = str3;
                }
            }
        }
        return simpleName + str + str2;
    }
}
