package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: BplistCodec.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001:\u00043456B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0005J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0001J:\u0010\n\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u000eH\u0002J\u0018\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010!\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u000eH\u0002J(\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u000eH\u0002J \u0010'\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u000eH\u0002J\u0018\u0010(\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0018H\u0002J \u0010)\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0018X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u000eX\u0082T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BplistCodec;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "magic", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "decode", "bytes", "encode", "root", "readObject", "offsets", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "refSize", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", "depth", "limits", "Lcom/shilapi/xcertplay/airplay/BplistCodec$Limits;", "encodeString", "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "encodeInt", "number", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "encodeUnsignedInt", "Ljava/math/BigInteger;", "marker", "type", "count", "refBytes", "refs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bigEndian", "size", "writeBigEndian", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", "offset", "readReference", "charge", "readBigEndianLong", "APPLE_EPOCH_SECONDS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_DEPTH", "WORK_PER_BYTE", "WORK_BASE", "MAX_READS", "MAX_PAYLOAD_BYTES", "SMALL_PAYLOAD_BYTES", "INITIAL_CAPACITY", "Limits", "Node", "Leaf", "Container", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BplistCodec {
    private static final double APPLE_EPOCH_SECONDS = 9.783072E8d;
    private static final int INITIAL_CAPACITY = 64;
    public static final com.shilapi.xcertplay.airplay.BplistCodec INSTANCE = new com.shilapi.xcertplay.airplay.BplistCodec();
    private static final int MAX_DEPTH = 32;
    private static final long MAX_PAYLOAD_BYTES = 4194304;
    private static final long MAX_READS = 100000;
    private static final long SMALL_PAYLOAD_BYTES = 64;
    private static final long WORK_BASE = 1024;
    private static final long WORK_PER_BYTE = 4;
    private static final byte[] magic;

    private BplistCodec() {
    }

    static {
        byte[] bytes = "bplist00".getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        magic = bytes;
    }

    public final java.lang.Object decode(byte[] bytes) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.length < 40) {
            throw new java.lang.IllegalArgumentException("bplist: too short".toString());
        }
        byte[] bArr = magic;
        if (!java.util.Arrays.equals(kotlin.collections.ArraysKt.copyOfRange(bytes, 0, bArr.length), bArr)) {
            throw new java.lang.IllegalArgumentException("bplist: bad magic".toString());
        }
        int length = bytes.length;
        int i = length - 32;
        int i2 = bytes[length - 26] & 255;
        int i3 = bytes[length - 25] & 255;
        if (1 > i2 || i2 >= 9 || 1 > i3 || i3 >= 9) {
            throw new java.lang.IllegalArgumentException("bplist: bad offset or reference size".toString());
        }
        long jFpScanBigEndianLong = fpScanBigEndianLong(bytes, length - 24, 8);
        long jFpScanBigEndianLong2 = fpScanBigEndianLong(bytes, length - 16, 8);
        long jFpScanBigEndianLong3 = fpScanBigEndianLong(bytes, length - 8, 8);
        if (1 > jFpScanBigEndianLong || jFpScanBigEndianLong > i || 0 > jFpScanBigEndianLong2 || jFpScanBigEndianLong2 >= jFpScanBigEndianLong) {
            throw new java.lang.IllegalArgumentException("bplist: bad object count".toString());
        }
        long length2 = bArr.length;
        long j = i;
        if (jFpScanBigEndianLong3 > j || length2 > jFpScanBigEndianLong3 || (((long) i2) * jFpScanBigEndianLong) + jFpScanBigEndianLong3 > j) {
            throw new java.lang.IllegalArgumentException("bplist: bad offset table".toString());
        }
        int i4 = (int) jFpScanBigEndianLong;
        long[] jArr = new long[i4];
        int i5 = 0;
        while (i5 < i4) {
            int i6 = i4;
            long[] jArr2 = jArr;
            long jFpScanBigEndianLong4 = fpScanBigEndianLong(bytes, (((long) i5) * ((long) i2)) + jFpScanBigEndianLong3, i2);
            if (magic.length > jFpScanBigEndianLong4 || jFpScanBigEndianLong4 >= jFpScanBigEndianLong3) {
                throw new java.lang.IllegalArgumentException("bplist: object offset out of range".toString());
            }
            jArr2[i5] = jFpScanBigEndianLong4;
            i5++;
            i4 = i6;
            jArr = jArr2;
        }
        long length3 = (((long) bytes.length) * WORK_PER_BYTE) + WORK_BASE;
        return readObject(bytes, jArr, i3, (int) jFpScanBigEndianLong2, 0, new com.shilapi.xcertplay.airplay.BplistCodec.Limits(java.lang.Math.min(length3, MAX_READS), java.lang.Math.min(length3, 4194304L)));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final byte[] encode(java.lang.Object root) throws kotlin.NoWhenBranchMatchedException {
        int i;
        byte[] bArrPlus;
        java.util.ArrayList arrayList = new java.util.ArrayList();
        int iEncode$add = encode$add(arrayList, root);
        int i2 = 1;
        if (arrayList.size() > 65535) {
            i = 4;
        } else {
            i = arrayList.size() > 255 ? 2 : 1;
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(arrayList.size() + 2);
        byte[] bArr = magic;
        arrayList2.add(bArr);
        int length = bArr.length;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(arrayList.size());
        java.util.Iterator it = arrayList.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            java.lang.Object next = it.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            com.shilapi.xcertplay.airplay.BplistCodec.Node node = (com.shilapi.xcertplay.airplay.BplistCodec.Node) next;
            arrayList3.add(java.lang.Integer.valueOf(length));
            if (node instanceof com.shilapi.xcertplay.airplay.BplistCodec.Leaf) {
                bArrPlus = ((com.shilapi.xcertplay.airplay.BplistCodec.Leaf) node).getBody();
            } else {
                if (!(node instanceof com.shilapi.xcertplay.airplay.BplistCodec.Container)) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                com.shilapi.xcertplay.airplay.BplistCodec.Container container = (com.shilapi.xcertplay.airplay.BplistCodec.Container) node;
                bArrPlus = kotlin.collections.ArraysKt.plus(container.getHead(), fpOpRefBytes(container.getRefs(), i));
            }
            arrayList2.add(bArrPlus);
            length += bArrPlus.length;
        }
        if (length > 65535) {
            i2 = 4;
        } else if (length > 255) {
            i2 = 2;
        }
        java.util.Iterator it2 = arrayList3.iterator();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            java.lang.Object next2 = it2.next();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            arrayList2.add(fpOpBigEndian(((java.lang.Number) next2).intValue(), i2));
        }
        byte[] bArr2 = new byte[32];
        bArr2[6] = (byte) i2;
        bArr2[7] = (byte) i;
        fpEmitBigEndian(bArr2, 8, arrayList.size(), 8);
        fpEmitBigEndian(bArr2, 16, iEncode$add, 8);
        fpEmitBigEndian(bArr2, 24, length, 8);
        arrayList2.add(bArr2);
        byte[][] bArr3 = (byte[][]) arrayList2.toArray(new byte[0][]);
        return com.shilapi.xcertplay.airplay.BytesKt.fpOpConcatBytes((byte[][]) java.util.Arrays.copyOf(bArr3, bArr3.length));
    }

    private static final int encode$add(java.util.ArrayList<com.shilapi.xcertplay.airplay.BplistCodec.Node> arrayList, java.lang.Object obj) {
        com.shilapi.xcertplay.airplay.BplistCodec.Leaf leaf;
        int size = arrayList.size();
        arrayList.add(new com.shilapi.xcertplay.airplay.BplistCodec.Leaf(new byte[0]));
        if (obj instanceof java.lang.Boolean) {
            arrayList.set(size, new com.shilapi.xcertplay.airplay.BplistCodec.Leaf(new byte[]{((java.lang.Boolean) obj).booleanValue() ? (byte) 9 : (byte) 8}));
            return size;
        }
        if (obj instanceof java.math.BigInteger) {
            java.math.BigInteger bigInteger = (java.math.BigInteger) obj;
            if (bigInteger.signum() < 0) {
                throw new java.lang.IllegalArgumentException("bplist: negative integers are not supported".toString());
            }
            if (bigInteger.bitLength() > 64) {
                throw new java.lang.IllegalArgumentException("bplist: integer exceeds 64 bits".toString());
            }
            arrayList.set(size, new com.shilapi.xcertplay.airplay.BplistCodec.Leaf(INSTANCE.fpPackUnsignedInt(bigInteger)));
            return size;
        }
        if ((obj instanceof java.lang.Byte) || (obj instanceof java.lang.Short) || (obj instanceof java.lang.Integer) || (obj instanceof java.lang.Long)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
            long jLongValue = ((java.lang.Number) obj).longValue();
            if (jLongValue >= 0) {
                leaf = new com.shilapi.xcertplay.airplay.BplistCodec.Leaf(INSTANCE.fpPackInt(jLongValue));
            } else {
                leaf = new com.shilapi.xcertplay.airplay.BplistCodec.Leaf(kotlin.collections.ArraysKt.plus(new byte[]{35}, INSTANCE.fpOpBigEndian(java.lang.Double.doubleToRawLongBits(jLongValue), 8)));
            }
            arrayList.set(size, leaf);
            return size;
        }
        if ((obj instanceof java.lang.Float) || (obj instanceof java.lang.Double)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
            arrayList.set(size, new com.shilapi.xcertplay.airplay.BplistCodec.Leaf(kotlin.collections.ArraysKt.plus(new byte[]{35}, INSTANCE.fpOpBigEndian(java.lang.Double.doubleToRawLongBits(((java.lang.Number) obj).doubleValue()), 8))));
            return size;
        }
        if (obj instanceof java.lang.String) {
            arrayList.set(size, new com.shilapi.xcertplay.airplay.BplistCodec.Leaf(INSTANCE.encodeString((java.lang.String) obj)));
            return size;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            arrayList.set(size, new com.shilapi.xcertplay.airplay.BplistCodec.Leaf(kotlin.collections.ArraysKt.plus(INSTANCE.fpOpMarker(4, bArr.length), bArr)));
            return size;
        }
        if (obj instanceof java.util.List) {
            java.lang.Iterable iterable = (java.lang.Iterable) obj;
            java.util.ArrayList arrayList2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(iterable, 10));
            java.util.Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(java.lang.Integer.valueOf(encode$add(arrayList, it.next())));
            }
            arrayList.set(size, new com.shilapi.xcertplay.airplay.BplistCodec.Container(INSTANCE.fpOpMarker(10, ((java.util.List) obj).size()), kotlin.collections.CollectionsKt.toIntArray(arrayList2)));
            return size;
        }
        if (obj instanceof java.util.Map) {
            java.util.List list = kotlin.collections.CollectionsKt.toList(((java.util.Map) obj).entrySet());
            java.util.List list2 = list;
            java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
            java.util.Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(java.lang.Integer.valueOf(encode$add(arrayList, java.lang.String.valueOf(((java.util.Map.Entry) it2.next()).getKey()))));
            }
            int[] intArray = kotlin.collections.CollectionsKt.toIntArray(arrayList3);
            java.util.ArrayList arrayList4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
            java.util.Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList4.add(java.lang.Integer.valueOf(encode$add(arrayList, ((java.util.Map.Entry) it3.next()).getValue())));
            }
            arrayList.set(size, new com.shilapi.xcertplay.airplay.BplistCodec.Container(INSTANCE.fpOpMarker(13, list.size()), kotlin.collections.ArraysKt.plus(intArray, kotlin.collections.CollectionsKt.toIntArray(arrayList4))));
            return size;
        }
        throw new java.lang.IllegalArgumentException("bplist: unsupported value " + obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final java.lang.Object readObject(byte[] bytes, long[] offsets, int refSize, int index, int depth, com.shilapi.xcertplay.airplay.BplistCodec.Limits limits) {
        java.lang.Boolean bool;
        java.io.Serializable serializableValueOf;
        com.shilapi.xcertplay.airplay.BplistCodec bplistCodec = this;
        byte[] bArr = bytes;
        long[] jArr = offsets;
        int i = refSize;
        com.shilapi.xcertplay.airplay.BplistCodec.Limits limits2 = limits;
        if (depth > 32) {
            throw new java.lang.IllegalArgumentException("bplist: nested too deep".toString());
        }
        limits2.fpAssignReads(limits2.getReads() - 1);
        if (limits2.getReads() < 0) {
            throw new java.lang.IllegalArgumentException("bplist: expands to more objects than its size allows".toString());
        }
        if (index < 0 || index >= jArr.length) {
            throw new java.lang.IllegalArgumentException("bplist: reference out of range".toString());
        }
        kotlin.jvm.internal.Ref.IntRef intRef = new kotlin.jvm.internal.Ref.IntRef();
        intRef.element = (int) jArr[index];
        byte b = bArr[intRef.element];
        int i2 = (b & 255) >>> 4;
        int i3 = b & 15;
        boolean z = true;
        intRef.element++;
        int i4 = 0;
        switch (i2) {
            case 0:
                if (i3 == 0) {
                    bool = null;
                } else if (i3 == 8) {
                    bool = false;
                } else if (i3 == 9) {
                    bool = true;
                } else {
                    throw new java.lang.IllegalArgumentException("bplist: unsupported primitive 0x0" + i3);
                }
                return bool;
            case 1:
                if (i3 > 3) {
                    throw new java.lang.IllegalArgumentException("bplist: integer wider than 8 bytes".toString());
                }
                return java.lang.Long.valueOf(bplistCodec.fpScanBigEndianLong(bArr, intRef.element, 1 << i3));
            case 2:
                int i5 = 1 << i3;
                if (i5 == 4) {
                    kotlin.jvm.internal.FloatCompanionObject floatCompanionObject = kotlin.jvm.internal.FloatCompanionObject.INSTANCE;
                    serializableValueOf = java.lang.Float.valueOf(java.lang.Float.intBitsToFloat((int) bplistCodec.fpScanBigEndianLong(bArr, intRef.element, i5)));
                } else if (i5 == 8) {
                    kotlin.jvm.internal.DoubleCompanionObject doubleCompanionObject = kotlin.jvm.internal.DoubleCompanionObject.INSTANCE;
                    serializableValueOf = java.lang.Double.valueOf(java.lang.Double.longBitsToDouble(bplistCodec.fpScanBigEndianLong(bArr, intRef.element, i5)));
                } else {
                    throw new java.lang.IllegalArgumentException("bplist: unsupported real size " + i5);
                }
                return serializableValueOf;
            case 3:
                kotlin.jvm.internal.DoubleCompanionObject doubleCompanionObject2 = kotlin.jvm.internal.DoubleCompanionObject.INSTANCE;
                return new java.util.Date(java.lang.Math.round((java.lang.Double.longBitsToDouble(bplistCodec.fpScanBigEndianLong(bArr, intRef.element, 8)) + APPLE_EPOCH_SECONDS) * ((double) 1000)));
            case 4:
                int object$readCount = readObject$readCount(i3, bArr, intRef);
                bplistCodec.fpOpCharge(limits2, object$readCount);
                return (java.io.Serializable) kotlin.collections.ArraysKt.copyOfRange(bArr, intRef.element, intRef.element + object$readCount);
            case 5:
                int object$readCount2 = readObject$readCount(i3, bArr, intRef);
                bplistCodec.fpOpCharge(limits2, object$readCount2);
                return new java.lang.String(bArr, intRef.element, object$readCount2, kotlin.text.Charsets.US_ASCII);
            case 6:
                int object$readCount3 = readObject$readCount(i3, bArr, intRef);
                long j = ((long) object$readCount3) * ((long) 2);
                if (j > bArr.length - intRef.element) {
                    throw new java.lang.IllegalArgumentException("bplist: string longer than the data".toString());
                }
                bplistCodec.fpOpCharge(limits2, j);
                return new java.lang.String(bArr, intRef.element, object$readCount3 * 2, kotlin.text.Charsets.UTF_16BE);
            case 7:
            case com.shilapi.xcertplay.transport.NcmTrafficCounter.IPV4_PROTOCOL_OFFSET /* 9 */:
            case 11:
            default:
                java.lang.String string = java.lang.Integer.toString(i2, kotlin.text.CharsKt.checkRadix(16));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                throw new java.lang.IllegalArgumentException("bplist: unsupported object type 0x" + string);
            case 8:
                if (i3 > 7) {
                    throw new java.lang.IllegalArgumentException("bplist: uid wider than 8 bytes".toString());
                }
                return java.lang.Long.valueOf(bplistCodec.fpScanBigEndianLong(bArr, intRef.element, i3 + 1));
            case 10:
            case 12:
                int object$readCount4 = readObject$readCount(i3, bArr, intRef);
                long j2 = i;
                if (((long) object$readCount4) * j2 > bArr.length - intRef.element) {
                    throw new java.lang.IllegalArgumentException("bplist: array larger than the data".toString());
                }
                java.util.ArrayList arrayList = new java.util.ArrayList(java.lang.Math.min(object$readCount4, 64));
                while (i4 < object$readCount4) {
                    arrayList.add(bplistCodec.readObject(bArr, offsets, i, bplistCodec.fpScanReference(bArr, ((long) intRef.element) + (((long) i4) * j2), i), depth + 1, limits));
                    i4++;
                    i = refSize;
                }
                return arrayList;
            case 13:
                int object$readCount5 = readObject$readCount(i3, bArr, intRef);
                long j3 = i;
                if (((long) object$readCount5) * ((long) 2) * j3 > bArr.length - intRef.element) {
                    throw new java.lang.IllegalArgumentException("bplist: dictionary larger than the data".toString());
                }
                java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(object$readCount5);
                while (i4 < object$readCount5) {
                    boolean z2 = z;
                    long j4 = j3;
                    int iFpScanReference = bplistCodec.fpScanReference(bArr, ((long) intRef.element) + (((long) i4) * j4), i);
                    int iFpScanReference2 = bplistCodec.fpScanReference(bArr, ((long) intRef.element) + (((long) (object$readCount5 + i4)) * j4), i);
                    int i6 = depth + 1;
                    java.lang.Object object = bplistCodec.readObject(bArr, jArr, i, iFpScanReference, i6, limits2);
                    if (!(object instanceof java.lang.String)) {
                        throw new java.lang.IllegalArgumentException("bplist: dictionary key is not a string".toString());
                    }
                    bplistCodec = this;
                    bArr = bytes;
                    jArr = offsets;
                    i = refSize;
                    limits2 = limits;
                    linkedHashMap.put(object, bplistCodec.readObject(bArr, jArr, i, iFpScanReference2, i6, limits2));
                    i4++;
                    z = z2;
                    j3 = j4;
                }
                return linkedHashMap;
        }
    }

    private static final int readObject$readCount(int i, byte[] bArr, kotlin.jvm.internal.Ref.IntRef intRef) {
        if (i != 15) {
            return i;
        }
        byte b = bArr[intRef.element];
        intRef.element++;
        int i2 = 1 << (b & 15);
        if (i2 > 8) {
            throw new java.lang.IllegalArgumentException("bplist: count wider than 8 bytes".toString());
        }
        long jFpScanBigEndianLong = INSTANCE.fpScanBigEndianLong(bArr, intRef.element, i2);
        intRef.element += i2;
        if (0 > jFpScanBigEndianLong || jFpScanBigEndianLong > bArr.length - intRef.element) {
            throw new java.lang.IllegalArgumentException("bplist: count larger than the data".toString());
        }
        return (int) jFpScanBigEndianLong;
    }

    private final byte[] encodeString(java.lang.String value) {
        java.lang.String str = value;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) > 127) {
                byte[] bArrFpOpMarker = fpOpMarker(6, value.length());
                byte[] bytes = value.getBytes(kotlin.text.Charsets.UTF_16BE);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                return kotlin.collections.ArraysKt.plus(bArrFpOpMarker, bytes);
            }
        }
        byte[] bArrFpOpMarker2 = fpOpMarker(5, value.length());
        byte[] bytes2 = value.getBytes(kotlin.text.Charsets.US_ASCII);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return kotlin.collections.ArraysKt.plus(bArrFpOpMarker2, bytes2);
    }

    private final byte[] fpPackInt(long j) {
        int i;
        int i2 = 2;
        if (j > 4294967295L) {
            i = 8;
        } else if (j > 65535) {
            i = 4;
        } else {
            i = j > 255 ? 2 : 1;
        }
        if (i == 2) {
            i2 = 1;
        } else if (i != 4) {
            i2 = i != 8 ? 0 : 3;
        }
        return kotlin.collections.ArraysKt.plus(new byte[]{(byte) (i2 | 16)}, fpOpBigEndian(j, i));
    }

    private final byte[] fpPackUnsignedInt(java.math.BigInteger bigInteger) {
        int i;
        int i2 = 2;
        if (bigInteger.bitLength() > 32) {
            i = 8;
        } else if (bigInteger.bitLength() > 16) {
            i = 4;
        } else {
            i = bigInteger.bitLength() > 8 ? 2 : 1;
        }
        if (i == 2) {
            i2 = 1;
        } else if (i != 4) {
            i2 = i != 8 ? 0 : 3;
        }
        byte[] byteArray = bigInteger.toByteArray();
        byte[] bArr = {(byte) (i2 | 16)};
        kotlin.jvm.internal.Intrinsics.checkNotNull(byteArray);
        return kotlin.collections.ArraysKt.plus(bArr, kotlin.collections.ArraysKt.copyOfRange(byteArray, byteArray.length - i, byteArray.length));
    }

    private final byte[] fpOpMarker(int i, int i2) {
        int i3;
        int i4;
        if (i2 < 15) {
            return new byte[]{(byte) ((i << 4) | i2)};
        }
        if (i2 > 65535) {
            i3 = 4;
        } else {
            i3 = i2 > 255 ? 2 : 1;
        }
        if (i3 != 2) {
            i4 = i3 != 4 ? 0 : 2;
        } else {
            i4 = 1;
        }
        return kotlin.collections.ArraysKt.plus(new byte[]{(byte) ((i << 4) | 15), (byte) (i4 | 16)}, fpOpBigEndian(i2, i3));
    }

    private final byte[] fpOpRefBytes(int[] iArr, int i) {
        byte[] bArr = new byte[iArr.length * i];
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            fpEmitBigEndian(bArr, i2 * i, iArr[i2], i);
        }
        return bArr;
    }

    private final byte[] fpOpBigEndian(long j, int i) {
        byte[] bArr = new byte[i];
        fpEmitBigEndian(bArr, 0, j, i);
        return bArr;
    }

    private final void fpEmitBigEndian(byte[] bArr, int i, long j, int i2) {
        while (true) {
            i2--;
            if (-1 >= i2) {
                return;
            }
            bArr[i + i2] = (byte) (255 & j);
            j >>>= 8;
        }
    }

    private final int fpScanReference(byte[] bArr, long j, int i) {
        long jFpScanBigEndianLong = fpScanBigEndianLong(bArr, j, i);
        if (0 > jFpScanBigEndianLong || jFpScanBigEndianLong >= 2147483648L) {
            throw new java.lang.IllegalArgumentException("bplist: reference out of range".toString());
        }
        return (int) jFpScanBigEndianLong;
    }

    private final void fpOpCharge(com.shilapi.xcertplay.airplay.BplistCodec.Limits limits, long j) {
        if (j <= SMALL_PAYLOAD_BYTES) {
            return;
        }
        limits.setPayload(limits.getPayload() - j);
        if (limits.getPayload() < 0) {
            throw new java.lang.IllegalArgumentException("bplist: shared data is read more often than its size allows".toString());
        }
    }

    private final long fpScanBigEndianLong(byte[] bArr, long j, int i) {
        long j2 = 0;
        if (j < 0 || ((long) i) + j > bArr.length) {
            throw new java.lang.IllegalArgumentException("bplist: value runs past the data".toString());
        }
        int i2 = (int) j;
        for (int i3 = 0; i3 < i; i3++) {
            j2 = (j2 << 8) | (((long) bArr[i2 + i3]) & 255);
        }
        return j2;
    }

    /* JADX INFO: compiled from: BplistCodec.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BplistCodec$Limits;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reads", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "payload", "<init>", "(JJ)V", "getReads", "()J", "setReads", "(J)V", "getPayload", "setPayload", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Limits {
        private long payload;
        private long reads;

        public Limits(long j, long j2) {
            this.reads = j;
            this.payload = j2;
        }

        public final void fpAssignReads(long j) {
            this.reads = j;
        }

        /* JADX INFO: renamed from: fpFetchReads, reason: from getter */
        public final long getReads() {
            return this.reads;
        }

        public final long getPayload() {
            return this.payload;
        }

        public final void setPayload(long j) {
            this.payload = j;
        }
    }

    /* JADX INFO: compiled from: BplistCodec.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BplistCodec$Node;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "Lcom/shilapi/xcertplay/airplay/BplistCodec$Container;", "Lcom/shilapi/xcertplay/airplay/BplistCodec$Leaf;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static abstract class Node {
        public /* synthetic */ Node(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Node() {
        }
    }

    /* JADX INFO: compiled from: BplistCodec.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BplistCodec$Leaf;", "Lcom/shilapi/xcertplay/airplay/BplistCodec$Node;", "body", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([B)V", "getBody", "()[B", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Leaf extends com.shilapi.xcertplay.airplay.BplistCodec.Node {
        private final byte[] body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Leaf(byte[] bArr) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "body");
            this.body = bArr;
        }

        public final byte[] getBody() {
            return this.body;
        }
    }

    /* JADX INFO: compiled from: BplistCodec.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BplistCodec$Container;", "Lcom/shilapi/xcertplay/airplay/BplistCodec$Node;", "head", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "refs", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "([B[I)V", "getHead", "()[B", "getRefs", "()[I", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Container extends com.shilapi.xcertplay.airplay.BplistCodec.Node {
        private final byte[] head;
        private final int[] refs;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Container(byte[] bArr, int[] iArr) {
            super(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "head");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(iArr, "refs");
            this.head = bArr;
            this.refs = iArr;
        }

        /* JADX INFO: renamed from: fpFetchRefs, reason: from getter */
        public final int[] getRefs() {
            return this.refs;
        }

        public final byte[] getHead() {
            return this.head;
        }
    }
}
