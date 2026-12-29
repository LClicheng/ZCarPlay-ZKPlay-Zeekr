package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateViews.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/update/CarUpdateBanner;", "Lcom/shilapi/xcertplay/update/CarNoticeBanner;", "activity", "Landroid/app/Activity;", "updates", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/update/UpdateNotice;", "night", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onLater", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onReview", "<init>", "(Landroid/app/Activity;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarUpdateBanner extends com.shilapi.xcertplay.update.CarNoticeBanner {
    /* JADX WARN: Illegal instructions before constructor call */
    public CarUpdateBanner(android.app.Activity activity, java.util.List<com.shilapi.xcertplay.update.UpdateNotice> list, boolean z, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1) {
        java.lang.String str;
        int i;
        java.lang.String str2;
        java.lang.Object next;
        java.lang.StringBuilder sb;
        java.lang.String str3;
        java.lang.String string;
        java.lang.String strJoinToString$default;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "updates");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onLater");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onReview");
        boolean zAreEqual = kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE);
        if (com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)) {
            str = list.size() == 1 ? "Update verfügbar" : "Updates verfügbar";
        } else if (zAreEqual) {
            str = "发现新版本";
        } else {
            str = list.size() == 1 ? "Update available" : "Updates available";
        }
        boolean zAreEqual2 = kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE);
        java.util.List<com.shilapi.xcertplay.update.UpdateNotice> list2 = list;
        boolean z2 = list2 instanceof java.util.Collection;
        if (z2 && list2.isEmpty()) {
            i = 0;
        } else {
            java.util.Iterator<T> it = list2.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((com.shilapi.xcertplay.update.UpdateNotice) it.next()).getExtension() && (i = i + 1) < 0) {
                    kotlin.collections.CollectionsKt.throwCountOverflow();
                }
            }
        }
        java.lang.String name = "Kernmodul";
        if (list.size() == 1) {
            com.shilapi.xcertplay.update.UpdateNotice updateNotice = (com.shilapi.xcertplay.update.UpdateNotice) kotlin.collections.CollectionsKt.single(list);
            if (zAreEqual2 || !kotlin.jvm.internal.Intrinsics.areEqual(updateNotice.getId(), "core")) {
                name = updateNotice.getName();
            } else if (!com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)) {
                name = "Core";
            }
            strJoinToString$default = name + "  ·  v" + kotlin.text.StringsKt.removePrefix(updateNotice.getVersion(), "v");
        } else {
            if (!z2 || !list2.isEmpty()) {
                java.util.Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str2 = null;
                        break;
                    } else if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.update.UpdateNotice) it2.next()).getId(), "app")) {
                        str2 = com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME;
                        break;
                    }
                }
            } else {
                str2 = null;
                break;
            }
            java.util.Iterator<T> it3 = list2.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.update.UpdateNotice) next).getId(), "core"));
            com.shilapi.xcertplay.update.UpdateNotice updateNotice2 = (com.shilapi.xcertplay.update.UpdateNotice) next;
            if (updateNotice2 == null) {
                name = null;
            } else if (zAreEqual2) {
                name = updateNotice2.getName();
            } else if (!com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)) {
                name = "Core";
            }
            if (i == 0) {
                string = null;
            } else if (!com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)) {
                if (zAreEqual2) {
                    sb = new java.lang.StringBuilder();
                    sb.append(i);
                    str3 = " 个扩展";
                } else if (i == 1) {
                    string = "1 extension";
                } else {
                    sb = new java.lang.StringBuilder();
                    sb.append(i);
                    str3 = " extensions";
                }
                sb.append(str3);
                string = sb.toString();
            } else if (i == 1) {
                string = "1 Erweiterung";
            } else {
                string = i + " Erweiterungen";
            }
            strJoinToString$default = kotlin.collections.CollectionsKt.joinToString$default(kotlin.collections.CollectionsKt.listOfNotNull(new java.lang.String[]{str2, name, string}), "  ·  ", (java.lang.CharSequence) null, (java.lang.CharSequence) null, 0, (java.lang.CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (java.lang.Object) null);
        }
        java.lang.String str4 = strJoinToString$default;
        java.lang.String str5 = com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity) ? "Später" : kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE) ? "稍后" : "Later";
        java.lang.String str6 = "查看更新";
        java.lang.String str7 = com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity) ? "Updates" : kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE) ? "查看更新" : "View updates";
        if (com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)) {
            str6 = "Ansehen";
        } else if (!kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE)) {
            str6 = "View";
        }
        super(activity, str, str4, str5, str7, str6, z, false, function0, function1, 128, null);
    }
}
