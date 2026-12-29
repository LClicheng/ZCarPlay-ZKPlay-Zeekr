package com.shilapi.xcertplay.media;

import com.zcplay.plugin.sdk.SurroundLevelsSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MusicSurroundPreset.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/media/MusicSurroundLevels;", "", "surround", "", "width", "bass", "centerDb", "height", "gainDb", "<init>", "(IIIIII)V", "getSurround", "()I", "getWidth", "getBass", "getCenterDb", "getHeight", "getGainDb", "toSdkSpec", "Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
public final /* data */ class MusicSurroundLevels {
    public static final int MAX_GAIN_DB = 6;
    public static final int MAX_PERCENT = 250;
    public static final int MAX_SURROUND_PERCENT = 300;
    public static final int MAX_WIDTH_PERCENT = 350;
    public static final int MIN_GAIN_DB = -12;
    public static final int MIN_PERCENT = 0;
    private final int bass;
    private final int centerDb;
    private final int gainDb;
    private final int height;
    private final int surround;
    private final int width;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MusicSurroundLevels STANDARD = new MusicSurroundLevels(0, 0, 0, 0, 0, 0, 63, null);

    public MusicSurroundLevels() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ MusicSurroundLevels copy$default(MusicSurroundLevels musicSurroundLevels, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = musicSurroundLevels.surround;
        }
        if ((i7 & 2) != 0) {
            i2 = musicSurroundLevels.width;
        }
        if ((i7 & 4) != 0) {
            i3 = musicSurroundLevels.bass;
        }
        if ((i7 & 8) != 0) {
            i4 = musicSurroundLevels.centerDb;
        }
        if ((i7 & 16) != 0) {
            i5 = musicSurroundLevels.height;
        }
        if ((i7 & 32) != 0) {
            i6 = musicSurroundLevels.gainDb;
        }
        int i8 = i5;
        int i9 = i6;
        return musicSurroundLevels.copy(i, i2, i3, i4, i8, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSurround() {
        return this.surround;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBass() {
        return this.bass;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCenterDb() {
        return this.centerDb;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getGainDb() {
        return this.gainDb;
    }

    public final MusicSurroundLevels copy(int surround, int width, int bass, int centerDb, int height, int gainDb) {
        return new MusicSurroundLevels(surround, width, bass, centerDb, height, gainDb);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusicSurroundLevels)) {
            return false;
        }
        MusicSurroundLevels musicSurroundLevels = (MusicSurroundLevels) other;
        return this.surround == musicSurroundLevels.surround && this.width == musicSurroundLevels.width && this.bass == musicSurroundLevels.bass && this.centerDb == musicSurroundLevels.centerDb && this.height == musicSurroundLevels.height && this.gainDb == musicSurroundLevels.gainDb;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.surround) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.bass)) * 31) + Integer.hashCode(this.centerDb)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.gainDb);
    }

    public String toString() {
        return "MusicSurroundLevels(surround=" + this.surround + ", width=" + this.width + ", bass=" + this.bass + ", centerDb=" + this.centerDb + ", height=" + this.height + ", gainDb=" + this.gainDb + ")";
    }

    public MusicSurroundLevels(int i, int i2, int i3, int i4, int i5, int i6) {
        this.surround = i;
        this.width = i2;
        this.bass = i3;
        this.centerDb = i4;
        this.height = i5;
        this.gainDb = i6;
        if (i < 0 || i >= 301) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i2 < 0 || i2 >= 351) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i3 < 0 || i3 >= 251 || i5 < 0 || i5 >= 251) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (-12 > i4 || i4 >= 7 || -12 > i6 || i6 >= 7) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ MusicSurroundLevels(int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 100 : i, (i7 & 2) != 0 ? 100 : i2, (i7 & 4) != 0 ? 100 : i3, (i7 & 8) != 0 ? 0 : i4, (i7 & 16) != 0 ? 100 : i5, (i7 & 32) != 0 ? 0 : i6);
    }

    public final int getSurround() {
        return this.surround;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getBass() {
        return this.bass;
    }

    public final int getCenterDb() {
        return this.centerDb;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getGainDb() {
        return this.gainDb;
    }

    public final SurroundLevelsSpec fpOpToSdkSpec() {
        return new SurroundLevelsSpec(this.surround, this.width, this.bass, this.centerDb, this.height, this.gainDb);
    }

    /* JADX INFO: compiled from: MusicSurroundPreset.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/shilapi/xcertplay/media/MusicSurroundLevels$Companion;", "", "<init>", "()V", "MIN_PERCENT", "", "MAX_PERCENT", "MAX_SURROUND_PERCENT", "MAX_WIDTH_PERCENT", "MIN_GAIN_DB", "MAX_GAIN_DB", "STANDARD", "Lcom/shilapi/xcertplay/media/MusicSurroundLevels;", "getSTANDARD", "()Lcom/shilapi/xcertplay/media/MusicSurroundLevels;", "shared"}, k = 1, mv = {2, 2, 0}, xi = AudioRenderer.NAVIGATION_AUDIBLE_PEAK_MIN)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MusicSurroundLevels getSTANDARD() {
            return MusicSurroundLevels.STANDARD;
        }
    }
}
