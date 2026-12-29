package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotCameraController.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotDisplayOption;", "", "displayId", "", "name", "", "width", "height", "<init>", "(ILjava/lang/String;II)V", "getDisplayId", "()I", "getName", "()Ljava/lang/String;", "getWidth", "getHeight", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BlindSpotDisplayOption {
    private final int displayId;
    private final int height;
    private final String name;
    private final int width;

    public static /* synthetic */ BlindSpotDisplayOption copy$default(BlindSpotDisplayOption blindSpotDisplayOption, int i, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = blindSpotDisplayOption.displayId;
        }
        if ((i4 & 2) != 0) {
            str = blindSpotDisplayOption.name;
        }
        if ((i4 & 4) != 0) {
            i2 = blindSpotDisplayOption.width;
        }
        if ((i4 & 8) != 0) {
            i3 = blindSpotDisplayOption.height;
        }
        return blindSpotDisplayOption.copy(i, str, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDisplayId() {
        return this.displayId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final BlindSpotDisplayOption copy(int displayId, String name, int width, int height) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new BlindSpotDisplayOption(displayId, name, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlindSpotDisplayOption)) {
            return false;
        }
        BlindSpotDisplayOption blindSpotDisplayOption = (BlindSpotDisplayOption) other;
        return this.displayId == blindSpotDisplayOption.displayId && Intrinsics.areEqual(this.name, blindSpotDisplayOption.name) && this.width == blindSpotDisplayOption.width && this.height == blindSpotDisplayOption.height;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.displayId) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height);
    }

    public String toString() {
        return "BlindSpotDisplayOption(displayId=" + this.displayId + ", name=" + this.name + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public BlindSpotDisplayOption(int i, String str, int i2, int i3) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.displayId = i;
        this.name = str;
        this.width = i2;
        this.height = i3;
    }

    public final int getDisplayId() {
        return this.displayId;
    }

    public final String getName() {
        return this.name;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }
}
