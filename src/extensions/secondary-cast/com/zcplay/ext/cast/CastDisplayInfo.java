package com.zcplay.ext.cast;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: CastDisplayInfo.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b'\b\u0086\b\u0018\u0000 62\u00020\u0001:\u00016B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010%\u001a\u00020\u0005J\u0006\u0010&\u001a\u00020\u0005J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\nHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010HÆ\u0003Js\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010HÆ\u0001J\u0013\u00102\u001a\u00020\r2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0003HÖ\u0001J\t\u00105\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0011\u0010#\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b#\u0010\u001eR\u0011\u0010$\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001e¨\u00067"}, d2 = {"Lcom/zcplay/ext/cast/CastDisplayInfo;", "", "id", "", "systemName", "", "width", "height", "densityDpi", "refreshRate", "", "flags", "hasTouch", "", "touchKnown", "touchDevices", "", "<init>", "(ILjava/lang/String;IIIFIZZLjava/util/List;)V", "getId", "()I", "getSystemName", "()Ljava/lang/String;", "getWidth", "getHeight", "getDensityDpi", "getRefreshRate", "()F", "getFlags", "getHasTouch", "()Z", "getTouchKnown", "getTouchDevices", "()Ljava/util/List;", "isPresentation", "isPrivate", "isTrusted", "sizeText", "defaultLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "Companion", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CastDisplayInfo {
    public static final int FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD = 32;
    public static final int FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS = 64;
    public static final int FLAG_TRUSTED = 128;
    private final int densityDpi;
    private final int flags;
    private final boolean hasTouch;
    private final int height;
    private final int id;
    private final float refreshRate;
    private final String systemName;
    private final List<String> touchDevices;
    private final boolean touchKnown;
    private final int width;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CastDisplayInfo copy$default(CastDisplayInfo castDisplayInfo, int i, String str, int i2, int i3, int i4, float f, int i5, boolean z, boolean z2, List list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = castDisplayInfo.id;
        }
        if ((i6 & 2) != 0) {
            str = castDisplayInfo.systemName;
        }
        if ((i6 & 4) != 0) {
            i2 = castDisplayInfo.width;
        }
        if ((i6 & 8) != 0) {
            i3 = castDisplayInfo.height;
        }
        if ((i6 & 16) != 0) {
            i4 = castDisplayInfo.densityDpi;
        }
        if ((i6 & 32) != 0) {
            f = castDisplayInfo.refreshRate;
        }
        if ((i6 & 64) != 0) {
            i5 = castDisplayInfo.flags;
        }
        if ((i6 & FLAG_TRUSTED) != 0) {
            z = castDisplayInfo.hasTouch;
        }
        if ((i6 & 256) != 0) {
            z2 = castDisplayInfo.touchKnown;
        }
        if ((i6 & 512) != 0) {
            list = castDisplayInfo.touchDevices;
        }
        boolean z3 = z2;
        List list2 = list;
        int i7 = i5;
        boolean z4 = z;
        int i8 = i4;
        float f2 = f;
        return castDisplayInfo.copy(i, str, i2, i3, i8, f2, i7, z4, z3, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public final List<String> component10() {
        return this.touchDevices;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSystemName() {
        return this.systemName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDensityDpi() {
        return this.densityDpi;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getRefreshRate() {
        return this.refreshRate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getFlags() {
        return this.flags;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasTouch() {
        return this.hasTouch;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getTouchKnown() {
        return this.touchKnown;
    }

    public final CastDisplayInfo copy(int id, String systemName, int width, int height, int densityDpi, float refreshRate, int flags, boolean hasTouch, boolean touchKnown, List<String> touchDevices) {
        Intrinsics.checkNotNullParameter(systemName, "systemName");
        Intrinsics.checkNotNullParameter(touchDevices, "touchDevices");
        return new CastDisplayInfo(id, systemName, width, height, densityDpi, refreshRate, flags, hasTouch, touchKnown, touchDevices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastDisplayInfo)) {
            return false;
        }
        CastDisplayInfo castDisplayInfo = (CastDisplayInfo) other;
        return this.id == castDisplayInfo.id && Intrinsics.areEqual(this.systemName, castDisplayInfo.systemName) && this.width == castDisplayInfo.width && this.height == castDisplayInfo.height && this.densityDpi == castDisplayInfo.densityDpi && Float.compare(this.refreshRate, castDisplayInfo.refreshRate) == 0 && this.flags == castDisplayInfo.flags && this.hasTouch == castDisplayInfo.hasTouch && this.touchKnown == castDisplayInfo.touchKnown && Intrinsics.areEqual(this.touchDevices, castDisplayInfo.touchDevices);
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.id) * 31) + this.systemName.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.densityDpi)) * 31) + Float.hashCode(this.refreshRate)) * 31) + Integer.hashCode(this.flags)) * 31) + Boolean.hashCode(this.hasTouch)) * 31) + Boolean.hashCode(this.touchKnown)) * 31) + this.touchDevices.hashCode();
    }

    public String toString() {
        return "CastDisplayInfo(id=" + this.id + ", systemName=" + this.systemName + ", width=" + this.width + ", height=" + this.height + ", densityDpi=" + this.densityDpi + ", refreshRate=" + this.refreshRate + ", flags=" + this.flags + ", hasTouch=" + this.hasTouch + ", touchKnown=" + this.touchKnown + ", touchDevices=" + this.touchDevices + ")";
    }

    public CastDisplayInfo(int i, String str, int i2, int i3, int i4, float f, int i5, boolean z, boolean z2, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "systemName");
        Intrinsics.checkNotNullParameter(list, "touchDevices");
        this.id = i;
        this.systemName = str;
        this.width = i2;
        this.height = i3;
        this.densityDpi = i4;
        this.refreshRate = f;
        this.flags = i5;
        this.hasTouch = z;
        this.touchKnown = z2;
        this.touchDevices = list;
    }

    public final int getId() {
        return this.id;
    }

    public final String fpFetchSysTag() {
        return this.systemName;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getDensityDpi() {
        return this.densityDpi;
    }

    public final float getRefreshRate() {
        return this.refreshRate;
    }

    public final int getFlags() {
        return this.flags;
    }

    public final boolean fpFetchHoldsTap() {
        return this.hasTouch;
    }

    public final boolean fpFetchTapKnown() {
        return this.touchKnown;
    }

    public /* synthetic */ CastDisplayInfo(int i, String str, int i2, int i3, int i4, float f, int i5, boolean z, boolean z2, List list, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, i3, i4, f, i5, z, z2, (i6 & 512) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<String> fpFetchTapDevices() {
        return this.touchDevices;
    }

    public final boolean fpVerifyPresentation() {
        return (this.flags & 8) != 0;
    }

    public final boolean isPrivate() {
        return (this.flags & 4) != 0;
    }

    public final boolean isTrusted() {
        return (this.flags & FLAG_TRUSTED) != 0;
    }

    public final String fpDimCopy() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.width);
        sb.append((char) 215);
        sb.append(this.height);
        if (this.refreshRate > 1.0f) {
            sb.append(" · ");
            sb.append(MathKt.roundToInt(this.refreshRate));
            sb.append("Hz");
        }
        return sb.toString();
    }

    public final String fpBaseCaption() {
        return "屏幕 " + this.id;
    }
}
