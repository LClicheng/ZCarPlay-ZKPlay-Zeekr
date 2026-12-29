package com.shilapi.xcertplay;

/* JADX INFO: compiled from: SettingsContact.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/shilapi/xcertplay/ContactFooter;", "Landroid/widget/FrameLayout;", "version", "Landroid/widget/TextView;", "tint", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "<init>", "(Landroid/widget/TextView;I)V", "getVersion", "()Landroid/widget/TextView;", "label", "Lcom/shilapi/xcertplay/ContactLabel;", "top", "bottom", "show", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "card", "Lcom/shilapi/xcertplay/ContactCard;", "common"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ContactFooter extends android.widget.FrameLayout {
    private final int bottom;
    private final com.shilapi.xcertplay.ContactLabel label;
    private final int top;
    private final android.widget.TextView version;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactFooter(android.widget.TextView textView, int i) {
        super(textView.getContext());
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(textView, "version");
        this.version = textView;
        android.content.Context context = getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.shilapi.xcertplay.ContactLabel contactLabel = new com.shilapi.xcertplay.ContactLabel(context, true, i);
        this.label = contactLabel;
        this.top = textView.getPaddingTop();
        this.bottom = textView.getPaddingBottom();
        setTag(com.shilapi.xcertplay.SettingsContact.FOOTER);
        addView(textView, new android.widget.FrameLayout.LayoutParams(-1, -2));
        addView(contactLabel, new android.widget.FrameLayout.LayoutParams(-1, -1));
        show(com.shilapi.xcertplay.SettingsContact.INSTANCE.getCurrent());
    }

    public final android.widget.TextView getVersion() {
        return this.version;
    }

    public final void show(com.shilapi.xcertplay.ContactCard card) {
        int iMin;
        if (card == null) {
            iMin = 0;
        } else {
            android.content.Context context = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float fFpOpContactDp = com.shilapi.xcertplay.SettingsContactKt.fpOpContactDp(context, 8);
            float textSize = this.version.getTextSize();
            android.content.Context context2 = getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iMin = java.lang.Math.min(this.top, kotlin.math.MathKt.roundToInt(fFpOpContactDp + (kotlin.ranges.RangesKt.coerceAtLeast(textSize - com.shilapi.xcertplay.SettingsContactKt.fpOpContactDp(context2, 12), 0.0f) / 3.0f)));
        }
        android.widget.TextView textView = this.version;
        textView.setPadding(textView.getPaddingLeft(), this.top - iMin, this.version.getPaddingRight(), this.bottom + iMin);
        this.label.show(card);
    }
}
