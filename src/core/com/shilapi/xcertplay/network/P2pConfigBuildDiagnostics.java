package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: P2pConfigBuildDiagnostics.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0004\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000f¢\u0006\u0002\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J*\u0010\u0016\u001a\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0002J \u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pConfigBuildDiagnostics;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "build", "T", "sdkInt", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "selection", "Lcom/shilapi/xcertplay/network/P2pCreationRequest;", "diagnostic", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "create", "Lkotlin/Function0;", "(ILcom/shilapi/xcertplay/network/P2pCreationRequest;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isKnownApi29BuilderFailure", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isKnownApi29BuilderFailure$shared", "emit", "message", "context", "stage", "describe", "identifier", "value", "limit", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class P2pConfigBuildDiagnostics {
    public static final com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics INSTANCE = new com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics();

    private P2pConfigBuildDiagnostics() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String build$lambda$0(int i, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest) {
        return INSTANCE.context("begin", i, p2pCreationRequest);
    }

    public final <T> T build(final int sdkInt, final com.shilapi.xcertplay.network.P2pCreationRequest selection, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> diagnostic, kotlin.jvm.functions.Function0<? extends T> create) throws com.shilapi.xcertplay.network.P2pConfigBuildCompatibilityFailure {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(selection, "selection");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diagnostic, "diagnostic");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(create, "create");
        emit(diagnostic, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics.build$lambda$0(sdkInt, selection);
            }
        });
        try {
            T t = (T) create.invoke();
            emit(diagnostic, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics$$ExternalSyntheticLambda1
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics.build$lambda$1(sdkInt, selection);
                }
            });
            return t;
        } catch (java.lang.Throwable th) {
            emit(diagnostic, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics$$ExternalSyntheticLambda2
                public final java.lang.Object invoke() {
                    return com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics.build$lambda$2(sdkInt, selection, th);
                }
            });
            if (isKnownApi29BuilderFailure$shared(sdkInt, th)) {
                emit(diagnostic, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics$$ExternalSyntheticLambda3
                    public final java.lang.Object invoke() {
                        return com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics.build$lambda$3(sdkInt, selection);
                    }
                });
                kotlin.jvm.internal.Intrinsics.checkNotNull(th, "null cannot be cast to non-null type java.lang.NoSuchMethodError");
                throw new com.shilapi.xcertplay.network.P2pConfigBuildCompatibilityFailure(th);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String build$lambda$1(int i, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest) {
        return INSTANCE.context("complete", i, p2pCreationRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String build$lambda$2(int i, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest, java.lang.Throwable th) throws java.io.IOException {
        com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics p2pConfigBuildDiagnostics = INSTANCE;
        return p2pConfigBuildDiagnostics.context("failed", i, p2pCreationRequest) + " " + p2pConfigBuildDiagnostics.describe(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String build$lambda$3(int i, com.shilapi.xcertplay.network.P2pCreationRequest p2pCreationRequest) {
        return INSTANCE.context("compatibility", i, p2pCreationRequest) + " reason=config_get_network_name fallback=guarded_system_default";
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public final boolean isKnownApi29BuilderFailure$shared(int sdkInt, java.lang.Throwable error) {
        java.lang.Object obj;
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(error, com.shilapi.xcertplay.MapEmbedService.KEY_ERROR);
        if (sdkInt != 29 || !(error instanceof java.lang.NoSuchMethodError)) {
            return false;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics p2pConfigBuildDiagnostics = this;
            java.lang.String message = error.getMessage();
            if (message == null) {
                z = false;
            } else {
                if (kotlin.text.StringsKt.startsWith$default(message, "No virtual method getNetworkName()Ljava/lang/String; in class Landroid/net/wifi/p2p/WifiP2pConfig;", false, 2, (java.lang.Object) null)) {
                    java.lang.StackTraceElement[] stackTrace = ((java.lang.NoSuchMethodError) error).getStackTrace();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    java.lang.StackTraceElement stackTraceElement = (java.lang.StackTraceElement) kotlin.collections.ArraysKt.firstOrNull(stackTrace);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(stackTraceElement != null ? stackTraceElement.getClassName() : null, "android.net.wifi.p2p.WifiP2pConfig$Builder")) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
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

    private final void emit(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> diagnostic, kotlin.jvm.functions.Function0<java.lang.String> message) {
        try {
            diagnostic.invoke(message.invoke());
        } catch (java.lang.Throwable unused) {
        }
    }

    private final java.lang.String context(java.lang.String stage, int sdkInt, com.shilapi.xcertplay.network.P2pCreationRequest selection) {
        com.shilapi.xcertplay.network.P2pCreationMode mode = selection.getMode();
        java.lang.Object objFpFetchFrequencyMHz = selection.fpFetchFrequencyMHz();
        if (objFpFetchFrequencyMHz == null) {
            objFpFetchFrequencyMHz = "unknown";
        }
        return "P2P_CONFIG_DIAGNOSTIC stage=" + stage + " api=" + sdkInt + " mode=" + mode + " frequencyMHz=" + objFpFetchFrequencyMHz;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00df  */
    private final java.lang.String describe(java.lang.Throwable error) throws java.io.IOException {
        java.lang.Object obj;
        java.lang.String str;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        loop0: for (java.lang.Throwable cause = error; arrayList.size() < 3 && cause != null; cause = cause.getCause()) {
            java.util.ArrayList arrayList2 = arrayList;
            if (!(arrayList2 instanceof java.util.Collection) || !arrayList2.isEmpty()) {
                java.util.Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    if (((java.lang.Throwable) it.next()) == cause) {
                        break loop0;
                    }
                }
            }
            arrayList.add(cause);
        }
        java.util.ArrayList arrayList3 = arrayList;
        java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(arrayList3, "/", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics.describe$lambda$6((java.lang.Throwable) obj2);
            }
        }, 30, (java.lang.Object) null);
        java.util.Iterator it2 = kotlin.sequences.SequencesKt.flatMap(kotlin.collections.CollectionsKt.asSequence(arrayList3), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics$$ExternalSyntheticLambda5
            public final java.lang.Object invoke(java.lang.Object obj2) {
                return com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics.describe$lambda$7((java.lang.Throwable) obj2);
            }
        }).iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                break;
            }
            java.lang.Object next = it2.next();
            java.lang.StackTraceElement stackTraceElement = (java.lang.StackTraceElement) next;
            java.lang.String className = stackTraceElement.getClassName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            if (!kotlin.text.StringsKt.startsWith$default(className, "android.net.wifi.p2p.", false, 2, (java.lang.Object) null)) {
                java.lang.String className2 = stackTraceElement.getClassName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                if (kotlin.text.StringsKt.startsWith$default(className2, "com.shilapi.xcertplay.network.", false, 2, (java.lang.Object) null)) {
                }
            }
            obj = next;
            break;
        }
        java.lang.StackTraceElement stackTraceElement2 = (java.lang.StackTraceElement) obj;
        if (stackTraceElement2 != null) {
            com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics p2pConfigBuildDiagnostics = INSTANCE;
            java.lang.String className3 = stackTraceElement2.getClassName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(className3, "getClassName(...)");
            java.lang.String strIdentifier = p2pConfigBuildDiagnostics.identifier(className3, 128);
            java.lang.String methodName = stackTraceElement2.getMethodName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
            str = strIdentifier + "." + p2pConfigBuildDiagnostics.identifier(methodName, 64) + ":" + stackTraceElement2.getLineNumber();
            if (str == null) {
                str = "unavailable";
            }
        } else {
            str = "unavailable";
        }
        java.lang.String simpleName = error.getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return "failureClass=" + identifier(simpleName, 64) + " causes=" + strJoinToString$default + " at=" + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence describe$lambda$6(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.network.P2pConfigBuildDiagnostics p2pConfigBuildDiagnostics = INSTANCE;
        java.lang.String simpleName = th.getClass().getSimpleName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return p2pConfigBuildDiagnostics.identifier(simpleName, 64);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.sequences.Sequence describe$lambda$7(java.lang.Throwable th) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(th, com.shilapi.xcertplay.AppLocale.ITALIAN);
        java.lang.StackTraceElement[] stackTrace = th.getStackTrace();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        return kotlin.collections.ArraysKt.asSequence(stackTrace);
    }

    private final java.lang.String identifier(java.lang.String value, int limit) throws java.io.IOException {
        java.lang.String strTake = kotlin.text.StringsKt.take(value, limit);
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        int length = strTake.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strTake.charAt(i);
            if (('A' <= cCharAt && cCharAt < '[') || (('a' <= cCharAt && cCharAt < '{') || (('0' <= cCharAt && cCharAt < ':') || cCharAt == '.' || cCharAt == '_' || cCharAt == '$'))) {
                sb.append(cCharAt);
            }
        }
        java.lang.String string = sb.toString();
        if (string.length() == 0) {
            string = "unknown";
        }
        return string;
    }
}
