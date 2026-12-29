package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayIdentity.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "privateKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "publicKey", "pairingId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([B[BLjava/lang/String;)V", "getPrivateKey", "()[B", "getPublicKey", "getPairingId", "()Ljava/lang/String;", "publicKeyHex", "getPublicKeyHex", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AirPlayIdentity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.AirPlayIdentity.Companion INSTANCE = new com.shilapi.xcertplay.airplay.AirPlayIdentity.Companion(null);
    private final java.lang.String pairingId;
    private final byte[] privateKey;
    private final byte[] publicKey;

    public static /* synthetic */ com.shilapi.xcertplay.airplay.AirPlayIdentity copy$default(com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity, byte[] bArr, byte[] bArr2, java.lang.String str, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            bArr = airPlayIdentity.privateKey;
        }
        if ((i & 2) != 0) {
            bArr2 = airPlayIdentity.publicKey;
        }
        if ((i & 4) != 0) {
            str = airPlayIdentity.pairingId;
        }
        return airPlayIdentity.copy(bArr, bArr2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getPrivateKey() {
        return this.privateKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getPublicKey() {
        return this.publicKey;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final java.lang.String getPairingId() {
        return this.pairingId;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayIdentity copy(byte[] privateKey, byte[] publicKey, java.lang.String pairingId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(privateKey, "privateKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(pairingId, "pairingId");
        return new com.shilapi.xcertplay.airplay.AirPlayIdentity(privateKey, publicKey, pairingId);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.AirPlayIdentity)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.AirPlayIdentity airPlayIdentity = (com.shilapi.xcertplay.airplay.AirPlayIdentity) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.privateKey, airPlayIdentity.privateKey) && kotlin.jvm.internal.Intrinsics.areEqual(this.publicKey, airPlayIdentity.publicKey) && kotlin.jvm.internal.Intrinsics.areEqual(this.pairingId, airPlayIdentity.pairingId);
    }

    public int hashCode() {
        return (((java.util.Arrays.hashCode(this.privateKey) * 31) + java.util.Arrays.hashCode(this.publicKey)) * 31) + this.pairingId.hashCode();
    }

    public java.lang.String toString() {
        return "AirPlayIdentity(privateKey=" + java.util.Arrays.toString(this.privateKey) + ", publicKey=" + java.util.Arrays.toString(this.publicKey) + ", pairingId=" + this.pairingId + ")";
    }

    public AirPlayIdentity(byte[] bArr, byte[] bArr2, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "privateKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "publicKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "pairingId");
        this.privateKey = bArr;
        this.publicKey = bArr2;
        this.pairingId = str;
    }

    public final byte[] getPrivateKey() {
        return this.privateKey;
    }

    public final byte[] getPublicKey() {
        return this.publicKey;
    }

    public final java.lang.String fpFetchPairingUid() {
        return this.pairingId;
    }

    public final java.lang.String getPublicKeyHex() {
        return com.shilapi.xcertplay.airplay.BytesKt.toHexString(this.publicKey);
    }

    /* JADX INFO: compiled from: AirPlayIdentity.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayIdentity$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "generate", "Lcom/shilapi/xcertplay/airplay/AirPlayIdentity;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.airplay.AirPlayIdentity generate() {
            com.shilapi.xcertplay.airplay.AirPlayCrypto.Ed25519KeyPair ed25519KeyPairFpOpEd25519Generate = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpEd25519Generate();
            byte[] privateKey = ed25519KeyPairFpOpEd25519Generate.getPrivateKey();
            byte[] publicKey = ed25519KeyPairFpOpEd25519Generate.getPublicKey();
            java.lang.String string = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new com.shilapi.xcertplay.airplay.AirPlayIdentity(privateKey, publicKey, string);
        }
    }
}
