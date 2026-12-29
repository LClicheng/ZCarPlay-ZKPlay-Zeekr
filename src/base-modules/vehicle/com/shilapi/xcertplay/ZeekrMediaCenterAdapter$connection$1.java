package com.shilapi.xcertplay;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZeekrMediaCenterAdapter.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000b"}, d2 = {"com/shilapi/xcertplay/ZeekrMediaCenterAdapter$connection$1", "Landroid/content/ServiceConnection;", "onServiceConnected", "", "name", "Landroid/content/ComponentName;", "service", "Landroid/os/IBinder;", "onServiceDisconnected", "onBindingDied", "onNullBinding", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeekrMediaCenterAdapter$connection$1 implements ServiceConnection {
    final /* synthetic */ ZeekrMediaCenterAdapter this$0;

    ZeekrMediaCenterAdapter$connection$1(ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) {
        this.this$0 = zeekrMediaCenterAdapter;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, final IBinder service) {
        final ZeekrMediaCenterAdapter zeekrMediaCenterAdapter = this.this$0;
        zeekrMediaCenterAdapter.submit(new Function0() { // from class: com.shilapi.xcertplay.ZeekrMediaCenterAdapter$connection$1$$ExternalSyntheticLambda0
            public final Object invoke() {
                return ZeekrMediaCenterAdapter$connection$1.onServiceConnected$lambda$0(service, zeekrMediaCenterAdapter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onServiceConnected$lambda$0(IBinder iBinder, ZeekrMediaCenterAdapter zeekrMediaCenterAdapter) throws RemoteException, ZeekrServiceRejected {
        if (iBinder != null) {
            zeekrMediaCenterAdapter.supportBinder = iBinder;
            iBinder.linkToDeath(zeekrMediaCenterAdapter.death, 0);
            if (Intrinsics.areEqual(iBinder.getInterfaceDescriptor(), ZeekrMediaCenterProtocol.SERVICE)) {
                zeekrMediaCenterAdapter.fpEnrollPeer(iBinder);
            } else {
                ZeekrMediaCenterProtocol.INSTANCE.fpOpAcquireApi(iBinder, zeekrMediaCenterAdapter.apiCallback);
            }
            return Unit.INSTANCE;
        }
        ZeekrMediaCenterAdapter.fail$default(zeekrMediaCenterAdapter, "null-service", null, 2, null);
        return Unit.INSTANCE;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        ZeekrMediaCenterAdapter.fail$default(this.this$0, null, null, 3, null);
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName name) {
        ZeekrMediaCenterAdapter.fail$default(this.this$0, null, null, 3, null);
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName name) {
        ZeekrMediaCenterAdapter.fail$default(this.this$0, null, null, 3, null);
    }
}
