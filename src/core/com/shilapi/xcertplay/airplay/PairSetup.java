package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: PairSetup.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bJ\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u001c\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b0\u0016H\u0002J\u001c\u0010\u0018\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000b0\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/airplay/PairSetup;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "identity", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "pairings", "Lcom/shilapi/xcertplay/airplay/PairingStore;", "<init>", "(Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;Lcom/shilapi/xcertplay/airplay/PairingStore;)V", "srp", "Lcom/shilapi/xcertplay/airplay/Srp6aSession;", "sessionKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "complete", "getComplete", "()Z", "handle", "body", "m2", "m4", "tlv", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "m6", "err", "state", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PairSetup {

    @java.lang.Deprecated
    public static final java.lang.String ACCESSORY_SIGN_INFO = "Pair-Setup-Accessory-Sign-Info";

    @java.lang.Deprecated
    public static final java.lang.String ACCESSORY_SIGN_SALT = "Pair-Setup-Accessory-Sign-Salt";

    @java.lang.Deprecated
    public static final java.lang.String CONTROLLER_SIGN_INFO = "Pair-Setup-Controller-Sign-Info";

    @java.lang.Deprecated
    public static final java.lang.String CONTROLLER_SIGN_SALT = "Pair-Setup-Controller-Sign-Salt";
    private static final com.shilapi.xcertplay.airplay.PairSetup.Companion Companion = new com.shilapi.xcertplay.airplay.PairSetup.Companion(null);

    @java.lang.Deprecated
    public static final java.lang.String ENCRYPT_INFO = "Pair-Setup-Encrypt-Info";

    @java.lang.Deprecated
    public static final java.lang.String ENCRYPT_SALT = "Pair-Setup-Encrypt-Salt";

    @java.lang.Deprecated
    public static final int ERROR_AUTHENTICATION = 2;

    @java.lang.Deprecated
    public static final java.lang.String MSG05 = "PS-Msg05";

    @java.lang.Deprecated
    public static final java.lang.String MSG06 = "PS-Msg06";

    @java.lang.Deprecated
    public static final java.lang.String SETUP_CODE = "3939";

    @java.lang.Deprecated
    public static final java.lang.String SETUP_USERNAME = "Pair-Setup";

    @java.lang.Deprecated
    public static final int TYPE_ENCRYPTED_DATA = 5;

    @java.lang.Deprecated
    public static final int TYPE_ERROR = 7;

    @java.lang.Deprecated
    public static final int TYPE_IDENTIFIER = 1;

    @java.lang.Deprecated
    public static final int TYPE_METHOD = 0;

    @java.lang.Deprecated
    public static final int TYPE_PROOF = 4;

    @java.lang.Deprecated
    public static final int TYPE_PUBLIC_KEY = 3;

    @java.lang.Deprecated
    public static final int TYPE_SALT = 2;

    @java.lang.Deprecated
    public static final int TYPE_SIGNATURE = 10;

    @java.lang.Deprecated
    public static final int TYPE_STATE = 6;
    private boolean complete;
    private final com.shilapi.xcertplay.airplay.AirPlayIdentity identity;
    private final com.shilapi.xcertplay.airplay.PairingStore pairings;
    private byte[] sessionKey;
    private com.shilapi.xcertplay.airplay.Srp6aSession srp;

    public PairSetup(com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, com.shilapi.xcertplay.airplay.PairingStore pairingStore) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayIdentity, "identity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairingStore, "pairings");
        this.identity = airPlayIdentity;
        this.pairings = pairingStore;
    }

    public final boolean getComplete() {
        return this.complete;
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
                    return fpOpM2();
                }
            } catch (java.lang.Exception unused) {
                return fpOpErr(numValueOf != null ? numValueOf.intValue() : 0);
            }
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            return fpOpM4(mapDecode);
        }
        if (numValueOf != null && numValueOf.intValue() == 5) {
            return fpOpM6(mapDecode);
        }
        return fpOpErr(numValueOf != null ? numValueOf.intValue() : 0);
    }

    private final byte[] fpOpM2() {
        com.shilapi.xcertplay.airplay.Srp6aSession srp6aSessionStart = com.shilapi.xcertplay.airplay.Srp6a.INSTANCE.start(SETUP_USERNAME, SETUP_CODE);
        this.srp = srp6aSessionStart;
        return com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.encode(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.Tlv8Item[]{new com.shilapi.xcertplay.airplay.Tlv8Item(6, new byte[]{2}), new com.shilapi.xcertplay.airplay.Tlv8Item(3, srp6aSessionStart.getPublicKey()), new com.shilapi.xcertplay.airplay.Tlv8Item(2, srp6aSessionStart.getSalt())}));
    }

    private final byte[] fpOpM4(java.util.Map<java.lang.Integer, byte[]> map) {
        byte[] bArr = map.get(3);
        byte[] bArr2 = map.get(4);
        com.shilapi.xcertplay.airplay.Srp6aSession srp6aSession = this.srp;
        if (srp6aSession == null || bArr == null || bArr2 == null) {
            return fpOpErr(4);
        }
        com.shilapi.xcertplay.airplay.Srp6aResult srp6aResultVerify = srp6aSession.verify(bArr, bArr2);
        if (!srp6aResultVerify.fpFetchOk() || srp6aResultVerify.fpFetchSessTok() == null || srp6aResultVerify.fpFetchSrvProof() == null) {
            return fpOpErr(4);
        }
        this.sessionKey = srp6aResultVerify.fpFetchSessTok();
        return com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.encode(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.Tlv8Item[]{new com.shilapi.xcertplay.airplay.Tlv8Item(6, new byte[]{4}), new com.shilapi.xcertplay.airplay.Tlv8Item(4, srp6aResultVerify.fpFetchSrvProof())}));
    }

    private final byte[] fpOpM6(java.util.Map<java.lang.Integer, byte[]> map) {
        byte[] bArr = map.get(5);
        byte[] bArr2 = this.sessionKey;
        if (bArr2 == null || bArr == null) {
            return fpOpErr(6);
        }
        byte[] bArrHkdfSha512$default = com.shilapi.xcertplay.airplay.AirPlayCrypto.hkdfSha512$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArr2, com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(ENCRYPT_SALT), com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(ENCRYPT_INFO), 0, 8, null);
        java.util.Map<java.lang.Integer, byte[]> mapDecode = com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.decode(com.shilapi.xcertplay.airplay.AirPlayCrypto.chachaOpen$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArrHkdfSha512$default, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpNonceCaption(MSG05), bArr, null, 8, null));
        byte[] bArr3 = mapDecode.get(1);
        byte[] bArr4 = mapDecode.get(3);
        byte[] bArr5 = mapDecode.get(10);
        if (bArr3 == null || bArr4 == null || bArr5 == null) {
            return fpOpErr(6);
        }
        if (!com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpEd25519Confirm(bArr4, com.shilapi.xcertplay.airplay.BytesKt.fpOpConcatBytes(com.shilapi.xcertplay.airplay.AirPlayCrypto.hkdfSha512$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArr2, com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(CONTROLLER_SIGN_SALT), com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(CONTROLLER_SIGN_INFO), 0, 8, null), bArr3, bArr4), bArr5)) {
            return fpOpErr(6);
        }
        this.pairings.save(new java.lang.String(bArr3, kotlin.text.Charsets.UTF_8), bArr4);
        byte[] bytes = this.identity.fpFetchPairingUid().getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrChachaSeal$default = com.shilapi.xcertplay.airplay.AirPlayCrypto.chachaSeal$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArrHkdfSha512$default, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpNonceCaption(MSG06), com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.encode(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.Tlv8Item[]{new com.shilapi.xcertplay.airplay.Tlv8Item(1, bytes), new com.shilapi.xcertplay.airplay.Tlv8Item(3, this.identity.getPublicKey()), new com.shilapi.xcertplay.airplay.Tlv8Item(10, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpEd25519Stamp(this.identity.getPrivateKey(), com.shilapi.xcertplay.airplay.BytesKt.fpOpConcatBytes(com.shilapi.xcertplay.airplay.AirPlayCrypto.hkdfSha512$default(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE, bArr2, com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(ACCESSORY_SIGN_SALT), com.shilapi.xcertplay.airplay.BytesKt.fpOpAsciiBytes(ACCESSORY_SIGN_INFO), 0, 8, null), bytes, this.identity.getPublicKey())))})), null, 8, null);
        this.complete = true;
        return com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.encode(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.Tlv8Item[]{new com.shilapi.xcertplay.airplay.Tlv8Item(6, new byte[]{6}), new com.shilapi.xcertplay.airplay.Tlv8Item(5, bArrChachaSeal$default)}));
    }

    private final byte[] fpOpErr(int i) {
        return com.shilapi.xcertplay.airplay.Tlv8Codec.INSTANCE.encode(kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.airplay.Tlv8Item[]{new com.shilapi.xcertplay.airplay.Tlv8Item(6, new byte[]{(byte) i}), new com.shilapi.xcertplay.airplay.Tlv8Item(7, new byte[]{2})}));
    }

    /* JADX INFO: compiled from: PairSetup.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/airplay/PairSetup$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TYPE_METHOD", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TYPE_IDENTIFIER", "TYPE_SALT", "TYPE_PUBLIC_KEY", "TYPE_PROOF", "TYPE_ENCRYPTED_DATA", "TYPE_STATE", "TYPE_ERROR", "TYPE_SIGNATURE", "SETUP_USERNAME", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SETUP_CODE", "ERROR_AUTHENTICATION", "ENCRYPT_SALT", "ENCRYPT_INFO", "CONTROLLER_SIGN_SALT", "CONTROLLER_SIGN_INFO", "ACCESSORY_SIGN_SALT", "ACCESSORY_SIGN_INFO", "MSG05", "MSG06", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
