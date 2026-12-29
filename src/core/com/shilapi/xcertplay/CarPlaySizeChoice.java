package com.shilapi.xcertplay;

/* JADX INFO: compiled from: LocalizedOptions.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/CarPlaySizeChoice;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "label", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "widthMillimeters", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "custom", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;IZ)V", "getLabel", "()Ljava/lang/String;", "getWidthMillimeters", "()I", "getCustom", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlaySizeChoice {
    private final boolean custom;
    private final java.lang.String label;
    private final int widthMillimeters;

    public static /* synthetic */ com.shilapi.xcertplay.CarPlaySizeChoice copy$default(com.shilapi.xcertplay.CarPlaySizeChoice carPlaySizeChoice, java.lang.String str, int i, boolean z, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            str = carPlaySizeChoice.label;
        }
        if ((i2 & 2) != 0) {
            i = carPlaySizeChoice.widthMillimeters;
        }
        if ((i2 & 4) != 0) {
            z = carPlaySizeChoice.custom;
        }
        return carPlaySizeChoice.copy(str, i, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidthMillimeters() {
        return this.widthMillimeters;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getCustom() {
        return this.custom;
    }

    public final com.shilapi.xcertplay.CarPlaySizeChoice copy(java.lang.String label, int widthMillimeters, boolean custom) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(label, "label");
        return new com.shilapi.xcertplay.CarPlaySizeChoice(label, widthMillimeters, custom);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.CarPlaySizeChoice)) {
            return false;
        }
        com.shilapi.xcertplay.CarPlaySizeChoice carPlaySizeChoice = (com.shilapi.xcertplay.CarPlaySizeChoice) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.label, carPlaySizeChoice.label) && this.widthMillimeters == carPlaySizeChoice.widthMillimeters && this.custom == carPlaySizeChoice.custom;
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + java.lang.Integer.hashCode(this.widthMillimeters)) * 31) + java.lang.Boolean.hashCode(this.custom);
    }

    public java.lang.String toString() {
        return "CarPlaySizeChoice(label=" + this.label + ", widthMillimeters=" + this.widthMillimeters + ", custom=" + this.custom + ")";
    }

    public CarPlaySizeChoice(java.lang.String str, int i, boolean z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "label");
        this.label = str;
        this.widthMillimeters = i;
        this.custom = z;
    }

    public /* synthetic */ CarPlaySizeChoice(java.lang.String str, int i, boolean z, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i2 & 4) != 0 ? false : z);
    }

    public final boolean fpFetchCustom() {
        return this.custom;
    }

    public final int fpFetchSpanMillimeters() {
        return this.widthMillimeters;
    }

    public final java.lang.String getLabel() {
        return this.label;
    }
}
