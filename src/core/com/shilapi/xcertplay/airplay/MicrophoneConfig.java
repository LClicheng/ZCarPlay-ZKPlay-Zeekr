package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: MicrophonePacketizer.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 E2\u00020\u0001:\u0001EBq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\rHÆ\u0003J\t\u0010:\u001a\u00020\u000fHÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0013HÆ\u0003J\u0088\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020\u0005HÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0019R\u0011\u0010,\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u0019R\u0011\u0010.\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u0019R\u0011\u00100\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b1\u0010\u0019¨\u0006F"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "audioType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sampleRate", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "channels", "payloadType", "frameMillis", "host", "Ljava/net/InetAddress;", "port", "key", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "codec", "Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "bitrate", "opusClockRate", "networkStack", "Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "<init>", "(Ljava/lang/String;IIIILjava/net/InetAddress;I[BLcom/shilapi/xcertplay/airplay/AudioCodecKind;Ljava/lang/Integer;ILcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;)V", "getAudioType", "()Ljava/lang/String;", "getSampleRate", "()I", "getChannels", "getPayloadType", "getFrameMillis", "getHost", "()Ljava/net/InetAddress;", "getPort", "getKey", "()[B", "getCodec", "()Lcom/shilapi/xcertplay/airplay/AudioCodecKind;", "getBitrate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOpusClockRate", "getNetworkStack", "()Lcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;", "samplesPerPacket", "getSamplesPerPacket", "rtpClockRate", "getRtpClockRate", "rtpSamplesPerPacket", "getRtpSamplesPerPacket", "frameBytes", "getFrameBytes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;IIIILjava/net/InetAddress;I[BLcom/shilapi/xcertplay/airplay/AudioCodecKind;Ljava/lang/Integer;ILcom/shilapi/xcertplay/airplay/AirPlayNetworkStack;)Lcom/shilapi/xcertplay/airplay/MicrophoneConfig;", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MicrophoneConfig {
    private static final int MAX_UDP_PAYLOAD = 1452;
    private static final int OPUS_CAPTURE_RATE = 48000;
    private static final int OPUS_FRAME_MILLIS = 20;
    private static final int OPUS_SAMPLES_PER_PACKET = 960;
    private final java.lang.String audioType;
    private final java.lang.Integer bitrate;
    private final int channels;
    private final com.shilapi.xcertplay.airplay.AudioCodecKind codec;
    private final int frameMillis;
    private final java.net.InetAddress host;
    private final byte[] key;
    private final com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack;
    private final int opusClockRate;
    private final int payloadType;
    private final int port;
    private final int sampleRate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.MicrophoneConfig.Companion INSTANCE = new com.shilapi.xcertplay.airplay.MicrophoneConfig.Companion(null);
    private static final java.util.List<java.lang.Integer> PCM_FRAME_MILLIS = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{20, 10, 5});

    public static /* synthetic */ com.shilapi.xcertplay.airplay.MicrophoneConfig copy$default(com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig, java.lang.String str, int i, int i2, int i3, int i4, java.net.InetAddress inetAddress, int i5, byte[] bArr, com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKind, java.lang.Integer num, int i6, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i7, java.lang.Object obj) {
        if ((i7 & 1) != 0) {
            str = microphoneConfig.audioType;
        }
        if ((i7 & 2) != 0) {
            i = microphoneConfig.sampleRate;
        }
        if ((i7 & 4) != 0) {
            i2 = microphoneConfig.channels;
        }
        if ((i7 & 8) != 0) {
            i3 = microphoneConfig.payloadType;
        }
        if ((i7 & 16) != 0) {
            i4 = microphoneConfig.frameMillis;
        }
        if ((i7 & 32) != 0) {
            inetAddress = microphoneConfig.host;
        }
        if ((i7 & 64) != 0) {
            i5 = microphoneConfig.port;
        }
        if ((i7 & 128) != 0) {
            bArr = microphoneConfig.key;
        }
        if ((i7 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
            audioCodecKind = microphoneConfig.codec;
        }
        if ((i7 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0) {
            num = microphoneConfig.bitrate;
        }
        if ((i7 & 1024) != 0) {
            i6 = microphoneConfig.opusClockRate;
        }
        if ((i7 & 2048) != 0) {
            airPlayNetworkStack = microphoneConfig.networkStack;
        }
        int i8 = i6;
        com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack2 = airPlayNetworkStack;
        com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKind2 = audioCodecKind;
        java.lang.Integer num2 = num;
        int i9 = i5;
        byte[] bArr2 = bArr;
        int i10 = i4;
        java.net.InetAddress inetAddress2 = inetAddress;
        return microphoneConfig.copy(str, i, i2, i3, i10, inetAddress2, i9, bArr2, audioCodecKind2, num2, i8, airPlayNetworkStack2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getAudioType() {
        return this.audioType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final java.lang.Integer getBitrate() {
        return this.bitrate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getOpusClockRate() {
        return this.opusClockRate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AirPlayNetworkStack getNetworkStack() {
        return this.networkStack;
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
    public final int getFrameMillis() {
        return this.frameMillis;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final java.net.InetAddress getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final byte[] getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AudioCodecKind getCodec() {
        return this.codec;
    }

    public final com.shilapi.xcertplay.airplay.MicrophoneConfig copy(java.lang.String audioType, int sampleRate, int channels, int payloadType, int frameMillis, java.net.InetAddress host, int port, byte[] key, com.shilapi.xcertplay.airplay.AudioCodecKind codec, java.lang.Integer bitrate, int opusClockRate, com.shilapi.xcertplay.airplay.AirPlayNetworkStack networkStack) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioType, "audioType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(host, "host");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(codec, "codec");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(networkStack, "networkStack");
        return new com.shilapi.xcertplay.airplay.MicrophoneConfig(audioType, sampleRate, channels, payloadType, frameMillis, host, port, key, codec, bitrate, opusClockRate, networkStack);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.airplay.MicrophoneConfig)) {
            return false;
        }
        com.shilapi.xcertplay.airplay.MicrophoneConfig microphoneConfig = (com.shilapi.xcertplay.airplay.MicrophoneConfig) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.audioType, microphoneConfig.audioType) && this.sampleRate == microphoneConfig.sampleRate && this.channels == microphoneConfig.channels && this.payloadType == microphoneConfig.payloadType && this.frameMillis == microphoneConfig.frameMillis && kotlin.jvm.internal.Intrinsics.areEqual(this.host, microphoneConfig.host) && this.port == microphoneConfig.port && kotlin.jvm.internal.Intrinsics.areEqual(this.key, microphoneConfig.key) && this.codec == microphoneConfig.codec && kotlin.jvm.internal.Intrinsics.areEqual(this.bitrate, microphoneConfig.bitrate) && this.opusClockRate == microphoneConfig.opusClockRate && kotlin.jvm.internal.Intrinsics.areEqual(this.networkStack, microphoneConfig.networkStack);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.audioType.hashCode() * 31) + java.lang.Integer.hashCode(this.sampleRate)) * 31) + java.lang.Integer.hashCode(this.channels)) * 31) + java.lang.Integer.hashCode(this.payloadType)) * 31) + java.lang.Integer.hashCode(this.frameMillis)) * 31) + this.host.hashCode()) * 31) + java.lang.Integer.hashCode(this.port)) * 31) + java.util.Arrays.hashCode(this.key)) * 31) + this.codec.hashCode()) * 31;
        java.lang.Integer num = this.bitrate;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + java.lang.Integer.hashCode(this.opusClockRate)) * 31) + this.networkStack.hashCode();
    }

    public java.lang.String toString() {
        return "MicrophoneConfig(audioType=" + this.audioType + ", sampleRate=" + this.sampleRate + ", channels=" + this.channels + ", payloadType=" + this.payloadType + ", frameMillis=" + this.frameMillis + ", host=" + this.host + ", port=" + this.port + ", key=" + java.util.Arrays.toString(this.key) + ", codec=" + this.codec + ", bitrate=" + this.bitrate + ", opusClockRate=" + this.opusClockRate + ", networkStack=" + this.networkStack + ")";
    }

    public MicrophoneConfig(java.lang.String str, int i, int i2, int i3, int i4, java.net.InetAddress inetAddress, int i5, byte[] bArr, com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKind, java.lang.Integer num, int i6, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "audioType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(inetAddress, "host");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioCodecKind, "codec");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(airPlayNetworkStack, "networkStack");
        this.audioType = str;
        this.sampleRate = i;
        this.channels = i2;
        this.payloadType = i3;
        this.frameMillis = i4;
        this.host = inetAddress;
        this.port = i5;
        this.key = bArr;
        this.codec = audioCodecKind;
        this.bitrate = num;
        this.opusClockRate = i6;
        this.networkStack = airPlayNetworkStack;
    }

    public final java.lang.String getAudioType() {
        return this.audioType;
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

    public final int getFrameMillis() {
        return this.frameMillis;
    }

    public final java.net.InetAddress getHost() {
        return this.host;
    }

    public final int getPort() {
        return this.port;
    }

    public final byte[] getKey() {
        return this.key;
    }

    public /* synthetic */ MicrophoneConfig(java.lang.String str, int i, int i2, int i3, int i4, java.net.InetAddress inetAddress, int i5, byte[] bArr, com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKind, java.lang.Integer num, int i6, com.shilapi.xcertplay.airplay.AirPlayNetworkStack airPlayNetworkStack, int i7, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, i4, inetAddress, i5, bArr, (i7 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0 ? com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM : audioCodecKind, (i7 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0 ? null : num, (i7 & 1024) != 0 ? OPUS_CAPTURE_RATE : i6, (i7 & 2048) != 0 ? com.shilapi.xcertplay.airplay.AirPlayNetworkStack.INSTANCE.fpFetchSys() : airPlayNetworkStack);
    }

    public final com.shilapi.xcertplay.airplay.AudioCodecKind getCodec() {
        return this.codec;
    }

    public final java.lang.Integer getBitrate() {
        return this.bitrate;
    }

    public final int fpFetchOpusClockFreq() {
        return this.opusClockRate;
    }

    public final com.shilapi.xcertplay.airplay.AirPlayNetworkStack getNetworkStack() {
        return this.networkStack;
    }

    public final int fpFetchSamplesPerPacket() {
        return this.codec == com.shilapi.xcertplay.airplay.AudioCodecKind.OPUS ? OPUS_SAMPLES_PER_PACKET : java.lang.Math.max(1, (this.sampleRate * this.frameMillis) / 1000);
    }

    public final int getRtpClockRate() {
        return this.codec == com.shilapi.xcertplay.airplay.AudioCodecKind.OPUS ? this.opusClockRate : this.sampleRate;
    }

    public final int getRtpSamplesPerPacket() {
        return this.codec == com.shilapi.xcertplay.airplay.AudioCodecKind.OPUS ? (this.opusClockRate * 20) / 1000 : fpFetchSamplesPerPacket();
    }

    public final int getFrameBytes() {
        return fpFetchSamplesPerPacket() * this.channels * 2;
    }

    /* JADX INFO: compiled from: MicrophonePacketizer.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MicrophoneConfig$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "OPUS_SAMPLES_PER_PACKET", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "OPUS_CAPTURE_RATE", "OPUS_FRAME_MILLIS", "opusClockRate", "formatBits", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "pcmFrameMillis", "sampleRate", "channels", "PCM_FRAME_MILLIS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_UDP_PAYLOAD", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int fpOpusClockFreq(long j) {
            if ((1073741824 & j) != 0) {
                return com.shilapi.xcertplay.airplay.MicrophoneConfig.OPUS_CAPTURE_RATE;
            }
            if ((536870912 & j) != 0) {
                return 24000;
            }
            if ((j & 268435456) != 0) {
                return 16000;
            }
            return com.shilapi.xcertplay.airplay.MicrophoneConfig.OPUS_CAPTURE_RATE;
        }

        private Companion() {
        }

        public final int fpPcmSliceMs(int i, int i2) {
            java.lang.Object next;
            java.util.Iterator it = com.shilapi.xcertplay.airplay.MicrophoneConfig.PCM_FRAME_MILLIS.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while ((((((java.lang.Number) next).intValue() * i) / 1000) * i2 * 2) + 36 > 1452);
            java.lang.Integer num = (java.lang.Integer) next;
            return num != null ? num.intValue() : ((java.lang.Number) kotlin.collections.CollectionsKt.last(com.shilapi.xcertplay.airplay.MicrophoneConfig.PCM_FRAME_MILLIS)).intValue();
        }
    }
}
