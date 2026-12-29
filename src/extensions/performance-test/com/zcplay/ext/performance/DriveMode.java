package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SoundDrivetrain.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/performance/DriveMode;", "", "lightShift", "", "hold", "shiftTime", "crackle", "<init>", "(Ljava/lang/String;IDDDD)V", "getLightShift", "()D", "getHold", "getShiftTime", "getCrackle", "NORMAL", "SPORT", "SPORT_PLUS", "Companion", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public enum DriveMode {
    NORMAL(2220.0d, 0.0d, 0.132d, 0.23d),
    SPORT(3140.0d, 0.36d, 0.095d, 0.62d),
    SPORT_PLUS(4200.0d, 0.68d, 0.072d, 1.0d);

    private final double crackle;
    private final double hold;
    private final double lightShift;
    private final double shiftTime;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<DriveMode> getEntries() {
        return $ENTRIES;
    }

    DriveMode(double d, double d2, double d3, double d4) {
        this.lightShift = d;
        this.hold = d2;
        this.shiftTime = d3;
        this.crackle = d4;
    }

    public final double getCrackle() {
        return this.crackle;
    }

    public final double getHold() {
        return this.hold;
    }

    public final double getLightShift() {
        return this.lightShift;
    }

    public final double getShiftTime() {
        return this.shiftTime;
    }

    /* JADX INFO: compiled from: SoundDrivetrain.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/ext/performance/DriveMode$Companion;", "", "<init>", "()V", "fromId", "Lcom/zcplay/ext/performance/DriveMode;", "index", "", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DriveMode fromId(int index) {
            DriveMode driveMode = (DriveMode) CollectionsKt.getOrNull(DriveMode.getEntries(), index);
            return driveMode == null ? DriveMode.SPORT : driveMode;
        }
    }
}
