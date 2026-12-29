package com.shilapi.xcertplay.update;

/* JADX INFO: compiled from: UpdateViews.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0010\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0018\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0016H\u0014R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/shilapi/xcertplay/update/CarNoticeBanner;", "Landroid/widget/LinearLayout;", "activity", "Landroid/app/Activity;", "headlineText", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "detailText", "secondaryText", "primaryWideText", "primaryCompactText", "night", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "compactScale", "onSecondary", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "onPrimary", "<init>", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "density", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "dp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "n", "ink", "headline", "Landroid/widget/TextView;", "detail", "message", "buttons", "secondary", "primary", "sizing", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CarNoticeBanner extends android.widget.LinearLayout {
    private final android.widget.LinearLayout buttons;
    private final boolean compactScale;
    private final float density;
    private final android.widget.TextView detail;
    private final android.widget.TextView headline;
    private final int ink;
    private final android.widget.LinearLayout message;
    private final android.widget.TextView primary;
    private final java.lang.String primaryCompactText;
    private final java.lang.String primaryWideText;
    private final android.widget.TextView secondary;
    private int sizing;

    public /* synthetic */ CarNoticeBanner(android.app.Activity activity, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, boolean z, boolean z2, kotlin.jvm.functions.Function0 function0, kotlin.jvm.functions.Function0 function1, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, str, str2, str3, str4, (i & 32) != 0 ? str4 : str5, (i & 64) != 0 ? true : z, (i & 128) != 0 ? activity instanceof com.shilapi.xcertplay.DiPlayActivity : z2, function0, function1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CarNoticeBanner(android.app.Activity activity, java.lang.String str, java.lang.String str2, java.lang.String str3, java.lang.String str4, java.lang.String str5, boolean z, boolean z2, final kotlin.jvm.functions.Function0<kotlin.Unit> function0, final kotlin.jvm.functions.Function0<kotlin.Unit> function1) {
        android.graphics.drawable.GradientDrawable gradientDrawableFpSubCtrl;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(activity, "activity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "headlineText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "detailText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str3, "secondaryText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str4, "primaryWideText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str5, "primaryCompactText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "onSecondary");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "onPrimary");
        android.app.Activity activity2 = activity;
        super(activity2);
        this.primaryWideText = str4;
        this.primaryCompactText = str5;
        this.compactScale = z2;
        this.density = getResources().getDisplayMetrics().density;
        int i = z ? -1117191 : -14932944;
        this.ink = i;
        android.widget.TextView textView = new android.widget.TextView(activity2);
        this.headline = textView;
        android.widget.TextView textView2 = new android.widget.TextView(activity2);
        this.detail = textView2;
        this.message = new android.widget.LinearLayout(activity2);
        this.buttons = new android.widget.LinearLayout(activity2);
        android.widget.TextView textView3 = new android.widget.TextView(activity2);
        this.secondary = textView3;
        android.widget.TextView textView4 = new android.widget.TextView(activity2);
        this.primary = textView4;
        this.sizing = -1;
        setClickable(true);
        setGravity(16);
        setBackground(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.card(activity2, z));
        setElevation(dp(z2 ? 10 : 14));
        textView.setText(str);
        textView.setTextColor(i);
        textView.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
        textView2.setText(str2);
        textView2.setTextColor(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpGroupHeadingTint(z));
        for (android.widget.TextView textView5 : kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[]{textView, textView2, textView3, textView4})) {
            textView5.setIncludeFontPadding(false);
            textView5.setMaxLines(1);
            textView5.setEllipsize(android.text.TextUtils.TruncateAt.END);
        }
        this.message.setGravity(16);
        android.widget.LinearLayout linearLayout = this.message;
        android.view.View view = new android.view.View(activity2);
        view.setBackground(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.sectionAccentBar(activity2, z));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(dp(this.compactScale ? 3 : 5), dp(this.compactScale ? 34 : 46));
        layoutParams.setMarginEnd(dp(this.compactScale ? 12 : 15));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayout.addView(view, layoutParams);
        android.widget.LinearLayout linearLayout2 = this.message;
        android.widget.LinearLayout linearLayout3 = new android.widget.LinearLayout(activity2);
        linearLayout3.setOrientation(1);
        linearLayout3.addView(this.headline, new android.widget.LinearLayout.LayoutParams(-1, -2));
        android.widget.TextView textView6 = this.detail;
        android.widget.LinearLayout.LayoutParams layoutParams2 = new android.widget.LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dp(this.compactScale ? 3 : 4);
        kotlin.Unit unit2 = kotlin.Unit.INSTANCE;
        linearLayout3.addView(textView6, layoutParams2);
        linearLayout2.addView(linearLayout3, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        this.secondary.setText(str3);
        this.secondary.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.update.CarNoticeBanner$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                function0.invoke();
            }
        });
        this.primary.setText(this.primaryWideText);
        this.primary.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.update.CarNoticeBanner$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view2) {
                function1.invoke();
            }
        });
        boolean z3 = this.compactScale;
        int i2 = z3 ? 12 : 14;
        int iDp = dp(z3 ? 8 : 12);
        int iDp2 = dp(this.compactScale ? 8 : 6);
        for (android.widget.TextView textView7 : kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[]{this.secondary, this.primary})) {
            boolean z4 = textView7 == this.primary;
            textView7.setGravity(17);
            textView7.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
            textView7.setFocusable(true);
            textView7.setPadding(iDp2, 0, iDp2, 0);
            textView7.setTextColor(z4 ? com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpFetchHeroMainCopyTint() : this.ink);
            if (z4) {
                gradientDrawableFpSubCtrl = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpHeroMainFill(activity2, i2);
            } else {
                gradientDrawableFpSubCtrl = com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.fpSubCtrl(activity2, z, i2);
            }
            textView7.setBackground(new android.graphics.drawable.RippleDrawable(android.content.res.ColorStateList.valueOf(z ? 687865855 : 402653184), gradientDrawableFpSubCtrl, null));
            android.widget.LinearLayout linearLayout4 = this.buttons;
            android.widget.TextView textView8 = textView7;
            android.widget.LinearLayout.LayoutParams layoutParams3 = new android.widget.LinearLayout.LayoutParams(0, -1, z4 ? this.compactScale ? 1.35f : 1.45f : 1.0f);
            if (z4) {
                layoutParams3.setMarginStart(iDp);
            }
            kotlin.Unit unit3 = kotlin.Unit.INSTANCE;
            linearLayout4.addView(textView8, layoutParams3);
        }
        addView(this.message);
        addView(this.buttons);
    }

    private final int dp(int n) {
        return kotlin.math.MathKt.roundToInt(n * this.density);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0056  */
    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        android.widget.LinearLayout.LayoutParams layoutParams;
        int i2;
        android.widget.LinearLayout.LayoutParams layoutParams2;
        int i3;
        int iMin = java.lang.Math.min(dp(this.compactScale ? com.shilapi.xcertplay.CarPlayHostActivity.SWIPE_CATEGORY_RAIL_MIN_WIDTH_DP : 920), android.view.View.MeasureSpec.getSize(widthMeasureSpec));
        float fCoerceAtLeast = kotlin.ranges.RangesKt.coerceAtLeast(getResources().getConfiguration().fontScale, 1.0f);
        if (this.compactScale) {
            float f = iMin;
            if (f >= dp(540) * fCoerceAtLeast) {
                i = 2;
            } else if (f >= dp(400) * fCoerceAtLeast) {
                i = 1;
            } else {
                i = 0;
            }
        } else {
            float f2 = iMin;
            if (f2 >= dp(780) * fCoerceAtLeast) {
                i = 2;
            } else if (f2 >= dp(570) * fCoerceAtLeast) {
                i = 1;
            } else {
                i = 0;
            }
        }
        if (this.sizing != i) {
            this.sizing = i;
            int i4 = i == 0 ? 1 : 0;
            boolean z = i == 2;
            int iDp = -1;
            if (this.compactScale) {
                int iDp2 = dp(z ? 16 : 12);
                float fCoerceAtMost = kotlin.ranges.RangesKt.coerceAtMost(fCoerceAtLeast, 1.25f);
                setPadding(iDp2, dp(10), iDp2, dp(10));
                setMinimumHeight(dp(z ? 68 : 62));
                setOrientation(i4);
                android.widget.LinearLayout linearLayout = this.message;
                if (i4 != 0) {
                    layoutParams2 = new android.widget.LinearLayout.LayoutParams(-1, -2);
                } else {
                    android.widget.LinearLayout.LayoutParams layoutParams3 = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams3.setMarginEnd(dp(12));
                    layoutParams2 = layoutParams3;
                }
                linearLayout.setLayoutParams(layoutParams2);
                android.widget.LinearLayout linearLayout2 = this.buttons;
                if (i4 == 0) {
                    iDp = dp(z ? com.shilapi.xcertplay.SettingsLayoutPolicy.RAIL_WIDTH_DP : 184);
                }
                if (z) {
                    i3 = 44;
                } else {
                    i3 = i4 != 0 ? 42 : 40;
                }
                android.widget.LinearLayout.LayoutParams layoutParams4 = new android.widget.LinearLayout.LayoutParams(iDp, dp(kotlin.math.MathKt.roundToInt(i3 * fCoerceAtMost)));
                if (i4 != 0) {
                    layoutParams4.topMargin = dp(10);
                }
                linearLayout2.setLayoutParams(layoutParams4);
                this.detail.setMaxLines(i4 != 0 ? 2 : 1);
                this.headline.setTextSize(z ? 16.0f : 15.0f);
                this.detail.setTextSize(z ? 13.0f : 12.5f);
                this.secondary.setTextSize(z ? 14.0f : 13.0f);
                this.primary.setTextSize(z ? 14.0f : 13.0f);
                this.primary.setText(z ? this.primaryWideText : this.primaryCompactText);
            } else {
                int iDp3 = dp(z ? 22 : 14);
                setPadding(iDp3, dp(12), iDp3, dp(12));
                setMinimumHeight(dp(z ? 112 : 96));
                setOrientation(i4);
                android.widget.LinearLayout linearLayout3 = this.message;
                if (i4 != 0) {
                    layoutParams = new android.widget.LinearLayout.LayoutParams(-1, -2);
                } else {
                    android.widget.LinearLayout.LayoutParams layoutParams5 = new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams5.setMarginEnd(dp(12));
                    layoutParams = layoutParams5;
                }
                linearLayout3.setLayoutParams(layoutParams);
                android.widget.LinearLayout linearLayout4 = this.buttons;
                if (i4 == 0) {
                    iDp = dp(z ? 380 : 270);
                }
                if (z) {
                    i2 = 80;
                } else {
                    i2 = i4 != 0 ? 54 : 64;
                }
                android.widget.LinearLayout.LayoutParams layoutParams6 = new android.widget.LinearLayout.LayoutParams(iDp, dp(i2));
                if (i4 != 0) {
                    layoutParams6.topMargin = dp(12);
                }
                linearLayout4.setLayoutParams(layoutParams6);
                this.headline.setTextSize(z ? 28.0f : 21.0f);
                this.detail.setTextSize(z ? 21.0f : 16.0f);
                this.secondary.setTextSize(z ? 26.0f : 19.0f);
                this.primary.setTextSize(z ? 26.0f : 19.0f);
                this.primary.setText(z ? this.primaryWideText : this.primaryCompactText);
            }
        }
        super.onMeasure(android.view.View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), heightMeasureSpec);
    }
}
