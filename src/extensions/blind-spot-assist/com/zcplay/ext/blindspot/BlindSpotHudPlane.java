package com.zcplay.ext.blindspot;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotHudPlane.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0002J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0016J.\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u0003J&\u0010$\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0003J\u001e\u0010(\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u001d\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotHudPlane;", "", "width", "", "height", "<init>", "(II)V", "getWidth", "()I", "getHeight", "x", "n", "y", "span", "rows", "minW", "minH", "maxW", "maxH", "viewport", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "left", "", "defaultFrame", "constrain", "rect", "decode", "value", "", "key", "adjust", "r", "grip", "Lcom/zcplay/ext/blindspot/HudGrip;", "dx", "dy", "nudge", "field", "Lcom/zcplay/ext/blindspot/HudField;", "delta", "project", "w", "h", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BlindSpotHudPlane {
    private final int height;
    private final int maxH;
    private final int maxW;
    private final int minH;
    private final int minW;
    private final int rows;
    private final int span;
    private final int width;

    /* JADX INFO: compiled from: BlindSpotHudPlane.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HudField.values().length];
            try {
                iArr[HudField.WIDTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HudField.HEIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HudField.X.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HudField.Y.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ BlindSpotHudPlane copy$default(BlindSpotHudPlane blindSpotHudPlane, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = blindSpotHudPlane.width;
        }
        if ((i3 & 2) != 0) {
            i2 = blindSpotHudPlane.height;
        }
        return blindSpotHudPlane.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public final BlindSpotHudPlane copy(int width, int height) {
        return new BlindSpotHudPlane(width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlindSpotHudPlane)) {
            return false;
        }
        BlindSpotHudPlane blindSpotHudPlane = (BlindSpotHudPlane) other;
        return this.width == blindSpotHudPlane.width && this.height == blindSpotHudPlane.height;
    }

    public int hashCode() {
        return (Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height);
    }

    public String toString() {
        return "BlindSpotHudPlane(width=" + this.width + ", height=" + this.height + ")";
    }

    public BlindSpotHudPlane(int i, int i2) {
        this.width = i;
        this.height = i2;
        int iCoerceIn = RangesKt.coerceIn(x(614), 1, i);
        this.span = iCoerceIn;
        int iCoerceIn2 = RangesKt.coerceIn(y(344), 1, i2);
        this.rows = iCoerceIn2;
        int iCoerceIn3 = RangesKt.coerceIn(x(172), 1, iCoerceIn);
        this.minW = iCoerceIn3;
        int iCoerceIn4 = RangesKt.coerceIn(y(116), 1, iCoerceIn2);
        this.minH = iCoerceIn4;
        this.maxW = RangesKt.coerceIn(x(450), iCoerceIn3, iCoerceIn);
        this.maxH = RangesKt.coerceIn(y(280), iCoerceIn4, iCoerceIn2);
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    private final int x(int n) {
        return MathKt.roundToInt((this.width * n) / 1024.0f);
    }

    private final int y(int n) {
        return MathKt.roundToInt((this.height * n) / 576.0f);
    }

    public final BlindSpotViewportRect viewport(boolean left) {
        return new BlindSpotViewportRect(left ? 0 : this.width - this.span, RangesKt.coerceIn(y(104), 0, this.height - this.rows), this.span, this.rows);
    }

    public final BlindSpotViewportRect fpBaseSlice(boolean z) {
        int left;
        int iCoerceIn = RangesKt.coerceIn(320, this.minW, this.maxW);
        int iCoerceIn2 = RangesKt.coerceIn(197, this.minH, this.maxH);
        if (Math.abs(this.width - 1024) <= 10 && Math.abs(this.height - 576) <= 6) {
            left = x(104);
        } else {
            left = BlindSpotHudProjectionLayoutKt.fpSideZoneHudBounds(this.width, this.height, true).getLeft();
        }
        int iCoerceIn3 = RangesKt.coerceIn(left, 0, this.span - iCoerceIn);
        int iRoundToInt = MathKt.roundToInt((this.height * 0.48f) - (iCoerceIn2 / 2.0f));
        if (!z) {
            iCoerceIn3 = (this.width - iCoerceIn3) - iCoerceIn;
        }
        return constrain(new BlindSpotViewportRect(iCoerceIn3, iRoundToInt, iCoerceIn, iCoerceIn2), z);
    }

    private final BlindSpotViewportRect constrain(BlindSpotViewportRect rect, boolean left) {
        BlindSpotViewportRect blindSpotViewportRectViewport = viewport(left);
        int iCoerceIn = RangesKt.coerceIn(rect.getWidth(), this.minW, this.maxW);
        int iCoerceIn2 = RangesKt.coerceIn(rect.getHeight(), this.minH, this.maxH);
        return new BlindSpotViewportRect(RangesKt.coerceIn(rect.getLeft(), blindSpotViewportRectViewport.getLeft(), blindSpotViewportRectViewport.getRight() - iCoerceIn), RangesKt.coerceIn(rect.getTop(), blindSpotViewportRectViewport.getTop(), blindSpotViewportRectViewport.getBottom() - iCoerceIn2), iCoerceIn, iCoerceIn2);
    }

    public final BlindSpotViewportRect decode(String value, boolean left) {
        List listSplit$default = value != null ? StringsKt.split$default(value, new char[]{','}, false, 0, 6, (Object) null) : null;
        if (listSplit$default == null || listSplit$default.size() != 4) {
            return fpBaseSlice(left);
        }
        List list = listSplit$default;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull == null) {
                return fpBaseSlice(left);
            }
            intOrNull.intValue();
            arrayList.add(intOrNull);
        }
        ArrayList arrayList2 = arrayList;
        BlindSpotViewportRect blindSpotViewportRect = new BlindSpotViewportRect(((Number) arrayList2.get(0)).intValue(), ((Number) arrayList2.get(1)).intValue(), ((Number) arrayList2.get(2)).intValue(), ((Number) arrayList2.get(3)).intValue());
        return Intrinsics.areEqual(constrain(blindSpotViewportRect, left), blindSpotViewportRect) ? blindSpotViewportRect : fpBaseSlice(left);
    }

    public final String key(boolean left) {
        return "blind_spot_hud_" + this.width + "x" + this.height + (left ? "_left" : "_right");
    }

    public final BlindSpotViewportRect adjust(BlindSpotViewportRect r, boolean left, HudGrip grip, int dx, int dy) {
        Intrinsics.checkNotNullParameter(r, "r");
        Intrinsics.checkNotNullParameter(grip, "grip");
        BlindSpotViewportRect blindSpotViewportRectViewport = viewport(left);
        if (grip == HudGrip.MOVE) {
            return constrain(BlindSpotViewportRect.copy$default(r, r.getLeft() + dx, r.getTop() + dy, 0, 0, 12, null), left);
        }
        int iCoerceIn = grip.getHorizontal() < 0 ? RangesKt.coerceIn(r.getLeft() + dx, Math.max(blindSpotViewportRectViewport.getLeft(), r.getRight() - this.maxW), r.getRight() - this.minW) : r.getLeft();
        int iCoerceIn2 = grip.getVertical() < 0 ? RangesKt.coerceIn(r.getTop() + dy, Math.max(blindSpotViewportRectViewport.getTop(), r.getBottom() - this.maxH), r.getBottom() - this.minH) : r.getTop();
        return new BlindSpotViewportRect(iCoerceIn, iCoerceIn2, (grip.getHorizontal() > 0 ? RangesKt.coerceIn(r.getRight() + dx, r.getLeft() + this.minW, Math.min(blindSpotViewportRectViewport.getRight(), r.getLeft() + this.maxW)) : r.getRight()) - iCoerceIn, (grip.getVertical() > 0 ? RangesKt.coerceIn(r.getBottom() + dy, r.getTop() + this.minH, Math.min(blindSpotViewportRectViewport.getBottom(), r.getTop() + this.maxH)) : r.getBottom()) - iCoerceIn2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final BlindSpotViewportRect fpOpNudge(BlindSpotViewportRect blindSpotViewportRect, boolean z, HudField hudField, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "r");
        Intrinsics.checkNotNullParameter(hudField, "field");
        int i2 = WhenMappings.$EnumSwitchMapping$0[hudField.ordinal()];
        if (i2 == 1) {
            return z ? adjust(blindSpotViewportRect, true, HudGrip.E, i, 0) : adjust(blindSpotViewportRect, false, HudGrip.W, -i, 0);
        }
        if (i2 == 2) {
            return adjust(blindSpotViewportRect, z, HudGrip.S, 0, i);
        }
        if (i2 == 3) {
            return adjust(blindSpotViewportRect, z, HudGrip.MOVE, i, 0);
        }
        if (i2 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        return adjust(blindSpotViewportRect, z, HudGrip.MOVE, 0, i);
    }

    public final BlindSpotViewportRect project(BlindSpotViewportRect rect, int w, int h) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        if (w == this.width && h == this.height) {
            return rect;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(w, 1) / this.width;
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(h, 1) / this.height;
        int iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(rect.getLeft() * fCoerceAtLeast), 0, RangesKt.coerceAtLeast(w - 1, 0));
        int iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(rect.getTop() * fCoerceAtLeast2), 0, RangesKt.coerceAtLeast(h - 1, 0));
        return new BlindSpotViewportRect(iCoerceIn, iCoerceIn2, RangesKt.coerceAtLeast(MathKt.roundToInt(rect.getRight() * fCoerceAtLeast) - iCoerceIn, 1), RangesKt.coerceAtLeast(MathKt.roundToInt(rect.getBottom() * fCoerceAtLeast2) - iCoerceIn2, 1));
    }
}
