package com.zcplay.ext.cinema;

import android.hardware.display.DisplayManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaSessionController.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/zcplay/ext/cinema/CinemaSessionController$registerDisplayWatcher$1$listener$1", "Landroid/hardware/display/DisplayManager$DisplayListener;", "onDisplayAdded", "", "displayId", "", "onDisplayRemoved", "onDisplayChanged", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaSessionController$registerDisplayWatcher$1$listener$1 implements DisplayManager.DisplayListener {
    final /* synthetic */ CinemaSessionController $this_runCatching;

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onDisplayAdded$lambda$0(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return cinemaUiState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CinemaUiState onDisplayRemoved$lambda$1(CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "it");
        return cinemaUiState;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int displayId) {
    }

    CinemaSessionController$registerDisplayWatcher$1$listener$1(CinemaSessionController cinemaSessionController) {
        this.$this_runCatching = cinemaSessionController;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int displayId) {
        CinemaSessionController.activityRejectedDisplays.remove(Integer.valueOf(displayId));
        this.$this_runCatching.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$registerDisplayWatcher$1$listener$1$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return CinemaSessionController$registerDisplayWatcher$1$listener$1.onDisplayAdded$lambda$0((CinemaUiState) obj);
            }
        });
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int displayId) {
        CinemaSessionController.activityRejectedDisplays.remove(Integer.valueOf(displayId));
        if (this.$this_runCatching.getUiState().fpFetchLivePanelUid() == displayId || CinemaSessionController.pendingSecondaryActivityDisplayId == displayId) {
            CinemaSessionController.selectPlaybackDisplay$default(this.$this_runCatching, 0, null, CinemaSessionController.floatingStageAttached, 2, null);
        } else {
            this.$this_runCatching.updateState(new Function1() { // from class: com.zcplay.ext.cinema.CinemaSessionController$registerDisplayWatcher$1$listener$1$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return CinemaSessionController$registerDisplayWatcher$1$listener$1.onDisplayRemoved$lambda$1((CinemaUiState) obj);
                }
            });
        }
    }
}
