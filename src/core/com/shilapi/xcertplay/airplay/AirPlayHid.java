package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlayHid.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\rJ\u001c\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010\u0010\u001a\u00020\rJ\u001c\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010\u0010\u001a\u00020\rJ\u001c\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010\u0010\u001a\u00020\rJ\u0014\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0005J\u000e\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0005J6\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\rH\u0002J\u0018\u0010#\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0018\u0010$\u001a\u00020%2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002J\u0014\u0010\"\u001a\u00020\u00152\n\u0010)\u001a\u00020%\"\u00020\u0005H\u0002J\u0010\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0005H\u0002J \u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AirPlayHid;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TOUCH_HID_UID", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "KNOB_HID_UID", "MEDIA_HID_UID", "TELEPHONY_HID_UID", "TOUCH_CONTACTS", "BYTES_PER_FINGER", "touchHidDevice", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "xMax", "yMax", "displayUuid", "knobHidDevice", "mediaHidDevice", "telephonyHidDevice", "touchReport", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "contacts", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/AirPlayContact;", "knobReport", "state", "Lcom/shilapi/xcertplay/airplay/AirPlayKnobState;", "mediaReport", "index", "telephonyReport", "hidDeviceEntry", "uid", "name", "descriptor", "multitouchDescriptor", "fingerCollection", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "knobDescriptor", "mediaDescriptor", "telephonyDescriptor", "bytes", "clampAxis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", "writeU16Le", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "target", "offset", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AirPlayHid {
    private static final int BYTES_PER_FINGER = 6;
    public static final com.shilapi.xcertplay.airplay.AirPlayHid INSTANCE;
    public static final int KNOB_HID_UID = 707406379;
    public static final int MEDIA_HID_UID = 707406380;
    public static final int TELEPHONY_HID_UID = 707406381;
    public static final int TOUCH_CONTACTS = 2;
    public static final int TOUCH_HID_UID = 707406378;
    private static final byte[] knobDescriptor;
    private static final byte[] mediaDescriptor;
    private static final byte[] telephonyDescriptor;

    private AirPlayHid() {
    }

    public final java.util.Map<java.lang.String, java.lang.Object> fpTapHidNode(int i, int i2, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "displayUuid");
        return fpHidNodeEntry(TOUCH_HID_UID, "xcertplay Touchscreen", fpOpMultitouchDescriptor(i, i2), str);
    }

    public final java.util.Map<java.lang.String, java.lang.Object> fpKnobHidNode(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "displayUuid");
        return fpHidNodeEntry(KNOB_HID_UID, "xcertplay Knob", knobDescriptor, str);
    }

    public final java.util.Map<java.lang.String, java.lang.Object> fpMediaHidNode(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "displayUuid");
        return fpHidNodeEntry(MEDIA_HID_UID, "xcertplay Media", mediaDescriptor, str);
    }

    public final java.util.Map<java.lang.String, java.lang.Object> fpTelephonyHidNode(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "displayUuid");
        return fpHidNodeEntry(TELEPHONY_HID_UID, "xcertplay Telephony", telephonyDescriptor, str);
    }

    public final byte[] fpTapDigest(java.util.List<com.shilapi.xcertplay.airplay.AirPlayContact> list) {
        java.lang.Object next;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "contacts");
        byte[] bArr = new byte[12];
        for (int i = 0; i < 2; i++) {
            int i2 = i * 6;
            bArr[i2] = (byte) i;
            java.util.Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((com.shilapi.xcertplay.airplay.AirPlayContact) next).getId() != i);
            com.shilapi.xcertplay.airplay.AirPlayContact airPlayContact = (com.shilapi.xcertplay.airplay.AirPlayContact) next;
            if (airPlayContact != null) {
                bArr[i2 + 1] = airPlayContact.fpFetchDown();
                fpEmitU16Le(bArr, i2 + 2, (int) java.lang.Math.round(kotlin.ranges.RangesKt.coerceAtLeast(airPlayContact.getX(), 0.0d)));
                fpEmitU16Le(bArr, i2 + 4, (int) java.lang.Math.round(kotlin.ranges.RangesKt.coerceAtLeast(airPlayContact.getY(), 0.0d)));
            }
        }
        return bArr;
    }

    public final byte[] fpKnobDigest(com.shilapi.xcertplay.airplay.AirPlayKnobState airPlayKnobState) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayKnobState, "state");
        return new byte[]{(byte) ((airPlayKnobState.fpFetchSelect() ? 1 : 0) | (airPlayKnobState.fpFetchHome() ? 2 : 0) | (airPlayKnobState.fpFetchBack() ? 4 : 0)), fpBoundAxis(airPlayKnobState.getX()), fpBoundAxis(airPlayKnobState.getY()), fpBoundAxis(airPlayKnobState.fpFetchAxle())};
    }

    public final byte[] fpMediaDigest(int i) {
        return new byte[]{(byte) i};
    }

    public final byte[] fpTelephonyDigest(int i) {
        return new byte[]{(byte) i};
    }

    private final java.util.Map<java.lang.String, java.lang.Object> fpHidNodeEntry(int i, java.lang.String str, byte[] bArr, java.lang.String str2) {
        java.lang.String string = java.lang.Integer.toString(i, kotlin.text.CharsKt.checkRadix(16));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("hidProductID", 1L), kotlin.TuplesKt.to("hidVendorID", 2L), kotlin.TuplesKt.to("hidCountryCode", 0L), kotlin.TuplesKt.to("uuid", string), kotlin.TuplesKt.to("name", str), kotlin.TuplesKt.to("displayUUID", str2), kotlin.TuplesKt.to("hidDescriptor", bArr)});
    }

    private final byte[] fpOpMultitouchDescriptor(int i, int i2) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        arrayList.addAll(kotlin.collections.ArraysKt.toList(new int[]{5, 13, 9, 4, 161, 1}));
        for (int i3 = 0; i3 < 2; i3++) {
            arrayList.addAll(kotlin.collections.ArraysKt.toList(INSTANCE.fpOpFingerCollection(i, i2)));
        }
        arrayList.add(192);
        java.util.ArrayList arrayList2 = arrayList;
        java.util.ArrayList arrayList3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        java.util.Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(java.lang.Byte.valueOf((byte) ((java.lang.Number) it.next()).intValue()));
        }
        return kotlin.collections.CollectionsKt.toByteArray(arrayList3);
    }

    private final int[] fpOpFingerCollection(int i, int i2) {
        return new int[]{5, 13, 9, 34, 161, 2, 9, 56, com.shilapi.xcertplay.transport.Ch341I2cTransport.STOP, 8, 149, 1, 129, 2, 21, 0, 37, 1, 9, 51, com.shilapi.xcertplay.transport.Ch341I2cTransport.STOP, 1, 149, 1, 129, 2, 149, 7, 129, 3, 5, 1, 38, i & 255, (i >> 8) & 255, 9, 48, com.shilapi.xcertplay.transport.Ch341I2cTransport.STOP, 16, 149, 1, 129, 2, 38, i2 & 255, (i2 >> 8) & 255, 9, 49, 129, 2, 192};
    }

    static {
        com.shilapi.xcertplay.airplay.AirPlayHid airPlayHid = new com.shilapi.xcertplay.airplay.AirPlayHid();
        INSTANCE = airPlayHid;
        knobDescriptor = airPlayHid.descriptor(5, 1, 9, 8, 161, 1, 5, 9, 9, 1, 21, 0, 37, 1, com.shilapi.xcertplay.transport.Ch341I2cTransport.STOP, 1, 149, 1, 129, 2, 5, 12, 10, 35, 2, 10, 36, 2, 149, 2, 129, 2, 149, 5, 129, 1, 5, 1, 9, 1, 161, 0, 9, 48, 9, 49, 21, 129, 37, 127, com.shilapi.xcertplay.transport.Ch341I2cTransport.STOP, 8, 149, 2, 129, 2, 192, 9, 56, 21, 129, 37, 127, com.shilapi.xcertplay.transport.Ch341I2cTransport.STOP, 8, 149, 1, 129, 6, 192);
        mediaDescriptor = airPlayHid.descriptor(5, 12, 9, 1, 161, 1, 21, 0, 37, 8, 5, 12, 10, 0, 0, 10, 176, 0, 10, 177, 0, 10, 205, 0, 10, 181, 0, 10, 182, 0, 10, 158, 2, 10, 179, 0, 10, 180, 0, com.shilapi.xcertplay.transport.Ch341I2cTransport.STOP, 8, 149, 1, 129, 0, 192);
        telephonyDescriptor = airPlayHid.descriptor(5, 11, 9, 7, 161, 1, 21, 0, 37, 17, 5, 11, 9, 0, 9, 32, 9, 33, 9, 38, 9, 47, 9, 176, 9, 177, 9, 178, 9, 179, 9, 180, 9, 181, 9, 182, 9, 183, 9, 184, 9, 185, 9, 186, 9, 187, 5, 7, 9, 42, com.shilapi.xcertplay.transport.Ch341I2cTransport.STOP, 8, 149, 1, 129, 0, 192);
    }

    private final byte[] descriptor(int... bytes) {
        int length = bytes.length;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) bytes[i];
        }
        return bArr;
    }

    private final byte fpBoundAxis(int i) {
        return (byte) kotlin.ranges.RangesKt.coerceIn(i, -127, 127);
    }

    private final void fpEmitU16Le(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 & 255);
        bArr[i + 1] = (byte) ((i2 >>> 8) & 255);
    }
}
