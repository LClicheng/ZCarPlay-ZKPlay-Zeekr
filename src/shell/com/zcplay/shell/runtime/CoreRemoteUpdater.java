package com.zcplay.shell.runtime;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.media.MediaDrm;
import android.os.Build;
import android.provider.Settings;
import androidx.media3.common.C;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.zcplay.shell.api.ModuleDescriptor;
import com.zcplay.shell.api.ModuleInstallResult;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import javax.jmdns.impl.constants.DNSConstants;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONObject;

/* JADX INFO: compiled from: CoreRemoteUpdater.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0012\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002()B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\fJ8\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\"\u0010\u0017\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0005J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u001aJ\u0018\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\fH\u0002J\b\u0010\u001e\u001a\u00020\fH\u0002J\u0010\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\fH\u0002J\u0010\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0002J\u0010\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020'H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/zcplay/shell/runtime/CoreRemoteUpdater;", "", "<init>", "()V", "CONNECT_TIMEOUT_MS", "", "READ_TIMEOUT_MS", "WIDEVINE_UUID", "Ljava/util/UUID;", "checkLatest", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult;", "baseUrl", "", "channel", "currentVersionCode", "currentSha256", "checkLatestWithDevice", "context", "Landroid/content/Context;", "downloadAndInstall", "Lcom/zcplay/shell/api/ModuleInstallResult;", "release", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;", "downloadAndInstallWithDevice", "fromVersionCode", "resolveStableDeviceId", "resolveStableDeviceId$shell_runtime", "signingCertDigest", "app", "pkg", "resolveDeviceModel", "resolveAppVersion", "parseErrorDetail", TtmlNode.TAG_BODY, "fallback", "enc", "value", "bytesToHex", "bytes", "", "CoreReleaseInfo", "CheckResult", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CoreRemoteUpdater {
    private static final int CONNECT_TIMEOUT_MS = 10000;
    private static final int READ_TIMEOUT_MS = 30000;
    public static final CoreRemoteUpdater INSTANCE = new CoreRemoteUpdater();
    private static final UUID WIDEVINE_UUID = new UUID(-1301668207276963122L, -6645017420763422227L);

    public final CheckResult checkLatestWithDevice(Context context, String baseUrl, String channel, int currentVersionCode, String currentSha256) {
        return new CheckResult.UpToDate(currentVersionCode, null);
    }

    public final ModuleInstallResult downloadAndInstallWithDevice(Context context, CoreReleaseInfo release, int fromVersionCode) {
        return new ModuleInstallResult.Rejected("offline-disabled", null);
    }

    private CoreRemoteUpdater() {
    }

    /* JADX INFO: compiled from: CoreRemoteUpdater.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\u00032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u00020\bHÖ\u0001J\t\u00104\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00065"}, d2 = {"Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;", "", "available", "", "updateNeeded", "version", "", "versionCode", "", "channel", "minShellApi", "sha256", "sizeBytes", "", "releaseNotes", "downloadUrl", "sameVersionRebuild", "forceSync", "<init>", "(ZZLjava/lang/String;ILjava/lang/String;ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZ)V", "getAvailable", "()Z", "getUpdateNeeded", "getVersion", "()Ljava/lang/String;", "getVersionCode", "()I", "getChannel", "getMinShellApi", "getSha256", "getSizeBytes", "()J", "getReleaseNotes", "getDownloadUrl", "getSameVersionRebuild", "getForceSync", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class CoreReleaseInfo {
        private final boolean available;
        private final String channel;
        private final String downloadUrl;
        private final boolean forceSync;
        private final int minShellApi;
        private final String releaseNotes;
        private final boolean sameVersionRebuild;
        private final String sha256;
        private final long sizeBytes;
        private final boolean updateNeeded;
        private final String version;
        private final int versionCode;

        public static /* synthetic */ CoreReleaseInfo copy$default(CoreReleaseInfo coreReleaseInfo, boolean z, boolean z2, String str, int i, String str2, int i2, String str3, long j, String str4, String str5, boolean z3, boolean z4, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = coreReleaseInfo.available;
            }
            return coreReleaseInfo.copy(z, (i3 & 2) != 0 ? coreReleaseInfo.updateNeeded : z2, (i3 & 4) != 0 ? coreReleaseInfo.version : str, (i3 & 8) != 0 ? coreReleaseInfo.versionCode : i, (i3 & 16) != 0 ? coreReleaseInfo.channel : str2, (i3 & 32) != 0 ? coreReleaseInfo.minShellApi : i2, (i3 & 64) != 0 ? coreReleaseInfo.sha256 : str3, (i3 & 128) != 0 ? coreReleaseInfo.sizeBytes : j, (i3 & 256) != 0 ? coreReleaseInfo.releaseNotes : str4, (i3 & 512) != 0 ? coreReleaseInfo.downloadUrl : str5, (i3 & 1024) != 0 ? coreReleaseInfo.sameVersionRebuild : z3, (i3 & 2048) != 0 ? coreReleaseInfo.forceSync : z4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getAvailable() {
            return this.available;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getDownloadUrl() {
            return this.downloadUrl;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final boolean getSameVersionRebuild() {
            return this.sameVersionRebuild;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final boolean getForceSync() {
            return this.forceSync;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getUpdateNeeded() {
            return this.updateNeeded;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getVersionCode() {
            return this.versionCode;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getChannel() {
            return this.channel;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getMinShellApi() {
            return this.minShellApi;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getSizeBytes() {
            return this.sizeBytes;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getReleaseNotes() {
            return this.releaseNotes;
        }

        public final CoreReleaseInfo copy(boolean available, boolean updateNeeded, String version, int versionCode, String channel, int minShellApi, String sha256, long sizeBytes, String releaseNotes, String downloadUrl, boolean sameVersionRebuild, boolean forceSync) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            Intrinsics.checkNotNullParameter(releaseNotes, "releaseNotes");
            Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            return new CoreReleaseInfo(available, updateNeeded, version, versionCode, channel, minShellApi, sha256, sizeBytes, releaseNotes, downloadUrl, sameVersionRebuild, forceSync);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CoreReleaseInfo)) {
                return false;
            }
            CoreReleaseInfo coreReleaseInfo = (CoreReleaseInfo) other;
            return this.available == coreReleaseInfo.available && this.updateNeeded == coreReleaseInfo.updateNeeded && Intrinsics.areEqual(this.version, coreReleaseInfo.version) && this.versionCode == coreReleaseInfo.versionCode && Intrinsics.areEqual(this.channel, coreReleaseInfo.channel) && this.minShellApi == coreReleaseInfo.minShellApi && Intrinsics.areEqual(this.sha256, coreReleaseInfo.sha256) && this.sizeBytes == coreReleaseInfo.sizeBytes && Intrinsics.areEqual(this.releaseNotes, coreReleaseInfo.releaseNotes) && Intrinsics.areEqual(this.downloadUrl, coreReleaseInfo.downloadUrl) && this.sameVersionRebuild == coreReleaseInfo.sameVersionRebuild && this.forceSync == coreReleaseInfo.forceSync;
        }

        public int hashCode() {
            return (((((((((((((((((((((Boolean.hashCode(this.available) * 31) + Boolean.hashCode(this.updateNeeded)) * 31) + this.version.hashCode()) * 31) + Integer.hashCode(this.versionCode)) * 31) + this.channel.hashCode()) * 31) + Integer.hashCode(this.minShellApi)) * 31) + this.sha256.hashCode()) * 31) + Long.hashCode(this.sizeBytes)) * 31) + this.releaseNotes.hashCode()) * 31) + this.downloadUrl.hashCode()) * 31) + Boolean.hashCode(this.sameVersionRebuild)) * 31) + Boolean.hashCode(this.forceSync);
        }

        public String toString() {
            return "CoreReleaseInfo(available=" + this.available + ", updateNeeded=" + this.updateNeeded + ", version=" + this.version + ", versionCode=" + this.versionCode + ", channel=" + this.channel + ", minShellApi=" + this.minShellApi + ", sha256=" + this.sha256 + ", sizeBytes=" + this.sizeBytes + ", releaseNotes=" + this.releaseNotes + ", downloadUrl=" + this.downloadUrl + ", sameVersionRebuild=" + this.sameVersionRebuild + ", forceSync=" + this.forceSync + ")";
        }

        public CoreReleaseInfo(boolean z, boolean z2, String version, int i, String channel, int i2, String sha256, long j, String releaseNotes, String downloadUrl, boolean z3, boolean z4) {
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            Intrinsics.checkNotNullParameter(releaseNotes, "releaseNotes");
            Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
            this.available = z;
            this.updateNeeded = z2;
            this.version = version;
            this.versionCode = i;
            this.channel = channel;
            this.minShellApi = i2;
            this.sha256 = sha256;
            this.sizeBytes = j;
            this.releaseNotes = releaseNotes;
            this.downloadUrl = downloadUrl;
            this.sameVersionRebuild = z3;
            this.forceSync = z4;
        }

        public /* synthetic */ CoreReleaseInfo(boolean z, boolean z2, String str, int i, String str2, int i2, String str3, long j, String str4, String str5, boolean z3, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, z2, str, i, str2, i2, str3, j, str4, str5, (i3 & 1024) != 0 ? false : z3, (i3 & 2048) != 0 ? false : z4);
        }

        public final boolean getAvailable() {
            return this.available;
        }

        public final boolean getUpdateNeeded() {
            return this.updateNeeded;
        }

        public final String getVersion() {
            return this.version;
        }

        public final int getVersionCode() {
            return this.versionCode;
        }

        public final String getChannel() {
            return this.channel;
        }

        public final int getMinShellApi() {
            return this.minShellApi;
        }

        public final String getSha256() {
            return this.sha256;
        }

        public final long getSizeBytes() {
            return this.sizeBytes;
        }

        public final String getReleaseNotes() {
            return this.releaseNotes;
        }

        public final String getDownloadUrl() {
            return this.downloadUrl;
        }

        public final boolean getSameVersionRebuild() {
            return this.sameVersionRebuild;
        }

        public final boolean getForceSync() {
            return this.forceSync;
        }
    }

    /* JADX INFO: compiled from: CoreRemoteUpdater.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult;", "", "<init>", "()V", "UpToDate", "UpdateAvailable", "Failed", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult$Failed;", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult$UpToDate;", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult$UpdateAvailable;", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class CheckResult {
        public /* synthetic */ CheckResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: CoreRemoteUpdater.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult$UpToDate;", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult;", "currentVersionCode", "", "latest", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;", "<init>", "(ILcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;)V", "getCurrentVersionCode", "()I", "getLatest", "()Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpToDate extends CheckResult {
            private final int currentVersionCode;
            private final CoreReleaseInfo latest;

            public static /* synthetic */ UpToDate copy$default(UpToDate upToDate, int i, CoreReleaseInfo coreReleaseInfo, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = upToDate.currentVersionCode;
                }
                if ((i2 & 2) != 0) {
                    coreReleaseInfo = upToDate.latest;
                }
                return upToDate.copy(i, coreReleaseInfo);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCurrentVersionCode() {
                return this.currentVersionCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final CoreReleaseInfo getLatest() {
                return this.latest;
            }

            public final UpToDate copy(int currentVersionCode, CoreReleaseInfo latest) {
                return new UpToDate(currentVersionCode, latest);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpToDate)) {
                    return false;
                }
                UpToDate upToDate = (UpToDate) other;
                return this.currentVersionCode == upToDate.currentVersionCode && Intrinsics.areEqual(this.latest, upToDate.latest);
            }

            public int hashCode() {
                int iHashCode = Integer.hashCode(this.currentVersionCode) * 31;
                CoreReleaseInfo coreReleaseInfo = this.latest;
                return iHashCode + (coreReleaseInfo == null ? 0 : coreReleaseInfo.hashCode());
            }

            public String toString() {
                return "UpToDate(currentVersionCode=" + this.currentVersionCode + ", latest=" + this.latest + ")";
            }

            public UpToDate(int i, CoreReleaseInfo coreReleaseInfo) {
                super(null);
                this.currentVersionCode = i;
                this.latest = coreReleaseInfo;
            }

            public final int getCurrentVersionCode() {
                return this.currentVersionCode;
            }

            public final CoreReleaseInfo getLatest() {
                return this.latest;
            }
        }

        private CheckResult() {
        }

        /* JADX INFO: compiled from: CoreRemoteUpdater.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult$UpdateAvailable;", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult;", "release", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;", "<init>", "(Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;)V", "getRelease", "()Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CoreReleaseInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UpdateAvailable extends CheckResult {
            private final CoreReleaseInfo release;

            public static /* synthetic */ UpdateAvailable copy$default(UpdateAvailable updateAvailable, CoreReleaseInfo coreReleaseInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    coreReleaseInfo = updateAvailable.release;
                }
                return updateAvailable.copy(coreReleaseInfo);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final CoreReleaseInfo getRelease() {
                return this.release;
            }

            public final UpdateAvailable copy(CoreReleaseInfo release) {
                Intrinsics.checkNotNullParameter(release, "release");
                return new UpdateAvailable(release);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateAvailable) && Intrinsics.areEqual(this.release, ((UpdateAvailable) other).release);
            }

            public int hashCode() {
                return this.release.hashCode();
            }

            public String toString() {
                return "UpdateAvailable(release=" + this.release + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateAvailable(CoreReleaseInfo release) {
                super(null);
                Intrinsics.checkNotNullParameter(release, "release");
                this.release = release;
            }

            public final CoreReleaseInfo getRelease() {
                return this.release;
            }
        }

        /* JADX INFO: compiled from: CoreRemoteUpdater.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult$Failed;", "Lcom/zcplay/shell/runtime/CoreRemoteUpdater$CheckResult;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Failed extends CheckResult {
            private final String reason;

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.reason;
                }
                return failed.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Failed copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Failed(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.reason, ((Failed) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Failed(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    public static /* synthetic */ CheckResult checkLatest$default(CoreRemoteUpdater coreRemoteUpdater, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = ZCarPlayShellConfig.DEFAULT_HUB_BASE_URL;
        }
        if ((i2 & 2) != 0) {
            str2 = ZCarPlayShellConfig.DEFAULT_CHANNEL;
        }
        if ((i2 & 4) != 0) {
            ModuleDescriptor moduleDescriptorActiveCoreDescriptor = CoreBootLoader.INSTANCE.activeCoreDescriptor();
            i = moduleDescriptorActiveCoreDescriptor != null ? moduleDescriptorActiveCoreDescriptor.getVersionCode() : 0;
        }
        if ((i2 & 8) != 0) {
            str3 = CoreBootLoader.INSTANCE.activeCoreSha256();
        }
        return coreRemoteUpdater.checkLatest(str, str2, i, str3);
    }

    public final CheckResult checkLatest(String baseUrl, String channel, int currentVersionCode, String currentSha256) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(currentSha256, "currentSha256");
        return checkLatestWithDevice(null, baseUrl, channel, currentVersionCode, currentSha256);
    }

    public static /* synthetic */ CheckResult checkLatestWithDevice$default(CoreRemoteUpdater coreRemoteUpdater, Context context, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = ZCarPlayShellConfig.DEFAULT_HUB_BASE_URL;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = ZCarPlayShellConfig.DEFAULT_CHANNEL;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            ModuleDescriptor moduleDescriptorActiveCoreDescriptor = CoreBootLoader.INSTANCE.activeCoreDescriptor();
            i = moduleDescriptorActiveCoreDescriptor != null ? moduleDescriptorActiveCoreDescriptor.getVersionCode() : 0;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str3 = CoreBootLoader.INSTANCE.activeCoreSha256();
        }
        return coreRemoteUpdater.checkLatestWithDevice(context, str4, str5, i3, str3);
    }

    public final ModuleInstallResult downloadAndInstall(CoreReleaseInfo release) {
        Intrinsics.checkNotNullParameter(release, "release");
        return downloadAndInstallWithDevice$default(this, null, release, 0, 4, null);
    }

    public static /* synthetic */ ModuleInstallResult downloadAndInstallWithDevice$default(CoreRemoteUpdater coreRemoteUpdater, Context context, CoreReleaseInfo coreReleaseInfo, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            ModuleDescriptor moduleDescriptorActiveCoreDescriptor = CoreBootLoader.INSTANCE.activeCoreDescriptor();
            i = moduleDescriptorActiveCoreDescriptor != null ? moduleDescriptorActiveCoreDescriptor.getVersionCode() : 0;
        }
        return coreRemoteUpdater.downloadAndInstallWithDevice(context, coreReleaseInfo, i);
    }

    private static final void downloadAndInstallWithDevice$lambda$10$add(StringBuilder sb, Ref.CharRef charRef, String str, String str2) {
        if (str2.length() == 0) {
            return;
        }
        sb.append(charRef.element).append(str).append('=').append(INSTANCE.enc(str2));
        charRef.element = Typography.amp;
    }

    public final String resolveStableDeviceId$shell_runtime(Context context) {
        Object objM511constructorimpl;
        Object objM511constructorimpl2;
        Object objM511constructorimpl3;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreRemoteUpdater coreRemoteUpdater = this;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            try {
                Result.Companion companion2 = Result.INSTANCE;
                MediaDrm mediaDrm = new MediaDrm(WIDEVINE_UUID);
                try {
                    byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
                    Intrinsics.checkNotNullExpressionValue(propertyByteArray, "getPropertyByteArray(...)");
                    String strBytesToHex = !(propertyByteArray.length == 0) ? bytesToHex(propertyByteArray) : "";
                    if (Build.VERSION.SDK_INT >= 28) {
                        mediaDrm.release();
                    } else {
                        mediaDrm.release();
                    }
                    objM511constructorimpl2 = Result.m511constructorimpl(strBytesToHex);
                } catch (Throwable th) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        mediaDrm.release();
                    } else {
                        mediaDrm.release();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                objM511constructorimpl2 = Result.m511constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl2)) {
                objM511constructorimpl2 = "";
            }
            String str = (String) objM511constructorimpl2;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                objM511constructorimpl3 = Result.m511constructorimpl(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            } catch (Throwable th3) {
                Result.Companion companion5 = Result.INSTANCE;
                objM511constructorimpl3 = Result.m511constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m517isFailureimpl(objM511constructorimpl3)) {
                objM511constructorimpl3 = null;
            }
            String str2 = (String) objM511constructorimpl3;
            if (str2 == null) {
                str2 = "";
            }
            String packageName = context.getPackageName();
            if (packageName == null) {
                packageName = "";
            }
            String strSigningCertDigest = signingCertDigest(context, packageName);
            String[] strArr = new String[9];
            strArr[0] = packageName;
            strArr[1] = str;
            strArr[2] = str2;
            String str3 = Build.MANUFACTURER;
            if (str3 == null) {
                str3 = "";
            }
            strArr[3] = str3;
            String str4 = Build.MODEL;
            if (str4 == null) {
                str4 = "";
            }
            strArr[4] = str4;
            String str5 = Build.DEVICE;
            if (str5 == null) {
                str5 = "";
            }
            strArr[5] = str5;
            String str6 = Build.HARDWARE;
            if (str6 == null) {
                str6 = "";
            }
            strArr[6] = str6;
            String str7 = Build.BOARD;
            if (str7 == null) {
                str7 = "";
            }
            strArr[7] = str7;
            strArr[8] = strSigningCertDigest;
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) strArr), "|", null, null, 0, null, null, 62, null);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = ("zcplay-stable-device-v2|" + strJoinToString$default).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Intrinsics.checkNotNull(bArrDigest);
            objM511constructorimpl = Result.m511constructorimpl(StringsKt.take(bytesToHex(bArrDigest), 32));
        } catch (Throwable th4) {
            Result.Companion companion6 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th4));
        }
        return (String) (Result.m517isFailureimpl(objM511constructorimpl) ? "" : objM511constructorimpl);
    }

    private final String signingCertDigest(Context app, String pkg) {
        Object objM511constructorimpl;
        Signature[] signingCertificateHistory;
        String strTake;
        Signature signature;
        byte[] byteArray;
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreRemoteUpdater coreRemoteUpdater = this;
            PackageManager packageManager = app.getPackageManager();
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo packageInfo = packageManager.getPackageInfo(pkg, C.BUFFER_FLAG_FIRST_SAMPLE);
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || (signingCertificateHistory = signingInfo.getApkContentsSigners()) == null) {
                    SigningInfo signingInfo2 = packageInfo.signingInfo;
                    signingCertificateHistory = signingInfo2 != null ? signingInfo2.getSigningCertificateHistory() : null;
                }
            } else {
                signingCertificateHistory = packageManager.getPackageInfo(pkg, 64).signatures;
            }
            if (signingCertificateHistory == null || (signature = (Signature) ArraysKt.firstOrNull(signingCertificateHistory)) == null || (byteArray = signature.toByteArray()) == null) {
                strTake = "";
            } else {
                byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray);
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                strTake = StringsKt.take(bytesToHex(bArrDigest), 16);
            }
            objM511constructorimpl = Result.m511constructorimpl(strTake);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m517isFailureimpl(objM511constructorimpl) ? "" : objM511constructorimpl);
    }

    private final String fpLocateNodeModel() {
        String[] strArr = new String[2];
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        strArr[0] = StringsKt.trim((CharSequence) str).toString();
        String str2 = Build.MODEL;
        strArr[1] = StringsKt.trim((CharSequence) (str2 != null ? str2 : "")).toString();
        List listListOf = CollectionsKt.listOf((Object[]) strArr);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return StringsKt.take(CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList), " ", null, null, 0, null, null, 62, null), DNSConstants.KNOWN_ANSWER_TTL);
    }

    private final String fpLocateClientRev(Context context) {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            CoreRemoteUpdater coreRemoteUpdater = this;
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str == null) {
                str = "";
            }
            objM511constructorimpl = Result.m511constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m517isFailureimpl(objM511constructorimpl) ? "" : objM511constructorimpl);
    }

    private final String fpDecodeFaultInfo(String str, String str2) {
        Object objM511constructorimpl;
        String string = StringsKt.trim((CharSequence) str).toString();
        if (StringsKt.startsWith$default(string, "{", false, 2, (Object) null)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                CoreRemoteUpdater coreRemoteUpdater = this;
                objM511constructorimpl = Result.m511constructorimpl(new JSONObject(string).optString("detail", ""));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            Object obj = Result.m517isFailureimpl(objM511constructorimpl) ? "" : objM511constructorimpl;
            Intrinsics.checkNotNullExpressionValue(obj, "getOrDefault(...)");
            String string2 = StringsKt.trim((CharSequence) obj).toString();
            if (string2.length() > 0) {
                return string2;
            }
        }
        return str2;
    }

    private final String enc(String value) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(value, "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }

    private final String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
        }
        return sb.toString();
    }
}
