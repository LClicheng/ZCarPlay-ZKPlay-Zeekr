package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/shilapi/xcertplay/DiPlayActivity$resetWirelessGroup$1$1", "Landroid/net/wifi/p2p/WifiP2pManager$ActionListener;", "onSuccess", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onFailure", "reason", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiPlayActivity$resetWirelessGroup$1$1 implements android.net.wifi.p2p.WifiP2pManager.ActionListener {
    final /* synthetic */ android.net.wifi.p2p.WifiP2pManager.Channel $channel;
    final /* synthetic */ android.net.wifi.p2p.WifiP2pManager $manager;
    final /* synthetic */ com.shilapi.xcertplay.DiPlayActivity this$0;

    DiPlayActivity$resetWirelessGroup$1$1(android.net.wifi.p2p.WifiP2pManager wifiP2pManager, android.net.wifi.p2p.WifiP2pManager.Channel channel, com.shilapi.xcertplay.DiPlayActivity diPlayActivity) {
        this.$manager = wifiP2pManager;
        this.$channel = channel;
        this.this$0 = diPlayActivity;
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onSuccess() {
        onSuccess$waitUntilRemoved(this.$manager, this.$channel, this.this$0, android.os.SystemClock.elapsedRealtime() + ((long) 4000));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$waitUntilRemoved(final android.net.wifi.p2p.WifiP2pManager wifiP2pManager, final android.net.wifi.p2p.WifiP2pManager.Channel channel, final com.shilapi.xcertplay.DiPlayActivity diPlayActivity, final long j) {
        wifiP2pManager.requestGroupInfo(channel, new android.net.wifi.p2p.WifiP2pManager.GroupInfoListener() { // from class: com.shilapi.xcertplay.DiPlayActivity$resetWirelessGroup$1$1$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.net.wifi.p2p.WifiP2pManager.GroupInfoListener
            public final void onGroupInfoAvailable(android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) throws kotlin.NoWhenBranchMatchedException, java.io.IOException {
                com.shilapi.xcertplay.DiPlayActivity$resetWirelessGroup$1$1.onSuccess$waitUntilRemoved$lambda$1(channel, diPlayActivity, j, wifiP2pManager, wifiP2pGroup);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onSuccess$waitUntilRemoved$lambda$1(final android.net.wifi.p2p.WifiP2pManager.Channel channel, final com.shilapi.xcertplay.DiPlayActivity diPlayActivity, final long j, final android.net.wifi.p2p.WifiP2pManager wifiP2pManager, android.net.wifi.p2p.WifiP2pGroup wifiP2pGroup) throws kotlin.NoWhenBranchMatchedException, java.io.IOException {
        if (wifiP2pGroup == null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(channel);
            com.shilapi.xcertplay.compat.PlatformCompatKt.fpShutCompat(channel);
            if (diPlayActivity.isFinishing() || diPlayActivity.isDestroyed()) {
                return;
            }
            diPlayActivity.connect(true);
            return;
        }
        if (android.os.SystemClock.elapsedRealtime() < j) {
            diPlayActivity.handler.postDelayed(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.DiPlayActivity$resetWirelessGroup$1$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    com.shilapi.xcertplay.DiPlayActivity$resetWirelessGroup$1$1.onSuccess$waitUntilRemoved(wifiP2pManager, channel, diPlayActivity, j);
                }
            }, 200L);
            return;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(channel);
        com.shilapi.xcertplay.compat.PlatformCompatKt.fpShutCompat(channel);
        java.lang.String string = diPlayActivity.getString(com.shilapi.xcertplay.host.R.string.wi_fi_direct_is_still_busy_close_the_other_projection_app);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        diPlayActivity.toast(string);
    }

    @Override // android.net.wifi.p2p.WifiP2pManager.ActionListener
    public void onFailure(int reason) {
        android.net.wifi.p2p.WifiP2pManager.Channel channel = this.$channel;
        kotlin.jvm.internal.Intrinsics.checkNotNull(channel);
        com.shilapi.xcertplay.compat.PlatformCompatKt.fpShutCompat(channel);
        com.shilapi.xcertplay.DiPlayActivity diPlayActivity = this.this$0;
        java.lang.String string = diPlayActivity.getString(com.shilapi.xcertplay.host.R.string.could_not_reset_wi_fi_direct_close_the_other_projection_ap);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        diPlayActivity.toast(string);
    }
}
