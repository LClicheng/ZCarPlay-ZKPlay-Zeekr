package com.zcplay.plugin.sdk;

import android.view.View;
import androidx.core.app.NotificationCompat;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J8\u0010\u0006\u001a\u00020\u00072\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0011H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/zcplay/plugin/sdk/VehiclePanelViewHandle;", "", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "render", "", "readingsBySignalId", "", "", "Lkotlin/Pair;", "", "", NotificationCompat.CATEGORY_STATUS, "", "pluginInstalled", "", "applyNight", "night", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VehiclePanelViewHandle {
    void applyNight(boolean night);

    View getView();

    void render(Map<Integer, Pair<Float, Long>> readingsBySignalId, String status, boolean pluginInstalled);
}
