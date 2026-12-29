package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: Tlv8Codec.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/airplay/Tlv8Item;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "type", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(I[B)V", "getType", "()I", "getValue", "()[B", "component1", "component2", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Tlv8Item {
    private final int type;
    private final byte[] value;

    public static /* synthetic */ com.shilapi.xcertplay.airplay.Tlv8Item copy$default(com.shilapi.xcertplay.airplay.Tlv8Item tlv8Item, int i, byte[] bArr, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            i = tlv8Item.type;
        }
        if ((i2 & 2) != 0) {
            bArr = tlv8Item.value;
        }
        return tlv8Item.copy(i, bArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final byte[] getValue() {
        return this.value;
    }

    public final com.shilapi.xcertplay.airplay.Tlv8Item copy(int type, byte[] value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        return new com.shilapi.xcertplay.airplay.Tlv8Item(type, value);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.Tlv8Item)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.Tlv8Item tlv8Item = (com.shilapi.xcertplay.airplay.Tlv8Item) other;
        return this.type == tlv8Item.type && kotlin.jvm.internal.Intrinsics.areEqual(this.value, tlv8Item.value);
    }

    public int hashCode() {
        return (java.lang.Integer.hashCode(this.type) * 31) + java.util.Arrays.hashCode(this.value);
    }

    public java.lang.String toString() {
        return "Tlv8Item(type=" + this.type + ", value=" + java.util.Arrays.toString(this.value) + ")";
    }

    public Tlv8Item(int i, byte[] bArr) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "value");
        this.type = i;
        this.value = bArr;
    }

    public final int getType() {
        return this.type;
    }

    public final byte[] getValue() {
        return this.value;
    }
}
