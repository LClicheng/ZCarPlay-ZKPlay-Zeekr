package com.zcplay.ext.performance;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PerformanceLanguage.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/zcplay/ext/performance/ClusterFitMode;", "", "<init>", "()V", "AUTO", "", "FILL", "CENTER_16_9", "normalize", "raw", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class ClusterFitMode {
    public static final String AUTO = "auto";
    public static final String CENTER_16_9 = "center169";
    public static final String FILL = "fill";
    public static final ClusterFitMode INSTANCE = new ClusterFitMode();

    private ClusterFitMode() {
    }

    public final String normalize(String raw) {
        if (Intrinsics.areEqual(raw, FILL)) {
            return FILL;
        }
        if (Intrinsics.areEqual(raw, CENTER_16_9)) {
            return CENTER_16_9;
        }
        return AUTO;
    }
}
