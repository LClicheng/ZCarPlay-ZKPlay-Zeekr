package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: ApacPluginManager.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002*+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0005J$\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"0!J,\u0010#\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"0!J,\u0010'\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u00052\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"0!J$\u0010)\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\"0!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000e\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006,"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacPluginManager;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PLUGIN_SUBDIR", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PLUGIN_FILE_NAME", "testModeOverride", "Lcom/shilapi/xcertplay/media/ApacPluginManager$Mode;", "getTestModeOverride$shared", "()Lcom/shilapi/xcertplay/media/ApacPluginManager$Mode;", "setTestModeOverride$shared", "(Lcom/shilapi/xcertplay/media/ApacPluginManager$Mode;)V", "lastError", "mode", "getMode", "isBundled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "()Z", "isAvailable", "lastLoadError", "getLastLoadError", "()Ljava/lang/String;", "storedPluginFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "hasImportedPluginFile", "isInstalled", "isRemotePluginUrl", "value", "ensureLoaded", "report", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "importPluginStream", "Lcom/shilapi/xcertplay/media/ApacPluginManager$ImportResult;", "input", "Ljava/io/InputStream;", "importRemotePlugin", "url", "removePlugin", "Mode", "ImportResult", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ApacPluginManager {
    public static final com.shilapi.xcertplay.media.ApacPluginManager INSTANCE = new com.shilapi.xcertplay.media.ApacPluginManager();
    private static final java.lang.String PLUGIN_FILE_NAME = "libzcplay_apac.so";
    private static final java.lang.String PLUGIN_SUBDIR = "plugins";
    private static volatile java.lang.String lastError;
    private static volatile com.shilapi.xcertplay.media.ApacPluginManager.Mode testModeOverride;

    /* JADX INFO: compiled from: ApacPluginManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacPluginManager$Mode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "NONE", "BUNDLED", "EXTERNAL_PLUGIN", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Mode {
        NONE,
        BUNDLED,
        EXTERNAL_PLUGIN;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.media.ApacPluginManager.Mode> getEntries() {
            return $ENTRIES;
        }
    }

    private ApacPluginManager() {
    }

    /* JADX INFO: compiled from: ApacPluginManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacPluginManager$ImportResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Success", "Error", "Lcom/shilapi/xcertplay/media/ApacPluginManager$ImportResult$Error;", "Lcom/shilapi/xcertplay/media/ApacPluginManager$ImportResult$Success;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ImportResult {
        public /* synthetic */ ImportResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ApacPluginManager.kt */
        @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacPluginManager$ImportResult$Success;", "Lcom/shilapi/xcertplay/media/ApacPluginManager$ImportResult;", "sha256Prefix", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "restartRequired", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;JZ)V", "getSha256Prefix", "()Ljava/lang/String;", "getBytes", "()J", "getRestartRequired", "()Z", "component1", "component2", "component3", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Success extends com.shilapi.xcertplay.media.ApacPluginManager.ImportResult {
            private final long bytes;
            private final boolean restartRequired;
            private final java.lang.String sha256Prefix;

            public static /* synthetic */ com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success copy$default(com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success success, java.lang.String str, long j, boolean z, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = success.sha256Prefix;
                }
                if ((i & 2) != 0) {
                    j = success.bytes;
                }
                if ((i & 4) != 0) {
                    z = success.restartRequired;
                }
                return success.copy(str, j, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getSha256Prefix() {
                return this.sha256Prefix;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final long getBytes() {
                return this.bytes;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getRestartRequired() {
                return this.restartRequired;
            }

            public final com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success copy(java.lang.String sha256Prefix, long bytes, boolean restartRequired) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sha256Prefix, "sha256Prefix");
                return new com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success(sha256Prefix, bytes, restartRequired);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success)) {
                    return false;
                }
                com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success success = (com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success) other;
                return kotlin.jvm.internal.Intrinsics.areEqual(this.sha256Prefix, success.sha256Prefix) && this.bytes == success.bytes && this.restartRequired == success.restartRequired;
            }

            public int hashCode() {
                return (((this.sha256Prefix.hashCode() * 31) + java.lang.Long.hashCode(this.bytes)) * 31) + java.lang.Boolean.hashCode(this.restartRequired);
            }

            public java.lang.String toString() {
                return "Success(sha256Prefix=" + this.sha256Prefix + ", bytes=" + this.bytes + ", restartRequired=" + this.restartRequired + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(java.lang.String str, long j, boolean z) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "sha256Prefix");
                this.sha256Prefix = str;
                this.bytes = j;
                this.restartRequired = z;
            }

            public /* synthetic */ Success(java.lang.String str, long j, boolean z, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this(str, j, (i & 4) != 0 ? false : z);
            }

            public final boolean fpFetchRestartRequired() {
                return this.restartRequired;
            }

            public final java.lang.String fpFetchSha256Prefix() {
                return this.sha256Prefix;
            }

            public final long getBytes() {
                return this.bytes;
            }
        }

        private ImportResult() {
        }

        /* JADX INFO: compiled from: ApacPluginManager.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/media/ApacPluginManager$ImportResult$Error;", "Lcom/shilapi/xcertplay/media/ApacPluginManager$ImportResult;", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends com.shilapi.xcertplay.media.ApacPluginManager.ImportResult {
            private final java.lang.String reason;

            public static /* synthetic */ com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error copy$default(com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error error, java.lang.String str, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = error.reason;
                }
                return error.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getReason() {
                return this.reason;
            }

            public final com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error copy(java.lang.String reason) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
                return new com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error(reason);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error) && kotlin.jvm.internal.Intrinsics.areEqual(this.reason, ((com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public java.lang.String toString() {
                return "Error(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(java.lang.String str) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "reason");
                this.reason = str;
            }

            public final java.lang.String getReason() {
                return this.reason;
            }
        }
    }

    public final com.shilapi.xcertplay.media.ApacPluginManager.Mode getTestModeOverride$shared() {
        return testModeOverride;
    }

    public final void setTestModeOverride$shared(com.shilapi.xcertplay.media.ApacPluginManager.Mode mode) {
        testModeOverride = mode;
    }

    public final com.shilapi.xcertplay.media.ApacPluginManager.Mode getMode() {
        com.shilapi.xcertplay.media.ApacPluginManager.Mode mode = testModeOverride;
        if (mode != null) {
            return mode;
        }
        if (com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY)) {
            return com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.getAllowBundledExtensions() ? com.shilapi.xcertplay.media.ApacPluginManager.Mode.BUNDLED : com.shilapi.xcertplay.media.ApacPluginManager.Mode.EXTERNAL_PLUGIN;
        }
        return com.shilapi.xcertplay.media.ApacPluginManager.Mode.NONE;
    }

    public final boolean fpVerifyBundled() {
        com.shilapi.xcertplay.media.ApacPluginManager.Mode mode = testModeOverride;
        if (mode != null) {
            return mode == com.shilapi.xcertplay.media.ApacPluginManager.Mode.BUNDLED;
        }
        return com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.getAllowBundledExtensions();
    }

    public final boolean isAvailable() {
        return getMode() != com.shilapi.xcertplay.media.ApacPluginManager.Mode.NONE;
    }

    public final java.lang.String fpFetchFinalPullFault() {
        return lastError;
    }

    public final java.io.File fpStoredModBlob(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return new java.io.File(new java.io.File(context.getNoBackupFilesDir(), PLUGIN_SUBDIR), PLUGIN_FILE_NAME);
    }

    public final boolean fpHoldsImportedModBlob(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY);
    }

    public final boolean isInstalled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.shilapi.xcertplay.media.ApacPluginManager.Mode mode = testModeOverride;
        if (mode != null) {
            return mode != com.shilapi.xcertplay.media.ApacPluginManager.Mode.NONE;
        }
        return com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY);
    }

    public final boolean fpVerifyPeerModUri(java.lang.String str) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "value");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ApacPluginManager apacPluginManager = this;
            java.net.URI uri = new java.net.URI(str);
            boolean z = true;
            if (!kotlin.text.StringsKt.equals(uri.getScheme(), "https", true) || uri.getHost() == null || uri.getUserInfo() != null) {
                z = false;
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean ensureLoaded$default(com.shilapi.xcertplay.media.ApacPluginManager apacPluginManager, android.content.Context context, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.ApacPluginManager$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.ApacPluginManager.ensureLoaded$lambda$4((java.lang.String) obj2);
                }
            };
        }
        return apacPluginManager.ensureLoaded(context, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit ensureLoaded$lambda$4(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final boolean ensureLoaded(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> report) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(report, "report");
        android.content.Context applicationContext = context.getApplicationContext();
        android.content.Context context2 = applicationContext == null ? context : applicationContext;
        com.zcplay.plugin.sdk.PluginRegistry pluginRegistry = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE;
        final java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY;
        if (!pluginRegistry.isExtensionLoaded(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY)) {
            com.shilapi.xcertplay.media.ExtensionExecutionAccess.INSTANCE.bind();
            com.zcplay.shell.runtime.CoreBootLoader.loadAllSealedExtensions$default(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE, context2, com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context2), (com.zcplay.plugin.sdk.PluginRuntimeHost) null, (com.zcplay.plugin.sdk.EncryptedExtensionVault.VaultKeyProvider) null, new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.media.ApacPluginManager$$ExternalSyntheticLambda4
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    return java.lang.Boolean.valueOf(com.shilapi.xcertplay.media.ApacPluginManager.ensureLoaded$lambda$5(str2, (java.lang.String) obj, (java.io.File) obj2));
                }
            }, 12, (java.lang.Object) null);
        }
        if (com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY)) {
            str = !com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.mergedAudioCapabilities(context2).getSupportApacSpatial() ? "native-decoder-unavailable" : null;
        } else {
            str = "plugin-not-installed";
        }
        lastError = str;
        if (str != null) {
            report.invoke("APAC spatial plugin unavailable reason=" + str + ", keeping standard audio");
        }
        return str == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ensureLoaded$lambda$5(java.lang.String str, java.lang.String str2, java.io.File file) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "ext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "<unused var>");
        return kotlin.jvm.internal.Intrinsics.areEqual(str2, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.media.ApacPluginManager.ImportResult importPluginStream$default(com.shilapi.xcertplay.media.ApacPluginManager apacPluginManager, android.content.Context context, java.io.InputStream inputStream, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.ApacPluginManager$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.ApacPluginManager.importPluginStream$lambda$6((java.lang.String) obj2);
                }
            };
        }
        return apacPluginManager.fpIngestModStream(context, inputStream, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit importPluginStream$lambda$6(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final com.shilapi.xcertplay.media.ApacPluginManager.ImportResult fpIngestModStream(android.content.Context context, java.io.InputStream inputStream, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputStream, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ApacPluginManager apacPluginManager = this;
            obj = kotlin.Result.constructor-impl(kotlin.io.ByteStreamsKt.readBytes(inputStream));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.lang.Throwable th2 = kotlin.Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            return new com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error("read-failed:" + th2.getMessage());
        }
        byte[] bArr = (byte[]) obj;
        android.content.Context applicationContext = context.getApplicationContext();
        android.content.Context context2 = applicationContext == null ? context : applicationContext;
        java.lang.String strFpPublicNodeUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context2);
        com.shilapi.xcertplay.media.ExtensionExecutionAccess.INSTANCE.bind();
        java.lang.Object obj2 = com.zcplay.shell.runtime.CoreBootLoader.installAndLoadExtensionBytes-bMdYcbs$default(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE, context2, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY, strFpPublicNodeUid, bArr, (com.zcplay.plugin.sdk.PluginRuntimeHost) null, (com.zcplay.plugin.sdk.EncryptedExtensionVault.VaultKeyProvider) null, false, 112, (java.lang.Object) null);
        java.lang.Throwable th3 = kotlin.Result.exceptionOrNull-impl(obj2);
        if (th3 == null) {
            com.zcplay.shell.api.LoadedModuleHandle loadedModuleHandle = (com.zcplay.shell.api.LoadedModuleHandle) obj2;
            lastError = null;
            function1.invoke("APAC spatial plugin installed v" + loadedModuleHandle.getDescriptor().getVersion());
            return new com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success(kotlin.text.StringsKt.takeLast(loadedModuleHandle.getSlotKey(), 12), bArr.length, false);
        }
        lastError = th3.getMessage();
        java.lang.String message = th3.getMessage();
        if (message == null) {
            message = "install-failed";
        }
        return new com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.media.ApacPluginManager.ImportResult importRemotePlugin$default(com.shilapi.xcertplay.media.ApacPluginManager apacPluginManager, android.content.Context context, java.lang.String str, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.ApacPluginManager$$ExternalSyntheticLambda3
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.ApacPluginManager.importRemotePlugin$lambda$11((java.lang.String) obj2);
                }
            };
        }
        return apacPluginManager.fpIngestPeerMod(context, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit importRemotePlugin$lambda$11(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final com.shilapi.xcertplay.media.ApacPluginManager.ImportResult fpIngestPeerMod(android.content.Context context, java.lang.String str, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        return !fpVerifyPeerModUri(str) ? new com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error("invalid-url") : new com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error("use-extension-store-zkmod");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean removePlugin$default(com.shilapi.xcertplay.media.ApacPluginManager apacPluginManager, android.content.Context context, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.ApacPluginManager$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.ApacPluginManager.removePlugin$lambda$12((java.lang.String) obj2);
                }
            };
        }
        return apacPluginManager.fpDropMod(context, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit removePlugin$lambda$12(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final boolean fpDropMod(android.content.Context context, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.removeExtension(context, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY);
        com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.clear(context, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SPATIAL_AUDIO_DOLBY);
        java.io.File fileFpStoredModBlob = fpStoredModBlob(context);
        if (fileFpStoredModBlob.exists() && !fileFpStoredModBlob.delete()) {
            function1.invoke("Could not remove legacy APAC library");
            return false;
        }
        function1.invoke("APAC spatial plugin removed");
        return true;
    }
}
