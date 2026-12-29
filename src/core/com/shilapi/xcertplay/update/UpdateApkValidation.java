package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateApkValidation.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/shilapi/xcertplay/update/UpdateApkValidation;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "requireCompatible", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "installed", "Landroid/content/pm/PackageInfo;", "archive", "tagName", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateApkValidation {
    public static final com.shilapi.xcertplay.update.UpdateApkValidation INSTANCE = new com.shilapi.xcertplay.update.UpdateApkValidation();

    private UpdateApkValidation() {
    }

    public final void fpOpRequireCompatible(android.content.pm.PackageInfo packageInfo, android.content.pm.PackageInfo packageInfo2, java.lang.String str) throws java.io.IOException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(packageInfo, "installed");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "tagName");
        if (packageInfo2 == null) {
            throw new java.io.IOException("Invalid update APK");
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(packageInfo2.packageName, packageInfo.packageName)) {
            throw new java.io.IOException("Update APK package does not match FreePlay");
        }
        if (android.os.Build.VERSION.SDK_INT < 28 ? packageInfo2.versionCode <= packageInfo.versionCode : packageInfo2.getLongVersionCode() <= packageInfo.getLongVersionCode()) {
            throw new java.io.IOException("Update APK versionCode must be higher than the installed build");
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(packageInfo2.versionName, kotlin.text.StringsKt.removePrefix(kotlin.text.StringsKt.removePrefix(str, "v"), "V"))) {
            throw new java.io.IOException("Update APK versionName does not match the published version");
        }
    }
}
