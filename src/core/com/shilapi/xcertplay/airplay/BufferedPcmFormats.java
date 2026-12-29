package com.shilapi.xcertplay.airplay;

/* JADX INFO: compiled from: BufferedPcmFormats.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nJ\u001d\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0002\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/shilapi/xcertplay/airplay/BufferedPcmFormats;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "INDEX", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "BITS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "BYTES_PER_FRAME", "format", "Lcom/shilapi/xcertplay/airplay/AudioFormat;", "matches", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", "bits", "(Ljava/lang/Integer;J)Z", "samples", "bytes", "declared", "(ILjava/lang/Integer;)I", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BufferedPcmFormats {
    public static final long BITS = 32768;
    public static final int BYTES_PER_FRAME = 4;
    public static final int INDEX = 15;
    public static final com.shilapi.xcertplay.airplay.BufferedPcmFormats INSTANCE = new com.shilapi.xcertplay.airplay.BufferedPcmFormats();

    private BufferedPcmFormats() {
    }

    public final com.shilapi.xcertplay.airplay.AudioFormat format() {
        return new com.shilapi.xcertplay.airplay.AudioFormat(com.shilapi.xcertplay.airplay.AudioCodecKind.LPCM, 48000, 2, 103, "media", 0, 0, false, com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP, null);
    }

    public final boolean matches(java.lang.Integer index, long bits) {
        if (index != null) {
            return index.intValue() == 15;
        }
        return bits == BITS;
    }

    public static /* synthetic */ int samples$default(com.shilapi.xcertplay.airplay.BufferedPcmFormats bufferedPcmFormats, int i, java.lang.Integer num, int i2, java.lang.Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        return bufferedPcmFormats.samples(i, num);
    }

    public final int samples(int bytes, java.lang.Integer declared) throws java.io.IOException {
        if (4 > bytes || bytes >= 32769 || bytes % 4 != 0) {
            throw new java.io.IOException("Buffered PCM payload is not bounded S16 stereo");
        }
        int i = bytes / 4;
        if (declared == null || declared.intValue() == i) {
            return i;
        }
        throw new java.io.IOException("Buffered PCM sample count mismatch");
    }
}
