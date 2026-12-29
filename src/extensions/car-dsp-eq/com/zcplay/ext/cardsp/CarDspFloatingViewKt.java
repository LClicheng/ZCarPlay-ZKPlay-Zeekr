package com.zcplay.ext.cardsp;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarDspFloatingView.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0002\u0010\f\u001a\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0002\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"nextCycledDspPreset", "Lcom/zcplay/ext/cardsp/CarDspPreset;", "current", "hasSavedCustom", "", "CYCLE_BUILT_IN", "", "CYCLE_WITH_CUSTOM", "floatingButtonChinese", "context", "Landroid/content/Context;", "readDspSavedChinese", "(Landroid/content/Context;)Ljava/lang/Boolean;", "readDspConfigLanguage", "", "isDspZhCode", "lang", CarDspExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CarDspFloatingViewKt {
    private static final List<CarDspPreset> CYCLE_BUILT_IN;
    private static final List<CarDspPreset> CYCLE_WITH_CUSTOM;

    public static final CarDspPreset fpUpcomingCycledDspTune(CarDspPreset carDspPreset, boolean z) {
        List<CarDspPreset> list;
        Intrinsics.checkNotNullParameter(carDspPreset, "current");
        if (z || carDspPreset == CarDspPreset.CUSTOM) {
            list = CYCLE_WITH_CUSTOM;
        } else {
            list = CYCLE_BUILT_IN;
        }
        int iIndexOf = list.indexOf(carDspPreset);
        return (CarDspPreset) (iIndexOf < 0 ? CollectionsKt.first(list) : list.get((iIndexOf + 1) % list.size()));
    }

    static {
        List<CarDspPreset> listListOf = CollectionsKt.listOf(new CarDspPreset[]{CarDspPreset.ZEEKR_HARMAN, CarDspPreset.LIVE_4D, CarDspPreset.VOCAL_CLARITY, CarDspPreset.DEEP_BASS, CarDspPreset.ANALOG_TUBE, CarDspPreset.EDM_PUNCH, CarDspPreset.CONCERT_HALL, CarDspPreset.STUDIO_PURE, CarDspPreset.LATE_NIGHT, CarDspPreset.FLAT});
        CYCLE_BUILT_IN = listListOf;
        CYCLE_WITH_CUSTOM = CollectionsKt.plus(listListOf, CarDspPreset.CUSTOM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fpFloatCtrlChinese(Context context) {
        Boolean boolFpScanDspSavedChinese = fpScanDspSavedChinese(context);
        if (boolFpScanDspSavedChinese != null) {
            return boolFpScanDspSavedChinese.booleanValue();
        }
        String strFpScanDspSpecLanguage = fpScanDspSpecLanguage(context);
        return (strFpScanDspSpecLanguage == null || strFpScanDspSpecLanguage.length() <= 0) ? fpVerifyDspZhCode(Locale.getDefault().getLanguage()) : fpVerifyDspZhCode(strFpScanDspSpecLanguage);
    }

    private static final Boolean fpScanDspSavedChinese(Context context) {
        String string;
        boolean z = false;
        try {
            string = context.getSharedPreferences("diplay", 0).getString("app_language", null);
        } catch (Throwable unused) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        int i = 0;
        while (i < length && Intrinsics.compare(lowerCase.charAt(i), 32) <= 0) {
            i++;
        }
        while (length > i && Intrinsics.compare(lowerCase.charAt(length - 1), 32) <= 0) {
            length--;
        }
        if (length <= i) {
            return null;
        }
        if (i != 0 || length != lowerCase.length()) {
            lowerCase = lowerCase.substring(i, length);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "substring(...)");
        }
        if (Intrinsics.areEqual(lowerCase, "system")) {
            return null;
        }
        int length2 = lowerCase.length();
        if (length2 == 2) {
            if (lowerCase.charAt(0) == 'z' && lowerCase.charAt(1) == 'h') {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        if (length2 > 2 && lowerCase.charAt(0) == 'z' && lowerCase.charAt(1) == 'h' && (lowerCase.charAt(2) == '-' || lowerCase.charAt(2) == '_')) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    private static final String fpScanDspSpecLanguage(Context context) {
        Configuration configuration;
        Locale locale;
        try {
            Resources resources = context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null && (locale = configuration.locale) != null) {
                return locale.getLanguage();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static final boolean fpVerifyDspZhCode(String str) {
        if (str == null || str.length() != 2) {
            return false;
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        return (cCharAt == 'z' || cCharAt == 'Z') && (cCharAt2 == 'h' || cCharAt2 == 'H');
    }
}
