package com.zcplay.ext.cardsp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CarDspBass.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0010J \u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH\u0002J\u0016\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fJ7\u0010 \u001a\u00020\u00152\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\u0015J\u0006\u0010'\u001a\u00020\u0015R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/zcplay/ext/cardsp/BassRouting;", "", "<init>", "()V", "filters", "", "Lcom/zcplay/ext/cardsp/MultiChannelBiquad;", "[Lcom/zcplay/ext/cardsp/MultiChannelBiquad;", "target", "", "current", "value", "", "mix", "getMix", "()D", "", "enabled", "getEnabled", "()Z", "configure", "", "cfg", "Lcom/zcplay/ext/cardsp/CarDspConfig;", "sr", "first", "set", "i", "", "gain", "step", "alpha", "process", "buf", "channels", "n", "front", "([[DII[Lcom/zcplay/ext/cardsp/MultiChannelBiquad;)V", "clearHistory", "resetMix", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BassRouting {
    private final double[] current;
    private boolean enabled;
    private final MultiChannelBiquad[] filters;
    private double mix;
    private final double[] target;

    public BassRouting() {
        MultiChannelBiquad[] multiChannelBiquadArr = new MultiChannelBiquad[4];
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            multiChannelBiquadArr[i2] = new MultiChannelBiquad(i, 1, null);
        }
        this.filters = multiChannelBiquadArr;
        this.target = new double[4];
        this.current = new double[4];
    }

    /* JADX INFO: renamed from: fpFetchMix, reason: from getter */
    public final double getMix() {
        return this.mix;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final void configure(CarDspConfig cfg, double sr, boolean first) {
        Intrinsics.checkNotNullParameter(cfg, "cfg");
        this.enabled = cfg.fpFetchLfeStackGuardEnabled();
        int i = 0;
        while (true) {
            if (i >= 3) {
                break;
            }
            double dMin = cfg.fpFetchFreqGainsDb()[i];
            double[] dArr = this.target;
            if (this.enabled) {
                dMin = Math.min(0.0d, dMin);
            }
            dArr[i] = dMin;
            i++;
        }
        double d = cfg.fpFetchFreqGainsDb()[2];
        double[] dArr2 = this.target;
        boolean z = this.enabled;
        if (z && d > 0.0d) {
            d *= 0.55d;
        }
        dArr2[3] = d;
        if (first) {
            this.mix = z ? 1.0d : 0.0d;
            int length = this.filters.length;
            for (int i2 = 0; i2 < length; i2++) {
                set(i2, sr, this.target[i2]);
            }
        }
    }

    private final void set(int i, double sr, double gain) {
        this.current[i] = gain;
        MultiChannelBiquad multiChannelBiquad = this.filters[i];
        CarDspResponseModel.INSTANCE.fpConfigureFilterFreq(multiChannelBiquad, Math.min(i, 2), sr, gain);
        if (this.enabled && multiChannelBiquad.getIsIdentity()) {
            multiChannelBiquad.reset();
        }
    }

    public final boolean step(double sr, double alpha) {
        double d;
        double d2 = this.enabled ? 1.0d : 0.0d;
        if (Math.abs(d2 - this.mix) < 0.001d) {
            d = d2;
        } else {
            double d3 = this.mix;
            d = d3 + ((d2 - d3) * alpha);
        }
        this.mix = d;
        boolean z = !(d == d2);
        int length = this.filters.length;
        for (int i = 0; i < length; i++) {
            double d4 = this.target[i] - this.current[i];
            if (Math.abs(d4) > 0.01d) {
                set(i, sr, Math.abs(d4) < 0.05d ? this.target[i] : (d4 * alpha) + this.current[i]);
                if (this.current[i] != this.target[i]) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void process(double[][] buf, int channels, int n, MultiChannelBiquad[] front) {
        Intrinsics.checkNotNullParameter(buf, "buf");
        Intrinsics.checkNotNullParameter(front, "front");
        int i = 0;
        while (i < 3) {
            front[i].fpOpProcessPairBlock(0, buf[0], 1, buf[1], n);
            (i == 2 ? this.filters[3] : front[i]).processBlock(3, buf[3], n);
            MultiChannelBiquad multiChannelBiquad = this.filters[i];
            if (!multiChannelBiquad.getIsIdentity()) {
                multiChannelBiquad.processBlock(2, buf[2], n);
                int i2 = 4;
                while (true) {
                    int i3 = i2 + 1;
                    if (i3 >= channels) {
                        break;
                    }
                    MultiChannelBiquad multiChannelBiquad2 = multiChannelBiquad;
                    int i4 = i2;
                    multiChannelBiquad2.fpOpProcessPairBlock(i4, buf[i2], i3, buf[i3], n);
                    int i5 = i4 + 2;
                    multiChannelBiquad = multiChannelBiquad2;
                    i2 = i5;
                }
                MultiChannelBiquad multiChannelBiquad3 = multiChannelBiquad;
                int i6 = i2;
                if (i6 < channels) {
                    multiChannelBiquad3.processBlock(i6, buf[i6], n);
                }
            }
            i++;
        }
    }

    public final void clearHistory() {
        for (MultiChannelBiquad multiChannelBiquad : this.filters) {
            multiChannelBiquad.reset();
        }
    }

    public final void fpRewindMix() {
        this.enabled = false;
        this.mix = 0.0d;
    }
}
