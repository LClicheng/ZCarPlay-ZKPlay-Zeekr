package com.shilapi.xcertplay.settings;

/* JADX INFO: compiled from: ZCarPlayDuckingControl.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/shilapi/xcertplay/settings/ZCarPlayDuckingControl;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "palette", "Lcom/shilapi/xcertplay/DiPlayPalette;", "title", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "description", "initialPercent", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "save", "Lkotlin/Function1;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;Lcom/shilapi/xcertplay/DiPlayPalette;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "percentage", "Landroid/widget/TextView;", "getPercentage", "()Landroid/widget/TextView;", "slider", "Landroid/widget/SeekBar;", "getSlider", "()Landroid/widget/SeekBar;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZCarPlayDuckingControl extends android.widget.LinearLayout {
    private final android.widget.TextView percentage;
    private final android.widget.SeekBar slider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZCarPlayDuckingControl(android.content.Context context, com.shilapi.xcertplay.DiPlayPalette diPlayPalette, final java.lang.String str, java.lang.String str2, int i, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> function1) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diPlayPalette, "palette");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(str2, "description");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function1, "save");
        android.widget.TextView textView = new android.widget.TextView(context);
        textView.setText(kotlin.ranges.RangesKt.coerceIn(i, 0, 100) + "%");
        textView.setTextSize(34.0f);
        textView.setTextColor(diPlayPalette.getAccent());
        textView.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
        this.percentage = textView;
        android.widget.SeekBar seekBar = new android.widget.SeekBar(context);
        seekBar.setMax(20);
        seekBar.setProgress(kotlin.ranges.RangesKt.coerceIn(i, 0, 100) / 5);
        seekBar.setProgressTintList(android.content.res.ColorStateList.valueOf(diPlayPalette.getAccent()));
        seekBar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(diPlayPalette.fpFetchTrackOff()));
        seekBar.setThumbTintList(android.content.res.ColorStateList.valueOf(diPlayPalette.getAccent()));
        seekBar.setContentDescription(str + ": " + ((java.lang.Object) textView.getText()));
        this.slider = seekBar;
        setOrientation(1);
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(context);
        linearLayout.setGravity(16);
        android.widget.TextView textView2 = new android.widget.TextView(context);
        textView2.setText(str2);
        textView2.setTextSize(14.0f);
        textView2.setTextColor(diPlayPalette.getSecondaryText());
        linearLayout.addView(textView2, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        android.widget.LinearLayout.LayoutParams layoutParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.dp(context, 10));
        kotlin.Unit unit = kotlin.Unit.INSTANCE;
        linearLayout.addView(textView, layoutParams);
        addView(linearLayout);
        addView(seekBar, new android.widget.LinearLayout.LayoutParams(-1, com.shilapi.xcertplay.settings.ZCarPlayChrome.INSTANCE.dp(context, 52)));
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(context);
        android.widget.TextView textView3 = new android.widget.TextView(context);
        textView3.setText("0%");
        textView3.setTextColor(diPlayPalette.getSecondaryText());
        linearLayout2.addView(textView3, new android.widget.LinearLayout.LayoutParams(0, -2, 1.0f));
        android.widget.TextView textView4 = new android.widget.TextView(context);
        textView4.setText("100%");
        textView4.setTextColor(diPlayPalette.getSecondaryText());
        linearLayout2.addView(textView4);
        addView(linearLayout2);
        seekBar.setOnSeekBarChangeListener(new android.widget.SeekBar.OnSeekBarChangeListener() { // from class: com.shilapi.xcertplay.settings.ZCarPlayDuckingControl.3
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(android.widget.SeekBar view) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(android.widget.SeekBar view) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(android.widget.SeekBar view, int value, boolean fromUser) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(view, "view");
                int i2 = value * 5;
                com.shilapi.xcertplay.settings.ZCarPlayDuckingControl.this.getPercentage().setText(i2 + "%");
                view.setContentDescription(str + ": " + i2 + "%");
                if (fromUser) {
                    function1.invoke(java.lang.Integer.valueOf(i2));
                }
            }
        });
    }

    /* JADX INFO: renamed from: fpFetchPercentage, reason: from getter */
    public final android.widget.TextView getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: fpFetchSlider, reason: from getter */
    public final android.widget.SeekBar getSlider() {
        return this.slider;
    }
}
