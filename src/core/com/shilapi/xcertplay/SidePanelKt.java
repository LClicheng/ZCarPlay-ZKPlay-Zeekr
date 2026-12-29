package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SidePanel.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¨\u0006\u0006"}, d2 = {"sidePanelTabIntent", "Lcom/shilapi/xcertplay/SidePanelTabIntent;", "inward", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "along", "slop", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class SidePanelKt {
    public static final com.shilapi.xcertplay.SidePanelTabIntent fpSidePanelPaneAct(float f, float f2, float f3) {
        if (f >= f3 && f >= f2) {
            return com.shilapi.xcertplay.SidePanelTabIntent.OPEN_PANEL;
        }
        if (f2 >= f3 || (-f) >= f3) {
            return com.shilapi.xcertplay.SidePanelTabIntent.CARPLAY;
        }
        return com.shilapi.xcertplay.SidePanelTabIntent.UNDECIDED;
    }
}
