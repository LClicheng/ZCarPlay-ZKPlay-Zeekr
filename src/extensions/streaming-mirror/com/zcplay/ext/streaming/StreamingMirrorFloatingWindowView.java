package com.zcplay.ext.streaming;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.shilapi.xcertplay.AirPlayPersistence;
import com.shilapi.xcertplay.StreamingMirrorPresenterImpl;
import com.shilapi.xcertplay.StreamingMirrorPresenterImplKt;
import com.shilapi.xcertplay.media.StreamingMirrorPluginManager;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StreamingMirrorFloatingWindowView.kt */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u008f\u00012\u00020\u0001:\u0002\u008f\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010L\u001a\u00020\bH\u0002J\b\u0010M\u001a\u00020\bH\u0002J\b\u0010N\u001a\u00020\bH\u0002J\b\u0010O\u001a\u00020\bH\u0002J\u0016\u0010P\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010R\u001a\u00020\u0014J.\u0010S\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001e2\u0006\u0010U\u001a\u00020 2\u0006\u0010V\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u00142\u0006\u0010X\u001a\u00020\rJ&\u0010Y\u001a\u00020\b2\u0006\u0010U\u001a\u00020 2\u0006\u0010V\u001a\u00020\r2\u0006\u0010W\u001a\u00020\u00142\u0006\u0010X\u001a\u00020\rJ\u001e\u0010Z\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001e2\u0006\u0010U\u001a\u00020 2\u0006\u0010V\u001a\u00020\rJ\u0006\u0010[\u001a\u00020\bJ\u0006\u0010\\\u001a\u00020\bJ\u0006\u0010]\u001a\u00020\bJ\u0006\u0010^\u001a\u00020\rJ\u0016\u0010_\u001a\u00020\b2\u0006\u0010Q\u001a\u00020\u00142\u0006\u0010R\u001a\u00020\u0014J\u0006\u0010`\u001a\u00020\bJ\u0010\u0010a\u001a\u00020\b2\u0006\u0010b\u001a\u00020\rH\u0002J\b\u0010c\u001a\u00020\bH\u0002J\b\u0010d\u001a\u00020\bH\u0002J\b\u0010e\u001a\u00020\bH\u0002J\b\u0010f\u001a\u00020\bH\u0002J\b\u0010g\u001a\u00020\bH\u0002J\b\u0010h\u001a\u00020\bH\u0002J\b\u0010i\u001a\u00020\u001eH\u0002J\b\u0010j\u001a\u00020\bH\u0002J\b\u0010k\u001a\u00020\bH\u0002J\b\u0010l\u001a\u00020\bH\u0002J\b\u0010m\u001a\u00020\bH\u0002J\b\u0010n\u001a\u00020\bH\u0002J\u0010\u0010o\u001a\u00020\b2\u0006\u0010p\u001a\u00020\u0017H\u0002J\b\u0010q\u001a\u00020\bH\u0002J\u0010\u0010r\u001a\u00020\b2\u0006\u0010s\u001a\u00020FH\u0002J\b\u0010t\u001a\u00020\bH\u0002J\b\u0010u\u001a\u00020\bH\u0002J \u0010v\u001a\u00020\b2\u0006\u0010w\u001a\u00020.2\u0006\u0010x\u001a\u00020\u001e2\u0006\u0010y\u001a\u00020\rH\u0002J\b\u0010z\u001a\u00020\bH\u0002J\b\u0010{\u001a\u00020\bH\u0002J\b\u0010|\u001a\u00020\bH\u0002J\b\u0010}\u001a\u00020\u0014H\u0002J\b\u0010~\u001a\u00020\u0014H\u0002J*\u0010\u007f\u001a\u00020.2\u0006\u0010x\u001a\u00020\u001e2\t\b\u0002\u0010\u0080\u0001\u001a\u00020\r2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J+\u0010\u0082\u0001\u001a\u00020.2\u0006\u0010x\u001a\u00020\u001e2\t\b\u0002\u0010\u0083\u0001\u001a\u00020\r2\r\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\n\u0010\u0084\u0001\u001a\u00030\u0085\u0001H\u0002J\n\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0002J:\u0010\u0087\u0001\u001a\u00020.2\u0007\u0010\u0088\u0001\u001a\u00020\u001e2\u0007\u0010\u0089\u0001\u001a\u00020 2\u0007\u0010\u008a\u0001\u001a\u00020\u00142\t\b\u0002\u0010\u008b\u0001\u001a\u00020\r2\t\b\u0002\u0010\u008c\u0001\u001a\u00020\rH\u0002J\u0012\u0010\u008d\u0001\u001a\u00020\u00142\u0007\u0010\u008e\u0001\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u000200X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020FX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020.X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0090\u0001"}, d2 = {"Lcom/zcplay/ext/streaming/StreamingMirrorFloatingWindowView;", "Landroid/widget/FrameLayout;", "activity", "Landroid/app/Activity;", "boundsStore", "Lcom/zcplay/ext/streaming/MirrorWindowBoundsStore;", "onSettingsMutated", "Lkotlin/Function0;", "", "onRequestClose", "<init>", "(Landroid/app/Activity;Lcom/zcplay/ext/streaming/MirrorWindowBoundsStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "zh", "", "night", "ui", "Lcom/zcplay/ext/streaming/MirrorUiScaler;", "handler", "Landroid/os/Handler;", "viewportW", "", "viewportH", "currentRect", "Lcom/zcplay/ext/streaming/ResolvedMirrorWindowRect;", "restoredFloatingRect", "fullScreenMode", "sizePresetIndex", "previewW", "previewH", "activeCameraId", "", "activeCropScale", "", "activeHorizontalFlip", "activeRotationDegrees", "activeFillMode", "cameraStatusText", "localCameraPausedByHost", "lastSecondaryActive", "destroyed", "cameraController", "Lcom/shilapi/xcertplay/StreamingMirrorPresenterImpl$MirrorCameraController;", "videoLayer", "textureView", "Landroid/view/TextureView;", "statusPill", "Landroid/widget/TextView;", "controlHudBar", "Landroid/widget/LinearLayout;", "hudRotateBtn", "hudScaleBtn", "hudSnapBtn", "hudFlipBtn", "hudCropBtn", "hudCameraBtn", "remoteClusterLayer", "remoteTitle", "remoteSub", "remoteRotateBtn", "remoteScaleBtn", "remoteFlipBtn", "remoteCropBtn", "remoteCameraBtn", "headerBar", "headerDot", "Landroid/view/View;", "headerTitleText", "headerFullBtn", "headerDisplayBtn", "leftResizeGrip", "Lcom/zcplay/ext/streaming/MirrorResizeGripView;", "rightResizeGrip", "resizeBadge", "stateListener", "hideChromeRunnable", "Ljava/lang/Runnable;", "buildVideoLayer", "buildRemoteLayer", "buildHeaderBar", "buildResizeOverlay", "applyInitialBounds", "vw", "vh", "startOrUpdateLive", "cameraId", "cropScale", "horizontalFlip", "rotationDegrees", "fillMode", "applyPresentation", "switchCamera", "pauseLocalCameraForSecondary", "onHostPaused", "onHostResumed", "exitFullScreenIfActive", "onHostViewportChanged", "destroy", "ensureLocalCameraStarted", "forceRecreate", "releaseLocalCameraOnly", "projectToSecondaryDisplay", "recallFromSecondaryToMainWindow", "toggleHorizontalFlip", "cycleCropPreset", "cycleCamera", "resolveDefaultCameraId", "toggleFullScreen", "enterFullScreen", "exitFullScreen", "snapWindowToCameraAspect", "cycleWindowSizePreset", "applyBoundsRect", "rect", "installHeaderDragListener", "installResizeGripListener", "grip", "renderStatusPill", "renderState", "applyTogglePillStyle", "btn", "label", "active", "toggleChrome", "rescheduleIfLocalLive", "scheduleChromeHide", "minWindowWidthPx", "minWindowHeightPx", "makeHeaderAction", "danger", "onClick", "makeHudPill", "primary", "headerBtnLp", "Landroid/widget/LinearLayout$LayoutParams;", "hudBtnLp", "styledText", "content", "spSize", "color", "bold", "singleLine", "dp", "v", "Companion", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StreamingMirrorFloatingWindowView extends FrameLayout {

    @Deprecated
    public static final long CHROME_AUTO_HIDE_MS = 3500;
    private static final Companion Companion = new Companion(null);
    private String activeCameraId;
    private float activeCropScale;
    private boolean activeFillMode;
    private boolean activeHorizontalFlip;
    private int activeRotationDegrees;
    private final Activity activity;
    private final MirrorWindowBoundsStore boundsStore;
    private StreamingMirrorPresenterImpl.MirrorCameraController cameraController;
    private String cameraStatusText;
    private LinearLayout controlHudBar;
    private ResolvedMirrorWindowRect currentRect;
    private boolean destroyed;
    private boolean fullScreenMode;
    private final Handler handler;
    private LinearLayout headerBar;
    private TextView headerDisplayBtn;
    private View headerDot;
    private TextView headerFullBtn;
    private TextView headerTitleText;
    private final Runnable hideChromeRunnable;
    private TextView hudCameraBtn;
    private TextView hudCropBtn;
    private TextView hudFlipBtn;
    private TextView hudRotateBtn;
    private TextView hudScaleBtn;
    private TextView hudSnapBtn;
    private boolean lastSecondaryActive;
    private MirrorResizeGripView leftResizeGrip;
    private boolean localCameraPausedByHost;
    private final boolean night;
    private final Function0<Unit> onRequestClose;
    private final Function0<Unit> onSettingsMutated;
    private int previewH;
    private int previewW;
    private TextView remoteCameraBtn;
    private LinearLayout remoteClusterLayer;
    private TextView remoteCropBtn;
    private TextView remoteFlipBtn;
    private TextView remoteRotateBtn;
    private TextView remoteScaleBtn;
    private TextView remoteSub;
    private TextView remoteTitle;
    private TextView resizeBadge;
    private ResolvedMirrorWindowRect restoredFloatingRect;
    private MirrorResizeGripView rightResizeGrip;
    private int sizePresetIndex;
    private final Function0<Unit> stateListener;
    private TextView statusPill;
    private TextureView textureView;
    private final MirrorUiScaler ui;
    private FrameLayout videoLayer;
    private int viewportH;
    private int viewportW;
    private final boolean zh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamingMirrorFloatingWindowView(Activity activity, MirrorWindowBoundsStore mirrorWindowBoundsStore, Function0<Unit> function0, Function0<Unit> function1) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mirrorWindowBoundsStore, "boundsStore");
        Intrinsics.checkNotNullParameter(function0, "onSettingsMutated");
        Intrinsics.checkNotNullParameter(function1, "onRequestClose");
        this.activity = activity;
        this.boundsStore = mirrorWindowBoundsStore;
        this.onSettingsMutated = function0;
        this.onRequestClose = function1;
        this.zh = MirrorLanguageKt.fpFlipChinese(activity);
        boolean zIsNight = MirrorWindowTheme.INSTANCE.isNight(activity);
        this.night = zIsNight;
        MirrorUiScaler mirrorUiScaler = new MirrorUiScaler(activity, MirrorWindowTheme.INSTANCE.resolveScale(activity));
        this.ui = mirrorUiScaler;
        this.handler = new Handler(Looper.getMainLooper());
        this.currentRect = new ResolvedMirrorWindowRect(0, 0, 0, 0);
        this.previewW = 1920;
        this.previewH = 1080;
        this.activeCameraId = "";
        this.activeCropScale = 1.0f;
        Function0<Unit> function2 = new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda1
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.stateListener$lambda$1(this.f$0);
            }
        };
        this.stateListener = function2;
        this.hideChromeRunnable = new Runnable() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                StreamingMirrorFloatingWindowView.hideChromeRunnable$lambda$2(this.f$0);
            }
        };
        setBackground(MirrorWindowTheme.INSTANCE.glassCard(mirrorUiScaler, zIsNight, 20));
        setClipToOutline(true);
        setElevation(mirrorUiScaler.dpF(18.0f));
        setClickable(true);
        setFocusable(true);
        fpComposeVisualLayer();
        fpComposePeerLayer();
        buildHeaderBar();
        buildResizeOverlay();
        StreamingMirrorPresenterImpl.INSTANCE.addStateListener(function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stateListener$lambda$1(final StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.handler.post(new Runnable() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda24
            @Override // java.lang.Runnable
            public final void run() {
                StreamingMirrorFloatingWindowView.stateListener$lambda$1$lambda$0(this.f$0);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stateListener$lambda$1$lambda$0(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        if (streamingMirrorFloatingWindowView.destroyed) {
            return;
        }
        streamingMirrorFloatingWindowView.renderState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hideChromeRunnable$lambda$2(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        if (streamingMirrorFloatingWindowView.destroyed || StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            return;
        }
        LinearLayout linearLayout = streamingMirrorFloatingWindowView.headerBar;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        LinearLayout linearLayout3 = streamingMirrorFloatingWindowView.controlHudBar;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
        } else {
            linearLayout2 = linearLayout3;
        }
        linearLayout2.setVisibility(8);
    }

    private final void fpComposeVisualLayer() {
        FrameLayout frameLayout = new FrameLayout(this.activity);
        frameLayout.setBackgroundColor(-16118510);
        this.videoLayer = frameLayout;
        this.textureView = new TextureView(this.activity);
        FrameLayout frameLayout2 = this.videoLayer;
        FrameLayout frameLayout3 = null;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLayer");
            frameLayout2 = null;
        }
        TextureView textureView = this.textureView;
        if (textureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureView");
            textureView = null;
        }
        frameLayout2.addView(textureView, new FrameLayout.LayoutParams(-1, -1, 17));
        TextView textViewStyledText$default = styledText$default(this, "", 13.0f, -1117191, true, false, 16, null);
        textViewStyledText$default.setGravity(17);
        textViewStyledText$default.setBackground(MirrorWindowTheme.INSTANCE.hudGlassBar(this.ui, 12));
        textViewStyledText$default.setPadding(dp(14), dp(8), dp(14), dp(8));
        textViewStyledText$default.setVisibility(8);
        this.statusPill = textViewStyledText$default;
        FrameLayout frameLayout4 = this.videoLayer;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLayer");
            frameLayout4 = null;
        }
        TextView textView = this.statusPill;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            textView = null;
        }
        frameLayout4.addView(textView, new FrameLayout.LayoutParams(-2, -2, 17));
        this.hudRotateBtn = makeHudPill$default(this, this.zh ? "横竖屏" : "Rotate", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda3
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildVideoLayer$lambda$5(this.f$0);
            }
        }, 2, null);
        this.hudScaleBtn = makeHudPill$default(this, this.zh ? "铺满" : "Fill", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda4
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildVideoLayer$lambda$6(this.f$0);
            }
        }, 2, null);
        this.hudSnapBtn = makeHudPill$default(this, this.zh ? "贴合" : "Fit", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda5
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildVideoLayer$lambda$7(this.f$0);
            }
        }, 2, null);
        this.hudFlipBtn = makeHudPill$default(this, this.zh ? "镜像" : "Mirror", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda6
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildVideoLayer$lambda$8(this.f$0);
            }
        }, 2, null);
        this.hudCropBtn = makeHudPill$default(this, this.zh ? "视野 1.0×" : "Zoom 1.0×", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda7
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildVideoLayer$lambda$9(this.f$0);
            }
        }, 2, null);
        this.hudCameraBtn = makeHudPill$default(this, this.zh ? "切换镜头" : "Camera", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda8
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildVideoLayer$lambda$10(this.f$0);
            }
        }, 2, null);
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView2 = this.hudRotateBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudRotateBtn");
            textView2 = null;
        }
        linearLayout.addView(textView2, hudBtnLp());
        TextView textView3 = this.hudScaleBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudScaleBtn");
            textView3 = null;
        }
        linearLayout.addView(textView3, hudBtnLp());
        TextView textView4 = this.hudSnapBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudSnapBtn");
            textView4 = null;
        }
        linearLayout.addView(textView4, hudBtnLp());
        TextView textView5 = this.hudFlipBtn;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudFlipBtn");
            textView5 = null;
        }
        linearLayout.addView(textView5, hudBtnLp());
        TextView textView6 = this.hudCropBtn;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudCropBtn");
            textView6 = null;
        }
        linearLayout.addView(textView6, hudBtnLp());
        TextView textView7 = this.hudCameraBtn;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudCameraBtn");
            textView7 = null;
        }
        linearLayout.addView(textView7);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.activity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackground(MirrorWindowTheme.INSTANCE.hudGlassBar(this.ui, 12));
        linearLayout2.setPadding(dp(10), dp(6), dp(10), dp(6));
        linearLayout2.setVisibility(8);
        linearLayout2.addView(horizontalScrollView, new LinearLayout.LayoutParams(-1, -2));
        this.controlHudBar = linearLayout2;
        FrameLayout frameLayout5 = this.videoLayer;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLayer");
            frameLayout5 = null;
        }
        LinearLayout linearLayout3 = this.controlHudBar;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
            linearLayout3 = null;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
        layoutParams.leftMargin = dp(38);
        layoutParams.rightMargin = dp(38);
        layoutParams.bottomMargin = dp(8);
        Unit unit = Unit.INSTANCE;
        frameLayout5.addView(linearLayout3, layoutParams);
        FrameLayout frameLayout6 = this.videoLayer;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLayer");
            frameLayout6 = null;
        }
        frameLayout6.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StreamingMirrorFloatingWindowView.buildVideoLayer$lambda$15(this.f$0, view);
            }
        });
        FrameLayout frameLayout7 = this.videoLayer;
        if (frameLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoLayer");
        } else {
            frameLayout3 = frameLayout7;
        }
        addView(frameLayout3, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildVideoLayer$lambda$5(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        int iCycleRotationDegrees$ext_streaming_mirror = StreamingMirrorPresenterImpl.INSTANCE.cycleRotationDegrees$ext_streaming_mirror(streamingMirrorFloatingWindowView.activity);
        streamingMirrorFloatingWindowView.activeRotationDegrees = iCycleRotationDegrees$ext_streaming_mirror;
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = streamingMirrorFloatingWindowView.cameraController;
        if (mirrorCameraController != null) {
            mirrorCameraController.updatePresentation(streamingMirrorFloatingWindowView.activeCropScale, streamingMirrorFloatingWindowView.activeHorizontalFlip, iCycleRotationDegrees$ext_streaming_mirror, streamingMirrorFloatingWindowView.activeFillMode);
        }
        streamingMirrorFloatingWindowView.renderState();
        streamingMirrorFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildVideoLayer$lambda$6(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        boolean z = StreamingMirrorPresenterImpl.INSTANCE.toggleFillMode$ext_streaming_mirror(streamingMirrorFloatingWindowView.activity);
        streamingMirrorFloatingWindowView.activeFillMode = z;
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = streamingMirrorFloatingWindowView.cameraController;
        if (mirrorCameraController != null) {
            mirrorCameraController.updatePresentation(streamingMirrorFloatingWindowView.activeCropScale, streamingMirrorFloatingWindowView.activeHorizontalFlip, streamingMirrorFloatingWindowView.activeRotationDegrees, z);
        }
        streamingMirrorFloatingWindowView.renderState();
        streamingMirrorFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildVideoLayer$lambda$7(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.fpSnapViewportToLensAspect();
        streamingMirrorFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildVideoLayer$lambda$8(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.fpFlipHorizontalFlip();
        streamingMirrorFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildVideoLayer$lambda$9(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.fpCycleClipTune();
        streamingMirrorFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildVideoLayer$lambda$10(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.fpCycleLens();
        streamingMirrorFloatingWindowView.scheduleChromeHide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildVideoLayer$lambda$15(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView, View view) {
        if (StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            return;
        }
        streamingMirrorFloatingWindowView.toggleChrome();
    }

    private final void fpComposePeerLayer() {
        TextView textViewStyledText = styledText(this.zh ? "正在副屏投影" : "Casting to another display", 18.0f, MirrorWindowTheme.INSTANCE.primaryText(this.night), true, true);
        textViewStyledText.setGravity(17);
        this.remoteTitle = textViewStyledText;
        TextView textViewStyledText$default = styledText$default(this, "", 13.0f, MirrorWindowTheme.INSTANCE.secondaryText(this.night), false, false, 24, null);
        textViewStyledText$default.setGravity(17);
        textViewStyledText$default.setPadding(0, dp(6), 0, dp(16));
        this.remoteSub = textViewStyledText$default;
        TextView textViewMakeHudPill = makeHudPill(this.zh ? "撤回本窗" : "Play here", true, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda10
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildRemoteLayer$lambda$18(this.f$0);
            }
        });
        this.remoteRotateBtn = makeHudPill$default(this, this.zh ? "横竖屏" : "Rotate", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda11
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildRemoteLayer$lambda$19(this.f$0);
            }
        }, 2, null);
        this.remoteScaleBtn = makeHudPill$default(this, this.zh ? "铺满" : "Fill", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda12
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildRemoteLayer$lambda$20(this.f$0);
            }
        }, 2, null);
        this.remoteFlipBtn = makeHudPill$default(this, this.zh ? "镜像" : "Mirror", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda13
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildRemoteLayer$lambda$21(this.f$0);
            }
        }, 2, null);
        this.remoteCropBtn = makeHudPill$default(this, this.zh ? "视野 1.0×" : "Zoom 1.0×", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda14
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildRemoteLayer$lambda$22(this.f$0);
            }
        }, 2, null);
        this.remoteCameraBtn = makeHudPill$default(this, this.zh ? "切换镜头" : "Camera", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda15
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildRemoteLayer$lambda$23(this.f$0);
            }
        }, 2, null);
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.addView(textViewMakeHudPill, hudBtnLp());
        TextView textView = this.remoteRotateBtn;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteRotateBtn");
            textView = null;
        }
        linearLayout.addView(textView, hudBtnLp());
        TextView textView3 = this.remoteScaleBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteScaleBtn");
            textView3 = null;
        }
        linearLayout.addView(textView3, hudBtnLp());
        TextView textView4 = this.remoteFlipBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteFlipBtn");
            textView4 = null;
        }
        linearLayout.addView(textView4, hudBtnLp());
        TextView textView5 = this.remoteCropBtn;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteCropBtn");
            textView5 = null;
        }
        linearLayout.addView(textView5, hudBtnLp());
        TextView textView6 = this.remoteCameraBtn;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteCameraBtn");
            textView6 = null;
        }
        linearLayout.addView(textView6);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this.activity);
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(this.activity);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(17);
        linearLayout2.setBackground(MirrorWindowTheme.INSTANCE.fpPeerBackdrop(this.night));
        linearLayout2.setPadding(dp(24), dp(48), dp(24), dp(24));
        linearLayout2.setVisibility(8);
        TextView textView7 = this.remoteTitle;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteTitle");
            textView7 = null;
        }
        linearLayout2.addView(textView7);
        TextView textView8 = this.remoteSub;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteSub");
        } else {
            textView2 = textView8;
        }
        linearLayout2.addView(textView2);
        linearLayout2.addView(horizontalScrollView, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewStyledText$default2 = styledText$default(this, this.zh ? "提示：点击右上角「收起」可隐藏本遥控窗，仪表/副屏画面将保持持续显示。" : "Tap Hide to close the controls. The video will stay on the other display.", 11.5f, MirrorWindowTheme.INSTANCE.faintText(this.night), false, false, 24, null);
        textViewStyledText$default2.setGravity(17);
        textViewStyledText$default2.setPadding(dp(20), dp(14), dp(20), 0);
        linearLayout2.addView(textViewStyledText$default2);
        this.remoteClusterLayer = linearLayout2;
        addView(linearLayout2, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRemoteLayer$lambda$18(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.fpRecallFromSubToMainViewport();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRemoteLayer$lambda$19(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.activeRotationDegrees = StreamingMirrorPresenterImpl.INSTANCE.cycleRotationDegrees$ext_streaming_mirror(streamingMirrorFloatingWindowView.activity);
        streamingMirrorFloatingWindowView.renderState();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRemoteLayer$lambda$20(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.activeFillMode = StreamingMirrorPresenterImpl.INSTANCE.toggleFillMode$ext_streaming_mirror(streamingMirrorFloatingWindowView.activity);
        streamingMirrorFloatingWindowView.renderState();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRemoteLayer$lambda$21(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.fpFlipHorizontalFlip();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRemoteLayer$lambda$22(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.fpCycleClipTune();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildRemoteLayer$lambda$23(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.fpCycleLens();
        return Unit.INSTANCE;
    }

    private final void buildHeaderBar() {
        View view = new View(this.activity);
        view.setBackground(MirrorWindowTheme.INSTANCE.dotDrawable(MirrorWindowTheme.INSTANCE.fpOpGoodDot(this.night)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dp(7), dp(7));
        layoutParams.setMarginEnd(dp(7));
        view.setLayoutParams(layoutParams);
        this.headerDot = view;
        TextView textViewStyledText = styledText(this.zh ? "流媒体后视镜" : "Digital Mirror", 14.0f, MirrorWindowTheme.INSTANCE.primaryText(true), true, true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams2.setMarginEnd(dp(6));
        textViewStyledText.setLayoutParams(layoutParams2);
        this.headerTitleText = textViewStyledText;
        TextView textViewMakeHeaderAction$default = makeHeaderAction$default(this, this.zh ? "缩放" : "Size", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda16
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildHeaderBar$lambda$32(this.f$0);
            }
        }, 2, null);
        this.headerFullBtn = makeHeaderAction$default(this, this.zh ? "全屏" : "Full", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda17
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildHeaderBar$lambda$33(this.f$0);
            }
        }, 2, null);
        this.headerDisplayBtn = makeHeaderAction$default(this, this.zh ? "副屏" : "Display", false, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda18
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildHeaderBar$lambda$34(this.f$0);
            }
        }, 2, null);
        TextView textViewMakeHeaderAction = makeHeaderAction(this.zh ? "收起" : "Hide", true, new Function0() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda19
            public final Object invoke() {
                return StreamingMirrorFloatingWindowView.buildHeaderBar$lambda$35(this.f$0);
            }
        });
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setBackground(MirrorWindowTheme.INSTANCE.hudGlassBar(this.ui, 0));
        linearLayout.setPadding(dp(12), dp(3), dp(8), dp(3));
        View view2 = new View(this.activity);
        view2.setBackground(MirrorWindowTheme.INSTANCE.sectionAccentBar(this.ui, this.night));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dp(3), dp(14));
        layoutParams3.setMarginEnd(dp(8));
        view2.setLayoutParams(layoutParams3);
        linearLayout.addView(view2);
        View view3 = this.headerDot;
        LinearLayout linearLayout2 = null;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerDot");
            view3 = null;
        }
        linearLayout.addView(view3);
        TextView textView = this.headerTitleText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerTitleText");
            textView = null;
        }
        linearLayout.addView(textView);
        linearLayout.addView(textViewMakeHeaderAction$default, headerBtnLp());
        TextView textView2 = this.headerFullBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerFullBtn");
            textView2 = null;
        }
        linearLayout.addView(textView2, headerBtnLp());
        TextView textView3 = this.headerDisplayBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerDisplayBtn");
            textView3 = null;
        }
        linearLayout.addView(textView3, headerBtnLp());
        linearLayout.addView(textViewMakeHeaderAction, new LinearLayout.LayoutParams(-2, -2));
        this.headerBar = linearLayout;
        installHeaderDragListener();
        LinearLayout linearLayout3 = this.headerBar;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
        } else {
            linearLayout2 = linearLayout3;
        }
        addView(linearLayout2, new FrameLayout.LayoutParams(-1, -2, 48));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaderBar$lambda$32(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        if (streamingMirrorFloatingWindowView.fullScreenMode) {
            streamingMirrorFloatingWindowView.fpExitCompleteSurface();
        }
        streamingMirrorFloatingWindowView.cycleWindowSizePreset();
        streamingMirrorFloatingWindowView.fpRescheduleIfNativeLive();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaderBar$lambda$33(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.toggleFullScreen();
        streamingMirrorFloatingWindowView.fpRescheduleIfNativeLive();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaderBar$lambda$34(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        if (StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            streamingMirrorFloatingWindowView.fpRecallFromSubToMainViewport();
        } else {
            streamingMirrorFloatingWindowView.fpProjectToSubPanel();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaderBar$lambda$35(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView) {
        streamingMirrorFloatingWindowView.onRequestClose.invoke();
        return Unit.INSTANCE;
    }

    private final void buildResizeOverlay() {
        TextView textViewStyledText = styledText("", 13.0f, -996961, true, true);
        textViewStyledText.setGravity(17);
        textViewStyledText.setBackground(MirrorWindowTheme.INSTANCE.hudGlassBar(this.ui, 10));
        textViewStyledText.setPadding(dp(12), dp(6), dp(12), dp(6));
        textViewStyledText.setVisibility(8);
        this.resizeBadge = textViewStyledText;
        MirrorResizeGripView mirrorResizeGripView = null;
        if (textViewStyledText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
            textViewStyledText = null;
        }
        addView(textViewStyledText, new FrameLayout.LayoutParams(-2, -2, 17));
        int iDp = dp(32);
        this.leftResizeGrip = new MirrorResizeGripView(this.activity, this.ui, MirrorResizeCorner.BOTTOM_LEFT);
        this.rightResizeGrip = new MirrorResizeGripView(this.activity, this.ui, MirrorResizeCorner.BOTTOM_RIGHT);
        MirrorResizeGripView mirrorResizeGripView2 = this.leftResizeGrip;
        if (mirrorResizeGripView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftResizeGrip");
            mirrorResizeGripView2 = null;
        }
        installResizeGripListener(mirrorResizeGripView2);
        MirrorResizeGripView mirrorResizeGripView3 = this.rightResizeGrip;
        if (mirrorResizeGripView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightResizeGrip");
            mirrorResizeGripView3 = null;
        }
        installResizeGripListener(mirrorResizeGripView3);
        MirrorResizeGripView mirrorResizeGripView4 = this.leftResizeGrip;
        if (mirrorResizeGripView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftResizeGrip");
            mirrorResizeGripView4 = null;
        }
        addView(mirrorResizeGripView4, new FrameLayout.LayoutParams(iDp, iDp, 83));
        MirrorResizeGripView mirrorResizeGripView5 = this.rightResizeGrip;
        if (mirrorResizeGripView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightResizeGrip");
        } else {
            mirrorResizeGripView = mirrorResizeGripView5;
        }
        addView(mirrorResizeGripView, new FrameLayout.LayoutParams(iDp, iDp, 85));
    }

    public final void applyInitialBounds(int vw, int vh) {
        this.viewportW = RangesKt.coerceAtLeast(vw, 1);
        this.viewportH = RangesKt.coerceAtLeast(vh, 1);
        applyBoundsRect(StreamingMirrorFloatingWindowViewKt.fpLocateFlipFloatViewportBounds(this.boundsStore.load(), this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8)));
    }

    public final void startOrUpdateLive(String cameraId, float cropScale, boolean horizontalFlip, int rotationDegrees, boolean fillMode) {
        Intrinsics.checkNotNullParameter(cameraId, "cameraId");
        if (this.destroyed) {
            return;
        }
        boolean z = (StringsKt.isBlank(this.activeCameraId) || Intrinsics.areEqual(this.activeCameraId, cameraId)) ? false : true;
        this.activeCameraId = cameraId;
        this.activeCropScale = cropScale;
        this.activeHorizontalFlip = horizontalFlip;
        this.activeRotationDegrees = StreamingMirrorPresenterImplKt.normalizeMirrorRotationDegrees(rotationDegrees);
        this.activeFillMode = fillMode;
        this.localCameraPausedByHost = false;
        if (!StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            fpGuardNativeLensStarted(z);
        }
        renderState();
        if (StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            return;
        }
        LinearLayout linearLayout = this.headerBar;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        LinearLayout linearLayout3 = this.controlHudBar;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
        } else {
            linearLayout2 = linearLayout3;
        }
        linearLayout2.setVisibility(8);
        scheduleChromeHide();
    }

    public final void fpCommitPresentation(float f, boolean z, int i, boolean z2) {
        if (this.destroyed) {
            return;
        }
        this.activeCropScale = f;
        this.activeHorizontalFlip = z;
        int iNormalizeMirrorRotationDegrees = StreamingMirrorPresenterImplKt.normalizeMirrorRotationDegrees(i);
        this.activeRotationDegrees = iNormalizeMirrorRotationDegrees;
        this.activeFillMode = z2;
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.cameraController;
        if (mirrorCameraController != null) {
            mirrorCameraController.updatePresentation(this.activeCropScale, this.activeHorizontalFlip, iNormalizeMirrorRotationDegrees, z2);
        }
        renderState();
    }

    public final void fpSwitchLens(String str, float f, boolean z) {
        Intrinsics.checkNotNullParameter(str, "cameraId");
        if (this.destroyed || StringsKt.isBlank(str)) {
            return;
        }
        this.activeCameraId = str;
        this.activeCropScale = f;
        this.activeHorizontalFlip = z;
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.cameraController;
        if (mirrorCameraController != null && !StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            mirrorCameraController.switchCamera(str, f, z);
            mirrorCameraController.updatePresentation(f, z, this.activeRotationDegrees, this.activeFillMode);
        } else if (!this.localCameraPausedByHost && !StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            fpGuardNativeLensStarted(true);
        }
        renderState();
    }

    public final void fpHoldNativeLensForSub() {
        fpDropNativeLensOnly();
        renderState();
    }

    public final void onHostPaused() {
        this.localCameraPausedByHost = true;
        this.handler.removeCallbacks(this.hideChromeRunnable);
        fpDropNativeLensOnly();
    }

    public final void onHostResumed() {
        if (this.destroyed) {
            return;
        }
        this.localCameraPausedByHost = false;
        this.activeCropScale = AirPlayPersistence.INSTANCE.loadStreamingMirrorCropScale(this.activity);
        this.activeHorizontalFlip = AirPlayPersistence.INSTANCE.loadStreamingMirrorFlip(this.activity);
        this.activeRotationDegrees = StreamingMirrorPresenterImpl.INSTANCE.loadRotationDegrees$ext_streaming_mirror(this.activity);
        this.activeFillMode = StreamingMirrorPresenterImpl.INSTANCE.loadFillMode$ext_streaming_mirror(this.activity);
        String strLoadStreamingMirrorCameraId = AirPlayPersistence.INSTANCE.loadStreamingMirrorCameraId(this.activity);
        if (!StringsKt.isBlank(strLoadStreamingMirrorCameraId)) {
            this.activeCameraId = strLoadStreamingMirrorCameraId;
        }
        if (!StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror() && !StringsKt.isBlank(this.activeCameraId)) {
            fpGuardNativeLensStarted(false);
            scheduleChromeHide();
        }
        renderState();
    }

    public final boolean fpExitCompleteSurfaceIfLive() {
        if (!this.fullScreenMode) {
            return false;
        }
        fpExitCompleteSurface();
        return true;
    }

    public final void onHostViewportChanged(int vw, int vh) {
        RememberedMirrorWindowBounds rememberedMirrorWindowBoundsLoad;
        if (this.destroyed || vw <= 0 || vh <= 0) {
            return;
        }
        if (vw == this.viewportW && vh == this.viewportH && this.currentRect.getWidth() > 0) {
            return;
        }
        int i = this.viewportW;
        int i2 = this.viewportH;
        this.viewportW = vw;
        this.viewportH = vh;
        if (this.fullScreenMode) {
            applyBoundsRect(new ResolvedMirrorWindowRect(0, 0, this.viewportW, this.viewportH));
            return;
        }
        if (this.currentRect.getWidth() > 0 && i > 0 && i2 > 0) {
            rememberedMirrorWindowBoundsLoad = new RememberedMirrorWindowBounds(this.currentRect.getLeft(), this.currentRect.getTop(), this.currentRect.getWidth(), this.currentRect.getHeight(), i, i2);
        } else {
            rememberedMirrorWindowBoundsLoad = this.boundsStore.load();
        }
        applyBoundsRect(StreamingMirrorFloatingWindowViewKt.fpLocateFlipFloatViewportBounds(rememberedMirrorWindowBoundsLoad, this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8)));
    }

    public final void destroy() {
        this.destroyed = true;
        this.handler.removeCallbacksAndMessages(null);
        StreamingMirrorPresenterImpl.INSTANCE.removeStateListener(this.stateListener);
        fpDropNativeLensOnly();
    }

    private final void fpGuardNativeLensStarted(boolean z) {
        if (this.destroyed || this.localCameraPausedByHost || StringsKt.isBlank(this.activeCameraId) || !StreamingMirrorPresenterImpl.INSTANCE.hasCameraPermission(this.activity)) {
            return;
        }
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.cameraController;
        if (mirrorCameraController != null) {
            if (z) {
                mirrorCameraController.switchCamera(this.activeCameraId, this.activeCropScale, this.activeHorizontalFlip);
            }
            mirrorCameraController.updatePresentation(this.activeCropScale, this.activeHorizontalFlip, this.activeRotationDegrees, this.activeFillMode);
            mirrorCameraController.ensureCameraHealthy();
            return;
        }
        this.cameraStatusText = this.zh ? "正在连接摄像头..." : "Connecting to camera…";
        Context applicationContext = this.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        TextureView textureView = this.textureView;
        if (textureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textureView");
            textureView = null;
        }
        String str = this.activeCameraId;
        float f = this.activeCropScale;
        boolean z2 = this.activeHorizontalFlip;
        StreamingMirrorPluginManager streamingMirrorPluginManager = StreamingMirrorPluginManager.INSTANCE;
        Context applicationContext2 = this.activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController2 = new StreamingMirrorPresenterImpl.MirrorCameraController(applicationContext, textureView, str, f, z2, streamingMirrorPluginManager.loadRuntimeConfig(applicationContext2), this.activeRotationDegrees, this.activeFillMode, new Function2() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda20
            public final Object invoke(Object obj, Object obj2) {
                return StreamingMirrorFloatingWindowView.ensureLocalCameraStarted$lambda$40(this.f$0, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, new Function1() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda21
            public final Object invoke(Object obj) {
                return StreamingMirrorFloatingWindowView.ensureLocalCameraStarted$lambda$41(this.f$0, (String) obj);
            }
        });
        this.cameraController = mirrorCameraController2;
        mirrorCameraController2.attach();
        StreamingMirrorPresenterImpl.INSTANCE.notifyMainFloatingStateChanged$ext_streaming_mirror();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureLocalCameraStarted$lambda$40(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView, int i, int i2) {
        if (i > 0 && i2 > 0) {
            streamingMirrorFloatingWindowView.previewW = i;
            streamingMirrorFloatingWindowView.previewH = i2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ensureLocalCameraStarted$lambda$41(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView, String str) {
        streamingMirrorFloatingWindowView.cameraStatusText = str;
        if (!streamingMirrorFloatingWindowView.destroyed) {
            streamingMirrorFloatingWindowView.renderStatusPill();
        }
        return Unit.INSTANCE;
    }

    private final void fpDropNativeLensOnly() {
        StreamingMirrorPresenterImpl.MirrorCameraController mirrorCameraController = this.cameraController;
        this.cameraController = null;
        if (mirrorCameraController != null) {
            try {
                Result.Companion companion = Result.Companion;
                StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this;
                StreamingMirrorPresenterImpl.MirrorCameraController.release$default(mirrorCameraController, null, 1, null);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        this.cameraStatusText = null;
    }

    private final void fpProjectToSubPanel() {
        Integer numResolvePreferredSecondaryDisplayId$ext_streaming_mirror = StreamingMirrorPresenterImpl.INSTANCE.resolvePreferredSecondaryDisplayId$ext_streaming_mirror(this.activity);
        if (numResolvePreferredSecondaryDisplayId$ext_streaming_mirror != null) {
            int iIntValue = numResolvePreferredSecondaryDisplayId$ext_streaming_mirror.intValue();
            String strFpLocateBaseLensUid = this.activeCameraId;
            if (StringsKt.isBlank(strFpLocateBaseLensUid)) {
                strFpLocateBaseLensUid = fpLocateBaseLensUid();
            }
            String str = strFpLocateBaseLensUid;
            if (StringsKt.isBlank(str)) {
                return;
            }
            fpDropNativeLensOnly();
            if (!StreamingMirrorPresenterImpl.INSTANCE.start(this.activity, str, iIntValue, this.activeCropScale, this.activeHorizontalFlip).getStarted() && !this.destroyed && !this.localCameraPausedByHost) {
                fpGuardNativeLensStarted(false);
            }
            renderState();
        }
    }

    private final void fpRecallFromSubToMainViewport() {
        StreamingMirrorPresenterImpl.INSTANCE.stopSecondaryOnly$ext_streaming_mirror(true);
        if (!this.destroyed && !this.localCameraPausedByHost) {
            String strFpLocateBaseLensUid = this.activeCameraId;
            if (StringsKt.isBlank(strFpLocateBaseLensUid)) {
                strFpLocateBaseLensUid = fpLocateBaseLensUid();
            }
            String str = strFpLocateBaseLensUid;
            if (!StringsKt.isBlank(str)) {
                this.activeCameraId = str;
                fpGuardNativeLensStarted(false);
            }
        }
        renderState();
        LinearLayout linearLayout = this.headerBar;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout = null;
        }
        linearLayout.setVisibility(0);
        LinearLayout linearLayout3 = this.controlHudBar;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
        } else {
            linearLayout2 = linearLayout3;
        }
        linearLayout2.setVisibility(8);
        scheduleChromeHide();
    }

    private final void fpFlipHorizontalFlip() {
        this.activeHorizontalFlip = !this.activeHorizontalFlip;
        AirPlayPersistence.INSTANCE.saveStreamingMirrorFlip(this.activity, this.activeHorizontalFlip);
        StreamingMirrorPresenterImpl.INSTANCE.updateTransform(this.activeCropScale, this.activeHorizontalFlip);
        this.onSettingsMutated.invoke();
        renderState();
    }

    private final void fpCycleClipTune() {
        Object obj;
        float[] crop_presets = StreamingMirrorPresenterImpl.INSTANCE.getCROP_PRESETS();
        if (crop_presets.length == 0) {
            return;
        }
        Iterator it = ArraysKt.getIndices(crop_presets).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                float fAbs = Math.abs(crop_presets[((Number) next).intValue()] - this.activeCropScale);
                do {
                    Object next2 = it.next();
                    float fAbs2 = Math.abs(crop_presets[((Number) next2).intValue()] - this.activeCropScale);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        next = next2;
                        fAbs = fAbs2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        Integer num = (Integer) obj;
        float f = crop_presets[((num != null ? num.intValue() : 0) + 1) % crop_presets.length];
        this.activeCropScale = f;
        AirPlayPersistence.INSTANCE.saveStreamingMirrorCropScale(this.activity, f);
        StreamingMirrorPresenterImpl.INSTANCE.updateTransform(this.activeCropScale, this.activeHorizontalFlip);
        this.onSettingsMutated.invoke();
        renderState();
    }

    private final void fpCycleLens() {
        List<StreamingMirrorPresenterImpl.CameraOption> listListCameras = StreamingMirrorPresenterImpl.INSTANCE.listCameras(this.activity);
        if (listListCameras.size() <= 1) {
            return;
        }
        Iterator<StreamingMirrorPresenterImpl.CameraOption> it = listListCameras.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getId(), this.activeCameraId)) {
                String id = listListCameras.get((RangesKt.coerceAtLeast(i, 0) + 1) % listListCameras.size()).getId();
                this.activeCameraId = id;
                StreamingMirrorPresenterImpl.INSTANCE.switchCameraLive$ext_streaming_mirror(this.activity, id);
                this.onSettingsMutated.invoke();
                renderState();
            }
            i++;
        }
        i = -1;
        String id2 = listListCameras.get((RangesKt.coerceAtLeast(i, 0) + 1) % listListCameras.size()).getId();
        this.activeCameraId = id2;
        StreamingMirrorPresenterImpl.INSTANCE.switchCameraLive$ext_streaming_mirror(this.activity, id2);
        this.onSettingsMutated.invoke();
        renderState();
    }

    private final String fpLocateBaseLensUid() {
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

    private final void toggleFullScreen() {
        if (this.fullScreenMode) {
            fpExitCompleteSurface();
        } else {
            fpEnterCompleteSurface();
        }
    }

    private final void fpEnterCompleteSurface() {
        if (this.fullScreenMode || this.viewportW <= 0 || this.viewportH <= 0) {
            return;
        }
        this.restoredFloatingRect = this.currentRect;
        this.fullScreenMode = true;
        setBackground(MirrorWindowTheme.INSTANCE.glassCard(this.ui, this.night, 0));
        MirrorResizeGripView mirrorResizeGripView = this.leftResizeGrip;
        TextView textView = null;
        if (mirrorResizeGripView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftResizeGrip");
            mirrorResizeGripView = null;
        }
        mirrorResizeGripView.setVisibility(8);
        MirrorResizeGripView mirrorResizeGripView2 = this.rightResizeGrip;
        if (mirrorResizeGripView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightResizeGrip");
            mirrorResizeGripView2 = null;
        }
        mirrorResizeGripView2.setVisibility(8);
        TextView textView2 = this.headerFullBtn;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerFullBtn");
        } else {
            textView = textView2;
        }
        textView.setText(this.zh ? "还原" : "Window");
        applyBoundsRect(new ResolvedMirrorWindowRect(0, 0, this.viewportW, this.viewportH));
        bringToFront();
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this;
            Result.constructor-impl(Boolean.valueOf(performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void fpExitCompleteSurface() {
        ResolvedMirrorWindowRect resolvedMirrorWindowRectFpLocateFlipFloatViewportBounds;
        if (this.fullScreenMode) {
            this.fullScreenMode = false;
            setBackground(MirrorWindowTheme.INSTANCE.glassCard(this.ui, this.night, 20));
            MirrorResizeGripView mirrorResizeGripView = this.leftResizeGrip;
            if (mirrorResizeGripView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftResizeGrip");
                mirrorResizeGripView = null;
            }
            mirrorResizeGripView.setVisibility(0);
            MirrorResizeGripView mirrorResizeGripView2 = this.rightResizeGrip;
            if (mirrorResizeGripView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightResizeGrip");
                mirrorResizeGripView2 = null;
            }
            mirrorResizeGripView2.setVisibility(0);
            TextView textView = this.headerFullBtn;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerFullBtn");
                textView = null;
            }
            textView.setText(this.zh ? "全屏" : "Full");
            ResolvedMirrorWindowRect resolvedMirrorWindowRect = this.restoredFloatingRect;
            if (resolvedMirrorWindowRect == null || (resolvedMirrorWindowRectFpLocateFlipFloatViewportBounds = StreamingMirrorFloatingWindowViewKt.fpLocateFlipFloatViewportBounds(new RememberedMirrorWindowBounds(resolvedMirrorWindowRect.getLeft(), resolvedMirrorWindowRect.getTop(), resolvedMirrorWindowRect.getWidth(), resolvedMirrorWindowRect.getHeight(), this.viewportW, this.viewportH), this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8))) == null) {
                resolvedMirrorWindowRectFpLocateFlipFloatViewportBounds = StreamingMirrorFloatingWindowViewKt.fpLocateFlipFloatViewportBounds(this.boundsStore.load(), this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8));
            }
            this.restoredFloatingRect = null;
            applyBoundsRect(resolvedMirrorWindowRectFpLocateFlipFloatViewportBounds);
            try {
                Result.Companion companion = Result.Companion;
                StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this;
                Result.constructor-impl(Boolean.valueOf(performHapticFeedback(4)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
    }

    private final void fpSnapViewportToLensAspect() {
        if (this.viewportW <= 0 || this.viewportH <= 0) {
            return;
        }
        if (this.fullScreenMode) {
            fpExitCompleteSurface();
        }
        ResolvedMirrorWindowRect resolvedMirrorWindowRectFpDeriveAspectSnappedFlipViewportRect = StreamingMirrorFloatingWindowViewKt.fpDeriveAspectSnappedFlipViewportRect(this.currentRect, this.previewW, this.previewH, this.activeRotationDegrees, this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8));
        applyBoundsRect(resolvedMirrorWindowRectFpDeriveAspectSnappedFlipViewportRect);
        this.boundsStore.save(resolvedMirrorWindowRectFpDeriveAspectSnappedFlipViewportRect, this.viewportW, this.viewportH);
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this;
            Result.constructor-impl(Boolean.valueOf(performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void cycleWindowSizePreset() {
        int i = (this.sizePresetIndex + 1) % 3;
        this.sizePresetIndex = i;
        ResolvedMirrorWindowRect resolvedMirrorWindowRectFpDeriveTuneFlipViewportRect = StreamingMirrorFloatingWindowViewKt.fpDeriveTuneFlipViewportRect(i, this.viewportW, this.viewportH, minWindowWidthPx(), minWindowHeightPx(), dp(8));
        applyBoundsRect(resolvedMirrorWindowRectFpDeriveTuneFlipViewportRect);
        this.boundsStore.save(resolvedMirrorWindowRectFpDeriveTuneFlipViewportRect, this.viewportW, this.viewportH);
        try {
            Result.Companion companion = Result.Companion;
            StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView = this;
            Result.constructor-impl(Boolean.valueOf(performHapticFeedback(4)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    private final void applyBoundsRect(ResolvedMirrorWindowRect rect) {
        this.currentRect = rect;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new FrameLayout.LayoutParams(rect.getWidth(), rect.getHeight(), 51);
        }
        layoutParams2.width = rect.getWidth();
        layoutParams2.height = rect.getHeight();
        layoutParams2.gravity = 51;
        layoutParams2.leftMargin = rect.getLeft();
        layoutParams2.topMargin = rect.getTop();
        setLayoutParams(layoutParams2);
    }

    private final void installHeaderDragListener() {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LinearLayout linearLayout = this.headerBar;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout = null;
        }
        linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda22
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return StreamingMirrorFloatingWindowView.installHeaderDragListener$lambda$55(this.f$0, floatRef, floatRef2, intRef, intRef2, booleanRef, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean installHeaderDragListener$lambda$55(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.IntRef intRef, Ref.IntRef intRef2, Ref.BooleanRef booleanRef, View view, MotionEvent motionEvent) {
        if (streamingMirrorFloatingWindowView.destroyed || streamingMirrorFloatingWindowView.fullScreenMode) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            intRef.element = streamingMirrorFloatingWindowView.currentRect.getLeft();
            intRef2.element = streamingMirrorFloatingWindowView.currentRect.getTop();
            booleanRef.element = false;
            streamingMirrorFloatingWindowView.handler.removeCallbacks(streamingMirrorFloatingWindowView.hideChromeRunnable);
            streamingMirrorFloatingWindowView.bringToFront();
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iRoundToInt = MathKt.roundToInt(motionEvent.getRawX() - floatRef.element);
                int iRoundToInt2 = MathKt.roundToInt(motionEvent.getRawY() - floatRef2.element);
                if (!booleanRef.element && (Math.abs(iRoundToInt) > 6 || Math.abs(iRoundToInt2) > 6)) {
                    booleanRef.element = true;
                    ViewParent parent = streamingMirrorFloatingWindowView.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
                if (booleanRef.element) {
                    int iDp = streamingMirrorFloatingWindowView.dp(8);
                    int iCoerceAtLeast = RangesKt.coerceAtLeast((streamingMirrorFloatingWindowView.viewportW - streamingMirrorFloatingWindowView.currentRect.getWidth()) - iDp, iDp);
                    int iCoerceAtLeast2 = RangesKt.coerceAtLeast((streamingMirrorFloatingWindowView.viewportH - streamingMirrorFloatingWindowView.currentRect.getHeight()) - iDp, iDp);
                    streamingMirrorFloatingWindowView.applyBoundsRect(ResolvedMirrorWindowRect.copy$default(streamingMirrorFloatingWindowView.currentRect, RangesKt.coerceIn(intRef.element + iRoundToInt, iDp, iCoerceAtLeast), RangesKt.coerceIn(intRef2.element + iRoundToInt2, iDp, iCoerceAtLeast2), 0, 0, 12, null));
                }
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        ViewParent parent2 = streamingMirrorFloatingWindowView.getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        if (booleanRef.element) {
            streamingMirrorFloatingWindowView.boundsStore.save(streamingMirrorFloatingWindowView.currentRect, streamingMirrorFloatingWindowView.viewportW, streamingMirrorFloatingWindowView.viewportH);
        }
        streamingMirrorFloatingWindowView.fpRescheduleIfNativeLive();
        return true;
    }

    private final void installResizeGripListener(final MirrorResizeGripView grip) {
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ResolvedMirrorWindowRect(0, 0, 0, 0);
        grip.setOnTouchListener(new View.OnTouchListener() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda23
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return StreamingMirrorFloatingWindowView.installResizeGripListener$lambda$57(this.f$0, floatRef, floatRef2, objectRef, grip, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean installResizeGripListener$lambda$57(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.ObjectRef objectRef, MirrorResizeGripView mirrorResizeGripView, View view, MotionEvent motionEvent) throws NoWhenBranchMatchedException {
        if (streamingMirrorFloatingWindowView.destroyed || streamingMirrorFloatingWindowView.fullScreenMode) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        TextView textView = null;
        if (actionMasked == 0) {
            floatRef.element = motionEvent.getRawX();
            floatRef2.element = motionEvent.getRawY();
            objectRef.element = streamingMirrorFloatingWindowView.currentRect;
            mirrorResizeGripView.setResizing(true);
            streamingMirrorFloatingWindowView.handler.removeCallbacks(streamingMirrorFloatingWindowView.hideChromeRunnable);
            ViewParent parent = streamingMirrorFloatingWindowView.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            streamingMirrorFloatingWindowView.bringToFront();
            TextView textView2 = streamingMirrorFloatingWindowView.resizeBadge;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
                textView2 = null;
            }
            textView2.setText(((ResolvedMirrorWindowRect) objectRef.element).getWidth() + " × " + ((ResolvedMirrorWindowRect) objectRef.element).getHeight());
            TextView textView3 = streamingMirrorFloatingWindowView.resizeBadge;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
            } else {
                textView = textView3;
            }
            textView.setVisibility(0);
            try {
                Result.Companion companion = Result.Companion;
                Result.constructor-impl(Boolean.valueOf(mirrorResizeGripView.performHapticFeedback(4)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                ResolvedMirrorWindowRect resolvedMirrorWindowRectFpDeriveResizedFlipViewportRect = StreamingMirrorFloatingWindowViewKt.fpDeriveResizedFlipViewportRect((ResolvedMirrorWindowRect) objectRef.element, mirrorResizeGripView.getCorner(), MathKt.roundToInt(motionEvent.getRawX() - floatRef.element), MathKt.roundToInt(motionEvent.getRawY() - floatRef2.element), streamingMirrorFloatingWindowView.viewportW, streamingMirrorFloatingWindowView.viewportH, streamingMirrorFloatingWindowView.minWindowWidthPx(), streamingMirrorFloatingWindowView.minWindowHeightPx(), streamingMirrorFloatingWindowView.dp(8));
                streamingMirrorFloatingWindowView.applyBoundsRect(resolvedMirrorWindowRectFpDeriveResizedFlipViewportRect);
                TextView textView4 = streamingMirrorFloatingWindowView.resizeBadge;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
                } else {
                    textView = textView4;
                }
                textView.setText(resolvedMirrorWindowRectFpDeriveResizedFlipViewportRect.getWidth() + " × " + resolvedMirrorWindowRectFpDeriveResizedFlipViewportRect.getHeight());
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        mirrorResizeGripView.setResizing(false);
        TextView textView5 = streamingMirrorFloatingWindowView.resizeBadge;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resizeBadge");
        } else {
            textView = textView5;
        }
        textView.setVisibility(8);
        ViewParent parent2 = streamingMirrorFloatingWindowView.getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        streamingMirrorFloatingWindowView.boundsStore.save(streamingMirrorFloatingWindowView.currentRect, streamingMirrorFloatingWindowView.viewportW, streamingMirrorFloatingWindowView.viewportH);
        streamingMirrorFloatingWindowView.fpRescheduleIfNativeLive();
        return true;
    }

    private final void renderStatusPill() {
        String str = this.cameraStatusText;
        View view = null;
        if (str == null || StringsKt.isBlank(str) || StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            TextView textView = this.statusPill;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusPill");
                textView = null;
            }
            textView.setVisibility(8);
            View view2 = this.headerDot;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerDot");
            } else {
                view = view2;
            }
            view.setBackground(MirrorWindowTheme.INSTANCE.dotDrawable(MirrorWindowTheme.INSTANCE.fpOpGoodDot(this.night)));
            return;
        }
        TextView textView2 = this.statusPill;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            textView2 = null;
        }
        textView2.setText(str);
        TextView textView3 = this.statusPill;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusPill");
            textView3 = null;
        }
        textView3.setVisibility(0);
        View view3 = this.headerDot;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerDot");
        } else {
            view = view3;
        }
        view.setBackground(MirrorWindowTheme.INSTANCE.dotDrawable(MirrorWindowTheme.INSTANCE.warnDot(this.night)));
    }

    private final void renderState() {
        String str;
        String str2;
        String string;
        String str3;
        String str4;
        String string2;
        String strLoadStreamingMirrorCameraNote;
        String string3;
        String str5;
        StringBuilder sb;
        StringBuilder sb2;
        String str6;
        StringBuilder sb3;
        String str7;
        String str8;
        StringBuilder sb4;
        if (this.destroyed) {
            return;
        }
        List<StreamingMirrorPresenterImpl.CameraOption> listListCameras = StreamingMirrorPresenterImpl.INSTANCE.listCameras(this.activity);
        boolean zIsEmpty = StreamingMirrorPresenterImpl.INSTANCE.listSecondaryDisplays(this.activity).isEmpty();
        boolean zIsSecondaryShowing$ext_streaming_mirror = StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror();
        if (this.lastSecondaryActive && !zIsSecondaryShowing$ext_streaming_mirror && !this.localCameraPausedByHost && !StringsKt.isBlank(this.activeCameraId)) {
            fpGuardNativeLensStarted(false);
        }
        TextView textView = this.headerDisplayBtn;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerDisplayBtn");
            textView = null;
        }
        textView.setVisibility((!zIsEmpty || zIsSecondaryShowing$ext_streaming_mirror) ? 0 : 8);
        TextView textView3 = this.headerDisplayBtn;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerDisplayBtn");
            textView3 = null;
        }
        boolean z = this.zh;
        if (zIsSecondaryShowing$ext_streaming_mirror) {
            str = z ? "撤回" : "Recall";
        } else {
            str = z ? "副屏" : "Display";
        }
        textView3.setText(str);
        TextView textView4 = this.headerFullBtn;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerFullBtn");
            textView4 = null;
        }
        if (this.fullScreenMode) {
            str2 = this.zh ? "还原" : "Window";
        } else {
            str2 = this.zh ? "全屏" : "Full";
        }
        textView4.setText(str2);
        int i = this.activeRotationDegrees;
        if (i == 0) {
            string = this.zh ? "横竖屏" : "Rotate";
        } else {
            StringBuilder sb5 = this.zh ? new StringBuilder("旋转 ") : new StringBuilder("Rotate ");
            sb5.append(i);
            sb5.append("°");
            string = sb5.toString();
        }
        TextView textView5 = this.hudRotateBtn;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudRotateBtn");
            textView5 = null;
        }
        String str9 = string;
        textView5.setText(str9);
        TextView textView6 = this.remoteRotateBtn;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteRotateBtn");
            textView6 = null;
        }
        textView6.setText(str9);
        if (this.activeFillMode) {
            str3 = this.zh ? "铺满中" : "Filled";
        } else {
            str3 = this.zh ? "铺满" : "Fill";
        }
        TextView textView7 = this.hudScaleBtn;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudScaleBtn");
            textView7 = null;
        }
        fpCommitFlipPillStyle(textView7, str3, this.activeFillMode);
        TextView textView8 = this.remoteScaleBtn;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteScaleBtn");
            textView8 = null;
        }
        fpCommitFlipPillStyle(textView8, str3, this.activeFillMode);
        if (this.activeHorizontalFlip) {
            str4 = this.zh ? "镜像中" : "Mirrored";
        } else {
            str4 = this.zh ? "镜像" : "Mirror";
        }
        TextView textView9 = this.hudFlipBtn;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudFlipBtn");
            textView9 = null;
        }
        fpCommitFlipPillStyle(textView9, str4, this.activeHorizontalFlip);
        TextView textView10 = this.remoteFlipBtn;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteFlipBtn");
            textView10 = null;
        }
        fpCommitFlipPillStyle(textView10, str4, this.activeHorizontalFlip);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str10 = String.format(Locale.US, this.zh ? "视野 %.2f×" : "Zoom %.2f×", Arrays.copyOf(new Object[]{Float.valueOf(this.activeCropScale)}, 1));
        Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
        String strReplace$default = StringsKt.replace$default(str10, ".00×", ".0×", false, 4, (Object) null);
        TextView textView11 = this.hudCropBtn;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudCropBtn");
            textView11 = null;
        }
        String str11 = strReplace$default;
        textView11.setText(str11);
        TextView textView12 = this.remoteCropBtn;
        if (textView12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteCropBtn");
            textView12 = null;
        }
        textView12.setText(str11);
        boolean z2 = listListCameras.size() > 1;
        if (StringsKt.isBlank(this.activeCameraId)) {
            string2 = this.zh ? "切换镜头" : "Camera";
        } else {
            if (this.zh) {
                str8 = this.activeCameraId;
                sb4 = new StringBuilder("镜头 #");
            } else {
                str8 = this.activeCameraId;
                sb4 = new StringBuilder("Camera #");
            }
            sb4.append(str8);
            string2 = sb4.toString();
        }
        TextView textView13 = this.hudCameraBtn;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudCameraBtn");
            textView13 = null;
        }
        textView13.setVisibility(z2 ? 0 : 8);
        TextView textView14 = this.hudCameraBtn;
        if (textView14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hudCameraBtn");
            textView14 = null;
        }
        String str12 = string2;
        textView14.setText(str12);
        TextView textView15 = this.remoteCameraBtn;
        if (textView15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteCameraBtn");
            textView15 = null;
        }
        textView15.setVisibility(z2 ? 0 : 8);
        TextView textView16 = this.remoteCameraBtn;
        if (textView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteCameraBtn");
            textView16 = null;
        }
        textView16.setText(str12);
        if (zIsSecondaryShowing$ext_streaming_mirror) {
            this.handler.removeCallbacks(this.hideChromeRunnable);
            LinearLayout linearLayout = this.headerBar;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerBar");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            LinearLayout linearLayout2 = this.headerBar;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerBar");
                linearLayout2 = null;
            }
            linearLayout2.setBackground(MirrorWindowTheme.INSTANCE.recessedBar(this.ui, this.night, 0));
            TextView textView17 = this.headerTitleText;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitleText");
                textView17 = null;
            }
            textView17.setTextColor(MirrorWindowTheme.INSTANCE.primaryText(this.night));
            LinearLayout linearLayout3 = this.controlHudBar;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(8);
            TextView textView18 = this.statusPill;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusPill");
                textView18 = null;
            }
            textView18.setVisibility(8);
            LinearLayout linearLayout4 = this.remoteClusterLayer;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("remoteClusterLayer");
                linearLayout4 = null;
            }
            linearLayout4.setVisibility(0);
            String strActiveSecondaryDisplayLabel$ext_streaming_mirror = StreamingMirrorPresenterImpl.INSTANCE.activeSecondaryDisplayLabel$ext_streaming_mirror(this.activity);
            if (StringsKt.isBlank(strActiveSecondaryDisplayLabel$ext_streaming_mirror)) {
                strActiveSecondaryDisplayLabel$ext_streaming_mirror = this.zh ? "副屏" : "Display";
            }
            String str13 = strActiveSecondaryDisplayLabel$ext_streaming_mirror;
            View view = this.headerDot;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerDot");
                view = null;
            }
            view.setBackground(MirrorWindowTheme.INSTANCE.dotDrawable(MirrorWindowTheme.INSTANCE.fpOpGoodDot(this.night)));
            TextView textView19 = this.headerTitleText;
            if (textView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerTitleText");
                textView19 = null;
            }
            StringBuilder sb6 = this.zh ? new StringBuilder("副屏遥控 · ") : new StringBuilder("Remote · ");
            sb6.append(str13);
            textView19.setText(sb6.toString());
            TextView textView20 = this.remoteTitle;
            if (textView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("remoteTitle");
                textView20 = null;
            }
            if (this.zh) {
                sb2 = new StringBuilder("正在 ");
                sb2.append(str13);
                str13 = " 投影";
            } else {
                sb2 = new StringBuilder("Casting to ");
            }
            sb2.append(str13);
            textView20.setText(sb2.toString());
            TextView textView21 = this.remoteSub;
            if (textView21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("remoteSub");
            } else {
                textView2 = textView21;
            }
            if (this.zh) {
                String str14 = this.activeCameraId;
                str6 = StringsKt.isBlank(str14) ? "-" : str14;
                sb3 = new StringBuilder("摄像头 #");
                sb3.append((Object) str6);
                str7 = " · 实时流媒体画面";
            } else {
                String str15 = this.activeCameraId;
                str6 = StringsKt.isBlank(str15) ? "-" : str15;
                sb3 = new StringBuilder("Camera #");
                sb3.append((Object) str6);
                str7 = " · Live feed";
            }
            sb3.append(str7);
            textView2.setText(sb3.toString());
            this.lastSecondaryActive = true;
            return;
        }
        LinearLayout linearLayout5 = this.remoteClusterLayer;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("remoteClusterLayer");
            linearLayout5 = null;
        }
        linearLayout5.setVisibility(8);
        LinearLayout linearLayout6 = this.headerBar;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout6 = null;
        }
        linearLayout6.setBackground(MirrorWindowTheme.INSTANCE.hudGlassBar(this.ui, 0));
        TextView textView22 = this.headerTitleText;
        if (textView22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerTitleText");
            textView22 = null;
        }
        textView22.setTextColor(MirrorWindowTheme.INSTANCE.primaryText(true));
        if (!StringsKt.isBlank(this.activeCameraId)) {
            strLoadStreamingMirrorCameraNote = AirPlayPersistence.INSTANCE.loadStreamingMirrorCameraNote(this.activity, this.activeCameraId);
        } else {
            strLoadStreamingMirrorCameraNote = "";
        }
        TextView textView23 = this.headerTitleText;
        if (textView23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerTitleText");
        } else {
            textView2 = textView23;
        }
        if (!StringsKt.isBlank(strLoadStreamingMirrorCameraNote)) {
            StringBuilder sb7 = this.zh ? new StringBuilder("流媒体后视镜 · ") : new StringBuilder("Digital Mirror · ");
            sb7.append(strLoadStreamingMirrorCameraNote);
            string3 = sb7.toString();
        } else if (StringsKt.isBlank(this.activeCameraId)) {
            string3 = this.zh ? "流媒体后视镜" : "Digital Mirror";
        } else {
            if (this.zh) {
                str5 = this.activeCameraId;
                sb = new StringBuilder("流媒体后视镜 · 摄像头 #");
            } else {
                str5 = this.activeCameraId;
                sb = new StringBuilder("Digital Mirror · Camera #");
            }
            sb.append(str5);
            string3 = sb.toString();
        }
        textView2.setText(string3);
        renderStatusPill();
        this.lastSecondaryActive = false;
    }

    private final void fpCommitFlipPillStyle(TextView textView, String str, boolean z) {
        GradientDrawable gradientDrawableSecondaryGlassButton;
        textView.setText(str);
        if (z) {
            gradientDrawableSecondaryGlassButton = MirrorWindowTheme.INSTANCE.primaryCopperButton(this.ui, 9);
        } else {
            gradientDrawableSecondaryGlassButton = MirrorWindowTheme.INSTANCE.secondaryGlassButton(this.ui, true, 9);
        }
        textView.setBackground(gradientDrawableSecondaryGlassButton);
        textView.setTextColor(z ? MirrorWindowTheme.PRIMARY_CTA_TEXT : -1117191);
    }

    private final void toggleChrome() {
        LinearLayout linearLayout = this.headerBar;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout = null;
        }
        if (linearLayout.getVisibility() == 0) {
            LinearLayout linearLayout3 = this.controlHudBar;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
                linearLayout3 = null;
            }
            if (linearLayout3.getVisibility() == 0) {
                LinearLayout linearLayout4 = this.headerBar;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerBar");
                    linearLayout4 = null;
                }
                linearLayout4.setVisibility(8);
                LinearLayout linearLayout5 = this.controlHudBar;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
                } else {
                    linearLayout2 = linearLayout5;
                }
                linearLayout2.setVisibility(8);
                this.handler.removeCallbacks(this.hideChromeRunnable);
                return;
            }
        }
        LinearLayout linearLayout6 = this.headerBar;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerBar");
            linearLayout6 = null;
        }
        linearLayout6.setVisibility(0);
        LinearLayout linearLayout7 = this.controlHudBar;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlHudBar");
        } else {
            linearLayout2 = linearLayout7;
        }
        linearLayout2.setVisibility(0);
        scheduleChromeHide();
    }

    private final void fpRescheduleIfNativeLive() {
        if (StreamingMirrorPresenterImpl.INSTANCE.isSecondaryShowing$ext_streaming_mirror()) {
            return;
        }
        scheduleChromeHide();
    }

    private final void scheduleChromeHide() {
        this.handler.removeCallbacks(this.hideChromeRunnable);
        this.handler.postDelayed(this.hideChromeRunnable, CHROME_AUTO_HIDE_MS);
    }

    private final int minWindowWidthPx() {
        return Math.min(RangesKt.coerceAtLeast(MathKt.roundToInt(this.viewportW * 0.85f), 1), dp(260));
    }

    private final int minWindowHeightPx() {
        return Math.min(RangesKt.coerceAtLeast(MathKt.roundToInt(this.viewportH * 0.85f), 1), dp(190));
    }

    static /* synthetic */ TextView makeHeaderAction$default(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return streamingMirrorFloatingWindowView.makeHeaderAction(str, z, function0);
    }

    private final TextView makeHeaderAction(String label, boolean danger, final Function0<Unit> onClick) {
        GradientDrawable gradientDrawableSubtlePillButton;
        TextView textViewStyledText = styledText(label, 12.5f, danger ? -10020 : MirrorWindowTheme.INSTANCE.primaryText(this.night), true, true);
        textViewStyledText.setGravity(17);
        textViewStyledText.setMinHeight(dp(32));
        textViewStyledText.setPadding(dp(10), dp(4), dp(10), dp(4));
        if (danger) {
            gradientDrawableSubtlePillButton = MirrorWindowTheme.INSTANCE.dangerGlassButton(this.ui, 9);
        } else {
            gradientDrawableSubtlePillButton = MirrorWindowTheme.INSTANCE.subtlePillButton(this.ui, this.night, 9);
        }
        textViewStyledText.setBackground(gradientDrawableSubtlePillButton);
        textViewStyledText.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda25
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        return textViewStyledText;
    }

    static /* synthetic */ TextView makeHudPill$default(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return streamingMirrorFloatingWindowView.makeHudPill(str, z, function0);
    }

    private final TextView makeHudPill(String label, boolean primary, final Function0<Unit> onClick) {
        GradientDrawable gradientDrawableSecondaryGlassButton;
        TextView textViewStyledText = styledText(label, 12.0f, primary ? MirrorWindowTheme.PRIMARY_CTA_TEXT : -1117191, true, true);
        textViewStyledText.setGravity(17);
        textViewStyledText.setMinHeight(dp(32));
        textViewStyledText.setPadding(dp(11), dp(5), dp(11), dp(5));
        if (primary) {
            gradientDrawableSecondaryGlassButton = MirrorWindowTheme.INSTANCE.primaryCopperButton(this.ui, 9);
        } else {
            gradientDrawableSecondaryGlassButton = MirrorWindowTheme.INSTANCE.secondaryGlassButton(this.ui, true, 9);
        }
        textViewStyledText.setBackground(gradientDrawableSecondaryGlassButton);
        textViewStyledText.setOnClickListener(new View.OnClickListener() { // from class: com.zcplay.ext.streaming.StreamingMirrorFloatingWindowView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClick.invoke();
            }
        });
        return textViewStyledText;
    }

    private final LinearLayout.LayoutParams headerBtnLp() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(dp(6));
        return layoutParams;
    }

    private final LinearLayout.LayoutParams hudBtnLp() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginEnd(dp(6));
        return layoutParams;
    }

    static /* synthetic */ TextView styledText$default(StreamingMirrorFloatingWindowView streamingMirrorFloatingWindowView, String str, float f, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        return streamingMirrorFloatingWindowView.styledText(str, f, i, z, z2);
    }

    private final TextView styledText(String content, float spSize, int color, boolean bold, boolean singleLine) {
        TextView textView = new TextView(this.activity);
        textView.setText(content);
        textView.setTextColor(color);
        textView.setTextSize(0, this.ui.spPx(spSize));
        textView.setTypeface(Typeface.create(bold ? "sans-serif-medium" : "sans-serif", bold ? 1 : 0));
        textView.setIncludeFontPadding(false);
        if (singleLine) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        return textView;
    }

    private final int dp(int v) {
        return this.ui.dp(v);
    }

    /* JADX INFO: compiled from: StreamingMirrorFloatingWindowView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zcplay/ext/streaming/StreamingMirrorFloatingWindowView$Companion;", "", "<init>", "()V", "CHROME_AUTO_HIDE_MS", "", "ext-streaming-mirror"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
