package com.zcplay.plugin.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/zcplay/plugin/sdk/SurroundLevelsSpec;", "", "surround", "", "width", "bass", "centerDb", "height", "gainDb", "<init>", "(IIIIII)V", "getSurround", "()I", "getWidth", "getBass", "getCenterDb", "getHeight", "getGainDb", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SurroundLevelsSpec {
    private final int bass;
    private final int centerDb;
    private final int gainDb;
    private final int height;
    private final int surround;
    private final int width;

    public SurroundLevelsSpec() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ SurroundLevelsSpec copy$default(SurroundLevelsSpec surroundLevelsSpec, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = surroundLevelsSpec.surround;
        }
        if ((i7 & 2) != 0) {
            i2 = surroundLevelsSpec.width;
        }
        if ((i7 & 4) != 0) {
            i3 = surroundLevelsSpec.bass;
        }
        if ((i7 & 8) != 0) {
            i4 = surroundLevelsSpec.centerDb;
        }
        if ((i7 & 16) != 0) {
            i5 = surroundLevelsSpec.height;
        }
        if ((i7 & 32) != 0) {
            i6 = surroundLevelsSpec.gainDb;
        }
        int i8 = i5;
        int i9 = i6;
        return surroundLevelsSpec.copy(i, i2, i3, i4, i8, i9);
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

    public final SurroundLevelsSpec copy(int surround, int width, int bass, int centerDb, int height, int gainDb) {
        return new SurroundLevelsSpec(surround, width, bass, centerDb, height, gainDb);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurroundLevelsSpec)) {
            return false;
        }
        SurroundLevelsSpec surroundLevelsSpec = (SurroundLevelsSpec) other;
        return this.surround == surroundLevelsSpec.surround && this.width == surroundLevelsSpec.width && this.bass == surroundLevelsSpec.bass && this.centerDb == surroundLevelsSpec.centerDb && this.height == surroundLevelsSpec.height && this.gainDb == surroundLevelsSpec.gainDb;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.surround) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.bass)) * 31) + Integer.hashCode(this.centerDb)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.gainDb);
    }

    public String toString() {
        return "SurroundLevelsSpec(surround=" + this.surround + ", width=" + this.width + ", bass=" + this.bass + ", centerDb=" + this.centerDb + ", height=" + this.height + ", gainDb=" + this.gainDb + ")";
    }

    public SurroundLevelsSpec(int i, int i2, int i3, int i4, int i5, int i6) {
        this.surround = i;
        this.width = i2;
        this.bass = i3;
        this.centerDb = i4;
        this.height = i5;
        this.gainDb = i6;
    }

    public /* synthetic */ SurroundLevelsSpec(int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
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
}
