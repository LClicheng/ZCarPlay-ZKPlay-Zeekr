package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: HotspotJoinFirmware.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007J\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/network/HotspotJoinFirmware;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "identity", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "properties", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "modules", "current", "hex", "bytes", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HotspotJoinFirmware {
    public static final com.shilapi.xcertplay.network.HotspotJoinFirmware INSTANCE = new com.shilapi.xcertplay.network.HotspotJoinFirmware();

    private HotspotJoinFirmware() {
    }

    public final java.lang.String identity(java.util.Map<java.lang.String, java.lang.String> properties, java.util.Map<java.lang.String, java.lang.String> modules) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(properties, "properties");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modules, "modules");
        if (modules.isEmpty()) {
            return null;
        }
        java.util.Collection<java.lang.String> collectionValues = modules.values();
        if (!(collectionValues instanceof java.util.Collection) || !collectionValues.isEmpty()) {
            java.util.Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (kotlin.text.StringsKt.isBlank((java.lang.String) it.next())) {
                    return null;
                }
            }
        }
        java.util.Set setEntrySet = kotlin.collections.MapsKt.toSortedMap(properties).entrySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        java.util.Set setEntrySet2 = kotlin.collections.MapsKt.toSortedMap(modules).entrySet();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
        byte[] bytes = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.SetsKt.plus(setEntrySet, setEntrySet2), com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.HotspotJoinFirmware$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.HotspotJoinFirmware.identity$lambda$1((java.util.Map.Entry) obj);
            }
        }, 30, (java.lang.Object) null).getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return hex(com.shilapi.xcertplay.network.HotspotJoinJournal.INSTANCE.digest(bytes));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence identity$lambda$1(java.util.Map.Entry entry) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(entry, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return ((java.lang.String) entry.getKey()).length() + ":" + entry.getKey() + ((java.lang.String) entry.getValue()).length() + ":" + entry.getValue();
    }

    public final java.lang.String current() throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.security.NoSuchAlgorithmException, java.lang.reflect.InvocationTargetException {
        java.lang.reflect.Method method = java.lang.Class.forName("android.os.SystemProperties").getMethod("get", java.lang.String.class);
        java.util.LinkedHashMap linkedHashMapLinkedMapOf = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[]{kotlin.TuplesKt.to("api", java.lang.String.valueOf(android.os.Build.VERSION.SDK_INT)), kotlin.TuplesKt.to("framework", android.os.Build.FINGERPRINT), kotlin.TuplesKt.to("incremental", android.os.Build.VERSION.INCREMENTAL)});
        for (java.lang.String str : kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"ro.vendor.build.fingerprint", "ro.vendor.build.version.incremental", "ro.bootimage.build.fingerprint"})) {
            java.lang.Object objInvoke = method.invoke(null, str);
            kotlin.jvm.internal.Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
            linkedHashMapLinkedMapOf.put(str, (java.lang.String) objInvoke);
        }
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        for (java.lang.String str2 : kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"/apex/com.android.wifi/javalib/framework-wifi.jar", "/system/framework/framework-wifi.jar"})) {
            java.io.File file = new java.io.File(str2);
            if (file.exists()) {
                java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
                java.io.FileInputStream fileInputStream = new java.io.FileInputStream(file);
                try {
                    java.io.FileInputStream fileInputStream2 = fileInputStream;
                    byte[] bArr = new byte[16384];
                    while (true) {
                        int i = fileInputStream2.read(bArr);
                        if (i < 0) {
                            break;
                        }
                        messageDigest.update(bArr, 0, i);
                    }
                    kotlin.Unit unit = kotlin.Unit.INSTANCE;
                    kotlin.io.CloseableKt.closeFinally(fileInputStream, (java.lang.Throwable) null);
                    byte[] bArrDigest = messageDigest.digest();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    linkedHashMap.put(str2, hex(bArrDigest));
                } catch (java.lang.Throwable th) {
                    try {
                        throw th;
                    } catch (java.lang.Throwable th2) {
                        kotlin.io.CloseableKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        }
        return identity(linkedHashMapLinkedMapOf, linkedHashMap);
    }

    private final java.lang.String hex(byte[] bytes) {
        return kotlin.collections.ArraysKt.joinToString$default(bytes, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.HotspotJoinFirmware$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.HotspotJoinFirmware.hex$lambda$3(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence hex$lambda$3(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
