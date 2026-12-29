package com.shilapi.xcertplay.mfi;

/* JADX INFO: compiled from: RemoteMfiAuthenticationClient.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 82\u00020\u0001:\u0003678B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0002J\u0010\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0019H\u0002J\u0018\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0006H\u0002J*\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u00032\u0006\u0010)\u001a\u00020*H\u0002J\"\u0010+\u001a\u00020,2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0003H\u0002J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/H\u0002J\u0018\u00100\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u0003H\u0002J\u0010\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u0003H\u0002J\u0010\u00104\u001a\u00020*2\u0006\u00105\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u00069"}, d2 = {"Lcom/shilapi/xcertplay/mfi/RemoteMfiAuthenticationClient;", "Lcom/shilapi/xcertplay/mfi/MfiAuthenticator;", "serverAddress", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "token", "connectTimeoutMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readTimeoutMillis", "maximumAttempts", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "baseAddress", "bearerToken", "operationLock", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "certificateInfo", "Lcom/shilapi/xcertplay/mfi/RemoteMfiAuthenticationClient$CertificateInfo;", "reset", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "protocolMajor", "certificateType", "Lcom/shilapi/xcertplay/mfi/MfiCertificateType;", "getCertificateType", "()Lcom/shilapi/xcertplay/mfi/MfiCertificateType;", "readCertificate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maximumOutputLength", "baaCertificates", "Lcom/shilapi/xcertplay/mfi/BaaCertificatePair;", "signChallenge", "challenge", "loadCertificateInfo", "parseBaaCertificatePackage", "encoded", "readU32", "bytes", "offset", "request", "method", "path", "requestBody", "retry", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "execute", "Lcom/shilapi/xcertplay/mfi/RemoteMfiAuthenticationClient$HttpResponse;", "readUtf8Limited", "input", "Ljava/io/InputStream;", "decodeBase64", "field", "decodeSha256", "hex", "isRetryable", "statusCode", "CertificateInfo", "HttpResponse", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RemoteMfiAuthenticationClient implements com.shilapi.xcertplay.mfi.MfiAuthenticator {
    private static final int BAA_PACKAGE_HEADER_BYTES = 8;
    private static final java.lang.String CERTIFICATE_PATH = "/mfi/certificate";
    private static final int DEFAULT_CONNECT_TIMEOUT_MILLIS = 5000;
    private static final int DEFAULT_MAXIMUM_ATTEMPTS = 2;
    private static final int DEFAULT_READ_TIMEOUT_MILLIS = 10000;
    private static final java.lang.String JSON_CONTENT_TYPE = "application/json; charset=utf-8";
    private static final int MAXIMUM_CHALLENGE_BYTES = 128;
    private static final int MAXIMUM_HTTP_BODY_BYTES = 2097152;
    private static final int MAXIMUM_RESPONSE_BYTES = 65525;
    private static final int MINIMUM_CHALLENGE_BYTES = 1;
    private static final java.lang.String RESET_PATH = "/mfi/reset";
    private static final int SHA256_BYTES = 32;
    private static final int SHA256_HEX_LENGTH = 64;
    private static final java.lang.String SIGN_PATH = "/mfi/sign";
    private final java.lang.String baseAddress;
    private final java.lang.String bearerToken;
    private com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo certificateInfo;
    private final int connectTimeoutMillis;
    private final int maximumAttempts;
    private final java.lang.Object operationLock;
    private final int readTimeoutMillis;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.Companion INSTANCE = new com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.Companion(null);
    private static final kotlin.text.Regex IPV4_LITERAL = new kotlin.text.Regex("(0|[1-9]\\d{0,2})(\\.(0|[1-9]\\d{0,2})){3}");

    private final boolean fpVerifyRetryable(int i) {
        if (i == 408 || i == 429) {
            return true;
        }
        return 500 <= i && i < 600;
    }

    public RemoteMfiAuthenticationClient(java.lang.String str, java.lang.String str2, int i, int i2, int i3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "serverAddress");
        this.connectTimeoutMillis = i;
        this.readTimeoutMillis = i2;
        this.maximumAttempts = i3;
        java.lang.String strTrimEnd = kotlin.text.StringsKt.trimEnd(kotlin.text.StringsKt.trim(str).toString(), new char[]{'/'});
        this.baseAddress = strTrimEnd;
        this.bearerToken = (str2 == null || str2.length() <= 0) ? null : str2;
        this.operationLock = new java.lang.Object();
        if (strTrimEnd.length() <= 0) {
            throw new java.lang.IllegalArgumentException("Remote MFI server address must not be blank".toString());
        }
        if (!kotlin.text.StringsKt.startsWith$default(strTrimEnd, "http://", false, 2, (java.lang.Object) null) && !kotlin.text.StringsKt.startsWith$default(strTrimEnd, "https://", false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("Remote MFI server address must use http:// or https://".toString());
        }
        if (!kotlin.text.StringsKt.startsWith$default(strTrimEnd, "https://", false, 2, (java.lang.Object) null)) {
            com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.Companion companion = INSTANCE;
            if (!companion.isPrivateNetworkHost$shared(companion.fpPeerOf(strTrimEnd))) {
                throw new java.lang.IllegalArgumentException("Remote MFI server address must use https:// unless the host is on a private network".toString());
            }
        }
        if (i <= 0) {
            throw new java.lang.IllegalArgumentException("connectTimeoutMillis must be positive".toString());
        }
        if (i2 <= 0) {
            throw new java.lang.IllegalArgumentException("readTimeoutMillis must be positive".toString());
        }
        if (i3 <= 0) {
            throw new java.lang.IllegalArgumentException("maximumAttempts must be positive".toString());
        }
    }

    public /* synthetic */ RemoteMfiAuthenticationClient(java.lang.String str, java.lang.String str2, int i, int i2, int i3, int i4, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i4 & 2) != 0 ? null : str2, (i4 & 4) != 0 ? 5000 : i, (i4 & 8) != 0 ? 10000 : i2, (i4 & 16) != 0 ? 2 : i3);
    }

    /* JADX INFO: compiled from: RemoteMfiAuthenticationClient.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/mfi/RemoteMfiAuthenticationClient$CertificateInfo;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "type", "Lcom/shilapi/xcertplay/mfi/MfiCertificateType;", "protocolMajor", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "wireCertificate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "iap2Certificate", "baaCertificates", "Lcom/shilapi/xcertplay/mfi/BaaCertificatePair;", "<init>", "(Lcom/shilapi/xcertplay/mfi/MfiCertificateType;I[B[BLcom/shilapi/xcertplay/mfi/BaaCertificatePair;)V", "getType", "()Lcom/shilapi/xcertplay/mfi/MfiCertificateType;", "getProtocolMajor", "()I", "getWireCertificate", "()[B", "getIap2Certificate", "getBaaCertificates", "()Lcom/shilapi/xcertplay/mfi/BaaCertificatePair;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class CertificateInfo {
        private final com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificates;
        private final byte[] iap2Certificate;
        private final int protocolMajor;
        private final com.shilapi.xcertplay.mfi.MfiCertificateType type;
        private final byte[] wireCertificate;

        public static /* synthetic */ com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo copy$default(com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo certificateInfo, com.shilapi.xcertplay.mfi.MfiCertificateType mfiCertificateType, int i, byte[] bArr, byte[] bArr2, com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificatePair, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                mfiCertificateType = certificateInfo.type;
            }
            if ((i2 & 2) != 0) {
                i = certificateInfo.protocolMajor;
            }
            if ((i2 & 4) != 0) {
                bArr = certificateInfo.wireCertificate;
            }
            if ((i2 & 8) != 0) {
                bArr2 = certificateInfo.iap2Certificate;
            }
            if ((i2 & 16) != 0) {
                baaCertificatePair = certificateInfo.baaCertificates;
            }
            com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificatePair2 = baaCertificatePair;
            byte[] bArr3 = bArr;
            return certificateInfo.copy(mfiCertificateType, i, bArr3, bArr2, baaCertificatePair2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.mfi.MfiCertificateType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getProtocolMajor() {
            return this.protocolMajor;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getWireCertificate() {
            return this.wireCertificate;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getIap2Certificate() {
            return this.iap2Certificate;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final com.shilapi.xcertplay.mfi.BaaCertificatePair getBaaCertificates() {
            return this.baaCertificates;
        }

        public final com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo copy(com.shilapi.xcertplay.mfi.MfiCertificateType type, int protocolMajor, byte[] wireCertificate, byte[] iap2Certificate, com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificates) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(wireCertificate, "wireCertificate");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iap2Certificate, "iap2Certificate");
            return new com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo(type, protocolMajor, wireCertificate, iap2Certificate, baaCertificates);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo)) {
                return false;
            }
            com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo certificateInfo = (com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo) other;
            return this.type == certificateInfo.type && this.protocolMajor == certificateInfo.protocolMajor && kotlin.jvm.internal.Intrinsics.areEqual(this.wireCertificate, certificateInfo.wireCertificate) && kotlin.jvm.internal.Intrinsics.areEqual(this.iap2Certificate, certificateInfo.iap2Certificate) && kotlin.jvm.internal.Intrinsics.areEqual(this.baaCertificates, certificateInfo.baaCertificates);
        }

        public int hashCode() {
            int iHashCode = ((((((this.type.hashCode() * 31) + java.lang.Integer.hashCode(this.protocolMajor)) * 31) + java.util.Arrays.hashCode(this.wireCertificate)) * 31) + java.util.Arrays.hashCode(this.iap2Certificate)) * 31;
            com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificatePair = this.baaCertificates;
            return iHashCode + (baaCertificatePair == null ? 0 : baaCertificatePair.hashCode());
        }

        public java.lang.String toString() {
            return "CertificateInfo(type=" + this.type + ", protocolMajor=" + this.protocolMajor + ", wireCertificate=" + java.util.Arrays.toString(this.wireCertificate) + ", iap2Certificate=" + java.util.Arrays.toString(this.iap2Certificate) + ", baaCertificates=" + this.baaCertificates + ")";
        }

        public CertificateInfo(com.shilapi.xcertplay.mfi.MfiCertificateType mfiCertificateType, int i, byte[] bArr, byte[] bArr2, com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificatePair) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mfiCertificateType, "type");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "wireCertificate");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "iap2Certificate");
            this.type = mfiCertificateType;
            this.protocolMajor = i;
            this.wireCertificate = bArr;
            this.iap2Certificate = bArr2;
            this.baaCertificates = baaCertificatePair;
        }

        public final com.shilapi.xcertplay.mfi.MfiCertificateType getType() {
            return this.type;
        }

        public final int fpFetchProtocolMajor() {
            return this.protocolMajor;
        }

        public final byte[] fpFetchWireCertificate() {
            return this.wireCertificate;
        }

        public final byte[] fpFetchIap2Certificate() {
            return this.iap2Certificate;
        }

        public final com.shilapi.xcertplay.mfi.BaaCertificatePair fpFetchBaaCertificates() {
            return this.baaCertificates;
        }
    }

    /* JADX INFO: compiled from: RemoteMfiAuthenticationClient.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/mfi/RemoteMfiAuthenticationClient$HttpResponse;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "statusCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "body", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "getBody", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class HttpResponse {
        private final java.lang.String body;
        private final int statusCode;

        public static /* synthetic */ com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse copy$default(com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse httpResponse, int i, java.lang.String str, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                i = httpResponse.statusCode;
            }
            if ((i2 & 2) != 0) {
                str = httpResponse.body;
            }
            return httpResponse.copy(i, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStatusCode() {
            return this.statusCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final java.lang.String getBody() {
            return this.body;
        }

        public final com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse copy(int statusCode, java.lang.String body) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
            return new com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse(statusCode, body);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse)) {
                return false;
            }
            com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse httpResponse = (com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse) other;
            return this.statusCode == httpResponse.statusCode && kotlin.jvm.internal.Intrinsics.areEqual(this.body, httpResponse.body);
        }

        public int hashCode() {
            return (java.lang.Integer.hashCode(this.statusCode) * 31) + this.body.hashCode();
        }

        public java.lang.String toString() {
            return "HttpResponse(statusCode=" + this.statusCode + ", body=" + this.body + ")";
        }

        public HttpResponse(int i, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "body");
            this.statusCode = i;
            this.body = str;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public final java.lang.String getBody() {
            return this.body;
        }
    }

    public final void reset() {
        synchronized (this.operationLock) {
            this.certificateInfo = null;
            request("POST", RESET_PATH, "{}", false);
            kotlin.Unit unit = kotlin.Unit.INSTANCE;
        }
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public int protocolMajor() {
        int iFpFetchProtocolMajor;
        synchronized (this.operationLock) {
            iFpFetchProtocolMajor = fpPullCertificateMeta().fpFetchProtocolMajor();
        }
        return iFpFetchProtocolMajor;
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public com.shilapi.xcertplay.mfi.MfiCertificateType getCertificateType() {
        com.shilapi.xcertplay.mfi.MfiCertificateType type;
        synchronized (this.operationLock) {
            type = fpPullCertificateMeta().getType();
        }
        return type;
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public byte[] readCertificate(int maximumOutputLength) {
        byte[] bArrCopyOf;
        synchronized (this.operationLock) {
            try {
                if (1 > maximumOutputLength || maximumOutputLength >= 65526) {
                    throw new java.lang.IllegalArgumentException("maximumOutputLength must be in 1..65525".toString());
                }
                byte[] bArrFpFetchIap2Certificate = fpPullCertificateMeta().fpFetchIap2Certificate();
                int length = bArrFpFetchIap2Certificate.length;
                if (1 > length || length > maximumOutputLength) {
                    throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Remote certificate length " + bArrFpFetchIap2Certificate.length + " is outside 1.." + maximumOutputLength, null, 2, null);
                }
                bArrCopyOf = java.util.Arrays.copyOf(bArrFpFetchIap2Certificate, bArrFpFetchIap2Certificate.length);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return bArrCopyOf;
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificates() {
        com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificatePairFpFetchBaaCertificates;
        synchronized (this.operationLock) {
            baaCertificatePairFpFetchBaaCertificates = fpPullCertificateMeta().fpFetchBaaCertificates();
            if (baaCertificatePairFpFetchBaaCertificates == null) {
                throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Remote MFI service is not using BAA certificates", null, 2, null);
            }
        }
        return baaCertificatePairFpFetchBaaCertificates;
    }

    @Override // com.shilapi.xcertplay.mfi.MfiAuthenticator
    public byte[] signChallenge(byte[] challenge) {
        byte[] bArrDecodeBase64;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(challenge, "challenge");
        synchronized (this.operationLock) {
            int length = challenge.length;
            if (1 > length || length >= 129) {
                throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("challenge must be 1..128 bytes", null, 2, null);
            }
            java.lang.String string = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            com.shilapi.xcertplay.compat.Base64Compat base64Compat = com.shilapi.xcertplay.compat.Base64Compat.INSTANCE;
            byte[] bArrCopyOf = java.util.Arrays.copyOf(challenge, challenge.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            bArrDecodeBase64 = decodeBase64(com.shilapi.xcertplay.mfi.RemoteMfiJson.INSTANCE.string(request("POST", SIGN_PATH, "{\"challenge\":\"" + base64Compat.encode(bArrCopyOf) + "\",\"requestId\":\"" + string + "\"}", true), "signature"), "signature");
            if (bArrDecodeBase64.length == 0 || bArrDecodeBase64.length > 65525) {
                throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Invalid remote signature length " + bArrDecodeBase64.length, null, 2, null);
            }
        }
        return bArrDecodeBase64;
    }

    private final com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo fpPullCertificateMeta() throws com.shilapi.xcertplay.mfi.RemoteMfiHttpException, com.shilapi.xcertplay.mfi.RemoteMfiException, com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        com.shilapi.xcertplay.mfi.MfiCertificateType mfiCertificateType;
        byte[] bArrCopyOf;
        com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo certificateInfo = this.certificateInfo;
        if (certificateInfo != null) {
            return certificateInfo;
        }
        java.lang.String strRequest = request("GET", CERTIFICATE_PATH, null, true);
        int iInteger = com.shilapi.xcertplay.mfi.RemoteMfiJson.INSTANCE.integer(strRequest, "protocolMajor");
        if (iInteger < 0 || iInteger >= 256) {
            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Invalid remote MFI protocol major " + iInteger, null, 2, null);
        }
        java.lang.String strFpOpOptionalString = com.shilapi.xcertplay.mfi.RemoteMfiJson.INSTANCE.fpOpOptionalString(strRequest, "type");
        if (strFpOpOptionalString == null) {
            strFpOpOptionalString = "mfi";
        }
        java.lang.String lowerCase = strFpOpOptionalString.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, "mfi")) {
            mfiCertificateType = com.shilapi.xcertplay.mfi.MfiCertificateType.MFI;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, "baa")) {
                throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Unsupported remote MFI certificate type '" + strFpOpOptionalString + "'", null, 2, null);
            }
            mfiCertificateType = com.shilapi.xcertplay.mfi.MfiCertificateType.BAA;
        }
        com.shilapi.xcertplay.mfi.MfiCertificateType mfiCertificateType2 = mfiCertificateType;
        byte[] bArrDecodeBase64 = decodeBase64(com.shilapi.xcertplay.mfi.RemoteMfiJson.INSTANCE.string(strRequest, "certificate"), "certificate");
        if (bArrDecodeBase64.length == 0 || bArrDecodeBase64.length > 65525) {
            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Invalid remote certificate length " + bArrDecodeBase64.length, null, 2, null);
        }
        if (!java.security.MessageDigest.isEqual(fpUnpackSha256(com.shilapi.xcertplay.mfi.RemoteMfiJson.INSTANCE.string(strRequest, "certificateSha256")), java.security.MessageDigest.getInstance("SHA-256").digest(bArrDecodeBase64))) {
            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Remote certificate SHA-256 does not match certificateSha256", null, 2, null);
        }
        com.shilapi.xcertplay.mfi.BaaCertificatePair baaCertificatePairFpDecodeBaaCertificatePackage = mfiCertificateType2 == com.shilapi.xcertplay.mfi.MfiCertificateType.BAA ? fpDecodeBaaCertificatePackage(bArrDecodeBase64) : null;
        if (baaCertificatePairFpDecodeBaaCertificatePackage != null) {
            bArrCopyOf = com.shilapi.xcertplay.iap2.message.Iap2AuthenticationMessages.INSTANCE.fpOpBaaCertificatePackage(baaCertificatePairFpDecodeBaaCertificatePackage.getLeaf(), baaCertificatePairFpDecodeBaaCertificatePackage.getIntermediate()).getPayload();
        } else {
            bArrCopyOf = java.util.Arrays.copyOf(bArrDecodeBase64, bArrDecodeBase64.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        }
        byte[] bArr = bArrCopyOf;
        if (bArr.length > 65525) {
            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Remote iAP2 certificate payload is too large", null, 2, null);
        }
        byte[] bArrCopyOf2 = java.util.Arrays.copyOf(bArrDecodeBase64, bArrDecodeBase64.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
        com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo certificateInfo2 = new com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.CertificateInfo(mfiCertificateType2, iInteger, bArrCopyOf2, bArr, baaCertificatePairFpDecodeBaaCertificatePackage);
        this.certificateInfo = certificateInfo2;
        return certificateInfo2;
    }

    private final com.shilapi.xcertplay.mfi.BaaCertificatePair fpDecodeBaaCertificatePackage(byte[] bArr) throws com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        if (bArr.length < 8) {
            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("BAA certificate package is too short", null, 2, null);
        }
        int u32 = readU32(bArr, 0);
        int u33 = readU32(bArr, 4);
        if (u32 > 0 && u33 > 0) {
            int i = u32 + 8;
            if (u33 + i == bArr.length) {
                return new com.shilapi.xcertplay.mfi.BaaCertificatePair(kotlin.collections.ArraysKt.copyOfRange(bArr, 8, i), kotlin.collections.ArraysKt.copyOfRange(bArr, i, bArr.length));
            }
        }
        throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("BAA certificate package has invalid lengths", null, 2, null);
    }

    private final int readU32(byte[] bytes, int offset) {
        return (bytes[offset + 3] & 255) | ((bytes[offset] & 255) << 24) | ((bytes[offset + 1] & 255) << 16) | ((bytes[offset + 2] & 255) << 8);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: IOException -> 0x006b, TryCatch #0 {IOException -> 0x006b, blocks: (B:7:0x000b, B:11:0x001b, B:13:0x0020, B:15:0x002e, B:22:0x0051, B:24:0x005e, B:27:0x006a, B:21:0x003c), top: B:36:0x000b }] */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x003c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.IOException] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    private final java.lang.String request(java.lang.String method, java.lang.String path, java.lang.String requestBody, boolean retry) throws com.shilapi.xcertplay.mfi.RemoteMfiHttpException, com.shilapi.xcertplay.mfi.RemoteMfiException {
        int i = retry ? this.maximumAttempts : 1;
        int i2 = 0;
        ?? r2 = 0;
        while (i2 < i) {
            try {
                com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse httpResponseExecute = execute(method, path, requestBody);
                int statusCode = httpResponseExecute.getStatusCode();
                if (200 <= statusCode && statusCode < 300) {
                    return httpResponseExecute.getBody();
                }
                java.lang.String strFpOpOptionalString = com.shilapi.xcertplay.mfi.RemoteMfiJson.INSTANCE.fpOpOptionalString(httpResponseExecute.getBody(), "detail");
                if (strFpOpOptionalString != null) {
                    if (kotlin.text.StringsKt.isBlank(strFpOpOptionalString)) {
                        strFpOpOptionalString = null;
                    }
                    if (strFpOpOptionalString == null) {
                        strFpOpOptionalString = "HTTP " + httpResponseExecute.getStatusCode();
                    }
                } else {
                    strFpOpOptionalString = "HTTP " + httpResponseExecute.getStatusCode();
                }
                com.shilapi.xcertplay.mfi.RemoteMfiHttpException remoteMfiHttpException = new com.shilapi.xcertplay.mfi.RemoteMfiHttpException(httpResponseExecute.getStatusCode(), strFpOpOptionalString);
                if (i2 + 1 >= i) {
                    throw remoteMfiHttpException;
                }
                if (!fpVerifyRetryable(httpResponseExecute.getStatusCode())) {
                    throw remoteMfiHttpException;
                }
                e = remoteMfiHttpException;
                i2++;
                r2 = e;
            } catch (java.io.IOException e) {
                e = e;
                if (i2 + 1 >= i) {
                    throw new com.shilapi.xcertplay.mfi.RemoteMfiException("Remote MFI request failed: " + e.getMessage(), (java.lang.Throwable) e);
                }
            }
        }
        throw new com.shilapi.xcertplay.mfi.RemoteMfiException("Remote MFI request failed", (java.lang.Throwable) r2);
    }

    private final com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse execute(java.lang.String method, java.lang.String path, java.lang.String requestBody) throws java.io.IOException {
        java.net.URLConnection uRLConnectionOpenConnection = new java.net.URL(this.baseAddress + path).openConnection();
        kotlin.jvm.internal.Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        java.net.HttpURLConnection httpURLConnection = (java.net.HttpURLConnection) uRLConnectionOpenConnection;
        try {
            httpURLConnection.setRequestMethod(method);
            httpURLConnection.setConnectTimeout(this.connectTimeoutMillis);
            httpURLConnection.setReadTimeout(this.readTimeoutMillis);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestProperty("Accept", JSON_CONTENT_TYPE);
            java.lang.String str = this.bearerToken;
            if (str != null) {
                httpURLConnection.setRequestProperty("Authorization", "Bearer " + str);
            }
            java.lang.String str2 = null;
            if (requestBody != null) {
                java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.UTF_8;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
                byte[] bytes = requestBody.getBytes(charset);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty("Content-Type", JSON_CONTENT_TYPE);
                httpURLConnection.setFixedLengthStreamingMode(bytes.length);
                java.io.OutputStream outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bytes);
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    kotlin.io.CloseableKt.closeFinally(outputStream, (java.lang.Throwable) null);
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.io.CloseableKt.closeFinally(outputStream, th);
                        throw th2;
                    }
                }
            }
            int responseCode = httpURLConnection.getResponseCode();
            java.io.InputStream errorStream = (200 > responseCode || responseCode >= 300) ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
            if (errorStream != null) {
                java.io.InputStream inputStream = errorStream;
                try {
                    java.lang.String strFpScanUtf8Limited = fpScanUtf8Limited(inputStream);
                    kotlin.io.CloseableKt.closeFinally(inputStream, (java.lang.Throwable) null);
                    str2 = strFpScanUtf8Limited;
                } catch (java.lang.Throwable th3) {
                    try {
                        throw th3;
                    } catch (java.lang.Throwable th4) {
                        kotlin.io.CloseableKt.closeFinally(inputStream, th3);
                        throw th4;
                    }
                }
            }
            if (str2 == null) {
                str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
            }
            com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse httpResponse = new com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.HttpResponse(responseCode, str2);
            httpURLConnection.disconnect();
            return httpResponse;
        } catch (java.lang.Throwable th5) {
            httpURLConnection.disconnect();
            throw th5;
        }
    }

    private final java.lang.String fpScanUtf8Limited(java.io.InputStream inputStream) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        byte[] bArr = new byte[com.shilapi.xcertplay.network.CarPlayBonjour.MAX_STATUS_LINE_BYTES];
        int i = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 < 0) {
                java.lang.String string = byteArrayOutputStream.toString(java.nio.charset.StandardCharsets.UTF_8.name());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            i += i2;
            if (i > 2097152) {
                throw new java.io.IOException("Remote MFI response exceeds 2097152 bytes");
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    private final byte[] decodeBase64(java.lang.String encoded, java.lang.String field) throws com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        try {
            return com.shilapi.xcertplay.compat.Base64Compat.INSTANCE.decode(encoded);
        } catch (java.lang.IllegalArgumentException e) {
            throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("Remote " + field + " is not valid base64", e);
        }
    }

    private final byte[] fpUnpackSha256(java.lang.String str) throws com.shilapi.xcertplay.mfi.MfiInvalidDataException {
        if (str.length() == 64) {
            java.lang.String str2 = str;
            for (int i = 0; i < str2.length(); i++) {
                if (kotlin.text.CharsKt.digitToIntOrNull(str2.charAt(i), 16) != null) {
                }
            }
            byte[] bArr = new byte[32];
            for (int i2 = 0; i2 < 32; i2++) {
                int i3 = i2 * 2;
                java.lang.String strSubstring = str.substring(i3, i3 + 2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                bArr[i2] = (byte) java.lang.Integer.parseInt(strSubstring, kotlin.text.CharsKt.checkRadix(16));
            }
            return bArr;
        }
        throw new com.shilapi.xcertplay.mfi.MfiInvalidDataException("certificateSha256 must contain 64 hexadecimal characters", null, 2, null);
    }

    /* JADX INFO: compiled from: RemoteMfiAuthenticationClient.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0017\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/mfi/RemoteMfiAuthenticationClient$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "IPV4_LITERAL", "Lkotlin/text/Regex;", "hostOf", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "address", "isPrivateNetworkHost", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "host", "isPrivateNetworkHost$shared", "CERTIFICATE_PATH", "SIGN_PATH", "RESET_PATH", "JSON_CONTENT_TYPE", "DEFAULT_CONNECT_TIMEOUT_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "DEFAULT_READ_TIMEOUT_MILLIS", "DEFAULT_MAXIMUM_ATTEMPTS", "MINIMUM_CHALLENGE_BYTES", "MAXIMUM_CHALLENGE_BYTES", "MAXIMUM_RESPONSE_BYTES", "MAXIMUM_HTTP_BODY_BYTES", "SHA256_BYTES", "SHA256_HEX_LENGTH", "BAA_PACKAGE_HEADER_BYTES", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final java.lang.String fpPeerOf(java.lang.String str) {
            java.lang.Object obj;
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.Companion companion2 = this;
                obj = kotlin.Result.constructor-impl(new java.net.URL(str).getHost());
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            java.lang.String str2 = (java.lang.String) obj;
            if (str2 == null) {
                return null;
            }
            java.lang.String lowerCase = str2.toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || lowerCase.length() <= 0) {
                return null;
            }
            return lowerCase;
        }

        public final boolean isPrivateNetworkHost$shared(java.lang.String host) {
            java.lang.Object obj;
            boolean z;
            if (host == null) {
                return false;
            }
            if (!kotlin.text.StringsKt.startsWith$default(host, "[", false, 2, (java.lang.Object) null) && !com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.IPV4_LITERAL.matches(host)) {
                java.lang.String str = host;
                if (!kotlin.text.StringsKt.contains$default(str, '.', false, 2, (java.lang.Object) null)) {
                    int i = 0;
                    while (true) {
                        if (i < str.length()) {
                            if (!java.lang.Character.isLetter(str.charAt(i))) {
                                i++;
                            } else if (!kotlin.text.StringsKt.startsWith$default(host, "0x", false, 2, (java.lang.Object) null)) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                        break;
                    }
                }
                z = false;
                break;
                return kotlin.jvm.internal.Intrinsics.areEqual(host, "localhost") || z || kotlin.text.StringsKt.endsWith$default(host, ".local", false, 2, (java.lang.Object) null);
            }
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                com.shilapi.xcertplay.mfi.RemoteMfiAuthenticationClient.Companion companion2 = this;
                obj = kotlin.Result.constructor-impl(java.net.InetAddress.getByName(host));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion3 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.net.InetAddress inetAddress = (java.net.InetAddress) (kotlin.Result.isFailure-impl(obj) ? null : obj);
            if (inetAddress == null) {
                return false;
            }
            byte[] address = inetAddress.getAddress();
            return inetAddress.isLoopbackAddress() || inetAddress.isSiteLocalAddress() || inetAddress.isLinkLocalAddress() || (address.length == 4 && (address[0] & 255) == 100 && (address[1] & 192) == 64) || (address.length == 16 && (address[0] & 254) == 252);
        }
    }
}
