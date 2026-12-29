package com.zcplay.ext.blindspot;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlindSpotHudProjectionLayout.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\tJ\u0016\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0011J\u0018\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0014J0\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\"H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\u0014¨\u0006*"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotHudProjectionLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "stage", "Landroid/view/View;", "plane", "Lcom/zcplay/ext/blindspot/BlindSpotHudPlane;", "preview", "Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "onBoundsChanged", "Lkotlin/Function1;", "", "<init>", "(Landroid/content/Context;Landroid/view/View;Lcom/zcplay/ext/blindspot/BlindSpotHudPlane;Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;Lkotlin/jvm/functions/Function1;)V", "image", "onLeft", "", "leftFrame", "getLeftFrame", "()Lcom/zcplay/ext/blindspot/BlindSpotViewportRect;", "leftFrame$delegate", "Lkotlin/Lazy;", "rightFrame", "getRightFrame", "rightFrame$delegate", "previewFrame", "rect", "updatePlacement", "side", "Lcom/zcplay/ext/blindspot/BlindSpotSide;", "followTurn", "onMeasure", "widthMeasureSpec", "", "heightMeasureSpec", "onLayout", "changed", "left", "top", "right", "bottom", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotHudProjectionLayout extends FrameLayout {
    private BlindSpotViewportRect image;

    /* JADX INFO: renamed from: leftFrame$delegate, reason: from kotlin metadata */
    private final Lazy leftFrame;
    private final Function1<BlindSpotViewportRect, Unit> onBoundsChanged;
    private boolean onLeft;
    private final BlindSpotHudPlane plane;
    private BlindSpotViewportRect preview;

    /* JADX INFO: renamed from: rightFrame$delegate, reason: from kotlin metadata */
    private final Lazy rightFrame;
    private final View stage;

    public /* synthetic */ BlindSpotHudProjectionLayout(Context context, View view, BlindSpotHudPlane blindSpotHudPlane, BlindSpotViewportRect blindSpotViewportRect, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, view, blindSpotHudPlane, (i & 8) != 0 ? null : blindSpotViewportRect, function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BlindSpotHudProjectionLayout(final Context context, View view, BlindSpotHudPlane blindSpotHudPlane, BlindSpotViewportRect blindSpotViewportRect, Function1<? super BlindSpotViewportRect, Unit> function1) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "stage");
        Intrinsics.checkNotNullParameter(blindSpotHudPlane, "plane");
        Intrinsics.checkNotNullParameter(function1, "onBoundsChanged");
        this.stage = view;
        this.plane = blindSpotHudPlane;
        this.preview = blindSpotViewportRect;
        this.onBoundsChanged = function1;
        this.leftFrame = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotHudProjectionLayout$$ExternalSyntheticLambda0
            public final Object invoke() {
                return BlindSpotHudProjectionLayout.leftFrame_delegate$lambda$0(context, this);
            }
        });
        this.rightFrame = LazyKt.lazy(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotHudProjectionLayout$$ExternalSyntheticLambda1
            public final Object invoke() {
                return BlindSpotHudProjectionLayout.rightFrame_delegate$lambda$1(context, this);
            }
        });
        addView(view);
    }

    private final BlindSpotViewportRect fpFetchLhSlice() {
        return (BlindSpotViewportRect) this.leftFrame.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BlindSpotViewportRect leftFrame_delegate$lambda$0(Context context, BlindSpotHudProjectionLayout blindSpotHudProjectionLayout) {
        return BlindSpotPrefs.INSTANCE.fpPullHudSlice(context, blindSpotHudProjectionLayout.plane, true);
    }

    private final BlindSpotViewportRect fpFetchRhSlice() {
        return (BlindSpotViewportRect) this.rightFrame.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BlindSpotViewportRect rightFrame_delegate$lambda$1(Context context, BlindSpotHudProjectionLayout blindSpotHudProjectionLayout) {
        return BlindSpotPrefs.INSTANCE.fpPullHudSlice(context, blindSpotHudProjectionLayout.plane, false);
    }

    public final void fpPreviewSlice(BlindSpotViewportRect blindSpotViewportRect) {
        Intrinsics.checkNotNullParameter(blindSpotViewportRect, "rect");
        if (Intrinsics.areEqual(this.preview, blindSpotViewportRect)) {
            return;
        }
        this.preview = blindSpotViewportRect;
        requestLayout();
    }

    public final void fpPatchPlacement(BlindSpotSide blindSpotSide, boolean z) {
        Intrinsics.checkNotNullParameter(blindSpotSide, "side");
        boolean z2 = z && blindSpotSide == BlindSpotSide.LEFT;
        if (this.onLeft == z2) {
            return;
        }
        this.onLeft = z2;
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        setMeasuredDimension(size, size2);
        BlindSpotHudPlane blindSpotHudPlane = this.plane;
        BlindSpotViewportRect blindSpotViewportRectFpFetchLhSlice = this.preview;
        if (blindSpotViewportRectFpFetchLhSlice == null) {
            blindSpotViewportRectFpFetchLhSlice = this.onLeft ? fpFetchLhSlice() : fpFetchRhSlice();
        }
        BlindSpotViewportRect blindSpotViewportRectProject = blindSpotHudPlane.project(blindSpotViewportRectFpFetchLhSlice, size, size2);
        this.stage.measure(View.MeasureSpec.makeMeasureSpec(blindSpotViewportRectProject.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(blindSpotViewportRectProject.getHeight(), 1073741824));
        if (Intrinsics.areEqual(this.image, blindSpotViewportRectProject)) {
            return;
        }
        this.image = blindSpotViewportRectProject;
        this.onBoundsChanged.invoke(blindSpotViewportRectProject);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        BlindSpotViewportRect blindSpotViewportRect = this.image;
        if (blindSpotViewportRect == null) {
            return;
        }
        this.stage.layout(blindSpotViewportRect.getLeft(), blindSpotViewportRect.getTop(), blindSpotViewportRect.getRight(), blindSpotViewportRect.getBottom());
    }
}
