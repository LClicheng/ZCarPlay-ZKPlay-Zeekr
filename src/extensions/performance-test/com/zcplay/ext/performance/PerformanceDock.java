package com.zcplay.ext.performance;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.zcplay.plugin.sdk.CarPlayOverlayHandle;
import com.zcplay.plugin.sdk.PluginRegistry;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PerformanceDock.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000 b2\u00020\u0001:\u0002abB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0002J\u0010\u0010A\u001a\u00020\u00172\u0006\u0010B\u001a\u00020\u0017H\u0002J\u0014\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170DH\u0002J\b\u0010E\u001a\u00020\u0005H\u0002J<\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170D2\u0006\u0010B\u001a\u00020\u00172\u0006\u0010G\u001a\u00020\u00052\u0006\u0010H\u001a\u00020\u00172\u0006\u0010I\u001a\u00020\u00172\u0006\u0010J\u001a\u00020\u0017H\u0002J\b\u0010K\u001a\u00020\u0005H\u0002J \u0010L\u001a\u00020\n2\u0006\u0010J\u001a\u00020\u00172\u0006\u0010M\u001a\u00020\u00172\u0006\u0010N\u001a\u00020\u0017H\u0002J\b\u0010O\u001a\u00020\nH\u0002J\b\u0010P\u001a\u00020\nH\u0002J\b\u0010Q\u001a\u00020\nH\u0002J\u0010\u0010R\u001a\u00020\n2\u0006\u0010S\u001a\u00020\u0005H\u0002J4\u0010T\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00172\u0006\u0010U\u001a\u00020\u00052\u0006\u0010V\u001a\u00020\u00172\b\b\u0002\u0010W\u001a\u00020\u00172\b\b\u0002\u0010X\u001a\u00020\u0017H\u0007J0\u0010Y\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00172\u0006\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\u0005H\u0016J\u0006\u0010\\\u001a\u00020\u0017J\u0006\u0010]\u001a\u00020\u0017J\b\u0010^\u001a\u00020\nH\u0016J\b\u0010_\u001a\u00020\nH\u0016J\b\u0010`\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010;\u001a\u00060<R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\u00020>X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@¨\u0006c"}, d2 = {"Lcom/zcplay/ext/performance/PerformanceDock;", "Lcom/zcplay/plugin/sdk/CarPlayOverlayHandle;", "activity", "Landroid/app/Activity;", "dark", "", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "launch", "Lkotlin/Function0;", "", "<init>", "(Landroid/app/Activity;ZLcom/zcplay/plugin/sdk/PluginRuntimeHost;Lkotlin/jvm/functions/Function0;)V", "uiHandler", "Landroid/os/Handler;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "posStore", "Lcom/zcplay/ext/performance/PerformanceButtonPositionStore;", "density", "", "dp", "", "n", "dpF", "english", "getEnglish", "()Z", "night", "viewportWidth", "viewportHeight", "reservedTopPx", "edge", "rightHand", "offset", "inset", "dockButtonSizePx", "hostDockSlotProvided", "visible", "paused", "destroyed", "lastClick", "", "enabled", "isDraggingButton", "downRawX", "downRawY", "lastRawX", "lastRawY", "dragStartRawX", "dragStartRawY", "dragStartLeftPx", "dragStartTopPx", "currentDragLeftPx", "currentDragTopPx", "movedBeforeLongPress", "longPressDragRunnable", "Ljava/lang/Runnable;", "button", "Lcom/zcplay/ext/performance/PerformanceDock$PerformanceButtonView;", "view", "Landroid/widget/FrameLayout;", "getView", "()Landroid/widget/FrameLayout;", "resolvedButtonSizePx", "activeEdge", "liveOverlaySizePx", "Lkotlin/Pair;", "isButtonAllowedNow", "computeDefaultButtonTopLeft", "rhd", "liveW", "liveH", "btnSize", "occupiesDefaultDockSlot", "applyAbsoluteButtonPosition", "leftPx", "topPx", "applyLayout", "installButtonDragHandler", "enterButtonDragMode", "finishButtonDrag", "savePosition", "onHostDockAnchorChanged", "rightHandDrive", "stackOffsetPx", "edgeInsetPx", "buttonSizePx", "onHostLayoutChanged", "darkMode", "sessionVisible", "floatingButtonWidthPx", "floatingButtonHeightPx", "onHostPause", "onHostResume", "onHostDestroy", "PerformanceButtonView", "Companion", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
public final class PerformanceDock implements CarPlayOverlayHandle {

    @Deprecated
    public static final int BORDER_COLOR_DRAGGING = -22746;

    @Deprecated
    public static final int BORDER_COLOR_NORMAL = -376519;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int HIT_SIZE_BOTTOM_DP = 74;

    @Deprecated
    public static final int HIT_SIZE_SIDE_DP = 70;

    @Deprecated
    public static final long LONG_PRESS_DRAG_MS = 350;

    @Deprecated
    public static final float VISUAL_DIAMETER_RATIO = 0.84f;
    private final Activity activity;
    private final PerformanceButtonView button;
    private int currentDragLeftPx;
    private int currentDragTopPx;
    private boolean destroyed;
    private int dockButtonSizePx;
    private float downRawX;
    private float downRawY;
    private int dragStartLeftPx;
    private float dragStartRawX;
    private float dragStartRawY;
    private int dragStartTopPx;
    private int edge;
    private boolean enabled;
    private final PluginRuntimeHost host;
    private boolean hostDockSlotProvided;
    private int inset;
    private boolean isDraggingButton;
    private long lastClick;
    private float lastRawX;
    private float lastRawY;
    private final Function0<Unit> launch;
    private final Runnable longPressDragRunnable;
    private boolean movedBeforeLongPress;
    private boolean night;
    private int offset;
    private boolean paused;
    private final PerformanceButtonPositionStore posStore;
    private final SharedPreferences prefs;
    private int reservedTopPx;
    private boolean rightHand;
    private final Handler uiHandler;
    private final FrameLayout view;
    private int viewportHeight;
    private int viewportWidth;
    private boolean visible;

    public final void onHostDockAnchorChanged(int i, boolean z, int i2) {
        onHostDockAnchorChanged$default(this, i, z, i2, 0, 0, 24, null);
    }

    public final void onHostDockAnchorChanged(int i, boolean z, int i2, int i3) {
        onHostDockAnchorChanged$default(this, i, z, i2, i3, 0, 16, null);
    }

    public PerformanceDock(Activity activity, boolean z, PluginRuntimeHost pluginRuntimeHost, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function0, "launch");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        this.launch = function0;
        this.uiHandler = new Handler(Looper.getMainLooper());
        SharedPreferences sharedPreferences = activity.getSharedPreferences("performance_display", 0);
        this.prefs = sharedPreferences;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "prefs");
        this.posStore = new PerformanceButtonPositionStore(sharedPreferences);
        this.night = z;
        this.reservedTopPx = dp(12);
        this.edge = 3;
        this.offset = -1;
        this.visible = true;
        this.lastClick = -1000L;
        this.enabled = sharedPreferences.getBoolean(PerformanceDockKt.DOCK_ENABLED, true);
        this.longPressDragRunnable = new Runnable() { // from class: com.zcplay.ext.performance.PerformanceDock$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.enterButtonDragMode();
            }
        };
        PerformanceButtonView performanceButtonView = new PerformanceButtonView();
        this.button = performanceButtonView;
        PerformanceDock$view$1 performanceDock$view$1 = new PerformanceDock$view$1(this, activity);
        performanceDock$view$1.setClipChildren(false);
        performanceDock$view$1.setClipToPadding(false);
        performanceDock$view$1.setClickable(false);
        performanceDock$view$1.setFocusable(false);
        this.view = performanceDock$view$1;
        int iResolvedButtonSizePx = resolvedButtonSizePx(this.edge);
        getView().addView(performanceButtonView, new FrameLayout.LayoutParams(iResolvedButtonSizePx, iResolvedButtonSizePx, 51));
        performanceButtonView.setContentDescription(fpFetchEnglish() ? "ZCarPlay Performance" : "性能测试");
        performanceButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.performance.PerformanceDock$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PerformanceDock._init_$lambda$2(this.f$0, view);
            }
        });
        installButtonDragHandler();
        fpCommitGrid();
    }

    public /* synthetic */ PerformanceDock(Activity activity, boolean z, PluginRuntimeHost pluginRuntimeHost, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, z, (i & 4) != 0 ? null : pluginRuntimeHost, function0);
    }

    public boolean onBackPressed() {
        return super.onBackPressed();
    }

    private final float density() {
        return RangesKt.coerceAtLeast(this.activity.getResources().getDisplayMetrics().density, 0.75f);
    }

    private final int dp(int n) {
        return MathKt.roundToInt(density() * n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float dpF(float n) {
        return density() * n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpFetchEnglish() {
        return !PerformanceLanguageKt.fpOpPerformanceChinese(this.activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: PerformanceDock.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0014J0\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0014J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/zcplay/ext/performance/PerformanceDock$PerformanceButtonView;", "Landroid/view/View;", "<init>", "(Lcom/zcplay/ext/performance/PerformanceDock;)V", "paint", "Landroid/graphics/Paint;", "value", "", "dragging", "getDragging", "()Z", "setDragging", "(Z)V", "dispatchSetPressed", "", "pressed", "onLayout", "changed", "left", "", "top", "right", "bottom", "onDraw", "canvas", "Landroid/graphics/Canvas;", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    final class PerformanceButtonView extends View {
        private boolean dragging;
        private final Paint paint;

        public PerformanceButtonView() {
            super(PerformanceDock.this.activity);
            Paint paint = new Paint(1);
            paint.setTypeface(Typeface.DEFAULT_BOLD);
            paint.setTextAlign(Paint.Align.CENTER);
            this.paint = paint;
            setClickable(true);
            setFocusable(true);
        }

        public final boolean getDragging() {
            return this.dragging;
        }

        public final void setDragging(boolean z) {
            if (this.dragging == z) {
                return;
            }
            this.dragging = z;
            invalidate();
        }

        @Override // android.view.View
        protected void dispatchSetPressed(boolean pressed) {
            super.dispatchSetPressed(pressed);
            invalidate();
        }

        @Override // android.view.View
        protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
            super.onLayout(changed, left, top, right, bottom);
            if (Build.VERSION.SDK_INT >= 29) {
                int iCoerceAtLeast = RangesKt.coerceAtLeast(right - left, 0);
                int iCoerceAtLeast2 = RangesKt.coerceAtLeast(bottom - top, 0);
                setSystemGestureExclusionRects((iCoerceAtLeast <= 0 || iCoerceAtLeast2 <= 0) ? CollectionsKt.emptyList() : CollectionsKt.listOf(new Rect(0, 0, iCoerceAtLeast, iCoerceAtLeast2)));
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            int i;
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            float width = getWidth();
            float height = getHeight();
            if (width <= 0.0f || height <= 0.0f) {
                return;
            }
            float fMin = Math.min(width, height) * 0.84f;
            float f = fMin / 2.0f;
            float f2 = width / 2.0f;
            float f3 = height / 2.0f;
            this.paint.setStyle(Paint.Style.FILL);
            Paint paint = this.paint;
            if (this.dragging) {
                i = -333768156;
            } else if (isPressed()) {
                i = PerformanceDock.this.night ? -182575834 : -131323342;
            } else {
                i = PerformanceDock.this.night ? -434891750 : -299621848;
            }
            paint.setColor(i);
            canvas.drawCircle(f2, f3, f, this.paint);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(this.dragging ? RangesKt.coerceIn(0.044f * fMin, PerformanceDock.this.dpF(2.4f), PerformanceDock.this.dpF(4.2f)) : RangesKt.coerceIn(0.026f * fMin, PerformanceDock.this.dpF(1.5f), PerformanceDock.this.dpF(2.4f)));
            this.paint.setColor(this.dragging ? PerformanceDock.BORDER_COLOR_DRAGGING : PerformanceDock.BORDER_COLOR_NORMAL);
            canvas.drawCircle(f2, f3, RangesKt.coerceAtLeast(f - (this.paint.getStrokeWidth() / 2.0f), 0.0f), this.paint);
            float f4 = fMin / 62.0f;
            canvas.save();
            float f5 = f4 * 32.0f;
            canvas.translate(f2 - f5, f3 - f5);
            canvas.scale(f4, f4);
            this.paint.setStyle(Paint.Style.FILL);
            canvas.save();
            canvas.translate(20.0f, 10.5f);
            canvas.skew(-0.26f, 0.0f);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = 0;
                while (i3 < 5) {
                    this.paint.setColor((i2 + i3) % 2 == 0 ? -1 : -50892);
                    i3++;
                    canvas.drawRect(i3 * 5.5f, i2 * 5.0f, i3 * 5.5f, (i2 + 1) * 5.0f, this.paint);
                }
            }
            canvas.restore();
            this.paint.setColor(-1);
            this.paint.setTextSize(PerformanceDock.this.fpFetchEnglish() ? 16.5f : 18.5f);
            canvas.drawText(PerformanceDock.this.fpFetchEnglish() ? "TEST" : "性能", 32.0f, 47.5f, this.paint);
            canvas.restore();
        }
    }

    public FrameLayout getView() {
        return this.view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(PerformanceDock performanceDock, View view) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (performanceDock.getView().getVisibility() != 0 || performanceDock.destroyed || performanceDock.paused || performanceDock.activity.isFinishing() || jElapsedRealtime - performanceDock.lastClick < 650 || !PluginRegistry.INSTANCE.isExtensionLoaded(SamplingKt.PERFORMANCE)) {
            return;
        }
        performanceDock.lastClick = jElapsedRealtime;
        performanceDock.launch.invoke();
    }

    private final int resolvedButtonSizePx(int activeEdge) {
        int i = this.dockButtonSizePx;
        if (i > 0) {
            return i;
        }
        return dp(activeEdge == 80 ? 74 : 70);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024 A[PHI: r1
      0x0024: PHI (r1v11 java.lang.Integer) = (r1v3 java.lang.Integer), (r1v6 java.lang.Integer) binds: [B:6:0x0022, B:12:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    private final Pair<Integer, Integer> liveOverlaySizePx() {
        int iIntValue;
        int iIntValue2;
        DisplayMetrics displayMetrics = this.activity.getResources().getDisplayMetrics();
        Integer numValueOf = Integer.valueOf(getView().getWidth());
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
        Integer numValueOf2 = Integer.valueOf(getView().getHeight());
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

    private final boolean isButtonAllowedNow() {
        boolean z = this.prefs.getBoolean(PerformanceDockKt.DOCK_ENABLED, true);
        this.enabled = z;
        return z && this.visible && !this.paused && !this.destroyed;
    }

    private final Pair<Integer, Integer> computeDefaultButtonTopLeft(int activeEdge, boolean rhd, int liveW, int liveH, int btnSize) {
        int iDp;
        Integer numValueOf;
        int iDp2 = dp(4);
        int iCoerceIn = this.offset;
        if (iCoerceIn < 0) {
            iCoerceIn = this.reservedTopPx;
        }
        if (!this.hostDockSlotProvided || (iDp = this.inset) <= 0) {
            if (activeEdge == 80) {
                iDp = dp(98);
            } else {
                iDp = dp(16);
            }
        }
        if (activeEdge == 5) {
            Integer numValueOf2 = Integer.valueOf(liveH - btnSize);
            numValueOf2.intValue();
            if (liveH <= 0) {
                numValueOf2 = null;
            }
            Integer numValueOf3 = numValueOf2 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf2.intValue(), 0)) : null;
            if (numValueOf3 != null) {
                iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf3.intValue());
            }
            int i = liveW - btnSize;
            Integer numValueOf4 = Integer.valueOf(i - iDp2);
            numValueOf4.intValue();
            if (liveW <= 0) {
                numValueOf4 = null;
            }
            numValueOf = numValueOf4 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf4.intValue(), iDp2)) : null;
            if (numValueOf != null) {
                iDp = RangesKt.coerceIn(iDp, iDp2, numValueOf.intValue());
            }
            return TuplesKt.to(Integer.valueOf(liveW > 0 ? RangesKt.coerceAtLeast(i - iDp, 0) : 0), Integer.valueOf(iCoerceIn));
        }
        if (activeEdge == 80) {
            int i2 = liveW - btnSize;
            Integer numValueOf5 = Integer.valueOf(i2);
            numValueOf5.intValue();
            if (liveW <= 0) {
                numValueOf5 = null;
            }
            Integer numValueOf6 = numValueOf5 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf5.intValue(), 0)) : null;
            if (numValueOf6 != null) {
                iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf6.intValue());
            }
            int i3 = liveH - btnSize;
            Integer numValueOf7 = Integer.valueOf(i3 - iDp2);
            numValueOf7.intValue();
            if (liveH <= 0) {
                numValueOf7 = null;
            }
            numValueOf = numValueOf7 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf7.intValue(), iDp2)) : null;
            if (numValueOf != null) {
                iDp = RangesKt.coerceIn(iDp, iDp2, numValueOf.intValue());
            }
            if (rhd && liveW > 0) {
                iCoerceIn = RangesKt.coerceAtLeast(i2 - iCoerceIn, 0);
            }
            return TuplesKt.to(Integer.valueOf(iCoerceIn), Integer.valueOf(liveH > 0 ? RangesKt.coerceAtLeast(i3 - iDp, 0) : 0));
        }
        Integer numValueOf8 = Integer.valueOf(liveH - btnSize);
        numValueOf8.intValue();
        if (liveH <= 0) {
            numValueOf8 = null;
        }
        Integer numValueOf9 = numValueOf8 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf8.intValue(), 0)) : null;
        if (numValueOf9 != null) {
            iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf9.intValue());
        }
        Integer numValueOf10 = Integer.valueOf((liveW - btnSize) - iDp2);
        numValueOf10.intValue();
        if (liveW <= 0) {
            numValueOf10 = null;
        }
        numValueOf = numValueOf10 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf10.intValue(), iDp2)) : null;
        if (numValueOf != null) {
            iDp = RangesKt.coerceIn(iDp, iDp2, numValueOf.intValue());
        }
        return TuplesKt.to(Integer.valueOf(iDp), Integer.valueOf(iCoerceIn));
    }

    private final boolean occupiesDefaultDockSlot() {
        if (!isButtonAllowedNow()) {
            return false;
        }
        RememberedPerformanceButtonPosition rememberedPerformanceButtonPositionLoadCustomPosition = this.posStore.loadCustomPosition();
        if (rememberedPerformanceButtonPositionLoadCustomPosition == null) {
            return true;
        }
        int iResolvedButtonSizePx = resolvedButtonSizePx(this.edge);
        Integer numValueOf = Integer.valueOf(getView().getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : this.viewportWidth;
        Integer numValueOf2 = Integer.valueOf(getView().getHeight());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue2 = num != null ? num.intValue() : this.viewportHeight;
        if (iIntValue <= 0 || iIntValue2 <= 0) {
            return false;
        }
        Pair<Integer, Integer> pairFpLocateRememberedPerformancePos = PerformanceDockKt.fpLocateRememberedPerformancePos(rememberedPerformanceButtonPositionLoadCustomPosition, iIntValue, iIntValue2, iResolvedButtonSizePx, iResolvedButtonSizePx);
        int iIntValue3 = ((Number) pairFpLocateRememberedPerformancePos.component1()).intValue();
        int iIntValue4 = ((Number) pairFpLocateRememberedPerformancePos.component2()).intValue();
        Pair<Integer, Integer> pairComputeDefaultButtonTopLeft = computeDefaultButtonTopLeft(this.edge, this.rightHand, iIntValue, iIntValue2, iResolvedButtonSizePx);
        return PerformanceDockKt.fpOpPerformanceRectOverlaps(iIntValue3, iIntValue4, iResolvedButtonSizePx, iResolvedButtonSizePx, ((Number) pairComputeDefaultButtonTopLeft.component1()).intValue(), ((Number) pairComputeDefaultButtonTopLeft.component2()).intValue(), iResolvedButtonSizePx, iResolvedButtonSizePx, dp(8));
    }

    private final void applyAbsoluteButtonPosition(int btnSize, int leftPx, int topPx) {
        ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == btnSize && layoutParams2.height == btnSize && layoutParams2.gravity == 51 && layoutParams2.leftMargin == leftPx && layoutParams2.topMargin == topPx && layoutParams2.rightMargin == 0 && layoutParams2.bottomMargin == 0) {
            return;
        }
        PerformanceButtonView performanceButtonView = this.button;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(btnSize, btnSize, 51);
        layoutParams3.leftMargin = leftPx;
        layoutParams3.topMargin = topPx;
        layoutParams3.rightMargin = 0;
        layoutParams3.bottomMargin = 0;
        performanceButtonView.setLayoutParams(layoutParams3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpCommitGrid() {
        int iDp;
        int i;
        int i2;
        int i3 = 0;
        if (!isButtonAllowedNow()) {
            if (this.isDraggingButton) {
                this.isDraggingButton = false;
                this.button.setDragging(false);
                this.button.setScaleX(1.0f);
                this.button.setScaleY(1.0f);
            }
            this.uiHandler.removeCallbacks(this.longPressDragRunnable);
            getView().setVisibility(8);
            return;
        }
        getView().setVisibility(0);
        if (this.isDraggingButton) {
            return;
        }
        int iResolvedButtonSizePx = resolvedButtonSizePx(this.edge);
        Integer numValueOf = Integer.valueOf(getView().getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : this.viewportWidth;
        Integer numValueOf2 = Integer.valueOf(getView().getHeight());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : this.viewportHeight;
        RememberedPerformanceButtonPosition rememberedPerformanceButtonPositionLoadCustomPosition = this.posStore.loadCustomPosition();
        if (rememberedPerformanceButtonPositionLoadCustomPosition != null) {
            Pair<Integer, Integer> pairFpLocateRememberedPerformancePos = PerformanceDockKt.fpLocateRememberedPerformancePos(rememberedPerformanceButtonPositionLoadCustomPosition, iIntValue, iIntValue2, iResolvedButtonSizePx, iResolvedButtonSizePx);
            applyAbsoluteButtonPosition(iResolvedButtonSizePx, ((Number) pairFpLocateRememberedPerformancePos.component1()).intValue(), ((Number) pairFpLocateRememberedPerformancePos.component2()).intValue());
            return;
        }
        int iDp2 = dp(4);
        int iCoerceIn = this.offset;
        if (iCoerceIn < 0) {
            iCoerceIn = this.reservedTopPx;
        }
        if (!this.hostDockSlotProvided || (iDp = this.inset) <= 0) {
            iDp = this.edge == 80 ? dp(98) : dp(16);
        }
        int i4 = this.edge;
        if (i4 == 5) {
            Integer numValueOf3 = Integer.valueOf(iIntValue2 - iResolvedButtonSizePx);
            numValueOf3.intValue();
            if (iIntValue2 <= 0) {
                numValueOf3 = null;
            }
            Integer numValueOf4 = numValueOf3 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf3.intValue(), 0)) : null;
            if (numValueOf4 != null) {
                iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf4.intValue());
            }
            Integer numValueOf5 = Integer.valueOf((iIntValue - iResolvedButtonSizePx) - iDp2);
            numValueOf5.intValue();
            if (iIntValue <= 0) {
                numValueOf5 = null;
            }
            Integer numValueOf6 = numValueOf5 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf5.intValue(), iDp2)) : null;
            if (numValueOf6 != null) {
                iDp = RangesKt.coerceIn(iDp, iDp2, numValueOf6.intValue());
            }
            i = 53;
            i2 = 0;
        } else if (i4 == 80) {
            Integer numValueOf7 = Integer.valueOf(iIntValue - iResolvedButtonSizePx);
            numValueOf7.intValue();
            if (iIntValue <= 0) {
                numValueOf7 = null;
            }
            Integer numValueOf8 = numValueOf7 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf7.intValue(), 0)) : null;
            if (numValueOf8 != null) {
                iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf8.intValue());
            }
            Integer numValueOf9 = Integer.valueOf((iIntValue2 - iResolvedButtonSizePx) - iDp2);
            numValueOf9.intValue();
            if (iIntValue2 <= 0) {
                numValueOf9 = null;
            }
            Integer numValueOf10 = numValueOf9 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf9.intValue(), iDp2)) : null;
            if (numValueOf10 != null) {
                iDp = RangesKt.coerceIn(iDp, iDp2, numValueOf10.intValue());
            }
            if (this.rightHand) {
                i = 85;
                i2 = iDp;
                iDp = iCoerceIn;
                iCoerceIn = 0;
            } else {
                i = 83;
                i2 = iDp;
                iDp = 0;
                i3 = iCoerceIn;
                iCoerceIn = 0;
            }
        } else {
            Integer numValueOf11 = Integer.valueOf(iIntValue2 - iResolvedButtonSizePx);
            numValueOf11.intValue();
            if (iIntValue2 <= 0) {
                numValueOf11 = null;
            }
            Integer numValueOf12 = numValueOf11 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf11.intValue(), 0)) : null;
            if (numValueOf12 != null) {
                iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf12.intValue());
            }
            Integer numValueOf13 = Integer.valueOf((iIntValue - iResolvedButtonSizePx) - iDp2);
            numValueOf13.intValue();
            if (iIntValue <= 0) {
                numValueOf13 = null;
            }
            Integer numValueOf14 = numValueOf13 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf13.intValue(), iDp2)) : null;
            if (numValueOf14 != null) {
                iDp = RangesKt.coerceIn(iDp, iDp2, numValueOf14.intValue());
            }
            i = 51;
            i2 = 0;
            i3 = iDp;
            iDp = 0;
        }
        ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == iResolvedButtonSizePx && layoutParams2.height == iResolvedButtonSizePx && layoutParams2.gravity == i && layoutParams2.leftMargin == i3 && layoutParams2.topMargin == iCoerceIn && layoutParams2.rightMargin == iDp && layoutParams2.bottomMargin == i2) {
            return;
        }
        PerformanceButtonView performanceButtonView = this.button;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iResolvedButtonSizePx, iResolvedButtonSizePx, i);
        layoutParams3.leftMargin = i3;
        layoutParams3.topMargin = iCoerceIn;
        layoutParams3.rightMargin = iDp;
        layoutParams3.bottomMargin = i2;
        performanceButtonView.setLayoutParams(layoutParams3);
    }

    private final void installButtonDragHandler() {
        this.button.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.performance.PerformanceDock$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return PerformanceDock.installButtonDragHandler$lambda$27(this.f$0, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installButtonDragHandler$lambda$27(PerformanceDock performanceDock, View view, MotionEvent motionEvent) {
        Integer num;
        if (performanceDock.destroyed) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            performanceDock.downRawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            performanceDock.downRawY = rawY;
            performanceDock.lastRawX = performanceDock.downRawX;
            performanceDock.lastRawY = rawY;
            performanceDock.movedBeforeLongPress = false;
            performanceDock.isDraggingButton = false;
            view.setPressed(true);
            performanceDock.uiHandler.removeCallbacks(performanceDock.longPressDragRunnable);
            performanceDock.uiHandler.postDelayed(performanceDock.longPressDragRunnable, 350L);
            return true;
        }
        if (actionMasked == 1) {
            performanceDock.uiHandler.removeCallbacks(performanceDock.longPressDragRunnable);
            view.setPressed(false);
            if (performanceDock.isDraggingButton) {
                performanceDock.finishButtonDrag(true);
            } else if (!performanceDock.movedBeforeLongPress) {
                view.performClick();
            }
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return false;
            }
            performanceDock.uiHandler.removeCallbacks(performanceDock.longPressDragRunnable);
            view.setPressed(false);
            if (performanceDock.isDraggingButton) {
                performanceDock.finishButtonDrag(false);
            }
            return true;
        }
        performanceDock.lastRawX = motionEvent.getRawX();
        performanceDock.lastRawY = motionEvent.getRawY();
        if (!performanceDock.isDraggingButton) {
            Integer numValueOf = Integer.valueOf(view.getWidth());
            num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (((float) Math.hypot(performanceDock.lastRawX - performanceDock.downRawX, performanceDock.lastRawY - performanceDock.downRawY)) > Math.max(ViewConfiguration.get(performanceDock.activity).getScaledTouchSlop(), Math.max((num != null ? num.intValue() : performanceDock.resolvedButtonSizePx(performanceDock.edge)) * 0.14f, 18.0f))) {
                performanceDock.movedBeforeLongPress = true;
                performanceDock.uiHandler.removeCallbacks(performanceDock.longPressDragRunnable);
                view.setPressed(false);
            }
            return true;
        }
        int iRoundToInt = MathKt.roundToInt(performanceDock.lastRawX - performanceDock.dragStartRawX);
        int iRoundToInt2 = MathKt.roundToInt(performanceDock.lastRawY - performanceDock.dragStartRawY);
        Pair<Integer, Integer> pairLiveOverlaySizePx = performanceDock.liveOverlaySizePx();
        int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
        Integer numValueOf2 = Integer.valueOf(view.getWidth());
        num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        int iIntValue3 = num != null ? num.intValue() : performanceDock.resolvedButtonSizePx(performanceDock.edge);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - iIntValue3, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2 - iIntValue3, 0);
        int iCoerceIn = RangesKt.coerceIn(performanceDock.dragStartLeftPx + iRoundToInt, 0, iCoerceAtLeast);
        int iCoerceIn2 = RangesKt.coerceIn(performanceDock.dragStartTopPx + iRoundToInt2, 0, iCoerceAtLeast2);
        performanceDock.currentDragLeftPx = iCoerceIn;
        performanceDock.currentDragTopPx = iCoerceIn2;
        performanceDock.applyAbsoluteButtonPosition(iIntValue3, iCoerceIn, iCoerceIn2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enterButtonDragMode() {
        if (this.destroyed || this.movedBeforeLongPress || getView().getVisibility() != 0) {
            return;
        }
        Integer numValueOf = Integer.valueOf(this.button.getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : resolvedButtonSizePx(this.edge);
        int left = this.button.getLeft();
        int top = this.button.getTop();
        this.isDraggingButton = true;
        this.dragStartRawX = this.lastRawX;
        this.dragStartRawY = this.lastRawY;
        this.dragStartLeftPx = left;
        this.dragStartTopPx = top;
        this.currentDragLeftPx = left;
        this.currentDragTopPx = top;
        applyAbsoluteButtonPosition(iIntValue, left, top);
        ViewParent parent = this.button.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        getView().bringToFront();
        this.button.setDragging(true);
        this.button.animate().scaleX(1.12f).scaleY(1.12f).setDuration(110L).start();
        try {
            Result.Companion companion = Result.Companion;
            PerformanceDock performanceDock = this;
            Result.constructor-impl(Boolean.valueOf(this.button.performHapticFeedback(0)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void finishButtonDrag(boolean savePosition) {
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
            int iIntValue3 = numValueOf != null ? numValueOf.intValue() : resolvedButtonSizePx(this.edge);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - iIntValue3, 0);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2 - iIntValue3, 0);
            int iCoerceIn = RangesKt.coerceIn(this.currentDragLeftPx, 0, iCoerceAtLeast);
            int iCoerceIn2 = RangesKt.coerceIn(this.currentDragTopPx, 0, iCoerceAtLeast2);
            applyAbsoluteButtonPosition(iIntValue3, iCoerceIn, iCoerceIn2);
            this.posStore.saveCustomPosition(iCoerceIn, iCoerceIn2, iIntValue, iIntValue2, iIntValue3, iIntValue3);
            PluginRuntimeHost pluginRuntimeHost = this.host;
            if (pluginRuntimeHost != null) {
                pluginRuntimeHost.notifySettingsChanged();
                return;
            }
            return;
        }
        fpCommitGrid();
    }

    public static /* synthetic */ void onHostDockAnchorChanged$default(PerformanceDock performanceDock, int i, boolean z, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        if ((i5 & 16) != 0) {
            i4 = 0;
        }
        performanceDock.onHostDockAnchorChanged(i, z, i2, i3, i4);
    }

    public final void onHostDockAnchorChanged(int edge, boolean rightHandDrive, int stackOffsetPx, int edgeInsetPx, int buttonSizePx) {
        if (this.destroyed) {
            return;
        }
        this.edge = edge;
        this.rightHand = rightHandDrive;
        this.offset = stackOffsetPx;
        this.inset = edgeInsetPx;
        this.dockButtonSizePx = buttonSizePx;
        this.hostDockSlotProvided = buttonSizePx > 0 || edge == 80;
        fpCommitGrid();
    }

    public void onHostLayoutChanged(int viewportWidth, int viewportHeight, int reservedTopPx, boolean darkMode, boolean sessionVisible) {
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
        if (this.night != darkMode) {
            this.night = darkMode;
            this.button.invalidate();
        }
        this.visible = sessionVisible;
        fpCommitGrid();
    }

    public final int floatingButtonWidthPx() {
        if (occupiesDefaultDockSlot()) {
            return resolvedButtonSizePx(this.edge);
        }
        return 0;
    }

    public final int floatingButtonHeightPx() {
        return floatingButtonWidthPx();
    }

    public void onHostPause() {
        this.paused = true;
        fpCommitGrid();
    }

    public void onHostResume() {
        this.paused = false;
        fpCommitGrid();
    }

    public void onHostDestroy() {
        this.destroyed = true;
        this.isDraggingButton = false;
        this.uiHandler.removeCallbacksAndMessages(null);
        this.button.setOnTouchListener(null);
        this.button.setOnClickListener(null);
        fpCommitGrid();
    }

    /* JADX INFO: compiled from: PerformanceDock.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/zcplay/ext/performance/PerformanceDock$Companion;", "", "<init>", "()V", "VISUAL_DIAMETER_RATIO", "", "HIT_SIZE_SIDE_DP", "", "HIT_SIZE_BOTTOM_DP", "LONG_PRESS_DRAG_MS", "", "BORDER_COLOR_NORMAL", "BORDER_COLOR_DRAGGING", "ext-performance"}, k = SoundProfile.ELECTRIC, mv = {SoundProfile.V8, SoundProfile.V8, SoundProfile.FLAT6}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
