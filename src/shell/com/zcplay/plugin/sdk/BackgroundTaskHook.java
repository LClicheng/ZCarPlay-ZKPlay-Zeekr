package com.zcplay.plugin.sdk;

import android.app.Service;
import androidx.core.app.NotificationCompat;
import com.zcplay.shell.api.ServiceDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/BackgroundTaskHook;", "", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "createServiceDelegate", "Lcom/zcplay/shell/api/ServiceDelegate;", "action", NotificationCompat.CATEGORY_SERVICE, "Landroid/app/Service;", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BackgroundTaskHook {
    default ServiceDelegate createServiceDelegate(String action, Service service) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(service, "service");
        return null;
    }

    String getExtensionId();

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static ServiceDelegate createServiceDelegate(BackgroundTaskHook backgroundTaskHook, String action, Service service) {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(service, "service");
            return BackgroundTaskHook.super.createServiceDelegate(action, service);
        }
    }
}
