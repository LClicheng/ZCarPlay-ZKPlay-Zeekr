package com.zcplay.ext.cinema;

import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CinemaBplist.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001:\u00018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0005J\u0010\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001J*\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0019H\u0002J \u0010\u001a\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012H\u0002J2\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0012H\u0002J.\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010#2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\u0012H\u0002J \u0010&\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0012H\u0002J \u0010)\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u0012H\u0002J \u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u001a\u0010,\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.0-2\u0006\u0010/\u001a\u00020\u0005J&\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0007J\u0016\u00105\u001a\u00020.2\u0006\u00106\u001a\u00020.2\u0006\u00107\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaBplist;", "", "<init>", "()V", "MAGIC", "", "isBinaryPlist", "", "bytes", "decode", "encode", "root", "writeObject", "", "out", "Ljava/io/ByteArrayOutputStream;", "node", "objRefSize", "", "lookup", "Lcom/zcplay/ext/cinema/CinemaBplist$IdentityHashMapWrapper;", "writeInteger", "value", "", "writeReal64", "", "writeTypeAndLength", "typeHighNibble", "length", "readObject", "offsets", "", "objIndex", "depth", "readLength", "Lkotlin/Pair;", "markerOff", "info", "readBeLong", "offset", "len", "writeBeInt", "putBeLong", "dst", "parsePlayRequestBody", "", "", "body", "buildPlaybackInfoXml", "durationSec", "positionSec", "rate", "readyToPlay", "buildServerInfoXml", "deviceMac", "features", "IdentityHashMapWrapper", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaBplist {
    public static final CinemaBplist INSTANCE = new CinemaBplist();
    private static final byte[] MAGIC;

    private CinemaBplist() {
    }

    static {
        Charset charset = StandardCharsets.US_ASCII;
        Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
        byte[] bytes = "bplist00".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        MAGIC = bytes;
    }

    public final boolean fpVerifyBinaryPlist(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        if (bArr.length < 40) {
            return false;
        }
        for (int i = 0; i < 8; i++) {
            if (bArr[i] != MAGIC[i]) {
                return false;
            }
        }
        return true;
    }

    public final Object decode(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (!fpVerifyBinaryPlist(bytes)) {
            return null;
        }
        int length = bytes.length;
        int i = length - 32;
        int i2 = bytes[length - 26] & 255;
        int i3 = bytes[length - 25] & 255;
        int iFpScanBeLong = (int) fpScanBeLong(bytes, length - 24, 8);
        int iFpScanBeLong2 = (int) fpScanBeLong(bytes, length - 16, 8);
        int iFpScanBeLong3 = (int) fpScanBeLong(bytes, length - 8, 8);
        if (1 > i2 || i2 >= 9 || 1 > i3 || i3 >= 9 || iFpScanBeLong <= 0 || iFpScanBeLong2 < 0 || iFpScanBeLong2 >= iFpScanBeLong || iFpScanBeLong3 < 8 || (iFpScanBeLong * i2) + iFpScanBeLong3 > i) {
            return null;
        }
        int[] iArr = new int[iFpScanBeLong];
        for (int i4 = 0; i4 < iFpScanBeLong; i4++) {
            iArr[i4] = (int) fpScanBeLong(bytes, (i4 * i2) + iFpScanBeLong3, i2);
        }
        return readObject(bytes, iArr, i3, iFpScanBeLong2, 0);
    }

    public final byte[] encode(Object root) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        encode$collect(map, arrayList, root);
        int size = arrayList.size();
        int i = 2;
        int i2 = size < 256 ? 1 : size < 65536 ? 2 : 4;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        byteArrayOutputStream.write(MAGIC);
        int[] iArr = new int[size];
        IdentityHashMapWrapper identityHashMapWrapper = new IdentityHashMapWrapper(arrayList, map);
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = byteArrayOutputStream.size();
            writeObject(byteArrayOutputStream, arrayList.get(i3), i2, identityHashMapWrapper);
        }
        int size2 = byteArrayOutputStream.size();
        if (size2 < 256) {
            i = 1;
        } else if (size2 >= 65536) {
            i = 4;
        }
        for (int i4 = 0; i4 < size; i4++) {
            fpEmitBeInt(byteArrayOutputStream, iArr[i4], i);
        }
        byte[] bArr = new byte[32];
        bArr[6] = (byte) i;
        bArr[7] = (byte) i2;
        fpPlaceBeLong(bArr, 8, size);
        fpPlaceBeLong(bArr, 16, 0L);
        fpPlaceBeLong(bArr, 24, size2);
        byteArrayOutputStream.write(bArr);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    private static final int encode$collect(HashMap<Object, Integer> map, ArrayList<Object> arrayList, Object obj) {
        Integer num;
        if (obj != null && (((obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number)) && (num = map.get(obj)) != null)) {
            return num.intValue();
        }
        int size = arrayList.size();
        arrayList.add(obj);
        if (obj != null && ((obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number))) {
            map.put(obj, Integer.valueOf(size));
        }
        if (obj instanceof Map) {
            Map map2 = (Map) obj;
            Iterator it = map2.keySet().iterator();
            while (it.hasNext()) {
                Object next = it.next();
                String string = next != null ? next.toString() : null;
                if (string == null) {
                    string = "";
                }
                encode$collect(map, arrayList, string);
            }
            Iterator it2 = map2.values().iterator();
            while (it2.hasNext()) {
                encode$collect(map, arrayList, it2.next());
            }
        } else if (obj instanceof List) {
            Iterator it3 = ((List) obj).iterator();
            while (it3.hasNext()) {
                encode$collect(map, arrayList, it3.next());
            }
        }
        return size;
    }

    /* JADX INFO: compiled from: CinemaBplist.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0001R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaBplist$IdentityHashMapWrapper;", "", "objects", "", "valueIndex", "", "", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "indexOf", "node", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class IdentityHashMapWrapper {
        private final List<Object> objects;
        private final Map<Object, Integer> valueIndex;

        public IdentityHashMapWrapper(List<? extends Object> list, Map<Object, Integer> map) {
            Intrinsics.checkNotNullParameter(list, "objects");
            Intrinsics.checkNotNullParameter(map, "valueIndex");
            this.objects = list;
            this.valueIndex = map;
        }

        public final int indexOf(Object node) {
            Integer num;
            if (node != null && (((node instanceof String) || (node instanceof Boolean) || (node instanceof Number)) && (num = this.valueIndex.get(node)) != null)) {
                return num.intValue();
            }
            int size = this.objects.size();
            for (int i = 0; i < size; i++) {
                if (this.objects.get(i) == node) {
                    return i;
                }
            }
            return 0;
        }
    }

    private final void writeObject(ByteArrayOutputStream out, Object node, int objRefSize, IdentityHashMapWrapper lookup) {
        if (node == null) {
            out.write(0);
            return;
        }
        if (node instanceof Boolean) {
            out.write(((Boolean) node).booleanValue() ? 9 : 8);
            return;
        }
        if (node instanceof Integer) {
            fpEmitInteger(out, ((Number) node).intValue());
            return;
        }
        if (node instanceof Long) {
            fpEmitInteger(out, ((Number) node).longValue());
            return;
        }
        if (node instanceof Short) {
            fpEmitInteger(out, ((Number) node).shortValue());
            return;
        }
        if (node instanceof Byte) {
            fpEmitInteger(out, ((Number) node).byteValue());
            return;
        }
        if (node instanceof Float) {
            fpEmitReal64(out, ((Number) node).floatValue());
            return;
        }
        if (node instanceof Double) {
            fpEmitReal64(out, ((Number) node).doubleValue());
            return;
        }
        if (node instanceof byte[]) {
            byte[] bArr = (byte[]) node;
            fpEmitKindAndLength(out, 64, bArr.length);
            out.write(bArr);
            return;
        }
        if (node instanceof String) {
            CharSequence charSequence = (CharSequence) node;
            for (int i = 0; i < charSequence.length(); i++) {
                if (charSequence.charAt(i) >= 128) {
                    String str = (String) node;
                    Charset charset = StandardCharsets.UTF_16BE;
                    Intrinsics.checkNotNullExpressionValue(charset, "UTF_16BE");
                    byte[] bytes = str.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    fpEmitKindAndLength(out, 96, str.length());
                    out.write(bytes);
                    return;
                }
            }
            Charset charset2 = StandardCharsets.US_ASCII;
            Intrinsics.checkNotNullExpressionValue(charset2, "US_ASCII");
            byte[] bytes2 = ((String) node).getBytes(charset2);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            fpEmitKindAndLength(out, 80, bytes2.length);
            out.write(bytes2);
            return;
        }
        if (node instanceof List) {
            List list = (List) node;
            fpEmitKindAndLength(out, 160, list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fpEmitBeInt(out, lookup.indexOf(it.next()), objRefSize);
            }
            return;
        }
        if (node instanceof Map) {
            Map map = (Map) node;
            fpEmitKindAndLength(out, 208, map.size());
            List list2 = CollectionsKt.toList(map.entrySet());
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                Object key = ((Map.Entry) it2.next()).getKey();
                String string = key != null ? key.toString() : null;
                if (string == null) {
                    string = "";
                }
                fpEmitBeInt(out, lookup.indexOf(string), objRefSize);
            }
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                fpEmitBeInt(out, lookup.indexOf(((Map.Entry) it3.next()).getValue()), objRefSize);
            }
            return;
        }
        String string2 = node.toString();
        Charset charset3 = StandardCharsets.US_ASCII;
        Intrinsics.checkNotNullExpressionValue(charset3, "US_ASCII");
        byte[] bytes3 = string2.getBytes(charset3);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        fpEmitKindAndLength(out, 80, bytes3.length);
        out.write(bytes3);
    }

    private final void fpEmitInteger(ByteArrayOutputStream byteArrayOutputStream, long j) {
        if (0 <= j && j < 256) {
            byteArrayOutputStream.write(16);
            byteArrayOutputStream.write(((int) j) & 255);
            return;
        }
        if (0 <= j && j < 65536) {
            byteArrayOutputStream.write(17);
            fpEmitBeInt(byteArrayOutputStream, (int) j, 2);
        } else if (0 <= j && j < 4294967296L) {
            byteArrayOutputStream.write(18);
            fpEmitBeInt(byteArrayOutputStream, (int) j, 4);
        } else {
            byteArrayOutputStream.write(19);
            byte[] bArr = new byte[8];
            fpPlaceBeLong(bArr, 0, j);
            byteArrayOutputStream.write(bArr);
        }
    }

    private final void fpEmitReal64(ByteArrayOutputStream byteArrayOutputStream, double d) {
        byteArrayOutputStream.write(35);
        byte[] bArr = new byte[8];
        fpPlaceBeLong(bArr, 0, Double.doubleToRawLongBits(d));
        byteArrayOutputStream.write(bArr);
    }

    private final void fpEmitKindAndLength(ByteArrayOutputStream byteArrayOutputStream, int i, int i2) {
        if (i2 < 15) {
            byteArrayOutputStream.write(i | i2);
        } else {
            byteArrayOutputStream.write(i | 15);
            fpEmitInteger(byteArrayOutputStream, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object readObject(byte[] bytes, int[] offsets, int objRefSize, int objIndex, int depth) {
        int i;
        long jFpScanBeLong;
        int i2;
        Pair<Integer, Integer> length;
        String string;
        CinemaBplist cinemaBplist = this;
        byte[] bArr = bytes;
        int[] iArr = offsets;
        int i3 = objRefSize;
        Serializable serializableValueOf = null;
        if (depth > 32 || objIndex < 0 || objIndex >= iArr.length || 8 > (i = iArr[objIndex]) || i >= bArr.length - 32) {
            return null;
        }
        byte b = bArr[i];
        int i4 = b & 240;
        int i5 = b & 15;
        int i6 = 0;
        if (i4 == 0) {
            if (i5 == 8) {
                serializableValueOf = false;
            } else if (i5 == 9) {
                serializableValueOf = true;
            }
            return serializableValueOf;
        }
        if (i4 == 16) {
            int i7 = 1 << i5;
            if (1 <= i7 && i7 < 17) {
                int i8 = i + 1;
                if (i8 + i7 <= bArr.length - 32) {
                    if (i7 == 16) {
                        jFpScanBeLong = cinemaBplist.fpScanBeLong(bArr, i + 9, 8);
                    } else {
                        jFpScanBeLong = cinemaBplist.fpScanBeLong(bArr, i8, i7);
                    }
                    return Long.valueOf(jFpScanBeLong);
                }
            }
            return null;
        }
        if (i4 == 32) {
            int i9 = 1 << i5;
            int i10 = i + 1;
            if (i10 + i9 > bArr.length - 32) {
                return null;
            }
            if (i9 == 4) {
                serializableValueOf = Double.valueOf(Float.intBitsToFloat((int) cinemaBplist.fpScanBeLong(bArr, i10, 4)));
            } else if (i9 == 8) {
                serializableValueOf = Double.valueOf(Double.longBitsToDouble(cinemaBplist.fpScanBeLong(bArr, i10, 8)));
            }
            return serializableValueOf;
        }
        if (i4 == 48) {
            if (i + 9 > bArr.length - 32) {
                return null;
            }
            return Double.valueOf(Double.longBitsToDouble(cinemaBplist.fpScanBeLong(bArr, i + 1, 8)));
        }
        if (i4 == 64) {
            Pair<Integer, Integer> length2 = cinemaBplist.readLength(bArr, i, i5);
            if (length2 == null) {
                return null;
            }
            int iIntValue = ((Number) length2.component1()).intValue();
            int iIntValue2 = ((Number) length2.component2()).intValue();
            if (iIntValue < 0 || (i2 = iIntValue + iIntValue2) > bArr.length - 32) {
                return null;
            }
            return (Serializable) ArraysKt.copyOfRange(bArr, iIntValue2, i2);
        }
        if (i4 == 80) {
            Pair<Integer, Integer> length3 = cinemaBplist.readLength(bArr, i, i5);
            if (length3 == null) {
                return null;
            }
            int iIntValue3 = ((Number) length3.component1()).intValue();
            int iIntValue4 = ((Number) length3.component2()).intValue();
            if (iIntValue3 < 0 || iIntValue4 + iIntValue3 > bArr.length - 32) {
                return null;
            }
            Charset charset = StandardCharsets.US_ASCII;
            Intrinsics.checkNotNullExpressionValue(charset, "US_ASCII");
            return new String(bArr, iIntValue4, iIntValue3, charset);
        }
        if (i4 == 96) {
            Pair<Integer, Integer> length4 = cinemaBplist.readLength(bArr, i, i5);
            if (length4 == null) {
                return null;
            }
            int iIntValue5 = ((Number) length4.component1()).intValue();
            int iIntValue6 = ((Number) length4.component2()).intValue();
            int i11 = iIntValue5 * 2;
            if (i11 < 0 || iIntValue6 + i11 > bArr.length - 32) {
                return null;
            }
            Charset charset2 = StandardCharsets.UTF_16BE;
            Intrinsics.checkNotNullExpressionValue(charset2, "UTF_16BE");
            return new String(bArr, iIntValue6, i11, charset2);
        }
        if (i4 == 160) {
            Pair<Integer, Integer> length5 = cinemaBplist.readLength(bArr, i, i5);
            if (length5 == null) {
                return null;
            }
            int iIntValue7 = ((Number) length5.component1()).intValue();
            int iIntValue8 = ((Number) length5.component2()).intValue();
            if (iIntValue7 < 0 || (iIntValue7 * i3) + iIntValue8 > bArr.length - 32) {
                return null;
            }
            ArrayList arrayList = new ArrayList(iIntValue7);
            while (i6 < iIntValue7) {
                arrayList.add(cinemaBplist.readObject(bArr, offsets, i3, (int) cinemaBplist.fpScanBeLong(bArr, (i6 * i3) + iIntValue8, i3), depth + 1));
                i6++;
                i3 = objRefSize;
            }
            return arrayList;
        }
        if (i4 != 208 || (length = cinemaBplist.readLength(bArr, i, i5)) == null) {
            return null;
        }
        int iIntValue9 = ((Number) length.component1()).intValue();
        int iIntValue10 = ((Number) length.component2()).intValue();
        int i12 = iIntValue9 * i3;
        int i13 = iIntValue10 + i12;
        if (iIntValue9 < 0 || i12 + i13 > bArr.length - 32) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iIntValue9);
        while (i6 < iIntValue9) {
            int i14 = i6 * i3;
            int iFpScanBeLong = (int) cinemaBplist.fpScanBeLong(bArr, iIntValue10 + i14, i3);
            int iFpScanBeLong2 = (int) cinemaBplist.fpScanBeLong(bArr, i14 + i13, i3);
            int i15 = depth + 1;
            Object object = cinemaBplist.readObject(bArr, iArr, i3, iFpScanBeLong, i15);
            if (object == null || (string = object.toString()) == null) {
                cinemaBplist = this;
                bArr = bytes;
                i3 = objRefSize;
            } else {
                cinemaBplist = this;
                bArr = bytes;
                i3 = objRefSize;
                linkedHashMap.put(string, cinemaBplist.readObject(bArr, offsets, i3, iFpScanBeLong2, i15));
            }
            i6++;
            iArr = offsets;
        }
        return linkedHashMap;
    }

    private final Pair<Integer, Integer> readLength(byte[] bytes, int markerOff, int info) {
        int i;
        int i2;
        int i3;
        if (info < 15) {
            return TuplesKt.to(Integer.valueOf(info), Integer.valueOf(markerOff + 1));
        }
        int i4 = markerOff + 1;
        if (i4 >= bytes.length - 32) {
            return null;
        }
        int i5 = bytes[i4];
        if ((i5 & 240) == 16 && 1 <= (i = 1 << (i5 & 15)) && i < 9 && (i3 = (i2 = markerOff + 2) + i) <= bytes.length - 32) {
            return TuplesKt.to(Integer.valueOf((int) fpScanBeLong(bytes, i2, i)), Integer.valueOf(i3));
        }
        return null;
    }

    private final long fpScanBeLong(byte[] bArr, int i, int i2) {
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j = (j << 8) | (((long) bArr[i + i3]) & 255);
        }
        return j;
    }

    private final void fpEmitBeInt(ByteArrayOutputStream byteArrayOutputStream, int i, int i2) {
        while (true) {
            i2--;
            if (-1 >= i2) {
                return;
            } else {
                byteArrayOutputStream.write((i >>> (i2 * 8)) & 255);
            }
        }
    }

    private final void fpPlaceBeLong(byte[] bArr, int i, long j) {
        for (int i2 = 0; i2 < 8; i2++) {
            bArr[i + i2] = (byte) ((j >>> ((7 - i2) * 8)) & 255);
        }
    }

    public final Map<String, String> fpDecodeStreamReqBody(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "body");
        if (fpVerifyBinaryPlist(bArr)) {
            Object objDecode = decode(bArr);
            Map map = objDecode instanceof Map ? (Map) objDecode : null;
            if (map == null) {
                return MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    linkedHashMap.put(str, value.toString());
                }
            }
            return linkedHashMap;
        }
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        String str2 = new String(bArr, charset);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = StringsKt.lineSequence(str2).iterator();
        while (it.hasNext()) {
            String string = StringsKt.trim((String) it.next()).toString();
            int iIndexOf$default = StringsKt.indexOf$default(string, ':', 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                String strSubstring = string.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String string2 = StringsKt.trim(strSubstring).toString();
                String strSubstring2 = string.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                linkedHashMap2.put(string2, StringsKt.trim(strSubstring2).toString());
            }
        }
        return linkedHashMap2;
    }

    public final String fpComposePlaybackMetaXml(double d, double d2, double d3, boolean z) {
        double dCoerceAtLeast = RangesKt.coerceAtLeast(d, 0.0d);
        double dCoerceAtLeast2 = RangesKt.coerceAtLeast(d2, 0.0d);
        String str = z ? "<true/>" : "<false/>";
        StringBuilder sb = new StringBuilder(768);
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<!DOCTYPE plist PUBLIC \"-//Apple//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\">\n<plist version=\"1.0\">\n<dict>\n<key>duration</key><real>");
        sb.append(dCoerceAtLeast);
        sb.append("</real>\n<key>loadedTimeRanges</key><array><dict><key>duration</key><real>");
        sb.append(dCoerceAtLeast);
        sb.append("</real><key>start</key><real>0.0</real></dict></array>\n<key>playbackBufferEmpty</key><false/>\n<key>playbackBufferFull</key><true/>\n<key>playbackLikelyToKeepUp</key><true/>\n<key>position</key><real>");
        sb.append(dCoerceAtLeast2);
        sb.append("</real>\n<key>rate</key><real>");
        sb.append(d3);
        sb.append("</real>\n<key>readyToPlay</key>");
        sb.append(str);
        sb.append("\n<key>seekableTimeRanges</key><array><dict><key>duration</key><real>");
        sb.append(dCoerceAtLeast);
        sb.append("</real><key>start</key><real>0.0</real></dict></array>\n</dict>\n</plist>\n");
        return sb.toString();
    }

    public final String fpComposeSrvMetaXml(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "deviceMac");
        StringBuilder sb = new StringBuilder(512);
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<!DOCTYPE plist PUBLIC \"-//Apple//DTD PLIST 1.0//EN\" \"http://www.apple.com/DTDs/PropertyList-1.0.dtd\">\n<plist version=\"1.0\">\n<dict>\n<key>deviceid</key><string>");
        sb.append(str);
        sb.append("</string>\n<key>features</key><integer>");
        sb.append(j);
        sb.append("</integer>\n<key>model</key><string>AppleTV3,2</string>\n<key>protovers</key><string>1.0</string>\n<key>srcvers</key><string>220.68</string>\n<key>vv</key><integer>2</integer>\n</dict>\n</plist>\n");
        return sb.toString();
    }
}
