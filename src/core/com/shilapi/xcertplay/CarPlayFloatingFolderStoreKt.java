package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderStore.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a<\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000\u001a8\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0000\u001aR\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0000\u001a\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0000\u001a\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001aH\u0000\u001a\u001e\u0010 \u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\"2\u0006\u0010#\u001a\u00020\u000fH\u0000\u001a\u0018\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0006\u0010#\u001a\u00020\u000fH\u0000\u001a \u0010'\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u000fH\u0000\u001a\u0012\u0010)\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010+H\u0000¨\u0006,"}, d2 = {"resolveRememberedFolderPosition", "Lkotlin/Pair;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "saved", "Lcom/shilapi/xcertplay/RememberedFolderPosition;", "liveWidthPx", "liveHeightPx", "buttonWidthPx", "buttonHeightPx", "createRememberedFolderPosition", "leftPx", "topPx", "viewWidthPx", "viewHeightPx", "folderRectOverlaps", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "ax", "ay", "aw", "ah", "bx", "by", "bw", "bh", "padPx", "resolveFloatingButtonItemId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "overlayClassName", "targetClassName", "floatingItemCategory", "Lcom/shilapi/xcertplay/FloatingItemCategory;", "itemId", "suggestFolderDefaultName", "itemIds", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "isZh", "resolveFolderDisplayName", "folder", "Lcom/shilapi/xcertplay/FloatingFolderRecord;", "floatingItemDisplayName", "fallbackLabel", "folderUiChinese", "context", "Landroid/content/Context;", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CarPlayFloatingFolderStoreKt {
    public static final boolean fpOpFolderRectOverlaps(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        return i < (i7 + i5) + i9 && (i + i3) + i9 > i5 && i2 < (i8 + i6) + i9 && (i2 + i4) + i9 > i6;
    }

    public static final kotlin.Pair<java.lang.Integer, java.lang.Integer> fpLocateRememberedFolderPos(com.shilapi.xcertplay.RememberedFolderPosition rememberedFolderPosition, int i, int i2, int i3, int i4) {
        int iCoerceIn;
        int iCoerceIn2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(rememberedFolderPosition, "saved");
        if (i <= 0 || i2 <= 0) {
            return kotlin.TuplesKt.to(java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(rememberedFolderPosition.getLeftPx(), 0)), java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(rememberedFolderPosition.getTopPx(), 0)));
        }
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(i - i3, 0);
        int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(i2 - i4, 0);
        if (rememberedFolderPosition.getViewWidthPx() > 0 && java.lang.Math.abs(i - rememberedFolderPosition.getViewWidthPx()) > 2) {
            int iRoundToInt = kotlin.math.MathKt.roundToInt(java.lang.Math.min(rememberedFolderPosition.getViewWidthPx() * 0.25f, i3 * 2.2f));
            if (rememberedFolderPosition.getLeftPx() <= iRoundToInt && rememberedFolderPosition.getLeftPx() <= rememberedFolderPosition.getRightDistPx()) {
                iCoerceIn = kotlin.ranges.RangesKt.coerceIn(rememberedFolderPosition.getLeftPx(), 0, iCoerceAtLeast);
            } else if (rememberedFolderPosition.getRightDistPx() <= iRoundToInt) {
                iCoerceIn = kotlin.ranges.RangesKt.coerceIn(iCoerceAtLeast - rememberedFolderPosition.getRightDistPx(), 0, iCoerceAtLeast);
            } else {
                iCoerceIn = kotlin.ranges.RangesKt.coerceIn(kotlin.math.MathKt.roundToInt(kotlin.ranges.RangesKt.coerceIn(rememberedFolderPosition.getNormX(), 0.0f, 1.0f) * iCoerceAtLeast), 0, iCoerceAtLeast);
            }
        } else {
            iCoerceIn = kotlin.ranges.RangesKt.coerceIn(rememberedFolderPosition.getLeftPx(), 0, iCoerceAtLeast);
        }
        if (rememberedFolderPosition.getViewHeightPx() > 0 && java.lang.Math.abs(i2 - rememberedFolderPosition.getViewHeightPx()) > 2) {
            int iRoundToInt2 = kotlin.math.MathKt.roundToInt(java.lang.Math.min(rememberedFolderPosition.getViewHeightPx() * 0.25f, i4 * 2.2f));
            if (rememberedFolderPosition.getTopPx() <= iRoundToInt2 && rememberedFolderPosition.getTopPx() <= rememberedFolderPosition.getBottomDistPx()) {
                iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(rememberedFolderPosition.getTopPx(), 0, iCoerceAtLeast2);
            } else if (rememberedFolderPosition.getBottomDistPx() <= iRoundToInt2) {
                iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(iCoerceAtLeast2 - rememberedFolderPosition.getBottomDistPx(), 0, iCoerceAtLeast2);
            } else {
                iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(kotlin.math.MathKt.roundToInt(kotlin.ranges.RangesKt.coerceIn(rememberedFolderPosition.getNormY(), 0.0f, 1.0f) * iCoerceAtLeast2), 0, iCoerceAtLeast2);
            }
        } else {
            iCoerceIn2 = kotlin.ranges.RangesKt.coerceIn(rememberedFolderPosition.getTopPx(), 0, iCoerceAtLeast2);
        }
        return kotlin.TuplesKt.to(java.lang.Integer.valueOf(iCoerceIn), java.lang.Integer.valueOf(iCoerceIn2));
    }

    public static final com.shilapi.xcertplay.RememberedFolderPosition fpSpawnRememberedFolderPos(int i, int i2, int i3, int i4, int i5, int i6) {
        int iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(i, 0);
        int iCoerceAtLeast2 = kotlin.ranges.RangesKt.coerceAtLeast(i2, 0);
        int iCoerceAtLeast3 = kotlin.ranges.RangesKt.coerceAtLeast(i3 - i5, 0);
        int iCoerceAtLeast4 = kotlin.ranges.RangesKt.coerceAtLeast(i4 - i6, 0);
        return new com.shilapi.xcertplay.RememberedFolderPosition(iCoerceAtLeast, iCoerceAtLeast2, kotlin.ranges.RangesKt.coerceAtLeast(i3, 0), kotlin.ranges.RangesKt.coerceAtLeast(i4, 0), i3 > 0 ? kotlin.ranges.RangesKt.coerceAtLeast(iCoerceAtLeast3 - iCoerceAtLeast, 0) : 0, i4 > 0 ? kotlin.ranges.RangesKt.coerceAtLeast(iCoerceAtLeast4 - iCoerceAtLeast2, 0) : 0, iCoerceAtLeast3 > 0 ? kotlin.ranges.RangesKt.coerceIn(iCoerceAtLeast / iCoerceAtLeast3, 0.0f, 1.0f) : 0.0f, iCoerceAtLeast4 > 0 ? kotlin.ranges.RangesKt.coerceIn(iCoerceAtLeast2 / iCoerceAtLeast4, 0.0f, 1.0f) : 0.0f);
    }

    public static final java.lang.String fpLocateFloatCtrlEntryUid(java.lang.String str, java.lang.String str2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "overlayClassName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "targetClassName");
        java.lang.String str3 = str + "|" + str2;
        if (kotlin.text.StringsKt.contains$default(str3, "com.zcplay.ext.blindspot.", false, 2, (java.lang.Object) null)) {
            return null;
        }
        if (kotlin.text.StringsKt.contains$default(str3, "com.zcplay.ext.cinema.", false, 2, (java.lang.Object) null)) {
            return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AIRPLAY_CINEMA;
        }
        if (kotlin.text.StringsKt.contains$default(str3, "com.zcplay.ext.cardsp.", false, 2, (java.lang.Object) null)) {
            return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_CAR_DSP_EQ;
        }
        if (kotlin.text.StringsKt.contains$default(str3, "com.zcplay.ext.megaphone.", false, 2, (java.lang.Object) null)) {
            return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_MEGAPHONE;
        }
        if (kotlin.text.StringsKt.contains$default(str3, "com.zcplay.ext.performance.", false, 2, (java.lang.Object) null)) {
            return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_PERFORMANCE_TEST;
        }
        if (kotlin.text.StringsKt.contains$default(str3, "com.zcplay.ext.cast.", false, 2, (java.lang.Object) null)) {
            return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SECONDARY_CAST;
        }
        if (kotlin.text.StringsKt.contains$default(str3, "com.zcplay.ext.streaming.", false, 2, (java.lang.Object) null)) {
            return com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR;
        }
        if (kotlin.text.StringsKt.contains$default(str3, "com.zcplay.ext.window.", false, 2, (java.lang.Object) null)) {
            return "free_window";
        }
        java.lang.String string = kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\$\\d+$").replace(str2, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO)).toString();
        if (string.length() > 0) {
            return string;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r1.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r1.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_MEGAPHONE) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        return com.shilapi.xcertplay.FloatingItemCategory.DRIVE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        if (r1.equals("free_window") == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
    
        if (r1.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SECONDARY_CAST) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004c, code lost:
    
        if (r1.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AIRPLAY_CINEMA) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        return com.shilapi.xcertplay.FloatingItemCategory.MEDIA;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r1.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_PERFORMANCE_TEST) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r1.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_CAR_DSP_EQ) == false) goto L30;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.shilapi.xcertplay.FloatingItemCategory fpFloatEntryBucket(java.lang.String r1) {
        /*
            java.lang.String r0 = "itemId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1599875374: goto L46;
                case -1170896086: goto L3d;
                case 153481507: goto L34;
                case 293412924: goto L28;
                case 514162236: goto L1f;
                case 993545909: goto L16;
                case 1593871169: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L52
        Ld:
            java.lang.String r0 = "performance_test"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L31
            goto L52
        L16:
            java.lang.String r0 = "car_dsp_eq"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4f
            goto L52
        L1f:
            java.lang.String r0 = "streaming_mirror"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L31
            goto L52
        L28:
            java.lang.String r0 = "megaphone"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L31
            goto L52
        L31:
            com.shilapi.xcertplay.FloatingItemCategory r1 = com.shilapi.xcertplay.FloatingItemCategory.DRIVE
            return r1
        L34:
            java.lang.String r0 = "free_window"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4f
            goto L52
        L3d:
            java.lang.String r0 = "secondary_cast"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L52
            goto L4f
        L46:
            java.lang.String r0 = "airplay_cinema"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4f
            goto L52
        L4f:
            com.shilapi.xcertplay.FloatingItemCategory r1 = com.shilapi.xcertplay.FloatingItemCategory.MEDIA
            return r1
        L52:
            com.shilapi.xcertplay.FloatingItemCategory r1 = com.shilapi.xcertplay.FloatingItemCategory.OTHER
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shilapi.xcertplay.CarPlayFloatingFolderStoreKt.fpFloatEntryBucket(java.lang.String):com.shilapi.xcertplay.FloatingItemCategory");
    }

    public static final java.lang.String fpSuggestFolderBaseTag(java.util.List<java.lang.String> list, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(list, "itemIds");
        java.util.List<java.lang.String> list2 = list;
        java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list2, 10));
        java.util.Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(fpFloatEntryBucket((java.lang.String) it.next()));
        }
        java.util.Set set = kotlin.collections.CollectionsKt.toSet(arrayList);
        if (set.size() == 1 && set.contains(com.shilapi.xcertplay.FloatingItemCategory.MEDIA)) {
            return z ? "影音娱乐" : "Media";
        }
        if (set.size() == 1 && set.contains(com.shilapi.xcertplay.FloatingItemCategory.DRIVE)) {
            return z ? "行车工具" : "Driving";
        }
        return z ? "快捷工具" : "Shortcuts";
    }

    public static final java.lang.String fpLocateFolderPanelTag(com.shilapi.xcertplay.FloatingFolderRecord floatingFolderRecord, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(floatingFolderRecord, "folder");
        java.lang.String string = kotlin.text.StringsKt.trim(floatingFolderRecord.fpFetchCustomTag()).toString();
        return string.length() > 0 ? string : fpSuggestFolderBaseTag(floatingFolderRecord.getItems(), z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final java.lang.String fpFloatEntryPanelTag(java.lang.String str, java.lang.String str2, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "itemId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "fallbackLabel");
        switch (str.hashCode()) {
            case -1599875374:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AIRPLAY_CINEMA)) {
                    return z ? "无线影院" : "Cinema";
                }
                break;
            case -1170896086:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_SECONDARY_CAST)) {
                    return z ? "副屏投屏" : "Screen Cast";
                }
                break;
            case 153481507:
                if (str.equals("free_window")) {
                    return z ? "自由视窗" : "Free Window";
                }
                break;
            case 293412924:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_MEGAPHONE)) {
                    return z ? "车外喊话" : "Megaphone";
                }
                break;
            case 514162236:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_STREAMING_MIRROR)) {
                    return z ? "流媒体" : "Rear Mirror";
                }
                break;
            case 993545909:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_CAR_DSP_EQ)) {
                    return z ? "声学调音" : "Acoustic EQ";
                }
                break;
            case 1593871169:
                if (str.equals(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_PERFORMANCE_TEST)) {
                    return z ? "性能测试" : "Performance";
                }
                break;
        }
        java.lang.String strTake = kotlin.text.StringsKt.take(kotlin.text.StringsKt.trim(str2).toString(), 12);
        if (strTake.length() == 0) {
            strTake = kotlin.text.StringsKt.substringAfterLast$default(str, '.', (java.lang.String) null, 2, (java.lang.Object) null);
        }
        return strTake;
    }

    public static final boolean fpOpFolderUiChinese(android.content.Context context) {
        java.lang.Object obj;
        java.lang.String lowerCase;
        java.lang.Object obj2;
        android.content.res.Configuration configuration;
        java.util.Locale locale;
        java.lang.String string;
        if (context == null) {
            return kotlin.text.StringsKt.equals(java.util.Locale.getDefault().getLanguage(), com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE, true);
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(context.getSharedPreferences("diplay", 0).getString("app_language", null));
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
        if (kotlin.Result.isFailure-impl(obj)) {
            obj = null;
        }
        java.lang.String str = (java.lang.String) obj;
        if (str == null || (string = kotlin.text.StringsKt.trim(str).toString()) == null) {
            lowerCase = null;
        } else {
            java.util.Locale locale2 = java.util.Locale.ROOT;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
            lowerCase = string.toLowerCase(locale2);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null) {
            lowerCase = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        if (lowerCase.length() > 0 && !kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, com.shilapi.xcertplay.AppLocale.SYSTEM)) {
            return kotlin.jvm.internal.Intrinsics.areEqual(lowerCase, com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE) || kotlin.text.StringsKt.startsWith$default(lowerCase, "zh-", false, 2, (java.lang.Object) null) || kotlin.text.StringsKt.startsWith$default(lowerCase, "zh_", false, 2, (java.lang.Object) null);
        }
        try {
            kotlin.Result.Companion companion3 = kotlin.Result.Companion;
            android.content.res.Resources resources = context.getResources();
            obj2 = kotlin.Result.constructor-impl((resources == null || (configuration = resources.getConfiguration()) == null || (locale = configuration.locale) == null) ? null : locale.getLanguage());
        } catch (java.lang.Throwable th2) {
            kotlin.Result.Companion companion4 = kotlin.Result.Companion;
            obj2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th2));
        }
        java.lang.String language = (java.lang.String) (kotlin.Result.isFailure-impl(obj2) ? null : obj2);
        if (language == null) {
            language = java.util.Locale.getDefault().getLanguage();
        }
        return kotlin.text.StringsKt.equals(language, com.shilapi.xcertplay.AppLocale.SIMPLIFIED_CHINESE, true);
    }
}
