package com.zcplay.ext.blindspot;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BlindSpotUiTheme.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\fJ\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0007J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u0007J\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0007J\u0016\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\fJ\u0018\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0007J \u0010 \u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u0007J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotUiTheme;", "", "<init>", "()V", "AUTO_SMALLEST_WIDTH_DP", "", "PRIMARY_CTA_TEXT", "", "COPPER_ACCENT", "COPPER_BRIGHT", "CYAN_PIP", "isNight", "", "context", "Landroid/content/Context;", "resolveScale", "activity", "Landroid/app/Activity;", "primaryText", "night", "secondaryText", "faintText", "glassCard", "Landroid/graphics/drawable/Drawable;", "scaler", "Lcom/zcplay/ext/blindspot/BlindSpotUiScaler;", "radiusDp", "recessedCard", "Landroid/graphics/drawable/GradientDrawable;", "hudGlassBar", "sectionAccentBar", "primaryCopperButton", "secondaryGlassButton", "dotDrawable", "color", "GlassCardDrawable", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotUiTheme {
    private static final float AUTO_SMALLEST_WIDTH_DP = 720.0f;
    public static final int COPPER_ACCENT = -1658752;
    public static final int COPPER_BRIGHT = -996961;
    public static final int CYAN_PIP = -9578497;
    public static final BlindSpotUiTheme INSTANCE = new BlindSpotUiTheme();
    public static final int PRIMARY_CTA_TEXT = -12899037;

    public final int faintText(boolean night) {
        return night ? -8023133 : -8681579;
    }

    public final int primaryText(boolean night) {
        return night ? -1117191 : -14932944;
    }

    public final int secondaryText(boolean night) {
        return night ? -6049859 : -10852490;
    }

    private BlindSpotUiTheme() {
    }

    public final boolean isNight(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotUiTheme blindSpotUiTheme = this;
            Object objInvoke = context.getClass().getMethod("getCurrentAppNight", null).invoke(context, null);
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            Result.constructor-impl(Unit.INSTANCE);
            return (context.getResources().getConfiguration().uiMode & 48) != 16;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final float resolveScale(Activity activity) {
        Object obj;
        Resources resources;
        Intrinsics.checkNotNullParameter(activity, "activity");
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        Context applicationContext = activity.getApplicationContext();
        DisplayMetrics displayMetrics2 = (applicationContext == null || (resources = applicationContext.getResources()) == null) ? null : resources.getDisplayMetrics();
        if (displayMetrics2 != null && displayMetrics.densityDpi != displayMetrics2.densityDpi) {
            return 1.0f;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(displayMetrics.density, 0.75f);
        try {
            Result.Companion companion = Result.Companion;
            BlindSpotUiTheme blindSpotUiTheme = this;
            obj = Result.constructor-impl(Integer.valueOf(activity.getSharedPreferences("diplay", 0).getInt("interface_size", 0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = 0;
        }
        int iIntValue = ((Number) obj).intValue();
        float fMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) / fCoerceAtLeast;
        if (CollectionsKt.listOf(new Integer[]{100, 125, 150, 200}).contains(Integer.valueOf(iIntValue))) {
            return iIntValue / 100.0f;
        }
        if (fMin <= AUTO_SMALLEST_WIDTH_DP) {
            return 1.0f;
        }
        return RangesKt.coerceIn(fMin / AUTO_SMALLEST_WIDTH_DP, 1.0f, 1.85f);
    }

    public final Drawable glassCard(BlindSpotUiScaler scaler, boolean night, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        return new GlassCardDrawable(scaler.dpF(radiusDp), RangesKt.coerceAtLeast(scaler.dpF(1.0f), 1.0f), night);
    }

    public static /* synthetic */ GradientDrawable recessedCard$default(BlindSpotUiTheme blindSpotUiTheme, BlindSpotUiScaler blindSpotUiScaler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 12;
        }
        return blindSpotUiTheme.recessedCard(blindSpotUiScaler, z, i);
    }

    public final GradientDrawable recessedCard(BlindSpotUiScaler scaler, boolean night, int radiusDp) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        if (night) {
            iArr = new int[]{-1206378712, -1475209441};
        } else {
            iArr = new int[]{-654903045, -991170314};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), night ? 517268468 : 864657592);
        return gradientDrawable;
    }

    public static /* synthetic */ GradientDrawable hudGlassBar$default(BlindSpotUiTheme blindSpotUiTheme, BlindSpotUiScaler blindSpotUiScaler, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 12;
        }
        return blindSpotUiTheme.hudGlassBar(blindSpotUiScaler, i);
    }

    public final GradientDrawable hudGlassBar(BlindSpotUiScaler scaler, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-602201814, -737011937});
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), 651486196);
        return gradientDrawable;
    }

    public final GradientDrawable sectionAccentBar(BlindSpotUiScaler scaler, boolean night) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        if (night) {
            iArr = new int[]{-2707062, -6522023};
        } else {
            iArr = new int[]{-3765675, -6925272};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setCornerRadius(scaler.dpF(2.0f));
        return gradientDrawable;
    }

    public static /* synthetic */ GradientDrawable primaryCopperButton$default(BlindSpotUiTheme blindSpotUiTheme, BlindSpotUiScaler blindSpotUiScaler, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 9;
        }
        return blindSpotUiTheme.primaryCopperButton(blindSpotUiScaler, i);
    }

    public final GradientDrawable primaryCopperButton(BlindSpotUiScaler scaler, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{COPPER_BRIGHT, COPPER_ACCENT, -2383762});
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), 1509941951);
        return gradientDrawable;
    }

    public static /* synthetic */ GradientDrawable secondaryGlassButton$default(BlindSpotUiTheme blindSpotUiTheme, BlindSpotUiScaler blindSpotUiScaler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 9;
        }
        return blindSpotUiTheme.secondaryGlassButton(blindSpotUiScaler, z, i);
    }

    public final GradientDrawable secondaryGlassButton(BlindSpotUiScaler scaler, boolean night, int radiusDp) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        if (night) {
            iArr = new int[]{-701877699, -702470094};
        } else {
            iArr = new int[]{-553648129, -991170314};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), night ? 517268468 : 814325944);
        return gradientDrawable;
    }

    public final GradientDrawable dotDrawable(int color) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(color);
        return gradientDrawable;
    }

    /* JADX INFO: compiled from: BlindSpotUiTheme.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0011H\u0016J\u0012\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0011H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotUiTheme$GlassCardDrawable;", "Landroid/graphics/drawable/Drawable;", "radius", "", "strokeWidth", "night", "", "<init>", "(FFZ)V", "paint", "Landroid/graphics/Paint;", "area", "Landroid/graphics/RectF;", "inner", "fill", "Landroid/graphics/Shader;", "drawAlpha", "", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "draw", "canvas", "Landroid/graphics/Canvas;", "getOutline", "outline", "Landroid/graphics/Outline;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class GlassCardDrawable extends Drawable {
        private Shader fill;
        private final boolean night;
        private final float radius;
        private final float strokeWidth;
        private final Paint paint = new Paint(5);
        private final RectF area = new RectF();
        private final RectF inner = new RectF();
        private int drawAlpha = 255;

        @Override // android.graphics.drawable.Drawable
        @Deprecated(message = "Deprecated in Android")
        public int getOpacity() {
            return -3;
        }

        public GlassCardDrawable(float f, float f2, boolean z) {
            this.radius = f;
            this.strokeWidth = f2;
            this.night = z;
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect bounds) {
            LinearGradient linearGradient;
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.area.set(bounds);
            this.inner.set(this.area);
            RectF rectF = this.inner;
            float f = this.strokeWidth;
            rectF.inset(f * 0.5f, f * 0.5f);
            if (bounds.isEmpty()) {
                linearGradient = null;
            } else {
                linearGradient = new LinearGradient(this.area.left, this.area.top, this.area.right, this.area.bottom, this.night ? new int[]{-232839633, -350938076} : new int[]{-218103809, -420679178}, (float[]) null, Shader.TileMode.CLAMP);
            }
            this.fill = linearGradient;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setShader(this.fill);
            this.paint.setAlpha(this.drawAlpha);
            RectF rectF = this.area;
            float f = this.radius;
            canvas.drawRoundRect(rectF, f, f, this.paint);
            if (this.radius > 0.0f) {
                this.paint.setShader(null);
                this.paint.setStyle(Paint.Style.STROKE);
                this.paint.setStrokeWidth(this.strokeWidth);
                this.paint.setColor(this.night ? 651354352 : -654311425);
                RectF rectF2 = this.inner;
                float f2 = this.radius;
                canvas.drawRoundRect(rectF2, f2, f2, this.paint);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void getOutline(Outline outline) {
            Intrinsics.checkNotNullParameter(outline, "outline");
            outline.setRoundRect(getBounds(), this.radius);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int alpha) {
            this.drawAlpha = alpha;
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter filter) {
            this.paint.setColorFilter(filter);
            invalidateSelf();
        }
    }
}
