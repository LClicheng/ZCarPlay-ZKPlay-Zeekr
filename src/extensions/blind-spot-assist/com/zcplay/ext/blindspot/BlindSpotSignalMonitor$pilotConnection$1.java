package com.zcplay.ext.blindspot;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;

/* JADX INFO: compiled from: BlindSpotSignalMonitor.kt */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000b"}, d2 = {"com/zcplay/ext/blindspot/BlindSpotSignalMonitor$pilotConnection$1", "Landroid/content/ServiceConnection;", "onServiceConnected", "", "name", "Landroid/content/ComponentName;", "service", "Landroid/os/IBinder;", "onServiceDisconnected", "onBindingDied", "onNullBinding", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotSignalMonitor$pilotConnection$1 implements ServiceConnection {
    final /* synthetic */ BlindSpotSignalMonitor this$0;

    BlindSpotSignalMonitor$pilotConnection$1(BlindSpotSignalMonitor blindSpotSignalMonitor) {
        this.this$0 = blindSpotSignalMonitor;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, final IBinder service) {
        ExecutorService executorService;
        if (!this.this$0.started || service == null || (executorService = this.this$0.ioExec) == null) {
            return;
        }
        final BlindSpotSignalMonitor blindSpotSignalMonitor = this.this$0;
        executorService.execute(new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotSignalMonitor$pilotConnection$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotSignalMonitor.access$initPilotObserverOnWorker(blindSpotSignalMonitor, service);
            }
        });
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        this.this$0.fpQueueTidyRebind("onServiceDisconnected");
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName name) {
        this.this$0.fpQueueTidyRebind("onBindingDied");
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName name) {
        this.this$0.fpQueueTidyRebind("onNullBinding");
    }
}
