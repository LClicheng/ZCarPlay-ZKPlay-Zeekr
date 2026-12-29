package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: VehicleTelemetryPluginManager.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/media/VehicleTelemetryPluginManager;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PROFILE_FORMAT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "testModeOverride", "Lcom/shilapi/xcertplay/media/VehicleTelemetryPluginManager$Mode;", "getTestModeOverride", "()Lcom/shilapi/xcertplay/media/VehicleTelemetryPluginManager$Mode;", "setTestModeOverride", "(Lcom/shilapi/xcertplay/media/VehicleTelemetryPluginManager$Mode;)V", "isBundled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "()Z", "storedPayloadFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "hasImportedPluginFile", "isInstalled", "validateProfile", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "loadVerifiedProfile", "Lorg/json/JSONObject;", "Mode", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VehicleTelemetryPluginManager {
    public static final com.shilapi.xcertplay.media.VehicleTelemetryPluginManager INSTANCE = new com.shilapi.xcertplay.media.VehicleTelemetryPluginManager();
    public static final java.lang.String PROFILE_FORMAT = "zcplay_vehicle_telemetry_v1";
    private static volatile com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.Mode testModeOverride;

    /* JADX INFO: compiled from: VehicleTelemetryPluginManager.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/media/VehicleTelemetryPluginManager$Mode;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "NONE", "BUNDLED", "EXTERNAL_PLUGIN", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Mode {
        NONE,
        BUNDLED,
        EXTERNAL_PLUGIN;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.Mode> getEntries() {
            return $ENTRIES;
        }
    }

    private VehicleTelemetryPluginManager() {
    }

    public final void fpAssignTestProfileOverride(com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.Mode mode) {
        testModeOverride = mode;
    }

    public final com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.Mode fpFetchTestProfileOverride() {
        return testModeOverride;
    }

    public final boolean fpVerifyBundled() {
        com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.Mode mode = testModeOverride;
        if (mode != null) {
            return mode == com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.Mode.BUNDLED;
        }
        return com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.getAllowBundledExtensions();
    }

    public final java.io.File fpStoredPayloadBlob(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return new java.io.File(com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.extDir$shared(context, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_VEHICLE_TELEMETRY), "payload.bin");
    }

    public final boolean fpHoldsImportedModBlob(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_VEHICLE_TELEMETRY);
    }

    public final boolean isInstalled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.Mode mode = testModeOverride;
        if (mode != null) {
            return mode != com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.Mode.NONE;
        }
        return com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_VEHICLE_TELEMETRY);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    public final boolean fpInspectProfile(byte[] bArr) {
        java.lang.Object obj;
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.VehicleTelemetryPluginManager vehicleTelemetryPluginManager = this;
            if (bArr.length >= 32 && bArr.length <= 524288) {
                org.json.JSONObject jSONObject = new org.json.JSONObject(new java.lang.String(bArr, kotlin.text.Charsets.UTF_8));
                if (kotlin.jvm.internal.Intrinsics.areEqual(jSONObject.optString("format"), PROFILE_FORMAT) && kotlin.jvm.internal.Intrinsics.areEqual(jSONObject.optString("id"), com.shilapi.xcertplay.media.HotUpdateExtensions.ID_VEHICLE_TELEMETRY)) {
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
            com.shilapi.xcertplay.media.VehicleTelemetryPluginManager vehicleTelemetryPluginManager = this;
            obj = kotlin.Result.constructor-impl(new org.json.JSONObject(kotlin.io.FilesKt.readText(fileFpStoredPayloadBlob, kotlin.text.Charsets.UTF_8)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (org.json.JSONObject) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }
}
