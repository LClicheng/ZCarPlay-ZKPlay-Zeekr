package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SettingsContact.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¨\u0006\u0004"}, d2 = {"contactDp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/content/Context;", "dp", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SettingsContactKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int fpOpContactDp(android.content.Context context, int i) {
        return kotlin.math.MathKt.roundToInt(i * context.getResources().getDisplayMetrics().density);
    }
}
