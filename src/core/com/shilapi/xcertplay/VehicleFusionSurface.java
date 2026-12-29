package com.shilapi.xcertplay;

/* JADX INFO: compiled from: VehicleFusionLayout.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/shilapi/xcertplay/VehicleFusionSurface;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "()V", "background", "Landroid/graphics/drawable/Drawable;", "night", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VehicleFusionSurface {
    public static final com.shilapi.xcertplay.VehicleFusionSurface INSTANCE = new com.shilapi.xcertplay.VehicleFusionSurface();

    private VehicleFusionSurface() {
    }

    public final android.graphics.drawable.Drawable background(boolean night) {
        int[] iArr;
        android.graphics.drawable.GradientDrawable.Orientation orientation = android.graphics.drawable.GradientDrawable.Orientation.TL_BR;
        if (night) {
            iArr = new int[]{-15260872, -15458252};
        } else {
            iArr = new int[]{-2299404, -3219473};
        }
        return new android.graphics.drawable.GradientDrawable(orientation, iArr);
    }
}
