package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: CarPlayCallWatchOwnership.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0007\b\u0000\u0018\u0000 &2\u00020\u0001:\u0001&B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\rJ\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\rJ\u001c\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0011J\u001c\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0011J,\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\rJ\u001e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bJ*\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\rJ>\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\r2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\rJ\u000e\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u0011J\u0016\u0010\u001c\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bJ,\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\rH\u0002J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0 2\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0003H\u0002J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\"\u001a\u0004\u0018\u00010\u000b*\u00020\u0003H\u0002J!\u0010#\u001a\u0002H$\"\u0004\b\u0000\u0010$2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H$0\u0011H\u0002¢\u0006\u0002\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/hud/CarPlayCallWatchOwnership;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "directory", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "owner", "lock", "claim", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "path", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "action", "Lkotlin/Function1;", "update", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "retire", "Lkotlin/Function0;", "retireOrRetry", "prepare", "appPid", "alive", "markWatcherReady", "watcherPid", "watcherReady", "claimReady", "cancelPrepared", "retireStaged", "clearWatcherReady", "watcherReadyLocked", "token", "parts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ready", "readTextOrNull", "locked", "T", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayCallWatchOwnership {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.Companion INSTANCE = new com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.Companion(null);
    private static final java.lang.Object processLock = new java.lang.Object();
    private final java.io.File directory;
    private final java.io.File lock;
    private final java.io.File owner;

    /* JADX WARN: Illegal instructions before constructor call */
    public CarPlayCallWatchOwnership() {
        java.io.File file = null;
        this(file, 1, file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prepare$lambda$4(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return true;
    }

    public CarPlayCallWatchOwnership(java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "directory");
        this.directory = file;
        this.owner = new java.io.File(file, "diplay-carplay-call-owner");
        this.lock = new java.io.File(file, "diplay-carplay-call-lock");
    }

    public /* synthetic */ CarPlayCallWatchOwnership(java.io.File file, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new java.io.File("/data/local/tmp") : file);
    }

    public final void claim(final java.lang.String path, final kotlin.jvm.functions.Function1<? super java.io.File, kotlin.Unit> action) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda3
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.claim$lambda$0(this.f$0, path, action);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit claim$lambda$0(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str, kotlin.jvm.functions.Function1 function1) throws java.io.IOException {
        java.io.File file = carPlayCallWatchOwnership.token(str);
        kotlin.io.FilesKt.writeText$default(file, "cleanup 0", (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
        java.io.File file2 = carPlayCallWatchOwnership.owner;
        java.lang.String path = file.getPath();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        kotlin.io.FilesKt.writeText$default(file2, path, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
        function1.invoke(file);
        return kotlin.Unit.INSTANCE;
    }

    public final boolean update(final java.lang.String path, final kotlin.jvm.functions.Function1<? super java.io.File, kotlin.Unit> action) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        return ((java.lang.Boolean) locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda6
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.update$lambda$1(this.f$0, path, action));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean update$lambda$1(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str, kotlin.jvm.functions.Function1 function1) throws java.io.IOException {
        java.io.File file = carPlayCallWatchOwnership.token(str);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(carPlayCallWatchOwnership.fpScanCopyOrNull(carPlayCallWatchOwnership.owner), file.getPath())) {
            return false;
        }
        function1.invoke(file);
        return true;
    }

    public final boolean fpOpRetire(final java.lang.String str, final kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "action");
        return ((java.lang.Boolean) locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda8
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.retire$lambda$2(this.f$0, str, function0));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean retire$lambda$2(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str, kotlin.jvm.functions.Function0 function0) throws java.io.IOException {
        java.io.File file = carPlayCallWatchOwnership.token(str);
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(carPlayCallWatchOwnership.fpScanCopyOrNull(carPlayCallWatchOwnership.owner), file.getPath());
        if (zAreEqual) {
            kotlin.io.FilesKt.writeText$default(file, "cleanup 0", (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
            function0.invoke();
            carPlayCallWatchOwnership.owner.delete();
        }
        file.delete();
        return zAreEqual;
    }

    public final boolean fpRetireOrReattempt(java.lang.String str, kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "action");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership = this;
            fpOpRetire(str, function0);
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean prepare$default(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda4
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.prepare$lambda$4((java.lang.String) obj2));
                }
            };
        }
        return carPlayCallWatchOwnership.prepare(str, str2, function1);
    }

    public final boolean prepare(final java.lang.String path, final java.lang.String appPid, final kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> alive) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(appPid, "appPid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(alive, "alive");
        return ((java.lang.Boolean) locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda10
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.prepare$lambda$5(appPid, this, path, alive));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean prepare$lambda$5(java.lang.String str, com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str2, kotlin.jvm.functions.Function1 function1) throws java.io.IOException {
        if (!new kotlin.text.Regex("[0-9]+").matches(str)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.io.File file = carPlayCallWatchOwnership.token(str2);
        java.lang.String strFpScanCopyOrNull = carPlayCallWatchOwnership.fpScanCopyOrNull(carPlayCallWatchOwnership.owner);
        if (strFpScanCopyOrNull != null && !kotlin.jvm.internal.Intrinsics.areEqual(strFpScanCopyOrNull, file.getPath())) {
            java.io.File file2 = carPlayCallWatchOwnership.token(strFpScanCopyOrNull);
            if (file2.exists()) {
                java.util.List<java.lang.String> listParts = carPlayCallWatchOwnership.parts(file2);
                java.lang.String str3 = (java.lang.String) kotlin.collections.CollectionsKt.getOrNull(listParts, 2);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.firstOrNull(listParts), "prepared") || str3 == null) {
                    return false;
                }
                if (!new kotlin.text.Regex("[0-9]+").matches(str3) || ((java.lang.Boolean) function1.invoke(str3)).booleanValue()) {
                    return false;
                }
                carPlayCallWatchOwnership.ready(file2).delete();
                file2.delete();
            }
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(strFpScanCopyOrNull, file.getPath()) && file.exists()) {
            return kotlin.jvm.internal.Intrinsics.areEqual(kotlin.text.StringsKt.trim(kotlin.io.FilesKt.readText$default(file, (java.nio.charset.Charset) null, 1, (java.lang.Object) null)).toString(), "prepared 0 " + str);
        }
        kotlin.io.FilesKt.writeText$default(file, "prepared 0 " + str, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
        java.io.File file3 = carPlayCallWatchOwnership.owner;
        java.lang.String path = file.getPath();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        kotlin.io.FilesKt.writeText$default(file3, path, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
        carPlayCallWatchOwnership.ready(file).delete();
        return true;
    }

    public final boolean fpFlagWatcherPrimed(final java.lang.String str, final java.lang.String str2, final java.lang.String str3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "appPid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "watcherPid");
        return ((java.lang.Boolean) locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.markWatcherReady$lambda$6(this.f$0, str, str2, str3));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean markWatcherReady$lambda$6(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str, java.lang.String str2, java.lang.String str3) throws java.io.IOException {
        java.io.File file = carPlayCallWatchOwnership.token(str);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(carPlayCallWatchOwnership.fpScanCopyOrNull(carPlayCallWatchOwnership.owner), file.getPath()) || !kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.getOrNull(carPlayCallWatchOwnership.parts(file), 2), str2)) {
            return false;
        }
        if (!new kotlin.text.Regex("[0-9]+").matches(str3)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        kotlin.io.FilesKt.writeText$default(carPlayCallWatchOwnership.ready(file), str2 + " " + str3, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
        return true;
    }

    public final boolean fpWatcherPrimed(final java.lang.String str, final java.lang.String str2, final kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "appPid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "alive");
        return ((java.lang.Boolean) locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda0
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.watcherReady$lambda$7(this.f$0, str, str2, function1));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean watcherReady$lambda$7(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1 function1) {
        return carPlayCallWatchOwnership.fpWatcherPrimedLocked(carPlayCallWatchOwnership.token(str), str2, function1);
    }

    public final boolean fpClaimPrimed(final java.lang.String str, final java.lang.String str2, final kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> function1, final kotlin.jvm.functions.Function1<? super java.io.File, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "appPid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "alive");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "action");
        return ((java.lang.Boolean) locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda1
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.claimReady$lambda$8(this.f$0, str, str2, function1, function2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean claimReady$lambda$8(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2) throws java.io.IOException {
        java.io.File file = carPlayCallWatchOwnership.token(str);
        if (!carPlayCallWatchOwnership.fpWatcherPrimedLocked(file, str2, function1) || kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.firstOrNull(carPlayCallWatchOwnership.parts(file)), "cleanup")) {
            return false;
        }
        kotlin.io.FilesKt.writeText$default(file, "cleanup 0 " + str2, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
        function2.invoke(file);
        return true;
    }

    public final boolean fpAbortPrepared(final java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
        return ((java.lang.Boolean) locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda5
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.cancelPrepared$lambda$9(this.f$0, str));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean cancelPrepared$lambda$9(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str) throws java.io.IOException {
        java.io.File file = carPlayCallWatchOwnership.token(str);
        if (file.exists() && !kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.firstOrNull(carPlayCallWatchOwnership.parts(file)), "prepared")) {
            return false;
        }
        if (!file.exists() && kotlin.jvm.internal.Intrinsics.areEqual(carPlayCallWatchOwnership.fpScanCopyOrNull(carPlayCallWatchOwnership.owner), file.getPath())) {
            return false;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(carPlayCallWatchOwnership.fpScanCopyOrNull(carPlayCallWatchOwnership.owner), file.getPath())) {
            carPlayCallWatchOwnership.owner.delete();
        }
        carPlayCallWatchOwnership.ready(file).delete();
        file.delete();
        return true;
    }

    public final boolean fpOpRetireStaged(final java.lang.String str, final kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "action");
        return ((java.lang.Boolean) locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda9
            public final java.lang.Object invoke() {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.retireStaged$lambda$10(this.f$0, str, function0));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean retireStaged$lambda$10(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str, kotlin.jvm.functions.Function0 function0) throws java.io.IOException {
        java.io.File file = carPlayCallWatchOwnership.token(str);
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(carPlayCallWatchOwnership.fpScanCopyOrNull(carPlayCallWatchOwnership.owner), file.getPath());
        if (zAreEqual) {
            java.util.List<java.lang.String> listParts = carPlayCallWatchOwnership.parts(file);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.firstOrNull(listParts), "prepared")) {
                java.lang.String str2 = (java.lang.String) kotlin.collections.CollectionsKt.getOrNull(listParts, 2);
                if (str2 == null) {
                    str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                kotlin.io.FilesKt.writeText$default(file, "cleanup 0 " + str2, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
                function0.invoke();
            }
            carPlayCallWatchOwnership.owner.delete();
        }
        carPlayCallWatchOwnership.ready(file).delete();
        file.delete();
        return zAreEqual;
    }

    public final void fpPurgeWatcherPrimed(final java.lang.String str, final java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "watcherPid");
        locked(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership$$ExternalSyntheticLambda7
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership.clearWatcherReady$lambda$11(this.f$0, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit clearWatcherReady$lambda$11(com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership, java.lang.String str, java.lang.String str2) throws java.io.IOException {
        java.lang.String string;
        java.util.List listSplit$default;
        java.io.File file = carPlayCallWatchOwnership.token(str);
        java.lang.String strFpScanCopyOrNull = carPlayCallWatchOwnership.fpScanCopyOrNull(carPlayCallWatchOwnership.ready(file));
        if (kotlin.jvm.internal.Intrinsics.areEqual((strFpScanCopyOrNull == null || (string = kotlin.text.StringsKt.trim(strFpScanCopyOrNull).toString()) == null || (listSplit$default = kotlin.text.StringsKt.split$default(string, new char[]{' '}, false, 0, 6, (java.lang.Object) null)) == null) ? null : (java.lang.String) kotlin.collections.CollectionsKt.getOrNull(listSplit$default, 1), str2)) {
            carPlayCallWatchOwnership.ready(file).delete();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final boolean fpWatcherPrimedLocked(java.io.File file, java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> function1) {
        java.lang.String strFpScanCopyOrNull;
        java.lang.String string;
        java.util.List listSplit$default;
        java.lang.String str2;
        java.lang.Object obj;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(fpScanCopyOrNull(this.owner), file.getPath()) || !kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.getOrNull(parts(file), 2), str) || (strFpScanCopyOrNull = fpScanCopyOrNull(ready(file))) == null || (string = kotlin.text.StringsKt.trim(strFpScanCopyOrNull).toString()) == null || (listSplit$default = kotlin.text.StringsKt.split$default(string, new char[]{' '}, false, 0, 6, (java.lang.Object) null)) == null || (str2 = (java.lang.String) kotlin.collections.CollectionsKt.getOrNull(listSplit$default, 1)) == null || !kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.firstOrNull(listSplit$default), str) || !new kotlin.text.Regex("[0-9]+").matches(str2)) {
            return false;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.hud.CarPlayCallWatchOwnership carPlayCallWatchOwnership = this;
            java.lang.Boolean bool = (java.lang.Boolean) function1.invoke(str2);
            bool.booleanValue();
            obj = kotlin.Result.constructor-impl(bool);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    private final java.util.List<java.lang.String> parts(java.io.File token) {
        java.lang.String string;
        java.util.List<java.lang.String> listSplit$default;
        java.lang.String strFpScanCopyOrNull = fpScanCopyOrNull(token);
        return (strFpScanCopyOrNull == null || (string = kotlin.text.StringsKt.trim(strFpScanCopyOrNull).toString()) == null || (listSplit$default = kotlin.text.StringsKt.split$default(string, new char[]{' '}, false, 0, 6, (java.lang.Object) null)) == null) ? kotlin.collections.CollectionsKt.emptyList() : listSplit$default;
    }

    private final java.io.File ready(java.io.File token) {
        return new java.io.File(token.getPath() + ".ready");
    }

    private final java.io.File token(java.lang.String path) throws java.io.IOException {
        java.io.File canonicalFile = new java.io.File(path).getCanonicalFile();
        if (kotlin.jvm.internal.Intrinsics.areEqual(canonicalFile.getParentFile(), this.directory.getCanonicalFile())) {
            java.lang.String name = canonicalFile.getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (new kotlin.text.Regex("diplay-carplay-call-[A-Za-z0-9_.]+-[0-9a-f-]{36}").matches(name)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(canonicalFile);
                return canonicalFile;
            }
        }
        throw new java.lang.IllegalArgumentException("Invalid CarPlay call token".toString());
    }

    private final java.lang.String fpScanCopyOrNull(java.io.File file) {
        if (file.isFile()) {
            return kotlin.io.FilesKt.readText$default(file, (java.nio.charset.Charset) null, 1, (java.lang.Object) null);
        }
        return null;
    }

    private final <T> T locked(kotlin.jvm.functions.Function0<? extends T> action) {
        T t;
        synchronized (processLock) {
            java.io.RandomAccessFile randomAccessFile = new java.io.RandomAccessFile(this.lock, "rw");
            try {
                java.nio.channels.FileLock fileLockLock = randomAccessFile.getChannel().lock();
                try {
                    java.nio.channels.FileLock fileLock = fileLockLock;
                    t = (T) action.invoke();
                    kotlin.jdk7.AutoCloseableKt.closeFinally(fileLockLock, (java.lang.Throwable) null);
                    kotlin.io.CloseableKt.closeFinally(randomAccessFile, (java.lang.Throwable) null);
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.jdk7.AutoCloseableKt.closeFinally(fileLockLock, th);
                        throw th2;
                    }
                }
            } catch (java.lang.Throwable th3) {
                try {
                    throw th3;
                } catch (java.lang.Throwable th4) {
                    kotlin.io.CloseableKt.closeFinally(randomAccessFile, th3);
                    throw th4;
                }
            }
        }
        return t;
    }

    /* JADX INFO: compiled from: CarPlayCallWatchOwnership.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/hud/CarPlayCallWatchOwnership$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "processLock", "newToken", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "packageName", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final java.lang.String fpOpNewToken(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "packageName");
            if (!new kotlin.text.Regex("[A-Za-z0-9_.]+").matches(str)) {
                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
            }
            return "/data/local/tmp/diplay-carplay-call-" + str + "-" + java.util.UUID.randomUUID();
        }
    }
}
