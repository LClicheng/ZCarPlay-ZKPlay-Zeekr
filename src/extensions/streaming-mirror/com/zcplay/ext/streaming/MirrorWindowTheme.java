package com.zcplay.ext.streaming;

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
import java.lang.reflect.Method;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StreamingMirrorFloatingWindowView.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001)B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\rJ\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\rJ \u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u0007J\u0018\u0010!\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0007J\u0016\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\rJ\u0018\u0010#\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0007J \u0010$\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u0007J \u0010%\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\u0007J\u0018\u0010&\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0007J\u000e\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/zcplay/ext/streaming/MirrorWindowTheme;", "", "<init>", "()V", "AUTO_SMALLEST_WIDTH_DP", "", "PRIMARY_CTA_TEXT", "", "GOOD_DOT_NIGHT", "GOOD_DOT_DAY", "WARN_DOT_NIGHT", "WARN_DOT_DAY", "isNight", "", "context", "Landroid/content/Context;", "resolveScale", "activity", "Landroid/app/Activity;", "primaryText", "night", "secondaryText", "faintText", "goodDot", "warnDot", "glassCard", "Landroid/graphics/drawable/Drawable;", "scaler", "Lcom/zcplay/ext/streaming/MirrorUiScaler;", "radiusDp", "remoteBackdrop", "Landroid/graphics/drawable/GradientDrawable;", "recessedBar", "hudGlassBar", "sectionAccentBar", "primaryCopperButton", "secondaryGlassButton", "subtlePillButton", "dangerGlassButton", "dotDrawable", "color", "MirrorGlassCardDrawable", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MirrorWindowTheme {
    private static final float AUTO_SMALLEST_WIDTH_DP = 720.0f;
    public static final int GOOD_DOT_DAY = -12686763;
    public static final int GOOD_DOT_NIGHT = -5190981;
    public static final MirrorWindowTheme INSTANCE = new MirrorWindowTheme();
    public static final int PRIMARY_CTA_TEXT = -12899037;
    public static final int WARN_DOT_DAY = -6527178;
    public static final int WARN_DOT_NIGHT = -1590640;

    public final int faintText(boolean night) {
        return night ? -8023133 : -8681579;
    }

    public final int fpOpGoodDot(boolean z) {
        return z ? GOOD_DOT_NIGHT : GOOD_DOT_DAY;
    }

    public final int primaryText(boolean night) {
        return night ? -1117191 : -14932944;
    }

    public final int secondaryText(boolean night) {
        return night ? -6049859 : -10852490;
    }

    public final int warnDot(boolean night) {
        return night ? WARN_DOT_NIGHT : WARN_DOT_DAY;
    }

    private MirrorWindowTheme() {
    }

    public final boolean isNight(Context context) {
        Method method;
        Method method2;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            MirrorWindowTheme mirrorWindowTheme = this;
            Object objInvoke = context.getClass().getMethod("getCurrentAppNight", null).invoke(context, null);
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            Result.constructor-impl(Unit.INSTANCE);
            try {
                Result.Companion companion2 = Result.Companion;
                MirrorWindowTheme mirrorWindowTheme2 = this;
                Class<?> cls = Class.forName("com.shilapi.xcertplay.AppAppearanceRuntime");
                Object obj = cls.getField("INSTANCE").get(null);
                Method[] methods = cls.getMethods();
                Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                Method[] methodArr = methods;
                int length = methodArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        method = null;
                        break;
                    }
                    method = methodArr[i];
                    Method method3 = method;
                    if (Intrinsics.areEqual(method3.getName(), "isNight") && MirrorWindowTheme$$ExternalSyntheticBackport0.m(method3) == 0) {
                        break;
                    }
                    i++;
                }
                Method method4 = method;
                if (method4 == null) {
                    Method[] methods2 = cls.getMethods();
                    Intrinsics.checkNotNullExpressionValue(methods2, "getMethods(...)");
                    Method[] methodArr2 = methods2;
                    int length2 = methodArr2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            method2 = null;
                            break;
                        }
                        method2 = methodArr2[i2];
                        Method method5 = method2;
                        if (Intrinsics.areEqual(method5.getName(), "getCurrentNight") && MirrorWindowTheme$$ExternalSyntheticBackport0.m(method5) == 0) {
                            break;
                        }
                        i2++;
                    }
                    method4 = method2;
                }
                Object objInvoke2 = method4 != null ? method4.invoke(obj, null) : null;
                if (objInvoke2 instanceof Boolean) {
                    return ((Boolean) objInvoke2).booleanValue();
                }
                Result.constructor-impl(Unit.INSTANCE);
                return (context.getResources().getConfiguration().uiMode & 48) != 16;
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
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
            MirrorWindowTheme mirrorWindowTheme = this;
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
        return RangesKt.coerceIn(fMin / AUTO_SMALLEST_WIDTH_DP, 1.0f, 2.15f);
    }

    public final Drawable glassCard(MirrorUiScaler scaler, boolean night, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        return new MirrorGlassCardDrawable(scaler.dpF(radiusDp), RangesKt.coerceAtLeast(scaler.dpF(1.0f), 1.0f), night);
    }

    public final GradientDrawable fpPeerBackdrop(boolean z) {
        int[] iArr;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TL_BR;
        if (z) {
            iArr = new int[]{-15395047, -15789288, -15657701};
        } else {
            iArr = new int[]{-987157, -1381137, -1709329};
        }
        return new GradientDrawable(orientation, iArr);
    }

    public static /* synthetic */ GradientDrawable recessedBar$default(MirrorWindowTheme mirrorWindowTheme, MirrorUiScaler mirrorUiScaler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return mirrorWindowTheme.recessedBar(mirrorUiScaler, z, i);
    }

    public final GradientDrawable recessedBar(MirrorUiScaler scaler, boolean night, int radiusDp) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        if (night) {
            iArr = new int[]{1158286867, 722211095};
        } else {
            iArr = new int[]{-1761607681, 1338495969};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), night ? 449436398 : -419430401);
        return gradientDrawable;
    }

    public static /* synthetic */ GradientDrawable hudGlassBar$default(MirrorWindowTheme mirrorWindowTheme, MirrorUiScaler mirrorUiScaler, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 12;
        }
        return mirrorWindowTheme.hudGlassBar(mirrorUiScaler, i);
    }

    public final GradientDrawable hudGlassBar(MirrorUiScaler scaler, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-602201814, -737011937});
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), 651486196);
        return gradientDrawable;
    }

    public final GradientDrawable sectionAccentBar(MirrorUiScaler scaler, boolean night) {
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

    public static /* synthetic */ GradientDrawable primaryCopperButton$default(MirrorWindowTheme mirrorWindowTheme, MirrorUiScaler mirrorUiScaler, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 9;
        }
        return mirrorWindowTheme.primaryCopperButton(mirrorUiScaler, i);
    }

    public final GradientDrawable primaryCopperButton(MirrorUiScaler scaler, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-996961, -1658752, -2383762});
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), 1509941951);
        return gradientDrawable;
    }

    public static /* synthetic */ GradientDrawable secondaryGlassButton$default(MirrorWindowTheme mirrorWindowTheme, MirrorUiScaler mirrorUiScaler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 9;
        }
        return mirrorWindowTheme.secondaryGlassButton(mirrorUiScaler, z, i);
    }

    public final GradientDrawable secondaryGlassButton(MirrorUiScaler scaler, boolean night, int radiusDp) {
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

    public static /* synthetic */ GradientDrawable subtlePillButton$default(MirrorWindowTheme mirrorWindowTheme, MirrorUiScaler mirrorUiScaler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 9;
        }
        return mirrorWindowTheme.subtlePillButton(mirrorUiScaler, z, i);
    }

    public final GradientDrawable subtlePillButton(MirrorUiScaler scaler, boolean night, int radiusDp) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        if (night) {
            iArr = new int[]{-870044618, -870571220};
        } else {
            iArr = new int[]{-855638017, -1393757706};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), night ? 483714036 : 713662648);
        return gradientDrawable;
    }

    public static /* synthetic */ GradientDrawable dangerGlassButton$default(MirrorWindowTheme mirrorWindowTheme, MirrorUiScaler mirrorUiScaler, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 9;
        }
        return mirrorWindowTheme.dangerGlassButton(mirrorUiScaler, i);
    }

    public final GradientDrawable dangerGlassButton(MirrorUiScaler scaler, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-866703056, -867950810});
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), 955425708);
        return gradientDrawable;
    }

    public final GradientDrawable dotDrawable(int color) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(color);
        return gradientDrawable;
    }

    /* JADX INFO: compiled from: StreamingMirrorFloatingWindowView.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0011H\u0016J\u0012\u0010\u001e\u001a\u00020\u00132\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0011H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/zcplay/ext/streaming/MirrorWindowTheme$MirrorGlassCardDrawable;", "Landroid/graphics/drawable/Drawable;", "radius", "", "strokeWidth", "night", "", "<init>", "(FFZ)V", "paint", "Landroid/graphics/Paint;", "area", "Landroid/graphics/RectF;", "inner", "fill", "Landroid/graphics/Shader;", "drawAlpha", "", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "draw", "canvas", "Landroid/graphics/Canvas;", "getOutline", "outline", "Landroid/graphics/Outline;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class MirrorGlassCardDrawable extends Drawable {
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

        public MirrorGlassCardDrawable(float f, float f2, boolean z) {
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
                linearGradient = new LinearGradient(this.area.left, this.area.top, this.area.right, this.area.bottom, this.night ? new int[]{-350082767, -552133082} : new int[]{-989855745, -1460866570}, (float[]) null, Shader.TileMode.CLAMP);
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
                this.paint.setColor(this.night ? 517136624 : -654311425);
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
