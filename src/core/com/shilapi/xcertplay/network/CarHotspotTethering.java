package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: CarHotspotTethering.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001'B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\u0007J:\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\tH\u0002J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J5\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e2\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001dH\u0000¢\u0006\u0002\b\u001eJU\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00140\u0012H\u0000¢\u0006\u0002\b#Je\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00140\u0012H\u0000¢\u0006\u0002\b#J`\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u00102\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000e2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00140\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotTethering;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "startupLock", "Ljava/util/concurrent/locks/ReentrantLock;", "permitted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "appStartSupported", "enable", "Lcom/shilapi/xcertplay/network/CarHotspotTethering$Result;", "isCancelled", "Lkotlin/Function0;", "timeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "log", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shellTetheringHelper", "describe", com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "describe$shared", "stateWithAdbObservation", "platformState", "observation", "Ljava/util/concurrent/atomic/AtomicReference;", "stateWithAdbObservation$shared", "canWrite", "isEnabled", "start", "Landroid/os/ResultReceiver;", "enable$shared", "startFallback", "enableUntil", "deadline", "Result", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarHotspotTethering {
    public static final com.shilapi.xcertplay.network.CarHotspotTethering INSTANCE = new com.shilapi.xcertplay.network.CarHotspotTethering();
    private static final java.util.concurrent.locks.ReentrantLock startupLock = new java.util.concurrent.locks.ReentrantLock();

    private CarHotspotTethering() {
    }

    /* JADX INFO: compiled from: CarHotspotTethering.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/network/CarHotspotTethering$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "diagnostic", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDiagnostic", "()Ljava/lang/String;", "READY", "PERMISSION_REQUIRED", "UNSUPPORTED", "FAILED", "TIMED_OUT", "CANCELLED", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Result {
        READY("Car hotspot is on"),
        PERMISSION_REQUIRED("Hotspot control permission is missing"),
        UNSUPPORTED("This firmware does not support automatic hotspot startup"),
        FAILED("The car could not start its hotspot"),
        TIMED_OUT("Timed out waiting for the car hotspot"),
        CANCELLED("Hotspot startup was cancelled");

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
        private final java.lang.String diagnostic;

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.network.CarHotspotTethering.Result> getEntries() {
            return $ENTRIES;
        }

        Result(java.lang.String str) {
            this.diagnostic = str;
        }

        public final java.lang.String getDiagnostic() {
            return this.diagnostic;
        }
    }

    public final boolean permitted(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return android.provider.Settings.System.canWrite(context);
    }

    public final boolean fpClientLaunchSupported() {
        return com.shilapi.xcertplay.network.PlatformTetheringStart.supported$default(com.shilapi.xcertplay.network.PlatformTetheringStart.INSTANCE, 0, 1, null);
    }

    public static /* synthetic */ com.shilapi.xcertplay.network.CarHotspotTethering.Result enable$default(com.shilapi.xcertplay.network.CarHotspotTethering carHotspotTethering, android.content.Context context, kotlin.jvm.functions.Function0 function0, long j, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            j = 15000;
        }
        return carHotspotTethering.enable(context, function0, j, function1);
    }

    public final com.shilapi.xcertplay.network.CarHotspotTethering.Result enable(final android.content.Context context, final kotlin.jvm.functions.Function0<java.lang.Boolean> isCancelled, long timeoutMillis, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> log) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(log, "log");
        final long jNanoTime = java.lang.System.nanoTime() + (timeoutMillis * 1000000);
        final java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> atomicReference = new java.util.concurrent.atomic.AtomicReference<>();
        com.shilapi.xcertplay.network.CarHotspotTethering.Result resultFpActivateUntil = fpActivateUntil(jNanoTime, isCancelled, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotTethering$$ExternalSyntheticLambda3
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.CarHotspotTethering.enable$lambda$7(context));
            }
        }, stateWithAdbObservation$shared(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotTethering$$ExternalSyntheticLambda4
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotTethering.enable$lambda$8(context);
            }
        }, atomicReference), new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotTethering$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.CarHotspotTethering.enable$lambda$6(jNanoTime, isCancelled, context, log, atomicReference));
            }
        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.CarHotspotTethering$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.CarHotspotTethering.enable$lambda$0(context, log, (android.os.ResultReceiver) obj);
            }
        });
        if (resultFpActivateUntil != com.shilapi.xcertplay.network.CarHotspotTethering.Result.READY && resultFpActivateUntil != com.shilapi.xcertplay.network.CarHotspotTethering.Result.CANCELLED) {
            java.lang.Object objIsEnabled = com.shilapi.xcertplay.network.CarHotspotStatus.INSTANCE.isEnabled(context);
            if (objIsEnabled == null) {
                objIsEnabled = "unknown";
            }
            log.invoke("car hotspot: Android state=" + objIsEnabled + " writeSettings=" + INSTANCE.permitted(context));
        }
        log.invoke("car hotspot auto-enable: " + resultFpActivateUntil.getDiagnostic());
        return resultFpActivateUntil;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit enable$lambda$0(android.content.Context context, kotlin.jvm.functions.Function1 function1, android.os.ResultReceiver resultReceiver) throws java.lang.Exception {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(resultReceiver, "receiver");
        try {
            com.shilapi.xcertplay.network.PlatformTetheringStart.INSTANCE.start(context, resultReceiver, function1);
            return kotlin.Unit.INSTANCE;
        } catch (java.lang.Exception e) {
            function1.invoke("car hotspot: Android start request failed " + INSTANCE.describe$shared(e));
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enable$lambda$6(final long j, final kotlin.jvm.functions.Function0 function0, final android.content.Context context, final kotlin.jvm.functions.Function1 function1, final java.util.concurrent.atomic.AtomicReference atomicReference) {
        final java.util.concurrent.atomic.AtomicReference atomicReference2 = new java.util.concurrent.atomic.AtomicReference();
        return com.shilapi.xcertplay.network.CarHotspotAdbFallback.INSTANCE.bounded$shared(j, function0, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotTethering$$ExternalSyntheticLambda5
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotTethering.enable$lambda$6$lambda$1(atomicReference2);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotTethering$$ExternalSyntheticLambda6
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.network.CarHotspotTethering.enable$lambda$6$lambda$5(context, atomicReference2, function0, j, function1, atomicReference));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit enable$lambda$6$lambda$1(java.util.concurrent.atomic.AtomicReference atomicReference) {
        com.shilapi.xcertplay.adb.LocalAdb localAdb = (com.shilapi.xcertplay.adb.LocalAdb) atomicReference.get();
        if (localAdb != null) {
            localAdb.fpAbortQueuedOperations();
        }
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final boolean enable$lambda$6$lambda$5(final android.content.Context context, java.util.concurrent.atomic.AtomicReference atomicReference, kotlin.jvm.functions.Function0 function0, long j, kotlin.jvm.functions.Function1 function1, java.util.concurrent.atomic.AtomicReference atomicReference2) {
        kotlin.jvm.functions.Function1 function2;
        com.shilapi.xcertplay.adb.LocalAdb localAdb = new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null);
        atomicReference.set(localAdb);
        com.shilapi.xcertplay.adb.LocalAdb localAdb2 = localAdb;
        try {
            boolean zStart = false;
            com.shilapi.xcertplay.adb.LocalAdb.Access accessConnect = (((java.lang.Boolean) function0.invoke()).booleanValue() || java.lang.Thread.currentThread().isInterrupted() || java.lang.System.nanoTime() >= j) ? null : localAdb.connect(false);
            if (accessConnect == null || accessConnect == com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                function2 = function1;
            } else {
                function2 = function1;
                function2.invoke("car hotspot: ADB access=" + accessConnect);
            }
            if (accessConnect == com.shilapi.xcertplay.adb.LocalAdb.Access.READY && (zStart = com.shilapi.xcertplay.network.CarHotspotAdbFallback.INSTANCE.start(j, function0, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotTethering$$ExternalSyntheticLambda0
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.network.CarHotspotTethering.enable$lambda$6$lambda$5$lambda$4$lambda$2(context);
                }
            }, new com.shilapi.xcertplay.network.CarHotspotTethering$enable$startAdb$1$2$1$2(localAdb), function2, INSTANCE.fpHostTetheringUtil(context)))) {
                atomicReference2.set(true);
            }
            kotlin.io.CloseableKt.closeFinally(localAdb2, (java.lang.Throwable) null);
            return zStart;
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(localAdb2, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean enable$lambda$6$lambda$5$lambda$4$lambda$2(android.content.Context context) {
        return com.shilapi.xcertplay.network.CarHotspotStatus.INSTANCE.isEnabled(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean enable$lambda$7(android.content.Context context) {
        return INSTANCE.permitted(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean enable$lambda$8(android.content.Context context) {
        return com.shilapi.xcertplay.network.CarHotspotStatus.INSTANCE.isEnabled(context);
    }

    private final java.lang.String fpHostTetheringUtil(android.content.Context context) {
        return com.shilapi.xcertplay.network.CarHotspotStartMain.INSTANCE.command(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.adbHelperClasspath(context));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    public final java.lang.String describe$shared(java.lang.Throwable error) {
        java.lang.Throwable targetException;
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        java.lang.reflect.InvocationTargetException invocationTargetException = error instanceof java.lang.reflect.InvocationTargetException ? (java.lang.reflect.InvocationTargetException) error : null;
        if (invocationTargetException == null || (targetException = invocationTargetException.getTargetException()) == null) {
            targetException = error;
        }
        java.lang.String simpleName = targetException.getClass().getSimpleName();
        java.lang.String message = targetException.getMessage();
        if (message != null) {
            str = ": " + kotlin.text.StringsKt.take(message, 100);
            if (str == null) {
                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
        } else {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String str2 = simpleName + str;
        if (targetException == error) {
            return str2;
        }
        return error.getClass().getSimpleName() + " caused by " + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Boolean stateWithAdbObservation$lambda$11(kotlin.jvm.functions.Function0 function0, java.util.concurrent.atomic.AtomicReference atomicReference) {
        java.lang.Boolean bool = (java.lang.Boolean) function0.invoke();
        return bool == null ? (java.lang.Boolean) atomicReference.get() : bool;
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> stateWithAdbObservation$shared(final kotlin.jvm.functions.Function0<java.lang.Boolean> platformState, final java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> observation) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(platformState, "platformState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(observation, "observation");
        return new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.CarHotspotTethering$$ExternalSyntheticLambda7
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.CarHotspotTethering.stateWithAdbObservation$lambda$11(platformState, observation);
            }
        };
    }

    public final com.shilapi.xcertplay.network.CarHotspotTethering.Result enable$shared(long timeoutMillis, kotlin.jvm.functions.Function0<java.lang.Boolean> isCancelled, kotlin.jvm.functions.Function0<java.lang.Boolean> canWrite, kotlin.jvm.functions.Function0<java.lang.Boolean> isEnabled, kotlin.jvm.functions.Function1<? super android.os.ResultReceiver, kotlin.Unit> start) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canWrite, "canWrite");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(start, "start");
        return enable$shared(timeoutMillis, isCancelled, canWrite, isEnabled, null, start);
    }

    public final com.shilapi.xcertplay.network.CarHotspotTethering.Result enable$shared(long timeoutMillis, kotlin.jvm.functions.Function0<java.lang.Boolean> isCancelled, kotlin.jvm.functions.Function0<java.lang.Boolean> canWrite, kotlin.jvm.functions.Function0<java.lang.Boolean> isEnabled, kotlin.jvm.functions.Function0<java.lang.Boolean> startFallback, kotlin.jvm.functions.Function1<? super android.os.ResultReceiver, kotlin.Unit> start) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(canWrite, "canWrite");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(start, "start");
        return fpActivateUntil(java.lang.System.nanoTime() + (timeoutMillis * 1000000), isCancelled, canWrite, isEnabled, startFallback, start);
    }

    private static final com.shilapi.xcertplay.network.CarHotspotTethering.Result enableUntil$stopped(kotlin.jvm.functions.Function0<java.lang.Boolean> function0, long j) {
        if (((java.lang.Boolean) function0.invoke()).booleanValue() || java.lang.Thread.currentThread().isInterrupted()) {
            return com.shilapi.xcertplay.network.CarHotspotTethering.Result.CANCELLED;
        }
        if (java.lang.System.nanoTime() >= j) {
            return com.shilapi.xcertplay.network.CarHotspotTethering.Result.TIMED_OUT;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x016d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x016e, code lost:
    
        com.shilapi.xcertplay.network.CarHotspotTethering.startupLock.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0173, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.shilapi.xcertplay.network.CarHotspotTethering.Result fpActivateUntil(long r16, kotlin.jvm.functions.Function0<java.lang.Boolean> r18, kotlin.jvm.functions.Function0<java.lang.Boolean> r19, kotlin.jvm.functions.Function0<java.lang.Boolean> r20, kotlin.jvm.functions.Function0<java.lang.Boolean> r21, kotlin.jvm.functions.Function1<? super android.os.ResultReceiver, kotlin.Unit> r22) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.network.CarHotspotTethering.fpActivateUntil(long, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):com.shilapi.xcertplay.network.CarHotspotTethering$Result");
    }

    private static final boolean enableUntil$fallback(kotlin.jvm.functions.Function0<java.lang.Boolean> function0, kotlin.jvm.functions.Function0<java.lang.Boolean> function1, long j) {
        if (enableUntil$stopped(function1, j) == null && function0 != null) {
            try {
                return ((java.lang.Boolean) function0.invoke()).booleanValue();
            } catch (java.lang.Exception e) {
                if (e instanceof java.lang.InterruptedException) {
                    java.lang.Thread.currentThread().interrupt();
                }
            }
        }
        return false;
    }
}
