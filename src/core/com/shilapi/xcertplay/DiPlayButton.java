package com.shilapi.xcertplay;

/* JADX INFO: compiled from: DiPlayButton.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ(\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0014J\b\u0010\u0014\u001a\u00020\rH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/DiPlayButton;", "Landroid/widget/Button;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "kind", "Lcom/shilapi/xcertplay/DiPlayButtonKind;", "palette", "Lcom/shilapi/xcertplay/DiPlayPalette;", "overlay", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "style", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onSizeChanged", "w", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "h", "oldw", "oldh", "repaint", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DiPlayButton extends android.widget.Button {
    private com.shilapi.xcertplay.DiPlayButtonKind kind;
    private boolean overlay;
    private com.shilapi.xcertplay.DiPlayPalette palette;

    /* JADX INFO: compiled from: DiPlayButton.kt */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.shilapi.xcertplay.DiPlayButtonKind.values().length];
            try {
                iArr[com.shilapi.xcertplay.DiPlayButtonKind.PRIMARY.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                iArr[com.shilapi.xcertplay.DiPlayButtonKind.SECONDARY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
            try {
                iArr[com.shilapi.xcertplay.DiPlayButtonKind.DANGER.ordinal()] = 3;
            } catch (java.lang.NoSuchFieldError unused3) {
            }
            try {
                iArr[com.shilapi.xcertplay.DiPlayButtonKind.TONAL_DANGER.ordinal()] = 4;
            } catch (java.lang.NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiPlayButton(android.content.Context context) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.kind = com.shilapi.xcertplay.DiPlayButtonKind.SECONDARY;
        setAllCaps(false);
        setStateListAnimator(null);
        setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void style(com.shilapi.xcertplay.DiPlayButtonKind kind, com.shilapi.xcertplay.DiPlayPalette palette, boolean overlay) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(kind, "kind");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(palette, "palette");
        this.kind = kind;
        this.palette = palette;
        this.overlay = overlay;
        fpOpRepaint();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) throws kotlin.NoWhenBranchMatchedException {
        super.onSizeChanged(w, h, oldw, oldh);
        if (h != oldh) {
            fpOpRepaint();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void fpOpRepaint() throws kotlin.NoWhenBranchMatchedException {
        android.graphics.drawable.GradientDrawable gradientDrawable;
        int iFpFetchLayerOnAccent;
        com.shilapi.xcertplay.DiPlayPalette diPlayPalette = this.palette;
        if (diPlayPalette == null) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        boolean zFpFetchSysStripIconsAreDark = diPlayPalette.fpFetchSysStripIconsAreDark();
        boolean z = !zFpFetchSysStripIconsAreDark;
        float f2 = 14 * f;
        int i = com.shilapi.xcertplay.DiPlayButton.WhenMappings.$EnumSwitchMapping$0[this.kind.ordinal()];
        if (i != 1) {
            if (i != 2) {
                iFpFetchLayerOnAccent = -1;
                if (i == 3) {
                    gradientDrawable = new android.graphics.drawable.GradientDrawable();
                    gradientDrawable.setColor(diPlayPalette.fpFetchLayerDanger());
                    gradientDrawable.setCornerRadius(f2);
                    gradientDrawable.setStroke(kotlin.ranges.RangesKt.coerceAtLeast((int) (1 * f), 1), diPlayPalette.fpFetchLayerDanger());
                } else {
                    if (i != 4) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    }
                    int iFpFetchLayerBg = this.overlay ? diPlayPalette.fpFetchLayerBg() : diPlayPalette.getSurface();
                    int iBlendARGB = androidx.core.graphics.ColorUtils.blendARGB(iFpFetchLayerBg, diPlayPalette.fpFetchLayerDanger(), 0.16f);
                    if (androidx.core.graphics.ColorUtils.calculateLuminance(iFpFetchLayerBg) < 0.5d) {
                        iFpFetchLayerOnAccent = androidx.core.graphics.ColorUtils.blendARGB(diPlayPalette.fpFetchLayerDanger(), -1, 0.4f);
                    } else {
                        iFpFetchLayerOnAccent = diPlayPalette.fpFetchLayerDanger();
                    }
                    int iBlendARGB2 = androidx.core.graphics.ColorUtils.blendARGB(iFpFetchLayerBg, diPlayPalette.fpFetchLayerDanger(), 0.48f);
                    gradientDrawable = new android.graphics.drawable.GradientDrawable();
                    gradientDrawable.setColor(iBlendARGB);
                    gradientDrawable.setCornerRadius(f2);
                    gradientDrawable.setStroke(kotlin.ranges.RangesKt.coerceAtLeast((int) (1 * f), 1), iBlendARGB2);
                }
            } else if (this.overlay) {
                iFpFetchLayerOnAccent = diPlayPalette.fpFetchLayerMainCopy();
                gradientDrawable = new android.graphics.drawable.GradientDrawable();
                gradientDrawable.setColor(diPlayPalette.fpFetchLayerTrackOff());
                gradientDrawable.setCornerRadius(f2);
                gradientDrawable.setStroke(kotlin.ranges.RangesKt.coerceAtLeast((int) (1 * f), 1), diPlayPalette.fpFetchLayerTrackOff());
            } else {
                iFpFetchLayerOnAccent = diPlayPalette.getPrimaryText();
                com.shilapi.xcertplay.settings.ZCarPlayChrome zcplayChrome = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE;
                android.content.Context context = getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                gradientDrawable = zcplayChrome.fpSubCtrl(context, z, 14);
            }
        } else if (this.overlay) {
            iFpFetchLayerOnAccent = diPlayPalette.fpFetchLayerOnAccent();
            gradientDrawable = new android.graphics.drawable.GradientDrawable();
            gradientDrawable.setColor(diPlayPalette.fpFetchLayerAccent());
            gradientDrawable.setCornerRadius(f2);
            gradientDrawable.setStroke(kotlin.ranges.RangesKt.coerceAtLeast((int) (1 * f), 1), diPlayPalette.fpFetchLayerAccent());
        } else {
            int iFpFetchHeroMainCopyTint = !zFpFetchSysStripIconsAreDark ? com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFetchHeroMainCopyTint() : diPlayPalette.getOnAccent();
            gradientDrawable = new android.graphics.drawable.GradientDrawable();
            gradientDrawable.setCornerRadius(f2);
            com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpOpAccentFill(gradientDrawable, diPlayPalette);
            gradientDrawable.setStroke(kotlin.ranges.RangesKt.coerceAtLeast((int) (1 * f), 1), !zFpFetchSysStripIconsAreDark ? 1509941951 : 872415231);
            iFpFetchLayerOnAccent = iFpFetchHeroMainCopyTint;
        }
        setTextColor(iFpFetchLayerOnAccent);
        setBackground(new android.graphics.drawable.RippleDrawable(android.content.res.ColorStateList.valueOf(diPlayPalette.getRipple()), gradientDrawable, null));
        android.graphics.drawable.StateListDrawable stateListDrawable = new android.graphics.drawable.StateListDrawable();
        int[] iArr = {android.R.attr.state_focused};
        android.graphics.drawable.GradientDrawable gradientDrawable2 = new android.graphics.drawable.GradientDrawable();
        gradientDrawable2.setColor(0);
        gradientDrawable2.setCornerRadius(f2);
        gradientDrawable2.setStroke((int) (3 * f), diPlayPalette.fpFetchSelRing());
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        stateListDrawable.addState(iArr, gradientDrawable2);
        setForeground(stateListDrawable);
    }
}
