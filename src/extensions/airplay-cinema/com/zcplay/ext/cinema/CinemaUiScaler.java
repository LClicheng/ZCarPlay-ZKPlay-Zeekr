package com.zcplay.ext.cinema;

import android.content.Context;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaTheme.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaUiScaler;", "", "context", "Landroid/content/Context;", "scale", "", "<init>", "(Landroid/content/Context;F)V", "getScale", "()F", "baseDensity", "getBaseDensity", "dp", "", "value", "dpF", "spPx", "screenWidthEffectiveDp", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaUiScaler {
    private final Context context;
    private final float scale;

    public CinemaUiScaler(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.scale = f;
    }

    public /* synthetic */ CinemaUiScaler(Context context, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? 1.0f : f);
    }

    public final float getScale() {
        return this.scale;
    }

    private final float getBaseDensity() {
        return RangesKt.coerceAtLeast(this.context.getResources().getDisplayMetrics().density, 0.75f);
    }

    public final int dp(int value) {
        return (int) ((value * getBaseDensity() * this.scale) + 0.5f);
    }

    public final float dpF(float value) {
        return value * getBaseDensity() * this.scale;
    }

    public final float spPx(float value) {
        return TypedValue.applyDimension(2, value, this.context.getResources().getDisplayMetrics()) * this.scale;
    }

    public final int fpSurfaceSpanEffectiveDp() {
        return MathKt.roundToInt(this.context.getResources().getDisplayMetrics().widthPixels / (getBaseDensity() * this.scale));
    }
}
