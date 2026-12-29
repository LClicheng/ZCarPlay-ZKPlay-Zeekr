package com.zcplay.ext.cinema;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AirPlayMirrorReceiver.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/zcplay/ext/cinema/MirrorVideoConfig;", "", "isH265", "", "width", "", "height", "csdAnnexB", "", "suspended", "<init>", "(ZII[BZ)V", "()Z", "getWidth", "()I", "getHeight", "getCsdAnnexB", "()[B", "getSuspended", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MirrorVideoConfig {
    private final byte[] csdAnnexB;
    private final int height;
    private final boolean isH265;
    private final boolean suspended;
    private final int width;

    public static /* synthetic */ MirrorVideoConfig copy$default(MirrorVideoConfig mirrorVideoConfig, boolean z, int i, int i2, byte[] bArr, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = mirrorVideoConfig.isH265;
        }
        if ((i3 & 2) != 0) {
            i = mirrorVideoConfig.width;
        }
        if ((i3 & 4) != 0) {
            i2 = mirrorVideoConfig.height;
        }
        if ((i3 & 8) != 0) {
            bArr = mirrorVideoConfig.csdAnnexB;
        }
        if ((i3 & 16) != 0) {
            z2 = mirrorVideoConfig.suspended;
        }
        boolean z3 = z2;
        int i4 = i2;
        return mirrorVideoConfig.copy(z, i, i4, bArr, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsH265() {
        return this.isH265;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final byte[] getCsdAnnexB() {
        return this.csdAnnexB;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSuspended() {
        return this.suspended;
    }

    public final MirrorVideoConfig copy(boolean isH265, int width, int height, byte[] csdAnnexB, boolean suspended) {
        Intrinsics.checkNotNullParameter(csdAnnexB, "csdAnnexB");
        return new MirrorVideoConfig(isH265, width, height, csdAnnexB, suspended);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MirrorVideoConfig)) {
            return false;
        }
        MirrorVideoConfig mirrorVideoConfig = (MirrorVideoConfig) other;
        return this.isH265 == mirrorVideoConfig.isH265 && this.width == mirrorVideoConfig.width && this.height == mirrorVideoConfig.height && Intrinsics.areEqual(this.csdAnnexB, mirrorVideoConfig.csdAnnexB) && this.suspended == mirrorVideoConfig.suspended;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isH265) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Arrays.hashCode(this.csdAnnexB)) * 31) + Boolean.hashCode(this.suspended);
    }

    public String toString() {
        return "MirrorVideoConfig(isH265=" + this.isH265 + ", width=" + this.width + ", height=" + this.height + ", csdAnnexB=" + Arrays.toString(this.csdAnnexB) + ", suspended=" + this.suspended + ")";
    }

    public MirrorVideoConfig(boolean z, int i, int i2, byte[] bArr, boolean z2) {
        Intrinsics.checkNotNullParameter(bArr, "csdAnnexB");
        this.isH265 = z;
        this.width = i;
        this.height = i2;
        this.csdAnnexB = bArr;
        this.suspended = z2;
    }

    public final boolean fpVerifyH265() {
        return this.isH265;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final byte[] fpFetchCsdAnnexB() {
        return this.csdAnnexB;
    }

    public final boolean fpFetchSuspended() {
        return this.suspended;
    }
}
