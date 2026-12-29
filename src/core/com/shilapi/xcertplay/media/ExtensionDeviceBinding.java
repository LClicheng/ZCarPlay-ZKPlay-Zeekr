package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: HotUpdateExtensions.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002[\\B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0002J\u001d\u0010(\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0005H\u0000¢\u0006\u0002\b*J\u0018\u0010+\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0005H\u0002J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005H\u0002JV\u0010.\u001a\u00020/2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00052\u0006\u00100\u001a\u00020%2\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u0002032\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u00020\u00052\b\b\u0002\u00106\u001a\u00020\u00052\b\b\u0002\u00107\u001a\u00020/J\u0016\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020'2\u0006\u0010-\u001a\u00020\u0005J\u001e\u0010;\u001a\u00020/2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00052\u0006\u00100\u001a\u00020%J\u001e\u0010<\u001a\u00020/2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00052\u0006\u00100\u001a\u00020%J\u0016\u0010=\u001a\u00020>2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0005J\u0016\u00104\u001a\u0002032\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0005J\u0016\u00105\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0005J\u0016\u00106\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010?\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'J\u000e\u0010@\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'J\u0010\u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u0005H\u0002J \u0010C\u001a\u00020/2\u0006\u0010:\u001a\u00020'2\u0006\u0010D\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0002J\u000e\u0010E\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'J\u000e\u0010F\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'J\u0010\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u0005H\u0002J\u001f\u0010I\u001a\u0004\u0018\u00010\u00052\u0006\u0010:\u001a\u00020'2\u0006\u0010J\u001a\u00020\u0005H\u0000¢\u0006\u0002\bKJ\u0010\u0010L\u001a\u00020\u00052\u0006\u0010:\u001a\u00020'H\u0002J\b\u0010M\u001a\u00020\u0005H\u0002J\u0016\u0010N\u001a\u0002092\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010O\u001a\u00020\u00052\u0006\u0010P\u001a\u00020%J\u0015\u0010Q\u001a\u00020\u00052\u0006\u0010R\u001a\u00020SH\u0000¢\u0006\u0002\bTJH\u0010U\u001a\u0004\u0018\u00010\u00052\u0006\u0010:\u001a\u00020'2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u00052\u0006\u0010R\u001a\u0002032\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u00020\u00052\b\b\u0002\u00106\u001a\u00020\u0005H\u0002J\u0010\u0010V\u001a\u00020\u00052\u0006\u0010:\u001a\u00020'H\u0002J\u0018\u0010W\u001a\u00020\u00052\u0006\u0010:\u001a\u00020'2\u0006\u0010X\u001a\u00020\u0005H\u0002J\u0012\u0010Y\u001a\u0004\u0018\u00010Z2\u0006\u0010:\u001a\u00020'H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\"\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionDeviceBinding;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "KEYSTORE_PROVIDER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "KEY_ALIAS", "ROOT_SUBDIR", "SALT_FILE", "INSTALL_ID_FILE", "BINDING_FILE", "BINDING_VERSION", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "POLICY_STANDARD", "POLICY_ONCE_PER_VERSION", "POLICY_ONCE_PER_INSTALL", "deviceIdentityOverrideForTest", "Lkotlin/Function0;", "getDeviceIdentityOverrideForTest", "()Lkotlin/jvm/functions/Function0;", "setDeviceIdentityOverrideForTest", "(Lkotlin/jvm/functions/Function0;)V", "stableHardwareIdentityOverrideForTest", "getStableHardwareIdentityOverrideForTest", "setStableHardwareIdentityOverrideForTest", "appVersionOverrideForTest", "getAppVersionOverrideForTest", "setAppVersionOverrideForTest", "installIdOverrideForTest", "getInstallIdOverrideForTest", "setInstallIdOverrideForTest", "verifiedCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/shilapi/xcertplay/media/ExtensionDeviceBinding$VerifiedCacheEntry;", "WIDEVINE_UUID", "Ljava/util/UUID;", "rootDir", "Ljava/io/File;", "context", "Landroid/content/Context;", "extDir", "extId", "extDir$shared", "bindingFile", "sanitizeId", "id", "seal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "payloadFile", "payloadSha256Hex", "payloadBytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expiresAtEpochMs", "boundAppVersion", "activationPolicy", "candidate", "finishBinding", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "app", "verify", "verifyLocalSeal", "readPolicy", "Lcom/shilapi/xcertplay/media/ExtensionDeviceBinding$PolicySnapshot;", "currentAppVersion", "installId", "normalizePolicy", "raw", "matchesVersionPolicy", "policy", "publicDeviceId", "hardwareHint", "stableDeviceId", "hardware", "recoveryIdentity", "device", "recoveryIdentity$shared", "stableHardwareIdentity", "widevineDeviceUniqueIdHex", "clear", "sha256Hex", "file", "bytesToHex", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytesToHex$shared", "computeMacHex", "deviceIdentity", "signingCertDigest", "pkg", "obtainDeviceMacKey", "Ljavax/crypto/SecretKey;", "VerifiedCacheEntry", "PolicySnapshot", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ExtensionDeviceBinding {
    private static final java.lang.String BINDING_FILE = "binding.json";
    private static final int BINDING_VERSION = 1;
    private static final java.lang.String INSTALL_ID_FILE = ".install_id";
    private static final java.lang.String KEYSTORE_PROVIDER = "AndroidKeyStore";
    private static final java.lang.String KEY_ALIAS = "zcplay_ext_device_bind_v1";
    public static final java.lang.String POLICY_ONCE_PER_INSTALL = "ONCE_PER_INSTALL";
    public static final java.lang.String POLICY_ONCE_PER_VERSION = "ONCE_PER_VERSION";
    public static final java.lang.String POLICY_STANDARD = "STANDARD";
    private static final java.lang.String ROOT_SUBDIR = "zcplay_extensions";
    private static final java.lang.String SALT_FILE = ".device_salt";
    private static volatile kotlin.jvm.functions.Function0<java.lang.String> appVersionOverrideForTest;
    private static volatile kotlin.jvm.functions.Function0<java.lang.String> deviceIdentityOverrideForTest;
    private static volatile kotlin.jvm.functions.Function0<java.lang.String> installIdOverrideForTest;
    private static volatile kotlin.jvm.functions.Function0<java.lang.String> stableHardwareIdentityOverrideForTest;
    public static final com.shilapi.xcertplay.media.ExtensionDeviceBinding INSTANCE = new com.shilapi.xcertplay.media.ExtensionDeviceBinding();
    private static final java.util.concurrent.ConcurrentHashMap<java.lang.String, com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry> verifiedCache = new java.util.concurrent.ConcurrentHashMap<>();
    private static final java.util.UUID WIDEVINE_UUID = new java.util.UUID(-1301668207276963122L, -6645017420763422227L);

    private ExtensionDeviceBinding() {
    }

    public final void fpAssignNodeIdentityOverrideForTest(kotlin.jvm.functions.Function0<java.lang.String> function0) {
        deviceIdentityOverrideForTest = function0;
    }

    public final kotlin.jvm.functions.Function0<java.lang.String> fpFetchNodeIdentityOverrideForTest() {
        return deviceIdentityOverrideForTest;
    }

    public final void fpAssignStableHardwareIdentityOverrideForT(kotlin.jvm.functions.Function0<java.lang.String> function0) {
        stableHardwareIdentityOverrideForTest = function0;
    }

    public final kotlin.jvm.functions.Function0<java.lang.String> fpFetchStableHardwareIdentityOverrideForTe() {
        return stableHardwareIdentityOverrideForTest;
    }

    public final void fpAssignClientRevOverrideForTest(kotlin.jvm.functions.Function0<java.lang.String> function0) {
        appVersionOverrideForTest = function0;
    }

    public final kotlin.jvm.functions.Function0<java.lang.String> fpFetchClientRevOverrideForTest() {
        return appVersionOverrideForTest;
    }

    public final void fpAssignDeployUidOverrideForTest(kotlin.jvm.functions.Function0<java.lang.String> function0) {
        installIdOverrideForTest = function0;
    }

    public final kotlin.jvm.functions.Function0<java.lang.String> fpFetchDeployUidOverrideForTest() {
        return installIdOverrideForTest;
    }

    /* JADX INFO: compiled from: HotUpdateExtensions.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionDeviceBinding$VerifiedCacheEntry;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "path", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fileMtime", "receiptMtime", "expiresAt", "boundAppVersion", "activationPolicy", "<init>", "(Ljava/lang/String;JJJJLjava/lang/String;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getBytes", "()J", "getFileMtime", "getReceiptMtime", "getExpiresAt", "getBoundAppVersion", "getActivationPolicy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class VerifiedCacheEntry {
        private final java.lang.String activationPolicy;
        private final java.lang.String boundAppVersion;
        private final long bytes;
        private final long expiresAt;
        private final long fileMtime;
        private final java.lang.String path;
        private final long receiptMtime;

        public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry copy$default(com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry verifiedCacheEntry, java.lang.String str, long j, long j2, long j3, long j4, java.lang.String str2, java.lang.String str3, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                str = verifiedCacheEntry.path;
            }
            if ((i & 2) != 0) {
                j = verifiedCacheEntry.bytes;
            }
            if ((i & 4) != 0) {
                j2 = verifiedCacheEntry.fileMtime;
            }
            if ((i & 8) != 0) {
                j3 = verifiedCacheEntry.receiptMtime;
            }
            if ((i & 16) != 0) {
                j4 = verifiedCacheEntry.expiresAt;
            }
            if ((i & 32) != 0) {
                str2 = verifiedCacheEntry.boundAppVersion;
            }
            if ((i & 64) != 0) {
                str3 = verifiedCacheEntry.activationPolicy;
            }
            long j5 = j4;
            long j6 = j3;
            long j7 = j2;
            return verifiedCacheEntry.copy(str, j, j7, j6, j5, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final java.lang.String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getBytes() {
            return this.bytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getFileMtime() {
            return this.fileMtime;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getReceiptMtime() {
            return this.receiptMtime;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getExpiresAt() {
            return this.expiresAt;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final java.lang.String getBoundAppVersion() {
            return this.boundAppVersion;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final java.lang.String getActivationPolicy() {
            return this.activationPolicy;
        }

        public final com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry copy(java.lang.String path, long bytes, long fileMtime, long receiptMtime, long expiresAt, java.lang.String boundAppVersion, java.lang.String activationPolicy) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(path, "path");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(boundAppVersion, "boundAppVersion");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activationPolicy, "activationPolicy");
            return new com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry(path, bytes, fileMtime, receiptMtime, expiresAt, boundAppVersion, activationPolicy);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry)) {
                return false;
            }
            com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry verifiedCacheEntry = (com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.path, verifiedCacheEntry.path) && this.bytes == verifiedCacheEntry.bytes && this.fileMtime == verifiedCacheEntry.fileMtime && this.receiptMtime == verifiedCacheEntry.receiptMtime && this.expiresAt == verifiedCacheEntry.expiresAt && kotlin.jvm.internal.Intrinsics.areEqual(this.boundAppVersion, verifiedCacheEntry.boundAppVersion) && kotlin.jvm.internal.Intrinsics.areEqual(this.activationPolicy, verifiedCacheEntry.activationPolicy);
        }

        public int hashCode() {
            return (((((((((((this.path.hashCode() * 31) + java.lang.Long.hashCode(this.bytes)) * 31) + java.lang.Long.hashCode(this.fileMtime)) * 31) + java.lang.Long.hashCode(this.receiptMtime)) * 31) + java.lang.Long.hashCode(this.expiresAt)) * 31) + this.boundAppVersion.hashCode()) * 31) + this.activationPolicy.hashCode();
        }

        public java.lang.String toString() {
            return "VerifiedCacheEntry(path=" + this.path + ", bytes=" + this.bytes + ", fileMtime=" + this.fileMtime + ", receiptMtime=" + this.receiptMtime + ", expiresAt=" + this.expiresAt + ", boundAppVersion=" + this.boundAppVersion + ", activationPolicy=" + this.activationPolicy + ")";
        }

        public VerifiedCacheEntry(java.lang.String str, long j, long j2, long j3, long j4, java.lang.String str2, java.lang.String str3) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "path");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "boundAppVersion");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "activationPolicy");
            this.path = str;
            this.bytes = j;
            this.fileMtime = j2;
            this.receiptMtime = j3;
            this.expiresAt = j4;
            this.boundAppVersion = str2;
            this.activationPolicy = str3;
        }

        public final java.lang.String getPath() {
            return this.path;
        }

        public final long getBytes() {
            return this.bytes;
        }

        public final long fpFetchBlobMtime() {
            return this.fileMtime;
        }

        public final long fpFetchReceiptMtime() {
            return this.receiptMtime;
        }

        public final long fpFetchExpiresAt() {
            return this.expiresAt;
        }

        public /* synthetic */ VerifiedCacheEntry(java.lang.String str, long j, long j2, long j3, long j4, java.lang.String str2, java.lang.String str3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j, j2, j3, j4, (i & 32) != 0 ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str2, (i & 64) != 0 ? com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_STANDARD : str3);
        }

        public final java.lang.String fpFetchBoundClientRev() {
            return this.boundAppVersion;
        }

        public final java.lang.String fpFetchActivationPolicy() {
            return this.activationPolicy;
        }
    }

    private final java.io.File rootDir(android.content.Context context) {
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return new java.io.File(context.getNoBackupFilesDir(), ROOT_SUBDIR);
    }

    public final java.io.File extDir$shared(android.content.Context context, java.lang.String extId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extId, "extId");
        return new java.io.File(rootDir(context), fpSanitizeUid(extId));
    }

    private final java.io.File fpBindingBlob(android.content.Context context, java.lang.String str) {
        return new java.io.File(extDir$shared(context, str), BINDING_FILE);
    }

    private final java.lang.String fpSanitizeUid(java.lang.String str) {
        return new kotlin.text.Regex("[^a-zA-Z0-9._-]").replace(str, "_");
    }

    public final boolean seal(android.content.Context context, java.lang.String extId, java.io.File payloadFile, java.lang.String payloadSha256Hex, long payloadBytes, long expiresAtEpochMs, java.lang.String boundAppVersion, java.lang.String activationPolicy, boolean candidate) {
        java.lang.Object obj;
        android.content.Context context2;
        java.lang.String strFpDeriveMacHex;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extId, "extId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payloadFile, "payloadFile");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payloadSha256Hex, "payloadSha256Hex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(boundAppVersion, "boundAppVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activationPolicy, "activationPolicy");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        java.lang.String strFpCanonPolicy = fpCanonPolicy(activationPolicy);
        java.lang.String string = kotlin.text.StringsKt.trim(boundAppVersion).toString();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            java.io.File fileExtDir$shared = extDir$shared(applicationContext, extId);
            if ((!fileExtDir$shared.exists() && !fileExtDir$shared.mkdirs()) || (strFpDeriveMacHex = fpDeriveMacHex((context2 = applicationContext), extId, payloadSha256Hex, payloadBytes, expiresAtEpochMs, string, strFpCanonPolicy)) == null) {
                return false;
            }
            org.json.JSONObject jSONObject = new org.json.JSONObject();
            jSONObject.put("v", 1);
            jSONObject.put("id", extId);
            jSONObject.put("sha256", payloadSha256Hex);
            jSONObject.put("bytes", payloadBytes);
            if (expiresAtEpochMs > 0) {
                jSONObject.put("expiresAt", expiresAtEpochMs);
            }
            if (string.length() > 0) {
                jSONObject.put("boundAppVersion", string);
            }
            if (strFpCanonPolicy.length() > 0) {
                jSONObject.put("activationPolicy", strFpCanonPolicy);
            }
            jSONObject.put("mac", strFpDeriveMacHex);
            jSONObject.put("boundAt", java.lang.System.currentTimeMillis());
            java.io.File file = candidate ? new java.io.File(fileExtDir$shared, "pending-vault.json") : fpBindingBlob(context2, extId);
            java.io.File fileCreateTempFile = java.io.File.createTempFile("binding-", ".tmp", fileExtDir$shared);
            kotlin.jvm.internal.Intrinsics.checkNotNull(fileCreateTempFile);
            java.lang.String string2 = jSONObject.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            kotlin.io.FilesKt.writeText(fileCreateTempFile, string2, kotlin.text.Charsets.UTF_8);
            try {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                fileCreateTempFile.setReadable(false, false);
                fileCreateTempFile.setReadable(true, true);
                fileCreateTempFile.setWritable(false, false);
                kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(fileCreateTempFile.setWritable(true, true)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (!com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.commitExtensionFile(fileCreateTempFile, file)) {
                fileCreateTempFile.delete();
                return false;
            }
            verifiedCache.remove(extId);
            obj = kotlin.Result.constructor-impl(true);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = false;
        }
        return ((java.lang.Boolean) obj).booleanValue();
    }

    public final synchronized void fpOpFinishBinding(android.content.Context context, java.lang.String str) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "id");
        java.io.File file = new java.io.File(extDir$shared(context, str), "pending-vault.json");
        if (file.isFile()) {
            com.zcplay.plugin.sdk.EncryptedExtensionVault encryptedExtensionVault = com.zcplay.plugin.sdk.EncryptedExtensionVault.INSTANCE;
            java.io.File fileVaultFile = encryptedExtensionVault.vaultFile(encryptedExtensionVault.vaultRootDir(context), str);
            if (fileVaultFile.isFile()) {
                java.lang.Object obj2 = null;
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
                    obj = kotlin.Result.constructor-impl(new org.json.JSONObject(kotlin.io.FilesKt.readText$default(file, (java.nio.charset.Charset) null, 1, (java.lang.Object) null)).getString("sha256"));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (!kotlin.Result.isFailure-impl(obj)) {
                    obj2 = obj;
                }
                java.lang.String str2 = (java.lang.String) obj2;
                if (str2 == null) {
                    return;
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(str2, sha256Hex(fileVaultFile)) && com.zcplay.shell.runtime.CoreBootLoader.INSTANCE.commitExtensionFile(file, fpBindingBlob(context, str))) {
                    verifiedCache.remove(str);
                }
            }
        }
    }

    public final boolean verify(android.content.Context context, java.lang.String extId, java.io.File payloadFile) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extId, "extId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payloadFile, "payloadFile");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.permits(context, extId) && fpConfirmNativeSeal(context, extId, payloadFile);
    }

    public final boolean fpConfirmNativeSeal(android.content.Context context, java.lang.String str, java.io.File file) {
        boolean z;
        java.lang.Object obj;
        android.content.Context context2;
        java.lang.String strFpDeriveMacHex;
        boolean z2;
        java.util.concurrent.ConcurrentHashMap<java.lang.String, com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry> concurrentHashMap;
        com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry verifiedCacheEntry;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "payloadFile");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        if (!file.isFile()) {
            verifiedCache.remove(str);
            return false;
        }
        java.io.File fileFpBindingBlob = fpBindingBlob(applicationContext, str);
        if (!fileFpBindingBlob.isFile()) {
            verifiedCache.remove(str);
            return false;
        }
        long length = file.length();
        long jLastModified = file.lastModified();
        long jLastModified2 = fileFpBindingBlob.lastModified();
        if (deviceIdentityOverrideForTest == null && appVersionOverrideForTest == null && (verifiedCacheEntry = (concurrentHashMap = verifiedCache).get(str)) != null) {
            z = false;
            if (kotlin.jvm.internal.Intrinsics.areEqual(verifiedCacheEntry.getPath(), file.getAbsolutePath()) && verifiedCacheEntry.getBytes() == length && verifiedCacheEntry.fpFetchBlobMtime() == jLastModified && verifiedCacheEntry.fpFetchReceiptMtime() == jLastModified2) {
                if (verifiedCacheEntry.fpFetchExpiresAt() > 0 && java.lang.System.currentTimeMillis() > verifiedCacheEntry.fpFetchExpiresAt()) {
                    concurrentHashMap.remove(str);
                    return false;
                }
                if (fpMatchesRevPolicy(applicationContext, verifiedCacheEntry.fpFetchActivationPolicy(), verifiedCacheEntry.fpFetchBoundClientRev())) {
                    return true;
                }
                concurrentHashMap.remove(str);
                return false;
            }
        } else {
            z = false;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            org.json.JSONObject jSONObject = new org.json.JSONObject(kotlin.io.FilesKt.readText(fileFpBindingBlob, kotlin.text.Charsets.UTF_8));
            if (jSONObject.optInt("v", -1) != 1 || !kotlin.jvm.internal.Intrinsics.areEqual(jSONObject.optString("id"), str)) {
                return z;
            }
            long jOptLong = jSONObject.optLong("bytes", -1L);
            if (jOptLong > 0 && length == jOptLong) {
                java.lang.String strOptString = jSONObject.optString("sha256");
                if (strOptString.length() != 64) {
                    return z;
                }
                java.lang.String strSha256Hex = sha256Hex(file);
                kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
                byte[] bytes = strOptString.getBytes(kotlin.text.Charsets.UTF_8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bytes2 = strSha256Hex.getBytes(kotlin.text.Charsets.UTF_8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                if (!java.security.MessageDigest.isEqual(bytes, bytes2)) {
                    return z;
                }
                long jOptLong2 = jSONObject.optLong("expiresAt", 0L);
                java.lang.String strOptString2 = jSONObject.optString("boundAppVersion", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                java.lang.String string = kotlin.text.StringsKt.trim(strOptString2).toString();
                java.lang.String strOptString3 = jSONObject.optString("activationPolicy", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                java.lang.String strFpCanonPolicy = fpCanonPolicy(strOptString3);
                java.lang.String strOptString4 = jSONObject.optString("mac");
                if (strOptString4.length() != 64 || (strFpDeriveMacHex = fpDeriveMacHex((context2 = applicationContext), str, strSha256Hex, length, jOptLong2, string, strFpCanonPolicy)) == null) {
                    return z;
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString4);
                byte[] bytes3 = strOptString4.getBytes(kotlin.text.Charsets.UTF_8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                byte[] bytes4 = strFpDeriveMacHex.getBytes(kotlin.text.Charsets.UTF_8);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
                if (!java.security.MessageDigest.isEqual(bytes3, bytes4)) {
                    return z;
                }
                if (jOptLong2 > 0 && java.lang.System.currentTimeMillis() > jOptLong2) {
                    verifiedCache.remove(str);
                    return z;
                }
                if (!fpMatchesRevPolicy(context2, strFpCanonPolicy, string)) {
                    verifiedCache.remove(str);
                    return z;
                }
                if (deviceIdentityOverrideForTest == null && appVersionOverrideForTest == null) {
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry> concurrentHashMap2 = verifiedCache;
                    java.lang.String absolutePath = file.getAbsolutePath();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    java.lang.String str2 = strFpCanonPolicy;
                    if (str2.length() == 0) {
                        str2 = POLICY_STANDARD;
                    }
                    z2 = true;
                    concurrentHashMap2.put(str, new com.shilapi.xcertplay.media.ExtensionDeviceBinding.VerifiedCacheEntry(absolutePath, length, jLastModified, jLastModified2, jOptLong2, string, str2));
                } else {
                    z2 = true;
                }
                obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(z2));
                java.lang.Boolean boolValueOf = java.lang.Boolean.valueOf(z);
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = boolValueOf;
                }
                return ((java.lang.Boolean) obj).booleanValue();
            }
            return z;
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: compiled from: HotUpdateExtensions.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/media/ExtensionDeviceBinding$PolicySnapshot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "expiry", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "policy", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "version", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "getExpiry", "()J", "getPolicy", "()Ljava/lang/String;", "getVersion", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PolicySnapshot {
        private final long expiry;
        private final java.lang.String policy;
        private final java.lang.String version;

        public static /* synthetic */ com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot copy$default(com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot policySnapshot, long j, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                j = policySnapshot.expiry;
            }
            if ((i & 2) != 0) {
                str = policySnapshot.policy;
            }
            if ((i & 4) != 0) {
                str2 = policySnapshot.version;
            }
            return policySnapshot.copy(j, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getExpiry() {
            return this.expiry;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getPolicy() {
            return this.policy;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final java.lang.String getVersion() {
            return this.version;
        }

        public final com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot copy(long expiry, java.lang.String policy, java.lang.String version) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(policy, "policy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
            return new com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot(expiry, policy, version);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot)) {
                return false;
            }
            com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot policySnapshot = (com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot) other;
            return this.expiry == policySnapshot.expiry && kotlin.jvm.internal.Intrinsics.areEqual(this.policy, policySnapshot.policy) && kotlin.jvm.internal.Intrinsics.areEqual(this.version, policySnapshot.version);
        }

        public int hashCode() {
            return (((java.lang.Long.hashCode(this.expiry) * 31) + this.policy.hashCode()) * 31) + this.version.hashCode();
        }

        public java.lang.String toString() {
            return "PolicySnapshot(expiry=" + this.expiry + ", policy=" + this.policy + ", version=" + this.version + ")";
        }

        public PolicySnapshot(long j, java.lang.String str, java.lang.String str2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "policy");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "version");
            this.expiry = j;
            this.policy = str;
            this.version = str2;
        }

        public final long fpFetchExpiry() {
            return this.expiry;
        }

        public final java.lang.String getPolicy() {
            return this.policy;
        }

        public final java.lang.String getVersion() {
            return this.version;
        }
    }

    public final com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot fpScanPolicy(android.content.Context context, java.lang.String str) {
        java.lang.Object obj;
        org.json.JSONObject jSONObject;
        java.lang.String strOptString;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extId");
        fpOpFinishBinding(context, str);
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        java.io.File fileFpBindingBlob = fpBindingBlob(context, str);
        java.lang.String string = null;
        if (fileFpBindingBlob.isFile()) {
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
                obj = kotlin.Result.constructor-impl(new org.json.JSONObject(kotlin.io.FilesKt.readText(fileFpBindingBlob, kotlin.text.Charsets.UTF_8)));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            jSONObject = (org.json.JSONObject) obj;
        } else {
            jSONObject = null;
        }
        long jOptLong = jSONObject != null ? jSONObject.optLong("expiresAt", 0L) : 0L;
        java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        java.lang.String strOptString2 = jSONObject != null ? jSONObject.optString("activationPolicy", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO) : null;
        if (strOptString2 == null) {
            strOptString2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String strFpCanonPolicy = fpCanonPolicy(strOptString2);
        if (strFpCanonPolicy.length() == 0) {
            strFpCanonPolicy = POLICY_STANDARD;
        }
        java.lang.String str3 = strFpCanonPolicy;
        if (jSONObject != null && (strOptString = jSONObject.optString("boundAppVersion", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO)) != null) {
            string = kotlin.text.StringsKt.trim(strOptString).toString();
        }
        if (string != null) {
            str2 = string;
        }
        return new com.shilapi.xcertplay.media.ExtensionDeviceBinding.PolicySnapshot(jOptLong, str3, str2);
    }

    public final long fpOpExpiresAtEpochMs(android.content.Context context, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "extId");
        return fpScanPolicy(context, str).fpFetchExpiry();
    }

    public final java.lang.String boundAppVersion(android.content.Context context, java.lang.String extId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extId, "extId");
        return fpScanPolicy(context, extId).getVersion();
    }

    public final java.lang.String activationPolicy(android.content.Context context, java.lang.String extId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extId, "extId");
        return fpScanPolicy(context, extId).getPolicy();
    }

    public final java.lang.String fpActiveClientRev(android.content.Context context) {
        java.lang.Object obj;
        java.lang.Object obj2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.functions.Function0<java.lang.String> function0 = appVersionOverrideForTest;
        if (function0 != null) {
            return kotlin.text.StringsKt.trim((java.lang.String) function0.invoke()).toString();
        }
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            java.lang.String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str == null) {
                str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            obj = kotlin.Result.constructor-impl(kotlin.text.StringsKt.trim(str).toString());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (!kotlin.Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (java.lang.String) obj2;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fa  */
    public final synchronized java.lang.String fpDeployUid(android.content.Context context) {
        java.lang.Object obj;
        java.lang.String str;
        java.lang.String packageName;
        java.lang.Object obj2;
        long jLongValue;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.functions.Function0<java.lang.String> function0 = installIdOverrideForTest;
        if (function0 != null) {
            return (java.lang.String) function0.invoke();
        }
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            java.io.File fileRootDir = rootDir(context);
            if (!fileRootDir.exists()) {
                fileRootDir.mkdirs();
            }
            java.io.File file = new java.io.File(fileRootDir, INSTALL_ID_FILE);
            java.lang.String string = file.isFile() ? kotlin.text.StringsKt.trim(kotlin.io.FilesKt.readText(file, kotlin.text.Charsets.UTF_8)).toString() : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            if (string.length() != 32) {
                byte[] bArr = new byte[16];
                new java.security.SecureRandom().nextBytes(bArr);
                string = bytesToHex$shared(bArr);
                kotlin.io.FilesKt.writeText(file, string, kotlin.text.Charsets.UTF_8);
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                file.setReadable(false, false);
                kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(file.setReadable(true, true)));
                obj = kotlin.Result.constructor-impl(string);
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                str = (java.lang.String) obj;
                packageName = context.getPackageName();
                if (packageName == null) {
                    packageName = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding2 = this;
                obj2 = kotlin.Result.constructor-impl(java.lang.Long.valueOf(context.getPackageManager().getPackageInfo(packageName, 0).firstInstallTime));
                if (kotlin.Result.isFailure-impl(obj2)) {
                    obj2 = 0L;
                }
                jLongValue = ((java.lang.Number) obj2).longValue();
                if (str.length() != 0) {
                    java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
                    byte[] bytes = ("zcplay-install-v1|" + str + "|" + jLongValue + "|" + packageName).getBytes(kotlin.text.Charsets.UTF_8);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byte[] bArrDigest = messageDigest.digest(bytes);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDigest);
                    return kotlin.text.StringsKt.take(bytesToHex$shared(bArrDigest), 32);
                }
                return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            java.lang.String str2 = string;
            int i = 0;
            while (true) {
                if (i < str2.length()) {
                    char cCharAt = str2.charAt(i);
                    if (('0' > cCharAt || cCharAt >= ':') && ('a' > cCharAt || cCharAt >= 'g')) {
                        byte[] bArr2 = new byte[16];
                        new java.security.SecureRandom().nextBytes(bArr2);
                        string = bytesToHex$shared(bArr2);
                        kotlin.io.FilesKt.writeText(file, string, kotlin.text.Charsets.UTF_8);
                        try {
                            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                            file.setReadable(false, false);
                            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(file.setReadable(true, true)));
                        } catch (java.lang.Throwable th) {
                            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                        }
                    }
                    i++;
                }
                obj = kotlin.Result.constructor-impl(string);
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                str = (java.lang.String) obj;
                packageName = context.getPackageName();
                if (packageName == null) {
                    packageName = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                try {
                    kotlin.Result.Companion companion6 = kotlin.Result.Companion;
                    com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding3 = this;
                    obj2 = kotlin.Result.constructor-impl(java.lang.Long.valueOf(context.getPackageManager().getPackageInfo(packageName, 0).firstInstallTime));
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion7 = kotlin.Result.Companion;
                    obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
                if (kotlin.Result.isFailure-impl(obj2)) {
                    obj2 = 0L;
                }
                jLongValue = ((java.lang.Number) obj2).longValue();
                if (str.length() != 0 && jLongValue > 0 && packageName.length() != 0) {
                    java.security.MessageDigest messageDigest2 = java.security.MessageDigest.getInstance("SHA-256");
                    byte[] bytes2 = ("zcplay-install-v1|" + str + "|" + jLongValue + "|" + packageName).getBytes(kotlin.text.Charsets.UTF_8);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    byte[] bArrDigest2 = messageDigest2.digest(bytes2);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDigest2);
                    return kotlin.text.StringsKt.take(bytesToHex$shared(bArrDigest2), 32);
                }
                return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion8 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        throw th;
    }

    private final java.lang.String fpCanonPolicy(java.lang.String str) {
        java.lang.String upperCase = kotlin.text.StringsKt.trim(str).toString().toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (kotlin.jvm.internal.Intrinsics.areEqual(upperCase, POLICY_ONCE_PER_VERSION)) {
            return POLICY_ONCE_PER_VERSION;
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(upperCase, POLICY_ONCE_PER_INSTALL)) {
            return POLICY_ONCE_PER_INSTALL;
        }
        return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
    }

    private final boolean fpMatchesRevPolicy(android.content.Context context, java.lang.String str, java.lang.String str2) {
        if (kotlin.jvm.internal.Intrinsics.areEqual(str, POLICY_ONCE_PER_VERSION)) {
            if (str2.length() == 0) {
                return false;
            }
            java.lang.String strFpActiveClientRev = fpActiveClientRev(context);
            return strFpActiveClientRev.length() > 0 && kotlin.jvm.internal.Intrinsics.areEqual(strFpActiveClientRev, str2);
        }
        if (str2.length() <= 0) {
            return true;
        }
        java.lang.String strFpActiveClientRev2 = fpActiveClientRev(context);
        return strFpActiveClientRev2.length() > 0 && kotlin.jvm.internal.Intrinsics.areEqual(strFpActiveClientRev2, str2);
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1104)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1058)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public final java.lang.String fpPublicNodeUid(android.content.Context context) {
        java.lang.String strFpPriorSignedNode;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        java.lang.String strFpOpStableHardwareIdentity = fpOpStableHardwareIdentity(context);
        java.lang.String strFpStableNodeUid = fpStableNodeUid(strFpOpStableHardwareIdentity);
        if (deviceIdentityOverrideForTest == null && stableHardwareIdentityOverrideForTest == null) {
            java.util.List listSplit$default = kotlin.text.StringsKt.split$default(strFpOpStableHardwareIdentity, new char[]{'|'}, false, 0, 6, (java.lang.Object) null);
            if (listSplit$default.size() == 9 && ((((java.lang.CharSequence) listSplit$default.get(1)).length() <= 0 || ((java.lang.CharSequence) listSplit$default.get(2)).length() <= 0 || ((java.lang.CharSequence) kotlin.collections.CollectionsKt.last(listSplit$default)).length() <= 0) && (strFpPriorSignedNode = com.shilapi.xcertplay.media.HubDeviceProof.INSTANCE.fpPriorSignedNode(context)) != null)) {
                return strFpPriorSignedNode;
            }
        }
        return strFpStableNodeUid;
    }

    public final java.lang.String fpOpHardwareHint(android.content.Context context) throws java.security.NoSuchAlgorithmException {
        java.lang.String strJoinToString$default;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        context.getApplicationContext();
        java.lang.String strFpWidevineNodeUniqueUidHex = fpWidevineNodeUniqueUidHex();
        kotlin.jvm.functions.Function0<java.lang.String> function0 = stableHardwareIdentityOverrideForTest;
        if (function0 == null || (strJoinToString$default = (java.lang.String) function0.invoke()) == null) {
            java.lang.String str = android.os.Build.MANUFACTURER;
            java.lang.String str2 = str == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str;
            java.lang.String str3 = android.os.Build.MODEL;
            java.lang.String str4 = str3 == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str3;
            java.lang.String str5 = android.os.Build.DEVICE;
            java.lang.String str6 = str5 == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str5;
            java.lang.String str7 = android.os.Build.HARDWARE;
            java.lang.String str8 = str7 == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str7;
            java.lang.String str9 = android.os.Build.BOARD;
            strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{strFpWidevineNodeUniqueUidHex, str2, str4, str6, str8, str9 == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str9}), "|", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
        }
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
        byte[] bytes = ("zcplay-hw-hint-v1|" + strJoinToString$default).getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDigest);
        return kotlin.text.StringsKt.take(bytesToHex$shared(bArrDigest), 32);
    }

    private final java.lang.String fpStableNodeUid(java.lang.String str) throws java.security.NoSuchAlgorithmException {
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
        byte[] bytes = ("zcplay-stable-device-v2|" + str).getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return kotlin.text.StringsKt.take(bytesToHex$shared(bArrDigest), 32);
    }

    public final java.lang.String recoveryIdentity$shared(android.content.Context app, java.lang.String device) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(app, "app");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
        java.lang.String strFpOpStableHardwareIdentity = fpOpStableHardwareIdentity(app);
        java.util.List listSplit$default = kotlin.text.StringsKt.split$default(strFpOpStableHardwareIdentity, new char[]{'|'}, false, 0, 6, (java.lang.Object) null);
        if (listSplit$default.size() == 9 && kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt.first(listSplit$default), app.getPackageName()) && kotlin.jvm.internal.Intrinsics.areEqual(fpStableNodeUid(strFpOpStableHardwareIdentity), device)) {
            java.lang.String str = (java.lang.String) listSplit$default.get(1);
            java.lang.String str2 = (java.lang.String) listSplit$default.get(2);
            java.lang.String str3 = (java.lang.String) kotlin.collections.CollectionsKt.last(listSplit$default);
            java.lang.String str4 = str2;
            if (new kotlin.text.Regex("[a-fA-F0-9]{1,16}").matches(str4)) {
                for (int i = 0; i < str4.length(); i++) {
                    if (str4.charAt(i) != '0') {
                        if (!kotlin.text.StringsKt.equals(str2, "9774d56d682e549c", true)) {
                            java.lang.String str5 = str3;
                            if (!new kotlin.text.Regex("[a-fA-F0-9]{16}").matches(str5)) {
                                break;
                            }
                            java.lang.String str6 = str;
                            if (str6.length() == 0) {
                                java.util.Locale locale = java.util.Locale.ROOT;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                                java.lang.String lowerCase = str2.toLowerCase(locale);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (android.os.Build.VERSION.SDK_INT < 26 || kotlin.text.StringsKt.trimStart(lowerCase, new char[]{'0'}).length() < 12 || kotlin.text.StringsKt.toSet(lowerCase).size() == 1 || kotlin.collections.SetsKt.setOf(new java.lang.String[]{"0123456789abcdef", "1234567890abcdef", "abcdef0123456789"}).contains(lowerCase) || kotlin.text.StringsKt.toSet(str5).size() == 1) {
                                    return null;
                                }
                            } else if (!new kotlin.text.Regex("[a-fA-F0-9]{32,512}").matches(str6) || kotlin.text.StringsKt.toSet(str6).size() == 1) {
                                break;
                            }
                            return strFpOpStableHardwareIdentity;
                        }
                        break;
                    }
                }
            }
        }
        return null;
    }

    private final java.lang.String fpOpStableHardwareIdentity(android.content.Context context) {
        java.lang.Object obj;
        kotlin.jvm.functions.Function0<java.lang.String> function0 = stableHardwareIdentityOverrideForTest;
        if (function0 != null) {
            return (java.lang.String) function0.invoke();
        }
        kotlin.jvm.functions.Function0<java.lang.String> function1 = deviceIdentityOverrideForTest;
        if (function1 != null) {
            return (java.lang.String) function1.invoke();
        }
        java.lang.String strFpWidevineNodeUniqueUidHex = fpWidevineNodeUniqueUidHex();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            obj = kotlin.Result.constructor-impl(android.provider.Settings.Secure.getString(context.getContentResolver(), "android_id"));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str = (java.lang.String) obj;
        if (str == null) {
            str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String packageName = context.getPackageName();
        if (packageName == null) {
            packageName = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String strSigningCertDigest = signingCertDigest(context, packageName);
        java.lang.String str2 = android.os.Build.MANUFACTURER;
        if (str2 == null) {
            str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String str3 = android.os.Build.MODEL;
        if (str3 == null) {
            str3 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String str4 = android.os.Build.DEVICE;
        if (str4 == null) {
            str4 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String str5 = android.os.Build.HARDWARE;
        if (str5 == null) {
            str5 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String str6 = android.os.Build.BOARD;
        if (str6 == null) {
            str6 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{packageName, strFpWidevineNodeUniqueUidHex, str, str2, str3, str4, str5, str6, strSigningCertDigest}), "|", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
    }

    private final java.lang.String fpWidevineNodeUniqueUidHex() {
        java.lang.Object obj;
        java.lang.Object obj2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            android.media.MediaDrm mediaDrm = new android.media.MediaDrm(WIDEVINE_UUID);
            try {
                byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(propertyByteArray, "getPropertyByteArray(...)");
                java.lang.String strBytesToHex$shared = !(propertyByteArray.length == 0) ? bytesToHex$shared(propertyByteArray) : com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                if (android.os.Build.VERSION.SDK_INT >= 28) {
                    mediaDrm.release();
                } else {
                    mediaDrm.release();
                }
                obj = kotlin.Result.constructor-impl(strBytesToHex$shared);
            } catch (java.lang.Throwable th) {
                if (android.os.Build.VERSION.SDK_INT >= 28) {
                    mediaDrm.release();
                } else {
                    mediaDrm.release();
                }
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        if (!kotlin.Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (java.lang.String) obj2;
    }

    public final void clear(android.content.Context context, java.lang.String extId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(extId, "extId");
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        verifiedCache.remove(extId);
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(fpBindingBlob(context, extId).delete()));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public final java.lang.String sha256Hex(java.io.File file) throws java.security.NoSuchAlgorithmException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
        java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
        try {
            java.io.FileInputStream fileInputStream2 = fileInputStream;
            byte[] bArr = new byte[16384];
            while (true) {
                int i = fileInputStream2.read(bArr);
                if (i > 0) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return bytesToHex$shared(bArrDigest);
                }
            }
        } catch (java.lang.Throwable th) {
            try {
                throw th;
            } catch (java.lang.Throwable th2) {
                kotlin.io.CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final java.lang.String bytesToHex$shared(byte[] bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        java.lang.StringBuilder sb = new java.lang.StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
        }
        java.lang.String string = sb.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.lang.String fpDeriveMacHex(android.content.Context context, java.lang.String str, java.lang.String str2, long j, long j2, java.lang.String str3, java.lang.String str4) throws java.security.NoSuchAlgorithmException, java.security.InvalidKeyException {
        java.lang.String str5;
        java.lang.String str6;
        java.lang.String strFpNodeIdentity = fpNodeIdentity(context);
        java.lang.String str7 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        if (j2 > 0) {
            str5 = "|exp=" + j2;
        } else {
            str5 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if (str3.length() > 0) {
            str6 = "|appv=" + str3;
        } else {
            str6 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if (str4.length() > 0 && !kotlin.jvm.internal.Intrinsics.areEqual(str4, POLICY_STANDARD)) {
            str7 = "|pol=" + str4;
        }
        java.lang.String str8 = "v1|" + str + "|" + str2 + "|" + j + str5 + str6 + str7 + "|" + strFpNodeIdentity;
        javax.crypto.SecretKey secretKeyFpObtainNodeMacTok = fpObtainNodeMacTok(context);
        if (secretKeyFpObtainNodeMacTok == null) {
            return null;
        }
        javax.crypto.Mac mac = javax.crypto.Mac.getInstance("HmacSHA256");
        mac.init(secretKeyFpObtainNodeMacTok);
        byte[] bytes = str8.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDoFinal = mac.doFinal(bytes);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bytesToHex$shared(bArrDoFinal);
    }

    private final java.lang.String fpNodeIdentity(android.content.Context context) {
        java.lang.Object obj;
        java.lang.Object obj2;
        java.lang.Object obj3;
        kotlin.jvm.functions.Function0<java.lang.String> function0 = deviceIdentityOverrideForTest;
        if (function0 != null) {
            return (java.lang.String) function0.invoke();
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            obj = kotlin.Result.constructor-impl(android.provider.Settings.Secure.getString(context.getContentResolver(), "android_id"));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str = (java.lang.String) obj;
        java.lang.String str2 = str == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str;
        java.lang.String packageName = context.getPackageName();
        java.lang.String str3 = packageName == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : packageName;
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding2 = this;
            android.content.pm.ApplicationInfo applicationInfo = context.getApplicationInfo();
            obj2 = kotlin.Result.constructor-impl(applicationInfo != null ? applicationInfo.dataDir : null);
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        java.lang.String str4 = (java.lang.String) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
        java.lang.String str5 = str4 == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str4;
        try {
            kotlin.Result.Companion companion5 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding3 = this;
            obj3 = kotlin.Result.constructor-impl(java.lang.Long.valueOf(context.getPackageManager().getPackageInfo(str3, 0).firstInstallTime));
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        if (kotlin.Result.isFailure-impl(obj3)) {
            obj3 = 0L;
        }
        long jLongValue = ((java.lang.Number) obj3).longValue();
        java.lang.String strSigningCertDigest = signingCertDigest(context, str3);
        java.lang.String str6 = android.os.Build.FINGERPRINT;
        if (str6 == null) {
            str6 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String str7 = android.os.Build.HARDWARE;
        if (str7 == null) {
            str7 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        java.lang.String str8 = android.os.Build.BOARD;
        return kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{str3, str2, str6, str7, str8 == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str8, str5, java.lang.String.valueOf(jLongValue), strSigningCertDigest}), "|", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
    }

    private final java.lang.String signingCertDigest(android.content.Context app, java.lang.String pkg) {
        java.lang.Object obj;
        android.content.pm.Signature[] signingCertificateHistory;
        java.lang.String strTake;
        android.content.pm.Signature signature;
        byte[] byteArray;
        java.lang.Object obj2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            android.content.pm.PackageManager packageManager = app.getPackageManager();
            if (android.os.Build.VERSION.SDK_INT >= 28) {
                android.content.pm.PackageInfo packageInfo = packageManager.getPackageInfo(pkg, 134217728);
                android.content.pm.SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || (signingCertificateHistory = signingInfo.getApkContentsSigners()) == null) {
                    android.content.pm.SigningInfo signingInfo2 = packageInfo.signingInfo;
                    signingCertificateHistory = signingInfo2 != null ? signingInfo2.getSigningCertificateHistory() : null;
                }
            } else {
                signingCertificateHistory = packageManager.getPackageInfo(pkg, 64).signatures;
            }
            if (signingCertificateHistory == null || (signature = (android.content.pm.Signature) kotlin.collections.ArraysKt.firstOrNull(signingCertificateHistory)) == null || (byteArray = signature.toByteArray()) == null) {
                strTake = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            } else {
                byte[] bArrDigest = java.security.MessageDigest.getInstance("SHA-256").digest(byteArray);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                strTake = kotlin.text.StringsKt.take(bytesToHex$shared(bArrDigest), 16);
            }
            obj = kotlin.Result.constructor-impl(strTake);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (!kotlin.Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (java.lang.String) obj2;
    }

    private final javax.crypto.SecretKey fpObtainNodeMacTok(android.content.Context context) {
        java.lang.Object obj;
        java.lang.Object obj2;
        byte[] bytes;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding = this;
            java.security.KeyStore keyStore = java.security.KeyStore.getInstance(KEYSTORE_PROVIDER);
            keyStore.load(null);
            java.security.Key key = keyStore.getKey(KEY_ALIAS, null);
            javax.crypto.SecretKey secretKeyGenerateKey = key instanceof javax.crypto.SecretKey ? (javax.crypto.SecretKey) key : null;
            if (secretKeyGenerateKey == null) {
                javax.crypto.KeyGenerator keyGenerator = javax.crypto.KeyGenerator.getInstance("HmacSHA256", KEYSTORE_PROVIDER);
                keyGenerator.init(new android.security.keystore.KeyGenParameterSpec.Builder(KEY_ALIAS, 12).build());
                secretKeyGenerateKey = keyGenerator.generateKey();
            }
            obj = kotlin.Result.constructor-impl(secretKeyGenerateKey);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        javax.crypto.SecretKey secretKey = (javax.crypto.SecretKey) obj;
        if (secretKey != null) {
            return secretKey;
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            com.shilapi.xcertplay.media.ExtensionDeviceBinding extensionDeviceBinding2 = this;
            java.io.File fileRootDir = rootDir(context);
            if (!fileRootDir.exists()) {
                fileRootDir.mkdirs();
            }
            java.io.File file = new java.io.File(fileRootDir, SALT_FILE);
            if (file.isFile() && file.length() == 32) {
                bytes = kotlin.io.FilesKt.readBytes(file);
            } else {
                bytes = new byte[32];
                new java.security.SecureRandom().nextBytes(bytes);
                kotlin.io.FilesKt.writeBytes(file, bytes);
                try {
                    kotlin.Result.Companion companion4 = kotlin.Result.Companion;
                    file.setReadable(false, false);
                    kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(file.setReadable(true, true)));
                } catch (java.lang.Throwable th2) {
                    kotlin.Result.Companion companion5 = kotlin.Result.Companion;
                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
                }
            }
            java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] bytes2 = fpNodeIdentity(context).getBytes(kotlin.text.Charsets.UTF_8);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            obj2 = kotlin.Result.constructor-impl(new javax.crypto.spec.SecretKeySpec(messageDigest.digest(kotlin.collections.ArraysKt.plus(bytes, bytes2)), "HmacSHA256"));
        } catch (java.lang.Throwable th3) {
            kotlin.Result.Companion companion6 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th3));
        }
        return (javax.crypto.SecretKey) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
    }
}
