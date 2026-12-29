package com.zcplay.ext.streaming;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MirrorLanguage.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\u0005\u001a\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0012\u0010\b\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0002¨\u0006\n"}, d2 = {"mirrorChinese", "", "context", "Landroid/content/Context;", "readMirrorSavedChinese", "(Landroid/content/Context;)Ljava/lang/Boolean;", "readMirrorConfigLanguage", "", "isMirrorZhCode", "lang", "ext-streaming-mirror"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class MirrorLanguageKt {
    public static final boolean fpFlipChinese(Context context) {
        if (context != null) {
            Boolean boolFpScanFlipSavedChinese = fpScanFlipSavedChinese(context);
            if (boolFpScanFlipSavedChinese != null) {
                return boolFpScanFlipSavedChinese.booleanValue();
            }
            String strFpScanFlipSpecLanguage = fpScanFlipSpecLanguage(context);
            if (strFpScanFlipSpecLanguage != null && strFpScanFlipSpecLanguage.length() > 0) {
                return fpVerifyFlipZhCode(strFpScanFlipSpecLanguage);
            }
        }
        return fpVerifyFlipZhCode(Locale.getDefault().getLanguage());
    }

    private static final Boolean fpScanFlipSavedChinese(Context context) {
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

    private static final String fpScanFlipSpecLanguage(Context context) {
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

    private static final boolean fpVerifyFlipZhCode(String str) {
        if (str == null || str.length() != 2) {
            return false;
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        return (cCharAt == 'z' || cCharAt == 'Z') && (cCharAt2 == 'h' || cCharAt2 == 'H');
    }
}
