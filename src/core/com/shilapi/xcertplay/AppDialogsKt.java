package com.shilapi.xcertplay;

/* JADX INFO: compiled from: AppDialogs.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0002*\u00020\u0002H\u0000\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0002H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0002H\u0000¨\u0006\b"}, d2 = {"appDialogTheme", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/content/Context;", "appDialogContext", "appDialogBuilder", "Landroid/app/AlertDialog$Builder;", "appDialog", "Landroid/app/Dialog;", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class AppDialogsKt {
    public static final android.app.AlertDialog.Builder appDialogBuilder(android.content.Context context) {
        return com.freeplay.theme.AuroraDialogBuilder.fpNewBuilder(context, fpClientModalPalette(context) == com.shilapi.xcertplay.host.R.style.Theme_Xcertplay_Dialog_Dark);
    }

    public static final android.app.Dialog fpClientModal(android.content.Context context) {
        return com.freeplay.theme.AuroraDialogBuilder.fpCreateBareDialog(context, fpClientModalPalette(context) == com.shilapi.xcertplay.host.R.style.Theme_Xcertplay_Dialog_Dark);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int fpClientModalPalette(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "<this>");
        com.shilapi.xcertplay.AppAppearanceOwner appAppearanceOwner = context instanceof com.shilapi.xcertplay.AppAppearanceOwner ? (com.shilapi.xcertplay.AppAppearanceOwner) context : null;
        if (appAppearanceOwner != null ? appAppearanceOwner.getAppNight() : com.shilapi.xcertplay.AppAppearanceKt.resolveAppNightNow$default(context, null, 1, null)) {
            return com.shilapi.xcertplay.host.R.style.Theme_Xcertplay_Dialog_Dark;
        }
        return com.shilapi.xcertplay.host.R.style.Theme_Xcertplay_Dialog_Light;
    }

    public static final android.content.Context fpClientModalContext(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "<this>");
        return new android.view.ContextThemeWrapper(context, fpClientModalPalette(context));
    }
}
