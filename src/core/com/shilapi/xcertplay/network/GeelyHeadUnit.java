package com.shilapi.xcertplay.network;

/* JADX INFO: compiled from: GeelyHeadUnit.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/network/GeelyHeadUnit;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "identifiers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getIdentifiers", "()Ljava/util/List;", "PRODUCT", "MODEL", "detected", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getDetected", "()Z", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeelyHeadUnit {
    public static final com.shilapi.xcertplay.network.GeelyHeadUnit INSTANCE;
    private static final java.lang.String MODEL = "cs11_a4";
    private static final java.lang.String PRODUCT = "geely_fx11";
    private static final boolean detected;

    private GeelyHeadUnit() {
    }

    private final java.util.List<java.lang.String> fpFetchIdentifiers() {
        java.lang.Object obj;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            com.shilapi.xcertplay.network.GeelyHeadUnit geelyHeadUnit = this;
            java.util.List<java.lang.String> listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.String[]{android.os.Build.PRODUCT, android.os.Build.DEVICE, android.os.Build.MODEL, android.os.Build.MANUFACTURER, android.os.Build.BRAND});
            java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            for (java.lang.String str : listListOf) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(str);
                java.lang.String lowerCase = str.toLowerCase(java.util.Locale.ROOT);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                arrayList.add(lowerCase);
            }
            obj = kotlin.Result.constructor-impl(arrayList);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        java.util.List listEmptyList = kotlin.collections.CollectionsKt.emptyList();
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        return (java.util.List) obj;
    }

    static {
        com.shilapi.xcertplay.network.GeelyHeadUnit geelyHeadUnit = new com.shilapi.xcertplay.network.GeelyHeadUnit();
        INSTANCE = geelyHeadUnit;
        java.util.List<java.lang.String> listFpFetchIdentifiers = geelyHeadUnit.fpFetchIdentifiers();
        boolean z = false;
        if (!(listFpFetchIdentifiers instanceof java.util.Collection) || !listFpFetchIdentifiers.isEmpty()) {
            for (java.lang.String str : listFpFetchIdentifiers) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(str, PRODUCT) && !kotlin.jvm.internal.Intrinsics.areEqual(str, MODEL)) {
                    java.lang.String str2 = str;
                    if (kotlin.text.StringsKt.contains$default(str2, "geely", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.contains$default(str2, "lynk", false, 2, (java.lang.Object) null)) {
                    }
                }
                z = true;
            }
        }
        detected = z;
    }

    public final boolean getDetected() {
        return detected;
    }
}
