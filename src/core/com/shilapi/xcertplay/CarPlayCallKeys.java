package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayCallKeys.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayCallKeys;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "onKey", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "keyCode", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "down", "controller", "Lcom/shilapi/xcertplay/orchestration/CarPlayController;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayCallKeys {
    public static final com.shilapi.xcertplay.CarPlayCallKeys INSTANCE = new com.shilapi.xcertplay.CarPlayCallKeys();

    /* JADX INFO: compiled from: CarPlayCallKeys.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.values().length];
            try {
                iArr[com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.PASS.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.CONSUME.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.ANSWER.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.Action.END.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private CarPlayCallKeys() {
    }

    public static /* synthetic */ boolean onKey$default(com.shilapi.xcertplay.CarPlayCallKeys carPlayCallKeys, android.content.Context context, int i, boolean z, com.shilapi.xcertplay.orchestration.CarPlayController carPlayController, int i2, java.lang.Object obj) {
        if ((i2 & 8) != 0) {
            com.shilapi.xcertplay.CarPlayBackgroundSession.Snapshot snapshot = com.shilapi.xcertplay.CarPlayBackgroundSession.INSTANCE.snapshot();
            carPlayController = snapshot != null ? snapshot.getController() : null;
        }
        return carPlayCallKeys.onKey(context, i, z, carPlayController);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean onKey(android.content.Context context, int keyCode, boolean down, com.shilapi.xcertplay.orchestration.CarPlayController controller) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        boolean z = false;
        if (!com.shilapi.xcertplay.hud.CarAudioSettings.INSTANCE.callControls(context)) {
            return false;
        }
        int i = com.shilapi.xcertplay.CarPlayCallKeys.WhenMappings.$EnumSwitchMapping$0[com.shilapi.xcertplay.hud.CarPlayCallKeyPolicy.INSTANCE.onKey(keyCode, down, com.shilapi.xcertplay.hud.NavigationOutputs.INSTANCE.carPlayCall(), (controller != null ? controller.activeAirPlaySessionToken() : null) != null).ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    throw new kotlin.NoWhenBranchMatchedException();
                }
                if (controller != null && controller.endCall()) {
                    z = true;
                }
                com.shilapi.xcertplay.DiagnosticLog.i("ZCarPlay-CallKeys", "end sent=" + z);
                return true;
            }
            if (controller != null && controller.answerCall()) {
                z = true;
            }
            com.shilapi.xcertplay.DiagnosticLog.i("ZCarPlay-CallKeys", "answer sent=" + z);
        }
        return true;
    }
}
