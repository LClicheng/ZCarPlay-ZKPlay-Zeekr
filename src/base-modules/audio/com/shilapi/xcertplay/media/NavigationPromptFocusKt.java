package com.shilapi.xcertplay.media;

import android.media.AudioAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationPromptFocus.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"navigationRouteAttributes", "Landroid/media/AudioAttributes;", "navigationChannel", "", "shared"}, k = 2, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class NavigationPromptFocusKt {
    public static final AudioAttributes navigationRouteAttributes(int i) {
        AudioAttributes audioAttributesAttributes = LegacyAudioFallback.INSTANCE.attributes(i);
        if (audioAttributesAttributes != null) {
            return audioAttributesAttributes;
        }
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(12).setContentType(1).build();
        Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
        return audioAttributesBuild;
    }
}
