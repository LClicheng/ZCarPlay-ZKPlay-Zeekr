package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioChannelMapping.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/media/AudioChannelSelection;", "", "channel", "Lcom/shilapi/xcertplay/media/AudioChannel;", "contentType", "Lcom/shilapi/xcertplay/media/AudioContentType;", "streamType", "", "<init>", "(Lcom/shilapi/xcertplay/media/AudioChannel;Lcom/shilapi/xcertplay/media/AudioContentType;I)V", "getChannel", "()Lcom/shilapi/xcertplay/media/AudioChannel;", "getContentType", "()Lcom/shilapi/xcertplay/media/AudioContentType;", "getStreamType", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final /* data */ class AudioChannelSelection {
    private final AudioChannel channel;
    private final AudioContentType contentType;
    private final int streamType;

    public static /* synthetic */ AudioChannelSelection copy$default(AudioChannelSelection audioChannelSelection, AudioChannel audioChannel, AudioContentType audioContentType, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            audioChannel = audioChannelSelection.channel;
        }
        if ((i2 & 2) != 0) {
            audioContentType = audioChannelSelection.contentType;
        }
        if ((i2 & 4) != 0) {
            i = audioChannelSelection.streamType;
        }
        return audioChannelSelection.copy(audioChannel, audioContentType, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AudioChannel getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AudioContentType getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStreamType() {
        return this.streamType;
    }

    public final AudioChannelSelection copy(AudioChannel channel, AudioContentType contentType, int streamType) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return new AudioChannelSelection(channel, contentType, streamType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioChannelSelection)) {
            return false;
        }
        AudioChannelSelection audioChannelSelection = (AudioChannelSelection) other;
        return this.channel == audioChannelSelection.channel && this.contentType == audioChannelSelection.contentType && this.streamType == audioChannelSelection.streamType;
    }

    public int hashCode() {
        return (((this.channel.hashCode() * 31) + this.contentType.hashCode()) * 31) + Integer.hashCode(this.streamType);
    }

    public String toString() {
        return "AudioChannelSelection(channel=" + this.channel + ", contentType=" + this.contentType + ", streamType=" + this.streamType + ")";
    }

    public AudioChannelSelection(AudioChannel audioChannel, AudioContentType audioContentType, int i) {
        Intrinsics.checkNotNullParameter(audioChannel, "channel");
        Intrinsics.checkNotNullParameter(audioContentType, "contentType");
        this.channel = audioChannel;
        this.contentType = audioContentType;
        this.streamType = i;
    }

    public /* synthetic */ AudioChannelSelection(AudioChannel audioChannel, AudioContentType audioContentType, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(audioChannel, audioContentType, (i2 & 4) != 0 ? 3 : i);
    }

    public final AudioChannel getChannel() {
        return this.channel;
    }

    public final AudioContentType getContentType() {
        return this.contentType;
    }

    public final int getStreamType() {
        return this.streamType;
    }
}
