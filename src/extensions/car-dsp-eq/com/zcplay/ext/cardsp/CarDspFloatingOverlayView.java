package com.zcplay.ext.cardsp;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarDspFloatingView.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0000\u0018\u0000 ^2\u00020\u0001:\u0001^B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0002J(\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u000fH\u0014J\u001e\u00106\u001a\u0002002\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u000fJ&\u00106\u001a\u0002002\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u000fJ.\u00106\u001a\u0002002\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u000f2\u0006\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u000fJ.\u0010;\u001a\u0002002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014J\u0006\u0010=\u001a\u00020\u000fJ\u0006\u0010>\u001a\u00020\u000fJ\u0006\u0010?\u001a\u000200J\u0006\u0010@\u001a\u000200J\u0006\u0010A\u001a\u00020\u0014J\u0006\u0010B\u001a\u000200J\b\u0010C\u001a\u000200H\u0014J\b\u0010D\u001a\u00020\u0014H\u0002J\u001c\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0F2\u0006\u0010G\u001a\u00020\u000fH\u0002J\u0014\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0FH\u0002J\u0014\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140FH\u0002J\u0014\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140FH\u0002JD\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0F2\u0006\u0010G\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u000fH\u0002J\b\u0010Q\u001a\u00020\u0014H\u0002J\b\u0010R\u001a\u000200H\u0002J\b\u0010S\u001a\u000200H\u0002J\u0010\u0010T\u001a\u0002002\u0006\u0010U\u001a\u00020\u0014H\u0002J(\u0010V\u001a\u0002002\u0006\u0010O\u001a\u00020\u000f2\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u000f2\u0006\u0010X\u001a\u00020\u000fH\u0002J\b\u0010Y\u001a\u000200H\u0002J\b\u0010Z\u001a\u000200H\u0002J\b\u0010[\u001a\u000200H\u0002J\u0010\u0010\\\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspFloatingOverlayView;", "Landroid/widget/FrameLayout;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;)V", "prefs", "Lcom/zcplay/ext/cardsp/CarDspPrefs;", "uiHandler", "Landroid/os/Handler;", "currentDensity", "", "viewportWidth", "", "viewportHeight", "reservedTopPx", "dockEdgeGravity", "dockRightHandDrive", "", "dockStackOffsetPx", "dockEdgeInsetPx", "dockButtonSizePx", "hostAnchorProvided", "hostDockSlotProvided", "sessionVisible", "destroyed", "isDraggingButton", "downRawX", "downRawY", "lastRawX", "lastRawY", "dragStartRawX", "dragStartRawY", "dragStartLeftPx", "dragStartTopPx", "currentDragLeftPx", "currentDragTopPx", "movedBeforeLongPress", "longPressDragRunnable", "Ljava/lang/Runnable;", "activeToast", "Landroid/widget/Toast;", "button", "Lcom/zcplay/ext/cardsp/CarDspFloatingButtonView;", "configListener", "Lkotlin/Function0;", "", "onSizeChanged", "w", "h", "oldw", "oldh", "onHostDockAnchorChanged", "rightHandDrive", "stackOffsetPx", "edgeInsetPx", "buttonSizePx", "onHostLayoutChanged", "darkMode", "floatingButtonWidthPx", "floatingButtonHeightPx", "onHostResume", "onHostPause", "onBackPressed", "onHostDestroy", "onDetachedFromWindow", "isButtonAllowedNow", "resolvedButtonSizePx", "Lkotlin/Pair;", "edge", "liveOverlaySizePx", "resolveActiveDockAnchor", "resolveFallbackDockAnchor", "computeDefaultButtonTopLeft", "rhd", "liveW", "liveH", "btnW", "btnH", "occupiesDefaultDockSlot", "installButtonDragHandler", "enterButtonDragMode", "finishButtonDrag", "savePosition", "applyAbsoluteButtonPosition", "leftPx", "topPx", "syncPresetVisual", "applyVisibilityAndPosition", "cycleToNextPreset", "dp", "value", "Companion", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CarDspFloatingOverlayView extends FrameLayout {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long LONG_PRESS_DRAG_MS = 350;
    private Toast activeToast;
    private final Activity activity;
    private final CarDspFloatingButtonView button;
    private final Function0<Unit> configListener;
    private int currentDragLeftPx;
    private int currentDragTopPx;
    private boolean destroyed;
    private int dockButtonSizePx;
    private int dockEdgeGravity;
    private int dockEdgeInsetPx;
    private boolean dockRightHandDrive;
    private int dockStackOffsetPx;
    private float downRawX;
    private float downRawY;
    private int dragStartLeftPx;
    private float dragStartRawX;
    private float dragStartRawY;
    private int dragStartTopPx;
    private final PluginRuntimeHost host;
    private boolean hostAnchorProvided;
    private boolean hostDockSlotProvided;
    private boolean isDraggingButton;
    private float lastRawX;
    private float lastRawY;
    private final Runnable longPressDragRunnable;
    private boolean movedBeforeLongPress;
    private final CarDspPrefs prefs;
    private int reservedTopPx;
    private boolean sessionVisible;
    private final Handler uiHandler;
    private int viewportHeight;
    private int viewportWidth;

    public final boolean onBackPressed() {
        return false;
    }

    public final void onHostPause() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarDspFloatingOverlayView(Activity activity, PluginRuntimeHost pluginRuntimeHost) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        this.prefs = new CarDspPrefs(pluginRuntimeHost.pluginPreferences(CarDspExtensionPlugin.EXTENSION_ID));
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.reservedTopPx = dp(12);
        this.dockEdgeGravity = 3;
        this.dockStackOffsetPx = dp(129);
        this.sessionVisible = true;
        this.longPressDragRunnable = new Runnable() { // from class: com.zcplay.ext.cardsp.CarDspFloatingOverlayView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.enterButtonDragMode();
            }
        };
        CarDspFloatingButtonView carDspFloatingButtonView = new CarDspFloatingButtonView(activity);
        this.button = carDspFloatingButtonView;
        Function0<Unit> function0 = new Function0() { // from class: com.zcplay.ext.cardsp.CarDspFloatingOverlayView$$ExternalSyntheticLambda2
            public final Object invoke() {
                return CarDspFloatingOverlayView.configListener$lambda$2(this.f$0);
            }
        };
        this.configListener = function0;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        setFocusable(false);
        carDspFloatingButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cardsp.CarDspFloatingOverlayView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.fpCycleToUpcomingTune();
            }
        });
        installButtonDragHandler();
        Pair<Integer, Integer> pairPreferredSizePx = carDspFloatingButtonView.preferredSizePx();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((Number) pairPreferredSizePx.component1()).intValue(), ((Number) pairPreferredSizePx.component2()).intValue(), 51);
        layoutParams.leftMargin = dp(12);
        layoutParams.topMargin = this.reservedTopPx;
        Unit unit = Unit.INSTANCE;
        addView(carDspFloatingButtonView, layoutParams);
        CarDspLiveState.INSTANCE.fpAppendSpecSink(function0);
        fpReconcileTuneVisual();
        applyVisibilityAndPosition();
    }

    private final float currentDensity() {
        return RangesKt.coerceAtLeast(getResources().getDisplayMetrics().density, 0.75f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configListener$lambda$2(final CarDspFloatingOverlayView carDspFloatingOverlayView) {
        carDspFloatingOverlayView.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.cardsp.CarDspFloatingOverlayView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CarDspFloatingOverlayView.configListener$lambda$2$lambda$1(this.f$0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configListener$lambda$2$lambda$1(CarDspFloatingOverlayView carDspFloatingOverlayView) {
        if (carDspFloatingOverlayView.destroyed) {
            return;
        }
        carDspFloatingOverlayView.fpReconcileTuneVisual();
        carDspFloatingOverlayView.applyVisibilityAndPosition();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (!(w == oldw && h == oldh) && w > 0 && h > 0) {
            this.viewportWidth = w;
            this.viewportHeight = h;
            post(new Runnable() { // from class: com.zcplay.ext.cardsp.CarDspFloatingOverlayView$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    CarDspFloatingOverlayView.onSizeChanged$lambda$5(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSizeChanged$lambda$5(CarDspFloatingOverlayView carDspFloatingOverlayView) {
        if (carDspFloatingOverlayView.destroyed) {
            return;
        }
        carDspFloatingOverlayView.applyVisibilityAndPosition();
    }

    public final void onHostDockAnchorChanged(int dockEdgeGravity, boolean rightHandDrive, int stackOffsetPx) {
        onHostDockAnchorChanged(dockEdgeGravity, rightHandDrive, stackOffsetPx, 0, 0);
    }

    public final void onHostDockAnchorChanged(int dockEdgeGravity, boolean rightHandDrive, int stackOffsetPx, int edgeInsetPx) {
        onHostDockAnchorChanged(dockEdgeGravity, rightHandDrive, stackOffsetPx, edgeInsetPx, 0);
    }

    public final void onHostDockAnchorChanged(int dockEdgeGravity, boolean rightHandDrive, int stackOffsetPx, int edgeInsetPx, int buttonSizePx) {
        if (this.destroyed) {
            return;
        }
        boolean z = true;
        this.hostAnchorProvided = true;
        if (buttonSizePx <= 0 && dockEdgeGravity != 80) {
            z = false;
        }
        this.hostDockSlotProvided = z;
        this.dockEdgeGravity = dockEdgeGravity;
        this.dockRightHandDrive = rightHandDrive;
        this.dockStackOffsetPx = stackOffsetPx;
        this.dockEdgeInsetPx = edgeInsetPx;
        this.dockButtonSizePx = buttonSizePx;
        applyVisibilityAndPosition();
    }

    public final void onHostLayoutChanged(int viewportWidth, int viewportHeight, int reservedTopPx, boolean darkMode, boolean sessionVisible) {
        if (this.destroyed) {
            return;
        }
        if (viewportWidth > 0) {
            this.viewportWidth = viewportWidth;
        }
        if (viewportHeight > 0) {
            this.viewportHeight = viewportHeight;
        }
        this.reservedTopPx = reservedTopPx;
        this.sessionVisible = sessionVisible;
        fpReconcileTuneVisual();
        applyVisibilityAndPosition();
    }

    public final int floatingButtonWidthPx() {
        if (occupiesDefaultDockSlot()) {
            return ((Number) resolvedButtonSizePx(this.dockEdgeGravity).getFirst()).intValue();
        }
        return 0;
    }

    public final int floatingButtonHeightPx() {
        if (occupiesDefaultDockSlot()) {
            return ((Number) resolvedButtonSizePx(this.dockEdgeGravity).getSecond()).intValue();
        }
        return 0;
    }

    public final void onHostResume() {
        if (this.destroyed) {
            return;
        }
        fpReconcileTuneVisual();
        applyVisibilityAndPosition();
    }

    public final void onHostDestroy() {
        Unit unit;
        this.destroyed = true;
        this.isDraggingButton = false;
        CarDspLiveState.INSTANCE.fpDropSpecSink(this.configListener);
        try {
            Result.Companion companion = Result.Companion;
            CarDspFloatingOverlayView carDspFloatingOverlayView = this;
            Toast toast = this.activeToast;
            if (toast != null) {
                toast.cancel();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.activeToast = null;
        this.uiHandler.removeCallbacksAndMessages(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.uiHandler.removeCallbacks(this.longPressDragRunnable);
        this.isDraggingButton = false;
        this.button.setDragging(false);
        if (this.destroyed) {
            CarDspLiveState.INSTANCE.fpDropSpecSink(this.configListener);
            this.uiHandler.removeCallbacksAndMessages(null);
        }
    }

    private final boolean isButtonAllowedNow() {
        if (!this.destroyed && this.sessionVisible) {
            CarDspConfig config = CarDspLiveState.INSTANCE.getConfig();
            if (config.getEnabled() && config.fpFetchFloatCtrlEnabled()) {
                return true;
            }
        }
        return false;
    }

    private final Pair<Integer, Integer> resolvedButtonSizePx(int edge) {
        int i = this.dockButtonSizePx;
        if (i > 0) {
            return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(this.dockButtonSizePx));
        }
        if (edge != 80) {
            int iDp = dp(70);
            return TuplesKt.to(Integer.valueOf(iDp), Integer.valueOf(iDp));
        }
        return this.button.preferredSizePx();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e A[PHI: r1
      0x001e: PHI (r1v10 java.lang.Integer) = (r1v2 java.lang.Integer), (r1v5 java.lang.Integer) binds: [B:6:0x001c, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    private final Pair<Integer, Integer> liveOverlaySizePx() {
        int iIntValue;
        int iIntValue2;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        Integer numValueOf = Integer.valueOf(getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            numValueOf = Integer.valueOf(this.viewportWidth);
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = displayMetrics.widthPixels;
            }
        }
        Integer numValueOf2 = Integer.valueOf(getHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        } else {
            Integer numValueOf3 = Integer.valueOf(this.viewportHeight);
            Integer num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
            iIntValue2 = num != null ? num.intValue() : displayMetrics.heightPixels;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }

    private final Pair<Integer, Boolean> resolveActiveDockAnchor() {
        if (this.hostAnchorProvided) {
            return TuplesKt.to(Integer.valueOf(this.dockEdgeGravity), Boolean.valueOf(this.dockRightHandDrive));
        }
        return resolveFallbackDockAnchor();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    private final Pair<Integer, Boolean> resolveFallbackDockAnchor() {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            CarDspFloatingOverlayView carDspFloatingOverlayView = this;
            obj = Result.constructor-impl(Boolean.valueOf(this.activity.getSharedPreferences("xcertplay_airplay", 0).getBoolean("right_hand_drive", false)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        try {
            Result.Companion companion3 = Result.Companion;
            CarDspFloatingOverlayView carDspFloatingOverlayView2 = this;
            obj2 = Result.constructor-impl(this.activity.getSharedPreferences("diplay_carplay_dock", 0).getString("dock", null));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        if (Result.isFailure-impl(obj2)) {
            obj2 = null;
        }
        String str = (String) obj2;
        int i = 80;
        if (!Intrinsics.areEqual(str, "BOTTOM")) {
            if (!Intrinsics.areEqual(str, "DRIVER_SIDE")) {
                Integer numValueOf = Integer.valueOf(getWidth());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : this.viewportWidth;
                Integer numValueOf2 = Integer.valueOf(getHeight());
                Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
                int iIntValue2 = num != null ? num.intValue() : this.viewportHeight;
                if (iIntValue <= 0 || iIntValue2 <= iIntValue) {
                    if (zBooleanValue) {
                        i = 5;
                    } else {
                        i = 3;
                    }
                }
            } else if (zBooleanValue) {
                i = 5;
            } else {
                i = 3;
            }
        }
        return TuplesKt.to(Integer.valueOf(i), bool);
    }

    private final Pair<Integer, Integer> computeDefaultButtonTopLeft(int edge, boolean rhd, int liveW, int liveH, int btnW, int btnH) {
        int iDp;
        int iDp2;
        Integer numValueOf;
        int iDp3 = dp(4);
        if (this.hostDockSlotProvided) {
            iDp = this.dockStackOffsetPx;
        } else if (edge == 80) {
            iDp = this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx;
        } else {
            iDp = (this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx) + dp(117);
        }
        if (!this.hostDockSlotProvided || (iDp2 = this.dockEdgeInsetPx) <= 0) {
            if (edge == 80) {
                iDp2 = dp(98);
            } else {
                iDp2 = dp(16);
            }
        }
        if (edge == 5) {
            Integer numValueOf2 = Integer.valueOf(liveH - btnH);
            numValueOf2.intValue();
            if (liveH <= 0) {
                numValueOf2 = null;
            }
            Integer numValueOf3 = numValueOf2 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf2.intValue(), 0)) : null;
            if (numValueOf3 != null) {
                iDp = RangesKt.coerceIn(iDp, 0, numValueOf3.intValue());
            }
            int i = liveW - btnW;
            Integer numValueOf4 = Integer.valueOf(i - iDp3);
            numValueOf4.intValue();
            if (liveW <= 0) {
                numValueOf4 = null;
            }
            numValueOf = numValueOf4 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf4.intValue(), iDp3)) : null;
            if (numValueOf != null) {
                iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf.intValue());
            }
            return TuplesKt.to(Integer.valueOf(liveW > 0 ? RangesKt.coerceAtLeast(i - iDp2, 0) : 0), Integer.valueOf(iDp));
        }
        if (edge == 80) {
            int i2 = liveW - btnW;
            Integer numValueOf5 = Integer.valueOf(i2);
            numValueOf5.intValue();
            if (liveW <= 0) {
                numValueOf5 = null;
            }
            Integer numValueOf6 = numValueOf5 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf5.intValue(), 0)) : null;
            if (numValueOf6 != null) {
                iDp = RangesKt.coerceIn(iDp, 0, numValueOf6.intValue());
            }
            int i3 = liveH - btnH;
            Integer numValueOf7 = Integer.valueOf(i3 - iDp3);
            numValueOf7.intValue();
            if (liveH <= 0) {
                numValueOf7 = null;
            }
            numValueOf = numValueOf7 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf7.intValue(), iDp3)) : null;
            if (numValueOf != null) {
                iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf.intValue());
            }
            if (rhd && liveW > 0) {
                iDp = RangesKt.coerceAtLeast(i2 - iDp, 0);
            }
            return TuplesKt.to(Integer.valueOf(iDp), Integer.valueOf(liveH > 0 ? RangesKt.coerceAtLeast(i3 - iDp2, 0) : 0));
        }
        Integer numValueOf8 = Integer.valueOf(liveH - btnH);
        numValueOf8.intValue();
        if (liveH <= 0) {
            numValueOf8 = null;
        }
        Integer numValueOf9 = numValueOf8 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf8.intValue(), 0)) : null;
        if (numValueOf9 != null) {
            iDp = RangesKt.coerceIn(iDp, 0, numValueOf9.intValue());
        }
        Integer numValueOf10 = Integer.valueOf((liveW - btnW) - iDp3);
        numValueOf10.intValue();
        if (liveW <= 0) {
            numValueOf10 = null;
        }
        numValueOf = numValueOf10 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf10.intValue(), iDp3)) : null;
        if (numValueOf != null) {
            iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf.intValue());
        }
        return TuplesKt.to(Integer.valueOf(iDp2), Integer.valueOf(iDp));
    }

    private final boolean occupiesDefaultDockSlot() {
        if (!isButtonAllowedNow()) {
            return false;
        }
        RememberedDspButtonPosition rememberedDspButtonPositionFpPullFloatPos = this.prefs.fpPullFloatPos();
        if (rememberedDspButtonPositionFpPullFloatPos == null) {
            return true;
        }
        Pair<Integer, Boolean> pairResolveActiveDockAnchor = resolveActiveDockAnchor();
        int iIntValue = ((Number) pairResolveActiveDockAnchor.component1()).intValue();
        boolean zBooleanValue = ((Boolean) pairResolveActiveDockAnchor.component2()).booleanValue();
        Pair<Integer, Integer> pairResolvedButtonSizePx = resolvedButtonSizePx(iIntValue);
        int iIntValue2 = ((Number) pairResolvedButtonSizePx.component1()).intValue();
        int iIntValue3 = ((Number) pairResolvedButtonSizePx.component2()).intValue();
        Integer numValueOf = Integer.valueOf(getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue4 = numValueOf != null ? numValueOf.intValue() : this.viewportWidth;
        Integer numValueOf2 = Integer.valueOf(getHeight());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue5 = num != null ? num.intValue() : this.viewportHeight;
        if (iIntValue4 <= 0 || iIntValue5 <= 0) {
            return false;
        }
        Pair<Integer, Integer> pairFpLocateRememberedDspPos = CarDspPrefsKt.fpLocateRememberedDspPos(rememberedDspButtonPositionFpPullFloatPos, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
        int iIntValue6 = ((Number) pairFpLocateRememberedDspPos.component1()).intValue();
        int iIntValue7 = ((Number) pairFpLocateRememberedDspPos.component2()).intValue();
        Pair<Integer, Integer> pairComputeDefaultButtonTopLeft = computeDefaultButtonTopLeft(iIntValue, zBooleanValue, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
        return CarDspPrefsKt.fpOpDspRectOverlaps(iIntValue6, iIntValue7, iIntValue2, iIntValue3, ((Number) pairComputeDefaultButtonTopLeft.component1()).intValue(), ((Number) pairComputeDefaultButtonTopLeft.component2()).intValue(), iIntValue2, iIntValue3, dp(8));
    }

    private final void installButtonDragHandler() {
        this.button.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.cardsp.CarDspFloatingOverlayView$$ExternalSyntheticLambda5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CarDspFloatingOverlayView.installButtonDragHandler$lambda$26(this.f$0, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installButtonDragHandler$lambda$26(CarDspFloatingOverlayView carDspFloatingOverlayView, View view, MotionEvent motionEvent) {
        int iDp;
        Integer num;
        int iDp2;
        if (carDspFloatingOverlayView.destroyed) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            carDspFloatingOverlayView.downRawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            carDspFloatingOverlayView.downRawY = rawY;
            carDspFloatingOverlayView.lastRawX = carDspFloatingOverlayView.downRawX;
            carDspFloatingOverlayView.lastRawY = rawY;
            carDspFloatingOverlayView.movedBeforeLongPress = false;
            carDspFloatingOverlayView.isDraggingButton = false;
            view.setPressed(true);
            carDspFloatingOverlayView.uiHandler.removeCallbacks(carDspFloatingOverlayView.longPressDragRunnable);
            carDspFloatingOverlayView.uiHandler.postDelayed(carDspFloatingOverlayView.longPressDragRunnable, 350L);
            return true;
        }
        if (actionMasked == 1) {
            carDspFloatingOverlayView.uiHandler.removeCallbacks(carDspFloatingOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (carDspFloatingOverlayView.isDraggingButton) {
                carDspFloatingOverlayView.finishButtonDrag(true);
            } else if (!carDspFloatingOverlayView.movedBeforeLongPress) {
                view.performClick();
            }
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return false;
            }
            carDspFloatingOverlayView.uiHandler.removeCallbacks(carDspFloatingOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (carDspFloatingOverlayView.isDraggingButton) {
                carDspFloatingOverlayView.finishButtonDrag(false);
            }
            return true;
        }
        carDspFloatingOverlayView.lastRawX = motionEvent.getRawX();
        carDspFloatingOverlayView.lastRawY = motionEvent.getRawY();
        if (!carDspFloatingOverlayView.isDraggingButton) {
            Integer numValueOf = Integer.valueOf(view.getWidth());
            num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (((float) Math.hypot(carDspFloatingOverlayView.lastRawX - carDspFloatingOverlayView.downRawX, carDspFloatingOverlayView.lastRawY - carDspFloatingOverlayView.downRawY)) > Math.max(ViewConfiguration.get(carDspFloatingOverlayView.activity).getScaledTouchSlop(), Math.max((num != null ? num.intValue() : carDspFloatingOverlayView.dp(70)) * 0.14f, 18.0f))) {
                carDspFloatingOverlayView.movedBeforeLongPress = true;
                carDspFloatingOverlayView.uiHandler.removeCallbacks(carDspFloatingOverlayView.longPressDragRunnable);
                view.setPressed(false);
            }
            return true;
        }
        int iRoundToInt = MathKt.roundToInt(carDspFloatingOverlayView.lastRawX - carDspFloatingOverlayView.dragStartRawX);
        int iRoundToInt2 = MathKt.roundToInt(carDspFloatingOverlayView.lastRawY - carDspFloatingOverlayView.dragStartRawY);
        Pair<Integer, Integer> pairLiveOverlaySizePx = carDspFloatingOverlayView.liveOverlaySizePx();
        int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
        Integer numValueOf2 = Integer.valueOf(view.getWidth());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            iDp = numValueOf2.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            iDp = layoutParams != null ? layoutParams.width : carDspFloatingOverlayView.dp(70);
        }
        Integer numValueOf3 = Integer.valueOf(view.getHeight());
        num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
        if (num != null) {
            iDp2 = num.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            iDp2 = layoutParams2 != null ? layoutParams2.height : carDspFloatingOverlayView.dp(70);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - iDp, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2 - iDp2, 0);
        int iCoerceIn = RangesKt.coerceIn(carDspFloatingOverlayView.dragStartLeftPx + iRoundToInt, 0, iCoerceAtLeast);
        int iCoerceIn2 = RangesKt.coerceIn(carDspFloatingOverlayView.dragStartTopPx + iRoundToInt2, 0, iCoerceAtLeast2);
        carDspFloatingOverlayView.currentDragLeftPx = iCoerceIn;
        carDspFloatingOverlayView.currentDragTopPx = iCoerceIn2;
        carDspFloatingOverlayView.applyAbsoluteButtonPosition(iDp, iDp2, iCoerceIn, iCoerceIn2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enterButtonDragMode() {
        int iDp;
        int iDp2;
        if (this.destroyed || this.movedBeforeLongPress || this.button.getVisibility() != 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        Integer numValueOf = Integer.valueOf(this.button.getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iDp = numValueOf.intValue();
        } else {
            iDp = layoutParams2 != null ? layoutParams2.width : dp(70);
        }
        Integer numValueOf2 = Integer.valueOf(this.button.getHeight());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        if (num != null) {
            iDp2 = num.intValue();
        } else {
            iDp2 = layoutParams2 != null ? layoutParams2.height : dp(70);
        }
        int left = this.button.getLeft();
        int top = this.button.getTop();
        this.isDraggingButton = true;
        this.dragStartRawX = this.lastRawX;
        this.dragStartRawY = this.lastRawY;
        this.dragStartLeftPx = left;
        this.dragStartTopPx = top;
        this.currentDragLeftPx = left;
        this.currentDragTopPx = top;
        applyAbsoluteButtonPosition(iDp, iDp2, left, top);
        ViewParent parent = this.button.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        bringToFront();
        this.button.setDragging(true);
        this.button.animate().scaleX(1.12f).scaleY(1.12f).setDuration(110L).start();
        try {
            Result.Companion companion = Result.Companion;
            CarDspFloatingOverlayView carDspFloatingOverlayView = this;
            Result.constructor-impl(Boolean.valueOf(this.button.performHapticFeedback(0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void finishButtonDrag(boolean savePosition) {
        int iDp;
        int iDp2;
        this.isDraggingButton = false;
        this.button.setDragging(false);
        this.button.animate().scaleX(1.0f).scaleY(1.0f).setDuration(110L).start();
        ViewParent parent = this.button.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        if (savePosition) {
            Pair<Integer, Integer> pairLiveOverlaySizePx = liveOverlaySizePx();
            int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
            int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
            Integer numValueOf = Integer.valueOf(this.button.getWidth());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iDp = numValueOf.intValue();
            } else {
                ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
                iDp = layoutParams != null ? layoutParams.width : dp(70);
            }
            int i = iDp;
            Integer numValueOf2 = Integer.valueOf(this.button.getHeight());
            Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
            if (num != null) {
                iDp2 = num.intValue();
            } else {
                ViewGroup.LayoutParams layoutParams2 = this.button.getLayoutParams();
                iDp2 = layoutParams2 != null ? layoutParams2.height : dp(70);
            }
            int i2 = iDp2;
            int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - i, 0);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2 - i2, 0);
            int iCoerceIn = RangesKt.coerceIn(this.currentDragLeftPx, 0, iCoerceAtLeast);
            int iCoerceIn2 = RangesKt.coerceIn(this.currentDragTopPx, 0, iCoerceAtLeast2);
            applyAbsoluteButtonPosition(i, i2, iCoerceIn, iCoerceIn2);
            this.prefs.fpStoreFloatPos(iCoerceIn, iCoerceIn2, iIntValue, iIntValue2, i, i2);
            this.host.notifySettingsChanged();
            return;
        }
        applyVisibilityAndPosition();
    }

    private final void applyAbsoluteButtonPosition(int btnW, int btnH, int leftPx, int topPx) {
        ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == btnW && layoutParams2.height == btnH && layoutParams2.gravity == 51 && layoutParams2.leftMargin == leftPx && layoutParams2.topMargin == topPx && layoutParams2.rightMargin == 0 && layoutParams2.bottomMargin == 0) {
            return;
        }
        CarDspFloatingButtonView carDspFloatingButtonView = this.button;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(btnW, btnH, 51);
        layoutParams3.leftMargin = leftPx;
        layoutParams3.topMargin = topPx;
        layoutParams3.rightMargin = 0;
        layoutParams3.bottomMargin = 0;
        carDspFloatingButtonView.setLayoutParams(layoutParams3);
    }

    private final void fpReconcileTuneVisual() {
        this.button.setPreset(CarDspLiveState.INSTANCE.getConfig().getPreset());
    }

    private final void applyVisibilityAndPosition() {
        int iDp;
        int iDp2;
        int i;
        int i2;
        int i3;
        if (!isButtonAllowedNow()) {
            if (this.isDraggingButton) {
                this.isDraggingButton = false;
                this.button.setDragging(false);
                this.button.setScaleX(1.0f);
                this.button.setScaleY(1.0f);
            }
            this.uiHandler.removeCallbacks(this.longPressDragRunnable);
            this.button.setVisibility(8);
            return;
        }
        if (this.isDraggingButton) {
            return;
        }
        Pair<Integer, Boolean> pairResolveActiveDockAnchor = resolveActiveDockAnchor();
        int iIntValue = ((Number) pairResolveActiveDockAnchor.component1()).intValue();
        boolean zBooleanValue = ((Boolean) pairResolveActiveDockAnchor.component2()).booleanValue();
        Pair<Integer, Integer> pairResolvedButtonSizePx = resolvedButtonSizePx(iIntValue);
        int iIntValue2 = ((Number) pairResolvedButtonSizePx.component1()).intValue();
        int iIntValue3 = ((Number) pairResolvedButtonSizePx.component2()).intValue();
        Integer numValueOf = Integer.valueOf(getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue4 = numValueOf != null ? numValueOf.intValue() : this.viewportWidth;
        Integer numValueOf2 = Integer.valueOf(getHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iIntValue5 = numValueOf2 != null ? numValueOf2.intValue() : this.viewportHeight;
        RememberedDspButtonPosition rememberedDspButtonPositionFpPullFloatPos = this.prefs.fpPullFloatPos();
        if (rememberedDspButtonPositionFpPullFloatPos != null) {
            Pair<Integer, Integer> pairFpLocateRememberedDspPos = CarDspPrefsKt.fpLocateRememberedDspPos(rememberedDspButtonPositionFpPullFloatPos, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
            applyAbsoluteButtonPosition(iIntValue2, iIntValue3, ((Number) pairFpLocateRememberedDspPos.component1()).intValue(), ((Number) pairFpLocateRememberedDspPos.component2()).intValue());
        } else {
            int iDp3 = dp(4);
            if (this.hostDockSlotProvided) {
                iDp = this.dockStackOffsetPx;
            } else if (iIntValue == 80) {
                iDp = this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx;
            } else {
                iDp = (this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx) + dp(117);
            }
            if (!this.hostDockSlotProvided || (iDp2 = this.dockEdgeInsetPx) <= 0) {
                if (iIntValue == 80) {
                    iDp2 = dp(98);
                } else {
                    iDp2 = dp(16);
                }
            }
            if (iIntValue == 5) {
                Integer numValueOf3 = Integer.valueOf(iIntValue5 - iIntValue3);
                numValueOf3.intValue();
                if (iIntValue5 <= 0) {
                    numValueOf3 = null;
                }
                Integer numValueOf4 = numValueOf3 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf3.intValue(), 0)) : null;
                if (numValueOf4 != null) {
                    iDp = RangesKt.coerceIn(iDp, 0, numValueOf4.intValue());
                }
                Integer numValueOf5 = Integer.valueOf((iIntValue4 - iIntValue2) - iDp3);
                numValueOf5.intValue();
                if (iIntValue4 <= 0) {
                    numValueOf5 = null;
                }
                Integer numValueOf6 = numValueOf5 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf5.intValue(), iDp3)) : null;
                if (numValueOf6 != null) {
                    iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf6.intValue());
                }
                i = 53;
                i2 = 0;
                i3 = 0;
            } else if (iIntValue == 80) {
                Integer numValueOf7 = Integer.valueOf(iIntValue4 - iIntValue2);
                numValueOf7.intValue();
                if (iIntValue4 <= 0) {
                    numValueOf7 = null;
                }
                Integer numValueOf8 = numValueOf7 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf7.intValue(), 0)) : null;
                if (numValueOf8 != null) {
                    iDp = RangesKt.coerceIn(iDp, 0, numValueOf8.intValue());
                }
                Integer numValueOf9 = Integer.valueOf((iIntValue5 - iIntValue3) - iDp3);
                numValueOf9.intValue();
                if (iIntValue5 <= 0) {
                    numValueOf9 = null;
                }
                Integer numValueOf10 = numValueOf9 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf9.intValue(), iDp3)) : null;
                if (numValueOf10 != null) {
                    iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf10.intValue());
                }
                if (zBooleanValue) {
                    i = 85;
                    i2 = 0;
                    i3 = iDp2;
                    iDp2 = iDp;
                    iDp = 0;
                } else {
                    i = 83;
                    i2 = iDp;
                    i3 = iDp2;
                    iDp = 0;
                    iDp2 = 0;
                }
            } else {
                Integer numValueOf11 = Integer.valueOf(iIntValue5 - iIntValue3);
                numValueOf11.intValue();
                if (iIntValue5 <= 0) {
                    numValueOf11 = null;
                }
                Integer numValueOf12 = numValueOf11 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf11.intValue(), 0)) : null;
                if (numValueOf12 != null) {
                    iDp = RangesKt.coerceIn(iDp, 0, numValueOf12.intValue());
                }
                Integer numValueOf13 = Integer.valueOf((iIntValue4 - iIntValue2) - iDp3);
                numValueOf13.intValue();
                if (iIntValue4 <= 0) {
                    numValueOf13 = null;
                }
                Integer numValueOf14 = numValueOf13 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf13.intValue(), iDp3)) : null;
                if (numValueOf14 != null) {
                    iDp2 = RangesKt.coerceIn(iDp2, iDp3, numValueOf14.intValue());
                }
                i = 51;
                i3 = 0;
                i2 = iDp2;
                iDp2 = 0;
            }
            ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null || layoutParams2.width != iIntValue2 || layoutParams2.height != iIntValue3 || layoutParams2.gravity != i || layoutParams2.leftMargin != i2 || layoutParams2.topMargin != iDp || layoutParams2.rightMargin != iDp2 || layoutParams2.bottomMargin != i3) {
                CarDspFloatingButtonView carDspFloatingButtonView = this.button;
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iIntValue2, iIntValue3, i);
                layoutParams3.leftMargin = i2;
                layoutParams3.topMargin = iDp;
                layoutParams3.rightMargin = iDp2;
                layoutParams3.bottomMargin = i3;
                carDspFloatingButtonView.setLayoutParams(layoutParams3);
            }
        }
        this.button.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpCycleToUpcomingTune() {
        StringBuilder sb;
        if (this.destroyed) {
            return;
        }
        CarDspPreset carDspPresetFpUpcomingCycledDspTune = CarDspFloatingViewKt.fpUpcomingCycledDspTune(this.prefs.fpPullSpec().getPreset(), this.prefs.fpHoldsSavedCustomProfile());
        CarDspLiveState.INSTANCE.fpAssignBypassPreview(false);
        CarDspConfig carDspConfigFpCommitTune = this.prefs.fpCommitTune(carDspPresetFpUpcomingCycledDspTune);
        this.button.setPreset(carDspConfigFpCommitTune.getPreset());
        this.button.animate().cancel();
        this.button.setScaleX(0.91f);
        this.button.setScaleY(0.91f);
        this.button.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
        try {
            Result.Companion companion = Result.Companion;
            CarDspFloatingOverlayView carDspFloatingOverlayView = this;
            Result.constructor-impl(Boolean.valueOf(this.button.performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.Companion;
            CarDspFloatingOverlayView carDspFloatingOverlayView2 = this;
            Toast toast = this.activeToast;
            if (toast != null) {
                toast.cancel();
            }
            if (CarDspFloatingViewKt.fpFloatCtrlChinese(this.activity)) {
                String titleZh = carDspConfigFpCommitTune.getPreset().getTitleZh();
                sb = new StringBuilder("声学模式：");
                sb.append(titleZh);
            } else {
                String titleEn = carDspConfigFpCommitTune.getPreset().getTitleEn();
                sb = new StringBuilder("Acoustic: ");
                sb.append(titleEn);
            }
            Toast toastMakeText = Toast.makeText(this.activity, sb.toString(), 0);
            toastMakeText.show();
            this.activeToast = toastMakeText;
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th2));
        }
        this.host.notifySettingsChanged();
    }

    private final int dp(int value) {
        return MathKt.roundToInt(value * currentDensity());
    }

    /* JADX INFO: compiled from: CarDspFloatingView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zcplay/ext/cardsp/CarDspFloatingOverlayView$Companion;", "", "<init>", "()V", "LONG_PRESS_DRAG_MS", "", CarDspExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
