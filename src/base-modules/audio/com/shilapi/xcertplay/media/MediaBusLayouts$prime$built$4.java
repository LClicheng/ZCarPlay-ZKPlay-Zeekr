package com.shilapi.xcertplay.media;

import android.media.AudioAttributes;
import android.media.AudioTrack;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioOutputCapabilities.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
final /* synthetic */ class MediaBusLayouts$prime$built$4 extends FunctionReferenceImpl implements Function0<AudioTrack> {
    final /* synthetic */ AudioAttributes $attributes;
    final /* synthetic */ int $bufferBytes;
    final /* synthetic */ int $encoding;
    final /* synthetic */ int $mask;
    final /* synthetic */ int $sampleRate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MediaBusLayouts$prime$built$4(AudioAttributes audioAttributes, int i, int i2, int i3, int i4) {
        super(0, Intrinsics.Kotlin.class, "build", "prime$build(Landroid/media/AudioAttributes;IIII)Landroid/media/AudioTrack;", 0);
        this.$attributes = audioAttributes;
        this.$encoding = i;
        this.$sampleRate = i2;
        this.$mask = i3;
        this.$bufferBytes = i4;
    }

    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final AudioTrack m16invoke() {
        return MediaBusLayouts.prime$build(this.$attributes, this.$encoding, this.$sampleRate, this.$mask, this.$bufferBytes);
    }
}
