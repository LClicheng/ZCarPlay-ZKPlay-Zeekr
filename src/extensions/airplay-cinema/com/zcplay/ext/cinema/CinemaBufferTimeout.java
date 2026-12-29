package com.zcplay.ext.cinema;

import kotlin.Metadata;

/* JADX INFO: compiled from: CinemaChannelHealth.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\bR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaBufferTimeout;", "", "<init>", "()V", "startedAt", "", "Ljava/lang/Long;", "expired", "", "now", "bufferingWithPlayIntent", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaBufferTimeout {
    private Long startedAt;

    public final boolean expired(long now, boolean bufferingWithPlayIntent) {
        long jLongValue;
        if (!bufferingWithPlayIntent) {
            this.startedAt = null;
            return false;
        }
        Long l = this.startedAt;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            this.startedAt = Long.valueOf(now);
            jLongValue = now;
        }
        return now - jLongValue >= 15000;
    }
}
