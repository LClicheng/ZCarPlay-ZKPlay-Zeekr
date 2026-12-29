package com.shilapi.xcertplay;

import android.content.Context;
import android.media.AudioManager;
import com.shilapi.xcertplay.hud.NavigationOutputs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"note", "", "message", "", "inCall", "", "context", "Landroid/content/Context;", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class WheelKeyServiceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void note(String str) {
        DiagnosticLog.i(WheelKeyService.TAG, str);
        WheelKeyLog.note$default(WheelKeyLog.INSTANCE, str, 0L, 2, null);
    }

    public static final boolean inCall(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (NavigationOutputs.INSTANCE.carPlayCall() != null) {
            return true;
        }
        Object systemService = context.getSystemService("audio");
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        Integer numValueOf = audioManager != null ? Integer.valueOf(audioManager.getMode()) : null;
        return (numValueOf == null || numValueOf.intValue() == 0) ? false : true;
    }
}
