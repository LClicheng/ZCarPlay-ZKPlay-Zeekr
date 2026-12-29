package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayViewAreas.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 12\u00020\u0001:\u0004./01B-\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\bJ\u001f\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001aJ'\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u001cJ/\u0010\u001d\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u0012¢\u0006\u0002\u0010!J!\u0010\"\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010#\u001a\u00020\b¢\u0006\u0002\u0010$J\u0017\u0010%\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u001b\u001a\u00020\u0012¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\bJ\u000e\u0010(\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\bJ\u0010\u0010)\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\bJ\u0015\u0010*\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0019\u001a\u00020\b¢\u0006\u0002\u0010+J\u000e\u0010,\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u00062"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayViewAreas;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "areas", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lcom/shilapi/xcertplay/airplay/AirPlayViewArea;", "slots", "Lcom/shilapi/xcertplay/CarPlayViewAreas$Slot;", "initial", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "getAreas", "()Ljava/util/List;", "value", "current", "getCurrent", "()I", "turnsWithScreen", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getTurnsWithScreen", "()Z", "kindOf", "Lcom/shilapi/xcertplay/CarPlayViewAreas$Kind;", "index", "kind", "dockEdge", "(Lcom/shilapi/xcertplay/CarPlayViewAreas$Kind;Ljava/lang/Integer;)Ljava/lang/Integer;", "portrait", "(Lcom/shilapi/xcertplay/CarPlayViewAreas$Kind;ZLjava/lang/Integer;)Ljava/lang/Integer;", "indexFor", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "splitScreen", "(IIZZ)Ljava/lang/Integer;", "sidePanel", "sixths", "(ZI)Ljava/lang/Integer;", "fusionSidePanel", "(Z)Ljava/lang/Integer;", "isFusionPanel", "layoutArea", "panelRect", "withDock", "(I)Ljava/lang/Integer;", "use", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Kind", "Screen", "Slot", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayViewAreas {
    public static final int DEFAULT_SIDE_PANEL_SIXTHS = 4;
    private static final double MAX_ASPECT_MISMATCH = 1.25d;
    private static final int MIN_LOGICAL_HEIGHT_PT = 240;
    private static final int MIN_LOGICAL_WIDTH_PT = 400;
    private static final double SCALE_2X_MIN_DPI = 136.0d;
    private static final double SCALE_3X_MIN_DPI = 205.0d;
    private final java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> areas;
    private volatile int current;
    private final java.util.List<com.shilapi.xcertplay.CarPlayViewAreas.Slot> slots;
    private final boolean turnsWithScreen;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.CarPlayViewAreas.Companion INSTANCE = new com.shilapi.xcertplay.CarPlayViewAreas.Companion(null);
    private static final java.util.List<java.lang.Integer> SIDE_PANEL_SIXTHS = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{4, 3, 2});

    /* JADX INFO: compiled from: CarPlayViewAreas.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayViewAreas$Kind;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;I)V", "FULL_SCREEN", "SPLIT_SCREEN", "SIDE_PANEL", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Kind {
        FULL_SCREEN,
        SPLIT_SCREEN,
        SIDE_PANEL;

        private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

        public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.CarPlayViewAreas.Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ CarPlayViewAreas(java.util.List list, java.util.List list2, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, i);
    }

    private CarPlayViewAreas(java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> list, java.util.List<com.shilapi.xcertplay.CarPlayViewAreas.Slot> list2, int i) {
        boolean z;
        this.areas = list;
        this.slots = list2;
        this.current = i;
        java.util.List<com.shilapi.xcertplay.CarPlayViewAreas.Slot> list3 = list2;
        if ((list3 instanceof java.util.Collection) && list3.isEmpty()) {
            z = false;
        } else {
            java.util.Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((com.shilapi.xcertplay.CarPlayViewAreas.Slot) it.next()).fpFetchPortrait()) {
                    java.util.List<com.shilapi.xcertplay.CarPlayViewAreas.Slot> list4 = this.slots;
                    if (!(list4 instanceof java.util.Collection) || !list4.isEmpty()) {
                        java.util.Iterator<T> it2 = list4.iterator();
                        while (it2.hasNext()) {
                            if (!((com.shilapi.xcertplay.CarPlayViewAreas.Slot) it2.next()).fpFetchPortrait()) {
                                z = true;
                            }
                        }
                        break;
                    }
                }
            }
            z = false;
        }
        this.turnsWithScreen = z;
    }

    public final java.util.List<com.shilapi.xcertplay.airplay.AirPlayViewArea> fpFetchAreas() {
        return this.areas;
    }

    /* JADX INFO: compiled from: CarPlayViewAreas.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayViewAreas$Screen;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "portrait", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(IIZ)V", "getWidth", "()I", "getHeight", "getPortrait", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Screen {
        private final int height;
        private final boolean portrait;
        private final int width;

        public static /* synthetic */ com.shilapi.xcertplay.CarPlayViewAreas.Screen copy$default(com.shilapi.xcertplay.CarPlayViewAreas.Screen screen, int i, int i2, boolean z, int i3, java.lang.Object obj) {
            if ((i3 & 1) != 0) {
                i = screen.width;
            }
            if ((i3 & 2) != 0) {
                i2 = screen.height;
            }
            if ((i3 & 4) != 0) {
                z = screen.portrait;
            }
            return screen.copy(i, i2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getPortrait() {
            return this.portrait;
        }

        public final com.shilapi.xcertplay.CarPlayViewAreas.Screen copy(int width, int height, boolean portrait) {
            return new com.shilapi.xcertplay.CarPlayViewAreas.Screen(width, height, portrait);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.CarPlayViewAreas.Screen)) {
                return false;
            }
            com.shilapi.xcertplay.CarPlayViewAreas.Screen screen = (com.shilapi.xcertplay.CarPlayViewAreas.Screen) other;
            return this.width == screen.width && this.height == screen.height && this.portrait == screen.portrait;
        }

        public int hashCode() {
            return (((java.lang.Integer.hashCode(this.width) * 31) + java.lang.Integer.hashCode(this.height)) * 31) + java.lang.Boolean.hashCode(this.portrait);
        }

        public java.lang.String toString() {
            return "Screen(width=" + this.width + ", height=" + this.height + ", portrait=" + this.portrait + ")";
        }

        public Screen(int i, int i2, boolean z) {
            this.width = i;
            this.height = i2;
            this.portrait = z;
        }

        public final boolean fpFetchPortrait() {
            return this.portrait;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: CarPlayViewAreas.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayViewAreas$Slot;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "kind", "Lcom/shilapi/xcertplay/CarPlayViewAreas$Kind;", "portrait", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sixths", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fusion", "<init>", "(Lcom/shilapi/xcertplay/CarPlayViewAreas$Kind;ZIZ)V", "getKind", "()Lcom/shilapi/xcertplay/CarPlayViewAreas$Kind;", "getPortrait", "()Z", "getSixths", "()I", "getFusion", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final /* data */ class Slot {
        private final boolean fusion;
        private final com.shilapi.xcertplay.CarPlayViewAreas.Kind kind;
        private final boolean portrait;
        private final int sixths;

        public static /* synthetic */ com.shilapi.xcertplay.CarPlayViewAreas.Slot copy$default(com.shilapi.xcertplay.CarPlayViewAreas.Slot slot, com.shilapi.xcertplay.CarPlayViewAreas.Kind kind, boolean z, int i, boolean z2, int i2, java.lang.Object obj) {
            if ((i2 & 1) != 0) {
                kind = slot.kind;
            }
            if ((i2 & 2) != 0) {
                z = slot.portrait;
            }
            if ((i2 & 4) != 0) {
                i = slot.sixths;
            }
            if ((i2 & 8) != 0) {
                z2 = slot.fusion;
            }
            return slot.copy(kind, z, i, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.shilapi.xcertplay.CarPlayViewAreas.Kind getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPortrait() {
            return this.portrait;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSixths() {
            return this.sixths;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getFusion() {
            return this.fusion;
        }

        public final com.shilapi.xcertplay.CarPlayViewAreas.Slot copy(com.shilapi.xcertplay.CarPlayViewAreas.Kind kind, boolean portrait, int sixths, boolean fusion) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(kind, "kind");
            return new com.shilapi.xcertplay.CarPlayViewAreas.Slot(kind, portrait, sixths, fusion);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.CarPlayViewAreas.Slot)) {
                return false;
            }
            com.shilapi.xcertplay.CarPlayViewAreas.Slot slot = (com.shilapi.xcertplay.CarPlayViewAreas.Slot) other;
            return this.kind == slot.kind && this.portrait == slot.portrait && this.sixths == slot.sixths && this.fusion == slot.fusion;
        }

        public int hashCode() {
            return (((((this.kind.hashCode() * 31) + java.lang.Boolean.hashCode(this.portrait)) * 31) + java.lang.Integer.hashCode(this.sixths)) * 31) + java.lang.Boolean.hashCode(this.fusion);
        }

        public java.lang.String toString() {
            return "Slot(kind=" + this.kind + ", portrait=" + this.portrait + ", sixths=" + this.sixths + ", fusion=" + this.fusion + ")";
        }

        public Slot(com.shilapi.xcertplay.CarPlayViewAreas.Kind kind, boolean z, int i, boolean z2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(kind, "kind");
            this.kind = kind;
            this.portrait = z;
            this.sixths = i;
            this.fusion = z2;
        }

        public /* synthetic */ Slot(com.shilapi.xcertplay.CarPlayViewAreas.Kind kind, boolean z, int i, boolean z2, int i2, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this(kind, z, (i2 & 4) != 0 ? 6 : i, (i2 & 8) != 0 ? false : z2);
        }

        public final boolean fpFetchFusion() {
            return this.fusion;
        }

        public final boolean fpFetchPortrait() {
            return this.portrait;
        }

        public final int fpFetchSixths() {
            return this.sixths;
        }

        public final com.shilapi.xcertplay.CarPlayViewAreas.Kind getKind() {
            return this.kind;
        }
    }

    public final int getCurrent() {
        return this.current;
    }

    /* JADX INFO: renamed from: fpFetchTurnsWithSurface, reason: from getter */
    public final boolean getTurnsWithScreen() {
        return this.turnsWithScreen;
    }

    public final com.shilapi.xcertplay.CarPlayViewAreas.Kind fpOpKindOf(int i) {
        return this.slots.get(i).getKind();
    }

    public final java.lang.Integer index(com.shilapi.xcertplay.CarPlayViewAreas.Kind kind, java.lang.Integer dockEdge) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(kind, "kind");
        return index(kind, this.slots.get(this.current).fpFetchPortrait(), dockEdge);
    }

    public final java.lang.Integer index(com.shilapi.xcertplay.CarPlayViewAreas.Kind kind, boolean portrait, java.lang.Integer dockEdge) {
        java.lang.Object next;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(kind, "kind");
        java.util.Iterator it = kotlin.collections.CollectionsKt.getIndices(this.areas).iterator();
        while (it.hasNext()) {
            next = it.next();
            int iIntValue = ((java.lang.Number) next).intValue();
            if (this.slots.get(iIntValue).getKind() == kind && this.slots.get(iIntValue).fpFetchPortrait() == portrait && kotlin.jvm.internal.Intrinsics.areEqual(this.areas.get(iIntValue).fpFetchTrayEdge(), dockEdge)) {
                return (java.lang.Integer) next;
            }
        }
        next = null;
        return (java.lang.Integer) next;
    }

    public static /* synthetic */ java.lang.Integer indexFor$default(com.shilapi.xcertplay.CarPlayViewAreas carPlayViewAreas, int i, int i2, boolean z, boolean z2, int i3, java.lang.Object obj) {
        if ((i3 & 8) != 0) {
            z2 = carPlayViewAreas.slots.get(carPlayViewAreas.current).fpFetchPortrait();
        }
        return carPlayViewAreas.indexFor(i, i2, z, z2);
    }

    public final java.lang.Integer indexFor(int width, int height, boolean splitScreen, boolean portrait) {
        java.lang.Object obj;
        java.lang.Integer numFpFetchTrayEdge = this.areas.get(this.current).fpFetchTrayEdge();
        java.lang.Iterable indices = kotlin.collections.CollectionsKt.getIndices(this.areas);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (java.lang.Object obj2 : indices) {
            int iIntValue = ((java.lang.Number) obj2).intValue();
            if (this.slots.get(iIntValue).getKind() == com.shilapi.xcertplay.CarPlayViewAreas.Kind.SPLIT_SCREEN && this.slots.get(iIntValue).fpFetchPortrait() == portrait && kotlin.jvm.internal.Intrinsics.areEqual(this.areas.get(iIntValue).fpFetchTrayEdge(), numFpFetchTrayEdge)) {
                arrayList.add(obj2);
            }
        }
        java.util.Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            java.lang.Object next = it.next();
            if (it.hasNext()) {
                double dFpOpShapeDistance = INSTANCE.fpOpShapeDistance(this.areas.get(((java.lang.Number) next).intValue()), width, height);
                do {
                    java.lang.Object next2 = it.next();
                    double dFpOpShapeDistance2 = INSTANCE.fpOpShapeDistance(this.areas.get(((java.lang.Number) next2).intValue()), width, height);
                    if (java.lang.Double.compare(dFpOpShapeDistance, dFpOpShapeDistance2) > 0) {
                        next = next2;
                        dFpOpShapeDistance = dFpOpShapeDistance2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        java.lang.Integer num = (java.lang.Integer) obj;
        return (splitScreen && num != null && INSTANCE.fpShutShape(this.areas.get(num.intValue()), width, height)) ? num : index(com.shilapi.xcertplay.CarPlayViewAreas.Kind.FULL_SCREEN, portrait, numFpFetchTrayEdge);
    }

    public static /* synthetic */ java.lang.Integer sidePanel$default(com.shilapi.xcertplay.CarPlayViewAreas carPlayViewAreas, boolean z, int i, int i2, java.lang.Object obj) {
        if ((i2 & 1) != 0) {
            z = carPlayViewAreas.slots.get(carPlayViewAreas.current).fpFetchPortrait();
        }
        if ((i2 & 2) != 0) {
            i = 4;
        }
        return carPlayViewAreas.fpOpSidePanel(z, i);
    }

    public final java.lang.Integer fpOpSidePanel(boolean z, int i) {
        java.lang.Object next;
        java.lang.Integer numFpFetchTrayEdge = this.areas.get(this.current).fpFetchTrayEdge();
        java.util.Iterator it = kotlin.collections.CollectionsKt.getIndices(this.areas).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int iIntValue = ((java.lang.Number) next).intValue();
            if (this.slots.get(iIntValue).getKind() == com.shilapi.xcertplay.CarPlayViewAreas.Kind.SIDE_PANEL && this.slots.get(iIntValue).fpFetchPortrait() == z && kotlin.jvm.internal.Intrinsics.areEqual(this.areas.get(iIntValue).fpFetchTrayEdge(), numFpFetchTrayEdge) && this.slots.get(iIntValue).fpFetchSixths() == i) {
                break;
            }
        }
        java.lang.Integer num = (java.lang.Integer) next;
        return num == null ? index(com.shilapi.xcertplay.CarPlayViewAreas.Kind.SIDE_PANEL, z, numFpFetchTrayEdge) : num;
    }

    public static /* synthetic */ java.lang.Integer fusionSidePanel$default(com.shilapi.xcertplay.CarPlayViewAreas carPlayViewAreas, boolean z, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            z = carPlayViewAreas.slots.get(carPlayViewAreas.current).fpFetchPortrait();
        }
        return carPlayViewAreas.fpOpFusionSidePanel(z);
    }

    public final java.lang.Integer fpOpFusionSidePanel(boolean z) {
        java.lang.Object next;
        java.util.Iterator it = kotlin.collections.CollectionsKt.getIndices(this.areas).iterator();
        while (it.hasNext()) {
            next = it.next();
            int iIntValue = ((java.lang.Number) next).intValue();
            if (this.slots.get(iIntValue).fpFetchFusion() && this.slots.get(iIntValue).fpFetchPortrait() == z && kotlin.jvm.internal.Intrinsics.areEqual(this.areas.get(iIntValue).fpFetchTrayEdge(), this.areas.get(this.current).fpFetchTrayEdge())) {
                return (java.lang.Integer) next;
            }
        }
        next = null;
        return (java.lang.Integer) next;
    }

    public final boolean fpVerifyFusionPanel(int i) {
        return this.slots.get(i).fpFetchFusion();
    }

    public final com.shilapi.xcertplay.airplay.AirPlayViewArea fpGridArea(int i) {
        if (this.slots.get(i).getKind() == com.shilapi.xcertplay.CarPlayViewAreas.Kind.SIDE_PANEL) {
            java.lang.Integer numIndex = index(com.shilapi.xcertplay.CarPlayViewAreas.Kind.FULL_SCREEN, this.slots.get(i).fpFetchPortrait(), this.areas.get(i).fpFetchTrayEdge());
            if (numIndex != null) {
                com.shilapi.xcertplay.airplay.AirPlayViewArea airPlayViewArea = this.areas.get(numIndex.intValue());
                if (airPlayViewArea != null) {
                    return airPlayViewArea;
                }
            }
            return this.areas.get(i);
        }
        return this.areas.get(i);
    }

    public final com.shilapi.xcertplay.airplay.AirPlayViewArea fpOpPanelRect(int i) {
        if (this.slots.get(i).getKind() != com.shilapi.xcertplay.CarPlayViewAreas.Kind.SIDE_PANEL) {
            return null;
        }
        com.shilapi.xcertplay.airplay.AirPlayViewArea airPlayViewArea = this.areas.get(i);
        com.shilapi.xcertplay.airplay.AirPlayViewArea airPlayViewAreaFpGridArea = fpGridArea(i);
        if (airPlayViewArea.getHeight() < airPlayViewAreaFpGridArea.getHeight()) {
            return new com.shilapi.xcertplay.airplay.AirPlayViewArea(airPlayViewAreaFpGridArea.getWidth(), airPlayViewAreaFpGridArea.getHeight() - airPlayViewArea.getHeight(), airPlayViewAreaFpGridArea.fpFetchOriginX(), airPlayViewArea.fpFetchOriginY() + airPlayViewArea.getHeight(), null, 16, null);
        }
        if (airPlayViewArea.fpFetchOriginX() > airPlayViewAreaFpGridArea.fpFetchOriginX()) {
            return new com.shilapi.xcertplay.airplay.AirPlayViewArea(airPlayViewArea.fpFetchOriginX() - airPlayViewAreaFpGridArea.fpFetchOriginX(), airPlayViewAreaFpGridArea.getHeight(), airPlayViewAreaFpGridArea.fpFetchOriginX(), airPlayViewAreaFpGridArea.fpFetchOriginY(), null, 16, null);
        }
        return new com.shilapi.xcertplay.airplay.AirPlayViewArea(((airPlayViewAreaFpGridArea.fpFetchOriginX() + airPlayViewAreaFpGridArea.getWidth()) - airPlayViewArea.fpFetchOriginX()) - airPlayViewArea.getWidth(), airPlayViewAreaFpGridArea.getHeight(), airPlayViewArea.fpFetchOriginX() + airPlayViewArea.getWidth(), airPlayViewAreaFpGridArea.fpFetchOriginY(), null, 16, null);
    }

    public final java.lang.Integer fpWithTray(int i) {
        return index(fpOpKindOf(this.current), java.lang.Integer.valueOf(i));
    }

    public final void use(int index) {
        this.current = kotlin.ranges.RangesKt.coerceIn(index, 0, kotlin.collections.CollectionsKt.getLastIndex(this.areas));
    }

    /* JADX INFO: compiled from: CarPlayViewAreas.kt */
    @kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0010J;\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0005JJ\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020 2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010\u00122\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020$Jà\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00072\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00152\u0006\u0010\u001f\u001a\u00020 2/\u0010!\u001a+\u0012\u0013\u0012\u00110$¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010\u00120*2\u0006\u0010.\u001a\u00020$2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020$25\b\u0002\u0010/\u001a/\u0012\u0013\u0012\u00110$¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(-\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"0\u00120\u00150*2\u0018\b\u0002\u00100\u001a\u0012\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010\"\u0018\u00010*2\b\b\u0002\u00101\u001a\u00020\u00072\b\b\u0002\u00102\u001a\u00020\u0007J \u00103\u001a\u00020$2\u0006\u00104\u001a\u0002052\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J \u00106\u001a\u00020\u00052\u0006\u00104\u001a\u0002052\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayViewAreas$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "MAX_ASPECT_MISMATCH", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MIN_LOGICAL_WIDTH_PT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MIN_LOGICAL_HEIGHT_PT", "SCALE_2X_MIN_DPI", "SCALE_3X_MIN_DPI", "expectedScaleFactor", "canvasWidthPixels", "canvasHeightPixels", "widthPhysicalMm", "heightPhysicalMm", "(IILjava/lang/Integer;Ljava/lang/Integer;)I", "minSplitPixelsToPreserveScale", "Lkotlin/Pair;", "(IILjava/lang/Integer;Ljava/lang/Integer;)Lkotlin/Pair;", "SIDE_PANEL_SIXTHS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "getSIDE_PANEL_SIXTHS", "()Ljava/util/List;", "DEFAULT_SIDE_PANEL_SIXTHS", "nearestSidePanelSixths", "fraction", "build", "Lcom/shilapi/xcertplay/CarPlayViewAreas;", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "dock", "Lcom/shilapi/xcertplay/CarPlayDock;", "splitWindow", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "sidePanel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "rightHandDrive", "canvasWidth", "canvasHeight", "screens", "Lcom/shilapi/xcertplay/CarPlayViewAreas$Screen;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "portrait", "startPortrait", "additionalSplitWindows", "fusionPanelShare", "minSplitWidthPixels", "minSplitHeightPixels", "closeShape", "area", "Lcom/shilapi/xcertplay/airplay/AirPlayViewArea;", "shapeDistance", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final kotlin.Pair build$lambda$3(kotlin.Pair pair, boolean z) {
            return pair;
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX WARN: Code duplicated, block: B:23:0x0032  */
        public final int fpOpExpectedScaleFactor(int i, int i2, java.lang.Integer num, java.lang.Integer num2) {
            int iIntValue;
            int iCoerceAtLeast;
            if (i <= 0 || i2 <= 0) {
                return 2;
            }
            if (num == null) {
                iIntValue = 200;
            } else {
                if (num.intValue() <= 0) {
                    num = null;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 200;
                }
            }
            if (num2 != null) {
                if (num2.intValue() <= 0) {
                    num2 = null;
                }
                if (num2 != null) {
                    iCoerceAtLeast = num2.intValue();
                } else {
                    iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((int) java.lang.Math.round((((double) iIntValue) * ((double) i2)) / ((double) i)), 1);
                }
            } else {
                iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast((int) java.lang.Math.round((((double) iIntValue) * ((double) i2)) / ((double) i)), 1);
            }
            double dMax = java.lang.Math.max((((double) i) * 25.4d) / ((double) iIntValue), (((double) i2) * 25.4d) / ((double) iCoerceAtLeast));
            if (dMax >= com.shilapi.xcertplay.CarPlayViewAreas.SCALE_3X_MIN_DPI) {
                return 3;
            }
            return dMax >= com.shilapi.xcertplay.CarPlayViewAreas.SCALE_2X_MIN_DPI ? 2 : 1;
        }

        public final kotlin.Pair<java.lang.Integer, java.lang.Integer> fpOpMinSplitPixelsToPreserveScale(int i, int i2, java.lang.Integer num, java.lang.Integer num2) {
            if (i <= 0 || i2 <= 0) {
                return kotlin.TuplesKt.to(0, 0);
            }
            int iFpOpExpectedScaleFactor = fpOpExpectedScaleFactor(i, i2, num, num2);
            return kotlin.TuplesKt.to(java.lang.Integer.valueOf(iFpOpExpectedScaleFactor * 400), java.lang.Integer.valueOf(iFpOpExpectedScaleFactor * com.shilapi.xcertplay.CarPlayViewAreas.MIN_LOGICAL_HEIGHT_PT));
        }

        public final java.util.List<java.lang.Integer> fpFetchSixths() {
            return com.shilapi.xcertplay.CarPlayViewAreas.SIDE_PANEL_SIXTHS;
        }

        public final int fpOpNearestSidePanelSixths(double d) {
            java.lang.Object obj;
            java.util.Iterator<T> it = fpFetchSixths().iterator();
            if (it.hasNext()) {
                java.lang.Object next = it.next();
                if (it.hasNext()) {
                    double dAbs = java.lang.Math.abs((((double) ((java.lang.Number) next).intValue()) / 6.0d) - d);
                    do {
                        java.lang.Object next2 = it.next();
                        double dAbs2 = java.lang.Math.abs((((double) ((java.lang.Number) next2).intValue()) / 6.0d) - d);
                        if (java.lang.Double.compare(dAbs, dAbs2) > 0) {
                            next = next2;
                            dAbs = dAbs2;
                        }
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(obj);
            return ((java.lang.Number) obj).intValue();
        }

        public static /* synthetic */ com.shilapi.xcertplay.CarPlayViewAreas build$default(com.shilapi.xcertplay.CarPlayViewAreas.Companion companion, int i, int i2, com.shilapi.xcertplay.CarPlayDock carPlayDock, kotlin.Pair pair, boolean z, boolean z2, int i3, java.lang.Object obj) {
            if ((i3 & 16) != 0) {
                z = false;
            }
            if ((i3 & 32) != 0) {
                z2 = false;
            }
            return companion.build(i, i2, carPlayDock, pair, z, z2);
        }

        public final com.shilapi.xcertplay.CarPlayViewAreas build(int width, int height, com.shilapi.xcertplay.CarPlayDock dock, final kotlin.Pair<java.lang.Float, java.lang.Float> splitWindow, boolean sidePanel, boolean rightHandDrive) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dock, "dock");
            java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new com.shilapi.xcertplay.CarPlayViewAreas.Screen(width, height, height > width));
            boolean z = false;
            kotlin.jvm.functions.Function1 function1 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayViewAreas$Companion$$ExternalSyntheticLambda1
                public final java.lang.Object invoke(java.lang.Object obj) {
                    return com.shilapi.xcertplay.CarPlayViewAreas.Companion.build$lambda$3(splitWindow, ((java.lang.Boolean) obj).booleanValue());
                }
            };
            if (height > width) {
                z = true;
            }
            return build$default(this, width, height, listListOf, dock, function1, z, sidePanel, rightHandDrive, null, null, 0, 0, 3840, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ com.shilapi.xcertplay.CarPlayViewAreas build$default(com.shilapi.xcertplay.CarPlayViewAreas.Companion companion, int i, int i2, java.util.List list, com.shilapi.xcertplay.CarPlayDock carPlayDock, kotlin.jvm.functions.Function1 function1, boolean z, boolean z2, boolean z3, kotlin.jvm.functions.Function1 function2, kotlin.jvm.functions.Function1 function3, int i3, int i4, int i5, java.lang.Object obj) {
            if ((i5 & 64) != 0) {
                z2 = false;
            }
            if ((i5 & 128) != 0) {
                z3 = false;
            }
            if ((i5 & com.shilapi.xcertplay.transport.Ntb16Codec.MAX_ENTRIES_PER_BLOCK) != 0) {
                function2 = new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayViewAreas$Companion$$ExternalSyntheticLambda0
                    public final java.lang.Object invoke(java.lang.Object obj2) {
                        return com.shilapi.xcertplay.CarPlayViewAreas.Companion.build$lambda$4(((java.lang.Boolean) obj2).booleanValue());
                    }
                };
            }
            if ((i5 & com.shilapi.xcertplay.IphoneCornerMask.MAX_SIDE) != 0) {
                function3 = null;
            }
            if ((i5 & 1024) != 0) {
                i3 = 0;
            }
            if ((i5 & 2048) != 0) {
                i4 = 0;
            }
            return companion.build(i, i2, list, carPlayDock, function1, z, z2, z3, function2, function3, i3, i4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final java.util.List build$lambda$4(boolean z) {
            return kotlin.collections.CollectionsKt.emptyList();
        }

        /* JADX WARN: Code duplicated, block: B:60:0x01e1  */
        public final com.shilapi.xcertplay.CarPlayViewAreas build(int canvasWidth, int canvasHeight, java.util.List<com.shilapi.xcertplay.CarPlayViewAreas.Screen> screens, com.shilapi.xcertplay.CarPlayDock dock, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Pair<java.lang.Float, java.lang.Float>> splitWindow, boolean startPortrait, boolean sidePanel, boolean rightHandDrive, kotlin.jvm.functions.Function1<? super java.lang.Boolean, ? extends java.util.List<kotlin.Pair<java.lang.Float, java.lang.Float>>> additionalSplitWindows, kotlin.jvm.functions.Function1<? super com.shilapi.xcertplay.CarPlayViewAreas.Screen, java.lang.Float> fusionPanelShare, int minSplitWidthPixels, int minSplitHeightPixels) {
            boolean z;
            java.util.List listListOf;
            java.lang.Object next;
            int iIntValue;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(screens, "screens");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dock, "dock");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(splitWindow, "splitWindow");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(additionalSplitWindows, "additionalSplitWindows");
            java.util.List<com.shilapi.xcertplay.CarPlayViewAreas.Screen> list = screens;
            int i = 10;
            java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (java.lang.Object obj : list) {
                java.util.LinkedHashMap linkedHashMap2 = linkedHashMap;
                com.shilapi.xcertplay.CarPlayViewAreas.Screen screen = (com.shilapi.xcertplay.CarPlayViewAreas.Screen) obj;
                java.util.List<kotlin.Pair> listDistinct = kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(kotlin.collections.CollectionsKt.listOfNotNull(splitWindow.invoke(java.lang.Boolean.valueOf(screen.fpFetchPortrait()))), (java.lang.Iterable) additionalSplitWindows.invoke(java.lang.Boolean.valueOf(screen.fpFetchPortrait()))));
                java.util.ArrayList arrayList = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(listDistinct, i));
                for (kotlin.Pair pair : listDistinct) {
                    arrayList.add(kotlin.TuplesKt.to(java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceIn((int) (screen.getWidth() * ((java.lang.Number) pair.getFirst()).floatValue()), 2, screen.getWidth()) & (-2)), java.lang.Integer.valueOf(kotlin.ranges.RangesKt.coerceIn((int) (screen.getHeight() * ((java.lang.Number) pair.getSecond()).floatValue()), 2, screen.getHeight()) & (-2))));
                }
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                for (java.lang.Object obj2 : arrayList) {
                    kotlin.Pair pair2 = (kotlin.Pair) obj2;
                    int iIntValue2 = ((java.lang.Number) pair2.component1()).intValue();
                    int iIntValue3 = ((java.lang.Number) pair2.component2()).intValue();
                    if (iIntValue2 >= minSplitWidthPixels && iIntValue3 >= minSplitHeightPixels) {
                        arrayList2.add(obj2);
                    }
                }
                linkedHashMap2.put(obj, kotlin.collections.CollectionsKt.distinct(arrayList2));
                i = 10;
            }
            java.util.LinkedHashMap linkedHashMap3 = linkedHashMap;
            int i2 = 0;
            if (screens.size() == 1 && dock.getEdge() == null) {
                java.util.Collection collectionValues = linkedHashMap3.values();
                if (!(collectionValues instanceof java.util.Collection) || !collectionValues.isEmpty()) {
                    java.util.Iterator it = collectionValues.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((java.util.List) it.next()).isEmpty()) {
                            }
                        } else if (!sidePanel && screens.get(0).getWidth() == canvasWidth && screens.get(0).getHeight() == canvasHeight) {
                            return null;
                        }
                    }
                } else if (!sidePanel) {
                    return null;
                }
            }
            java.util.Collection collectionValues2 = linkedHashMap3.values();
            if (!(collectionValues2 instanceof java.util.Collection) || !collectionValues2.isEmpty()) {
                java.util.Iterator it2 = collectionValues2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    if (!((java.util.List) it2.next()).isEmpty()) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            java.lang.Integer edge = dock.getEdge();
            if (edge == null) {
                edge = z ? 2 : null;
            }
            java.lang.Integer edge2 = dock.getEdge();
            if (edge2 != null) {
                edge2.intValue();
                listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{2, 1});
                if (listListOf == null) {
                    listListOf = kotlin.collections.CollectionsKt.listOf(edge);
                }
            } else {
                listListOf = kotlin.collections.CollectionsKt.listOf(edge);
            }
            java.util.ArrayList arrayList3 = new java.util.ArrayList();
            java.util.ArrayList arrayList4 = new java.util.ArrayList();
            for (com.shilapi.xcertplay.CarPlayViewAreas.Screen screen2 : screens) {
                java.util.Iterator it3 = listListOf.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new com.shilapi.xcertplay.airplay.AirPlayViewArea(screen2.getWidth(), screen2.getHeight(), 0, 0, (java.lang.Integer) it3.next(), 12, null));
                    arrayList4.add(new com.shilapi.xcertplay.CarPlayViewAreas.Slot(com.shilapi.xcertplay.CarPlayViewAreas.Kind.FULL_SCREEN, screen2.fpFetchPortrait(), 0, false, 12, null));
                }
            }
            for (com.shilapi.xcertplay.CarPlayViewAreas.Screen screen3 : screens) {
                java.util.List<kotlin.Pair> listEmptyList = (java.util.List) linkedHashMap3.get(screen3);
                if (listEmptyList == null) {
                    listEmptyList = kotlin.collections.CollectionsKt.emptyList();
                }
                for (kotlin.Pair pair3 : listEmptyList) {
                    int iIntValue4 = ((java.lang.Number) pair3.component1()).intValue();
                    int iIntValue5 = ((java.lang.Number) pair3.component2()).intValue();
                    java.util.Iterator it4 = listListOf.iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(new com.shilapi.xcertplay.airplay.AirPlayViewArea(iIntValue4, iIntValue5, 0, 0, (java.lang.Integer) it4.next(), 12, null));
                        arrayList4.add(new com.shilapi.xcertplay.CarPlayViewAreas.Slot(com.shilapi.xcertplay.CarPlayViewAreas.Kind.SPLIT_SCREEN, screen3.fpFetchPortrait(), 0, false, 12, null));
                    }
                }
            }
            if (sidePanel && fusionPanelShare != null) {
                for (com.shilapi.xcertplay.CarPlayViewAreas.Screen screen4 : screens) {
                    java.lang.Float f = (java.lang.Float) fusionPanelShare.invoke(screen4);
                    if (f != null) {
                        float fFloatValue = f.floatValue();
                        if (java.lang.Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f || fFloatValue > 0.22f) {
                            f = null;
                        }
                        if (f != null) {
                            int iCoerceIn = kotlin.ranges.RangesKt.coerceIn((int) (screen4.getWidth() * (1.0f - f.floatValue())), 2, screen4.getWidth()) & (-2);
                            int width = rightHandDrive ? screen4.getWidth() - iCoerceIn : i2;
                            java.util.Iterator it5 = listListOf.iterator();
                            while (it5.hasNext()) {
                                arrayList3.add(new com.shilapi.xcertplay.airplay.AirPlayViewArea(iCoerceIn, screen4.getHeight(), width, 0, (java.lang.Integer) it5.next(), 8, null));
                                arrayList4.add(new com.shilapi.xcertplay.CarPlayViewAreas.Slot(com.shilapi.xcertplay.CarPlayViewAreas.Kind.SIDE_PANEL, screen4.fpFetchPortrait(), 0, true, 4, null));
                                i2 = 0;
                            }
                        }
                    }
                    i2 = 0;
                }
            }
            if (sidePanel && fusionPanelShare == null) {
                for (com.shilapi.xcertplay.CarPlayViewAreas.Screen screen5 : screens) {
                    java.util.Iterator<java.lang.Integer> it6 = fpFetchSixths().iterator();
                    while (it6.hasNext()) {
                        int iIntValue6 = it6.next().intValue();
                        int width2 = screen5.fpFetchPortrait() ? screen5.getWidth() : ((screen5.getWidth() * iIntValue6) / 6) & (-2);
                        int height = screen5.fpFetchPortrait() ? ((screen5.getHeight() * iIntValue6) / 6) & (-2) : screen5.getHeight();
                        int width3 = rightHandDrive ? screen5.getWidth() - width2 : 0;
                        java.util.Iterator it7 = listListOf.iterator();
                        while (it7.hasNext()) {
                            arrayList3.add(new com.shilapi.xcertplay.airplay.AirPlayViewArea(width2, height, width3, 0, (java.lang.Integer) it7.next(), 8, null));
                            arrayList4.add(new com.shilapi.xcertplay.CarPlayViewAreas.Slot(com.shilapi.xcertplay.CarPlayViewAreas.Kind.SIDE_PANEL, screen5.fpFetchPortrait(), iIntValue6, false, 8, null));
                            width2 = width2;
                            height = height;
                            width3 = width3;
                        }
                    }
                }
            }
            java.util.ArrayList arrayList5 = arrayList3;
            java.util.Iterator it8 = kotlin.collections.CollectionsKt.getIndices(arrayList5).iterator();
            while (true) {
                if (!it8.hasNext()) {
                    next = null;
                    break;
                }
                next = it8.next();
                int iIntValue7 = ((java.lang.Number) next).intValue();
                if (((com.shilapi.xcertplay.CarPlayViewAreas.Slot) arrayList4.get(iIntValue7)).getKind() == com.shilapi.xcertplay.CarPlayViewAreas.Kind.FULL_SCREEN && ((com.shilapi.xcertplay.CarPlayViewAreas.Slot) arrayList4.get(iIntValue7)).fpFetchPortrait() == startPortrait && kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.airplay.AirPlayViewArea) arrayList3.get(iIntValue7)).fpFetchTrayEdge(), edge)) {
                    break;
                }
            }
            java.lang.Integer num = (java.lang.Integer) next;
            if (num == null) {
                kotlin.collections.IntIterator it9 = kotlin.collections.CollectionsKt.getIndices(arrayList5).iterator();
                while (it9.hasNext()) {
                    int iNextInt = it9.nextInt();
                    if (((com.shilapi.xcertplay.CarPlayViewAreas.Slot) arrayList4.get(iNextInt)).getKind() == com.shilapi.xcertplay.CarPlayViewAreas.Kind.FULL_SCREEN && kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.airplay.AirPlayViewArea) arrayList3.get(iNextInt)).fpFetchTrayEdge(), edge)) {
                        iIntValue = iNextInt;
                    }
                }
                throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
            }
            iIntValue = num.intValue();
            return new com.shilapi.xcertplay.CarPlayViewAreas(arrayList3, arrayList4, iIntValue, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean fpShutShape(com.shilapi.xcertplay.airplay.AirPlayViewArea airPlayViewArea, int i, int i2) {
            return i > 0 && i2 > 0 && fpOpShapeDistance(airPlayViewArea, i, i2) <= java.lang.Math.log(com.shilapi.xcertplay.CarPlayViewAreas.MAX_ASPECT_MISMATCH);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final double fpOpShapeDistance(com.shilapi.xcertplay.airplay.AirPlayViewArea airPlayViewArea, int i, int i2) {
            if (i <= 0 || i2 <= 0) {
                return Double.POSITIVE_INFINITY;
            }
            return java.lang.Math.abs(java.lang.Math.log((((double) airPlayViewArea.getWidth()) / ((double) airPlayViewArea.getHeight())) / (((double) i) / ((double) i2))));
        }
    }
}
