package com.zcplay.ext.blindspot;

import android.os.Handler;
import android.os.SystemClock;
import kotlin.Metadata;

/* JADX INFO: compiled from: BlindSpotCameraController.kt */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/zcplay/ext/blindspot/BlindSpotCameraController$staleFrameCheck$1", "Ljava/lang/Runnable;", "run", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotCameraController$staleFrameCheck$1 implements Runnable {
    final /* synthetic */ BlindSpotCameraController this$0;

    BlindSpotCameraController$staleFrameCheck$1(BlindSpotCameraController blindSpotCameraController) {
        this.this$0 = blindSpotCameraController;
    }

    @Override // java.lang.Runnable
    public void run() {
        final BlindSpotPreviewSession blindSpotPreviewSession = this.this$0.previewSession;
        if (blindSpotPreviewSession == null || this.this$0.closed || this.this$0.pausedForHandoff || blindSpotPreviewSession.getFirstFrameAtMs() == 0 || blindSpotPreviewSession.getGeneration() != this.this$0.getCameraGeneration()) {
            return;
        }
        long jElapsedRealtime = 500 - (SystemClock.elapsedRealtime() - this.this$0.lastFrameAtMs);
        if (jElapsedRealtime > 0) {
            this.this$0.uiHandler.postDelayed(this, jElapsedRealtime);
            return;
        }
        this.this$0.stageView.getRenderer().fpConcealUnavailableOrigin();
        Handler camHandler = this.this$0.getCamHandler();
        final BlindSpotCameraController blindSpotCameraController = this.this$0;
        camHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$staleFrameCheck$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotCameraController$staleFrameCheck$1.run$lambda$1(blindSpotCameraController, blindSpotPreviewSession, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$1(final BlindSpotCameraController blindSpotCameraController, final BlindSpotPreviewSession blindSpotPreviewSession, final BlindSpotCameraController$staleFrameCheck$1 blindSpotCameraController$staleFrameCheck$1) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || blindSpotCameraController.previewSession != blindSpotPreviewSession || blindSpotPreviewSession.getGeneration() != blindSpotCameraController.getCameraGeneration()) {
            return;
        }
        if (SystemClock.elapsedRealtime() - blindSpotCameraController.lastFrameAtMs < 500) {
            blindSpotCameraController.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotCameraController$staleFrameCheck$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BlindSpotCameraController$staleFrameCheck$1.run$lambda$1$lambda$0(blindSpotCameraController, blindSpotPreviewSession, blindSpotCameraController$staleFrameCheck$1);
                }
            });
            return;
        }
        BlindSpotDiagLog.INSTANCE.i(blindSpotCameraController.host, "ZCarPlay-BlindSpotCam", "Preview stalled cam=" + blindSpotPreviewSession.getCameraId());
        blindSpotCameraController.fpYieldLens(BlindSpotPreemptReason.SINGLE_CAMERA_IN_USE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$1$lambda$0(BlindSpotCameraController blindSpotCameraController, BlindSpotPreviewSession blindSpotPreviewSession, BlindSpotCameraController$staleFrameCheck$1 blindSpotCameraController$staleFrameCheck$1) {
        if (blindSpotCameraController.closed || blindSpotCameraController.pausedForHandoff || blindSpotCameraController.previewSession != blindSpotPreviewSession || blindSpotPreviewSession.getGeneration() != blindSpotCameraController.getCameraGeneration()) {
            return;
        }
        blindSpotCameraController.stageView.revealCameraFrame();
        blindSpotCameraController.uiHandler.postDelayed(blindSpotCameraController$staleFrameCheck$1, 500L);
    }
}
