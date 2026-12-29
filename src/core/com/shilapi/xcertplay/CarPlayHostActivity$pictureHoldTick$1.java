package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/shilapi/xcertplay/CarPlayHostActivity$pictureHoldTick$1", "Ljava/lang/Runnable;", "run", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayHostActivity$pictureHoldTick$1 implements java.lang.Runnable {
    final /* synthetic */ com.shilapi.xcertplay.CarPlayHostActivity this$0;

    CarPlayHostActivity$pictureHoldTick$1(com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivity) {
        this.this$0 = carPlayHostActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.shilapi.xcertplay.media.LiveVideoCounters liveVideoCountersFpLiveVisualCounters;
        final android.widget.ImageView imageView = this.this$0.pictureHold;
        if (imageView == null) {
            return;
        }
        com.shilapi.xcertplay.media.AndroidMediaSink androidMediaSink = this.this$0.sink;
        long rendered = (androidMediaSink == null || (liveVideoCountersFpLiveVisualCounters = androidMediaSink.fpLiveVisualCounters()) == null) ? -1L : liveVideoCountersFpLiveVisualCounters.getRendered();
        long jUptimeMillis = android.os.SystemClock.uptimeMillis() - this.this$0.pictureHoldStartMillis;
        if (!com.shilapi.xcertplay.CarPlayVideoSurfaceKt.fpFinalImgDone(rendered, this.this$0.pictureHoldBaseline, jUptimeMillis, 30000L)) {
            this.this$0.mainHandler.postDelayed(this, 50L);
            return;
        }
        this.this$0.appendLog("Last picture hidden after " + jUptimeMillis + " ms (" + (jUptimeMillis > 30000 ? "timeout" : "new frame") + ")");
        imageView.animate().alpha(0.0f).setDuration(150L).withEndAction(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.CarPlayHostActivity$pictureHoldTick$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                com.shilapi.xcertplay.CarPlayHostActivity$pictureHoldTick$1.run$lambda$0(imageView);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$0(android.widget.ImageView imageView) {
        imageView.setVisibility(8);
        imageView.setImageDrawable(null);
    }
}
