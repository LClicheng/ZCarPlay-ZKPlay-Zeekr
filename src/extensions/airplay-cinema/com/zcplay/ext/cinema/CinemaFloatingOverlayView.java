package com.zcplay.ext.cinema;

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
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CinemaFloatingOverlayView.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u0000 l2\u00020\u0001:\u0001lB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J(\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001a2\u0006\u0010?\u001a\u00020\u001a2\u0006\u0010@\u001a\u00020\u001aH\u0014J\u001e\u0010A\u001a\u00020;2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u001aJ&\u0010A\u001a\u00020;2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u001aJ.\u0010A\u001a\u00020;2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u001a2\u0006\u0010D\u001a\u00020\u001a2\u0006\u0010E\u001a\u00020\u001aJ.\u0010F\u001a\u00020;2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010G\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007J\u0006\u0010H\u001a\u00020\u001aJ\u0006\u0010I\u001a\u00020\u001aJ\b\u0010J\u001a\u00020;H\u0014J\u0006\u0010K\u001a\u00020;J\u0006\u0010L\u001a\u00020;J\u0006\u0010M\u001a\u00020\u0007J\u0006\u0010N\u001a\u00020;J\b\u0010O\u001a\u00020\u0007H\u0002J\b\u0010P\u001a\u00020;H\u0002J\u0010\u0010Q\u001a\u00020;2\u0006\u0010R\u001a\u00020\u0007H\u0002J\b\u0010S\u001a\u00020;H\u0014J\b\u0010T\u001a\u00020\u0007H\u0002J\u001c\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0V2\u0006\u0010W\u001a\u00020\u001aH\u0002J\u0014\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0VH\u0002JD\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0V2\u0006\u0010W\u001a\u00020\u001a2\u0006\u0010Z\u001a\u00020\u00072\u0006\u0010[\u001a\u00020\u001a2\u0006\u0010\\\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020\u001aH\u0002J\u0014\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070VH\u0002J\u0014\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070VH\u0002J\b\u0010a\u001a\u00020\u0007H\u0002J\b\u0010b\u001a\u00020;H\u0002J(\u0010c\u001a\u00020;2\u0006\u0010]\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020\u001a2\u0006\u0010d\u001a\u00020\u001a2\u0006\u0010e\u001a\u00020\u001aH\u0002J\b\u0010f\u001a\u00020;H\u0002J\b\u0010g\u001a\u00020;H\u0002J\u0010\u0010h\u001a\u00020;2\u0006\u0010i\u001a\u00020\u0007H\u0002J\u0010\u0010j\u001a\u00020\u001a2\u0006\u0010k\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00109\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaFloatingOverlayView;", "Landroid/widget/FrameLayout;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "initialNight", "", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Z)V", "hostNight", "sp", "Landroid/content/SharedPreferences;", "prefs", "Lcom/zcplay/ext/cinema/CinemaPrefs;", "posStore", "Lcom/zcplay/ext/cinema/CinemaOverlayPositionStore;", "windowBoundsStore", "Lcom/zcplay/ext/cinema/CinemaWindowBoundsStore;", "uiHandler", "Landroid/os/Handler;", "currentDensity", "", "prefListener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "viewportWidth", "", "viewportHeight", "reservedTopPx", "dockEdgeGravity", "dockRightHandDrive", "dockStackOffsetPx", "dockEdgeInsetPx", "dockButtonSizePx", "hostAnchorProvided", "hostDockSlotProvided", "sessionVisible", "expanded", "destroyed", "floatingWindow", "Lcom/zcplay/ext/cinema/CinemaFloatingWindowView;", "isDraggingButton", "downRawX", "downRawY", "lastRawX", "lastRawY", "dragStartRawX", "dragStartRawY", "dragStartLeftPx", "dragStartTopPx", "currentDragLeftPx", "currentDragTopPx", "movedBeforeLongPress", "longPressDragRunnable", "Ljava/lang/Runnable;", "button", "Lcom/zcplay/ext/cinema/CinemaFloatingButtonView;", "detachStateListener", "Lkotlin/Function0;", "", "onSizeChanged", "w", "h", "oldw", "oldh", "onHostDockAnchorChanged", "rightHandDrive", "stackOffsetPx", "edgeInsetPx", "buttonSizePx", "onHostLayoutChanged", "darkMode", "floatingButtonWidthPx", "floatingButtonHeightPx", "onAttachedToWindow", "onHostResume", "onHostPause", "onBackPressed", "onHostDestroy", "autoExpandForIncomingCast", "expandFloatingWindow", "collapseFloatingWindow", "stopPlayback", "onDetachedFromWindow", "isButtonAllowedNow", "resolvedButtonSizePx", "Lkotlin/Pair;", "edge", "liveOverlaySizePx", "computeDefaultButtonTopLeft", "rhd", "liveW", "liveH", "btnW", "btnH", "resolveActiveDockAnchor", "resolveFallbackDockAnchor", "occupiesDefaultDockSlot", "applyVisibilityAndPosition", "applyAbsoluteButtonPosition", "left", "top", "installButtonDragHandler", "enterButtonDragMode", "finishButtonDrag", "savePosition", "dp", "value", "Companion", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CinemaFloatingOverlayView extends FrameLayout {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long LONG_PRESS_DRAG_MS = 350;
    private final Activity activity;
    private final CinemaFloatingButtonView button;
    private int currentDragLeftPx;
    private int currentDragTopPx;
    private boolean destroyed;
    private Function0<Unit> detachStateListener;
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
    private CinemaFloatingWindowView floatingWindow;
    private final PluginRuntimeHost host;
    private boolean hostAnchorProvided;
    private boolean hostDockSlotProvided;
    private boolean hostNight;
    private boolean isDraggingButton;
    private float lastRawX;
    private float lastRawY;
    private final Runnable longPressDragRunnable;
    private boolean movedBeforeLongPress;
    private final CinemaOverlayPositionStore posStore;
    private final SharedPreferences.OnSharedPreferenceChangeListener prefListener;
    private final CinemaPrefs prefs;
    private int reservedTopPx;
    private boolean sessionVisible;
    private final SharedPreferences sp;
    private final Handler uiHandler;
    private int viewportHeight;
    private int viewportWidth;
    private final CinemaWindowBoundsStore windowBoundsStore;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CinemaFloatingOverlayView(Activity activity, PluginRuntimeHost pluginRuntimeHost, boolean z) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        this.hostNight = z;
        SharedPreferences sharedPreferencesPluginPreferences = pluginRuntimeHost.pluginPreferences(AirPlayCinemaExtensionPlugin.EXTENSION_ID);
        this.sp = sharedPreferencesPluginPreferences;
        this.prefs = new CinemaPrefs(sharedPreferencesPluginPreferences);
        this.posStore = new CinemaOverlayPositionStore(sharedPreferencesPluginPreferences);
        this.windowBoundsStore = new CinemaWindowBoundsStore(sharedPreferencesPluginPreferences);
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.prefListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda6
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                CinemaFloatingOverlayView.prefListener$lambda$1(this.f$0, sharedPreferences, str);
            }
        };
        this.reservedTopPx = dp(12);
        this.dockEdgeGravity = 3;
        this.dockStackOffsetPx = dp(129);
        this.sessionVisible = true;
        this.longPressDragRunnable = new Runnable() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.enterButtonDragMode();
            }
        };
        CinemaFloatingButtonView cinemaFloatingButtonView = new CinemaFloatingButtonView(activity);
        this.button = cinemaFloatingButtonView;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        setFocusable(false);
        cinemaFloatingButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CinemaFloatingOverlayView._init_$lambda$4(this.f$0, view);
            }
        });
        installButtonDragHandler();
        Pair<Integer, Integer> pairPreferredSizePx = cinemaFloatingButtonView.preferredSizePx();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((Number) pairPreferredSizePx.component1()).intValue(), ((Number) pairPreferredSizePx.component2()).intValue(), 51);
        layoutParams.leftMargin = dp(12);
        layoutParams.topMargin = this.reservedTopPx;
        Unit unit = Unit.INSTANCE;
        addView(cinemaFloatingButtonView, layoutParams);
        try {
            Result.Companion companion = Result.Companion;
            CinemaFloatingOverlayView cinemaFloatingOverlayView = this;
            this.sp.registerOnSharedPreferenceChangeListener(this.prefListener);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.detachStateListener = CinemaSessionController.INSTANCE.addStateListener(new Function1() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return CinemaFloatingOverlayView._init_$lambda$7(this.f$0, (CinemaUiState) obj);
            }
        });
        CinemaSessionController.INSTANCE.registerHostActivity(this.activity);
        CinemaSessionController.INSTANCE.fpEnrollFloatSmartExpandProc(this, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda10
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.fpSmartExpandForIncomingMirror());
            }
        });
        applyVisibilityAndPosition();
    }

    private final float currentDensity() {
        return RangesKt.coerceAtLeast(getResources().getDisplayMetrics().density, 0.75f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prefListener$lambda$1(final CinemaFloatingOverlayView cinemaFloatingOverlayView, SharedPreferences sharedPreferences, String str) {
        cinemaFloatingOverlayView.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CinemaFloatingOverlayView.prefListener$lambda$1$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prefListener$lambda$1$lambda$0(CinemaFloatingOverlayView cinemaFloatingOverlayView) {
        if (cinemaFloatingOverlayView.destroyed) {
            return;
        }
        cinemaFloatingOverlayView.applyVisibilityAndPosition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$4(CinemaFloatingOverlayView cinemaFloatingOverlayView, View view) {
        if (cinemaFloatingOverlayView.destroyed) {
            return;
        }
        cinemaFloatingOverlayView.button.animate().cancel();
        cinemaFloatingOverlayView.button.setScaleX(0.91f);
        cinemaFloatingOverlayView.button.setScaleY(0.91f);
        cinemaFloatingOverlayView.button.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(cinemaFloatingOverlayView.button.performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        cinemaFloatingOverlayView.fpExpandFloatViewport();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$7(CinemaFloatingOverlayView cinemaFloatingOverlayView, CinemaUiState cinemaUiState) {
        Intrinsics.checkNotNullParameter(cinemaUiState, "state");
        if (!cinemaFloatingOverlayView.destroyed) {
            cinemaFloatingOverlayView.button.setActive(cinemaUiState.getMode() != CinemaMode.IDLE || cinemaUiState.fpFetchSubPresentationPanelUid() > 0);
        }
        return Unit.INSTANCE;
    }

    @Override // android.view.View
    protected void onSizeChanged(final int w, final int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (!(w == oldw && h == oldh) && w > 0 && h > 0) {
            this.viewportWidth = w;
            this.viewportHeight = h;
            post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    CinemaFloatingOverlayView.onSizeChanged$lambda$9(this.f$0, w, h);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSizeChanged$lambda$9(CinemaFloatingOverlayView cinemaFloatingOverlayView, int i, int i2) {
        if (cinemaFloatingOverlayView.destroyed) {
            return;
        }
        cinemaFloatingOverlayView.applyVisibilityAndPosition();
        CinemaFloatingWindowView cinemaFloatingWindowView = cinemaFloatingOverlayView.floatingWindow;
        if (cinemaFloatingWindowView != null) {
            cinemaFloatingWindowView.onHostViewportChanged(i, i2);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onHostLayoutChanged(int viewportWidth, int viewportHeight, int reservedTopPx, boolean darkMode, boolean sessionVisible) throws NoWhenBranchMatchedException {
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
        boolean z = sessionVisible && !this.sessionVisible;
        this.sessionVisible = sessionVisible;
        if (z) {
            post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    CinemaFloatingOverlayView.onHostLayoutChanged$lambda$10(this.f$0);
                }
            });
        }
        this.hostNight = darkMode;
        CinemaFloatingWindowView cinemaFloatingWindowView = this.floatingWindow;
        if (cinemaFloatingWindowView != null) {
            cinemaFloatingWindowView.updateAppearance(darkMode);
        }
        applyVisibilityAndPosition();
        Pair<Integer, Integer> pairLiveOverlaySizePx = liveOverlaySizePx();
        int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
        CinemaFloatingWindowView cinemaFloatingWindowView2 = this.floatingWindow;
        if (cinemaFloatingWindowView2 != null) {
            cinemaFloatingWindowView2.onHostViewportChanged(iIntValue, iIntValue2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onHostLayoutChanged$lambda$10(CinemaFloatingOverlayView cinemaFloatingOverlayView) {
        CinemaSessionController.INSTANCE.fpOnFloatPeerPrimed(cinemaFloatingOverlayView);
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

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new Runnable() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CinemaFloatingOverlayView.onAttachedToWindow$lambda$11(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onAttachedToWindow$lambda$11(CinemaFloatingOverlayView cinemaFloatingOverlayView) {
        CinemaSessionController.INSTANCE.fpOnFloatPeerPrimed(cinemaFloatingOverlayView);
    }

    public final void onHostResume() {
        if (this.destroyed) {
            return;
        }
        CinemaSessionController.INSTANCE.registerHostActivity(this.activity);
        CinemaSessionController.INSTANCE.fpEnrollFloatSmartExpandProc(this, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda11
            public final Object invoke() {
                return Boolean.valueOf(this.f$0.fpSmartExpandForIncomingMirror());
            }
        });
        CinemaFloatingWindowView cinemaFloatingWindowView = this.floatingWindow;
        if (cinemaFloatingWindowView != null) {
            cinemaFloatingWindowView.onHostResume();
        }
        CinemaUiState uiState = CinemaSessionController.INSTANCE.getUiState();
        this.button.setActive(uiState.getMode() != CinemaMode.IDLE || uiState.fpFetchSubPresentationPanelUid() > 0);
        applyVisibilityAndPosition();
    }

    public final void onHostPause() {
        CinemaSessionController.INSTANCE.fpWithdrawFloatSmartExpandProc(this);
    }

    public final boolean onBackPressed() {
        CinemaFloatingWindowView cinemaFloatingWindowView = this.floatingWindow;
        if (cinemaFloatingWindowView != null && cinemaFloatingWindowView.fpRecoverIfCompleteSurface()) {
            return true;
        }
        if (!this.expanded) {
            return false;
        }
        fpCollapseFloatViewport(!CinemaSessionController.INSTANCE.fpVerifySubPresentationLive());
        return true;
    }

    public final void onHostDestroy() {
        this.destroyed = true;
        this.isDraggingButton = false;
        CinemaSessionController.INSTANCE.fpWithdrawFloatSmartExpandProc(this);
        if (this.expanded) {
            fpCollapseFloatViewport(true ^ CinemaSessionController.INSTANCE.fpVerifySubPresentationLive());
        }
        CinemaSessionController.INSTANCE.fpOnPeerActivityDestroyed(this.activity);
        try {
            Result.Companion companion = Result.Companion;
            CinemaFloatingOverlayView cinemaFloatingOverlayView = this;
            this.sp.unregisterOnSharedPreferenceChangeListener(this.prefListener);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        Function0<Unit> function0 = this.detachStateListener;
        if (function0 != null) {
            function0.invoke();
        }
        this.detachStateListener = null;
        this.uiHandler.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean fpSmartExpandForIncomingMirror() {
        if (this.destroyed || !this.prefs.getOverlayEnabled() || !this.sessionVisible || !isShown() || !isAttachedToWindow() || this.activity.isFinishing() || this.activity.isDestroyed()) {
            return false;
        }
        if (!this.expanded) {
            fpExpandFloatViewport();
        }
        return this.expanded;
    }

    private final void fpExpandFloatViewport() {
        if (this.destroyed || this.expanded) {
            return;
        }
        this.expanded = true;
        this.button.setVisibility(8);
        CinemaSessionController.INSTANCE.registerHostActivity(this.activity);
        Pair<Integer, Integer> pairLiveOverlaySizePx = liveOverlaySizePx();
        int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
        CinemaFloatingWindowView cinemaFloatingWindowView = new CinemaFloatingWindowView(this.activity, this.windowBoundsStore, this.hostNight, new Function0() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda0
            public final Object invoke() {
                return CinemaFloatingOverlayView.expandFloatingWindow$lambda$14(this.f$0);
            }
        });
        this.floatingWindow = cinemaFloatingWindowView;
        addView(cinemaFloatingWindowView, new FrameLayout.LayoutParams(-2, -2));
        cinemaFloatingWindowView.applyInitialBounds(iIntValue, iIntValue2);
        CinemaSessionController.INSTANCE.fpOnFloatLayerOpened();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit expandFloatingWindow$lambda$14(CinemaFloatingOverlayView cinemaFloatingOverlayView) {
        cinemaFloatingOverlayView.fpCollapseFloatViewport(CinemaSessionController.INSTANCE.getUiState().fpFetchLivePanelUid() <= 0);
        return Unit.INSTANCE;
    }

    private final void fpCollapseFloatViewport(boolean z) {
        if (this.expanded) {
            this.expanded = false;
            CinemaFloatingWindowView cinemaFloatingWindowView = this.floatingWindow;
            this.floatingWindow = null;
            if (cinemaFloatingWindowView != null) {
                try {
                    Result.Companion companion = Result.Companion;
                    CinemaFloatingOverlayView cinemaFloatingOverlayView = this;
                    cinemaFloatingWindowView.destroy();
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion3 = Result.Companion;
                    CinemaFloatingOverlayView cinemaFloatingOverlayView2 = this;
                    removeView(cinemaFloatingWindowView);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th2));
                }
            }
            CinemaSessionController.INSTANCE.fpOnFloatLayerClosed(z);
            if (this.destroyed) {
                return;
            }
            applyVisibilityAndPosition();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CinemaSessionController.INSTANCE.fpWithdrawFloatSmartExpandProc(this);
        this.uiHandler.removeCallbacks(this.longPressDragRunnable);
        this.isDraggingButton = false;
        this.button.setDragging(false);
        if (this.destroyed) {
            try {
                Result.Companion companion = Result.Companion;
                CinemaFloatingOverlayView cinemaFloatingOverlayView = this;
                this.sp.unregisterOnSharedPreferenceChangeListener(this.prefListener);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            Function0<Unit> function0 = this.detachStateListener;
            if (function0 != null) {
                function0.invoke();
            }
            this.detachStateListener = null;
            this.uiHandler.removeCallbacksAndMessages(null);
        }
    }

    private final boolean isButtonAllowedNow() {
        return !this.destroyed && !this.expanded && this.sessionVisible && this.prefs.getOverlayEnabled();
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

    private final Pair<Integer, Integer> computeDefaultButtonTopLeft(int edge, boolean rhd, int liveW, int liveH, int btnW, int btnH) {
        int iCoerceIn;
        int iDp;
        Integer numValueOf;
        int iDp2 = dp(4);
        boolean z = this.hostDockSlotProvided;
        if (z) {
            iCoerceIn = this.dockStackOffsetPx;
        } else if (edge == 80) {
            iCoerceIn = this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx;
        } else {
            iCoerceIn = this.hostAnchorProvided ? this.dockStackOffsetPx : this.reservedTopPx;
        }
        if (!z || (iDp = this.dockEdgeInsetPx) <= 0) {
            if (edge == 80) {
                iDp = dp(98);
            } else {
                iDp = dp(16);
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
                iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf3.intValue());
            }
            int i = liveW - btnW;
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
        if (edge == 80) {
            int i2 = liveW - btnW;
            Integer numValueOf5 = Integer.valueOf(i2);
            numValueOf5.intValue();
            if (liveW <= 0) {
                numValueOf5 = null;
            }
            Integer numValueOf6 = numValueOf5 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf5.intValue(), 0)) : null;
            if (numValueOf6 != null) {
                iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf6.intValue());
            }
            int i3 = liveH - btnH;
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
        Integer numValueOf8 = Integer.valueOf(liveH - btnH);
        numValueOf8.intValue();
        if (liveH <= 0) {
            numValueOf8 = null;
        }
        Integer numValueOf9 = numValueOf8 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf8.intValue(), 0)) : null;
        if (numValueOf9 != null) {
            iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf9.intValue());
        }
        Integer numValueOf10 = Integer.valueOf((liveW - btnW) - iDp2);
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
            CinemaFloatingOverlayView cinemaFloatingOverlayView = this;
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
            CinemaFloatingOverlayView cinemaFloatingOverlayView2 = this;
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

    private final boolean occupiesDefaultDockSlot() {
        if (!this.destroyed && this.sessionVisible && this.prefs.getOverlayEnabled()) {
            RememberedCinemaButtonPosition rememberedCinemaButtonPositionLoadCustomPosition = this.posStore.loadCustomPosition();
            if (rememberedCinemaButtonPositionLoadCustomPosition == null) {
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
            if (iIntValue4 > 0 && iIntValue5 > 0) {
                Pair<Integer, Integer> pairFpLocateRememberedTheaterPos = CinemaFloatingOverlayViewKt.fpLocateRememberedTheaterPos(rememberedCinemaButtonPositionLoadCustomPosition, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
                int iIntValue6 = ((Number) pairFpLocateRememberedTheaterPos.component1()).intValue();
                int iIntValue7 = ((Number) pairFpLocateRememberedTheaterPos.component2()).intValue();
                Pair<Integer, Integer> pairComputeDefaultButtonTopLeft = computeDefaultButtonTopLeft(iIntValue, zBooleanValue, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
                return CinemaFloatingOverlayViewKt.fpTheaterRectOverlaps(iIntValue6, iIntValue7, iIntValue2, iIntValue3, ((Number) pairComputeDefaultButtonTopLeft.component1()).intValue(), ((Number) pairComputeDefaultButtonTopLeft.component2()).intValue(), iIntValue2, iIntValue3, dp(8));
            }
        }
        return false;
    }

    private final void applyVisibilityAndPosition() {
        int iDp;
        int i;
        int i2;
        int i3;
        if (!this.prefs.getOverlayEnabled() && this.expanded) {
            fpCollapseFloatViewport(true);
            return;
        }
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
        RememberedCinemaButtonPosition rememberedCinemaButtonPositionLoadCustomPosition = this.posStore.loadCustomPosition();
        if (rememberedCinemaButtonPositionLoadCustomPosition != null) {
            Pair<Integer, Integer> pairFpLocateRememberedTheaterPos = CinemaFloatingOverlayViewKt.fpLocateRememberedTheaterPos(rememberedCinemaButtonPositionLoadCustomPosition, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
            applyAbsoluteButtonPosition(iIntValue2, iIntValue3, ((Number) pairFpLocateRememberedTheaterPos.component1()).intValue(), ((Number) pairFpLocateRememberedTheaterPos.component2()).intValue());
        } else {
            int iDp2 = dp(4);
            boolean z = this.hostDockSlotProvided;
            int iCoerceIn = (z || this.hostAnchorProvided) ? this.dockStackOffsetPx : this.reservedTopPx;
            if (!z || (iDp = this.dockEdgeInsetPx) <= 0) {
                if (iIntValue == 80) {
                    iDp = dp(98);
                } else {
                    iDp = dp(16);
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
                    iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf4.intValue());
                }
                Integer numValueOf5 = Integer.valueOf((iIntValue4 - iIntValue2) - iDp2);
                numValueOf5.intValue();
                if (iIntValue4 <= 0) {
                    numValueOf5 = null;
                }
                Integer numValueOf6 = numValueOf5 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf5.intValue(), iDp2)) : null;
                if (numValueOf6 != null) {
                    iDp = RangesKt.coerceIn(iDp, iDp2, numValueOf6.intValue());
                }
                i = 53;
                i2 = 0;
                i3 = iDp;
                iDp = 0;
            } else if (iIntValue == 80) {
                Integer numValueOf7 = Integer.valueOf(iIntValue4 - iIntValue2);
                numValueOf7.intValue();
                if (iIntValue4 <= 0) {
                    numValueOf7 = null;
                }
                Integer numValueOf8 = numValueOf7 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf7.intValue(), 0)) : null;
                if (numValueOf8 != null) {
                    iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf8.intValue());
                }
                Integer numValueOf9 = Integer.valueOf((iIntValue5 - iIntValue3) - iDp2);
                numValueOf9.intValue();
                if (iIntValue5 <= 0) {
                    numValueOf9 = null;
                }
                Integer numValueOf10 = numValueOf9 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf9.intValue(), iDp2)) : null;
                if (numValueOf10 != null) {
                    iDp = RangesKt.coerceIn(iDp, iDp2, numValueOf10.intValue());
                }
                if (zBooleanValue) {
                    i = 85;
                    i2 = iDp;
                    i3 = iCoerceIn;
                    iDp = 0;
                    iCoerceIn = 0;
                } else {
                    i = 83;
                    i3 = 0;
                    i2 = iDp;
                    iDp = iCoerceIn;
                    iCoerceIn = 0;
                }
            } else {
                Integer numValueOf11 = Integer.valueOf(iIntValue5 - iIntValue3);
                numValueOf11.intValue();
                if (iIntValue5 <= 0) {
                    numValueOf11 = null;
                }
                Integer numValueOf12 = numValueOf11 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf11.intValue(), 0)) : null;
                if (numValueOf12 != null) {
                    iCoerceIn = RangesKt.coerceIn(iCoerceIn, 0, numValueOf12.intValue());
                }
                Integer numValueOf13 = Integer.valueOf((iIntValue4 - iIntValue2) - iDp2);
                numValueOf13.intValue();
                if (iIntValue4 <= 0) {
                    numValueOf13 = null;
                }
                Integer numValueOf14 = numValueOf13 != null ? Integer.valueOf(RangesKt.coerceAtLeast(numValueOf13.intValue(), iDp2)) : null;
                if (numValueOf14 != null) {
                    iDp = RangesKt.coerceIn(iDp, iDp2, numValueOf14.intValue());
                }
                i = 51;
                i2 = 0;
                i3 = 0;
            }
            ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null || layoutParams2.width != iIntValue2 || layoutParams2.height != iIntValue3 || layoutParams2.gravity != i || layoutParams2.leftMargin != iDp || layoutParams2.topMargin != iCoerceIn || layoutParams2.rightMargin != i3 || layoutParams2.bottomMargin != i2) {
                CinemaFloatingButtonView cinemaFloatingButtonView = this.button;
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iIntValue2, iIntValue3, i);
                layoutParams3.leftMargin = iDp;
                layoutParams3.topMargin = iCoerceIn;
                layoutParams3.rightMargin = i3;
                layoutParams3.bottomMargin = i2;
                cinemaFloatingButtonView.setLayoutParams(layoutParams3);
            }
        }
        this.button.setVisibility(0);
    }

    private final void applyAbsoluteButtonPosition(int btnW, int btnH, int left, int top) {
        ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == btnW && layoutParams2.height == btnH && layoutParams2.gravity == 51 && layoutParams2.leftMargin == left && layoutParams2.topMargin == top && layoutParams2.rightMargin == 0 && layoutParams2.bottomMargin == 0) {
            return;
        }
        CinemaFloatingButtonView cinemaFloatingButtonView = this.button;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(btnW, btnH, 51);
        layoutParams3.leftMargin = left;
        layoutParams3.topMargin = top;
        layoutParams3.rightMargin = 0;
        layoutParams3.bottomMargin = 0;
        cinemaFloatingButtonView.setLayoutParams(layoutParams3);
    }

    private final void installButtonDragHandler() {
        this.button.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.cinema.CinemaFloatingOverlayView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CinemaFloatingOverlayView.installButtonDragHandler$lambda$47(this.f$0, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installButtonDragHandler$lambda$47(CinemaFloatingOverlayView cinemaFloatingOverlayView, View view, MotionEvent motionEvent) {
        int iDp;
        Integer num;
        int iDp2;
        if (cinemaFloatingOverlayView.destroyed) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            cinemaFloatingOverlayView.downRawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            cinemaFloatingOverlayView.downRawY = rawY;
            cinemaFloatingOverlayView.lastRawX = cinemaFloatingOverlayView.downRawX;
            cinemaFloatingOverlayView.lastRawY = rawY;
            cinemaFloatingOverlayView.movedBeforeLongPress = false;
            cinemaFloatingOverlayView.isDraggingButton = false;
            view.setPressed(true);
            cinemaFloatingOverlayView.uiHandler.removeCallbacks(cinemaFloatingOverlayView.longPressDragRunnable);
            cinemaFloatingOverlayView.uiHandler.postDelayed(cinemaFloatingOverlayView.longPressDragRunnable, 350L);
            return true;
        }
        if (actionMasked == 1) {
            cinemaFloatingOverlayView.uiHandler.removeCallbacks(cinemaFloatingOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (cinemaFloatingOverlayView.isDraggingButton) {
                cinemaFloatingOverlayView.finishButtonDrag(true);
            } else if (!cinemaFloatingOverlayView.movedBeforeLongPress) {
                view.performClick();
            }
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return false;
            }
            cinemaFloatingOverlayView.uiHandler.removeCallbacks(cinemaFloatingOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (cinemaFloatingOverlayView.isDraggingButton) {
                cinemaFloatingOverlayView.finishButtonDrag(false);
            }
            return true;
        }
        cinemaFloatingOverlayView.lastRawX = motionEvent.getRawX();
        cinemaFloatingOverlayView.lastRawY = motionEvent.getRawY();
        if (!cinemaFloatingOverlayView.isDraggingButton) {
            Integer numValueOf = Integer.valueOf(view.getWidth());
            num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (((float) Math.hypot(cinemaFloatingOverlayView.lastRawX - cinemaFloatingOverlayView.downRawX, cinemaFloatingOverlayView.lastRawY - cinemaFloatingOverlayView.downRawY)) > Math.max(ViewConfiguration.get(cinemaFloatingOverlayView.activity).getScaledTouchSlop(), Math.max((num != null ? num.intValue() : cinemaFloatingOverlayView.dp(70)) * 0.14f, 18.0f))) {
                cinemaFloatingOverlayView.movedBeforeLongPress = true;
                cinemaFloatingOverlayView.uiHandler.removeCallbacks(cinemaFloatingOverlayView.longPressDragRunnable);
                view.setPressed(false);
            }
            return true;
        }
        int iRoundToInt = MathKt.roundToInt(cinemaFloatingOverlayView.lastRawX - cinemaFloatingOverlayView.dragStartRawX);
        int iRoundToInt2 = MathKt.roundToInt(cinemaFloatingOverlayView.lastRawY - cinemaFloatingOverlayView.dragStartRawY);
        Pair<Integer, Integer> pairLiveOverlaySizePx = cinemaFloatingOverlayView.liveOverlaySizePx();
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
            iDp = layoutParams != null ? layoutParams.width : cinemaFloatingOverlayView.dp(70);
        }
        Integer numValueOf3 = Integer.valueOf(view.getHeight());
        num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
        if (num != null) {
            iDp2 = num.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            iDp2 = layoutParams2 != null ? layoutParams2.height : cinemaFloatingOverlayView.dp(70);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - iDp, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2 - iDp2, 0);
        cinemaFloatingOverlayView.currentDragLeftPx = RangesKt.coerceIn(cinemaFloatingOverlayView.dragStartLeftPx + iRoundToInt, 0, iCoerceAtLeast);
        int iCoerceIn = RangesKt.coerceIn(cinemaFloatingOverlayView.dragStartTopPx + iRoundToInt2, 0, iCoerceAtLeast2);
        cinemaFloatingOverlayView.currentDragTopPx = iCoerceIn;
        cinemaFloatingOverlayView.applyAbsoluteButtonPosition(iDp, iDp2, cinemaFloatingOverlayView.currentDragLeftPx, iCoerceIn);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enterButtonDragMode() {
        int iDp;
        int iDp2;
        if (this.destroyed || this.movedBeforeLongPress || this.isDraggingButton || this.button.getVisibility() != 0) {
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
            CinemaFloatingOverlayView cinemaFloatingOverlayView = this;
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
            this.posStore.saveCustomPosition(iCoerceIn, iCoerceIn2, iIntValue, iIntValue2, i, i2);
            this.host.notifySettingsChanged();
            return;
        }
        applyVisibilityAndPosition();
    }

    private final int dp(int value) {
        return MathKt.roundToInt(value * currentDensity());
    }

    /* JADX INFO: compiled from: CinemaFloatingOverlayView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zcplay/ext/cinema/CinemaFloatingOverlayView$Companion;", "", "<init>", "()V", "LONG_PRESS_DRAG_MS", "", AirPlayCinemaExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
