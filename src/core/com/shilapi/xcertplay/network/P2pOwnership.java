package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: P2pOwnership.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005J*\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/network/P2pOwnership;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "prefix", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "packageName", "scopedId", "canReclaim", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isOwner", "ssid", "recorded", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class P2pOwnership {
    public static final com.shilapi.xcertplay.network.P2pOwnership INSTANCE = new com.shilapi.xcertplay.network.P2pOwnership();

    private P2pOwnership() {
    }

    public final java.lang.String prefix(java.lang.String packageName, java.lang.String scopedId) throws java.security.NoSuchAlgorithmException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageName, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(scopedId, "scopedId");
        java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("SHA-256");
        byte[] bytes = (packageName + ":" + scopedId).getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.Intrinsics.checkNotNull(bArrDigest);
        return "DIRECT-dp" + kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.ArraysKt.take(bArrDigest, 6), com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.network.P2pOwnership$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.network.P2pOwnership.prefix$lambda$0(((java.lang.Byte) obj).byteValue());
            }
        }, 30, (java.lang.Object) null) + "-";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final java.lang.CharSequence prefix$lambda$0(byte b) {
        java.lang.String str = java.lang.String.format("%02x", java.util.Arrays.copyOf(new java.lang.Object[]{java.lang.Integer.valueOf(b & 255)}, 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean fpOpCanReclaim(boolean z, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        java.lang.String str4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "prefix");
        if (z && (str4 = str) != null && !kotlin.text.StringsKt.isBlank(str4)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(str, str2)) {
                return true;
            }
            if (kotlin.text.StringsKt.startsWith$default(str, str3, false, 2, (java.lang.Object) null)) {
                if (new kotlin.text.Regex("[A-Za-z0-9]{4}").matches(kotlin.text.StringsKt.removePrefix(str, str3))) {
                    return true;
                }
            }
        }
        return false;
    }
}
