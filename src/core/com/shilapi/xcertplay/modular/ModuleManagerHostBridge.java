package com.shilapi.xcertplay.modular;

/* JADX INFO: compiled from: ModuleManagerHostBridge.kt */
@kotlin.Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001GB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0005H\u0002J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u0006\u0010\u0015\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u001cJ\u0010\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u0005J\u0006\u0010\"\u001a\u00020\u0005J\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$J\u0016\u0010&\u001a\u00020'2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010(\u001a\u00020)J\u000e\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020,J\u0016\u0010-\u001a\u00020.2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010/\u001a\u000200J\u0010\u00101\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020,H\u0002J\b\u00102\u001a\u0004\u0018\u00010\rJ,\u00103\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001105J \u00106\u001a\u00020'2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010/\u001a\u0002002\u0006\u00107\u001a\u00020\u0005H\u0002J\u0006\u00108\u001a\u00020\u0011J\u0018\u00109\u001a\u00020:2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010;\u001a\u00020\u0005J\u0006\u0010<\u001a\u00020\u0005J\u0006\u0010=\u001a\u00020\u000fJ\u0006\u0010>\u001a\u00020\u000fJ\u001a\u0010?\u001a\u00020'2\u0006\u0010@\u001a\u00020A2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0010\u0010B\u001a\u0004\u0018\u00010\u00052\u0006\u0010@\u001a\u00020AJ\u0006\u0010C\u001a\u00020\u000fJ\u0016\u0010D\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010E\u001a\u00020\u0005J\u000e\u0010F\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/shilapi/xcertplay/modular/ModuleManagerHostBridge;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "EXT_STORE_PREFS", "KEY_V3_LEGACY_SYNC_DONE", "initialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "legacySyncAttempted", "bundledRecoveryAttempted", "activeLanTransfer", "Lcom/zcplay/shell/api/LanTransferHandle;", "localReady", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ensureLocalExtensionsLoaded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "isLocalExtensionPolicyValid", "app", "extId", "ensureInitialized", "shellVersionName", "ensureBundledExtensionsRecovered", "legacyV2ExtensionIdsPendingMigration", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "legacyV2ExtensionIdsPendingMigration$common", "triggerSilentLegacyLicenseSync", "coreStatus", "Lcom/zcplay/shell/api/ModuleSlotStatus;", "activeCoreVersionLabel", "fallbackVersion", "activeCoreSummary", "loadedPlugins", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/zcplay/plugin/sdk/PluginMeta;", "importLocalCoreUri", "Lcom/zcplay/shell/api/ModuleInstallResult;", "uri", "Landroid/net/Uri;", "importLocalCoreFile", "file", "Ljava/io/File;", "importLocalPackage", "Lcom/shilapi/xcertplay/modular/ModuleManagerHostBridge$LocalInstallFeedback;", "input", "Ljava/io/InputStream;", "isExtensionPackage", "activeHotspotTransfer", "startHotspotTransfer", "onCompleted", "Lkotlin/Function2;", "installUploadedPackage", "source", "stopHotspotTransfer", "checkRemoteCoreUpdate", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult;", "channel", "activeCoreSha256Short", "hasBundledCore", "resetCorePackage", "downloadAndInstallRemoteCore", "release", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;", "onlineUpdateLabel", "rollbackCore", "openSafeMode", "reason", "requestProcessRestart", "LocalInstallFeedback", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModuleManagerHostBridge {
    private static final java.lang.String EXT_STORE_PREFS = "zcplay_ext_store";
    private static final java.lang.String KEY_V3_LEGACY_SYNC_DONE = "v3_legacy_license_sync_done";
    private static final java.lang.String TAG = "ZCarPlay-CoreUpdate";
    private static volatile com.zcplay.shell.api.LanTransferHandle activeLanTransfer;
    private static volatile boolean localReady;
    public static final com.shilapi.xcertplay.modular.ModuleManagerHostBridge INSTANCE = new com.shilapi.xcertplay.modular.ModuleManagerHostBridge();
    private static final java.util.concurrent.atomic.AtomicBoolean initialized = new java.util.concurrent.atomic.AtomicBoolean(false);
    private static final java.util.concurrent.atomic.AtomicBoolean legacySyncAttempted = new java.util.concurrent.atomic.AtomicBoolean(false);
    private static final java.util.concurrent.atomic.AtomicBoolean bundledRecoveryAttempted = new java.util.concurrent.atomic.AtomicBoolean(false);

    public final com.zcplay.shell.runtime.CoreRemoteUpdater.CheckResult fpAuditPeerEnginePatch(android.content.Context context, java.lang.String str) {
        return new com.zcplay.shell.runtime.CoreRemoteUpdater.CheckResult.UpToDate(0, (com.zcplay.shell.runtime.CoreRemoteUpdater.CoreReleaseInfo) null);
    }

    public final com.zcplay.shell.api.ModuleInstallResult fpPullAndDeployPeerEngine(com.zcplay.shell.runtime.CoreRemoteUpdater.CoreReleaseInfo coreReleaseInfo, android.content.Context context) {
        return new com.zcplay.shell.api.ModuleInstallResult.Rejected("offline-disabled", (java.lang.String) null);
    }

    private ModuleManagerHostBridge() {
    }

    public final synchronized void ensureLocalExtensionsLoaded(android.content.Context context) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        if (localReady) {
            return;
        }
        android.content.Context applicationContext = context.getApplicationContext();
        final android.content.Context context2 = applicationContext == null ? context : applicationContext;
        com.shilapi.xcertplay.media.ExtensionExecutionAccess.INSTANCE.bind();
        com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.defaultPluginHost(context2);
        if (com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.getVehicleCameraInput() == null) {
            com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.setVehicleCameraInput(new com.shilapi.xcertplay.FoundationCameraInput(context2));
        }
        java.lang.String strFpPublicNodeUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context2);
        java.util.Set setMutableSetOf = kotlin.collections.SetsKt.mutableSetOf(new java.lang.String[]{com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SECONDARY_CAST, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AIRPLAY_CINEMA});
        if (!com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullTrackSpatialEnabled(context2)) {
            setMutableSetOf.add(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_MUSIC_SURROUND_UPMIX);
        }
        try {
            com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.startLocalExtensions(context2, strFpPublicNodeUid, setMutableSetOf, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$$ExternalSyntheticLambda7
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.modular.ModuleManagerHostBridge.ensureLocalExtensionsLoaded$lambda$0(context2, (java.lang.String) obj2));
                }
            });
        } catch (java.lang.NoSuchMethodError unused) {
            com.zcplay.shell.runtime.CoreBootLoader.loadAllSealedExtensions$default(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE, context2, strFpPublicNodeUid, (com.zcplay.plugin.sdk.PluginRuntimeHost) null, (com.zcplay.plugin.sdk.EncryptedExtensionVault.VaultKeyProvider) null, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$$ExternalSyntheticLambda8
                public final java.lang.Object invoke(java.lang.Object obj2, java.lang.Object obj3) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.modular.ModuleManagerHostBridge.ensureLocalExtensionsLoaded$lambda$1(context2, (java.lang.String) obj2, (java.io.File) obj3));
                }
            }, 12, (java.lang.Object) null);
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.modular.ModuleManagerHostBridge moduleManagerHostBridge = this;
            com.shilapi.xcertplay.TrialNotices.INSTANCE.connect(context2);
            com.shilapi.xcertplay.media.TrialAccess.INSTANCE.start(context2);
            obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            com.shilapi.xcertplay.DiagnosticLog.w(TAG, "Trial runtime unavailable", th2);
        }
        localReady = true;
        com.shilapi.xcertplay.modular.FoundationOnlineUpdate.INSTANCE.fpQueueReceipts();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureLocalExtensionsLoaded$lambda$0(android.content.Context context, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return INSTANCE.fpVerifyNativeAddonPolicyOk(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureLocalExtensionsLoaded$lambda$1(android.content.Context context, java.lang.String str, java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<unused var>");
        return INSTANCE.fpVerifyNativeAddonPolicyOk(context, str);
    }

    private final boolean fpVerifyNativeAddonPolicyOk(android.content.Context context, java.lang.String str) {
        com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot policySnapshotFpScanPolicy = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpScanPolicy(context, str);
        long jFpFetchExpiry = policySnapshotFpScanPolicy.fpFetchExpiry();
        if (jFpFetchExpiry > 0 && java.lang.System.currentTimeMillis() > jFpFetchExpiry) {
            return false;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(policySnapshotFpScanPolicy.getPolicy(), com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_ONCE_PER_VERSION)) {
            return true;
        }
        java.lang.String version = policySnapshotFpScanPolicy.getVersion();
        java.lang.String strFpActiveClientRev = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpActiveClientRev(context);
        return version.length() <= 0 || strFpActiveClientRev.length() <= 0 || kotlin.jvm.internal.Intrinsics.areEqual(version, strFpActiveClientRev);
    }

    public static /* synthetic */ void ensureInitialized$default(com.shilapi.xcertplay.modular.ModuleManagerHostBridge moduleManagerHostBridge, android.content.Context context, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        moduleManagerHostBridge.ensureInitialized(context, str);
    }

    public final void ensureInitialized(android.content.Context context, java.lang.String shellVersionName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(shellVersionName, "shellVersionName");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (initialized.compareAndSet(false, true)) {
            com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.markBootHealthy();
            ensureLocalExtensionsLoaded(context);
            if (!com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.getAllowBundledExtensions()) {
                fpFireSilentLegacyLicenseReconcile(context);
                return;
            } else {
                fpGuardBundledAddonsRecovered(context);
                return;
            }
        }
        if (!com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.getAllowBundledExtensions()) {
            fpFireSilentLegacyLicenseReconcile(context);
        } else {
            fpGuardBundledAddonsRecovered(context);
        }
    }

    public final void fpGuardBundledAddonsRecovered(final android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.getAllowBundledExtensions()) {
            final java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_MUSIC_SURROUND_UPMIX, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_VEHICLE_TELEMETRY, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SECONDARY_CAST, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_CAR_DSP_EQ, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AIRPLAY_CINEMA, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_PERFORMANCE_TEST, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_BLIND_SPOT_ASSIST, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_MEGAPHONE});
            java.util.List list = listListOf;
            com.zcplay.plugin.sdk.PluginRegistry pluginRegistry = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE;
            if ((list instanceof java.util.Collection) && list.isEmpty()) {
                return;
            }
            java.util.Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!pluginRegistry.isExtensionLoaded((java.lang.String) it.next())) {
                    if (bundledRecoveryAttempted.compareAndSet(false, true)) {
                        new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$$ExternalSyntheticLambda4
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.shilapi.xcertplay.modular.ModuleManagerHostBridge.ensureBundledExtensionsRecovered$lambda$8(listListOf, context);
                            }
                        }, "zcplay-self-ext-recover").start();
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureBundledExtensionsRecovered$lambda$8(java.util.List list, android.content.Context context) {
        java.lang.Object obj;
        try {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.awaitExtension(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AIRPLAY_CINEMA);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.util.List list2 = list;
            if (!(list2 instanceof java.util.Collection) || !list2.isEmpty()) {
                java.util.Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded((java.lang.String) it.next())) {
                        try {
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            obj = kotlin.Result.constructor-impl(com.zcplay.shell.runtime.CoreBootLoader.bootstrapSelfBundledExtensions$default(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE, context, (com.zcplay.plugin.sdk.PluginRuntimeHost) null, 2, (java.lang.Object) null));
                        } catch (java.lang.Throwable th2) {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                        }
                        java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
                        if (kotlin.Result.isFailure-impl(obj)) {
                            obj = listEmptyList;
                        }
                        java.util.List list3 = (java.util.List) obj;
                        if (!list3.isEmpty()) {
                            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "Recovered self-bundled extensions: " + kotlin.collections.CollectionsKt.joinToString$default(list3, ",", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null));
                            break;
                        }
                        break;
                    }
                }
            }
            java.util.List list4 = list;
            if ((list4 instanceof java.util.Collection) && list4.isEmpty()) {
                return;
            }
            java.util.Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (!com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded((java.lang.String) it2.next())) {
                    return;
                }
            }
        } catch (java.lang.Throwable th3) {
            try {
                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "Self bundled extension recovery failed: " + th3.getClass().getSimpleName() + ": " + th3.getMessage());
                java.util.List list5 = list;
                if ((list5 instanceof java.util.Collection) && list5.isEmpty()) {
                    return;
                }
                while (zHasNext) {
                    if (!com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded((java.lang.String) list5.iterator().next())) {
                    }
                }
            } finally {
                java.util.List list6 = list;
                if (!(list6 instanceof java.util.Collection) || !list6.isEmpty()) {
                    java.util.Iterator it3 = list6.iterator();
                    while (it3.hasNext()) {
                        if (!com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded((java.lang.String) it3.next())) {
                            bundledRecoveryAttempted.set(false);
                        }
                    }
                }
            }
        }
    }

    public final java.util.Set<java.lang.String> legacyV2ExtensionIdsPendingMigration$common(final android.content.Context app) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        android.content.SharedPreferences sharedPreferences = app.getSharedPreferences(EXT_STORE_PREFS, 0);
        if (sharedPreferences.getBoolean(KEY_V3_LEGACY_SYNC_DONE, false)) {
            return kotlin.collections.SetsKt.emptySet();
        }
        if (!com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.listSealedExtensionIds(com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.vaultRootDir(app)).isEmpty()) {
            sharedPreferences.edit().putBoolean(KEY_V3_LEGACY_SYNC_DONE, true).apply();
            return kotlin.collections.SetsKt.emptySet();
        }
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.fpLegacyV2PayloadAddonIds(app));
        kotlin.collections.CollectionsKt.removeAll(linkedHashSet, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$$ExternalSyntheticLambda9
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.modular.ModuleManagerHostBridge.legacyV2ExtensionIdsPendingMigration$lambda$9(app, (java.lang.String) obj));
            }
        });
        if (linkedHashSet.isEmpty()) {
            sharedPreferences.edit().putBoolean(KEY_V3_LEGACY_SYNC_DONE, true).apply();
        }
        return linkedHashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean legacyV2ExtensionIdsPendingMigration$lambda$9(android.content.Context context, java.lang.String str) {
        com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(str);
        return hotUpdateExtensions.fpVerifyOwnerRemoved(context, str) || com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(str);
    }

    private final void fpFireSilentLegacyLicenseReconcile(final android.content.Context context) {
        if (legacySyncAttempted.compareAndSet(false, true)) {
            final java.util.Set<java.lang.String> setLegacyV2ExtensionIdsPendingMigration$common = legacyV2ExtensionIdsPendingMigration$common(context);
            if (setLegacyV2ExtensionIdsPendingMigration$common.isEmpty()) {
                return;
            }
            new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.modular.ModuleManagerHostBridge.triggerSilentLegacyLicenseSync$lambda$15(context, setLegacyV2ExtensionIdsPendingMigration$common);
                }
            }, "zcplay-ext-silent-sync").start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:67:0x0183  */
    /* JADX WARN: Code duplicated, block: B:68:0x0185  */
    /* JADX WARN: Code duplicated, block: B:70:0x0188  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void triggerSilentLegacyLicenseSync$lambda$15(android.content.Context context, java.util.Set set) {
        boolean z;
        java.lang.Object obj;
        boolean z2;
        boolean z3 = false;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionStoreClient.Result<java.util.List<com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension>> resultFpGrabCatalog = com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.fpGrabCatalog(context);
            try {
                if (resultFpGrabCatalog instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) {
                    java.lang.Iterable iterable = (java.lang.Iterable) ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) resultFpGrabCatalog).getValue();
                    java.util.ArrayList<com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension> arrayList = new java.util.ArrayList();
                    for (java.lang.Object obj2 : iterable) {
                        try {
                            com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtension = (com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension) obj2;
                            if (set.contains(storeExtension.getId()) && storeExtension.fpFetchLicensed() && storeExtension.fpFetchZkmodAvailable() && storeExtension.fpFetchCompatible() && !com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(storeExtension.getId()) && !com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE.fpVerifyOwnerRemoved(context, storeExtension.getId())) {
                                arrayList.add(obj2);
                            }
                        } catch (java.lang.Throwable th) {
                            th = th;
                            z = false;
                            z3 = true;
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                            if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
                                z2 = z3;
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                legacySyncAttempted.set(false);
                            }
                        }
                    }
                    for (com.shilapi.xcertplay.media.ExtensionStoreClient.StoreExtension storeExtension2 : arrayList) {
                        try {
                            com.shilapi.xcertplay.media.ExtensionStoreClient.Result<com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket> resultFpReqPullTicket = com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.fpReqPullTicket(context, storeExtension2.getId());
                            if (resultFpReqPullTicket instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) {
                                com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket downloadTicket = (com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket) ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) resultFpReqPullTicket).getValue();
                                com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE;
                                java.lang.String extensionId = downloadTicket.getExtensionId();
                                java.lang.String downloadUrl = downloadTicket.getDownloadUrl();
                                java.lang.String sha256 = downloadTicket.getSha256();
                                if (kotlin.text.StringsKt.isBlank(sha256)) {
                                    sha256 = null;
                                }
                                com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult updateResultImportFromUrlWithLicense$default = com.shilapi.xcertplay.media.HotUpdateExtensions.importFromUrlWithLicense$default(hotUpdateExtensions, context, extensionId, downloadUrl, sha256, downloadTicket.getExpiresAtMs(), null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$$ExternalSyntheticLambda6
                                    public final java.lang.Object invoke(java.lang.Object obj3) {
                                        return com.shilapi.xcertplay.modular.ModuleManagerHostBridge.triggerSilentLegacyLicenseSync$lambda$15$lambda$13$lambda$12((java.lang.String) obj3);
                                    }
                                }, null, downloadTicket.fpFetchActivationPolicy().name(), downloadTicket.fpFetchBoundClientRev(), downloadTicket.fpFetchLinkSeedHex(), 128, null);
                                com.shilapi.xcertplay.DiagnosticLog.i(TAG, "One-time legacy migration ext=" + storeExtension2.getId() + " result=" + updateResultImportFromUrlWithLicense$default);
                            } else {
                                if (!(resultFpReqPullTicket instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err)) {
                                    throw new kotlin.NoWhenBranchMatchedException();
                                }
                                com.shilapi.xcertplay.DiagnosticLog.w(TAG, "One-time legacy migration ticket failed ext=" + storeExtension2.getId() + ": " + ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err) resultFpReqPullTicket).getMessage());
                            }
                            z3 = false;
                        } catch (java.lang.Throwable th2) {
                            th = th2;
                            z = false;
                            z3 = true;
                            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                            if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
                                z2 = z3;
                            } else {
                                z2 = z;
                            }
                            if (z2) {
                                legacySyncAttempted.set(false);
                            }
                        }
                    }
                    z3 = true;
                    context.getSharedPreferences(EXT_STORE_PREFS, 0).edit().putBoolean(KEY_V3_LEGACY_SYNC_DONE, true).apply();
                    z = false;
                } else {
                    z3 = true;
                    if (!(resultFpGrabCatalog instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Err)) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                    z = true;
                }
                try {
                    obj = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } catch (java.lang.Throwable th3) {
                    th = th3;
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
            } catch (java.lang.Throwable th4) {
                th = th4;
                z = false;
                kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
                    z2 = z3;
                } else {
                    z2 = z;
                }
                if (z2) {
                    legacySyncAttempted.set(false);
                }
            }
        } catch (java.lang.Throwable th5) {
            th = th5;
            z3 = true;
        }
        if (kotlin.Result.exceptionOrNull-impl(obj) != null) {
            z2 = z3;
        } else {
            z2 = z;
        }
        if (z2) {
            legacySyncAttempted.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit triggerSilentLegacyLicenseSync$lambda$15$lambda$13$lambda$12(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        com.shilapi.xcertplay.DiagnosticLog.i(TAG, str);
        return kotlin.Unit.INSTANCE;
    }

    public final com.zcplay.shell.api.ModuleSlotStatus coreStatus() {
        return com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.coreStatus();
    }

    public static /* synthetic */ java.lang.String activeCoreVersionLabel$default(com.shilapi.xcertplay.modular.ModuleManagerHostBridge moduleManagerHostBridge, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        return moduleManagerHostBridge.fpLiveEngineRevCaption(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022  */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    public final java.lang.String fpLiveEngineRevCaption(java.lang.String str) {
        java.lang.String str2;
        java.lang.String version;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "fallbackVersion");
        com.zcplay.shell.api.ModuleDescriptor moduleDescriptorActiveCoreDescriptor = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.activeCoreDescriptor();
        if (moduleDescriptorActiveCoreDescriptor == null || (version = moduleDescriptorActiveCoreDescriptor.getVersion()) == null) {
            str2 = str;
            if (kotlin.text.StringsKt.isBlank(str2)) {
                str2 = "-";
            }
            version = str2;
        } else {
            if (kotlin.text.StringsKt.isBlank(version)) {
                version = null;
            }
            if (version == null) {
                str2 = str;
                if (kotlin.text.StringsKt.isBlank(str2)) {
                    str2 = "-";
                }
                version = str2;
            }
        }
        if (kotlin.text.StringsKt.startsWith(version, "v", true) || kotlin.jvm.internal.Intrinsics.areEqual(version, "-")) {
            return version;
        }
        return "v" + version;
    }

    public final java.lang.String fpLiveEngineBrief() {
        return "当前核心包版本：" + activeCoreVersionLabel$default(this, null, 1, null);
    }

    public final java.util.List<com.zcplay.plugin.sdk.PluginMeta> loadedPlugins() {
        return com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.loadedPlugins();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[Catch: all -> 0x0057, TryCatch #0 {all -> 0x0057, blocks: (B:3:0x000c, B:5:0x001b, B:8:0x0036, B:18:0x0052, B:15:0x0040, B:16:0x0043, B:17:0x0044, B:6:0x001d, B:13:0x003e), top: B:28:0x000c, inners: #1, #2 }] */
    public final com.zcplay.shell.api.ModuleInstallResult fpIngestNativeEngineUrl(android.content.Context context, android.net.Uri uri) {
        java.lang.Object obj;
        com.zcplay.shell.api.ModuleInstallResult failed;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.modular.ModuleManagerHostBridge moduleManagerHostBridge = this;
            java.io.InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                java.io.InputStream inputStream = inputStreamOpenInputStream;
                try {
                    failed = com.zcplay.shell.runtime.CoreBootLoader.installCorePackage$default(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE, inputStream, "local:" + uri, (java.lang.String) null, 4, (java.lang.Object) null);
                    kotlin.io.CloseableKt.closeFinally(inputStream, (java.lang.Throwable) null);
                    if (failed == null) {
                        failed = new com.zcplay.shell.api.ModuleInstallResult.Failed("无法读取所选文件", (java.lang.String) null, (java.lang.String) null, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.io.CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            } else {
                failed = new com.zcplay.shell.api.ModuleInstallResult.Failed("无法读取所选文件", (java.lang.String) null, (java.lang.String) null, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            }
            obj = kotlin.Result.constructor-impl(failed);
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        java.lang.Throwable th4 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th4 != null) {
            obj = (com.zcplay.shell.api.ModuleInstallResult) new com.zcplay.shell.api.ModuleInstallResult.Failed("导入异常：" + th4.getMessage(), (java.lang.String) null, (java.lang.String) null, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        }
        return (com.zcplay.shell.api.ModuleInstallResult) obj;
    }

    public final com.zcplay.shell.api.ModuleInstallResult fpIngestNativeEngineBlob(java.io.File file) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.modular.ModuleManagerHostBridge moduleManagerHostBridge = this;
            if (file.isFile() && file.canRead()) {
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
                try {
                    com.zcplay.shell.api.ModuleInstallResult moduleInstallResultInstallCorePackage$default = com.zcplay.shell.runtime.CoreBootLoader.installCorePackage$default(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE, fileInputStream, "local:" + file.getAbsolutePath(), (java.lang.String) null, 4, (java.lang.Object) null);
                    kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                    obj = kotlin.Result.constructor-impl(moduleInstallResultInstallCorePackage$default);
                    java.lang.Throwable th = kotlin.Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        obj = (com.zcplay.shell.api.ModuleInstallResult) new com.zcplay.shell.api.ModuleInstallResult.Failed("导入异常：" + th.getMessage(), (java.lang.String) null, (java.lang.String) null, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
                    }
                    return (com.zcplay.shell.api.ModuleInstallResult) obj;
                } catch (java.lang.Throwable th2) {
                    try {
                        throw th2;
                    } catch (java.lang.Throwable th3) {
                        kotlin.io.CloseableKt.closeFinally(fileInputStream, th2);
                        throw th3;
                    }
                }
            }
            return new com.zcplay.shell.api.ModuleInstallResult.Failed("无法读取所选文件", (java.lang.String) null, (java.lang.String) null, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        } catch (java.lang.Throwable th4) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th4));
        }
    }

    /* JADX INFO: compiled from: ModuleManagerHostBridge.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/modular/ModuleManagerHostBridge$LocalInstallFeedback;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "message", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "restart", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Z)V", "getMessage", "()Ljava/lang/String;", "getRestart", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LocalInstallFeedback {
        private final java.lang.String message;
        private final boolean restart;

        public static /* synthetic */ com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback copy$default(com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback localInstallFeedback, java.lang.String str, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = localInstallFeedback.message;
            }
            if ((i & 2) != 0) {
                z = localInstallFeedback.restart;
            }
            return localInstallFeedback.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getRestart() {
            return this.restart;
        }

        public final com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback copy(java.lang.String message, boolean restart) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(message, "message");
            return new com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback(message, restart);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback)) {
                return false;
            }
            com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback localInstallFeedback = (com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.message, localInstallFeedback.message) && this.restart == localInstallFeedback.restart;
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + java.lang.Boolean.hashCode(this.restart);
        }

        public java.lang.String toString() {
            return "LocalInstallFeedback(message=" + this.message + ", restart=" + this.restart + ")";
        }

        public LocalInstallFeedback(java.lang.String str, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "message");
            this.message = str;
            this.restart = z;
        }

        public /* synthetic */ LocalInstallFeedback(java.lang.String str, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? false : z);
        }

        public final boolean fpFetchRestart() {
            return this.restart;
        }

        public final java.lang.String getMessage() {
            return this.message;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x028b A[Catch: all -> 0x02ce, TryCatch #8 {all -> 0x02ce, blocks: (B:18:0x0061, B:21:0x0069, B:23:0x0085, B:25:0x008c, B:27:0x0090, B:28:0x00a3, B:30:0x00bc, B:29:0x00a8, B:31:0x00c1, B:33:0x00c5, B:37:0x00d8, B:38:0x00fa, B:44:0x0174, B:39:0x00ff, B:41:0x0126, B:42:0x014a, B:43:0x014f, B:45:0x017f, B:46:0x0184, B:51:0x0189, B:52:0x018c, B:53:0x018d, B:55:0x01a6, B:57:0x01ad, B:59:0x01b1, B:60:0x01cb, B:62:0x01ed, B:61:0x01d0, B:63:0x01f3, B:65:0x01f7, B:67:0x01fb, B:68:0x020e, B:70:0x0227, B:69:0x0213, B:71:0x022b, B:73:0x022f, B:75:0x0233, B:76:0x0246, B:78:0x025f, B:77:0x024b, B:81:0x0266, B:82:0x026b, B:87:0x0270, B:88:0x0273, B:101:0x0287, B:103:0x028b, B:105:0x0291, B:106:0x0299, B:107:0x02a6, B:112:0x02c7, B:108:0x02ab, B:110:0x02b1, B:111:0x02b9, B:93:0x027a, B:94:0x027d), top: B:128:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0291 A[Catch: all -> 0x02ce, TryCatch #8 {all -> 0x02ce, blocks: (B:18:0x0061, B:21:0x0069, B:23:0x0085, B:25:0x008c, B:27:0x0090, B:28:0x00a3, B:30:0x00bc, B:29:0x00a8, B:31:0x00c1, B:33:0x00c5, B:37:0x00d8, B:38:0x00fa, B:44:0x0174, B:39:0x00ff, B:41:0x0126, B:42:0x014a, B:43:0x014f, B:45:0x017f, B:46:0x0184, B:51:0x0189, B:52:0x018c, B:53:0x018d, B:55:0x01a6, B:57:0x01ad, B:59:0x01b1, B:60:0x01cb, B:62:0x01ed, B:61:0x01d0, B:63:0x01f3, B:65:0x01f7, B:67:0x01fb, B:68:0x020e, B:70:0x0227, B:69:0x0213, B:71:0x022b, B:73:0x022f, B:75:0x0233, B:76:0x0246, B:78:0x025f, B:77:0x024b, B:81:0x0266, B:82:0x026b, B:87:0x0270, B:88:0x0273, B:101:0x0287, B:103:0x028b, B:105:0x0291, B:106:0x0299, B:107:0x02a6, B:112:0x02c7, B:108:0x02ab, B:110:0x02b1, B:111:0x02b9, B:93:0x027a, B:94:0x027d), top: B:128:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02ab A[Catch: all -> 0x02ce, TryCatch #8 {all -> 0x02ce, blocks: (B:18:0x0061, B:21:0x0069, B:23:0x0085, B:25:0x008c, B:27:0x0090, B:28:0x00a3, B:30:0x00bc, B:29:0x00a8, B:31:0x00c1, B:33:0x00c5, B:37:0x00d8, B:38:0x00fa, B:44:0x0174, B:39:0x00ff, B:41:0x0126, B:42:0x014a, B:43:0x014f, B:45:0x017f, B:46:0x0184, B:51:0x0189, B:52:0x018c, B:53:0x018d, B:55:0x01a6, B:57:0x01ad, B:59:0x01b1, B:60:0x01cb, B:62:0x01ed, B:61:0x01d0, B:63:0x01f3, B:65:0x01f7, B:67:0x01fb, B:68:0x020e, B:70:0x0227, B:69:0x0213, B:71:0x022b, B:73:0x022f, B:75:0x0233, B:76:0x0246, B:78:0x025f, B:77:0x024b, B:81:0x0266, B:82:0x026b, B:87:0x0270, B:88:0x0273, B:101:0x0287, B:103:0x028b, B:105:0x0291, B:106:0x0299, B:107:0x02a6, B:112:0x02c7, B:108:0x02ab, B:110:0x02b1, B:111:0x02b9, B:93:0x027a, B:94:0x027d), top: B:128:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02b1 A[Catch: all -> 0x02ce, TryCatch #8 {all -> 0x02ce, blocks: (B:18:0x0061, B:21:0x0069, B:23:0x0085, B:25:0x008c, B:27:0x0090, B:28:0x00a3, B:30:0x00bc, B:29:0x00a8, B:31:0x00c1, B:33:0x00c5, B:37:0x00d8, B:38:0x00fa, B:44:0x0174, B:39:0x00ff, B:41:0x0126, B:42:0x014a, B:43:0x014f, B:45:0x017f, B:46:0x0184, B:51:0x0189, B:52:0x018c, B:53:0x018d, B:55:0x01a6, B:57:0x01ad, B:59:0x01b1, B:60:0x01cb, B:62:0x01ed, B:61:0x01d0, B:63:0x01f3, B:65:0x01f7, B:67:0x01fb, B:68:0x020e, B:70:0x0227, B:69:0x0213, B:71:0x022b, B:73:0x022f, B:75:0x0233, B:76:0x0246, B:78:0x025f, B:77:0x024b, B:81:0x0266, B:82:0x026b, B:87:0x0270, B:88:0x0273, B:101:0x0287, B:103:0x028b, B:105:0x0291, B:106:0x0299, B:107:0x02a6, B:112:0x02c7, B:108:0x02ab, B:110:0x02b1, B:111:0x02b9, B:93:0x027a, B:94:0x027d), top: B:128:0x0023 }] */
    public final com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback fpIngestNativePackage(android.content.Context context, java.io.InputStream inputStream) throws java.lang.Throwable {
        java.lang.String message;
        java.lang.StringBuilder sb;
        java.lang.String message2;
        com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback localInstallFeedback;
        java.lang.StringBuilder sb2;
        java.lang.StringBuilder sb3;
        java.lang.StringBuilder sb4;
        java.lang.StringBuilder sb5;
        java.lang.String string;
        java.lang.StringBuilder sb6;
        java.lang.StringBuilder sb7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputStream, "input");
        boolean zUsesGerman$common = com.shilapi.xcertplay.AppLocale.INSTANCE.usesGerman$common(context);
        java.io.File fileCreateTempFile = java.io.File.createTempFile("zcplay-import-", ".pkg", context.getCacheDir());
        int i = 2;
        boolean z = false;
        kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
        try {
            try {
                try {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(fileCreateTempFile);
                    java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileCreateTempFile);
                    try {
                        java.io.FileOutputStream fileOutputStream2 = fileOutputStream;
                        byte[] bArr = new byte[65536];
                        long j = 0;
                        while (true) {
                            int i2 = inputStream.read(bArr);
                            if (i2 < 0) {
                                kotlin.Unit unit = kotlin.Unit.INSTANCE;
                                kotlin.io.CloseableKt.closeFinally(fileOutputStream, (java.lang.Throwable) null);
                                if (fpVerifyAddonPackage(fileCreateTempFile)) {
                                    java.io.FileInputStream fileInputStream = new java.io.FileInputStream(fileCreateTempFile);
                                    try {
                                        com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult updateResultImportFromStream$default = com.shilapi.xcertplay.media.HotUpdateExtensions.importFromStream$default(com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE, context, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, fileInputStream, null, null, 24, null);
                                        kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                                        if (updateResultImportFromStream$default instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error) {
                                            if (zUsesGerman$common) {
                                                java.lang.String reason = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error) updateResultImportFromStream$default).getReason();
                                                sb7 = new java.lang.StringBuilder();
                                                sb7.append("Erweiterung konnte nicht installiert werden: ");
                                                sb7.append(reason);
                                            } else {
                                                java.lang.String reason2 = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error) updateResultImportFromStream$default).getReason();
                                                sb7 = new java.lang.StringBuilder();
                                                sb7.append("扩展安装失败：");
                                                sb7.append(reason2);
                                            }
                                            localInstallFeedback = new com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback(sb7.toString(), z, i, defaultConstructorMarker);
                                        } else {
                                            if (!(updateResultImportFromStream$default instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success)) {
                                                throw new kotlin.NoWhenBranchMatchedException();
                                            }
                                            if (((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).fpFetchRestartRequired()) {
                                                if (zUsesGerman$common) {
                                                    java.lang.String id = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getId();
                                                    java.lang.String version = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getVersion();
                                                    sb6 = new java.lang.StringBuilder();
                                                    sb6.append("Erweiterung ");
                                                    sb6.append(id);
                                                    sb6.append(" v");
                                                    sb6.append(version);
                                                    sb6.append(" installiert. Wird nach dem Neustart aktiv.");
                                                } else {
                                                    java.lang.String id2 = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getId();
                                                    java.lang.String version2 = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getVersion();
                                                    sb6 = new java.lang.StringBuilder();
                                                    sb6.append("扩展 ");
                                                    sb6.append(id2);
                                                    sb6.append(" v");
                                                    sb6.append(version2);
                                                    sb6.append(" 已安装，重启应用后生效");
                                                }
                                                string = sb6.toString();
                                            } else {
                                                if (zUsesGerman$common) {
                                                    java.lang.String id3 = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getId();
                                                    java.lang.String version3 = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getVersion();
                                                    sb5 = new java.lang.StringBuilder();
                                                    sb5.append("Erweiterung ");
                                                    sb5.append(id3);
                                                    sb5.append(" v");
                                                    sb5.append(version3);
                                                    sb5.append(" installiert");
                                                } else {
                                                    java.lang.String id4 = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getId();
                                                    java.lang.String version4 = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getVersion();
                                                    sb5 = new java.lang.StringBuilder();
                                                    sb5.append("扩展 ");
                                                    sb5.append(id4);
                                                    sb5.append(" v");
                                                    sb5.append(version4);
                                                    sb5.append(" 已安装");
                                                }
                                                string = sb5.toString();
                                            }
                                            localInstallFeedback = new com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback(string, ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).fpFetchRestartRequired());
                                        }
                                    } catch (java.lang.Throwable th) {
                                        try {
                                            throw th;
                                        } catch (java.lang.Throwable th2) {
                                            kotlin.io.CloseableKt.closeFinally(fileInputStream, th);
                                            throw th2;
                                        }
                                    }
                                } else {
                                    java.io.FileInputStream fileInputStream2 = new java.io.FileInputStream(fileCreateTempFile);
                                    try {
                                        com.zcplay.shell.api.ModuleInstallResult.Installed installedInstallCorePackage$default = com.zcplay.shell.runtime.CoreBootLoader.installCorePackage$default(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE, fileInputStream2, "local-file", (java.lang.String) null, 4, (java.lang.Object) null);
                                        kotlin.io.CloseableKt.closeFinally(fileInputStream2, (java.lang.Throwable) null);
                                        if (installedInstallCorePackage$default instanceof com.zcplay.shell.api.ModuleInstallResult.Installed) {
                                            if (zUsesGerman$common) {
                                                java.lang.String version5 = installedInstallCorePackage$default.getDescriptor().getVersion();
                                                sb4 = new java.lang.StringBuilder();
                                                sb4.append("v");
                                                sb4.append(version5);
                                                sb4.append(" installiert. Wird nach dem Neustart aktiv.");
                                            } else {
                                                java.lang.String version6 = installedInstallCorePackage$default.getDescriptor().getVersion();
                                                sb4 = new java.lang.StringBuilder();
                                                sb4.append("已安装 v");
                                                sb4.append(version6);
                                                sb4.append("，重启应用后生效");
                                            }
                                            localInstallFeedback = new com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback(sb4.toString(), true);
                                        } else if (installedInstallCorePackage$default instanceof com.zcplay.shell.api.ModuleInstallResult.Rejected) {
                                            if (zUsesGerman$common) {
                                                java.lang.String reason3 = ((com.zcplay.shell.api.ModuleInstallResult.Rejected) installedInstallCorePackage$default).getReason();
                                                sb3 = new java.lang.StringBuilder();
                                                sb3.append("Update nicht installiert: ");
                                                sb3.append(reason3);
                                            } else {
                                                java.lang.String reason4 = ((com.zcplay.shell.api.ModuleInstallResult.Rejected) installedInstallCorePackage$default).getReason();
                                                sb3 = new java.lang.StringBuilder();
                                                sb3.append("更新包未安装：");
                                                sb3.append(reason4);
                                            }
                                            localInstallFeedback = new com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback(sb3.toString(), z, i, defaultConstructorMarker);
                                        } else {
                                            if (!(installedInstallCorePackage$default instanceof com.zcplay.shell.api.ModuleInstallResult.Failed)) {
                                                throw new kotlin.NoWhenBranchMatchedException();
                                            }
                                            if (zUsesGerman$common) {
                                                java.lang.String reason5 = ((com.zcplay.shell.api.ModuleInstallResult.Failed) installedInstallCorePackage$default).getReason();
                                                sb2 = new java.lang.StringBuilder();
                                                sb2.append("Update konnte nicht installiert werden: ");
                                                sb2.append(reason5);
                                            } else {
                                                java.lang.String reason6 = ((com.zcplay.shell.api.ModuleInstallResult.Failed) installedInstallCorePackage$default).getReason();
                                                sb2 = new java.lang.StringBuilder();
                                                sb2.append("更新包安装失败：");
                                                sb2.append(reason6);
                                            }
                                            localInstallFeedback = new com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback(sb2.toString(), z, i, defaultConstructorMarker);
                                        }
                                    } catch (java.lang.Throwable th3) {
                                        try {
                                            throw th3;
                                        } catch (java.lang.Throwable th4) {
                                            kotlin.io.CloseableKt.closeFinally(fileInputStream2, th3);
                                            throw th4;
                                        }
                                    }
                                }
                                fileCreateTempFile.delete();
                                return localInstallFeedback;
                            }
                            j += (long) i2;
                            if (j > 75497472) {
                                throw new java.lang.IllegalArgumentException((zUsesGerman$common ? "Paket überschreitet die zulässige Größe" : "安装包超出大小限制").toString());
                            }
                            fileOutputStream2.write(bArr, 0, i2);
                        }
                    } catch (java.lang.Throwable th5) {
                        try {
                            throw th5;
                        } catch (java.lang.Throwable th6) {
                            kotlin.io.CloseableKt.closeFinally(fileOutputStream, th5);
                            throw th6;
                        }
                    }
                } catch (java.lang.Exception e) {
                    e = e;
                    if (zUsesGerman$common) {
                        message2 = e.getMessage();
                        if (message2 == null) {
                            message2 = e.getClass().getSimpleName();
                        }
                        sb = new java.lang.StringBuilder();
                        sb.append("Import fehlgeschlagen: ");
                        sb.append(message2);
                    } else {
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getSimpleName();
                        }
                        sb = new java.lang.StringBuilder();
                        sb.append("导入失败：");
                        sb.append(message);
                    }
                    com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback localInstallFeedback2 = new com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback(sb.toString(), z, i, defaultConstructorMarker);
                    fileCreateTempFile.delete();
                    return localInstallFeedback2;
                }
            } catch (java.lang.Exception e2) {
                e = e2;
                if (zUsesGerman$common) {
                    message2 = e.getMessage();
                    if (message2 == null) {
                        message2 = e.getClass().getSimpleName();
                    }
                    sb = new java.lang.StringBuilder();
                    sb.append("Import fehlgeschlagen: ");
                    sb.append(message2);
                } else {
                    message = e.getMessage();
                    if (message == null) {
                        message = e.getClass().getSimpleName();
                    }
                    sb = new java.lang.StringBuilder();
                    sb.append("导入失败：");
                    sb.append(message);
                }
                com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback localInstallFeedback3 = new com.shilapi.xcertplay.modular.ModuleManagerHostBridge.LocalInstallFeedback(sb.toString(), z, i, defaultConstructorMarker);
                fileCreateTempFile.delete();
                return localInstallFeedback3;
            } catch (java.lang.Throwable th7) {
                th = th7;
                fileCreateTempFile.delete();
                throw th;
            }
        } catch (java.lang.Throwable th8) {
            th = th8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    private final boolean fpVerifyAddonPackage(java.io.File file) {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.modular.ModuleManagerHostBridge moduleManagerHostBridge = this;
            java.util.zip.ZipFile zipFile = new java.util.zip.ZipFile(file);
            try {
                java.util.zip.ZipFile zipFile2 = zipFile;
                java.util.zip.ZipEntry entry = zipFile2.getEntry("manifest.json");
                if (entry == null) {
                    kotlin.io.CloseableKt.closeFinally(zipFile, (java.lang.Throwable) null);
                    return false;
                }
                long size = entry.getSize();
                if (1 > size || size >= 131073) {
                    kotlin.io.CloseableKt.closeFinally(zipFile, (java.lang.Throwable) null);
                    return false;
                }
                java.io.InputStream inputStream = zipFile2.getInputStream(entry);
                try {
                    byte[] bArr = new byte[(int) entry.getSize()];
                    new java.io.DataInputStream(inputStream).readFully(bArr);
                    org.json.JSONObject jSONObject = new org.json.JSONObject(new java.lang.String(bArr, kotlin.text.Charsets.UTF_8));
                    kotlin.io.CloseableKt.closeFinally(inputStream, (java.lang.Throwable) null);
                    boolean zEquals = kotlin.text.StringsKt.equals(jSONObject.optString("category"), "EXTENSION", true);
                    kotlin.io.CloseableKt.closeFinally(zipFile, (java.lang.Throwable) null);
                    obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(zEquals));
                    if (kotlin.Result.isFailure-impl(obj)) {
                        obj = false;
                    }
                    return ((java.lang.Boolean) obj).booleanValue();
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.io.CloseableKt.closeFinally(inputStream, th);
                        throw th2;
                    }
                }
            } catch (java.lang.Throwable th3) {
                try {
                    throw th3;
                } catch (java.lang.Throwable th4) {
                    kotlin.io.CloseableKt.closeFinally(zipFile, th3);
                    throw th4;
                }
            }
        } catch (java.lang.Throwable th5) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
        }
        kotlin.Result.Companion companion3 = kotlin.Result.Companion;
        obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th5));
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    public final com.zcplay.shell.api.LanTransferHandle fpLiveApTransfer() {
        return activeLanTransfer;
    }

    public static /* synthetic */ com.zcplay.shell.api.LanTransferHandle startHotspotTransfer$default(com.shilapi.xcertplay.modular.ModuleManagerHostBridge moduleManagerHostBridge, android.content.Context context, kotlin.jvm.functions.Function2 function2, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        return moduleManagerHostBridge.fpLaunchApTransfer(context, function2);
    }

    public final synchronized com.zcplay.shell.api.LanTransferHandle fpLaunchApTransfer(final android.content.Context context, final kotlin.jvm.functions.Function2<? super java.lang.String, ? super com.zcplay.shell.api.ModuleInstallResult, kotlin.Unit> function2) {
        android.content.Context applicationContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "onCompleted");
        com.zcplay.shell.api.LanTransferHandle lanTransferHandle = activeLanTransfer;
        if (lanTransferHandle != null) {
            lanTransferHandle.stop();
        }
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        if (context == null) {
            com.zcplay.shell.api.LanTransferHandle lanTransferHandleStartCoreLanTransferServer = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.startCoreLanTransferServer(18765, function2);
            activeLanTransfer = lanTransferHandleStartCoreLanTransferServer;
            return lanTransferHandleStartCoreLanTransferServer;
        }
        final com.zcplay.shell.runtime.LanModuleTransferServer lanModuleTransferServer = new com.zcplay.shell.runtime.LanModuleTransferServer(new kotlin.jvm.functions.Function3() { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
                return com.shilapi.xcertplay.modular.ModuleManagerHostBridge.startHotspotTransfer$lambda$31(context, function2, (java.io.InputStream) obj, (java.lang.String) obj2, (java.lang.String) obj3);
            }
        }, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$$ExternalSyntheticLambda2
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.modular.ModuleManagerHostBridge.startHotspotTransfer$lambda$32();
            }
        }, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$$ExternalSyntheticLambda3
            public final java.lang.Object invoke(java.lang.Object obj) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.modular.ModuleManagerHostBridge.startHotspotTransfer$lambda$33((java.lang.String) obj));
            }
        }, (java.lang.String) null, 18765, 0L, 40, (kotlin.jvm.internal.DefaultConstructorMarker) null);
        com.zcplay.shell.runtime.LanModuleTransferServer.SessionInfo sessionInfoStart = lanModuleTransferServer.start();
        final com.zcplay.shell.api.LanTransferSessionInfo lanTransferSessionInfo = new com.zcplay.shell.api.LanTransferSessionInfo(sessionInfoStart.getPort(), sessionInfoStart.getPairingCode(), sessionInfoStart.getSessionToken(), sessionInfoStart.getBaseUrls(), sessionInfoStart.getQrDirectUrl(), sessionInfoStart.getExpiresAtMs());
        com.zcplay.shell.api.LanTransferHandle lanTransferHandle2 = new com.zcplay.shell.api.LanTransferHandle(lanTransferSessionInfo, lanModuleTransferServer) { // from class: com.shilapi.xcertplay.modular.ModuleManagerHostBridge$startHotspotTransfer$handle$1
            final /* synthetic */ com.zcplay.shell.runtime.LanModuleTransferServer $server;
            private final com.zcplay.shell.api.LanTransferSessionInfo session;

            {
                this.$server = lanModuleTransferServer;
                this.session = lanTransferSessionInfo;
            }

            public com.zcplay.shell.api.LanTransferSessionInfo getSession() {
                return this.session;
            }

            public void stop() {
                this.$server.close();
            }
        };
        activeLanTransfer = lanTransferHandle2;
        return lanTransferHandle2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.List startHotspotTransfer$lambda$31(android.content.Context context, kotlin.jvm.functions.Function2 function2, java.io.InputStream inputStream, java.lang.String str, java.lang.String str2) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputStream, "stream");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "source");
        com.zcplay.shell.api.ModuleInstallResult moduleInstallResultFpDeployUploadedPackage = INSTANCE.fpDeployUploadedPackage(context, inputStream, str2);
        function2.invoke(str, moduleInstallResultFpDeployUploadedPackage);
        return kotlin.collections.CollectionsKt.listOf(moduleInstallResultFpDeployUploadedPackage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.List startHotspotTransfer$lambda$32() {
        return kotlin.collections.CollectionsKt.listOfNotNull(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.coreStatus());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startHotspotTransfer$lambda$33(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "modId");
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, "zcplay-core")) {
            return com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.rollbackCore();
        }
        return false;
    }

    private final com.zcplay.shell.api.ModuleInstallResult fpDeployUploadedPackage(android.content.Context context, java.io.InputStream inputStream, java.lang.String str) throws java.io.IOException {
        com.zcplay.shell.api.ModuleInstallResult moduleInstallResult;
        java.lang.Object next;
        java.lang.String id;
        java.lang.String str2;
        java.io.File fileCreateTempFile = java.io.File.createTempFile("zcplay-lan-upload-", ".pkg", context.getCacheDir());
        try {
            kotlin.jvm.internal.Intrinsics.checkNotNull(fileCreateTempFile);
            java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileCreateTempFile);
            try {
                java.io.FileOutputStream fileOutputStream2 = fileOutputStream;
                byte[] bArr = new byte[65536];
                long j = 0;
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i < 0) {
                        kotlin.Unit unit = kotlin.Unit.INSTANCE;
                        kotlin.io.CloseableKt.closeFinally(fileOutputStream, (java.lang.Throwable) null);
                        if (fpVerifyAddonPackage(fileCreateTempFile)) {
                            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(fileCreateTempFile);
                            try {
                                com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult updateResultImportFromStream$default = com.shilapi.xcertplay.media.HotUpdateExtensions.importFromStream$default(com.shilapi.xcertplay.media.HotUpdateExtensions.INSTANCE, context, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, fileInputStream, null, null, 24, null);
                                kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                                if (!(updateResultImportFromStream$default instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success)) {
                                    if (!(updateResultImportFromStream$default instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error)) {
                                        throw new kotlin.NoWhenBranchMatchedException();
                                    }
                                    moduleInstallResult = (com.zcplay.shell.api.ModuleInstallResult) new com.zcplay.shell.api.ModuleInstallResult.Failed("扩展安装失败：" + ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error) updateResultImportFromStream$default).getReason(), (java.lang.String) null, (java.lang.String) null, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
                                } else {
                                    java.util.Iterator it = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.loadedPlugins().iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.zcplay.plugin.sdk.PluginMeta) next).getExtensionId(), ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getId()));
                                    com.zcplay.plugin.sdk.PluginMeta pluginMeta = (com.zcplay.plugin.sdk.PluginMeta) next;
                                    if (pluginMeta == null || (id = pluginMeta.getModuleId()) == null) {
                                        id = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getId();
                                    }
                                    java.lang.String str3 = id;
                                    com.zcplay.shell.api.ModuleCategory moduleCategory = com.zcplay.shell.api.ModuleCategory.EXTENSION;
                                    java.lang.String version = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).getVersion();
                                    if (version != null) {
                                        str2 = version;
                                    } else {
                                        java.lang.String version2 = pluginMeta != null ? pluginMeta.getVersion() : null;
                                        if (version2 == null) {
                                            version = "1.0.0";
                                            str2 = version;
                                        } else {
                                            str2 = version2;
                                        }
                                    }
                                    moduleInstallResult = (com.zcplay.shell.api.ModuleInstallResult) new com.zcplay.shell.api.ModuleInstallResult.Installed(new com.zcplay.shell.api.ModuleDescriptor(2, str3, moduleCategory, str2, pluginMeta != null ? pluginMeta.getVersionCode() : 1, 1, 0, 0, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.zcplay.shell.api.ModuleReloadMode.HOT_SWAP, true, (java.util.Map) null, (java.util.Map) null, (java.util.List) null, (java.lang.String) null, 30720, (kotlin.jvm.internal.DefaultConstructorMarker) null), ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).fpFetchSha256Prefix(), com.zcplay.shell.api.ModuleReloadMode.HOT_SWAP, true ^ ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultImportFromStream$default).fpFetchRestartRequired());
                                }
                            } catch (java.lang.Throwable th) {
                                try {
                                    throw th;
                                } catch (java.lang.Throwable th2) {
                                    kotlin.io.CloseableKt.closeFinally(fileInputStream, th);
                                    throw th2;
                                }
                            }
                        } else {
                            java.io.FileInputStream fileInputStream2 = new java.io.FileInputStream(fileCreateTempFile);
                            try {
                                com.zcplay.shell.api.ModuleInstallResult moduleInstallResultInstallCorePackage$default = com.zcplay.shell.runtime.CoreBootLoader.installCorePackage$default(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE, fileInputStream2, str, (java.lang.String) null, 4, (java.lang.Object) null);
                                kotlin.io.CloseableKt.closeFinally(fileInputStream2, (java.lang.Throwable) null);
                                moduleInstallResult = moduleInstallResultInstallCorePackage$default;
                            } catch (java.lang.Throwable th3) {
                                try {
                                    throw th3;
                                } catch (java.lang.Throwable th4) {
                                    kotlin.io.CloseableKt.closeFinally(fileInputStream2, th3);
                                    throw th4;
                                }
                            }
                        }
                        fileCreateTempFile.delete();
                        return moduleInstallResult;
                    }
                    j += (long) i;
                    if (j > 75497472) {
                        throw new java.lang.IllegalArgumentException("更新包超出大小限制".toString());
                    }
                    fileOutputStream2.write(bArr, 0, i);
                }
            } catch (java.lang.Throwable th5) {
                try {
                    throw th5;
                } catch (java.lang.Throwable th6) {
                    kotlin.io.CloseableKt.closeFinally(fileOutputStream, th5);
                    throw th6;
                }
            }
        } catch (java.lang.Throwable th7) {
            th = th7;
            try {
                java.lang.String message = th.getMessage();
                if (message == null) {
                    message = th.getClass().getSimpleName();
                }
                return new com.zcplay.shell.api.ModuleInstallResult.Failed("上传安装异常：" + message, (java.lang.String) null, (java.lang.String) null, 6, (kotlin.jvm.internal.DefaultConstructorMarker) null);
            } finally {
                fileCreateTempFile.delete();
            }
        }
    }

    public final synchronized void fpHaltApTransfer() {
        com.zcplay.shell.api.LanTransferHandle lanTransferHandle = activeLanTransfer;
        if (lanTransferHandle != null) {
            lanTransferHandle.stop();
        }
        activeLanTransfer = null;
    }

    public static /* synthetic */ com.zcplay.shell.runtime.CoreRemoteUpdater.CheckResult checkRemoteCoreUpdate$default(com.shilapi.xcertplay.modular.ModuleManagerHostBridge moduleManagerHostBridge, android.content.Context context, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str = "stable";
        }
        return moduleManagerHostBridge.fpAuditPeerEnginePatch(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String checkRemoteCoreUpdate$lambda$50$lambda$42(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "v");
        return java.net.URLEncoder.encode(str, "UTF-8");
    }

    public final java.lang.String fpLiveEngineSha256Short() {
        return kotlin.text.StringsKt.take(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.activeCoreSha256(), 8);
    }

    public final boolean hasBundledCore() {
        return com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.hasBundledCore();
    }

    public final boolean resetCorePackage() {
        return com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.resetCorePackage();
    }

    public static /* synthetic */ com.zcplay.shell.api.ModuleInstallResult downloadAndInstallRemoteCore$default(com.shilapi.xcertplay.modular.ModuleManagerHostBridge moduleManagerHostBridge, com.zcplay.shell.runtime.CoreRemoteUpdater.CoreReleaseInfo coreReleaseInfo, android.content.Context context, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            context = null;
        }
        return moduleManagerHostBridge.fpPullAndDeployPeerEngine(coreReleaseInfo, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String downloadAndInstallRemoteCore$lambda$55(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "v");
        return java.net.URLEncoder.encode(str, "UTF-8");
    }

    private static final void downloadAndInstallRemoteCore$lambda$56$add(java.lang.StringBuilder sb, kotlin.jvm.internal.Ref.CharRef charRef, kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.String> function1, java.lang.String str, java.lang.String str2) {
        if (str2.length() == 0) {
            return;
        }
        sb.append(charRef.element);
        sb.append(str);
        sb.append('=');
        sb.append((java.lang.String) function1.invoke(str2));
        charRef.element = '&';
    }

    public final java.lang.String fpOnlinePatchCaption(com.zcplay.shell.runtime.CoreRemoteUpdater.CoreReleaseInfo coreReleaseInfo) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(coreReleaseInfo, "release");
        return com.shilapi.xcertplay.modular.FoundationOnlineUpdate.INSTANCE.label(coreReleaseInfo);
    }

    public final boolean rollbackCore() {
        return com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.rollbackCore();
    }

    public final void openSafeMode(android.content.Context context, java.lang.String reason) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
        android.content.Intent intent = new android.content.Intent(context, (java.lang.Class<?>) com.zcplay.shell.runtime.SafeModeActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("zcplay_safemode_reason", reason);
        context.startActivity(intent);
    }

    public final void requestProcessRestart(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.requestProcessRestart(context);
    }
}
