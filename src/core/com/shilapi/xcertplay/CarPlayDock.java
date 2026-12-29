package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayDock.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayDock;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "edge", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "getEdge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "AUTOMATIC", "DRIVER_SIDE", "BOTTOM", "Companion", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum CarPlayDock {
    AUTOMATIC(null),
    DRIVER_SIDE(2),
    BOTTOM(1);

    private static final float BOTTOM_DOCK_INNER_INSET_PT = 74.0f;
    private static final java.lang.String KEY_DOCK = "dock";
    private static final java.lang.String PREFS = "diplay_carplay_dock";
    private static final float SIDE_DOCK_2560X1600_CENTER_X_PT = 49.0f;
    private static final float SIDE_DOCK_2560X1600_USB_TOP_PT = 112.0f;
    private static final float SIDE_DOCK_2560X1600_WIRELESS_TOP_PT = 140.0f;
    private static final float SIDE_DOCK_BELOW_STATUS_TOP_PT = 86.0f;
    private static final float SIDE_DOCK_BUTTON_SIZE_PT = 46.0f;
    private static final float SIDE_DOCK_CENTER_X_PT = 40.0f;
    private static final float SIDE_DOCK_STACK_GAP_PT = 4.0f;
    private static final float SIDE_DOCK_WIRELESS_BATTERY_EXTRA_PT = 28.0f;
    private final java.lang.Integer edge;
    private static final /* synthetic */ kotlin.enums.EnumEntries $ENTRIES = kotlin.enums.EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final com.shilapi.xcertplay.CarPlayDock.Companion INSTANCE = new com.shilapi.xcertplay.CarPlayDock.Companion(null);

    public static kotlin.enums.EnumEntries<com.shilapi.xcertplay.CarPlayDock> getEntries() {
        return $ENTRIES;
    }

    CarPlayDock(java.lang.Integer num) {
        this.edge = num;
    }

    public final java.lang.Integer getEdge() {
        return this.edge;
    }

    /* JADX INFO: compiled from: CarPlayDock.kt */
    @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001:\u00018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0012J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012J5\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d¢\u0006\u0002\u0010#J\u0099\u0001\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u001d2\b\u0010*\u001a\u0004\u0018\u00010\u001d2\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\u001d2\u0006\u00105\u001a\u00020\u001d2\b\b\u0002\u00106\u001a\u00020\u0019¢\u0006\u0002\u00107R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayDock$Companion;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "PREFS", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "KEY_DOCK", "SIDE_DOCK_CENTER_X_PT", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "SIDE_DOCK_BELOW_STATUS_TOP_PT", "SIDE_DOCK_WIRELESS_BATTERY_EXTRA_PT", "SIDE_DOCK_2560X1600_CENTER_X_PT", "SIDE_DOCK_2560X1600_USB_TOP_PT", "SIDE_DOCK_2560X1600_WIRELESS_TOP_PT", "SIDE_DOCK_BUTTON_SIZE_PT", "SIDE_DOCK_STACK_GAP_PT", "BOTTOM_DOCK_INNER_INSET_PT", "load", "Lcom/shilapi/xcertplay/CarPlayDock;", "context", "Landroid/content/Context;", "save", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.CarPlayDock.KEY_DOCK, "movesLive", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "from", "to", "resolveEdgeGravity", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "activeViewAreaDockEdge", "configuredDock", "rightHandDrive", "viewportWidth", "viewportHeight", "(Ljava/lang/Integer;Lcom/shilapi/xcertplay/CarPlayDock;ZII)I", "resolveOverlaySlotGeometry", "Lcom/shilapi/xcertplay/CarPlayDock$Companion$DockOverlaySlotGeometry;", "dockEdgeGravity", "canvasWidthPixels", "canvasHeightPixels", "widthPhysicalMm", "heightPhysicalMm", "streamToViewScaleX", "streamToViewScaleY", "letterboxEdgeOffsetPx", "letterboxTopOffsetPx", "defaultMarginPx", "defaultStackGapPx", "minButtonSizePx", "maxButtonSizePx", "fallbackSideEdgeInsetPx", "fallbackSideBelowStatusTopPx", "fallbackBottomInsetPx", "wirelessConnection", "(IIILjava/lang/Integer;Ljava/lang/Integer;FFIIIIIIIIIZ)Lcom/shilapi/xcertplay/CarPlayDock$Companion$DockOverlaySlotGeometry;", "DockOverlaySlotGeometry", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final com.shilapi.xcertplay.CarPlayDock load(android.content.Context context) {
            java.lang.Object obj;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            java.util.Iterator it = com.shilapi.xcertplay.CarPlayDock.getEntries().iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                java.lang.Object next = it.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.shilapi.xcertplay.CarPlayDock) next).name(), context.getSharedPreferences(com.shilapi.xcertplay.CarPlayDock.PREFS, 0).getString(com.shilapi.xcertplay.CarPlayDock.KEY_DOCK, null))) {
                    obj = next;
                    break;
                }
            }
            com.shilapi.xcertplay.CarPlayDock carPlayDock = (com.shilapi.xcertplay.CarPlayDock) obj;
            return carPlayDock == null ? com.shilapi.xcertplay.CarPlayDock.AUTOMATIC : carPlayDock;
        }

        public final void save(android.content.Context context, com.shilapi.xcertplay.CarPlayDock dock) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(dock, com.shilapi.xcertplay.CarPlayDock.KEY_DOCK);
            context.getSharedPreferences(com.shilapi.xcertplay.CarPlayDock.PREFS, 0).edit().putString(com.shilapi.xcertplay.CarPlayDock.KEY_DOCK, dock.name()).apply();
        }

        public final boolean fpOpMovesLive(com.shilapi.xcertplay.CarPlayDock carPlayDock, com.shilapi.xcertplay.CarPlayDock carPlayDock2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayDock, "from");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayDock2, "to");
            return (carPlayDock.getEdge() == null || carPlayDock2.getEdge() == null) ? false : true;
        }

        public final int fpLocateEdgeGravity(java.lang.Integer num, com.shilapi.xcertplay.CarPlayDock carPlayDock, boolean z, int i, int i2) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayDock, "configuredDock");
            if (num == null) {
                num = carPlayDock.getEdge();
            }
            if (num != null && num.intValue() == 1) {
                return 80;
            }
            if (num != null && num.intValue() == 2) {
                return z ? 5 : 3;
            }
            if (i <= 0 || i2 <= i) {
                return z ? 5 : 3;
            }
            return 80;
        }

        /* JADX INFO: compiled from: CarPlayDock.kt */
        @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayDock$Companion$DockOverlaySlotGeometry;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "edgeInsetPx", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "stackStartPx", "suggestedButtonSizePx", "stackGapPx", "<init>", "(IIII)V", "getEdgeInsetPx", "()I", "getStackStartPx", "getSuggestedButtonSizePx", "getStackGapPx", "component1", "component2", "component3", "component4", "copy", "equals", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "other", "hashCode", "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class DockOverlaySlotGeometry {
            private final int edgeInsetPx;
            private final int stackGapPx;
            private final int stackStartPx;
            private final int suggestedButtonSizePx;

            public static /* synthetic */ com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry copy$default(com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry dockOverlaySlotGeometry, int i, int i2, int i3, int i4, int i5, java.lang.Object obj) {
                if ((i5 & 1) != 0) {
                    i = dockOverlaySlotGeometry.edgeInsetPx;
                }
                if ((i5 & 2) != 0) {
                    i2 = dockOverlaySlotGeometry.stackStartPx;
                }
                if ((i5 & 4) != 0) {
                    i3 = dockOverlaySlotGeometry.suggestedButtonSizePx;
                }
                if ((i5 & 8) != 0) {
                    i4 = dockOverlaySlotGeometry.stackGapPx;
                }
                return dockOverlaySlotGeometry.copy(i, i2, i3, i4);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getEdgeInsetPx() {
                return this.edgeInsetPx;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getStackStartPx() {
                return this.stackStartPx;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final int getSuggestedButtonSizePx() {
                return this.suggestedButtonSizePx;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final int getStackGapPx() {
                return this.stackGapPx;
            }

            public final com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry copy(int edgeInsetPx, int stackStartPx, int suggestedButtonSizePx, int stackGapPx) {
                return new com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry(edgeInsetPx, stackStartPx, suggestedButtonSizePx, stackGapPx);
            }

            public boolean equals(java.lang.Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry)) {
                    return false;
                }
                com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry dockOverlaySlotGeometry = (com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry) other;
                return this.edgeInsetPx == dockOverlaySlotGeometry.edgeInsetPx && this.stackStartPx == dockOverlaySlotGeometry.stackStartPx && this.suggestedButtonSizePx == dockOverlaySlotGeometry.suggestedButtonSizePx && this.stackGapPx == dockOverlaySlotGeometry.stackGapPx;
            }

            public int hashCode() {
                return (((((java.lang.Integer.hashCode(this.edgeInsetPx) * 31) + java.lang.Integer.hashCode(this.stackStartPx)) * 31) + java.lang.Integer.hashCode(this.suggestedButtonSizePx)) * 31) + java.lang.Integer.hashCode(this.stackGapPx);
            }

            public java.lang.String toString() {
                return "DockOverlaySlotGeometry(edgeInsetPx=" + this.edgeInsetPx + ", stackStartPx=" + this.stackStartPx + ", suggestedButtonSizePx=" + this.suggestedButtonSizePx + ", stackGapPx=" + this.stackGapPx + ")";
            }

            public DockOverlaySlotGeometry(int i, int i2, int i3, int i4) {
                this.edgeInsetPx = i;
                this.stackStartPx = i2;
                this.suggestedButtonSizePx = i3;
                this.stackGapPx = i4;
            }

            public final int fpFetchEdgeInsetPx() {
                return this.edgeInsetPx;
            }

            public final int fpFetchStackLaunchPx() {
                return this.stackStartPx;
            }

            public final int fpFetchSuggestedCtrlDimPx() {
                return this.suggestedButtonSizePx;
            }

            public final int fpFetchStackGapPx() {
                return this.stackGapPx;
            }
        }

        public final com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry fpLocateLayerSlotGeometry(int i, int i2, int i3, java.lang.Integer num, java.lang.Integer num2, float f, float f2, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z) {
            float f3;
            int iCoerceAtLeast;
            boolean z2 = i2 > 0 && i3 > 0 && f > 0.0f && f2 > 0.0f;
            if (i == 80) {
                if (z2) {
                    iCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.round(com.shilapi.xcertplay.CarPlayViewAreas.INSTANCE.fpOpExpectedScaleFactor(i2, i3, num, num2) * com.shilapi.xcertplay.CarPlayDock.BOTTOM_DOCK_INNER_INSET_PT * f2), i6) + kotlin.ranges.RangesKt.coerceAtLeast(i4, 0);
                } else {
                    iCoerceAtLeast = i12;
                }
                return new com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry(iCoerceAtLeast, i6, 0, i7);
            }
            if (!z2) {
                return new com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry(i10, i11, kotlin.ranges.RangesKt.coerceIn((int) (i9 * 0.9f), i8, i9), kotlin.ranges.RangesKt.coerceAtLeast((int) (i7 * 0.6f), 4));
            }
            int iFpOpExpectedScaleFactor = com.shilapi.xcertplay.CarPlayViewAreas.INSTANCE.fpOpExpectedScaleFactor(i2, i3, num, num2);
            int iMax = java.lang.Math.max(i2, i3);
            int iMin = java.lang.Math.min(i2, i3);
            boolean z3 = iFpOpExpectedScaleFactor == 3 && 2400 <= iMax && iMax < 2721 && 1400 <= iMin && iMin < 1761;
            float f4 = z3 ? com.shilapi.xcertplay.CarPlayDock.SIDE_DOCK_2560X1600_CENTER_X_PT : com.shilapi.xcertplay.CarPlayDock.SIDE_DOCK_CENTER_X_PT;
            if (z3 && z) {
                f3 = com.shilapi.xcertplay.CarPlayDock.SIDE_DOCK_2560X1600_WIRELESS_TOP_PT;
            } else if (z3) {
                f3 = com.shilapi.xcertplay.CarPlayDock.SIDE_DOCK_2560X1600_USB_TOP_PT;
            } else {
                f3 = z ? 114.0f : com.shilapi.xcertplay.CarPlayDock.SIDE_DOCK_BELOW_STATUS_TOP_PT;
            }
            float f5 = iFpOpExpectedScaleFactor;
            int iRound = java.lang.Math.round(46.0f * f5 * f);
            int iCoerceIn = kotlin.ranges.RangesKt.coerceIn(iRound, i8, java.lang.Math.max(i9, iRound));
            return new com.shilapi.xcertplay.CarPlayDock.Companion.DockOverlaySlotGeometry(kotlin.ranges.RangesKt.coerceAtLeast((kotlin.ranges.RangesKt.coerceAtLeast(i4, 0) + java.lang.Math.round((f4 * f5) * f)) - (iCoerceIn / 2), 4), kotlin.ranges.RangesKt.coerceAtLeast(i5, 0) + java.lang.Math.round(f3 * f5 * f2), iCoerceIn, kotlin.ranges.RangesKt.coerceAtLeast(java.lang.Math.round(f5 * com.shilapi.xcertplay.CarPlayDock.SIDE_DOCK_STACK_GAP_PT * f2), 4));
        }
    }
}
