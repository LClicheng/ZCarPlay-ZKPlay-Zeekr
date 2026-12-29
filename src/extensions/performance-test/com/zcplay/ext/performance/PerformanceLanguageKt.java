package com.zcplay.ext.performance;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: PerformanceLanguage.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0012\u0010\u0004\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002\u001a\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¨\u0006\n"}, d2 = {"performanceChinese", "", "context", "Landroid/content/Context;", "isPerformanceZhCode", "raw", "", "readPerformanceConfigLanguage", "readPerformanceSavedChinese", "", "ext-performance"}, k = SoundProfile.V8, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class PerformanceLanguageKt {
    public static final boolean fpOpPerformanceChinese(Context context) {
        if (context != null) {
            int iFpScanPerformanceSavedChinese = fpScanPerformanceSavedChinese(context);
            if (iFpScanPerformanceSavedChinese != 0) {
                return iFpScanPerformanceSavedChinese > 0;
            }
            String strFpScanPerformanceSpecLanguage = fpScanPerformanceSpecLanguage(context);
            if (strFpScanPerformanceSpecLanguage != null && strFpScanPerformanceSpecLanguage.length() > 0) {
                return fpVerifyPerformanceZhCode(strFpScanPerformanceSpecLanguage);
            }
        }
        return fpVerifyPerformanceZhCode(Locale.getDefault().getLanguage());
    }

    private static final boolean fpVerifyPerformanceZhCode(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt != 'z' && cCharAt != 'Z') || str.length() < 2) {
            return false;
        }
        char cCharAt2 = str.charAt(1);
        return cCharAt2 == 'h' || cCharAt2 == 'H';
    }

    private static final String fpScanPerformanceSpecLanguage(Context context) {
        Configuration configuration;
        Locale locale;
        try {
            Resources resources = context.getResources();
            if (resources == null || (configuration = resources.getConfiguration()) == null || (locale = configuration.locale) == null) {
                return null;
            }
            return locale.getLanguage();
        } catch (Throwable unused) {
            return null;
        }
    }

    private static final int fpScanPerformanceSavedChinese(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("xcertplay_airplay", 0);
            String[] strArr = {"config_language", "app_language", "selected_language"};
            for (int i = 0; i < 3; i++) {
                String string = sharedPreferences.getString(strArr[i], null);
                if (string != null && string.length() > 0 && ((string.length() != 4 || ((string.charAt(0) != 'a' && string.charAt(0) != 'A') || ((string.charAt(1) != 'u' && string.charAt(1) != 'U') || ((string.charAt(2) != 't' && string.charAt(2) != 'T') || (string.charAt(3) != 'o' && string.charAt(3) != 'O'))))) && (string.length() != 6 || ((string.charAt(0) != 's' && string.charAt(0) != 'S') || ((string.charAt(1) != 'y' && string.charAt(1) != 'Y') || (string.charAt(2) != 's' && string.charAt(2) != 'S')))))) {
                    return fpVerifyPerformanceZhCode(string) ? 1 : -1;
                }
            }
        } catch (Throwable unused) {
        }
        return 0;
    }
}
