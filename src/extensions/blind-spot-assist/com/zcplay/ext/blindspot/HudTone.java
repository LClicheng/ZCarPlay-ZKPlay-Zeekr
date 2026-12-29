package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/zcplay/ext/blindspot/HudTone;", "", "contrast", "", "saturation", "<init>", "(II)V", "getContrast", "()I", "getSaturation", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HudTone {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final HudTone NEUTRAL;
    private final int contrast;
    private final int saturation;

    /* JADX WARN: Illegal instructions before constructor call */
    public HudTone() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ HudTone copy$default(HudTone hudTone, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = hudTone.contrast;
        }
        if ((i3 & 2) != 0) {
            i2 = hudTone.saturation;
        }
        return hudTone.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getContrast() {
        return this.contrast;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSaturation() {
        return this.saturation;
    }

    public final HudTone copy(int contrast, int saturation) {
        return new HudTone(contrast, saturation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HudTone)) {
            return false;
        }
        HudTone hudTone = (HudTone) other;
        return this.contrast == hudTone.contrast && this.saturation == hudTone.saturation;
    }

    public int hashCode() {
        return (Integer.hashCode(this.contrast) * 31) + Integer.hashCode(this.saturation);
    }

    public String toString() {
        return "HudTone(contrast=" + this.contrast + ", saturation=" + this.saturation + ")";
    }

    /* JADX INFO: compiled from: BlindSpotDewarpGlView.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/zcplay/ext/blindspot/HudTone$Companion;", "", "<init>", "()V", "NEUTRAL", "Lcom/zcplay/ext/blindspot/HudTone;", "getNEUTRAL", "()Lcom/zcplay/ext/blindspot/HudTone;", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HudTone fpFetchNeutral() {
            return HudTone.NEUTRAL;
        }
    }

    public HudTone(int i, int i2) {
        this.contrast = i;
        this.saturation = i2;
    }

    public /* synthetic */ HudTone(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 100 : i, (i3 & 2) != 0 ? 100 : i2);
    }

    public final int fpFetchContrast() {
        return this.contrast;
    }

    public final int fpFetchSaturation() {
        return this.saturation;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = 0;
        NEUTRAL = new HudTone(i, i, 3, defaultConstructorMarker);
    }
}
