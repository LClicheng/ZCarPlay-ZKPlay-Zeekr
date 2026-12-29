package com.zcplay.ext.cast;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CastMediaApps.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/zcplay/ext/cast/CastAppEntry;", "", "packageName", "", "label", "icon", "Landroid/graphics/drawable/Drawable;", "preinstalled", "", "isMedia", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Drawable;ZZ)V", "getPackageName", "()Ljava/lang/String;", "getLabel", "getIcon", "()Landroid/graphics/drawable/Drawable;", "getPreinstalled", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CastAppEntry {
    private final Drawable icon;
    private final boolean isMedia;
    private final String label;
    private final String packageName;
    private final boolean preinstalled;

    public static /* synthetic */ CastAppEntry copy$default(CastAppEntry castAppEntry, String str, String str2, Drawable drawable, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = castAppEntry.packageName;
        }
        if ((i & 2) != 0) {
            str2 = castAppEntry.label;
        }
        if ((i & 4) != 0) {
            drawable = castAppEntry.icon;
        }
        if ((i & 8) != 0) {
            z = castAppEntry.preinstalled;
        }
        if ((i & 16) != 0) {
            z2 = castAppEntry.isMedia;
        }
        boolean z3 = z2;
        Drawable drawable2 = drawable;
        return castAppEntry.copy(str, str2, drawable2, z, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPreinstalled() {
        return this.preinstalled;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsMedia() {
        return this.isMedia;
    }

    public final CastAppEntry copy(String packageName, String label, Drawable icon, boolean preinstalled, boolean isMedia) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(label, "label");
        return new CastAppEntry(packageName, label, icon, preinstalled, isMedia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastAppEntry)) {
            return false;
        }
        CastAppEntry castAppEntry = (CastAppEntry) other;
        return Intrinsics.areEqual(this.packageName, castAppEntry.packageName) && Intrinsics.areEqual(this.label, castAppEntry.label) && Intrinsics.areEqual(this.icon, castAppEntry.icon) && this.preinstalled == castAppEntry.preinstalled && this.isMedia == castAppEntry.isMedia;
    }

    public int hashCode() {
        int iHashCode = ((this.packageName.hashCode() * 31) + this.label.hashCode()) * 31;
        Drawable drawable = this.icon;
        return ((((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31) + Boolean.hashCode(this.preinstalled)) * 31) + Boolean.hashCode(this.isMedia);
    }

    public String toString() {
        return "CastAppEntry(packageName=" + this.packageName + ", label=" + this.label + ", icon=" + this.icon + ", preinstalled=" + this.preinstalled + ", isMedia=" + this.isMedia + ")";
    }

    public CastAppEntry(String str, String str2, Drawable drawable, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "packageName");
        Intrinsics.checkNotNullParameter(str2, "label");
        this.packageName = str;
        this.label = str2;
        this.icon = drawable;
        this.preinstalled = z;
        this.isMedia = z2;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final boolean fpFetchPreinstalled() {
        return this.preinstalled;
    }

    public final boolean isMedia() {
        return this.isMedia;
    }
}
