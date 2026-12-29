package com.zcplay.ext.streaming;

import android.app.Activity;
import android.content.SharedPreferences;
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
import com.shilapi.xcertplay.AirPlayPersistence;
import com.shilapi.xcertplay.StreamingMirrorPresenterImpl;
import com.shilapi.xcertplay.StreamingMirrorPresenterImplKt;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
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
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamingMirrorFloatingView.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0000\u0018\u0000 y2\u00020\u00012\u00020\u0002:\u0001yB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u00108\u001a\u000207H\u0014J(\u00109\u001a\u0002072\u0006\u0010:\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00142\u0006\u0010<\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\u0014H\u0014J\u001e\u0010>\u001a\u0002072\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010?\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u0014J&\u0010>\u001a\u0002072\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010?\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u0014J.\u0010>\u001a\u0002072\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010?\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00142\u0006\u0010B\u001a\u00020\u0014J.\u0010C\u001a\u0002072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0019J\u001c\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140F2\u0006\u0010G\u001a\u00020\u0014H\u0002J\b\u0010H\u001a\u00020\u0019H\u0002J\b\u0010I\u001a\u00020\u0019H\u0002J\u0014\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140FH\u0002J\u0014\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00190FH\u0002JD\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140F2\u0006\u0010G\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00192\u0006\u0010N\u001a\u00020\u00142\u0006\u0010O\u001a\u00020\u00142\u0006\u0010P\u001a\u00020\u00142\u0006\u0010Q\u001a\u00020\u0014H\u0002J\b\u0010R\u001a\u00020\u0019H\u0002J\u0006\u0010S\u001a\u00020\u0014J\u0006\u0010T\u001a\u00020\u0014J\u0006\u0010U\u001a\u000207J\u0006\u0010V\u001a\u000207J\u0006\u0010W\u001a\u00020\u0019J\u0006\u0010X\u001a\u000207J\b\u0010Y\u001a\u000207H\u0014J0\u0010Z\u001a\u00020\u00192\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u00192\u0006\u0010_\u001a\u00020\u00142\u0006\u0010`\u001a\u00020\u0019H\u0016J\u0010\u0010a\u001a\u0002072\u0006\u0010b\u001a\u00020\u0019H\u0016J\b\u0010c\u001a\u000207H\u0016J(\u0010d\u001a\u0002072\u0006\u0010]\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u00192\u0006\u0010_\u001a\u00020\u00142\u0006\u0010`\u001a\u00020\u0019H\u0016J \u0010e\u001a\u0002072\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u0019H\u0016J\b\u0010f\u001a\u00020\u0019H\u0016J\b\u0010g\u001a\u00020\u0019H\u0016J\b\u0010h\u001a\u000207H\u0002J0\u0010i\u001a\u0002072\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u00122\u0006\u0010^\u001a\u00020\u00192\u0006\u0010_\u001a\u00020\u00142\u0006\u0010`\u001a\u00020\u0019H\u0002J\u0010\u0010j\u001a\u0002072\u0006\u0010b\u001a\u00020\u0019H\u0002J\b\u0010k\u001a\u00020\\H\u0002J\b\u0010l\u001a\u000207H\u0002J\b\u0010m\u001a\u000207H\u0002J\u0010\u0010n\u001a\u0002072\u0006\u0010o\u001a\u00020\u0019H\u0002J(\u0010p\u001a\u0002072\u0006\u0010P\u001a\u00020\u00142\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010q\u001a\u00020\u00142\u0006\u0010r\u001a\u00020\u0014H\u0002J\b\u0010s\u001a\u000207H\u0002J\u0014\u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00190FH\u0002J\b\u0010u\u001a\u000207H\u0002J\b\u0010v\u001a\u000207H\u0002J\u0010\u0010w\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020706X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006z"}, d2 = {"Lcom/zcplay/ext/streaming/StreamingMirrorOverlayView;", "Landroid/widget/FrameLayout;", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MainDisplayFloatingHost;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;)V", "sp", "Landroid/content/SharedPreferences;", "prefs", "Lcom/zcplay/ext/streaming/StreamingMirrorOverlayPrefs;", "windowBoundsStore", "Lcom/zcplay/ext/streaming/MirrorWindowBoundsStore;", "uiHandler", "Landroid/os/Handler;", "currentDensity", "", "viewportWidth", "", "viewportHeight", "reservedTopPx", "dockEdgeGravity", "dockRightHandDrive", "", "dockStackOffsetPx", "dockEdgeInsetPx", "dockButtonSizePx", "hostAnchorProvided", "hostDockSlotProvided", "sessionVisible", "hostResumed", "expanded", "destroyed", "floatingWindow", "Lcom/zcplay/ext/streaming/StreamingMirrorFloatingWindowView;", "isDraggingButton", "downRawX", "downRawY", "lastRawX", "lastRawY", "dragStartRawX", "dragStartRawY", "dragStartLeftPx", "dragStartTopPx", "currentDragLeftPx", "currentDragTopPx", "movedBeforeLongPress", "longPressDragRunnable", "Ljava/lang/Runnable;", "button", "Lcom/zcplay/ext/streaming/StreamingMirrorButtonView;", "stateListener", "Lkotlin/Function0;", "", "onAttachedToWindow", "onSizeChanged", "w", "h", "oldw", "oldh", "onHostDockAnchorChanged", "rightHandDrive", "stackOffsetPx", "edgeInsetPx", "buttonSizePx", "onHostLayoutChanged", "darkMode", "resolvedButtonSizePx", "Lkotlin/Pair;", "edge", "isQuickButtonSettingEnabled", "isButtonAllowedNow", "liveOverlaySizePx", "resolveActiveDockAnchor", "computeDefaultButtonTopLeft", "rhd", "liveW", "liveH", "btnW", "btnH", "occupiesDefaultDockSlot", "floatingButtonWidthPx", "floatingButtonHeightPx", "onHostResume", "onHostPause", "onBackPressed", "onHostDestroy", "onDetachedFromWindow", "openOrUpdateMainFloatingWindow", "cameraId", "", "cropScale", "horizontalFlip", "rotationDegrees", "fillMode", "closeMainFloatingWindow", "markPaused", "releaseLocalCameraForSecondary", "updateMainFloatingTransform", "switchMainFloatingCamera", "isMainFloatingWindowShowing", "isHostReadyForMainFloating", "maybeAutoSyncMainFloating", "expandOrUpdateMainFloatingWindow", "collapseMainFloatingWindow", "resolveBestCameraId", "installButtonDragHandler", "enterButtonDragMode", "finishButtonDrag", "savePosition", "applyAbsoluteButtonPosition", "leftPx", "topPx", "syncActiveVisual", "resolveFallbackDockAnchor", "applyVisibilityAndPosition", "toggleMirror", "dp", "value", "Companion", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorOverlayView extends FrameLayout implements StreamingMirrorPresenterImpl.MainDisplayFloatingHost {

    @Deprecated
    public static final int CAMERA_REQ_CODE = 21325;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long LONG_PRESS_DRAG_MS = 350;
    private final Activity activity;
    private final StreamingMirrorButtonView button;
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
    private boolean expanded;
    private StreamingMirrorFloatingWindowView floatingWindow;
    private final PluginRuntimeHost host;
    private boolean hostAnchorProvided;
    private boolean hostDockSlotProvided;
    private boolean hostResumed;
    private boolean isDraggingButton;
    private float lastRawX;
    private float lastRawY;
    private final Runnable longPressDragRunnable;
    private boolean movedBeforeLongPress;
    private final StreamingMirrorOverlayPrefs prefs;
    private int reservedTopPx;
    private boolean sessionVisible;
    private final SharedPreferences sp;
    private final Function0<Unit> stateListener;
    private final Handler uiHandler;
    private int viewportHeight;
    private int viewportWidth;
    private final MirrorWindowBoundsStore windowBoundsStore;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamingMirrorOverlayView(Activity activity, PluginRuntimeHost pluginRuntimeHost) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        SharedPreferences sharedPreferencesPluginPreferences = pluginRuntimeHost.pluginPreferences(StreamingMirrorExtensionPlugin.EXTENSION_ID);
        this.sp = sharedPreferencesPluginPreferences;
        this.prefs = new StreamingMirrorOverlayPrefs(sharedPreferencesPluginPreferences);
        this.windowBoundsStore = new MirrorWindowBoundsStore(sharedPreferencesPluginPreferences);
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.reservedTopPx = dp(12);
        this.dockEdgeGravity = 3;
        this.dockStackOffsetPx = dp(129);
        this.sessionVisible = true;
        this.longPressDragRunnable = new Runnable() { // from class: com.zcplay.ext.streaming.StreamingMirrorOverlayView$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.enterButtonDragMode();
            }
        };
        StreamingMirrorButtonView streamingMirrorButtonView = new StreamingMirrorButtonView(activity);
        this.button = streamingMirrorButtonView;
        Function0<Unit> function0 = new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorOverlayView$$ExternalSyntheticLambda6
            public final Object invoke() {
                return StreamingMirrorOverlayView.stateListener$lambda$2(this.f$0);
            }
        };
        this.stateListener = function0;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        setFocusable(false);
        streamingMirrorButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.streaming.StreamingMirrorOverlayView$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.fpFlipFlip();
            }
        });
        installButtonDragHandler();
        Pair<Integer, Integer> pairPreferredSizePx = streamingMirrorButtonView.preferredSizePx();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((Number) pairPreferredSizePx.component1()).intValue(), ((Number) pairPreferredSizePx.component2()).intValue(), 51);
        layoutParams.leftMargin = dp(12);
        layoutParams.topMargin = this.reservedTopPx;
        Unit unit = Unit.INSTANCE;
        addView(streamingMirrorButtonView, layoutParams);
        StreamingMirrorPresenterImpl.INSTANCE.addStateListener(function0);
        StreamingMirrorPresenterImpl.INSTANCE.registerMainDisplayFloatingHost$ext_streaming_mirror(this);
        fpReconcileLiveVisual();
        applyVisibilityAndPosition();
    }

    private final float currentDensity() {
        return RangesKt.coerceAtLeast(getResources().getDisplayMetrics().density, 0.75f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stateListener$lambda$2(final StreamingMirrorOverlayView streamingMirrorOverlayView) {
        streamingMirrorOverlayView.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.streaming.StreamingMirrorOverlayView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                StreamingMirrorOverlayView.stateListener$lambda$2$lambda$1(this.f$0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stateListener$lambda$2$lambda$1(StreamingMirrorOverlayView streamingMirrorOverlayView) {
        if (streamingMirrorOverlayView.destroyed) {
            return;
        }
        streamingMirrorOverlayView.fpReconcileLiveVisual();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.destroyed) {
            return;
        }
        StreamingMirrorPresenterImpl.INSTANCE.registerMainDisplayFloatingHost$ext_streaming_mirror(this);
        post(new Runnable() { // from class: com.zcplay.ext.streaming.StreamingMirrorOverlayView$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                StreamingMirrorOverlayView.onAttachedToWindow$lambda$5(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$5(StreamingMirrorOverlayView streamingMirrorOverlayView) {
        if (streamingMirrorOverlayView.destroyed || !streamingMirrorOverlayView.isAttachedToWindow()) {
            return;
        }
        if (streamingMirrorOverlayView.hasWindowFocus()) {
            streamingMirrorOverlayView.hostResumed = true;
        }
        streamingMirrorOverlayView.fpMaybeSmartReconcileMainFloat();
    }

    @Override // android.view.View
    protected void onSizeChanged(final int w, final int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (!(w == oldw && h == oldh) && w > 0 && h > 0) {
            this.viewportWidth = w;
            this.viewportHeight = h;
            post(new Runnable() { // from class: com.zcplay.ext.streaming.StreamingMirrorOverlayView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    StreamingMirrorOverlayView.onSizeChanged$lambda$6(this.f$0, w, h);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSizeChanged$lambda$6(StreamingMirrorOverlayView streamingMirrorOverlayView, int i, int i2) {
        if (streamingMirrorOverlayView.destroyed) {
            return;
        }
        streamingMirrorOverlayView.applyVisibilityAndPosition();
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = streamingMirrorOverlayView.floatingWindow;
        if (streamingMirrorFloatingWindowView != null) {
            streamingMirrorFloatingWindowView.onHostViewportChanged(i, i2);
        }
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
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView;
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
        boolean z = this.sessionVisible;
        this.sessionVisible = sessionVisible;
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView2 = this.floatingWindow;
        if (streamingMirrorFloatingWindowView2 != null) {
            streamingMirrorFloatingWindowView2.setVisibility(sessionVisible ? 0 : 8);
        }
        if (z && !sessionVisible) {
            StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView3 = this.floatingWindow;
            if (streamingMirrorFloatingWindowView3 != null) {
                streamingMirrorFloatingWindowView3.onHostPaused();
            }
        } else if (!z && sessionVisible && this.hostResumed && this.expanded && (streamingMirrorFloatingWindowView = this.floatingWindow) != null) {
            streamingMirrorFloatingWindowView.onHostResumed();
        }
        fpReconcileLiveVisual();
        applyVisibilityAndPosition();
        Pair<Integer, Integer> pairLiveOverlaySizePx = liveOverlaySizePx();
        int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView4 = this.floatingWindow;
        if (streamingMirrorFloatingWindowView4 != null) {
            streamingMirrorFloatingWindowView4.onHostViewportChanged(iIntValue, iIntValue2);
        }
        if (sessionVisible && this.hostResumed) {
            fpMaybeSmartReconcileMainFloat();
        }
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

    private final boolean fpVerifyQuickCtrlPrefEnabled() {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorOverlayView streamingMirrorOverlayView = this;
            obj = Result.constructor-impl(Boolean.valueOf(AirPlayPersistence.INSTANCE.loadStreamingMirrorFloatingButton(this.activity)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        Object obj3 = obj;
        if (th2 != null) {
            try {
                Result.Companion companion3 = Result.Companion;
                StreamingMirrorOverlayView streamingMirrorOverlayView2 = this;
                obj2 = Result.constructor-impl(Boolean.valueOf(this.activity.getSharedPreferences("xcertplay_airplay", 0).getBoolean("streaming_mirror_floating_button", true)));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = true;
            }
            Boolean bool = (Boolean) obj2;
            bool.booleanValue();
            obj3 = bool;
        }
        return ((Boolean) obj3).booleanValue();
    }

    private final boolean isButtonAllowedNow() {
        Object obj;
        if (this.destroyed || this.expanded || !this.sessionVisible) {
            return false;
        }
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorOverlayView streamingMirrorOverlayView = this;
            obj = Result.constructor-impl(Boolean.valueOf(AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(this.activity)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (!((Boolean) obj).booleanValue()) {
            if (this.prefs.fpFetchPausedByQuickCtrl()) {
                this.prefs.fpAssignPausedByQuickCtrl(false);
            }
            StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(false);
            return false;
        }
        return fpVerifyQuickCtrlPrefEnabled();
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
        RememberedMirrorButtonPosition rememberedMirrorButtonPositionLoadCustomPosition = this.prefs.loadCustomPosition();
        if (rememberedMirrorButtonPositionLoadCustomPosition == null) {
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
        Pair<Integer, Integer> pairFpLocateRememberedFlipPos = StreamingMirrorFloatingViewKt.fpLocateRememberedFlipPos(rememberedMirrorButtonPositionLoadCustomPosition, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
        int iIntValue6 = ((Number) pairFpLocateRememberedFlipPos.component1()).intValue();
        int iIntValue7 = ((Number) pairFpLocateRememberedFlipPos.component2()).intValue();
        Pair<Integer, Integer> pairComputeDefaultButtonTopLeft = computeDefaultButtonTopLeft(iIntValue, zBooleanValue, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
        return StreamingMirrorFloatingViewKt.fpFlipRectOverlaps(iIntValue6, iIntValue7, iIntValue2, iIntValue3, ((Number) pairComputeDefaultButtonTopLeft.component1()).intValue(), ((Number) pairComputeDefaultButtonTopLeft.component2()).intValue(), iIntValue2, iIntValue3, dp(8));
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
        Object obj;
        if (this.destroyed) {
            return;
        }
        this.hostResumed = true;
        StreamingMirrorPresenterImpl.INSTANCE.registerMainDisplayFloatingHost$ext_streaming_mirror(this);
        if (StreamingMirrorPresenterImpl.INSTANCE.getForceClearQuickPauseOnHost$ext_streaming_mirror()) {
            StreamingMirrorPresenterImpl.INSTANCE.setForceClearQuickPauseOnHost$ext_streaming_mirror(false);
            this.prefs.fpAssignPausedByQuickCtrl(false);
            StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(false);
        }
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorOverlayView streamingMirrorOverlayView = this;
            obj = Result.constructor-impl(Boolean.valueOf(AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(this.activity)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = false;
        }
        if (!((Boolean) obj).booleanValue()) {
            this.prefs.fpAssignPausedByQuickCtrl(false);
            StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(false);
            if (this.expanded) {
                fpCollapseMainFloatViewport(false);
            }
        } else if (StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            this.prefs.fpAssignPausedByQuickCtrl(false);
            StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(false);
            StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this.floatingWindow;
            if (streamingMirrorFloatingWindowView != null) {
                streamingMirrorFloatingWindowView.onHostResumed();
            }
        } else {
            int iLoadStreamingMirrorDisplayId = AirPlayPersistence.INSTANCE.loadStreamingMirrorDisplayId(this.activity);
            List<StreamingMirrorPresenterImpl.DisplayOption> listListSecondaryDisplays = StreamingMirrorPresenterImpl.INSTANCE.listSecondaryDisplays(this.activity);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListSecondaryDisplays, 10));
            Iterator<T> it = listListSecondaryDisplays.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((StreamingMirrorPresenterImpl.DisplayOption) it.next()).getDisplayId()));
            }
            if (StreamingMirrorPresenterImplKt.resolveMirrorDisplayId(iLoadStreamingMirrorDisplayId, arrayList) == 0) {
                StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(this.prefs.fpFetchPausedByQuickCtrl());
                if (this.expanded) {
                    StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView2 = this.floatingWindow;
                    if (streamingMirrorFloatingWindowView2 != null) {
                        streamingMirrorFloatingWindowView2.onHostResumed();
                    }
                } else {
                    fpMaybeSmartReconcileMainFloat();
                }
            } else {
                if (this.expanded) {
                    fpCollapseMainFloatViewport(false);
                }
                StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(this.prefs.fpFetchPausedByQuickCtrl());
            }
        }
        fpReconcileLiveVisual();
        applyVisibilityAndPosition();
    }

    public final void onHostPause() {
        this.hostResumed = false;
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this.floatingWindow;
        if (streamingMirrorFloatingWindowView != null) {
            streamingMirrorFloatingWindowView.onHostPaused();
        }
    }

    public final boolean onBackPressed() {
        if (!this.expanded) {
            return false;
        }
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this.floatingWindow;
        if (streamingMirrorFloatingWindowView != null && streamingMirrorFloatingWindowView.fpExitCompleteSurfaceIfLive()) {
            return true;
        }
        fpCollapseMainFloatViewport(!StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror());
        return true;
    }

    public final void onHostDestroy() {
        this.destroyed = true;
        this.hostResumed = false;
        this.isDraggingButton = false;
        StreamingMirrorPresenterImpl.INSTANCE.unregisterMainDisplayFloatingHost$ext_streaming_mirror(this);
        if (this.expanded) {
            fpCollapseMainFloatViewport(false);
        }
        StreamingMirrorPresenterImpl.INSTANCE.removeStateListener(this.stateListener);
        this.uiHandler.removeCallbacksAndMessages(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.hostResumed = false;
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this.floatingWindow;
        if (streamingMirrorFloatingWindowView != null) {
            streamingMirrorFloatingWindowView.onHostPaused();
        }
        this.uiHandler.removeCallbacks(this.longPressDragRunnable);
        this.isDraggingButton = false;
        this.button.setDragging(false);
        if (this.destroyed) {
            StreamingMirrorPresenterImpl.INSTANCE.unregisterMainDisplayFloatingHost$ext_streaming_mirror(this);
            StreamingMirrorPresenterImpl.INSTANCE.removeStateListener(this.stateListener);
            this.uiHandler.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.shilapi.xcertplay.StreamingMirrorPresenterImpl.MainDisplayFloatingHost
    public boolean openOrUpdateMainFloatingWindow(String cameraId, float cropScale, boolean horizontalFlip, int rotationDegrees, boolean fillMode) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (!isHostReadyForMainFloating()) {
            return false;
        }
        this.prefs.fpAssignPausedByQuickCtrl(false);
        StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(false);
        StreamingMirrorPresenterImpl.INSTANCE.setForceClearQuickPauseOnHost$ext_streaming_mirror(false);
        fpExpandOrPatchMainFloatViewport(cameraId, cropScale, horizontalFlip, rotationDegrees, fillMode);
        return this.expanded;
    }

    @Override // com.shilapi.xcertplay.StreamingMirrorPresenterImpl.MainDisplayFloatingHost
    public void closeMainFloatingWindow(boolean markPaused) {
        if (this.expanded) {
            fpCollapseMainFloatViewport(markPaused);
        }
    }

    @Override // com.shilapi.xcertplay.StreamingMirrorPresenterImpl.MainDisplayFloatingHost
    public void releaseLocalCameraForSecondary() {
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this.floatingWindow;
        if (streamingMirrorFloatingWindowView != null) {
            streamingMirrorFloatingWindowView.fpHoldNativeLensForSub();
        }
    }

    @Override // com.shilapi.xcertplay.StreamingMirrorPresenterImpl.MainDisplayFloatingHost
    public void updateMainFloatingTransform(float cropScale, boolean horizontalFlip, int rotationDegrees, boolean fillMode) {
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this.floatingWindow;
        if (streamingMirrorFloatingWindowView != null) {
            streamingMirrorFloatingWindowView.fpCommitPresentation(cropScale, horizontalFlip, rotationDegrees, fillMode);
        }
    }

    @Override // com.shilapi.xcertplay.StreamingMirrorPresenterImpl.MainDisplayFloatingHost
    public void switchMainFloatingCamera(String cameraId, float cropScale, boolean horizontalFlip) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this.floatingWindow;
        if (streamingMirrorFloatingWindowView != null) {
            streamingMirrorFloatingWindowView.fpSwitchLens(cameraId, cropScale, horizontalFlip);
        }
    }

    @Override // com.shilapi.xcertplay.StreamingMirrorPresenterImpl.MainDisplayFloatingHost
    public boolean isMainFloatingWindowShowing() {
        return (!this.expanded || this.floatingWindow == null || this.destroyed) ? false : true;
    }

    @Override // com.shilapi.xcertplay.StreamingMirrorPresenterImpl.MainDisplayFloatingHost
    public boolean isHostReadyForMainFloating() {
        return !this.destroyed && this.hostResumed && this.sessionVisible && isAttachedToWindow() && !this.activity.isFinishing() && !this.activity.isDestroyed();
    }

    private final void fpMaybeSmartReconcileMainFloat() {
        Object obj;
        if (isHostReadyForMainFloating()) {
            try {
                Result.Companion companion = Result.Companion;
                StreamingMirrorOverlayView streamingMirrorOverlayView = this;
                obj = Result.constructor-impl(Boolean.valueOf(AirPlayPersistence.INSTANCE.loadStreamingMirrorEnabled(this.activity)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = false;
            }
            if (!((Boolean) obj).booleanValue()) {
                if (this.expanded) {
                    fpCollapseMainFloatViewport(false);
                    return;
                }
                return;
            }
            List<StreamingMirrorPresenterImpl.DisplayOption> listListSecondaryDisplays = StreamingMirrorPresenterImpl.INSTANCE.listSecondaryDisplays(this.activity);
            int iLoadStreamingMirrorDisplayId = AirPlayPersistence.INSTANCE.loadStreamingMirrorDisplayId(this.activity);
            List<StreamingMirrorPresenterImpl.DisplayOption> list = listListSecondaryDisplays;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((StreamingMirrorPresenterImpl.DisplayOption) it.next()).getDisplayId()));
            }
            if (StreamingMirrorPresenterImplKt.resolveMirrorDisplayId(iLoadStreamingMirrorDisplayId, arrayList) != 0 || StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror() || this.prefs.fpFetchPausedByQuickCtrl() || StreamingMirrorPresenterImpl.INSTANCE.getPausedByQuickToggle$ext_streaming_mirror() || !StreamingMirrorPresenterImpl.INSTANCE.hasCameraPermission(this.activity)) {
                return;
            }
            String strFpLocateBestLensUid = fpLocateBestLensUid();
            if (StringsKt.isBlank(strFpLocateBestLensUid)) {
                return;
            }
            if (StringsKt.isBlank(AirPlayPersistence.INSTANCE.loadStreamingMirrorCameraId(this.activity))) {
                AirPlayPersistence.INSTANCE.saveStreamingMirrorCameraId(this.activity, strFpLocateBestLensUid);
            }
            StreamingMirrorPresenterImpl.INSTANCE.setMainFloatingPending$ext_streaming_mirror(false);
            fpExpandOrPatchMainFloatViewport(strFpLocateBestLensUid, AirPlayPersistence.INSTANCE.loadStreamingMirrorCropScale(this.activity), AirPlayPersistence.INSTANCE.loadStreamingMirrorFlip(this.activity), StreamingMirrorPresenterImpl.INSTANCE.loadRotationDegrees$ext_streaming_mirror(this.activity), StreamingMirrorPresenterImpl.INSTANCE.loadFillMode$ext_streaming_mirror(this.activity));
        }
    }

    private final void fpExpandOrPatchMainFloatViewport(String str, float f, boolean z, int i, boolean z2) {
        if (this.destroyed) {
            return;
        }
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this.floatingWindow;
        if (this.expanded && streamingMirrorFloatingWindowView != null) {
            streamingMirrorFloatingWindowView.setVisibility(this.sessionVisible ? 0 : 8);
            streamingMirrorFloatingWindowView.startOrUpdateLive(str, f, z, i, z2);
            fpReconcileLiveVisual();
            applyVisibilityAndPosition();
            return;
        }
        this.expanded = true;
        this.button.setVisibility(8);
        Pair<Integer, Integer> pairLiveOverlaySizePx = liveOverlaySizePx();
        int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
        StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView2 = new StreamingMirrorFloatingWindowView(this.activity, this.windowBoundsStore, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorOverlayView$$ExternalSyntheticLambda2
            public final Object invoke() {
                return StreamingMirrorOverlayView.expandOrUpdateMainFloatingWindow$lambda$27(this.f$0);
            }
        }, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorOverlayView$$ExternalSyntheticLambda3
            public final Object invoke() {
                return StreamingMirrorOverlayView.expandOrUpdateMainFloatingWindow$lambda$28(this.f$0);
            }
        });
        this.floatingWindow = streamingMirrorFloatingWindowView2;
        streamingMirrorFloatingWindowView2.setVisibility(this.sessionVisible ? 0 : 8);
        addView(streamingMirrorFloatingWindowView2, new FrameLayout.LayoutParams(-2, -2));
        streamingMirrorFloatingWindowView2.applyInitialBounds(iIntValue, iIntValue2);
        streamingMirrorFloatingWindowView2.startOrUpdateLive(str, f, z, i, z2);
        StreamingMirrorPresenterImpl.INSTANCE.notifyMainFloatingStateChanged$ext_streaming_mirror();
        fpReconcileLiveVisual();
        applyVisibilityAndPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit expandOrUpdateMainFloatingWindow$lambda$27(StreamingMirrorOverlayView streamingMirrorOverlayView) {
        streamingMirrorOverlayView.host.notifySettingsChanged();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit expandOrUpdateMainFloatingWindow$lambda$28(StreamingMirrorOverlayView streamingMirrorOverlayView) {
        streamingMirrorOverlayView.fpCollapseMainFloatViewport(!StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror());
        return Unit.INSTANCE;
    }

    private final void fpCollapseMainFloatViewport(boolean z) {
        if (this.expanded) {
            this.expanded = false;
            StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this.floatingWindow;
            this.floatingWindow = null;
            if (streamingMirrorFloatingWindowView != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    StreamingMirrorOverlayView streamingMirrorOverlayView = this;
                    streamingMirrorFloatingWindowView.destroy();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion3 = Result.Companion;
                    StreamingMirrorOverlayView streamingMirrorOverlayView2 = this;
                    removeView(streamingMirrorFloatingWindowView);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }
            if (z) {
                this.prefs.fpAssignPausedByQuickCtrl(true);
                StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(true);
            }
            StreamingMirrorPresenterImpl.INSTANCE.notifyMainFloatingStateChanged$ext_streaming_mirror();
            if (this.destroyed) {
                return;
            }
            fpReconcileLiveVisual();
            applyVisibilityAndPosition();
        }
    }

    private final String fpLocateBestLensUid() {
        Object next;
        List<StreamingMirrorPresenterImpl.CameraOption> listListCameras = StreamingMirrorPresenterImpl.INSTANCE.listCameras(this.activity);
        String strLoadStreamingMirrorCameraId = AirPlayPersistence.INSTANCE.loadStreamingMirrorCameraId(this.activity);
        List<StreamingMirrorPresenterImpl.CameraOption> list = listListCameras;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    strLoadStreamingMirrorCameraId = null;
                    break;
                }
            } while (!Intrinsics.areEqual(((StreamingMirrorPresenterImpl.CameraOption) it.next()).getId(), strLoadStreamingMirrorCameraId));
        } else {
            strLoadStreamingMirrorCameraId = null;
            break;
        }
        if (strLoadStreamingMirrorCameraId == null) {
            Iterator<T> it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((StreamingMirrorPresenterImpl.CameraOption) next).getFacing() != StreamingMirrorPresenterImpl.CameraFacing.BACK);
            StreamingMirrorPresenterImpl.CameraOption cameraOption = (StreamingMirrorPresenterImpl.CameraOption) next;
            strLoadStreamingMirrorCameraId = cameraOption != null ? cameraOption.getId() : null;
            if (strLoadStreamingMirrorCameraId == null) {
                StreamingMirrorPresenterImpl.CameraOption cameraOption2 = (StreamingMirrorPresenterImpl.CameraOption) CollectionsKt.firstOrNull(listListCameras);
                String id = cameraOption2 != null ? cameraOption2.getId() : null;
                return id == null ? "" : id;
            }
        }
        return strLoadStreamingMirrorCameraId;
    }

    private final void installButtonDragHandler() {
        this.button.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.streaming.StreamingMirrorOverlayView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return StreamingMirrorOverlayView.installButtonDragHandler$lambda$37(this.f$0, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installButtonDragHandler$lambda$37(StreamingMirrorOverlayView streamingMirrorOverlayView, View view, MotionEvent motionEvent) {
        int iDp;
        Integer num;
        int iDp2;
        if (streamingMirrorOverlayView.destroyed) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            streamingMirrorOverlayView.downRawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            streamingMirrorOverlayView.downRawY = rawY;
            streamingMirrorOverlayView.lastRawX = streamingMirrorOverlayView.downRawX;
            streamingMirrorOverlayView.lastRawY = rawY;
            streamingMirrorOverlayView.movedBeforeLongPress = false;
            streamingMirrorOverlayView.isDraggingButton = false;
            view.setPressed(true);
            streamingMirrorOverlayView.uiHandler.removeCallbacks(streamingMirrorOverlayView.longPressDragRunnable);
            streamingMirrorOverlayView.uiHandler.postDelayed(streamingMirrorOverlayView.longPressDragRunnable, 350L);
            return true;
        }
        if (actionMasked == 1) {
            streamingMirrorOverlayView.uiHandler.removeCallbacks(streamingMirrorOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (streamingMirrorOverlayView.isDraggingButton) {
                streamingMirrorOverlayView.finishButtonDrag(true);
            } else if (!streamingMirrorOverlayView.movedBeforeLongPress) {
                view.performClick();
            }
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return false;
            }
            streamingMirrorOverlayView.uiHandler.removeCallbacks(streamingMirrorOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (streamingMirrorOverlayView.isDraggingButton) {
                streamingMirrorOverlayView.finishButtonDrag(false);
            }
            return true;
        }
        streamingMirrorOverlayView.lastRawX = motionEvent.getRawX();
        streamingMirrorOverlayView.lastRawY = motionEvent.getRawY();
        if (!streamingMirrorOverlayView.isDraggingButton) {
            Integer numValueOf = Integer.valueOf(view.getWidth());
            num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (((float) Math.hypot(streamingMirrorOverlayView.lastRawX - streamingMirrorOverlayView.downRawX, streamingMirrorOverlayView.lastRawY - streamingMirrorOverlayView.downRawY)) > Math.max(ViewConfiguration.get(streamingMirrorOverlayView.activity).getScaledTouchSlop(), Math.max((num != null ? num.intValue() : streamingMirrorOverlayView.dp(70)) * 0.14f, 18.0f))) {
                streamingMirrorOverlayView.movedBeforeLongPress = true;
                streamingMirrorOverlayView.uiHandler.removeCallbacks(streamingMirrorOverlayView.longPressDragRunnable);
                view.setPressed(false);
            }
            return true;
        }
        int iRoundToInt = MathKt.roundToInt(streamingMirrorOverlayView.lastRawX - streamingMirrorOverlayView.dragStartRawX);
        int iRoundToInt2 = MathKt.roundToInt(streamingMirrorOverlayView.lastRawY - streamingMirrorOverlayView.dragStartRawY);
        Pair<Integer, Integer> pairLiveOverlaySizePx = streamingMirrorOverlayView.liveOverlaySizePx();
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
            iDp = layoutParams != null ? layoutParams.width : streamingMirrorOverlayView.dp(70);
        }
        Integer numValueOf3 = Integer.valueOf(view.getHeight());
        num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
        if (num != null) {
            iDp2 = num.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            iDp2 = layoutParams2 != null ? layoutParams2.height : streamingMirrorOverlayView.dp(70);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - iDp, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2 - iDp2, 0);
        int iCoerceIn = RangesKt.coerceIn(streamingMirrorOverlayView.dragStartLeftPx + iRoundToInt, 0, iCoerceAtLeast);
        int iCoerceIn2 = RangesKt.coerceIn(streamingMirrorOverlayView.dragStartTopPx + iRoundToInt2, 0, iCoerceAtLeast2);
        streamingMirrorOverlayView.currentDragLeftPx = iCoerceIn;
        streamingMirrorOverlayView.currentDragTopPx = iCoerceIn2;
        streamingMirrorOverlayView.applyAbsoluteButtonPosition(iDp, iDp2, iCoerceIn, iCoerceIn2);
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
            StreamingMirrorOverlayView streamingMirrorOverlayView = this;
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
            this.prefs.saveCustomPosition(iCoerceIn, iCoerceIn2, iIntValue, iIntValue2, i, i2);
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
        StreamingMirrorButtonView streamingMirrorButtonView = this.button;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(btnW, btnH, 51);
        layoutParams3.leftMargin = leftPx;
        layoutParams3.topMargin = topPx;
        layoutParams3.rightMargin = 0;
        layoutParams3.bottomMargin = 0;
        streamingMirrorButtonView.setLayoutParams(layoutParams3);
    }

    private final void fpReconcileLiveVisual() {
        this.button.setActive(StreamingMirrorPresenterImpl.INSTANCE.isActiveOrStarting());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0079  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    private final Pair<Integer, Boolean> resolveFallbackDockAnchor() {
        Object obj;
        Object obj2;
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorOverlayView streamingMirrorOverlayView = this;
            obj = Result.constructor-impl(Boolean.valueOf(AirPlayPersistence.INSTANCE.loadRightHandDrive(this.activity)));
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
            StreamingMirrorOverlayView streamingMirrorOverlayView2 = this;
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
        RememberedMirrorButtonPosition rememberedMirrorButtonPositionLoadCustomPosition = this.prefs.loadCustomPosition();
        if (rememberedMirrorButtonPositionLoadCustomPosition != null) {
            Pair<Integer, Integer> pairFpLocateRememberedFlipPos = StreamingMirrorFloatingViewKt.fpLocateRememberedFlipPos(rememberedMirrorButtonPositionLoadCustomPosition, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
            applyAbsoluteButtonPosition(iIntValue2, iIntValue3, ((Number) pairFpLocateRememberedFlipPos.component1()).intValue(), ((Number) pairFpLocateRememberedFlipPos.component2()).intValue());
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
                StreamingMirrorButtonView streamingMirrorButtonView = this.button;
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iIntValue2, iIntValue3, i);
                layoutParams3.leftMargin = i2;
                layoutParams3.topMargin = iDp;
                layoutParams3.rightMargin = iDp2;
                layoutParams3.bottomMargin = i3;
                streamingMirrorButtonView.setLayoutParams(layoutParams3);
            }
        }
        this.button.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fpFlipFlip() {
        if (this.destroyed) {
            return;
        }
        List<StreamingMirrorPresenterImpl.DisplayOption> listListSecondaryDisplays = StreamingMirrorPresenterImpl.INSTANCE.listSecondaryDisplays(this.activity);
        int iLoadStreamingMirrorDisplayId = AirPlayPersistence.INSTANCE.loadStreamingMirrorDisplayId(this.activity);
        List<StreamingMirrorPresenterImpl.DisplayOption> list = listListSecondaryDisplays;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((StreamingMirrorPresenterImpl.DisplayOption) it.next()).getDisplayId()));
        }
        int iResolveMirrorDisplayId = StreamingMirrorPresenterImplKt.resolveMirrorDisplayId(iLoadStreamingMirrorDisplayId, arrayList);
        if (iResolveMirrorDisplayId == 0) {
            if (!StreamingMirrorPresenterImpl.INSTANCE.hasCameraPermission(this.activity)) {
                try {
                    Result.Companion companion = Result.Companion;
                    StreamingMirrorOverlayView streamingMirrorOverlayView = this;
                    this.activity.requestPermissions(new String[]{"android.permission.CAMERA"}, CAMERA_REQ_CODE);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                Activity activity = this.activity;
                Toast.makeText(activity, MirrorLanguageKt.fpFlipChinese(activity) ? "请授予摄像头权限后再点击 S 开启流媒体后视镜" : "Allow camera access, then tap S to turn on the digital mirror.", 0).show();
                fpReconcileLiveVisual();
                return;
            }
            String strFpLocateBestLensUid = fpLocateBestLensUid();
            if (StringsKt.isBlank(strFpLocateBestLensUid)) {
                Activity activity2 = this.activity;
                Toast.makeText(activity2, MirrorLanguageKt.fpFlipChinese(activity2) ? "未检测到可用摄像头" : "No camera available", 0).show();
                fpReconcileLiveVisual();
                return;
            }
            if (StringsKt.isBlank(AirPlayPersistence.INSTANCE.loadStreamingMirrorCameraId(this.activity))) {
                AirPlayPersistence.INSTANCE.saveStreamingMirrorCameraId(this.activity, strFpLocateBestLensUid);
            }
            if (iLoadStreamingMirrorDisplayId < 0) {
                AirPlayPersistence.INSTANCE.saveStreamingMirrorDisplayId(this.activity, 0);
            }
            this.prefs.fpAssignPausedByQuickCtrl(false);
            StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(false);
            AirPlayPersistence.INSTANCE.saveStreamingMirrorEnabled(this.activity, true);
            fpExpandOrPatchMainFloatViewport(strFpLocateBestLensUid, AirPlayPersistence.INSTANCE.loadStreamingMirrorCropScale(this.activity), AirPlayPersistence.INSTANCE.loadStreamingMirrorFlip(this.activity), StreamingMirrorPresenterImpl.INSTANCE.loadRotationDegrees$ext_streaming_mirror(this.activity), StreamingMirrorPresenterImpl.INSTANCE.loadFillMode$ext_streaming_mirror(this.activity));
            this.host.notifySettingsChanged();
            return;
        }
        if (StreamingMirrorPresenterImpl.INSTANCE.isActiveOrStarting()) {
            this.prefs.fpAssignPausedByQuickCtrl(true);
            StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(true);
            StreamingMirrorPresenterImpl.INSTANCE.stop(true);
            fpReconcileLiveVisual();
            Activity activity3 = this.activity;
            Toast.makeText(activity3, MirrorLanguageKt.fpFlipChinese(activity3) ? "已关闭流媒体后视镜" : "Digital mirror off", 0).show();
            return;
        }
        if (!StreamingMirrorPresenterImpl.INSTANCE.hasCameraPermission(this.activity)) {
            try {
                Result.Companion companion3 = Result.Companion;
                StreamingMirrorOverlayView streamingMirrorOverlayView2 = this;
                this.activity.requestPermissions(new String[]{"android.permission.CAMERA"}, CAMERA_REQ_CODE);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th2));
            }
            Activity activity4 = this.activity;
            Toast.makeText(activity4, MirrorLanguageKt.fpFlipChinese(activity4) ? "请授予摄像头权限后再点击 S 开启流媒体后视镜" : "Allow camera access, then tap S to turn on the digital mirror.", 0).show();
            fpReconcileLiveVisual();
            return;
        }
        String strFpLocateBestLensUid2 = fpLocateBestLensUid();
        if (StringsKt.isBlank(strFpLocateBestLensUid2)) {
            Activity activity5 = this.activity;
            Toast.makeText(activity5, MirrorLanguageKt.fpFlipChinese(activity5) ? "未检测到可用摄像头" : "No camera available", 0).show();
            fpReconcileLiveVisual();
            return;
        }
        if (StringsKt.isBlank(AirPlayPersistence.INSTANCE.loadStreamingMirrorCameraId(this.activity))) {
            AirPlayPersistence.INSTANCE.saveStreamingMirrorCameraId(this.activity, strFpLocateBestLensUid2);
        }
        if (iLoadStreamingMirrorDisplayId < 0) {
            AirPlayPersistence.INSTANCE.saveStreamingMirrorDisplayId(this.activity, iResolveMirrorDisplayId);
        }
        this.prefs.fpAssignPausedByQuickCtrl(false);
        StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(false);
        AirPlayPersistence.INSTANCE.saveStreamingMirrorEnabled(this.activity, true);
        if (!StreamingMirrorPresenterImpl.INSTANCE.start(this.activity, strFpLocateBestLensUid2, iResolveMirrorDisplayId, AirPlayPersistence.INSTANCE.loadStreamingMirrorCropScale(this.activity), AirPlayPersistence.INSTANCE.loadStreamingMirrorFlip(this.activity)).getStarted()) {
            this.prefs.fpAssignPausedByQuickCtrl(true);
            StreamingMirrorPresenterImpl.INSTANCE.setPausedByQuickToggle$ext_streaming_mirror(true);
            Activity activity6 = this.activity;
            Toast.makeText(activity6, MirrorLanguageKt.fpFlipChinese(activity6) ? "流媒体后视镜启动失败" : "Could not start the digital mirror", 0).show();
        } else {
            Activity activity7 = this.activity;
            Toast.makeText(activity7, MirrorLanguageKt.fpFlipChinese(activity7) ? "已开启流媒体后视镜" : "Digital mirror on", 0).show();
        }
        fpReconcileLiveVisual();
        this.host.notifySettingsChanged();
    }

    private final int dp(int value) {
        return MathKt.roundToInt(value * currentDensity());
    }

    /* JADX INFO: compiled from: StreamingMirrorFloatingView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/zcplay/ext/streaming/StreamingMirrorOverlayView$Companion;", "", "<init>", "()V", "CAMERA_REQ_CODE", "", "LONG_PRESS_DRAG_MS", "", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
