package com.shilapi.xcertplay.transport;

/* JADX INFO: compiled from: VehicleSpeedNmea.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\f\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/shilapi/xcertplay/transport/VehicleGear;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "letter", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;IC)V", "getLetter", "()C", "PARK", "REVERSE", "NEUTRAL", "DRIVE", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum VehicleGear {
    PARK('P'),
    REVERSE('R'),
    NEUTRAL('N'),
    DRIVE('D');

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
    private final char letter;

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.transport.VehicleGear> getEntries() {
        return $ENTRIES;
    }

    VehicleGear(char c) {
        this.letter = c;
    }

    public final char getLetter() {
        return this.letter;
    }
}
