package com.shilapi.xcertplay.media;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioFocusCoordinator.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000¨\u0006\u0005"}, d2 = {"audioTrackAttributesForFocus", "Landroid/media/AudioAttributes;", "track", "Landroid/media/AudioTrack;", "configured", "shared"}, k = 2, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final class AudioFocusCoordinatorKt {
    public static final AudioAttributes fpSoundTrackAttributesForSel(AudioTrack audioTrack, AudioAttributes audioAttributes) {
        Intrinsics.checkNotNullParameter(audioTrack, "track");
        Intrinsics.checkNotNullParameter(audioAttributes, "configured");
        if (Build.VERSION.SDK_INT < 29) {
            return audioAttributes;
        }
        AudioAttributes audioAttributes2 = audioTrack.getAudioAttributes();
        Intrinsics.checkNotNullExpressionValue(audioAttributes2, "getAudioAttributes(...)");
        return audioAttributes2;
    }
}
