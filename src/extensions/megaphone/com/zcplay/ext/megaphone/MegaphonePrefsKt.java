package com.zcplay.ext.megaphone;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MegaphonePrefs.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a<\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0000\u001aR\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u0005H\u0000\u001a\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0000\u001a\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010\u001e\u001a\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001b\u001a\u00020\u001cH\u0002\u001a\u0012\u0010 \u001a\u00020\u00102\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"MEGAPHONE_EXTENSION_ID", "", "MEGAPHONE_MODULE_ID", "MEGAPHONE_VERSION_NAME", "MEGAPHONE_VERSION_CODE", "", "DEFAULT_OUTER_BUS_ADDRESS", "resolveRememberedMegaphonePosition", "Lkotlin/Pair;", "saved", "Lcom/zcplay/ext/megaphone/RememberedMegaphoneButtonPosition;", "liveWidthPx", "liveHeightPx", "buttonWidthPx", "buttonHeightPx", "megaphoneRectOverlaps", "", "ax", "ay", "aw", "ah", "bx", "by", "bw", "bh", "padPx", "megaphoneChinese", "context", "Landroid/content/Context;", "readMegaphoneSavedChinese", "(Landroid/content/Context;)Ljava/lang/Boolean;", "readMegaphoneConfigLanguage", "isMegaphoneZhCode", "lang", "ext-megaphone"}, k = MegaphonePrefs.BOOST_HIGH, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphonePrefsKt {
    public static final String DEFAULT_OUTER_BUS_ADDRESS = "BUS12_OUTER_NOTIFY";
    public static final String MEGAPHONE_EXTENSION_ID = "megaphone";
    public static final String MEGAPHONE_MODULE_ID = "ext-megaphone";
    public static final int MEGAPHONE_VERSION_CODE = 10003;
    public static final String MEGAPHONE_VERSION_NAME = "1.0.3";

    public static final boolean fpHornRectOverlaps(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        return i < (i7 + i5) + i9 && (i + i3) + i9 > i5 && i2 < (i8 + i6) + i9 && (i2 + i4) + i9 > i6;
    }

    public static final Pair<Integer, Integer> fpLocateRememberedHornPos(RememberedMegaphoneButtonPosition rememberedMegaphoneButtonPosition, int i, int i2, int i3, int i4) {
        int iCoerceIn;
        int iCoerceIn2;
        Intrinsics.checkNotNullParameter(rememberedMegaphoneButtonPosition, "saved");
        if (i <= 0 || i2 <= 0) {
            return TuplesKt.to(Integer.valueOf(RangesKt.coerceAtLeast(rememberedMegaphoneButtonPosition.getLeftPx(), 0)), Integer.valueOf(RangesKt.coerceAtLeast(rememberedMegaphoneButtonPosition.getTopPx(), 0)));
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i - i3, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i2 - i4, 0);
        if (rememberedMegaphoneButtonPosition.getViewWidthPx() > 0 && Math.abs(i - rememberedMegaphoneButtonPosition.getViewWidthPx()) > 2) {
            int iRoundToInt = MathKt.roundToInt(Math.min(rememberedMegaphoneButtonPosition.getViewWidthPx() * 0.25f, i3 * 2.2f));
            if (rememberedMegaphoneButtonPosition.getLeftPx() <= iRoundToInt && rememberedMegaphoneButtonPosition.getLeftPx() <= rememberedMegaphoneButtonPosition.getRightDistPx()) {
                iCoerceIn = RangesKt.coerceIn(rememberedMegaphoneButtonPosition.getLeftPx(), 0, iCoerceAtLeast);
            } else if (rememberedMegaphoneButtonPosition.getRightDistPx() <= iRoundToInt) {
                iCoerceIn = RangesKt.coerceIn(iCoerceAtLeast - rememberedMegaphoneButtonPosition.getRightDistPx(), 0, iCoerceAtLeast);
            } else {
                iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(RangesKt.coerceIn(rememberedMegaphoneButtonPosition.getNormX(), 0.0f, 1.0f) * iCoerceAtLeast), 0, iCoerceAtLeast);
            }
        } else {
            iCoerceIn = RangesKt.coerceIn(rememberedMegaphoneButtonPosition.getLeftPx(), 0, iCoerceAtLeast);
        }
        if (rememberedMegaphoneButtonPosition.getViewHeightPx() > 0 && Math.abs(i2 - rememberedMegaphoneButtonPosition.getViewHeightPx()) > 2) {
            int iRoundToInt2 = MathKt.roundToInt(Math.min(rememberedMegaphoneButtonPosition.getViewHeightPx() * 0.25f, i4 * 2.2f));
            if (rememberedMegaphoneButtonPosition.getTopPx() <= iRoundToInt2 && rememberedMegaphoneButtonPosition.getTopPx() <= rememberedMegaphoneButtonPosition.getBottomDistPx()) {
                iCoerceIn2 = RangesKt.coerceIn(rememberedMegaphoneButtonPosition.getTopPx(), 0, iCoerceAtLeast2);
            } else if (rememberedMegaphoneButtonPosition.getBottomDistPx() <= iRoundToInt2) {
                iCoerceIn2 = RangesKt.coerceIn(iCoerceAtLeast2 - rememberedMegaphoneButtonPosition.getBottomDistPx(), 0, iCoerceAtLeast2);
            } else {
                iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(RangesKt.coerceIn(rememberedMegaphoneButtonPosition.getNormY(), 0.0f, 1.0f) * iCoerceAtLeast2), 0, iCoerceAtLeast2);
            }
        } else {
            iCoerceIn2 = RangesKt.coerceIn(rememberedMegaphoneButtonPosition.getTopPx(), 0, iCoerceAtLeast2);
        }
        return TuplesKt.to(Integer.valueOf(iCoerceIn), Integer.valueOf(iCoerceIn2));
    }

    public static final boolean fpHornChinese(Context context) {
        if (context != null) {
            Boolean boolFpScanHornSavedChinese = fpScanHornSavedChinese(context);
            if (boolFpScanHornSavedChinese != null) {
                return boolFpScanHornSavedChinese.booleanValue();
            }
            String strFpScanHornSpecLanguage = fpScanHornSpecLanguage(context);
            if (strFpScanHornSpecLanguage != null && strFpScanHornSpecLanguage.length() > 0) {
                return fpVerifyHornZhCode(strFpScanHornSpecLanguage);
            }
        }
        return fpVerifyHornZhCode(Locale.getDefault().getLanguage());
    }

    private static final Boolean fpScanHornSavedChinese(Context context) {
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

    private static final String fpScanHornSpecLanguage(Context context) {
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

    private static final boolean fpVerifyHornZhCode(String str) {
        if (str == null || str.length() != 2) {
            return false;
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        return (cCharAt == 'z' || cCharAt == 'Z') && (cCharAt2 == 'h' || cCharAt2 == 'H');
    }
}
