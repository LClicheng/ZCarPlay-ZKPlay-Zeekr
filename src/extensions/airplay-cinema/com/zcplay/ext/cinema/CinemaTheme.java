package com.zcplay.ext.cinema;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import java.lang.reflect.Method;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaTheme.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001:\u00069:;<=>B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\nJ \u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\u0011J*\u0010#\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\nJ*\u0010#\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010$\u001a\u00020\nJ \u0010%\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\u0011J\u0018\u0010'\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u0011J\u0016\u0010(\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\nJ\u0016\u0010(\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\nJ\u0018\u0010)\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\"\u001a\u00020\u0011J\u0018\u0010)\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u0011J \u0010*\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\u0011J \u0010+\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\u0011J\u0018\u0010,\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u0011J\u0016\u0010-\u001a\u00020.2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010/\u001a\u000200J(\u00101\u001a\u00020&2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010/\u001a\u0002002\b\b\u0002\u0010\"\u001a\u00020\u0011J(\u00101\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010/\u001a\u0002002\b\b\u0002\u0010\"\u001a\u00020\u0011J\u0016\u00102\u001a\u0002032\u0006\u0010\u0014\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0011J\u001e\u00105\u001a\u00020&2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u00104\u001a\u00020\u0011J\u000e\u00106\u001a\u00020&2\u0006\u00107\u001a\u00020\u0011J\u0010\u00108\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u0011X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006?"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaTheme;", "", "<init>", "()V", "AUTO_SMALLEST_WIDTH_DP", "", "cachedDarkBackdrop", "Landroid/graphics/Bitmap;", "cachedLightBackdrop", "isNight", "", "context", "Landroid/content/Context;", "resolveStageScale", "activity", "Landroid/app/Activity;", "dp", "", "value", "primaryText", "night", "secondaryText", "faintText", "sectionTitleText", "accentCopper", "hairlineColor", "primaryCtaTextColor", "getPrimaryCtaTextColor", "()I", "pageBackdrop", "Landroid/graphics/drawable/Drawable;", "heroGlassCard", "scaler", "Lcom/zcplay/ext/cinema/CinemaUiScaler;", "radiusDp", "glassCard", "isTray", "recessedBar", "Landroid/graphics/drawable/GradientDrawable;", "hudGlassBar", "sectionAccentBar", "primaryCopperButton", "secondaryGlassButton", "subtlePillButton", "dangerGlassButton", "pillStyle", "Lcom/zcplay/ext/cinema/CinemaTheme$PillStyle;", "tone", "Lcom/zcplay/ext/cinema/CinemaTheme$PillTone;", "pillDrawable", "stepBadgeStyle", "Lcom/zcplay/ext/cinema/CinemaTheme$BadgeStyle;", "index", "stepBadgeDrawable", "dotDrawable", "color", "obtainBackdropBitmap", "PillTone", "PillStyle", "BadgeStyle", "CockpitBackdropDrawable", "HeroGlassCardDrawable", "RecessedGlassCardDrawable", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaTheme {
    private static final float AUTO_SMALLEST_WIDTH_DP = 720.0f;
    private static volatile Bitmap cachedDarkBackdrop;
    private static volatile Bitmap cachedLightBackdrop;
    public static final CinemaTheme INSTANCE = new CinemaTheme();
    private static final int primaryCtaTextColor = -12899037;

    /* JADX INFO: compiled from: CinemaTheme.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaTheme$PillTone;", "", "<init>", "(Ljava/lang/String;I)V", "GOOD", "WARNING", "QUIET", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PillTone {
        GOOD,
        WARNING,
        QUIET;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PillTone> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CinemaTheme.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PillTone.values().length];
            try {
                iArr[PillTone.GOOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PillTone.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PillTone.QUIET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final int faintText(boolean night) {
        return night ? -8023133 : -8681579;
    }

    public final int fpGroupHeadingCopy(boolean z) {
        return z ? -3155741 : -11707026;
    }

    public final int fpOpAccentCopper(boolean z) {
        return z ? -2839161 : -6925272;
    }

    public final int hairlineColor(boolean night) {
        return night ? 416342257 : 611683233;
    }

    public final int primaryText(boolean night) {
        return night ? -1117191 : -14932944;
    }

    public final int secondaryText(boolean night) {
        return night ? -6049859 : -10852490;
    }

    private CinemaTheme() {
    }

    /* JADX INFO: compiled from: CinemaTheme.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaTheme$PillStyle;", "", "text", "", "bg", "border", "<init>", "(III)V", "getText", "()I", "getBg", "getBorder", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PillStyle {
        private final int bg;
        private final int border;
        private final int text;

        public static /* synthetic */ PillStyle copy$default(PillStyle pillStyle, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = pillStyle.text;
            }
            if ((i4 & 2) != 0) {
                i2 = pillStyle.bg;
            }
            if ((i4 & 4) != 0) {
                i3 = pillStyle.border;
            }
            return pillStyle.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getBg() {
            return this.bg;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBorder() {
            return this.border;
        }

        public final PillStyle copy(int text, int bg, int border) {
            return new PillStyle(text, bg, border);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PillStyle)) {
                return false;
            }
            PillStyle pillStyle = (PillStyle) other;
            return this.text == pillStyle.text && this.bg == pillStyle.bg && this.border == pillStyle.border;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.text) * 31) + Integer.hashCode(this.bg)) * 31) + Integer.hashCode(this.border);
        }

        public String toString() {
            return "PillStyle(text=" + this.text + ", bg=" + this.bg + ", border=" + this.border + ")";
        }

        public PillStyle(int i, int i2, int i3) {
            this.text = i;
            this.bg = i2;
            this.border = i3;
        }

        public final int fpFetchBg() {
            return this.bg;
        }

        public final int getBorder() {
            return this.border;
        }

        public final int getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: CinemaTheme.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaTheme$BadgeStyle;", "", "text", "", "top", "bottom", "border", "<init>", "(IIII)V", "getText", "()I", "getTop", "getBottom", "getBorder", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BadgeStyle {
        private final int border;
        private final int bottom;
        private final int text;
        private final int top;

        public static /* synthetic */ BadgeStyle copy$default(BadgeStyle badgeStyle, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = badgeStyle.text;
            }
            if ((i5 & 2) != 0) {
                i2 = badgeStyle.top;
            }
            if ((i5 & 4) != 0) {
                i3 = badgeStyle.bottom;
            }
            if ((i5 & 8) != 0) {
                i4 = badgeStyle.border;
            }
            return badgeStyle.copy(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBorder() {
            return this.border;
        }

        public final BadgeStyle copy(int text, int top, int bottom, int border) {
            return new BadgeStyle(text, top, bottom, border);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BadgeStyle)) {
                return false;
            }
            BadgeStyle badgeStyle = (BadgeStyle) other;
            return this.text == badgeStyle.text && this.top == badgeStyle.top && this.bottom == badgeStyle.bottom && this.border == badgeStyle.border;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.text) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.bottom)) * 31) + Integer.hashCode(this.border);
        }

        public String toString() {
            return "BadgeStyle(text=" + this.text + ", top=" + this.top + ", bottom=" + this.bottom + ", border=" + this.border + ")";
        }

        public BadgeStyle(int i, int i2, int i3, int i4) {
            this.text = i;
            this.top = i2;
            this.bottom = i3;
            this.border = i4;
        }

        public final int getBorder() {
            return this.border;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getText() {
            return this.text;
        }

        public final int getTop() {
            return this.top;
        }
    }

    public final boolean isNight(Context context) {
        Method method;
        Method method2;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.Companion;
            CinemaTheme cinemaTheme = this;
            Object objInvoke = context.getClass().getMethod("getCurrentAppNight", null).invoke(context, null);
            if (objInvoke instanceof Boolean) {
                return ((Boolean) objInvoke).booleanValue();
            }
            Result.constructor-impl(Unit.INSTANCE);
            try {
                Result.Companion companion2 = Result.Companion;
                CinemaTheme cinemaTheme2 = this;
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
                    if (Intrinsics.areEqual(method3.getName(), "isNight") && CinemaTheme$$ExternalSyntheticBackport0.m(method3) == 0) {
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
                        if (Intrinsics.areEqual(method5.getName(), "getCurrentNight") && CinemaTheme$$ExternalSyntheticBackport0.m(method5) == 0) {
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

    public final float fpLocateStageScale(Activity activity) {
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
            CinemaTheme cinemaTheme = this;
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

    public final int dp(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MathKt.roundToInt(value * context.getResources().getDisplayMetrics().density);
    }

    public final int fpFetchMainCtaCopyTint() {
        return primaryCtaTextColor;
    }

    public final Drawable fpViewBackdrop(boolean z) {
        return new CockpitBackdropDrawable(z);
    }

    public static /* synthetic */ Drawable heroGlassCard$default(CinemaTheme cinemaTheme, CinemaUiScaler cinemaUiScaler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 25;
        }
        return cinemaTheme.fpHeroGlassTile(cinemaUiScaler, z, i);
    }

    public final Drawable fpHeroGlassTile(CinemaUiScaler cinemaUiScaler, boolean z, int i) {
        Intrinsics.checkNotNullParameter(cinemaUiScaler, "scaler");
        return new HeroGlassCardDrawable(cinemaUiScaler.dpF(i), RangesKt.coerceAtLeast(cinemaUiScaler.dpF(1.0f), 1.0f), z);
    }

    public static /* synthetic */ Drawable glassCard$default(CinemaTheme cinemaTheme, Context context, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 22;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        return cinemaTheme.glassCard(context, z, i, z2);
    }

    public final Drawable glassCard(Context context, boolean night, int radiusDp, boolean isTray) {
        Intrinsics.checkNotNullParameter(context, "context");
        float fCoerceAtLeast = RangesKt.coerceAtLeast(context.getResources().getDisplayMetrics().density, 0.75f);
        return new RecessedGlassCardDrawable(radiusDp * fCoerceAtLeast, RangesKt.coerceAtLeast(fCoerceAtLeast, 1.0f), night, isTray);
    }

    public static /* synthetic */ Drawable glassCard$default(CinemaTheme cinemaTheme, CinemaUiScaler cinemaUiScaler, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 22;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        return cinemaTheme.glassCard(cinemaUiScaler, z, i, z2);
    }

    public final Drawable glassCard(CinemaUiScaler scaler, boolean night, int radiusDp, boolean isTray) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        return new RecessedGlassCardDrawable(scaler.dpF(radiusDp), RangesKt.coerceAtLeast(scaler.dpF(1.0f), 1.0f), night, isTray);
    }

    public static /* synthetic */ GradientDrawable recessedBar$default(CinemaTheme cinemaTheme, CinemaUiScaler cinemaUiScaler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 14;
        }
        return cinemaTheme.recessedBar(cinemaUiScaler, z, i);
    }

    public final GradientDrawable recessedBar(CinemaUiScaler scaler, boolean night, int radiusDp) {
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

    public static /* synthetic */ GradientDrawable hudGlassBar$default(CinemaTheme cinemaTheme, CinemaUiScaler cinemaUiScaler, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 18;
        }
        return cinemaTheme.hudGlassBar(cinemaUiScaler, i);
    }

    public final GradientDrawable hudGlassBar(CinemaUiScaler scaler, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-602201814, -737011937});
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), 651486196);
        return gradientDrawable;
    }

    public final GradientDrawable sectionAccentBar(Context context, boolean night) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        if (night) {
            iArr = new int[]{-2707062, -6522023};
        } else {
            iArr = new int[]{-3765675, -6925272};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        gradientDrawable.setCornerRadius(INSTANCE.dp(context, 2));
        return gradientDrawable;
    }

    public final GradientDrawable sectionAccentBar(CinemaUiScaler scaler, boolean night) {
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

    public static /* synthetic */ GradientDrawable primaryCopperButton$default(CinemaTheme cinemaTheme, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 14;
        }
        return cinemaTheme.primaryCopperButton(context, i);
    }

    public final GradientDrawable primaryCopperButton(Context context, int radiusDp) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-996961, -1658752, -2383762});
        CinemaTheme cinemaTheme = INSTANCE;
        gradientDrawable.setCornerRadius(cinemaTheme.dp(context, radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(cinemaTheme.dp(context, 1), 1), 1509941951);
        return gradientDrawable;
    }

    public static /* synthetic */ GradientDrawable primaryCopperButton$default(CinemaTheme cinemaTheme, CinemaUiScaler cinemaUiScaler, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 14;
        }
        return cinemaTheme.primaryCopperButton(cinemaUiScaler, i);
    }

    public final GradientDrawable primaryCopperButton(CinemaUiScaler scaler, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-996961, -1658752, -2383762});
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), 1509941951);
        return gradientDrawable;
    }

    public static /* synthetic */ GradientDrawable secondaryGlassButton$default(CinemaTheme cinemaTheme, CinemaUiScaler cinemaUiScaler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 14;
        }
        return cinemaTheme.secondaryGlassButton(cinemaUiScaler, z, i);
    }

    public final GradientDrawable secondaryGlassButton(CinemaUiScaler scaler, boolean night, int radiusDp) {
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

    public static /* synthetic */ GradientDrawable subtlePillButton$default(CinemaTheme cinemaTheme, CinemaUiScaler cinemaUiScaler, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 12;
        }
        return cinemaTheme.subtlePillButton(cinemaUiScaler, z, i);
    }

    public final GradientDrawable subtlePillButton(CinemaUiScaler scaler, boolean night, int radiusDp) {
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

    public static /* synthetic */ GradientDrawable dangerGlassButton$default(CinemaTheme cinemaTheme, CinemaUiScaler cinemaUiScaler, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 14;
        }
        return cinemaTheme.dangerGlassButton(cinemaUiScaler, i);
    }

    public final GradientDrawable dangerGlassButton(CinemaUiScaler scaler, int radiusDp) {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-866703056, -867950810});
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), 955425708);
        return gradientDrawable;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final PillStyle pillStyle(boolean night, PillTone tone) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(tone, "tone");
        int i = WhenMappings.$EnumSwitchMapping$0[tone.ordinal()];
        if (i == 1) {
            if (night) {
                return new PillStyle(-5190981, 478391959, 646953124);
            }
            return new PillStyle(-12686763, 477338501, 644715133);
        }
        if (i == 2) {
            if (night) {
                return new PillStyle(-1590640, 618636913, 819963505);
            }
            return new PillStyle(-6527178, 583376240, 868588912);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (night) {
            return new PillStyle(-6049859, 316072946, 450750965);
        }
        return new PillStyle(-9733236, 308968336, 476740496);
    }

    public static /* synthetic */ GradientDrawable pillDrawable$default(CinemaTheme cinemaTheme, Context context, boolean z, PillTone pillTone, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 8;
        }
        return cinemaTheme.pillDrawable(context, z, pillTone, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final GradientDrawable pillDrawable(Context context, boolean night, PillTone tone, int radiusDp) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tone, "tone");
        PillStyle pillStyle = pillStyle(night, tone);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(pillStyle.fpFetchBg());
        CinemaTheme cinemaTheme = INSTANCE;
        gradientDrawable.setCornerRadius(cinemaTheme.dp(context, radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(cinemaTheme.dp(context, 1), 1), pillStyle.getBorder());
        return gradientDrawable;
    }

    public static /* synthetic */ GradientDrawable pillDrawable$default(CinemaTheme cinemaTheme, CinemaUiScaler cinemaUiScaler, boolean z, PillTone pillTone, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 8;
        }
        return cinemaTheme.pillDrawable(cinemaUiScaler, z, pillTone, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final GradientDrawable pillDrawable(CinemaUiScaler scaler, boolean night, PillTone tone, int radiusDp) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(scaler, "scaler");
        Intrinsics.checkNotNullParameter(tone, "tone");
        PillStyle pillStyle = pillStyle(night, tone);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(pillStyle.fpFetchBg());
        gradientDrawable.setCornerRadius(scaler.dpF(radiusDp));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(scaler.dp(1), 1), pillStyle.getBorder());
        return gradientDrawable;
    }

    public final BadgeStyle fpStepPillStyle(boolean z, int i) {
        int i2 = i % 4;
        if (i2 == 0) {
            if (z) {
                return new BadgeStyle(-4601125, 614184140, 177976524, 417394687);
            }
            return new BadgeStyle(-10650729, 647870931, 2030043135, -855638017);
        }
        if (i2 == 1) {
            if (z) {
                return new BadgeStyle(-2769245, 616604798, 180397182, 419426006);
            }
            return new BadgeStyle(-6588848, 786220194, 2030043135, -855638017);
        }
        if (i2 != 2) {
            if (z) {
                return new BadgeStyle(-4471849, 614641614, 178433998, 417523967);
            }
            return new BadgeStyle(-10064238, 682801366, 2030043135, -855638017);
        }
        if (z) {
            return new BadgeStyle(-4863815, 580499364, 177846180, 417396200);
        }
        return new BadgeStyle(-11569565, 648397232, 2030043135, -855638017);
    }

    public final GradientDrawable fpStepPillDrawable(CinemaUiScaler cinemaUiScaler, boolean z, int i) {
        Intrinsics.checkNotNullParameter(cinemaUiScaler, "scaler");
        BadgeStyle badgeStyleFpStepPillStyle = fpStepPillStyle(z, i);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{badgeStyleFpStepPillStyle.getTop(), badgeStyleFpStepPillStyle.getBottom()});
        gradientDrawable.setCornerRadius(cinemaUiScaler.dpF(10.0f));
        gradientDrawable.setStroke(RangesKt.coerceAtLeast(cinemaUiScaler.dp(1), 1), badgeStyleFpStepPillStyle.getBorder());
        return gradientDrawable;
    }

    public final GradientDrawable dotDrawable(int color) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(color);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap obtainBackdropBitmap(boolean night) {
        int[] iArr;
        Bitmap bitmap = night ? cachedDarkBackdrop : cachedLightBackdrop;
        if (bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(320, 200, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(5);
        float f = 320;
        float f2 = 200;
        if (night) {
            iArr = new int[]{-15395047, -15789288, -15657701};
        } else {
            iArr = new int[]{-987157, -1381137, -1709329};
        }
        paint.setShader(new LinearGradient(0.0f, 0.0f, f, f2, iArr, new float[]{0.0f, 0.72f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, f, f2, paint);
        paint.setShader(new RadialGradient(f * (night ? 0.36f : 0.24f), f2 * (night ? 0.16f : 0.04f), Math.max(f, f2) * 0.55f, night ? 380541311 : 819445660, 0, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, f, f2, paint);
        paint.setShader(new RadialGradient(f * (night ? 0.82f : 0.89f), f2 * (night ? 0.55f : 0.67f), Math.max(f, f2) * 0.62f, night ? 409108122 : 681752527, 0, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, f, f2, paint);
        if (night) {
            cachedDarkBackdrop = bitmapCreateBitmap;
            return bitmapCreateBitmap;
        }
        cachedLightBackdrop = bitmapCreateBitmap;
        return bitmapCreateBitmap;
    }

    /* JADX INFO: compiled from: CinemaTheme.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0012\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaTheme$CockpitBackdropDrawable;", "Landroid/graphics/drawable/Drawable;", "night", "", "<init>", "(Z)V", "paint", "Landroid/graphics/Paint;", "bitmap", "Landroid/graphics/Bitmap;", "drawAlpha", "", "draw", "", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class CockpitBackdropDrawable extends Drawable {
        private final Bitmap bitmap;
        private final boolean night;
        private final Paint paint = new Paint(6);
        private int drawAlpha = 255;

        @Override // android.graphics.drawable.Drawable
        @Deprecated(message = "Deprecated in Android")
        public int getOpacity() {
            return -1;
        }

        public CockpitBackdropDrawable(boolean z) {
            this.night = z;
            this.bitmap = CinemaTheme.INSTANCE.obtainBackdropBitmap(z);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (getBounds().isEmpty()) {
                return;
            }
            this.paint.setAlpha(this.drawAlpha);
            canvas.drawBitmap(this.bitmap, (Rect) null, getBounds(), this.paint);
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

    /* JADX INFO: compiled from: CinemaTheme.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J\u0010\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0014H\u0016J\u0012\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020\u0014H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaTheme$HeroGlassCardDrawable;", "Landroid/graphics/drawable/Drawable;", "radius", "", "strokeWidth", "night", "", "<init>", "(FFZ)V", "paint", "Landroid/graphics/Paint;", "area", "Landroid/graphics/RectF;", "inner", "baseFill", "Landroid/graphics/Shader;", "warmRadial", "coolRadial", "borderShader", "drawAlpha", "", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "draw", "canvas", "Landroid/graphics/Canvas;", "getOutline", "outline", "Landroid/graphics/Outline;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class HeroGlassCardDrawable extends Drawable {
        private Shader baseFill;
        private Shader borderShader;
        private Shader coolRadial;
        private final boolean night;
        private final float radius;
        private final float strokeWidth;
        private Shader warmRadial;
        private final Paint paint = new Paint(5);
        private final RectF area = new RectF();
        private final RectF inner = new RectF();
        private int drawAlpha = 255;

        @Override // android.graphics.drawable.Drawable
        @Deprecated(message = "Deprecated in Android")
        public int getOpacity() {
            return -3;
        }

        public HeroGlassCardDrawable(float f, float f2, boolean z) {
            this.radius = f;
            this.strokeWidth = f2;
            this.night = z;
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect bounds) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.area.set(bounds);
            this.inner.set(this.area);
            RectF rectF = this.inner;
            float f = this.strokeWidth;
            rectF.inset(f * 0.5f, f * 0.5f);
            if (bounds.isEmpty()) {
                this.baseFill = null;
                this.warmRadial = null;
                this.coolRadial = null;
                this.borderShader = null;
                return;
            }
            float fCoerceAtLeast = RangesKt.coerceAtLeast(this.area.width(), 1.0f);
            float fCoerceAtLeast2 = RangesKt.coerceAtLeast(this.area.height(), 1.0f);
            this.baseFill = new LinearGradient(this.area.left, this.area.top, this.area.right, this.area.bottom, this.night ? new int[]{-13947085, -14406861, -14669773} : new int[]{-518, -854537, -2103314}, new float[]{0.0f, 0.52f, 1.0f}, Shader.TileMode.CLAMP);
            this.warmRadial = new RadialGradient((0.08f * fCoerceAtLeast) + this.area.left, this.area.top, 0.72f * Math.max(fCoerceAtLeast, fCoerceAtLeast2), this.night ? 618054057 : -2131105846, 0, Shader.TileMode.CLAMP);
            this.coolRadial = new RadialGradient(this.area.left + (0.86f * fCoerceAtLeast), this.area.top + (0.28f * fCoerceAtLeast2), Math.max(fCoerceAtLeast, fCoerceAtLeast2) * 0.62f, this.night ? 713466558 : 1168951004, 0, Shader.TileMode.CLAMP);
            this.borderShader = new LinearGradient(this.area.left, this.area.top, this.area.right, this.area.bottom, this.night ? new int[]{1492642005, 467199735, 868275178, 416538863} : new int[]{-1, -1426063361, -419430401, -855638017}, new float[]{0.0f, 0.36f, 0.68f, 1.0f}, Shader.TileMode.CLAMP);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setAlpha(this.drawAlpha);
            this.paint.setShader(this.baseFill);
            RectF rectF = this.area;
            float f = this.radius;
            canvas.drawRoundRect(rectF, f, f, this.paint);
            Shader shader = this.warmRadial;
            if (shader != null) {
                this.paint.setShader(shader);
                RectF rectF2 = this.area;
                float f2 = this.radius;
                canvas.drawRoundRect(rectF2, f2, f2, this.paint);
            }
            Shader shader2 = this.coolRadial;
            if (shader2 != null) {
                this.paint.setShader(shader2);
                RectF rectF3 = this.area;
                float f3 = this.radius;
                canvas.drawRoundRect(rectF3, f3, f3, this.paint);
            }
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(this.strokeWidth);
            this.paint.setShader(this.borderShader);
            RectF rectF4 = this.inner;
            float f4 = this.radius;
            canvas.drawRoundRect(rectF4, f4, f4, this.paint);
            this.paint.setShader(null);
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

    /* JADX INFO: compiled from: CinemaTheme.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0014J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0013H\u0016J\u0012\u0010 \u001a\u00020\u00152\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010#\u001a\u00020\u0013H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaTheme$RecessedGlassCardDrawable;", "Landroid/graphics/drawable/Drawable;", "radius", "", "strokeWidth", "night", "", "isTray", "<init>", "(FFZZ)V", "paint", "Landroid/graphics/Paint;", "area", "Landroid/graphics/RectF;", "inner", "fill", "Landroid/graphics/Shader;", "topSheen", "drawAlpha", "", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "draw", "canvas", "Landroid/graphics/Canvas;", "getOutline", "outline", "Landroid/graphics/Outline;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class RecessedGlassCardDrawable extends Drawable {
        private Shader fill;
        private final boolean isTray;
        private final boolean night;
        private final float radius;
        private final float strokeWidth;
        private Shader topSheen;
        private final Paint paint = new Paint(5);
        private final RectF area = new RectF();
        private final RectF inner = new RectF();
        private int drawAlpha = 255;

        @Override // android.graphics.drawable.Drawable
        @Deprecated(message = "Deprecated in Android")
        public int getOpacity() {
            return -3;
        }

        public RecessedGlassCardDrawable(float f, float f2, boolean z, boolean z2) {
            this.radius = f;
            this.strokeWidth = f2;
            this.night = z;
            this.isTray = z2;
        }

        @Override // android.graphics.drawable.Drawable
        protected void onBoundsChange(Rect bounds) {
            int[] iArr;
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.area.set(bounds);
            this.inner.set(this.area);
            RectF rectF = this.inner;
            float f = this.strokeWidth;
            rectF.inset(f * 0.5f, f * 0.5f);
            if (bounds.isEmpty()) {
                this.fill = null;
                this.topSheen = null;
                return;
            }
            float f2 = this.area.left;
            float f3 = this.area.top;
            float f4 = this.area.right;
            float f5 = this.area.bottom;
            boolean z = this.night;
            if (z && this.isTray) {
                iArr = new int[]{-350280146, -535224280};
            } else if (z) {
                iArr = new int[]{-350082767, -552133082};
            } else {
                iArr = this.isTray ? new int[]{-654705667, -1193154062} : new int[]{-989855745, -1460866570};
            }
            this.fill = new LinearGradient(f2, f3, f4, f5, iArr, (float[]) null, Shader.TileMode.CLAMP);
            this.topSheen = new LinearGradient(this.area.left + (this.radius * 1.4f), this.area.top, this.area.right - (this.radius * 1.4f), this.area.top, new int[]{0, this.night ? 449240564 : -1191182337, 0}, new float[]{0.0f, 0.35f, 1.0f}, Shader.TileMode.CLAMP);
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
            this.paint.setShader(null);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(this.strokeWidth);
            this.paint.setColor(this.night ? 517136624 : -654311425);
            RectF rectF2 = this.inner;
            float f2 = this.radius;
            canvas.drawRoundRect(rectF2, f2, f2, this.paint);
            Shader shader = this.topSheen;
            if (shader != null) {
                float f3 = this.radius * 1.4f;
                if (this.area.width() > 2.0f * f3) {
                    this.paint.setShader(shader);
                    this.paint.setAlpha(this.drawAlpha);
                    this.paint.setStrokeWidth(this.strokeWidth);
                    canvas.drawLine(this.area.left + f3, this.area.top + this.strokeWidth, this.area.right - f3, this.area.top + this.strokeWidth, this.paint);
                    this.paint.setShader(null);
                }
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
