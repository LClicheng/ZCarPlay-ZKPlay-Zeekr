package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: VehicleLink.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J'\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0011J\u001d\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/media/VehicleLink;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PATH", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "BASE", "FLAGS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "official", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "app", "Landroid/content/Context;", "send", "Lorg/json/JSONObject;", "data", "purpose", "send$shared", "verify", "verify$shared", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VehicleLink {
    private static final java.lang.String BASE = "https://offline.invalid/api/v1/vehicle-identity";
    private static final int FLAGS = 11;
    public static final com.shilapi.xcertplay.media.VehicleLink INSTANCE = new com.shilapi.xcertplay.media.VehicleLink();
    public static final java.lang.String PATH = "/api/v1/vehicle-identity";

    public final org.json.JSONObject send$shared(android.content.Context app, org.json.JSONObject data, java.lang.String purpose) {
        return null;
    }

    public final java.lang.String verify$shared(android.content.Context app, java.lang.String purpose) {
        return null;
    }

    private VehicleLink() {
    }

    private final boolean fpOpOfficial(android.content.Context context) {
        return kotlin.jvm.internal.Intrinsics.areEqual(kotlin.text.StringsKt.trimEnd(com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE.baseUrl(context), new char[]{'/'}), com.shilapi.xcertplay.media.ExtensionStoreClient.DEFAULT_BASE_URL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final byte[] send$lambda$1$lambda$0(java.lang.String str, java.lang.String str2, byte[] bArr, byte[] bArr2, java.lang.String str3, java.lang.String str4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "token");
        java.lang.String strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{"zk-vehicle-v2", PATH, str, str2, str3, str4}), "|", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
        com.shilapi.xcertplay.media.VehicleEnvelope vehicleEnvelope = com.shilapi.xcertplay.media.VehicleEnvelope.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(bArr);
        byte[] bytes = strJoinToString$default.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        java.lang.String string = new org.json.JSONObject().put("v", 2).put("kid", str).put("rid", str2).put("box", android.util.Base64.encodeToString(vehicleEnvelope.seal(bArr, bytes, bArr2), 11)).toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes2 = string.getBytes(kotlin.text.Charsets.UTF_8);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return bytes2;
    }
}
