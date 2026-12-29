package com.shilapi.xcertplay;

/* JADX INFO: compiled from: WaitingScreenColors.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/WaitingScreenColors;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "background", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "text", "secondary", "<init>", "(III)V", "getBackground", "()I", "getText", "getSecondary", "component1", "component2", "component3", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WaitingScreenColors {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.WaitingScreenColors.Companion INSTANCE = new com.shilapi.xcertplay.WaitingScreenColors.Companion(null);
    private final int background;
    private final int secondary;
    private final int text;

    public static /* synthetic */ com.shilapi.xcertplay.WaitingScreenColors copy$default(com.shilapi.xcertplay.WaitingScreenColors waitingScreenColors, int i, int i2, int i3, int i4, java.lang.Object obj) {
        if ((i4 & 1) != 0) {
            i = waitingScreenColors.background;
        }
        if ((i4 & 2) != 0) {
            i2 = waitingScreenColors.text;
        }
        if ((i4 & 4) != 0) {
            i3 = waitingScreenColors.secondary;
        }
        return waitingScreenColors.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSecondary() {
        return this.secondary;
    }

    public final com.shilapi.xcertplay.WaitingScreenColors copy(int background, int text, int secondary) {
        return new com.shilapi.xcertplay.WaitingScreenColors(background, text, secondary);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.WaitingScreenColors)) {
            return false;
        }
        com.shilapi.xcertplay.WaitingScreenColors waitingScreenColors = (com.shilapi.xcertplay.WaitingScreenColors) other;
        return this.background == waitingScreenColors.background && this.text == waitingScreenColors.text && this.secondary == waitingScreenColors.secondary;
    }

    public int hashCode() {
        return (((java.lang.Integer.hashCode(this.background) * 31) + java.lang.Integer.hashCode(this.text)) * 31) + java.lang.Integer.hashCode(this.secondary);
    }

    public java.lang.String toString() {
        return "WaitingScreenColors(background=" + this.background + ", text=" + this.text + ", secondary=" + this.secondary + ")";
    }

    /* JADX INFO: compiled from: WaitingScreenColors.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/WaitingScreenColors$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "of", "Lcom/shilapi/xcertplay/WaitingScreenColors;", "night", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.WaitingScreenColors of(boolean night) {
            com.shilapi.xcertplay.DiPlayPalette diPlayPaletteOf = com.shilapi.xcertplay.DiPlayPalette.INSTANCE.of(night);
            return new com.shilapi.xcertplay.WaitingScreenColors(diPlayPaletteOf.getBackground(), diPlayPaletteOf.getPrimaryText(), diPlayPaletteOf.getSecondaryText());
        }
    }

    public WaitingScreenColors(int i, int i2, int i3) {
        this.background = i;
        this.text = i2;
        this.secondary = i3;
    }

    public final int fpFetchSub() {
        return this.secondary;
    }

    public final int getBackground() {
        return this.background;
    }

    public final int getText() {
        return this.text;
    }
}
