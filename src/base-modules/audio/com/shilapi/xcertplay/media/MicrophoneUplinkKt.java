package com.shilapi.xcertplay.media;

import kotlin.Metadata;

/* JADX INFO: compiled from: MicrophoneUplink.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¨\u0006\u0006"}, d2 = {"telephonyMicrophoneSource", "", "speakerphoneCall", "", "carPhoneState", "geelyHeadUnit", "shared"}, k = 2, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class MicrophoneUplinkKt {
    public static final int fpTelephonyCaptureOrigin(boolean z, boolean z2, boolean z3) {
        if (!z2 || z3) {
            return z ? 1 : 7;
        }
        return 6;
    }
}
