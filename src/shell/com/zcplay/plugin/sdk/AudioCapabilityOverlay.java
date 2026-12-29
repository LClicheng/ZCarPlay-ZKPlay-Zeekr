package com.zcplay.plugin.sdk;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/zcplay/plugin/sdk/AudioCapabilityOverlay;", "", "supportDolbyDigital", "", "supportDolbyDigitalPlus", "supportApacSpatial", "extraMultichannelMasks", "", "", "<init>", "(ZZZLjava/util/List;)V", "getSupportDolbyDigital", "()Z", "getSupportDolbyDigitalPlus", "getSupportApacSpatial", "getExtraMultichannelMasks", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AudioCapabilityOverlay {
    private final List<Integer> extraMultichannelMasks;
    private final boolean supportApacSpatial;
    private final boolean supportDolbyDigital;
    private final boolean supportDolbyDigitalPlus;

    public AudioCapabilityOverlay() {
        this(false, false, false, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AudioCapabilityOverlay copy$default(AudioCapabilityOverlay audioCapabilityOverlay, boolean z, boolean z2, boolean z3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = audioCapabilityOverlay.supportDolbyDigital;
        }
        if ((i & 2) != 0) {
            z2 = audioCapabilityOverlay.supportDolbyDigitalPlus;
        }
        if ((i & 4) != 0) {
            z3 = audioCapabilityOverlay.supportApacSpatial;
        }
        if ((i & 8) != 0) {
            list = audioCapabilityOverlay.extraMultichannelMasks;
        }
        return audioCapabilityOverlay.copy(z, z2, z3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSupportDolbyDigital() {
        return this.supportDolbyDigital;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSupportDolbyDigitalPlus() {
        return this.supportDolbyDigitalPlus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSupportApacSpatial() {
        return this.supportApacSpatial;
    }

    public final List<Integer> component4() {
        return this.extraMultichannelMasks;
    }

    public final AudioCapabilityOverlay copy(boolean supportDolbyDigital, boolean supportDolbyDigitalPlus, boolean supportApacSpatial, List<Integer> extraMultichannelMasks) {
        Intrinsics.checkNotNullParameter(extraMultichannelMasks, "extraMultichannelMasks");
        return new AudioCapabilityOverlay(supportDolbyDigital, supportDolbyDigitalPlus, supportApacSpatial, extraMultichannelMasks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioCapabilityOverlay)) {
            return false;
        }
        AudioCapabilityOverlay audioCapabilityOverlay = (AudioCapabilityOverlay) other;
        return this.supportDolbyDigital == audioCapabilityOverlay.supportDolbyDigital && this.supportDolbyDigitalPlus == audioCapabilityOverlay.supportDolbyDigitalPlus && this.supportApacSpatial == audioCapabilityOverlay.supportApacSpatial && Intrinsics.areEqual(this.extraMultichannelMasks, audioCapabilityOverlay.extraMultichannelMasks);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.supportDolbyDigital) * 31) + Boolean.hashCode(this.supportDolbyDigitalPlus)) * 31) + Boolean.hashCode(this.supportApacSpatial)) * 31) + this.extraMultichannelMasks.hashCode();
    }

    public String toString() {
        return "AudioCapabilityOverlay(supportDolbyDigital=" + this.supportDolbyDigital + ", supportDolbyDigitalPlus=" + this.supportDolbyDigitalPlus + ", supportApacSpatial=" + this.supportApacSpatial + ", extraMultichannelMasks=" + this.extraMultichannelMasks + ")";
    }

    public AudioCapabilityOverlay(boolean z, boolean z2, boolean z3, List<Integer> extraMultichannelMasks) {
        Intrinsics.checkNotNullParameter(extraMultichannelMasks, "extraMultichannelMasks");
        this.supportDolbyDigital = z;
        this.supportDolbyDigitalPlus = z2;
        this.supportApacSpatial = z3;
        this.extraMultichannelMasks = extraMultichannelMasks;
    }

    public final boolean getSupportDolbyDigital() {
        return this.supportDolbyDigital;
    }

    public final boolean getSupportDolbyDigitalPlus() {
        return this.supportDolbyDigitalPlus;
    }

    public final boolean getSupportApacSpatial() {
        return this.supportApacSpatial;
    }

    public /* synthetic */ AudioCapabilityOverlay(boolean z, boolean z2, boolean z3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<Integer> getExtraMultichannelMasks() {
        return this.extraMultichannelMasks;
    }
}
