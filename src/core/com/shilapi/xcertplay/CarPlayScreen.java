package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayScreen.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\u000f\u001a\u0004\u0018\u00010\bJ\u0018\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\bJ\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\bJ\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayScreen;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "TAG", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "open", "Ljava/lang/ref/WeakReference;", "Lcom/shilapi/xcertplay/CarPlayHostActivity;", "target", "Ljava/lang/Class;", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "current", "preferred", "forwarded", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "screen", "destroyed", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "closeIfElsewhere", "report", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayScreen {
    public static final com.shilapi.xcertplay.CarPlayScreen INSTANCE = new com.shilapi.xcertplay.CarPlayScreen();
    private static final java.lang.String TAG = "DiPlay";
    private static volatile java.lang.ref.WeakReference<com.shilapi.xcertplay.CarPlayHostActivity> open;

    private CarPlayScreen() {
    }

    public final java.lang.Class<? extends com.shilapi.xcertplay.CarPlayHostActivity> target(android.content.Context context) {
        java.lang.Class cls;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivityCurrent = current();
        return (carPlayHostActivityCurrent == null || (cls = carPlayHostActivityCurrent.getClass()) == null) ? fpOpPreferred(context) : cls;
    }

    public final android.content.Intent intent(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return new android.content.Intent(context, target(context));
    }

    public final com.shilapi.xcertplay.CarPlayHostActivity current() {
        com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivity;
        java.lang.ref.WeakReference<com.shilapi.xcertplay.CarPlayHostActivity> weakReference = open;
        if (weakReference == null || (carPlayHostActivity = weakReference.get()) == null || carPlayHostActivity.isFinishing() || carPlayHostActivity.isDestroyed()) {
            return null;
        }
        return carPlayHostActivity;
    }

    private final java.lang.Class<? extends com.shilapi.xcertplay.CarPlayHostActivity> fpOpPreferred(android.content.Context context) {
        return com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullAutoStreamSameJob(context) ? com.shilapi.xcertplay.SameTaskCarPlayHostActivity.class : com.shilapi.xcertplay.CarPlayHostActivity.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean forwarded(com.shilapi.xcertplay.CarPlayHostActivity screen) {
        java.lang.Class<?> clsFpOpPreferred;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(screen, "screen");
        com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivityCurrent = current();
        if (carPlayHostActivityCurrent == null || (clsFpOpPreferred = carPlayHostActivityCurrent.getClass()) == null) {
            clsFpOpPreferred = fpOpPreferred((android.content.Context) screen);
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(clsFpOpPreferred, screen.getClass())) {
            com.shilapi.xcertplay.DiagnosticLog.i(TAG, "CarPlay screen " + screen.getClass().getSimpleName() + " forwarded to " + clsFpOpPreferred.getSimpleName());
            android.content.Intent flags = new android.content.Intent(screen.getIntent()).setClass((android.content.Context) screen, clsFpOpPreferred).setFlags(0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(flags, "setFlags(...)");
            if (com.shilapi.xcertplay.OwnScreenStart.start$default(com.shilapi.xcertplay.OwnScreenStart.INSTANCE, (android.app.Activity) screen, flags, null, 4, null) || carPlayHostActivityCurrent != null) {
                if (screen.isTaskRoot()) {
                    screen.finishAndRemoveTask();
                    return true;
                }
                screen.finish();
                return true;
            }
        }
        open = new java.lang.ref.WeakReference<>(screen);
        return false;
    }

    public final void fpOpDestroyed(com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivity) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(carPlayHostActivity, "screen");
        java.lang.ref.WeakReference<com.shilapi.xcertplay.CarPlayHostActivity> weakReference = open;
        if ((weakReference != null ? weakReference.get() : null) == carPlayHostActivity) {
            open = null;
        }
    }

    public final boolean fpShutIfElsewhere(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivityCurrent = current();
        if (carPlayHostActivityCurrent == null || kotlin.jvm.internal.Intrinsics.areEqual(carPlayHostActivityCurrent.getClass(), fpOpPreferred(context))) {
            return false;
        }
        if (carPlayHostActivityCurrent instanceof com.shilapi.xcertplay.SameTaskCarPlayHostActivity) {
            carPlayHostActivityCurrent.finish();
            return true;
        }
        carPlayHostActivityCurrent.finishAndRemoveTask();
        return true;
    }

    public final java.lang.String report(android.content.Context context) {
        java.lang.Object obj;
        android.view.View decorView;
        android.view.Display display;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("sameTask=" + com.shilapi.xcertplay.AirPlayPersistence.INSTANCE.fpPullAutoStreamSameJob(context));
        com.shilapi.xcertplay.CarPlayHostActivity carPlayHostActivityCurrent = INSTANCE.current();
        if (carPlayHostActivityCurrent == null) {
            sb.append(" open=none");
        } else {
            sb.append(" open=" + carPlayHostActivityCurrent.getClass().getSimpleName() + " task=" + carPlayHostActivityCurrent.getTaskId());
            try {
                kotlin.Result.Companion companion = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(java.lang.Boolean.valueOf(carPlayHostActivityCurrent.isTaskRoot()));
            } catch (java.lang.Throwable th) {
                kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
            }
            java.lang.Integer numValueOf = null;
            if (kotlin.Result.isFailure-impl(obj)) {
                obj = null;
            }
            sb.append(" taskRoot=" + obj);
            sb.append(" multiWindow=" + carPlayHostActivityCurrent.isInMultiWindowMode());
            android.view.Window window = carPlayHostActivityCurrent.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null && (display = decorView.getDisplay()) != null) {
                numValueOf = java.lang.Integer.valueOf(display.getDisplayId());
            }
            sb.append(" display=" + numValueOf);
        }
        return sb.toString();
    }
}
