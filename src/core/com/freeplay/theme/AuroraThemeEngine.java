package com.freeplay.theme;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

/**
 * FreePlay 极光液态碳黑（Aurora Liquid Carbon）原生座舱视觉引擎：
 * - 深色模式：深曜石碳黑底（#090C12）+ 极光冰青强调色（#38E8C6）+ 16dp 干练玻璃卡片与微光顶边；
 * - 浅色模式：冷钛雾白底（#EEF3F7）+ 深海青强调色（#0D9488）+ 纯白磨砂层叠面块；
 * - 全原创「极光翼 F」品牌徽标与「座舱宽屏无线投屏」主视觉插画，彻底脱离旧版暖铜视觉语言。
 */
public final class AuroraThemeEngine {
    // 核心语义色常量（供全应用与自研面板/弹窗共享）
    public static final int DARK_CANVAS = 0xFF090C12;
    public static final int DARK_SURFACE = 0xFF121822;
    public static final int DARK_SURFACE_ELEVATED = 0xFF18202E;
    public static final int DARK_ACCENT = 0xFF38E8C6;
    public static final int DARK_ON_ACCENT = 0xFF061A18;
    public static final int DARK_TEXT_PRIMARY = 0xFFF1F6FA;
    public static final int DARK_TEXT_SECONDARY = 0xFF8FA0B5;

    public static final int LIGHT_CANVAS = 0xFFEEF3F7;
    public static final int LIGHT_SURFACE = 0xFFF8FAFC;
    public static final int LIGHT_ACCENT = 0xFF0D9488;
    public static final int LIGHT_ON_ACCENT = 0xFFFFFFFF;
    public static final int LIGHT_TEXT_PRIMARY = 0xFF0F172A;
    public static final int LIGHT_TEXT_SECONDARY = 0xFF475569;

    private static volatile Bitmap cachedDarkBackdrop;
    private static volatile Bitmap cachedLightBackdrop;

    private AuroraThemeEngine() {
    }

    public static int fpDp(Context context, int dp) {
        if (context == null || context.getResources() == null) {
            return dp;
        }
        return (int) (dp * context.getResources().getDisplayMetrics().density + 0.5f);
    }

    public static int fpHeroPrimaryTextColor() {
        return DARK_ON_ACCENT;
    }

    public static int fpBrandWordmarkColor(boolean night) {
        return night ? 0xD8E8F4FA : 0xD80F172A;
    }

    public static int fpFaintTextColor(boolean night) {
        return night ? 0xFF6B7D93 : 0xFF64748B;
    }

    public static int fpHairlineColor(boolean night) {
        return night ? 0x268CEAD8 : 0x240F172A;
    }

    public static int fpPeriodAccentColor(boolean night) {
        return night ? 0xFF38E8C6 : 0xFF0D9488;
    }

    public static int fpSectionTitleColor(boolean night) {
        return night ? 0xFFD7E6F0 : 0xFF1E293B;
    }

    public static int fpValueChipFillColor(boolean night) {
        return night ? 0x2238E8C6 : 0x1A0D9488;
    }

    public static int fpValueChipStrokeColor(boolean night) {
        return night ? 0x4538E8C6 : 0x420D9488;
    }

    public static int fpValueChipTextColor(boolean night) {
        return night ? 0xFF7FF5DE : 0xFF0F766E;
    }

    public static Drawable fpBackgroundDrawable(boolean night) {
        return new AuroraBackdropDrawable(night);
    }

    public static Drawable fpCardDrawable(Context context, boolean night, boolean isTray) {
        return new CarbonGlassCardDrawable(context, night, 16, isTray);
    }

    public static Drawable fpHeroCardDrawable(Context context, boolean night) {
        return new AuroraHeroCardDrawable(context, night);
    }

    public static Drawable fpHeroBottomBar(Context context, boolean night) {
        int[] colors = night
                ? new int[] { 0xA80B1018, 0x8C0E1622 }
                : new int[] { 0xD8FFFFFF, 0xCCF1F6FA };
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, colors);
        d.setCornerRadius(fpDp(context, 12));
        d.setStroke(Math.max(1, fpDp(context, 1)), night ? 0x2867E8D2 : 0x300F172A);
        return d;
    }

    public static Drawable fpRailDrawable(Context context, boolean night) {
        return new AuroraRailDrawable(context, night);
    }

    public static Drawable fpRailSelectedDrawable(Context context, boolean night) {
        int[] colors = night
                ? new int[] { 0x2E38E8C6, 0x161E90A0 }
                : new int[] { 0x240D9488, 0x120F766E };
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TL_BR, colors);
        d.setCornerRadius(fpDp(context, 14));
        d.setStroke(Math.max(1, fpDp(context, 1)), night ? 0x4A38E8C6 : 0x420D9488);
        return d;
    }

    public static Drawable fpRailIndicator(Context context, boolean night) {
        GradientDrawable d = new GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                night ? new int[] { 0xFF63F6DA, 0xFF1EC4B2 } : new int[] { 0xFF14B8A6, 0xFF0F766E });
        d.setCornerRadius(fpDp(context, 3));
        return d;
    }

    public static Drawable fpSectionAccentBar(Context context, boolean night) {
        GradientDrawable d = new GradientDrawable(
                GradientDrawable.Orientation.TOP_BOTTOM,
                night ? new int[] { 0xFF5CF4D6, 0xFF16A394 } : new int[] { 0xFF14B8A6, 0xFF0F766E });
        d.setCornerRadius(fpDp(context, 2));
        return d;
    }

    public static GradientDrawable fpHeroPrimaryFill(Context context, int radiusDp) {
        int r = radiusDp > 0 ? Math.min(radiusDp, 14) : 12;
        GradientDrawable d = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[] { 0xFF5FF5D8, 0xFF32E2C3, 0xFF18BDA8 });
        d.setCornerRadius(fpDp(context, r));
        d.setStroke(Math.max(1, fpDp(context, 1)), 0x66B8FFF0);
        return d;
    }

    public static GradientDrawable fpSecondaryButton(Context context, boolean night, int radiusDp) {
        int[] colors = night
                ? new int[] { 0xEB171F2C, 0xEB111722 }
                : new int[] { 0xF5FFFFFF, 0xECF1F5F9 };
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, colors);
        d.setCornerRadius(fpDp(context, radiusDp > 0 ? radiusDp : 12));
        d.setStroke(Math.max(1, fpDp(context, 1)), night ? 0x2E8CEAD8 : 0x330F172A);
        return d;
    }

    public static GradientDrawable fpSubtlePillButton(Context context, boolean night, int radiusDp) {
        int[] colors = night
                ? new int[] { 0xD8141B27, 0xCC0F151F }
                : new int[] { 0xECFFFFFF, 0xE2EEF3F8 };
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, colors);
        d.setCornerRadius(fpDp(context, radiusDp > 0 ? radiusDp : 12));
        d.setStroke(Math.max(1, fpDp(context, 1)), night ? 0x268CEAD8 : 0x2B0F172A);
        return d;
    }

    public static Drawable fpAttentionBanner(Context context, boolean night, int radiusDp) {
        int[] colors = night
                ? new int[] { 0x2EF5B74F, 0x16B45309 }
                : new int[] { 0x24D97706, 0x12F59E0B };
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, colors);
        d.setCornerRadius(fpDp(context, radiusDp > 0 ? radiusDp : 14));
        d.setStroke(Math.max(1, fpDp(context, 1)), night ? 0x55F5B74F : 0x4FD97706);
        return d;
    }

    public static GradientDrawable fpAccentFill(GradientDrawable shape, boolean isLightSystemBar) {
        shape.setOrientation(GradientDrawable.Orientation.TL_BR);
        if (!isLightSystemBar) {
            shape.setColors(new int[] { 0xFF5FF5D8, 0xFF32E2C3, 0xFF18BDA8 });
        } else {
            shape.setColors(new int[] { 0xFF14B8A6, 0xFF0D9488, 0xFF0F766E });
        }
        shape.setStroke(0, 0);
        return shape;
    }

    /** 返回 int[]{text, background, border}，toneOrdinal: 0=GOOD, 1=WARNING, 2=QUIET */
    public static int[] fpPillColors(boolean night, int toneOrdinal) {
        if (toneOrdinal == 0) {
            return night
                    ? new int[] { 0xFF5EF4D7, 0x2438E8C6, 0x4A38E8C6 }
                    : new int[] { 0xFF0F766E, 0x1C0D9488, 0x480D9488 };
        }
        if (toneOrdinal == 1) {
            return night
                    ? new int[] { 0xFFFCD34D, 0x2AF59E0B, 0x55F59E0B }
                    : new int[] { 0xFFB45309, 0x22D97706, 0x50D97706 };
        }
        return night
                ? new int[] { 0xFF9FB0C4, 0x20334155, 0x3864748B }
                : new int[] { 0xFF475569, 0x1864748B, 0x3664748B };
    }

    /** 返回 int[]{icon, top, bottom, border} */
    public static int[] fpQuickBadgeColors(boolean night, int index) {
        int m = Math.abs(index) % 4;
        if (m == 0) {
            return night
                    ? new int[] { 0xFF5EF4D7, 0x2C38E8C6, 0x1214534D, 0x3D38E8C6 }
                    : new int[] { 0xFF0F766E, 0x2614B8A6, 0x10FFFFFF, 0x380D9488 };
        }
        if (m == 1) {
            return night
                    ? new int[] { 0xFF60A5FA, 0x2C3B82F6, 0x121E3A8A, 0x3D60A5FA }
                    : new int[] { 0xFF1D4ED8, 0x223B82F6, 0x10FFFFFF, 0x382563EB };
        }
        if (m == 2) {
            return night
                    ? new int[] { 0xFF34D399, 0x2C10B981, 0x12064E3B, 0x3D34D399 }
                    : new int[] { 0xFF047857, 0x2210B981, 0x10FFFFFF, 0x38059669 };
        }
        return night
                ? new int[] { 0xFFA5B4FC, 0x2C6366F1, 0x12312E81, 0x3D818CF8 }
                : new int[] { 0xFF4338CA, 0x226366F1, 0x10FFFFFF, 0x384F46E5 };
    }

    public static Drawable fpBrandIconDrawable(boolean night) {
        return new AuroraBrandIconDrawable(night);
    }

    public static Drawable fpHeroVisualDrawable(boolean night) {
        return new AuroraCockpitHeroDrawable(night);
    }

    private static Bitmap fpObtainBackdropBitmap(boolean night) {
        Bitmap cached = night ? cachedDarkBackdrop : cachedLightBackdrop;
        if (cached != null && !cached.isRecycled()) {
            return cached;
        }
        int w = 360;
        int h = 200;
        Bitmap bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bmp);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
        int[] base = night
                ? new int[] { 0xFF080B11, 0xFF0C121C, 0xFF090E16 }
                : new int[] { 0xFFF2F6FA, 0xFFEAF1F6, 0xFFE2ECF2 };
        p.setShader(new LinearGradient(0f, 0f, w, h, base, new float[] { 0f, 0.58f, 1f }, Shader.TileMode.CLAMP));
        c.drawRect(0f, 0f, w, h, p);

        // 左上极光青雾光晕
        p.setShader(new RadialGradient(
                w * (night ? 0.22f : 0.20f),
                h * (night ? 0.10f : 0.06f),
                Math.max(w, h) * 0.56f,
                night ? 0x2438E8C6 : 0x2A14B8A6,
                0x00000000,
                Shader.TileMode.CLAMP));
        c.drawRect(0f, 0f, w, h, p);

        // 右下深海冷蓝氛围光
        p.setShader(new RadialGradient(
                w * 0.86f,
                h * 0.72f,
                Math.max(w, h) * 0.62f,
                night ? 0x1E2563EB : 0x1F38BDF8,
                0x00000000,
                Shader.TileMode.CLAMP));
        c.drawRect(0f, 0f, w, h, p);

        if (night) {
            cachedDarkBackdrop = bmp;
        } else {
            cachedLightBackdrop = bmp;
        }
        return bmp;
    }

    private static int fpWithAlpha(int color, int alpha) {
        if (alpha >= 255) {
            return color;
        }
        int a = (Color.alpha(color) * alpha) / 255;
        return (color & 0x00FFFFFF) | (a << 24);
    }

    private static final class AuroraBackdropDrawable extends Drawable {
        private final Bitmap bmp;
        private final Paint paint = new Paint(Paint.FILTER_BITMAP_FLAG | Paint.DITHER_FLAG);
        private int drawAlpha = 255;

        AuroraBackdropDrawable(boolean night) {
            this.bmp = fpObtainBackdropBitmap(night);
        }

        @Override
        public void draw(Canvas canvas) {
            Rect b = getBounds();
            if (b.isEmpty()) return;
            paint.setAlpha(drawAlpha);
            canvas.drawBitmap(bmp, null, b, paint);
        }

        @Override
        public void setAlpha(int alpha) {
            this.drawAlpha = alpha;
            invalidateSelf();
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        @Override
        public int getOpacity() {
            return PixelFormat.OPAQUE;
        }
    }

    private static final class AuroraRailDrawable extends Drawable {
        private final boolean night;
        private final float radius;
        private final float stroke;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
        private final RectF area = new RectF();
        private final RectF inner = new RectF();
        private Shader fill;
        private int drawAlpha = 255;

        AuroraRailDrawable(Context ctx, boolean night) {
            this.night = night;
            this.radius = fpDp(ctx, 20);
            this.stroke = Math.max(1f, ctx.getResources().getDisplayMetrics().density);
        }

        @Override
        protected void onBoundsChange(Rect bounds) {
            area.set(bounds);
            inner.set(area);
            inner.inset(stroke * 0.5f, stroke * 0.5f);
            if (bounds.isEmpty()) {
                fill = null;
            } else {
                fill = new LinearGradient(
                        area.left, area.top, area.right, area.bottom,
                        night ? new int[] { 0xEB0E141E, 0xE60B1018 } : new int[] { 0xECFFFFFF, 0xE0F1F6FA },
                        null, Shader.TileMode.CLAMP);
            }
        }

        @Override
        public void draw(Canvas canvas) {
            if (area.isEmpty()) return;
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(fill);
            paint.setAlpha(drawAlpha);
            canvas.drawRoundRect(area, radius, radius, paint);
            paint.setShader(null);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(stroke);
            paint.setColor(fpWithAlpha(night ? 0x268CEAD8 : 0x260F172A, drawAlpha));
            canvas.drawRoundRect(inner, radius, radius, paint);
        }

        @Override
        public void getOutline(Outline outline) {
            outline.setRoundRect(getBounds(), radius);
        }

        @Override
        public void setAlpha(int alpha) {
            this.drawAlpha = alpha;
            invalidateSelf();
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        @Override
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }
    }

    private static final class CarbonGlassCardDrawable extends Drawable {
        private final boolean night;
        private final boolean isTray;
        private final float radius;
        private final float stroke;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
        private final RectF area = new RectF();
        private final RectF inner = new RectF();
        private Shader fill;
        private Shader topSheen;
        private int drawAlpha = 255;

        CarbonGlassCardDrawable(Context ctx, boolean night, int radiusDp, boolean isTray) {
            this.night = night;
            this.isTray = isTray;
            this.radius = fpDp(ctx, radiusDp);
            this.stroke = Math.max(1f, ctx.getResources().getDisplayMetrics().density);
        }

        @Override
        protected void onBoundsChange(Rect bounds) {
            area.set(bounds);
            inner.set(area);
            inner.inset(stroke * 0.5f, stroke * 0.5f);
            if (bounds.isEmpty()) {
                fill = null;
                topSheen = null;
                return;
            }
            int[] colors;
            if (night && isTray) {
                colors = new int[] { 0xE80E141F, 0xDF0A0F17 };
            } else if (night) {
                colors = new int[] { 0xE6131A26, 0xDD0F1520 };
            } else if (isTray) {
                colors = new int[] { 0xF0FFFFFF, 0xE6EDF3F8 };
            } else {
                colors = new int[] { 0xF6FFFFFF, 0xECF4F8FB };
            }
            fill = new LinearGradient(area.left, area.top, area.right, area.bottom, colors, null, Shader.TileMode.CLAMP);
            topSheen = new LinearGradient(
                    area.left + radius, area.top, area.right - radius, area.top,
                    new int[] { 0x00000000, night ? 0x385EF4D7 : 0xCCFFFFFF, 0x00000000 },
                    new float[] { 0f, 0.38f, 1f },
                    Shader.TileMode.CLAMP);
        }

        @Override
        public void draw(Canvas canvas) {
            if (area.isEmpty()) return;
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(fill);
            paint.setAlpha(drawAlpha);
            canvas.drawRoundRect(area, radius, radius, paint);
            paint.setShader(null);

            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(stroke);
            paint.setColor(fpWithAlpha(night ? 0x248CEAD8 : 0x260F172A, drawAlpha));
            canvas.drawRoundRect(inner, radius, radius, paint);

            if (topSheen != null && area.width() > radius * 2.5f) {
                paint.setShader(topSheen);
                paint.setAlpha(drawAlpha);
                canvas.drawLine(area.left + radius, area.top + stroke, area.right - radius, area.top + stroke, paint);
                paint.setShader(null);
            }
        }

        @Override
        public void getOutline(Outline outline) {
            outline.setRoundRect(getBounds(), radius);
        }

        @Override
        public void setAlpha(int alpha) {
            this.drawAlpha = alpha;
            invalidateSelf();
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        @Override
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }
    }

    private static final class AuroraHeroCardDrawable extends Drawable {
        private final boolean night;
        private final float radius;
        private final float stroke;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
        private final RectF area = new RectF();
        private final RectF inner = new RectF();
        private Shader baseFill;
        private Shader auroraGlow;
        private Shader deepGlow;
        private Shader borderShader;
        private int drawAlpha = 255;

        AuroraHeroCardDrawable(Context ctx, boolean night) {
            this.night = night;
            this.radius = fpDp(ctx, 20);
            this.stroke = Math.max(1f, ctx.getResources().getDisplayMetrics().density);
        }

        @Override
        protected void onBoundsChange(Rect bounds) {
            area.set(bounds);
            inner.set(area);
            inner.inset(stroke * 0.5f, stroke * 0.5f);
            if (bounds.isEmpty()) {
                baseFill = null;
                auroraGlow = null;
                deepGlow = null;
                borderShader = null;
                return;
            }
            float w = Math.max(area.width(), 1f);
            float h = Math.max(area.height(), 1f);
            baseFill = new LinearGradient(
                    area.left, area.top, area.right, area.bottom,
                    night ? new int[] { 0xFF101824, 0xFF0E1520, 0xFF0B111B }
                          : new int[] { 0xFFFFFFFF, 0xFFF5FAF9, 0xFFEBF4F5 },
                    new float[] { 0f, 0.55f, 1f },
                    Shader.TileMode.CLAMP);
            auroraGlow = new RadialGradient(
                    area.left + w * 0.84f, area.top + h * 0.24f, Math.max(w, h) * 0.62f,
                    night ? 0x2E38E8C6 : 0x2614B8A6, 0x00000000, Shader.TileMode.CLAMP);
            deepGlow = new RadialGradient(
                    area.left + w * 0.14f, area.top + h * 0.10f, Math.max(w, h) * 0.55f,
                    night ? 0x201D9BF0 : 0x1838BDF8, 0x00000000, Shader.TileMode.CLAMP);
            borderShader = new LinearGradient(
                    area.left, area.top, area.right, area.bottom,
                    night ? new int[] { 0x6638E8C6, 0x268CEAD8, 0x3838BDF8, 0x228CEAD8 }
                          : new int[] { 0x550D9488, 0x260F172A, 0x4014B8A6, 0x200F172A },
                    new float[] { 0f, 0.35f, 0.72f, 1f },
                    Shader.TileMode.CLAMP);
        }

        @Override
        public void draw(Canvas canvas) {
            if (area.isEmpty()) return;
            paint.setStyle(Paint.Style.FILL);
            paint.setAlpha(drawAlpha);
            paint.setShader(baseFill);
            canvas.drawRoundRect(area, radius, radius, paint);
            if (auroraGlow != null) {
                paint.setShader(auroraGlow);
                canvas.drawRoundRect(area, radius, radius, paint);
            }
            if (deepGlow != null) {
                paint.setShader(deepGlow);
                canvas.drawRoundRect(area, radius, radius, paint);
            }
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(stroke);
            paint.setShader(borderShader);
            canvas.drawRoundRect(inner, radius, radius, paint);
            paint.setShader(null);
        }

        @Override
        public void getOutline(Outline outline) {
            outline.setRoundRect(getBounds(), radius);
        }

        @Override
        public void setAlpha(int alpha) {
            this.drawAlpha = alpha;
            invalidateSelf();
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        @Override
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }
    }

    /**
     * 全原创 FreePlay 品牌徽标：深曜石碳黑圆角底板 + 极光冰青发光边缘 +
     * 几何流线型双翼「F」字标 + 右上无线 CarPlay 信号弧，高辨识度且与原版彻底区分。
     */
    private static final class AuroraBrandIconDrawable extends Drawable {
        private final boolean night;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
        private final RectF plate = new RectF(6f, 6f, 96f, 96f);
        private final Path wingTop = new Path();
        private final Path wingMid = new Path();
        private final Path stem = new Path();
        private int drawAlpha = 255;

        AuroraBrandIconDrawable(boolean night) {
            this.night = night;
            // 几何「Z」对角光带主干
            stem.moveTo(72f, 25f);
            stem.lineTo(66f, 36f);
            stem.lineTo(33f, 66f);
            stem.lineTo(20f, 77f);
            stem.lineTo(26f, 66f);
            stem.lineTo(58f, 36f);
            stem.close();

            // 几何「Z」上极光飞翼
            wingTop.moveTo(22f, 25f);
            wingTop.lineTo(72f, 25f);
            wingTop.lineTo(66f, 36f);
            wingTop.lineTo(20f, 36f);
            wingTop.close();

            // 几何「Z」下极光飞翼
            wingMid.moveTo(20f, 77f);
            wingMid.lineTo(68f, 77f);
            wingMid.lineTo(73f, 66f);
            wingMid.lineTo(29f, 66f);
            wingMid.close();
        }

        @Override
        public void draw(Canvas canvas) {
            Rect b = getBounds();
            if (b.isEmpty()) return;
            float size = Math.min(b.width(), b.height());
            float dx = b.left + (b.width() - size) * 0.5f;
            float dy = b.top + (b.height() - size) * 0.5f;
            float scale = size / 102f;

            int save = canvas.save();
            canvas.translate(dx, dy);
            canvas.scale(scale, scale);

            // 底板
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(new LinearGradient(
                    6f, 6f, 96f, 96f,
                    night ? new int[] { 0xFF101926, 0xFF0A0F18 } : new int[] { 0xFF0F1E2A, 0xFF0A141E },
                    null, Shader.TileMode.CLAMP));
            paint.setAlpha(drawAlpha);
            canvas.drawRoundRect(plate, 24f, 24f, paint);

            // 右上极光光晕
            paint.setShader(new RadialGradient(78f, 24f, 56f, 0x4438E8C6, 0x00000000, Shader.TileMode.CLAMP));
            canvas.drawRoundRect(plate, 24f, 24f, paint);

            // 发光描边
            paint.setShader(new LinearGradient(
                    6f, 6f, 96f, 96f,
                    new int[] { 0x9938E8C6, 0x2638E8C6, 0x6638BDF8 },
                    null, Shader.TileMode.CLAMP));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2.4f);
            canvas.drawRoundRect(plate, 24f, 24f, paint);

            // 几何「Z」对角主干（冷白）
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(new LinearGradient(24f, 26f, 43f, 75f, 0xFFF8FAFC, 0xFFBDEFE6, Shader.TileMode.CLAMP));
            paint.setAlpha(drawAlpha);
            canvas.drawPath(stem, paint);

            // 上下极光冰青飞翼
            paint.setShader(new LinearGradient(28f, 26f, 74f, 58f, 0xFF67F9DC, 0xFF1AC2B1, Shader.TileMode.CLAMP));
            canvas.drawPath(wingTop, paint);
            canvas.drawPath(wingMid, paint);

            // 右下双层无线连接波纹弧
            paint.setShader(null);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(3.6f);
            paint.setColor(fpWithAlpha(0xFF38E8C6, drawAlpha));
            RectF arc1 = new RectF(53f, 54f, 79f, 80f);
            canvas.drawArc(arc1, -18f, 76f, false, paint);
            paint.setStrokeWidth(3.0f);
            paint.setColor(fpWithAlpha(0x8838BDF8, drawAlpha));
            RectF arc2 = new RectF(46f, 47f, 86f, 87f);
            canvas.drawArc(arc2, -22f, 82f, false, paint);

            canvas.restoreToCount(save);
        }

        @Override
        public void setAlpha(int alpha) {
            this.drawAlpha = alpha;
            invalidateSelf();
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        @Override
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }
    }

    /**
     * 全原创首页座舱主视觉：极光宽屏中控轮廓 + 同心无线信号波 + 中央流光播放棱锥 + 声学频谱条。
     */
    private static final class AuroraCockpitHeroDrawable extends Drawable {
        private final boolean night;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.DITHER_FLAG);
        private int drawAlpha = 255;

        AuroraCockpitHeroDrawable(boolean night) {
            this.night = night;
        }

        @Override
        public void draw(Canvas canvas) {
            Rect b = getBounds();
            if (b.isEmpty()) return;
            float scale = Math.min(b.width() / 220f, b.height() / 160f);
            float ox = b.left + (b.width() - 220f * scale) * 0.5f;
            float oy = b.top + (b.height() - 160f * scale) * 0.5f;

            int save = canvas.save();
            canvas.translate(ox, oy);
            canvas.scale(scale, scale);

            // 背景柔和极光光场
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(new RadialGradient(118f, 78f, 92f,
                    night ? 0x3038E8C6 : 0x240D9488, 0x00000000, Shader.TileMode.CLAMP));
            paint.setAlpha(drawAlpha);
            canvas.drawCircle(118f, 78f, 92f, paint);

            // 主座舱宽屏玻璃框
            RectF screen = new RectF(26f, 26f, 196f, 126f);
            paint.setShader(new LinearGradient(
                    26f, 26f, 196f, 126f,
                    night ? new int[] { 0xEB131D2D, 0xDE0B111C } : new int[] { 0xF5FFFFFF, 0xE8EBF5F6 },
                    null, Shader.TileMode.CLAMP));
            canvas.drawRoundRect(screen, 22f, 22f, paint);

            // 宽屏极光渐层边框
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(2.0f);
            paint.setShader(new LinearGradient(
                    26f, 26f, 196f, 126f,
                    night ? new int[] { 0xBB38E8C6, 0x3360A5FA, 0x8838BDF8 }
                          : new int[] { 0xAA0D9488, 0x330F172A, 0x770284C7 },
                    null, Shader.TileMode.CLAMP));
            canvas.drawRoundRect(screen, 22f, 22f, paint);

            // 左侧 Dock 指示条（模拟 CarPlay 侧边栏）
            paint.setShader(null);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(fpWithAlpha(night ? 0x2A38E8C6 : 0x240D9488, drawAlpha));
            canvas.drawRoundRect(new RectF(38f, 40f, 58f, 112f), 8f, 8f, paint);
            paint.setColor(fpWithAlpha(night ? 0xFF38E8C6 : 0xFF0D9488, drawAlpha));
            canvas.drawCircle(48f, 54f, 4.2f, paint);
            paint.setColor(fpWithAlpha(night ? 0x6694A3B8 : 0x66475569, drawAlpha));
            canvas.drawCircle(48f, 74f, 3.6f, paint);
            canvas.drawCircle(48f, 94f, 3.6f, paint);

            // 右侧中央极光播放棱标
            Path tri = new Path();
            tri.moveTo(108f, 57f);
            tri.lineTo(136f, 73f);
            tri.lineTo(108f, 89f);
            tri.close();
            paint.setShader(new LinearGradient(108f, 56f, 138f, 90f,
                    night ? 0xFF67F9DC : 0xFF14B8A6,
                    night ? 0xFF1BC2B0 : 0xFF0F766E,
                    Shader.TileMode.CLAMP));
            canvas.drawPath(tri, paint);

            // 无线投屏同心弧线（从屏幕右侧辐射）
            paint.setShader(null);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeWidth(2.6f);
            paint.setColor(fpWithAlpha(night ? 0xCC38E8C6 : 0xCC0D9488, drawAlpha));
            canvas.drawArc(new RectF(132f, 48f, 168f, 98f), -42f, 84f, false, paint);
            paint.setStrokeWidth(2.2f);
            paint.setColor(fpWithAlpha(night ? 0x6638BDF8 : 0x660284C7, drawAlpha));
            canvas.drawArc(new RectF(140f, 38f, 184f, 108f), -46f, 92f, false, paint);

            // 底部 5 段轻声学/轮速遥测条
            paint.setStyle(Paint.Style.FILL);
            float[] heights = new float[] { 6f, 11f, 8f, 13f, 7f };
            for (int i = 0; i < heights.length; i++) {
                float x = 80f + i * 15f;
                float hh = heights[i];
                paint.setColor(fpWithAlpha(
                        i == 3 ? (night ? 0xFF38E8C6 : 0xFF0D9488) : (night ? 0x558CEAD8 : 0x440D9488),
                        drawAlpha));
                canvas.drawRoundRect(new RectF(x, 112f - hh, x + 7f, 112f), 3.5f, 3.5f, paint);
            }

            // 底座微光条
            paint.setShader(new LinearGradient(62f, 136f, 160f, 136f,
                    new int[] { 0x00000000, night ? 0x8838E8C6 : 0x660D9488, 0x00000000 },
                    new float[] { 0f, 0.5f, 1f }, Shader.TileMode.CLAMP));
            canvas.drawRoundRect(new RectF(62f, 135f, 160f, 139f), 2f, 2f, paint);
            paint.setShader(null);

            canvas.restoreToCount(save);
        }

        @Override
        public void setAlpha(int alpha) {
            this.drawAlpha = alpha;
            invalidateSelf();
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        @Override
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }
    }
}
