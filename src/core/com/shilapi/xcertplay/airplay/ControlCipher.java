package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: ControlCipher.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/airplay/ControlCipher;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeKey", "<init>", "([B[B)V", "readCounter", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "writeCounter", "decrypt", "Lcom/shilapi/xcertplay/airplay/ControlCipher$Decrypted;", "buffer", "encrypt", "plaintext", "readU16Le", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "source", "offset", "Decrypted", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ControlCipher {
    private static final com.shilapi.xcertplay.airplay.ControlCipher.Companion Companion = new com.shilapi.xcertplay.airplay.ControlCipher.Companion(null);

    @java.lang.Deprecated
    public static final int HEADER_SIZE = 2;

    @java.lang.Deprecated
    public static final int MAX_PAYLOAD = 16384;

    @java.lang.Deprecated
    public static final int TAG_SIZE = 16;
    private long readCounter;
    private final byte[] readKey;
    private long writeCounter;
    private final byte[] writeKey;

    /* JADX INFO: compiled from: ControlCipher.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/ControlCipher$Decrypted;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "data", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rest", "<init>", "([B[B)V", "getData", "()[B", "getRest", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Decrypted {
        private final byte[] data;
        private final byte[] rest;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.ControlCipher.Decrypted copy$default(com.shilapi.xcertplay.airplay.ControlCipher.Decrypted decrypted, byte[] bArr, byte[] bArr2, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                bArr = decrypted.data;
            }
            if ((i & 2) != 0) {
                bArr2 = decrypted.rest;
            }
            return decrypted.copy(bArr, bArr2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final byte[] getData() {
            return this.data;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getRest() {
            return this.rest;
        }

        public final com.shilapi.xcertplay.airplay.ControlCipher.Decrypted copy(byte[] data, byte[] rest) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(data, "data");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rest, "rest");
            return new com.shilapi.xcertplay.airplay.ControlCipher.Decrypted(data, rest);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.ControlCipher.Decrypted)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.ControlCipher.Decrypted decrypted = (com.shilapi.xcertplay.airplay.ControlCipher.Decrypted) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.data, decrypted.data) && kotlin.jvm.internal.Intrinsics.areEqual(this.rest, decrypted.rest);
        }

        public int hashCode() {
            return (java.util.Arrays.hashCode(this.data) * 31) + java.util.Arrays.hashCode(this.rest);
        }

        public java.lang.String toString() {
            return "Decrypted(data=" + java.util.Arrays.toString(this.data) + ", rest=" + java.util.Arrays.toString(this.rest) + ")";
        }

        public Decrypted(byte[] bArr, byte[] bArr2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "data");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "rest");
            this.data = bArr;
            this.rest = bArr2;
        }

        public final byte[] fpFetchRest() {
            return this.rest;
        }

        public final byte[] getData() {
            return this.data;
        }
    }

    public ControlCipher(byte[] bArr, byte[] bArr2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "readKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr2, "writeKey");
        this.readKey = bArr;
        this.writeKey = bArr2;
    }

    public final com.shilapi.xcertplay.airplay.ControlCipher.Decrypted decrypt(byte[] buffer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i = 0;
        while (buffer.length - i >= 2) {
            int i2 = i + 2;
            int iFpScanU16Le = fpScanU16Le(buffer, i) + i2 + 16;
            if (buffer.length < iFpScanU16Le) {
                break;
            }
            arrayList.add(com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpChachaEnterCore(this.readKey, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpNonce64(this.readCounter), kotlin.collections.ArraysKt.copyOfRange(buffer, i2, iFpScanU16Le), kotlin.collections.ArraysKt.copyOfRange(buffer, i, i2)));
            this.readCounter++;
            i = iFpScanU16Le;
        }
        byte[][] bArr = (byte[][]) arrayList.toArray(new byte[0][]);
        return new com.shilapi.xcertplay.airplay.ControlCipher.Decrypted(com.shilapi.xcertplay.airplay.BytesKt.fpOpConcatBytes((byte[][]) java.util.Arrays.copyOf(bArr, bArr.length)), kotlin.collections.ArraysKt.copyOfRange(buffer, i, buffer.length));
    }

    public final byte[] encrypt(byte[] plaintext) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(plaintext, "plaintext");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int i = 0;
        while (true) {
            int i2 = i + 16384;
            byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(plaintext, i, java.lang.Math.min(i2, plaintext.length));
            byte[] bArr = {(byte) bArrCopyOfRange.length, (byte) (bArrCopyOfRange.length >>> 8)};
            byte[] bArrFpOpChachaSeal = com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpChachaSeal(this.writeKey, com.shilapi.xcertplay.airplay.AirPlayCrypto.INSTANCE.fpOpNonce64(this.writeCounter), bArrCopyOfRange, bArr);
            arrayList.add(bArr);
            arrayList.add(bArrFpOpChachaSeal);
            this.writeCounter++;
            if (i2 >= plaintext.length) {
                byte[][] bArr2 = (byte[][]) arrayList.toArray(new byte[0][]);
                return com.shilapi.xcertplay.airplay.BytesKt.fpOpConcatBytes((byte[][]) java.util.Arrays.copyOf(bArr2, bArr2.length));
            }
            i = i2;
        }
    }

    private final int fpScanU16Le(byte[] bArr, int i) {
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255);
    }

    /* JADX INFO: compiled from: ControlCipher.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/ControlCipher$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "HEADER_SIZE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TAG_SIZE", "MAX_PAYLOAD", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
