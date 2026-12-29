package com.zcplay.plugin.sdk;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&J\b\u0010\u000f\u001a\u00020\u0007H\u0016J\b\u0010\u0010\u001a\u00020\u0007H\u0016J\b\u0010\u0011\u001a\u00020\u0007H\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/CarPlayOverlayHandle;", "", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "onHostLayoutChanged", "", "viewportWidth", "", "viewportHeight", "reservedTopPx", "darkMode", "", "sessionVisible", "onHostResume", "onHostPause", "onHostDestroy", "onBackPressed", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CarPlayOverlayHandle {
    View getView();

    default boolean onBackPressed() {
        return false;
    }

    default void onHostDestroy() {
    }

    void onHostLayoutChanged(int viewportWidth, int viewportHeight, int reservedTopPx, boolean darkMode, boolean sessionVisible);

    default void onHostPause() {
    }

    default void onHostResume() {
    }

    /* JADX INFO: compiled from: PluginCapabilityHooks.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static void onHostResume(CarPlayOverlayHandle carPlayOverlayHandle) {
            CarPlayOverlayHandle.super.onHostResume();
        }

        @Deprecated
        public static void onHostPause(CarPlayOverlayHandle carPlayOverlayHandle) {
            CarPlayOverlayHandle.super.onHostPause();
        }

        @Deprecated
        public static void onHostDestroy(CarPlayOverlayHandle carPlayOverlayHandle) {
            CarPlayOverlayHandle.super.onHostDestroy();
        }

        @Deprecated
        public static boolean onBackPressed(CarPlayOverlayHandle carPlayOverlayHandle) {
            return CarPlayOverlayHandle.super.onBackPressed();
        }
    }
}
