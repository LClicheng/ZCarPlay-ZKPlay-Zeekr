package com.zcplay.plugin.sdk;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006$"}, d2 = {"Lcom/zcplay/plugin/sdk/SpatialDecodedFrame;", "", "data", "", "length", "", "frames", "channels", "androidMask", "sampleRate", "layoutTag", "<init>", "([BIIIIII)V", "getData", "()[B", "getLength", "()I", "getFrames", "getChannels", "getAndroidMask", "getSampleRate", "getLayoutTag", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SpatialDecodedFrame {
    private final int androidMask;
    private final int channels;
    private final byte[] data;
    private final int frames;
    private final int layoutTag;
    private final int length;
    private final int sampleRate;

    public static /* synthetic */ SpatialDecodedFrame copy$default(SpatialDecodedFrame spatialDecodedFrame, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            bArr = spatialDecodedFrame.data;
        }
        if ((i7 & 2) != 0) {
            i = spatialDecodedFrame.length;
        }
        if ((i7 & 4) != 0) {
            i2 = spatialDecodedFrame.frames;
        }
        if ((i7 & 8) != 0) {
            i3 = spatialDecodedFrame.channels;
        }
        if ((i7 & 16) != 0) {
            i4 = spatialDecodedFrame.androidMask;
        }
        if ((i7 & 32) != 0) {
            i5 = spatialDecodedFrame.sampleRate;
        }
        if ((i7 & 64) != 0) {
            i6 = spatialDecodedFrame.layoutTag;
        }
        int i8 = i5;
        int i9 = i6;
        int i10 = i4;
        int i11 = i2;
        return spatialDecodedFrame.copy(bArr, i, i11, i3, i10, i8, i9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLength() {
        return this.length;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFrames() {
        return this.frames;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getChannels() {
        return this.channels;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAndroidMask() {
        return this.androidMask;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getSampleRate() {
        return this.sampleRate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getLayoutTag() {
        return this.layoutTag;
    }

    public final SpatialDecodedFrame copy(byte[] data, int length, int frames, int channels, int androidMask, int sampleRate, int layoutTag) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new SpatialDecodedFrame(data, length, frames, channels, androidMask, sampleRate, layoutTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpatialDecodedFrame)) {
            return false;
        }
        SpatialDecodedFrame spatialDecodedFrame = (SpatialDecodedFrame) other;
        return Intrinsics.areEqual(this.data, spatialDecodedFrame.data) && this.length == spatialDecodedFrame.length && this.frames == spatialDecodedFrame.frames && this.channels == spatialDecodedFrame.channels && this.androidMask == spatialDecodedFrame.androidMask && this.sampleRate == spatialDecodedFrame.sampleRate && this.layoutTag == spatialDecodedFrame.layoutTag;
    }

    public int hashCode() {
        return (((((((((((Arrays.hashCode(this.data) * 31) + Integer.hashCode(this.length)) * 31) + Integer.hashCode(this.frames)) * 31) + Integer.hashCode(this.channels)) * 31) + Integer.hashCode(this.androidMask)) * 31) + Integer.hashCode(this.sampleRate)) * 31) + Integer.hashCode(this.layoutTag);
    }

    public String toString() {
        return "SpatialDecodedFrame(data=" + Arrays.toString(this.data) + ", length=" + this.length + ", frames=" + this.frames + ", channels=" + this.channels + ", androidMask=" + this.androidMask + ", sampleRate=" + this.sampleRate + ", layoutTag=" + this.layoutTag + ")";
    }

    public SpatialDecodedFrame(byte[] data, int i, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.length = i;
        this.frames = i2;
        this.channels = i3;
        this.androidMask = i4;
        this.sampleRate = i5;
        this.layoutTag = i6;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final int getLength() {
        return this.length;
    }

    public final int getFrames() {
        return this.frames;
    }

    public final int getChannels() {
        return this.channels;
    }

    public final int getAndroidMask() {
        return this.androidMask;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final int getLayoutTag() {
        return this.layoutTag;
    }
}
