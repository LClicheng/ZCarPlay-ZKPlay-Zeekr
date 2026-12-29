package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: AudioStream.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bR\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R&\u0010\u000f\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/airplay/AudioStreamCodec;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "fromFormatBits", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "bits", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "payloadType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "audioType", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "AAC_LC_44K_STEREO", "AAC_LC_48K_STEREO", "OPUS_MONO", "PCM_FORMAT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Pair;", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioStreamCodec {
    private static final long AAC_LC_44K_STEREO = 4194304;
    private static final long AAC_LC_48K_STEREO = 8388608;
    private static final long OPUS_MONO = 1879048192;
    public static final com.shilapi.xcertplay.airplay.AudioStreamCodec INSTANCE = new com.shilapi.xcertplay.airplay.AudioStreamCodec();
    private static final java.util.Map<java.lang.Long, kotlin.Pair<java.lang.Integer, java.lang.Integer>> PCM_FORMAT = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[]{kotlin.TuplesKt.to(4L, kotlin.TuplesKt.to(8000, 1)), kotlin.TuplesKt.to(8L, kotlin.TuplesKt.to(8000, 2)), kotlin.TuplesKt.to(16L, kotlin.TuplesKt.to(16000, 1)), kotlin.TuplesKt.to(32L, kotlin.TuplesKt.to(16000, 2)), kotlin.TuplesKt.to(64L, kotlin.TuplesKt.to(24000, 1)), kotlin.TuplesKt.to(128L, kotlin.TuplesKt.to(24000, 2)), kotlin.TuplesKt.to(256L, kotlin.TuplesKt.to(32000, 1)), kotlin.TuplesKt.to(512L, kotlin.TuplesKt.to(32000, 2)), kotlin.TuplesKt.to(1024L, kotlin.TuplesKt.to(44100, 1)), kotlin.TuplesKt.to(2048L, kotlin.TuplesKt.to(44100, 2)), kotlin.TuplesKt.to(16384L, kotlin.TuplesKt.to(48000, 1)), kotlin.TuplesKt.to(java.lang.Long.valueOf(com.shilapi.xcertplay.airplay.BufferedPcmFormats.BITS), kotlin.TuplesKt.to(48000, 2))});

    private AudioStreamCodec() {
    }

    public static /* synthetic */ com.shilapi.xcertplay.airplay.AudioFormat fromFormatBits$default(com.shilapi.xcertplay.airplay.AudioStreamCodec audioStreamCodec, long j, int i, java.lang.String str, int i2, java.lang.Object obj) {
        if ((i2 & 4) != 0) {
            str = "media";
        }
        return audioStreamCodec.fpFromShapeBits(j, i, str);
    }

    public final com.shilapi.xcertplay.airplay.AudioFormat fpFromShapeBits(long j, int i, java.lang.String str) {
        java.lang.Object next;
        com.shilapi.xcertplay.airplay.BufferedAacFormats.Entry entryFromBits;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "audioType");
        if (kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{102, 103}).contains(java.lang.Integer.valueOf(i)) && kotlin.jvm.internal.Intrinsics.areEqual(str, "media") && (entryFromBits = com.shilapi.xcertplay.airplay.BufferedAacFormats.INSTANCE.fromBits(j)) != null) {
            return com.shilapi.xcertplay.airplay.AudioFormat.copy$default(entryFromBits.format(), null, 0, 0, i, null, 0, 0, false, 247, null);
        }
        java.util.Iterator it = new kotlin.ranges.IntRange(49, 53).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (j != (1 << ((java.lang.Number) next).intValue()));
        java.lang.Integer num = (java.lang.Integer) next;
        if (num != null) {
            com.shilapi.xcertplay.airplay.AudioCodecKind audioCodecKindCodec = com.shilapi.xcertplay.airplay.DolbyAudioFormats.INSTANCE.codec(num.intValue());
            kotlin.jvm.internal.Intrinsics.checkNotNull(audioCodecKindCodec);
            java.lang.Integer numChannels = com.shilapi.xcertplay.airplay.DolbyAudioFormats.INSTANCE.channels(num.intValue());
            kotlin.jvm.internal.Intrinsics.checkNotNull(numChannels);
            return new com.shilapi.xcertplay.airplay.AudioFormat(audioCodecKindCodec, 48000, numChannels.intValue(), i, str, 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null);
        }
        boolean z = (12582912 & j) != 0;
        boolean z2 = (OPUS_MONO & j) != 0;
        kotlin.Pair<java.lang.Integer, java.lang.Integer> pair = PCM_FORMAT.get(java.lang.Long.valueOf(j));
        if (z2) {
            return new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.OPUS, 48000, 1, i, str, com.shilapi.xcertplay.airplay.MicrophoneConfig.INSTANCE.fpOpusClockFreq(j), 0, false, 192, null);
        }
        if (z) {
            return new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.AAC_LC, (AAC_LC_48K_STEREO & j) != 0 ? 48000 : 44100, 2, i, str, 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null);
        }
        if (pair != null) {
            return new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM, ((java.lang.Number) pair.getFirst()).intValue(), ((java.lang.Number) pair.getSecond()).intValue(), i, str, 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null);
        }
        return new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM, 44100, 2, i, str, 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null);
    }
}
