package com.zcplay.ext.cinema;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CinemaPanel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaPanelOption;", "", "title", "", "detail", "selected", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getDetail", "getSelected", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CinemaPanelOption {
    private final String detail;
    private final boolean selected;
    private final String title;

    public static /* synthetic */ CinemaPanelOption copy$default(CinemaPanelOption cinemaPanelOption, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cinemaPanelOption.title;
        }
        if ((i & 2) != 0) {
            str2 = cinemaPanelOption.detail;
        }
        if ((i & 4) != 0) {
            z = cinemaPanelOption.selected;
        }
        return cinemaPanelOption.copy(str, str2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final CinemaPanelOption copy(String title, String detail, boolean selected) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(detail, "detail");
        return new CinemaPanelOption(title, detail, selected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CinemaPanelOption)) {
            return false;
        }
        CinemaPanelOption cinemaPanelOption = (CinemaPanelOption) other;
        return Intrinsics.areEqual(this.title, cinemaPanelOption.title) && Intrinsics.areEqual(this.detail, cinemaPanelOption.detail) && this.selected == cinemaPanelOption.selected;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.detail.hashCode()) * 31) + Boolean.hashCode(this.selected);
    }

    public String toString() {
        return "CinemaPanelOption(title=" + this.title + ", detail=" + this.detail + ", selected=" + this.selected + ")";
    }

    public CinemaPanelOption(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "detail");
        this.title = str;
        this.detail = str2;
        this.selected = z;
    }

    public final String getTitle() {
        return this.title;
    }

    public /* synthetic */ CinemaPanelOption(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? false : z);
    }

    public final String getDetail() {
        return this.detail;
    }

    public final boolean getSelected() {
        return this.selected;
    }
}
