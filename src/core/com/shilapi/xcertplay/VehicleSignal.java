package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehiclePanelData.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/VehicleSignal;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "id", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "minimum", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "maximum", "<init>", "(Ljava/lang/String;IIFF)V", "getId", "()I", "getMinimum", "()F", "getMaximum", "SPEED", "BATTERY", "RANGE", "ODOMETER", "OUTSIDE_TEMP", "INSIDE_TEMP", "FRONT_LEFT", "FRONT_RIGHT", "REAR_LEFT", "REAR_RIGHT", "staleAfterMillis", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getStaleAfterMillis", "()J", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum VehicleSignal {
    SPEED(1048832, 0.0f, 100.0f),
    BATTERY(4210688, 0.0f, 100.0f),
    RANGE(1050624, 0.0f, 2500.0f),
    ODOMETER(1050368, 0.0f, 5000000.0f),
    OUTSIDE_TEMP(1051392, -60.0f, 100.0f),
    INSIDE_TEMP(1051648, -60.0f, 100.0f),
    FRONT_LEFT(5243136, 0.0f, 600.0f),
    FRONT_RIGHT(5243392, 0.0f, 600.0f),
    REAR_LEFT(5243648, 0.0f, 600.0f),
    REAR_RIGHT(5243904, 0.0f, 600.0f);

    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());
    private final int id;
    private final float maximum;
    private final float minimum;

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.VehicleSignal> getEntries() {
        return $ENTRIES;
    }

    VehicleSignal(int i, float f, float f2) {
        this.id = i;
        this.minimum = f;
        this.maximum = f2;
    }

    public final int getId() {
        return this.id;
    }

    public final float getMaximum() {
        return this.maximum;
    }

    public final float getMinimum() {
        return this.minimum;
    }

    public final long getStaleAfterMillis() {
        return this == SPEED ? 2000L : 15000L;
    }
}
