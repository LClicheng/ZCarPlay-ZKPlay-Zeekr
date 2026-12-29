package com.zcplay.shell.runtime;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ZkModSignatureVerifier.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0003\u001d\u001e\u001fB%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zcplay/shell/runtime/ZkModSignatureVerifier;", "", "trustedRootPublicKeysDer", "", "", "nowMillis", "Lkotlin/Function0;", "", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "rootKeys", "Lkotlin/Pair;", "", "Ljava/security/PublicKey;", "verify", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$VerifyResult;", "manifestBytes", "signatureBytes", "delegatedCertBytes", "verifyDelegatedCertificate", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$DelegatedCertResult;", "certBytes", "extractSignatureDer", "bytes", "verifyEcdsa", "", "publicKey", "data", "signatureDer", "VerifyResult", "DelegatedCertResult", "Companion", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZkModSignatureVerifier {
    public static final String ALGORITHM_ECDSA_P256 = "SHA256withECDSA";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function0<Long> nowMillis;
    private final List<Pair<String, PublicKey>> rootKeys;
    private final List<byte[]> trustedRootPublicKeysDer;

    public final VerifyResult verify(byte[] manifestBytes, byte[] signatureBytes, byte[] delegatedCertBytes) {
        Intrinsics.checkNotNullParameter(manifestBytes, "manifestBytes");
        Intrinsics.checkNotNullParameter(signatureBytes, "signatureBytes");
        if (manifestBytes.length == 0 || signatureBytes.length == 0) {
            return new VerifyResult.Invalid("empty-signature");
        }
        byte[] sigDer = fpPeelSignatureDer(signatureBytes);
        if (sigDer == null || sigDer.length == 0) {
            return new VerifyResult.Invalid("invalid-signature-format");
        }
        if (delegatedCertBytes != null && delegatedCertBytes.length > 0) {
            DelegatedCertResult certRes = fpConfirmDelegatedCertificate(delegatedCertBytes);
            if (certRes instanceof DelegatedCertResult.Err) {
                return new VerifyResult.Invalid(((DelegatedCertResult.Err) certRes).getReason());
            }
            DelegatedCertResult.Ok ok = (DelegatedCertResult.Ok) certRes;
            if (fpConfirmEcdsa(ok.getPublicKey(), manifestBytes, sigDer)) {
                return new VerifyResult.Valid(ok.getKeyId(), true);
            }
            return new VerifyResult.Invalid("delegated-signature-mismatch");
        }
        for (Pair<String, PublicKey> pair : this.rootKeys) {
            if (fpConfirmEcdsa(pair.component2(), manifestBytes, sigDer)) {
                return new VerifyResult.Valid(pair.component1(), false);
            }
        }
        return new VerifyResult.Invalid("signature-mismatch");
    }

    public ZkModSignatureVerifier(List<byte[]> trustedRootPublicKeysDer, Function0<Long> nowMillis) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(trustedRootPublicKeysDer, "trustedRootPublicKeysDer");
        Intrinsics.checkNotNullParameter(nowMillis, "nowMillis");
        this.trustedRootPublicKeysDer = trustedRootPublicKeysDer;
        this.nowMillis = nowMillis;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : trustedRootPublicKeysDer) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            byte[] bArr = (byte[]) obj;
            try {
                Result.Companion companion = Result.INSTANCE;
                ZkModSignatureVerifier zkModSignatureVerifier = this;
                Companion companion2 = INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(TuplesKt.to("root-" + i2 + "-" + StringsKt.take(companion2.sha256Hex(bArr), 12), companion2.decodeEcPublicKey(bArr)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
            }
            Pair pair = (Pair) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
            if (pair != null) {
                arrayList.add(pair);
            }
            i = i2;
        }
        this.rootKeys = arrayList;
    }

    public /* synthetic */ ZkModSignatureVerifier(List list, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? new Function0() { // from class: com.zcplay.shell.runtime.ZkModSignatureVerifier$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(System.currentTimeMillis());
            }
        } : function0);
    }

    /* JADX INFO: compiled from: ZkModSignatureVerifier.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$VerifyResult;", "", "<init>", "()V", "Valid", "Invalid", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$VerifyResult$Invalid;", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$VerifyResult$Valid;", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class VerifyResult {
        public /* synthetic */ VerifyResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ZkModSignatureVerifier.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$VerifyResult$Valid;", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$VerifyResult;", "signerKeyId", "", "delegated", "", "<init>", "(Ljava/lang/String;Z)V", "getSignerKeyId", "()Ljava/lang/String;", "getDelegated", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Valid extends VerifyResult {
            private final boolean delegated;
            private final String signerKeyId;

            public static /* synthetic */ Valid copy$default(Valid valid, String str, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = valid.signerKeyId;
                }
                if ((i & 2) != 0) {
                    z = valid.delegated;
                }
                return valid.copy(str, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSignerKeyId() {
                return this.signerKeyId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getDelegated() {
                return this.delegated;
            }

            public final Valid copy(String signerKeyId, boolean delegated) {
                Intrinsics.checkNotNullParameter(signerKeyId, "signerKeyId");
                return new Valid(signerKeyId, delegated);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Valid)) {
                    return false;
                }
                Valid valid = (Valid) other;
                return Intrinsics.areEqual(this.signerKeyId, valid.signerKeyId) && this.delegated == valid.delegated;
            }

            public int hashCode() {
                return (this.signerKeyId.hashCode() * 31) + Boolean.hashCode(this.delegated);
            }

            public String toString() {
                return "Valid(signerKeyId=" + this.signerKeyId + ", delegated=" + this.delegated + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Valid(String signerKeyId, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(signerKeyId, "signerKeyId");
                this.signerKeyId = signerKeyId;
                this.delegated = z;
            }

            public final boolean getDelegated() {
                return this.delegated;
            }

            public final String getSignerKeyId() {
                return this.signerKeyId;
            }
        }

        private VerifyResult() {
        }

        /* JADX INFO: compiled from: ZkModSignatureVerifier.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$VerifyResult$Invalid;", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$VerifyResult;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Invalid extends VerifyResult {
            private final String reason;

            public static /* synthetic */ Invalid copy$default(Invalid invalid, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = invalid.reason;
                }
                return invalid.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Invalid copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Invalid(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Invalid) && Intrinsics.areEqual(this.reason, ((Invalid) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Invalid(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Invalid(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    public static /* synthetic */ VerifyResult verify$default(ZkModSignatureVerifier zkModSignatureVerifier, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, Object obj) {
        if ((i & 4) != 0) {
            bArr3 = null;
        }
        return zkModSignatureVerifier.verify(bArr, bArr2, bArr3);
    }

    /* JADX INFO: compiled from: ZkModSignatureVerifier.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$DelegatedCertResult;", "", "<init>", "()V", "Ok", "Err", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$DelegatedCertResult$Err;", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$DelegatedCertResult$Ok;", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class DelegatedCertResult {
        public /* synthetic */ DelegatedCertResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ZkModSignatureVerifier.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$DelegatedCertResult$Ok;", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$DelegatedCertResult;", "keyId", "", "publicKey", "Ljava/security/PublicKey;", "<init>", "(Ljava/lang/String;Ljava/security/PublicKey;)V", "getKeyId", "()Ljava/lang/String;", "getPublicKey", "()Ljava/security/PublicKey;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Ok extends DelegatedCertResult {
            private final String keyId;
            private final PublicKey publicKey;

            public static /* synthetic */ Ok copy$default(Ok ok, String str, PublicKey publicKey, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = ok.keyId;
                }
                if ((i & 2) != 0) {
                    publicKey = ok.publicKey;
                }
                return ok.copy(str, publicKey);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getKeyId() {
                return this.keyId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final PublicKey getPublicKey() {
                return this.publicKey;
            }

            public final Ok copy(String keyId, PublicKey publicKey) {
                Intrinsics.checkNotNullParameter(keyId, "keyId");
                Intrinsics.checkNotNullParameter(publicKey, "publicKey");
                return new Ok(keyId, publicKey);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ok)) {
                    return false;
                }
                Ok ok = (Ok) other;
                return Intrinsics.areEqual(this.keyId, ok.keyId) && Intrinsics.areEqual(this.publicKey, ok.publicKey);
            }

            public int hashCode() {
                return (this.keyId.hashCode() * 31) + this.publicKey.hashCode();
            }

            public String toString() {
                return "Ok(keyId=" + this.keyId + ", publicKey=" + this.publicKey + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Ok(String keyId, PublicKey publicKey) {
                super(null);
                Intrinsics.checkNotNullParameter(keyId, "keyId");
                Intrinsics.checkNotNullParameter(publicKey, "publicKey");
                this.keyId = keyId;
                this.publicKey = publicKey;
            }

            public final String getKeyId() {
                return this.keyId;
            }

            public final PublicKey getPublicKey() {
                return this.publicKey;
            }
        }

        private DelegatedCertResult() {
        }

        /* JADX INFO: compiled from: ZkModSignatureVerifier.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$DelegatedCertResult$Err;", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$DelegatedCertResult;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Err extends DelegatedCertResult {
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

    private final DelegatedCertResult fpConfirmDelegatedCertificate(byte[] bArr) {
        DelegatedCertResult.Err errM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ZkModSignatureVerifier zkModSignatureVerifier = this;
            JSONObject jSONObject = new JSONObject(new String(bArr, Charsets.UTF_8));
            String strOptString = jSONObject.optString("keyId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String string = StringsKt.trim((CharSequence) strOptString).toString();
            if (string.length() == 0) {
                return new DelegatedCertResult.Err("cert-missing-key-id");
            }
            String str = string;
            String strOptString2 = jSONObject.optString("publicKeySpkiBase64");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String string2 = StringsKt.trim((CharSequence) strOptString2).toString();
            String strOptString3 = jSONObject.optString("rootSignatureBase64");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String string3 = StringsKt.trim((CharSequence) strOptString3).toString();
            long jOptLong = jSONObject.optLong("notBeforeMs", 0L);
            long jOptLong2 = jSONObject.optLong("notAfterMs", 0L);
            if (string2.length() != 0 && string3.length() != 0) {
                long jLongValue = this.nowMillis.invoke().longValue();
                if (jOptLong > 0 && jLongValue < jOptLong) {
                    return new DelegatedCertResult.Err("cert-not-yet-valid");
                }
                if (jOptLong2 > 0 && jLongValue > jOptLong2) {
                    return new DelegatedCertResult.Err("cert-expired");
                }
                byte[] bytes = ("zkmod-cert-v1|" + str + "|" + jOptLong + "|" + jOptLong2 + "|" + string2).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrDecodeBase64 = INSTANCE.decodeBase64(string3);
                List<Pair<String, PublicKey>> list = this.rootKeys;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!fpConfirmEcdsa((PublicKey) ((Pair) it.next()).component2(), bytes, bArrDecodeBase64));
                    Companion companion2 = INSTANCE;
                    errM511constructorimpl = Result.m511constructorimpl(new DelegatedCertResult.Ok(str, companion2.decodeEcPublicKey(companion2.decodeBase64(string2))));
                    if (Result.m514exceptionOrNullimpl(errM511constructorimpl) != null) {
                        errM511constructorimpl = new DelegatedCertResult.Err("cert-parse-failed");
                    }
                    return (DelegatedCertResult) errM511constructorimpl;
                }
                return new DelegatedCertResult.Err("cert-root-signature-invalid");
            }
            return new DelegatedCertResult.Err("cert-missing-fields");
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            errM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final byte[] fpPeelSignatureDer(byte[] bArr) {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ZkModSignatureVerifier zkModSignatureVerifier = this;
            String string = StringsKt.trim((CharSequence) new String(bArr, Charsets.UTF_8)).toString();
            if (StringsKt.startsWith$default(string, "{", false, 2, (Object) null)) {
                String strOptString = new JSONObject(string).optString("signatureBase64");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string2 = StringsKt.trim((CharSequence) strOptString).toString();
                bArr = string2.length() == 0 ? null : INSTANCE.decodeBase64(string2);
            } else if (bArr.length < 8 || bArr[0] != 48) {
                bArr = INSTANCE.decodeBase64(string);
            }
            objM511constructorimpl = Result.m511constructorimpl(bArr);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        return (byte[]) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
    }

    private final boolean fpConfirmEcdsa(PublicKey publicKey, byte[] bArr, byte[] bArr2) {
        Object objM511constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ZkModSignatureVerifier zkModSignatureVerifier = this;
            Signature signature = Signature.getInstance(ALGORITHM_ECDSA_P256);
            signature.initVerify(publicKey);
            signature.update(bArr);
            objM511constructorimpl = Result.m511constructorimpl(Boolean.valueOf(signature.verify(bArr2)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = false;
        }
        return ((Boolean) objM511constructorimpl).booleanValue();
    }

    /* JADX INFO: compiled from: ZkModSignatureVerifier.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ*\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\tJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/zcplay/shell/runtime/ZkModSignatureVerifier$Companion;", "", "<init>", "()V", "ALGORITHM_ECDSA_P256", "", "decodeEcPublicKey", "Ljava/security/PublicKey;", "spkiDer", "", "sha256Hex", "bytes", "file", "Ljava/io/File;", "input", "Ljava/io/InputStream;", "fromBase64RootKeys", "Lcom/zcplay/shell/runtime/ZkModSignatureVerifier;", "primarySpkiBase64", "backupSpkiBase64", "nowMillis", "Lkotlin/Function0;", "", "decodeBase64", "encodeBase64", "data", "base64Value", "", "ch", "", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int fpBase64Val(char c) {
            if ('A' <= c && c < '[') {
                return c - 'A';
            }
            if ('a' <= c && c < '{') {
                return c - 'G';
            }
            if ('0' <= c && c < ':') {
                return c + 4;
            }
            if (c == '+' || c == '-') {
                return 62;
            }
            return (c == '/' || c == '_') ? 63 : -1;
        }

        private Companion() {
        }

        public final PublicKey decodeEcPublicKey(byte[] spkiDer) throws InvalidKeySpecException {
            Intrinsics.checkNotNullParameter(spkiDer, "spkiDer");
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(spkiDer));
            Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
            return publicKeyGeneratePublic;
        }

        static final CharSequence sha256Hex$lambda$0(byte b) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final String sha256Hex(byte[] bytes) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
            return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.zcplay.shell.runtime.ZkModSignatureVerifier$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ZkModSignatureVerifier.Companion.sha256Hex$lambda$0(((Byte) obj).byteValue());
                }
            }, 30, (Object) null);
        }

        public final String sha256Hex(File file) throws IOException {
            Intrinsics.checkNotNullParameter(file, "file");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                String strSha256Hex = sha256Hex(fileInputStream);
                CloseableKt.closeFinally(fileInputStream, null);
                return strSha256Hex;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        }

        public final String sha256Hex(InputStream input) throws NoSuchAlgorithmException, IOException {
            Intrinsics.checkNotNullParameter(input, "input");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bArr = new byte[16384];
            while (true) {
                int i = input.read(bArr);
                if (i > 0) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.zcplay.shell.runtime.ZkModSignatureVerifier$Companion$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZkModSignatureVerifier.Companion.sha256Hex$lambda$1(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
                }
            }
        }

        static final CharSequence sha256Hex$lambda$1(byte b) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ZkModSignatureVerifier fromBase64RootKeys$default(Companion companion, String str, String str2, Function0 function0, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                function0 = new Function0() { // from class: com.zcplay.shell.runtime.ZkModSignatureVerifier$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Long.valueOf(System.currentTimeMillis());
                    }
                };
            }
            return companion.fromBase64RootKeys(str, str2, function0);
        }

        public final ZkModSignatureVerifier fromBase64RootKeys(String primarySpkiBase64, String backupSpkiBase64, Function0<Long> nowMillis) {
            Intrinsics.checkNotNullParameter(primarySpkiBase64, "primarySpkiBase64");
            Intrinsics.checkNotNullParameter(nowMillis, "nowMillis");
            List listCreateListBuilder = CollectionsKt.createListBuilder();
            String str = primarySpkiBase64;
            if (!StringsKt.isBlank(str)) {
                listCreateListBuilder.add(ZkModSignatureVerifier.INSTANCE.decodeBase64(StringsKt.trim((CharSequence) str).toString()));
            }
            String str2 = backupSpkiBase64;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                listCreateListBuilder.add(ZkModSignatureVerifier.INSTANCE.decodeBase64(StringsKt.trim((CharSequence) str2).toString()));
            }
            return new ZkModSignatureVerifier(CollectionsKt.build(listCreateListBuilder), nowMillis);
        }

        public final byte[] decodeBase64(String input) {
            Intrinsics.checkNotNullParameter(input, "input");
            StringBuilder sb = new StringBuilder(input.length());
            int length = input.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = input.charAt(i);
                if (!CharsKt.isWhitespace(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            if (string.length() == 0) {
                return new byte[0];
            }
            if (string.length() % 4 != 0) {
                throw new IllegalArgumentException("Invalid Base64 length".toString());
            }
            byte[] bArr = new byte[(string.length() / 4) * 3];
            int i2 = 0;
            for (int i3 = 0; i3 < string.length(); i3 += 4) {
                int iFpBase64Val = fpBase64Val(string.charAt(i3));
                int iFpBase64Val2 = fpBase64Val(string.charAt(i3 + 1));
                char cCharAt2 = string.charAt(i3 + 2);
                char cCharAt3 = string.charAt(i3 + 3);
                int iFpBase64Val3 = cCharAt2 == '=' ? 0 : fpBase64Val(cCharAt2);
                int iFpBase64Val4 = cCharAt3 == '=' ? 0 : fpBase64Val(cCharAt3);
                if (iFpBase64Val < 0 || iFpBase64Val2 < 0 || iFpBase64Val3 < 0 || iFpBase64Val4 < 0) {
                    throw new IllegalArgumentException("Invalid Base64 char".toString());
                }
                int i4 = (iFpBase64Val << 18) | (iFpBase64Val2 << 12) | (iFpBase64Val3 << 6) | iFpBase64Val4;
                int i5 = i2 + 1;
                bArr[i2] = (byte) ((i4 >> 16) & 255);
                if (cCharAt2 != '=') {
                    bArr[i5] = (byte) ((i4 >> 8) & 255);
                    i5 = i2 + 2;
                }
                if (cCharAt3 != '=') {
                    i2 = i5 + 1;
                    bArr[i5] = (byte) (i4 & 255);
                } else {
                    i2 = i5;
                }
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i2);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            return bArrCopyOf;
        }

        public final String encodeBase64(byte[] data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (data.length == 0) {
                return "";
            }
            StringBuilder sb = new StringBuilder(((data.length + 2) / 3) * 4);
            for (int i = 0; i < data.length; i += 3) {
                int i2 = data[i] & 255;
                int i3 = i + 1;
                boolean z = i3 < data.length;
                int i4 = i + 2;
                boolean z2 = i4 < data.length;
                int i5 = (i2 << 16) | ((z ? data[i3] & 255 : 0) << 8) | (z2 ? data[i4] & 255 : 0);
                sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i5 >> 18) & 63));
                sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i5 >> 12) & 63));
                char cCharAt = '=';
                sb.append(z ? "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt((i5 >> 6) & 63) : '=');
                if (z2) {
                    cCharAt = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".charAt(i5 & 63);
                }
                sb.append(cCharAt);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }
}
