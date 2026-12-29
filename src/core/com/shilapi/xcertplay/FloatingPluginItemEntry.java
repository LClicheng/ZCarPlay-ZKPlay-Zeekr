package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayFloatingFolderCoordinator.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nJ\u0006\u0010\u0017\u001a\u00020\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/shilapi/xcertplay/FloatingPluginItemEntry;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "itemId", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "overlayView", "Landroid/view/ViewGroup;", "buttonView", "Landroid/view/View;", "occupiesDefaultDockSlotCb", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Ljava/lang/String;Landroid/view/ViewGroup;Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "getItemId", "()Ljava/lang/String;", "getOverlayView", "()Landroid/view/ViewGroup;", "getButtonView", "()Landroid/view/View;", "getOccupiesDefaultDockSlotCb", "()Lkotlin/jvm/functions/Function0;", "isOverlayExpanded", "isButtonEligible", "isStandaloneVisible", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "toString", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FloatingPluginItemEntry {
    private final android.view.View buttonView;
    private final java.lang.String itemId;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> occupiesDefaultDockSlotCb;
    private final android.view.ViewGroup overlayView;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ com.shilapi.xcertplay.FloatingPluginItemEntry copy$default(com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry, java.lang.String str, android.view.ViewGroup viewGroup, android.view.View view, kotlin.jvm.functions.Function0 function0, int i, java.lang.Object obj) {
        if ((i & 1) != 0) {
            str = floatingPluginItemEntry.itemId;
        }
        if ((i & 2) != 0) {
            viewGroup = floatingPluginItemEntry.overlayView;
        }
        if ((i & 4) != 0) {
            view = floatingPluginItemEntry.buttonView;
        }
        if ((i & 8) != 0) {
            function0 = floatingPluginItemEntry.occupiesDefaultDockSlotCb;
        }
        return floatingPluginItemEntry.copy(str, viewGroup, view, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final java.lang.String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final android.view.ViewGroup getOverlayView() {
        return this.overlayView;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final android.view.View getButtonView() {
        return this.buttonView;
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> component4() {
        return this.occupiesDefaultDockSlotCb;
    }

    public final com.shilapi.xcertplay.FloatingPluginItemEntry copy(java.lang.String itemId, android.view.ViewGroup overlayView, android.view.View buttonView, kotlin.jvm.functions.Function0<java.lang.Boolean> occupiesDefaultDockSlotCb) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(itemId, "itemId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(overlayView, "overlayView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(occupiesDefaultDockSlotCb, "occupiesDefaultDockSlotCb");
        return new com.shilapi.xcertplay.FloatingPluginItemEntry(itemId, overlayView, buttonView, occupiesDefaultDockSlotCb);
    }

    public boolean equals(java.lang.Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof com.shilapi.xcertplay.FloatingPluginItemEntry)) {
            return false;
        }
        com.shilapi.xcertplay.FloatingPluginItemEntry floatingPluginItemEntry = (com.shilapi.xcertplay.FloatingPluginItemEntry) other;
        return kotlin.jvm.internal.Intrinsics.areEqual(this.itemId, floatingPluginItemEntry.itemId) && kotlin.jvm.internal.Intrinsics.areEqual(this.overlayView, floatingPluginItemEntry.overlayView) && kotlin.jvm.internal.Intrinsics.areEqual(this.buttonView, floatingPluginItemEntry.buttonView) && kotlin.jvm.internal.Intrinsics.areEqual(this.occupiesDefaultDockSlotCb, floatingPluginItemEntry.occupiesDefaultDockSlotCb);
    }

    public int hashCode() {
        return (((((this.itemId.hashCode() * 31) + this.overlayView.hashCode()) * 31) + this.buttonView.hashCode()) * 31) + this.occupiesDefaultDockSlotCb.hashCode();
    }

    public java.lang.String toString() {
        return "FloatingPluginItemEntry(itemId=" + this.itemId + ", overlayView=" + this.overlayView + ", buttonView=" + this.buttonView + ", occupiesDefaultDockSlotCb=" + this.occupiesDefaultDockSlotCb + ")";
    }

    public FloatingPluginItemEntry(java.lang.String str, android.view.ViewGroup viewGroup, android.view.View view, kotlin.jvm.functions.Function0<java.lang.Boolean> function0) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "itemId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(viewGroup, "overlayView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "buttonView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "occupiesDefaultDockSlotCb");
        this.itemId = str;
        this.overlayView = viewGroup;
        this.buttonView = view;
        this.occupiesDefaultDockSlotCb = function0;
    }

    public final java.lang.String getItemId() {
        return this.itemId;
    }

    public final android.view.ViewGroup fpFetchLayerWidget() {
        return this.overlayView;
    }

    public final android.view.View fpFetchCtrlWidget() {
        return this.buttonView;
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> fpFetchOccupiesBaseTraySlotCb() {
        return this.occupiesDefaultDockSlotCb;
    }

    public final boolean fpVerifyLayerWide() {
        int childCount = this.overlayView.getChildCount();
        for (int i = 1; i < childCount; i++) {
            if (this.overlayView.getChildAt(i).getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean fpVerifyCtrlEligible() {
        if (this.overlayView.getVisibility() != 8) {
            return this.buttonView.getVisibility() != 8 || fpVerifyLayerWide() || ((java.lang.Boolean) this.occupiesDefaultDockSlotCb.invoke()).booleanValue();
        }
        return false;
    }

    public final boolean fpVerifyStandaloneVisible() {
        return this.overlayView.getVisibility() == 0 && this.buttonView.getVisibility() == 0;
    }
}
