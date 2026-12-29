package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateCatalog.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\rJ#\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0002\b\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateCatalog;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "CHECKSUMS_FILE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "origin", "Ljava/net/URI;", "APK_NAME", "Lkotlin/text/Regex;", "isDownloadUrl", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "url", "isDownloadUrl$common", "parse", "Lcom/shilapi/xcertplay/update/UpdateRelease;", "json", "packageName", "parse$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateCatalog {
    public static final java.lang.String CHECKSUMS_FILE = "SHA256SUMS.txt";
    public static final com.shilapi.xcertplay.update.UpdateCatalog INSTANCE = new com.shilapi.xcertplay.update.UpdateCatalog();
    private static final java.net.URI origin = new java.net.URI(com.shilapi.xcertplay.update.UpdateClient.RELEASES_URL);
    private static final kotlin.text.Regex APK_NAME = new kotlin.text.Regex("[A-Za-z0-9][A-Za-z0-9._-]*\\.apk");

    private UpdateCatalog() {
    }

    public final boolean isDownloadUrl$common(java.lang.String url) {
        java.lang.Object obj;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(url, "url");
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.update.UpdateCatalog updateCatalog = this;
            obj = kotlin.Result.constructor-impl(new java.net.URI(url));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.net.URI uri = (java.net.URI) obj;
        if (uri == null || !kotlin.text.StringsKt.equals(uri.getScheme(), "https", true)) {
            return false;
        }
        java.lang.String host = uri.getHost();
        java.net.URI uri2 = origin;
        if (kotlin.text.StringsKt.equals(host, uri2.getHost(), true) && uri.getRawUserInfo() == null) {
            return (uri.getPort() == -1 ? 443 : uri.getPort()) == (uri2.getPort() != -1 ? uri2.getPort() : 443);
        }
        return false;
    }

    public static /* synthetic */ com.shilapi.xcertplay.update.UpdateRelease parse$common$default(com.shilapi.xcertplay.update.UpdateCatalog updateCatalog, java.lang.String str, java.lang.String str2, int i, java.lang.Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return updateCatalog.parse$common(str, str2);
    }

    public final com.shilapi.xcertplay.update.UpdateRelease parse$common(java.lang.String json, java.lang.String packageName) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(json, "json");
        org.json.JSONArray jSONArray = new org.json.JSONArray(json);
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            org.json.JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null && !jSONObjectOptJSONObject.optBoolean("draft") && (packageName == null || kotlin.jvm.internal.Intrinsics.areEqual(jSONObjectOptJSONObject.optString("package_name"), packageName))) {
                org.json.JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("assets");
                if (jSONArrayOptJSONArray == null) {
                    return null;
                }
                int length2 = jSONArrayOptJSONArray.length();
                java.lang.String str = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                java.lang.String str2 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                java.lang.String str3 = str2;
                for (int i2 = 0; i2 < length2; i2++) {
                    org.json.JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 != null) {
                        java.lang.String strOptString = jSONObjectOptJSONObject2.optString("name");
                        java.lang.String strOptString2 = jSONObjectOptJSONObject2.optString("browser_download_url");
                        kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString2);
                        if (isDownloadUrl$common(strOptString2)) {
                            kotlin.text.Regex regex = APK_NAME;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(strOptString);
                            if (regex.matches(strOptString)) {
                                str = strOptString2;
                                str2 = strOptString;
                            }
                            if (kotlin.text.StringsKt.equals(strOptString, CHECKSUMS_FILE, true)) {
                                str3 = strOptString2;
                            }
                        }
                    }
                }
                if (str.length() == 0 || str3.length() == 0) {
                    return null;
                }
                java.lang.String strOptString3 = jSONObjectOptJSONObject.optString("tag_name");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                return new com.shilapi.xcertplay.update.UpdateRelease(strOptString3, str2, str, str3);
            }
        }
        return null;
    }
}
