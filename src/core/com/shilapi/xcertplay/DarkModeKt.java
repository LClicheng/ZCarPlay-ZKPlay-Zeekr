package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DarkMode.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"nightModeOrNull", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "uiMode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "(I)Ljava/lang/Boolean;", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DarkModeKt {
    public static final java.lang.Boolean fpDarkProfileOrNull(int i) {
        int i2 = i & 48;
        if (i2 != 16) {
            return i2 != 32 ? null : true;
        }
        return false;
    }
}
