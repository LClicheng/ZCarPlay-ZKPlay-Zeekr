package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: LockdownTlsEngineFactory.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002J\u001e\u0010\u000b\u001a\u00020\f*\u00020\t2\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\fH\u0002R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownTlsEngineFactory;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "create", "Ljavax/net/ssl/SSLEngine;", "pairRecord", "Lcom/shilapi/xcertplay/transport/LockdownPairRecord;", "decodePkcs8Pem", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pem", "indexOf", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "needle", "startIndex", "KEY_ALIAS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "PEER_HOST", "PEER_PORT", "BEGIN_PRIVATE_KEY", "END_PRIVATE_KEY", "UsbLockdownTrustManager", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LockdownTlsEngineFactory {
    private static final byte[] BEGIN_PRIVATE_KEY;
    private static final byte[] END_PRIVATE_KEY;
    public static final com.shilapi.xcertplay.transport.LockdownTlsEngineFactory INSTANCE = new com.shilapi.xcertplay.transport.LockdownTlsEngineFactory();
    private static final java.lang.String KEY_ALIAS = "lockdown-host";
    private static final java.lang.String PEER_HOST = "Device";
    private static final int PEER_PORT = 0;

    private LockdownTlsEngineFactory() {
    }

    public final javax.net.ssl.SSLEngine create(com.shilapi.xcertplay.transport.LockdownPairRecord pairRecord) throws java.lang.Throwable {
        byte[] bArrFpUnpackPkcs8Pem;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairRecord, "pairRecord");
        char[] cArr = {'l', 'o', 'c', 'k', 'd', 'o', 'w', 'n'};
        byte[] bArrFpFetchRootPrivateTokPem = pairRecord.fpFetchRootPrivateTokPem();
        byte[] bArrFpFetchRootCertificatePem = pairRecord.fpFetchRootCertificatePem();
        try {
            bArrFpUnpackPkcs8Pem = fpUnpackPkcs8Pem(bArrFpFetchRootPrivateTokPem);
            try {
                java.security.PrivateKey privateKeyGeneratePrivate = java.security.KeyFactory.getInstance("RSA").generatePrivate(new java.security.spec.PKCS8EncodedKeySpec(bArrFpUnpackPkcs8Pem));
                java.security.cert.Certificate certificateGenerateCertificate = java.security.cert.CertificateFactory.getInstance("X.509").generateCertificate(new java.io.ByteArrayInputStream(bArrFpFetchRootCertificatePem));
                kotlin.jvm.internal.Intrinsics.checkNotNull(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                java.security.KeyStore keyStore = java.security.KeyStore.getInstance(java.security.KeyStore.getDefaultType());
                keyStore.load(null, cArr);
                keyStore.setKeyEntry(KEY_ALIAS, privateKeyGeneratePrivate, cArr, new java.security.cert.X509Certificate[]{(java.security.cert.X509Certificate) certificateGenerateCertificate});
                javax.net.ssl.KeyManagerFactory keyManagerFactory = javax.net.ssl.KeyManagerFactory.getInstance("PKIX");
                keyManagerFactory.init(keyStore, cArr);
                javax.net.ssl.KeyManager[] keyManagers = keyManagerFactory.getKeyManagers();
                javax.net.ssl.SSLContext sSLContext = javax.net.ssl.SSLContext.getInstance("TLS");
                sSLContext.init(keyManagers, new com.shilapi.xcertplay.transport.LockdownTlsEngineFactory.UsbLockdownTrustManager[]{com.shilapi.xcertplay.transport.LockdownTlsEngineFactory.UsbLockdownTrustManager.INSTANCE}, null);
                javax.net.ssl.SSLEngine sSLEngineCreateSSLEngine = sSLContext.createSSLEngine(PEER_HOST, 0);
                sSLEngineCreateSSLEngine.setUseClientMode(true);
                javax.net.ssl.SSLParameters sSLParameters = sSLEngineCreateSSLEngine.getSSLParameters();
                sSLParameters.setEndpointIdentificationAlgorithm(null);
                sSLEngineCreateSSLEngine.setSSLParameters(sSLParameters);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sSLEngineCreateSSLEngine, "apply(...)");
                kotlin.collections.ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (java.lang.Object) null);
                kotlin.collections.ArraysKt.fill$default(bArrFpFetchRootPrivateTokPem, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                kotlin.collections.ArraysKt.fill$default(bArrFpFetchRootCertificatePem, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                if (bArrFpUnpackPkcs8Pem != null) {
                    kotlin.collections.ArraysKt.fill$default(bArrFpUnpackPkcs8Pem, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                }
                return sSLEngineCreateSSLEngine;
            } catch (java.lang.Throwable th) {
                th = th;
                kotlin.collections.ArraysKt.fill$default(cArr, (char) 0, 0, 0, 6, (java.lang.Object) null);
                kotlin.collections.ArraysKt.fill$default(bArrFpFetchRootPrivateTokPem, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                kotlin.collections.ArraysKt.fill$default(bArrFpFetchRootCertificatePem, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                if (bArrFpUnpackPkcs8Pem != null) {
                    kotlin.collections.ArraysKt.fill$default(bArrFpUnpackPkcs8Pem, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                }
                throw th;
            }
        } catch (java.lang.Throwable th2) {
            th = th2;
            bArrFpUnpackPkcs8Pem = null;
        }
    }

    private final byte[] fpUnpackPkcs8Pem(byte[] bArr) throws java.security.GeneralSecurityException {
        byte[] bArr2 = BEGIN_PRIVATE_KEY;
        int iIndexOf$default = indexOf$default(this, bArr, bArr2, 0, 2, null);
        int iIndexOf = indexOf(bArr, END_PRIVATE_KEY, bArr2.length + iIndexOf$default);
        if (iIndexOf$default < 0 || iIndexOf < 0) {
            throw new java.security.GeneralSecurityException("Invalid PKCS#8 private key PEM");
        }
        byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArr, iIndexOf$default + bArr2.length, iIndexOf);
        try {
            try {
                byte[] bArrFpUnpackMime = com.shilapi.xcertplay.compat.Base64Compat.INSTANCE.fpUnpackMime(bArrCopyOfRange);
                kotlin.collections.ArraysKt.fill$default(bArrCopyOfRange, (byte) 0, 0, 0, 6, (java.lang.Object) null);
                return bArrFpUnpackMime;
            } catch (java.lang.IllegalArgumentException e) {
                throw new java.security.GeneralSecurityException("Invalid PKCS#8 private key PEM", e);
            }
        } catch (java.lang.Throwable th) {
            kotlin.collections.ArraysKt.fill$default(bArrCopyOfRange, (byte) 0, 0, 0, 6, (java.lang.Object) null);
            throw th;
        }
    }

    static /* synthetic */ int indexOf$default(com.shilapi.xcertplay.transport.LockdownTlsEngineFactory lockdownTlsEngineFactory, byte[] bArr, byte[] bArr2, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return lockdownTlsEngineFactory.indexOf(bArr, bArr2, i);
    }

    private final int indexOf(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2.length == 0) {
            return kotlin.ranges.RangesKt.coerceIn(i, 0, bArr.length);
        }
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(i, 0);
        int length = bArr.length - bArr2.length;
        if (iCoerceAtLeast > length) {
            return -1;
        }
        while (true) {
            int length2 = bArr2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (bArr[iCoerceAtLeast + i2] != bArr2[i2]) {
                    if (iCoerceAtLeast == length) {
                        return -1;
                    }
                    iCoerceAtLeast++;
                }
            }
            return iCoerceAtLeast;
        }
    }

    /* JADX INFO: compiled from: LockdownTlsEngineFactory.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0004\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000bJ)\u0010\f\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u000bJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/transport/LockdownTlsEngineFactory$UsbLockdownTrustManager;", "Ljavax/net/ssl/X509TrustManager;", "<init>", "()V", "checkClientTrusted", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "chain", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Ljava/security/cert/X509Certificate;", "authType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V", "checkServerTrusted", "getAcceptedIssuers", "()[Ljava/security/cert/X509Certificate;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class UsbLockdownTrustManager implements javax.net.ssl.X509TrustManager {
        public static final com.shilapi.xcertplay.transport.LockdownTlsEngineFactory.UsbLockdownTrustManager INSTANCE = new com.shilapi.xcertplay.transport.LockdownTlsEngineFactory.UsbLockdownTrustManager();

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(java.security.cert.X509Certificate[] chain, java.lang.String authType) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(java.security.cert.X509Certificate[] chain, java.lang.String authType) {
        }

        private UsbLockdownTrustManager() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public java.security.cert.X509Certificate[] getAcceptedIssuers() {
            return new java.security.cert.X509Certificate[0];
        }
    }

    static {
        java.nio.charset.Charset charset = java.nio.charset.StandardCharsets.US_ASCII;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
        byte[] bytes = "-----BEGIN PRIVATE KEY-----".getBytes(charset);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        BEGIN_PRIVATE_KEY = bytes;
        java.nio.charset.Charset charset2 = java.nio.charset.StandardCharsets.US_ASCII;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(charset2, "US_ASCII");
        byte[] bytes2 = "-----END PRIVATE KEY-----".getBytes(charset2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        END_PRIVATE_KEY = bytes2;
    }
}
