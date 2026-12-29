package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: Ch341I2cStreamEncoder.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/shilapi/xcertplay/transport/Ch341I2cSpeed;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "command", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "bitsPerSecond", "<init>", "(Ljava/lang/String;III)V", "getCommand$shared", "()I", "getBitsPerSecond$shared", "KHZ_20", "KHZ_100", "KHZ_400", "KHZ_750", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum Ch341I2cSpeed {
    KHZ_20(96, 20000),
    KHZ_100(97, 100000),
    KHZ_400(98, 400000),
    KHZ_750(99, 750000);

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
    private final int bitsPerSecond;
    private final int command;

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.transport.Ch341I2cSpeed> getEntries() {
        return $ENTRIES;
    }

    Ch341I2cSpeed(int i, int i2) {
        this.command = i;
        this.bitsPerSecond = i2;
    }

    /* JADX INFO: renamed from: getBitsPerSecond$shared, reason: from getter */
    public final int getBitsPerSecond() {
        return this.bitsPerSecond;
    }

    /* JADX INFO: renamed from: getCommand$shared, reason: from getter */
    public final int getCommand() {
        return this.command;
    }
}
