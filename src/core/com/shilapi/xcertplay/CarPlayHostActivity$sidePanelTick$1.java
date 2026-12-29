package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayHostActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/shilapi/xcertplay/CarPlayHostActivity$sidePanelTick$1", "Ljava/lang/Runnable;", "run", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayHostActivity$sidePanelTick$1 implements java.lang.Runnable {
    final /* synthetic */ com.shilapi.xcertplay.CarPlayHostActivity this$0;

    CarPlayHostActivity$sidePanelTick$1(com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivity) {
        this.this$0 = carPlayHostActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.this$0.fpSyncSidePanel();
        if (this.this$0.sidePanelShown && this.this$0.isActivityStarted) {
            this.this$0.mainHandler.postDelayed(this, 250L);
        }
    }
}
