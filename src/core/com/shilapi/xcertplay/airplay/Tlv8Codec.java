package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: Tlv8Codec.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u000e\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/Tlv8Codec;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "SEPARATOR_TYPE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_FRAGMENT", "encode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "items", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/Tlv8Item;", "decode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "buffer", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Tlv8Codec {
    public static final com.shilapi.xcertplay.airplay.Tlv8Codec INSTANCE = new com.shilapi.xcertplay.airplay.Tlv8Codec();
    private static final int MAX_FRAGMENT = 255;
    private static final int SEPARATOR_TYPE = 255;

    private Tlv8Codec() {
    }

    public final byte[] encode(java.util.List<com.shilapi.xcertplay.airplay.Tlv8Item> items) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(items, "items");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.lang.Integer numValueOf = null;
        for (com.shilapi.xcertplay.airplay.Tlv8Item tlv8Item : items) {
            int type = tlv8Item.getType();
            if (numValueOf != null && numValueOf.intValue() == type) {
                arrayList.add(new byte[]{-1, 0});
            }
            int i = 0;
            while (true) {
                int iMin = java.lang.Math.min(255, tlv8Item.getValue().length - i);
                arrayList.add(new byte[]{(byte) tlv8Item.getType(), (byte) iMin});
                int i2 = iMin + i;
                arrayList.add(kotlin.collections.ArraysKt.copyOfRange(tlv8Item.getValue(), i, i2));
                if (i2 >= tlv8Item.getValue().length) {
                    break;
                }
                i = i2;
            }
            numValueOf = java.lang.Integer.valueOf(tlv8Item.getType());
        }
        byte[][] bArr = (byte[][]) arrayList.toArray(new byte[0][]);
        return com.shilapi.xcertplay.airplay.BytesKt.fpOpConcatBytes((byte[][]) java.util.Arrays.copyOf(bArr, bArr.length));
    }

    public final java.util.Map<java.lang.Integer, byte[]> decode(byte[] buffer) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buffer, "buffer");
        java.util.HashMap map = new java.util.HashMap();
        int i = 0;
        java.lang.Integer numValueOf = null;
        int i2 = 0;
        while (true) {
            int i3 = i + 2;
            if (i3 > buffer.length) {
                break;
            }
            int i4 = buffer[i] & 255;
            int i5 = buffer[i + 1] & 255;
            int i6 = i3 + i5;
            if (i6 > buffer.length) {
                break;
            }
            byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(buffer, i3, i6);
            if (numValueOf != null && i4 == numValueOf.intValue() && i2 == 255) {
                byte[] bArr = (byte[]) map.get(java.lang.Integer.valueOf(i4));
                java.util.HashMap map2 = map;
                java.lang.Integer numValueOf2 = java.lang.Integer.valueOf(i4);
                if (bArr != null) {
                    bArrCopyOfRange = kotlin.collections.ArraysKt.plus(bArr, bArrCopyOfRange);
                }
                map2.put(numValueOf2, bArrCopyOfRange);
            } else {
                map.put(java.lang.Integer.valueOf(i4), bArrCopyOfRange);
            }
            numValueOf = java.lang.Integer.valueOf(i4);
            i2 = i5;
            i = i6;
        }
        return map;
    }
}
