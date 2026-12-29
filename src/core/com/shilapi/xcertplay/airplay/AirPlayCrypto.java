package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayCrypto.kt */
@kotlin.Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0011\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003QRSB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nJ\u001e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nJ(\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\b\b\u0002\u0010'\u001a\u00020\u0005J\u001f\u0010(\u001a\u00020\n2\u0012\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0*\"\u00020\n¢\u0006\u0002\u0010+J(\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\b\b\u0002\u00100\u001a\u00020\nJ(\u00101\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\b\b\u0002\u00100\u001a\u00020\nJL\u00101\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\n2\b\b\u0002\u00105\u001a\u00020\u00052\b\b\u0002\u00106\u001a\u00020\u0005JA\u00107\u001a\u0004\u0018\u00010\n2\u0006\u00108\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u00109\u001a\u00020\n2\u0006\u00100\u001a\u00020\n2\b\b\u0002\u0010:\u001a\u00020 H\u0000¢\u0006\u0002\b;Ja\u00107\u001a\u0004\u0018\u00010\n2\u0006\u00108\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u00109\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u00052\u0006\u00100\u001a\u00020\n2\u0006\u00105\u001a\u00020\u00052\u0006\u00106\u001a\u00020\u00052\b\b\u0002\u0010:\u001a\u00020 H\u0000¢\u0006\u0002\b;J\u0018\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u0005H\u0002J/\u0010B\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\n2\b\b\u0002\u00100\u001a\u00020\nH\u0000¢\u0006\u0002\bCJ/\u0010D\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\b\b\u0002\u00100\u001a\u00020\nH\u0000¢\u0006\u0002\bEJS\u0010D\u001a\u00020\n2\u0006\u0010-\u001a\u00020\n2\u0006\u0010.\u001a\u00020\n2\u0006\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\n2\b\b\u0002\u00105\u001a\u00020\u00052\b\b\u0002\u00106\u001a\u00020\u0005H\u0000¢\u0006\u0002\bEJ\u000e\u0010F\u001a\u00020\n2\u0006\u0010G\u001a\u00020HJ\u0016\u0010I\u001a\u00020J2\u0006\u0010G\u001a\u00020H2\u0006\u0010K\u001a\u00020\nJ\u000e\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u000fJ%\u0010N\u001a\u00020\n2\u0006\u0010N\u001a\u00020O2\u000e\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0*H\u0002¢\u0006\u0002\u0010PR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006T"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayCrypto;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAC_BITS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "NONCE_SIZE", "LABEL_SIZE", "MAX_RETAINED_BUFFER", "EMPTY_BYTES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "random", "Ljava/security/SecureRandom;", "PLATFORM_CHACHA_NAMES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "platformState", "com/shilapi/xcertplay/airplay/AirPlayCrypto$platformState$1", "Lcom/shilapi/xcertplay/airplay/AirPlayCrypto$platformState$1;", "chachaImplementation", "getChachaImplementation", "()Ljava/lang/String;", "x25519Generate", "Lcom/shilapi/xcertplay/airplay/AirPlayCrypto$X25519KeyPair;", "x25519Shared", "privateKeyRaw", "peerPublicKeyRaw", "ed25519Generate", "Lcom/shilapi/xcertplay/airplay/AirPlayCrypto$Ed25519KeyPair;", "ed25519Sign", "data", "ed25519Verify", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publicKeyRaw", "signature", "hkdfSha512", "inputKeyMaterial", "salt", "info", "length", "sha512", "parts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "([[B)[B", "chachaSeal", "key", "nonce", "plaintext", "aad", "chachaOpen", "ciphertextAndTag", "ciphertextOffset", "ciphertextLength", "aadOffset", "aadLength", "platformChacha", "mode", "input", "useDirectBuffers", "platformChacha$shared", "inputOffset", "inputLength", "sized", "Ljava/nio/ByteBuffer;", "buffer", "size", "chachaSealBouncyCastle", "chachaSealBouncyCastle$shared", "chachaOpenBouncyCastle", "chachaOpenBouncyCastle$shared", "nonce64", "counter", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeNonce64", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", "nonceLabel", "label", "digest", "Lorg/bouncycastle/crypto/Digest;", "(Lorg/bouncycastle/crypto/Digest;[[B)[B", "PlatformChacha", "X25519KeyPair", "Ed25519KeyPair", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayCrypto {
    private static final int LABEL_SIZE = 8;
    private static final int MAC_BITS = 128;
    private static final int MAX_RETAINED_BUFFER = 1048576;
    private static final int NONCE_SIZE = 12;
    public static final com.shilapi.xcertplay.airplay.AirPlayCrypto INSTANCE = new com.shilapi.xcertplay.airplay.AirPlayCrypto();
    private static final byte[] EMPTY_BYTES = new byte[0];
    private static final java.security.SecureRandom random = new java.security.SecureRandom();
    private static final java.util.List<java.lang.String> PLATFORM_CHACHA_NAMES = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"ChaCha20/Poly1305/NoPadding", "ChaCha20-Poly1305"});
    private static final com.shilapi.xcertplay.airplay.AirPlayCrypto$platformState$1 platformState = new java.lang.ThreadLocal<com.shilapi.xcertplay.airplay.AirPlayCrypto.PlatformChacha>() { // from class: com.shilapi.xcertplay.airplay.AirPlayCrypto$platformState$1
        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:18:0x003f  */
        /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.ThreadLocal
        public com.shilapi.xcertplay.airplay.AirPlayCrypto.PlatformChacha initialValue() {
            javax.crypto.Cipher cipher;
            java.lang.Object obj;
            for (java.lang.String str : com.shilapi.xcertplay.airplay.AirPlayCrypto.PLATFORM_CHACHA_NAMES) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.airplay.AirPlayCrypto$platformState$1 airPlayCrypto$platformState$1 = this;
                    obj = kotlin.Result.constructor-impl(javax.crypto.Cipher.getInstance(str));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                cipher = (javax.crypto.Cipher) obj;
                if (cipher != null) {
                    if (cipher != null) {
                        return new com.shilapi.xcertplay.airplay.AirPlayCrypto.PlatformChacha(cipher);
                    }
                    return null;
                }
            }
            cipher = null;
            if (cipher != null) {
                return new com.shilapi.xcertplay.airplay.AirPlayCrypto.PlatformChacha(cipher);
            }
            return null;
        }
    };

    private AirPlayCrypto() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AirPlayCrypto.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayCrypto$PlatformChacha;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cipher", "Ljavax/crypto/Cipher;", "<init>", "(Ljavax/crypto/Cipher;)V", "getCipher", "()Ljavax/crypto/Cipher;", "input", "Ljava/nio/ByteBuffer;", "getInput", "()Ljava/nio/ByteBuffer;", "setInput", "(Ljava/nio/ByteBuffer;)V", "output", "getOutput", "setOutput", "implementation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getImplementation", "()Ljava/lang/String;", "setImplementation", "(Ljava/lang/String;)V", "cachedKeyCopy", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cachedKeySpec", "Ljavax/crypto/spec/SecretKeySpec;", "keySpec", "key", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class PlatformChacha {
        private byte[] cachedKeyCopy;
        private javax.crypto.spec.SecretKeySpec cachedKeySpec;
        private final javax.crypto.Cipher cipher;
        private java.lang.String implementation;
        private java.nio.ByteBuffer input;
        private java.nio.ByteBuffer output;

        public PlatformChacha(javax.crypto.Cipher cipher) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cipher, "cipher");
            this.cipher = cipher;
            java.nio.ByteBuffer byteBufferAllocateDirect = java.nio.ByteBuffer.allocateDirect(0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(...)");
            this.input = byteBufferAllocateDirect;
            java.nio.ByteBuffer byteBufferAllocateDirect2 = java.nio.ByteBuffer.allocateDirect(0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect2, "allocateDirect(...)");
            this.output = byteBufferAllocateDirect2;
            java.lang.String name = cipher.getProvider().getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.implementation = name;
        }

        public final javax.crypto.Cipher getCipher() {
            return this.cipher;
        }

        public final java.nio.ByteBuffer getInput() {
            return this.input;
        }

        public final void setInput(java.nio.ByteBuffer byteBuffer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(byteBuffer, "<set-?>");
            this.input = byteBuffer;
        }

        public final java.nio.ByteBuffer getOutput() {
            return this.output;
        }

        public final void setOutput(java.nio.ByteBuffer byteBuffer) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(byteBuffer, "<set-?>");
            this.output = byteBuffer;
        }

        public final void fpAssignImplementation(java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.implementation = str;
        }

        public final java.lang.String getImplementation() {
            return this.implementation;
        }

        public final javax.crypto.spec.SecretKeySpec keySpec(byte[] key) {
            byte[] bArr;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            javax.crypto.spec.SecretKeySpec secretKeySpec = this.cachedKeySpec;
            if (secretKeySpec != null && (bArr = this.cachedKeyCopy) != null && java.util.Arrays.equals(bArr, key)) {
                return secretKeySpec;
            }
            javax.crypto.spec.SecretKeySpec secretKeySpec2 = new javax.crypto.spec.SecretKeySpec(key, "ChaCha20");
            byte[] bArrCopyOf = java.util.Arrays.copyOf(key, key.length);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            this.cachedKeyCopy = bArrCopyOf;
            this.cachedKeySpec = secretKeySpec2;
            return secretKeySpec2;
        }
    }

    public final java.lang.String fpFetchChachaImplementation() {
        java.lang.String implementation;
        com.shilapi.xcertplay.airplay.AirPlayCrypto.PlatformChacha platformChacha = platformState.get();
        return (platformChacha == null || (implementation = platformChacha.getImplementation()) == null) ? "BouncyCastle" : implementation;
    }

    /* JADX INFO: compiled from: AirPlayCrypto.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayCrypto$X25519KeyPair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "privateKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publicKey", "<init>", "([B[B)V", "getPrivateKey", "()[B", "getPublicKey", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class X25519KeyPair {
        private final byte[] privateKey;
        private final byte[] publicKey;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair copy$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair x25519KeyPair, byte[] bArr, byte[] bArr2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                bArr = x25519KeyPair.privateKey;
            }
            if ((i & 2) != 0) {
                bArr2 = x25519KeyPair.publicKey;
            }
            return x25519KeyPair.copy(bArr, bArr2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getPrivateKey() {
            return this.privateKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getPublicKey() {
            return this.publicKey;
        }

        public final com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair copy(byte[] privateKey, byte[] publicKey) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(privateKey, "privateKey");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            return new com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair(privateKey, publicKey);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair x25519KeyPair = (com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.privateKey, x25519KeyPair.privateKey) && kotlin.jvm.internal.Intrinsics.areEqual(this.publicKey, x25519KeyPair.publicKey);
        }

        public int hashCode() {
            return (java.util.Arrays.hashCode(this.privateKey) * 31) + java.util.Arrays.hashCode(this.publicKey);
        }

        public java.lang.String toString() {
            return "X25519KeyPair(privateKey=" + java.util.Arrays.toString(this.privateKey) + ", publicKey=" + java.util.Arrays.toString(this.publicKey) + ")";
        }

        public X25519KeyPair(byte[] bArr, byte[] bArr2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "privateKey");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "publicKey");
            this.privateKey = bArr;
            this.publicKey = bArr2;
        }

        public final byte[] getPrivateKey() {
            return this.privateKey;
        }

        public final byte[] getPublicKey() {
            return this.publicKey;
        }
    }

    /* JADX INFO: compiled from: AirPlayCrypto.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayCrypto$Ed25519KeyPair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "privateKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publicKey", "<init>", "([B[B)V", "getPrivateKey", "()[B", "getPublicKey", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Ed25519KeyPair {
        private final byte[] privateKey;
        private final byte[] publicKey;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair copy$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair ed25519KeyPair, byte[] bArr, byte[] bArr2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                bArr = ed25519KeyPair.privateKey;
            }
            if ((i & 2) != 0) {
                bArr2 = ed25519KeyPair.publicKey;
            }
            return ed25519KeyPair.copy(bArr, bArr2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getPrivateKey() {
            return this.privateKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getPublicKey() {
            return this.publicKey;
        }

        public final com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair copy(byte[] privateKey, byte[] publicKey) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(privateKey, "privateKey");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            return new com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair(privateKey, publicKey);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair ed25519KeyPair = (com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.privateKey, ed25519KeyPair.privateKey) && kotlin.jvm.internal.Intrinsics.areEqual(this.publicKey, ed25519KeyPair.publicKey);
        }

        public int hashCode() {
            return (java.util.Arrays.hashCode(this.privateKey) * 31) + java.util.Arrays.hashCode(this.publicKey);
        }

        public java.lang.String toString() {
            return "Ed25519KeyPair(privateKey=" + java.util.Arrays.toString(this.privateKey) + ", publicKey=" + java.util.Arrays.toString(this.publicKey) + ")";
        }

        public Ed25519KeyPair(byte[] bArr, byte[] bArr2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "privateKey");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "publicKey");
            this.privateKey = bArr;
            this.publicKey = bArr2;
        }

        public final byte[] getPrivateKey() {
            return this.privateKey;
        }

        public final byte[] getPublicKey() {
            return this.publicKey;
        }
    }

    public final com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair fpOpX25519Generate() {
        org.bouncycastle.crypto.params.X25519PrivateKeyParameters x25519PrivateKeyParameters = new org.bouncycastle.crypto.params.X25519PrivateKeyParameters(random);
        byte[] encoded = x25519PrivateKeyParameters.getEncoded();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        byte[] encoded2 = x25519PrivateKeyParameters.generatePublicKey().getEncoded();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encoded2, "getEncoded(...)");
        return new com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair(encoded, encoded2);
    }

    public final byte[] fpOpX25519Shared(byte[] bArr, byte[] bArr2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "privateKeyRaw");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "peerPublicKeyRaw");
        org.bouncycastle.crypto.params.X25519PrivateKeyParameters x25519PrivateKeyParameters = new org.bouncycastle.crypto.params.X25519PrivateKeyParameters(bArr, 0);
        org.bouncycastle.crypto.params.X25519PublicKeyParameters x25519PublicKeyParameters = new org.bouncycastle.crypto.params.X25519PublicKeyParameters(bArr2, 0);
        byte[] bArr3 = new byte[32];
        x25519PrivateKeyParameters.generateSecret(x25519PublicKeyParameters, bArr3, 0);
        return bArr3;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair fpOpEd25519Generate() {
        org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters ed25519PrivateKeyParameters = new org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters(random);
        byte[] encoded = ed25519PrivateKeyParameters.getEncoded();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
        byte[] encoded2 = ed25519PrivateKeyParameters.generatePublicKey().getEncoded();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(encoded2, "getEncoded(...)");
        return new com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair(encoded, encoded2);
    }

    public final byte[] fpEd25519Stamp(byte[] bArr, byte[] bArr2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "privateKeyRaw");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "data");
        org.bouncycastle.crypto.signers.Ed25519Signer ed25519Signer = new org.bouncycastle.crypto.signers.Ed25519Signer();
        ed25519Signer.init(true, new org.bouncycastle.crypto.params.Ed25519PrivateKeyParameters(bArr, 0));
        ed25519Signer.update(bArr2, 0, bArr2.length);
        byte[] bArrGenerateSignature = ed25519Signer.generateSignature();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrGenerateSignature, "generateSignature(...)");
        return bArrGenerateSignature;
    }

    public final boolean fpEd25519Confirm(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "publicKeyRaw");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr3, "signature");
        try {
            org.bouncycastle.crypto.signers.Ed25519Signer ed25519Signer = new org.bouncycastle.crypto.signers.Ed25519Signer();
            ed25519Signer.init(false, new org.bouncycastle.crypto.params.Ed25519PublicKeyParameters(bArr, 0));
            ed25519Signer.update(bArr2, 0, bArr2.length);
            return ed25519Signer.verifySignature(bArr3);
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    public static /* synthetic */ byte[] hkdfSha512$default(com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2, java.lang.Object obj) {
        if ((i2 & 8) != 0) {
            i = 32;
        }
        return airPlayCrypto.fpOpHkdfSha512(bArr, bArr2, bArr3, i);
    }

    public final byte[] fpOpHkdfSha512(byte[] bArr, byte[] bArr2, byte[] bArr3, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "inputKeyMaterial");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "salt");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr3, "info");
        org.bouncycastle.crypto.generators.HKDFBytesGenerator hKDFBytesGenerator = new org.bouncycastle.crypto.generators.HKDFBytesGenerator(new org.bouncycastle.crypto.digests.SHA512Digest());
        hKDFBytesGenerator.init(new org.bouncycastle.crypto.params.HKDFParameters(bArr, bArr2, bArr3));
        byte[] bArr4 = new byte[i];
        hKDFBytesGenerator.generateBytes(bArr4, 0, i);
        return bArr4;
    }

    public final byte[] sha512(byte[]... parts) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(parts, "parts");
        return digest((org.bouncycastle.crypto.Digest) new org.bouncycastle.crypto.digests.SHA512Digest(), parts);
    }

    public static /* synthetic */ byte[] chachaSeal$default(com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            bArr4 = EMPTY_BYTES;
        }
        return airPlayCrypto.fpOpChachaSeal(bArr, bArr2, bArr3, bArr4);
    }

    public final byte[] fpOpChachaSeal(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "nonce");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr3, "plaintext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr4, "aad");
        byte[] bArrPlatformChacha$shared$default = platformChacha$shared$default(this, 1, bArr, bArr2, bArr3, 0, bArr3.length, bArr4, 0, bArr4.length, false, com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE, null);
        if (bArrPlatformChacha$shared$default != null) {
            return bArrPlatformChacha$shared$default;
        }
        byte[] bArrChachaSealBouncyCastle$shared = chachaSealBouncyCastle$shared(bArr, bArr2, bArr3, bArr4);
        com.shilapi.xcertplay.airplay.AirPlayCrypto.PlatformChacha platformChacha = platformState.get();
        if (platformChacha != null) {
            platformChacha.fpAssignImplementation("BouncyCastle");
        }
        return bArrChachaSealBouncyCastle$shared;
    }

    public static /* synthetic */ byte[] chachaOpen$default(com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            bArr4 = EMPTY_BYTES;
        }
        return airPlayCrypto.fpChachaEnterCore(bArr, bArr2, bArr3, bArr4);
    }

    public final byte[] fpChachaEnterCore(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "nonce");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr3, "ciphertextAndTag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr4, "aad");
        return fpChachaEnter(bArr, bArr2, bArr3, 0, bArr3.length, bArr4, 0, bArr4.length);
    }

    public static /* synthetic */ byte[] chachaOpen$default(com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2, byte[] bArr4, int i3, int i4, int i5, java.lang.Object obj) {
        byte[] bArr5 = (i5 & 32) != 0 ? EMPTY_BYTES : bArr4;
        int i6 = (i5 & 64) != 0 ? 0 : i3;
        return airPlayCrypto.fpChachaEnter(bArr, bArr2, bArr3, i, i2, bArr5, i6, (i5 & 128) != 0 ? bArr5.length - i6 : i4);
    }

    public final byte[] fpChachaEnter(byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2, byte[] bArr4, int i3, int i4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "nonce");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr3, "ciphertextAndTag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr4, "aad");
        byte[] bArrPlatformChacha$shared$default = platformChacha$shared$default(this, 2, bArr, bArr2, bArr3, i, i2, bArr4, i3, i4, false, com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE, null);
        if (bArrPlatformChacha$shared$default != null) {
            return bArrPlatformChacha$shared$default;
        }
        byte[] bArrChachaOpenBouncyCastle$shared = chachaOpenBouncyCastle$shared(bArr, bArr2, bArr3, i, i2, bArr4, i3, i4);
        com.shilapi.xcertplay.airplay.AirPlayCrypto.PlatformChacha platformChacha = platformState.get();
        if (platformChacha != null) {
            platformChacha.fpAssignImplementation("BouncyCastle");
        }
        return bArrChachaOpenBouncyCastle$shared;
    }

    public static /* synthetic */ byte[] platformChacha$shared$default(com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto, int i, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 32) != 0) {
            z = android.os.Build.VERSION.SDK_INT >= 31;
        }
        return airPlayCrypto.platformChacha$shared(i, bArr, bArr2, bArr3, bArr4, z);
    }

    public final byte[] platformChacha$shared(int mode, byte[] key, byte[] nonce, byte[] input, byte[] aad, boolean useDirectBuffers) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nonce, "nonce");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aad, "aad");
        return platformChacha$shared(mode, key, nonce, input, 0, input.length, aad, 0, aad.length, useDirectBuffers);
    }

    public static /* synthetic */ byte[] platformChacha$shared$default(com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto, int i, byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4, int i5, boolean z, int i6, java.lang.Object obj) {
        boolean z2;
        if ((i6 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0) {
            z2 = android.os.Build.VERSION.SDK_INT >= 31;
        } else {
            z2 = z;
        }
        return airPlayCrypto.platformChacha$shared(i, bArr, bArr2, bArr3, i2, i3, bArr4, i4, i5, z2);
    }

    public final byte[] platformChacha$shared(int mode, byte[] key, byte[] nonce, byte[] input, int inputOffset, int inputLength, byte[] aad, int aadOffset, int aadLength, boolean useDirectBuffers) throws javax.crypto.AEADBadTagException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nonce, "nonce");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(input, "input");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aad, "aad");
        com.shilapi.xcertplay.airplay.AirPlayCrypto.PlatformChacha platformChacha = platformState.get();
        if (platformChacha == null) {
            return null;
        }
        try {
            javax.crypto.Cipher cipher = platformChacha.getCipher();
            cipher.init(mode, platformChacha.keySpec(key), new javax.crypto.spec.IvParameterSpec(nonce));
            if (aadLength > 0) {
                cipher.updateAAD(aad, aadOffset, aadLength);
            }
            if (!useDirectBuffers) {
                byte[] bArrDoFinal = cipher.doFinal(input, inputOffset, inputLength);
                java.lang.String name = cipher.getProvider().getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                platformChacha.fpAssignImplementation(name);
                return bArrDoFinal;
            }
            java.nio.ByteBuffer byteBufferFpOpSized = fpOpSized(platformChacha.getInput(), inputLength);
            if (byteBufferFpOpSized.capacity() <= 1048576) {
                platformChacha.setInput(byteBufferFpOpSized);
            }
            byteBufferFpOpSized.put(input, inputOffset, inputLength).flip();
            java.nio.ByteBuffer byteBufferFpOpSized2 = fpOpSized(platformChacha.getOutput(), kotlin.ranges.RangesKt.coerceAtLeast(cipher.getOutputSize(inputLength), 0));
            if (byteBufferFpOpSized2.capacity() <= 1048576) {
                platformChacha.setOutput(byteBufferFpOpSized2);
            }
            int iDoFinal = cipher.doFinal(byteBufferFpOpSized, byteBufferFpOpSized2);
            byteBufferFpOpSized2.flip();
            byte[] bArr = new byte[iDoFinal];
            byteBufferFpOpSized2.get(bArr);
            java.lang.String name2 = cipher.getProvider().getName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            platformChacha.fpAssignImplementation(name2);
            return bArr;
        } catch (javax.crypto.AEADBadTagException e) {
            throw e;
        } catch (java.security.GeneralSecurityException unused) {
            return null;
        }
    }

    private final java.nio.ByteBuffer fpOpSized(java.nio.ByteBuffer byteBuffer, int i) {
        if (byteBuffer.capacity() < i) {
            byteBuffer = java.nio.ByteBuffer.allocateDirect(i > 1048576 ? i : kotlin.ranges.RangesKt.coerceAtMost(java.lang.Math.max(i, byteBuffer.capacity() * 2), 1048576));
        }
        byteBuffer.clear();
        byteBuffer.limit(i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteBuffer, "apply(...)");
        return byteBuffer;
    }

    public static /* synthetic */ byte[] chachaSealBouncyCastle$shared$default(com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            bArr4 = EMPTY_BYTES;
        }
        return airPlayCrypto.chachaSealBouncyCastle$shared(bArr, bArr2, bArr3, bArr4);
    }

    public final byte[] chachaSealBouncyCastle$shared(byte[] key, byte[] nonce, byte[] plaintext, byte[] aad) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nonce, "nonce");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aad, "aad");
        org.bouncycastle.crypto.modes.ChaCha20Poly1305 chaCha20Poly1305 = new org.bouncycastle.crypto.modes.ChaCha20Poly1305();
        chaCha20Poly1305.init(true, new org.bouncycastle.crypto.params.AEADParameters(new org.bouncycastle.crypto.params.KeyParameter(key), 128, nonce, aad));
        byte[] bArr = new byte[chaCha20Poly1305.getOutputSize(plaintext.length)];
        chaCha20Poly1305.doFinal(bArr, chaCha20Poly1305.processBytes(plaintext, 0, plaintext.length, bArr, 0));
        return bArr;
    }

    public static /* synthetic */ byte[] chachaOpenBouncyCastle$shared$default(com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i, java.lang.Object obj) {
        if ((i & 8) != 0) {
            bArr4 = EMPTY_BYTES;
        }
        return airPlayCrypto.chachaOpenBouncyCastle$shared(bArr, bArr2, bArr3, bArr4);
    }

    public final byte[] chachaOpenBouncyCastle$shared(byte[] key, byte[] nonce, byte[] ciphertextAndTag, byte[] aad) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nonce, "nonce");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ciphertextAndTag, "ciphertextAndTag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aad, "aad");
        return chachaOpenBouncyCastle$shared(key, nonce, ciphertextAndTag, 0, ciphertextAndTag.length, aad, 0, aad.length);
    }

    public static /* synthetic */ byte[] chachaOpenBouncyCastle$shared$default(com.shilapi.xcertplay.airplay.AirPlayCrypto airPlayCrypto, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, int i2, byte[] bArr4, int i3, int i4, int i5, java.lang.Object obj) {
        byte[] bArr5 = (i5 & 32) != 0 ? EMPTY_BYTES : bArr4;
        int i6 = (i5 & 64) != 0 ? 0 : i3;
        return airPlayCrypto.chachaOpenBouncyCastle$shared(bArr, bArr2, bArr3, i, i2, bArr5, i6, (i5 & 128) != 0 ? bArr5.length - i6 : i4);
    }

    public final byte[] chachaOpenBouncyCastle$shared(byte[] key, byte[] nonce, byte[] ciphertextAndTag, int ciphertextOffset, int ciphertextLength, byte[] aad, int aadOffset, int aadLength) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(nonce, "nonce");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ciphertextAndTag, "ciphertextAndTag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(aad, "aad");
        org.bouncycastle.crypto.modes.ChaCha20Poly1305 chaCha20Poly1305 = new org.bouncycastle.crypto.modes.ChaCha20Poly1305();
        if (aadOffset != 0 || aadLength != aad.length) {
            aad = kotlin.collections.ArraysKt.copyOfRange(aad, aadOffset, aadLength + aadOffset);
        }
        chaCha20Poly1305.init(false, new org.bouncycastle.crypto.params.AEADParameters(new org.bouncycastle.crypto.params.KeyParameter(key), 128, nonce, aad));
        int outputSize = chaCha20Poly1305.getOutputSize(ciphertextLength);
        byte[] bArr = new byte[outputSize];
        int iProcessBytes = chaCha20Poly1305.processBytes(ciphertextAndTag, ciphertextOffset, ciphertextLength, bArr, 0);
        int iDoFinal = iProcessBytes + chaCha20Poly1305.doFinal(bArr, iProcessBytes);
        if (iDoFinal == outputSize) {
            return bArr;
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(bArr, iDoFinal);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] fpOpNonce64(long j) {
        byte[] bArr = new byte[12];
        INSTANCE.fpEmitNonce64(j, bArr);
        return bArr;
    }

    public final void fpEmitNonce64(long j, byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "target");
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        for (int i = 4; i < 12; i++) {
            bArr[i] = (byte) j;
            j >>>= 8;
        }
    }

    public final byte[] fpNonceCaption(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "label");
        byte[] bArr = new byte[12];
        byte[] bArrFpOpAsciiBytes = com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(str);
        kotlin.collections.ArraysKt.copyInto(bArrFpOpAsciiBytes, bArr, 4, 0, java.lang.Math.min(bArrFpOpAsciiBytes.length, 8));
        return bArr;
    }

    private final byte[] digest(org.bouncycastle.crypto.Digest digest, byte[][] parts) {
        for (byte[] bArr : parts) {
            digest.update(bArr, 0, bArr.length);
        }
        byte[] bArr2 = new byte[digest.getDigestSize()];
        digest.doFinal(bArr2, 0);
        return bArr2;
    }
}
