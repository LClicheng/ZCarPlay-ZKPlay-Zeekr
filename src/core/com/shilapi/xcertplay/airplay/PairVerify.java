package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: PairVerify.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 (2\u00020\u0001:\u0002'(B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tJ\u001c\u0010 \u001a\u00020\t2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"H\u0002J\u001c\u0010$\u001a\u00020\t2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\t0\"H\u0002J\u0010\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020#H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/PairVerify;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "pairings", "Lcom/shilapi/xcertplay/airplay/PairingStore;", "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;Lcom/shilapi/xcertplay/airplay/PairingStore;)V", "ephemeralPublicKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "clientEphemeralPublicKey", "sharedSecret", "encryptionKey", "keys", "Lcom/shilapi/xcertplay/airplay/PairVerify$ControlKeys;", "verified", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "controllerId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isVerified", "()Z", "verifiedControllerId", "getVerifiedControllerId", "()Ljava/lang/String;", "controlKeys", "getControlKeys", "()Lcom/shilapi/xcertplay/airplay/PairVerify$ControlKeys;", "shared", "getShared", "()[B", "handle", "body", "m2", "tlv", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "m4", "err", "state", "ControlKeys", "Companion"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PairVerify {

    @java.lang.Deprecated
    public static final java.lang.String CONTROL_READ_KEY_INFO = "Control-Read-Encryption-Key";

    @java.lang.Deprecated
    public static final java.lang.String CONTROL_SALT = "Control-Salt";

    @java.lang.Deprecated
    public static final java.lang.String CONTROL_WRITE_KEY_INFO = "Control-Write-Encryption-Key";
    private static final com.shilapi.xcertplay.airplay.PairVerify.Companion Companion = new com.shilapi.xcertplay.airplay.PairVerify.Companion(null);

    @java.lang.Deprecated
    public static final int ERROR_AUTHENTICATION = 2;

    @java.lang.Deprecated
    public static final java.lang.String MSG02 = "PV-Msg02";

    @java.lang.Deprecated
    public static final java.lang.String MSG03 = "PV-Msg03";

    @java.lang.Deprecated
    public static final int TYPE_ENCRYPTED_DATA = 5;

    @java.lang.Deprecated
    public static final int TYPE_ERROR = 7;

    @java.lang.Deprecated
    public static final int TYPE_IDENTIFIER = 1;

    @java.lang.Deprecated
    public static final int TYPE_PUBLIC_KEY = 3;

    @java.lang.Deprecated
    public static final int TYPE_SIGNATURE = 10;

    @java.lang.Deprecated
    public static final int TYPE_STATE = 6;

    @java.lang.Deprecated
    public static final java.lang.String VERIFY_ENCRYPT_INFO = "Pair-Verify-Encrypt-Info";

    @java.lang.Deprecated
    public static final java.lang.String VERIFY_ENCRYPT_SALT = "Pair-Verify-Encrypt-Salt";
    private byte[] clientEphemeralPublicKey;
    private java.lang.String controllerId;
    private byte[] encryptionKey;
    private byte[] ephemeralPublicKey;
    private final com.shilapi.xcertplay.airplay.AirPlayIdentity identity;
    private com.shilapi.xcertplay.airplay.PairVerify.ControlKeys keys;
    private final com.shilapi.xcertplay.airplay.PairingStore pairings;
    private byte[] sharedSecret;
    private boolean verified;

    public PairVerify(com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairingStore, "pairings");
        this.identity = airPlayIdentity;
        this.pairings = pairingStore;
    }

    /* JADX INFO: compiled from: PairVerify.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/PairVerify$ControlKeys;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeKey", "<init>", "([B[B)V", "getReadKey", "()[B", "getWriteKey", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ControlKeys {
        private final byte[] readKey;
        private final byte[] writeKey;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.PairVerify.ControlKeys copy$default(com.shilapi.xcertplay.airplay.PairVerify.ControlKeys controlKeys, byte[] bArr, byte[] bArr2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                bArr = controlKeys.readKey;
            }
            if ((i & 2) != 0) {
                bArr2 = controlKeys.writeKey;
            }
            return controlKeys.copy(bArr, bArr2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getReadKey() {
            return this.readKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getWriteKey() {
            return this.writeKey;
        }

        public final com.shilapi.xcertplay.airplay.PairVerify.ControlKeys copy(byte[] readKey, byte[] writeKey) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(readKey, "readKey");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(writeKey, "writeKey");
            return new com.shilapi.xcertplay.airplay.PairVerify.ControlKeys(readKey, writeKey);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.PairVerify.ControlKeys)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.PairVerify.ControlKeys controlKeys = (com.shilapi.xcertplay.airplay.PairVerify.ControlKeys) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.readKey, controlKeys.readKey) && kotlin.jvm.internal.Intrinsics.areEqual(this.writeKey, controlKeys.writeKey);
        }

        public int hashCode() {
            return (java.util.Arrays.hashCode(this.readKey) * 31) + java.util.Arrays.hashCode(this.writeKey);
        }

        public java.lang.String toString() {
            return "ControlKeys(readKey=" + java.util.Arrays.toString(this.readKey) + ", writeKey=" + java.util.Arrays.toString(this.writeKey) + ")";
        }

        public ControlKeys(byte[] bArr, byte[] bArr2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "readKey");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "writeKey");
            this.readKey = bArr;
            this.writeKey = bArr2;
        }

        public final byte[] fpFetchEmitTok() {
            return this.writeKey;
        }

        public final byte[] fpFetchScanTok() {
            return this.readKey;
        }
    }

    /* JADX INFO: renamed from: isVerified, reason: from getter */
    public final boolean getVerified() {
        return this.verified;
    }

    /* JADX INFO: renamed from: fpFetchVerifiedCtlUid, reason: from getter */
    public final java.lang.String getControllerId() {
        return this.controllerId;
    }

    /* JADX INFO: renamed from: fpFetchControlKeys, reason: from getter */
    public final com.shilapi.xcertplay.airplay.PairVerify.ControlKeys getKeys() {
        return this.keys;
    }

    /* JADX INFO: renamed from: getShared, reason: from getter */
    public final byte[] getSharedSecret() {
        return this.sharedSecret;
    }

    public final byte[] handle(byte[] body) {
        java.lang.Byte bFirstOrNull;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(body, "body");
        java.util.Map<java.lang.Integer, byte[]> mapDecode = com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.decode(body);
        byte[] bArr = mapDecode.get(6);
        java.lang.Integer numValueOf = (bArr == null || (bFirstOrNull = kotlin.collections.ArraysKt.firstOrNull(bArr)) == null) ? null : java.lang.Integer.valueOf(bFirstOrNull.byteValue() & 255);
        if (numValueOf != null) {
            try {
                if (numValueOf.intValue() == 1) {
                    return fpOpM2(mapDecode);
                }
            } catch (java.lang.Exception unused) {
                return fpOpErr(numValueOf != null ? numValueOf.intValue() : 0);
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            return fpOpM4(mapDecode);
        }
        return fpOpErr(numValueOf != null ? numValueOf.intValue() : 0);
    }

    private final byte[] fpOpM2(java.util.Map<java.lang.Integer, byte[]> map) {
        byte[] bArr = map.get(3);
        if (bArr == null) {
            return fpOpErr(2);
        }
        com.shilapi.xcertplay.airplay.AirPlayCrypto.X25519KeyPair x25519KeyPairFpOpX25519Generate = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpX25519Generate();
        this.ephemeralPublicKey = x25519KeyPairFpOpX25519Generate.getPublicKey();
        this.clientEphemeralPublicKey = bArr;
        byte[] bArrFpOpX25519Shared = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpX25519Shared(x25519KeyPairFpOpX25519Generate.getPrivateKey(), bArr);
        this.sharedSecret = bArrFpOpX25519Shared;
        byte[] bArrHkdfSha512$default = com.shilapi.xcertplay.airplay.AirPlayCrypto.hkdfSha512$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArrFpOpX25519Shared, com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(VERIFY_ENCRYPT_SALT), com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(VERIFY_ENCRYPT_INFO), 0, 8, null);
        this.encryptionKey = bArrHkdfSha512$default;
        byte[] bytes = this.identity.fpFetchPairingUid().getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.encode(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.Tlv8Item[]{new com.shilapi.xcertplay.airplay.Tlv8Item(6, new byte[]{2}), new com.shilapi.xcertplay.airplay.Tlv8Item(3, x25519KeyPairFpOpX25519Generate.getPublicKey()), new com.shilapi.xcertplay.airplay.Tlv8Item(5, com.shilapi.xcertplay.airplay.AirPlayCrypto.chachaSeal$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArrHkdfSha512$default, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpNonceCaption(MSG02), com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.encode(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.Tlv8Item[]{new com.shilapi.xcertplay.airplay.Tlv8Item(1, bytes), new com.shilapi.xcertplay.airplay.Tlv8Item(10, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpEd25519Stamp(this.identity.getPrivateKey(), com.shilapi.xcertplay.airplay.BytesKt.fpOpConcatBytes(x25519KeyPairFpOpX25519Generate.getPublicKey(), bytes, bArr)))})), null, 8, null))}));
    }

    private final byte[] fpOpM4(java.util.Map<java.lang.Integer, byte[]> map) {
        byte[] bArr = map.get(5);
        byte[] bArr2 = this.encryptionKey;
        byte[] bArr3 = this.sharedSecret;
        byte[] bArr4 = this.ephemeralPublicKey;
        byte[] bArr5 = this.clientEphemeralPublicKey;
        if (bArr2 == null || bArr3 == null || bArr4 == null || bArr5 == null || bArr == null) {
            return fpOpErr(4);
        }
        java.util.Map<java.lang.Integer, byte[]> mapDecode = com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.decode(com.shilapi.xcertplay.airplay.AirPlayCrypto.chachaOpen$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArr2, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpNonceCaption(MSG03), bArr, null, 8, null));
        byte[] bArr6 = mapDecode.get(1);
        byte[] bArr7 = mapDecode.get(10);
        if (bArr6 == null || bArr7 == null) {
            return fpOpErr(4);
        }
        byte[] bArr8 = this.pairings.get(new java.lang.String(bArr6, kotlin.text.Charsets.UTF_8));
        if (bArr8 != null && com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpEd25519Confirm(bArr8, com.shilapi.xcertplay.airplay.BytesKt.fpOpConcatBytes(bArr5, bArr6, bArr4), bArr7)) {
            this.keys = new com.shilapi.xcertplay.airplay.PairVerify.ControlKeys(com.shilapi.xcertplay.airplay.AirPlayCrypto.hkdfSha512$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArr3, com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(CONTROL_SALT), com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(CONTROL_WRITE_KEY_INFO), 0, 8, null), com.shilapi.xcertplay.airplay.AirPlayCrypto.hkdfSha512$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArr3, com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(CONTROL_SALT), com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(CONTROL_READ_KEY_INFO), 0, 8, null));
            this.verified = true;
            this.controllerId = new java.lang.String(bArr6, kotlin.text.Charsets.UTF_8);
            return com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.encode(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.Tlv8Item(6, new byte[]{4})));
        }
        return fpOpErr(4);
    }

    private final byte[] fpOpErr(int i) {
        return com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.encode(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.Tlv8Item[]{new com.shilapi.xcertplay.airplay.Tlv8Item(6, new byte[]{(byte) i}), new com.shilapi.xcertplay.airplay.Tlv8Item(7, new byte[]{2})}));
    }

    /* JADX INFO: compiled from: PairVerify.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/PairVerify$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TYPE_IDENTIFIER", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TYPE_PUBLIC_KEY", "TYPE_ENCRYPTED_DATA", "TYPE_STATE", "TYPE_ERROR", "TYPE_SIGNATURE", "ERROR_AUTHENTICATION", "VERIFY_ENCRYPT_SALT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "VERIFY_ENCRYPT_INFO", "CONTROL_SALT", "CONTROL_READ_KEY_INFO", "CONTROL_WRITE_KEY_INFO", "MSG02", "MSG03", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
