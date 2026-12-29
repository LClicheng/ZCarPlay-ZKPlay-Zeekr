package com.zcplay.ext.blindspot;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotHudPlane.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\u0080\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0014"}, d2 = {"Lcom/zcplay/ext/blindspot/HudGrip;", "", "horizontal", "", "vertical", "<init>", "(Ljava/lang/String;III)V", "getHorizontal", "()I", "getVertical", "MOVE", "W", "E", "N", "S", "NW", "NE", "SW", "SE", "Companion", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum HudGrip {
    MOVE(0, 0),
    W(-1, 0),
    E(1, 0),
    N(0, -1),
    S(0, 1),
    NW(-1, -1),
    NE(1, -1),
    SW(-1, 1),
    SE(1, 1);

    private final int horizontal;
    private final int vertical;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static EnumEntries<HudGrip> getEntries() {
        return $ENTRIES;
    }

    HudGrip(int i, int i2) {
        this.horizontal = i;
        this.vertical = i2;
    }

    public final int getHorizontal() {
        return this.horizontal;
    }

    public final int getVertical() {
        return this.vertical;
    }

    /* JADX INFO: compiled from: BlindSpotHudPlane.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/zcplay/ext/blindspot/HudGrip$Companion;", "", "<init>", "()V", "hit", "Lcom/zcplay/ext/blindspot/HudGrip;", "r", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "x", "", "y", "radius", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HudGrip fpOpHit(BlindSpotViewportRect blindSpotViewportRect, float f, float f2, float f3) {
            Intrinsics.checkNotNullParameter(blindSpotViewportRect, "r");
            if (f < blindSpotViewportRect.getLeft() - f3 || f > blindSpotViewportRect.getRight() + f3 || f2 < blindSpotViewportRect.getTop() - f3 || f2 > blindSpotViewportRect.getBottom() + f3) {
                return null;
            }
            int iHit$edge = hit$edge(f3, f, blindSpotViewportRect.getLeft(), blindSpotViewportRect.getWidth());
            int iHit$edge2 = hit$edge(f3, f2, blindSpotViewportRect.getTop(), blindSpotViewportRect.getHeight());
            for (HudGrip hudGrip : HudGrip.getEntries()) {
                if (hudGrip.getHorizontal() == iHit$edge && hudGrip.getVertical() == iHit$edge2) {
                    return hudGrip;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }

        private static final int hit$edge(float f, float f2, int i, int i2) {
            float fMin = Math.min(f, i2 * 0.28f);
            if (f2 <= i + fMin) {
                return -1;
            }
            return f2 >= ((float) (i + i2)) - fMin ? 1 : 0;
        }
    }
}
