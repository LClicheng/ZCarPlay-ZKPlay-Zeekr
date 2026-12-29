package com.shilapi.xcertplay.media;

/* JADX INFO: compiled from: OfflineUpdatePolicy.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000f¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/media/OfflineUpdatePolicy;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "validate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "c", "Lorg/json/JSONObject;", "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "device", "key", "now", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "version", "Lkotlin/Function0;", "install", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OfflineUpdatePolicy {
    public static final com.shilapi.xcertplay.media.OfflineUpdatePolicy INSTANCE = new com.shilapi.xcertplay.media.OfflineUpdatePolicy();

    private OfflineUpdatePolicy() {
    }

    public final void validate(org.json.JSONObject c, java.lang.String id, java.lang.String device, java.lang.String key, long now, kotlin.jvm.functions.Function0<java.lang.String> version, kotlin.jvm.functions.Function0<java.lang.String> install) throws org.json.JSONException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c, "c");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(device, "device");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(version, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(install, "install");
        if (c.getInt("v") != 2 || !kotlin.jvm.internal.Intrinsics.areEqual(c.getString("purpose"), "OFFLINE_EXTENSION_UPDATE")) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (kotlin.text.StringsKt.isBlank(id) || kotlin.text.StringsKt.isBlank(device) || kotlin.text.StringsKt.isBlank(key) || c.getLong("grant") <= 0) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(c.getString("extension"), id) || !kotlin.jvm.internal.Intrinsics.areEqual(c.getString("device"), device) || !kotlin.jvm.internal.Intrinsics.areEqual(c.getString("key"), key)) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        long j = c.getLong("issued");
        long j2 = c.getLong("expires");
        if (j <= 0 || j > now + 300000 || (j2 != 0 && (j2 <= j || now >= j2))) {
            throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
        }
        java.lang.String string = c.getString("policy");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -408554824) {
                if (iHashCode != 1197407099) {
                    if (iHashCode == 2095255229 && string.equals(com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_STANDARD)) {
                        return;
                    }
                } else if (string.equals(com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_ONCE_PER_INSTALL)) {
                    java.lang.String string2 = c.getString("install");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    if (kotlin.text.StringsKt.isBlank(string2) || !kotlin.jvm.internal.Intrinsics.areEqual(c.getString("install"), install.invoke())) {
                        throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                    }
                    return;
                }
            } else if (string.equals(com.shilapi.xcertplay.media.ExtensionDeviceBinding.POLICY_ONCE_PER_VERSION)) {
                java.lang.String string3 = c.getString("version");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                if (kotlin.text.StringsKt.isBlank(string3) || !kotlin.jvm.internal.Intrinsics.areEqual(c.getString("version"), version.invoke())) {
                    throw new java.lang.IllegalArgumentException("Failed requirement.".toString());
                }
                return;
            }
        }
        throw new java.lang.IllegalStateException("unsupported-offline-grant".toString());
    }
}
