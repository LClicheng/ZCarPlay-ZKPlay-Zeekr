package com.shilapi.xcertplay;

/* JADX INFO: compiled from: CarPlayPicturePanel.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u0012H\u0002J\u000e\u0010\u001d\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/shilapi/xcertplay/CarPlayPicturePanel;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "adjustmentsAvailable", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "initialPalette", "Lcom/shilapi/xcertplay/DiPlayPalette;", "close", "Lkotlin/Function0;", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;ZLcom/shilapi/xcertplay/DiPlayPalette;Lkotlin/jvm/functions/Function0;)V", "palette", "prefs", "Landroid/content/SharedPreferences;", "controls", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Lkotlin/Pair;", "Landroid/widget/TextView;", "Landroid/widget/SeekBar;", "original", "Landroid/widget/Switch;", "dp", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "n", "text", "value", "applyPalette", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarPlayPicturePanel extends android.widget.LinearLayout {
    private final java.util.Map<java.lang.String, kotlin.Pair<android.widget.TextView, android.widget.SeekBar>> controls;
    private final android.widget.Switch original;
    private com.shilapi.xcertplay.DiPlayPalette palette;
    private final android.content.SharedPreferences prefs;

    public /* synthetic */ CarPlayPicturePanel(android.content.Context context, boolean z, com.shilapi.xcertplay.DiPlayPalette diPlayPalette, kotlin.jvm.functions.Function0 function0, int i, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z, (i & 4) != 0 ? com.shilapi.xcertplay.DiPlayPalette.INSTANCE.fpFetchDark() : diPlayPalette, function0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarPlayPicturePanel(final android.content.Context context, final boolean z, com.shilapi.xcertplay.DiPlayPalette diPlayPalette, final kotlin.jvm.functions.Function0<kotlin.Unit> function0) {
        int i;
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diPlayPalette, "initialPalette");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(function0, "close");
        this.palette = diPlayPalette;
        this.prefs = com.shilapi.xcertplay.CarPlayPicture.INSTANCE.fpOpts(context);
        this.controls = new java.util.LinkedHashMap();
        this.original = new android.widget.Switch(context);
        setOrientation(1);
        setPadding(dp(12), dp(8), dp(12), dp(8));
        setBackgroundColor(this.palette.fpFetchLayerBg());
        setClickable(true);
        java.lang.String string = context.getString(com.shilapi.xcertplay.host.R.string.picture_adjustments);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        addView(text(string));
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(context);
        linearLayout.setOrientation(1);
        android.widget.ScrollView scrollView = new android.widget.ScrollView(context);
        scrollView.addView(linearLayout);
        addView(scrollView, new android.widget.LinearLayout.LayoutParams(-1, 0, 1.0f));
        if (z) {
            i = com.shilapi.xcertplay.host.R.string.picture_live_hint;
        } else {
            i = com.shilapi.xcertplay.host.R.string.picture_surface_output_unavailable;
        }
        java.lang.String string2 = context.getString(i);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        linearLayout.addView(text(string2));
        final java.util.List listListOf = kotlin.collections.CollectionsKt.listOf(new java.lang.Integer[]{java.lang.Integer.valueOf(com.shilapi.xcertplay.host.R.string.picture_brightness), java.lang.Integer.valueOf(com.shilapi.xcertplay.host.R.string.picture_contrast), java.lang.Integer.valueOf(com.shilapi.xcertplay.host.R.string.picture_saturation), java.lang.Integer.valueOf(com.shilapi.xcertplay.host.R.string.picture_warmth)});
        final int i2 = 0;
        for (java.lang.Object obj : com.shilapi.xcertplay.CarPlayPicture.INSTANCE.getKeys()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            final java.lang.String str = (java.lang.String) obj;
            final android.widget.TextView textViewText = text(com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO);
            final kotlin.ranges.IntRange intRangeRange = com.shilapi.xcertplay.CarPlayPicture.INSTANCE.range(str);
            android.widget.SeekBar seekBar = new android.widget.SeekBar(context);
            seekBar.setMax(intRangeRange.getLast() - intRangeRange.getFirst());
            seekBar.setProgress(com.shilapi.xcertplay.CarPlayPicture.INSTANCE.value(this.prefs, str) - intRangeRange.getFirst());
            seekBar.setContentDescription(context.getString(((java.lang.Number) listListOf.get(i2)).intValue()));
            seekBar.setEnabled(z);
            seekBar.setProgressTintList(android.content.res.ColorStateList.valueOf(this.palette.fpFetchLayerAccent()));
            seekBar.setThumbTintList(android.content.res.ColorStateList.valueOf(this.palette.fpFetchLayerAccent()));
            lambda$4$updateLabel(textViewText, context, listListOf, i2, com.shilapi.xcertplay.CarPlayPicture.INSTANCE.value(this.prefs, str));
            seekBar.setOnSeekBarChangeListener(new android.widget.SeekBar.OnSeekBarChangeListener() { // from class: com.shilapi.xcertplay.CarPlayPicturePanel$1$1
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(android.widget.SeekBar seek) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(seek, "seek");
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(android.widget.SeekBar seek) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(seek, "seek");
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(android.widget.SeekBar seek, int progress, boolean fromUser) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(seek, "seek");
                    com.shilapi.xcertplay.CarPlayPicturePanel.lambda$4$updateLabel(textViewText, context, listListOf, i2, intRangeRange.getFirst() + progress);
                    if (fromUser && z) {
                        this.prefs.edit().putInt(str, progress + intRangeRange.getFirst()).apply();
                    }
                }
            });
            this.controls.put(str, kotlin.TuplesKt.to(textViewText, seekBar));
            linearLayout.addView(textViewText);
            linearLayout.addView(seekBar, new android.widget.LinearLayout.LayoutParams(-1, dp(48)));
            i2 = i3;
        }
        android.widget.Switch r0 = this.original;
        r0.setText(context.getString(com.shilapi.xcertplay.host.R.string.picture_show_original));
        r0.setTextColor(this.palette.fpFetchLayerMainCopy());
        com.shilapi.xcertplay.settings.SettingsWidgets.applyLargeSwitchStyle$default(com.shilapi.xcertplay.settings.SettingsWidgets.INSTANCE, r0, this.palette.fpFetchLayerAccent(), this.palette.fpFetchLayerSubCopy(), this.palette.fpFetchLayerAccentTrack(), this.palette.fpFetchLayerTrackOff(), false, 32, null);
        r0.setEnabled(z);
        r0.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() { // from class: com.shilapi.xcertplay.CarPlayPicturePanel$$ExternalSyntheticLambda0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(android.widget.CompoundButton compoundButton, boolean z2) {
                com.shilapi.xcertplay.CarPlayPicturePanel.lambda$7$lambda$6(z, this, compoundButton, z2);
            }
        });
        addView(this.original, new android.widget.LinearLayout.LayoutParams(-1, dp(48)));
        android.widget.LinearLayout linearLayout2 = new android.widget.LinearLayout(context);
        com.shilapi.xcertplay.DiPlayButton diPlayButton = new com.shilapi.xcertplay.DiPlayButton(context);
        diPlayButton.setText(context.getString(com.shilapi.xcertplay.host.R.string.picture_reset));
        diPlayButton.setEnabled(z);
        diPlayButton.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayPicturePanel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.shilapi.xcertplay.CarPlayPicturePanel.lambda$10$lambda$9(z, this, view);
            }
        });
        linearLayout2.addView(diPlayButton, new android.widget.LinearLayout.LayoutParams(0, dp(48), 1.0f));
        com.shilapi.xcertplay.DiPlayButton diPlayButton2 = new com.shilapi.xcertplay.DiPlayButton(context);
        diPlayButton2.setText(context.getString(com.shilapi.xcertplay.host.R.string.picture_done));
        diPlayButton2.setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.CarPlayPicturePanel$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                function0.invoke();
            }
        });
        linearLayout2.addView(diPlayButton2, new android.widget.LinearLayout.LayoutParams(0, dp(48), 1.0f));
        addView(linearLayout2);
    }

    private final int dp(int n) {
        return (int) (n * getResources().getDisplayMetrics().density);
    }

    private final android.widget.TextView text(java.lang.String value) {
        android.widget.TextView textView = new android.widget.TextView(getContext());
        textView.setText(value);
        textView.setTextSize(15.0f);
        textView.setTextColor(this.palette.fpFetchLayerMainCopy());
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$4$updateLabel(android.widget.TextView textView, android.content.Context context, java.util.List<java.lang.Integer> list, int i, int i2) {
        textView.setText(context.getString(list.get(i).intValue()) + ": " + i2);
    }

    static final void lambda$7$lambda$6(boolean z, com.shilapi.xcertplay.CarPlayPicturePanel carPlayPicturePanel, android.widget.CompoundButton compoundButton, boolean z2) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (z) {
            com.shilapi.xcertplay.CarPlayPicture.INSTANCE.fpPresentOriginal(z2);
            java.util.Iterator<T> it = carPlayPicturePanel.controls.values().iterator();
            while (it.hasNext()) {
                ((android.widget.SeekBar) ((kotlin.Pair) it.next()).getSecond()).setEnabled(z && !z2);
            }
        }
    }

    static final void lambda$10$lambda$9(boolean z, com.shilapi.xcertplay.CarPlayPicturePanel carPlayPicturePanel, android.view.View view) {
        if (z) {
            carPlayPicturePanel.original.setChecked(false);
            com.shilapi.xcertplay.CarPlayPicture.INSTANCE.reset(carPlayPicturePanel.prefs);
            for (java.util.Map.Entry<java.lang.String, kotlin.Pair<android.widget.TextView, android.widget.SeekBar>> entry : carPlayPicturePanel.controls.entrySet()) {
                java.lang.String key = entry.getKey();
                ((android.widget.SeekBar) entry.getValue().getSecond()).setProgress(com.shilapi.xcertplay.CarPlayPicture.INSTANCE.defaultValue(key) - com.shilapi.xcertplay.CarPlayPicture.INSTANCE.range(key).getFirst());
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void fpCommitPalette(com.shilapi.xcertplay.DiPlayPalette diPlayPalette) throws kotlin.NoWhenBranchMatchedException {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(diPlayPalette, "palette");
        this.palette = diPlayPalette;
        setBackgroundColor(diPlayPalette.fpFetchLayerBg());
        applyPalette$apply(diPlayPalette, this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void applyPalette$apply(com.shilapi.xcertplay.DiPlayPalette diPlayPalette, android.view.View view) throws kotlin.NoWhenBranchMatchedException {
        if (view instanceof android.widget.Switch) {
            android.widget.Switch r2 = (android.widget.Switch) view;
            r2.setTextColor(diPlayPalette.fpFetchLayerMainCopy());
            com.shilapi.xcertplay.settings.SettingsWidgets.applyLargeSwitchStyle$default(com.shilapi.xcertplay.settings.SettingsWidgets.INSTANCE, r2, diPlayPalette.fpFetchLayerAccent(), diPlayPalette.fpFetchLayerSubCopy(), diPlayPalette.fpFetchLayerAccentTrack(), diPlayPalette.fpFetchLayerTrackOff(), false, 32, null);
        } else if (view instanceof android.widget.SeekBar) {
            android.widget.SeekBar seekBar = (android.widget.SeekBar) view;
            seekBar.setProgressTintList(android.content.res.ColorStateList.valueOf(diPlayPalette.fpFetchLayerAccent()));
            seekBar.setThumbTintList(android.content.res.ColorStateList.valueOf(diPlayPalette.fpFetchLayerAccent()));
        } else if (view instanceof com.shilapi.xcertplay.DiPlayButton) {
            ((com.shilapi.xcertplay.DiPlayButton) view).style(com.shilapi.xcertplay.DiPlayButtonKind.PRIMARY, diPlayPalette, true);
        } else if (view instanceof android.widget.TextView) {
            ((android.widget.TextView) view).setTextColor(diPlayPalette.fpFetchLayerMainCopy());
        }
        if (view instanceof android.view.ViewGroup) {
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                android.view.View childAt = viewGroup.getChildAt(i);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                applyPalette$apply(diPlayPalette, childAt);
            }
        }
    }
}
