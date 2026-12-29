package com.shilapi.xcertplay.media;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarPlayVideoLayout.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/media/CarPlayVideoLayout;", "", "left", "", "top", "width", "height", "<init>", "(FFFF)V", "getLeft", "()F", "getTop", "getWidth", "getHeight", "contains", "", "x", "y", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CarPlayVideoLayout {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final float height;
    private final float left;
    private final float top;
    private final float width;

    public static /* synthetic */ CarPlayVideoLayout copy$default(CarPlayVideoLayout carPlayVideoLayout, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = carPlayVideoLayout.left;
        }
        if ((i & 2) != 0) {
            f2 = carPlayVideoLayout.top;
        }
        if ((i & 4) != 0) {
            f3 = carPlayVideoLayout.width;
        }
        if ((i & 8) != 0) {
            f4 = carPlayVideoLayout.height;
        }
        return carPlayVideoLayout.copy(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    public final CarPlayVideoLayout copy(float left, float top, float width, float height) {
        return new CarPlayVideoLayout(left, top, width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarPlayVideoLayout)) {
            return false;
        }
        CarPlayVideoLayout carPlayVideoLayout = (CarPlayVideoLayout) other;
        return Float.compare(this.left, carPlayVideoLayout.left) == 0 && Float.compare(this.top, carPlayVideoLayout.top) == 0 && Float.compare(this.width, carPlayVideoLayout.width) == 0 && Float.compare(this.height, carPlayVideoLayout.height) == 0;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.left) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.width)) * 31) + Float.hashCode(this.height);
    }

    public String toString() {
        return "CarPlayVideoLayout(left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public CarPlayVideoLayout(float f, float f2, float f3, float f4) {
        this.left = f;
        this.top = f2;
        this.width = f3;
        this.height = f4;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getLeft() {
        return this.left;
    }

    public final float getTop() {
        return this.top;
    }

    public final float getWidth() {
        return this.width;
    }

    public final boolean contains(float x, float y) {
        float f = this.left;
        if (x < f || x > f + this.width) {
            return false;
        }
        float f2 = this.top;
        return y >= f2 && y <= f2 + this.height;
    }

    /* JADX INFO: compiled from: CarPlayVideoLayout.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007J&\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¨\u0006\u0010"}, d2 = {"Lcom/shilapi/xcertplay/media/CarPlayVideoLayout$Companion;", "", "<init>", "()V", "fitArea", "Lcom/shilapi/xcertplay/media/CarPlayVideoLayout;", "canvasWidth", "", "canvasHeight", "originX", "originY", "areaWidth", "areaHeight", "viewWidth", "viewHeight", "fit", "shared"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CarPlayVideoLayout fitArea(int canvasWidth, int canvasHeight, int originX, int originY, int areaWidth, int areaHeight, int viewWidth, int viewHeight) {
            if (areaWidth <= 0 || areaHeight <= 0) {
                return fit(canvasWidth, canvasHeight, viewWidth, viewHeight);
            }
            CarPlayVideoLayout carPlayVideoLayoutFit = fit(areaWidth, areaHeight, viewWidth, viewHeight);
            float width = carPlayVideoLayoutFit.getWidth() / areaWidth;
            return new CarPlayVideoLayout(carPlayVideoLayoutFit.getLeft() - (originX * width), carPlayVideoLayoutFit.getTop() - (originY * width), canvasWidth * width, canvasHeight * width);
        }

        public final CarPlayVideoLayout fit(int canvasWidth, int canvasHeight, int viewWidth, int viewHeight) {
            if (canvasWidth <= 0 || canvasHeight <= 0 || viewWidth <= 0 || viewHeight <= 0) {
                return new CarPlayVideoLayout(0.0f, 0.0f, RangesKt.coerceAtLeast(viewWidth, 0), RangesKt.coerceAtLeast(viewHeight, 0));
            }
            float f = viewWidth;
            float f2 = canvasWidth;
            float f3 = viewHeight;
            float f4 = canvasHeight;
            float fMin = Math.min(f / f2, f3 / f4);
            float f5 = f2 * fMin;
            float f6 = f4 * fMin;
            return new CarPlayVideoLayout((f - f5) / 2.0f, (f3 - f6) / 2.0f, f5, f6);
        }
    }
}
