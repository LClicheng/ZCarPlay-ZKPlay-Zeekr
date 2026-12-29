package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SettingsContact.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eJ\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/shilapi/xcertplay/ContactLabel;", "Landroid/widget/TextView;", "context", "Landroid/content/Context;", "footer", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "tint", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/content/Context;ZI)V", "normal", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "minimum", "data", "Lcom/shilapi/xcertplay/ContactCard;", "show", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "card", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ContactLabel extends android.widget.TextView {
    private com.shilapi.xcertplay.ContactCard data;
    private final boolean footer;
    private final float minimum;
    private final float normal;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactLabel(final android.content.Context context, boolean z, int i) {
        super(context);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        this.footer = z;
        float f = z ? 10.5f : 13.0f;
        this.normal = f;
        this.minimum = z ? 9.0f : 11.0f;
        setIncludeFontPadding(false);
        setSingleLine(true);
        setEllipsize(android.text.TextUtils.TruncateAt.END);
        setTextDirection(3);
        setTextSize(2, f);
        setTextColor(i);
        setGravity(z ? 81 : 8388627);
        if (z) {
            setPadding(0, 0, 0, com.shilapi.xcertplay.SettingsContactKt.fpOpContactDp(context, kotlin.ranges.RangesKt.coerceIn(kotlin.math.MathKt.roundToInt(6.0f - (kotlin.ranges.RangesKt.coerceAtLeast(getResources().getConfiguration().fontScale - 1.0f, 0.0f) * 4.0f)), 2, 6)));
        }
        setVisibility(8);
        setOnClickListener(new android.view.View.OnClickListener() { // from class: com.shilapi.xcertplay.ContactLabel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                com.shilapi.xcertplay.ContactLabel._init_$lambda$3(this.f$0, context, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$3(final com.shilapi.xcertplay.ContactLabel contactLabel, final android.content.Context context, android.view.View view) {
        final java.lang.String address;
        com.shilapi.xcertplay.ContactCard contactCard = contactLabel.data;
        if (contactCard == null || (address = contactCard.getAddress()) == null) {
            return;
        }
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(new com.freeplay.theme.AuroraDialogBuilder(context).setMessage(address).setPositiveButton(android.R.string.copy, new android.content.DialogInterface.OnClickListener() { // from class: com.shilapi.xcertplay.ContactLabel$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface dialogInterface, int i) {
                    com.shilapi.xcertplay.ContactLabel.lambda$3$lambda$2$lambda$1(this.f$0, context, address, dialogInterface, i);
                }
            }).setNegativeButton(android.R.string.cancel, (android.content.DialogInterface.OnClickListener) null).show());
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    static final void lambda$3$lambda$2$lambda$1(com.shilapi.xcertplay.ContactLabel contactLabel, android.content.Context context, java.lang.String str, android.content.DialogInterface dialogInterface, int i) {
        kotlin.Unit unit;
        try {
            kotlin.Result.Companion companion = kotlin.Result.Companion;
            android.content.ClipboardManager clipboardManager = (android.content.ClipboardManager) context.getSystemService(android.content.ClipboardManager.class);
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(android.content.ClipData.newPlainText(com.freeplay.analytics.AnalyticsConfig.APP_DISPLAY_NAME, str));
                unit = kotlin.Unit.INSTANCE;
            } else {
                unit = null;
            }
            kotlin.Result.constructor-impl(unit);
        } catch (java.lang.Throwable th) {
            kotlin.Result.Companion companion2 = kotlin.Result.Companion;
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    public final void show(com.shilapi.xcertplay.ContactCard card) {
        com.shilapi.xcertplay.ContactIcon contactIcon;
        java.lang.String path;
        java.lang.Object obj;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.data, card)) {
            return;
        }
        this.data = card;
        java.lang.String address = card != null ? card.getAddress() : null;
        if (address == null) {
            address = com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO;
        }
        setText(address);
        int iFpOpContactDp = 0;
        setVisibility(card == null ? 8 : 0);
        if (this.footer) {
            return;
        }
        if (card == null || (path = card.getPath()) == null) {
            contactIcon = null;
        } else {
            if (path.length() <= 0) {
                path = null;
            }
            if (path != null) {
                try {
                    kotlin.Result.Companion companion = kotlin.Result.Companion;
                    com.shilapi.xcertplay.ContactLabel contactLabel = this;
                    android.graphics.Path pathDrawPath$common = com.shilapi.xcertplay.SettingsContact.INSTANCE.drawPath$common(path);
                    int currentTextColor = getCurrentTextColor();
                    android.content.Context context = getContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    obj = kotlin.Result.constructor-impl(new com.shilapi.xcertplay.ContactIcon(pathDrawPath$common, currentTextColor, com.shilapi.xcertplay.SettingsContactKt.fpOpContactDp(context, 15)));
                } catch (java.lang.Throwable th) {
                    kotlin.Result.Companion companion2 = kotlin.Result.Companion;
                    obj = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(th));
                }
                if (kotlin.Result.isFailure-impl(obj)) {
                    obj = null;
                }
                contactIcon = (com.shilapi.xcertplay.ContactIcon) obj;
            } else {
                contactIcon = null;
            }
        }
        if (contactIcon != null) {
            android.content.Context context2 = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iFpOpContactDp = com.shilapi.xcertplay.SettingsContactKt.fpOpContactDp(context2, 6);
        }
        setCompoundDrawablePadding(iFpOpContactDp);
        setCompoundDrawablesRelative(contactIcon, null, null, null);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = (android.view.View.MeasureSpec.getSize(widthMeasureSpec) - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        float fMeasureText = (getPaint().measureText(getText().toString()) * android.util.TypedValue.applyDimension(2, this.normal, getResources().getDisplayMetrics())) / kotlin.ranges.RangesKt.coerceAtLeast(getPaint().getTextSize(), 1.0f);
        float fCoerceIn = (fMeasureText <= ((float) size) || android.view.View.MeasureSpec.getMode(widthMeasureSpec) == 0) ? this.normal : kotlin.ranges.RangesKt.coerceIn((this.normal * kotlin.ranges.RangesKt.coerceAtLeast(size, 0)) / fMeasureText, this.minimum, this.normal);
        float fApplyDimension = android.util.TypedValue.applyDimension(2, fCoerceIn, getResources().getDisplayMetrics());
        if (this.footer) {
            android.content.Context context = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            fApplyDimension = java.lang.Math.min(fApplyDimension, com.shilapi.xcertplay.SettingsContactKt.fpOpContactDp(context, 14));
        }
        if (java.lang.Math.abs(getTextSize() - fApplyDimension) > 0.01f) {
            setTextSize(2, fCoerceIn);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }
}
