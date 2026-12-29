package com.zcplay.ext.blindspot;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.zcplay.plugin.sdk.PluginRuntimeHost;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BlindSpotFloatingWindowView.kt */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0000\u0018\u0000 b2\u00020\u0001:\u0001bBk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010;\u001a\u00020\nH\u0002J\b\u0010<\u001a\u00020\nH\u0002J\b\u0010=\u001a\u00020\nH\u0002J\u0016\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u001cJ\u0016\u0010A\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u001c2\u0006\u0010@\u001a\u00020\u001cJ\u0016\u0010B\u001a\u00020\n2\u0006\u0010C\u001a\u00020!2\u0006\u0010D\u001a\u00020#J\u0006\u0010E\u001a\u00020\nJ\b\u0010F\u001a\u00020\nH\u0002J\b\u0010G\u001a\u00020\nH\u0002J\b\u0010H\u001a\u00020\nH\u0002J\b\u0010I\u001a\u00020\nH\u0002J\u0010\u0010J\u001a\u00020\n2\u0006\u0010K\u001a\u00020/H\u0002J\u0010\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u000206H\u0002J\u0018\u0010N\u001a\u00020\n2\u0006\u0010O\u001a\u00020\u001f2\u0006\u0010P\u001a\u00020\u000fH\u0002J\b\u0010Q\u001a\u00020\u001cH\u0002J\b\u0010R\u001a\u00020\u001cH\u0002J\b\u0010S\u001a\u00020\u001cH\u0002J\u0010\u0010T\u001a\u00020\u001c2\u0006\u0010U\u001a\u00020\u001cH\u0002J\b\u0010V\u001a\u00020WH\u0002J\u001e\u0010X\u001a\u00020+2\u0006\u0010Y\u001a\u00020!2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u001e\u0010[\u001a\u00020+2\u0006\u0010Y\u001a\u00020!2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J4\u0010\\\u001a\u00020+2\u0006\u0010Y\u001a\u00020!2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020\u001c2\b\b\u0002\u0010`\u001a\u00020\u000f2\b\b\u0002\u0010a\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\n0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020-X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000206X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotFloatingWindowView;", "Landroid/widget/FrameLayout;", "activity", "Landroid/app/Activity;", "host", "Lcom/zcplay/plugin/sdk/PluginRuntimeHost;", "boundsStore", "Lcom/zcplay/ext/blindspot/BlindSpotWindowBoundsStore;", "onRequestOpenCalibration", "Lkotlin/Function0;", "", "onRequestSwitchToSecondary", "onRequestClose", "onCameraAbort", "Lkotlin/Function1;", "", "sharedSource", "Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "<init>", "(Landroid/app/Activity;Lcom/zcplay/plugin/sdk/PluginRuntimeHost;Lcom/zcplay/ext/blindspot/BlindSpotWindowBoundsStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;)V", "getSharedSource", "()Lcom/zcplay/ext/blindspot/BlindSpotDewarpGlEngine;", "zh", "ui", "Lcom/zcplay/ext/blindspot/BlindSpotUiScaler;", "handler", "Landroid/os/Handler;", "viewportW", "", "viewportH", "currentRect", "Lcom/zcplay/ext/blindspot/ResolvedBlindSpotWindowRect;", "activeCameraId", "", "activeSpec", "Lcom/zcplay/ext/blindspot/BlindSpotRenderSpec;", "cameraStatusText", "destroyed", "cameraController", "Lcom/zcplay/ext/blindspot/BlindSpotCameraController;", "stageView", "Lcom/zcplay/ext/blindspot/BlindSpotStageView;", "statusPill", "Landroid/widget/TextView;", "headerBar", "Landroid/widget/LinearLayout;", "headerDot", "Landroid/view/View;", "headerTitleText", "controlHudBar", "hudDewarpBtn", "hudPipBtn", "hudSecondaryBtn", "leftResizeGrip", "Lcom/zcplay/ext/blindspot/BlindSpotResizeGripView;", "rightResizeGrip", "resizeBadge", "hideChromeRunnable", "Ljava/lang/Runnable;", "buildStageLayer", "buildHeaderBar", "buildResizeOverlay", "applyInitialBounds", "vw", "vh", "onHostViewportChanged", "startOrUpdateLive", "cameraId", "spec", "destroy", "renderChromeState", "renderStatusPill", "toggleChrome", "scheduleChromeHide", "installHeaderDragHandler", "target", "installResizeHandler", "grip", "applyBounds", "rect", "persist", "minWidthPx", "minHeightPx", "marginPx", "dp", "v", "hudBtnLp", "Landroid/widget/LinearLayout$LayoutParams;", "makeHeaderAction", "text", "onClick", "makeHudPill", "styledText", "sp", "", "color", "bold", "singleLine", "Companion", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BlindSpotFloatingWindowView extends FrameLayout {

    @Deprecated
    public static final long CHROME_AUTO_HIDE_MS = 2200;
    private static final Companion Companion = new Companion(null);
    private String activeCameraId;
    private BlindSpotRenderSpec activeSpec;
    private final Activity activity;
    private final BlindSpotWindowBoundsStore boundsStore;
    private BlindSpotCameraController cameraController;
    private String cameraStatusText;
    private LinearLayout controlHudBar;
    private ResolvedBlindSpotWindowRect currentRect;
    private boolean destroyed;
    private final Handler handler;
    private LinearLayout headerBar;
    private View headerDot;
    private TextView headerTitleText;
    private final Runnable hideChromeRunnable;
    private final PluginRuntimeHost host;
    private TextView hudDewarpBtn;
    private TextView hudPipBtn;
    private TextView hudSecondaryBtn;
    private BlindSpotResizeGripView leftResizeGrip;
    private final Function1<Boolean, Unit> onCameraAbort;
    private final Function0<Unit> onRequestClose;
    private final Function0<Unit> onRequestOpenCalibration;
    private final Function0<Unit> onRequestSwitchToSecondary;
    private TextView resizeBadge;
    private BlindSpotResizeGripView rightResizeGrip;
    private final BlindSpotDewarpGlEngine sharedSource;
    private BlindSpotStageView stageView;
    private TextView statusPill;
    private final BlindSpotUiScaler ui;
    private int viewportH;
    private int viewportW;
    private final boolean zh;

    public /* synthetic */ BlindSpotFloatingWindowView(Activity activity, PluginRuntimeHost pluginRuntimeHost, BlindSpotWindowBoundsStore blindSpotWindowBoundsStore, Function0 function0, Function0 function1, Function0 function2, Function1 function3, BlindSpotDewarpGlEngine blindSpotDewarpGlEngine, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity, pluginRuntimeHost, blindSpotWindowBoundsStore, function0, function1, function2, function3, (i & 128) != 0 ? null : blindSpotDewarpGlEngine);
    }

    /* JADX INFO: renamed from: fpFetchSharedOrigin, reason: from getter */
    public final BlindSpotDewarpGlEngine getSharedSource() {
        return this.sharedSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BlindSpotFloatingWindowView(Activity activity, PluginRuntimeHost pluginRuntimeHost, BlindSpotWindowBoundsStore blindSpotWindowBoundsStore, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super Boolean, Unit> function3, BlindSpotDewarpGlEngine blindSpotDewarpGlEngine) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(blindSpotWindowBoundsStore, "boundsStore");
        Intrinsics.checkNotNullParameter(function0, "onRequestOpenCalibration");
        Intrinsics.checkNotNullParameter(function1, "onRequestSwitchToSecondary");
        Intrinsics.checkNotNullParameter(function2, "onRequestClose");
        Intrinsics.checkNotNullParameter(function3, "onCameraAbort");
        this.activity = activity;
        this.host = pluginRuntimeHost;
        this.boundsStore = blindSpotWindowBoundsStore;
        this.onRequestOpenCalibration = function0;
        this.onRequestSwitchToSecondary = function1;
        this.onRequestClose = function2;
        this.onCameraAbort = function3;
        this.sharedSource = blindSpotDewarpGlEngine;
        this.zh = BlindSpotLanguageKt.fpSideZoneChinese(activity);
        BlindSpotUiScaler blindSpotUiScaler = new BlindSpotUiScaler(activity, BlindSpotUiTheme.INSTANCE.resolveScale(activity));
        this.ui = blindSpotUiScaler;
        this.handler = new Handler(Looper.getMainLooper());
        this.currentRect = new ResolvedBlindSpotWindowRect(0, 0, 0, 0);
        this.activeCameraId = "";
        this.activeSpec = new BlindSpotRenderSpec(null, false, false, false, false, 0.0f, false, null, false, false, null, 2047, null);
        this.hideChromeRunnable = new Runnable() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BlindSpotFloatingWindowView.hideChromeRunnable$lambda$0(this.f$0);
            }
        };
        setBackground(BlindSpotUiTheme.INSTANCE.glassCard(blindSpotUiScaler, true, 20));
        setClipToOutline(true);
        setElevation(blindSpotUiScaler.dpF(18.0f));
        setClickable(true);
        setFocusable(true);
        fpComposeStageLayer();
        buildHeaderBar();
        buildResizeOverlay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideChromeRunnable$lambda$0(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        if (blindSpotFloatingWindowView.destroyed) {
            return;
        }
        LinearLayout linearLayout = blindSpotFloatingWindowView.headerBar;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        LinearLayout linearLayout3 = blindSpotFloatingWindowView.controlHudBar;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
        } else {
            linearLayout2 = linearLayout3;
        }
        linearLayout2.setVisibility(8);
    }

    private final void fpComposeStageLayer() {
        FrameLayout frameLayout = new FrameLayout(this.activity);
        frameLayout.setBackgroundColor(-16118510);
        BlindSpotStageView blindSpotStageView = new BlindSpotStageView(this.activity, this.host, false, false, this.sharedSource, 12, null);
        this.stageView = blindSpotStageView;
        if (this.sharedSource != null) {
            blindSpotStageView.getRenderer().fpAssignOnSharedFailure(new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda10
                public final Object invoke() {
                    return BlindSpotFloatingWindowView.buildStageLayer$lambda$2(this.f$0);
                }
            });
        }
        BlindSpotStageView blindSpotStageView2 = this.stageView;
        TextView textView = null;
        if (blindSpotStageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageView");
            blindSpotStageView2 = null;
        }
        frameLayout.addView(blindSpotStageView2, new FrameLayout.LayoutParams(-1, -1));
        TextView textViewStyledText$default = styledText$default(this, "", 13.0f, -1117191, true, false, 16, null);
        textViewStyledText$default.setGravity(17);
        textViewStyledText$default.setBackground(BlindSpotUiTheme.INSTANCE.hudGlassBar(this.ui, 12));
        textViewStyledText$default.setPadding(dp(14), dp(8), dp(14), dp(8));
        textViewStyledText$default.setVisibility(8);
        this.statusPill = textViewStyledText$default;
        if (textViewStyledText$default == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            textViewStyledText$default = null;
        }
        frameLayout.addView(textViewStyledText$default, new FrameLayout.LayoutParams(-2, -2, 17));
        this.hudDewarpBtn = makeHudPill(this.zh ? "鱼眼矫正" : "Dewarp", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda11
            public final Object invoke() {
                return BlindSpotFloatingWindowView.buildStageLayer$lambda$4(this.f$0);
            }
        });
        this.hudPipBtn = makeHudPill(this.zh ? "画中画" : "PiP", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda12
            public final Object invoke() {
                return BlindSpotFloatingWindowView.buildStageLayer$lambda$5(this.f$0);
            }
        });
        TextView textViewMakeHudPill = makeHudPill(this.zh ? "补盲调校" : "Calibrate", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda13
            public final Object invoke() {
                return BlindSpotFloatingWindowView.buildStageLayer$lambda$6(this.f$0);
            }
        });
        this.hudSecondaryBtn = makeHudPill(this.zh ? "副屏" : "Display", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda14
            public final Object invoke() {
                return BlindSpotFloatingWindowView.buildStageLayer$lambda$7(this.f$0);
            }
        });
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView2 = this.hudDewarpBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudDewarpBtn");
            textView2 = null;
        }
        linearLayout.addView(textView2, hudBtnLp());
        TextView textView3 = this.hudPipBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudPipBtn");
            textView3 = null;
        }
        linearLayout.addView(textView3, hudBtnLp());
        linearLayout.addView(textViewMakeHudPill, hudBtnLp());
        TextView textView4 = this.hudSecondaryBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudSecondaryBtn");
        } else {
            textView = textView4;
        }
        linearLayout.addView(textView);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.activity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackground(BlindSpotUiTheme.INSTANCE.hudGlassBar(this.ui, 12));
        linearLayout2.setPadding(dp(10), dp(6), dp(10), dp(6));
        linearLayout2.setVisibility(8);
        linearLayout2.addView(horizontalScrollView, new LinearLayout.LayoutParams(-1, -2));
        this.controlHudBar = linearLayout2;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        layoutParams.leftMargin = dp(38);
        layoutParams.rightMargin = dp(38);
        layoutParams.bottomMargin = dp(8);
        Unit unit = Unit.INSTANCE;
        frameLayout.addView(linearLayout2, layoutParams);
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.toggleChrome();
            }
        });
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildStageLayer$lambda$2(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        if (!blindSpotFloatingWindowView.destroyed) {
            blindSpotFloatingWindowView.onRequestClose.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildStageLayer$lambda$4(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        BlindSpotPrefs.INSTANCE.fpStoreFisheyeDewarp(blindSpotFloatingWindowView.activity, !BlindSpotPrefs.INSTANCE.fpPullFisheyeDewarp(blindSpotFloatingWindowView.activity));
        BlindSpotController.INSTANCE.fpSyncSpec(true);
        PluginRuntimeHost pluginRuntimeHost = blindSpotFloatingWindowView.host;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        blindSpotFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildStageLayer$lambda$5(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        BlindSpotPrefs.INSTANCE.fpStoreLowVelPip(blindSpotFloatingWindowView.activity, !BlindSpotPrefs.INSTANCE.fpPullLowVelPip(blindSpotFloatingWindowView.activity));
        BlindSpotController.INSTANCE.fpSyncSpec(true);
        PluginRuntimeHost pluginRuntimeHost = blindSpotFloatingWindowView.host;
        if (pluginRuntimeHost != null) {
            pluginRuntimeHost.notifySettingsChanged();
        }
        blindSpotFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildStageLayer$lambda$6(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        blindSpotFloatingWindowView.onRequestOpenCalibration.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildStageLayer$lambda$7(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        blindSpotFloatingWindowView.onRequestSwitchToSecondary.invoke();
        return Unit.INSTANCE;
    }

    private final void buildHeaderBar() {
        View view = new View(this.activity);
        view.setBackground(BlindSpotUiTheme.INSTANCE.dotDrawable(BlindSpotUiTheme.COPPER_ACCENT));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(7), dp(7));
        layoutParams.setMarginEnd(dp(7));
        view.setLayoutParams(layoutParams);
        this.headerDot = view;
        TextView textViewStyledText = styledText(this.zh ? "转向灯补盲" : "Blind-Spot", 13.5f, BlindSpotUiTheme.INSTANCE.primaryText(true), true, true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginEnd(dp(6));
        textViewStyledText.setLayoutParams(layoutParams2);
        this.headerTitleText = textViewStyledText;
        TextView textViewMakeHeaderAction = makeHeaderAction(this.zh ? "关闭" : "Hide", new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda2
            public final Object invoke() {
                return BlindSpotFloatingWindowView.buildHeaderBar$lambda$17(this.f$0);
            }
        });
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackground(BlindSpotUiTheme.INSTANCE.hudGlassBar(this.ui, 12));
        linearLayout.setPadding(dp(10), dp(5), dp(8), dp(5));
        linearLayout.setVisibility(8);
        View view2 = this.headerDot;
        LinearLayout linearLayout2 = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerDot");
            view2 = null;
        }
        linearLayout.addView(view2);
        TextView textView = this.headerTitleText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerTitleText");
            textView = null;
        }
        linearLayout.addView(textView);
        linearLayout.addView(textViewMakeHeaderAction);
        this.headerBar = linearLayout;
        installHeaderDragHandler(linearLayout);
        LinearLayout linearLayout3 = this.headerBar;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
        } else {
            linearLayout2 = linearLayout3;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams3.leftMargin = dp(8);
        layoutParams3.rightMargin = dp(8);
        layoutParams3.topMargin = dp(8);
        Unit unit = Unit.INSTANCE;
        addView(linearLayout2, layoutParams3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaderBar$lambda$17(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        blindSpotFloatingWindowView.onRequestClose.invoke();
        return Unit.INSTANCE;
    }

    private final void buildResizeOverlay() {
        int iDp = dp(32);
        this.leftResizeGrip = new BlindSpotResizeGripView(this.activity, this.ui, BlindSpotResizeCorner.BOTTOM_LEFT);
        this.rightResizeGrip = new BlindSpotResizeGripView(this.activity, this.ui, BlindSpotResizeCorner.BOTTOM_RIGHT);
        BlindSpotResizeGripView blindSpotResizeGripView = this.leftResizeGrip;
        TextView textView = null;
        if (blindSpotResizeGripView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftResizeGrip");
            blindSpotResizeGripView = null;
        }
        fpDeployScaleProc(blindSpotResizeGripView);
        BlindSpotResizeGripView blindSpotResizeGripView2 = this.rightResizeGrip;
        if (blindSpotResizeGripView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightResizeGrip");
            blindSpotResizeGripView2 = null;
        }
        fpDeployScaleProc(blindSpotResizeGripView2);
        BlindSpotResizeGripView blindSpotResizeGripView3 = this.leftResizeGrip;
        if (blindSpotResizeGripView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftResizeGrip");
            blindSpotResizeGripView3 = null;
        }
        addView(blindSpotResizeGripView3, new FrameLayout.LayoutParams(iDp, iDp, 83));
        BlindSpotResizeGripView blindSpotResizeGripView4 = this.rightResizeGrip;
        if (blindSpotResizeGripView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightResizeGrip");
            blindSpotResizeGripView4 = null;
        }
        addView(blindSpotResizeGripView4, new FrameLayout.LayoutParams(iDp, iDp, 85));
        TextView textViewStyledText = styledText("", 11.5f, BlindSpotUiTheme.COPPER_BRIGHT, true, true);
        textViewStyledText.setBackground(BlindSpotUiTheme.INSTANCE.hudGlassBar(this.ui, 9));
        textViewStyledText.setPadding(dp(10), dp(4), dp(10), dp(4));
        textViewStyledText.setVisibility(8);
        this.resizeBadge = textViewStyledText;
        if (textViewStyledText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
        } else {
            textView = textViewStyledText;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 81);
        layoutParams.bottomMargin = dp(10);
        Unit unit = Unit.INSTANCE;
        addView(textView, layoutParams);
    }

    public final void applyInitialBounds(int vw, int vh) {
        this.viewportW = RangesKt.coerceAtLeast(vw, 1);
        this.viewportH = RangesKt.coerceAtLeast(vh, 1);
        fpCommitBounds(BlindSpotUiThemeKt.fpLocateSideZoneFloatViewportBounds(this.boundsStore.load(), this.viewportW, this.viewportH, fpMinSpanPx(), fpMinTallPx(), fpOpMarginPx()), false);
    }

    public final void onHostViewportChanged(int vw, int vh) {
        if (this.destroyed || vw <= 0 || vh <= 0) {
            return;
        }
        if (vw == this.viewportW && vh == this.viewportH && this.currentRect.getWidth() > 0) {
            return;
        }
        this.viewportW = vw;
        this.viewportH = vh;
        fpCommitBounds(BlindSpotUiThemeKt.fpLocateSideZoneFloatViewportBounds(this.boundsStore.load(), vw, vh, fpMinSpanPx(), fpMinTallPx(), fpOpMarginPx()), false);
    }

    public final void startOrUpdateLive(String cameraId, BlindSpotRenderSpec spec) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        Intrinsics.checkNotNullParameter(spec, "spec");
        if (this.destroyed) {
            return;
        }
        this.activeSpec = spec;
        fpPaintChromePhase();
        if (this.sharedSource != null) {
            if (this.activeCameraId.length() == 0) {
                LinearLayout linearLayout = this.headerBar;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerBar");
                    linearLayout = null;
                }
                linearLayout.setVisibility(8);
                LinearLayout linearLayout2 = this.controlHudBar;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
                    linearLayout2 = null;
                }
                linearLayout2.setVisibility(8);
            } else if (!Intrinsics.areEqual(cameraId, this.activeCameraId)) {
                BlindSpotStageView blindSpotStageView = this.stageView;
                if (blindSpotStageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stageView");
                    blindSpotStageView = null;
                }
                blindSpotStageView.beginCameraSwitch();
            }
            this.activeCameraId = cameraId;
            BlindSpotStageView blindSpotStageView2 = this.stageView;
            if (blindSpotStageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stageView");
                blindSpotStageView2 = null;
            }
            blindSpotStageView2.fpPatchSideZonePaintSpec(spec);
            return;
        }
        BlindSpotCameraController blindSpotCameraController = this.cameraController;
        if (blindSpotCameraController != null && !StringsKt.isBlank(this.activeCameraId)) {
            this.activeCameraId = cameraId;
            BlindSpotCameraController.updateSpecAndCamera$default(blindSpotCameraController, cameraId, spec, 0L, 4, null);
            return;
        }
        this.activeCameraId = cameraId;
        Context applicationContext = this.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        BlindSpotStageView blindSpotStageView3 = this.stageView;
        if (blindSpotStageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stageView");
            blindSpotStageView3 = null;
        }
        BlindSpotCameraController blindSpotCameraController2 = new BlindSpotCameraController(applicationContext, blindSpotStageView3, cameraId, spec, this.host, 0L, false, false, 0L, null, new Function1() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return BlindSpotFloatingWindowView.startOrUpdateLive$lambda$22(this.f$0, (String) obj);
            }
        }, false, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda6
            public final Object invoke() {
                return BlindSpotFloatingWindowView.startOrUpdateLive$lambda$23(this.f$0);
            }
        }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda7
            public final Object invoke() {
                return BlindSpotFloatingWindowView.startOrUpdateLive$lambda$24(this.f$0);
            }
        }, new Function0() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda8
            public final Object invoke() {
                return BlindSpotFloatingWindowView.startOrUpdateLive$lambda$25(this.f$0);
            }
        }, 3040, null);
        this.cameraController = blindSpotCameraController2;
        blindSpotCameraController2.attach();
        LinearLayout linearLayout3 = this.headerBar;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout3 = null;
        }
        linearLayout3.setVisibility(8);
        LinearLayout linearLayout4 = this.controlHudBar;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
            linearLayout4 = null;
        }
        linearLayout4.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startOrUpdateLive$lambda$24(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        if (!blindSpotFloatingWindowView.destroyed) {
            blindSpotFloatingWindowView.onCameraAbort.invoke(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startOrUpdateLive$lambda$25(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        if (!blindSpotFloatingWindowView.destroyed) {
            blindSpotFloatingWindowView.onCameraAbort.invoke(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startOrUpdateLive$lambda$23(BlindSpotFloatingWindowView blindSpotFloatingWindowView) {
        if (!blindSpotFloatingWindowView.destroyed) {
            blindSpotFloatingWindowView.onCameraAbort.invoke(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startOrUpdateLive$lambda$22(BlindSpotFloatingWindowView blindSpotFloatingWindowView, String str) {
        blindSpotFloatingWindowView.cameraStatusText = str;
        if (!blindSpotFloatingWindowView.destroyed) {
            blindSpotFloatingWindowView.renderStatusPill();
        }
        return Unit.INSTANCE;
    }

    public final void destroy() {
        if (this.destroyed) {
            return;
        }
        this.destroyed = true;
        this.handler.removeCallbacksAndMessages(null);
        BlindSpotCameraController blindSpotCameraController = this.cameraController;
        if (blindSpotCameraController != null) {
            BlindSpotCameraController.release$default(blindSpotCameraController, null, 1, null);
        }
        this.cameraController = null;
    }

    private final void fpPaintChromePhase() {
        String str;
        String str2;
        GradientDrawable gradientDrawableSecondaryGlassButton;
        GradientDrawable gradientDrawableSecondaryGlassButton2;
        boolean zFpVerifyRhSide = this.activeSpec.fpVerifyRhSide();
        if (this.activeSpec.fpFetchVelKnown()) {
            str = " · " + MathKt.roundToInt(this.activeSpec.fpFetchVelKmh()) + " km/h";
        } else {
            str = "";
        }
        TextView textView = this.headerTitleText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerTitleText");
            textView = null;
        }
        boolean z = this.zh;
        if (z && zFpVerifyRhSide) {
            str2 = "右侧补盲" + str;
        } else if (z && !zFpVerifyRhSide) {
            str2 = "左侧补盲" + str;
        } else if (zFpVerifyRhSide) {
            str2 = "Right Blind-Spot" + str;
        } else {
            str2 = "Left Blind-Spot" + str;
        }
        textView.setText(str2);
        boolean zFpPullFisheyeDewarp = BlindSpotPrefs.INSTANCE.fpPullFisheyeDewarp(this.activity);
        boolean zFpPullLowVelPip = BlindSpotPrefs.INSTANCE.fpPullLowVelPip(this.activity);
        TextView textView3 = this.hudDewarpBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudDewarpBtn");
            textView3 = null;
        }
        if (zFpPullFisheyeDewarp) {
            gradientDrawableSecondaryGlassButton = BlindSpotUiTheme.INSTANCE.primaryCopperButton(this.ui, 9);
        } else {
            gradientDrawableSecondaryGlassButton = BlindSpotUiTheme.INSTANCE.secondaryGlassButton(this.ui, true, 9);
        }
        textView3.setBackground(gradientDrawableSecondaryGlassButton);
        TextView textView4 = this.hudDewarpBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudDewarpBtn");
            textView4 = null;
        }
        int i = BlindSpotUiTheme.PRIMARY_CTA_TEXT;
        textView4.setTextColor(zFpPullFisheyeDewarp ? -12899037 : -1117191);
        TextView textView5 = this.hudPipBtn;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudPipBtn");
            textView5 = null;
        }
        if (zFpPullLowVelPip) {
            gradientDrawableSecondaryGlassButton2 = BlindSpotUiTheme.INSTANCE.primaryCopperButton(this.ui, 9);
        } else {
            gradientDrawableSecondaryGlassButton2 = BlindSpotUiTheme.INSTANCE.secondaryGlassButton(this.ui, true, 9);
        }
        textView5.setBackground(gradientDrawableSecondaryGlassButton2);
        TextView textView6 = this.hudPipBtn;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudPipBtn");
            textView6 = null;
        }
        if (!zFpPullLowVelPip) {
            i = -1117191;
        }
        textView6.setTextColor(i);
        boolean zIsEmpty = BlindSpotDeviceScanner.listSecondaryDisplays$default(BlindSpotDeviceScanner.INSTANCE, this.activity, false, 2, null).isEmpty();
        TextView textView7 = this.hudSecondaryBtn;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudSecondaryBtn");
        } else {
            textView2 = textView7;
        }
        textView2.setVisibility(zIsEmpty ? 8 : 0);
        renderStatusPill();
    }

    private final void renderStatusPill() {
        String str = this.cameraStatusText;
        TextView textView = null;
        if (str == null || StringsKt.isBlank(str)) {
            TextView textView2 = this.statusPill;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView3 = this.statusPill;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            textView3 = null;
        }
        textView3.setText(str);
        TextView textView4 = this.statusPill;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
        } else {
            textView = textView4;
        }
        textView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleChrome() {
        LinearLayout linearLayout = this.headerBar;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() != 0) {
            LinearLayout linearLayout3 = this.controlHudBar;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
                linearLayout3 = null;
            }
            if (linearLayout3.getVisibility() != 0) {
                fpPaintChromePhase();
                LinearLayout linearLayout4 = this.headerBar;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerBar");
                    linearLayout4 = null;
                }
                linearLayout4.setVisibility(0);
                LinearLayout linearLayout5 = this.controlHudBar;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
                } else {
                    linearLayout2 = linearLayout5;
                }
                linearLayout2.setVisibility(0);
                scheduleChromeHide();
                return;
            }
        }
        this.handler.removeCallbacks(this.hideChromeRunnable);
        LinearLayout linearLayout6 = this.headerBar;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout6 = null;
        }
        linearLayout6.setVisibility(8);
        LinearLayout linearLayout7 = this.controlHudBar;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
        } else {
            linearLayout2 = linearLayout7;
        }
        linearLayout2.setVisibility(8);
    }

    private final void scheduleChromeHide() {
        this.handler.removeCallbacks(this.hideChromeRunnable);
        this.handler.postDelayed(this.hideChromeRunnable, CHROME_AUTO_HIDE_MS);
    }

    private final void installHeaderDragHandler(View target) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final int iDp = dp(6);
        target.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return BlindSpotFloatingWindowView.installHeaderDragHandler$lambda$26(floatRef, floatRef2, intRef, this, intRef2, booleanRef, iDp, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installHeaderDragHandler$lambda$26(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.IntRef intRef, BlindSpotFloatingWindowView blindSpotFloatingWindowView, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, int i, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            intRef.element = blindSpotFloatingWindowView.currentRect.getLeft();
            intRef2.element = blindSpotFloatingWindowView.currentRect.getTop();
            booleanRef.element = false;
            blindSpotFloatingWindowView.handler.removeCallbacks(blindSpotFloatingWindowView.hideChromeRunnable);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iRoundToInt = MathKt.roundToInt(motionEvent.getRawX() - floatRef.element);
                int iRoundToInt2 = MathKt.roundToInt(motionEvent.getRawY() - floatRef2.element);
                if (!booleanRef.element && (Math.abs(iRoundToInt) > i || Math.abs(iRoundToInt2) > i)) {
                    booleanRef.element = true;
                }
                if (booleanRef.element && blindSpotFloatingWindowView.viewportW > 0 && blindSpotFloatingWindowView.viewportH > 0) {
                    int iFpOpMarginPx = blindSpotFloatingWindowView.fpOpMarginPx();
                    int iCoerceAtLeast = RangesKt.coerceAtLeast((blindSpotFloatingWindowView.viewportW - blindSpotFloatingWindowView.currentRect.getWidth()) - iFpOpMarginPx, iFpOpMarginPx);
                    int iCoerceAtLeast2 = RangesKt.coerceAtLeast((blindSpotFloatingWindowView.viewportH - blindSpotFloatingWindowView.currentRect.getHeight()) - iFpOpMarginPx, iFpOpMarginPx);
                    blindSpotFloatingWindowView.fpCommitBounds(ResolvedBlindSpotWindowRect.copy$default(blindSpotFloatingWindowView.currentRect, RangesKt.coerceIn(intRef.element + iRoundToInt, iFpOpMarginPx, iCoerceAtLeast), RangesKt.coerceIn(intRef2.element + iRoundToInt2, iFpOpMarginPx, iCoerceAtLeast2), 0, 0, 12, null), false);
                }
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        if (booleanRef.element) {
            blindSpotFloatingWindowView.boundsStore.save(blindSpotFloatingWindowView.currentRect, blindSpotFloatingWindowView.viewportW, blindSpotFloatingWindowView.viewportH);
        }
        blindSpotFloatingWindowView.scheduleChromeHide();
        return true;
    }

    private final void fpDeployScaleProc(final BlindSpotResizeGripView blindSpotResizeGripView) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.currentRect;
        blindSpotResizeGripView.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda9
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return BlindSpotFloatingWindowView.installResizeHandler$lambda$27(floatRef, floatRef2, objectRef, this, blindSpotResizeGripView, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean installResizeHandler$lambda$27(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.ObjectRef objectRef, BlindSpotFloatingWindowView blindSpotFloatingWindowView, BlindSpotResizeGripView blindSpotResizeGripView, View view, MotionEvent motionEvent) throws NoWhenBranchMatchedException {
        int actionMasked = motionEvent.getActionMasked();
        TextView textView = null;
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            objectRef.element = blindSpotFloatingWindowView.currentRect;
            blindSpotResizeGripView.setResizing(true);
            blindSpotFloatingWindowView.performHapticFeedback(1);
            blindSpotFloatingWindowView.handler.removeCallbacks(blindSpotFloatingWindowView.hideChromeRunnable);
            TextView textView2 = blindSpotFloatingWindowView.resizeBadge;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
                textView2 = null;
            }
            textView2.setText(((ResolvedBlindSpotWindowRect) objectRef.element).getWidth() + " × " + ((ResolvedBlindSpotWindowRect) objectRef.element).getHeight());
            TextView textView3 = blindSpotFloatingWindowView.resizeBadge;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
            } else {
                textView = textView3;
            }
            textView.setVisibility(0);
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                ResolvedBlindSpotWindowRect resolvedBlindSpotWindowRectFpDeriveResizedSideZoneViewportRect = BlindSpotUiThemeKt.fpDeriveResizedSideZoneViewportRect((ResolvedBlindSpotWindowRect) objectRef.element, blindSpotResizeGripView.getCorner(), MathKt.roundToInt(motionEvent.getRawX() - floatRef.element), MathKt.roundToInt(motionEvent.getRawY() - floatRef2.element), blindSpotFloatingWindowView.viewportW, blindSpotFloatingWindowView.viewportH, blindSpotFloatingWindowView.fpMinSpanPx(), blindSpotFloatingWindowView.fpMinTallPx(), blindSpotFloatingWindowView.fpOpMarginPx());
                blindSpotFloatingWindowView.fpCommitBounds(resolvedBlindSpotWindowRectFpDeriveResizedSideZoneViewportRect, false);
                TextView textView4 = blindSpotFloatingWindowView.resizeBadge;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
                } else {
                    textView = textView4;
                }
                textView.setText(resolvedBlindSpotWindowRectFpDeriveResizedSideZoneViewportRect.getWidth() + " × " + resolvedBlindSpotWindowRectFpDeriveResizedSideZoneViewportRect.getHeight());
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        blindSpotResizeGripView.setResizing(false);
        TextView textView5 = blindSpotFloatingWindowView.resizeBadge;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
        } else {
            textView = textView5;
        }
        textView.setVisibility(8);
        blindSpotFloatingWindowView.boundsStore.save(blindSpotFloatingWindowView.currentRect, blindSpotFloatingWindowView.viewportW, blindSpotFloatingWindowView.viewportH);
        blindSpotFloatingWindowView.scheduleChromeHide();
        return true;
    }

    private final void fpCommitBounds(ResolvedBlindSpotWindowRect resolvedBlindSpotWindowRect, boolean z) {
        this.currentRect = resolvedBlindSpotWindowRect;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(resolvedBlindSpotWindowRect.getWidth(), resolvedBlindSpotWindowRect.getHeight(), 51);
        }
        layoutParams2.gravity = 51;
        layoutParams2.width = resolvedBlindSpotWindowRect.getWidth();
        layoutParams2.height = resolvedBlindSpotWindowRect.getHeight();
        layoutParams2.leftMargin = resolvedBlindSpotWindowRect.getLeft();
        layoutParams2.topMargin = resolvedBlindSpotWindowRect.getTop();
        setLayoutParams(layoutParams2);
        if (z) {
            this.boundsStore.save(resolvedBlindSpotWindowRect, this.viewportW, this.viewportH);
        }
    }

    private final int fpMinSpanPx() {
        return dp(280);
    }

    private final int fpMinTallPx() {
        return dp(170);
    }

    private final int fpOpMarginPx() {
        return dp(10);
    }

    private final int dp(int v) {
        return this.ui.dp(v);
    }

    private final LinearLayout.LayoutParams hudBtnLp() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(dp(6));
        return layoutParams;
    }

    private final TextView makeHeaderAction(String text, final Function0<Unit> onClick) {
        TextView textViewStyledText = styledText(text, 12.0f, -1117191, true, true);
        textViewStyledText.setBackground(BlindSpotUiTheme.INSTANCE.secondaryGlassButton(this.ui, true, 8));
        textViewStyledText.setPadding(dp(10), dp(5), dp(10), dp(5));
        textViewStyledText.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        return textViewStyledText;
    }

    private final TextView makeHudPill(String text, final Function0<Unit> onClick) {
        TextView textViewStyledText = styledText(text, 12.0f, -1117191, true, true);
        textViewStyledText.setBackground(BlindSpotUiTheme.INSTANCE.secondaryGlassButton(this.ui, true, 9));
        textViewStyledText.setPadding(dp(12), dp(6), dp(12), dp(6));
        textViewStyledText.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.blindspot.BlindSpotFloatingWindowView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        return textViewStyledText;
    }

    static /* synthetic */ TextView styledText$default(BlindSpotFloatingWindowView blindSpotFloatingWindowView, String str, float f, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        return blindSpotFloatingWindowView.styledText(str, f, i, z, z2);
    }

    private final TextView styledText(String text, float sp, int color, boolean bold, boolean singleLine) {
        TextView textView = new TextView(this.activity);
        textView.setText(text);
        textView.setTextSize(0, this.ui.spPx(sp));
        textView.setTextColor(color);
        if (bold) {
            textView.setTypeface(textView.getTypeface(), 1);
        }
        if (singleLine) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        return textView;
    }

    /* JADX INFO: compiled from: BlindSpotFloatingWindowView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zcplay/ext/blindspot/BlindSpotFloatingWindowView$Companion;", "", "<init>", "()V", "CHROME_AUTO_HIDE_MS", "", BlindSpotExtensionPlugin.MODULE_ID}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
