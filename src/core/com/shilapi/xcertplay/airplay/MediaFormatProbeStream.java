package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: MediaFormatProbe.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u001c2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006 "}, d2 = {"Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "report", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbeReport;", "known", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "transport", "Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Transport;", "samples", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "selectedIndex", "<init>", "(Lcom/shilapi/xcertplay/airplay/MediaFormatProbeReport;Lcom/shilapi/xcertplay/airplay/AudioFormat;Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Transport;II)V", "getTransport", "()Lcom/shilapi/xcertplay/airplay/BufferedAudioSetup$Transport;", "getSamples", "()I", "getSelectedIndex", "declaredFormat", "getDeclaredFormat$shared", "()Lcom/shilapi/xcertplay/airplay/AudioFormat;", "schedulingFormat", "getSchedulingFormat", "inspect", "Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream$Decoded;", "index", "audio", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "cookie", "(I[BLjava/lang/String;Ljava/lang/Integer;[B)Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream$Decoded;", "Decoded", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MediaFormatProbeStream {
    private final com.shilapi.xcertplay.airplay.AudioFormat known;
    private final com.shilapi.xcertplay.airplay.MediaFormatProbeReport report;
    private final int samples;
    private final com.shilapi.xcertplay.airplay.AudioFormat schedulingFormat;
    private final int selectedIndex;
    private final com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport;

    public MediaFormatProbeStream(com.shilapi.xcertplay.airplay.MediaFormatProbeReport mediaFormatProbeReport, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport transport, int i, int i2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediaFormatProbeReport, "report");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transport, "transport");
        this.report = mediaFormatProbeReport;
        this.known = audioFormat;
        this.transport = transport;
        this.samples = i;
        this.selectedIndex = i2;
        this.schedulingFormat = new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.AAC_LC, 48000, 2, 103, "media", 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null);
    }

    /* JADX INFO: renamed from: fpFetchLink, reason: from getter */
    public final com.shilapi.xcertplay.airplay.BufferedAudioSetup.Transport getTransport() {
        return this.transport;
    }

    public final int getSamples() {
        return this.samples;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    /* JADX INFO: compiled from: MediaFormatProbe.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/shilapi/xcertplay/airplay/MediaFormatProbeStream$Decoded;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "samples", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "reorderedPcm", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Lcom/shilapi/xcertplay/airplay/AudioFormat;I[B)V", "getFormat", "()Lcom/shilapi/xcertplay/airplay/AudioFormat;", "getSamples", "()I", "getReorderedPcm", "()[B", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Decoded {
        private final com.shilapi.xcertplay.airplay.AudioFormat format;
        private final byte[] reorderedPcm;
        private final int samples;

        public static /* synthetic */ com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded copy$default(com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded decoded, com.shilapi.xcertplay.airplay.AudioFormat audioFormat, int i, byte[] bArr, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                audioFormat = decoded.format;
            }
            if ((i2 & 2) != 0) {
                i = decoded.samples;
            }
            if ((i2 & 4) != 0) {
                bArr = decoded.reorderedPcm;
            }
            return decoded.copy(audioFormat, i, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
            return this.format;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getSamples() {
            return this.samples;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getReorderedPcm() {
            return this.reorderedPcm;
        }

        public final com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded copy(com.shilapi.xcertplay.airplay.AudioFormat format, int samples, byte[] reorderedPcm) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(format, "format");
            return new com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded(format, samples, reorderedPcm);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded)) {
                return false;
            }
            com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded decoded = (com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded) other;
            return kotlin.jvm.internal.Intrinsics.areEqual(this.format, decoded.format) && this.samples == decoded.samples && kotlin.jvm.internal.Intrinsics.areEqual(this.reorderedPcm, decoded.reorderedPcm);
        }

        public int hashCode() {
            int iHashCode = ((this.format.hashCode() * 31) + java.lang.Integer.hashCode(this.samples)) * 31;
            byte[] bArr = this.reorderedPcm;
            return iHashCode + (bArr == null ? 0 : java.util.Arrays.hashCode(bArr));
        }

        public java.lang.String toString() {
            return "Decoded(format=" + this.format + ", samples=" + this.samples + ", reorderedPcm=" + java.util.Arrays.toString(this.reorderedPcm) + ")";
        }

        public Decoded(com.shilapi.xcertplay.airplay.AudioFormat audioFormat, int i, byte[] bArr) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audioFormat, "format");
            this.format = audioFormat;
            this.samples = i;
            this.reorderedPcm = bArr;
        }

        public /* synthetic */ Decoded(com.shilapi.xcertplay.airplay.AudioFormat audioFormat, int i, byte[] bArr, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(audioFormat, i, (i2 & 4) != 0 ? null : bArr);
        }

        public final byte[] fpFetchReorderedPcm() {
            return this.reorderedPcm;
        }

        public final com.shilapi.xcertplay.airplay.AudioFormat getFormat() {
            return this.format;
        }

        public final int getSamples() {
            return this.samples;
        }
    }

    /* JADX INFO: renamed from: getDeclaredFormat$shared, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AudioFormat getKnown() {
        return this.known;
    }

    /* JADX INFO: renamed from: fpFetchSchedulingShape, reason: from getter */
    public final com.shilapi.xcertplay.airplay.AudioFormat getSchedulingFormat() {
        return this.schedulingFormat;
    }

    public static /* synthetic */ com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded inspect$default(com.shilapi.xcertplay.airplay.MediaFormatProbeStream mediaFormatProbeStream, int i, byte[] bArr, java.lang.String str, java.lang.Integer num, byte[] bArr2, int i2, java.lang.Object obj) {
        if ((i2 & 8) != 0) {
            num = null;
        }
        if ((i2 & 16) != 0) {
            bArr2 = null;
        }
        return mediaFormatProbeStream.inspect(i, bArr, str, num, bArr2);
    }

    public final com.shilapi.xcertplay.airplay.MediaFormatProbeStream.Decoded inspect(int index, byte[] audio, java.lang.String transport, java.lang.Integer samples, byte[] cookie) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(audio, "audio");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(transport, "transport");
        return this.report.observe$shared(index, audio, this.known, transport, samples, cookie);
    }
}
