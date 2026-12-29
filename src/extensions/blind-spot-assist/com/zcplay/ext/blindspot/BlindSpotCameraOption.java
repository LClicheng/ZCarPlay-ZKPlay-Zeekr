package com.zcplay.ext.blindspot;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotCameraController.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotCameraOption;", "", "id", "", "facing", "Lcom/zcplay/ext/blindspot/BlindSpotCameraFacing;", "hasSurround43Size", "", "role", "Lcom/zcplay/ext/blindspot/BlindSpotCameraRole;", "<init>", "(Ljava/lang/String;Lcom/zcplay/ext/blindspot/BlindSpotCameraFacing;ZLcom/zcplay/ext/blindspot/BlindSpotCameraRole;)V", "getId", "()Ljava/lang/String;", "getFacing", "()Lcom/zcplay/ext/blindspot/BlindSpotCameraFacing;", "getHasSurround43Size", "()Z", "getRole", "()Lcom/zcplay/ext/blindspot/BlindSpotCameraRole;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BlindSpotCameraOption {
    private final BlindSpotCameraFacing facing;
    private final boolean hasSurround43Size;
    private final String id;
    private final BlindSpotCameraRole role;

    public static /* synthetic */ BlindSpotCameraOption copy$default(BlindSpotCameraOption blindSpotCameraOption, String str, BlindSpotCameraFacing blindSpotCameraFacing, boolean z, BlindSpotCameraRole blindSpotCameraRole, int i, Object obj) {
        if ((i & 1) != 0) {
            str = blindSpotCameraOption.id;
        }
        if ((i & 2) != 0) {
            blindSpotCameraFacing = blindSpotCameraOption.facing;
        }
        if ((i & 4) != 0) {
            z = blindSpotCameraOption.hasSurround43Size;
        }
        if ((i & 8) != 0) {
            blindSpotCameraRole = blindSpotCameraOption.role;
        }
        return blindSpotCameraOption.copy(str, blindSpotCameraFacing, z, blindSpotCameraRole);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BlindSpotCameraFacing getFacing() {
        return this.facing;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHasSurround43Size() {
        return this.hasSurround43Size;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final BlindSpotCameraRole getRole() {
        return this.role;
    }

    public final BlindSpotCameraOption copy(String id, BlindSpotCameraFacing facing, boolean hasSurround43Size, BlindSpotCameraRole role) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(facing, "facing");
        Intrinsics.checkNotNullParameter(role, "role");
        return new BlindSpotCameraOption(id, facing, hasSurround43Size, role);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlindSpotCameraOption)) {
            return false;
        }
        BlindSpotCameraOption blindSpotCameraOption = (BlindSpotCameraOption) other;
        return Intrinsics.areEqual(this.id, blindSpotCameraOption.id) && this.facing == blindSpotCameraOption.facing && this.hasSurround43Size == blindSpotCameraOption.hasSurround43Size && this.role == blindSpotCameraOption.role;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.facing.hashCode()) * 31) + Boolean.hashCode(this.hasSurround43Size)) * 31) + this.role.hashCode();
    }

    public String toString() {
        return "BlindSpotCameraOption(id=" + this.id + ", facing=" + this.facing + ", hasSurround43Size=" + this.hasSurround43Size + ", role=" + this.role + ")";
    }

    public BlindSpotCameraOption(String str, BlindSpotCameraFacing blindSpotCameraFacing, boolean z, BlindSpotCameraRole blindSpotCameraRole) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(blindSpotCameraFacing, "facing");
        Intrinsics.checkNotNullParameter(blindSpotCameraRole, "role");
        this.id = str;
        this.facing = blindSpotCameraFacing;
        this.hasSurround43Size = z;
        this.role = blindSpotCameraRole;
    }

    public final String getId() {
        return this.id;
    }

    public final BlindSpotCameraFacing getFacing() {
        return this.facing;
    }

    public final boolean fpFetchHoldsSpatial43Dim() {
        return this.hasSurround43Size;
    }

    public /* synthetic */ BlindSpotCameraOption(String str, BlindSpotCameraFacing blindSpotCameraFacing, boolean z, BlindSpotCameraRole blindSpotCameraRole, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, blindSpotCameraFacing, (i & 4) != 0 ? false : z, (i & 8) != 0 ? BlindSpotCameraRole.EXTERNAL_OTHER : blindSpotCameraRole);
    }

    public final BlindSpotCameraRole getRole() {
        return this.role;
    }
}
