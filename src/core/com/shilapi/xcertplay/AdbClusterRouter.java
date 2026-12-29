package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AdbClusterRouter.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0013J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0016J)\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ4\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00072\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\u001fJ\u001d\u0010 \u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/AdbClusterRouter;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "REPORT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "enabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", com.shilapi.xcertplay.MapEmbedService.KEY_DISPLAY_ID, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dump", "displayId$common", "(Ljava/lang/String;)Ljava/lang/Integer;", "launchCommand", "pkg", "display", "token", "launchCommand$common", "accepted", "output", "accepted$common", "activityDisplay", "task", "activityDisplay$common", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/Integer;", "launch", "Lcom/shilapi/xcertplay/AdbClusterRouter$Result;", "holdStockMap", "prepare", "Lkotlin/Function1;", "verify", "(Landroid/content/Context;I)Ljava/lang/Integer;", "report", "Result", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdbClusterRouter {
    public static final com.shilapi.xcertplay.AdbClusterRouter INSTANCE = new com.shilapi.xcertplay.AdbClusterRouter();
    private static final java.lang.String REPORT = "adb-cluster-route.txt";

    private AdbClusterRouter() {
    }

    /* JADX INFO: compiled from: AdbClusterRouter.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/AdbClusterRouter$Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "success", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ZLjava/lang/String;)V", "getSuccess", "()Z", "getReport", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Result {
        private final java.lang.String report;
        private final boolean success;

        public static /* synthetic */ com.shilapi.xcertplay.AdbClusterRouter.Result copy$default(com.shilapi.xcertplay.AdbClusterRouter.Result result, boolean z, java.lang.String str, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                z = result.success;
            }
            if ((i & 2) != 0) {
                str = result.report;
            }
            return result.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getReport() {
            return this.report;
        }

        public final com.shilapi.xcertplay.AdbClusterRouter.Result copy(boolean success, java.lang.String report) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(report, "report");
            return new com.shilapi.xcertplay.AdbClusterRouter.Result(success, report);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.AdbClusterRouter.Result)) {
                return false;
            }
            com.shilapi.xcertplay.AdbClusterRouter.Result result = (com.shilapi.xcertplay.AdbClusterRouter.Result) other;
            return this.success == result.success && kotlin.jvm.internal.Intrinsics.areEqual(this.report, result.report);
        }

        public int hashCode() {
            return (java.lang.Boolean.hashCode(this.success) * 31) + this.report.hashCode();
        }

        public java.lang.String toString() {
            return "Result(success=" + this.success + ", report=" + this.report + ")";
        }

        public Result(boolean z, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "report");
            this.success = z;
            this.report = str;
        }

        public final java.lang.String fpFetchDigest() {
            return this.report;
        }

        public final boolean getSuccess() {
            return this.success;
        }
    }

    public final boolean enabled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullDbgDashEnabled(context) && context.getSharedPreferences("zcplay_cluster", 0).getInt("display_id", -1) > 0;
    }

    public final java.lang.Integer displayId$common(java.lang.String dump) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dump, "dump");
        return (java.lang.Integer) kotlin.collections.CollectionsKt.singleOrNull(kotlin.sequences.SequencesKt.toList(kotlin.sequences.SequencesKt.distinct(kotlin.sequences.SequencesKt.mapNotNull(kotlin.sequences.SequencesKt.filter(kotlin.text.StringsKt.lineSequence(dump), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.AdbClusterRouter$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.AdbClusterRouter.displayId$lambda$0((java.lang.String) obj));
            }
        }), new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.AdbClusterRouter$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.AdbClusterRouter.displayId$lambda$2((java.lang.String) obj);
            }
        }))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean displayId$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "line");
        java.lang.String str2 = str;
        if (kotlin.text.StringsKt.contains$default(str2, "mBaseDisplayInfo=", false, 2, (java.lang.Object) null)) {
            if (kotlin.text.StringsKt.contains$default(str2, "FLAG_PRESENTATION", false, 2, (java.lang.Object) null)) {
                return true;
            }
            if (kotlin.text.StringsKt.contains$default(str2, "fission_bg_xdjaVirtualSurface,", false, 2, (java.lang.Object) null) && kotlin.text.StringsKt.contains$default(str2, "real 1920 x 720,", false, 2, (java.lang.Object) null) && kotlin.text.StringsKt.contains$default(str2, "owner com.xdja.containerservice (uid 1000)", false, 2, (java.lang.Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Integer displayId$lambda$2(java.lang.String str) {
        java.util.List groupValues;
        java.lang.String str2;
        java.lang.Integer intOrNull;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        kotlin.text.MatchResult matchResultFind$default = kotlin.text.Regex.find$default(new kotlin.text.Regex("displayId (\\d+)"), str, 0, 2, (java.lang.Object) null);
        if (matchResultFind$default == null || (groupValues = matchResultFind$default.getGroupValues()) == null || (str2 = (java.lang.String) groupValues.get(1)) == null || (intOrNull = kotlin.text.StringsKt.toIntOrNull(str2)) == null || intOrNull.intValue() <= 0) {
            return null;
        }
        return intOrNull;
    }

    public final java.lang.String launchCommand$common(java.lang.String pkg, int display, java.lang.String token) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pkg, "pkg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        if (display <= 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (!new kotlin.text.Regex("[A-Za-z_][A-Za-z0-9_]*(?:\\.[A-Za-z_][A-Za-z0-9_]*)+").matches(pkg)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.AdbClusterRouter adbClusterRouter = this;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(java.util.UUID.fromString(token).toString(), token)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (!((java.lang.Boolean) obj).booleanValue()) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        return "am start-activity --display " + display + " -f 0x18000000 -n " + pkg + "/com.shilapi.xcertplay.AdbClusterActivity --es cluster_launch_token " + token;
    }

    public final boolean accepted$common(java.lang.String output) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(output, "output");
        java.lang.String str = output;
        return (kotlin.text.StringsKt.contains$default(str, "Starting: Intent {", false, 2, (java.lang.Object) null) || new kotlin.text.Regex("(?m)^Status: ok\\s*$").containsMatchIn(str)) && !new kotlin.text.Regex("(?i)error|exception|permission\\s*deni(?:al|ed)").containsMatchIn(str);
    }

    public final java.lang.Integer activityDisplay$common(java.lang.String dump, java.lang.String pkg, int task) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dump, "dump");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pkg, "pkg");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.String str = pkg + "/com.shilapi.xcertplay.AdbClusterActivity";
        java.lang.Integer numValueOf = null;
        for (java.lang.String str2 : kotlin.text.StringsKt.lineSequence(dump)) {
            kotlin.text.MatchResult matchResultMatchEntire = new kotlin.text.Regex("^Display #(\\d+) \\(activities from top to bottom\\):\\s*$").matchEntire(str2);
            if (matchResultMatchEntire != null) {
                numValueOf = java.lang.Integer.valueOf(java.lang.Integer.parseInt((java.lang.String) matchResultMatchEntire.getGroupValues().get(1)));
            } else {
                if (str2.length() > 0 && !kotlin.text.CharsKt.isWhitespace(kotlin.text.StringsKt.first(str2))) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    numValueOf.intValue();
                    if (new kotlin.text.Regex("^\\s{4,}\\* Hist #\\d+: ActivityRecord\\{").containsMatchIn(str2)) {
                        if (new kotlin.text.Regex("\\bu\\d+\\s+" + kotlin.text.Regex.Companion.escape(str) + "(?=\\s|,)").containsMatchIn(str2)) {
                            if (new kotlin.text.Regex("\\bt" + task + "(?=\\s|\\})").containsMatchIn(str2)) {
                                arrayList.add(numValueOf);
                            }
                        }
                    }
                }
            }
        }
        java.lang.Integer num = (java.lang.Integer) kotlin.collections.CollectionsKt.singleOrNull(arrayList);
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        return num;
    }

    public static /* synthetic */ com.shilapi.xcertplay.AdbClusterRouter.Result launch$default(com.shilapi.xcertplay.AdbClusterRouter adbClusterRouter, android.content.Context context, java.lang.String str, boolean z, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return adbClusterRouter.launch(context, str, z, function1);
    }

    public final com.shilapi.xcertplay.AdbClusterRouter.Result launch(android.content.Context context, java.lang.String token, boolean holdStockMap, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> prepare) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(token, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(prepare, "prepare");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("ADB direct cluster launch capturedAt=" + new java.util.Date());
        sb.append('\n');
        java.lang.StringBuilder sb2 = new java.lang.StringBuilder("calibrationOnly=");
        sb2.append(!holdStockMap);
        sb.append(sb2.toString());
        sb.append('\n');
        boolean z = false;
        try {
            com.shilapi.xcertplay.adb.LocalAdb localAdb = new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null);
            try {
                com.shilapi.xcertplay.adb.LocalAdb localAdb2 = localAdb;
                com.shilapi.xcertplay.adb.LocalAdb.Access accessConnect = localAdb2.connect(false);
                sb.append("adbAccess=" + accessConnect);
                sb.append('\n');
                if (accessConnect == com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                    java.lang.Integer numValueOf = java.lang.Integer.valueOf(context.getSharedPreferences("zcplay_cluster", 0).getInt("display_id", -1));
                    if (numValueOf.intValue() <= 0) {
                        numValueOf = null;
                    }
                    sb.append("routeTarget=" + (numValueOf == null ? "none" : numValueOf));
                    sb.append('\n');
                    if (numValueOf != null) {
                        com.shilapi.xcertplay.AdbClusterRouter adbClusterRouter = INSTANCE;
                        if (adbClusterRouter.enabled(context) && ((java.lang.Boolean) prepare.invoke(numValueOf)).booleanValue() && adbClusterRouter.enabled(context) && ((java.lang.Boolean) prepare.invoke(numValueOf)).booleanValue()) {
                            java.lang.String packageName = context.getPackageName();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                            java.lang.String strShell = localAdb2.shell(adbClusterRouter.launchCommand$common(packageName, numValueOf.intValue(), token));
                            if (strShell == null) {
                                strShell = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                            }
                            boolean zAccepted$common = adbClusterRouter.accepted$common(strShell);
                            try {
                                sb.append(kotlin.text.StringsKt.take(strShell, 1500));
                                sb.append('\n');
                                sb.append("launchAccepted=" + zAccepted$common + "; awaiting actual display confirmation");
                                sb.append('\n');
                                z = zAccepted$common;
                            } catch (java.lang.Throwable th) {
                                th = th;
                                z = zAccepted$common;
                                java.lang.Throwable th2 = th;
                                try {
                                    throw th2;
                                } catch (java.lang.Throwable th3) {
                                    kotlin.io.CloseableKt.closeFinally(localAdb, th2);
                                    throw th3;
                                }
                            }
                        }
                    }
                }
                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                kotlin.io.CloseableKt.closeFinally(localAdb, (java.lang.Throwable) null);
            } catch (java.lang.Throwable th4) {
                th = th4;
            }
        } catch (java.lang.Exception e) {
            sb.append("routeError=" + e.getClass().getSimpleName() + ": " + e.getMessage());
            sb.append('\n');
        }
        java.lang.String string = sb.toString();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.AdbClusterRouter adbClusterRouter2 = this;
            kotlin.io.FilesKt.writeText$default(new java.io.File(context.getFilesDir(), REPORT), string, (java.nio.charset.Charset) null, 2, (java.lang.Object) null);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th5) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
        }
        return new com.shilapi.xcertplay.AdbClusterRouter.Result(z, string);
    }

    public final java.lang.Integer verify(android.content.Context context, int task) {
        java.lang.Object obj;
        java.lang.Integer numActivityDisplay$common;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.AdbClusterRouter adbClusterRouter = this;
            com.shilapi.xcertplay.adb.LocalAdb localAdb = new com.shilapi.xcertplay.adb.LocalAdb(com.shilapi.xcertplay.adb.AdbKeys.INSTANCE.load(context), null, 0, 6, null);
            try {
                com.shilapi.xcertplay.adb.LocalAdb localAdb2 = localAdb;
                if (localAdb2.connect(false) != com.shilapi.xcertplay.adb.LocalAdb.Access.READY) {
                    numActivityDisplay$common = null;
                } else {
                    java.lang.String strShell = localAdb2.shell("dumpsys activity activities");
                    if (strShell == null) {
                        strShell = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    }
                    java.lang.String packageName = context.getPackageName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    numActivityDisplay$common = activityDisplay$common(strShell, packageName, task);
                }
                kotlin.io.CloseableKt.closeFinally(localAdb, (java.lang.Throwable) null);
                obj = kotlin.Result.constructor-impl(numActivityDisplay$common);
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(localAdb, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        return (java.lang.Integer) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }

    public final java.lang.String report(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.io.File file = new java.io.File(context.getFilesDir(), REPORT);
        return file.isFile() ? kotlin.io.FilesKt.readText$default(file, (java.nio.charset.Charset) null, 1, (java.lang.Object) null) : "ADB cluster routing has not been run.";
    }
}
