package com.shilapi.xcertplay;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.geely.lib.oneosapi.input.IInputListener;
import com.geely.lib.oneosapi.input.IInputManager;
import com.zcplay.plugin.sdk.PluginRegistry;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: GeelyWheelKeys.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/shilapi/xcertplay/GeelyWheelKeys$connection$1", "Landroid/content/ServiceConnection;", "onServiceConnected", "", "name", "Landroid/content/ComponentName;", "service", "Landroid/os/IBinder;", "onServiceDisconnected", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeelyWheelKeys$connection$1 implements ServiceConnection {
    GeelyWheelKeys$connection$1() {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        Object obj;
        Context context = GeelyWheelKeys.appContext;
        if (context == null) {
            return;
        }
        IInputManager iInputManagerAsInterface = IInputManager.Stub.asInterface(service);
        IInputListener iInputListener = new IInputListener.Stub() { // from class: com.shilapi.xcertplay.GeelyWheelKeys$connection$1$onServiceConnected$registered$1
            public void onDoubleClick(int keyCode, int softKeyFunction) {
            }

            public void onKeyCodeEvent(int keyCode, int event, int softKeyFunction) {
            }

            public void onShortClick(int keyCode, int softKeyFunction) {
                if (PluginRegistry.INSTANCE.dispatchWheelKey(keyCode, false)) {
                    return;
                }
                GeelyWheelKeys.INSTANCE.forward(keyCode);
            }

            public void onHoldingPressStarted(int keyCode, int softKeyFunction) {
                int i;
                switch (keyCode) {
                    case GeelyWheelKeyCodes.KEY_NEXT /* 200087 */:
                        i = 7;
                        break;
                    case GeelyWheelKeyCodes.KEY_PREVIOUS /* 200088 */:
                        i = 8;
                        break;
                    default:
                        return;
                }
                synchronized (GeelyWheelKeys.INSTANCE) {
                    if (GeelyWheelKeys.listener == this) {
                        GeelyWheelKeys.INSTANCE.fpLaunchHold(i);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }

            public void onHoldingPressStopped(int keyCode, int softKeyFunction) {
                switch (keyCode) {
                    case GeelyWheelKeyCodes.KEY_NEXT /* 200087 */:
                    case GeelyWheelKeyCodes.KEY_PREVIOUS /* 200088 */:
                        synchronized (GeelyWheelKeys.INSTANCE) {
                            if (GeelyWheelKeys.listener == this) {
                                GeelyWheelKeys.INSTANCE.fpHaltHoldLocked(true);
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                        return;
                    default:
                        return;
                }
            }

            public void onLongPressTriggered(int keyCode, int softKeyFunction) {
                DiagnosticLog.i("DiPlay-GeelyWheel", "long press key=" + keyCode + " func=" + softKeyFunction);
                if (!PluginRegistry.INSTANCE.dispatchWheelKey(keyCode, true) && keyCode == 200231) {
                    DiagnosticLog.i("DiPlay-GeelyWheel", "Siri requested=" + CarPlayMediaKeys.INSTANCE.onExternalSiriKey$common());
                }
            }
        };
        synchronized (GeelyWheelKeys.INSTANCE) {
            GeelyWheelKeys geelyWheelKeys = GeelyWheelKeys.INSTANCE;
            GeelyWheelKeys.manager = iInputManagerAsInterface;
            GeelyWheelKeys geelyWheelKeys2 = GeelyWheelKeys.INSTANCE;
            GeelyWheelKeys.listener = iInputListener;
            Unit unit = Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.Companion;
            GeelyWheelKeys$connection$1 geelyWheelKeys$connection$1 = this;
            boolean zLoadCarBluetoothAudio = AirPlayPersistence.INSTANCE.loadCarBluetoothAudio(context);
            int[] iArrFpOpRegisteredCodes = GeelyWheelKeyCodes.INSTANCE.fpOpRegisteredCodes(zLoadCarBluetoothAudio);
            if (zLoadCarBluetoothAudio) {
                DiagnosticLog.i("DiPlay-GeelyWheel", "car Bluetooth audio on: media keys pass to the head unit, only the Siri key is wired");
            }
            iInputManagerAsInterface.registerListener(iInputListener, context.getPackageName(), iArrFpOpRegisteredCodes);
            obj = Result.constructor-impl(iArrFpOpRegisteredCodes);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            DiagnosticLog.i("DiPlay-GeelyWheel", "registered for wheel key codes=" + ArraysKt.joinToString$default((int[]) obj, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            DiagnosticLog.w("DiPlay-GeelyWheel", "registerListener failed", th2);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        boolean z;
        synchronized (GeelyWheelKeys.INSTANCE) {
            z = true;
            GeelyWheelKeys.INSTANCE.fpHaltHoldLocked(true);
            GeelyWheelKeys geelyWheelKeys = GeelyWheelKeys.INSTANCE;
            GeelyWheelKeys.manager = null;
            GeelyWheelKeys geelyWheelKeys2 = GeelyWheelKeys.INSTANCE;
            GeelyWheelKeys.listener = null;
            if (GeelyWheelKeys.appContext == null) {
                z = false;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (z) {
            GeelyWheelKeys.handler.postDelayed(new Runnable() { // from class: com.shilapi.xcertplay.GeelyWheelKeys$connection$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    GeelyWheelKeys$connection$1.onServiceDisconnected$lambda$6();
                }
            }, 3000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onServiceDisconnected$lambda$6() {
        synchronized (GeelyWheelKeys.INSTANCE) {
            if (GeelyWheelKeys.appContext != null && GeelyWheelKeys.manager == null) {
                GeelyWheelKeys geelyWheelKeys = GeelyWheelKeys.INSTANCE;
                GeelyWheelKeys.bound = false;
                GeelyWheelKeys.INSTANCE.fpWireLocked();
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
