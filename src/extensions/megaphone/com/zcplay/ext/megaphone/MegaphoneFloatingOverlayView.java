package com.zcplay.ext.megaphone;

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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MegaphoneFloatingOverlayView.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0000\u0018\u0000 s2\u00020\u0001:\u0001sB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J(\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\u00142\u0006\u0010=\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\u00142\u0006\u0010?\u001a\u00020\u0014H\u0014J\u001e\u0010@\u001a\u00020:2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u0014J&\u0010@\u001a\u00020:2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u0014J.\u0010@\u001a\u00020:2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u00072\u0006\u0010B\u001a\u00020\u00142\u0006\u0010C\u001a\u00020\u00142\u0006\u0010D\u001a\u00020\u0014J.\u0010E\u001a\u00020:2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007J\u0006\u0010G\u001a\u00020\u0014J\u0006\u0010H\u001a\u00020\u0014J\u0006\u0010I\u001a\u00020:J\u0006\u0010J\u001a\u00020:J\u0006\u0010K\u001a\u00020\u0007J\u0006\u0010L\u001a\u00020:J\b\u0010M\u001a\u00020:H\u0014J\r\u0010N\u001a\u00020:H\u0000¢\u0006\u0002\bOJ\u0015\u0010P\u001a\u00020:2\u0006\u0010Q\u001a\u00020\u0007H\u0000¢\u0006\u0002\bRJ \u0010S\u001a\u00020:2\u0006\u0010T\u001a\u00020\u00142\u0006\u0010U\u001a\u00020\u00142\u0006\u0010V\u001a\u00020\u0007H\u0002J\b\u0010W\u001a\u00020:H\u0002J4\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140Y2\u0006\u0010Z\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\u0014H\u0002J\b\u0010^\u001a\u00020\u0007H\u0002J\u001c\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140Y2\u0006\u0010`\u001a\u00020\u0014H\u0002J\u0014\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140YH\u0002JD\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140Y2\u0006\u0010`\u001a\u00020\u00142\u0006\u0010c\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\u00142\u0006\u0010[\u001a\u00020\u00142\u0006\u0010d\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u0014H\u0002J\u0014\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070YH\u0002J\u0014\u0010g\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070YH\u0002J\b\u0010h\u001a\u00020\u0007H\u0002J\r\u0010i\u001a\u00020:H\u0000¢\u0006\u0002\bjJ\b\u0010k\u001a\u00020:H\u0002J\b\u0010l\u001a\u00020:H\u0002J\u0010\u0010m\u001a\u00020:2\u0006\u0010n\u001a\u00020\u0007H\u0002J(\u0010o\u001a\u00020:2\u0006\u0010d\u001a\u00020\u00142\u0006\u0010e\u001a\u00020\u00142\u0006\u0010p\u001a\u00020\u00142\u0006\u0010q\u001a\u00020\u0014H\u0002J\u0010\u0010r\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\u000200X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\"\u00105\u001a\u0004\u0018\u0001042\b\u00103\u001a\u0004\u0018\u000104@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0016\u00108\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000109X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneFloatingOverlayView;", "Landroid/widget/FrameLayout;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "initialDarkMode", "", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Z)V", "sp", "Landroid/content/SharedPreferences;", "uiHandler", "Landroid/os/Handler;", "currentDensity", "", "prefListener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "hostNight", "viewportWidth", "", "viewportHeight", "reservedTopPx", "dockEdgeGravity", "dockRightHandDrive", "dockStackOffsetPx", "dockEdgeInsetPx", "dockButtonSizePx", "hostAnchorProvided", "hostDockSlotProvided", "sessionVisible", "expanded", "destroyed", "isDraggingButton", "downRawX", "downRawY", "lastRawX", "lastRawY", "dragStartRawX", "dragStartRawY", "dragStartLeftPx", "dragStartTopPx", "currentDragLeftPx", "currentDragTopPx", "movedBeforeLongPress", "longPressDragRunnable", "Ljava/lang/Runnable;", "button", "Lcom/zcplay/ext/megaphone/MegaphoneFloatingButtonView;", "getButton$ext_megaphone", "()Lcom/zcplay/ext/megaphone/MegaphoneFloatingButtonView;", "value", "Lcom/zcplay/ext/megaphone/MegaphonePopupCardView;", "popupCard", "getPopupCard$ext_megaphone", "()Lcom/zcplay/ext/megaphone/MegaphonePopupCardView;", "detachRuntimeListener", "Lkotlin/Function0;", "", "onSizeChanged", "w", "h", "oldw", "oldh", "onHostDockAnchorChanged", "rightHandDrive", "stackOffsetPx", "edgeInsetPx", "buttonSizePx", "onHostLayoutChanged", "darkMode", "floatingButtonWidthPx", "floatingButtonHeightPx", "onHostResume", "onHostPause", "onBackPressed", "onHostDestroy", "onDetachedFromWindow", "expandPopupPanel", "expandPopupPanel$ext_megaphone", "collapsePopupPanel", "stopSpeaking", "collapsePopupPanel$ext_megaphone", "movePopupCard", "rawLeft", "rawTop", "save", "repositionPopupIfExpanded", "computeInitialPopupTopLeft", "Lkotlin/Pair;", "liveW", "liveH", "panelW", "panelH", "isButtonAllowedNow", "resolvedButtonSizePx", "edge", "liveOverlaySizePx", "computeDefaultButtonTopLeft", "rhd", "btnW", "btnH", "resolveActiveDockAnchor", "resolveFallbackDockAnchor", "occupiesDefaultDockSlot", "applyVisibilityAndPosition", "applyVisibilityAndPosition$ext_megaphone", "installButtonDragHandler", "enterButtonDragMode", "finishButtonDrag", "savePosition", "applyAbsoluteButtonPosition", "leftPx", "topPx", "dp", "Companion", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
public final class MegaphoneFloatingOverlayView extends FrameLayout {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long LONG_PRESS_DRAG_MS = 350;
    private final Activity activity;
    private final MegaphoneFloatingButtonView button;
    private int currentDragLeftPx;
    private int currentDragTopPx;
    private boolean destroyed;
    private Function0<Unit> detachRuntimeListener;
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
    private final PluginRuntimeHost host;
    private boolean hostAnchorProvided;
    private boolean hostDockSlotProvided;
    private boolean hostNight;
    private boolean isDraggingButton;
    private float lastRawX;
    private float lastRawY;
    private final Runnable longPressDragRunnable;
    private boolean movedBeforeLongPress;
    private MegaphonePopupCardView popupCard;
    private final SharedPreferences.OnSharedPreferenceChangeListener prefListener;
    private int reservedTopPx;
    private boolean sessionVisible;
    private final SharedPreferences sp;
    private final Handler uiHandler;
    private int viewportHeight;
    private int viewportWidth;

    public final void onHostPause() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MegaphoneFloatingOverlayView(Activity activity, PluginRuntimeHost pluginRuntimeHost, boolean z) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pluginRuntimeHost, "host");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        this.sp = MegaphonePrefs.INSTANCE.prefs(activity);
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.prefListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda6
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                MegaphoneFloatingOverlayView.prefListener$lambda$1(this.f$0, sharedPreferences, str);
            }
        };
        this.hostNight = z;
        this.reservedTopPx = dp(12);
        this.dockEdgeGravity = 3;
        this.dockStackOffsetPx = dp(129);
        this.sessionVisible = true;
        this.longPressDragRunnable = new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.enterButtonDragMode();
            }
        };
        MegaphoneFloatingButtonView megaphoneFloatingButtonView = new MegaphoneFloatingButtonView(activity);
        this.button = megaphoneFloatingButtonView;
        setClipChildren(false);
        setClipToPadding(false);
        setClickable(false);
        setFocusable(false);
        megaphoneFloatingButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MegaphoneFloatingOverlayView._init_$lambda$4(this.f$0, view);
            }
        });
        installButtonDragHandler();
        Pair<Integer, Integer> pairPreferredSizePx = megaphoneFloatingButtonView.preferredSizePx();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(((Number) pairPreferredSizePx.component1()).intValue(), ((Number) pairPreferredSizePx.component2()).intValue(), 51);
        layoutParams.leftMargin = dp(12);
        layoutParams.topMargin = this.reservedTopPx;
        Unit unit = Unit.INSTANCE;
        addView(megaphoneFloatingButtonView, layoutParams);
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneFloatingOverlayView megaphoneFloatingOverlayView = this;
            this.sp.registerOnSharedPreferenceChangeListener(this.prefListener);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        this.detachRuntimeListener = MegaphoneRuntime.INSTANCE.addListener(new Function1() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return MegaphoneFloatingOverlayView._init_$lambda$7(this.f$0, (MegaphoneSnapshot) obj);
            }
        });
        this.button.setActive(MegaphoneRuntime.INSTANCE.isActive());
        applyVisibilityAndPosition$ext_megaphone();
    }

    private final float currentDensity() {
        return RangesKt.coerceAtLeast(getResources().getDisplayMetrics().density, 0.75f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prefListener$lambda$1(final MegaphoneFloatingOverlayView megaphoneFloatingOverlayView, SharedPreferences sharedPreferences, String str) {
        megaphoneFloatingOverlayView.uiHandler.post(new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                MegaphoneFloatingOverlayView.prefListener$lambda$1$lambda$0(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prefListener$lambda$1$lambda$0(MegaphoneFloatingOverlayView megaphoneFloatingOverlayView) {
        if (megaphoneFloatingOverlayView.destroyed) {
            return;
        }
        megaphoneFloatingOverlayView.applyVisibilityAndPosition$ext_megaphone();
    }

    /* JADX INFO: renamed from: getButton$ext_megaphone, reason: from getter */
    public final MegaphoneFloatingButtonView getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: getPopupCard$ext_megaphone, reason: from getter */
    public final MegaphonePopupCardView getPopupCard() {
        return this.popupCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$4(MegaphoneFloatingOverlayView megaphoneFloatingOverlayView, View view) {
        if (megaphoneFloatingOverlayView.destroyed) {
            return;
        }
        megaphoneFloatingOverlayView.button.animate().cancel();
        megaphoneFloatingOverlayView.button.setScaleX(0.91f);
        megaphoneFloatingOverlayView.button.setScaleY(0.91f);
        megaphoneFloatingOverlayView.button.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
        try {
            Result.Companion companion = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(megaphoneFloatingOverlayView.button.performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        megaphoneFloatingOverlayView.expandPopupPanel$ext_megaphone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit _init_$lambda$7(MegaphoneFloatingOverlayView megaphoneFloatingOverlayView, MegaphoneSnapshot megaphoneSnapshot) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(megaphoneSnapshot, "snap");
        if (!megaphoneFloatingOverlayView.destroyed) {
            megaphoneFloatingOverlayView.button.setActive(megaphoneSnapshot.getState() != MegaphoneState.IDLE);
            MegaphonePopupCardView megaphonePopupCardView = megaphoneFloatingOverlayView.popupCard;
            if (megaphonePopupCardView != null) {
                megaphonePopupCardView.fpPaintSnapshot(megaphoneSnapshot);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (!(w == oldw && h == oldh) && w > 0 && h > 0) {
            this.viewportWidth = w;
            this.viewportHeight = h;
            post(new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    MegaphoneFloatingOverlayView.onSizeChanged$lambda$8(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSizeChanged$lambda$8(MegaphoneFloatingOverlayView megaphoneFloatingOverlayView) {
        if (megaphoneFloatingOverlayView.destroyed) {
            return;
        }
        megaphoneFloatingOverlayView.applyVisibilityAndPosition$ext_megaphone();
        megaphoneFloatingOverlayView.fpRepositionPopupIfWide();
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
        applyVisibilityAndPosition$ext_megaphone();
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
        this.sessionVisible = sessionVisible;
        this.hostNight = darkMode;
        MegaphonePopupCardView megaphonePopupCardView = this.popupCard;
        if (megaphonePopupCardView != null) {
            megaphonePopupCardView.updateAppearance(darkMode);
        }
        applyVisibilityAndPosition$ext_megaphone();
        fpRepositionPopupIfWide();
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onHostResume() throws NoWhenBranchMatchedException {
        if (this.destroyed) {
            return;
        }
        MegaphoneSnapshot megaphoneSnapshotSnapshot = MegaphoneRuntime.INSTANCE.snapshot(this.activity);
        this.button.setActive(megaphoneSnapshotSnapshot.getState() != MegaphoneState.IDLE);
        MegaphonePopupCardView megaphonePopupCardView = this.popupCard;
        if (megaphonePopupCardView != null) {
            megaphonePopupCardView.fpPaintSnapshot(megaphoneSnapshotSnapshot);
        }
        applyVisibilityAndPosition$ext_megaphone();
    }

    public final boolean onBackPressed() {
        if (!this.expanded) {
            return false;
        }
        collapsePopupPanel$ext_megaphone(true);
        return true;
    }

    public final void onHostDestroy() {
        this.destroyed = true;
        this.isDraggingButton = false;
        if (this.expanded) {
            collapsePopupPanel$ext_megaphone(false);
        }
        try {
            Result.Companion companion = Result.Companion;
            MegaphoneFloatingOverlayView megaphoneFloatingOverlayView = this;
            this.sp.unregisterOnSharedPreferenceChangeListener(this.prefListener);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        Function0<Unit> function0 = this.detachRuntimeListener;
        if (function0 != null) {
            function0.invoke();
        }
        this.detachRuntimeListener = null;
        this.uiHandler.removeCallbacksAndMessages(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.uiHandler.removeCallbacks(this.longPressDragRunnable);
        this.isDraggingButton = false;
        this.button.setDragging(false);
        if (this.destroyed) {
            try {
                Result.Companion companion = Result.Companion;
                MegaphoneFloatingOverlayView megaphoneFloatingOverlayView = this;
                this.sp.unregisterOnSharedPreferenceChangeListener(this.prefListener);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            Function0<Unit> function0 = this.detachRuntimeListener;
            if (function0 != null) {
                function0.invoke();
            }
            this.detachRuntimeListener = null;
            this.uiHandler.removeCallbacksAndMessages(null);
        }
    }

    public final void expandPopupPanel$ext_megaphone() {
        if (this.destroyed || this.expanded || !MegaphonePrefs.INSTANCE.fpShouldPresentFloatCtrl(this.activity)) {
            return;
        }
        this.expanded = true;
        this.button.setVisibility(8);
        final MegaphonePopupCardView megaphonePopupCardView = new MegaphonePopupCardView(this.activity, this.hostNight, new Function0() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda2
            public final Object invoke() {
                return MegaphoneFloatingOverlayView.expandPopupPanel$lambda$11(this.f$0);
            }
        }, new Function3() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MegaphoneFloatingOverlayView.expandPopupPanel$lambda$12(this.f$0, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }
        });
        this.popupCard = megaphonePopupCardView;
        Pair<Integer, Integer> pairLiveOverlaySizePx = liveOverlaySizePx();
        int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
        int iFpPreferredPanelSpanPx = megaphonePopupCardView.fpPreferredPanelSpanPx(iIntValue);
        Pair<Integer, Integer> pairFpDeriveInitialPopupTopLh = fpDeriveInitialPopupTopLh(iIntValue, iIntValue2, iFpPreferredPanelSpanPx, megaphonePopupCardView.fpEstimatedPanelTallPx());
        int iIntValue3 = ((Number) pairFpDeriveInitialPopupTopLh.component1()).intValue();
        int iIntValue4 = ((Number) pairFpDeriveInitialPopupTopLh.component2()).intValue();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iFpPreferredPanelSpanPx, -2, 51);
        layoutParams.leftMargin = iIntValue3;
        layoutParams.topMargin = iIntValue4;
        Unit unit = Unit.INSTANCE;
        addView(megaphonePopupCardView, layoutParams);
        megaphonePopupCardView.setAlpha(0.0f);
        megaphonePopupCardView.setScaleX(0.92f);
        megaphonePopupCardView.setScaleY(0.92f);
        megaphonePopupCardView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
        megaphonePopupCardView.post(new Runnable() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                MegaphoneFloatingOverlayView.expandPopupPanel$lambda$14(this.f$0, megaphonePopupCardView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit expandPopupPanel$lambda$11(MegaphoneFloatingOverlayView megaphoneFloatingOverlayView) {
        megaphoneFloatingOverlayView.collapsePopupPanel$ext_megaphone(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit expandPopupPanel$lambda$12(MegaphoneFloatingOverlayView megaphoneFloatingOverlayView, int i, int i2, boolean z) {
        megaphoneFloatingOverlayView.fpMovePopupTile(i, i2, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void expandPopupPanel$lambda$14(MegaphoneFloatingOverlayView megaphoneFloatingOverlayView, MegaphonePopupCardView megaphonePopupCardView) {
        if (!megaphoneFloatingOverlayView.destroyed && megaphoneFloatingOverlayView.expanded && megaphoneFloatingOverlayView.popupCard == megaphonePopupCardView) {
            megaphoneFloatingOverlayView.fpRepositionPopupIfWide();
        }
    }

    public final void collapsePopupPanel$ext_megaphone(boolean stopSpeaking) {
        if (this.expanded) {
            this.expanded = false;
            MegaphonePopupCardView megaphonePopupCardView = this.popupCard;
            this.popupCard = null;
            if (megaphonePopupCardView != null) {
                megaphonePopupCardView.animate().cancel();
                try {
                    Result.Companion companion = Result.Companion;
                    MegaphoneFloatingOverlayView megaphoneFloatingOverlayView = this;
                    removeView(megaphonePopupCardView);
                    Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            if (stopSpeaking && MegaphoneRuntime.INSTANCE.isActive()) {
                MegaphoneRuntime.stopSpeaking$default(MegaphoneRuntime.INSTANCE, false, 1, null);
            }
            if (this.destroyed) {
                return;
            }
            this.button.setActive(MegaphoneRuntime.INSTANCE.isActive());
            applyVisibilityAndPosition$ext_megaphone();
        }
    }

    private final void fpMovePopupTile(int i, int i2, boolean z) {
        MegaphonePopupCardView megaphonePopupCardView = this.popupCard;
        if (megaphonePopupCardView == null) {
            return;
        }
        Pair<Integer, Integer> pairLiveOverlaySizePx = liveOverlaySizePx();
        int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
        int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
        int iDp = dp(10);
        Integer numValueOf = Integer.valueOf(megaphonePopupCardView.getWidth());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue3 = numValueOf != null ? numValueOf.intValue() : megaphonePopupCardView.fpPreferredPanelSpanPx(iIntValue);
        int iFpEstimatedPanelTallPx = megaphonePopupCardView.fpEstimatedPanelTallPx();
        int iCoerceAtLeast = RangesKt.coerceAtLeast((iIntValue - iIntValue3) - iDp, iDp);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((iIntValue2 - iFpEstimatedPanelTallPx) - iDp, iDp);
        int iCoerceIn = RangesKt.coerceIn(i, iDp, iCoerceAtLeast);
        int iCoerceIn2 = RangesKt.coerceIn(i2, iDp, iCoerceAtLeast2);
        ViewGroup.LayoutParams layoutParams = megaphonePopupCardView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        if (layoutParams2.leftMargin != iCoerceIn || layoutParams2.topMargin != iCoerceIn2) {
            layoutParams2.leftMargin = iCoerceIn;
            layoutParams2.topMargin = iCoerceIn2;
            megaphonePopupCardView.setLayoutParams(layoutParams2);
        }
        if (z) {
            MegaphonePrefs.INSTANCE.fpStorePopupPos(this.activity, iCoerceIn, iCoerceIn2, iIntValue, iIntValue2, iIntValue3, iFpEstimatedPanelTallPx);
        }
    }

    private final void fpRepositionPopupIfWide() {
        Pair pair;
        MegaphonePopupCardView megaphonePopupCardView = this.popupCard;
        if (megaphonePopupCardView != null && this.expanded) {
            Pair<Integer, Integer> pairLiveOverlaySizePx = liveOverlaySizePx();
            int iIntValue = ((Number) pairLiveOverlaySizePx.component1()).intValue();
            int iIntValue2 = ((Number) pairLiveOverlaySizePx.component2()).intValue();
            int iFpPreferredPanelSpanPx = megaphonePopupCardView.fpPreferredPanelSpanPx(iIntValue);
            int iFpEstimatedPanelTallPx = megaphonePopupCardView.fpEstimatedPanelTallPx();
            int iDp = dp(10);
            RememberedMegaphoneButtonPosition rememberedMegaphoneButtonPositionFpPullPopupPos = MegaphonePrefs.INSTANCE.fpPullPopupPos(this.activity);
            if (rememberedMegaphoneButtonPositionFpPullPopupPos != null) {
                Pair<Integer, Integer> pairFpLocateRememberedHornPos = MegaphonePrefsKt.fpLocateRememberedHornPos(rememberedMegaphoneButtonPositionFpPullPopupPos, iIntValue, iIntValue2, iFpPreferredPanelSpanPx, iFpEstimatedPanelTallPx);
                pair = TuplesKt.to(Integer.valueOf(RangesKt.coerceIn(((Number) pairFpLocateRememberedHornPos.component1()).intValue(), iDp, RangesKt.coerceAtLeast((iIntValue - iFpPreferredPanelSpanPx) - iDp, iDp))), Integer.valueOf(RangesKt.coerceIn(((Number) pairFpLocateRememberedHornPos.component2()).intValue(), iDp, RangesKt.coerceAtLeast((iIntValue2 - iFpEstimatedPanelTallPx) - iDp, iDp))));
            } else {
                ViewGroup.LayoutParams layoutParams = megaphonePopupCardView.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                pair = TuplesKt.to(Integer.valueOf(RangesKt.coerceIn(layoutParams2 != null ? layoutParams2.leftMargin : ((Number) fpDeriveInitialPopupTopLh(iIntValue, iIntValue2, iFpPreferredPanelSpanPx, iFpEstimatedPanelTallPx).getFirst()).intValue(), iDp, RangesKt.coerceAtLeast((iIntValue - iFpPreferredPanelSpanPx) - iDp, iDp))), Integer.valueOf(RangesKt.coerceIn(layoutParams2 != null ? layoutParams2.topMargin : ((Number) fpDeriveInitialPopupTopLh(iIntValue, iIntValue2, iFpPreferredPanelSpanPx, iFpEstimatedPanelTallPx).getSecond()).intValue(), iDp, RangesKt.coerceAtLeast((iIntValue2 - iFpEstimatedPanelTallPx) - iDp, iDp))));
            }
            int iIntValue3 = ((Number) pair.component1()).intValue();
            int iIntValue4 = ((Number) pair.component2()).intValue();
            ViewGroup.LayoutParams layoutParams3 = megaphonePopupCardView.getLayoutParams();
            FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 == null) {
                return;
            }
            if (layoutParams4.width == iFpPreferredPanelSpanPx && layoutParams4.leftMargin == iIntValue3 && layoutParams4.topMargin == iIntValue4) {
                return;
            }
            layoutParams4.width = iFpPreferredPanelSpanPx;
            layoutParams4.leftMargin = iIntValue3;
            layoutParams4.topMargin = iIntValue4;
            megaphonePopupCardView.setLayoutParams(layoutParams4);
        }
    }

    private final Pair<Integer, Integer> fpDeriveInitialPopupTopLh(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        Pair<Integer, Integer> pairComputeDefaultButtonTopLeft;
        int i8;
        int iDp = dp(12);
        int iCoerceAtLeast = RangesKt.coerceAtLeast((i - i3) - iDp, iDp);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast((i2 - i4) - iDp, iDp);
        RememberedMegaphoneButtonPosition rememberedMegaphoneButtonPositionFpPullPopupPos = MegaphonePrefs.INSTANCE.fpPullPopupPos(this.activity);
        if (rememberedMegaphoneButtonPositionFpPullPopupPos != null) {
            Pair<Integer, Integer> pairFpLocateRememberedHornPos = MegaphonePrefsKt.fpLocateRememberedHornPos(rememberedMegaphoneButtonPositionFpPullPopupPos, i, i2, i3, i4);
            return TuplesKt.to(Integer.valueOf(RangesKt.coerceIn(((Number) pairFpLocateRememberedHornPos.component1()).intValue(), iDp, iCoerceAtLeast)), Integer.valueOf(RangesKt.coerceIn(((Number) pairFpLocateRememberedHornPos.component2()).intValue(), iDp, iCoerceAtLeast2)));
        }
        Pair<Integer, Boolean> pairResolveActiveDockAnchor = resolveActiveDockAnchor();
        int iIntValue = ((Number) pairResolveActiveDockAnchor.component1()).intValue();
        boolean zBooleanValue = ((Boolean) pairResolveActiveDockAnchor.component2()).booleanValue();
        Pair<Integer, Integer> pairResolvedButtonSizePx = resolvedButtonSizePx(iIntValue);
        int iIntValue2 = ((Number) pairResolvedButtonSizePx.component1()).intValue();
        int iIntValue3 = ((Number) pairResolvedButtonSizePx.component2()).intValue();
        RememberedMegaphoneButtonPosition rememberedMegaphoneButtonPositionLoadCustomPosition = MegaphonePrefs.INSTANCE.loadCustomPosition(this.activity);
        if (rememberedMegaphoneButtonPositionLoadCustomPosition != null) {
            pairComputeDefaultButtonTopLeft = MegaphonePrefsKt.fpLocateRememberedHornPos(rememberedMegaphoneButtonPositionLoadCustomPosition, i, i2, iIntValue2, iIntValue3);
            i5 = iIntValue;
            i6 = iIntValue3;
            i7 = iIntValue2;
        } else {
            i5 = iIntValue;
            i6 = iIntValue3;
            i7 = iIntValue2;
            pairComputeDefaultButtonTopLeft = computeDefaultButtonTopLeft(i5, zBooleanValue, i, i2, i7, i6);
        }
        int iIntValue4 = ((Number) pairComputeDefaultButtonTopLeft.component1()).intValue();
        int iIntValue5 = ((Number) pairComputeDefaultButtonTopLeft.component2()).intValue();
        int iDp2 = dp(12);
        if (i5 == 80) {
            i8 = iIntValue4 + ((i7 - i3) / 2);
        } else {
            i8 = (i7 / 2) + iIntValue4 > i / 2 ? (iIntValue4 - i3) - iDp2 : iIntValue4 + i7 + iDp2;
        }
        return TuplesKt.to(Integer.valueOf(RangesKt.coerceIn(i8, iDp, iCoerceAtLeast)), Integer.valueOf(RangesKt.coerceIn(i5 == 80 ? (iIntValue5 - i4) - iDp2 : iIntValue5 + ((i6 - i4) / 2), iDp, iCoerceAtLeast2)));
    }

    private final boolean isButtonAllowedNow() {
        return !this.destroyed && !this.expanded && this.sessionVisible && MegaphonePrefs.INSTANCE.fpShouldPresentFloatCtrl(this.activity);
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
        int iDp;
        Integer numValueOf;
        int iDp2 = dp(4);
        boolean z = this.hostDockSlotProvided;
        int iCoerceIn = (z || this.hostAnchorProvided) ? this.dockStackOffsetPx : this.reservedTopPx;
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
            MegaphoneFloatingOverlayView megaphoneFloatingOverlayView = this;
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
            MegaphoneFloatingOverlayView megaphoneFloatingOverlayView2 = this;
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
        if (!this.destroyed && this.sessionVisible && MegaphonePrefs.INSTANCE.fpShouldPresentFloatCtrl(this.activity)) {
            RememberedMegaphoneButtonPosition rememberedMegaphoneButtonPositionLoadCustomPosition = MegaphonePrefs.INSTANCE.loadCustomPosition(this.activity);
            if (rememberedMegaphoneButtonPositionLoadCustomPosition == null) {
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
                Pair<Integer, Integer> pairFpLocateRememberedHornPos = MegaphonePrefsKt.fpLocateRememberedHornPos(rememberedMegaphoneButtonPositionLoadCustomPosition, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
                int iIntValue6 = ((Number) pairFpLocateRememberedHornPos.component1()).intValue();
                int iIntValue7 = ((Number) pairFpLocateRememberedHornPos.component2()).intValue();
                Pair<Integer, Integer> pairComputeDefaultButtonTopLeft = computeDefaultButtonTopLeft(iIntValue, zBooleanValue, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
                return MegaphonePrefsKt.fpHornRectOverlaps(iIntValue6, iIntValue7, iIntValue2, iIntValue3, ((Number) pairComputeDefaultButtonTopLeft.component1()).intValue(), ((Number) pairComputeDefaultButtonTopLeft.component2()).intValue(), iIntValue2, iIntValue3, dp(8));
            }
        }
        return false;
    }

    public final void applyVisibilityAndPosition$ext_megaphone() {
        int iDp;
        int i;
        int i2;
        int i3;
        int i4;
        if ((!MegaphonePrefs.INSTANCE.fpShouldPresentFloatCtrl(this.activity) || !this.sessionVisible) && this.expanded) {
            collapsePopupPanel$ext_megaphone(!MegaphonePrefs.INSTANCE.loadEnabled(this.activity));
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
        RememberedMegaphoneButtonPosition rememberedMegaphoneButtonPositionLoadCustomPosition = MegaphonePrefs.INSTANCE.loadCustomPosition(this.activity);
        if (rememberedMegaphoneButtonPositionLoadCustomPosition != null) {
            Pair<Integer, Integer> pairFpLocateRememberedHornPos = MegaphonePrefsKt.fpLocateRememberedHornPos(rememberedMegaphoneButtonPositionLoadCustomPosition, iIntValue4, iIntValue5, iIntValue2, iIntValue3);
            applyAbsoluteButtonPosition(iIntValue2, iIntValue3, ((Number) pairFpLocateRememberedHornPos.component1()).intValue(), ((Number) pairFpLocateRememberedHornPos.component2()).intValue());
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
                i3 = iCoerceIn;
                iCoerceIn = 0;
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
                int i5 = (zBooleanValue ? 5 : 3) | 80;
                if (zBooleanValue) {
                    i4 = iCoerceIn;
                    iCoerceIn = 0;
                } else {
                    i4 = 0;
                }
                int i6 = iDp;
                iDp = i4;
                i = i5;
                i2 = i6;
                i3 = 0;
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
                i3 = iCoerceIn;
                iCoerceIn = iDp;
                iDp = 0;
            }
            ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 == null || layoutParams2.width != iIntValue2 || layoutParams2.height != iIntValue3 || layoutParams2.gravity != i || layoutParams2.leftMargin != iCoerceIn || layoutParams2.topMargin != i3 || layoutParams2.rightMargin != iDp || layoutParams2.bottomMargin != i2) {
                MegaphoneFloatingButtonView megaphoneFloatingButtonView = this.button;
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iIntValue2, iIntValue3, i);
                layoutParams3.leftMargin = iCoerceIn;
                layoutParams3.topMargin = i3;
                layoutParams3.rightMargin = iDp;
                layoutParams3.bottomMargin = i2;
                megaphoneFloatingButtonView.setLayoutParams(layoutParams3);
            }
        }
        this.button.setVisibility(0);
    }

    private final void installButtonDragHandler() {
        this.button.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.megaphone.MegaphoneFloatingOverlayView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MegaphoneFloatingOverlayView.installButtonDragHandler$lambda$45(this.f$0, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installButtonDragHandler$lambda$45(MegaphoneFloatingOverlayView megaphoneFloatingOverlayView, View view, MotionEvent motionEvent) {
        int iDp;
        Integer num;
        int iDp2;
        if (megaphoneFloatingOverlayView.destroyed || megaphoneFloatingOverlayView.expanded) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            megaphoneFloatingOverlayView.downRawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            megaphoneFloatingOverlayView.downRawY = rawY;
            megaphoneFloatingOverlayView.lastRawX = megaphoneFloatingOverlayView.downRawX;
            megaphoneFloatingOverlayView.lastRawY = rawY;
            megaphoneFloatingOverlayView.movedBeforeLongPress = false;
            megaphoneFloatingOverlayView.isDraggingButton = false;
            view.setPressed(true);
            megaphoneFloatingOverlayView.uiHandler.removeCallbacks(megaphoneFloatingOverlayView.longPressDragRunnable);
            megaphoneFloatingOverlayView.uiHandler.postDelayed(megaphoneFloatingOverlayView.longPressDragRunnable, 350L);
            return true;
        }
        if (actionMasked == 1) {
            megaphoneFloatingOverlayView.uiHandler.removeCallbacks(megaphoneFloatingOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (megaphoneFloatingOverlayView.isDraggingButton) {
                megaphoneFloatingOverlayView.finishButtonDrag(true);
            } else if (!megaphoneFloatingOverlayView.movedBeforeLongPress) {
                view.performClick();
            }
            return true;
        }
        if (actionMasked != 2) {
            if (actionMasked != 3) {
                return false;
            }
            megaphoneFloatingOverlayView.uiHandler.removeCallbacks(megaphoneFloatingOverlayView.longPressDragRunnable);
            view.setPressed(false);
            if (megaphoneFloatingOverlayView.isDraggingButton) {
                megaphoneFloatingOverlayView.finishButtonDrag(false);
            }
            return true;
        }
        megaphoneFloatingOverlayView.lastRawX = motionEvent.getRawX();
        megaphoneFloatingOverlayView.lastRawY = motionEvent.getRawY();
        if (!megaphoneFloatingOverlayView.isDraggingButton) {
            Integer numValueOf = Integer.valueOf(view.getWidth());
            num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (((float) Math.hypot(megaphoneFloatingOverlayView.lastRawX - megaphoneFloatingOverlayView.downRawX, megaphoneFloatingOverlayView.lastRawY - megaphoneFloatingOverlayView.downRawY)) > Math.max(ViewConfiguration.get(megaphoneFloatingOverlayView.activity).getScaledTouchSlop(), Math.max((num != null ? num.intValue() : megaphoneFloatingOverlayView.dp(70)) * 0.14f, 18.0f))) {
                megaphoneFloatingOverlayView.movedBeforeLongPress = true;
                megaphoneFloatingOverlayView.uiHandler.removeCallbacks(megaphoneFloatingOverlayView.longPressDragRunnable);
                view.setPressed(false);
            }
            return true;
        }
        int iRoundToInt = MathKt.roundToInt(megaphoneFloatingOverlayView.lastRawX - megaphoneFloatingOverlayView.dragStartRawX);
        int iRoundToInt2 = MathKt.roundToInt(megaphoneFloatingOverlayView.lastRawY - megaphoneFloatingOverlayView.dragStartRawY);
        Pair<Integer, Integer> pairLiveOverlaySizePx = megaphoneFloatingOverlayView.liveOverlaySizePx();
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
            iDp = layoutParams != null ? layoutParams.width : megaphoneFloatingOverlayView.dp(70);
        }
        Integer numValueOf3 = Integer.valueOf(view.getHeight());
        num = numValueOf3.intValue() > 0 ? numValueOf3 : null;
        if (num != null) {
            iDp2 = num.intValue();
        } else {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            iDp2 = layoutParams2 != null ? layoutParams2.height : megaphoneFloatingOverlayView.dp(70);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue - iDp, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2 - iDp2, 0);
        int iCoerceIn = RangesKt.coerceIn(megaphoneFloatingOverlayView.dragStartLeftPx + iRoundToInt, 0, iCoerceAtLeast);
        int iCoerceIn2 = RangesKt.coerceIn(megaphoneFloatingOverlayView.dragStartTopPx + iRoundToInt2, 0, iCoerceAtLeast2);
        megaphoneFloatingOverlayView.currentDragLeftPx = iCoerceIn;
        megaphoneFloatingOverlayView.currentDragTopPx = iCoerceIn2;
        megaphoneFloatingOverlayView.applyAbsoluteButtonPosition(iDp, iDp2, iCoerceIn, iCoerceIn2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enterButtonDragMode() {
        int iDp;
        int iDp2;
        if (this.destroyed || this.expanded || this.movedBeforeLongPress || this.button.getVisibility() != 0) {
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
            MegaphoneFloatingOverlayView megaphoneFloatingOverlayView = this;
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
            MegaphonePrefs.INSTANCE.saveCustomPosition(this.activity, iCoerceIn, iCoerceIn2, iIntValue, iIntValue2, i, i2);
            this.host.notifySettingsChanged();
            return;
        }
        applyVisibilityAndPosition$ext_megaphone();
    }

    private final void applyAbsoluteButtonPosition(int btnW, int btnH, int leftPx, int topPx) {
        ViewGroup.LayoutParams layoutParams = this.button.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null && layoutParams2.width == btnW && layoutParams2.height == btnH && layoutParams2.gravity == 51 && layoutParams2.leftMargin == leftPx && layoutParams2.topMargin == topPx && layoutParams2.rightMargin == 0 && layoutParams2.bottomMargin == 0) {
            return;
        }
        MegaphoneFloatingButtonView megaphoneFloatingButtonView = this.button;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(btnW, btnH, 51);
        layoutParams3.leftMargin = leftPx;
        layoutParams3.topMargin = topPx;
        layoutParams3.rightMargin = 0;
        layoutParams3.bottomMargin = 0;
        megaphoneFloatingButtonView.setLayoutParams(layoutParams3);
    }

    private final int dp(int value) {
        return MathKt.roundToInt(value * currentDensity());
    }

    /* JADX INFO: compiled from: MegaphoneFloatingOverlayView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zcplay/ext/megaphone/MegaphoneFloatingOverlayView$Companion;", "", "<init>", "()V", "LONG_PRESS_DRAG_MS", "", "ext-megaphone"}, k = MegaphonePrefs.BOOST_NORMAL, mv = {MegaphonePrefs.BOOST_HIGH, MegaphonePrefs.BOOST_HIGH, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
