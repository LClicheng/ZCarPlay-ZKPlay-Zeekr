package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayMediaKeys.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0082\u0001\u0012#\b\u0002\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012\u001c\b\u0002\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\n\u00126\u0010\r\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\bH\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\u001a\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u0016R)\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\r\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayMediaCallback;", "Landroid/support/v4/media/session/MediaSessionCompat$Callback;", "notUsed", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/ParameterName;", "name", "source", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "customAction", "Lkotlin/Function2;", "Landroid/os/Bundle;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "send", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "index", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "onMediaButtonEvent", "mediaButtonIntent", "Landroid/content/Intent;", "onPlay", "onPause", "onSkipToNext", "onSkipToPrevious", "onFastForward", "onRewind", "onStop", "onCustomAction", "action", "extras", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayMediaCallback extends android.support.v4.media.session.MediaSessionCompat.Callback {
    private final kotlin.jvm.functions.Function2<java.lang.String, android.os.Bundle, java.lang.Boolean> customAction;
    private final kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> notUsed;
    private final kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> send;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(java.lang.String str, android.os.Bundle bundle) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "<unused var>");
        return false;
    }

    public /* synthetic */ CarPlayMediaCallback(kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function2 function3, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new kotlin.jvm.functions.Function1() { // from class: com.shilapi.xcertplay.CarPlayMediaCallback$$ExternalSyntheticLambda0
            public final java.lang.Object invoke(java.lang.Object obj) {
                return com.shilapi.xcertplay.CarPlayMediaCallback._init_$lambda$0((java.lang.String) obj);
            }
        } : function1, (i & 2) != 0 ? new kotlin.jvm.functions.Function2() { // from class: com.shilapi.xcertplay.CarPlayMediaCallback$$ExternalSyntheticLambda1
            public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                return java.lang.Boolean.valueOf(com.shilapi.xcertplay.CarPlayMediaCallback._init_$lambda$1((java.lang.String) obj, (android.os.Bundle) obj2));
            }
        } : function2, function3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit _init_$lambda$0(java.lang.String str) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, com.shilapi.xcertplay.AppLocale.ITALIAN);
        return kotlin.Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CarPlayMediaCallback(kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> function1, kotlin.jvm.functions.Function2<? super java.lang.String, ? super android.os.Bundle, java.lang.Boolean> function2, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> function3) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "notUsed");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function2, "customAction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function3, "send");
        this.notUsed = function1;
        this.customAction = function2;
        this.send = function3;
    }

    public boolean onMediaButtonEvent(android.content.Intent mediaButtonIntent) {
        android.view.KeyEvent keyEvent;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(mediaButtonIntent, "mediaButtonIntent");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(mediaButtonIntent.getAction(), "android.intent.action.MEDIA_BUTTON") || (keyEvent = (android.view.KeyEvent) mediaButtonIntent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null) {
            return false;
        }
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "key action=" + keyEvent.getAction() + " code=" + keyEvent.getKeyCode() + " repeat=" + keyEvent.getRepeatCount(), null, 4, null);
        boolean z = keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0;
        java.lang.Integer numFpForTokCode = com.shilapi.xcertplay.airplay.CarPlayMediaButton.INSTANCE.fpForTokCode(keyEvent.getKeyCode());
        if (numFpForTokCode == null) {
            if (z) {
                kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> function1 = this.notUsed;
                java.lang.String strKeyCodeToString = android.view.KeyEvent.keyCodeToString(keyEvent.getKeyCode());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strKeyCodeToString, "keyCodeToString(...)");
                function1.invoke(strKeyCodeToString);
            }
            return super.onMediaButtonEvent(mediaButtonIntent);
        }
        if (!com.shilapi.xcertplay.airplay.CarPlayMediaButton.INSTANCE.fpVerifyJumpTok(keyEvent.getKeyCode())) {
            if (z) {
                kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> function2 = this.send;
                java.lang.String strKeyCodeToString2 = android.view.KeyEvent.keyCodeToString(keyEvent.getKeyCode());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strKeyCodeToString2, "keyCodeToString(...)");
                function2.invoke(numFpForTokCode, strKeyCodeToString2);
            }
            return true;
        }
        int action = keyEvent.getAction();
        if (action == 0) {
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.String, kotlin.Unit> function3 = this.send;
            java.lang.String strKeyCodeToString3 = android.view.KeyEvent.keyCodeToString(keyEvent.getKeyCode());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(strKeyCodeToString3, "keyCodeToString(...)");
            function3.invoke(numFpForTokCode, strKeyCodeToString3);
        } else if (action == 1) {
            this.send.invoke(0, android.view.KeyEvent.keyCodeToString(keyEvent.getKeyCode()) + "_UP");
        }
        return true;
    }

    public void onPlay() {
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "onPlay", null, 4, null);
        this.send.invoke(1, "play");
    }

    public void onPause() {
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "onPause", null, 4, null);
        this.send.invoke(2, com.shilapi.xcertplay.network.WifiScanPauseMain.PAUSE);
    }

    public void onSkipToNext() {
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "onSkipToNext", null, 4, null);
        this.send.invoke(4, "next");
    }

    public void onSkipToPrevious() {
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "onSkipToPrevious", null, 4, null);
        this.send.invoke(5, "previous");
    }

    public void onFastForward() {
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "onFastForward", null, 4, null);
        this.send.invoke(7, "fast-forward");
    }

    public void onRewind() {
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "onRewind", null, 4, null);
        this.send.invoke(8, "rewind");
    }

    public void onStop() {
        com.shilapi.xcertplay.MediaIntegrationDiagnostics.recordInput$default(com.shilapi.xcertplay.MediaIntegrationDiagnostics.INSTANCE, "standard-input", "onStop", null, 4, null);
        this.send.invoke(2, "stop");
    }

    public void onCustomAction(java.lang.String action, android.os.Bundle extras) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        if (((java.lang.Boolean) this.customAction.invoke(action, extras)).booleanValue()) {
            return;
        }
        super.onCustomAction(action, extras);
    }
}
