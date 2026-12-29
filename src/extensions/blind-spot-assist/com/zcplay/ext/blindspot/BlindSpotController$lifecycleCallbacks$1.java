package com.zcplay.ext.blindspot;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotController.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000f"}, d2 = {"com/zcplay/ext/blindspot/BlindSpotController$lifecycleCallbacks$1", "Landroid/app/Application$ActivityLifecycleCallbacks;", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "outState", "onActivityDestroyed", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotController$lifecycleCallbacks$1 implements Application.ActivityLifecycleCallbacks {
    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    BlindSpotController$lifecycleCallbacks$1() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BlindSpotController.INSTANCE.fpMemoPeerActivity(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BlindSpotController.INSTANCE.fpMemoPeerActivity(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!BlindSpotController.INSTANCE.fpVerifySubFlipActivity(activity)) {
            BlindSpotController blindSpotController = BlindSpotController.INSTANCE;
            BlindSpotController.resumedHostActivityRef = new WeakReference(activity);
        }
        BlindSpotController.INSTANCE.fpMemoPeerActivity(activity);
        BlindSpotController.mainHandler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotController$lifecycleCallbacks$1$$ExternalSyntheticLambda1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // java.lang.Runnable
            public final void run() throws NoWhenBranchMatchedException {
                BlindSpotController$lifecycleCallbacks$1.onActivityResumed$lambda$1(activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onActivityResumed$lambda$1(Activity activity) throws NoWhenBranchMatchedException {
        if (BlindSpotController.calibrationActive) {
            return;
        }
        BlindSpotDeviceScanner.INSTANCE.invalidateCache();
        if (BlindSpotController.signalMonitor == null || !BlindSpotDeviceScanner.INSTANCE.hasCameraPermission(activity)) {
            BlindSpotController.INSTANCE.fpSyncSpecImmediate();
            return;
        }
        PluginRuntimeHost pluginRuntimeHost = BlindSpotController.runtimeHost;
        if (pluginRuntimeHost != null) {
            BlindSpotController.INSTANCE.fpReconcileKeepAliveSvcPolicy(pluginRuntimeHost, "activity-resumed");
        }
        if (BlindSpotController.calibrationActive || BlindSpotController.latestState.fpFetchLiveSide() == BlindSpotSide.NONE) {
            return;
        }
        BlindSpotController.INSTANCE.fpCommitLivePhaseOnMain(BlindSpotController.latestState, true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WeakReference weakReference = BlindSpotController.resumedHostActivityRef;
        if ((weakReference != null ? (Activity) weakReference.get() : null) == activity) {
            BlindSpotController blindSpotController = BlindSpotController.INSTANCE;
            BlindSpotController.resumedHostActivityRef = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BlindSpotCalibrationDialog.fpDismissIfOpen(activity);
        BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialogFpFetchHudEditor = BlindSpotController.INSTANCE.fpFetchHudEditor();
        if (blindSpotHudCalibrationDialogFpFetchHudEditor != null) {
            if (blindSpotHudCalibrationDialogFpFetchHudEditor.getActivity() != activity) {
                blindSpotHudCalibrationDialogFpFetchHudEditor = null;
            }
            if (blindSpotHudCalibrationDialogFpFetchHudEditor != null) {
                blindSpotHudCalibrationDialogFpFetchHudEditor.fpShutEditor();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        BlindSpotHudCalibrationDialog blindSpotHudCalibrationDialogFpFetchHudEditor = BlindSpotController.INSTANCE.fpFetchHudEditor();
        if (blindSpotHudCalibrationDialogFpFetchHudEditor != null) {
            if (blindSpotHudCalibrationDialogFpFetchHudEditor.getActivity() != activity) {
                blindSpotHudCalibrationDialogFpFetchHudEditor = null;
            }
            if (blindSpotHudCalibrationDialogFpFetchHudEditor != null) {
                blindSpotHudCalibrationDialogFpFetchHudEditor.fpShutEditor();
            }
        }
        WeakReference weakReference = BlindSpotController.resumedHostActivityRef;
        if ((weakReference != null ? (Activity) weakReference.get() : null) == activity) {
            BlindSpotController blindSpotController = BlindSpotController.INSTANCE;
            BlindSpotController.resumedHostActivityRef = null;
        }
        CollectionsKt.removeAll(BlindSpotController.liveHostActivities, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotController$lifecycleCallbacks$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BlindSpotController$lifecycleCallbacks$1.onActivityDestroyed$lambda$4(activity, (WeakReference) obj));
            }
        });
        if (BlindSpotController.activePresentationOverlayBacked) {
            return;
        }
        WeakReference weakReference2 = BlindSpotController.activePresentationOwnerRef;
        if ((weakReference2 != null ? (Activity) weakReference2.get() : null) == activity) {
            BlindSpotController.INSTANCE.fpOpDismissPresentationOnly(BlindSpotController.mirrorWindowKeptAlive);
            BlindSpotController.INSTANCE.fpQueueDestSync();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onActivityDestroyed$lambda$4(Activity activity, WeakReference weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "it");
        return weakReference.get() == null || weakReference.get() == activity;
    }
}
