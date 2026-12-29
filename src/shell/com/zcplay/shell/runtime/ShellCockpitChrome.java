package com.zcplay.shell.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.media3.ui.DefaultTimeBar;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.concentus.SilkConstants;

/* JADX INFO: compiled from: ShellCockpitChrome.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bÀ\u0002\u0018\u00002\u00020\u0001:\u0007GHIJKLMB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nJ\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fJ\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0014J\u0016\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0005J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020 2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010!\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\nJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\nJ\u0016\u0010$\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nJ \u0010%\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010&\u001a\u00020\nJ\u0016\u0010'\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nJ\u0016\u0010(\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nJ\u0016\u0010)\u001a\u00020*2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010+\u001a\u00020,J&\u0010-\u001a\u00020.2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010/\u001a\u0002002\u0006\u0010+\u001a\u00020,J.\u00101\u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u00102\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010/\u001a\u0002002\u0006\u0010+\u001a\u00020,J\u001e\u00103\u001a\u0002042\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00105\u001a\u000200J4\u00106\u001a\u0002072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00108\u001a\u0002002\u0006\u00109\u001a\u00020\n2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001f0;J\u000e\u0010<\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\nJ\u0018\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u0002002\u0006\u0010@\u001a\u00020\u0005J\u0018\u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u00052\u0006\u0010C\u001a\u00020\u0005H\u0002J\u0010\u0010F\u001a\u00020>2\u0006\u0010\u000f\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/zcplay/shell/runtime/ShellCockpitChrome;", "", "<init>", "()V", "CARD_RADIUS_DP", "", "HERO_RADIUS_DP", "TRAY_RADIUS_DP", "ROW_RADIUS_DP", "isNightMode", "", "context", "Landroid/content/Context;", "palette", "Lcom/zcplay/shell/runtime/ShellCockpitChrome$Palette;", "night", "AUTO_SMALLEST_WIDTH_DP", "INTERFACE_SIZE_CHOICES", "", "attachInterfaceSize", "Landroid/content/res/Configuration;", "activity", "Landroid/view/ContextThemeWrapper;", TtmlNode.RUBY_BASE, "enforceInterfaceSize", "resources", "Landroid/content/res/Resources;", "override", "dp", "value", "applyWindowChrome", "", "Landroid/app/Activity;", "dialogTheme", "backdrop", "Landroid/graphics/drawable/Drawable;", "heroCard", "recessedCard", "isTray", "heroBottomBar", "sectionAccentBar", "pillStyle", "Lcom/zcplay/shell/runtime/ShellCockpitChrome$PillStyle;", "tone", "Lcom/zcplay/shell/runtime/ShellCockpitChrome$PillTone;", "pillView", "Landroid/widget/TextView;", "text", "", "updatePillView", "view", "sectionHeader", "Landroid/widget/LinearLayout;", MessageBundle.TITLE_ENTRY, "actionButton", "Landroid/widget/Button;", AnnotatedPrivateKey.LABEL, "primary", "onClick", "Lkotlin/Function0;", "layeredProjectionArt", "generateQrBitmap", "Landroid/graphics/Bitmap;", "content", "sizePx", "withAlpha", TtmlNode.ATTR_TTS_COLOR, "alpha", "cachedDarkBackdrop", "cachedLightBackdrop", "obtainBackdropBitmap", "PillTone", "Palette", "PillStyle", "CockpitBackdropDrawable", "HeroGlassCard", "RecessedGlassCard", "LayeredGlassProjectionDrawable", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ShellCockpitChrome {
    private static final int AUTO_SMALLEST_WIDTH_DP = 720;
    public static final int CARD_RADIUS_DP = 22;
    public static final int HERO_RADIUS_DP = 25;
    public static final ShellCockpitChrome INSTANCE = new ShellCockpitChrome();
    private static final List<Integer> INTERFACE_SIZE_CHOICES = CollectionsKt.listOf((Object[]) new Integer[]{0, 100, 125, 150, 200});
    public static final int ROW_RADIUS_DP = 14;
    public static final int TRAY_RADIUS_DP = 22;
    private static volatile Bitmap cachedDarkBackdrop;
    private static volatile Bitmap cachedLightBackdrop;

    /* JADX INFO: compiled from: ShellCockpitChrome.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zcplay/shell/runtime/ShellCockpitChrome$PillTone;", "", "<init>", "(Ljava/lang/String;I)V", "GOOD", "WARNING", "QUIET", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum PillTone {
        GOOD,
        WARNING,
        QUIET;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<PillTone> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ShellCockpitChrome.kt */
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

    public final int dialogTheme(boolean night) {
        return night ? android.R.style.Theme.DeviceDefault.Dialog.Alert : android.R.style.Theme.DeviceDefault.Light.Dialog.Alert;
    }

    private ShellCockpitChrome() {
    }

    /* JADX INFO: compiled from: ShellCockpitChrome.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b1\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00103\u001a\u00020\u00032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\u0005HÖ\u0001J\t\u00106\u001a\u000207HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00068"}, d2 = {"Lcom/zcplay/shell/runtime/ShellCockpitChrome$Palette;", "", "night", "", "primaryText", "", "secondaryText", "faintText", "sectionTitle", "accent", "onAccent", "periodAccent", "warning", "success", "ripple", "hairline", "systemBar", "lightSystemBarIcons", "<init>", "(ZIIIIIIIIIIIIZ)V", "getNight", "()Z", "getPrimaryText", "()I", "getSecondaryText", "getFaintText", "getSectionTitle", "getAccent", "getOnAccent", "getPeriodAccent", "getWarning", "getSuccess", "getRipple", "getHairline", "getSystemBar", "getLightSystemBarIcons", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Palette {
        private final int accent;
        private final int faintText;
        private final int hairline;
        private final boolean lightSystemBarIcons;
        private final boolean night;
        private final int onAccent;
        private final int periodAccent;
        private final int primaryText;
        private final int ripple;
        private final int secondaryText;
        private final int sectionTitle;
        private final int success;
        private final int systemBar;
        private final int warning;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getNight() {
            return this.night;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final int getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final int getRipple() {
            return this.ripple;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final int getHairline() {
            return this.hairline;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final int getSystemBar() {
            return this.systemBar;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final boolean getLightSystemBarIcons() {
            return this.lightSystemBarIcons;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPrimaryText() {
            return this.primaryText;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSecondaryText() {
            return this.secondaryText;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getFaintText() {
            return this.faintText;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getSectionTitle() {
            return this.sectionTitle;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getAccent() {
            return this.accent;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getOnAccent() {
            return this.onAccent;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getPeriodAccent() {
            return this.periodAccent;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getWarning() {
            return this.warning;
        }

        public final Palette copy(boolean night, int primaryText, int secondaryText, int faintText, int sectionTitle, int accent, int onAccent, int periodAccent, int warning, int success, int ripple, int hairline, int systemBar, boolean lightSystemBarIcons) {
            return new Palette(night, primaryText, secondaryText, faintText, sectionTitle, accent, onAccent, periodAccent, warning, success, ripple, hairline, systemBar, lightSystemBarIcons);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Palette)) {
                return false;
            }
            Palette palette = (Palette) other;
            return this.night == palette.night && this.primaryText == palette.primaryText && this.secondaryText == palette.secondaryText && this.faintText == palette.faintText && this.sectionTitle == palette.sectionTitle && this.accent == palette.accent && this.onAccent == palette.onAccent && this.periodAccent == palette.periodAccent && this.warning == palette.warning && this.success == palette.success && this.ripple == palette.ripple && this.hairline == palette.hairline && this.systemBar == palette.systemBar && this.lightSystemBarIcons == palette.lightSystemBarIcons;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((Boolean.hashCode(this.night) * 31) + Integer.hashCode(this.primaryText)) * 31) + Integer.hashCode(this.secondaryText)) * 31) + Integer.hashCode(this.faintText)) * 31) + Integer.hashCode(this.sectionTitle)) * 31) + Integer.hashCode(this.accent)) * 31) + Integer.hashCode(this.onAccent)) * 31) + Integer.hashCode(this.periodAccent)) * 31) + Integer.hashCode(this.warning)) * 31) + Integer.hashCode(this.success)) * 31) + Integer.hashCode(this.ripple)) * 31) + Integer.hashCode(this.hairline)) * 31) + Integer.hashCode(this.systemBar)) * 31) + Boolean.hashCode(this.lightSystemBarIcons);
        }

        public String toString() {
            return "Palette(night=" + this.night + ", primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ", faintText=" + this.faintText + ", sectionTitle=" + this.sectionTitle + ", accent=" + this.accent + ", onAccent=" + this.onAccent + ", periodAccent=" + this.periodAccent + ", warning=" + this.warning + ", success=" + this.success + ", ripple=" + this.ripple + ", hairline=" + this.hairline + ", systemBar=" + this.systemBar + ", lightSystemBarIcons=" + this.lightSystemBarIcons + ")";
        }

        public Palette(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z2) {
            this.night = z;
            this.primaryText = i;
            this.secondaryText = i2;
            this.faintText = i3;
            this.sectionTitle = i4;
            this.accent = i5;
            this.onAccent = i6;
            this.periodAccent = i7;
            this.warning = i8;
            this.success = i9;
            this.ripple = i10;
            this.hairline = i11;
            this.systemBar = i12;
            this.lightSystemBarIcons = z2;
        }

        public final boolean getNight() {
            return this.night;
        }

        public final int getPrimaryText() {
            return this.primaryText;
        }

        public final int getSecondaryText() {
            return this.secondaryText;
        }

        public final int getFaintText() {
            return this.faintText;
        }

        public final int getSectionTitle() {
            return this.sectionTitle;
        }

        public final int getAccent() {
            return this.accent;
        }

        public final int getOnAccent() {
            return this.onAccent;
        }

        public final int getPeriodAccent() {
            return this.periodAccent;
        }

        public final int getWarning() {
            return this.warning;
        }

        public final int getSuccess() {
            return this.success;
        }

        public final int getRipple() {
            return this.ripple;
        }

        public final int getHairline() {
            return this.hairline;
        }

        public final int getSystemBar() {
            return this.systemBar;
        }

        public final boolean getLightSystemBarIcons() {
            return this.lightSystemBarIcons;
        }
    }

    /* JADX INFO: compiled from: ShellCockpitChrome.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/zcplay/shell/runtime/ShellCockpitChrome$PillStyle;", "", "text", "", "background", "border", "<init>", "(III)V", "getText", "()I", "getBackground", "getBorder", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PillStyle {
        private final int background;
        private final int border;
        private final int text;

        public static /* synthetic */ PillStyle copy$default(PillStyle pillStyle, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = pillStyle.text;
            }
            if ((i4 & 2) != 0) {
                i2 = pillStyle.background;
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
        public final int getBackground() {
            return this.background;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getBorder() {
            return this.border;
        }

        public final PillStyle copy(int text, int background, int border) {
            return new PillStyle(text, background, border);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PillStyle)) {
                return false;
            }
            PillStyle pillStyle = (PillStyle) other;
            return this.text == pillStyle.text && this.background == pillStyle.background && this.border == pillStyle.border;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.text) * 31) + Integer.hashCode(this.background)) * 31) + Integer.hashCode(this.border);
        }

        public String toString() {
            return "PillStyle(text=" + this.text + ", background=" + this.background + ", border=" + this.border + ")";
        }

        public PillStyle(int i, int i2, int i3) {
            this.text = i;
            this.background = i2;
            this.border = i3;
        }

        public final int getBackground() {
            return this.background;
        }

        public final int getBorder() {
            return this.border;
        }

        public final int getText() {
            return this.text;
        }
    }

    public final boolean isNightMode(Context context) {
        Object objM511constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellCockpitChrome shellCockpitChrome = this;
            objM511constructorimpl = Result.m511constructorimpl(context.getSharedPreferences("xcertplay_airplay", 0).getString("app_appearance", null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 3005871) {
                if (iHashCode == 3075958) {
                    str.equals("dark");
                } else if (iHashCode == 102970646 && str.equals("light")) {
                    return false;
                }
            } else if (str.equals("auto") && (context.getResources().getConfiguration().uiMode & 48) != 32) {
                return false;
            }
        }
        return true;
    }

    public final Palette palette(boolean night) {
        if (night) {
            return new Palette(true, Color.rgb(238, 238, 240), Color.rgb(157, SilkConstants.PE_MAX_FRAME_LENGTH_ST_1, 168), -8023133, -3155741, Color.rgb(233, SilkConstants.PE_MAX_FRAME_LENGTH_ST_1, 114), -12899037, -2839161, Color.rgb(255, 196, 128), Color.rgb(TsExtractor.TS_STREAM_TYPE_E_AC3, 179, 159), 870948978, 416342257, Color.rgb(22, 24, 28), false);
        }
        return new Palette(false, Color.rgb(43, 45, 50), Color.rgb(98, 101, 110), -8681579, -11707026, Color.rgb(150, 84, 40), -12899037, -4751787, Color.rgb(122, 69, 0), Color.rgb(40, 107, 63), 865489960, 611683233, Color.rgb(238, 239, 240), true);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ea  */
    public final Configuration attachInterfaceSize(ContextThemeWrapper activity, Context base) {
        Object objM511constructorimpl;
        float f;
        float f2;
        float f3;
        Configuration configuration;
        Configuration configuration2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(base, "base");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellCockpitChrome shellCockpitChrome = this;
            Integer numValueOf = Integer.valueOf(base.getSharedPreferences("diplay", 0).getInt("interface_size", 0));
            if (!INTERFACE_SIZE_CHOICES.contains(Integer.valueOf(numValueOf.intValue()))) {
                numValueOf = null;
            }
            objM511constructorimpl = Result.m511constructorimpl(Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m517isFailureimpl(objM511constructorimpl)) {
            objM511constructorimpl = 0;
        }
        int iIntValue = ((Number) objM511constructorimpl).intValue();
        Configuration configuration3 = base.getResources().getConfiguration();
        if (iIntValue == 0) {
            if (configuration3.smallestScreenWidthDp <= 720) {
                f3 = 1.0f;
            } else {
                f = configuration3.smallestScreenWidthDp;
                f2 = 720.0f;
            }
            if (f3 == 1.0f) {
                return null;
            }
            configuration = new Configuration();
            configuration.densityDpi = MathKt.roundToInt(configuration3.densityDpi * f3);
            configuration.screenWidthDp = MathKt.roundToInt(configuration3.screenWidthDp / f3);
            configuration.screenHeightDp = MathKt.roundToInt(configuration3.screenHeightDp / f3);
            configuration.smallestScreenWidthDp = MathKt.roundToInt(configuration3.smallestScreenWidthDp / f3);
            configuration.setLocales(configuration3.getLocales());
            if (!configuration3.getLocales().isEmpty()) {
                configuration.setLayoutDirection(configuration3.getLocales().get(0));
            }
            configuration2 = new Configuration();
            configuration2.densityDpi = configuration.densityDpi;
            configuration2.setLocales(configuration.getLocales());
            if (!configuration.getLocales().isEmpty()) {
                configuration2.setLayoutDirection(configuration.getLocales().get(0));
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                ShellCockpitChrome shellCockpitChrome2 = this;
                activity.applyOverrideConfiguration(configuration2);
                Result.m511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m511constructorimpl(ResultKt.createFailure(th2));
            }
            return configuration;
        }
        f = iIntValue;
        f2 = 100.0f;
        f3 = f / f2;
        if (f3 == 1.0f) {
            return null;
        }
        configuration = new Configuration();
        configuration.densityDpi = MathKt.roundToInt(configuration3.densityDpi * f3);
        configuration.screenWidthDp = MathKt.roundToInt(configuration3.screenWidthDp / f3);
        configuration.screenHeightDp = MathKt.roundToInt(configuration3.screenHeightDp / f3);
        configuration.smallestScreenWidthDp = MathKt.roundToInt(configuration3.smallestScreenWidthDp / f3);
        configuration.setLocales(configuration3.getLocales());
        if (!configuration3.getLocales().isEmpty()) {
            configuration.setLayoutDirection(configuration3.getLocales().get(0));
        }
        configuration2 = new Configuration();
        configuration2.densityDpi = configuration.densityDpi;
        configuration2.setLocales(configuration.getLocales());
        if (!configuration.getLocales().isEmpty()) {
            configuration2.setLayoutDirection(configuration.getLocales().get(0));
        }
        Result.Companion companion5 = Result.INSTANCE;
        ShellCockpitChrome shellCockpitChrome3 = this;
        activity.applyOverrideConfiguration(configuration2);
        Result.m511constructorimpl(Unit.INSTANCE);
        return configuration;
    }

    public final boolean enforceInterfaceSize(Resources resources, Configuration override) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        if (override == null) {
            return false;
        }
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        if (displayMetrics.densityDpi == override.densityDpi && configuration.densityDpi == override.densityDpi && configuration.screenWidthDp == override.screenWidthDp && configuration.screenHeightDp == override.screenHeightDp && configuration.smallestScreenWidthDp == override.smallestScreenWidthDp) {
            return false;
        }
        float f = displayMetrics.density > 0.0f ? displayMetrics.scaledDensity / displayMetrics.density : 1.0f;
        displayMetrics.densityDpi = override.densityDpi;
        displayMetrics.density = override.densityDpi / 160.0f;
        displayMetrics.scaledDensity = displayMetrics.density * f;
        configuration.densityDpi = override.densityDpi;
        configuration.screenWidthDp = override.screenWidthDp;
        configuration.screenHeightDp = override.screenHeightDp;
        configuration.smallestScreenWidthDp = override.smallestScreenWidthDp;
        return true;
    }

    public final int dp(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((value * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final void applyWindowChrome(Activity activity, final Palette palette) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(palette, "palette");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellCockpitChrome shellCockpitChrome = this;
            Result.m511constructorimpl(Boolean.valueOf(activity.requestWindowFeature(1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m511constructorimpl(ResultKt.createFailure(th));
        }
        final Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        window.setStatusBarColor(palette.getSystemBar());
        window.setNavigationBarColor(palette.getSystemBar());
        if (Build.VERSION.SDK_INT >= 30) {
            window.getDecorView().post(new Runnable() { // from class: com.zcplay.shell.runtime.ShellCockpitChrome$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ShellCockpitChrome.applyWindowChrome$lambda$8(window, palette);
                }
            });
        } else {
            int systemUiVisibility = window.getDecorView().getSystemUiVisibility();
            window.getDecorView().setSystemUiVisibility(palette.getLightSystemBarIcons() ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        }
    }

    static final void applyWindowChrome$lambda$8(Window window, Palette palette) {
        WindowInsetsController insetsController = window.getInsetsController();
        if (insetsController == null) {
            return;
        }
        insetsController.setSystemBarsAppearance(palette.getLightSystemBarIcons() ? 24 : 0, 24);
    }

    public final Drawable backdrop(boolean night) {
        return new CockpitBackdropDrawable(night);
    }

    public final Drawable heroCard(Context context, boolean night) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new HeroGlassCard(context, night);
    }

    public static /* synthetic */ Drawable recessedCard$default(ShellCockpitChrome shellCockpitChrome, Context context, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        return shellCockpitChrome.recessedCard(context, z, z2);
    }

    public final Drawable recessedCard(Context context, boolean night, boolean isTray) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new RecessedGlassCard(context, night, 22, isTray);
    }

    public final Drawable heroBottomBar(Context context, boolean night) {
        int[] iArr;
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        if (night) {
            iArr = new int[]{1158286867, 722211095};
        } else {
            iArr = new int[]{-1761607681, 1338495969};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, iArr);
        ShellCockpitChrome shellCockpitChrome = INSTANCE;
        gradientDrawable.setCornerRadius(shellCockpitChrome.dp(context, 14));
        gradientDrawable.setStroke(shellCockpitChrome.dp(context, 1), night ? 449436398 : -419430401);
        return gradientDrawable;
    }

    public final Drawable sectionAccentBar(Context context, boolean night) {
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

    public final PillStyle pillStyle(boolean night, PillTone tone) {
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

    public final TextView pillView(Context context, boolean night, String text, PillTone tone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tone, "tone");
        PillStyle pillStyle = pillStyle(night, tone);
        TextView textView = new TextView(context);
        textView.setText(text);
        textView.setTextSize(2, 14.0f);
        textView.setTextColor(pillStyle.getText());
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView.setIncludeFontPadding(false);
        textView.setSingleLine(true);
        ShellCockpitChrome shellCockpitChrome = INSTANCE;
        textView.setPadding(shellCockpitChrome.dp(context, 12), shellCockpitChrome.dp(context, 6), shellCockpitChrome.dp(context, 12), shellCockpitChrome.dp(context, 6));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(pillStyle.getBackground());
        gradientDrawable.setCornerRadius(shellCockpitChrome.dp(context, 10));
        gradientDrawable.setStroke(shellCockpitChrome.dp(context, 1), pillStyle.getBorder());
        textView.setBackground(gradientDrawable);
        return textView;
    }

    public final void updatePillView(Context context, TextView view, boolean night, String text, PillTone tone) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tone, "tone");
        PillStyle pillStyle = pillStyle(night, tone);
        view.setText(text);
        view.setTextColor(pillStyle.getText());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(pillStyle.getBackground());
        ShellCockpitChrome shellCockpitChrome = INSTANCE;
        gradientDrawable.setCornerRadius(shellCockpitChrome.dp(context, 10));
        gradientDrawable.setStroke(shellCockpitChrome.dp(context, 1), pillStyle.getBorder());
        view.setBackground(gradientDrawable);
    }

    public final LinearLayout sectionHeader(Context context, Palette palette, String title) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(title, "title");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        View view = new View(context);
        ShellCockpitChrome shellCockpitChrome = INSTANCE;
        view.setBackground(shellCockpitChrome.sectionAccentBar(context, palette.getNight()));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(shellCockpitChrome.dp(context, 5), shellCockpitChrome.dp(context, 20));
        layoutParams.setMarginEnd(shellCockpitChrome.dp(context, 12));
        Unit unit = Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
        TextView textView = new TextView(context);
        textView.setText(title);
        textView.setTextSize(2, 18.0f);
        textView.setTextColor(palette.getSectionTitle());
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        linearLayout.addView(textView);
        return linearLayout;
    }

    public final Button actionButton(Context context, Palette palette, String label, boolean primary, final Function0<Unit> onClick) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(palette, "palette");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Button button = new Button(context);
        button.setText(label);
        button.setAllCaps(false);
        button.setSingleLine(true);
        button.setGravity(17);
        button.setTextSize(2, 16.5f);
        button.setTypeface(Typeface.create("sans-serif-medium", 0));
        ShellCockpitChrome shellCockpitChrome = INSTANCE;
        button.setMinHeight(shellCockpitChrome.dp(context, 56));
        button.setMinimumHeight(shellCockpitChrome.dp(context, 56));
        button.setStateListAnimator(null);
        button.setPadding(shellCockpitChrome.dp(context, 26), 0, shellCockpitChrome.dp(context, 26), 0);
        if (primary) {
            button.setTextColor(-12899037);
            GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{-996961, -1658752, -2383762});
            gradientDrawable2.setCornerRadius(shellCockpitChrome.dp(context, 14));
            gradientDrawable2.setStroke(shellCockpitChrome.dp(context, 1), 1509941951);
            gradientDrawable = gradientDrawable2;
        } else {
            button.setTextColor(palette.getPrimaryText());
            GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, palette.getNight() ? new int[]{-701877699, -702470094} : new int[]{-553648129, -991170314});
            gradientDrawable3.setCornerRadius(shellCockpitChrome.dp(context, 14));
            gradientDrawable3.setStroke(shellCockpitChrome.dp(context, 1), palette.getNight() ? 517268468 : 814325944);
            gradientDrawable = gradientDrawable3;
        }
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(-1);
        gradientDrawable4.setCornerRadius(shellCockpitChrome.dp(context, 14));
        button.setBackground(new RippleDrawable(ColorStateList.valueOf(palette.getRipple()), gradientDrawable, gradientDrawable4));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.shell.runtime.ShellCockpitChrome$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        return button;
    }

    public final Drawable layeredProjectionArt(boolean night) {
        return new LayeredGlassProjectionDrawable(night);
    }

    public final Bitmap generateQrBitmap(String content, int sizePx) {
        Object objM511constructorimpl;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShellCockpitChrome shellCockpitChrome = this;
            Class<?> cls = Class.forName("com.google.zxing.qrcode.QRCodeWriter");
            Class<?> cls2 = Class.forName("com.google.zxing.BarcodeFormat");
            Object[] enumConstants = cls2.getEnumConstants();
            if (enumConstants != null) {
                int length = enumConstants.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        obj = null;
                        break;
                    }
                    obj = enumConstants[i];
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                    if (Intrinsics.areEqual(((Enum) obj).name(), "QR_CODE")) {
                        break;
                    }
                    i++;
                }
                if (obj != null) {
                    Object[] enumConstants2 = Class.forName("com.google.zxing.EncodeHintType").getEnumConstants();
                    if (enumConstants2 == null) {
                        obj2 = null;
                        break;
                    }
                    int length2 = enumConstants2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            obj2 = null;
                            break;
                        }
                        obj2 = enumConstants2[i2];
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                        if (Intrinsics.areEqual(((Enum) obj2).name(), "MARGIN")) {
                            break;
                        }
                        i2++;
                    }
                    HashMap map = new HashMap();
                    if (obj2 != null) {
                        map.put(obj2, 1);
                    }
                    Object objInvoke = cls.getMethod("encode", String.class, cls2, Integer.TYPE, Integer.TYPE, Map.class).invoke(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), content, obj, Integer.valueOf(sizePx), Integer.valueOf(sizePx), map);
                    if (objInvoke == null) {
                        return null;
                    }
                    Class<?> cls3 = objInvoke.getClass();
                    Object objInvoke2 = cls3.getMethod("getWidth", new Class[0]).invoke(objInvoke, new Object[0]);
                    Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) objInvoke2).intValue();
                    Object objInvoke3 = cls3.getMethod("getHeight", new Class[0]).invoke(objInvoke, new Object[0]);
                    Intrinsics.checkNotNull(objInvoke3, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue2 = ((Integer) objInvoke3).intValue();
                    Method method = cls3.getMethod("get", Integer.TYPE, Integer.TYPE);
                    int[] iArr = new int[iIntValue * iIntValue2];
                    for (int i3 = 0; i3 < iIntValue2; i3++) {
                        int i4 = i3 * iIntValue;
                        for (int i5 = 0; i5 < iIntValue; i5++) {
                            Object objInvoke4 = method.invoke(objInvoke, Integer.valueOf(i5), Integer.valueOf(i3));
                            Intrinsics.checkNotNull(objInvoke4, "null cannot be cast to non-null type kotlin.Boolean");
                            iArr[i4 + i5] = ((Boolean) objInvoke4).booleanValue() ? -15395047 : -1;
                        }
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iIntValue, iIntValue2, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.setPixels(iArr, 0, iIntValue, 0, 0, iIntValue, iIntValue2);
                    objM511constructorimpl = Result.m511constructorimpl(bitmapCreateBitmap);
                }
                return (Bitmap) (Result.m517isFailureimpl(objM511constructorimpl) ? null : objM511constructorimpl);
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM511constructorimpl = Result.m511constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int withAlpha(int color, int alpha) {
        if (alpha >= 255) {
            return color;
        }
        return (RangesKt.coerceIn((Color.alpha(color) * alpha) / 255, 0, 255) << 24) | (color & ViewCompat.MEASURED_SIZE_MASK);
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
        if (night) {
            iArr = new int[]{-15395047, -15789288, -15657701};
        } else {
            iArr = new int[]{-987157, -1381137, -1709329};
        }
        paint.setShader(new LinearGradient(0.0f, 0.0f, 320.0f, 200.0f, iArr, new float[]{0.0f, 0.72f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, 320.0f, 200.0f, paint);
        paint.setShader(new RadialGradient(320.0f * (night ? 0.36f : 0.24f), 200.0f * (night ? 0.16f : 0.04f), Math.max(320.0f, 200.0f) * 0.55f, night ? 380541311 : 819445660, 0, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, 320.0f, 200.0f, paint);
        paint.setShader(new RadialGradient(320.0f * (night ? 0.82f : 0.89f), 200.0f * (night ? 0.55f : 0.67f), Math.max(320.0f, 200.0f) * 0.62f, night ? 409108122 : 681752527, 0, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, 320.0f, 200.0f, paint);
        if (night) {
            cachedDarkBackdrop = bitmapCreateBitmap;
            return bitmapCreateBitmap;
        }
        cachedLightBackdrop = bitmapCreateBitmap;
        return bitmapCreateBitmap;
    }

    /* JADX INFO: compiled from: ShellCockpitChrome.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0012\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zcplay/shell/runtime/ShellCockpitChrome$CockpitBackdropDrawable;", "Landroid/graphics/drawable/Drawable;", "night", "", "<init>", "(Z)V", "paint", "Landroid/graphics/Paint;", "bitmap", "Landroid/graphics/Bitmap;", "drawAlpha", "", "draw", "", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class CockpitBackdropDrawable extends Drawable {
        private final Bitmap bitmap;
        private final Paint paint = new Paint(6);
        private int drawAlpha = 255;

        @Override // android.graphics.drawable.Drawable
        @Deprecated(message = "Deprecated in Android")
        public int getOpacity() {
            return -1;
        }

        public CockpitBackdropDrawable(boolean z) {
            this.bitmap = ShellCockpitChrome.INSTANCE.obtainBackdropBitmap(z);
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

    /* JADX INFO: compiled from: ShellCockpitChrome.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0016H\u0016J\u0012\u0010#\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u0016H\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/zcplay/shell/runtime/ShellCockpitChrome$HeroGlassCard;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "night", "", "<init>", "(Landroid/content/Context;Z)V", "radius", "", "strokeWidth", "paint", "Landroid/graphics/Paint;", "area", "Landroid/graphics/RectF;", "inner", "baseFill", "Landroid/graphics/Shader;", "warmRadial", "coolRadial", "borderShader", "drawAlpha", "", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "draw", "canvas", "Landroid/graphics/Canvas;", "getOutline", "outline", "Landroid/graphics/Outline;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class HeroGlassCard extends Drawable {
        private final RectF area;
        private Shader baseFill;
        private Shader borderShader;
        private Shader coolRadial;
        private int drawAlpha;
        private final RectF inner;
        private final boolean night;
        private final Paint paint;
        private final float radius;
        private final float strokeWidth;
        private Shader warmRadial;

        @Override // android.graphics.drawable.Drawable
        @Deprecated(message = "Deprecated in Android")
        public int getOpacity() {
            return -3;
        }

        public HeroGlassCard(Context context, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.night = z;
            this.radius = ShellCockpitChrome.INSTANCE.dp(context, 25);
            this.strokeWidth = context.getResources().getDisplayMetrics().density;
            this.paint = new Paint(5);
            this.area = new RectF();
            this.inner = new RectF();
            this.drawAlpha = 255;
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
            this.borderShader = new LinearGradient(this.area.left, this.area.top, this.area.right, this.area.bottom, this.night ? new int[]{1492642005, 467199735, 868275178, 416538863} : new int[]{-1, -1426063361, -419430401, DefaultTimeBar.DEFAULT_BUFFERED_COLOR}, new float[]{0.0f, 0.36f, 0.68f, 1.0f}, Shader.TileMode.CLAMP);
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

    /* JADX INFO: compiled from: ShellCockpitChrome.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0014J\u0010\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0007H\u0016J\u0012\u0010#\u001a\u00020\u00182\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u0007H\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/zcplay/shell/runtime/ShellCockpitChrome$RecessedGlassCard;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "night", "", "radiusDp", "", "isTray", "<init>", "(Landroid/content/Context;ZIZ)V", "radius", "", "strokeWidth", "paint", "Landroid/graphics/Paint;", "area", "Landroid/graphics/RectF;", "inner", "fill", "Landroid/graphics/Shader;", "topSheen", "drawAlpha", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "draw", "canvas", "Landroid/graphics/Canvas;", "getOutline", "outline", "Landroid/graphics/Outline;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class RecessedGlassCard extends Drawable {
        private final RectF area;
        private int drawAlpha;
        private Shader fill;
        private final RectF inner;
        private final boolean isTray;
        private final boolean night;
        private final Paint paint;
        private final float radius;
        private final float strokeWidth;
        private Shader topSheen;

        @Override // android.graphics.drawable.Drawable
        @Deprecated(message = "Deprecated in Android")
        public int getOpacity() {
            return -3;
        }

        public /* synthetic */ RecessedGlassCard(Context context, boolean z, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, z, i, (i2 & 8) != 0 ? false : z2);
        }

        public RecessedGlassCard(Context context, boolean z, int i, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.night = z;
            this.isTray = z2;
            this.radius = ShellCockpitChrome.INSTANCE.dp(context, i);
            this.strokeWidth = context.getResources().getDisplayMetrics().density;
            this.paint = new Paint(5);
            this.area = new RectF();
            this.inner = new RectF();
            this.drawAlpha = 255;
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
            this.paint.setColor(ShellCockpitChrome.INSTANCE.withAlpha(this.night ? 517136624 : -654311425, this.drawAlpha));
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

    /* JADX INFO: compiled from: ShellCockpitChrome.kt */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u0012\u0010\u001c\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0015H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zcplay/shell/runtime/ShellCockpitChrome$LayeredGlassProjectionDrawable;", "Landroid/graphics/drawable/Drawable;", "night", "", "<init>", "(Z)V", "paint", "Landroid/graphics/Paint;", "backRect", "Landroid/graphics/RectF;", "frontRect", "frontClip", "Landroid/graphics/Path;", "refractCurve", "playTriangle", "backFill", "Landroid/graphics/LinearGradient;", "frontFill", "frontEdge", "playFill", "drawAlpha", "", "draw", "", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "filter", "Landroid/graphics/ColorFilter;", "getOpacity", "shell-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class LayeredGlassProjectionDrawable extends Drawable {
        private final LinearGradient backFill;
        private int drawAlpha;
        private final Path frontClip;
        private final LinearGradient frontEdge;
        private final LinearGradient frontFill;
        private final RectF frontRect;
        private final boolean night;
        private final LinearGradient playFill;
        private final Path playTriangle;
        private final Path refractCurve;
        private final Paint paint = new Paint(5);
        private final RectF backRect = new RectF(57.0f, 77.0f, 196.0f, 179.0f);

        @Override // android.graphics.drawable.Drawable
        @Deprecated(message = "Deprecated in Android")
        public int getOpacity() {
            return -3;
        }

        public LayeredGlassProjectionDrawable(boolean z) {
            int[] iArr;
            int[] iArr2;
            this.night = z;
            RectF rectF = new RectF(95.0f, 123.0f, 234.0f, 225.0f);
            this.frontRect = rectF;
            Path path = new Path();
            path.addRoundRect(rectF, 26.0f, 26.0f, Path.Direction.CW);
            this.frontClip = path;
            Path path2 = new Path();
            path2.moveTo(96.0f, 179.0f);
            path2.lineTo(167.0f, 179.0f);
            path2.cubicTo(184.0f, 179.0f, 196.0f, 167.0f, 196.0f, 151.0f);
            path2.lineTo(196.0f, 123.0f);
            this.refractCurve = path2;
            Path path3 = new Path();
            path3.moveTo(150.0f, 151.7f);
            path3.cubicTo(150.0f, 146.7f, 154.1f, 144.5f, 158.1f, 147.1f);
            path3.lineTo(188.3f, 165.4f);
            path3.cubicTo(192.8f, 168.1f, 192.8f, 171.8f, 188.3f, 174.5f);
            path3.lineTo(158.1f, 192.8f);
            path3.cubicTo(154.1f, 195.3f, 150.0f, 193.1f, 150.0f, 188.1f);
            path3.close();
            this.playTriangle = path3;
            this.backFill = new LinearGradient(70.0f, 77.0f, 182.0f, 179.0f, z ? -858081125 : -588592985, z ? -861765790 : -590765701, Shader.TileMode.CLAMP);
            if (z) {
                iArr = new int[]{-723851794, -759904297, -795628353};
            } else {
                iArr = new int[]{-520882181, -589700115, -658583585};
            }
            this.frontFill = new LinearGradient(108.0f, 123.0f, 220.0f, 225.0f, iArr, new float[]{0.0f, 0.54f, 1.0f}, Shader.TileMode.CLAMP);
            if (z) {
                iArr2 = new int[]{-1074857985, 552531967, 1827600383};
            } else {
                iArr2 = new int[]{-419430401, DefaultTimeBar.DEFAULT_UNPLAYED_COLOR, -1711276033};
            }
            this.frontEdge = new LinearGradient(95.0f, 123.0f, 234.0f, 225.0f, iArr2, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP);
            this.playFill = new LinearGradient(150.0f, 146.0f, 192.0f, 194.0f, z ? -722693 : -8611661, z ? -1773577 : -10387814, Shader.TileMode.CLAMP);
            this.drawAlpha = 255;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            if (getBounds().isEmpty()) {
                return;
            }
            int iSave = canvas.save();
            float fMin = Math.min(getBounds().width() / 220.0f, getBounds().height() / 190.0f);
            canvas.translate((getBounds().left + ((getBounds().width() - (220.0f * fMin)) * 0.5f)) - (40.0f * fMin), (getBounds().top + ((getBounds().height() - (190.0f * fMin)) * 0.5f)) - (62.0f * fMin));
            canvas.scale(fMin, fMin);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setShader(this.backFill);
            this.paint.setAlpha(this.drawAlpha);
            canvas.drawRoundRect(this.backRect, 26.0f, 26.0f, this.paint);
            this.paint.setShader(null);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(1.4f);
            this.paint.setColor(this.night ? 1945558727 : -1711279902);
            canvas.drawRoundRect(this.backRect, 25.4f, 25.4f, this.paint);
            this.paint.setStrokeWidth(4.2f);
            this.paint.setStrokeCap(Paint.Cap.ROUND);
            this.paint.setColor(this.night ? 1559682759 : -2130710302);
            canvas.drawLine(81.0f, 96.0f, 110.0f, 96.0f, this.paint);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(this.night ? 638259480 : 510493594);
            canvas.drawRoundRect(97.0f, 130.0f, 236.0f, 231.0f, 28.0f, 28.0f, this.paint);
            this.paint.setShader(this.frontFill);
            this.paint.setAlpha(this.drawAlpha);
            canvas.drawRoundRect(this.frontRect, 26.0f, 26.0f, this.paint);
            this.paint.setShader(null);
            int iSave2 = canvas.save();
            canvas.clipPath(this.frontClip);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(this.night ? 619562915 : 619234723);
            canvas.drawRoundRect(this.backRect, 26.0f, 26.0f, this.paint);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(1.4f);
            this.paint.setColor(this.night ? 585418150 : 650025073);
            canvas.drawPath(this.refractCurve, this.paint);
            canvas.restoreToCount(iSave2);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(1.6f);
            this.paint.setShader(this.frontEdge);
            canvas.drawRoundRect(this.frontRect, 25.3f, 25.3f, this.paint);
            this.paint.setShader(null);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setShader(this.playFill);
            this.paint.setAlpha(this.drawAlpha);
            canvas.drawPath(this.playTriangle, this.paint);
            this.paint.setShader(null);
            canvas.restoreToCount(iSave);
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
