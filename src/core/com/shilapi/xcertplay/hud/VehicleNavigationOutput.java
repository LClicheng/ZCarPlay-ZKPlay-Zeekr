package com.shilapi.xcertplay.hud;

/* JADX INFO: compiled from: NavigationOutputs.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/shilapi/xcertplay/hud/VehicleNavigationOutput;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "initialize", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "context", "Landroid/content/Context;", "update", "state", "Lcom/shilapi/xcertplay/hud/NavigationOutputState;", "clear", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VehicleNavigationOutput {
    void clear();

    void initialize(android.content.Context context);

    void update(com.shilapi.xcertplay.hud.NavigationOutputState state);
}
