package com.shilapi.xcertplay;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.geely.lib.oneosapi.input.IInputListener;
import com.geely.lib.oneosapi.input.IInputManager;
import com.shilapi.xcertplay.network.GeelyHeadUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeelyWheelKeys.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\b\t*\u0002\u0019!\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000eJ\u0006\u0010\u001e\u001a\u00020\u001cJ\b\u0010\u001f\u001a\u00020\u001cH\u0002J\u0010\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0016H\u0002J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u0016H\u0002J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u0010\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\"¨\u0006)"}, d2 = {"Lcom/shilapi/xcertplay/GeelyWheelKeys;", "", "<init>", "()V", "TAG", "", "INPUT_PACKAGE", "INPUT_CLASS", "RETRY_MILLIS", "", "HOLD_REPEAT_MILLIS", "handler", "Landroid/os/Handler;", "appContext", "Landroid/content/Context;", "bound", "", "manager", "Lcom/geely/lib/oneosapi/input/IInputManager;", "listener", "Lcom/geely/lib/oneosapi/input/IInputListener;", "heldSeekButton", "", "holdStartedMs", "holdRefresh", "com/shilapi/xcertplay/GeelyWheelKeys$holdRefresh$1", "Lcom/shilapi/xcertplay/GeelyWheelKeys$holdRefresh$1;", "start", "", "context", "stop", "bindLocked", "connection", "com/shilapi/xcertplay/GeelyWheelKeys$connection$1", "Lcom/shilapi/xcertplay/GeelyWheelKeys$connection$1;", "forward", "keyCode", "startHold", "seekButton", "stopHoldLocked", "notifyRelease", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeelyWheelKeys {
    private static final long HOLD_REPEAT_MILLIS = 800;
    private static final String INPUT_CLASS = "com.geely.inputservice.InputService";
    private static final String INPUT_PACKAGE = "com.geely.inputservice";
    private static final long RETRY_MILLIS = 3000;
    private static final String TAG = "DiPlay-GeelyWheel";
    private static Context appContext;
    private static boolean bound;
    private static int heldSeekButton;
    private static long holdStartedMs;
    private static IInputListener listener;
    private static IInputManager manager;
    public static final GeelyWheelKeys INSTANCE = new GeelyWheelKeys();
    private static final Handler handler = new Handler(Looper.getMainLooper());
    private static final GeelyWheelKeys$holdRefresh$1 holdRefresh = new Runnable() { // from class: com.shilapi.xcertplay.GeelyWheelKeys$holdRefresh$1
        @Override // java.lang.Runnable
        public void run() {
            synchronized (GeelyWheelKeys.INSTANCE) {
                if (GeelyWheelKeys.heldSeekButton != 0) {
                    if (GeelyWheelKeys.manager == null || SystemClock.elapsedRealtime() - GeelyWheelKeys.holdStartedMs >= 4000) {
                        GeelyWheelKeys.INSTANCE.fpHaltHoldLocked(true);
                    } else {
                        CarPlayMediaKeys.INSTANCE.onExternalMediaKey$common(GeelyWheelKeys.heldSeekButton);
                        GeelyWheelKeys.handler.postDelayed(this, 800L);
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    };
    private static final GeelyWheelKeys$connection$1 connection = new GeelyWheelKeys$connection$1();

    private GeelyWheelKeys() {
    }

    public final synchronized void start(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (GeelyHeadUnit.INSTANCE.getDetected()) {
            appContext = context.getApplicationContext();
            if (bound) {
                return;
            }
            fpWireLocked();
        }
    }

    public final synchronized void stop() {
        Context context;
        Context context2;
        String packageName;
        Unit unit;
        fpHaltHoldLocked(true);
        IInputListener iInputListener = listener;
        if (iInputListener != null && (context2 = appContext) != null && (packageName = context2.getPackageName()) != null) {
            try {
                Result.Companion companion = Result.Companion;
                IInputManager iInputManager = manager;
                if (iInputManager != null) {
                    iInputManager.unregisterListener(iInputListener, packageName);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            listener = null;
            manager = null;
            handler.removeCallbacksAndMessages(null);
            context = appContext;
            if (bound) {
                Result.Companion companion3 = Result.Companion;
                GeelyWheelKeys geelyWheelKeys = this;
                context.unbindService(connection);
                Result.constructor-impl(Unit.INSTANCE);
            }
            bound = false;
        } else {
            listener = null;
            manager = null;
            handler.removeCallbacksAndMessages(null);
            context = appContext;
            if (bound && context != null) {
                try {
                    Result.Companion companion4 = Result.Companion;
                    GeelyWheelKeys geelyWheelKeys2 = this;
                    context.unbindService(connection);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion5 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }
            bound = false;
        }
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpWireLocked() {
        Object obj;
        Context context = appContext;
        if (context == null) {
            return;
        }
        Intent component = new Intent().setComponent(new ComponentName(INPUT_PACKAGE, INPUT_CLASS));
        Intrinsics.checkNotNullExpressionValue(component, "setComponent(...)");
        try {
            Result.Companion companion = Result.Companion;
            GeelyWheelKeys geelyWheelKeys = this;
            obj = Result.constructor-impl(Boolean.valueOf(context.bindService(component, connection, 1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        bound = zBooleanValue;
        DiagnosticLog.i(TAG, "bind geely input service requested=" + zBooleanValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void forward(int keyCode) {
        int i;
        switch (keyCode) {
            case GeelyWheelKeyCodes.KEY_PLAY_PAUSE /* 200085 */:
                i = 3;
                break;
            case 200086:
            default:
                return;
            case GeelyWheelKeyCodes.KEY_NEXT /* 200087 */:
                i = 4;
                break;
            case GeelyWheelKeyCodes.KEY_PREVIOUS /* 200088 */:
                i = 5;
                break;
        }
        CarPlayMediaKeys.INSTANCE.onExternalMediaKey$common(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpLaunchHold(int i) {
        synchronized (this) {
            if (manager != null && heldSeekButton != i) {
                holdStartedMs = SystemClock.elapsedRealtime();
                heldSeekButton = i;
                CarPlayMediaKeys.INSTANCE.onExternalMediaKey$common(i);
                Handler handler2 = handler;
                GeelyWheelKeys$holdRefresh$1 geelyWheelKeys$holdRefresh$1 = holdRefresh;
                handler2.removeCallbacks(geelyWheelKeys$holdRefresh$1);
                handler2.postDelayed(geelyWheelKeys$holdRefresh$1, HOLD_REPEAT_MILLIS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpHaltHoldLocked(boolean z) {
        handler.removeCallbacks(holdRefresh);
        boolean z2 = heldSeekButton != 0;
        heldSeekButton = 0;
        if (z && z2) {
            CarPlayMediaKeys.INSTANCE.onExternalMediaKey$common(0);
        }
    }
}
