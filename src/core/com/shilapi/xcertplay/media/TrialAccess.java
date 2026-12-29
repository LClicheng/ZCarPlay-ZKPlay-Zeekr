package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: TrialAccess.kt */
@kotlin.Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010'\u001a\n \u0006*\u0004\u0018\u00010(0(2\u0006\u0010)\u001a\u00020\u0018H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010)\u001a\u00020\u0018H\u0002J\u0018\u0010.\u001a\u00020+2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u000fH\u0002J\u0010\u00100\u001a\u0002012\u0006\u0010)\u001a\u00020\u0018H\u0002J\u0015\u00102\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u0018H\u0000¢\u0006\u0002\b3J\u000e\u00104\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u000fJ\u000e\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u000207J\u000e\u00108\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u000fJ\u000e\u00109\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u000fJ\u001a\u0010:\u001a\u0004\u0018\u00010\u000f2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u000fH\u0002J\u0010\u0010;\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u0018H\u0002J\u0016\u0010<\u001a\u00020=2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010>\u001a\u00020?J>\u0010@\u001a\u00020?2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010A\u001a\u0002072\u0006\u0010B\u001a\u00020\u000f2\b\b\u0002\u0010C\u001a\u00020\u000f2\b\b\u0002\u0010D\u001a\u00020\u000f2\b\b\u0002\u0010E\u001a\u00020\u000fH\u0002J*\u0010F\u001a\u00020G2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010A\u001a\u0002072\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\"0\u001aJ\u0018\u0010J\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u000fH\u0002J2\u0010K\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020?2\b\b\u0002\u0010N\u001a\u00020\u0010H\u0002J\u000e\u0010O\u001a\u00020\"2\u0006\u0010P\u001a\u00020\u0018J \u0010Q\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020?H\u0002J\u0006\u0010R\u001a\u00020\"J\u0010\u0010S\u001a\u00020\u00132\u0006\u0010/\u001a\u00020\u000fH\u0002J\u0010\u0010T\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u0018H\u0002J\u0018\u0010U\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u000fH\u0002J\u0018\u0010V\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u000fH\u0002J\u001e\u0010W\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\u0010J\u0016\u0010Y\u001a\u00020\u00132\u0006\u0010)\u001a\u00020\u00182\u0006\u0010/\u001a\u00020\u000fR\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\u0011\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u000f0\u000f\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00130\u0013 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u000f0\u000f\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010\u0014\u001aB\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u000f0\u000f\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00130\u0013 \u0006* \u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u000f0\u000f\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u00120\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00130\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR2\u0010\u001f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0!\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\"0 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/shilapi/xcertplay/media/TrialAccess;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "deadlines", "Ljava/util/concurrent/ConcurrentHashMap;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "installing", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pending", "scheduled", "Ljava/lang/Runnable;", "app", "Landroid/content/Context;", "busy", "Lkotlin/Function1;", "getBusy", "()Lkotlin/jvm/functions/Function1;", "setBusy", "(Lkotlin/jvm/functions/Function1;)V", "notice", "Lkotlin/Function2;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getNotice", "()Lkotlin/jvm/functions/Function2;", "setNotice", "(Lkotlin/jvm/functions/Function2;)V", "prefs", "Landroid/content/SharedPreferences;", "c", "root", "Ljava/io/File;", "validId", "Lkotlin/text/Regex;", "dir", "id", "boot", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "scope", "scope$shared", "isSelf", "canUpdate", "item", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$StoreExtension;", "remaining", "managed", "receipt", "official", "readOffer", "Lcom/shilapi/xcertplay/media/TrialOffer;", "obj", "Lorg/json/JSONObject;", "request", "ext", "op", "claim", "envelopeSha", "reservation", "install", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$UpdateResult;", "progress", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$ImportProgress;", "paidFile", "save", "token", "grant", "elapsed", "start", "context", "left", "refresh", "inSession", "sweep", "expire", "erase", "promoted", "version", "uninstall", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TrialAccess {
    private static volatile android.content.Context app;
    public static final com.shilapi.xcertplay.media.TrialAccess INSTANCE = new com.shilapi.xcertplay.media.TrialAccess();
    private static final java.util.concurrent.ExecutorService worker = java.util.concurrent.Executors.newSingleThreadExecutor(new java.util.concurrent.ThreadFactory() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final java.lang.Thread newThread(java.lang.Runnable runnable) {
            return com.shilapi.xcertplay.media.TrialAccess.worker$lambda$1(runnable);
        }
    });

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    private static final kotlin.Lazy handler = kotlin.LazyKt.lazy(new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda1
        public final java.lang.Object invoke() {
            return com.shilapi.xcertplay.media.TrialAccess.handler_delegate$lambda$2();
        }
    });
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> deadlines = new java.util.concurrent.ConcurrentHashMap<>();
    private static final java.util.concurrent.ConcurrentHashMap.KeySetView<java.lang.String, java.lang.Boolean> installing = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static final java.util.concurrent.ConcurrentHashMap.KeySetView<java.lang.String, java.lang.Boolean> pending = java.util.concurrent.ConcurrentHashMap.newKeySet();
    private static final java.lang.Runnable scheduled = new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda2
        @Override // java.lang.Runnable
        public final void run() {
            com.shilapi.xcertplay.media.TrialAccess.scheduled$lambda$3();
        }
    };
    private static volatile kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> busy = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda3
        public final java.lang.Object invoke(java.lang.Object obj) {
            return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.TrialAccess.busy$lambda$4((java.lang.String) obj));
        }
    };
    private static volatile kotlin.jvm.functions.Function2<? super java.util.Set<java.lang.String>, ? super java.lang.Boolean, kotlin.Unit> notice = new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda4
        public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
            return com.shilapi.xcertplay.media.TrialAccess.notice$lambda$5((java.util.Set) obj, ((java.lang.Boolean) obj2).booleanValue());
        }
    };
    private static final kotlin.text.Regex validId = new kotlin.text.Regex("[a-zA-Z0-9_-][a-zA-Z0-9._-]{0,95}");

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean busy$lambda$4(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return false;
    }

    private TrialAccess() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.Thread worker$lambda$1(java.lang.Runnable runnable) {
        java.lang.Thread thread = new java.lang.Thread(runnable, "ZCarPlay-trials");
        thread.setDaemon(true);
        return thread;
    }

    private final android.os.Handler getHandler() {
        return (android.os.Handler) handler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.os.Handler handler_delegate$lambda$2() {
        return new android.os.Handler(android.os.Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduled$lambda$3() {
        INSTANCE.refresh();
    }

    public final kotlin.jvm.functions.Function1<java.lang.String, java.lang.Boolean> getBusy() {
        return busy;
    }

    public final void setBusy(kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "<set-?>");
        busy = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit notice$lambda$5(java.util.Set set, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(set, "<unused var>");
        return kotlin.Unit.INSTANCE;
    }

    public final void fpAssignNotice(kotlin.jvm.functions.Function2<? super java.util.Set<java.lang.String>, ? super java.lang.Boolean, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "<set-?>");
        notice = function2;
    }

    public final kotlin.jvm.functions.Function2<java.util.Set<java.lang.String>, java.lang.Boolean, kotlin.Unit> fpFetchNotice() {
        return notice;
    }

    private final android.content.SharedPreferences prefs(android.content.Context c) {
        return c.getSharedPreferences("zcplay_trial_leases", 0);
    }

    private final java.io.File root(android.content.Context c) {
        return new java.io.File(c.getNoBackupFilesDir(), "trial-v1");
    }

    private final java.io.File dir(android.content.Context c, java.lang.String id) {
        if (!validId.matches(id)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.io.File file = new java.io.File(root(c), id);
        if (kotlin.jvm.internal.Intrinsics.areEqual(file.getCanonicalFile().getParentFile(), INSTANCE.root(c).getCanonicalFile())) {
            return file;
        }
        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
    }

    private final int boot(android.content.Context c) {
        return android.provider.Settings.Global.getInt(c.getContentResolver(), "boot_count", -1);
    }

    public final java.lang.String scope$shared(android.content.Context c) {
        java.lang.Object obj;
        java.lang.Object obj2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.TrialAccess trialAccess = this;
            java.lang.String string = android.provider.Settings.Secure.getString(c.getContentResolver(), "android_id");
            java.lang.String string2 = string != null ? kotlin.text.StringsKt.trim(string).toString() : null;
            if (string2 == null) {
                string2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            if (!kotlin.text.StringsKt.isBlank(string2) && !kotlin.jvm.internal.Intrinsics.areEqual(string2, "9774d56d682e549c")) {
                java.lang.String str = string2;
                int i = 0;
                while (true) {
                    if (i < str.length()) {
                        if (str.charAt(i) != '0') {
                            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE;
                            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
                            byte[] bytes = ("zcplay-trial-scope-v1|" + string2).getBytes(kotlin.text.Charsets.UTF_8);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            byte[] bArrDigest = messageDigest.digest(bytes);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                            obj = kotlin.Result.constructor-impl(extensionDeviceBinding.bytesToHex$shared(bArrDigest));
                            break;
                        }
                        i++;
                    }
                }
                if (!kotlin.Result.isFailure-impl(obj)) {
                    obj2 = obj;
                }
                return (java.lang.String) obj2;
            }
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final boolean fpVerifySelf(java.lang.String str) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.TrialAccess trialAccess = this;
            obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.isBuiltIn(str)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    public final boolean fpCanPatch(com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtension) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(storeExtension, "item");
        if (fpVerifySelf(storeExtension.getId())) {
            return true;
        }
        if (storeExtension.fpFetchTrial().getActive()) {
            return storeExtension.fpFetchTrial().fpFetchUpdates() || !com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(storeExtension.getId());
        }
        return false;
    }

    public final long remaining(java.lang.String id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        java.lang.Long l = deadlines.get(id);
        return kotlin.ranges.RangesKt.coerceAtLeast((l != null ? l.longValue() : 0L) - android.os.SystemClock.elapsedRealtime(), 0L);
    }

    public final boolean fpOpManaged(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        return deadlines.containsKey(str) || pending.contains(str);
    }

    private final java.lang.String receipt(android.content.Context c, java.lang.String id) {
        return prefs(c).getString("lease." + id, null);
    }

    private final boolean fpOpOfficial(android.content.Context context) {
        return com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(new java.net.URI(com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.baseUrl(context) + "/api/v1/"));
    }

    public final com.shilapi.xcertplay.media.TrialOffer fpScanOffer(final android.content.Context context, org.json.JSONObject jSONObject) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(jSONObject, "obj");
        org.json.JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("trial");
        if (jSONObjectOptJSONObject == null) {
            return new com.shilapi.xcertplay.media.TrialOffer(null, 0, 0L, false, false, null, null, null, false, 511, null);
        }
        final java.lang.String string = jSONObject.getString("id");
        kotlin.jvm.internal.Intrinsics.checkNotNull(string);
        if (fpVerifySelf(string) || !validId.matches(string)) {
            return new com.shilapi.xcertplay.media.TrialOffer(null, 0, 0L, false, false, null, null, null, false, 511, null);
        }
        final java.lang.String strOptString = jSONObjectOptJSONObject.optString("receipt");
        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
        if (!kotlin.text.StringsKt.isBlank(strOptString) && receipt(context, string) != null) {
            worker.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.media.TrialAccess.readOffer$lambda$11(context, string, strOptString);
                }
            });
        }
        java.lang.String strOptString2 = jSONObjectOptJSONObject.optString("state");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        int iOptInt = jSONObjectOptJSONObject.optInt("minutes");
        long jOptLong = jSONObjectOptJSONObject.optLong("until_ms");
        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("updates");
        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("campaign");
        java.lang.String strOptString3 = jSONObjectOptJSONObject.optString("message_zh");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        java.lang.String strTake = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString3).toString(), 600);
        java.lang.String strOptString4 = jSONObjectOptJSONObject.optString("message_en");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        java.lang.String strTake2 = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString4).toString(), 600);
        java.lang.String strOptString5 = jSONObjectOptJSONObject.optString("campaign_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
        return new com.shilapi.xcertplay.media.TrialOffer(strOptString2, iOptInt, jOptLong, zOptBoolean, zOptBoolean2, strTake, strTake2, kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(strOptString5).toString(), 64), jSONObjectOptJSONObject.optBoolean("vehicle_required"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readOffer$lambda$11(android.content.Context context, java.lang.String str, java.lang.String str2) {
        android.content.Context context2;
        com.shilapi.xcertplay.media.TrialAccess trialAccess = INSTANCE;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HubDeviceProof hubDeviceProof = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE;
            kotlin.jvm.internal.Intrinsics.checkNotNull(str);
            kotlin.jvm.internal.Intrinsics.checkNotNull(str2);
            org.json.JSONObject jSONObjectFpOpCheckedTrial = hubDeviceProof.fpOpCheckedTrial(context, str, str2);
            com.shilapi.xcertplay.media.HubDeviceProof hubDeviceProof2 = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE;
            java.lang.String strReceipt = trialAccess.receipt(context, str);
            if (strReceipt != null) {
                org.json.JSONObject jSONObjectFpOpCheckedTrial2 = hubDeviceProof2.fpOpCheckedTrial(context, str, strReceipt);
                if (jSONObjectFpOpCheckedTrial.getLong("issued") >= jSONObjectFpOpCheckedTrial2.getLong("issued") && jSONObjectFpOpCheckedTrial.getLong("grant") == jSONObjectFpOpCheckedTrial2.getLong("grant") && kotlin.jvm.internal.Intrinsics.areEqual(jSONObjectFpOpCheckedTrial.getString("sha"), jSONObjectFpOpCheckedTrial2.getString("sha")) && !installing.contains(str)) {
                    if (jSONObjectFpOpCheckedTrial.getBoolean("revoked")) {
                        trialAccess.expire(context, str);
                    } else {
                        if (!pending.contains(str)) {
                            context2 = context;
                            long jSave$default = save$default(trialAccess, context2, str, str2, jSONObjectFpOpCheckedTrial, 0L, 16, null);
                            if (jSave$default > 0) {
                                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> concurrentHashMap = deadlines;
                                if (concurrentHashMap.containsKey(str)) {
                                    concurrentHashMap.put(str, java.lang.Long.valueOf(jSave$default));
                                    com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.limitTrial(str, jSave$default);
                                }
                            }
                        }
                        trialAccess.fpOpSweep(context2);
                    }
                    context2 = context;
                    trialAccess.fpOpSweep(context2);
                }
            }
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    static /* synthetic */ org.json.JSONObject request$default(com.shilapi.xcertplay.media.TrialAccess trialAccess, android.content.Context context, com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtension, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if ((i & 16) != 0) {
            str3 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if ((i & 32) != 0) {
            str4 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        return trialAccess.request(context, storeExtension, str, str2, str3, str4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final org.json.JSONObject request(android.content.Context c, com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension ext, java.lang.String op, java.lang.String claim, java.lang.String envelopeSha, java.lang.String reservation) throws org.json.JSONException, kotlin.NoWhenBranchMatchedException {
        java.lang.String str = com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.baseUrl(c) + "/api/v1/trials/" + op;
        if (!com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(new java.net.URI(str))) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        com.shilapi.xcertplay.media.ExtensionStoreClient.Result<org.json.JSONObject> resultRequestJson$shared = com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.requestJson$shared("POST", str, new org.json.JSONObject().put("device_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(c)).put("extension_id", ext.getId()).put("app_version", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpActiveClientRev(c)).put("install_id", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(c)).put("claim", claim).put("trial_protocol", 2).put("envelope_sha", envelopeSha).put("reservation", reservation).put("trial_scope", scope$shared(c)).put("minutes", ext.fpFetchTrial().getMinutes()).put("state", ext.fpFetchTrial().getState()));
        if (resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) {
            throw new java.lang.IllegalStateException(((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) resultRequestJson$shared).getMessage().toString());
        }
        if (resultRequestJson$shared instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) {
            return (org.json.JSONObject) ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) resultRequestJson$shared).getValue();
        }
        throw new kotlin.NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:235:0x04ce A[Catch: all -> 0x051e, Exception -> 0x0520, LinkageError -> 0x0543, TryCatch #46 {Exception -> 0x0520, LinkageError -> 0x0543, all -> 0x051e, blocks: (B:230:0x04b6, B:231:0x04c1, B:235:0x04ce, B:236:0x04e0, B:233:0x04c3, B:234:0x04cd, B:247:0x050b, B:248:0x051d), top: B:487:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:267:0x0548  */
    /* JADX WARN: Code duplicated, block: B:294:0x059f  */
    /* JADX WARN: Code duplicated, block: B:300:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:304:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:320:0x0615  */
    /* JADX WARN: Code duplicated, block: B:323:0x061c  */
    /* JADX WARN: Code duplicated, block: B:336:0x065b  */
    /* JADX WARN: Code duplicated, block: B:352:0x069d  */
    /* JADX WARN: Code duplicated, block: B:355:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:368:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1 A[Catch: all -> 0x0559, Exception -> 0x055f, LinkageError -> 0x0565, TRY_LEAVE, TryCatch #70 {Exception -> 0x055f, LinkageError -> 0x0565, all -> 0x0559, blocks: (B:35:0x00a8, B:37:0x00b1), top: B:451:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:380:0x0725  */
    /* JADX WARN: Code duplicated, block: B:383:0x072d  */
    /* JADX WARN: Code duplicated, block: B:406:0x062e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:408:0x0115 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:0x06b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:416:0x073f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:0x05e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:433:0x066f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:445:0x06f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0100 A[Catch: all -> 0x0522, Exception -> 0x052f, LinkageError -> 0x053c, TRY_LEAVE, TryCatch #66 {Exception -> 0x052f, LinkageError -> 0x053c, all -> 0x0522, blocks: (B:38:0x00bc, B:40:0x00d0, B:42:0x00dc, B:44:0x00e9, B:46:0x0100, B:53:0x0119, B:55:0x0144, B:57:0x0149), top: B:457:0x00bc }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v153, types: [com.shilapi.xcertplay.media.ExtensionExecutionAccess] */
    /* JADX WARN: Type inference failed for: r0v167, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r0v183, types: [com.shilapi.xcertplay.media.HotUpdateExtensions] */
    /* JADX WARN: Type inference failed for: r0v206 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [com.shilapi.xcertplay.media.HotUpdateExtensions$UpdateResult] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v33, types: [com.shilapi.xcertplay.media.HotUpdateExtensions$UpdateResult] */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v38 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v41, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v42, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v22 */
    /* JADX WARN: Type inference failed for: r18v26 */
    /* JADX WARN: Type inference failed for: r18v27 */
    /* JADX WARN: Type inference failed for: r18v28 */
    /* JADX WARN: Type inference failed for: r18v29 */
    /* JADX WARN: Type inference failed for: r18v31 */
    /* JADX WARN: Type inference failed for: r18v32 */
    /* JADX WARN: Type inference failed for: r18v33 */
    /* JADX WARN: Type inference failed for: r18v34 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v18, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r1v37, types: [com.shilapi.xcertplay.media.HubDeviceProof] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r1v48, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v50, types: [com.shilapi.xcertplay.media.ExtensionDeviceBinding] */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v100, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v105 */
    /* JADX WARN: Type inference failed for: r2v106 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v110 */
    /* JADX WARN: Type inference failed for: r2v111 */
    /* JADX WARN: Type inference failed for: r2v112 */
    /* JADX WARN: Type inference failed for: r2v113 */
    /* JADX WARN: Type inference failed for: r2v114 */
    /* JADX WARN: Type inference failed for: r2v115 */
    /* JADX WARN: Type inference failed for: r2v116 */
    /* JADX WARN: Type inference failed for: r2v117 */
    /* JADX WARN: Type inference failed for: r2v118 */
    /* JADX WARN: Type inference failed for: r2v119 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v120 */
    /* JADX WARN: Type inference failed for: r2v121 */
    /* JADX WARN: Type inference failed for: r2v122 */
    /* JADX WARN: Type inference failed for: r2v123 */
    /* JADX WARN: Type inference failed for: r2v124 */
    /* JADX WARN: Type inference failed for: r2v125 */
    /* JADX WARN: Type inference failed for: r2v126 */
    /* JADX WARN: Type inference failed for: r2v127 */
    /* JADX WARN: Type inference failed for: r2v128 */
    /* JADX WARN: Type inference failed for: r2v129 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v130 */
    /* JADX WARN: Type inference failed for: r2v131 */
    /* JADX WARN: Type inference failed for: r2v132 */
    /* JADX WARN: Type inference failed for: r2v133 */
    /* JADX WARN: Type inference failed for: r2v134 */
    /* JADX WARN: Type inference failed for: r2v135 */
    /* JADX WARN: Type inference failed for: r2v136 */
    /* JADX WARN: Type inference failed for: r2v137 */
    /* JADX WARN: Type inference failed for: r2v138 */
    /* JADX WARN: Type inference failed for: r2v139 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v140 */
    /* JADX WARN: Type inference failed for: r2v141 */
    /* JADX WARN: Type inference failed for: r2v142 */
    /* JADX WARN: Type inference failed for: r2v143 */
    /* JADX WARN: Type inference failed for: r2v144 */
    /* JADX WARN: Type inference failed for: r2v145 */
    /* JADX WARN: Type inference failed for: r2v146 */
    /* JADX WARN: Type inference failed for: r2v147 */
    /* JADX WARN: Type inference failed for: r2v148 */
    /* JADX WARN: Type inference failed for: r2v149 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v150 */
    /* JADX WARN: Type inference failed for: r2v151 */
    /* JADX WARN: Type inference failed for: r2v152 */
    /* JADX WARN: Type inference failed for: r2v153 */
    /* JADX WARN: Type inference failed for: r2v154 */
    /* JADX WARN: Type inference failed for: r2v155 */
    /* JADX WARN: Type inference failed for: r2v156 */
    /* JADX WARN: Type inference failed for: r2v157 */
    /* JADX WARN: Type inference failed for: r2v158 */
    /* JADX WARN: Type inference failed for: r2v159 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v160 */
    /* JADX WARN: Type inference failed for: r2v161 */
    /* JADX WARN: Type inference failed for: r2v162 */
    /* JADX WARN: Type inference failed for: r2v163 */
    /* JADX WARN: Type inference failed for: r2v164 */
    /* JADX WARN: Type inference failed for: r2v165 */
    /* JADX WARN: Type inference failed for: r2v166 */
    /* JADX WARN: Type inference failed for: r2v167 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v22, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v31, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69 */
    /* JADX WARN: Type inference failed for: r2v7, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r2v72, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v73, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v74 */
    /* JADX WARN: Type inference failed for: r2v75 */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r2v90, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r32v1, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r32v2, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r32v3, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r32v4, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r32v5, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r32v6, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r33v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [com.shilapi.xcertplay.media.ExtensionStoreClient$StoreExtension] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29, types: [com.shilapi.xcertplay.media.ExtensionStoreClient$StoreExtension] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v75 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r3v78 */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.shilapi.xcertplay.media.ExtensionStoreClient$StoreExtension, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v103 */
    /* JADX WARN: Type inference failed for: r4v104 */
    /* JADX WARN: Type inference failed for: r4v105 */
    /* JADX WARN: Type inference failed for: r4v106 */
    /* JADX WARN: Type inference failed for: r4v107 */
    /* JADX WARN: Type inference failed for: r4v108 */
    /* JADX WARN: Type inference failed for: r4v109 */
    /* JADX WARN: Type inference failed for: r4v110 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v53, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v87 */
    /* JADX WARN: Type inference failed for: r4v90 */
    /* JADX WARN: Type inference failed for: r4v91 */
    /* JADX WARN: Type inference failed for: r4v95 */
    /* JADX WARN: Type inference failed for: r4v96 */
    /* JADX WARN: Type inference failed for: r4v97 */
    /* JADX WARN: Type inference failed for: r4v98 */
    /* JADX WARN: Type inference failed for: r4v99 */
    /* JADX WARN: Type inference failed for: r5v18, types: [com.shilapi.xcertplay.media.VehicleLink] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v101 */
    /* JADX WARN: Type inference failed for: r8v104 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v110 */
    /* JADX WARN: Type inference failed for: r8v115 */
    /* JADX WARN: Type inference failed for: r8v116 */
    /* JADX WARN: Type inference failed for: r8v118 */
    /* JADX WARN: Type inference failed for: r8v119 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v120, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r8v121 */
    /* JADX WARN: Type inference failed for: r8v122 */
    /* JADX WARN: Type inference failed for: r8v123 */
    /* JADX WARN: Type inference failed for: r8v124 */
    /* JADX WARN: Type inference failed for: r8v125 */
    /* JADX WARN: Type inference failed for: r8v126 */
    /* JADX WARN: Type inference failed for: r8v127 */
    /* JADX WARN: Type inference failed for: r8v128 */
    /* JADX WARN: Type inference failed for: r8v129 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v130 */
    /* JADX WARN: Type inference failed for: r8v131 */
    /* JADX WARN: Type inference failed for: r8v132 */
    /* JADX WARN: Type inference failed for: r8v133 */
    /* JADX WARN: Type inference failed for: r8v134 */
    /* JADX WARN: Type inference failed for: r8v135 */
    /* JADX WARN: Type inference failed for: r8v136 */
    /* JADX WARN: Type inference failed for: r8v137 */
    /* JADX WARN: Type inference failed for: r8v138 */
    /* JADX WARN: Type inference failed for: r8v139 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v140 */
    /* JADX WARN: Type inference failed for: r8v141 */
    /* JADX WARN: Type inference failed for: r8v142 */
    /* JADX WARN: Type inference failed for: r8v143 */
    /* JADX WARN: Type inference failed for: r8v144 */
    /* JADX WARN: Type inference failed for: r8v145 */
    /* JADX WARN: Type inference failed for: r8v146 */
    /* JADX WARN: Type inference failed for: r8v147 */
    /* JADX WARN: Type inference failed for: r8v148 */
    /* JADX WARN: Type inference failed for: r8v149 */
    /* JADX WARN: Type inference failed for: r8v150 */
    /* JADX WARN: Type inference failed for: r8v151 */
    /* JADX WARN: Type inference failed for: r8v152 */
    /* JADX WARN: Type inference failed for: r8v153 */
    /* JADX WARN: Type inference failed for: r8v154 */
    /* JADX WARN: Type inference failed for: r8v155 */
    /* JADX WARN: Type inference failed for: r8v156 */
    /* JADX WARN: Type inference failed for: r8v157 */
    /* JADX WARN: Type inference failed for: r8v158 */
    /* JADX WARN: Type inference failed for: r8v159 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v160 */
    /* JADX WARN: Type inference failed for: r8v161 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26, types: [com.shilapi.xcertplay.media.TrialAccess] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v54 */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v58 */
    /* JADX WARN: Type inference failed for: r8v59 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v60 */
    /* JADX WARN: Type inference failed for: r8v61 */
    /* JADX WARN: Type inference failed for: r8v62 */
    /* JADX WARN: Type inference failed for: r8v63 */
    /* JADX WARN: Type inference failed for: r8v64 */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* JADX WARN: Type inference failed for: r8v66 */
    /* JADX WARN: Type inference failed for: r8v67 */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v72 */
    /* JADX WARN: Type inference failed for: r8v73 */
    /* JADX WARN: Type inference failed for: r8v74 */
    /* JADX WARN: Type inference failed for: r8v79, types: [com.shilapi.xcertplay.media.ExtensionDeviceBinding] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v85 */
    /* JADX WARN: Type inference failed for: r8v89 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r8v91 */
    /* JADX WARN: Type inference failed for: r8v93 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult install(android.content.Context c, com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension ext, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress, kotlin.Unit> progress) throws java.lang.Throwable {
        ?? Add;
        java.lang.Throwable th;
        ?? r18;
        ?? r8;
        ?? r4;
        ?? r3;
        ?? r2;
        ?? r5;
        ?? r1;
        ?? r6;
        ?? r7;
        ?? r9;
        ?? r10;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        java.lang.String str;
        ?? r17;
        ?? r19;
        java.lang.String str2;
        ?? r110;
        com.shilapi.xcertplay.media.TrialAccess trialAccess;
        ?? r20;
        ?? r21;
        java.lang.String str3;
        com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error error;
        ?? r22;
        ?? r23;
        java.lang.String str4;
        ?? r24;
        ?? r25;
        java.lang.String strReceipt;
        ?? r26;
        ?? r111;
        ?? r27;
        ?? r28;
        ?? r29;
        java.lang.String message;
        java.lang.String str5;
        java.lang.String message2;
        ?? r30;
        java.lang.String strReceipt2;
        ?? r112;
        com.shilapi.xcertplay.media.TrialAccess trialAccess2;
        ?? r31;
        org.json.JSONObject jSONObjectRequest$default;
        java.lang.String string;
        java.lang.String str6;
        java.lang.String str7;
        java.lang.String str8;
        java.lang.String str9;
        ?? r32;
        java.lang.String str10;
        ?? r33;
        java.lang.String str11;
        ?? r113;
        java.lang.String str12;
        ?? r34;
        ?? r35;
        ?? r36;
        java.lang.String str13;
        ?? r114;
        com.shilapi.xcertplay.media.TrialAccess trialAccess3;
        ?? r37;
        ?? r38;
        java.lang.String string2;
        java.lang.String rawPath;
        java.io.File fileDownloadHttpsFile$shared;
        java.lang.String string3;
        java.lang.String str14;
        java.lang.String str15;
        ?? Request$default;
        ?? FpOpCheckedTrial;
        java.lang.String str16;
        com.shilapi.xcertplay.media.TrialAccess trialAccess4;
        ?? r39;
        java.lang.String str17;
        ?? r40;
        java.lang.String str18;
        ?? r41;
        java.lang.String str19;
        com.shilapi.xcertplay.media.TrialAccess trialAccess5;
        ?? r42;
        java.lang.String str20;
        ?? r43;
        com.shilapi.xcertplay.media.TrialAccess trialAccess6;
        java.lang.String str21;
        ?? r44;
        ?? r45;
        ?? r46;
        ?? r47;
        ?? r48;
        final ?? r49 = c;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter((java.lang.Object) r49, "c");
        ?? r50 = ext;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter((java.lang.Object) r50, "ext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(progress, "progress");
        final java.lang.String id = r50.getId();
        if (!validId.matches(id) || fpVerifySelf(id) || r50.fpFetchLicensed() || !r50.fpFetchCompatible() || !r50.fpFetchZkmodAvailable() || !fpOpOfficial(c) || (Add = installing.add(id)) == 0) {
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("trial-unavailable");
        }
        com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success success = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        java.lang.String str22 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        java.lang.String str23 = "download_failed";
        java.lang.String str24 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        java.io.File file = null;
        try {
            try {
                try {
                    java.io.File fileDir = dir(r49, id);
                    try {
                        try {
                            if (fpPaidBlob(r49, id) || pending.contains(id)) {
                                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                            }
                            if (r50.fpFetchTrial().getActive()) {
                                this = 56;
                                this = 56;
                                ?? r51 = 56;
                                jSONObjectRequest$default = request$default(this, r49, ext, "prepare", null, null, null, 56, null);
                                c = 2;
                                c = 2;
                                ?? r52 = 2;
                                if (jSONObjectRequest$default.optInt("trial_protocol") == 2) {
                                    throw new java.lang.IllegalArgumentException("请刷新试用资格 / Refresh trial eligibility".toString());
                                }
                                string = jSONObjectRequest$default.getString("reservation");
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                string2 = jSONObjectRequest$default.getString("download_url");
                                java.lang.String str25 = "prepare";
                                if (kotlin.jvm.internal.Intrinsics.areEqual(jSONObjectRequest$default.getString("access"), "prepare")) {
                                    rawPath = new java.net.URI(string2).getRawPath();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(rawPath, "getRawPath(...)");
                                    if (kotlin.text.StringsKt.startsWith$default(rawPath, "/api/v1/download/", false, 2, (java.lang.Object) null)) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(string2);
                                        fileDownloadHttpsFile$shared = com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.downloadHttpsFile$shared(c, string2, 25165824L, progress);
                                        str22 = string2;
                                        if (fileDownloadHttpsFile$shared != null) {
                                            throw new java.lang.IllegalStateException("download-failed".toString());
                                        }
                                        byte[] bytes = kotlin.io.FilesKt.readBytes(fileDownloadHttpsFile$shared);
                                        fileDownloadHttpsFile$shared.delete();
                                        progress.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(94, "verifying", 0L, 0L, 12, null));
                                        string3 = jSONObjectRequest$default.getString("sha256");
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(string3, ext.fpFetchZkmodSha256())) {
                                        }
                                        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                                        str8 = string;
                                        str2 = str23;
                                        r112 = str8;
                                        r31 = c;
                                        trialAccess2 = this;
                                        file = null;
                                        r29 = r31;
                                        r28 = str2;
                                        r27 = trialAccess2;
                                        r111 = r112;
                                        java.lang.String simpleName = e.getClass().getSimpleName();
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                        }
                                        str5 = simpleName + " " + message;
                                        message2 = e.getMessage();
                                        if (message2 == null) {
                                            message2 = "trial-unavailable";
                                        }
                                        error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(message2);
                                        if (str22.length() > 0) {
                                            com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r29, str22, r28, str5, null, 16, null);
                                        }
                                        if (((java.lang.CharSequence) r111).length() > 0) {
                                            kotlin.Result.Companion companion = kotlin.Result.Companion;
                                            str5 = "cancel";
                                            r30 = c;
                                            r28 = ext;
                                            r27 = this;
                                            kotlin.Result.constructor-impl(request$default(this, r30, r28, "cancel", null, null, r111, 24, null));
                                            r25 = r30;
                                            r24 = r28;
                                            str4 = str5;
                                            r23 = r27;
                                        } else {
                                            r25 = c;
                                            r24 = r28;
                                            str4 = str5;
                                            r23 = r27;
                                        }
                                        if (file != null) {
                                            java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                        }
                                        installing.remove(id);
                                        strReceipt2 = r23.receipt(r25, id);
                                        r49 = r25;
                                        Add = r24;
                                        r50 = str4;
                                        r26 = r23;
                                        if (strReceipt2 == null) {
                                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                                            new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                            r49 = r25;
                                            Add = r24;
                                            r50 = str4;
                                            r26 = r23;
                                        }
                                        r26.refresh();
                                        success = error;
                                    }
                                }
                                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                                str2 = str23;
                                r31 = r49;
                                trialAccess2 = r19;
                                r112 = success;
                                file = null;
                                r29 = r31;
                                r28 = str2;
                                r27 = trialAccess2;
                                r111 = r112;
                                java.lang.String simpleName2 = e.getClass().getSimpleName();
                                message = e.getMessage();
                                if (message == null) {
                                    message = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                }
                                str5 = simpleName2 + " " + message;
                                message2 = e.getMessage();
                                if (message2 == null) {
                                    message2 = "trial-unavailable";
                                }
                                error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(message2);
                                if (str22.length() > 0) {
                                    com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r29, str22, r28, str5, null, 16, null);
                                }
                                if (((java.lang.CharSequence) r111).length() > 0) {
                                    kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                                    str5 = "cancel";
                                    r30 = c;
                                    r28 = ext;
                                    r27 = this;
                                    kotlin.Result.constructor-impl(request$default(this, r30, r28, "cancel", null, null, r111, 24, null));
                                    r25 = r30;
                                    r24 = r28;
                                    str4 = str5;
                                    r23 = r27;
                                } else {
                                    r25 = c;
                                    r24 = r28;
                                    str4 = str5;
                                    r23 = r27;
                                }
                                if (file != null) {
                                    java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                }
                                installing.remove(id);
                                strReceipt2 = r23.receipt(r25, id);
                                r49 = r25;
                                Add = r24;
                                r50 = str4;
                                r26 = r23;
                                if (strReceipt2 == null) {
                                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                                    new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                    r49 = r25;
                                    Add = r24;
                                    r50 = str4;
                                    r26 = r23;
                                }
                                r26.refresh();
                                success = error;
                            } else {
                                try {
                                    if (r50.fpFetchTrial().fpFetchRequireCar()) {
                                        com.shilapi.xcertplay.media.VehicleLink.INSTANCE.verify$shared(r49, "trial");
                                    }
                                    this = 56;
                                    this = 56;
                                    ?? r53 = 56;
                                    jSONObjectRequest$default = request$default(this, r49, ext, "prepare", null, null, null, 56, null);
                                    try {
                                        c = 2;
                                        c = 2;
                                        ?? r54 = 2;
                                        if (jSONObjectRequest$default.optInt("trial_protocol") == 2) {
                                            throw new java.lang.IllegalArgumentException("请刷新试用资格 / Refresh trial eligibility".toString());
                                        }
                                        string = jSONObjectRequest$default.getString("reservation");
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        try {
                                            string2 = jSONObjectRequest$default.getString("download_url");
                                            java.lang.String str26 = "prepare";
                                            try {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(jSONObjectRequest$default.getString("access"), "prepare") && kotlin.jvm.internal.Intrinsics.areEqual(jSONObjectRequest$default.getString("extension_id"), id) && com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpOfficial(new java.net.URI(string2))) {
                                                    rawPath = new java.net.URI(string2).getRawPath();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(rawPath, "getRawPath(...)");
                                                    if (kotlin.text.StringsKt.startsWith$default(rawPath, "/api/v1/download/", false, 2, (java.lang.Object) null)) {
                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(string2);
                                                        try {
                                                            try {
                                                                fileDownloadHttpsFile$shared = com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.downloadHttpsFile$shared(c, string2, 25165824L, progress);
                                                                str22 = string2;
                                                                if (fileDownloadHttpsFile$shared != null) {
                                                                    throw new java.lang.IllegalStateException("download-failed".toString());
                                                                }
                                                                try {
                                                                    byte[] bytes2 = kotlin.io.FilesKt.readBytes(fileDownloadHttpsFile$shared);
                                                                    fileDownloadHttpsFile$shared.delete();
                                                                    progress.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(94, "verifying", 0L, 0L, 12, null));
                                                                    string3 = jSONObjectRequest$default.getString("sha256");
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(string3, ext.fpFetchZkmodSha256()) || bytes2.length <= 34) {
                                                                        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                                                                    }
                                                                    java.lang.String strSha256Hex = com.zcplay.shell.runtime.ZkModSignatureVerifier.Companion.sha256Hex(bytes2);
                                                                    str23 = "claim_failed";
                                                                    try {
                                                                        java.lang.String string4 = jSONObjectRequest$default.getString("claim");
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                                                        this = 32;
                                                                        str14 = string;
                                                                        str22 = str22;
                                                                        str22 = string3;
                                                                        str15 = strSha256Hex;
                                                                        try {
                                                                            r49 = c;
                                                                            Request$default = request$default(this, c, ext, "claim", string4, str15, null, 32, null);
                                                                        } catch (java.lang.Exception unused) {
                                                                            try {
                                                                                java.lang.String string5 = jSONObjectRequest$default.getString("claim");
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                                                                this = 32;
                                                                                r54 = c;
                                                                                try {
                                                                                    org.json.JSONObject jSONObjectRequest$default2 = request$default(this, r54, ext, "claim", string5, str15, null, 32, null);
                                                                                    r49 = r54;
                                                                                    Request$default = jSONObjectRequest$default2;
                                                                                } catch (java.lang.Exception e) {
                                                                                    e = e;
                                                                                    this = this;
                                                                                    c = r54;
                                                                                    str22 = str22;
                                                                                    str8 = str14;
                                                                                    str2 = str23;
                                                                                    r112 = str8;
                                                                                    r31 = c;
                                                                                    trialAccess2 = this;
                                                                                } catch (java.lang.LinkageError unused2) {
                                                                                    str22 = str22;
                                                                                    r53 = this;
                                                                                    str11 = str14;
                                                                                    str10 = str23;
                                                                                    r33 = r54;
                                                                                    r32 = r53;
                                                                                    str9 = str11;
                                                                                    r15 = str9;
                                                                                    r17 = r33;
                                                                                    str = str10;
                                                                                    r16 = r32;
                                                                                    file = null;
                                                                                    r21 = r17;
                                                                                    r20 = str;
                                                                                    trialAccess = r16;
                                                                                    r110 = r15;
                                                                                } catch (java.lang.Throwable th2) {
                                                                                    th = th2;
                                                                                    this = this;
                                                                                    c = r54;
                                                                                    str26 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                    str22 = str22;
                                                                                    str6 = str14;
                                                                                    th = th;
                                                                                    r36 = c;
                                                                                    r35 = str26;
                                                                                    r34 = this;
                                                                                    str12 = str23;
                                                                                    r113 = str6;
                                                                                    str13 = str12;
                                                                                    r38 = r36;
                                                                                    r37 = r35;
                                                                                    trialAccess3 = r34;
                                                                                    r114 = r113;
                                                                                    file = null;
                                                                                    r2 = r38;
                                                                                    r3 = str13;
                                                                                    r4 = r37;
                                                                                    r8 = trialAccess3;
                                                                                    r18 = r114;
                                                                                    if (str22.length() > 0) {
                                                                                        com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                                                                    }
                                                                                    if (((java.lang.CharSequence) r18).length() > 0) {
                                                                                        try {
                                                                                            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                                                                                            r1 = this;
                                                                                            r5 = c;
                                                                                            try {
                                                                                                kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                                                                                r7 = r1;
                                                                                                r6 = r5;
                                                                                            } catch (java.lang.Throwable th3) {
                                                                                                th = th3;
                                                                                                kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                                                                                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                                                                                r7 = r1;
                                                                                                r6 = r5;
                                                                                                if (file != null) {
                                                                                                    java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                                }
                                                                                                installing.remove(id);
                                                                                                if (r7.receipt(r6, id) == null) {
                                                                                                    try {
                                                                                                        kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                                                                                                        new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                                    } catch (java.lang.Throwable th4) {
                                                                                                        kotlin.Result.Companion companion8 = kotlin.Result.Companion;
                                                                                                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
                                                                                                    }
                                                                                                }
                                                                                                r7.refresh();
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (java.lang.Throwable th5) {
                                                                                            th = th5;
                                                                                            r5 = c;
                                                                                            r1 = r8;
                                                                                        }
                                                                                    } else {
                                                                                        r6 = c;
                                                                                        r7 = r8;
                                                                                    }
                                                                                    if (file != null) {
                                                                                        java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                    }
                                                                                    installing.remove(id);
                                                                                    if (r7.receipt(r6, id) == null) {
                                                                                        kotlin.Result.Companion companion9 = kotlin.Result.Companion;
                                                                                        new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                    }
                                                                                    r7.refresh();
                                                                                    throw th;
                                                                                }
                                                                            } catch (java.lang.Exception e2) {
                                                                                e = e2;
                                                                                this = this;
                                                                                c = c;
                                                                            } catch (java.lang.LinkageError unused3) {
                                                                                str22 = str22;
                                                                                str23 = str23;
                                                                                str7 = str14;
                                                                                r53 = this;
                                                                                r54 = c;
                                                                                str11 = str7;
                                                                                str10 = str23;
                                                                                r33 = r54;
                                                                                r32 = r53;
                                                                                str9 = str11;
                                                                                r15 = str9;
                                                                                r17 = r33;
                                                                                str = str10;
                                                                                r16 = r32;
                                                                                file = null;
                                                                                r21 = r17;
                                                                                r20 = str;
                                                                                trialAccess = r16;
                                                                                r110 = r15;
                                                                                str3 = "incompatible";
                                                                                error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("trial-incompatible");
                                                                                if (str22.length() > 0) {
                                                                                    com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r21, str22, r20, "incompatible", null, 16, null);
                                                                                }
                                                                                if (((java.lang.CharSequence) r110).length() > 0) {
                                                                                    try {
                                                                                        kotlin.Result.Companion companion10 = kotlin.Result.Companion;
                                                                                        str3 = "cancel";
                                                                                        r22 = c;
                                                                                        r20 = ext;
                                                                                        try {
                                                                                            trialAccess = this;
                                                                                            try {
                                                                                                kotlin.Result.constructor-impl(request$default(this, r22, r20, "cancel", null, null, r110, 24, null));
                                                                                                r25 = r22;
                                                                                                r24 = r20;
                                                                                                str4 = str3;
                                                                                                r23 = trialAccess;
                                                                                            } catch (java.lang.Throwable th6) {
                                                                                                th = th6;
                                                                                                kotlin.Result.Companion companion11 = kotlin.Result.Companion;
                                                                                                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                                                                                r25 = r22;
                                                                                                r24 = r20;
                                                                                                str4 = str3;
                                                                                                r23 = trialAccess;
                                                                                            }
                                                                                        } catch (java.lang.Throwable th7) {
                                                                                            th = th7;
                                                                                            trialAccess = this;
                                                                                        }
                                                                                    } catch (java.lang.Throwable th8) {
                                                                                        th = th8;
                                                                                        r22 = c;
                                                                                    }
                                                                                } else {
                                                                                    r25 = c;
                                                                                    r24 = r20;
                                                                                    str4 = str3;
                                                                                    r23 = trialAccess;
                                                                                }
                                                                                if (file != null) {
                                                                                    java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                }
                                                                                installing.remove(id);
                                                                                strReceipt = r23.receipt(r25, id);
                                                                                r49 = r25;
                                                                                Add = r24;
                                                                                r50 = str4;
                                                                                r26 = r23;
                                                                                if (strReceipt == null) {
                                                                                    try {
                                                                                        kotlin.Result.Companion companion12 = kotlin.Result.Companion;
                                                                                        new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                        r49 = r25;
                                                                                        Add = r24;
                                                                                        r50 = str4;
                                                                                        r26 = r23;
                                                                                    } catch (java.lang.Throwable th9) {
                                                                                        th = th9;
                                                                                        kotlin.Result.Companion companion13 = kotlin.Result.Companion;
                                                                                        kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                                                                        r49 = r25;
                                                                                        Add = r24;
                                                                                        r50 = str4;
                                                                                        r26 = r23;
                                                                                    }
                                                                                }
                                                                                r26.refresh();
                                                                                success = error;
                                                                                return success;
                                                                            } catch (java.lang.Throwable th10) {
                                                                                th = th10;
                                                                                this = this;
                                                                                c = c;
                                                                            }
                                                                        } catch (java.lang.LinkageError unused4) {
                                                                            r16 = this;
                                                                            r17 = c;
                                                                            str = "claim_failed";
                                                                            r15 = str14;
                                                                            str22 = str22;
                                                                        } catch (java.lang.Throwable th11) {
                                                                            trialAccess3 = this;
                                                                            r38 = c;
                                                                            th = th11;
                                                                            str13 = "claim_failed";
                                                                            r37 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                            str22 = str22;
                                                                            r114 = str14;
                                                                            file = null;
                                                                            r2 = r38;
                                                                            r3 = str13;
                                                                            r4 = r37;
                                                                            r8 = trialAccess3;
                                                                            r18 = r114;
                                                                            if (str22.length() > 0) {
                                                                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                                                            }
                                                                            if (((java.lang.CharSequence) r18).length() > 0) {
                                                                                kotlin.Result.Companion companion14 = kotlin.Result.Companion;
                                                                                r1 = this;
                                                                                r5 = c;
                                                                                kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                                                                r7 = r1;
                                                                                r6 = r5;
                                                                            } else {
                                                                                r6 = c;
                                                                                r7 = r8;
                                                                            }
                                                                            if (file != null) {
                                                                                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                            }
                                                                            installing.remove(id);
                                                                            if (r7.receipt(r6, id) == null) {
                                                                                kotlin.Result.Companion companion15 = kotlin.Result.Companion;
                                                                                new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                            }
                                                                            r7.refresh();
                                                                            throw th;
                                                                        }
                                                                    } catch (java.lang.Exception unused5) {
                                                                        str14 = string;
                                                                        str22 = str22;
                                                                        str22 = string3;
                                                                        str15 = strSha256Hex;
                                                                    } catch (java.lang.LinkageError unused6) {
                                                                        str9 = string;
                                                                        r32 = this;
                                                                        r33 = c;
                                                                        str10 = "claim_failed";
                                                                        r15 = str9;
                                                                        r17 = r33;
                                                                        str = str10;
                                                                        r16 = r32;
                                                                    } catch (java.lang.Throwable th12) {
                                                                        r114 = string;
                                                                        trialAccess3 = this;
                                                                        r38 = c;
                                                                        th = th12;
                                                                        str13 = "claim_failed";
                                                                        r37 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                    }
                                                                    java.lang.String str27 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                    try {
                                                                        str23 = "verify_failed";
                                                                        java.lang.String string6 = Request$default.getString("receipt");
                                                                        ?? r55 = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE;
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNull(string6);
                                                                        FpOpCheckedTrial = r55.fpOpCheckedTrial(r49, id, string6);
                                                                        try {
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(FpOpCheckedTrial.getString("sha"), str22) || FpOpCheckedTrial.getBoolean("revoked")) {
                                                                                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                                                                            }
                                                                            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
                                                                            long j = (jElapsedRealtime + FpOpCheckedTrial.getLong("expires")) - FpOpCheckedTrial.getLong("issued");
                                                                            com.zcplay.plugin.sdk.EncryptedExtensionVault encryptedExtensionVault = com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE;
                                                                            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE;
                                                                            java.lang.String string7 = Request$default.getString("transport_seed");
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                                                            final byte[] bArrUnwrapServerEnvelope = encryptedExtensionVault.unwrapServerEnvelope(bytes2, hotUpdateExtensions.hexToBytes$shared(string7), id, com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(r49));
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.zcplay.shell.runtime.ZkModSignatureVerifier.Companion.sha256Hex(bArrUnwrapServerEnvelope), str22)) {
                                                                                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                                                                            }
                                                                            final java.io.File file2 = new java.io.File(fileDir, str22);
                                                                            java.io.File file3 = !file2.exists() ? file2 : null;
                                                                            try {
                                                                                ?? r56 = r49;
                                                                                try {
                                                                                    java.lang.Object objWithTrial$shared = com.shilapi.xcertplay.media.ExtensionExecutionAccess.INSTANCE.withTrial$shared(r56, id, string6, j, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda8
                                                                                        public final java.lang.Object invoke() {
                                                                                            return com.shilapi.xcertplay.media.TrialAccess.install$lambda$14(r49, id, bArrUnwrapServerEnvelope, file2);
                                                                                        }
                                                                                    });
                                                                                    java.lang.String str28 = id;
                                                                                    r49 = r56;
                                                                                    try {
                                                                                        com.zcplay.shell.runtime.CoreBootLoader.TrialCandidate trialCandidate = (com.zcplay.shell.runtime.CoreBootLoader.TrialCandidate) objWithTrial$shared;
                                                                                        str23 = "install_failed";
                                                                                        com.zcplay.plugin.sdk.EncryptedExtensionVault encryptedExtensionVault2 = com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE;
                                                                                        java.lang.String packageName = r49.getPackageName();
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                                                                                        try {
                                                                                            encryptedExtensionVault2.sealToVault(file2, packageName, str28, com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(r49), bArrUnwrapServerEnvelope, new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(str28));
                                                                                            str28 = str28;
                                                                                            progress.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(98, "installing", 0L, 0L, 12, null));
                                                                                            synchronized (this) {
                                                                                                try {
                                                                                                    ?? r0 = INSTANCE;
                                                                                                    if (r0.fpPaidBlob(r49, str28)) {
                                                                                                        id = str28;
                                                                                                        try {
                                                                                                            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                                                                                                        } catch (java.lang.Throwable th13) {
                                                                                                            th = th13;
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            long jSave = r0.save(r49, str28, string6, FpOpCheckedTrial, jElapsedRealtime);
                                                                                                            str28 = str28;
                                                                                                            r49 = r49;
                                                                                                            com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.attachTrial((android.content.Context) r49, trialCandidate, jSave);
                                                                                                            deadlines.put(str28, java.lang.Long.valueOf(jSave));
                                                                                                            try {
                                                                                                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                                                                                                try {
                                                                                                                    java.lang.String str29 = "installed";
                                                                                                                    try {
                                                                                                                        com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.fpPurgeOwnerRemoved(r49, str28);
                                                                                                                        id = str28;
                                                                                                                        try {
                                                                                                                            success = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success(str28, ext.fpFetchZkmodRev(), kotlin.text.StringsKt.take(str22, 12), bArrUnwrapServerEnvelope.length, false);
                                                                                                                            if (str22.length() > 0) {
                                                                                                                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r49, str22, "installed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, null, 16, null);
                                                                                                                            }
                                                                                                                            if (com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO.length() > 0) {
                                                                                                                                try {
                                                                                                                                    kotlin.Result.Companion companion16 = kotlin.Result.Companion;
                                                                                                                                    r46 = c;
                                                                                                                                    try {
                                                                                                                                        r45 = this;
                                                                                                                                        try {
                                                                                                                                            kotlin.Result.constructor-impl(request$default(this, r46, ext, "cancel", null, null, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, 24, null));
                                                                                                                                            r48 = r46;
                                                                                                                                            r47 = r45;
                                                                                                                                        } catch (java.lang.Throwable th14) {
                                                                                                                                            th = th14;
                                                                                                                                            kotlin.Result.Companion companion17 = kotlin.Result.Companion;
                                                                                                                                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                                                                                                                            r48 = r46;
                                                                                                                                            r47 = r45;
                                                                                                                                        }
                                                                                                                                    } catch (java.lang.Throwable th15) {
                                                                                                                                        th = th15;
                                                                                                                                        r45 = this;
                                                                                                                                    }
                                                                                                                                } catch (java.lang.Throwable th16) {
                                                                                                                                    th = th16;
                                                                                                                                    r45 = this;
                                                                                                                                    r46 = c;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                r47 = this;
                                                                                                                                r48 = c;
                                                                                                                            }
                                                                                                                            installing.remove(id);
                                                                                                                            if (r47.receipt(r48, id) == null) {
                                                                                                                                try {
                                                                                                                                    kotlin.Result.Companion companion18 = kotlin.Result.Companion;
                                                                                                                                    new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                                                                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                                                                } catch (java.lang.Throwable th17) {
                                                                                                                                    kotlin.Result.Companion companion19 = kotlin.Result.Companion;
                                                                                                                                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th17));
                                                                                                                                }
                                                                                                                            }
                                                                                                                            r47.refresh();
                                                                                                                        } catch (java.lang.Exception e3) {
                                                                                                                            e = e3;
                                                                                                                            str22 = str22;
                                                                                                                            r112 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                            r31 = r49;
                                                                                                                            str2 = str29;
                                                                                                                            this = this;
                                                                                                                            file = null;
                                                                                                                            r29 = r31;
                                                                                                                            r28 = str2;
                                                                                                                            r27 = trialAccess2;
                                                                                                                            r111 = r112;
                                                                                                                            java.lang.String simpleName3 = e.getClass().getSimpleName();
                                                                                                                            message = e.getMessage();
                                                                                                                            if (message == null) {
                                                                                                                                message = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                            }
                                                                                                                            str5 = simpleName3 + " " + message;
                                                                                                                            message2 = e.getMessage();
                                                                                                                            if (message2 == null) {
                                                                                                                                message2 = "trial-unavailable";
                                                                                                                            }
                                                                                                                            error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(message2);
                                                                                                                            if (str22.length() > 0) {
                                                                                                                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r29, str22, r28, str5, null, 16, null);
                                                                                                                            }
                                                                                                                            if (((java.lang.CharSequence) r111).length() > 0) {
                                                                                                                                try {
                                                                                                                                    kotlin.Result.Companion companion20 = kotlin.Result.Companion;
                                                                                                                                    str5 = "cancel";
                                                                                                                                    r30 = c;
                                                                                                                                    r28 = ext;
                                                                                                                                    try {
                                                                                                                                        r27 = this;
                                                                                                                                        try {
                                                                                                                                            kotlin.Result.constructor-impl(request$default(this, r30, r28, "cancel", null, null, r111, 24, null));
                                                                                                                                            r25 = r30;
                                                                                                                                            r24 = r28;
                                                                                                                                            str4 = str5;
                                                                                                                                            r23 = r27;
                                                                                                                                        } catch (java.lang.Throwable th18) {
                                                                                                                                            th = th18;
                                                                                                                                            kotlin.Result.Companion companion21 = kotlin.Result.Companion;
                                                                                                                                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                                                                                                                            r25 = r30;
                                                                                                                                            r24 = r28;
                                                                                                                                            str4 = str5;
                                                                                                                                            r23 = r27;
                                                                                                                                        }
                                                                                                                                    } catch (java.lang.Throwable th19) {
                                                                                                                                        th = th19;
                                                                                                                                        r27 = this;
                                                                                                                                    }
                                                                                                                                } catch (java.lang.Throwable th20) {
                                                                                                                                    th = th20;
                                                                                                                                    r30 = c;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                r25 = c;
                                                                                                                                r24 = r28;
                                                                                                                                str4 = str5;
                                                                                                                                r23 = r27;
                                                                                                                            }
                                                                                                                            if (file != null) {
                                                                                                                                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                                                            }
                                                                                                                            installing.remove(id);
                                                                                                                            strReceipt2 = r23.receipt(r25, id);
                                                                                                                            r49 = r25;
                                                                                                                            Add = r24;
                                                                                                                            r50 = str4;
                                                                                                                            r26 = r23;
                                                                                                                            if (strReceipt2 == null) {
                                                                                                                                try {
                                                                                                                                    kotlin.Result.Companion companion22 = kotlin.Result.Companion;
                                                                                                                                    new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                                                                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                                                                    r49 = r25;
                                                                                                                                    Add = r24;
                                                                                                                                    r50 = str4;
                                                                                                                                    r26 = r23;
                                                                                                                                } catch (java.lang.Throwable th21) {
                                                                                                                                    th = th21;
                                                                                                                                    kotlin.Result.Companion companion110 = kotlin.Result.Companion;
                                                                                                                                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                                                                                                                                    r49 = r25;
                                                                                                                                    Add = r24;
                                                                                                                                    r50 = str4;
                                                                                                                                    r26 = r23;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            r26.refresh();
                                                                                                                            success = error;
                                                                                                                        } catch (java.lang.LinkageError unused7) {
                                                                                                                            str22 = str22;
                                                                                                                            file = null;
                                                                                                                            trialAccess = this;
                                                                                                                            r110 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                            r21 = r49;
                                                                                                                            r20 = str29;
                                                                                                                            str3 = "incompatible";
                                                                                                                            error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("trial-incompatible");
                                                                                                                            if (str22.length() > 0) {
                                                                                                                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r21, str22, r20, "incompatible", null, 16, null);
                                                                                                                            }
                                                                                                                            if (((java.lang.CharSequence) r110).length() > 0) {
                                                                                                                                kotlin.Result.Companion companion111 = kotlin.Result.Companion;
                                                                                                                                str3 = "cancel";
                                                                                                                                r22 = c;
                                                                                                                                r20 = ext;
                                                                                                                                trialAccess = this;
                                                                                                                                kotlin.Result.constructor-impl(request$default(this, r22, r20, "cancel", null, null, r110, 24, null));
                                                                                                                                r25 = r22;
                                                                                                                                r24 = r20;
                                                                                                                                str4 = str3;
                                                                                                                                r23 = trialAccess;
                                                                                                                            } else {
                                                                                                                                r25 = c;
                                                                                                                                r24 = r20;
                                                                                                                                str4 = str3;
                                                                                                                                r23 = trialAccess;
                                                                                                                            }
                                                                                                                            if (file != null) {
                                                                                                                                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                                                            }
                                                                                                                            installing.remove(id);
                                                                                                                            strReceipt = r23.receipt(r25, id);
                                                                                                                            r49 = r25;
                                                                                                                            Add = r24;
                                                                                                                            r50 = str4;
                                                                                                                            r26 = r23;
                                                                                                                            if (strReceipt == null) {
                                                                                                                                kotlin.Result.Companion companion112 = kotlin.Result.Companion;
                                                                                                                                new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                                                                r49 = r25;
                                                                                                                                Add = r24;
                                                                                                                                r50 = str4;
                                                                                                                                r26 = r23;
                                                                                                                            }
                                                                                                                            r26.refresh();
                                                                                                                            success = error;
                                                                                                                        } catch (java.lang.Throwable th22) {
                                                                                                                            th = th22;
                                                                                                                            r37 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                            str22 = str22;
                                                                                                                            th = th;
                                                                                                                            r114 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                            r38 = r49;
                                                                                                                            str13 = str29;
                                                                                                                            this = this;
                                                                                                                            file = null;
                                                                                                                            r2 = r38;
                                                                                                                            r3 = str13;
                                                                                                                            r4 = r37;
                                                                                                                            r8 = trialAccess3;
                                                                                                                            r18 = r114;
                                                                                                                            if (str22.length() > 0) {
                                                                                                                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                                                                                                            }
                                                                                                                            if (((java.lang.CharSequence) r18).length() > 0) {
                                                                                                                                kotlin.Result.Companion companion113 = kotlin.Result.Companion;
                                                                                                                                r1 = this;
                                                                                                                                r5 = c;
                                                                                                                                kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                                                                                                                r7 = r1;
                                                                                                                                r6 = r5;
                                                                                                                            } else {
                                                                                                                                r6 = c;
                                                                                                                                r7 = r8;
                                                                                                                            }
                                                                                                                            if (file != null) {
                                                                                                                                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                                                            }
                                                                                                                            installing.remove(id);
                                                                                                                            if (r7.receipt(r6, id) == null) {
                                                                                                                                kotlin.Result.Companion companion114 = kotlin.Result.Companion;
                                                                                                                                new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                                                            }
                                                                                                                            r7.refresh();
                                                                                                                            throw th;
                                                                                                                        }
                                                                                                                    } catch (java.lang.Exception e4) {
                                                                                                                        e = e4;
                                                                                                                        id = str28;
                                                                                                                    } catch (java.lang.LinkageError unused8) {
                                                                                                                        id = str28;
                                                                                                                    } catch (java.lang.Throwable th23) {
                                                                                                                        th = th23;
                                                                                                                        id = str28;
                                                                                                                    }
                                                                                                                } catch (java.lang.Exception e5) {
                                                                                                                    e = e5;
                                                                                                                    id = str28;
                                                                                                                    r49 = r49;
                                                                                                                    str23 = str23;
                                                                                                                    FpOpCheckedTrial = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                    str22 = str22;
                                                                                                                    success = FpOpCheckedTrial;
                                                                                                                    r19 = this;
                                                                                                                    str2 = str23;
                                                                                                                    r31 = r49;
                                                                                                                    trialAccess2 = r19;
                                                                                                                    r112 = success;
                                                                                                                } catch (java.lang.LinkageError unused9) {
                                                                                                                    id = str28;
                                                                                                                    FpOpCheckedTrial = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                    str22 = str22;
                                                                                                                    this = this;
                                                                                                                    success = FpOpCheckedTrial;
                                                                                                                    r11 = this;
                                                                                                                    str = str23;
                                                                                                                    r17 = r49;
                                                                                                                    r16 = r11;
                                                                                                                    r15 = success;
                                                                                                                    file = null;
                                                                                                                    r21 = r17;
                                                                                                                    r20 = str;
                                                                                                                    trialAccess = r16;
                                                                                                                    r110 = r15;
                                                                                                                } catch (java.lang.Throwable th24) {
                                                                                                                    th = th24;
                                                                                                                    id = str28;
                                                                                                                    r49 = r49;
                                                                                                                    str23 = str23;
                                                                                                                    Request$default = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                    FpOpCheckedTrial = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                    str22 = str22;
                                                                                                                    th = th;
                                                                                                                    r113 = FpOpCheckedTrial;
                                                                                                                    r36 = r49;
                                                                                                                    r35 = Request$default;
                                                                                                                    r34 = this;
                                                                                                                    str12 = str23;
                                                                                                                    str13 = str12;
                                                                                                                    r38 = r36;
                                                                                                                    r37 = r35;
                                                                                                                    trialAccess3 = r34;
                                                                                                                    r114 = r113;
                                                                                                                    file = null;
                                                                                                                    r2 = r38;
                                                                                                                    r3 = str13;
                                                                                                                    r4 = r37;
                                                                                                                    r8 = trialAccess3;
                                                                                                                    r18 = r114;
                                                                                                                    if (str22.length() > 0) {
                                                                                                                        com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                                                                                                    }
                                                                                                                    if (((java.lang.CharSequence) r18).length() > 0) {
                                                                                                                        kotlin.Result.Companion companion115 = kotlin.Result.Companion;
                                                                                                                        r1 = this;
                                                                                                                        r5 = c;
                                                                                                                        kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                                                                                                        r7 = r1;
                                                                                                                        r6 = r5;
                                                                                                                    } else {
                                                                                                                        r6 = c;
                                                                                                                        r7 = r8;
                                                                                                                    }
                                                                                                                    if (file != null) {
                                                                                                                        java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                                                    }
                                                                                                                    installing.remove(id);
                                                                                                                    if (r7.receipt(r6, id) == null) {
                                                                                                                        kotlin.Result.Companion companion116 = kotlin.Result.Companion;
                                                                                                                        new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                                                    }
                                                                                                                    r7.refresh();
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            } catch (java.lang.Throwable th25) {
                                                                                                                th = th25;
                                                                                                                trialAccess6 = this;
                                                                                                                id = str28;
                                                                                                                str21 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                str27 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                                                str22 = str22;
                                                                                                                file = null;
                                                                                                                r44 = r49;
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } catch (java.lang.Throwable th26) {
                                                                                                            th = th26;
                                                                                                            id = str28;
                                                                                                            r49 = r49;
                                                                                                            file = file3;
                                                                                                            r44 = r49;
                                                                                                            str21 = str24;
                                                                                                            this = this;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (java.lang.Throwable th27) {
                                                                                                    th = th27;
                                                                                                    id = str28;
                                                                                                }
                                                                                                file = file3;
                                                                                                r44 = r49;
                                                                                                str21 = str24;
                                                                                                this = this;
                                                                                                try {
                                                                                                    throw th;
                                                                                                } catch (java.lang.Exception e6) {
                                                                                                    e = e6;
                                                                                                    r111 = str27;
                                                                                                    r28 = "install_failed";
                                                                                                    r29 = r44;
                                                                                                    r27 = trialAccess6;
                                                                                                } catch (java.lang.LinkageError unused10) {
                                                                                                    r110 = str27;
                                                                                                    r20 = "install_failed";
                                                                                                    r21 = r44;
                                                                                                    trialAccess = trialAccess6;
                                                                                                } catch (java.lang.Throwable th28) {
                                                                                                    th = th28;
                                                                                                    r18 = str27;
                                                                                                    r3 = "install_failed";
                                                                                                    r2 = r44;
                                                                                                    r4 = str21;
                                                                                                    r8 = trialAccess6;
                                                                                                    if (str22.length() > 0) {
                                                                                                        com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                                                                                    }
                                                                                                    if (((java.lang.CharSequence) r18).length() > 0) {
                                                                                                        kotlin.Result.Companion companion117 = kotlin.Result.Companion;
                                                                                                        r1 = this;
                                                                                                        r5 = c;
                                                                                                        kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                                                                                        r7 = r1;
                                                                                                        r6 = r5;
                                                                                                    } else {
                                                                                                        r6 = c;
                                                                                                        r7 = r8;
                                                                                                    }
                                                                                                    if (file != null) {
                                                                                                        java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                                    }
                                                                                                    installing.remove(id);
                                                                                                    if (r7.receipt(r6, id) == null) {
                                                                                                        kotlin.Result.Companion companion118 = kotlin.Result.Companion;
                                                                                                        new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                                    }
                                                                                                    r7.refresh();
                                                                                                    throw th;
                                                                                                }
                                                                                            }
                                                                                        } catch (java.lang.Exception e7) {
                                                                                            e = e7;
                                                                                            id = str28;
                                                                                            r43 = r49;
                                                                                            str20 = str23;
                                                                                            r42 = r43;
                                                                                            this = this;
                                                                                            str19 = str20;
                                                                                            r111 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                            r28 = str19;
                                                                                            file = file3;
                                                                                            r29 = r42;
                                                                                            r27 = trialAccess5;
                                                                                        } catch (java.lang.LinkageError unused11) {
                                                                                            id = str28;
                                                                                            r41 = r49;
                                                                                            str18 = str23;
                                                                                            r110 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                            r20 = str18;
                                                                                            file = file3;
                                                                                            r21 = r41;
                                                                                            this = this;
                                                                                        } catch (java.lang.Throwable th29) {
                                                                                            th = th29;
                                                                                            id = str28;
                                                                                            r40 = r49;
                                                                                            str17 = str23;
                                                                                            r39 = r40;
                                                                                            this = this;
                                                                                            str16 = str17;
                                                                                            th = th;
                                                                                            r18 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                            r3 = str16;
                                                                                            file = file3;
                                                                                            r2 = r39;
                                                                                            r4 = str24;
                                                                                            r8 = trialAccess4;
                                                                                            if (str22.length() > 0) {
                                                                                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                                                                            }
                                                                                            if (((java.lang.CharSequence) r18).length() > 0) {
                                                                                                kotlin.Result.Companion companion119 = kotlin.Result.Companion;
                                                                                                r1 = this;
                                                                                                r5 = c;
                                                                                                kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                                                                                r7 = r1;
                                                                                                r6 = r5;
                                                                                            } else {
                                                                                                r6 = c;
                                                                                                r7 = r8;
                                                                                            }
                                                                                            if (file != null) {
                                                                                                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                            }
                                                                                            installing.remove(id);
                                                                                            if (r7.receipt(r6, id) == null) {
                                                                                                kotlin.Result.Companion companion1110 = kotlin.Result.Companion;
                                                                                                new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                            }
                                                                                            r7.refresh();
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (java.lang.Exception e8) {
                                                                                        e = e8;
                                                                                        id = str28;
                                                                                        r43 = r49;
                                                                                        str20 = str23;
                                                                                    } catch (java.lang.LinkageError unused12) {
                                                                                        id = str28;
                                                                                    } catch (java.lang.Throwable th30) {
                                                                                        th = th30;
                                                                                        id = str28;
                                                                                        r40 = r49;
                                                                                        str17 = str23;
                                                                                    }
                                                                                } catch (java.lang.Exception e9) {
                                                                                    e = e9;
                                                                                    trialAccess5 = this;
                                                                                    id = id;
                                                                                    r42 = r56;
                                                                                    str19 = str23;
                                                                                    r111 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                    r28 = str19;
                                                                                    file = file3;
                                                                                    r29 = r42;
                                                                                    r27 = trialAccess5;
                                                                                } catch (java.lang.LinkageError unused13) {
                                                                                    id = id;
                                                                                    r41 = r56;
                                                                                    str18 = str23;
                                                                                    r110 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                    r20 = str18;
                                                                                    file = file3;
                                                                                    r21 = r41;
                                                                                    this = this;
                                                                                } catch (java.lang.Throwable th31) {
                                                                                    th = th31;
                                                                                    trialAccess4 = this;
                                                                                    id = id;
                                                                                    r39 = r56;
                                                                                    str16 = str23;
                                                                                    th = th;
                                                                                    r18 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                                    r3 = str16;
                                                                                    file = file3;
                                                                                    r2 = r39;
                                                                                    r4 = str24;
                                                                                    r8 = trialAccess4;
                                                                                    if (str22.length() > 0) {
                                                                                        com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                                                                    }
                                                                                    if (((java.lang.CharSequence) r18).length() > 0) {
                                                                                        kotlin.Result.Companion companion1111 = kotlin.Result.Companion;
                                                                                        r1 = this;
                                                                                        r5 = c;
                                                                                        kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                                                                        r7 = r1;
                                                                                        r6 = r5;
                                                                                    } else {
                                                                                        r6 = c;
                                                                                        r7 = r8;
                                                                                    }
                                                                                    if (file != null) {
                                                                                        java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                                    }
                                                                                    installing.remove(id);
                                                                                    if (r7.receipt(r6, id) == null) {
                                                                                        kotlin.Result.Companion companion1112 = kotlin.Result.Companion;
                                                                                        new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                                    }
                                                                                    r7.refresh();
                                                                                    throw th;
                                                                                }
                                                                            } catch (java.lang.Exception e10) {
                                                                                e = e10;
                                                                                r43 = r49;
                                                                                str20 = str23;
                                                                            } catch (java.lang.LinkageError unused14) {
                                                                            } catch (java.lang.Throwable th32) {
                                                                                th = th32;
                                                                                r40 = r49;
                                                                                str17 = str23;
                                                                            }
                                                                        } catch (java.lang.Exception e11) {
                                                                            e = e11;
                                                                            success = FpOpCheckedTrial;
                                                                            r19 = this;
                                                                            str2 = str23;
                                                                            r31 = r49;
                                                                            trialAccess2 = r19;
                                                                            r112 = success;
                                                                        } catch (java.lang.LinkageError unused15) {
                                                                            success = FpOpCheckedTrial;
                                                                            r11 = this;
                                                                            str = str23;
                                                                            r17 = r49;
                                                                            r16 = r11;
                                                                            r15 = success;
                                                                            file = null;
                                                                            r21 = r17;
                                                                            r20 = str;
                                                                            trialAccess = r16;
                                                                            r110 = r15;
                                                                        } catch (java.lang.Throwable th33) {
                                                                            th = th33;
                                                                            th = th;
                                                                            r113 = FpOpCheckedTrial;
                                                                            r36 = r49;
                                                                            r35 = Request$default;
                                                                            r34 = this;
                                                                            str12 = str23;
                                                                            str13 = str12;
                                                                            r38 = r36;
                                                                            r37 = r35;
                                                                            trialAccess3 = r34;
                                                                            r114 = r113;
                                                                            file = null;
                                                                            r2 = r38;
                                                                            r3 = str13;
                                                                            r4 = r37;
                                                                            r8 = trialAccess3;
                                                                            r18 = r114;
                                                                            if (str22.length() > 0) {
                                                                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                                                            }
                                                                            if (((java.lang.CharSequence) r18).length() > 0) {
                                                                                kotlin.Result.Companion companion1113 = kotlin.Result.Companion;
                                                                                r1 = this;
                                                                                r5 = c;
                                                                                kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                                                                r7 = r1;
                                                                                r6 = r5;
                                                                            } else {
                                                                                r6 = c;
                                                                                r7 = r8;
                                                                            }
                                                                            if (file != null) {
                                                                                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                                            }
                                                                            installing.remove(id);
                                                                            if (r7.receipt(r6, id) == null) {
                                                                                kotlin.Result.Companion companion1114 = kotlin.Result.Companion;
                                                                                new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                            }
                                                                            r7.refresh();
                                                                            throw th;
                                                                        }
                                                                    } catch (java.lang.Exception e12) {
                                                                        e = e12;
                                                                        r49 = r49;
                                                                        str23 = str23;
                                                                    } catch (java.lang.LinkageError unused16) {
                                                                    } catch (java.lang.Throwable th34) {
                                                                        th = th34;
                                                                        r49 = r49;
                                                                        str23 = str23;
                                                                    }
                                                                    FpOpCheckedTrial = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                    str22 = str22;
                                                                    success = FpOpCheckedTrial;
                                                                    r19 = this;
                                                                } catch (java.lang.Throwable th35) {
                                                                    fileDownloadHttpsFile$shared.delete();
                                                                    throw th35;
                                                                }
                                                            } catch (java.lang.Exception e13) {
                                                                e = e13;
                                                                this = this;
                                                                str22 = string2;
                                                                str8 = string;
                                                                c = c;
                                                            } catch (java.lang.LinkageError unused17) {
                                                                str22 = string2;
                                                                str11 = string;
                                                                r53 = this;
                                                                r54 = c;
                                                            } catch (java.lang.Throwable th36) {
                                                                th = th36;
                                                                this = this;
                                                                str22 = string2;
                                                                str6 = string;
                                                                str26 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                                c = c;
                                                            }
                                                        } catch (java.lang.Exception e14) {
                                                            e = e14;
                                                            str22 = string2;
                                                            str8 = string;
                                                        } catch (java.lang.LinkageError unused18) {
                                                            str22 = string2;
                                                            str7 = string;
                                                            str23 = str23;
                                                            r53 = this;
                                                            r54 = c;
                                                            str11 = str7;
                                                            str10 = str23;
                                                            r33 = r54;
                                                            r32 = r53;
                                                            str9 = str11;
                                                            r15 = str9;
                                                            r17 = r33;
                                                            str = str10;
                                                            r16 = r32;
                                                            file = null;
                                                            r21 = r17;
                                                            r20 = str;
                                                            trialAccess = r16;
                                                            r110 = r15;
                                                            str3 = "incompatible";
                                                            error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("trial-incompatible");
                                                            if (str22.length() > 0) {
                                                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r21, str22, r20, "incompatible", null, 16, null);
                                                            }
                                                            if (((java.lang.CharSequence) r110).length() > 0) {
                                                                kotlin.Result.Companion companion1115 = kotlin.Result.Companion;
                                                                str3 = "cancel";
                                                                r22 = c;
                                                                r20 = ext;
                                                                trialAccess = this;
                                                                kotlin.Result.constructor-impl(request$default(this, r22, r20, "cancel", null, null, r110, 24, null));
                                                                r25 = r22;
                                                                r24 = r20;
                                                                str4 = str3;
                                                                r23 = trialAccess;
                                                            } else {
                                                                r25 = c;
                                                                r24 = r20;
                                                                str4 = str3;
                                                                r23 = trialAccess;
                                                            }
                                                            if (file != null) {
                                                                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                            }
                                                            installing.remove(id);
                                                            strReceipt = r23.receipt(r25, id);
                                                            r49 = r25;
                                                            Add = r24;
                                                            r50 = str4;
                                                            r26 = r23;
                                                            if (strReceipt == null) {
                                                                kotlin.Result.Companion companion1116 = kotlin.Result.Companion;
                                                                new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                                r49 = r25;
                                                                Add = r24;
                                                                r50 = str4;
                                                                r26 = r23;
                                                            }
                                                            r26.refresh();
                                                            success = error;
                                                            return success;
                                                        } catch (java.lang.Throwable th37) {
                                                            th = th37;
                                                            str22 = string2;
                                                            str6 = string;
                                                            str26 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                            th = th;
                                                            r36 = c;
                                                            r35 = str26;
                                                            r34 = this;
                                                            str12 = str23;
                                                            r113 = str6;
                                                            str13 = str12;
                                                            r38 = r36;
                                                            r37 = r35;
                                                            trialAccess3 = r34;
                                                            r114 = r113;
                                                            file = null;
                                                            r2 = r38;
                                                            r3 = str13;
                                                            r4 = r37;
                                                            r8 = trialAccess3;
                                                            r18 = r114;
                                                            if (str22.length() > 0) {
                                                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                                            }
                                                            if (((java.lang.CharSequence) r18).length() > 0) {
                                                                kotlin.Result.Companion companion1117 = kotlin.Result.Companion;
                                                                r1 = this;
                                                                r5 = c;
                                                                kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                                                r7 = r1;
                                                                r6 = r5;
                                                            } else {
                                                                r6 = c;
                                                                r7 = r8;
                                                            }
                                                            if (file != null) {
                                                                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                            }
                                                            installing.remove(id);
                                                            if (r7.receipt(r6, id) == null) {
                                                                kotlin.Result.Companion companion1118 = kotlin.Result.Companion;
                                                                new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                            }
                                                            r7.refresh();
                                                            throw th;
                                                        }
                                                        str8 = string;
                                                        str2 = str23;
                                                        r112 = str8;
                                                        r31 = c;
                                                        trialAccess2 = this;
                                                        file = null;
                                                        r29 = r31;
                                                        r28 = str2;
                                                        r27 = trialAccess2;
                                                        r111 = r112;
                                                        java.lang.String simpleName4 = e.getClass().getSimpleName();
                                                        message = e.getMessage();
                                                        if (message == null) {
                                                            message = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                                        }
                                                        str5 = simpleName4 + " " + message;
                                                        message2 = e.getMessage();
                                                        if (message2 == null) {
                                                            message2 = "trial-unavailable";
                                                        }
                                                        error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(message2);
                                                        if (str22.length() > 0) {
                                                            com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r29, str22, r28, str5, null, 16, null);
                                                        }
                                                        if (((java.lang.CharSequence) r111).length() > 0) {
                                                            kotlin.Result.Companion companion23 = kotlin.Result.Companion;
                                                            str5 = "cancel";
                                                            r30 = c;
                                                            r28 = ext;
                                                            r27 = this;
                                                            kotlin.Result.constructor-impl(request$default(this, r30, r28, "cancel", null, null, r111, 24, null));
                                                            r25 = r30;
                                                            r24 = r28;
                                                            str4 = str5;
                                                            r23 = r27;
                                                        } else {
                                                            r25 = c;
                                                            r24 = r28;
                                                            str4 = str5;
                                                            r23 = r27;
                                                        }
                                                        if (file != null) {
                                                            java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                                        }
                                                        installing.remove(id);
                                                        strReceipt2 = r23.receipt(r25, id);
                                                        r49 = r25;
                                                        Add = r24;
                                                        r50 = str4;
                                                        r26 = r23;
                                                        if (strReceipt2 == null) {
                                                            kotlin.Result.Companion companion24 = kotlin.Result.Companion;
                                                            new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                                            r49 = r25;
                                                            Add = r24;
                                                            r50 = str4;
                                                            r26 = r23;
                                                        }
                                                        r26.refresh();
                                                        success = error;
                                                    }
                                                }
                                                throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                                            } catch (java.lang.Exception e15) {
                                                e = e15;
                                            } catch (java.lang.LinkageError unused19) {
                                            } catch (java.lang.Throwable th38) {
                                                th = th38;
                                            }
                                        } catch (java.lang.Exception e16) {
                                            e = e16;
                                        } catch (java.lang.LinkageError unused20) {
                                        } catch (java.lang.Throwable th39) {
                                            th = th39;
                                        }
                                    } catch (java.lang.Exception e17) {
                                        e = e17;
                                        r10 = this;
                                        r49 = c;
                                        r19 = r10;
                                    } catch (java.lang.LinkageError unused21) {
                                        r11 = this;
                                        r49 = c;
                                    } catch (java.lang.Throwable th40) {
                                        th = th40;
                                        r9 = this;
                                        r49 = c;
                                        r50 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                        file = null;
                                        r14 = r49;
                                        r13 = r50;
                                        r12 = r9;
                                        th = th;
                                        r2 = r14;
                                        r3 = str23;
                                        r4 = r13;
                                        r8 = r12;
                                        r18 = success;
                                        if (str22.length() > 0) {
                                            com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                        }
                                        if (((java.lang.CharSequence) r18).length() > 0) {
                                            kotlin.Result.Companion companion1119 = kotlin.Result.Companion;
                                            r1 = this;
                                            r5 = c;
                                            kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                            r7 = r1;
                                            r6 = r5;
                                        } else {
                                            r6 = c;
                                            r7 = r8;
                                        }
                                        if (file != null) {
                                            java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                        }
                                        installing.remove(id);
                                        if (r7.receipt(r6, id) == null) {
                                            kotlin.Result.Companion companion11110 = kotlin.Result.Companion;
                                            new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                        }
                                        r7.refresh();
                                        throw th;
                                    }
                                } catch (java.lang.Exception e18) {
                                    e = e18;
                                    r27 = this;
                                    r28 = "download_failed";
                                    r29 = r49;
                                    r111 = success;
                                } catch (java.lang.LinkageError unused22) {
                                    trialAccess = this;
                                    r20 = "download_failed";
                                    r21 = r49;
                                    r110 = success;
                                } catch (java.lang.Throwable th41) {
                                    th = th41;
                                    r12 = this;
                                    r13 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                    r14 = r49;
                                    th = th;
                                    r2 = r14;
                                    r3 = str23;
                                    r4 = r13;
                                    r8 = r12;
                                    r18 = success;
                                    if (str22.length() > 0) {
                                        com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                                    }
                                    if (((java.lang.CharSequence) r18).length() > 0) {
                                        kotlin.Result.Companion companion11111 = kotlin.Result.Companion;
                                        r1 = this;
                                        r5 = c;
                                        kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                        r7 = r1;
                                        r6 = r5;
                                    } else {
                                        r6 = c;
                                        r7 = r8;
                                    }
                                    if (file != null) {
                                        java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                    }
                                    installing.remove(id);
                                    if (r7.receipt(r6, id) == null) {
                                        kotlin.Result.Companion companion11112 = kotlin.Result.Companion;
                                        new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                    }
                                    r7.refresh();
                                    throw th;
                                }
                                str2 = str23;
                                r31 = r49;
                                trialAccess2 = r19;
                                r112 = success;
                                file = null;
                                r29 = r31;
                                r28 = str2;
                                r27 = trialAccess2;
                                r111 = r112;
                                java.lang.String simpleName5 = e.getClass().getSimpleName();
                                message = e.getMessage();
                                if (message == null) {
                                    message = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                                }
                                str5 = simpleName5 + " " + message;
                                message2 = e.getMessage();
                                if (message2 == null) {
                                    message2 = "trial-unavailable";
                                }
                                error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(message2);
                                if (str22.length() > 0) {
                                    com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r29, str22, r28, str5, null, 16, null);
                                }
                                if (((java.lang.CharSequence) r111).length() > 0) {
                                    kotlin.Result.Companion companion25 = kotlin.Result.Companion;
                                    str5 = "cancel";
                                    r30 = c;
                                    r28 = ext;
                                    r27 = this;
                                    kotlin.Result.constructor-impl(request$default(this, r30, r28, "cancel", null, null, r111, 24, null));
                                    r25 = r30;
                                    r24 = r28;
                                    str4 = str5;
                                    r23 = r27;
                                } else {
                                    r25 = c;
                                    r24 = r28;
                                    str4 = str5;
                                    r23 = r27;
                                }
                                if (file != null) {
                                    java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                                }
                                installing.remove(id);
                                strReceipt2 = r23.receipt(r25, id);
                                r49 = r25;
                                Add = r24;
                                r50 = str4;
                                r26 = r23;
                                if (strReceipt2 == null) {
                                    kotlin.Result.Companion companion26 = kotlin.Result.Companion;
                                    new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                    r49 = r25;
                                    Add = r24;
                                    r50 = str4;
                                    r26 = r23;
                                }
                                r26.refresh();
                                success = error;
                            }
                            return success;
                        } catch (java.lang.Exception e19) {
                            e = e19;
                        } catch (java.lang.LinkageError unused23) {
                        } catch (java.lang.Throwable th42) {
                            th = th42;
                            file = null;
                            r14 = r49;
                            r13 = r50;
                            r12 = r9;
                            th = th;
                            r2 = r14;
                            r3 = str23;
                            r4 = r13;
                            r8 = r12;
                            r18 = success;
                            if (str22.length() > 0) {
                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r2, str22, r3, r4, null, 16, null);
                            }
                            if (((java.lang.CharSequence) r18).length() > 0) {
                                kotlin.Result.Companion companion11113 = kotlin.Result.Companion;
                                r1 = this;
                                r5 = c;
                                kotlin.Result.constructor-impl(request$default(r1, r5, ext, "cancel", null, null, r18, 24, null));
                                r7 = r1;
                                r6 = r5;
                            } else {
                                r6 = c;
                                r7 = r8;
                            }
                            if (file != null) {
                                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
                            }
                            installing.remove(id);
                            if (r7.receipt(r6, id) == null) {
                                kotlin.Result.Companion companion11114 = kotlin.Result.Companion;
                                new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                            }
                            r7.refresh();
                            throw th;
                        }
                    } catch (java.lang.LinkageError unused24) {
                        r11 = this;
                    }
                } catch (java.lang.LinkageError unused25) {
                    r11 = this;
                }
            } catch (java.lang.Exception e20) {
                e = e20;
                r10 = this;
                r49 = r49;
            } catch (java.lang.Throwable th43) {
                th = th43;
                r9 = this;
                r49 = r49;
            }
            str = str23;
            r17 = r49;
            r16 = r11;
            r15 = success;
            file = null;
            r21 = r17;
            r20 = str;
            trialAccess = r16;
            r110 = r15;
            str3 = "incompatible";
            error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("trial-incompatible");
            if (str22.length() > 0) {
                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, r21, str22, r20, "incompatible", null, 16, null);
            }
            if (((java.lang.CharSequence) r110).length() > 0) {
                kotlin.Result.Companion companion11115 = kotlin.Result.Companion;
                str3 = "cancel";
                r22 = c;
                r20 = ext;
                trialAccess = this;
                kotlin.Result.constructor-impl(request$default(this, r22, r20, "cancel", null, null, r110, 24, null));
                r25 = r22;
                r24 = r20;
                str4 = str3;
                r23 = trialAccess;
            } else {
                r25 = c;
                r24 = r20;
                str4 = str3;
                r23 = trialAccess;
            }
            if (file != null) {
                java.lang.Boolean.valueOf(kotlin.io.FilesKt.deleteRecursively(file));
            }
            installing.remove(id);
            strReceipt = r23.receipt(r25, id);
            r49 = r25;
            Add = r24;
            r50 = str4;
            r26 = r23;
            if (strReceipt == null) {
                kotlin.Result.Companion companion11116 = kotlin.Result.Companion;
                new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                r49 = r25;
                Add = r24;
                r50 = str4;
                r26 = r23;
            }
            r26.refresh();
            success = error;
            return success;
        } catch (java.lang.Throwable th44) {
            ?? r57 = success;
            th = th44;
            r18 = r57;
            r2 = r49;
            r3 = Add;
            r4 = r50;
            r8 = r26;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.zcplay.shell.runtime.CoreBootLoader.TrialCandidate install$lambda$14(android.content.Context context, java.lang.String str, byte[] bArr, java.io.File file) {
        com.zcplay.shell.runtime.CoreBootLoader coreBootLoader = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE;
        java.io.File file2 = new java.io.File(file, "runtime");
        file2.mkdirs();
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        return coreBootLoader.prepareTrial(context, str, bArr, file2);
    }

    private final boolean fpPaidBlob(android.content.Context context, java.lang.String str) {
        return com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.hasVaultEntry(com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.vaultRootDir(context), str);
    }

    static /* synthetic */ long save$default(com.shilapi.xcertplay.media.TrialAccess trialAccess, android.content.Context context, java.lang.String str, java.lang.String str2, org.json.JSONObject jSONObject, long j, int i, java.lang.Object obj) {
        if ((i & 16) != 0) {
            j = android.os.SystemClock.elapsedRealtime();
        }
        return trialAccess.save(context, str, str2, jSONObject, j);
    }

    private final synchronized long save(android.content.Context c, java.lang.String id, java.lang.String token, org.json.JSONObject grant, long elapsed) {
        long j;
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis() - (android.os.SystemClock.elapsedRealtime() - elapsed);
        long j2 = grant.getLong("expires") - grant.getLong("issued");
        j = elapsed + j2;
        if (j <= android.os.SystemClock.elapsedRealtime() || pending.contains(id) || fpPaidBlob(c, id)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        android.content.SharedPreferences.Editor editorPutInt = prefs(c).edit().putString("lease." + id, token).putLong("wall." + id, jCurrentTimeMillis).putLong("latest." + id, jCurrentTimeMillis).putLong("elapsed." + id, elapsed).putInt("boot." + id, boot(c));
        if (j2 > 900000) {
            editorPutInt.remove("warn." + id);
        }
        if (!editorPutInt.commit()) {
            throw new java.lang.IllegalStateException("Check failed.");
        }
        return j;
    }

    public final synchronized void start(android.content.Context context) {
        java.lang.Object obj;
        java.lang.String strReceipt;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (app != null) {
            return;
        }
        final android.content.Context applicationContext = context.getApplicationContext();
        app = applicationContext;
        android.content.IntentFilter intentFilter = new android.content.IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        android.content.BroadcastReceiver broadcastReceiver = new android.content.BroadcastReceiver() { // from class: com.shilapi.xcertplay.media.TrialAccess$start$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(android.content.Context ctx, android.content.Intent intent) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ctx, "ctx");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
                com.shilapi.xcertplay.media.TrialAccess.INSTANCE.refresh();
            }
        };
        if (android.os.Build.VERSION.SDK_INT >= 33) {
            applicationContext.registerReceiver(broadcastReceiver, intentFilter, 4);
        } else {
            applicationContext.registerReceiver(broadcastReceiver, intentFilter);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(applicationContext);
        java.util.Set<java.lang.String> setKeySet = prefs(applicationContext).getAll().keySet();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj2 : setKeySet) {
            java.lang.String str = (java.lang.String) obj2;
            kotlin.jvm.internal.Intrinsics.checkNotNull(str);
            if (kotlin.text.StringsKt.startsWith$default(str, "lease.", false, 2, (java.lang.Object) null)) {
                arrayList.add(obj2);
            }
        }
        java.util.ArrayList<java.lang.String> arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (java.lang.String str2 : arrayList2) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(str2);
            arrayList3.add(kotlin.text.StringsKt.removePrefix(str2, "lease."));
        }
        java.util.ArrayList arrayList4 = arrayList3;
        java.lang.String[] list = root(applicationContext).list();
        if (list == null) {
            list = new java.lang.String[0];
        }
        java.util.List listPlus = kotlin.collections.CollectionsKt.plus(arrayList4, list);
        java.util.ArrayList arrayList5 = new java.util.ArrayList();
        for (java.lang.Object obj3 : listPlus) {
            if (validId.matches((java.lang.String) obj3)) {
                arrayList5.add(obj3);
            }
        }
        for (final java.lang.String str3 : kotlin.collections.CollectionsKt.toSet(arrayList5)) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.TrialAccess trialAccess = this;
                if (fpPaidBlob(applicationContext, str3) || fpVerifySelf(str3) || (strReceipt = receipt(applicationContext, str3)) == null) {
                    erase(applicationContext, str3);
                } else {
                    org.json.JSONObject jSONObjectFpOpCheckedTrial = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpCheckedTrial(applicationContext, str3, strReceipt);
                    if (left(applicationContext, str3, jSONObjectFpOpCheckedTrial) <= 0 || jSONObjectFpOpCheckedTrial.getBoolean("revoked")) {
                        expire(applicationContext, str3);
                    } else {
                        java.lang.String string = jSONObjectFpOpCheckedTrial.getString("sha");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(string);
                        if (!new kotlin.text.Regex("[0-9a-f]{64}").matches(string)) {
                            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                        }
                        final java.io.File file = new java.io.File(dir(applicationContext, str3), string);
                        com.zcplay.plugin.sdk.EncryptedExtensionVault encryptedExtensionVault = com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE;
                        java.lang.String packageName = applicationContext.getPackageName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        final byte[] bArrOpenFromVault = encryptedExtensionVault.openFromVault(file, packageName, str3, com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(applicationContext), new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(str3));
                        if (bArrOpenFromVault == null) {
                            throw new java.lang.IllegalStateException("trial-payload".toString());
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.zcplay.shell.runtime.ZkModSignatureVerifier.Companion.sha256Hex(bArrOpenFromVault), string)) {
                            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                        }
                        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() + left(applicationContext, str3, jSONObjectFpOpCheckedTrial);
                        try {
                            java.lang.Object objWithTrial$shared = com.shilapi.xcertplay.media.ExtensionExecutionAccess.INSTANCE.withTrial$shared(applicationContext, str3, strReceipt, jElapsedRealtime, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda5
                                public final java.lang.Object invoke() {
                                    return com.shilapi.xcertplay.media.TrialAccess.start$lambda$27$lambda$24(applicationContext, str3, bArrOpenFromVault, file);
                                }
                            });
                            str3 = str3;
                            com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.attachTrial(applicationContext, (com.zcplay.shell.runtime.CoreBootLoader.TrialCandidate) objWithTrial$shared, jElapsedRealtime);
                            deadlines.put(str3, java.lang.Long.valueOf(jElapsedRealtime));
                            java.io.File[] fileArrListFiles = dir(applicationContext, str3).listFiles();
                            if (fileArrListFiles != null) {
                                java.util.ArrayList<java.io.File> arrayList6 = new java.util.ArrayList();
                                for (java.io.File file2 : fileArrListFiles) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(file2, file)) {
                                        arrayList6.add(file2);
                                    }
                                }
                                for (java.io.File file3 : arrayList6) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(file3);
                                    kotlin.io.FilesKt.deleteRecursively(file3);
                                }
                            }
                        } catch (java.lang.Throwable th) {
                            th = th;
                            str3 = str3;
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        }
                    }
                }
                obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th2) {
                th = th2;
            }
            if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
                INSTANCE.erase(applicationContext, str3);
            }
        }
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.zcplay.shell.runtime.CoreBootLoader.TrialCandidate start$lambda$27$lambda$24(android.content.Context context, java.lang.String str, byte[] bArr, java.io.File file) {
        com.zcplay.shell.runtime.CoreBootLoader coreBootLoader = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(context);
        java.io.File file2 = new java.io.File(file, "runtime");
        file2.mkdirs();
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        return coreBootLoader.prepareTrial(context, str, bArr, file2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x008a  */
    private final long left(android.content.Context c, java.lang.String id, org.json.JSONObject grant) throws org.json.JSONException {
        boolean z;
        android.content.SharedPreferences sharedPreferencesPrefs = prefs(c);
        long j = sharedPreferencesPrefs.getLong("wall." + id, 0L);
        long j2 = sharedPreferencesPrefs.getLong("latest." + id, 0L);
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis();
        int iBoot = boot(c);
        if (jCurrentTimeMillis > j2) {
            sharedPreferencesPrefs.edit().putLong("latest." + id, jCurrentTimeMillis).apply();
        }
        com.shilapi.xcertplay.media.TrialTime trialTime = com.shilapi.xcertplay.media.TrialTime.INSTANCE;
        long j3 = grant.getLong("expires");
        long j4 = grant.getLong("issued");
        long j5 = sharedPreferencesPrefs.getLong("elapsed." + id, 0L);
        if (iBoot >= 0) {
            if (iBoot == sharedPreferencesPrefs.getInt("boot." + id, -1)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return trialTime.remaining(j3, j4, j, j5, z, jCurrentTimeMillis, android.os.SystemClock.elapsedRealtime(), j2);
    }

    public final void refresh() {
        final android.content.Context context = app;
        if (context == null) {
            return;
        }
        if (deadlines.isEmpty() && pending.isEmpty()) {
            return;
        }
        worker.execute(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.media.TrialAccess.refresh$lambda$29(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refresh$lambda$29(android.content.Context context) {
        INSTANCE.fpOpSweep(context);
    }

    private final boolean fpInSess(java.lang.String str) {
        if (com.zcplay.shell.runtime.PluginHostActivity.Companion.active(str)) {
            return true;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AIRPLAY_CINEMA)) {
            java.lang.Boolean boolCinemaPlaybackActive = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.cinemaPlaybackActive(str);
            return boolCinemaPlaybackActive != null ? boolCinemaPlaybackActive.booleanValue() : com.zcplay.shell.runtime.PluginHostService.Companion.isRunningFor(str);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR)) {
            return com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.hasLiveStream(str);
        }
        return ((java.lang.Boolean) busy.invoke(str)).booleanValue() || com.zcplay.shell.runtime.PluginHostService.Companion.isRunningFor(str);
    }

    private final synchronized void fpOpSweep(android.content.Context context) {
        java.lang.Object obj;
        long j;
        getHandler().removeCallbacks(scheduled);
        final java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        final java.util.LinkedHashSet linkedHashSet2 = new java.util.LinkedHashSet();
        java.util.Set<java.lang.String> setKeySet = deadlines.keySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        long jMin = Long.MAX_VALUE;
        for (java.lang.String str : kotlin.collections.CollectionsKt.toList(setKeySet)) {
            if (installing.contains(str)) {
                jMin = java.lang.Math.min(jMin, 5000L);
            } else {
                java.lang.String strReceipt = receipt(context, str);
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.TrialAccess trialAccess = this;
                    com.shilapi.xcertplay.media.HubDeviceProof hubDeviceProof = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE;
                    if (strReceipt == null) {
                        strReceipt = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                    }
                    obj = kotlin.Result.constructor-impl(hubDeviceProof.fpOpCheckedTrial(context, str, strReceipt));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                org.json.JSONObject jSONObject = (org.json.JSONObject) obj;
                long jMin2 = jSONObject == null ? 0L : java.lang.Math.min(remaining(str), left(context, str, jSONObject));
                if (jMin2 <= 0) {
                    linkedHashSet2.add(str);
                    expire(context, str);
                } else {
                    if (jMin2 <= 900000) {
                        android.content.SharedPreferences sharedPreferencesPrefs = prefs(context);
                        java.lang.StringBuilder sb = new java.lang.StringBuilder();
                        j = 900000;
                        sb.append("warn.");
                        sb.append(str);
                        if (!sharedPreferencesPrefs.getBoolean(sb.toString(), false)) {
                            linkedHashSet.add(str);
                            prefs(context).edit().putBoolean("warn." + str, true).apply();
                        }
                    } else {
                        j = 900000;
                    }
                    if (jMin2 > 900000) {
                        jMin2 -= j;
                    }
                    jMin = java.lang.Math.min(jMin, jMin2);
                }
            }
        }
        java.util.concurrent.ConcurrentHashMap.KeySetView<java.lang.String, java.lang.Boolean> keySetView = pending;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(keySetView, "pending");
        for (java.lang.String str2 : kotlin.collections.CollectionsKt.toList(keySetView)) {
            if (!installing.contains(str2)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(str2);
                if (!fpInSess(str2)) {
                    erase(context, str2);
                }
            }
            if (pending.contains(str2)) {
                jMin = java.lang.Math.min(jMin, 30000L);
            }
        }
        if (!linkedHashSet.isEmpty()) {
            getHandler().post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.media.TrialAccess.sweep$lambda$31(linkedHashSet);
                }
            });
        }
        if (!linkedHashSet2.isEmpty()) {
            getHandler().post(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.media.TrialAccess$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.media.TrialAccess.sweep$lambda$32(linkedHashSet2);
                }
            });
        }
        if (jMin != Long.MAX_VALUE) {
            getHandler().postDelayed(scheduled, kotlin.ranges.RangesKt.coerceAtLeast(jMin, 100L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sweep$lambda$31(java.util.Set set) {
        notice.invoke(set, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sweep$lambda$32(java.util.Set set) {
        notice.invoke(set, true);
    }

    private final synchronized void expire(android.content.Context c, java.lang.String id) {
        deadlines.remove(id);
        if (!fpPaidBlob(c, id) && !fpVerifySelf(id)) {
            com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.limitTrial(id, 0L);
        }
        pending.add(id);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.TrialAccess trialAccess = this;
            new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        prefs(c).edit().remove("lease." + id).commit();
    }

    private final synchronized void erase(android.content.Context c, java.lang.String id) {
        java.lang.Object obj;
        java.lang.Object obj2;
        com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.releaseTrial(id);
        deadlines.remove(id);
        android.content.SharedPreferences.Editor editorEdit = prefs(c).edit();
        java.util.Iterator it = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"lease", "elapsed", "latest", "wall", "boot", "warn"}).iterator();
        while (it.hasNext()) {
            editorEdit.remove(((java.lang.String) it.next()) + "." + id);
        }
        editorEdit.commit();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.TrialAccess trialAccess = this;
            new com.zcplay.plugin.sdk.EncryptedExtensionVault.TrialKey(id).destroy();
            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        boolean z = kotlin.Result.isSuccess-impl(obj);
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.TrialAccess trialAccess2 = this;
            java.io.File fileDir = dir(c, id);
            obj2 = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(!fileDir.exists() || kotlin.io.FilesKt.deleteRecursively(fileDir)));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = false;
        }
        boolean zBooleanValue = ((java.lang.Boolean) obj2).booleanValue();
        if (z && zBooleanValue) {
            pending.remove(id);
        } else {
            pending.add(id);
        }
    }

    public final synchronized void fpOpPromoted(android.content.Context context, java.lang.String str, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        if (fpVerifySelf(str)) {
            context.getSharedPreferences("zcplay_self_updates", 0).edit().putLong(str, j).apply();
        }
        if (fpOpManaged(str) || receipt(context, str) != null) {
            if (fpInSess(str)) {
                expire(context, str);
            } else {
                erase(context, str);
            }
            refresh();
        }
    }

    public final boolean uninstall(android.content.Context c, java.lang.String id) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        if (!fpOpManaged(id)) {
            return false;
        }
        expire(c, id);
        refresh();
        return true;
    }
}
