package com.shilapi.xcertplay.iap2.wire;

/* JADX INFO: compiled from: Iap2WireCodec.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000fJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0014J\u0014\u0010\u0015\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017J\u0014\u0010\u0018\u001a\u00020\u00052\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\bJ\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\bJ\"\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\u000bJ\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\bJ\u0018\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\bJ\u0018\u0010 \u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\bJ\u0018\u0010!\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\bJ\u0018\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\bJ\u000e\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005J\u000e\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0005J\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140'2\u0006\u0010$\u001a\u00020\u0005J\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0'2\u0006\u0010$\u001a\u00020\u0005J\u0010\u0010\u0006\u001a\u00020\b2\u0006\u0010)\u001a\u00020*H\u0002¨\u0006+"}, d2 = {"Lcom/shilapi/xcertplay/iap2/wire/Iap2WireCodec;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "void", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "u8", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "i8", "bool", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "u16", "i16", "u32", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "i32", "u64", "bytes", "string", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "strings", "values", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "u16List", "readU8", "offset", "readI8", "readBool", "nonzeroIsTrue", "readU16", "readI16", "readU32", "readI32", "readU64", "readBytes", "payload", "readString", "readStrings", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "readU16List", "byte", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Iap2WireCodec {
    public static final com.shilapi.xcertplay.iap2.wire.Iap2WireCodec INSTANCE = new com.shilapi.xcertplay.iap2.wire.Iap2WireCodec();

    private final int u8(byte b) {
        return b & 255;
    }

    private Iap2WireCodec() {
    }

    /* JADX INFO: renamed from: void, reason: not valid java name */
    public final byte[] m543void() {
        return new byte[0];
    }

    public final byte[] u8(int value) {
        if (value < 0 || value >= 256) {
            throw new java.lang.IllegalArgumentException("u8 value must be in 0..255".toString());
        }
        return new byte[]{(byte) value};
    }

    public final byte[] i8(int value) {
        if (-128 > value || value >= 128) {
            throw new java.lang.IllegalArgumentException("i8 value must be in -128..127".toString());
        }
        return new byte[]{(byte) value};
    }

    public final byte[] bool(boolean value) {
        return u8(value ? 1 : 0);
    }

    public final byte[] u16(int value) {
        if (value < 0 || value >= 65536) {
            throw new java.lang.IllegalArgumentException("u16 value must be in 0..65535".toString());
        }
        return new byte[]{(byte) (value >>> 8), (byte) value};
    }

    public final byte[] i16(int value) {
        if (-32768 > value || value >= 32768) {
            throw new java.lang.IllegalArgumentException("i16 value must be in -32768..32767".toString());
        }
        return u16(value & 65535);
    }

    public final byte[] u32(long value) {
        if (0 > value || value >= 4294967296L) {
            throw new java.lang.IllegalArgumentException("u32 value must be in 0..4294967295".toString());
        }
        return new byte[]{(byte) (value >>> 24), (byte) (value >>> 16), (byte) (value >>> 8), (byte) value};
    }

    public final byte[] u32(int value) {
        return u32(value);
    }

    public final byte[] i32(int value) {
        return u32(((long) value) & 4294967295L);
    }

    public final byte[] u64(long value) {
        if (value < 0) {
            throw new java.lang.IllegalArgumentException("u64 value must be non-negative in this API".toString());
        }
        return new byte[]{(byte) (value >>> 56), (byte) (value >>> 48), (byte) (value >>> 40), (byte) (value >>> 32), (byte) (value >>> 24), (byte) (value >>> 16), (byte) (value >>> 8), (byte) value};
    }

    public final byte[] bytes(byte[] value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        byte[] bArrCopyOf = java.util.Arrays.copyOf(value, value.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final byte[] string(java.lang.String value) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        if (kotlin.text.StringsKt.contains$default(value, (char) 0, false, 2, (java.lang.Object) null)) {
            throw new java.lang.IllegalArgumentException("NUL-terminated strings must not contain U+0000".toString());
        }
        return kotlin.collections.ArraysKt.plus(kotlin.text.StringsKt.encodeToByteArray(value), new byte[]{0});
    }

    public final byte[] strings(java.lang.Iterable<java.lang.String> values) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(values, "values");
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream();
        java.util.Iterator<java.lang.String> it = values.iterator();
        while (it.hasNext()) {
            byteArrayOutputStream.write(string(it.next()));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public final byte[] fpU16Catalog(java.lang.Iterable<java.lang.Integer> iterable) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iterable, "values");
        java.util.List list = kotlin.collections.CollectionsKt.toList(iterable);
        byte[] bArr = new byte[list.size() * 2];
        int i = 0;
        for (java.lang.Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((java.lang.Number) obj).intValue();
            if (iIntValue < 0 || iIntValue >= 65536) {
                throw new java.lang.IllegalArgumentException("u16[] value must be in 0..65535".toString());
            }
            int i3 = i * 2;
            bArr[i3] = (byte) (iIntValue >>> 8);
            bArr[i3 + 1] = (byte) iIntValue;
            i = i2;
        }
        return bArr;
    }

    public static /* synthetic */ int readU8$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec iap2WireCodec, byte[] bArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return iap2WireCodec.fpScanU8(bArr, i);
    }

    public final int fpScanU8(byte[] bArr, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        return u8(bArr[i]);
    }

    public static /* synthetic */ int readI8$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec iap2WireCodec, byte[] bArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return iap2WireCodec.fpScanI8(bArr, i);
    }

    public final int fpScanI8(byte[] bArr, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        return bArr[i];
    }

    public static /* synthetic */ boolean readBool$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec iap2WireCodec, byte[] bArr, int i, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = true;
        }
        return iap2WireCodec.readBool(bArr, i, z);
    }

    public final boolean readBool(byte[] bytes, int offset, boolean nonzeroIsTrue) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        int iFpScanU8 = fpScanU8(bytes, offset);
        if (nonzeroIsTrue) {
            return iFpScanU8 != 0;
        }
        return iFpScanU8 == 1;
    }

    public static /* synthetic */ int readU16$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec iap2WireCodec, byte[] bArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return iap2WireCodec.fpScanU16(bArr, i);
    }

    public final int fpScanU16(byte[] bArr, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        return u8(bArr[i + 1]) | (u8(bArr[i]) << 8);
    }

    public static /* synthetic */ int readI16$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec iap2WireCodec, byte[] bArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return iap2WireCodec.fpScanI16(bArr, i);
    }

    public final int fpScanI16(byte[] bArr, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        int iFpScanU16 = fpScanU16(bArr, i);
        return (32768 & iFpScanU16) != 0 ? iFpScanU16 | (-65536) : iFpScanU16;
    }

    public static /* synthetic */ long readU32$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec iap2WireCodec, byte[] bArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return iap2WireCodec.readU32(bArr, i);
    }

    public final long readU32(byte[] bytes, int offset) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        return ((long) u8(bytes[offset + 3])) | (((long) u8(bytes[offset])) << 24) | (((long) u8(bytes[offset + 1])) << 16) | (((long) u8(bytes[offset + 2])) << 8);
    }

    public static /* synthetic */ int readI32$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec iap2WireCodec, byte[] bArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return iap2WireCodec.fpScanI32(bArr, i);
    }

    public final int fpScanI32(byte[] bArr, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        return (int) readU32(bArr, i);
    }

    public static /* synthetic */ long readU64$default(com.shilapi.xcertplay.iap2.wire.Iap2WireCodec iap2WireCodec, byte[] bArr, int i, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return iap2WireCodec.fpScanU64(bArr, i);
    }

    public final long fpScanU64(byte[] bArr, int i) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "bytes");
        long jU8 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            jU8 = (jU8 << 8) | ((long) INSTANCE.u8(bArr[i + i2]));
        }
        return jU8;
    }

    public final byte[] readBytes(byte[] payload) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        byte[] bArrCopyOf = java.util.Arrays.copyOf(payload, payload.length);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public final java.lang.String readString(byte[] payload) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        if (payload.length == 0 || kotlin.collections.ArraysKt.last(payload) != 0) {
            throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("CSM string is not NUL terminated", null, 2, null);
        }
        byte[] bArrCopyOf = java.util.Arrays.copyOf(payload, payload.length - 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
        return kotlin.text.StringsKt.decodeToString(bArrCopyOf);
    }

    public final java.util.List<java.lang.String> fpScanStrings(byte[] bArr) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
        if (bArr.length == 0) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        if (kotlin.collections.ArraysKt.last(bArr) != 0) {
            throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("CSM string[] is not NUL terminated", null, 2, null);
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int length = bArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (bArr[i2] == 0) {
                arrayList.add(kotlin.text.StringsKt.decodeToString(kotlin.collections.ArraysKt.copyOfRange(bArr, i, i2)));
                i = i2 + 1;
            }
        }
        return arrayList;
    }

    public final java.util.List<java.lang.Integer> fpScanU16Catalog(byte[] bArr) throws com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "payload");
        if (bArr.length % 2 != 0) {
            throw new com.shilapi.xcertplay.iap2.wire.Iap2ProtocolException("CSM u16[] payload has odd length " + bArr.length, null, 2, null);
        }
        int length = bArr.length / 2;
        java.util.ArrayList arrayList = new java.util.ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(java.lang.Integer.valueOf(INSTANCE.fpScanU16(bArr, i * 2)));
        }
        return arrayList;
    }
}
