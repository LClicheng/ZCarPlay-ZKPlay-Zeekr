package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateAvailability.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u0018J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0005J\u0016\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016J\u0016\u0010\"\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0011J\u0016\u0010$\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0011J\u001e\u0010%\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0005J\u001e\u0010'\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0005J\u0016\u0010)\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0011J\u0015\u0010*\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0016H\u0000¢\u0006\u0002\b+R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0080T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateAvailability;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFERENCES", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "TAG", "APK_NAME", "APK_URL", "CHECKSUMS_URL", "LAST_ATTEMPT_MILLIS", "BACKGROUND_CHECKS", "LAST_RESULT", "LAST_RESULT_MILLIS", "LAST_INSTALL", "LAST_INSTALL_MILLIS", "CHECK_INTERVAL_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "preferences", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "context", "Landroid/content/Context;", "backgroundChecksEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "saveBackgroundChecksEnabled", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "enabled", "available", "Lcom/shilapi/xcertplay/update/UpdateRelease;", "installedVersion", "save", "release", "clear", "shouldCheck", "nowMillis", "recordAttempt", "recordResult", "result", "recordInstall", "outcome", "report", "clearAllForTest", "clearAllForTest$common", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateAvailability {
    private static final java.lang.String APK_NAME = "apk_name";
    private static final java.lang.String APK_URL = "apk_url";
    private static final java.lang.String BACKGROUND_CHECKS = "background_checks";
    private static final java.lang.String CHECKSUMS_URL = "checksums_url";
    public static final long CHECK_INTERVAL_MILLIS = 86400000;
    public static final com.shilapi.xcertplay.update.UpdateAvailability INSTANCE = new com.shilapi.xcertplay.update.UpdateAvailability();
    private static final java.lang.String LAST_ATTEMPT_MILLIS = "last_attempt_millis";
    private static final java.lang.String LAST_INSTALL = "last_install";
    private static final java.lang.String LAST_INSTALL_MILLIS = "last_install_millis";
    private static final java.lang.String LAST_RESULT = "last_result";
    private static final java.lang.String LAST_RESULT_MILLIS = "last_result_millis";
    private static final java.lang.String PREFERENCES = "diplay_update_availability";
    private static final java.lang.String TAG = "tag";

    private UpdateAvailability() {
    }

    private final android.content.SharedPreferences fpOpts(android.content.Context context) {
        return context.getSharedPreferences(PREFERENCES, 0);
    }

    public final boolean fpBgChecksEnabled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return fpOpts(context).getBoolean(BACKGROUND_CHECKS, true);
    }

    public final void fpStoreBgChecksEnabled(android.content.Context context, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        fpOpts(context).edit().putBoolean(BACKGROUND_CHECKS, z).apply();
    }

    public final com.shilapi.xcertplay.update.UpdateRelease available(android.content.Context context, java.lang.String installedVersion) {
        java.lang.String string;
        java.lang.String string2;
        java.lang.String string3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(installedVersion, "installedVersion");
        android.content.SharedPreferences sharedPreferencesFpOpts = fpOpts(context);
        java.lang.String string4 = sharedPreferencesFpOpts.getString(TAG, null);
        if (string4 == null || (string = sharedPreferencesFpOpts.getString(APK_NAME, null)) == null || (string2 = sharedPreferencesFpOpts.getString(APK_URL, null)) == null || (string3 = sharedPreferencesFpOpts.getString(CHECKSUMS_URL, null)) == null) {
            return null;
        }
        com.shilapi.xcertplay.update.UpdateRelease updateRelease = new com.shilapi.xcertplay.update.UpdateRelease(string4, string, string2, string3);
        if (com.shilapi.xcertplay.update.UpdateCatalog.INSTANCE.isDownloadUrl$common(updateRelease.fpFetchApkUri()) && com.shilapi.xcertplay.update.UpdateCatalog.INSTANCE.isDownloadUrl$common(updateRelease.fpFetchChecksumsUri()) && com.shilapi.xcertplay.update.UpdateVersion.INSTANCE.isNewer$common(updateRelease.getTagName(), installedVersion)) {
            return updateRelease;
        }
        clear(context);
        return null;
    }

    public final void save(android.content.Context context, com.shilapi.xcertplay.update.UpdateRelease release) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(release, "release");
        fpOpts(context).edit().putString(TAG, release.getTagName()).putString(APK_NAME, release.fpFetchApkTag()).putString(APK_URL, release.fpFetchApkUri()).putString(CHECKSUMS_URL, release.fpFetchChecksumsUri()).apply();
    }

    public final void clear(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        fpOpts(context).edit().remove(TAG).remove(APK_NAME).remove(APK_URL).remove(CHECKSUMS_URL).apply();
    }

    public final boolean fpShouldAudit(android.content.Context context, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        long j2 = fpOpts(context).getLong(LAST_ATTEMPT_MILLIS, 0L);
        return j2 <= 0 || j < j2 || j - j2 >= 86400000;
    }

    public final void fpCaptureAttempt(android.content.Context context, long j) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        fpOpts(context).edit().putLong(LAST_ATTEMPT_MILLIS, j).apply();
    }

    public final void fpCaptureRes(android.content.Context context, long j, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "result");
        fpOpts(context).edit().putString(LAST_RESULT, str).putLong(LAST_RESULT_MILLIS, j).apply();
    }

    public final void fpCaptureDeploy(android.content.Context context, long j, java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "outcome");
        fpOpts(context).edit().putString(LAST_INSTALL, str).putLong(LAST_INSTALL_MILLIS, j).apply();
    }

    public final java.lang.String report(android.content.Context context, long nowMillis) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences sharedPreferencesFpOpts = fpOpts(context);
        java.lang.String str = fpBgChecksEnabled(context) ? "on" : "off";
        java.lang.String strReport$age = report$age(sharedPreferencesFpOpts, nowMillis, LAST_ATTEMPT_MILLIS);
        java.lang.String string = sharedPreferencesFpOpts.getString(TAG, null);
        if (string == null) {
            string = "none";
        }
        java.lang.String string2 = sharedPreferencesFpOpts.getString(LAST_RESULT, null);
        if (string2 == null) {
            string2 = "none";
        }
        java.lang.String strReport$age2 = report$age(sharedPreferencesFpOpts, nowMillis, LAST_RESULT_MILLIS);
        java.lang.String string3 = sharedPreferencesFpOpts.getString(LAST_INSTALL, null);
        return "Update check: background=" + str + "; lastSuccess=" + strReport$age + "; cachedRelease=" + string + "; lastResult=" + string2 + " (" + strReport$age2 + "); lastInstall=" + (string3 != null ? string3 : "none") + " (" + report$age(sharedPreferencesFpOpts, nowMillis, LAST_INSTALL_MILLIS) + ")";
    }

    private static final java.lang.String report$age(android.content.SharedPreferences sharedPreferences, long j, java.lang.String str) {
        java.lang.Long lValueOf = java.lang.Long.valueOf(sharedPreferences.getLong(str, 0L));
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            return "never";
        }
        java.lang.String str2 = (kotlin.ranges.RangesKt.coerceAtLeast(j - lValueOf.longValue(), 0L) / ((long) com.shilapi.xcertplay.adb.LocalAdb.APPROVAL_TIMEOUT_MS)) + " min ago";
        return str2 != null ? str2 : "never";
    }

    public final void clearAllForTest$common(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        fpOpts(context).edit().clear().commit();
    }
}
