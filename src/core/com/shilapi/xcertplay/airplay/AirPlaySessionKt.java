package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AirPlaySession.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0000\u001a$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\tH\u0000\u001a\u001a\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0000\u001a\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0000\u001a\f\u0010\u0013\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\"\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00152\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002\u001a\u0012\u0010\u0016\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002\u001a\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0019\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"MAIN_BUFFERED_FEATURE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "findIphoneCornerMask", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "value", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "depth", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "setupEnabledFeatures", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "config", "Lcom/shilapi/xcertplay/airplay/AirPlayConfig;", "proposed", "teardownStreamTypes", "body", "safeClose", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closeable", "Ljava/io/Closeable;", "toHex", "asMap", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "string", "long", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Ljava/lang/Object;)Ljava/lang/Long;", "shared"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AirPlaySessionKt {
    public static final java.lang.String MAIN_BUFFERED_FEATURE = "mainBuffered";

    public static /* synthetic */ byte[] findIphoneCornerMask$default(java.lang.Object obj, int i, int i2, java.lang.Object obj2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return fpLookupHandsetCornerMask(obj, i);
    }

    public static final byte[] fpLookupHandsetCornerMask(java.lang.Object obj, int i) {
        if (i > 6) {
            return null;
        }
        if (obj instanceof java.util.Map) {
            java.util.Map map = (java.util.Map) obj;
            java.lang.Object obj2 = map.get("topLeftCornerMask");
            byte[] bArr = obj2 instanceof byte[] ? (byte[]) obj2 : null;
            if (bArr != null) {
                return bArr;
            }
            java.util.Iterator it = map.values().iterator();
            while (it.hasNext()) {
                byte[] bArrFpLookupHandsetCornerMask = fpLookupHandsetCornerMask(it.next(), i + 1);
                if (bArrFpLookupHandsetCornerMask != null) {
                    return bArrFpLookupHandsetCornerMask;
                }
            }
            return null;
        }
        if (obj instanceof java.util.List) {
            java.util.Iterator it2 = ((java.lang.Iterable) obj).iterator();
            while (it2.hasNext()) {
                byte[] bArrFpLookupHandsetCornerMask2 = fpLookupHandsetCornerMask(it2.next(), i + 1);
                if (bArrFpLookupHandsetCornerMask2 != null) {
                    return bArrFpLookupHandsetCornerMask2;
                }
            }
        }
        return null;
    }

    public static final java.util.List<java.lang.String> fpOpSetupEnabledFeatures(com.shilapi.xcertplay.airplay.AirPlayConfig airPlayConfig, java.util.List<?> list) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayConfig, "config");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        if (airPlayConfig.fpFetchHevc()) {
            arrayList.add("hevc");
        }
        arrayList.add("iAPChannel");
        arrayList.add("viewAreas");
        if (airPlayConfig.fpFetchDash() != null) {
            arrayList.add("altScreen");
        }
        if (airPlayConfig.getMain().fpFetchUseHandsetCornerMask()) {
            if ((list == null ? kotlin.collections.CollectionsKt.emptyList() : list).contains("cornerMasks")) {
                arrayList.add("cornerMasks");
            }
        }
        if (airPlayConfig.fpFetchVisualInAuto()) {
            if ((list == null ? kotlin.collections.CollectionsKt.emptyList() : list).contains(com.shilapi.xcertplay.airplay.VideoInCar.FEATURE)) {
                arrayList.add(com.shilapi.xcertplay.airplay.VideoInCar.FEATURE);
            }
        }
        if (com.shilapi.xcertplay.airplay.AirPlayConfigKt.fpFetchBufferedSoundOutEnabled(airPlayConfig)) {
            if (list == null) {
                list = kotlin.collections.CollectionsKt.emptyList();
            }
            if (list.contains(MAIN_BUFFERED_FEATURE)) {
                arrayList.add(MAIN_BUFFERED_FEATURE);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    public static final java.util.List<java.lang.Integer> fpOpTeardownStreamTypes(java.lang.Object obj) {
        kotlin.Pair pair;
        java.util.Map map = obj instanceof java.util.Map ? (java.util.Map) obj : null;
        java.lang.Object obj2 = map != null ? map.get("streams") : null;
        java.util.List listEmptyList = obj2 instanceof java.util.List ? (java.util.List) obj2 : null;
        if (listEmptyList == null) {
            listEmptyList = kotlin.collections.CollectionsKt.emptyList();
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj3 : listEmptyList) {
            java.util.Map map2 = obj3 instanceof java.util.Map ? (java.util.Map) obj3 : null;
            if (map2 == null) {
                pair = null;
            } else {
                java.lang.Object obj4 = map2.get("type");
                java.lang.Number number = obj4 instanceof java.lang.Number ? (java.lang.Number) obj4 : null;
                if (number != null) {
                    java.lang.Integer numValueOf = java.lang.Integer.valueOf(number.intValue());
                    java.lang.Object obj5 = map2.get("streamID");
                    java.lang.Number number2 = obj5 instanceof java.lang.Number ? (java.lang.Number) obj5 : null;
                    pair = kotlin.TuplesKt.to(numValueOf, number2 != null ? java.lang.Long.valueOf(number2.longValue()) : null);
                } else {
                    pair = null;
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        java.util.ArrayList arrayList2 = arrayList;
        if (arrayList2.isEmpty()) {
            return null;
        }
        java.util.ArrayList arrayList3 = new java.util.ArrayList();
        for (java.lang.Object obj6 : arrayList2) {
            kotlin.Pair pair2 = (kotlin.Pair) obj6;
            int iIntValue = ((java.lang.Number) pair2.component1()).intValue();
            java.lang.Long l = (java.lang.Long) pair2.component2();
            if (iIntValue != 130 || l == null || l.longValue() == 1) {
                arrayList3.add(obj6);
            }
        }
        java.util.ArrayList arrayList4 = arrayList3;
        java.util.ArrayList arrayList5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        java.util.Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            arrayList5.add(java.lang.Integer.valueOf(((java.lang.Number) ((kotlin.Pair) it.next()).getFirst()).intValue()));
        }
        return arrayList5;
    }

    public static final void fpGuardedShut(java.io.Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (java.lang.Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String fpOpToHex(byte[] bArr) {
        return kotlin.collections.ArraysKt.joinToString$default(bArr, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.airplay.AirPlaySessionKt$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.airplay.AirPlaySessionKt.toHex$lambda$5(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence toHex$lambda$5(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.util.Map<java.lang.String, java.lang.Object> asMap(java.lang.Object obj) {
        java.util.Map map = obj instanceof java.util.Map ? (java.util.Map) obj : null;
        if (map == null) {
            return null;
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(map.size());
        for (java.util.Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(java.lang.String.valueOf(entry.getKey()), entry.getValue());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.String string(java.lang.Object obj) {
        java.lang.String str = obj instanceof java.lang.String ? (java.lang.String) obj : null;
        return str == null ? com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: long, reason: not valid java name */
    public static final java.lang.Long m473long(java.lang.Object obj) {
        java.lang.Number number = obj instanceof java.lang.Number ? (java.lang.Number) obj : null;
        if (number != null) {
            return java.lang.Long.valueOf(number.longValue());
        }
        return null;
    }
}
