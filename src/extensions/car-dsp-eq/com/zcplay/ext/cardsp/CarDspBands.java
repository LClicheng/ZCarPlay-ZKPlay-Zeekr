package com.zcplay.ext.cardsp;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarDspModels.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspBands;", "", "<init>", "()V", "COUNT", "", "MIN_GAIN_DB", "", "MAX_GAIN_DB", "FREQUENCIES_HZ", "", "getFREQUENCIES_HZ", "()[F", "SHORT_LABELS", "", "", "getSHORT_LABELS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "FULL_LABELS", "getFULL_LABELS", "clampGainDb", "db", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspBands {
    public static final int COUNT = 10;
    public static final float MAX_GAIN_DB = 12.0f;
    public static final float MIN_GAIN_DB = -12.0f;
    public static final CarDspBands INSTANCE = new CarDspBands();
    private static final float[] FREQUENCIES_HZ = {31.0f, 62.0f, 125.0f, 250.0f, 500.0f, 1000.0f, 2000.0f, 4000.0f, 8000.0f, 16000.0f};
    private static final String[] SHORT_LABELS = {"31", "62", "125", "250", "500", "1k", "2k", "4k", "8k", "16k"};
    private static final String[] FULL_LABELS = {"31 Hz", "62 Hz", "125 Hz", "250 Hz", "500 Hz", "1 kHz", "2 kHz", "4 kHz", "8 kHz", "16 kHz"};

    private CarDspBands() {
    }

    public final float[] fpFetchHz() {
        return FREQUENCIES_HZ;
    }

    public final String[] fpFetchLabelsCore() {
        return SHORT_LABELS;
    }

    public final String[] fpFetchLabels() {
        return FULL_LABELS;
    }

    public final float fpBoundGainDb(float f) {
        return RangesKt.coerceIn(f, -12.0f, 12.0f);
    }
}
