package com.shilapi.xcertplay;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: WheelKeyService.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u000eR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/shilapi/xcertplay/WheelSiriKey;", "", "<init>", "()V", "lastPressMillis", "", "Ljava/lang/Long;", "opens", "", "eventTimeMillis", "onDoublePress", "Lcom/shilapi/xcertplay/WheelSiriKey$DoublePressAction;", "maximumGapMillis", "reset", "", "DoublePressAction", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WheelSiriKey {
    public static final long MAX_SECOND_PRESS_MILLIS = 1500;
    public static final long MIN_DOUBLE_PRESS_GAP_MILLIS = 180;
    public static final long REPEAT_GAP_MILLIS = 400;
    private Long lastPressMillis;

    /* JADX INFO: compiled from: WheelKeyService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/WheelSiriKey$DoublePressAction;", "", "<init>", "(Ljava/lang/String;I)V", "FIRST", "REPEAT", "CONFIRMED", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum DoublePressAction {
        FIRST,
        REPEAT,
        CONFIRMED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<DoublePressAction> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean opens(long eventTimeMillis) {
        Long l = this.lastPressMillis;
        this.lastPressMillis = Long.valueOf(eventTimeMillis);
        return l == null || eventTimeMillis - l.longValue() >= 400;
    }

    public final DoublePressAction onDoublePress(long eventTimeMillis, long maximumGapMillis) {
        if (maximumGapMillis < 180) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        Long l = this.lastPressMillis;
        Long lValueOf = l != null ? Long.valueOf(eventTimeMillis - l.longValue()) : null;
        if (lValueOf == null || lValueOf.longValue() <= 0 || lValueOf.longValue() > maximumGapMillis) {
            this.lastPressMillis = Long.valueOf(eventTimeMillis);
            return DoublePressAction.FIRST;
        }
        if (lValueOf.longValue() < 180) {
            this.lastPressMillis = Long.valueOf(eventTimeMillis);
            return DoublePressAction.REPEAT;
        }
        this.lastPressMillis = null;
        return DoublePressAction.CONFIRMED;
    }

    public final void reset() {
        this.lastPressMillis = null;
    }
}
