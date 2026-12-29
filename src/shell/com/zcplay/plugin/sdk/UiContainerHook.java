package com.zcplay.plugin.sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.zcplay.shell.api.ActivityDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/UiContainerHook;", "", "extensionId", "", "getExtensionId", "()Ljava/lang/String;", "createHomeCard", "Landroid/view/View;", "context", "Landroid/content/Context;", "darkMode", "", "createCarPlayOverlay", "Lcom/zcplay/plugin/sdk/CarPlayOverlayHandle;", "activity", "Landroid/app/Activity;", "createActivityDelegate", "Lcom/zcplay/shell/api/ActivityDelegate;", "route", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UiContainerHook {
    default ActivityDelegate createActivityDelegate(String route, Activity activity) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return null;
    }

    default CarPlayOverlayHandle createCarPlayOverlay(Activity activity, boolean darkMode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return null;
    }

    default View createHomeCard(Context context, boolean darkMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    String getExtensionId();

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static View createHomeCard(UiContainerHook uiContainerHook, Context context, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            return UiContainerHook.super.createHomeCard(context, z);
        }

        @Deprecated
        public static CarPlayOverlayHandle createCarPlayOverlay(UiContainerHook uiContainerHook, Activity activity, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return UiContainerHook.super.createCarPlayOverlay(activity, z);
        }

        @Deprecated
        public static ActivityDelegate createActivityDelegate(UiContainerHook uiContainerHook, String route, Activity activity) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(activity, "activity");
            return UiContainerHook.super.createActivityDelegate(route, activity);
        }
    }
}
