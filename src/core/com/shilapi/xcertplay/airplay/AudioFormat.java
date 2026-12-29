package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AudioStream.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0005HÖ\u0001J\t\u0010(\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioFormat;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "codec", "Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "sampleRate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channels", "payloadType", "audioType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rtpClockRate", "channelMask", "speechUsesMediaOutput", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/AudioCodecKind;IIILjava/lang/String;IIZ)V", "getCodec", "()Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "getSampleRate", "()I", "getChannels", "getPayloadType", "getAudioType", "()Ljava/lang/String;", "getRtpClockRate", "getChannelMask", "getSpeechUsesMediaOutput", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AudioFormat {
    private final java.lang.String audioType;
    private final int channelMask;
    private final int channels;
    private final com.shilapi.xcertplay.airplay.AudioCodecKind codec;
    private final int payloadType;
    private final int rtpClockRate;
    private final int sampleRate;
    private final boolean speechUsesMediaOutput;

    public static /* synthetic */ com.shilapi.xcertplay.airplay.AudioFormat copy$default(com.shilapi.xcertplay.airplay.AudioFormat audioFormat, com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKind, int i, int i2, int i3, java.lang.String str, int i4, int i5, boolean z, int i6, java.lang.Object obj) {
        if ((i6 & 1) != 0) {
            audioCodecKind = audioFormat.codec;
        }
        if ((i6 & 2) != 0) {
            i = audioFormat.sampleRate;
        }
        if ((i6 & 4) != 0) {
            i2 = audioFormat.channels;
        }
        if ((i6 & 8) != 0) {
            i3 = audioFormat.payloadType;
        }
        if ((i6 & 16) != 0) {
            str = audioFormat.audioType;
        }
        if ((i6 & 32) != 0) {
            i4 = audioFormat.rtpClockRate;
        }
        if ((i6 & 64) != 0) {
            i5 = audioFormat.channelMask;
        }
        if ((i6 & 128) != 0) {
            z = audioFormat.speechUsesMediaOutput;
        }
        int i7 = i5;
        boolean z2 = z;
        java.lang.String str2 = str;
        int i8 = i4;
        return audioFormat.copy(audioCodecKind, i, i2, i3, str2, i8, i7, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AudioCodecKind getCodec() {
        return this.codec;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSampleRate() {
        return this.sampleRate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getChannels() {
        return this.channels;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPayloadType() {
        return this.payloadType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final java.lang.String getAudioType() {
        return this.audioType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRtpClockRate() {
        return this.rtpClockRate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getChannelMask() {
        return this.channelMask;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getSpeechUsesMediaOutput() {
        return this.speechUsesMediaOutput;
    }

    public final com.shilapi.xcertplay.airplay.AudioFormat copy(com.shilapi.xcertplay.airplay.AudioCodecKind codec, int sampleRate, int channels, int payloadType, java.lang.String audioType, int rtpClockRate, int channelMask, boolean speechUsesMediaOutput) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioType, "audioType");
        return new com.shilapi.xcertplay.airplay.AudioFormat(codec, sampleRate, channels, payloadType, audioType, rtpClockRate, channelMask, speechUsesMediaOutput);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.AudioFormat)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.AudioFormat audioFormat = (com.shilapi.xcertplay.airplay.AudioFormat) other;
        return this.codec == audioFormat.codec && this.sampleRate == audioFormat.sampleRate && this.channels == audioFormat.channels && this.payloadType == audioFormat.payloadType && kotlin.jvm.internal.Intrinsics.areEqual(this.audioType, audioFormat.audioType) && this.rtpClockRate == audioFormat.rtpClockRate && this.channelMask == audioFormat.channelMask && this.speechUsesMediaOutput == audioFormat.speechUsesMediaOutput;
    }

    public int hashCode() {
        return (((((((((((((this.codec.hashCode() * 31) + java.lang.Integer.hashCode(this.sampleRate)) * 31) + java.lang.Integer.hashCode(this.channels)) * 31) + java.lang.Integer.hashCode(this.payloadType)) * 31) + this.audioType.hashCode()) * 31) + java.lang.Integer.hashCode(this.rtpClockRate)) * 31) + java.lang.Integer.hashCode(this.channelMask)) * 31) + java.lang.Boolean.hashCode(this.speechUsesMediaOutput);
    }

    public java.lang.String toString() {
        return "AudioFormat(codec=" + this.codec + ", sampleRate=" + this.sampleRate + ", channels=" + this.channels + ", payloadType=" + this.payloadType + ", audioType=" + this.audioType + ", rtpClockRate=" + this.rtpClockRate + ", channelMask=" + this.channelMask + ", speechUsesMediaOutput=" + this.speechUsesMediaOutput + ")";
    }

    public AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKind, int i, int i2, int i3, java.lang.String str, int i4, int i5, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioCodecKind, "codec");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "audioType");
        this.codec = audioCodecKind;
        this.sampleRate = i;
        this.channels = i2;
        this.payloadType = i3;
        this.audioType = str;
        this.rtpClockRate = i4;
        this.channelMask = i5;
        this.speechUsesMediaOutput = z;
    }

    public final com.shilapi.xcertplay.airplay.AudioCodecKind getCodec() {
        return this.codec;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final int getChannels() {
        return this.channels;
    }

    public final int getPayloadType() {
        return this.payloadType;
    }

    public /* synthetic */ AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKind, int i, int i2, int i3, java.lang.String str, int i4, int i5, boolean z, int i6, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(audioCodecKind, i, i2, i3, (i6 & 16) != 0 ? "media" : str, (i6 & 32) != 0 ? i : i4, (i6 & 64) != 0 ? 0 : i5, (i6 & 128) != 0 ? false : z);
    }

    public final java.lang.String getAudioType() {
        return this.audioType;
    }

    public final int getRtpClockRate() {
        return this.rtpClockRate;
    }

    public final int getChannelMask() {
        return this.channelMask;
    }

    public final boolean getSpeechUsesMediaOutput() {
        return this.speechUsesMediaOutput;
    }
}
