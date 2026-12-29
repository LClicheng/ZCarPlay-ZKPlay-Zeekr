package com.shilapi.xcertplay.modular;

/* JADX INFO: compiled from: FoundationOnlineUpdate.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0019J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/modular/FoundationOnlineUpdate;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "scheduled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "sha256", "Lkotlin/text/Regex;", "attemptId", "offerPrefix", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "labels", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "snapshot", "Lorg/json/JSONObject;", "context", "Landroid/content/Context;", "check", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult;", "label", "release", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;", "install", "Lcom/zcplay/shell/api/ModuleInstallResult;", "scheduleReceipts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "flushReceipts", "Lkotlin/Result;", "flushReceipts-d1pmJ48", "()Ljava/lang/Object;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FoundationOnlineUpdate {
    public static final com.shilapi.xcertplay.modular.FoundationOnlineUpdate INSTANCE = new com.shilapi.xcertplay.modular.FoundationOnlineUpdate();
    private static final java.util.concurrent.atomic.AtomicBoolean scheduled = new java.util.concurrent.atomic.AtomicBoolean();
    private static final kotlin.text.Regex sha256 = new kotlin.text.Regex("[0-9a-f]{64}");
    private static final kotlin.text.Regex attemptId = new kotlin.text.Regex("[0-9a-f]{32}");
    private static final java.lang.String offerPrefix = "https://offline.invalid/api/v1/foundation/offer/";
    private static final java.util.Map<java.lang.String, java.lang.String> labels = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("zcplay-base", "基础套包"), kotlin.TuplesKt.to("zcplay-core", "核心模块"), kotlin.TuplesKt.to("zcplay-audio", "音频模块"), kotlin.TuplesKt.to("zcplay-video", "视频模块"), kotlin.TuplesKt.to("zcplay-vehicle", "车机适配模块")});

    public final com.zcplay.shell.runtime.CoreRemoteUpdater.CheckResult check(android.content.Context context) {
        return new com.zcplay.shell.runtime.CoreRemoteUpdater.CheckResult.UpToDate(0, (com.zcplay.shell.runtime.CoreRemoteUpdater.CoreReleaseInfo) null);
    }

    public final void fpQueueReceipts() {
    }

    public final synchronized com.zcplay.shell.api.ModuleInstallResult install(android.content.Context context, com.zcplay.shell.runtime.CoreRemoteUpdater.CoreReleaseInfo release) {
        return new com.zcplay.shell.api.ModuleInstallResult.Rejected("offline-disabled", (java.lang.String) null);
    }

    private FoundationOnlineUpdate() {
    }

    private final org.json.JSONObject snapshot(android.content.Context context) throws org.json.JSONException {
        java.lang.Object obj;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(kotlin.text.StringsKt.trimEnd(com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.baseUrl(context), new char[]{'/'}), com.shilapi.xcertplay.media.ExtensionStoreClient.DEFAULT_BASE_URL)) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.modular.FoundationOnlineUpdate foundationOnlineUpdate = this;
            obj = kotlin.Result.constructor-impl(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.foundationInventory());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        org.json.JSONObject jSONObject = (org.json.JSONObject) obj;
        if (jSONObject != null) {
            if (jSONObject.length() != 4) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                org.json.JSONObject jSONObjectPut = new org.json.JSONObject().put("shellApi", 2).put("deviceId", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context)).put("appVersion", com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpActiveClientRev(context));
                java.lang.String str = android.os.Build.MANUFACTURER;
                java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                if (str == null) {
                    str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                java.lang.String str3 = android.os.Build.MODEL;
                if (str3 != null) {
                    str2 = str3;
                }
                return jSONObjectPut.put("model", kotlin.text.StringsKt.trim(str + " " + str2).toString()).put("modules", jSONObject);
            }
        }
        return null;
    }

    public final java.lang.String label(com.zcplay.shell.runtime.CoreRemoteUpdater.CoreReleaseInfo release) {
        java.lang.String strSubstringAfterLast$default;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(release, "release");
        java.lang.String downloadUrl = release.getDownloadUrl();
        if (!kotlin.text.StringsKt.startsWith$default(downloadUrl, offerPrefix, false, 2, (java.lang.Object) null)) {
            downloadUrl = null;
        }
        if (downloadUrl == null || (strSubstringAfterLast$default = kotlin.text.StringsKt.substringAfterLast$default(downloadUrl, '/', (java.lang.String) null, 2, (java.lang.Object) null)) == null) {
            return null;
        }
        return labels.get(strSubstringAfterLast$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleReceipts$lambda$7() {
        new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.modular.FoundationOnlineUpdate$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.modular.FoundationOnlineUpdate.scheduleReceipts$lambda$7$lambda$6();
            }
        }, "zcplay-ota-results").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleReceipts$lambda$7$lambda$6() {
        try {
            INSTANCE.fpDrainReceiptsD1PmJ48();
        } finally {
            scheduled.set(false);
        }
    }

    private final synchronized java.lang.Object fpDrainReceiptsD1PmJ48() {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.modular.FoundationOnlineUpdate foundationOnlineUpdate = this;
            org.json.JSONArray jSONArrayFoundationRemoteReceipts = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.foundationRemoteReceipts();
            if (jSONArrayFoundationRemoteReceipts.length() > 0) {
                com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE;
                org.json.JSONObject jSONObjectPut = new org.json.JSONObject().put("events", jSONArrayFoundationRemoteReceipts);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                if (extensionStoreClient.fpFoundationReq("report", jSONObjectPut) instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) {
                    com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.acknowledgeFoundationReceipts(jSONArrayFoundationRemoteReceipts);
                }
            }
            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return obj;
    }
}
