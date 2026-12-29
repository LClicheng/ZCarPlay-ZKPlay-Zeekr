package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateViews.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"germanUi", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/app/Activity;", "getGermanUi", "(Landroid/app/Activity;)Z", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UpdateViewsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fpFetchGermanUi(android.app.Activity activity) {
        return kotlin.jvm.internal.Intrinsics.areEqual(activity.getResources().getConfiguration().getLocales().get(0).getLanguage(), com.shilapi.xcertplay.AppLocale.GERMAN);
    }
}
