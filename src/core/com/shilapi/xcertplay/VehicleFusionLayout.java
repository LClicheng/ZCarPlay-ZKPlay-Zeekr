package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehicleFusionLayout.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0005¢\u0006\u0002\u0010\u0017J0\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/shilapi/xcertplay/VehicleFusionLayout;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "DESIRED_SHARE", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "MAX_SHARE", "MIN_READABLE_WIDTH_DP", "MAX_WIDTH_DP", "MIN_HEIGHT_DP", "selectArea", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "areas", "Lcom/shilapi/xcertplay/CarPlayViewAreas;", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "density", "multiWindow", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "portrait", "enabled", "requestedVisible", "fontScale", "(Lcom/shilapi/xcertplay/CarPlayViewAreas;IIFZZZZF)Ljava/lang/Integer;", "resolve", "Lcom/shilapi/xcertplay/VehicleFusionLayout$Plan;", "widthDp", "heightDp", "Plan", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VehicleFusionLayout {
    private static final float DESIRED_SHARE = 0.2f;
    public static final com.shilapi.xcertplay.VehicleFusionLayout INSTANCE = new com.shilapi.xcertplay.VehicleFusionLayout();
    private static final float MAX_SHARE = 0.22f;
    private static final float MAX_WIDTH_DP = 360.0f;
    private static final float MIN_HEIGHT_DP = 560.0f;
    private static final float MIN_READABLE_WIDTH_DP = 200.0f;

    private VehicleFusionLayout() {
    }

    /* JADX INFO: compiled from: VehicleFusionLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/shilapi/xcertplay/VehicleFusionLayout$Plan;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "panelWidthDp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "visible", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(FZ)V", "getPanelWidthDp", "()F", "getVisible", "()Z", "projectionShare", "windowWidthDp", "component1", "component2", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Plan {
        private final float panelWidthDp;
        private final boolean visible;

        public static /* synthetic */ com.shilapi.xcertplay.VehicleFusionLayout.Plan copy$default(com.shilapi.xcertplay.VehicleFusionLayout.Plan plan, float f, boolean z, int i, java.lang.Object obj) {
            if ((i & 1) != 0) {
                f = plan.panelWidthDp;
            }
            if ((i & 2) != 0) {
                z = plan.visible;
            }
            return plan.copy(f, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getPanelWidthDp() {
            return this.panelWidthDp;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getVisible() {
            return this.visible;
        }

        public final com.shilapi.xcertplay.VehicleFusionLayout.Plan copy(float panelWidthDp, boolean visible) {
            return new com.shilapi.xcertplay.VehicleFusionLayout.Plan(panelWidthDp, visible);
        }

        public boolean equals(java.lang.Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof com.shilapi.xcertplay.VehicleFusionLayout.Plan)) {
                return false;
            }
            com.shilapi.xcertplay.VehicleFusionLayout.Plan plan = (com.shilapi.xcertplay.VehicleFusionLayout.Plan) other;
            return java.lang.Float.compare(this.panelWidthDp, plan.panelWidthDp) == 0 && this.visible == plan.visible;
        }

        public int hashCode() {
            return (java.lang.Float.hashCode(this.panelWidthDp) * 31) + java.lang.Boolean.hashCode(this.visible);
        }

        public java.lang.String toString() {
            return "Plan(panelWidthDp=" + this.panelWidthDp + ", visible=" + this.visible + ")";
        }

        public Plan(float f, boolean z) {
            this.panelWidthDp = f;
            this.visible = z;
        }

        public final float fpFetchPanelSpanDp() {
            return this.panelWidthDp;
        }

        public final boolean fpFetchVisible() {
            return this.visible;
        }

        public final float fpOpProjectionShare(float f) {
            if (f > 0.0f) {
                return 1.0f - (this.panelWidthDp / f);
            }
            return 1.0f;
        }
    }

    public final java.lang.Integer fpOpSelectArea(com.shilapi.xcertplay.CarPlayViewAreas carPlayViewAreas, int i, int i2, float f, boolean z, boolean z2, boolean z3, boolean z4, float f2) {
        java.lang.Integer numFpOpFusionSidePanel;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayViewAreas, "areas");
        return (z4 && resolve(((float) i) / f, ((float) i2) / f, z, z3, f2).fpFetchVisible() && (numFpOpFusionSidePanel = carPlayViewAreas.fpOpFusionSidePanel(z2)) != null) ? numFpOpFusionSidePanel : carPlayViewAreas.indexFor(i, i2, z, z2);
    }

    public static /* synthetic */ com.shilapi.xcertplay.VehicleFusionLayout.Plan resolve$default(com.shilapi.xcertplay.VehicleFusionLayout vehicleFusionLayout, float f, float f2, boolean z, boolean z2, float f3, int i, java.lang.Object obj) {
        if ((i & 16) != 0) {
            f3 = 1.0f;
        }
        return vehicleFusionLayout.resolve(f, f2, z, z2, f3);
    }

    public final com.shilapi.xcertplay.VehicleFusionLayout.Plan resolve(float widthDp, float heightDp, boolean multiWindow, boolean enabled, float fontScale) {
        if (!enabled || multiWindow || heightDp < MIN_HEIGHT_DP || java.lang.Math.abs(widthDp) > Float.MAX_VALUE) {
            return new com.shilapi.xcertplay.VehicleFusionLayout.Plan(0.0f, false);
        }
        float fMin = java.lang.Math.min(DESIRED_SHARE * widthDp, MAX_WIDTH_DP);
        if (fMin < kotlin.ranges.RangesKt.coerceAtLeast(fontScale, 1.0f) * MIN_READABLE_WIDTH_DP || fMin > widthDp * MAX_SHARE) {
            return new com.shilapi.xcertplay.VehicleFusionLayout.Plan(0.0f, false);
        }
        return new com.shilapi.xcertplay.VehicleFusionLayout.Plan(fMin, true);
    }
}
