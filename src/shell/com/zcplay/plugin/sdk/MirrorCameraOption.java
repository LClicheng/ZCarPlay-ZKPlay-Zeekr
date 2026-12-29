package com.zcplay.plugin.sdk;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginCapabilityHooks.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zcplay/plugin/sdk/MirrorCameraOption;", "", TtmlNode.ATTR_ID, "", "facing", "Lcom/zcplay/plugin/sdk/MirrorCameraFacing;", "<init>", "(Ljava/lang/String;Lcom/zcplay/plugin/sdk/MirrorCameraFacing;)V", "getId", "()Ljava/lang/String;", "getFacing", "()Lcom/zcplay/plugin/sdk/MirrorCameraFacing;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "plugin-sdk"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MirrorCameraOption {
    private final MirrorCameraFacing facing;
    private final String id;

    public static /* synthetic */ MirrorCameraOption copy$default(MirrorCameraOption mirrorCameraOption, String str, MirrorCameraFacing mirrorCameraFacing, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mirrorCameraOption.id;
        }
        if ((i & 2) != 0) {
            mirrorCameraFacing = mirrorCameraOption.facing;
        }
        return mirrorCameraOption.copy(str, mirrorCameraFacing);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MirrorCameraFacing getFacing() {
        return this.facing;
    }

    public final MirrorCameraOption copy(String id, MirrorCameraFacing facing) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(facing, "facing");
        return new MirrorCameraOption(id, facing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MirrorCameraOption)) {
            return false;
        }
        MirrorCameraOption mirrorCameraOption = (MirrorCameraOption) other;
        return Intrinsics.areEqual(this.id, mirrorCameraOption.id) && this.facing == mirrorCameraOption.facing;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.facing.hashCode();
    }

    public String toString() {
        return "MirrorCameraOption(id=" + this.id + ", facing=" + this.facing + ")";
    }

    public MirrorCameraOption(String id, MirrorCameraFacing facing) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(facing, "facing");
        this.id = id;
        this.facing = facing;
    }

    public final String getId() {
        return this.id;
    }

    public final MirrorCameraFacing getFacing() {
        return this.facing;
    }
}
