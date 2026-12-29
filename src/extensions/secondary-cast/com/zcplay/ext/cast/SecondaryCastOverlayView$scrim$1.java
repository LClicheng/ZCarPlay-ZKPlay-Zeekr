package com.zcplay.ext.cast;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SecondaryCastOverlayHandle.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014J(\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0014¨\u0006\f"}, d2 = {"com/zcplay/ext/cast/SecondaryCastOverlayView$scrim$1", "Landroid/widget/FrameLayout;", "onMeasure", "", "widthMeasureSpec", "", "heightMeasureSpec", "onSizeChanged", "w", "h", "oldw", "oldh", SecondaryCastExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SecondaryCastOverlayView$scrim$1 extends FrameLayout {
    final /* synthetic */ SecondaryCastOverlayView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SecondaryCastOverlayView$scrim$1(SecondaryCastOverlayView secondaryCastOverlayView, Activity activity) {
        super(activity);
        this.this$0 = secondaryCastOverlayView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int iCoerceAtLeast = RangesKt.coerceAtLeast((size - getPaddingLeft()) - getPaddingRight(), 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((size2 - getPaddingTop()) - getPaddingBottom(), 0);
        if (iCoerceAtLeast > 0 && iCoerceAtLeast2 > 0) {
            Pair<Integer, Integer> pairFpDeriveMirrorPanelDimPx = SecondaryCastOverlayHandleKt.fpDeriveMirrorPanelDimPx(iCoerceAtLeast, iCoerceAtLeast2, this.this$0.currentDensity());
            int iIntValue = ((Number) pairFpDeriveMirrorPanelDimPx.component1()).intValue();
            int iIntValue2 = ((Number) pairFpDeriveMirrorPanelDimPx.component2()).intValue();
            ViewGroup.LayoutParams layoutParams = this.this$0.panelCard.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null) {
                this.this$0.panelCard.setLayoutParams(new FrameLayout.LayoutParams(iIntValue, iIntValue2, 17));
            } else {
                layoutParams2.width = iIntValue;
                layoutParams2.height = iIntValue2;
                layoutParams2.gravity = 17;
            }
            this.this$0.measuredPanelWidthPx = iIntValue;
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (!(w == oldw && h == oldh) && w > 0 && h > 0) {
            final SecondaryCastOverlayView secondaryCastOverlayView = this.this$0;
            post(new Runnable() { // from class: com.zcplay.ext.cast.SecondaryCastOverlayView$scrim$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SecondaryCastOverlayView$scrim$1.onSizeChanged$lambda$0(secondaryCastOverlayView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSizeChanged$lambda$0(SecondaryCastOverlayView secondaryCastOverlayView) {
        if (secondaryCastOverlayView.destroyed || !secondaryCastOverlayView.expanded) {
            return;
        }
        secondaryCastOverlayView.fpReconcileResponsivePanelContent(true);
    }
}
