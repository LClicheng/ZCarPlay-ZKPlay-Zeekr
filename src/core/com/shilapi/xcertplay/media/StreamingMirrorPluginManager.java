package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: StreamingMirrorPluginManager.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u001c\u001d\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PROFILE_FORMAT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "testModeOverride", "Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$Mode;", "getTestModeOverride", "()Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$Mode;", "setTestModeOverride", "(Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$Mode;)V", "isBundled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "()Z", "storedPayloadFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "hasImportedPluginFile", "isInstalled", "validateProfile", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "loadVerifiedProfile", "Lorg/json/JSONObject;", "loadRuntimeConfig", "Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$MirrorRuntimeConfig;", "Mode", "HostMode", "MirrorRuntimeConfig", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorPluginManager {
    public static final com.shilapi.xcertplay.media.StreamingMirrorPluginManager INSTANCE = new com.shilapi.xcertplay.media.StreamingMirrorPluginManager();
    public static final java.lang.String PROFILE_FORMAT = "zcplay_mirror_v1";
    private static volatile com.shilapi.xcertplay.media.StreamingMirrorPluginManager.Mode testModeOverride;

    /* JADX INFO: compiled from: StreamingMirrorPluginManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$HostMode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "AUTO", "ACTIVITY", "PRESENTATION", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum HostMode {
        AUTO,
        ACTIVITY,
        PRESENTATION;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: StreamingMirrorPluginManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$Mode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "NONE", "BUNDLED", "EXTERNAL_PLUGIN", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Mode {
        NONE,
        BUNDLED,
        EXTERNAL_PLUGIN;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.media.StreamingMirrorPluginManager.Mode> getEntries() {
            return $ENTRIES;
        }
    }

    private StreamingMirrorPluginManager() {
    }

    /* JADX INFO: compiled from: StreamingMirrorPluginManager.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$MirrorRuntimeConfig;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "preferredWidth", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "preferredHeight", "maxFps", "hostMode", "Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$HostMode;", "watchdogIntervalMs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "frameStallThresholdMs", "swapFrontBackFacing", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(IIILcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$HostMode;JJZ)V", "getPreferredWidth", "()I", "getPreferredHeight", "getMaxFps", "getHostMode", "()Lcom/shilapi/xcertplay/media/StreamingMirrorPluginManager$HostMode;", "getWatchdogIntervalMs", "()J", "getFrameStallThresholdMs", "getSwapFrontBackFacing", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MirrorRuntimeConfig {
        private final long frameStallThresholdMs;
        private final com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode hostMode;
        private final int maxFps;
        private final int preferredHeight;
        private final int preferredWidth;
        private final boolean swapFrontBackFacing;
        private final long watchdogIntervalMs;

        public MirrorRuntimeConfig() {
            this(0, 0, 0, null, 0L, 0L, false, 127, null);
        }

        public static /* synthetic */ com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig copy$default(com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig mirrorRuntimeConfig, int i, int i2, int i3, com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode hostMode, long j, long j2, boolean z, int i4, java.lang.Object obj) {
            if ((i4 & 1) != 0) {
                i = mirrorRuntimeConfig.preferredWidth;
            }
            if ((i4 & 2) != 0) {
                i2 = mirrorRuntimeConfig.preferredHeight;
            }
            if ((i4 & 4) != 0) {
                i3 = mirrorRuntimeConfig.maxFps;
            }
            if ((i4 & 8) != 0) {
                hostMode = mirrorRuntimeConfig.hostMode;
            }
            if ((i4 & 16) != 0) {
                j = mirrorRuntimeConfig.watchdogIntervalMs;
            }
            if ((i4 & 32) != 0) {
                j2 = mirrorRuntimeConfig.frameStallThresholdMs;
            }
            if ((i4 & 64) != 0) {
                z = mirrorRuntimeConfig.swapFrontBackFacing;
            }
            boolean z2 = z;
            long j3 = j2;
            long j4 = j;
            return mirrorRuntimeConfig.copy(i, i2, i3, hostMode, j4, j3, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPreferredWidth() {
            return this.preferredWidth;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPreferredHeight() {
            return this.preferredHeight;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMaxFps() {
            return this.maxFps;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode getHostMode() {
            return this.hostMode;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getWatchdogIntervalMs() {
            return this.watchdogIntervalMs;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getFrameStallThresholdMs() {
            return this.frameStallThresholdMs;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getSwapFrontBackFacing() {
            return this.swapFrontBackFacing;
        }

        public final com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig copy(int preferredWidth, int preferredHeight, int maxFps, com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode hostMode, long watchdogIntervalMs, long frameStallThresholdMs, boolean swapFrontBackFacing) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostMode, "hostMode");
            return new com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig(preferredWidth, preferredHeight, maxFps, hostMode, watchdogIntervalMs, frameStallThresholdMs, swapFrontBackFacing);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig)) {
                return false;
            }
            com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig mirrorRuntimeConfig = (com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig) other;
            return this.preferredWidth == mirrorRuntimeConfig.preferredWidth && this.preferredHeight == mirrorRuntimeConfig.preferredHeight && this.maxFps == mirrorRuntimeConfig.maxFps && this.hostMode == mirrorRuntimeConfig.hostMode && this.watchdogIntervalMs == mirrorRuntimeConfig.watchdogIntervalMs && this.frameStallThresholdMs == mirrorRuntimeConfig.frameStallThresholdMs && this.swapFrontBackFacing == mirrorRuntimeConfig.swapFrontBackFacing;
        }

        public int hashCode() {
            return (((((((((((java.lang.Integer.hashCode(this.preferredWidth) * 31) + java.lang.Integer.hashCode(this.preferredHeight)) * 31) + java.lang.Integer.hashCode(this.maxFps)) * 31) + this.hostMode.hashCode()) * 31) + java.lang.Long.hashCode(this.watchdogIntervalMs)) * 31) + java.lang.Long.hashCode(this.frameStallThresholdMs)) * 31) + java.lang.Boolean.hashCode(this.swapFrontBackFacing);
        }

        public java.lang.String toString() {
            return "MirrorRuntimeConfig(preferredWidth=" + this.preferredWidth + ", preferredHeight=" + this.preferredHeight + ", maxFps=" + this.maxFps + ", hostMode=" + this.hostMode + ", watchdogIntervalMs=" + this.watchdogIntervalMs + ", frameStallThresholdMs=" + this.frameStallThresholdMs + ", swapFrontBackFacing=" + this.swapFrontBackFacing + ")";
        }

        public MirrorRuntimeConfig(int i, int i2, int i3, com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode hostMode, long j, long j2, boolean z) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hostMode, "hostMode");
            this.preferredWidth = i;
            this.preferredHeight = i2;
            this.maxFps = i3;
            this.hostMode = hostMode;
            this.watchdogIntervalMs = j;
            this.frameStallThresholdMs = j2;
            this.swapFrontBackFacing = z;
        }

        public final int getPreferredWidth() {
            return this.preferredWidth;
        }

        public final int getPreferredHeight() {
            return this.preferredHeight;
        }

        public final int getMaxFps() {
            return this.maxFps;
        }

        public /* synthetic */ MirrorRuntimeConfig(int i, int i2, int i3, com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode hostMode, long j, long j2, boolean z, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? com.shilapi.xcertplay.GeelyClusterDisplay.STREAM_WIDTH : i, (i4 & 2) != 0 ? 1080 : i2, (i4 & 4) != 0 ? 30 : i3, (i4 & 8) != 0 ? com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode.PRESENTATION : hostMode, (i4 & 16) != 0 ? com.shilapi.xcertplay.CarPlayHostActivity.CONTROLLER_CLOSE_TIMEOUT_MILLIS : j, (i4 & 32) != 0 ? 4800L : j2, (i4 & 64) != 0 ? true : z);
        }

        public final com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode getHostMode() {
            return this.hostMode;
        }

        public final long getWatchdogIntervalMs() {
            return this.watchdogIntervalMs;
        }

        public final long getFrameStallThresholdMs() {
            return this.frameStallThresholdMs;
        }

        public final boolean getSwapFrontBackFacing() {
            return this.swapFrontBackFacing;
        }
    }

    public final void fpAssignTestProfileOverride(com.shilapi.xcertplay.media.StreamingMirrorPluginManager.Mode mode) {
        testModeOverride = mode;
    }

    public final com.shilapi.xcertplay.media.StreamingMirrorPluginManager.Mode fpFetchTestProfileOverride() {
        return testModeOverride;
    }

    public final boolean fpVerifyBundled() {
        com.shilapi.xcertplay.media.StreamingMirrorPluginManager.Mode mode = testModeOverride;
        if (mode != null) {
            return mode == com.shilapi.xcertplay.media.StreamingMirrorPluginManager.Mode.BUNDLED;
        }
        return com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.getAllowBundledExtensions();
    }

    public final java.io.File fpStoredPayloadBlob(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return new java.io.File(com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.extDir$shared(context, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR), "payload.bin");
    }

    public final boolean fpHoldsImportedModBlob(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR);
    }

    public final boolean isInstalled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.shilapi.xcertplay.media.StreamingMirrorPluginManager.Mode mode = testModeOverride;
        if (mode != null) {
            return mode != com.shilapi.xcertplay.media.StreamingMirrorPluginManager.Mode.NONE;
        }
        return com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    public final boolean fpInspectProfile(byte[] bArr) {
        java.lang.Object obj;
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.StreamingMirrorPluginManager streamingMirrorPluginManager = this;
            if (bArr.length >= 32 && bArr.length <= 524288) {
                org.json.JSONObject jSONObject = new org.json.JSONObject(new java.lang.String(bArr, kotlin.text.Charsets.UTF_8));
                if (kotlin.jvm.internal.Intrinsics.areEqual(jSONObject.optString("format"), PROFILE_FORMAT) && kotlin.jvm.internal.Intrinsics.areEqual(jSONObject.optString("id"), com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR)) {
                    int iOptInt = jSONObject.optInt("versionCode", 0);
                    z = true;
                    if (iOptInt < 1) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = false;
                }
                return ((java.lang.Boolean) obj).booleanValue();
            }
            return false;
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final org.json.JSONObject fpPullVerifiedProfile(android.content.Context context) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.io.File fileFpStoredPayloadBlob = fpStoredPayloadBlob(context);
        if (!fpHoldsImportedModBlob(context)) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.StreamingMirrorPluginManager streamingMirrorPluginManager = this;
            obj = kotlin.Result.constructor-impl(new org.json.JSONObject(kotlin.io.FilesKt.readText(fileFpStoredPayloadBlob, kotlin.text.Charsets.UTF_8)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (org.json.JSONObject) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }

    public final com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig loadRuntimeConfig(android.content.Context context) {
        com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode hostMode;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        org.json.JSONObject jSONObjectFpPullVerifiedProfile = fpPullVerifiedProfile(context);
        if (jSONObjectFpPullVerifiedProfile == null) {
            return new com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig(0, 0, 0, null, 0L, 0L, false, 127, null);
        }
        org.json.JSONObject jSONObjectOptJSONObject = jSONObjectFpPullVerifiedProfile.optJSONObject("runtime");
        if (jSONObjectOptJSONObject != null) {
            jSONObjectFpPullVerifiedProfile = jSONObjectOptJSONObject;
        }
        java.lang.String strOptString = jSONObjectFpPullVerifiedProfile.optString("hostMode", "presentation");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        java.lang.String lowerCase = strOptString.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, "activity")) {
            hostMode = com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode.ACTIVITY;
        } else {
            hostMode = kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, com.shilapi.xcertplay.ClusterNavigation.AUTO) ? com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode.AUTO : com.shilapi.xcertplay.media.StreamingMirrorPluginManager.HostMode.PRESENTATION;
        }
        return new com.shilapi.xcertplay.media.StreamingMirrorPluginManager.MirrorRuntimeConfig(kotlin.ranges.RangesKt.coerceIn(jSONObjectFpPullVerifiedProfile.optInt("preferredWidth", com.shilapi.xcertplay.GeelyClusterDisplay.STREAM_WIDTH), com.shilapi.xcertplay.CarPlayHostActivity.SWIPE_CATEGORY_RAIL_MIN_WIDTH_DP, 3840), kotlin.ranges.RangesKt.coerceIn(jSONObjectFpPullVerifiedProfile.optInt("preferredHeight", 1080), 360, 2160), kotlin.ranges.RangesKt.coerceIn(jSONObjectFpPullVerifiedProfile.optInt("maxFps", 30), 15, 60), hostMode, kotlin.ranges.RangesKt.coerceIn(jSONObjectFpPullVerifiedProfile.optLong("watchdogIntervalMs", com.shilapi.xcertplay.CarPlayHostActivity.CONTROLLER_CLOSE_TIMEOUT_MILLIS), 2000L, 15000L), kotlin.ranges.RangesKt.coerceIn(jSONObjectFpPullVerifiedProfile.optLong("frameStallThresholdMs", 4800L), com.shilapi.xcertplay.PlaybackPositionClock.MAX_OUTPUT_LATENCY_MILLIS, com.shilapi.xcertplay.CarPlayHostActivity.DIRECT_VIDEO_PARK_MILLIS), jSONObjectFpPullVerifiedProfile.optBoolean("swapFrontBackFacing", true));
    }
}
