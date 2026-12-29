package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0000\u001a/\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0002\u0010\u000e\u001a(\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0000¨\u0006\u0011"}, d2 = {"keepCanvasForWindowMode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "display", "Lcom/shilapi/xcertplay/CarPlaySessionDisplay;", "multiWindow", "pictureInPicture", "rotation", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "hideTopBar", "hideBottomBar", "statusBarHiddenByAnotherWindow", com.shilapi.xcertplay.MapEmbedService.KEY_WIDTH, com.shilapi.xcertplay.MapEmbedService.KEY_HEIGHT, "statusBarShown", "(Lcom/shilapi/xcertplay/CarPlaySessionDisplay;IILjava/lang/Boolean;)Z", "systemBarHeightChangeAtSameWidth", "maxBarHeightPixels", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CarPlayHostActivityKt {
    public static final boolean fpKeepCanvasForViewportProfile(com.shilapi.xcertplay.CarPlaySessionDisplay carPlaySessionDisplay, boolean z, boolean z2, int i, boolean z3, boolean z4) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlaySessionDisplay, "display");
        if (z2) {
            return false;
        }
        return (z || carPlaySessionDisplay.fpFetchMultiViewport()) && carPlaySessionDisplay.getRotation() == i && carPlaySessionDisplay.fpFetchConcealTopStrip() == z3 && carPlaySessionDisplay.fpFetchConcealBottomStrip() == z4;
    }

    public static final boolean fpStateStripHiddenByAnotherViewport(com.shilapi.xcertplay.CarPlaySessionDisplay carPlaySessionDisplay, int i, int i2, java.lang.Boolean bool) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlaySessionDisplay, "display");
        return !carPlaySessionDisplay.fpFetchConcealTopStrip() && kotlin.jvm.internal.Intrinsics.areEqual(carPlaySessionDisplay.fpFetchStateStripShown(), true) && kotlin.jvm.internal.Intrinsics.areEqual(bool, false) && i == carPlaySessionDisplay.fpFetchViewportSpan() && i2 > carPlaySessionDisplay.fpFetchViewportTall();
    }

    public static final boolean fpSysStripTallChangeAtSameSpan(com.shilapi.xcertplay.CarPlaySessionDisplay carPlaySessionDisplay, int i, int i2, int i3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlaySessionDisplay, "display");
        return (carPlaySessionDisplay.fpFetchConcealTopStrip() || carPlaySessionDisplay.fpFetchConcealBottomStrip()) && i == carPlaySessionDisplay.fpFetchViewportSpan() && i2 < carPlaySessionDisplay.fpFetchViewportTall() && carPlaySessionDisplay.fpFetchViewportTall() - i2 <= i3;
    }
}
