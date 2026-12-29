package com.zcplay.ext.blindspot;

import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Parcel;
import android.os.SystemClock;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0014¨\u0006\n"}, d2 = {"com/zcplay/ext/blindspot/BlindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1", "Landroid/os/Binder;", "onTransact", "", "code", "", "data", "Landroid/os/Parcel;", "reply", "flags", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1 extends Binder {
    final /* synthetic */ IBinder.DeathRecipient $deathRecipient;
    final /* synthetic */ Map<Integer, Class<?>> $methodReturnTypes;
    final /* synthetic */ int $txCarSpeed;
    final /* synthetic */ int $txUnityFunc;
    final /* synthetic */ BlindSpotSignalMonitor this$0;

    /* JADX WARN: Multi-variable type inference failed */
    BlindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1(BlindSpotSignalMonitor blindSpotSignalMonitor, IBinder.DeathRecipient deathRecipient, Map<Integer, ? extends Class<?>> map, int i, int i2) {
        this.this$0 = blindSpotSignalMonitor;
        this.$deathRecipient = deathRecipient;
        this.$methodReturnTypes = map;
        this.$txUnityFunc = i;
        this.$txCarSpeed = i2;
    }

    @Override // android.os.Binder
    protected boolean onTransact(int code, Parcel data, Parcel reply, int flags) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (code == 1598968902) {
            if (reply != null) {
                reply.writeString("com.zeekr.autopilot.library.IPilotWatcher");
            }
            return true;
        }
        if (!this.this$0.started || this.this$0.activeDeathRecipient != this.$deathRecipient) {
            if ((flags & 1) == 0 && reply != null) {
                reply.writeNoException();
                this.this$0.fpEmitBaseReturnVal(reply, this.$methodReturnTypes.get(Integer.valueOf(code)));
            }
            return true;
        }
        this.this$0.lastPilotCallbackAtMs = SystemClock.elapsedRealtime();
        try {
            data.enforceInterface("com.zeekr.autopilot.library.IPilotWatcher");
            if (code == this.$txUnityFunc) {
                final int i = data.readInt();
                final int i2 = data.readInt();
                if (data.dataAvail() >= 4) {
                    data.readInt();
                }
                if (i == 553980160 || i == 553980416) {
                    final long jElapsedRealtime = SystemClock.elapsedRealtime();
                    Handler handler = this.this$0.mainHandler;
                    final BlindSpotSignalMonitor blindSpotSignalMonitor = this.this$0;
                    final IBinder.DeathRecipient deathRecipient = this.$deathRecipient;
                    handler.post(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            BlindSpotSignalMonitor$initPilotObserverOnWorker$watcherBinder$1.onTransact$lambda$0(blindSpotSignalMonitor, deathRecipient, jElapsedRealtime, i, i2);
                        }
                    });
                }
            } else if (code == this.$txCarSpeed) {
                float fFpPilotVelMpsToKmh = BlindSpotSignalMonitorKt.fpPilotVelMpsToKmh(data.readFloat());
                if (Math.abs(fFpPilotVelMpsToKmh) <= Float.MAX_VALUE && 0.0f <= fFpPilotVelMpsToKmh && fFpPilotVelMpsToKmh <= 350.0f) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.this$0.latestPilotSpeedKmh = fFpPilotVelMpsToKmh;
                    this.this$0.lastPilotSpeedAtMs = jElapsedRealtime2;
                    if (this.this$0.signalActiveOrPending && (this.this$0.lastTelemetrySpeedAtMs <= 0 || jElapsedRealtime2 - this.this$0.lastTelemetrySpeedAtMs > 3000)) {
                        this.this$0.fpMaybeQueueLiveVelReconcile(jElapsedRealtime2);
                    }
                }
            }
            if ((flags & 1) == 0 && reply != null) {
                reply.writeNoException();
                this.this$0.fpEmitBaseReturnVal(reply, this.$methodReturnTypes.get(Integer.valueOf(code)));
            }
            return true;
        } catch (Throwable unused) {
            if ((flags & 1) == 0 && reply != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    reply.writeNoException();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onTransact$lambda$0(BlindSpotSignalMonitor blindSpotSignalMonitor, IBinder.DeathRecipient deathRecipient, long j, int i, int i2) {
        if (blindSpotSignalMonitor.started && blindSpotSignalMonitor.activeDeathRecipient == deathRecipient) {
            blindSpotSignalMonitor.fpReconcileCachedVelIntoPhaseMachine(j);
            blindSpotSignalMonitor.fpRoutePhaseIfNeeded(blindSpotSignalMonitor.stateMachine.onUnityFunctionValueChanged(i, i2, j));
        }
    }
}
