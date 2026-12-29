package com.zcplay.shell.runtime;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.zcplay.shell.api.ModuleCategory;
import com.zcplay.shell.api.ModuleDescriptor;
import com.zcplay.shell.api.ModuleReloadMode;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.bouncycastle.i18n.ErrorBundle;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ZkModPackageParser.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003*+,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J(\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u0012J0\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u0012J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!J\u001e\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020!\u0018\u00010#2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J#\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020!\u0018\u00010#2\u0006\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b&J\u0019\u0010'\u001a\u0004\u0018\u00010\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b)R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModPackageParser;", "", "<init>", "()V", "SUPPORTED_SCHEMA_VERSION", "", "MANIFEST_ENTRY", "", "BUNDLE_MANIFEST_ENTRY", "SIGNATURE_ENTRY", "DELEGATED_CERT_ENTRY", "MAX_ENTRIES", "MAX_UNCOMPRESSED_BYTES", "", "MAX_MANIFEST_BYTES", "SAFE_MODULE_ID", "Lkotlin/text/Regex;", "isBundleArchive", "", "file", "Ljava/io/File;", "parseAndVerifyModule", "Lcom/zcplay/shell/runtime/ZkModPackageParser$ParseResult;", "verifier", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier;", "currentShellApi", "allowUnsignedForDev", "parseAndVerifyBundle", "Lcom/zcplay/shell/runtime/ZkModPackageParser$BundleParseResult;", "tempDir", "parseManifest", "Lcom/zcplay/shell/api/ModuleDescriptor;", "manifestBytes", "", "readSafeZipEntries", "", "input", "Ljava/io/InputStream;", "readSafeZipEntries$shell_runtime", "normalizeEntryName", "raw", "normalizeEntryName$shell_runtime", "VerifiedPackage", "ParseResult", "BundleParseResult", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZkModPackageParser {
    public static final String BUNDLE_MANIFEST_ENTRY = "bundle-manifest.json";
    public static final String DELEGATED_CERT_ENTRY = "signing-cert.json";
    public static final String MANIFEST_ENTRY = "manifest.json";
    private static final int MAX_ENTRIES = 1024;
    private static final int MAX_MANIFEST_BYTES = 262144;
    private static final long MAX_UNCOMPRESSED_BYTES = 67108864;
    public static final String SIGNATURE_ENTRY = "SIGNATURE.sig";
    public static final int SUPPORTED_SCHEMA_VERSION = 2;
    public static final ZkModPackageParser INSTANCE = new ZkModPackageParser();
    private static final Regex SAFE_MODULE_ID = new Regex("^[a-z0-9][a-z0-9._-]{1,63}$");

    private ZkModPackageParser() {
    }

    /* JADX INFO: compiled from: ZkModPackageParser.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003JG\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\""}, d2 = {"Lcom/zcplay/shell/runtime/ZkModPackageParser$VerifiedPackage;", "", "descriptor", "Lcom/zcplay/shell/api/ModuleDescriptor;", "manifestRawBytes", "", "signerKeyId", "", "entries", "", "packageSha256", "<init>", "(Lcom/zcplay/shell/api/ModuleDescriptor;[BLjava/lang/String;Ljava/util/Map;Ljava/lang/String;)V", "getDescriptor", "()Lcom/zcplay/shell/api/ModuleDescriptor;", "getManifestRawBytes", "()[B", "getSignerKeyId", "()Ljava/lang/String;", "getEntries", "()Ljava/util/Map;", "getPackageSha256", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class VerifiedPackage {
        private final ModuleDescriptor descriptor;
        private final Map<String, byte[]> entries;
        private final byte[] manifestRawBytes;
        private final String packageSha256;
        private final String signerKeyId;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ VerifiedPackage copy$default(VerifiedPackage verifiedPackage, ModuleDescriptor moduleDescriptor, byte[] bArr, String str, Map map, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                moduleDescriptor = verifiedPackage.descriptor;
            }
            if ((i & 2) != 0) {
                bArr = verifiedPackage.manifestRawBytes;
            }
            if ((i & 4) != 0) {
                str = verifiedPackage.signerKeyId;
            }
            if ((i & 8) != 0) {
                map = verifiedPackage.entries;
            }
            if ((i & 16) != 0) {
                str2 = verifiedPackage.packageSha256;
            }
            String str3 = str2;
            String str4 = str;
            return verifiedPackage.copy(moduleDescriptor, bArr, str4, map, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ModuleDescriptor getDescriptor() {
            return this.descriptor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getManifestRawBytes() {
            return this.manifestRawBytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSignerKeyId() {
            return this.signerKeyId;
        }

        public final Map<String, byte[]> component4() {
            return this.entries;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPackageSha256() {
            return this.packageSha256;
        }

        public final VerifiedPackage copy(ModuleDescriptor descriptor, byte[] manifestRawBytes, String signerKeyId, Map<String, byte[]> entries, String packageSha256) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(manifestRawBytes, "manifestRawBytes");
            Intrinsics.checkNotNullParameter(signerKeyId, "signerKeyId");
            Intrinsics.checkNotNullParameter(entries, "entries");
            Intrinsics.checkNotNullParameter(packageSha256, "packageSha256");
            return new VerifiedPackage(descriptor, manifestRawBytes, signerKeyId, entries, packageSha256);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifiedPackage)) {
                return false;
            }
            VerifiedPackage verifiedPackage = (VerifiedPackage) other;
            return Intrinsics.areEqual(this.descriptor, verifiedPackage.descriptor) && Intrinsics.areEqual(this.manifestRawBytes, verifiedPackage.manifestRawBytes) && Intrinsics.areEqual(this.signerKeyId, verifiedPackage.signerKeyId) && Intrinsics.areEqual(this.entries, verifiedPackage.entries) && Intrinsics.areEqual(this.packageSha256, verifiedPackage.packageSha256);
        }

        public int hashCode() {
            return (((((((this.descriptor.hashCode() * 31) + Arrays.hashCode(this.manifestRawBytes)) * 31) + this.signerKeyId.hashCode()) * 31) + this.entries.hashCode()) * 31) + this.packageSha256.hashCode();
        }

        public String toString() {
            return "VerifiedPackage(descriptor=" + this.descriptor + ", manifestRawBytes=" + Arrays.toString(this.manifestRawBytes) + ", signerKeyId=" + this.signerKeyId + ", entries=" + this.entries + ", packageSha256=" + this.packageSha256 + ")";
        }

        public VerifiedPackage(ModuleDescriptor descriptor, byte[] manifestRawBytes, String signerKeyId, Map<String, byte[]> entries, String packageSha256) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(manifestRawBytes, "manifestRawBytes");
            Intrinsics.checkNotNullParameter(signerKeyId, "signerKeyId");
            Intrinsics.checkNotNullParameter(entries, "entries");
            Intrinsics.checkNotNullParameter(packageSha256, "packageSha256");
            this.descriptor = descriptor;
            this.manifestRawBytes = manifestRawBytes;
            this.signerKeyId = signerKeyId;
            this.entries = entries;
            this.packageSha256 = packageSha256;
        }

        public final ModuleDescriptor getDescriptor() {
            return this.descriptor;
        }

        public final byte[] getManifestRawBytes() {
            return this.manifestRawBytes;
        }

        public final String getSignerKeyId() {
            return this.signerKeyId;
        }

        public final Map<String, byte[]> getEntries() {
            return this.entries;
        }

        public final String getPackageSha256() {
            return this.packageSha256;
        }
    }

    /* JADX INFO: compiled from: ZkModPackageParser.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModPackageParser$ParseResult;", "", "<init>", "()V", "Ok", "Err", "Lcom/zcplay/shell/runtime/ZkModPackageParser$ParseResult$Err;", "Lcom/zcplay/shell/runtime/ZkModPackageParser$ParseResult$Ok;", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class ParseResult {
        public /* synthetic */ ParseResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ZkModPackageParser.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModPackageParser$ParseResult$Ok;", "Lcom/zcplay/shell/runtime/ZkModPackageParser$ParseResult;", "pkg", "Lcom/zcplay/shell/runtime/ZkModPackageParser$VerifiedPackage;", "<init>", "(Lcom/zcplay/shell/runtime/ZkModPackageParser$VerifiedPackage;)V", "getPkg", "()Lcom/zcplay/shell/runtime/ZkModPackageParser$VerifiedPackage;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Ok extends ParseResult {
            private final VerifiedPackage pkg;

            public static /* synthetic */ Ok copy$default(Ok ok, VerifiedPackage verifiedPackage, int i, Object obj) {
                if ((i & 1) != 0) {
                    verifiedPackage = ok.pkg;
                }
                return ok.copy(verifiedPackage);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final VerifiedPackage getPkg() {
                return this.pkg;
            }

            public final Ok copy(VerifiedPackage pkg) {
                Intrinsics.checkNotNullParameter(pkg, "pkg");
                return new Ok(pkg);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Ok) && Intrinsics.areEqual(this.pkg, ((Ok) other).pkg);
            }

            public int hashCode() {
                return this.pkg.hashCode();
            }

            public String toString() {
                return "Ok(pkg=" + this.pkg + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ok(VerifiedPackage pkg) {
                super(null);
                Intrinsics.checkNotNullParameter(pkg, "pkg");
                this.pkg = pkg;
            }

            public final VerifiedPackage getPkg() {
                return this.pkg;
            }
        }

        private ParseResult() {
        }

        /* JADX INFO: compiled from: ZkModPackageParser.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModPackageParser$ParseResult$Err;", "Lcom/zcplay/shell/runtime/ZkModPackageParser$ParseResult;", "reason", "", "moduleId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "getModuleId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Err extends ParseResult {
            private final String moduleId;
            private final String reason;

            public static /* synthetic */ Err copy$default(Err err, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = err.reason;
                }
                if ((i & 2) != 0) {
                    str2 = err.moduleId;
                }
                return err.copy(str, str2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getModuleId() {
                return this.moduleId;
            }

            public final Err copy(String reason, String moduleId) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Err(reason, moduleId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Err)) {
                    return false;
                }
                Err err = (Err) other;
                return Intrinsics.areEqual(this.reason, err.reason) && Intrinsics.areEqual(this.moduleId, err.moduleId);
            }

            public int hashCode() {
                int iHashCode = this.reason.hashCode() * 31;
                String str = this.moduleId;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Err(reason=" + this.reason + ", moduleId=" + this.moduleId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Err(String reason, String str) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
                this.moduleId = str;
            }

            public /* synthetic */ Err(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2);
            }

            public final String getModuleId() {
                return this.moduleId;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: compiled from: ZkModPackageParser.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModPackageParser$BundleParseResult;", "", "<init>", "()V", "Ok", "Err", "Lcom/zcplay/shell/runtime/ZkModPackageParser$BundleParseResult$Err;", "Lcom/zcplay/shell/runtime/ZkModPackageParser$BundleParseResult$Ok;", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class BundleParseResult {
        public /* synthetic */ BundleParseResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ZkModPackageParser.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModPackageParser$BundleParseResult$Ok;", "Lcom/zcplay/shell/runtime/ZkModPackageParser$BundleParseResult;", "bundleId", "", "packages", "", "Lcom/zcplay/shell/runtime/ZkModPackageParser$VerifiedPackage;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getBundleId", "()Ljava/lang/String;", "getPackages", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Ok extends BundleParseResult {
            private final String bundleId;
            private final List<VerifiedPackage> packages;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Ok copy$default(Ok ok, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = ok.bundleId;
                }
                if ((i & 2) != 0) {
                    list = ok.packages;
                }
                return ok.copy(str, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getBundleId() {
                return this.bundleId;
            }

            public final List<VerifiedPackage> component2() {
                return this.packages;
            }

            public final Ok copy(String bundleId, List<VerifiedPackage> packages) {
                Intrinsics.checkNotNullParameter(bundleId, "bundleId");
                Intrinsics.checkNotNullParameter(packages, "packages");
                return new Ok(bundleId, packages);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ok)) {
                    return false;
                }
                Ok ok = (Ok) other;
                return Intrinsics.areEqual(this.bundleId, ok.bundleId) && Intrinsics.areEqual(this.packages, ok.packages);
            }

            public int hashCode() {
                return (this.bundleId.hashCode() * 31) + this.packages.hashCode();
            }

            public String toString() {
                return "Ok(bundleId=" + this.bundleId + ", packages=" + this.packages + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ok(String bundleId, List<VerifiedPackage> packages) {
                super(null);
                Intrinsics.checkNotNullParameter(bundleId, "bundleId");
                Intrinsics.checkNotNullParameter(packages, "packages");
                this.bundleId = bundleId;
                this.packages = packages;
            }

            public final String getBundleId() {
                return this.bundleId;
            }

            public final List<VerifiedPackage> getPackages() {
                return this.packages;
            }
        }

        private BundleParseResult() {
        }

        /* JADX INFO: compiled from: ZkModPackageParser.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModPackageParser$BundleParseResult$Err;", "Lcom/zcplay/shell/runtime/ZkModPackageParser$BundleParseResult;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Err extends BundleParseResult {
            private final String reason;

            public static /* synthetic */ Err copy$default(Err err, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = err.reason;
                }
                return err.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Err copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Err(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Err) && Intrinsics.areEqual(this.reason, ((Err) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Err(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Err(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    public final boolean isBundleArchive(File file) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            Result.Companion companion = Result.INSTANCE;
            ZkModPackageParser zkModPackageParser = this;
            ZipFile zipFile = new ZipFile(file);
            try {
                boolean z = zipFile.getEntry(BUNDLE_MANIFEST_ENTRY) != null;
                CloseableKt.closeFinally(zipFile, null);
                objM511constructorimpl = Result.m511constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(zipFile, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    public static /* synthetic */ ParseResult parseAndVerifyModule$default(ZkModPackageParser zkModPackageParser, File file, ZkModSignatureVerifier zkModSignatureVerifier, int i, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        return zkModPackageParser.parseAndVerifyModule(file, zkModSignatureVerifier, i, z);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01a5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x019d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ParseResult parseAndVerifyModule(File file, ZkModSignatureVerifier verifier, int currentShellApi, boolean allowUnsignedForDev) {
        String signerKeyId;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        int i = 2;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        if (!file.isFile() || file.length() <= 0) {
            return new ParseResult.Err("empty-package", objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
        }
        Map<String, byte[]> mapFpScanGuardedZipEntries = fpScanGuardedZipEntries(file);
        if (mapFpScanGuardedZipEntries == null) {
            return new ParseResult.Err("invalid-zip-archive", str, i, objArr9 == true ? 1 : 0);
        }
        byte[] bArr = mapFpScanGuardedZipEntries.get(MANIFEST_ENTRY);
        if (bArr == null) {
            return new ParseResult.Err("manifest-missing", objArr8 == true ? 1 : 0, i, objArr7 == true ? 1 : 0);
        }
        if (bArr.length > 262144) {
            return new ParseResult.Err("manifest-too-large", objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0);
        }
        ModuleDescriptor manifest = parseManifest(bArr);
        if (manifest == null) {
            return new ParseResult.Err("manifest-invalid", objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
        }
        if (currentShellApi < manifest.getMinShellApi() || (manifest.getMaxShellApi() > 0 && currentShellApi > manifest.getMaxShellApi())) {
            return new ParseResult.Err("incompatible-shell-api", manifest.getId());
        }
        if (allowUnsignedForDev) {
            signerKeyId = "dev-unsigned";
        } else {
            byte[] bArr2 = mapFpScanGuardedZipEntries.get(SIGNATURE_ENTRY);
            if (bArr2 == null) {
                return new ParseResult.Err("signature-missing", manifest.getId());
            }
            ZkModSignatureVerifier.VerifyResult verifyResultVerify = verifier.verify(bArr, bArr2, mapFpScanGuardedZipEntries.get(DELEGATED_CERT_ENTRY));
            if (!(verifyResultVerify instanceof ZkModSignatureVerifier.VerifyResult.Valid)) {
                if (!(verifyResultVerify instanceof ZkModSignatureVerifier.VerifyResult.Invalid)) {
                    throw new NoWhenBranchMatchedException();
                }
                return new ParseResult.Err(((ZkModSignatureVerifier.VerifyResult.Invalid) verifyResultVerify).getReason(), manifest.getId());
            }
            signerKeyId = ((ZkModSignatureVerifier.VerifyResult.Valid) verifyResultVerify).getSignerKeyId();
        }
        String str2 = signerKeyId;
        if (manifest.getFilesSha256().isEmpty()) {
            return new ParseResult.Err("manifest-files-empty", manifest.getId());
        }
        for (Map.Entry<String, String> entry : manifest.getFilesSha256().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String strNormalizeEntryName$shell_runtime = normalizeEntryName$shell_runtime(key);
            if (strNormalizeEntryName$shell_runtime == null) {
                return new ParseResult.Err("unsafe-manifest-file-path", manifest.getId());
            }
            byte[] bArr3 = mapFpScanGuardedZipEntries.get(strNormalizeEntryName$shell_runtime);
            if (bArr3 == null) {
                return new ParseResult.Err("missing-declared-file:" + strNormalizeEntryName$shell_runtime, manifest.getId());
            }
            if (!StringsKt.equals(StringsKt.trim((CharSequence) StringsKt.removePrefix(value, (CharSequence) "sha256:")).toString(), ZkModSignatureVerifier.INSTANCE.sha256Hex(bArr3), true)) {
                return new ParseResult.Err("file-sha256-mismatch:" + strNormalizeEntryName$shell_runtime, manifest.getId());
            }
        }
        for (String str3 : mapFpScanGuardedZipEntries.keySet()) {
            int iHashCode = str3.hashCode();
            if (iHashCode != -1707673686) {
                if (iHashCode != 460735099) {
                    if (iHashCode != 1068596551 || !str3.equals(MANIFEST_ENTRY)) {
                        if (!StringsKt.endsWith$default(str3, ".dex", false, 2, (Object) null) || StringsKt.endsWith$default(str3, ".so", false, 2, (Object) null)) {
                            if (!manifest.getFilesSha256().keySet().contains(str3)) {
                                return new ParseResult.Err("undeclared-executable:" + str3, manifest.getId());
                            }
                        }
                    }
                } else if (str3.equals(SIGNATURE_ENTRY)) {
                    continue;
                } else {
                    if (!StringsKt.endsWith$default(str3, ".dex", false, 2, (Object) null)) {
                    }
                    if (!manifest.getFilesSha256().keySet().contains(str3)) {
                        return new ParseResult.Err("undeclared-executable:" + str3, manifest.getId());
                    }
                }
            } else if (str3.equals(DELEGATED_CERT_ENTRY)) {
                continue;
            } else {
                if (!StringsKt.endsWith$default(str3, ".dex", false, 2, (Object) null)) {
                }
                if (!manifest.getFilesSha256().keySet().contains(str3)) {
                    return new ParseResult.Err("undeclared-executable:" + str3, manifest.getId());
                }
            }
        }
        return new ParseResult.Ok(new VerifiedPackage(manifest, bArr, str2, mapFpScanGuardedZipEntries, ZkModSignatureVerifier.INSTANCE.sha256Hex(file)));
    }

    public static /* synthetic */ BundleParseResult parseAndVerifyBundle$default(ZkModPackageParser zkModPackageParser, File file, ZkModSignatureVerifier zkModSignatureVerifier, int i, File file2, boolean z, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z = false;
        }
        return zkModPackageParser.parseAndVerifyBundle(file, zkModSignatureVerifier, i, file2, z);
    }

    public final BundleParseResult parseAndVerifyBundle(File file, ZkModSignatureVerifier verifier, int currentShellApi, File tempDir, boolean allowUnsignedForDev) throws IOException {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(verifier, "verifier");
        Intrinsics.checkNotNullParameter(tempDir, "tempDir");
        Map<String, byte[]> mapFpScanGuardedZipEntries = fpScanGuardedZipEntries(file);
        if (mapFpScanGuardedZipEntries == null) {
            return new BundleParseResult.Err("invalid-bundle-zip");
        }
        byte[] bArr = mapFpScanGuardedZipEntries.get(BUNDLE_MANIFEST_ENTRY);
        if (bArr == null) {
            return new BundleParseResult.Err("bundle-manifest-missing");
        }
        if (!allowUnsignedForDev) {
            byte[] bArr2 = mapFpScanGuardedZipEntries.get(SIGNATURE_ENTRY);
            if (bArr2 == null) {
                return new BundleParseResult.Err("bundle-signature-missing");
            }
            if (!(verifier.verify(bArr, bArr2, mapFpScanGuardedZipEntries.get(DELEGATED_CERT_ENTRY)) instanceof ZkModSignatureVerifier.VerifyResult.Valid)) {
                return new BundleParseResult.Err("bundle-signature-invalid");
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ZkModPackageParser zkModPackageParser = this;
            objM511constructorimpl = Result.m511constructorimpl(new JSONObject(new String(bArr, Charsets.UTF_8)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) objM511constructorimpl;
        if (jSONObject == null) {
            return new BundleParseResult.Err("bundle-manifest-invalid");
        }
        String strOptString = jSONObject.optString("bundleId");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String string = StringsKt.trim((CharSequence) strOptString).toString();
        if (string.length() == 0) {
            string = "bundle";
        }
        String str = string;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("modules");
        if (jSONArrayOptJSONArray == null) {
            return new BundleParseResult.Err("bundle-modules-missing");
        }
        if (jSONArrayOptJSONArray.length() == 0) {
            return new BundleParseResult.Err("bundle-modules-empty");
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        int length = jSONArrayOptJSONArray.length();
        int i = 0;
        while (i < length) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                return new BundleParseResult.Err("bundle-entry-invalid");
            }
            String strNormalizeEntryName$shell_runtime = normalizeEntryName$shell_runtime(jSONObjectOptJSONObject.optString("file"));
            if (strNormalizeEntryName$shell_runtime == null) {
                return new BundleParseResult.Err("bundle-entry-unsafe-path");
            }
            byte[] bArr3 = mapFpScanGuardedZipEntries.get(strNormalizeEntryName$shell_runtime);
            if (bArr3 == null) {
                return new BundleParseResult.Err("bundle-entry-missing:" + strNormalizeEntryName$shell_runtime);
            }
            String strOptString2 = jSONObjectOptJSONObject.optString("sha256");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String string2 = StringsKt.trim((CharSequence) StringsKt.removePrefix(strOptString2, (CharSequence) "sha256:")).toString();
            if (string2.length() > 0 && !StringsKt.equals(string2, ZkModSignatureVerifier.INSTANCE.sha256Hex(bArr3), true)) {
                return new BundleParseResult.Err("bundle-entry-sha256-mismatch:" + strNormalizeEntryName$shell_runtime);
            }
            File fileCreateTempFile = File.createTempFile("zkmod-sub-", ".zkmod", tempDir);
            try {
                Intrinsics.checkNotNull(fileCreateTempFile);
                FilesKt.writeBytes(fileCreateTempFile, bArr3);
                ParseResult andVerifyModule = parseAndVerifyModule(fileCreateTempFile, verifier, currentShellApi, allowUnsignedForDev);
                if (!(andVerifyModule instanceof ParseResult.Ok)) {
                    if (!(andVerifyModule instanceof ParseResult.Err)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    BundleParseResult.Err err = new BundleParseResult.Err("bundle-module-failed:" + ((ParseResult.Err) andVerifyModule).getReason());
                    fileCreateTempFile.delete();
                    return err;
                }
                arrayList.add(((ParseResult.Ok) andVerifyModule).getPkg());
                fileCreateTempFile.delete();
                i++;
                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
            } catch (Throwable th2) {
                fileCreateTempFile.delete();
                throw th2;
            }
        }
        return new BundleParseResult.Ok(str, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e3  */
    public final ModuleDescriptor parseManifest(byte[] manifestBytes) {
        Object obj;
        Object objM511constructorimpl;
        Object obj2;
        ZkModPackageParser zkModPackageParser = this;
        Intrinsics.checkNotNullParameter(manifestBytes, "manifestBytes");
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(new String(manifestBytes, Charsets.UTF_8));
            int iOptInt = jSONObject.optInt("schemaVersion", -1);
            if (iOptInt != 2) {
                return null;
            }
            String strOptString = jSONObject.optString(TtmlNode.ATTR_ID);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String string = StringsKt.trim((CharSequence) strOptString).toString();
            if (!SAFE_MODULE_ID.matches(string)) {
                return null;
            }
            String strOptString2 = jSONObject.optString("version");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String string2 = StringsKt.trim((CharSequence) strOptString2).toString();
            int iOptInt2 = jSONObject.optInt("versionCode", -1);
            if (string2.length() != 0 && iOptInt2 > 0) {
                int i = 1;
                int iOptInt3 = jSONObject.optInt("minShellApi", 1);
                int iOptInt4 = jSONObject.optInt("maxShellApi", 0);
                int iOptInt5 = jSONObject.optInt("minKernelApi", 0);
                String strOptString3 = jSONObject.optString("entryClass");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String string3 = StringsKt.trim((CharSequence) strOptString3).toString();
                ModuleCategory moduleCategoryFromWire = ModuleCategory.INSTANCE.fromWire(jSONObject.optString("category"));
                if (moduleCategoryFromWire != ModuleCategory.DEPS && string3.length() == 0) {
                    return null;
                }
                obj = null;
                try {
                    ModuleReloadMode moduleReloadModeFromWire = ModuleReloadMode.INSTANCE.fromWire(jSONObject.optString("reloadMode"));
                    boolean zOptBoolean = jSONObject.optBoolean("licenseRequired", moduleCategoryFromWire == ModuleCategory.EXTENSION);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dependsOn");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            linkedHashMap = linkedHashMap;
                            int iOptInt6 = jSONObjectOptJSONObject.optInt(next, i);
                            Regex regex = SAFE_MODULE_ID;
                            Intrinsics.checkNotNull(next);
                            jSONObjectOptJSONObject = jSONObjectOptJSONObject;
                            if (regex.matches(next)) {
                                if (iOptInt6 >= 1) {
                                    linkedHashMap.put(next, Integer.valueOf(iOptInt6));
                                }
                                i = 1;
                            } else {
                                i = 1;
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("files");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            LinkedHashMap linkedHashMap4 = linkedHashMap3;
                            String strNormalizeEntryName$shell_runtime = zkModPackageParser.normalizeEntryName$shell_runtime(next2);
                            if (strNormalizeEntryName$shell_runtime == null) {
                                return null;
                            }
                            String strOptString4 = jSONObjectOptJSONObject2.optString(next2);
                            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                            String string4 = StringsKt.trim((CharSequence) strOptString4).toString();
                            if (string4.length() == 0) {
                                return null;
                            }
                            linkedHashMap4.put(strNormalizeEntryName$shell_runtime, string4);
                            zkModPackageParser = this;
                            linkedHashMap3 = linkedHashMap4;
                        }
                    }
                    LinkedHashMap linkedHashMap5 = linkedHashMap3;
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("abis");
                    if (jSONArrayOptJSONArray != null) {
                        int length = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length; i2++) {
                            String strOptString5 = jSONArrayOptJSONArray.optString(i2);
                            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                            String string5 = StringsKt.trim((CharSequence) strOptString5).toString();
                            if (string5.length() > 0) {
                                arrayList.add(string5);
                            }
                        }
                    }
                    String strOptString6 = jSONObject.optString(ErrorBundle.SUMMARY_ENTRY);
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    objM511constructorimpl = Result.m511constructorimpl(new ModuleDescriptor(iOptInt, string, moduleCategoryFromWire, string2, iOptInt2, iOptInt3, iOptInt4, iOptInt5, string3, moduleReloadModeFromWire, zOptBoolean, linkedHashMap2, linkedHashMap5, arrayList, StringsKt.trim((CharSequence) strOptString6).toString()));
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m517isFailureimpl(objM511constructorimpl)) {
                    obj2 = obj;
                } else {
                    obj2 = objM511constructorimpl;
                }
                return (ModuleDescriptor) obj2;
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
        Result.Companion companion3 = Result.INSTANCE;
        objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            obj2 = obj;
        } else {
            obj2 = objM511constructorimpl;
        }
        return (ModuleDescriptor) obj2;
    }

    private final Map<String, byte[]> fpScanGuardedZipEntries(File file) {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ZkModPackageParser zkModPackageParser = this;
            objM511constructorimpl = Result.m511constructorimpl(readSafeZipEntries$shell_runtime(new FileInputStream(file)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = null;
        }
        return (Map) objM511constructorimpl;
    }

    public final Map<String, byte[]> readSafeZipEntries$shell_runtime(InputStream input) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(input, "input");
        try {
            Result.Companion companion = Result.INSTANCE;
            ZkModPackageParser zkModPackageParser = this;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ZipInputStream zipInputStream = new ZipInputStream(input);
            try {
                ZipInputStream zipInputStream2 = zipInputStream;
                byte[] bArr = new byte[16384];
                long j = 0;
                int i = 0;
                while (true) {
                    ZipEntry nextEntry = zipInputStream2.getNextEntry();
                    if (nextEntry != null) {
                        if (!nextEntry.isDirectory()) {
                            i++;
                            if (i > 1024) {
                                CloseableKt.closeFinally(zipInputStream, null);
                                return null;
                            }
                            String strNormalizeEntryName$shell_runtime = normalizeEntryName$shell_runtime(nextEntry.getName());
                            if (strNormalizeEntryName$shell_runtime != null) {
                                if (!linkedHashMap.containsKey(strNormalizeEntryName$shell_runtime)) {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    while (true) {
                                        int i2 = zipInputStream2.read(bArr);
                                        if (i2 <= 0) {
                                            linkedHashMap.put(strNormalizeEntryName$shell_runtime, byteArrayOutputStream.toByteArray());
                                            break;
                                        }
                                        j += (long) i2;
                                        if (j > 67108864) {
                                            CloseableKt.closeFinally(zipInputStream, null);
                                            return null;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i2);
                                    }
                                } else {
                                    CloseableKt.closeFinally(zipInputStream, null);
                                    return null;
                                }
                            } else {
                                CloseableKt.closeFinally(zipInputStream, null);
                                return null;
                            }
                        }
                    } else {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipInputStream, null);
                        objM511constructorimpl = Result.m511constructorimpl(linkedHashMap);
                        break;
                    }
                    Result.Companion companion2 = Result.INSTANCE;
                    objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(zipInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th3));
        }
        return (Map) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
    }

    public final String normalizeEntryName$shell_runtime(String raw) {
        String str = raw;
        if (str != null && !StringsKt.isBlank(str)) {
            String strTrimStart = StringsKt.trimStart(StringsKt.replace$default(raw, '\\', '/', false, 4, (Object) null), '/');
            String str2 = strTrimStart;
            if (str2.length() != 0 && !StringsKt.endsWith$default(strTrimStart, "/", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) str2, (char) 0, false, 2, (Object) null)) {
                List<String> listSplit$default = StringsKt.split$default((CharSequence) str2, new char[]{'/'}, false, 0, 6, (Object) null);
                if (!(listSplit$default instanceof Collection) || !listSplit$default.isEmpty()) {
                    for (String str3 : listSplit$default) {
                        if (str3.length() == 0 || Intrinsics.areEqual(str3, ".") || Intrinsics.areEqual(str3, "..")) {
                            return null;
                        }
                    }
                }
                return CollectionsKt.joinToString$default(listSplit$default, "/", null, null, 0, null, null, 62, null);
            }
        }
        return null;
    }
}
