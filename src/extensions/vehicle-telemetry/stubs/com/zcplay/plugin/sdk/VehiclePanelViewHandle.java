package com.zcplay.plugin.sdk;

import android.view.View;
import java.util.Map;
import kotlin.Pair;

/** 编译期桩：对应宿主 0.5.3 的 VehiclePanelViewHandle。 */
public interface VehiclePanelViewHandle {
    void applyNight(boolean night);

    View getView();

    void render(Map<Integer, Pair<Float, Long>> readingsBySignalId, String status, boolean pluginInstalled);
}
