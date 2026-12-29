package com.zcplay.plugin.sdk;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/zcplay/plugin/sdk/SurroundLayoutSpec;", "", "channels", "", "mask", AnnotatedPrivateKey.LABEL, "", "<init>", "(IILjava/lang/String;)V", "getChannels", "()I", "getMask", "getLabel", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SurroundLayoutSpec {
    private final int channels;
    private final String label;
    private final int mask;

    public static /* synthetic */ SurroundLayoutSpec copy$default(SurroundLayoutSpec surroundLayoutSpec, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = surroundLayoutSpec.channels;
        }
        if ((i3 & 2) != 0) {
            i2 = surroundLayoutSpec.mask;
        }
        if ((i3 & 4) != 0) {
            str = surroundLayoutSpec.label;
        }
        return surroundLayoutSpec.copy(i, i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getChannels() {
        return this.channels;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMask() {
        return this.mask;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final SurroundLayoutSpec copy(int channels, int mask, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new SurroundLayoutSpec(channels, mask, label);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurroundLayoutSpec)) {
            return false;
        }
        SurroundLayoutSpec surroundLayoutSpec = (SurroundLayoutSpec) other;
        return this.channels == surroundLayoutSpec.channels && this.mask == surroundLayoutSpec.mask && Intrinsics.areEqual(this.label, surroundLayoutSpec.label);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.channels) * 31) + Integer.hashCode(this.mask)) * 31) + this.label.hashCode();
    }

    public String toString() {
        return "SurroundLayoutSpec(channels=" + this.channels + ", mask=" + this.mask + ", label=" + this.label + ")";
    }

    public SurroundLayoutSpec(int i, int i2, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.channels = i;
        this.mask = i2;
        this.label = label;
    }

    public final int getChannels() {
        return this.channels;
    }

    public final int getMask() {
        return this.mask;
    }

    public final String getLabel() {
        return this.label;
    }
}
