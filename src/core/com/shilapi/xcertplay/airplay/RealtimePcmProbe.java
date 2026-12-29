package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: RealtimePcmProbe.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/airplay/RealtimePcmProbe;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stream", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream;", "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "<init>", "(Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream;Lcom/shilapi/xcertplay/airplay/AudioFormat;)V", "getFormat", "()Lcom/shilapi/xcertplay/airplay/AudioFormat;", "inspectRtp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rtp", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RealtimePcmProbe {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.airplay.RealtimePcmProbe.Companion INSTANCE = new com.shilapi.xcertplay.airplay.RealtimePcmProbe.Companion(null);
    private final com.shilapi.xcertplay.airplay.AudioFormat format;
    private final com.shilapi.xcertplay.airplay.MediaFormatProbeStream stream;

    public /* synthetic */ RealtimePcmProbe(com.shilapi.xcertplay.airplay.MediaFormatProbeStream mediaFormatProbeStream, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(mediaFormatProbeStream, audioFormat);
    }

    private RealtimePcmProbe(com.shilapi.xcertplay.airplay.MediaFormatProbeStream mediaFormatProbeStream, com.shilapi.xcertplay.airplay.AudioFormat audioFormat) {
        this.stream = mediaFormatProbeStream;
        this.format = audioFormat;
    }

    public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
        return this.format;
    }

    public final byte[] fpOpInspectRtp(byte[] bArr) throws java.io.IOException {
        byte[] bArrPlus;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "rtp");
        if (bArr.length <= 12 || (bArr[0] & 255) != 128) {
            throw new java.io.IOException("Realtime LPCM probe requires a fixed RTP header and a payload");
        }
        byte[] bArrCopyOfRange = kotlin.collections.ArraysKt.copyOfRange(bArr, 12, bArr.length);
        com.shilapi.xcertplay.airplay.MediaFormatProbeStream mediaFormatProbeStream = this.stream;
        com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded decodedInspect$default = com.shilapi.xcertplay.airplay.MediaFormatProbeStream.inspect$default(mediaFormatProbeStream, mediaFormatProbeStream.getSelectedIndex(), bArrCopyOfRange, "UDP_RTP", null, null, 24, null);
        if (decodedInspect$default == null) {
            throw new java.io.IOException("Realtime LPCM probe payload is not playable");
        }
        byte[] bArrFpFetchReorderedPcm = decodedInspect$default.fpFetchReorderedPcm();
        return (bArrFpFetchReorderedPcm == null || (bArrPlus = kotlin.collections.ArraysKt.plus(kotlin.collections.ArraysKt.copyOfRange(bArr, 0, 12), bArrFpFetchReorderedPcm)) == null) ? bArr : bArrPlus;
    }

    /* JADX INFO: compiled from: RealtimePcmProbe.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/airplay/RealtimePcmProbe$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "create", "Lcom/shilapi/xcertplay/airplay/RealtimePcmProbe;", "report", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbeReport;", "type", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stream", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.airplay.RealtimePcmProbe create(com.shilapi.xcertplay.airplay.MediaFormatProbeReport report, int type, java.util.Map<java.lang.String, ? extends java.lang.Object> stream) throws java.io.IOException {
            com.shilapi.xcertplay.airplay.MediaFormatProbe probe;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(stream, "stream");
            kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker = null;
            if (report == null || (probe = report.getProbe()) == null || !probe.getRealtime$shared() || type != report.getProbe().getStreamType() || !kotlin.jvm.internal.Intrinsics.areEqual(stream.get("audioType"), "media")) {
                return null;
            }
            com.shilapi.xcertplay.airplay.MediaFormatProbeStream upVar = report.setup(kotlin.collections.MapsKt.plus(stream, kotlin.TuplesKt.to("type", java.lang.Integer.valueOf(type))));
            com.shilapi.xcertplay.airplay.AudioFormat known = upVar.getKnown();
            if (known != null) {
                com.shilapi.xcertplay.airplay.AudioFormat audioFormat = known.getCodec() == com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM ? known : null;
                if (audioFormat != null) {
                    return new com.shilapi.xcertplay.airplay.RealtimePcmProbe(upVar, com.shilapi.xcertplay.airplay.AudioFormat.copy$default(audioFormat, null, 0, 0, type, null, 0, 0, false, 247, null), defaultConstructorMarker);
                }
            }
            throw new java.io.IOException("Realtime LPCM probe selected an unsupported codec");
        }
    }
}
