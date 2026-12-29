package com.shilapi.xcertplay.hotspot;

/* JADX INFO: compiled from: HotspotAutoFillPanel.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\bH\u0000¨\u0006\t"}, d2 = {"fitLabel", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "Landroid/widget/TextView;", "available", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "preferred", com.shilapi.xcertplay.media.HotUpdateExtensions.ID_AUTO, "fitHotspotEntry", "Landroid/widget/Button;", "common"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class HotspotAutoFillPanelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void fpFitCaption(android.widget.TextView textView, int i, float f) {
        float fMeasureText = textView.getPaint().measureText(textView.getText().toString());
        if (fMeasureText <= 0.0f || i <= 0) {
            return;
        }
        float fMin = java.lang.Math.min(f, (textView.getTextSize() * i) / fMeasureText);
        if (java.lang.Math.abs(fMin - textView.getTextSize()) > 0.1f) {
            textView.setTextSize(0, fMin);
        }
    }

    public static final android.widget.Button fpFitApEntry(final android.widget.Button button) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(button, "<this>");
        final float textSize = button.getTextSize();
        button.setSingleLine();
        button.setHorizontallyScrolling(false);
        button.addOnLayoutChangeListener(new android.view.View.OnLayoutChangeListener() { // from class: com.shilapi.xcertplay.hotspot.HotspotAutoFillPanelKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(android.view.View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                com.shilapi.xcertplay.hotspot.HotspotAutoFillPanelKt.fitHotspotEntry$lambda$1$lambda$0(button, textSize, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        return button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fitHotspotEntry$lambda$1$lambda$0(android.widget.Button button, float f, android.view.View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fpFitCaption(button, (button.getWidth() - button.getCompoundPaddingLeft()) - button.getCompoundPaddingRight(), f);
    }
}
