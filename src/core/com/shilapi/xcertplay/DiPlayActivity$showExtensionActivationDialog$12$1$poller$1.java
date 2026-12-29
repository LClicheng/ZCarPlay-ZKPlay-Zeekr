package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayActivity.kt */
@kotlin.Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/shilapi/xcertplay/DiPlayActivity$showExtensionActivationDialog$12$1$poller$1", "Ljava/lang/Runnable;", "run", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiPlayActivity$showExtensionActivationDialog$12$1$poller$1 implements java.lang.Runnable {
    final /* synthetic */ android.content.Context $app;
    final /* synthetic */ android.app.AlertDialog $dialog;
    final /* synthetic */ kotlin.jvm.internal.Ref.BooleanRef $dialogOpen;
    final /* synthetic */ java.lang.String $extId;
    final /* synthetic */ java.lang.String $sessionToken;
    final /* synthetic */ com.shilapi.xcertplay.DiPlayActivity this$0;

    DiPlayActivity$showExtensionActivationDialog$12$1$poller$1(kotlin.jvm.internal.Ref.BooleanRef booleanRef, com.shilapi.xcertplay.DiPlayActivity diPlayActivity, android.content.Context context, java.lang.String str, android.app.AlertDialog alertDialog, java.lang.String str2) {
        this.$dialogOpen = booleanRef;
        this.this$0 = diPlayActivity;
        this.$app = context;
        this.$sessionToken = str;
        this.$dialog = alertDialog;
        this.$extId = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.$dialogOpen.element || this.this$0.isDestroyed()) {
            return;
        }
        final android.content.Context context = this.$app;
        final java.lang.String str = this.$sessionToken;
        final com.shilapi.xcertplay.DiPlayActivity diPlayActivity = this.this$0;
        final kotlin.jvm.internal.Ref.BooleanRef booleanRef = this.$dialogOpen;
        final android.app.AlertDialog alertDialog = this.$dialog;
        final java.lang.String str2 = this.$extId;
        new java.lang.Thread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.DiPlayActivity$showExtensionActivationDialog$12$1$poller$1$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws kotlin.NoWhenBranchMatchedException, java.io.UnsupportedEncodingException {
                com.shilapi.xcertplay.DiPlayActivity$showExtensionActivationDialog$12$1$poller$1.run$lambda$1(context, str, diPlayActivity, booleanRef, alertDialog, str2, this);
            }
        }, "zcplay-ext-pair-poll").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void run$lambda$1(android.content.Context context, java.lang.String str, final com.shilapi.xcertplay.DiPlayActivity diPlayActivity, final kotlin.jvm.internal.Ref.BooleanRef booleanRef, final android.app.AlertDialog alertDialog, final java.lang.String str2, final com.shilapi.xcertplay.DiPlayActivity$showExtensionActivationDialog$12$1$poller$1 diPlayActivity$showExtensionActivationDialog$12$1$poller$1) throws kotlin.NoWhenBranchMatchedException, java.io.UnsupportedEncodingException {
        com.shilapi.xcertplay.media.ExtensionStoreClient extensionStoreClient = com.shilapi.xcertplay.media.ExtensionStoreClient.INSTANCE;
        kotlin.jvm.internal.Intrinsics.checkNotNull(context);
        final com.shilapi.xcertplay.media.ExtensionStoreClient.Result<kotlin.Pair<java.lang.String, com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket>> resultFpSamplePairSess = extensionStoreClient.fpSamplePairSess(context, str);
        diPlayActivity.runOnUiThread(new java.lang.Runnable() { // from class: com.shilapi.xcertplay.DiPlayActivity$showExtensionActivationDialog$12$1$poller$1$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws kotlin.NoWhenBranchMatchedException, java.io.IOException {
                com.shilapi.xcertplay.DiPlayActivity$showExtensionActivationDialog$12$1$poller$1.run$lambda$1$lambda$0(booleanRef, diPlayActivity, resultFpSamplePairSess, alertDialog, str2, diPlayActivity$showExtensionActivationDialog$12$1$poller$1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void run$lambda$1$lambda$0(kotlin.jvm.internal.Ref.BooleanRef booleanRef, com.shilapi.xcertplay.DiPlayActivity diPlayActivity, com.shilapi.xcertplay.media.ExtensionStoreClient.Result result, android.app.AlertDialog alertDialog, java.lang.String str, com.shilapi.xcertplay.DiPlayActivity$showExtensionActivationDialog$12$1$poller$1 diPlayActivity$showExtensionActivationDialog$12$1$poller$1) throws kotlin.NoWhenBranchMatchedException, java.io.IOException {
        if (!booleanRef.element || diPlayActivity.isDestroyed()) {
            return;
        }
        if (result instanceof com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) {
            kotlin.Pair pair = (kotlin.Pair) ((com.shilapi.xcertplay.media.ExtensionStoreClient.Result.Ok) result).getValue();
            java.lang.String str2 = (java.lang.String) pair.component1();
            com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket downloadTicket = (com.shilapi.xcertplay.media.ExtensionStoreClient.DownloadTicket) pair.component2();
            if (kotlin.jvm.internal.Intrinsics.areEqual(str2, "activated") && downloadTicket != null) {
                com.shilapi.xcertplay.DiPlayActivity.showExtensionActivationDialog$stopPolling(booleanRef, diPlayActivity);
                alertDialog.dismiss();
                diPlayActivity.fpDeployFromRepoTicket(str, downloadTicket);
                return;
            } else if (kotlin.jvm.internal.Intrinsics.areEqual(str2, "expired")) {
                com.shilapi.xcertplay.DiPlayActivity.showExtensionActivationDialog$stopPolling(booleanRef, diPlayActivity);
                return;
            }
        }
        if (booleanRef.element) {
            diPlayActivity.handler.postDelayed(diPlayActivity$showExtensionActivationDialog$12$1$poller$1, com.shilapi.xcertplay.PlaybackPositionClock.MAX_OUTPUT_LATENCY_MILLIS);
        }
    }
}
