package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarButtonImagePicker.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\u0010\b\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\tH\u0000¨\u0006\n"}, d2 = {"launchCarButtonImagePicker", "Lkotlin/Result;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "openDocument", "Lkotlin/Function0;", "getContent", "documentPickerIsSystem", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)Ljava/lang/Object;", "Landroid/content/Context;", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CarButtonImagePickerKt {
    public static /* synthetic */ java.lang.Object launchCarButtonImagePicker$default(kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, boolean z, int i, java.lang.Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return fpLaunchAutoCtrlBitmapPicker(function0, function1, z);
    }

    public static final java.lang.Object fpLaunchAutoCtrlBitmapPicker(kotlin.jvm.functions.Function0<kotlin.Unit> function0, kotlin.jvm.functions.Function0<kotlin.Unit> function1, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "openDocument");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "getContent");
        kotlin.Pair pair = z ? kotlin.TuplesKt.to(function0, function1) : kotlin.TuplesKt.to(function1, function0);
        kotlin.jvm.functions.Function0 function2 = (kotlin.jvm.functions.Function0) pair.component1();
        kotlin.jvm.functions.Function0 function3 = (kotlin.jvm.functions.Function0) pair.component2();
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            try {
                function2.invoke();
            } catch (android.content.ActivityNotFoundException unused) {
                function3.invoke();
            }
            return kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            return kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    public static final boolean fpDocumentPickerVerifySys(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "<this>");
        java.util.List<android.content.pm.ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new androidx.activity.result.contract.ActivityResultContracts.OpenDocument().createIntent(context, new java.lang.String[]{"image/*"}), 65536);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        if (!listQueryIntentActivities.isEmpty()) {
            java.util.List<android.content.pm.ResolveInfo> list = listQueryIntentActivities;
            if ((list instanceof java.util.Collection) && list.isEmpty()) {
                return false;
            }
            java.util.Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if ((((android.content.pm.ResolveInfo) it.next()).activityInfo.applicationInfo.flags & 1) != 0) {
                }
            }
            return false;
        }
        return true;
    }
}
