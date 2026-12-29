package com.shilapi.xcertplay;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZeekrMediaCenterAdapter.kt */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/shilapi/xcertplay/ZeekrMediaCenterAdapter$wheelReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrMediaCenterAdapter$wheelReceiver$1 extends BroadcastReceiver {
    final /* synthetic */ ZeekrMediaCenterAdapter this$0;

    ZeekrMediaCenterAdapter$wheelReceiver$1(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        this.this$0 = zeekrMediaCenterAdapter;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Object obj;
        if (this.this$0.disabled.get() || this.this$0.closed.get()) {
            return;
        }
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, ZeekrMediaCenterProtocol.DIM_CONTROL_ACTION)) {
            final ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                ZeekrMediaCenterAdapter$wheelReceiver$1 zeekrMediaCenterAdapter$wheelReceiver$1 = this;
                final int intExtra = intent.getIntExtra(ZeekrMediaCenterProtocol.DIM_CONTROL_TYPE, -1);
                Integer numFpAxleCommand = ZeekrMediaCenterProtocol.INSTANCE.fpAxleCommand(intExtra);
                if (numFpAxleCommand == null) {
                    return;
                }
                final int iIntValue = numFpAxleCommand.intValue();
                MediaIntegrationDiagnostics.recordInput$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-dim-input", "type=" + intExtra + " received", (Throwable) null, 4, (Object) null);
                zeekrMediaCenterAdapter.submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$wheelReceiver$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ZeekrMediaCenterAdapter$wheelReceiver$1.onReceive$lambda$1$lambda$0(zeekrMediaCenterAdapter, iIntValue, intExtra);
                    }
                });
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                MediaIntegrationDiagnostics.INSTANCE.record("zeekr-dim-input", "receive-failed", th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onReceive$lambda$1$lambda$0(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter, int i, int i2) {
        IBinder iBinder = zeekrMediaCenterAdapter.api;
        IBinder iBinder2 = zeekrMediaCenterAdapter.token;
        if (Intrinsics.areEqual((iBinder == null || iBinder2 == null || zeekrMediaCenterAdapter.requestedPlayRevision == 0) ? null : ZeekrMediaCenterProtocol.INSTANCE.fpActiveSelPeer(iBinder, iBinder2), zeekrMediaCenterAdapter.app.getPackageName())) {
            ZeekrMediaCenterAdapter.enqueueControl$default(zeekrMediaCenterAdapter, i, "dim-broadcast type=" + i2, null, 0, 12, null);
        } else {
            MediaIntegrationDiagnostics.recordInput$default(MediaIntegrationDiagnostics.INSTANCE, "zeekr-dim-input", "type=" + i2 + " ignored=not-owner", (Throwable) null, 4, (Object) null);
        }
        return Unit.INSTANCE;
    }
}
