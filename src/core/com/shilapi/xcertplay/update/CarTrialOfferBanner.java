package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateViews.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/update/CarTrialOfferBanner;", "Lcom/shilapi/xcertplay/update/CarNoticeBanner;", "activity", "Landroid/app/Activity;", "offers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/update/TrialOfferNotice;", "night", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "compactScale", "onLater", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onTry", "<init>", "(Landroid/app/Activity;Ljava/util/List;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarTrialOfferBanner extends com.shilapi.xcertplay.update.CarNoticeBanner {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.update.CarTrialOfferBanner.Companion INSTANCE = new com.shilapi.xcertplay.update.CarTrialOfferBanner.Companion(null);

    public /* synthetic */ CarTrialOfferBanner(android.app.Activity activity, java.util.List list, boolean z, boolean z2, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, list, z, (i & 8) != 0 ? activity instanceof com.shilapi.xcertplay.DiPlayActivity : z2, function0, function1);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ea  */
    /* JADX WARN: Illegal instructions before constructor call */
    public CarTrialOfferBanner(android.app.Activity activity, java.util.List<com.shilapi.xcertplay.update.TrialOfferNotice> list, boolean z, boolean z2, kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1) {
        java.lang.String str;
        java.lang.String str2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "offers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onLater");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onTry");
        com.shilapi.xcertplay.update.CarTrialOfferBanner.Companion companion = INSTANCE;
        java.lang.String str3 = (java.lang.String) companion.formatOfferCopy$common(list, kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE), com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)).getFirst();
        java.lang.String str4 = (java.lang.String) companion.formatOfferCopy$common(list, kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE), com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)).getSecond();
        java.lang.String str5 = com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity) ? "Später" : kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE) ? "稍后" : "Later";
        java.lang.String str6 = "去试用";
        if (!com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE)) {
                str2 = "去试用";
            } else {
                str = "Try now";
            }
            if (com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)) {
                str6 = "Testen";
            } else if (!kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE)) {
                str6 = "Try";
            }
            super(activity, str3, str4, str5, str2, str6, z, z2, function0, function1);
        }
        str = "Jetzt testen";
        str2 = str;
        if (com.shilapi.xcertplay.update.UpdateViewsKt.fpFetchGermanUi(activity)) {
            str6 = "Testen";
        } else if (!kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE)) {
            str6 = "Try";
        }
        super(activity, str3, str4, str5, str2, str6, z, z2, function0, function1);
    }

    /* JADX INFO: compiled from: UpdateViews.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/update/CarTrialOfferBanner$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "formatOfferCopy", "Lkotlin/Pair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "offers", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/update/TrialOfferNotice;", com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "germanUi", "formatOfferCopy$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ kotlin.Pair formatOfferCopy$common$default(com.shilapi.xcertplay.update.CarTrialOfferBanner.Companion companion, java.util.List list, boolean z, boolean z2, int i, java.lang.Object obj) {
            if ((i & 4) != 0) {
                z2 = false;
            }
            return companion.formatOfferCopy$common(list, z, z2);
        }

        public final kotlin.Pair<java.lang.String, java.lang.String> formatOfferCopy$common(java.util.List<com.shilapi.xcertplay.update.TrialOfferNotice> offers, boolean zh, boolean germanUi) {
            java.lang.String strDisplayName;
            java.lang.String str;
            java.lang.String str2;
            java.lang.String str3;
            java.lang.String str4;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(offers, "offers");
            java.util.ArrayList arrayList = new java.util.ArrayList();
            for (java.lang.Object obj : offers) {
                if (((com.shilapi.xcertplay.update.TrialOfferNotice) obj).fpFetchCampaign()) {
                    arrayList.add(obj);
                }
            }
            java.util.ArrayList arrayList2 = arrayList;
            if (!arrayList2.isEmpty()) {
                java.lang.String strDisplayName2 = ((com.shilapi.xcertplay.update.TrialOfferNotice) kotlin.collections.CollectionsKt.first(arrayList2)).displayName(zh);
                java.util.ArrayList arrayList3 = new java.util.ArrayList();
                java.util.Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    java.lang.Long lValueOf = java.lang.Long.valueOf(((com.shilapi.xcertplay.update.TrialOfferNotice) it.next()).fpFetchUntilMs());
                    if (lValueOf.longValue() <= 0) {
                        lValueOf = null;
                    }
                    if (lValueOf != null) {
                        arrayList3.add(lValueOf);
                    }
                }
                java.lang.Long l = (java.lang.Long) kotlin.collections.CollectionsKt.maxOrNull(arrayList3);
                long jLongValue = l != null ? l.longValue() : 0L;
                if (jLongValue > 0) {
                    str3 = new java.text.SimpleDateFormat(germanUi ? "dd.MM." : "MM/dd", java.util.Locale.US).format(new java.util.Date(jLongValue));
                } else {
                    str3 = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
                }
                if (germanUi) {
                    str4 = "Befristete Testaktion";
                } else {
                    str4 = zh ? "限时免费体验" : "Limited-time free trial";
                }
                if (germanUi) {
                    if (arrayList2.size() != 1) {
                        strDisplayName2 = strDisplayName2 + " + " + (arrayList2.size() - 1) + " weitere";
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(str3);
                    if (str3.length() > 0) {
                        strDisplayName2 = strDisplayName2 + "  ·  bis " + str3;
                    }
                } else if (zh) {
                    strDisplayName2 = arrayList2.size() == 1 ? strDisplayName2 + " 可限时免费体验" : strDisplayName2 + " 等 " + arrayList2.size() + " 款扩展可免费体验";
                    kotlin.jvm.internal.Intrinsics.checkNotNull(str3);
                    if (str3.length() > 0) {
                        strDisplayName2 = strDisplayName2 + "  ·  至 " + str3;
                    }
                } else {
                    if (arrayList2.size() != 1) {
                        strDisplayName2 = strDisplayName2 + " + " + (arrayList2.size() - 1) + " more";
                    }
                    kotlin.jvm.internal.Intrinsics.checkNotNull(str3);
                    if (str3.length() > 0) {
                        strDisplayName2 = strDisplayName2 + "  ·  Until " + str3;
                    }
                }
                return kotlin.TuplesKt.to(str4, strDisplayName2);
            }
            com.shilapi.xcertplay.update.TrialOfferNotice trialOfferNotice = (com.shilapi.xcertplay.update.TrialOfferNotice) kotlin.collections.CollectionsKt.firstOrNull(offers);
            if (trialOfferNotice == null || (strDisplayName = trialOfferNotice.displayName(zh)) == null) {
                strDisplayName = germanUi ? "Erweiterung" : zh ? "扩展插件" : "Extension";
            }
            if (germanUi) {
                str = "Kostenloser Test verfügbar";
            } else {
                str = zh ? "发现可试用扩展" : "Free trial available";
            }
            if (germanUi) {
                str2 = offers.size() <= 1 ? strDisplayName + " testen" : strDisplayName + " + " + (offers.size() - 1) + " weitere testen";
            } else if (zh) {
                str2 = offers.size() <= 1 ? strDisplayName + " 可免费试用" : strDisplayName + " 等 " + offers.size() + " 款扩展可免费试用";
            } else if (offers.size() <= 1) {
                str2 = strDisplayName + " is available to try";
            } else {
                str2 = strDisplayName + " + " + (offers.size() - 1) + " more available to try";
            }
            return kotlin.TuplesKt.to(str, str2);
        }
    }
}
