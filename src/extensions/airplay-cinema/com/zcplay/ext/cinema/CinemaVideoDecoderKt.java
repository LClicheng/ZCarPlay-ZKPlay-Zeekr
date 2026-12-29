package com.zcplay.ext.cinema;

import kotlin.Metadata;

/* JADX INFO: compiled from: CinemaVideoDecoder.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¨\u0006\u0004"}, d2 = {"cinemaVideoMaxInputSize", "", "width", "height", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CinemaVideoDecoderKt {
    public static final int fpTheaterVisualMaxInDim(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return 4194304;
        }
        long j = ((long) i) * ((long) i2);
        if (j <= 921600) {
            return CinemaPlaylistReader.MAX_BYTES;
        }
        return j <= 2073600 ? 4194304 : 8388608;
    }
}
