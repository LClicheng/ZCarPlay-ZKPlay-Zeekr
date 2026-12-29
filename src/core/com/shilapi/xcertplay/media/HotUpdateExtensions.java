package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: HotUpdateExtensions.kt */
@kotlin.Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006rstuvwB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\u0006\u0010\u0018\u001a\u00020\u0019J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0005J\u001a\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0005J\u0016\u0010#\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&J\u001e\u0010'\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010(\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0016\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0005J\u0016\u0010,\u001a\u00020-2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0005J\u0016\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0005J\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020\u0005002\u0006\u0010*\u001a\u00020\u0019J\u000e\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u0005J\u0016\u00104\u001a\u0002052\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0005JL\u00106\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-092\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020-\u0018\u000109J\u008c\u0001\u0010<\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u00052\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010>\u001a\u00020\u00142\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-092\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020-\u0018\u0001092\b\b\u0002\u0010@\u001a\u00020\u00052\b\b\u0002\u0010A\u001a\u00020\u00052\b\b\u0002\u0010B\u001a\u00020\u0005JL\u0010C\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-092\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020-\u0018\u000109J,\u0010D\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-09JP\u0010E\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\u00052\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-09H\u0002JF\u0010I\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0006\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u00020L2\b\u0010H\u001a\u0004\u0018\u00010\u00052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-09H\u0002J\u0010\u0010M\u001a\u00020\u001d2\u0006\u0010F\u001a\u00020\u0017H\u0002J\u0015\u0010N\u001a\u00020 2\u0006\u0010O\u001a\u00020\u0005H\u0000¢\u0006\u0002\bPJ^\u0010Q\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u00172\u0006\u0010K\u001a\u00020L2\b\u0010H\u001a\u0004\u0018\u00010\u00052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-092\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020-\u0018\u000109H\u0002JV\u0010R\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u00172\b\u0010T\u001a\u0004\u0018\u00010\u00052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-092\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020-\u0018\u000109H\u0002JF\u0010U\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0006\u0010V\u001a\u00020\u00172\u0006\u0010K\u001a\u00020L2\b\u0010H\u001a\u0004\u0018\u00010\u00052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-09H\u0002JZ\u0010W\u001a\u00020\"2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\u0006\u0010X\u001a\u00020\u00172\b\u0010Y\u001a\u0004\u0018\u00010\u00052\b\u0010Z\u001a\u0004\u0018\u00010\u00052\u0006\u0010K\u001a\u00020L2\b\u0010H\u001a\u0004\u0018\u00010\u00052\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020-09H\u0002J?\u0010[\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u00142\u0016\b\u0002\u0010:\u001a\u0010\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020-\u0018\u000109H\u0000¢\u0006\u0002\b]J\u0018\u0010^\u001a\u00020 2\u0006\u0010%\u001a\u00020&2\u0006\u0010_\u001a\u00020\u0014H\u0002J\u0018\u0010`\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0005H\u0002J\u0018\u0010a\u001a\n c*\u0004\u0018\u00010b0b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010d\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010e\u001a\u00020fH\u0002J\u0016\u0010g\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010e\u001a\u00020fJ\u000e\u0010h\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u0019J\u001d\u0010i\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010e\u001a\u00020fH\u0000¢\u0006\u0002\bjJ\u0016\u0010k\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010e\u001a\u00020fJ\u001a\u0010l\u001a\u0004\u0018\u00010m2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0005H\u0002JD\u0010n\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00052\b\u0010Y\u001a\u0004\u0018\u00010\u00052\u0006\u0010o\u001a\u00020\u00052\u0006\u0010p\u001a\u00020\u00142\u0006\u0010K\u001a\u00020L2\b\u0010H\u001a\u0004\u0018\u00010\u0005H\u0002J\u0018\u0010q\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006x²\u0006\n\u0010y\u001a\u00020zX\u008a\u0084\u0002"}, d2 = {"Lcom/shilapi/xcertplay/media/HotUpdateExtensions;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "ID_SPATIAL_AUDIO_DOLBY", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ID_MUSIC_SURROUND_UPMIX", "ID_STREAMING_MIRROR", "ID_VEHICLE_TELEMETRY", "ID_SECONDARY_CAST", "ID_CAR_DSP_EQ", "ID_AIRPLAY_CINEMA", "ID_PERFORMANCE_TEST", "ID_BLIND_SPOT_ASSIST", "ID_MEGAPHONE", "ID_AUTO", "RECORD_FILE", "STORE_PREFS", "KEY_USER_REMOVED_EXTS", "MAX_MANIFEST_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_PACKAGE_BYTES", "waitingRoot", "Ljava/io/File;", "app", "Landroid/content/Context;", "pendingIds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "discardPending", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", "pendingBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "retryPending", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$UpdateResult;", "previewLocal", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$LocalPreview;", "input", "Ljava/io/InputStream;", "installPreviewed", "preview", "isUserRemoved", "context", "extId", "markUserRemoved", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clearUserRemoved", "legacyV2PayloadExtensionIds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isValidHotUpdateUrl", "value", "currentProcessAbi", "status", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$ExtensionStatus;", "importFromUrl", "url", "report", "Lkotlin/Function1;", "onProgress", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$ImportProgress;", "importFromUrlWithLicense", "expectedPackageSha256", "expiresAtEpochMs", "recordSourceUrl", "activationPolicy", "boundAppVersion", "transportSeedHex", "importFromStream", "remove", "installEncryptedZkModFile", "file", "expectedRawSha256", "sourceUrl", "installRawZkModBytes", "rawZkMod", "sourceType", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$SourceType;", "isZkModZip", "hexToBytes", "hex", "hexToBytes$shared", "installDownloadedOrLocalFile", "installJsonManifest", "manifestFile", "manifestUrl", "installZipPackage", "zipFile", "installBinaryFile", "binaryFile", "version", "expectedSha256", "downloadHttpsFile", "maxBytes", "downloadHttpsFile$shared", "readBounded", "limit", "recordFile", "resumePrefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "restoreTag", "tk", "Lcom/shilapi/xcertplay/media/ExtensionStoreClient$DownloadTicket;", "recordRestored", "finishRestore", "checkpointMatches", "checkpointMatches$shared", "restoredEarlier", "readRecord", "Lorg/json/JSONObject;", "writeRecord", "sha256", "bytes", "clearRecord", "SourceType", "ExtensionStatus", "ImportProgress", "UpdateResult", "LocalPreview", "DownloadError", "shared", "receipt", "Lcom/shilapi/xcertplay/media/ExtensionDeviceBinding$PolicySnapshot;"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotUpdateExtensions {
    public static final java.lang.String ID_AIRPLAY_CINEMA = "airplay_cinema";
    public static final java.lang.String ID_AUTO = "";
    public static final java.lang.String ID_BLIND_SPOT_ASSIST = "blind_spot_assist";
    public static final java.lang.String ID_CAR_DSP_EQ = "car_dsp_eq";
    public static final java.lang.String ID_MEGAPHONE = "megaphone";
    public static final java.lang.String ID_MUSIC_SURROUND_UPMIX = "music_surround_upmix";
    public static final java.lang.String ID_PERFORMANCE_TEST = "performance_test";
    public static final java.lang.String ID_SECONDARY_CAST = "secondary_cast";
    public static final java.lang.String ID_SPATIAL_AUDIO_DOLBY = "spatial_audio_dolby";
    public static final java.lang.String ID_STREAMING_MIRROR = "streaming_mirror";
    public static final java.lang.String ID_VEHICLE_TELEMETRY = "vehicle_telemetry_gps";
    public static final com.shilapi.xcertplay.media.HotUpdateExtensions INSTANCE = new com.shilapi.xcertplay.media.HotUpdateExtensions();
    private static final java.lang.String KEY_USER_REMOVED_EXTS = "user_removed_extension_ids";
    private static final long MAX_MANIFEST_BYTES = 131072;
    private static final long MAX_PACKAGE_BYTES = 25165824;
    private static final java.lang.String RECORD_FILE = "record.json";
    private static final java.lang.String STORE_PREFS = "zcplay_ext_store";

    /* JADX INFO: compiled from: HotUpdateExtensions.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/media/HotUpdateExtensions$SourceType;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "LOCAL_FILE", "REMOTE_URL", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum SourceType {
        LOCAL_FILE,
        REMOTE_URL;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType> getEntries() {
            return $ENTRIES;
        }
    }

    public final java.io.File downloadHttpsFile$shared(android.content.Context app, java.lang.String url, long maxBytes, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress, kotlin.Unit> onProgress) throws java.io.IOException {
        throw new java.io.IOException("offline");
    }

    private HotUpdateExtensions() {
    }

    /* JADX INFO: compiled from: HotUpdateExtensions.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J}\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00061"}, d2 = {"Lcom/shilapi/xcertplay/media/HotUpdateExtensions$ExtensionStatus;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "installed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bundled", "deviceBound", "version", "sha256Prefix", "sourceUrl", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expiresAtEpochMs", "activationPolicy", "boundAppVersion", "<init>", "(Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getInstalled", "()Z", "getBundled", "getDeviceBound", "getVersion", "getSha256Prefix", "getSourceUrl", "getBytes", "()J", "getExpiresAtEpochMs", "getActivationPolicy", "getBoundAppVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ExtensionStatus {
        private final java.lang.String activationPolicy;
        private final java.lang.String boundAppVersion;
        private final boolean bundled;
        private final long bytes;
        private final boolean deviceBound;
        private final long expiresAtEpochMs;
        private final java.lang.String id;
        private final boolean installed;
        private final java.lang.String sha256Prefix;
        private final java.lang.String sourceUrl;
        private final java.lang.String version;

        public static /* synthetic */ com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus copy$default(com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus extensionStatus, java.lang.String str, boolean z, boolean z2, boolean z3, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j, long j2, java.lang.String str5, java.lang.String str6, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = extensionStatus.id;
            }
            return extensionStatus.copy(str, (i & 2) != 0 ? extensionStatus.installed : z, (i & 4) != 0 ? extensionStatus.bundled : z2, (i & 8) != 0 ? extensionStatus.deviceBound : z3, (i & 16) != 0 ? extensionStatus.version : str2, (i & 32) != 0 ? extensionStatus.sha256Prefix : str3, (i & 64) != 0 ? extensionStatus.sourceUrl : str4, (i & 128) != 0 ? extensionStatus.bytes : j, (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? extensionStatus.expiresAtEpochMs : j2, (i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? extensionStatus.activationPolicy : str5, (i & 1024) != 0 ? extensionStatus.boundAppVersion : str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final java.lang.String getActivationPolicy() {
            return this.activationPolicy;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final java.lang.String getBoundAppVersion() {
            return this.boundAppVersion;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getInstalled() {
            return this.installed;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getBundled() {
            return this.bundled;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getDeviceBound() {
            return this.deviceBound;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final java.lang.String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.String getSha256Prefix() {
            return this.sha256Prefix;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final java.lang.String getSourceUrl() {
            return this.sourceUrl;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getBytes() {
            return this.bytes;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final long getExpiresAtEpochMs() {
            return this.expiresAtEpochMs;
        }

        public final com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus copy(java.lang.String id, boolean installed, boolean bundled, boolean deviceBound, java.lang.String version, java.lang.String sha256Prefix, java.lang.String sourceUrl, long bytes, long expiresAtEpochMs, java.lang.String activationPolicy, java.lang.String boundAppVersion) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activationPolicy, "activationPolicy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(boundAppVersion, "boundAppVersion");
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus(id, installed, bundled, deviceBound, version, sha256Prefix, sourceUrl, bytes, expiresAtEpochMs, activationPolicy, boundAppVersion);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus)) {
                return false;
            }
            com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus extensionStatus = (com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.id, extensionStatus.id) && this.installed == extensionStatus.installed && this.bundled == extensionStatus.bundled && this.deviceBound == extensionStatus.deviceBound && kotlin.jvm.internal.Intrinsics.areEqual(this.version, extensionStatus.version) && kotlin.jvm.internal.Intrinsics.areEqual(this.sha256Prefix, extensionStatus.sha256Prefix) && kotlin.jvm.internal.Intrinsics.areEqual(this.sourceUrl, extensionStatus.sourceUrl) && this.bytes == extensionStatus.bytes && this.expiresAtEpochMs == extensionStatus.expiresAtEpochMs && kotlin.jvm.internal.Intrinsics.areEqual(this.activationPolicy, extensionStatus.activationPolicy) && kotlin.jvm.internal.Intrinsics.areEqual(this.boundAppVersion, extensionStatus.boundAppVersion);
        }

        public int hashCode() {
            int iHashCode = ((((((this.id.hashCode() * 31) + java.lang.Boolean.hashCode(this.installed)) * 31) + java.lang.Boolean.hashCode(this.bundled)) * 31) + java.lang.Boolean.hashCode(this.deviceBound)) * 31;
            java.lang.String str = this.version;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            java.lang.String str2 = this.sha256Prefix;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            java.lang.String str3 = this.sourceUrl;
            return ((((((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + java.lang.Long.hashCode(this.bytes)) * 31) + java.lang.Long.hashCode(this.expiresAtEpochMs)) * 31) + this.activationPolicy.hashCode()) * 31) + this.boundAppVersion.hashCode();
        }

        public java.lang.String toString() {
            return "ExtensionStatus(id=" + this.id + ", installed=" + this.installed + ", bundled=" + this.bundled + ", deviceBound=" + this.deviceBound + ", version=" + this.version + ", sha256Prefix=" + this.sha256Prefix + ", sourceUrl=" + this.sourceUrl + ", bytes=" + this.bytes + ", expiresAtEpochMs=" + this.expiresAtEpochMs + ", activationPolicy=" + this.activationPolicy + ", boundAppVersion=" + this.boundAppVersion + ")";
        }

        public ExtensionStatus(java.lang.String str, boolean z, boolean z2, boolean z3, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j, long j2, java.lang.String str5, java.lang.String str6) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "activationPolicy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "boundAppVersion");
            this.id = str;
            this.installed = z;
            this.bundled = z2;
            this.deviceBound = z3;
            this.version = str2;
            this.sha256Prefix = str3;
            this.sourceUrl = str4;
            this.bytes = j;
            this.expiresAtEpochMs = j2;
            this.activationPolicy = str5;
            this.boundAppVersion = str6;
        }

        public final java.lang.String getId() {
            return this.id;
        }

        public final boolean getInstalled() {
            return this.installed;
        }

        public final boolean fpFetchBundled() {
            return this.bundled;
        }

        public final boolean fpFetchNodeBound() {
            return this.deviceBound;
        }

        public final java.lang.String getVersion() {
            return this.version;
        }

        public final java.lang.String fpFetchSha256Prefix() {
            return this.sha256Prefix;
        }

        public final java.lang.String fpFetchOriginUri() {
            return this.sourceUrl;
        }

        public final long getBytes() {
            return this.bytes;
        }

        public final long fpFetchExpiresAtEpochMs() {
            return this.expiresAtEpochMs;
        }

        public /* synthetic */ ExtensionStatus(java.lang.String str, boolean z, boolean z2, boolean z3, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j, long j2, java.lang.String str5, java.lang.String str6, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, z2, z3, str2, str3, str4, j, (i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? 0L : j2, (i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_STANDARD : str5, (i & 1024) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str6);
        }

        public final java.lang.String fpFetchActivationPolicy() {
            return this.activationPolicy;
        }

        public final java.lang.String fpFetchBoundClientRev() {
            return this.boundAppVersion;
        }
    }

    /* JADX INFO: compiled from: HotUpdateExtensions.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/media/HotUpdateExtensions$ImportProgress;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "percent", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stage", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "downloadedBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "totalBytes", "<init>", "(ILjava/lang/String;JJ)V", "getPercent", "()I", "getStage", "()Ljava/lang/String;", "getDownloadedBytes", "()J", "getTotalBytes", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ImportProgress {
        private final long downloadedBytes;
        private final int percent;
        private final java.lang.String stage;
        private final long totalBytes;

        public static /* synthetic */ com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress copy$default(com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress importProgress, int i, java.lang.String str, long j, long j2, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = importProgress.percent;
            }
            if ((i2 & 2) != 0) {
                str = importProgress.stage;
            }
            if ((i2 & 4) != 0) {
                j = importProgress.downloadedBytes;
            }
            if ((i2 & 8) != 0) {
                j2 = importProgress.totalBytes;
            }
            long j3 = j2;
            return importProgress.copy(i, str, j, j3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPercent() {
            return this.percent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getStage() {
            return this.stage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDownloadedBytes() {
            return this.downloadedBytes;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress copy(int percent, java.lang.String stage, long downloadedBytes, long totalBytes) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stage, "stage");
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(percent, stage, downloadedBytes, totalBytes);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress)) {
                return false;
            }
            com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress importProgress = (com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress) other;
            return this.percent == importProgress.percent && kotlin.jvm.internal.Intrinsics.areEqual(this.stage, importProgress.stage) && this.downloadedBytes == importProgress.downloadedBytes && this.totalBytes == importProgress.totalBytes;
        }

        public int hashCode() {
            return (((((java.lang.Integer.hashCode(this.percent) * 31) + this.stage.hashCode()) * 31) + java.lang.Long.hashCode(this.downloadedBytes)) * 31) + java.lang.Long.hashCode(this.totalBytes);
        }

        public java.lang.String toString() {
            return "ImportProgress(percent=" + this.percent + ", stage=" + this.stage + ", downloadedBytes=" + this.downloadedBytes + ", totalBytes=" + this.totalBytes + ")";
        }

        public ImportProgress(int i, java.lang.String str, long j, long j2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "stage");
            this.percent = i;
            this.stage = str;
            this.downloadedBytes = j;
            this.totalBytes = j2;
        }

        public /* synthetic */ ImportProgress(int i, java.lang.String str, long j, long j2, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, (i2 & 4) != 0 ? 0L : j, (i2 & 8) != 0 ? -1L : j2);
        }

        public final int getPercent() {
            return this.percent;
        }

        public final java.lang.String getStage() {
            return this.stage;
        }

        public final long fpFetchDownloadedBytes() {
            return this.downloadedBytes;
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }
    }

    /* JADX INFO: compiled from: HotUpdateExtensions.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/media/HotUpdateExtensions$UpdateResult;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Success", "Error", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$UpdateResult$Error;", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$UpdateResult$Success;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UpdateResult {
        public /* synthetic */ UpdateResult(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UpdateResult() {
        }

        /* JADX INFO: compiled from: HotUpdateExtensions.kt */
        @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/media/HotUpdateExtensions$UpdateResult$Success;", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$UpdateResult;", "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "version", "sha256Prefix", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "restartRequired", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "getId", "()Ljava/lang/String;", "getVersion", "getSha256Prefix", "getBytes", "()J", "getRestartRequired", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Success extends com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult {
            private final long bytes;
            private final java.lang.String id;
            private final boolean restartRequired;
            private final java.lang.String sha256Prefix;
            private final java.lang.String version;

            public static /* synthetic */ com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success copy$default(com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success success, java.lang.String str, java.lang.String str2, java.lang.String str3, long j, boolean z, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = success.id;
                }
                if ((i & 2) != 0) {
                    str2 = success.version;
                }
                if ((i & 4) != 0) {
                    str3 = success.sha256Prefix;
                }
                if ((i & 8) != 0) {
                    j = success.bytes;
                }
                if ((i & 16) != 0) {
                    z = success.restartRequired;
                }
                boolean z2 = z;
                java.lang.String str4 = str3;
                return success.copy(str, str2, str4, j, z2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getId() {
                return this.id;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final java.lang.String getVersion() {
                return this.version;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final java.lang.String getSha256Prefix() {
                return this.sha256Prefix;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final long getBytes() {
                return this.bytes;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getRestartRequired() {
                return this.restartRequired;
            }

            public final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success copy(java.lang.String id, java.lang.String version, java.lang.String sha256Prefix, long bytes, boolean restartRequired) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sha256Prefix, "sha256Prefix");
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success(id, version, sha256Prefix, bytes, restartRequired);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success)) {
                    return false;
                }
                com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success success = (com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) other;
                return kotlin.jvm.internal.Intrinsics.areEqual(this.id, success.id) && kotlin.jvm.internal.Intrinsics.areEqual(this.version, success.version) && kotlin.jvm.internal.Intrinsics.areEqual(this.sha256Prefix, success.sha256Prefix) && this.bytes == success.bytes && this.restartRequired == success.restartRequired;
            }

            public int hashCode() {
                int iHashCode = this.id.hashCode() * 31;
                java.lang.String str = this.version;
                return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.sha256Prefix.hashCode()) * 31) + java.lang.Long.hashCode(this.bytes)) * 31) + java.lang.Boolean.hashCode(this.restartRequired);
            }

            public java.lang.String toString() {
                return "Success(id=" + this.id + ", version=" + this.version + ", sha256Prefix=" + this.sha256Prefix + ", bytes=" + this.bytes + ", restartRequired=" + this.restartRequired + ")";
            }

            public final java.lang.String getId() {
                return this.id;
            }

            public final java.lang.String getVersion() {
                return this.version;
            }

            public final java.lang.String fpFetchSha256Prefix() {
                return this.sha256Prefix;
            }

            public final long getBytes() {
                return this.bytes;
            }

            public final boolean fpFetchRestartRequired() {
                return this.restartRequired;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(java.lang.String str, java.lang.String str2, java.lang.String str3, long j, boolean z) {
                super(null);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "sha256Prefix");
                this.id = str;
                this.version = str2;
                this.sha256Prefix = str3;
                this.bytes = j;
                this.restartRequired = z;
            }
        }

        /* JADX INFO: compiled from: HotUpdateExtensions.kt */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/media/HotUpdateExtensions$UpdateResult$Error;", "Lcom/shilapi/xcertplay/media/HotUpdateExtensions$UpdateResult;", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult {
            private final java.lang.String reason;

            public static /* synthetic */ com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error copy$default(com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error error, java.lang.String str, int i, java.lang.Object obj) {
                if ((i & 1) != 0) {
                    str = error.reason;
                }
                return error.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final java.lang.String getReason() {
                return this.reason;
            }

            public final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error copy(java.lang.String reason) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reason, "reason");
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(reason);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error) && kotlin.jvm.internal.Intrinsics.areEqual(this.reason, ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error) other).reason);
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

    private final java.io.File fpOpWaitingRoot(android.content.Context context) {
        return new java.io.File(context.getNoBackupFilesDir(), "extension-waiting-for-license");
    }

    public final java.util.List<java.lang.String> fpQueuedIds(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        return kotlin.collections.CollectionsKt.sorted(com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.listSealedExtensionIds(fpOpWaitingRoot(context)));
    }

    public final boolean fpDiscardQueued(android.content.Context context, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        return com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.removeVaultEntry(fpOpWaitingRoot(context), str);
    }

    private final byte[] fpQueuedBytes(android.content.Context context, java.lang.String str) {
        com.zcplay.plugin.sdk.EncryptedExtensionVault encryptedExtensionVault = com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE;
        java.io.File fileFpOpWaitingRoot = fpOpWaitingRoot(context);
        java.lang.String packageName = context.getPackageName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return com.zcplay.plugin.sdk.EncryptedExtensionVault.openFromVault$default(encryptedExtensionVault, fileFpOpWaitingRoot, packageName, str, com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context), (com.zcplay.plugin.sdk.EncryptedExtensionVault.VaultKeyProvider) null, 16, (java.lang.Object) null);
    }

    public final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpReattemptQueued(android.content.Context context, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        byte[] bArrFpQueuedBytes = fpQueuedBytes(context, str);
        return bArrFpQueuedBytes == null ? new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("pending-file-unavailable") : fpDeployPlainZkModBytes(context, str, bArrFpQueuedBytes, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType.LOCAL_FILE, null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.HotUpdateExtensions$$ExternalSyntheticLambda4
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.media.HotUpdateExtensions.retryPending$lambda$0((java.lang.String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit retryPending$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: HotUpdateExtensions.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0015\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Jy\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0013\u0010*\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u000fHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006."}, d2 = {"Lcom/shilapi/xcertplay/media/HotUpdateExtensions$LocalPreview;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "name", "nameEn", "version", "free", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "self", "authorized", "digest", "module", "dependencies", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getId", "()Ljava/lang/String;", "getName", "getNameEn", "getVersion", "getFree", "()Z", "getSelf", "getAuthorized", "getDigest", "getModule", "getDependencies", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LocalPreview {
        private final boolean authorized;
        private final java.util.Map<java.lang.String, java.lang.Integer> dependencies;
        private final java.lang.String digest;
        private final boolean free;
        private final java.lang.String id;
        private final java.lang.String module;
        private final java.lang.String name;
        private final java.lang.String nameEn;
        private final boolean self;
        private final java.lang.String version;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview copy$default(com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview localPreview, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, boolean z, boolean z2, boolean z3, java.lang.String str5, java.lang.String str6, java.util.Map map, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = localPreview.id;
            }
            if ((i & 2) != 0) {
                str2 = localPreview.name;
            }
            if ((i & 4) != 0) {
                str3 = localPreview.nameEn;
            }
            if ((i & 8) != 0) {
                str4 = localPreview.version;
            }
            if ((i & 16) != 0) {
                z = localPreview.free;
            }
            if ((i & 32) != 0) {
                z2 = localPreview.self;
            }
            if ((i & 64) != 0) {
                z3 = localPreview.authorized;
            }
            if ((i & 128) != 0) {
                str5 = localPreview.digest;
            }
            if ((i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
                str6 = localPreview.module;
            }
            if ((i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0) {
                map = localPreview.dependencies;
            }
            java.lang.String str7 = str6;
            java.util.Map map2 = map;
            boolean z4 = z3;
            java.lang.String str8 = str5;
            boolean z5 = z;
            boolean z6 = z2;
            return localPreview.copy(str, str2, str3, str4, z5, z6, z4, str8, str7, map2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getId() {
            return this.id;
        }

        public final java.util.Map<java.lang.String, java.lang.Integer> component10() {
            return this.dependencies;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getNameEn() {
            return this.nameEn;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final java.lang.String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getFree() {
            return this.free;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getSelf() {
            return this.self;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getAuthorized() {
            return this.authorized;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final java.lang.String getDigest() {
            return this.digest;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final java.lang.String getModule() {
            return this.module;
        }

        public final com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview copy(java.lang.String id, java.lang.String name, java.lang.String nameEn, java.lang.String version, boolean free, boolean self, boolean authorized, java.lang.String digest, java.lang.String module, java.util.Map<java.lang.String, java.lang.Integer> dependencies) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nameEn, "nameEn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(digest, "digest");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(module, "module");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dependencies, "dependencies");
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview(id, name, nameEn, version, free, self, authorized, digest, module, dependencies);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview)) {
                return false;
            }
            com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview localPreview = (com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.id, localPreview.id) && kotlin.jvm.internal.Intrinsics.areEqual(this.name, localPreview.name) && kotlin.jvm.internal.Intrinsics.areEqual(this.nameEn, localPreview.nameEn) && kotlin.jvm.internal.Intrinsics.areEqual(this.version, localPreview.version) && this.free == localPreview.free && this.self == localPreview.self && this.authorized == localPreview.authorized && kotlin.jvm.internal.Intrinsics.areEqual(this.digest, localPreview.digest) && kotlin.jvm.internal.Intrinsics.areEqual(this.module, localPreview.module) && kotlin.jvm.internal.Intrinsics.areEqual(this.dependencies, localPreview.dependencies);
        }

        public int hashCode() {
            return (((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.nameEn.hashCode()) * 31) + this.version.hashCode()) * 31) + java.lang.Boolean.hashCode(this.free)) * 31) + java.lang.Boolean.hashCode(this.self)) * 31) + java.lang.Boolean.hashCode(this.authorized)) * 31) + this.digest.hashCode()) * 31) + this.module.hashCode()) * 31) + this.dependencies.hashCode();
        }

        public java.lang.String toString() {
            return "LocalPreview(id=" + this.id + ", name=" + this.name + ", nameEn=" + this.nameEn + ", version=" + this.version + ", free=" + this.free + ", self=" + this.self + ", authorized=" + this.authorized + ", digest=" + this.digest + ", module=" + this.module + ", dependencies=" + this.dependencies + ")";
        }

        public LocalPreview(java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, boolean z, boolean z2, boolean z3, java.lang.String str5, java.lang.String str6, java.util.Map<java.lang.String, java.lang.Integer> map) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "name");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "nameEn");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "version");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "digest");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "module");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(map, "dependencies");
            this.id = str;
            this.name = str2;
            this.nameEn = str3;
            this.version = str4;
            this.free = z;
            this.self = z2;
            this.authorized = z3;
            this.digest = str5;
            this.module = str6;
            this.dependencies = map;
        }

        public final java.lang.String getId() {
            return this.id;
        }

        public final java.lang.String getName() {
            return this.name;
        }

        public final java.lang.String getNameEn() {
            return this.nameEn;
        }

        public final java.lang.String getVersion() {
            return this.version;
        }

        public final boolean getAuthorized() {
            return this.authorized;
        }

        public final java.lang.String getDigest() {
            return this.digest;
        }

        public final boolean getFree() {
            return this.free;
        }

        public final boolean getSelf() {
            return this.self;
        }

        public final java.util.Map<java.lang.String, java.lang.Integer> getDependencies() {
            return this.dependencies;
        }

        public final java.lang.String getModule() {
            return this.module;
        }
    }

    public final com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview fpPreviewNative(android.content.Context context, java.io.InputStream inputStream) throws com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError, java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputStream, "input");
        byte[] bArrFpScanBounded = fpScanBounded(inputStream, MAX_PACKAGE_BYTES);
        com.shilapi.xcertplay.media.ExtensionExecutionAccess.INSTANCE.bind();
        com.zcplay.shell.runtime.ExtensionImportInfo extensionImportInfoInspectExtension = com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.inspectExtension(context, bArrFpScanBounded);
        return new com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview(extensionImportInfoInspectExtension.getId(), extensionImportInfoInspectExtension.getName(), extensionImportInfoInspectExtension.getNameEn(), extensionImportInfoInspectExtension.getVersion(), extensionImportInfoInspectExtension.getFree(), extensionImportInfoInspectExtension.getSelf(), extensionImportInfoInspectExtension.getAuthorized(), com.zcplay.shell.runtime.ZkModSignatureVerifier.Companion.sha256Hex(bArrFpScanBounded), extensionImportInfoInspectExtension.getModule(), extensionImportInfoInspectExtension.getDependencies());
    }

    public final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpDeployPreviewed(android.content.Context context, com.shilapi.xcertplay.media.HotUpdateExtensions.LocalPreview localPreview, java.io.InputStream inputStream) throws com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError, java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(localPreview, "preview");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputStream, "input");
        byte[] bArrFpScanBounded = fpScanBounded(inputStream, MAX_PACKAGE_BYTES);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.zcplay.shell.runtime.ZkModSignatureVerifier.Companion.sha256Hex(bArrFpScanBounded), localPreview.getDigest())) {
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("file-changed");
        }
        return fpDeployPlainZkModBytes(context, localPreview.getId(), bArrFpScanBounded, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType.LOCAL_FILE, null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.HotUpdateExtensions$$ExternalSyntheticLambda6
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.media.HotUpdateExtensions.installPreviewed$lambda$1((java.lang.String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit installPreviewed$lambda$1(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final boolean fpVerifyOwnerRemoved(android.content.Context context, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extId");
        java.lang.String string = kotlin.text.StringsKt.trim(str).toString();
        if (string.length() == 0) {
            return false;
        }
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        java.util.Set<java.lang.String> stringSet = context.getSharedPreferences(STORE_PREFS, 0).getStringSet(KEY_USER_REMOVED_EXTS, kotlin.collections.SetsKt.emptySet());
        return stringSet != null && stringSet.contains(string);
    }

    public final void fpFlagOwnerRemoved(android.content.Context context, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extId");
        java.lang.String string = kotlin.text.StringsKt.trim(str).toString();
        if (string.length() == 0) {
            return;
        }
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(STORE_PREFS, 0);
        java.util.Set<java.lang.String> stringSet = sharedPreferences.getStringSet(KEY_USER_REMOVED_EXTS, kotlin.collections.SetsKt.emptySet());
        if (stringSet == null) {
            stringSet = kotlin.collections.SetsKt.emptySet();
        }
        java.util.HashSet hashSet = new java.util.HashSet(stringSet);
        hashSet.add(string);
        sharedPreferences.edit().putStringSet(KEY_USER_REMOVED_EXTS, hashSet).apply();
    }

    public final void fpPurgeOwnerRemoved(android.content.Context context, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extId");
        java.lang.String string = kotlin.text.StringsKt.trim(str).toString();
        if (string.length() == 0) {
            return;
        }
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        android.content.SharedPreferences sharedPreferences = context.getSharedPreferences(STORE_PREFS, 0);
        java.util.Set<java.lang.String> stringSet = sharedPreferences.getStringSet(KEY_USER_REMOVED_EXTS, null);
        if (stringSet != null && stringSet.contains(string)) {
            java.util.HashSet hashSet = new java.util.HashSet(stringSet);
            hashSet.remove(string);
            sharedPreferences.edit().putStringSet(KEY_USER_REMOVED_EXTS, hashSet).apply();
        }
    }

    public final java.util.Set<java.lang.String> fpLegacyV2PayloadAddonIds(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet();
        if (com.shilapi.xcertplay.media.ApacPluginManager.INSTANCE.fpStoredModBlob(context).isFile()) {
            linkedHashSet.add(ID_SPATIAL_AUDIO_DOLBY);
        }
        for (java.lang.String str : kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{ID_MUSIC_SURROUND_UPMIX, ID_STREAMING_MIRROR, ID_VEHICLE_TELEMETRY})) {
            if (new java.io.File(com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.extDir$shared(context, str), "payload.bin").isFile()) {
                linkedHashSet.add(str);
            }
        }
        return linkedHashSet;
    }

    public final boolean fpVerifyOkHotPatchUri(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "value");
        return com.shilapi.xcertplay.media.ApacPluginManager.INSTANCE.fpVerifyPeerModUri(str);
    }

    public final java.lang.String fpActiveProcessAbi() {
        java.lang.Object obj;
        java.lang.Object obj2;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = this;
            java.lang.String[] strArr = android.os.Build.SUPPORTED_ABIS;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strArr, "SUPPORTED_ABIS");
            obj = kotlin.Result.constructor-impl(kotlin.collections.ArraysKt.toList(strArr));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        java.util.List list = (java.util.List) obj;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions2 = this;
            obj2 = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(android.os.Process.is64Bit()));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj2)) {
            obj2 = true;
        }
        boolean zBooleanValue = ((java.lang.Boolean) obj2).booleanValue();
        if (zBooleanValue && list.contains("arm64-v8a")) {
            return "arm64-v8a";
        }
        if (!zBooleanValue && list.contains("armeabi-v7a")) {
            return "armeabi-v7a";
        }
        if (list.isEmpty()) {
            return "arm64-v8a";
        }
        java.lang.Object objFirst = kotlin.collections.CollectionsKt.first(list);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
        return (java.lang.String) objFirst;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:180:0x0295  */
    /* JADX WARN: Code duplicated, block: B:189:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:244:0x0366  */
    /* JADX WARN: Code duplicated, block: B:253:0x037e  */
    /* JADX WARN: Code duplicated, block: B:317:0x045b A[PHI: r9
      0x045b: PHI (r9v7 java.lang.String) = (r9v1 java.lang.String), (r9v9 java.lang.String) binds: [B:323:0x046e, B:315:0x0458] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:318:0x045d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:61:0x0103  */
    public final com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus status(android.content.Context context, final java.lang.String extId) {
        java.lang.Object next;
        java.lang.String str;
        java.lang.String strOptString;
        java.lang.String strTake;
        java.lang.String strOptString2;
        long length;
        long jFpFetchExpiry;
        java.lang.String strOptString3;
        boolean z;
        java.lang.String strOptString4;
        java.lang.String str2;
        java.lang.String strTake2;
        boolean z2;
        java.lang.String str3;
        long length2;
        java.lang.String strOptString5;
        java.lang.String strOptString6;
        boolean z3;
        java.lang.String strOptString7;
        java.lang.String str4;
        java.lang.String strTake3;
        boolean z4;
        java.lang.String str5;
        long length3;
        java.lang.String strOptString8;
        java.lang.String strOptString9;
        boolean z5;
        java.lang.String strOptString10;
        java.lang.String str6;
        java.lang.String strTake4;
        java.io.File file;
        java.lang.String str7;
        long length4;
        java.lang.String strOptString11;
        java.lang.String strOptString12;
        boolean z6;
        java.lang.String strOptString13;
        java.lang.String str8;
        java.lang.String strTake5;
        java.io.File file2;
        java.lang.String str9;
        long length5;
        java.lang.String strOptString14;
        java.lang.String strOptString15;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extId, "extId");
        final android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        kotlin.Lazy lazy = kotlin.LazyKt.lazy(kotlin.LazyThreadSafetyMode.NONE, new kotlin.jvm.functions.Function0() { // from class: com.shilapi.xcertplay.media.HotUpdateExtensions$$ExternalSyntheticLambda5
            public final java.lang.Object invoke() {
                return com.shilapi.xcertplay.media.HotUpdateExtensions.status$lambda$4(applicationContext, extId);
            }
        });
        java.util.Iterator it = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.loadedPlugins().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.zcplay.plugin.sdk.PluginMeta) next).getExtensionId(), extId));
        com.zcplay.plugin.sdk.PluginMeta pluginMeta = (com.zcplay.plugin.sdk.PluginMeta) next;
        java.io.File fileVaultFile = com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.vaultFile(com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.vaultRootDir(applicationContext), extId);
        if (com.shilapi.xcertplay.media.TrialAccess.INSTANCE.fpOpManaged(extId) && !fileVaultFile.exists() && !com.shilapi.xcertplay.media.TrialAccess.INSTANCE.fpVerifySelf(extId)) {
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus(extId, pluginMeta != null, false, false, pluginMeta != null ? pluginMeta.getVersion() : null, null, null, 0L, 0L, null, null, 1792, null);
        }
        boolean z7 = fileVaultFile.isFile() && fileVaultFile.length() > 34;
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(extId, ID_SPATIAL_AUDIO_DOLBY);
        java.lang.String version = ID_AUTO;
        java.lang.String policy = com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_STANDARD;
        if (zAreEqual) {
            boolean zFpVerifyBundled = com.shilapi.xcertplay.media.ApacPluginManager.INSTANCE.fpVerifyBundled();
            java.io.File fileFpStoredModBlob = com.shilapi.xcertplay.media.ApacPluginManager.INSTANCE.fpStoredModBlob(applicationContext);
            boolean zFpHoldsImportedModBlob = com.shilapi.xcertplay.media.ApacPluginManager.INSTANCE.fpHoldsImportedModBlob(applicationContext);
            if (zFpVerifyBundled) {
                z6 = z7;
            } else {
                z6 = zFpHoldsImportedModBlob || z7;
            }
            org.json.JSONObject jSONObjectFpScanCapture = fpScanCapture(applicationContext, extId);
            boolean z8 = zFpVerifyBundled || z6;
            if (!z6 && !zFpVerifyBundled) {
                str8 = null;
            } else if (pluginMeta != 0 && (strOptString13 = pluginMeta.getVersion()) != null) {
                if (kotlin.text.StringsKt.isBlank(strOptString13)) {
                    strOptString13 = null;
                }
                if (strOptString13 == null) {
                    if (jSONObjectFpScanCapture != null) {
                    }
                    str8 = null;
                }
                str8 = strOptString13;
            } else if (jSONObjectFpScanCapture != null || (strOptString13 = jSONObjectFpScanCapture.optString("version")) == null || strOptString13.length() <= 0) {
                str8 = null;
            } else {
                str8 = strOptString13;
            }
            if (!z6 || jSONObjectFpScanCapture == null || (strOptString15 = jSONObjectFpScanCapture.optString("sha256")) == null || (strTake5 = kotlin.text.StringsKt.take(strOptString15, 12)) == null || strTake5.length() <= 0) {
                strTake5 = null;
            }
            if (jSONObjectFpScanCapture == null || (strOptString14 = jSONObjectFpScanCapture.optString("sourceUrl")) == null || strOptString14.length() <= 0) {
                file2 = fileFpStoredModBlob;
                str9 = null;
            } else {
                str9 = strOptString14;
                file2 = fileFpStoredModBlob;
            }
            if (z6) {
                length5 = z7 ? fileVaultFile.length() : file2.length();
            } else {
                length5 = 0;
            }
            jFpFetchExpiry = z6 ? status$lambda$5(lazy).fpFetchExpiry() : 0L;
            if (z6) {
                policy = status$lambda$5(lazy).getPolicy();
            }
            if (z6) {
                version = status$lambda$5(lazy).getVersion();
            }
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus(extId, z8, zFpVerifyBundled, z6, str8, strTake5, str9, length5, jFpFetchExpiry, policy, version);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(extId, ID_MUSIC_SURROUND_UPMIX)) {
            boolean zFpVerifyBundled2 = com.shilapi.xcertplay.media.SurroundUpmixPluginManager.INSTANCE.fpVerifyBundled();
            java.io.File fileFpStoredPayloadBlob = com.shilapi.xcertplay.media.SurroundUpmixPluginManager.INSTANCE.fpStoredPayloadBlob(applicationContext);
            boolean zFpHoldsImportedModBlob2 = com.shilapi.xcertplay.media.SurroundUpmixPluginManager.INSTANCE.fpHoldsImportedModBlob(applicationContext);
            if (zFpVerifyBundled2) {
                z5 = z7;
            } else {
                z5 = zFpHoldsImportedModBlob2 || z7;
            }
            org.json.JSONObject jSONObjectFpScanCapture2 = fpScanCapture(applicationContext, extId);
            boolean z9 = zFpVerifyBundled2 || z5;
            if (!z5 && zFpVerifyBundled2 == 0) {
                str6 = null;
            } else if (pluginMeta != null && (strOptString10 = pluginMeta.getVersion()) != null) {
                if (kotlin.text.StringsKt.isBlank(strOptString10)) {
                    strOptString10 = null;
                }
                if (strOptString10 == null) {
                    if (jSONObjectFpScanCapture2 != null) {
                    }
                    str6 = null;
                }
                str6 = strOptString10;
            } else if (jSONObjectFpScanCapture2 != null || (strOptString10 = jSONObjectFpScanCapture2.optString("version")) == null || strOptString10.length() <= 0) {
                str6 = null;
            } else {
                str6 = strOptString10;
            }
            if (!z5 || jSONObjectFpScanCapture2 == null || (strOptString12 = jSONObjectFpScanCapture2.optString("sha256")) == null || (strTake4 = kotlin.text.StringsKt.take(strOptString12, 12)) == null || strTake4.length() <= 0) {
                strTake4 = null;
            }
            if (jSONObjectFpScanCapture2 == null || (strOptString11 = jSONObjectFpScanCapture2.optString("sourceUrl")) == null || strOptString11.length() <= 0) {
                file = fileFpStoredPayloadBlob;
                str7 = null;
            } else {
                str7 = strOptString11;
                file = fileFpStoredPayloadBlob;
            }
            if (z5) {
                length4 = z7 ? fileVaultFile.length() : file.length();
            } else {
                length4 = 0;
            }
            jFpFetchExpiry = z5 ? status$lambda$5(lazy).fpFetchExpiry() : 0L;
            if (z5) {
                policy = status$lambda$5(lazy).getPolicy();
            }
            if (z5) {
                version = status$lambda$5(lazy).getVersion();
            }
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus(extId, z9, zFpVerifyBundled2, z5, str6, strTake4, str7, length4, jFpFetchExpiry, policy, version);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(extId, ID_STREAMING_MIRROR)) {
            boolean zFpVerifyBundled3 = com.shilapi.xcertplay.media.StreamingMirrorPluginManager.INSTANCE.fpVerifyBundled();
            java.io.File fileFpStoredPayloadBlob2 = com.shilapi.xcertplay.media.StreamingMirrorPluginManager.INSTANCE.fpStoredPayloadBlob(applicationContext);
            boolean zFpHoldsImportedModBlob3 = com.shilapi.xcertplay.media.StreamingMirrorPluginManager.INSTANCE.fpHoldsImportedModBlob(applicationContext);
            if (zFpVerifyBundled3) {
                z3 = z7;
            } else {
                z3 = zFpHoldsImportedModBlob3 || z7;
            }
            org.json.JSONObject jSONObjectFpScanCapture3 = fpScanCapture(applicationContext, extId);
            boolean z10 = zFpVerifyBundled3 || z3;
            if (!z3 && !zFpVerifyBundled3) {
                str4 = null;
            } else if (pluginMeta != null && (strOptString7 = pluginMeta.getVersion()) != null) {
                if (kotlin.text.StringsKt.isBlank(strOptString7)) {
                    strOptString7 = null;
                }
                if (strOptString7 == null) {
                    if (jSONObjectFpScanCapture3 != null) {
                    }
                    str4 = null;
                }
                str4 = strOptString7;
            } else if (jSONObjectFpScanCapture3 != null || (strOptString7 = jSONObjectFpScanCapture3.optString("version")) == null || strOptString7.length() <= 0) {
                str4 = null;
            } else {
                str4 = strOptString7;
            }
            if (!z3 || jSONObjectFpScanCapture3 == null || (strOptString9 = jSONObjectFpScanCapture3.optString("sha256")) == null || (strTake3 = kotlin.text.StringsKt.take(strOptString9, 12)) == null || strTake3.length() <= 0) {
                strTake3 = null;
            }
            if (jSONObjectFpScanCapture3 == null || (strOptString8 = jSONObjectFpScanCapture3.optString("sourceUrl")) == null || strOptString8.length() <= 0) {
                z4 = z10;
                str5 = null;
            } else {
                boolean z11 = z10;
                str5 = strOptString8;
                z4 = z11;
            }
            if (z3) {
                length3 = z7 ? fileVaultFile.length() : fileFpStoredPayloadBlob2.length();
            } else {
                length3 = 0;
            }
            jFpFetchExpiry = z3 ? status$lambda$5(lazy).fpFetchExpiry() : 0L;
            if (z3) {
                policy = status$lambda$5(lazy).getPolicy();
            }
            if (z3) {
                version = status$lambda$5(lazy).getVersion();
            }
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus(extId, z4, zFpVerifyBundled3, z3, str4, strTake3, str5, length3, jFpFetchExpiry, policy, version);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(extId, ID_VEHICLE_TELEMETRY)) {
            boolean zFpVerifyBundled4 = com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.INSTANCE.fpVerifyBundled();
            java.io.File fileFpStoredPayloadBlob3 = com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.INSTANCE.fpStoredPayloadBlob(applicationContext);
            boolean zFpHoldsImportedModBlob4 = com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.INSTANCE.fpHoldsImportedModBlob(applicationContext);
            if (zFpVerifyBundled4) {
                z = z7;
            } else {
                z = zFpHoldsImportedModBlob4 || z7;
            }
            org.json.JSONObject jSONObjectFpScanCapture4 = fpScanCapture(applicationContext, extId);
            boolean z12 = zFpVerifyBundled4 || z;
            if (!z && !zFpVerifyBundled4) {
                str2 = null;
            } else if (pluginMeta != null && (strOptString4 = pluginMeta.getVersion()) != null) {
                if (kotlin.text.StringsKt.isBlank(strOptString4)) {
                    strOptString4 = null;
                }
                if (strOptString4 == null) {
                    if (jSONObjectFpScanCapture4 != null) {
                    }
                    str2 = null;
                }
                str2 = strOptString4;
            } else if (jSONObjectFpScanCapture4 != null || (strOptString4 = jSONObjectFpScanCapture4.optString("version")) == null || strOptString4.length() <= 0) {
                str2 = null;
            } else {
                str2 = strOptString4;
            }
            if (!z || jSONObjectFpScanCapture4 == null || (strOptString6 = jSONObjectFpScanCapture4.optString("sha256")) == null || (strTake2 = kotlin.text.StringsKt.take(strOptString6, 12)) == null || strTake2.length() <= 0) {
                strTake2 = null;
            }
            if (jSONObjectFpScanCapture4 == null || (strOptString5 = jSONObjectFpScanCapture4.optString("sourceUrl")) == null || strOptString5.length() <= 0) {
                z2 = z12;
                str3 = null;
            } else {
                boolean z13 = z12;
                str3 = strOptString5;
                z2 = z13;
            }
            if (z) {
                length2 = z7 ? fileVaultFile.length() : fileFpStoredPayloadBlob3.length();
            } else {
                length2 = 0;
            }
            jFpFetchExpiry = z ? status$lambda$5(lazy).fpFetchExpiry() : 0L;
            if (z) {
                policy = status$lambda$5(lazy).getPolicy();
            }
            if (z) {
                version = status$lambda$5(lazy).getVersion();
            }
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus(extId, z2, zFpVerifyBundled4, z, str2, strTake2, str3, length2, jFpFetchExpiry, policy, version);
        }
        java.io.File file3 = new java.io.File(com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.extDir$shared(applicationContext, extId), "payload.bin");
        boolean z14 = file3.isFile() && com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.verify(applicationContext, extId, file3);
        boolean z15 = com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.isExtensionLoaded(extId) || z7 || z14;
        boolean zFpVerifySelf = com.shilapi.xcertplay.media.TrialAccess.INSTANCE.fpVerifySelf(extId);
        org.json.JSONObject jSONObjectFpScanCapture5 = fpScanCapture(applicationContext, extId);
        boolean z16 = z7 || z14;
        if (pluginMeta != null && (strOptString = pluginMeta.getVersion()) != null) {
            if (kotlin.text.StringsKt.isBlank(strOptString)) {
                strOptString = null;
            }
            if (strOptString == null) {
                if (z15) {
                }
                str = null;
            } else {
                str = strOptString;
            }
        } else if (z15 || jSONObjectFpScanCapture5 == null || (strOptString = jSONObjectFpScanCapture5.optString("version")) == null || strOptString.length() <= 0) {
            str = null;
        } else {
            str = strOptString;
        }
        if (!z15 || jSONObjectFpScanCapture5 == null || (strOptString3 = jSONObjectFpScanCapture5.optString("sha256")) == null || (strTake = kotlin.text.StringsKt.take(strOptString3, 12)) == null || strTake.length() <= 0) {
            strTake = null;
        }
        if (jSONObjectFpScanCapture5 == null || (strOptString2 = jSONObjectFpScanCapture5.optString("sourceUrl")) == null || strOptString2.length() <= 0) {
            strOptString2 = null;
        }
        if (z7) {
            length = fileVaultFile.length();
        } else {
            length = z14 != 0 ? file3.length() : 0L;
        }
        jFpFetchExpiry = z15 ? status$lambda$5(lazy).fpFetchExpiry() : 0L;
        if (z15) {
            policy = status$lambda$5(lazy).getPolicy();
        }
        java.lang.String str10 = policy;
        if (z15) {
            version = status$lambda$5(lazy).getVersion();
        }
        return new com.shilapi.xcertplay.media.HotUpdateExtensions.ExtensionStatus(extId, z15, zFpVerifySelf, z16, str, strTake, strOptString2, length, jFpFetchExpiry, str10, version);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot status$lambda$4(android.content.Context context, java.lang.String str) {
        return com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpScanPolicy(context, str);
    }

    private static final com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot status$lambda$5(kotlin.Lazy<com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot> lazy) {
        return (com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot) lazy.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult importFromUrl$default(com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions, android.content.Context context, java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.HotUpdateExtensions$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.HotUpdateExtensions.importFromUrl$lambda$27((java.lang.String) obj2);
                }
            };
        }
        kotlin.jvm.functions.Function1 function3 = function1;
        if ((i & 16) != 0) {
            function2 = null;
        }
        return hotUpdateExtensions.fpIngestFromUri(context, str, str2, function3, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit importFromUrl$lambda$27(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpIngestFromUri(android.content.Context context, java.lang.String str, java.lang.String str2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress, kotlin.Unit> function2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        return importFromUrlWithLicense$default(this, context, str, str2, null, 0L, str2, function1, function2, null, null, null, 1792, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult importFromUrlWithLicense$default(com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions, android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, long j, java.lang.String str4, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, java.lang.String str5, java.lang.String str6, java.lang.String str7, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            j = 0;
        }
        if ((i & 32) != 0) {
            str4 = str2;
        }
        if ((i & 64) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.HotUpdateExtensions$$ExternalSyntheticLambda2
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.HotUpdateExtensions.importFromUrlWithLicense$lambda$28((java.lang.String) obj2);
                }
            };
        }
        if ((i & 128) != 0) {
            function2 = null;
        }
        if ((i & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
            str5 = com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_STANDARD;
        }
        if ((i & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0) {
            str6 = ID_AUTO;
        }
        if ((i & 1024) != 0) {
            str7 = ID_AUTO;
        }
        return hotUpdateExtensions.fpIngestFromUriWithLicense(context, str, str2, str3, j, str4, function1, function2, str5, str6, str7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit importFromUrlWithLicense$lambda$28(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0282 A[PHI: r1 r3 r12 r14
      0x0282: PHI (r1v6 java.lang.String) = (r1v49 java.lang.String), (r1v50 java.lang.String) binds: [B:108:0x0280, B:114:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x0282: PHI (r3v5 com.shilapi.xcertplay.media.HotUpdateExtensions$UpdateResult$Error) = 
      (r3v3 com.shilapi.xcertplay.media.HotUpdateExtensions$UpdateResult$Error)
      (r3v7 com.shilapi.xcertplay.media.HotUpdateExtensions$UpdateResult$Error)
     binds: [B:108:0x0280, B:114:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x0282: PHI (r12v5 java.lang.String) = (r12v3 java.lang.String), (r12v6 java.lang.String) binds: [B:108:0x0280, B:114:0x02af] A[DONT_GENERATE, DONT_INLINE]
      0x0282: PHI (r14v5 java.io.File) = (r14v3 java.io.File), (r14v6 java.io.File) binds: [B:108:0x0280, B:114:0x02af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.shilapi.xcertplay.media.HotUpdateExtensions] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r33v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r33v4, types: [java.lang.String] */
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
    public final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpIngestFromUriWithLicense(android.content.Context context, java.lang.String str, java.lang.String str2, java.lang.String str3, long j, java.lang.String str4, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress, kotlin.Unit> function2, java.lang.String str5, java.lang.String str6, java.lang.String str7) throws java.lang.Throwable {
        com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error error;
        java.lang.String str8;
        com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult updateResultFpDeployDownloadedOrNativeBlob;
        java.lang.String str9;
        ?? r13;
        ?? r14;
        java.lang.String reason;
        java.lang.String str10;
        byte[] bArrFpQueuedBytes;
        ?? r1 = this;
        kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress, kotlin.Unit> function3 = function2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "activationPolicy");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str6, "boundAppVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str7, "transportSeedHex");
        if (!r1.fpVerifyOkHotPatchUri(str2)) {
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("invalid-url");
        }
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        java.lang.String str11 = "download_failed";
        ?? r15 = ID_AUTO;
        java.io.File file = null;
        try {
            try {
                try {
                    java.lang.String str12 = str3;
                    if (str12 != null && !kotlin.text.StringsKt.isBlank(str12) && !kotlin.text.StringsKt.isBlank(str) && com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.hasVaultEntry(r1.fpOpWaitingRoot(applicationContext), str) && (bArrFpQueuedBytes = r1.fpQueuedBytes(applicationContext, str)) != null && kotlin.text.StringsKt.equals(com.zcplay.shell.runtime.ZkModSignatureVerifier.Companion.sha256Hex(bArrFpQueuedBytes), str3, true)) {
                        com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult updateResultFpDeployPlainZkModBytes = r1.fpDeployPlainZkModBytes(applicationContext, str, bArrFpQueuedBytes, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType.LOCAL_FILE, null, function1);
                        if (updateResultFpDeployPlainZkModBytes instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) {
                            com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, applicationContext, str2, "installed", ID_AUTO, null, 16, null);
                            return updateResultFpDeployPlainZkModBytes;
                        }
                    }
                    if (function3 != null) {
                        function3.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(-1, "connecting", 0L, 0L, 12, null));
                    }
                    java.io.File fileDownloadHttpsFile$shared = downloadHttpsFile$shared(applicationContext, str2, MAX_PACKAGE_BYTES, function3);
                    if (fileDownloadHttpsFile$shared == null) {
                        com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error error2 = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("download-failed");
                        com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, applicationContext, str2, "download_failed", ID_AUTO, null, 16, null);
                        return error2;
                    }
                    str11 = "verify_failed";
                    if (function3 != null) {
                        try {
                            function3.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(92, "verifying", fileDownloadHttpsFile$shared.length(), fileDownloadHttpsFile$shared.length()));
                        } catch (com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError e) {
                            e = e;
                        } catch (java.lang.Exception e2) {
                            e = e2;
                        } catch (java.lang.Throwable th) {
                            th = th;
                        }
                    }
                    byte[] bArr = new byte[4];
                    java.io.FileInputStream fileInputStream = new java.io.FileInputStream(fileDownloadHttpsFile$shared);
                    try {
                        int i = fileInputStream.read(bArr);
                        kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                        boolean z = false;
                        if (i == 4 && bArr[0] == 90 && bArr[1] == 75 && bArr[2] == 69 && bArr[3] == 49) {
                            z = true;
                        }
                        if (!z && (str10 = str3) != null && !kotlin.text.StringsKt.isBlank(str10) && !kotlin.text.StringsKt.equals(str3, com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.sha256Hex(fileDownloadHttpsFile$shared), true)) {
                            try {
                                com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error error3 = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("sha256-mismatch");
                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, applicationContext, str2, "verify_failed", "sha256-mismatch", null, 16, null);
                                fileDownloadHttpsFile$shared.delete();
                                return error3;
                            } catch (com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError e3) {
                                e = e3;
                                file = fileDownloadHttpsFile$shared;
                                java.lang.String reason2 = e.getReason();
                                error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(e.getReason());
                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, applicationContext, str2, str11, reason2, null, 16, null);
                                str8 = reason2;
                                r1 = reason2;
                                if (file != null) {
                                    file.delete();
                                    r1 = str8;
                                }
                                return error;
                            } catch (java.lang.Exception e4) {
                                e = e4;
                                file = fileDownloadHttpsFile$shared;
                                java.lang.String simpleName = e.getClass().getSimpleName();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                                java.lang.String simpleName2 = e.getClass().getSimpleName();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                                error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(simpleName2);
                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, applicationContext, str2, str11, simpleName, null, 16, null);
                                str8 = simpleName;
                                r1 = simpleName;
                                if (file != null) {
                                    file.delete();
                                    r1 = str8;
                                }
                                return error;
                            } catch (java.lang.Throwable th2) {
                                th = th2;
                                r15 = "sha256-mismatch";
                                file = fileDownloadHttpsFile$shared;
                                com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, applicationContext, str2, str11, r15, null, 16, null);
                                if (file != null) {
                                    file.delete();
                                }
                                throw th;
                            }
                        }
                        java.lang.String str13 = "install_failed";
                        if (function3 != null) {
                            function3.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(96, "installing", fileDownloadHttpsFile$shared.length(), fileDownloadHttpsFile$shared.length()));
                        }
                        if (z) {
                            updateResultFpDeployDownloadedOrNativeBlob = fpDeployEncryptedZkModBlob(applicationContext, str, fileDownloadHttpsFile$shared, str7, str3, str4, function1);
                        } else {
                            updateResultFpDeployDownloadedOrNativeBlob = fpDeployDownloadedOrNativeBlob(applicationContext, str, fileDownloadHttpsFile$shared, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType.REMOTE_URL, str4, function1, function3);
                            function3 = function3;
                        }
                        if (updateResultFpDeployDownloadedOrNativeBlob instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error) {
                            reason = ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error) updateResultFpDeployDownloadedOrNativeBlob).getReason();
                            if (kotlin.collections.SetsKt.setOf(new java.lang.String[]{"signature", "checksum"}).contains(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE.reason$shared(reason))) {
                                r13 = reason;
                                str9 = "verify_failed";
                                r14 = reason;
                                str13 = str9;
                                r13 = r14;
                            }
                        } else if (updateResultFpDeployDownloadedOrNativeBlob instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) {
                            r13 = r15;
                            str9 = "installed";
                            r14 = r15;
                            str13 = str9;
                            r13 = r14;
                        }
                        r13 = r15;
                        r13 = reason;
                        if ((updateResultFpDeployDownloadedOrNativeBlob instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) && function3 != null) {
                            function3.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(100, "installing", ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultFpDeployDownloadedOrNativeBlob).getBytes(), ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultFpDeployDownloadedOrNativeBlob).getBytes()));
                        }
                        com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, applicationContext, str2, str13, r13, null, 16, null);
                        fileDownloadHttpsFile$shared.delete();
                        return updateResultFpDeployDownloadedOrNativeBlob;
                    } catch (java.lang.Throwable th3) {
                        try {
                            throw th3;
                        } catch (java.lang.Throwable th4) {
                            kotlin.io.CloseableKt.closeFinally(fileInputStream, th3);
                            throw th4;
                        }
                    }
                } catch (java.lang.Throwable th5) {
                    th = th5;
                    r15 = r1;
                }
            } catch (java.lang.Throwable th6) {
                th = th6;
            }
        } catch (com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError e5) {
            e = e5;
        } catch (java.lang.Exception e6) {
            e = e6;
        }
        java.lang.String reason3 = e.getReason();
        error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(e.getReason());
        com.shilapi.xcertplay.media.ExtensionOutcomes.record$default(com.shilapi.xcertplay.media.ExtensionOutcomes.INSTANCE, applicationContext, str2, str11, reason3, null, 16, null);
        str8 = reason3;
        r1 = reason3;
        if (file != null) {
            file.delete();
            r1 = str8;
        }
        return error;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult importFromStream$default(com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions, android.content.Context context, java.lang.String str, java.io.InputStream inputStream, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.HotUpdateExtensions$$ExternalSyntheticLambda0
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.HotUpdateExtensions.importFromStream$lambda$30((java.lang.String) obj2);
                }
            };
        }
        kotlin.jvm.functions.Function1 function3 = function1;
        if ((i & 16) != 0) {
            function2 = null;
        }
        return hotUpdateExtensions.fpIngestFromStream(context, str, inputStream, function3, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit importFromStream$lambda$30(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0103 A[PHI: r1 r2
      0x0103: PHI (r1v8 java.io.File) = (r1v7 java.io.File), (r1v9 java.io.File) binds: [B:54:0x0101, B:57:0x0112] A[DONT_GENERATE, DONT_INLINE]
      0x0103: PHI (r2v4 com.shilapi.xcertplay.media.HotUpdateExtensions$UpdateResult$Error) = 
      (r2v3 com.shilapi.xcertplay.media.HotUpdateExtensions$UpdateResult$Error)
      (r2v7 com.shilapi.xcertplay.media.HotUpdateExtensions$UpdateResult$Error)
     binds: [B:54:0x0101, B:57:0x0112] A[DONT_GENERATE, DONT_INLINE]] */
    public final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpIngestFromStream(android.content.Context context, java.lang.String str, java.io.InputStream inputStream, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress, kotlin.Unit> function2) throws java.lang.Throwable {
        java.lang.Exception e;
        com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error error;
        com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError e2;
        android.content.Context context2 = context;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inputStream, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "report");
        android.content.Context applicationContext = context2.getApplicationContext();
        if (applicationContext != null) {
            context2 = applicationContext;
        }
        java.io.File file = null;
        try {
            if (function2 != null) {
                try {
                    function2.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(-1, "installing", 0L, 0L, 12, null));
                } catch (com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError e3) {
                    e2 = e3;
                    error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(e2.getReason());
                    if (file != null) {
                        file.delete();
                    }
                    return error;
                } catch (java.lang.Exception e4) {
                    e = e4;
                    java.lang.String simpleName = e.getClass().getSimpleName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(simpleName);
                    if (file != null) {
                        file.delete();
                    }
                    return error;
                }
            }
            java.io.File fileCreateTempFile = java.io.File.createTempFile("zkext-local-", ".pkg", context2.getCacheDir());
            try {
                kotlin.jvm.internal.Ref.LongRef longRef = new kotlin.jvm.internal.Ref.LongRef();
                kotlin.jvm.internal.Intrinsics.checkNotNull(fileCreateTempFile);
                java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(fileCreateTempFile);
                try {
                    java.io.FileOutputStream fileOutputStream2 = fileOutputStream;
                    byte[] bArr = new byte[16384];
                    while (true) {
                        int i = inputStream.read(bArr);
                        if (i < 0) {
                            kotlin.Unit unit = kotlin.Unit.INSTANCE;
                            kotlin.io.CloseableKt.closeFinally(fileOutputStream, (java.lang.Throwable) null);
                            if (function2 != null) {
                                function2.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(75, "verifying", longRef.element, longRef.element));
                            }
                            com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult updateResultFpDeployDownloadedOrNativeBlob = fpDeployDownloadedOrNativeBlob(context2, str, fileCreateTempFile, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType.LOCAL_FILE, null, function1, function2);
                            if ((updateResultFpDeployDownloadedOrNativeBlob instanceof com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) && function2 != null) {
                                function2.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(100, "installing", ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultFpDeployDownloadedOrNativeBlob).getBytes(), ((com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success) updateResultFpDeployDownloadedOrNativeBlob).getBytes()));
                            }
                            if (fileCreateTempFile != null) {
                                fileCreateTempFile.delete();
                            }
                            return updateResultFpDeployDownloadedOrNativeBlob;
                        }
                        if (i != 0) {
                            longRef.element += (long) i;
                            if (longRef.element > MAX_PACKAGE_BYTES) {
                                com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error error2 = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("file-too-large");
                                kotlin.io.CloseableKt.closeFinally(fileOutputStream, (java.lang.Throwable) null);
                                if (fileCreateTempFile != null) {
                                    fileCreateTempFile.delete();
                                }
                                return error2;
                            }
                            fileOutputStream2.write(bArr, 0, i);
                        }
                    }
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.io.CloseableKt.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError e5) {
                e2 = e5;
                file = fileCreateTempFile;
                error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(e2.getReason());
                if (file != null) {
                    file.delete();
                }
                return error;
            } catch (java.lang.Exception e6) {
                e = e6;
                file = fileCreateTempFile;
                java.lang.String simpleName2 = e.getClass().getSimpleName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                error = new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(simpleName2);
                if (file != null) {
                    file.delete();
                }
                return error;
            } catch (java.lang.Throwable th3) {
                th = th3;
                file = fileCreateTempFile;
                if (file != null) {
                    file.delete();
                }
                throw th;
            }
        } catch (java.lang.Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean remove$default(com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions, android.content.Context context, java.lang.String str, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.media.HotUpdateExtensions$$ExternalSyntheticLambda3
                public final java.lang.Object invoke(java.lang.Object obj2) {
                    return com.shilapi.xcertplay.media.HotUpdateExtensions.remove$lambda$32((java.lang.String) obj2);
                }
            };
        }
        return hotUpdateExtensions.remove(context, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit remove$lambda$32(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    public final boolean remove(android.content.Context context, java.lang.String extId, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> report) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extId, "extId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(report, "report");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (com.shilapi.xcertplay.media.TrialAccess.INSTANCE.fpVerifySelf(extId)) {
            return false;
        }
        fpDiscardQueued(context, extId);
        if (com.shilapi.xcertplay.media.TrialAccess.INSTANCE.uninstall(context, extId)) {
            return true;
        }
        fpFlagOwnerRemoved(context, extId);
        fpPurgeCapture(context, extId);
        com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.clear(context, extId);
        com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.removeExtension(context, extId);
        if (kotlin.jvm.internal.Intrinsics.areEqual(extId, ID_SPATIAL_AUDIO_DOLBY)) {
            return com.shilapi.xcertplay.media.ApacPluginManager.INSTANCE.fpDropMod(context, report);
        }
        java.io.File file = new java.io.File(com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.extDir$shared(context, extId), "payload.bin");
        if (file.exists()) {
            return file.delete();
        }
        return true;
    }

    private final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpDeployEncryptedZkModBlob(android.content.Context context, java.lang.String str, java.io.File file, java.lang.String str2, java.lang.String str3, java.lang.String str4, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        java.lang.Object obj;
        java.lang.Object obj2;
        if (kotlin.text.StringsKt.isBlank(str2)) {
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("missing-transport-seed");
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = this;
            obj = kotlin.Result.constructor-impl(hexToBytes$shared(str2));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        byte[] bArr = (byte[]) obj;
        if (bArr == null) {
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("invalid-transport-seed");
        }
        java.lang.String strFpPublicNodeUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context);
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions2 = this;
            obj2 = kotlin.Result.constructor-impl(com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE.unwrapServerEnvelope(kotlin.io.FilesKt.readBytes(file), bArr, str, strFpPublicNodeUid));
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        java.lang.Throwable th3 = kotlin.Result.exceptionOrNull-impl(obj2);
        if (th3 != null) {
            function1.invoke("Extension ZKE1 unwrap failed for " + str + ": " + th3.getClass().getSimpleName());
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("envelope-decrypt-failed");
        }
        byte[] bArr2 = (byte[]) obj2;
        java.lang.String str5 = str3;
        if (str5 != null && !kotlin.text.StringsKt.isBlank(str5) && !kotlin.text.StringsKt.equals(str3, com.zcplay.shell.runtime.ZkModSignatureVerifier.Companion.sha256Hex(bArr2), true)) {
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("sha256-mismatch");
        }
        return fpDeployPlainZkModBytes(context, str, bArr2, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType.REMOTE_URL, str4, function1);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0164  */
    private final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpDeployPlainZkModBytes(android.content.Context context, java.lang.String str, byte[] bArr, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType sourceType, java.lang.String str2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) {
        java.lang.String simpleName;
        java.lang.String strFpPublicNodeUid = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpPublicNodeUid(context);
        com.shilapi.xcertplay.media.ExtensionExecutionAccess.INSTANCE.bind();
        java.lang.Object obj = com.zcplay.shell.runtime.CoreBootLoader.installAndLoadExtensionBytes-bMdYcbs$default(com.zcplay.shell.runtime.CoreBootLoader.INSTANCE, context, str, strFpPublicNodeUid, bArr, (com.zcplay.plugin.sdk.PluginRuntimeHost) null, (com.zcplay.plugin.sdk.EncryptedExtensionVault.VaultKeyProvider) null, false, 112, (java.lang.Object) null);
        com.zcplay.shell.runtime.PendingExtensionLicense pendingExtensionLicense = kotlin.Result.exceptionOrNull-impl(obj);
        java.lang.Object obj2 = null;
        if (pendingExtensionLicense != null) {
            if (sourceType == com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType.LOCAL_FILE && com.shilapi.xcertplay.media.ExtensionExecutionAccess.INSTANCE.fpFetchDynamicPrimed() && (pendingExtensionLicense instanceof com.zcplay.shell.runtime.PendingExtensionLicense)) {
                java.lang.String extensionId = pendingExtensionLicense.getExtensionId();
                com.zcplay.plugin.sdk.EncryptedExtensionVault encryptedExtensionVault = com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE;
                java.io.File fileFpOpWaitingRoot = INSTANCE.fpOpWaitingRoot(context);
                java.lang.String packageName = context.getPackageName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                com.zcplay.plugin.sdk.EncryptedExtensionVault.sealToVault$default(encryptedExtensionVault, fileFpOpWaitingRoot, packageName, extensionId, strFpPublicNodeUid, bArr, (com.zcplay.plugin.sdk.EncryptedExtensionVault.VaultKeyProvider) null, 32, (java.lang.Object) null);
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("pending-authorization:" + extensionId);
            }
            java.lang.String message = pendingExtensionLicense.getMessage();
            if (message == null) {
                simpleName = pendingExtensionLicense.getClass().getSimpleName();
            } else {
                java.lang.String str3 = kotlin.text.StringsKt.isBlank(message) ? null : message;
                if (str3 != null) {
                    simpleName = pendingExtensionLicense.getClass().getSimpleName() + ": " + str3;
                    if (simpleName == null) {
                        simpleName = pendingExtensionLicense.getClass().getSimpleName();
                    }
                } else {
                    simpleName = pendingExtensionLicense.getClass().getSimpleName();
                }
            }
            function1.invoke("Extension zkmod verify/load failed: " + simpleName);
            kotlin.jvm.internal.Intrinsics.checkNotNull(simpleName);
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(simpleName);
        }
        com.zcplay.shell.api.LoadedModuleHandle loadedModuleHandle = (com.zcplay.shell.api.LoadedModuleHandle) obj;
        for (java.lang.Object obj3 : com.zcplay.plugin.sdk.PluginRegistry.INSTANCE.loadedPlugins()) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.zcplay.plugin.sdk.PluginMeta) obj3).getModuleId(), loadedModuleHandle.getDescriptor().getId())) {
                obj2 = obj3;
                break;
            }
        }
        com.zcplay.plugin.sdk.PluginMeta pluginMeta = (com.zcplay.plugin.sdk.PluginMeta) obj2;
        java.lang.String string = kotlin.text.StringsKt.trim(str).toString();
        if (kotlin.text.StringsKt.isBlank(string) && (pluginMeta == null || (string = pluginMeta.getExtensionId()) == null)) {
            string = loadedModuleHandle.getDescriptor().getId();
        }
        java.lang.String str4 = string;
        com.shilapi.xcertplay.media.TrialAccess.INSTANCE.fpOpPromoted(context, str4, loadedModuleHandle.getDescriptor().getVersionCode());
        com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = INSTANCE;
        hotUpdateExtensions.fpPurgeOwnerRemoved(context, str4);
        java.lang.String strSha256Hex = com.zcplay.shell.runtime.ZkModSignatureVerifier.Companion.sha256Hex(bArr);
        hotUpdateExtensions.writeRecord(context, str4, loadedModuleHandle.getDescriptor().getVersion(), strSha256Hex, bArr.length, sourceType, str2);
        com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpOpFinishBinding(context, str4);
        hotUpdateExtensions.fpDiscardQueued(context, str4);
        function1.invoke("Extension zkmod active in memory: id=" + str4 + " v" + loadedModuleHandle.getDescriptor().getVersion());
        return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success(str4, loadedModuleHandle.getDescriptor().getVersion(), kotlin.text.StringsKt.take(strSha256Hex, 12), bArr.length, false);
    }

    private final boolean fpVerifyZkModZip(java.io.File file) {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = this;
            java.util.zip.ZipFile zipFile = new java.util.zip.ZipFile(file);
            try {
                java.util.zip.ZipFile zipFile2 = zipFile;
                boolean z = (zipFile2.getEntry("SIGNATURE.sig") == null || zipFile2.getEntry("manifest.json") == null) ? false : true;
                kotlin.io.CloseableKt.closeFinally(zipFile, (java.lang.Throwable) null);
                obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z));
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(zipFile, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    public final byte[] hexToBytes$shared(java.lang.String hex) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(hex, "hex");
        java.lang.String string = kotlin.text.StringsKt.trim(hex).toString();
        if (string.length() % 2 != 0 || string.length() <= 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        int length = string.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            java.lang.String strSubstring = string.substring(i2, i2 + 2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            bArr[i] = (byte) java.lang.Integer.parseInt(strSubstring, kotlin.text.CharsKt.checkRadix(16));
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpDeployDownloadedOrNativeBlob(android.content.Context context, java.lang.String str, java.io.File file, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType sourceType, java.lang.String str2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress, kotlin.Unit> function2) {
        byte[] bArr = new byte[4];
        java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
        try {
            int i = fileInputStream.read(bArr);
            kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
            if (i <= 0) {
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("empty-file");
            }
            if (i == 4 && bArr[0] == 127 && bArr[1] == 69 && bArr[2] == 76 && bArr[3] == 70) {
                java.lang.String str3 = str;
                if (kotlin.text.StringsKt.isBlank(str3)) {
                    str3 = ID_SPATIAL_AUDIO_DOLBY;
                }
                return fpDeployBinaryBlob(context, str3, file, null, null, sourceType, str2, function1);
            }
            if (i == 4 && bArr[0] == 80 && bArr[1] == 75 && bArr[2] == 3 && bArr[3] == 4) {
                if (fpVerifyZkModZip(file)) {
                    return fpDeployPlainZkModBytes(context, str, kotlin.io.FilesKt.readBytes(file), sourceType, str2, function1);
                }
                return fpDeployZipPackage(context, str, file, sourceType, str2, function1);
            }
            java.io.Reader inputStreamReader = new java.io.InputStreamReader(new java.io.FileInputStream(file), kotlin.text.Charsets.UTF_8);
            java.io.BufferedReader bufferedReader = inputStreamReader instanceof java.io.BufferedReader ? (java.io.BufferedReader) inputStreamReader : new java.io.BufferedReader(inputStreamReader, com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES);
            try {
                java.io.BufferedReader bufferedReader2 = bufferedReader;
                int i2 = bufferedReader2.read();
                while (i2 >= 0 && kotlin.text.CharsKt.isWhitespace((char) i2)) {
                    i2 = bufferedReader2.read();
                }
                kotlin.io.CloseableKt.closeFinally(bufferedReader, (java.lang.Throwable) null);
                if (i2 == 123 && file.length() <= MAX_MANIFEST_BYTES) {
                    return fpDeployJsonManifest(context, str, file, str2, function1, function2);
                }
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("unsupported-extension-format");
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (java.lang.Throwable th3) {
            try {
                throw th3;
            } catch (java.lang.Throwable th4) {
                kotlin.io.CloseableKt.closeFinally(fileInputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult installJsonManifest$default(com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions, android.content.Context context, java.lang.String str, java.io.File file, java.lang.String str2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function2, int i, java.lang.Object obj) {
        if ((i & 32) != 0) {
            function2 = null;
        }
        return hotUpdateExtensions.fpDeployJsonManifest(context, str, file, str2, function1, function2);
    }

    private final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpDeployJsonManifest(android.content.Context context, java.lang.String str, java.io.File file, java.lang.String str2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress, kotlin.Unit> function2) throws java.lang.Throwable {
        java.lang.Object obj;
        java.lang.String str3;
        java.lang.String strOptString;
        java.lang.String strOptString2;
        java.lang.String str4;
        java.lang.String str5;
        java.lang.String str6 = str;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = this;
            obj = kotlin.Result.constructor-impl(new org.json.JSONObject(kotlin.io.FilesKt.readText(file, kotlin.text.Charsets.UTF_8)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.io.File file2 = null;
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        org.json.JSONObject jSONObject = (org.json.JSONObject) obj;
        if (jSONObject == null) {
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("invalid-manifest");
        }
        java.lang.String strOptString3 = jSONObject.optString("id");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        java.lang.String string = kotlin.text.StringsKt.trim(strOptString3).toString();
        java.lang.String str7 = str6;
        if (!kotlin.text.StringsKt.isBlank(str7) || string.length() <= 0) {
            if (kotlin.text.StringsKt.isBlank(str7)) {
                str6 = ID_SPATIAL_AUDIO_DOLBY;
            } else if (string.length() > 0 && !kotlin.jvm.internal.Intrinsics.areEqual(string, str6)) {
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("extension-id-mismatch");
            }
            str3 = str6;
        } else {
            str3 = string;
        }
        java.lang.String strOptString4 = jSONObject.optString("version");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        java.lang.String string2 = kotlin.text.StringsKt.trim(strOptString4).toString();
        java.lang.String str8 = string2.length() > 0 ? string2 : null;
        java.lang.String strFpActiveProcessAbi = fpActiveProcessAbi();
        org.json.JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("abi");
        org.json.JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject(strFpActiveProcessAbi) : null;
        if (jSONObjectOptJSONObject2 == null || (strOptString = jSONObjectOptJSONObject2.optString("url")) == null) {
            strOptString = jSONObject.optString("url");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
        java.lang.String string3 = kotlin.text.StringsKt.trim(strOptString).toString();
        if (jSONObjectOptJSONObject2 == null || (strOptString2 = jSONObjectOptJSONObject2.optString("sha256")) == null) {
            strOptString2 = jSONObject.optString("sha256");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString2);
        java.lang.String lowerCase = kotlin.text.StringsKt.trim(strOptString2).toString().toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            lowerCase = null;
        }
        if (!fpVerifyOkHotPatchUri(string3)) {
            return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("manifest-url-invalid");
        }
        try {
            java.io.File fileDownloadHttpsFile$shared = downloadHttpsFile$shared(context, string3, MAX_PACKAGE_BYTES, function2);
            if (fileDownloadHttpsFile$shared == null) {
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("download-failed");
            }
            if (function2 != null) {
                try {
                    function2.invoke(new com.shilapi.xcertplay.media.HotUpdateExtensions.ImportProgress(95, "verifying", fileDownloadHttpsFile$shared.length(), fileDownloadHttpsFile$shared.length()));
                } catch (java.lang.Throwable th2) {
                    th = th2;
                    file2 = fileDownloadHttpsFile$shared;
                }
            }
            com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType sourceType = com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType.REMOTE_URL;
            if (str2 == null) {
                java.lang.String str9 = str3;
                str5 = string3;
                str4 = str9;
            } else {
                str4 = str3;
                str5 = str2;
            }
            com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult updateResultFpDeployBinaryBlob = fpDeployBinaryBlob(context, str4, fileDownloadHttpsFile$shared, str8, lowerCase, sourceType, str5, function1);
            fileDownloadHttpsFile$shared.delete();
            return updateResultFpDeployBinaryBlob;
        } catch (java.lang.Throwable th3) {
            th = th3;
        }
        if (file2 != null) {
            file2.delete();
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0202  */
    /* JADX WARN: Multi-variable type inference failed */
    private final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpDeployZipPackage(android.content.Context context, java.lang.String str, java.io.File file, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType sourceType, java.lang.String str2, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) throws java.io.IOException {
        java.lang.Object obj;
        java.lang.String string;
        java.lang.String strOptString;
        java.lang.String lowerCase;
        java.lang.String str3;
        java.lang.Object next;
        byte[] bArr;
        byte[] bArr2;
        java.lang.String strOptString2;
        byte[] bArr3;
        byte[] bArr4;
        java.lang.String string2;
        org.json.JSONObject jSONObjectOptJSONObject;
        org.json.JSONObject jSONObjectOptJSONObject2;
        java.lang.String strOptString3;
        java.lang.String strOptString4;
        java.lang.Object obj2;
        java.lang.String strFpActiveProcessAbi = fpActiveProcessAbi();
        kotlin.jvm.internal.Ref.ObjectRef objectRef = new kotlin.jvm.internal.Ref.ObjectRef();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        java.util.LinkedHashMap linkedHashMap2 = new java.util.LinkedHashMap();
        java.io.InputStream fileInputStream = new java.io.FileInputStream(file);
        java.util.zip.ZipInputStream zipInputStream = new java.util.zip.ZipInputStream(fileInputStream instanceof java.io.BufferedInputStream ? (java.io.BufferedInputStream) fileInputStream : new java.io.BufferedInputStream(fileInputStream, com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES));
        try {
            java.util.zip.ZipInputStream zipInputStream2 = zipInputStream;
            java.util.zip.ZipEntry nextEntry = zipInputStream2.getNextEntry();
            long length = 0;
            while (true) {
                obj = null;
                if (nextEntry == null) {
                    break;
                }
                java.lang.String name = nextEntry.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                java.lang.String strTrimStart = kotlin.text.StringsKt.trimStart(kotlin.text.StringsKt.replace$default(name, '\\', '/', false, 4, (java.lang.Object) null), new char[]{'/'});
                if (!nextEntry.isDirectory() && !kotlin.text.StringsKt.contains$default(strTrimStart, "..", false, 2, (java.lang.Object) null)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(strTrimStart, "manifest.json") || kotlin.text.StringsKt.endsWith$default(strTrimStart, "/manifest.json", false, 2, (java.lang.Object) null)) {
                        byte[] bArrFpScanBounded = INSTANCE.fpScanBounded(zipInputStream2, MAX_MANIFEST_BYTES);
                        try {
                            kotlin.Result.Companion companion = kotlin.Result.Companion;
                            obj2 = kotlin.Result.constructor-impl(new org.json.JSONObject(new java.lang.String(bArrFpScanBounded, kotlin.text.Charsets.UTF_8)));
                        } catch (java.lang.Throwable th) {
                            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        }
                        if (!kotlin.Result.isFailure-impl(obj2)) {
                            obj = obj2;
                        }
                        objectRef.element = obj;
                    } else if (kotlin.text.StringsKt.endsWith(strTrimStart, ".so", true)) {
                        byte[] bArrFpScanBounded2 = INSTANCE.fpScanBounded(zipInputStream2, MAX_PACKAGE_BYTES - length);
                        length += (long) bArrFpScanBounded2.length;
                        linkedHashMap.put(strTrimStart, bArrFpScanBounded2);
                    } else if (kotlin.text.StringsKt.endsWith(strTrimStart, ".json", true) || kotlin.text.StringsKt.endsWith(strTrimStart, ".bin", true)) {
                        byte[] bArrFpScanBounded3 = INSTANCE.fpScanBounded(zipInputStream2, MAX_PACKAGE_BYTES - length);
                        length += (long) bArrFpScanBounded3.length;
                        linkedHashMap2.put(strTrimStart, bArrFpScanBounded3);
                    }
                }
                zipInputStream2.closeEntry();
                nextEntry = zipInputStream2.getNextEntry();
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(zipInputStream, th);
                    throw th2;
                }
            }
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
            kotlin.io.CloseableKt.closeFinally(zipInputStream, (java.lang.Throwable) null);
            org.json.JSONObject jSONObject = (org.json.JSONObject) objectRef.element;
            java.lang.String string3 = (jSONObject == null || (strOptString4 = jSONObject.optString("id")) == null) ? null : kotlin.text.StringsKt.trim(strOptString4).toString();
            java.lang.String str4 = ID_AUTO;
            if (string3 == null) {
                string3 = ID_AUTO;
            }
            java.lang.String str5 = str;
            if (!kotlin.text.StringsKt.isBlank(str5) || string3.length() <= 0) {
                if (kotlin.text.StringsKt.isBlank(str5)) {
                    string3 = ID_SPATIAL_AUDIO_DOLBY;
                } else {
                    if (string3.length() > 0 && !kotlin.jvm.internal.Intrinsics.areEqual(string3, str)) {
                        return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("extension-id-mismatch");
                    }
                    string3 = str;
                }
            }
            org.json.JSONObject jSONObject2 = (org.json.JSONObject) objectRef.element;
            if (jSONObject2 == null || (strOptString3 = jSONObject2.optString("version")) == null || (string = kotlin.text.StringsKt.trim(strOptString3).toString()) == null || string.length() <= 0) {
                string = null;
            }
            org.json.JSONObject jSONObject3 = (org.json.JSONObject) objectRef.element;
            org.json.JSONObject jSONObjectOptJSONObject3 = jSONObject3 != null ? jSONObject3.optJSONObject("payload") : null;
            org.json.JSONObject jSONObject4 = (org.json.JSONObject) objectRef.element;
            if (jSONObject4 == null || (jSONObjectOptJSONObject = jSONObject4.optJSONObject("abi")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(strFpActiveProcessAbi)) == null || (strOptString = jSONObjectOptJSONObject2.optString("sha256")) == null) {
                strOptString = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("sha256") : null;
                if (strOptString == null) {
                    org.json.JSONObject jSONObject5 = (org.json.JSONObject) objectRef.element;
                    strOptString = jSONObject5 != null ? jSONObject5.optString("payloadSha256") : null;
                    if (strOptString == null) {
                        org.json.JSONObject jSONObject6 = (org.json.JSONObject) objectRef.element;
                        strOptString = jSONObject6 != null ? jSONObject6.optString("sha256") : null;
                    }
                }
            }
            if (strOptString == null || (string2 = kotlin.text.StringsKt.trim(strOptString).toString()) == null) {
                lowerCase = null;
            } else {
                lowerCase = string2.toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase == null || lowerCase.length() <= 0) {
                    lowerCase = null;
                }
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(string3, ID_SPATIAL_AUDIO_DOLBY) || !linkedHashMap.isEmpty()) {
                java.util.Set setEntrySet = linkedHashMap.entrySet();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                java.util.Iterator it = setEntrySet.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str3 = string3;
                        next = null;
                        break;
                    }
                    next = it.next();
                    java.util.Map.Entry entry = (java.util.Map.Entry) next;
                    java.lang.Object key = entry.getKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    str3 = string3;
                    if (kotlin.text.StringsKt.contains$default((java.lang.CharSequence) key, "/" + strFpActiveProcessAbi + "/", false, 2, (java.lang.Object) null)) {
                        break;
                    }
                    java.lang.Object key2 = entry.getKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                    if (kotlin.text.StringsKt.startsWith$default((java.lang.String) key2, strFpActiveProcessAbi + "/", false, 2, (java.lang.Object) null)) {
                        break;
                    }
                    string3 = str3;
                }
                java.util.Map.Entry entry2 = (java.util.Map.Entry) next;
                if (entry2 == null || (bArr = (byte[]) entry2.getValue()) == null) {
                    java.util.Set setEntrySet2 = linkedHashMap.entrySet();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                    java.util.Map.Entry entry3 = (java.util.Map.Entry) kotlin.collections.CollectionsKt.singleOrNull(setEntrySet2);
                    obj = entry3 != null ? (byte[]) entry3.getValue() : null;
                    if (obj == null) {
                        return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("abi-binary-missing:" + strFpActiveProcessAbi);
                    }
                    bArr2 = obj;
                } else {
                    bArr2 = bArr;
                }
            } else {
                if (jSONObjectOptJSONObject3 == null || (strOptString2 = jSONObjectOptJSONObject3.optString("file")) == null) {
                    org.json.JSONObject jSONObject7 = (org.json.JSONObject) objectRef.element;
                    strOptString2 = jSONObject7 != null ? jSONObject7.optString("payload") : null;
                }
                if (strOptString2 != null) {
                    str4 = strOptString2;
                }
                java.lang.String string4 = kotlin.text.StringsKt.trim(str4).toString();
                if (string4.length() > 0) {
                    bArr4 = (byte[]) linkedHashMap2.get(string4);
                } else {
                    bArr3 = null;
                }
                if (bArr3 == null && (bArr3 = (byte[]) linkedHashMap2.get("upmix_dsp.json")) == null && (bArr3 = (byte[]) linkedHashMap2.get("mirror_profile.json")) == null && (bArr3 = (byte[]) linkedHashMap2.get("vehicle_telemetry_profile.json")) == null && (bArr3 = (byte[]) linkedHashMap2.get("payload.bin")) == null) {
                    java.util.Set setEntrySet3 = linkedHashMap2.entrySet();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet3, "<get-entries>(...)");
                    java.util.Map.Entry entry4 = (java.util.Map.Entry) kotlin.collections.CollectionsKt.firstOrNull(setEntrySet3);
                    if (entry4 != null) {
                        bArr3 = bArr4;
                        obj = (byte[]) entry4.getValue();
                    }
                    if (obj == null) {
                        return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("extension-payload-missing");
                    }
                    str3 = string3;
                    bArr2 = obj;
                } else {
                    bArr3 = bArr4;
                    bArr3 = bArr4;
                    bArr3 = bArr4;
                    bArr3 = bArr4;
                    bArr3 = bArr4;
                    str3 = string3;
                    bArr2 = bArr3;
                }
            }
            java.io.File fileCreateTempFile = java.io.File.createTempFile("zkext-payload-", ".bin", context.getCacheDir());
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNull(fileCreateTempFile);
                kotlin.io.FilesKt.writeBytes(fileCreateTempFile, bArr2);
                return fpDeployBinaryBlob(context, str3, fileCreateTempFile, string, lowerCase, sourceType, str2, function1);
            } finally {
                fileCreateTempFile.delete();
            }
        } catch (java.lang.Throwable th3) {
            throw th3;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult fpDeployBinaryBlob(android.content.Context context, java.lang.String str, java.io.File file, java.lang.String str2, java.lang.String str3, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType sourceType, java.lang.String str4, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1) throws kotlin.NoWhenBranchMatchedException, java.security.NoSuchAlgorithmException {
        java.io.File file2;
        java.lang.String strSha256Hex = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.sha256Hex(file);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(str, ID_SPATIAL_AUDIO_DOLBY) || com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpVerifiedGrant(context, str, strSha256Hex) != null) {
            if (!kotlin.collections.SetsKt.setOf(new java.lang.String[]{ID_SPATIAL_AUDIO_DOLBY, ID_MUSIC_SURROUND_UPMIX, ID_STREAMING_MIRROR, ID_VEHICLE_TELEMETRY}).contains(str)) {
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("signed-extension-required");
            }
            if (str3 != null && !kotlin.text.StringsKt.equals(str3, strSha256Hex, true)) {
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("sha256-mismatch");
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(str, ID_SPATIAL_AUDIO_DOLBY)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(str, ID_MUSIC_SURROUND_UPMIX) && !com.shilapi.xcertplay.media.SurroundUpmixPluginManager.INSTANCE.fpInspectDspPayload(kotlin.io.FilesKt.readBytes(file))) {
                    return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("invalid-upmix-profile");
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(str, ID_STREAMING_MIRROR) && !com.shilapi.xcertplay.media.StreamingMirrorPluginManager.INSTANCE.fpInspectProfile(kotlin.io.FilesKt.readBytes(file))) {
                    return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("invalid-mirror-profile");
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(str, ID_VEHICLE_TELEMETRY) && !com.shilapi.xcertplay.media.VehicleTelemetryPluginManager.INSTANCE.fpInspectProfile(kotlin.io.FilesKt.readBytes(file))) {
                    return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("invalid-vehicle-telemetry-profile");
                }
                java.io.File fileExtDir$shared = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.extDir$shared(context, str);
                if (!fileExtDir$shared.exists() && !fileExtDir$shared.mkdirs()) {
                    return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("storage-unavailable");
                }
                java.io.File file3 = new java.io.File(fileExtDir$shared, "payload.bin");
                java.io.File file4 = new java.io.File(fileExtDir$shared, "payload.bin.tmp");
                kotlin.io.FilesKt.copyTo$default(file, file4, true, 0, 4, (java.lang.Object) null);
                if (file4.renameTo(file3)) {
                    file2 = file3;
                } else {
                    kotlin.io.FilesKt.copyTo$default(file, file3, true, 0, 4, (java.lang.Object) null);
                    file2 = file3;
                    file4.delete();
                }
                long length = file2.length();
                if (!com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.seal(context, str, file2, strSha256Hex, length, (480 & 32) != 0 ? 0L : 0L, (480 & 64) != 0 ? ID_AUTO : null, (480 & 128) != 0 ? ID_AUTO : null, (480 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? false : false)) {
                    file2.delete();
                    return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("device-binding-failed");
                }
                fpPurgeOwnerRemoved(context, str);
                writeRecord(context, str, str2, strSha256Hex, length, sourceType, str4);
                return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success(str, str2, kotlin.text.StringsKt.take(strSha256Hex, 12), length, false);
            }
            java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
            try {
                com.shilapi.xcertplay.media.ApacPluginManager.ImportResult importResultFpIngestModStream = com.shilapi.xcertplay.media.ApacPluginManager.INSTANCE.fpIngestModStream(context, fileInputStream, function1);
                kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                if (importResultFpIngestModStream instanceof com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success) {
                    fpPurgeOwnerRemoved(context, str);
                    com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success success = (com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Success) importResultFpIngestModStream;
                    writeRecord(context, str, str2, strSha256Hex, success.getBytes(), sourceType, str4);
                    return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Success(str, str2, success.fpFetchSha256Prefix(), success.getBytes(), success.fpFetchRestartRequired());
                }
                if (importResultFpIngestModStream instanceof com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error) {
                    return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error(((com.shilapi.xcertplay.media.ApacPluginManager.ImportResult.Error) importResultFpIngestModStream).getReason());
                }
                throw new kotlin.NoWhenBranchMatchedException();
            } catch (java.lang.Throwable th) {
                try {
                    throw th;
                } catch (java.lang.Throwable th2) {
                    kotlin.io.CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        }
        return new com.shilapi.xcertplay.media.HotUpdateExtensions.UpdateResult.Error("signed-extension-required");
    }

    /* JADX INFO: compiled from: HotUpdateExtensions.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/shilapi/xcertplay/media/HotUpdateExtensions$DownloadError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class DownloadError extends java.lang.Exception {
        private final java.lang.String reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadError(java.lang.String str) {
            super(str);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "reason");
            this.reason = str;
        }

        public final java.lang.String getReason() {
            return this.reason;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ java.io.File downloadHttpsFile$shared$default(com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions, android.content.Context context, java.lang.String str, long j, kotlin.jvm.functions.Function1 function1, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        return hotUpdateExtensions.downloadHttpsFile$shared(context, str, j, function1);
    }

    private final byte[] fpScanBounded(java.io.InputStream inputStream, long j) throws com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError, java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        long j2 = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (i < 0) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                return byteArray;
            }
            if (i != 0) {
                j2 += (long) i;
                if (j2 > j) {
                    throw new com.shilapi.xcertplay.media.HotUpdateExtensions.DownloadError("file-too-large");
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        }
    }

    private final java.io.File fpCaptureBlob(android.content.Context context, java.lang.String str) {
        return new java.io.File(com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.extDir$shared(context, str), RECORD_FILE);
    }

    private final android.content.SharedPreferences fpContinuePrefs(android.content.Context context) {
        return context.getSharedPreferences("zcplay_restore_progress", 0);
    }

    private final java.lang.String fpRecoverTag(android.content.Context context, com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket downloadTicket) {
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.listOf(new java.lang.Object[]{com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.fpDeployUid(context), downloadTicket.getSha256(), java.lang.Long.valueOf(downloadTicket.getExpiresAtMs()), downloadTicket.fpFetchActivationPolicy().name(), downloadTicket.fpFetchBoundClientRev()}), "|", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
    }

    public final void fpCaptureRestored(android.content.Context context, com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket downloadTicket) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(downloadTicket, "tk");
        fpContinuePrefs(context).edit().putString(downloadTicket.getExtensionId(), fpRecoverTag(context, downloadTicket)).putLong("at:" + downloadTicket.getExtensionId(), java.lang.System.currentTimeMillis()).commit();
    }

    public final void fpFinishRecover(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        fpContinuePrefs(context).edit().clear().commit();
    }

    public final boolean checkpointMatches$shared(android.content.Context app, com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket tk) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tk, "tk");
        java.lang.String extensionId = tk.getExtensionId();
        android.content.SharedPreferences sharedPreferencesFpContinuePrefs = fpContinuePrefs(app);
        if (tk.getSha256().length() != 64 || !kotlin.jvm.internal.Intrinsics.areEqual(sharedPreferencesFpContinuePrefs.getString(extensionId, null), fpRecoverTag(app, tk))) {
            return false;
        }
        long jCurrentTimeMillis = java.lang.System.currentTimeMillis() - sharedPreferencesFpContinuePrefs.getLong("at:" + extensionId, 0L);
        return 0 <= jCurrentTimeMillis && jCurrentTimeMillis < 86400000;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    public final boolean fpOpRestoredEarlier(android.content.Context context, com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket downloadTicket) {
        java.lang.Object obj;
        boolean z;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(downloadTicket, "tk");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = this;
            java.lang.String extensionId = downloadTicket.getExtensionId();
            if (checkpointMatches$shared(context, downloadTicket) && status(context, extensionId).fpFetchNodeBound()) {
                org.json.JSONObject jSONObjectFpScanCapture = fpScanCapture(context, extensionId);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(jSONObjectFpScanCapture != null ? jSONObjectFpScanCapture.optString("sha256") : null, downloadTicket.getSha256()) || com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpOpVerifiedGrant(context, extensionId, downloadTicket.getSha256()) == null) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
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

    private final org.json.JSONObject fpScanCapture(android.content.Context context, java.lang.String str) {
        java.lang.Object obj;
        java.io.File fileFpCaptureBlob = fpCaptureBlob(context, str);
        if (!fileFpCaptureBlob.isFile()) {
            return null;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = this;
            obj = kotlin.Result.constructor-impl(new org.json.JSONObject(kotlin.io.FilesKt.readText(fileFpCaptureBlob, kotlin.text.Charsets.UTF_8)));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        return (org.json.JSONObject) (kotlin.Result.isFailure-impl(obj) ? null : obj);
    }

    private final void writeRecord(android.content.Context app, java.lang.String extId, java.lang.String version, java.lang.String sha256, long bytes, com.shilapi.xcertplay.media.HotUpdateExtensions.SourceType sourceType, java.lang.String sourceUrl) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = this;
            java.io.File fileExtDir$shared = com.shilapi.xcertplay.media.ExtensionDeviceBinding.INSTANCE.extDir$shared(app, extId);
            if (!fileExtDir$shared.exists()) {
                fileExtDir$shared.mkdirs();
            }
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("id", extId);
            if (version != null) {
                jSONObject.put("version", version);
            }
            jSONObject.put("sha256", sha256);
            jSONObject.put("bytes", bytes);
            jSONObject.put("sourceType", sourceType.name());
            if (sourceUrl != null) {
                jSONObject.put("sourceUrl", sourceUrl);
            }
            jSONObject.put("updatedAt", java.lang.System.currentTimeMillis());
            java.io.File fileFpCaptureBlob = fpCaptureBlob(app, extId);
            java.lang.String string = jSONObject.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            kotlin.io.FilesKt.writeText(fileFpCaptureBlob, string, kotlin.text.Charsets.UTF_8);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    private final void fpPurgeCapture(android.content.Context context, java.lang.String str) {
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.HotUpdateExtensions hotUpdateExtensions = this;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(fpCaptureBlob(context, str).delete()));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }
}
