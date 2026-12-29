package com.zcplay.plugin.sdk;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/ProtocolHook;", "", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "patchAirPlayInfoPlist", "", "context", "Landroid/content/Context;", "info", "", "onSessionEvent", NotificationCompat.CATEGORY_EVENT, "Lcom/zcplay/plugin/sdk/SessionLifecycleEvent;", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ProtocolHook {
    String getExtensionId();

    default void onSessionEvent(SessionLifecycleEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    default void patchAirPlayInfoPlist(Context context, Map<String, Object> info) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(info, "info");
    }

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void patchAirPlayInfoPlist(ProtocolHook protocolHook, Context context, Map<String, Object> info) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(info, "info");
            ProtocolHook.super.patchAirPlayInfoPlist(context, info);
        }

        @Deprecated
        public static void onSessionEvent(ProtocolHook protocolHook, SessionLifecycleEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            ProtocolHook.super.onSessionEvent(event);
        }
    }
}
