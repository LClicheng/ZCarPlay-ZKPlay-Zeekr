package com.zcplay.ext.performance;

import android.app.Activity;
import android.widget.FrameLayout;
import kotlin.Metadata;

/* JADX INFO: compiled from: PerformanceDock.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0014J\b\u0010\t\u001a\u00020\u0003H\u0014¨\u0006\n"}, d2 = {"com/zcplay/ext/performance/PerformanceDock$view$1", "Landroid/widget/FrameLayout;", "onSizeChanged", "", "w", "", "h", "oldw", "oldh", "onDetachedFromWindow", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class PerformanceDock$view$1 extends FrameLayout {
    final /* synthetic */ PerformanceDock this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PerformanceDock$view$1(PerformanceDock performanceDock, Activity activity) {
        super(activity);
        this.this$0 = performanceDock;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (!(w == oldw && h == oldh) && w > 0 && h > 0) {
            this.this$0.viewportWidth = w;
            this.this$0.viewportHeight = h;
            final PerformanceDock performanceDock = this.this$0;
            post(new Runnable() { // from class: com.zcplay.ext.performance.PerformanceDock$view$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PerformanceDock$view$1.onSizeChanged$lambda$0(performanceDock);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSizeChanged$lambda$0(PerformanceDock performanceDock) {
        if (performanceDock.destroyed) {
            return;
        }
        performanceDock.fpCommitGrid();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.this$0.uiHandler.removeCallbacks(this.this$0.longPressDragRunnable);
        if (this.this$0.isDraggingButton) {
            this.this$0.isDraggingButton = false;
            this.this$0.button.setDragging(false);
            this.this$0.button.setScaleX(1.0f);
            this.this$0.button.setScaleY(1.0f);
        }
    }
}
